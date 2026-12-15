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
public final class ObserveDiagnosticsUseCase_Factory implements Factory<ObserveDiagnosticsUseCase> {
  private final Provider<DiagnosticsRepository> repositoryProvider;

  public ObserveDiagnosticsUseCase_Factory(Provider<DiagnosticsRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public ObserveDiagnosticsUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static ObserveDiagnosticsUseCase_Factory create(
      Provider<DiagnosticsRepository> repositoryProvider) {
    return new ObserveDiagnosticsUseCase_Factory(repositoryProvider);
  }

  public static ObserveDiagnosticsUseCase newInstance(DiagnosticsRepository repository) {
    return new ObserveDiagnosticsUseCase(repository);
  }
}
