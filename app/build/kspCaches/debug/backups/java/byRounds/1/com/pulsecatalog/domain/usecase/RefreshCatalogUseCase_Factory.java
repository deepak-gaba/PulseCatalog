package com.pulsecatalog.domain.usecase;

import com.pulsecatalog.domain.repository.ProductRepository;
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
public final class RefreshCatalogUseCase_Factory implements Factory<RefreshCatalogUseCase> {
  private final Provider<ProductRepository> repositoryProvider;

  public RefreshCatalogUseCase_Factory(Provider<ProductRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public RefreshCatalogUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static RefreshCatalogUseCase_Factory create(
      Provider<ProductRepository> repositoryProvider) {
    return new RefreshCatalogUseCase_Factory(repositoryProvider);
  }

  public static RefreshCatalogUseCase newInstance(ProductRepository repository) {
    return new RefreshCatalogUseCase(repository);
  }
}
