package com.pulsecatalog.di;

import com.pulsecatalog.core.analytics.AnalyticsTracker;
import com.pulsecatalog.core.network.FailureSimulationInterceptor;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import okhttp3.OkHttpClient;

@ScopeMetadata("javax.inject.Singleton")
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
public final class NetworkModule_ProvideOkHttpClientFactory implements Factory<OkHttpClient> {
  private final Provider<FailureSimulationInterceptor> failureSimulationProvider;

  private final Provider<AnalyticsTracker> analyticsProvider;

  public NetworkModule_ProvideOkHttpClientFactory(
      Provider<FailureSimulationInterceptor> failureSimulationProvider,
      Provider<AnalyticsTracker> analyticsProvider) {
    this.failureSimulationProvider = failureSimulationProvider;
    this.analyticsProvider = analyticsProvider;
  }

  @Override
  public OkHttpClient get() {
    return provideOkHttpClient(failureSimulationProvider.get(), analyticsProvider.get());
  }

  public static NetworkModule_ProvideOkHttpClientFactory create(
      Provider<FailureSimulationInterceptor> failureSimulationProvider,
      Provider<AnalyticsTracker> analyticsProvider) {
    return new NetworkModule_ProvideOkHttpClientFactory(failureSimulationProvider, analyticsProvider);
  }

  public static OkHttpClient provideOkHttpClient(FailureSimulationInterceptor failureSimulation,
      AnalyticsTracker analytics) {
    return Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideOkHttpClient(failureSimulation, analytics));
  }
}
