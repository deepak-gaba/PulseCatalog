package com.pulsecatalog.core.analytics;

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
public final class MockVendorAnalyticsSdk_Factory implements Factory<MockVendorAnalyticsSdk> {
  @Override
  public MockVendorAnalyticsSdk get() {
    return newInstance();
  }

  public static MockVendorAnalyticsSdk_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static MockVendorAnalyticsSdk newInstance() {
    return new MockVendorAnalyticsSdk();
  }

  private static final class InstanceHolder {
    static final MockVendorAnalyticsSdk_Factory INSTANCE = new MockVendorAnalyticsSdk_Factory();
  }
}
