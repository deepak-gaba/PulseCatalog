package com.pulsecatalog.di

import com.pulsecatalog.BuildConfig
import com.pulsecatalog.core.analytics.AnalyticsTracker
import com.pulsecatalog.core.analytics.track
import com.pulsecatalog.core.legacy.RxHealthService
import com.pulsecatalog.core.network.FailureSimulationInterceptor
import com.pulsecatalog.core.network.RetryInterceptor
import com.pulsecatalog.data.remote.ProductApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.reactivex.rxjava3.schedulers.Schedulers
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import retrofit2.create
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    private const val CONNECT_TIMEOUT_SECONDS = 15L
    private const val READ_TIMEOUT_SECONDS = 20L

    @Provides
    @Singleton
    fun provideJson(): Json = Json {
        ignoreUnknownKeys = true
        explicitNulls = false
    }

    /** Interceptor order matters: retry wraps the failure simulator so simulated faults are retried. */
    @Provides
    @Singleton
    fun provideOkHttpClient(
        failureSimulation: FailureSimulationInterceptor,
        analytics: AnalyticsTracker,
    ): OkHttpClient = OkHttpClient.Builder()
        .connectTimeout(CONNECT_TIMEOUT_SECONDS, TimeUnit.SECONDS)
        .readTimeout(READ_TIMEOUT_SECONDS, TimeUnit.SECONDS)
        .addInterceptor(
            RetryInterceptor(onRetry = { attempt, reason ->
                analytics.track("network_retry", "attempt" to attempt, "reason" to reason)
            }),
        )
        .addInterceptor(failureSimulation)
        .apply {
            if (BuildConfig.DEBUG) addInterceptor(HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BASIC))
        }
        .build()

    @Provides
    @Singleton
    fun provideRetrofit(client: OkHttpClient, json: Json): Retrofit = Retrofit.Builder()
        .baseUrl(BuildConfig.BASE_URL)
        .client(client)
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .build()

    @Provides
    @Singleton
    fun provideProductApi(retrofit: Retrofit): ProductApi = retrofit.create()

    @Provides
    @Singleton
    fun provideRxHealthService(client: OkHttpClient): RxHealthService =
        RxHealthService(client, "${BuildConfig.BASE_URL}test", Schedulers.io())
}
