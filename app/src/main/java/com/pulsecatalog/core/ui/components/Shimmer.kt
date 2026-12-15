package com.pulsecatalog.core.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp

@Composable
fun shimmerBrush(): Brush {
    val base = MaterialTheme.colorScheme.surfaceVariant
    val highlight = MaterialTheme.colorScheme.surface
    val offset by rememberInfiniteTransition(label = "shimmer").animateFloat(
        initialValue = 0f,
        targetValue = SHIMMER_TRAVEL,
        animationSpec = infiniteRepeatable(tween(SHIMMER_DURATION_MS, easing = LinearEasing), RepeatMode.Restart),
        label = "shimmerOffset",
    )
    return Brush.linearGradient(
        colors = listOf(base, highlight, base),
        start = Offset(offset - SHIMMER_WIDTH, 0f),
        end = Offset(offset, SHIMMER_WIDTH),
    )
}

@Composable
fun ShimmerBlock(modifier: Modifier = Modifier, shape: Shape = RoundedCornerShape(8.dp)) {
    Box(modifier.background(shimmerBrush(), shape))
}

/** Placeholder row mirroring a thumbnail + two text lines list item. */
@Composable
fun ShimmerListItem(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        ShimmerBlock(Modifier.size(72.dp))
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            ShimmerBlock(Modifier.fillMaxWidth(0.7f).height(16.dp))
            ShimmerBlock(Modifier.fillMaxWidth(0.4f).height(14.dp))
        }
    }
}

@Composable
fun ShimmerList(modifier: Modifier = Modifier, itemCount: Int = 8) {
    LazyColumn(modifier = modifier, contentPadding = PaddingValues(vertical = 8.dp), userScrollEnabled = false) {
        items(itemCount) { ShimmerListItem() }
    }
}

private const val SHIMMER_TRAVEL = 1200f
private const val SHIMMER_WIDTH = 400f
private const val SHIMMER_DURATION_MS = 1100
