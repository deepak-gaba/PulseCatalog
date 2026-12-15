package com.pulsecatalog.core.network

import okhttp3.Interceptor
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Before
import org.junit.Test
import java.io.IOException

class RetryInterceptorTest {

    private val server = MockWebServer()
    private val sleeps = mutableListOf<Long>()
    private val retries = mutableListOf<Pair<Int, String>>()

    @Before
    fun setUp() = server.start()

    @After
    fun tearDown() = server.shutdown()

    private fun client(maxRetries: Int = 2, vararg extra: Interceptor): OkHttpClient {
        val retry = RetryInterceptor(
            maxRetries = maxRetries,
            initialBackoffMillis = 100,
            onRetry = { attempt, reason -> retries += attempt to reason },
            sleeper = { sleeps += it },
        )
        return OkHttpClient.Builder()
            .retryOnConnectionFailure(false)
            .addInterceptor(retry)
            .apply { extra.forEach(::addInterceptor) }
            .build()
    }

    private fun get() = Request.Builder().url(server.url("/products")).build()

    @Test
    fun `retries transient 5xx with exponential backoff until success`() {
        server.enqueue(MockResponse().setResponseCode(503))
        server.enqueue(MockResponse().setResponseCode(503))
        server.enqueue(MockResponse().setBody("ok"))

        client().newCall(get()).execute().use { response ->
            assertEquals(200, response.code)
            assertEquals("ok", response.body?.string())
        }

        assertEquals(3, server.requestCount)
        assertEquals(listOf(100L, 200L), sleeps)
        assertEquals(listOf(1 to "HTTP 503", 2 to "HTTP 503"), retries)
    }

    @Test
    fun `returns the last response once retries are exhausted`() {
        repeat(4) { server.enqueue(MockResponse().setResponseCode(500)) }

        client(maxRetries = 2).newCall(get()).execute().use { response ->
            assertEquals(500, response.code)
        }

        assertEquals(3, server.requestCount)
    }

    @Test
    fun `does not retry client errors`() {
        server.enqueue(MockResponse().setResponseCode(404))

        client().newCall(get()).execute().use { assertEquals(404, it.code) }

        assertEquals(1, server.requestCount)
        assertEquals(emptyList<Long>(), sleeps)
    }

    @Test
    fun `does not retry non-idempotent requests`() {
        server.enqueue(MockResponse().setResponseCode(503))
        val post = get().newBuilder().post("{}".toRequestBody("application/json".toMediaType())).build()

        client().newCall(post).execute().use { assertEquals(503, it.code) }

        assertEquals(1, server.requestCount)
    }

    @Test
    fun `recovers from a transient IOException`() {
        server.enqueue(MockResponse().setBody("ok"))
        var failuresLeft = 1
        val flaky = Interceptor { chain ->
            if (failuresLeft-- > 0) throw IOException("connection reset")
            chain.proceed(chain.request())
        }

        client(2, flaky).newCall(get()).execute().use { assertEquals(200, it.code) }

        assertEquals(listOf(1 to "connection reset"), retries)
        assertEquals(1, server.requestCount)
    }

    @Test
    fun `simulated network failure is retried and then surfaced`() {
        val simulator = NetworkFailureSimulator().apply { setEnabled(true) }

        assertThrows(SimulatedNetworkException::class.java) {
            client(2, FailureSimulationInterceptor(simulator)).newCall(get()).execute()
        }

        assertEquals(2, retries.size)
        assertEquals(0, server.requestCount)
    }

    @Test(expected = IllegalArgumentException::class)
    fun `rejects a negative retry budget`() {
        RetryInterceptor(maxRetries = -1)
    }
}
