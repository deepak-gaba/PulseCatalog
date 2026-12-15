package com.pulsecatalog.core.network

import okhttp3.Interceptor
import okhttp3.Request
import okhttp3.Response
import java.io.IOException

/**
 * Retries idempotent requests on I/O failures and transient HTTP codes with exponential backoff.
 * Must be registered as an application interceptor (it calls [Interceptor.Chain.proceed] repeatedly).
 */
class RetryInterceptor(
    private val maxRetries: Int = DEFAULT_MAX_RETRIES,
    private val initialBackoffMillis: Long = DEFAULT_BACKOFF_MILLIS,
    private val onRetry: (attempt: Int, reason: String) -> Unit = { _, _ -> },
    private val sleeper: (Long) -> Unit = Thread::sleep,
) : Interceptor {

    init {
        require(maxRetries >= 0) { "maxRetries must be >= 0" }
    }

    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
        if (!request.isIdempotent()) return chain.proceed(request)

        var attempt = 0
        while (true) {
            try {
                val response = chain.proceed(request)
                if (response.code !in RETRYABLE_CODES || attempt >= maxRetries) return response
                response.close()
                backoff(++attempt, "HTTP ${response.code}")
            } catch (e: IOException) {
                if (attempt >= maxRetries || chain.call().isCanceled()) throw e
                backoff(++attempt, e.message ?: e.javaClass.simpleName)
            }
        }
    }

    private fun backoff(attempt: Int, reason: String) {
        onRetry(attempt, reason)
        sleeper(initialBackoffMillis shl (attempt - 1))
    }

    private fun Request.isIdempotent() = method in IDEMPOTENT_METHODS

    companion object {
        const val DEFAULT_MAX_RETRIES = 2
        const val DEFAULT_BACKOFF_MILLIS = 300L
        private val RETRYABLE_CODES = setOf(408, 429, 500, 502, 503, 504)
        private val IDEMPOTENT_METHODS = setOf("GET", "HEAD", "OPTIONS", "PUT", "DELETE")
    }
}
