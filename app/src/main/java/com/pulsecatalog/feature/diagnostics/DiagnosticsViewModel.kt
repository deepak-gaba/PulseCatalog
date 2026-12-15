package com.pulsecatalog.feature.diagnostics

import androidx.lifecycle.viewModelScope
import com.pulsecatalog.core.mvi.MviViewModel
import com.pulsecatalog.domain.usecase.ObserveDiagnosticsUseCase
import com.pulsecatalog.domain.usecase.RunHealthCheckUseCase
import com.pulsecatalog.domain.usecase.SetNetworkFailureSimulationUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DiagnosticsViewModel @Inject constructor(
    observeDiagnostics: ObserveDiagnosticsUseCase,
    private val setNetworkFailureSimulation: SetNetworkFailureSimulationUseCase,
    private val runHealthCheck: RunHealthCheckUseCase,
) : MviViewModel<DiagnosticsState, DiagnosticsIntent, DiagnosticsEffect>(DiagnosticsState()) {

    init {
        observeDiagnostics()
            .onEach { snapshot ->
                setState {
                    copy(
                        cachedProductCount = snapshot.cachedProductCount,
                        events = snapshot.events,
                        isNetworkFailureSimulated = snapshot.isNetworkFailureSimulated,
                    )
                }
            }
            .launchIn(viewModelScope)
    }

    override fun onIntent(intent: DiagnosticsIntent) {
        when (intent) {
            is DiagnosticsIntent.SetNetworkFailure -> setNetworkFailureSimulation(intent.enabled)
            DiagnosticsIntent.RunHealthCheck -> checkHealth()
        }
    }

    private fun checkHealth() {
        if (currentState.isCheckingHealth) return
        viewModelScope.launch {
            setState { copy(isCheckingHealth = true) }
            val status = runHealthCheck()
            setState { copy(isCheckingHealth = false, lastHealth = status) }
            sendEffect(DiagnosticsEffect.ShowSnackbar(if (status.healthy) "Backend healthy" else "Backend degraded"))
        }
    }
}
