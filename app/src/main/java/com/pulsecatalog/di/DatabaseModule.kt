package com.pulsecatalog.di

import android.content.Context
import androidx.room.Room
import com.pulsecatalog.data.local.PulseDatabase
import com.pulsecatalog.data.local.dao.BookmarkDao
import com.pulsecatalog.data.local.dao.ProductDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): PulseDatabase =
        Room.databaseBuilder(context, PulseDatabase::class.java, PulseDatabase.NAME).build()

    @Provides
    fun provideProductDao(database: PulseDatabase): ProductDao = database.productDao()

    @Provides
    fun provideBookmarkDao(database: PulseDatabase): BookmarkDao = database.bookmarkDao()
}
