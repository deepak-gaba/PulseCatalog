package com.pulsecatalog.feature.diagnostics;

import com.pulsecatalog.domain.usecase.ObserveDiagnosticsUseCase;
import com.pulsecatalog.domain.usecase.RunHealthCheckUseCase;
import com.pulsecatalog.domain.usecase.SetNetworkFailureSimulationUseCase;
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
public final class DiagnosticsViewModel_Factory implements Factory<DiagnosticsViewModel> {
  private final Provider<ObserveDiagnosticsUseCase> observeDiagnosticsProvider;

  private final Provider<SetNetworkFailureSimulationUseCase> setNetworkFailureSimulationProvider;

  private final Provider<RunHealthCheckUseCase> runHealthCheckProvider;

  public DiagnosticsViewModel_Factory(
      Provider<ObserveDiagnosticsUseCase> observeDiagnosticsProvider,
      Provider<SetNetworkFailureSimulationUseCase> setNetworkFailureSimulationProvider,
      Provider<RunHealthCheckUseCase> runHealthCheckProvider) {
    this.observeDiagnosticsProvider = observeDiagnosticsProvider;
    this.setNetworkFailureSimulationProvider = setNetworkFailureSimulationProvider;
    this.runHealthCheckProvider = runHealthCheckProvider;
  }

  @Override
  public DiagnosticsViewModel get() {
    return newInstance(observeDiagnosticsProvider.get(), setNetworkFailureSimulationProvider.get(), runHealthCheckProvider.get());
  }

  public static DiagnosticsViewModel_Factory create(
      Provider<ObserveDiagnosticsUseCase> observeDiagnosticsProvider,
      Provider<SetNetworkFailureSimulationUseCase> setNetworkFailureSimulationProvider,
      Provider<RunHealthCheckUseCase> runHealthCheckProvider) {
    return new DiagnosticsViewModel_Factory(observeDiagnosticsProvider, setNetworkFailureSimulationProvider, runHealthCheckProvider);
  }

  public static DiagnosticsViewModel newInstance(ObserveDiagnosticsUseCase observeDiagnostics,
      SetNetworkFailureSimulationUseCase setNetworkFailureSimulation,
      RunHealthCheckUseCase runHealthCheck) {
    return new DiagnosticsViewModel(observeDiagnostics, setNetworkFailureSimulation, runHealthCheck);
  }
}
