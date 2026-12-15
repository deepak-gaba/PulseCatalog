package com.pulsecatalog.data.repository

import com.pulsecatalog.core.analytics.AnalyticsTracker
import com.pulsecatalog.core.analytics.track
import com.pulsecatalog.core.common.suspendRunCatching
import com.pulsecatalog.data.local.dao.BookmarkDao
import com.pulsecatalog.data.local.dao.ProductDao
import com.pulsecatalog.data.mapper.toDomain
import com.pulsecatalog.data.mapper.toEntity
import com.pulsecatalog.data.remote.ProductApi
import com.pulsecatalog.domain.model.Product
import com.pulsecatalog.domain.repository.ProductRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import javax.inject.Inject

/**
 * Room is the single source of truth: reads always come from the cache, and network results are
 * written into it, so the UI keeps working offline and updates reactively after each refresh.
 */
class OfflineFirstProductRepository @Inject constructor(
    private val api: ProductApi,
    private val productDao: ProductDao,
    private val bookmarkDao: BookmarkDao,
    private val analytics: AnalyticsTracker,
) : ProductRepository {

    override fun observeProducts(query: String, category: String?): Flow<List<Product>> =
        productDao.observe(query.trim(), category).map { list -> list.map { it.toDomain() } }

    override fun observeCategories(): Flow<List<String>> = productDao.observeCategories()

    override suspend fun refreshProducts(query: String): Result<Int> {
        val trimmed = query.trim()
        return suspendRunCatching {
            val page = if (trimmed.isEmpty()) api.getProducts(PAGE_SIZE) else api.searchProducts(trimmed, PAGE_SIZE)
            val now = System.currentTimeMillis()
            productDao.upsertFromRemote(page.products.map { it.toEntity(now) })
            page.products.size
        }.onSuccess {
            analytics.track("catalog_synced", "query" to trimmed, "count" to it)
        }.onFailure {
            analytics.track("catalog_sync_failed", "query" to trimmed, "error" to it.javaClass.simpleName)
        }
    }

    override fun observeProduct(id: Int): Flow<Product?> =
        productDao.observeById(id).map { it?.toDomain() }.distinctUntilChanged()

    override suspend fun refreshProduct(id: Int): Result<Unit> = suspendRunCatching {
        productDao.upsertFromRemote(listOf(api.getProduct(id).toEntity(System.currentTimeMillis())))
    }.onFailure {
        analytics.track("product_sync_failed", "id" to id, "error" to it.javaClass.simpleName)
    }

    override fun observeIsBookmarked(id: Int): Flow<Boolean> = bookmarkDao.observeIsBookmarked(id)

    override suspend fun toggleBookmark(id: Int): Boolean =
        bookmarkDao.toggle(id, System.currentTimeMillis()).also { bookmarked ->
            analytics.track("bookmark_toggled", "id" to id, "bookmarked" to bookmarked)
        }

    override suspend fun restock(id: Int, units: Int): Result<Int> = suspendRunCatching {
        require(units > 0) { "units must be positive" }
        delay(SIMULATED_SUPPLIER_LATENCY_MS)
        checkNotNull(productDao.restock(id, units)) { "Product $id is not cached" }
    }.onSuccess {
        analytics.track("product_restocked", "id" to id, "units" to units, "stock" to it)
    }

    private companion object {
        const val PAGE_SIZE = 100
        const val SIMULATED_SUPPLIER_LATENCY_MS = 600L
    }
}
