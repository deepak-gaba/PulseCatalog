package com.pulsecatalog.domain.usecase;

import com.pulsecatalog.domain.repository.DiagnosticsRepository;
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
public final class RunHealthCheckUseCase_Factory implements Factory<RunHealthCheckUseCase> {
  private final Provider<DiagnosticsRepository> repositoryProvider;

  public RunHealthCheckUseCase_Factory(Provider<DiagnosticsRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public RunHealthCheckUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static RunHealthCheckUseCase_Factory create(
      Provider<DiagnosticsRepository> repositoryProvider) {
    return new RunHealthCheckUseCase_Factory(repositoryProvider);
  }

  public static RunHealthCheckUseCase newInstance(DiagnosticsRepository repository) {
    return new RunHealthCheckUseCase(repository);
  }
}
