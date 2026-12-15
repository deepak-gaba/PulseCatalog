package com.pulsecatalog.feature.catalog

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable

@Serializable
data object CatalogRoute

fun NavGraphBuilder.catalogScreen(onOpenProduct: (Int) -> Unit, onOpenDiagnostics: () -> Unit) {
    composable<CatalogRoute> {
        CatalogScreen(onOpenProduct = onOpenProduct, onOpenDiagnostics = onOpenDiagnostics)
    }
}
