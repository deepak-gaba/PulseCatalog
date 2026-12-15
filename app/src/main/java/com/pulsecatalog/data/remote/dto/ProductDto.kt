package com.pulsecatalog.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class ProductPageDto(
    val products: List<ProductDto>,
    val total: Int,
    val skip: Int,
    val limit: Int,
)

@Serializable
data class ProductDto(
    val id: Int,
    val title: String,
    val description: String = "",
    val category: String = "",
    val brand: String? = null,
    val price: Double = 0.0,
    val discountPercentage: Double = 0.0,
    val rating: Double = 0.0,
    val stock: Int = 0,
    val availabilityStatus: String? = null,
    val thumbnail: String = "",
    val images: List<String> = emptyList(),
)
