package com.pulsecatalog.feature.detail

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable

@Serializable
data class ProductDetailRoute(val productId: Int)

fun NavController.navigateToProductDetail(productId: Int) = navigate(ProductDetailRoute(productId))

fun NavGraphBuilder.productDetailScreen(onBack: () -> Unit) {
    composable<ProductDetailRoute> { ProductDetailScreen(onBack = onBack) }
}
