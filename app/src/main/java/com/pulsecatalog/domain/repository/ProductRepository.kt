package com.pulsecatalog.domain.repository

import com.pulsecatalog.domain.model.Product
import kotlinx.coroutines.flow.Flow

/** Offline-first product source: observe from the local cache, refresh from the network. */
interface ProductRepository {
    fun observeProducts(query: String, category: String?): Flow<List<Product>>

    fun observeCategories(): Flow<List<String>>

    /** Fetches products (all, or matching [query]) into the cache. Returns the number fetched. */
    suspend fun refreshProducts(query: String): Result<Int>

    fun observeProduct(id: Int): Flow<Product?>

    suspend fun refreshProduct(id: Int): Result<Unit>

    fun observeIsBookmarked(id: Int): Flow<Boolean>

    /** Returns the new bookmark state. */
    suspend fun toggleBookmark(id: Int): Boolean

    /** Simulates a supplier restock. Returns the updated stock level. */
    suspend fun restock(id: Int, units: Int): Result<Int>
}
