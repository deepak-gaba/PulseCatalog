package com.pulsecatalog.core.analytics;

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
public final class VendorAnalyticsAdapter_Factory implements Factory<VendorAnalyticsAdapter> {
  private final Provider<MockVendorAnalyticsSdk> sdkProvider;

  public VendorAnalyticsAdapter_Factory(Provider<MockVendorAnalyticsSdk> sdkProvider) {
    this.sdkProvider = sdkProvider;
  }

  @Override
  public VendorAnalyticsAdapter get() {
    return newInstance(sdkProvider.get());
  }

  public static VendorAnalyticsAdapter_Factory create(
      Provider<MockVendorAnalyticsSdk> sdkProvider) {
    return new VendorAnalyticsAdapter_Factory(sdkProvider);
  }

  public static VendorAnalyticsAdapter newInstance(MockVendorAnalyticsSdk sdk) {
    return new VendorAnalyticsAdapter(sdk);
  }
}
