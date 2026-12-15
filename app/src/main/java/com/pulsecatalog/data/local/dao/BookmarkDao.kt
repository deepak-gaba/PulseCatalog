package com.pulsecatalog.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.pulsecatalog.data.local.entity.BookmarkEntity
import kotlinx.coroutines.flow.Flow

@Dao
abstract class BookmarkDao {

    @Query("SELECT EXISTS(SELECT 1 FROM bookmarks WHERE productId = :id)")
    abstract fun observeIsBookmarked(id: Int): Flow<Boolean>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    protected abstract suspend fun insert(bookmark: BookmarkEntity)

    @Query("DELETE FROM bookmarks WHERE productId = :id")
    protected abstract suspend fun delete(id: Int): Int

    /** Atomically flips the bookmark and returns the new state. */
    @Transaction
    open suspend fun toggle(id: Int, nowMillis: Long): Boolean {
        if (delete(id) > 0) return false
        insert(BookmarkEntity(productId = id, createdAtMillis = nowMillis))
        return true
    }
}
