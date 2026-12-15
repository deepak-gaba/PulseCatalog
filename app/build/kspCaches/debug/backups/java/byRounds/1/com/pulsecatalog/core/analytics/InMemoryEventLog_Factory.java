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
public final class InMemoryEventLog_Factory implements Factory<InMemoryEventLog> {
  @Override
  public InMemoryEventLog get() {
    return newInstance();
  }

  public static InMemoryEventLog_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static InMemoryEventLog newInstance() {
    return new InMemoryEventLog();
  }

  private static final class InstanceHolder {
    static final InMemoryEventLog_Factory INSTANCE = new InMemoryEventLog_Factory();
  }
}
