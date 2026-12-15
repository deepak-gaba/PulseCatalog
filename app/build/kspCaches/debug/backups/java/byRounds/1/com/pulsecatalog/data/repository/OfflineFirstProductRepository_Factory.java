package com.pulsecatalog.data.repository;

import com.pulsecatalog.core.analytics.AnalyticsTracker;
import com.pulsecatalog.data.local.dao.BookmarkDao;
import com.pulsecatalog.data.local.dao.ProductDao;
import com.pulsecatalog.data.remote.ProductApi;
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
public final class OfflineFirstProductRepository_Factory implements Factory<OfflineFirstProductRepository> {
  private final Provider<ProductApi> apiProvider;

  private final Provider<ProductDao> productDaoProvider;

  private final Provider<BookmarkDao> bookmarkDaoProvider;

  private final Provider<AnalyticsTracker> analyticsProvider;

  public OfflineFirstProductRepository_Factory(Provider<ProductApi> apiProvider,
      Provider<ProductDao> productDaoProvider, Provider<BookmarkDao> bookmarkDaoProvider,
      Provider<AnalyticsTracker> analyticsProvider) {
    this.apiProvider = apiProvider;
    this.productDaoProvider = productDaoProvider;
    this.bookmarkDaoProvider = bookmarkDaoProvider;
    this.analyticsProvider = analyticsProvider;
  }

  @Override
  public OfflineFirstProductRepository get() {
    return newInstance(apiProvider.get(), productDaoProvider.get(), bookmarkDaoProvider.get(), analyticsProvider.get());
  }

  public static OfflineFirstProductRepository_Factory create(Provider<ProductApi> apiProvider,
      Provider<ProductDao> productDaoProvider, Provider<BookmarkDao> bookmarkDaoProvider,
      Provider<AnalyticsTracker> analyticsProvider) {
    return new OfflineFirstProductRepository_Factory(apiProvider, productDaoProvider, bookmarkDaoProvider, analyticsProvider);
  }

  public static OfflineFirstProductRepository newInstance(ProductApi api, ProductDao productDao,
      BookmarkDao bookmarkDao, AnalyticsTracker analytics) {
    return new OfflineFirstProductRepository(api, productDao, bookmarkDao, analytics);
  }
}
