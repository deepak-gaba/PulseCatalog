package com.pulsecatalog.feature.diagnostics

import com.pulsecatalog.core.mvi.UiEffect
import com.pulsecatalog.core.mvi.UiIntent
import com.pulsecatalog.core.mvi.UiState
import com.pulsecatalog.domain.model.DiagnosticEvent
import com.pulsecatalog.domain.model.HealthStatus

data class DiagnosticsState(
    val cachedProductCount: Int = 0,
    val events: List<DiagnosticEvent> = emptyList(),
    val isNetworkFailureSimulated: Boolean = false,
    val isCheckingHealth: Boolean = false,
    val lastHealth: HealthStatus? = null,
) : UiState

sealed interface DiagnosticsIntent : UiIntent {
    data class SetNetworkFailure(val enabled: Boolean) : DiagnosticsIntent
    data object RunHealthCheck : DiagnosticsIntent
}

sealed interface DiagnosticsEffect : UiEffect {
    data class ShowSnackbar(val message: String) : DiagnosticsEffect
}
