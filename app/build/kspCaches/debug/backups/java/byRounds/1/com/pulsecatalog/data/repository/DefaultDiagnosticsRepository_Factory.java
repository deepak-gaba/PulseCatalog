package com.pulsecatalog.data.repository;

import com.pulsecatalog.core.analytics.AnalyticsTracker;
import com.pulsecatalog.core.analytics.InMemoryEventLog;
import com.pulsecatalog.core.legacy.RxHealthService;
import com.pulsecatalog.core.network.NetworkFailureSimulator;
import com.pulsecatalog.data.local.dao.ProductDao;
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
public final class DefaultDiagnosticsRepository_Factory implements Factory<DefaultDiagnosticsRepository> {
  private final Provider<ProductDao> productDaoProvider;

  private final Provider<InMemoryEventLog> eventLogProvider;

  private final Provider<NetworkFailureSimulator> failureSimulatorProvider;

  private final Provider<RxHealthService> healthServiceProvider;

  private final Provider<AnalyticsTracker> analyticsProvider;

  public DefaultDiagnosticsRepository_Factory(Provider<ProductDao> productDaoProvider,
      Provider<InMemoryEventLog> eventLogProvider,
      Provider<NetworkFailureSimulator> failureSimulatorProvider,
      Provider<RxHealthService> healthServiceProvider,
      Provider<AnalyticsTracker> analyticsProvider) {
    this.productDaoProvider = productDaoProvider;
    this.eventLogProvider = eventLogProvider;
    this.failureSimulatorProvider = failureSimulatorProvider;
    this.healthServiceProvider = healthServiceProvider;
    this.analyticsProvider = analyticsProvider;
  }

  @Override
  public DefaultDiagnosticsRepository get() {
    return newInstance(productDaoProvider.get(), eventLogProvider.get(), failureSimulatorProvider.get(), healthServiceProvider.get(), analyticsProvider.get());
  }

  public static DefaultDiagnosticsRepository_Factory create(Provider<ProductDao> productDaoProvider,
      Provider<InMemoryEventLog> eventLogProvider,
      Provider<NetworkFailureSimulator> failureSimulatorProvider,
      Provider<RxHealthService> healthServiceProvider,
      Provider<AnalyticsTracker> analyticsProvider) {
    return new DefaultDiagnosticsRepository_Factory(productDaoProvider, eventLogProvider, failureSimulatorProvider, healthServiceProvider, analyticsProvider);
  }

  public static DefaultDiagnosticsRepository newInstance(ProductDao productDao,
      InMemoryEventLog eventLog, NetworkFailureSimulator failureSimulator,
      RxHealthService healthService, AnalyticsTracker analytics) {
    return new DefaultDiagnosticsRepository(productDao, eventLog, failureSimulator, healthService, analytics);
  }
}
