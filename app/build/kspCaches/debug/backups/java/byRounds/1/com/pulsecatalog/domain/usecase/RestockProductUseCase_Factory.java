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
public final class RestockProductUseCase_Factory implements Factory<RestockProductUseCase> {
  private final Provider<ProductRepository> repositoryProvider;

  public RestockProductUseCase_Factory(Provider<ProductRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public RestockProductUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static RestockProductUseCase_Factory create(
      Provider<ProductRepository> repositoryProvider) {
    return new RestockProductUseCase_Factory(repositoryProvider);
  }

  public static RestockProductUseCase newInstance(ProductRepository repository) {
    return new RestockProductUseCase(repository);
  }
}
