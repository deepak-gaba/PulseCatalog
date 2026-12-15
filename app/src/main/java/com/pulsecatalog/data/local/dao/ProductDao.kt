package com.pulsecatalog.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Upsert
import com.pulsecatalog.data.local.entity.LocalRestock
import com.pulsecatalog.data.local.entity.ProductEntity
import kotlinx.coroutines.flow.Flow

@Dao
abstract class ProductDao {

    @Query(
        """
        SELECT * FROM products
        WHERE (:query = '' OR title LIKE '%' || :query || '%' OR brand LIKE '%' || :query || '%'
               OR category LIKE '%' || :query || '%' OR description LIKE '%' || :query || '%')
          AND (:category IS NULL OR category = :category)
        ORDER BY id
        """,
    )
    abstract fun observe(query: String, category: String?): Flow<List<ProductEntity>>

    @Query("SELECT DISTINCT category FROM products ORDER BY category")
    abstract fun observeCategories(): Flow<List<String>>

    @Query("SELECT * FROM products WHERE id = :id")
    abstract fun observeById(id: Int): Flow<ProductEntity?>

    @Query("SELECT COUNT(*) FROM products")
    abstract fun observeCount(): Flow<Int>

    @Upsert
    protected abstract suspend fun upsert(products: List<ProductEntity>)

    @Query("SELECT id, restockedUnits FROM products WHERE id IN (:ids) AND restockedUnits > 0")
    protected abstract suspend fun localRestocks(ids: List<Int>): List<LocalRestock>

    /** Writes server data while keeping local-only restocks, which the server never sees. */
    @Transaction
    open suspend fun upsertFromRemote(products: List<ProductEntity>) {
        val restocked = localRestocks(products.map { it.id }).associate { it.id to it.restockedUnits }
        upsert(products.map { it.copy(restockedUnits = restocked[it.id] ?: 0) })
    }

    @Query("UPDATE products SET restockedUnits = restockedUnits + :units WHERE id = :id")
    protected abstract suspend fun addRestock(id: Int, units: Int): Int

    @Query("SELECT stock + restockedUnits FROM products WHERE id = :id")
    protected abstract suspend fun effectiveStock(id: Int): Int?

    /** Returns the new effective stock, or null when the product is not cached. */
    @Transaction
    open suspend fun restock(id: Int, units: Int): Int? = if (addRestock(id, units) > 0) effectiveStock(id) else null
}
