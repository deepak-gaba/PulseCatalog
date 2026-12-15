package com.pulsecatalog.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(tableName = "products", indices = [Index("category")])
data class ProductEntity(
    @PrimaryKey val id: Int,
    val title: String,
    val description: String,
    val category: String,
    val brand: String?,
    val price: Double,
    val discountPercentage: Double,
    val rating: Double,
    /** Stock as reported by the server. */
    val stock: Int,
    val availabilityStatus: String?,
    val thumbnail: String,
    val images: List<String>,
    val cachedAtMillis: Long,
    /** Local-only units from simulated restocks; preserved across server syncs. */
    val restockedUnits: Int = 0,
)

data class LocalRestock(
    val id: Int,
    val restockedUnits: Int,
)

/** Kept in its own table so cache refreshes and clears never drop user bookmarks. */
@Entity(tableName = "bookmarks")
data class BookmarkEntity(
    @PrimaryKey val productId: Int,
    val createdAtMillis: Long,
)
