package com.pulsecatalog.feature.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.pulsecatalog.core.ui.ObserveAsEffects
import com.pulsecatalog.core.ui.categoryLabel
import com.pulsecatalog.core.ui.components.ErrorState
import com.pulsecatalog.core.ui.components.OfflineBanner
import com.pulsecatalog.core.ui.components.ShimmerBlock
import com.pulsecatalog.core.ui.formatPrice
import com.pulsecatalog.core.ui.formatRating
import com.pulsecatalog.domain.model.Product

@Composable
fun ProductDetailScreen(onBack: () -> Unit, viewModel: ProductDetailViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    ObserveAsEffects(viewModel.effects) { effect ->
        when (effect) {
            is ProductDetailEffect.ShowSnackbar -> snackbarHostState.showSnackbar(effect.message)
        }
    }
    ProductDetailContent(state, snackbarHostState, onBack, viewModel::onIntent)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ProductDetailContent(
    state: ProductDetailState,
    snackbarHostState: SnackbarHostState,
    onBack: () -> Unit,
    onIntent: (ProductDetailIntent) -> Unit,
) {
    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = { Text(state.product?.title.orEmpty(), maxLines = 1, overflow = TextOverflow.Ellipsis) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    if (state.product != null) {
                        IconButton(onClick = { onIntent(ProductDetailIntent.ToggleBookmark) }) {
                            Icon(
                                imageVector = if (state.isBookmarked) {
                                    Icons.Filled.Favorite
                                } else {
                                    Icons.Filled.FavoriteBorder
                                },
                                contentDescription = if (state.isBookmarked) "Remove bookmark" else "Bookmark",
                            )
                        }
                    }
                },
            )
        },
    ) { padding ->
        Column(Modifier.padding(padding).fillMaxSize()) {
            OfflineBanner(visible = state.isShowingCachedCopy, message = "Couldn't refresh. Showing cached details.")
            val product = state.product
            when {
                product != null -> ProductBody(product, state.isRestocking, onRestock = {
                    onIntent(ProductDetailIntent.Restock)
                })
                state.isLoading -> DetailShimmer()
                else -> ErrorState(
                    message = state.syncError ?: "Product unavailable",
                    onRetry = { onIntent(ProductDetailIntent.Retry) },
                )
            }
        }
    }
}

@Composable
private fun ProductBody(product: Product, isRestocking: Boolean, onRestock: () -> Unit) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        ImagePager(product.images.ifEmpty { listOf(product.thumbnail) })
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(product.title, style = MaterialTheme.typography.headlineSmall)
            Text(
                text = listOfNotNull(product.brand, categoryLabel(product.category)).joinToString(" · "),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            PriceRow(product)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                InfoPill(formatRating(product.rating))
                InfoPill("${product.stock} in stock")
                product.availabilityStatus?.let { InfoPill(it) }
            }
            Text(product.description, style = MaterialTheme.typography.bodyLarge)
            Button(onClick = onRestock, enabled = !isRestocking, modifier = Modifier.fillMaxWidth()) {
                if (isRestocking) {
                    CircularProgressIndicator(Modifier.size(18.dp), strokeWidth = 2.dp)
                } else {
                    Text("Simulate restock")
                }
            }
        }
    }
}

@Composable
private fun PriceRow(product: Product) {
    Row(verticalAlignment = Alignment.Bottom, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        val discounted = product.price * (1 - product.discountPercentage / 100)
        Text(formatPrice(discounted), style = MaterialTheme.typography.titleLarge)
        if (product.discountPercentage > 0) {
            Text(
                text = formatPrice(product.price),
                style = MaterialTheme.typography.bodyMedium,
                textDecoration = TextDecoration.LineThrough,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Text(
                text = "-${product.discountPercentage.toInt()}%",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.tertiary,
            )
        }
    }
}

@Composable
private fun InfoPill(text: String) {
    Surface(shape = MaterialTheme.shapes.small, color = MaterialTheme.colorScheme.secondaryContainer) {
        Text(text, Modifier.padding(horizontal = 10.dp, vertical = 6.dp), style = MaterialTheme.typography.labelLarge)
    }
}

@Composable
private fun ImagePager(images: List<String>) {
    val pagerState = rememberPagerState { images.size }
    HorizontalPager(state = pagerState, modifier = Modifier.fillMaxWidth().height(280.dp)) { page ->
        AsyncImage(
            model = images[page],
            contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.surfaceVariant),
        )
    }
}

@Composable
private fun DetailShimmer() {
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        ShimmerBlock(Modifier.fillMaxWidth().height(260.dp))
        ShimmerBlock(Modifier.fillMaxWidth(0.8f).height(24.dp))
        ShimmerBlock(Modifier.fillMaxWidth(0.5f).height(18.dp))
        ShimmerBlock(Modifier.fillMaxWidth().height(96.dp))
    }
}
