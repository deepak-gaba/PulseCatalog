package com.pulsecatalog.domain.usecase

import com.pulsecatalog.domain.model.DiagnosticsSnapshot
import com.pulsecatalog.domain.model.HealthStatus
import com.pulsecatalog.domain.repository.DiagnosticsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import javax.inject.Inject

class ObserveDiagnosticsUseCase @Inject constructor(private val repository: DiagnosticsRepository) {
    operator fun invoke(): Flow<DiagnosticsSnapshot> = combine(
        repository.cachedProductCount,
        repository.events,
        repository.isNetworkFailureSimulated,
        ::DiagnosticsSnapshot,
    )
}

class SetNetworkFailureSimulationUseCase @Inject constructor(private val repository: DiagnosticsRepository) {
    operator fun invoke(enabled: Boolean) = repository.setNetworkFailureSimulated(enabled)
}

class RunHealthCheckUseCase @Inject constructor(private val repository: DiagnosticsRepository) {
    suspend operator fun invoke(): HealthStatus = repository.runHealthCheck()
}
