package com.pulsecatalog.feature.diagnostics

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.pulsecatalog.core.ui.ObserveAsEffects
import com.pulsecatalog.domain.model.DiagnosticEvent
import com.pulsecatalog.domain.model.HealthStatus
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

private val timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss")

@Composable
fun DiagnosticsScreen(onBack: () -> Unit, viewModel: DiagnosticsViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    ObserveAsEffects(viewModel.effects) { effect ->
        when (effect) {
            is DiagnosticsEffect.ShowSnackbar -> snackbarHostState.showSnackbar(effect.message)
        }
    }
    DiagnosticsContent(state, snackbarHostState, onBack, viewModel::onIntent)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DiagnosticsContent(
    state: DiagnosticsState,
    snackbarHostState: SnackbarHostState,
    onBack: () -> Unit,
    onIntent: (DiagnosticsIntent) -> Unit,
) {
    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = { Text("Diagnostics") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
            )
        },
    ) { padding ->
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.padding(padding),
        ) {
            item {
                SectionCard("Room cache") {
                    Text("${state.cachedProductCount} products cached", style = MaterialTheme.typography.headlineSmall)
                }
            }
            item {
                SectionCard("Network") {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text("Simulate network failure", style = MaterialTheme.typography.bodyLarge)
                            Text(
                                "Requests throw IOException; RetryInterceptor retries before giving up.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        Switch(
                            checked = state.isNetworkFailureSimulated,
                            onCheckedChange = { onIntent(DiagnosticsIntent.SetNetworkFailure(it)) },
                        )
                    }
                }
            }
            item {
                HealthCard(state.isCheckingHealth, state.lastHealth) { onIntent(DiagnosticsIntent.RunHealthCheck) }
            }
            item {
                Text("Event log (${state.events.size})", style = MaterialTheme.typography.titleMedium)
            }
            items(state.events, key = DiagnosticEvent::id) { EventRow(it) }
        }
    }
}

@Composable
private fun HealthCard(isChecking: Boolean, lastHealth: HealthStatus?, onRun: () -> Unit) {
    SectionCard("Legacy health check (RxJava → Coroutines)") {
        Button(onClick = onRun, enabled = !isChecking) {
            if (isChecking) {
                CircularProgressIndicator(Modifier.size(18.dp), strokeWidth = 2.dp)
            } else {
                Text("Run health check")
            }
        }
        lastHealth?.let {
            Text(
                text = it.summary,
                style = MaterialTheme.typography.bodyMedium,
                color = if (it.healthy) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error,
            )
        }
    }
}

@Composable
private fun SectionCard(title: String, content: @Composable () -> Unit) {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(title, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary)
            content()
        }
    }
}

@Composable
private fun EventRow(event: DiagnosticEvent) {
    val time = remember(event.timestampMillis) {
        timeFormatter.format(Instant.ofEpochMilli(event.timestampMillis).atZone(ZoneId.systemDefault()))
    }
    Column {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(time, style = MaterialTheme.typography.labelMedium.copy(fontFeatureSettings = "tnum"))
            Text(event.name, style = MaterialTheme.typography.labelLarge)
        }
        if (event.params.isNotEmpty()) {
            Text(
                text = event.params.entries.joinToString { (key, value) -> "$key=$value" },
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}
