package com.pulsecatalog.domain.usecase

import com.pulsecatalog.domain.model.ProductDetail
import com.pulsecatalog.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import javax.inject.Inject

class ObserveProductDetailUseCase @Inject constructor(private val repository: ProductRepository) {
    operator fun invoke(id: Int): Flow<ProductDetail?> =
        combine(repository.observeProduct(id), repository.observeIsBookmarked(id)) { product, bookmarked ->
            product?.let { ProductDetail(it, bookmarked) }
        }
}

class RefreshProductUseCase @Inject constructor(private val repository: ProductRepository) {
    suspend operator fun invoke(id: Int): Result<Unit> = repository.refreshProduct(id)
}

class ToggleBookmarkUseCase @Inject constructor(private val repository: ProductRepository) {
    suspend operator fun invoke(id: Int): Boolean = repository.toggleBookmark(id)
}

class RestockProductUseCase @Inject constructor(private val repository: ProductRepository) {
    suspend operator fun invoke(id: Int, units: Int = DEFAULT_RESTOCK_UNITS): Result<Int> =
        repository.restock(id, units)

    companion object {
        const val DEFAULT_RESTOCK_UNITS = 25
    }
}
