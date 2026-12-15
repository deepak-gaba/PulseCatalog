package com.pulsecatalog.feature.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.pulsecatalog.core.analytics.AnalyticsTracker
import com.pulsecatalog.core.analytics.track
import com.pulsecatalog.core.mvi.MviViewModel
import com.pulsecatalog.core.network.toUserMessage
import com.pulsecatalog.domain.usecase.ObserveProductDetailUseCase
import com.pulsecatalog.domain.usecase.RefreshProductUseCase
import com.pulsecatalog.domain.usecase.RestockProductUseCase
import com.pulsecatalog.domain.usecase.ToggleBookmarkUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProductDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    observeProductDetail: ObserveProductDetailUseCase,
    private val refreshProduct: RefreshProductUseCase,
    private val toggleBookmark: ToggleBookmarkUseCase,
    private val restockProduct: RestockProductUseCase,
    analytics: AnalyticsTracker,
) : MviViewModel<ProductDetailState, ProductDetailIntent, ProductDetailEffect>(ProductDetailState()) {

    /** Typed nav argument restored from [SavedStateHandle], so it survives process death. */
    private val productId: Int = savedStateHandle.toRoute<ProductDetailRoute>().productId

    init {
        analytics.track("screen_view", "screen" to "detail", "id" to productId)
        observeProductDetail(productId)
            .onEach { detail ->
                setState { copy(product = detail?.product, isBookmarked = detail?.isBookmarked == true) }
            }
            .launchIn(viewModelScope)
        refresh()
    }

    override fun onIntent(intent: ProductDetailIntent) {
        when (intent) {
            ProductDetailIntent.ToggleBookmark -> viewModelScope.launch { toggleBookmark(productId) }
            ProductDetailIntent.Restock -> restock()
            ProductDetailIntent.Retry -> refresh()
        }
    }

    private fun refresh() {
        viewModelScope.launch {
            setState { copy(isLoading = true) }
            val error = refreshProduct(productId).exceptionOrNull()
            setState { copy(isLoading = false, syncError = error?.toUserMessage()) }
        }
    }

    private fun restock() {
        if (currentState.isRestocking || currentState.product == null) return
        viewModelScope.launch {
            setState { copy(isRestocking = true) }
            val message = restockProduct(productId).fold(
                onSuccess = { stock ->
                    "Restocked ${RestockProductUseCase.DEFAULT_RESTOCK_UNITS} units. $stock in stock."
                },
                onFailure = { "Restock failed: ${it.toUserMessage()}" },
            )
            setState { copy(isRestocking = false) }
            sendEffect(ProductDetailEffect.ShowSnackbar(message))
        }
    }
}
