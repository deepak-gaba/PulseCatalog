package com.pulsecatalog.domain.repository

import com.pulsecatalog.domain.model.DiagnosticEvent
import com.pulsecatalog.domain.model.HealthStatus
import kotlinx.coroutines.flow.Flow

interface DiagnosticsRepository {
    val cachedProductCount: Flow<Int>
    val events: Flow<List<DiagnosticEvent>>
    val isNetworkFailureSimulated: Flow<Boolean>

    fun setNetworkFailureSimulated(enabled: Boolean)

    suspend fun runHealthCheck(): HealthStatus
}
