package com.pulsecatalog.core.network;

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
public final class FailureSimulationInterceptor_Factory implements Factory<FailureSimulationInterceptor> {
  private final Provider<NetworkFailureSimulator> simulatorProvider;

  public FailureSimulationInterceptor_Factory(Provider<NetworkFailureSimulator> simulatorProvider) {
    this.simulatorProvider = simulatorProvider;
  }

  @Override
  public FailureSimulationInterceptor get() {
    return newInstance(simulatorProvider.get());
  }

  public static FailureSimulationInterceptor_Factory create(
      Provider<NetworkFailureSimulator> simulatorProvider) {
    return new FailureSimulationInterceptor_Factory(simulatorProvider);
  }

  public static FailureSimulationInterceptor newInstance(NetworkFailureSimulator simulator) {
    return new FailureSimulationInterceptor(simulator);
  }
}
