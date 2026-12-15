package com.pulsecatalog.feature.catalog

import com.pulsecatalog.core.mvi.UiEffect
import com.pulsecatalog.core.mvi.UiIntent
import com.pulsecatalog.core.mvi.UiState
import com.pulsecatalog.domain.model.Product

/** The query/category a product list was produced for. */
data class CatalogFilter(
    val query: String = "",
    val category: String? = null,
)

data class CatalogState(
    val query: String = "",
    val categories: List<String> = emptyList(),
    val selectedCategory: String? = null,
    val products: List<Product> = emptyList(),
    val resultsFilter: CatalogFilter = CatalogFilter(),
    val isLoading: Boolean = true,
    val isPullRefreshing: Boolean = false,
    val isOffline: Boolean = false,
    val syncError: String? = null,
) : UiState {
    val showShimmer: Boolean get() = isLoading && products.isEmpty()
    val showFullScreenError: Boolean get() = syncError != null && products.isEmpty() && !isLoading
    val bannerMessage: String?
        get() = when {
            isOffline -> "You're offline. Showing cached data."
            syncError != null && products.isNotEmpty() -> "Couldn't refresh. Showing cached data."
            else -> null
        }
}

sealed interface CatalogIntent : UiIntent {
    data class QueryChanged(val query: String) : CatalogIntent
    data class CategorySelected(val category: String?) : CatalogIntent
    data object Refresh : CatalogIntent
    data object Retry : CatalogIntent
    data class ProductClicked(val productId: Int) : CatalogIntent
}

sealed interface CatalogEffect : UiEffect {
    data class NavigateToDetail(val productId: Int) : CatalogEffect
}
