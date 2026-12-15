package com.pulsecatalog.feature.catalog;

import com.pulsecatalog.core.analytics.AnalyticsTracker;
import com.pulsecatalog.core.network.NetworkMonitor;
import com.pulsecatalog.domain.usecase.ObserveCatalogUseCase;
import com.pulsecatalog.domain.usecase.ObserveCategoriesUseCase;
import com.pulsecatalog.domain.usecase.RefreshCatalogUseCase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class CatalogViewModel_Factory implements Factory<CatalogViewModel> {
  private final Provider<ObserveCatalogUseCase> observeCatalogProvider;

  private final Provider<ObserveCategoriesUseCase> observeCategoriesProvider;

  private final Provider<RefreshCatalogUseCase> refreshCatalogProvider;

  private final Provider<NetworkMonitor> networkMonitorProvider;

  private final Provider<AnalyticsTracker> analyticsProvider;

  public CatalogViewModel_Factory(Provider<ObserveCatalogUseCase> observeCatalogProvider,
      Provider<ObserveCategoriesUseCase> observeCategoriesProvider,
      Provider<RefreshCatalogUseCase> refreshCatalogProvider,
      Provider<NetworkMonitor> networkMonitorProvider,
      Provider<AnalyticsTracker> analyticsProvider) {
    this.observeCatalogProvider = observeCatalogProvider;
    this.observeCategoriesProvider = observeCategoriesProvider;
    this.refreshCatalogProvider = refreshCatalogProvider;
    this.networkMonitorProvider = networkMonitorProvider;
    this.analyticsProvider = analyticsProvider;
  }

  @Override
  public CatalogViewModel get() {
    return newInstance(observeCatalogProvider.get(), observeCategoriesProvider.get(), refreshCatalogProvider.get(), networkMonitorProvider.get(), analyticsProvider.get());
  }

  public static CatalogViewModel_Factory create(
      Provider<ObserveCatalogUseCase> observeCatalogProvider,
      Provider<ObserveCategoriesUseCase> observeCategoriesProvider,
      Provider<RefreshCatalogUseCase> refreshCatalogProvider,
      Provider<NetworkMonitor> networkMonitorProvider,
      Provider<AnalyticsTracker> analyticsProvider) {
    return new CatalogViewModel_Factory(observeCatalogProvider, observeCategoriesProvider, refreshCatalogProvider, networkMonitorProvider, analyticsProvider);
  }

  public static CatalogViewModel newInstance(ObserveCatalogUseCase observeCatalog,
      ObserveCategoriesUseCase observeCategories, RefreshCatalogUseCase refreshCatalog,
      NetworkMonitor networkMonitor, AnalyticsTracker analytics) {
    return new CatalogViewModel(observeCatalog, observeCategories, refreshCatalog, networkMonitor, analytics);
  }
}
