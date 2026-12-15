package com.pulsecatalog.di

import com.pulsecatalog.core.analytics.AnalyticsTracker
import com.pulsecatalog.core.analytics.CompositeAnalyticsTracker
import com.pulsecatalog.core.analytics.InMemoryEventLog
import com.pulsecatalog.core.analytics.VendorAnalyticsAdapter
import com.pulsecatalog.core.network.ConnectivityNetworkMonitor
import com.pulsecatalog.core.network.NetworkMonitor
import com.pulsecatalog.data.repository.DefaultDiagnosticsRepository
import com.pulsecatalog.data.repository.OfflineFirstProductRepository
import com.pulsecatalog.domain.repository.DiagnosticsRepository
import com.pulsecatalog.domain.repository.ProductRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dagger.multibindings.IntoSet
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
interface BindingsModule {

    @Binds
    @Singleton
    fun bindProductRepository(impl: OfflineFirstProductRepository): ProductRepository

    @Binds
    @Singleton
    fun bindDiagnosticsRepository(impl: DefaultDiagnosticsRepository): DiagnosticsRepository

    @Binds
    @Singleton
    fun bindNetworkMonitor(impl: ConnectivityNetworkMonitor): NetworkMonitor

    @Binds
    @Singleton
    fun bindAnalyticsTracker(impl: CompositeAnalyticsTracker): AnalyticsTracker

    /** Add another analytics backend by contributing one more @IntoSet binding. */
    @Binds
    @IntoSet
    fun bindEventLogTracker(impl: InMemoryEventLog): AnalyticsTracker

    @Binds
    @IntoSet
    fun bindVendorTracker(impl: VendorAnalyticsAdapter): AnalyticsTracker
}
