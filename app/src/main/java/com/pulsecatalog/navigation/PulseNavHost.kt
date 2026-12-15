package com.pulsecatalog.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.pulsecatalog.feature.catalog.CatalogRoute
import com.pulsecatalog.feature.catalog.catalogScreen
import com.pulsecatalog.feature.detail.navigateToProductDetail
import com.pulsecatalog.feature.detail.productDetailScreen
import com.pulsecatalog.feature.diagnostics.diagnosticsScreen
import com.pulsecatalog.feature.diagnostics.navigateToDiagnostics

@Composable
fun PulseNavHost(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = CatalogRoute, modifier = modifier) {
        catalogScreen(
            onOpenProduct = navController::navigateToProductDetail,
            onOpenDiagnostics = navController::navigateToDiagnostics,
        )
        productDetailScreen(onBack = navController::popBackStack)
        diagnosticsScreen(onBack = navController::popBackStack)
    }
}
