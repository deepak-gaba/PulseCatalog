package com.pulsecatalog.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverter
import androidx.room.TypeConverters
import com.pulsecatalog.data.local.dao.BookmarkDao
import com.pulsecatalog.data.local.dao.ProductDao
import com.pulsecatalog.data.local.entity.BookmarkEntity
import com.pulsecatalog.data.local.entity.ProductEntity
import kotlinx.serialization.json.Json

@Database(entities = [ProductEntity::class, BookmarkEntity::class], version = 1, exportSchema = true)
@TypeConverters(Converters::class)
abstract class PulseDatabase : RoomDatabase() {
    abstract fun productDao(): ProductDao

    abstract fun bookmarkDao(): BookmarkDao

    companion object {
        const val NAME = "pulse_catalog.db"
    }
}

internal class Converters {
    @TypeConverter
    fun fromStringList(value: List<String>): String = Json.encodeToString(value)

    @TypeConverter
    fun toStringList(value: String): List<String> = Json.decodeFromString(value)
}
