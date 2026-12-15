package com.pulsecatalog.core.network

import okhttp3.Interceptor
import okhttp3.Response
import java.io.IOException
import javax.inject.Inject

class SimulatedNetworkException : IOException("Simulated network failure")

/**
 * Fails every request with an [IOException] while the simulator is on. Installed *after*
 * [RetryInterceptor] so simulated failures exercise the real retry path.
 */
class FailureSimulationInterceptor @Inject constructor(private val simulator: NetworkFailureSimulator) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        if (simulator.isEnabled.value) throw SimulatedNetworkException()
        return chain.proceed(chain.request())
    }
}
