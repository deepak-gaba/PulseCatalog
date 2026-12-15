package com.pulsecatalog.core.network

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

/** Process-wide switch read by [FailureSimulationInterceptor] on OkHttp threads. */
@Singleton
class NetworkFailureSimulator @Inject constructor() {
    private val enabled = MutableStateFlow(false)
    val isEnabled: StateFlow<Boolean> = enabled.asStateFlow()

    fun setEnabled(value: Boolean) {
        enabled.value = value
    }
}
