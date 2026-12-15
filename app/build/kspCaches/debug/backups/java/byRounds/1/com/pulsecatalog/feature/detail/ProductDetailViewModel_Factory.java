package com.pulsecatalog.feature.detail;

import androidx.lifecycle.SavedStateHandle;
import com.pulsecatalog.core.analytics.AnalyticsTracker;
import com.pulsecatalog.domain.usecase.ObserveProductDetailUseCase;
import com.pulsecatalog.domain.usecase.RefreshProductUseCase;
import com.pulsecatalog.domain.usecase.RestockProductUseCase;
import com.pulsecatalog.domain.usecase.ToggleBookmarkUseCase;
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
public final class ProductDetailViewModel_Factory implements Factory<ProductDetailViewModel> {
  private final Provider<SavedStateHandle> savedStateHandleProvider;

  private final Provider<ObserveProductDetailUseCase> observeProductDetailProvider;

  private final Provider<RefreshProductUseCase> refreshProductProvider;

  private final Provider<ToggleBookmarkUseCase> toggleBookmarkProvider;

  private final Provider<RestockProductUseCase> restockProductProvider;

  private final Provider<AnalyticsTracker> analyticsProvider;

  public ProductDetailViewModel_Factory(Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<ObserveProductDetailUseCase> observeProductDetailProvider,
      Provider<RefreshProductUseCase> refreshProductProvider,
      Provider<ToggleBookmarkUseCase> toggleBookmarkProvider,
      Provider<RestockProductUseCase> restockProductProvider,
      Provider<AnalyticsTracker> analyticsProvider) {
    this.savedStateHandleProvider = savedStateHandleProvider;
    this.observeProductDetailProvider = observeProductDetailProvider;
    this.refreshProductProvider = refreshProductProvider;
    this.toggleBookmarkProvider = toggleBookmarkProvider;
    this.restockProductProvider = restockProductProvider;
    this.analyticsProvider = analyticsProvider;
  }

  @Override
  public ProductDetailViewModel get() {
    return newInstance(savedStateHandleProvider.get(), observeProductDetailProvider.get(), refreshProductProvider.get(), toggleBookmarkProvider.get(), restockProductProvider.get(), analyticsProvider.get());
  }

  public static ProductDetailViewModel_Factory create(
      Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<ObserveProductDetailUseCase> observeProductDetailProvider,
      Provider<RefreshProductUseCase> refreshProductProvider,
      Provider<ToggleBookmarkUseCase> toggleBookmarkProvider,
      Provider<RestockProductUseCase> restockProductProvider,
      Provider<AnalyticsTracker> analyticsProvider) {
    return new ProductDetailViewModel_Factory(savedStateHandleProvider, observeProductDetailProvider, refreshProductProvider, toggleBookmarkProvider, restockProductProvider, analyticsProvider);
  }

  public static ProductDetailViewModel newInstance(SavedStateHandle savedStateHandle,
      ObserveProductDetailUseCase observeProductDetail, RefreshProductUseCase refreshProduct,
      ToggleBookmarkUseCase toggleBookmark, RestockProductUseCase restockProduct,
      AnalyticsTracker analytics) {
    return new ProductDetailViewModel(savedStateHandle, observeProductDetail, refreshProduct, toggleBookmark, restockProduct, analytics);
  }
}
