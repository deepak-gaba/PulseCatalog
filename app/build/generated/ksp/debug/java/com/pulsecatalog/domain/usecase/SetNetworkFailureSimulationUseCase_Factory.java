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
public final class SetNetworkFailureSimulationUseCase_Factory implements Factory<SetNetworkFailureSimulationUseCase> {
  private final Provider<DiagnosticsRepository> repositoryProvider;

  public SetNetworkFailureSimulationUseCase_Factory(
      Provider<DiagnosticsRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public SetNetworkFailureSimulationUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static SetNetworkFailureSimulationUseCase_Factory create(
      Provider<DiagnosticsRepository> repositoryProvider) {
    return new SetNetworkFailureSimulationUseCase_Factory(repositoryProvider);
  }

  public static SetNetworkFailureSimulationUseCase newInstance(DiagnosticsRepository repository) {
    return new SetNetworkFailureSimulationUseCase(repository);
  }
}
