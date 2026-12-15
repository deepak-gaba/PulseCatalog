package com.pulsecatalog.di;

import com.pulsecatalog.core.legacy.RxHealthService;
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
public final class NetworkModule_ProvideRxHealthServiceFactory implements Factory<RxHealthService> {
  private final Provider<OkHttpClient> clientProvider;

  public NetworkModule_ProvideRxHealthServiceFactory(Provider<OkHttpClient> clientProvider) {
    this.clientProvider = clientProvider;
  }

  @Override
  public RxHealthService get() {
    return provideRxHealthService(clientProvider.get());
  }

  public static NetworkModule_ProvideRxHealthServiceFactory create(
      Provider<OkHttpClient> clientProvider) {
    return new NetworkModule_ProvideRxHealthServiceFactory(clientProvider);
  }

  public static RxHealthService provideRxHealthService(OkHttpClient client) {
    return Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideRxHealthService(client));
  }
}
