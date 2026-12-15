package com.pulsecatalog.feature.catalog

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.pulsecatalog.core.ui.ObserveAsEffects
import com.pulsecatalog.core.ui.categoryLabel
import com.pulsecatalog.core.ui.components.EmptyState
import com.pulsecatalog.core.ui.components.ErrorState
import com.pulsecatalog.core.ui.components.OfflineBanner
import com.pulsecatalog.core.ui.components.ShimmerList
import com.pulsecatalog.core.ui.formatPrice
import com.pulsecatalog.core.ui.formatRating
import com.pulsecatalog.domain.model.Product

@Composable
fun CatalogScreen(
    onOpenProduct: (Int) -> Unit,
    onOpenDiagnostics: () -> Unit,
    viewModel: CatalogViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    ObserveAsEffects(viewModel.effects) { effect ->
        when (effect) {
            is CatalogEffect.NavigateToDetail -> onOpenProduct(effect.productId)
        }
    }
    CatalogContent(state = state, onIntent = viewModel::onIntent, onOpenDiagnostics = onOpenDiagnostics)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CatalogContent(state: CatalogState, onIntent: (CatalogIntent) -> Unit, onOpenDiagnostics: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("PulseCatalog") },
                actions = {
                    IconButton(onClick = onOpenDiagnostics) {
                        Icon(Icons.Filled.Build, contentDescription = "Diagnostics")
                    }
                },
            )
        },
    ) { padding ->
        val listState = rememberLazyListState()
        // Lazy lists keep the first visible item in place by key, so new filter results would open
        // mid-list. Jump to the top once results for a different filter land; restored position is kept.
        var shownFilter by rememberSaveable { mutableStateOf(state.resultsFilter.toString()) }
        SideEffect {
            val current = state.resultsFilter.toString()
            if (current != shownFilter) {
                shownFilter = current
                listState.requestScrollToItem(0)
            }
        }
        Column(Modifier.padding(padding).fillMaxSize()) {
            OfflineBanner(visible = state.bannerMessage != null, message = state.bannerMessage.orEmpty())
            SearchField(query = state.query, onQueryChange = { onIntent(CatalogIntent.QueryChanged(it)) })
            CategoryChips(
                categories = state.categories,
                selected = state.selectedCategory,
                onSelect = { onIntent(CatalogIntent.CategorySelected(it)) },
            )
            PullToRefreshBox(
                isRefreshing = state.isPullRefreshing,
                onRefresh = { onIntent(CatalogIntent.Refresh) },
                modifier = Modifier.fillMaxSize(),
            ) {
                when {
                    state.showShimmer -> ShimmerList()
                    state.showFullScreenError -> ErrorState(
                        message = state.syncError.orEmpty(),
                        onRetry = { onIntent(CatalogIntent.Retry) },
                    )
                    state.products.isEmpty() && !state.isLoading -> EmptyState("No products match your filters.")
                    else -> ProductList(
                        products = state.products,
                        listState = listState,
                        onClick = { onIntent(CatalogIntent.ProductClicked(it)) },
                    )
                }
            }
        }
    }
}

@Composable
private fun SearchField(query: String, onQueryChange: (String) -> Unit) {
    val focusManager = LocalFocusManager.current
    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
        placeholder = { Text("Search products") },
        leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
        trailingIcon = {
            if (query.isNotEmpty()) {
                IconButton(onClick = { onQueryChange("") }) {
                    Icon(Icons.Filled.Clear, contentDescription = "Clear search")
                }
            }
        },
        singleLine = true,
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
        keyboardActions = KeyboardActions(onSearch = { focusManager.clearFocus() }),
    )
}

@Composable
private fun CategoryChips(categories: List<String>, selected: String?, onSelect: (String?) -> Unit) {
    if (categories.isEmpty()) return
    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        item {
            FilterChip(selected = selected == null, onClick = { onSelect(null) }, label = { Text("All") })
        }
        items(categories, key = { it }) { category ->
            FilterChip(
                selected = category == selected,
                onClick = { onSelect(category) },
                label = { Text(categoryLabel(category)) },
            )
        }
    }
}

@Composable
private fun ProductList(products: List<Product>, listState: LazyListState, onClick: (Int) -> Unit) {
    LazyColumn(Modifier.fillMaxSize(), state = listState, contentPadding = PaddingValues(vertical = 8.dp)) {
        items(products, key = Product::id) { product ->
            ProductRow(product, onClick = { onClick(product.id) })
            HorizontalDivider()
        }
    }
}

@Composable
private fun ProductRow(product: Product, onClick: () -> Unit) {
    ListItem(
        modifier = Modifier.clickable(onClick = onClick),
        leadingContent = {
            AsyncImage(
                model = product.thumbnail,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(64.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant),
            )
        },
        headlineContent = { Text(product.title, maxLines = 1, overflow = TextOverflow.Ellipsis) },
        supportingContent = {
            Text(
                text = listOfNotNull(product.brand, categoryLabel(product.category)).joinToString(" · "),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        },
        trailingContent = {
            Column(horizontalAlignment = Alignment.End) {
                Text(formatPrice(product.price), style = MaterialTheme.typography.titleSmall)
                Text(
                    text = formatRating(product.rating),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.tertiary,
                )
            }
        },
    )
}
