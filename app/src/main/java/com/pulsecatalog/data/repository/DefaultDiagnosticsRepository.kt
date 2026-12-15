package com.pulsecatalog.data.repository

import com.pulsecatalog.core.analytics.AnalyticsTracker
import com.pulsecatalog.core.analytics.InMemoryEventLog
import com.pulsecatalog.core.analytics.track
import com.pulsecatalog.core.legacy.RxHealthService
import com.pulsecatalog.core.network.NetworkFailureSimulator
import com.pulsecatalog.data.local.dao.ProductDao
import com.pulsecatalog.domain.model.DiagnosticEvent
import com.pulsecatalog.domain.model.HealthStatus
import com.pulsecatalog.domain.repository.DiagnosticsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.rx3.await
import javax.inject.Inject

class DefaultDiagnosticsRepository @Inject constructor(
    productDao: ProductDao,
    eventLog: InMemoryEventLog,
    private val failureSimulator: NetworkFailureSimulator,
    private val healthService: RxHealthService,
    private val analytics: AnalyticsTracker,
) : DiagnosticsRepository {

    override val cachedProductCount: Flow<Int> = productDao.observeCount()

    override val events: Flow<List<DiagnosticEvent>> = eventLog.events.map { logged ->
        logged.map { DiagnosticEvent(it.id, it.event.name, it.event.params, it.timestampMillis) }
    }

    override val isNetworkFailureSimulated: Flow<Boolean> = failureSimulator.isEnabled

    override fun setNetworkFailureSimulated(enabled: Boolean) {
        failureSimulator.setEnabled(enabled)
        analytics.track("network_failure_simulation", "enabled" to enabled)
    }

    /** Coroutine bridge over the legacy RxJava [RxHealthService] via kotlinx-coroutines-rx3. */
    override suspend fun runHealthCheck(): HealthStatus {
        val report = healthService.check().await()
        analytics.track("health_check", "healthy" to report.isHealthy, "latency_ms" to report.latencyMillis)
        return HealthStatus(
            healthy = report.isHealthy,
            httpCode = report.httpCode.takeIf { it > 0 },
            latencyMillis = report.latencyMillis.takeIf { it >= 0 },
            summary = report.summary,
        )
    }
}
