package com.pulsecatalog.feature.diagnostics

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable

@Serializable
data object DiagnosticsRoute

fun NavController.navigateToDiagnostics() = navigate(DiagnosticsRoute) { launchSingleTop = true }

fun NavGraphBuilder.diagnosticsScreen(onBack: () -> Unit) {
    composable<DiagnosticsRoute> { DiagnosticsScreen(onBack = onBack) }
}
