package com.pulsecatalog.core.analytics;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import java.util.Set;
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
public final class CompositeAnalyticsTracker_Factory implements Factory<CompositeAnalyticsTracker> {
  private final Provider<Set<AnalyticsTracker>> trackersProvider;

  public CompositeAnalyticsTracker_Factory(Provider<Set<AnalyticsTracker>> trackersProvider) {
    this.trackersProvider = trackersProvider;
  }

  @Override
  public CompositeAnalyticsTracker get() {
    return newInstance(trackersProvider.get());
  }

  public static CompositeAnalyticsTracker_Factory create(
      Provider<Set<AnalyticsTracker>> trackersProvider) {
    return new CompositeAnalyticsTracker_Factory(trackersProvider);
  }

  public static CompositeAnalyticsTracker newInstance(Set<AnalyticsTracker> trackers) {
    return new CompositeAnalyticsTracker(trackers);
  }
}
