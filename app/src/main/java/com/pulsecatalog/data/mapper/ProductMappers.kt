package com.pulsecatalog.data.mapper

import com.pulsecatalog.data.local.entity.ProductEntity
import com.pulsecatalog.data.remote.dto.ProductDto
import com.pulsecatalog.domain.model.Product

fun ProductDto.toEntity(cachedAtMillis: Long) = ProductEntity(
    id = id,
    title = title,
    description = description,
    category = category,
    brand = brand,
    price = price,
    discountPercentage = discountPercentage,
    rating = rating,
    stock = stock,
    availabilityStatus = availabilityStatus,
    thumbnail = thumbnail,
    images = images,
    cachedAtMillis = cachedAtMillis,
)

fun ProductEntity.toDomain() = Product(
    id = id,
    title = title,
    description = description,
    category = category,
    brand = brand,
    price = price,
    discountPercentage = discountPercentage,
    rating = rating,
    stock = stock + restockedUnits,
    availabilityStatus = availabilityStatus,
    thumbnail = thumbnail,
    images = images,
)
