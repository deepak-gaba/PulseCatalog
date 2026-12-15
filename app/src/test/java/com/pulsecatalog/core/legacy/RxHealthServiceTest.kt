package com.pulsecatalog.core.legacy

import com.pulsecatalog.core.network.FailureSimulationInterceptor
import com.pulsecatalog.core.network.NetworkFailureSimulator
import io.reactivex.rxjava3.schedulers.Schedulers
import kotlinx.coroutines.rx3.await
import kotlinx.coroutines.test.runTest
import okhttp3.OkHttpClient
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class RxHealthServiceTest {

    private val server = MockWebServer()

    @Before
    fun setUp() = server.start()

    @After
    fun tearDown() = server.shutdown()

    private fun service(client: OkHttpClient = OkHttpClient()) =
        RxHealthService(client, server.url("/test").toString(), Schedulers.trampoline())

    @Test
    fun `reports healthy on 2xx`() {
        server.enqueue(MockResponse().setBody("""{"status":"ok"}"""))

        service().check().test()
            .assertComplete()
            .assertValue { report ->
                report.isHealthy &&
                    report.httpCode == 200 &&
                    report.latencyMillis >= 0 &&
                    report.detail == null &&
                    report.summary.startsWith("HEALTHY · HTTP 200 · ")
            }
        assertEquals("/test", server.takeRequest().path)
    }

    @Test
    fun `reports degraded with the status message on non-2xx`() {
        server.enqueue(MockResponse().setResponseCode(503))

        val report = service().check().blockingGet()

        assertFalse(report.isHealthy)
        assertEquals(503, report.httpCode)
        assertEquals("Server Error", report.detail)
        assertTrue(report.summary.startsWith("DEGRADED · HTTP 503"))
    }

    @Test
    fun `transport failures become an unhealthy report instead of an error`() {
        val simulator = NetworkFailureSimulator().apply { setEnabled(true) }
        val client = OkHttpClient.Builder().addInterceptor(FailureSimulationInterceptor(simulator)).build()

        service(client).check().test()
            .assertNoErrors()
            .assertValue { report ->
                !report.isHealthy &&
                    report.httpCode == -1 &&
                    report.latencyMillis == -1L &&
                    report.summary == "DEGRADED · Simulated network failure"
            }
    }

    @Test
    fun `bridges to coroutines with await`() = runTest {
        server.enqueue(MockResponse().setBody("{}"))

        val report = service().check().await()

        assertTrue(report.isHealthy)
        assertNull(report.detail)
    }
}
