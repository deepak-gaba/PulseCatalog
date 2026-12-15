package com.pulsecatalog.core.network;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class NetworkFailureSimulator_Factory implements Factory<NetworkFailureSimulator> {
  @Override
  public NetworkFailureSimulator get() {
    return newInstance();
  }

  public static NetworkFailureSimulator_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static NetworkFailureSimulator newInstance() {
    return new NetworkFailureSimulator();
  }

  private static final class InstanceHolder {
    static final NetworkFailureSimulator_Factory INSTANCE = new NetworkFailureSimulator_Factory();
  }
}
