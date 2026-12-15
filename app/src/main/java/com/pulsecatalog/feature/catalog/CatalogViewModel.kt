package com.pulsecatalog.feature.catalog

import androidx.lifecycle.viewModelScope
import com.pulsecatalog.core.analytics.AnalyticsTracker
import com.pulsecatalog.core.analytics.track
import com.pulsecatalog.core.mvi.MviViewModel
import com.pulsecatalog.core.network.NetworkMonitor
import com.pulsecatalog.core.network.toUserMessage
import com.pulsecatalog.domain.usecase.ObserveCatalogUseCase
import com.pulsecatalog.domain.usecase.ObserveCategoriesUseCase
import com.pulsecatalog.domain.usecase.RefreshCatalogUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
@HiltViewModel
class CatalogViewModel @Inject constructor(
    observeCatalog: ObserveCatalogUseCase,
    observeCategories: ObserveCategoriesUseCase,
    private val refreshCatalog: RefreshCatalogUseCase,
    networkMonitor: NetworkMonitor,
    private val analytics: AnalyticsTracker,
) : MviViewModel<CatalogState, CatalogIntent, CatalogEffect>(CatalogState()) {

    private val rawQuery = MutableStateFlow("")
    private val category = MutableStateFlow<String?>(null)
    private var refreshJob: Job? = null

    /** Debounced, trimmed query that drives both the Room query and the network search. */
    private val searchQuery = rawQuery
        .debounce(SEARCH_DEBOUNCE_MS)
        .map(String::trim)
        .distinctUntilChanged()
        .stateIn(viewModelScope, SharingStarted.Eagerly, "")

    init {
        analytics.track("screen_view", "screen" to "catalog")

        combine(searchQuery, category, ::CatalogFilter)
            .flatMapLatest { filter -> observeCatalog(filter.query, filter.category).map { filter to it } }
            .onEach { (filter, products) -> setState { copy(products = products, resultsFilter = filter) } }
            .launchIn(viewModelScope)

        observeCategories()
            .onEach { categories -> setState { copy(categories = categories) } }
            .launchIn(viewModelScope)

        networkMonitor.isOnline
            .onEach { online -> setState { copy(isOffline = !online) } }
            .launchIn(viewModelScope)

        searchQuery
            .onEach { query -> refresh(query, fromPull = false) }
            .launchIn(viewModelScope)
    }

    override fun onIntent(intent: CatalogIntent) {
        when (intent) {
            is CatalogIntent.QueryChanged -> {
                setState { copy(query = intent.query) }
                rawQuery.value = intent.query
            }
            is CatalogIntent.CategorySelected -> {
                val next = intent.category.takeIf { it != currentState.selectedCategory }
                setState { copy(selectedCategory = next) }
                category.value = next
                analytics.track("category_filter", "category" to next)
            }
            CatalogIntent.Refresh -> refresh(searchQuery.value, fromPull = true)
            CatalogIntent.Retry -> refresh(searchQuery.value, fromPull = false)
            is CatalogIntent.ProductClicked -> {
                analytics.track("product_opened", "id" to intent.productId)
                sendEffect(CatalogEffect.NavigateToDetail(intent.productId))
            }
        }
    }

    private fun refresh(query: String, fromPull: Boolean) {
        refreshJob?.cancel()
        refreshJob = viewModelScope.launch {
            setState { copy(isLoading = true, isPullRefreshing = fromPull) }
            val result = refreshCatalog(query)
            setState {
                copy(
                    isLoading = false,
                    isPullRefreshing = false,
                    syncError = result.exceptionOrNull()?.toUserMessage(),
                )
            }
        }
    }

    private companion object {
        const val SEARCH_DEBOUNCE_MS = 350L
    }
}
