package com.pulsecatalog.domain.usecase

import com.pulsecatalog.domain.model.Product
import com.pulsecatalog.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveCatalogUseCase @Inject constructor(private val repository: ProductRepository) {
    operator fun invoke(query: String, category: String?): Flow<List<Product>> =
        repository.observeProducts(query, category)
}

class ObserveCategoriesUseCase @Inject constructor(private val repository: ProductRepository) {
    operator fun invoke(): Flow<List<String>> = repository.observeCategories()
}

class RefreshCatalogUseCase @Inject constructor(private val repository: ProductRepository) {
    suspend operator fun invoke(query: String): Result<Int> = repository.refreshProducts(query)
}
