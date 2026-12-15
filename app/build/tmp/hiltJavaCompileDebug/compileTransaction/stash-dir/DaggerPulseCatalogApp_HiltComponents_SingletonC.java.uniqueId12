package com.pulsecatalog;

import android.app.Activity;
import android.app.Service;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.pulsecatalog.core.analytics.AnalyticsTracker;
import com.pulsecatalog.core.analytics.CompositeAnalyticsTracker;
import com.pulsecatalog.core.analytics.InMemoryEventLog;
import com.pulsecatalog.core.analytics.MockVendorAnalyticsSdk;
import com.pulsecatalog.core.analytics.VendorAnalyticsAdapter;
import com.pulsecatalog.core.legacy.RxHealthService;
import com.pulsecatalog.core.network.ConnectivityNetworkMonitor;
import com.pulsecatalog.core.network.FailureSimulationInterceptor;
import com.pulsecatalog.core.network.NetworkFailureSimulator;
import com.pulsecatalog.core.network.NetworkMonitor;
import com.pulsecatalog.data.local.PulseDatabase;
import com.pulsecatalog.data.local.dao.BookmarkDao;
import com.pulsecatalog.data.local.dao.ProductDao;
import com.pulsecatalog.data.remote.ProductApi;
import com.pulsecatalog.data.repository.DefaultDiagnosticsRepository;
import com.pulsecatalog.data.repository.OfflineFirstProductRepository;
import com.pulsecatalog.di.DatabaseModule_ProvideBookmarkDaoFactory;
import com.pulsecatalog.di.DatabaseModule_ProvideDatabaseFactory;
import com.pulsecatalog.di.DatabaseModule_ProvideProductDaoFactory;
import com.pulsecatalog.di.NetworkModule_ProvideJsonFactory;
import com.pulsecatalog.di.NetworkModule_ProvideOkHttpClientFactory;
import com.pulsecatalog.di.NetworkModule_ProvideProductApiFactory;
import com.pulsecatalog.di.NetworkModule_ProvideRetrofitFactory;
import com.pulsecatalog.di.NetworkModule_ProvideRxHealthServiceFactory;
import com.pulsecatalog.domain.repository.DiagnosticsRepository;
import com.pulsecatalog.domain.repository.ProductRepository;
import com.pulsecatalog.domain.usecase.ObserveCatalogUseCase;
import com.pulsecatalog.domain.usecase.ObserveCategoriesUseCase;
import com.pulsecatalog.domain.usecase.ObserveDiagnosticsUseCase;
import com.pulsecatalog.domain.usecase.ObserveProductDetailUseCase;
import com.pulsecatalog.domain.usecase.RefreshCatalogUseCase;
import com.pulsecatalog.domain.usecase.RefreshProductUseCase;
import com.pulsecatalog.domain.usecase.RestockProductUseCase;
import com.pulsecatalog.domain.usecase.RunHealthCheckUseCase;
import com.pulsecatalog.domain.usecase.SetNetworkFailureSimulationUseCase;
import com.pulsecatalog.domain.usecase.ToggleBookmarkUseCase;
import com.pulsecatalog.feature.catalog.CatalogViewModel;
import com.pulsecatalog.feature.catalog.CatalogViewModel_HiltModules;
import com.pulsecatalog.feature.catalog.CatalogViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.pulsecatalog.feature.catalog.CatalogViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.pulsecatalog.feature.detail.ProductDetailViewModel;
import com.pulsecatalog.feature.detail.ProductDetailViewModel_HiltModules;
import com.pulsecatalog.feature.detail.ProductDetailViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.pulsecatalog.feature.detail.ProductDetailViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.pulsecatalog.feature.diagnostics.DiagnosticsViewModel;
import com.pulsecatalog.feature.diagnostics.DiagnosticsViewModel_HiltModules;
import com.pulsecatalog.feature.diagnostics.DiagnosticsViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.pulsecatalog.feature.diagnostics.DiagnosticsViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories_InternalFactoryFactory_Factory;
import dagger.hilt.android.internal.managers.ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideContextFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.LazyClassKeyMap;
import dagger.internal.MapBuilder;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.SetBuilder;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;
import kotlinx.serialization.json.Json;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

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
public final class DaggerPulseCatalogApp_HiltComponents_SingletonC {
  private DaggerPulseCatalogApp_HiltComponents_SingletonC() {
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private ApplicationContextModule applicationContextModule;

    private Builder() {
    }

    public Builder applicationContextModule(ApplicationContextModule applicationContextModule) {
      this.applicationContextModule = Preconditions.checkNotNull(applicationContextModule);
      return this;
    }

    public PulseCatalogApp_HiltComponents.SingletonC build() {
      Preconditions.checkBuilderRequirement(applicationContextModule, ApplicationContextModule.class);
      return new SingletonCImpl(applicationContextModule);
    }
  }

  private static final class ActivityRetainedCBuilder implements PulseCatalogApp_HiltComponents.ActivityRetainedC.Builder {
    private final SingletonCImpl singletonCImpl;

    private SavedStateHandleHolder savedStateHandleHolder;

    private ActivityRetainedCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ActivityRetainedCBuilder savedStateHandleHolder(
        SavedStateHandleHolder savedStateHandleHolder) {
      this.savedStateHandleHolder = Preconditions.checkNotNull(savedStateHandleHolder);
      return this;
    }

    @Override
    public PulseCatalogApp_HiltComponents.ActivityRetainedC build() {
      Preconditions.checkBuilderRequirement(savedStateHandleHolder, SavedStateHandleHolder.class);
      return new ActivityRetainedCImpl(singletonCImpl, savedStateHandleHolder);
    }
  }

  private static final class ActivityCBuilder implements PulseCatalogApp_HiltComponents.ActivityC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private Activity activity;

    private ActivityCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ActivityCBuilder activity(Activity activity) {
      this.activity = Preconditions.checkNotNull(activity);
      return this;
    }

    @Override
    public PulseCatalogApp_HiltComponents.ActivityC build() {
      Preconditions.checkBuilderRequirement(activity, Activity.class);
      return new ActivityCImpl(singletonCImpl, activityRetainedCImpl, activity);
    }
  }

  private static final class FragmentCBuilder implements PulseCatalogApp_HiltComponents.FragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private Fragment fragment;

    private FragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public FragmentCBuilder fragment(Fragment fragment) {
      this.fragment = Preconditions.checkNotNull(fragment);
      return this;
    }

    @Override
    public PulseCatalogApp_HiltComponents.FragmentC build() {
      Preconditions.checkBuilderRequirement(fragment, Fragment.class);
      return new FragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragment);
    }
  }

  private static final class ViewWithFragmentCBuilder implements PulseCatalogApp_HiltComponents.ViewWithFragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private View view;

    private ViewWithFragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;
    }

    @Override
    public ViewWithFragmentCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public PulseCatalogApp_HiltComponents.ViewWithFragmentC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewWithFragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl, view);
    }
  }

  private static final class ViewCBuilder implements PulseCatalogApp_HiltComponents.ViewC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private View view;

    private ViewCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public ViewCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public PulseCatalogApp_HiltComponents.ViewC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, view);
    }
  }

  private static final class ViewModelCBuilder implements PulseCatalogApp_HiltComponents.ViewModelC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private SavedStateHandle savedStateHandle;

    private ViewModelLifecycle viewModelLifecycle;

    private ViewModelCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ViewModelCBuilder savedStateHandle(SavedStateHandle handle) {
      this.savedStateHandle = Preconditions.checkNotNull(handle);
      return this;
    }

    @Override
    public ViewModelCBuilder viewModelLifecycle(ViewModelLifecycle viewModelLifecycle) {
      this.viewModelLifecycle = Preconditions.checkNotNull(viewModelLifecycle);
      return this;
    }

    @Override
    public PulseCatalogApp_HiltComponents.ViewModelC build() {
      Preconditions.checkBuilderRequirement(savedStateHandle, SavedStateHandle.class);
      Preconditions.checkBuilderRequirement(viewModelLifecycle, ViewModelLifecycle.class);
      return new ViewModelCImpl(singletonCImpl, activityRetainedCImpl, savedStateHandle, viewModelLifecycle);
    }
  }

  private static final class ServiceCBuilder implements PulseCatalogApp_HiltComponents.ServiceC.Builder {
    private final SingletonCImpl singletonCImpl;

    private Service service;

    private ServiceCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ServiceCBuilder service(Service service) {
      this.service = Preconditions.checkNotNull(service);
      return this;
    }

    @Override
    public PulseCatalogApp_HiltComponents.ServiceC build() {
      Preconditions.checkBuilderRequirement(service, Service.class);
      return new ServiceCImpl(singletonCImpl, service);
    }
  }

  private static final class ViewWithFragmentCImpl extends PulseCatalogApp_HiltComponents.ViewWithFragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private final ViewWithFragmentCImpl viewWithFragmentCImpl = this;

    ViewWithFragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;


    }
  }

  private static final class FragmentCImpl extends PulseCatalogApp_HiltComponents.FragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl = this;

    FragmentCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl, Fragment fragmentParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return activityCImpl.getHiltInternalFactoryFactory();
    }

    @Override
    public ViewWithFragmentComponentBuilder viewWithFragmentComponentBuilder() {
      return new ViewWithFragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl);
    }
  }

  private static final class ViewCImpl extends PulseCatalogApp_HiltComponents.ViewC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final ViewCImpl viewCImpl = this;

    ViewCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }
  }

  private static final class ActivityCImpl extends PulseCatalogApp_HiltComponents.ActivityC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl = this;

    ActivityCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        Activity activityParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;


    }

    @Override
    public void injectMainActivity(MainActivity mainActivity) {
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl));
    }

    @Override
    public Map<Class<?>, Boolean> getViewModelKeys() {
      return LazyClassKeyMap.<Boolean>of(MapBuilder.<String, Boolean>newMapBuilder(3).put(CatalogViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, CatalogViewModel_HiltModules.KeyModule.provide()).put(DiagnosticsViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, DiagnosticsViewModel_HiltModules.KeyModule.provide()).put(ProductDetailViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, ProductDetailViewModel_HiltModules.KeyModule.provide()).build());
    }

    @Override
    public ViewModelComponentBuilder getViewModelComponentBuilder() {
      return new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public FragmentComponentBuilder fragmentComponentBuilder() {
      return new FragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @Override
    public ViewComponentBuilder viewComponentBuilder() {
      return new ViewCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }
  }

  private static final class ViewModelCImpl extends PulseCatalogApp_HiltComponents.ViewModelC {
    private final SavedStateHandle savedStateHandle;

    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    Provider<CatalogViewModel> catalogViewModelProvider;

    Provider<DiagnosticsViewModel> diagnosticsViewModelProvider;

    Provider<ProductDetailViewModel> productDetailViewModelProvider;

    ViewModelCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        SavedStateHandle savedStateHandleParam, ViewModelLifecycle viewModelLifecycleParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.savedStateHandle = savedStateHandleParam;
      initialize(savedStateHandleParam, viewModelLifecycleParam);

    }

    ObserveCatalogUseCase observeCatalogUseCase() {
      return new ObserveCatalogUseCase(singletonCImpl.bindProductRepositoryProvider.get());
    }

    ObserveCategoriesUseCase observeCategoriesUseCase() {
      return new ObserveCategoriesUseCase(singletonCImpl.bindProductRepositoryProvider.get());
    }

    RefreshCatalogUseCase refreshCatalogUseCase() {
      return new RefreshCatalogUseCase(singletonCImpl.bindProductRepositoryProvider.get());
    }

    ObserveDiagnosticsUseCase observeDiagnosticsUseCase() {
      return new ObserveDiagnosticsUseCase(singletonCImpl.bindDiagnosticsRepositoryProvider.get());
    }

    SetNetworkFailureSimulationUseCase setNetworkFailureSimulationUseCase() {
      return new SetNetworkFailureSimulationUseCase(singletonCImpl.bindDiagnosticsRepositoryProvider.get());
    }

    RunHealthCheckUseCase runHealthCheckUseCase() {
      return new RunHealthCheckUseCase(singletonCImpl.bindDiagnosticsRepositoryProvider.get());
    }

    ObserveProductDetailUseCase observeProductDetailUseCase() {
      return new ObserveProductDetailUseCase(singletonCImpl.bindProductRepositoryProvider.get());
    }

    RefreshProductUseCase refreshProductUseCase() {
      return new RefreshProductUseCase(singletonCImpl.bindProductRepositoryProvider.get());
    }

    ToggleBookmarkUseCase toggleBookmarkUseCase() {
      return new ToggleBookmarkUseCase(singletonCImpl.bindProductRepositoryProvider.get());
    }

    RestockProductUseCase restockProductUseCase() {
      return new RestockProductUseCase(singletonCImpl.bindProductRepositoryProvider.get());
    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandle savedStateHandleParam,
        final ViewModelLifecycle viewModelLifecycleParam) {
      this.catalogViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.diagnosticsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.productDetailViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
    }

    @Override
    public Map<Class<?>, javax.inject.Provider<ViewModel>> getHiltViewModelMap() {
      return LazyClassKeyMap.<javax.inject.Provider<ViewModel>>of(MapBuilder.<String, javax.inject.Provider<ViewModel>>newMapBuilder(3).put(CatalogViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) (catalogViewModelProvider))).put(DiagnosticsViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) (diagnosticsViewModelProvider))).put(ProductDetailViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) (productDetailViewModelProvider))).build());
    }

    @Override
    public Map<Class<?>, Object> getHiltViewModelAssistedMap() {
      return Collections.<Class<?>, Object>emptyMap();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final ViewModelCImpl viewModelCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          ViewModelCImpl viewModelCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.viewModelCImpl = viewModelCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.pulsecatalog.feature.catalog.CatalogViewModel
          return (T) new CatalogViewModel(viewModelCImpl.observeCatalogUseCase(), viewModelCImpl.observeCategoriesUseCase(), viewModelCImpl.refreshCatalogUseCase(), singletonCImpl.bindNetworkMonitorProvider.get(), singletonCImpl.bindAnalyticsTrackerProvider.get());

          case 1: // com.pulsecatalog.feature.diagnostics.DiagnosticsViewModel
          return (T) new DiagnosticsViewModel(viewModelCImpl.observeDiagnosticsUseCase(), viewModelCImpl.setNetworkFailureSimulationUseCase(), viewModelCImpl.runHealthCheckUseCase());

          case 2: // com.pulsecatalog.feature.detail.ProductDetailViewModel
          return (T) new ProductDetailViewModel(viewModelCImpl.savedStateHandle, viewModelCImpl.observeProductDetailUseCase(), viewModelCImpl.refreshProductUseCase(), viewModelCImpl.toggleBookmarkUseCase(), viewModelCImpl.restockProductUseCase(), singletonCImpl.bindAnalyticsTrackerProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends PulseCatalogApp_HiltComponents.ActivityRetainedC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl = this;

    Provider<ActivityRetainedLifecycle> provideActivityRetainedLifecycleProvider;

    ActivityRetainedCImpl(SingletonCImpl singletonCImpl,
        SavedStateHandleHolder savedStateHandleHolderParam) {
      this.singletonCImpl = singletonCImpl;

      initialize(savedStateHandleHolderParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandleHolder savedStateHandleHolderParam) {
      this.provideActivityRetainedLifecycleProvider = DoubleCheck.provider(new SwitchingProvider<ActivityRetainedLifecycle>(singletonCImpl, activityRetainedCImpl, 0));
    }

    @Override
    public ActivityComponentBuilder activityComponentBuilder() {
      return new ActivityCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public ActivityRetainedLifecycle getActivityRetainedLifecycle() {
      return provideActivityRetainedLifecycleProvider.get();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // dagger.hilt.android.ActivityRetainedLifecycle
          return (T) ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory.provideActivityRetainedLifecycle();

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ServiceCImpl extends PulseCatalogApp_HiltComponents.ServiceC {
    private final SingletonCImpl singletonCImpl;

    private final ServiceCImpl serviceCImpl = this;

    ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }
  }

  private static final class SingletonCImpl extends PulseCatalogApp_HiltComponents.SingletonC {
    private final ApplicationContextModule applicationContextModule;

    private final SingletonCImpl singletonCImpl = this;

    Provider<NetworkFailureSimulator> networkFailureSimulatorProvider;

    Provider<InMemoryEventLog> inMemoryEventLogProvider;

    Provider<MockVendorAnalyticsSdk> mockVendorAnalyticsSdkProvider;

    Provider<CompositeAnalyticsTracker> compositeAnalyticsTrackerProvider;

    Provider<AnalyticsTracker> bindAnalyticsTrackerProvider;

    Provider<OkHttpClient> provideOkHttpClientProvider;

    Provider<Json> provideJsonProvider;

    Provider<Retrofit> provideRetrofitProvider;

    Provider<ProductApi> provideProductApiProvider;

    Provider<PulseDatabase> provideDatabaseProvider;

    Provider<OfflineFirstProductRepository> offlineFirstProductRepositoryProvider;

    Provider<ProductRepository> bindProductRepositoryProvider;

    Provider<ConnectivityNetworkMonitor> connectivityNetworkMonitorProvider;

    Provider<NetworkMonitor> bindNetworkMonitorProvider;

    Provider<RxHealthService> provideRxHealthServiceProvider;

    Provider<DefaultDiagnosticsRepository> defaultDiagnosticsRepositoryProvider;

    Provider<DiagnosticsRepository> bindDiagnosticsRepositoryProvider;

    SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
      this.applicationContextModule = applicationContextModuleParam;
      initialize(applicationContextModuleParam);

    }

    FailureSimulationInterceptor failureSimulationInterceptor() {
      return new FailureSimulationInterceptor(networkFailureSimulatorProvider.get());
    }

    VendorAnalyticsAdapter vendorAnalyticsAdapter() {
      return new VendorAnalyticsAdapter(mockVendorAnalyticsSdkProvider.get());
    }

    Set<AnalyticsTracker> setOfAnalyticsTracker() {
      return SetBuilder.<AnalyticsTracker>newSetBuilder(2).add(inMemoryEventLogProvider.get()).add(vendorAnalyticsAdapter()).build();
    }

    ProductDao productDao() {
      return DatabaseModule_ProvideProductDaoFactory.provideProductDao(provideDatabaseProvider.get());
    }

    BookmarkDao bookmarkDao() {
      return DatabaseModule_ProvideBookmarkDaoFactory.provideBookmarkDao(provideDatabaseProvider.get());
    }

    @SuppressWarnings("unchecked")
    private void initialize(final ApplicationContextModule applicationContextModuleParam) {
      this.networkFailureSimulatorProvider = DoubleCheck.provider(new SwitchingProvider<NetworkFailureSimulator>(singletonCImpl, 4));
      this.inMemoryEventLogProvider = DoubleCheck.provider(new SwitchingProvider<InMemoryEventLog>(singletonCImpl, 6));
      this.mockVendorAnalyticsSdkProvider = DoubleCheck.provider(new SwitchingProvider<MockVendorAnalyticsSdk>(singletonCImpl, 7));
      this.compositeAnalyticsTrackerProvider = new SwitchingProvider<>(singletonCImpl, 5);
      this.bindAnalyticsTrackerProvider = DoubleCheck.provider((Provider) (compositeAnalyticsTrackerProvider));
      this.provideOkHttpClientProvider = DoubleCheck.provider(new SwitchingProvider<OkHttpClient>(singletonCImpl, 3));
      this.provideJsonProvider = DoubleCheck.provider(new SwitchingProvider<Json>(singletonCImpl, 8));
      this.provideRetrofitProvider = DoubleCheck.provider(new SwitchingProvider<Retrofit>(singletonCImpl, 2));
      this.provideProductApiProvider = DoubleCheck.provider(new SwitchingProvider<ProductApi>(singletonCImpl, 1));
      this.provideDatabaseProvider = DoubleCheck.provider(new SwitchingProvider<PulseDatabase>(singletonCImpl, 9));
      this.offlineFirstProductRepositoryProvider = new SwitchingProvider<>(singletonCImpl, 0);
      this.bindProductRepositoryProvider = DoubleCheck.provider((Provider) (offlineFirstProductRepositoryProvider));
      this.connectivityNetworkMonitorProvider = new SwitchingProvider<>(singletonCImpl, 10);
      this.bindNetworkMonitorProvider = DoubleCheck.provider((Provider) (connectivityNetworkMonitorProvider));
      this.provideRxHealthServiceProvider = DoubleCheck.provider(new SwitchingProvider<RxHealthService>(singletonCImpl, 12));
      this.defaultDiagnosticsRepositoryProvider = new SwitchingProvider<>(singletonCImpl, 11);
      this.bindDiagnosticsRepositoryProvider = DoubleCheck.provider((Provider) (defaultDiagnosticsRepositoryProvider));
    }

    @Override
    public void injectPulseCatalogApp(PulseCatalogApp pulseCatalogApp) {
    }

    @Override
    public Set<Boolean> getDisableFragmentGetContextFix() {
      return Collections.<Boolean>emptySet();
    }

    @Override
    public ActivityRetainedComponentBuilder retainedComponentBuilder() {
      return new ActivityRetainedCBuilder(singletonCImpl);
    }

    @Override
    public ServiceComponentBuilder serviceComponentBuilder() {
      return new ServiceCBuilder(singletonCImpl);
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.pulsecatalog.data.repository.OfflineFirstProductRepository
          return (T) new OfflineFirstProductRepository(singletonCImpl.provideProductApiProvider.get(), singletonCImpl.productDao(), singletonCImpl.bookmarkDao(), singletonCImpl.bindAnalyticsTrackerProvider.get());

          case 1: // com.pulsecatalog.data.remote.ProductApi
          return (T) NetworkModule_ProvideProductApiFactory.provideProductApi(singletonCImpl.provideRetrofitProvider.get());

          case 2: // retrofit2.Retrofit
          return (T) NetworkModule_ProvideRetrofitFactory.provideRetrofit(singletonCImpl.provideOkHttpClientProvider.get(), singletonCImpl.provideJsonProvider.get());

          case 3: // okhttp3.OkHttpClient
          return (T) NetworkModule_ProvideOkHttpClientFactory.provideOkHttpClient(singletonCImpl.failureSimulationInterceptor(), singletonCImpl.bindAnalyticsTrackerProvider.get());

          case 4: // com.pulsecatalog.core.network.NetworkFailureSimulator
          return (T) new NetworkFailureSimulator();

          case 5: // com.pulsecatalog.core.analytics.CompositeAnalyticsTracker
          return (T) new CompositeAnalyticsTracker(singletonCImpl.setOfAnalyticsTracker());

          case 6: // com.pulsecatalog.core.analytics.InMemoryEventLog
          return (T) new InMemoryEventLog();

          case 7: // com.pulsecatalog.core.analytics.MockVendorAnalyticsSdk
          return (T) new MockVendorAnalyticsSdk();

          case 8: // kotlinx.serialization.json.Json
          return (T) NetworkModule_ProvideJsonFactory.provideJson();

          case 9: // com.pulsecatalog.data.local.PulseDatabase
          return (T) DatabaseModule_ProvideDatabaseFactory.provideDatabase(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 10: // com.pulsecatalog.core.network.ConnectivityNetworkMonitor
          return (T) new ConnectivityNetworkMonitor(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 11: // com.pulsecatalog.data.repository.DefaultDiagnosticsRepository
          return (T) new DefaultDiagnosticsRepository(singletonCImpl.productDao(), singletonCImpl.inMemoryEventLogProvider.get(), singletonCImpl.networkFailureSimulatorProvider.get(), singletonCImpl.provideRxHealthServiceProvider.get(), singletonCImpl.bindAnalyticsTrackerProvider.get());

          case 12: // com.pulsecatalog.core.legacy.RxHealthService
          return (T) NetworkModule_ProvideRxHealthServiceFactory.provideRxHealthService(singletonCImpl.provideOkHttpClientProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }
}
