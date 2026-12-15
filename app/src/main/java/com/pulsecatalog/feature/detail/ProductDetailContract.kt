package com.pulsecatalog.feature.detail

import com.pulsecatalog.core.mvi.UiEffect
import com.pulsecatalog.core.mvi.UiIntent
import com.pulsecatalog.core.mvi.UiState
import com.pulsecatalog.domain.model.Product

data class ProductDetailState(
    val product: Product? = null,
    val isBookmarked: Boolean = false,
    val isLoading: Boolean = true,
    val isRestocking: Boolean = false,
    val syncError: String? = null,
) : UiState {
    /** Network refresh failed but a cached copy is on screen. */
    val isShowingCachedCopy: Boolean get() = syncError != null && product != null
}

sealed interface ProductDetailIntent : UiIntent {
    data object ToggleBookmark : ProductDetailIntent
    data object Restock : ProductDetailIntent
    data object Retry : ProductDetailIntent
}

sealed interface ProductDetailEffect : UiEffect {
    data class ShowSnackbar(val message: String) : ProductDetailEffect
}
