package com.pulsecatalog.domain.model

data class ProductDetail(
    val product: Product,
    val isBookmarked: Boolean,
)

data class DiagnosticsSnapshot(
    val cachedProductCount: Int,
    val events: List<DiagnosticEvent>,
    val isNetworkFailureSimulated: Boolean,
)
