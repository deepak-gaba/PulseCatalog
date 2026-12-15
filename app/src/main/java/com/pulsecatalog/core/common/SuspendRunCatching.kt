package com.pulsecatalog.core.common

import kotlin.coroutines.cancellation.CancellationException

/** Like [runCatching], but never swallows coroutine cancellation. */
@Suppress("TooGenericExceptionCaught")
suspend inline fun <T> suspendRunCatching(crossinline block: suspend () -> T): Result<T> = try {
    Result.success(block())
} catch (e: CancellationException) {
    throw e
} catch (e: Exception) {
    Result.failure(e)
}
