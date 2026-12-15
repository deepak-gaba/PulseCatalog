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
public final class ObserveCatalogUseCase_Factory implements Factory<ObserveCatalogUseCase> {
  private final Provider<ProductRepository> repositoryProvider;

  public ObserveCatalogUseCase_Factory(Provider<ProductRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public ObserveCatalogUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static ObserveCatalogUseCase_Factory create(
      Provider<ProductRepository> repositoryProvider) {
    return new ObserveCatalogUseCase_Factory(repositoryProvider);
  }

  public static ObserveCatalogUseCase newInstance(ProductRepository repository) {
    return new ObserveCatalogUseCase(repository);
  }
}
