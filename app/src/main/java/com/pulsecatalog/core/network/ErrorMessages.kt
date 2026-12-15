package com.pulsecatalog.core.network

import retrofit2.HttpException
import java.io.IOException

/** Maps data-layer failures to short, user-facing copy. */
fun Throwable.toUserMessage(): String = when (this) {
    is SimulatedNetworkException -> "Simulated network failure is on"
    is IOException -> "Can't reach the server. Check your connection."
    is HttpException -> if (code() == HTTP_NOT_FOUND) "Not found" else "Server error (${code()})"
    else -> "Something went wrong"
}

private const val HTTP_NOT_FOUND = 404
