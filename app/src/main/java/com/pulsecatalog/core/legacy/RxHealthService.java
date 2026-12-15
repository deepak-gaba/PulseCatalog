package com.pulsecatalog.core.legacy;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

import io.reactivex.rxjava3.core.Scheduler;
import io.reactivex.rxjava3.core.Single;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/**
 * Legacy RxJava health probe. Kotlin callers bridge it with {@code kotlinx-coroutines-rx3}'s
 * {@code Single.await()}, which also disposes the subscription on coroutine cancellation.
 */
public final class RxHealthService {

    private final OkHttpClient client;
    private final String healthUrl;
    private final Scheduler scheduler;

    public RxHealthService(@NonNull OkHttpClient client, @NonNull String healthUrl, @NonNull Scheduler scheduler) {
        this.client = client;
        this.healthUrl = healthUrl;
        this.scheduler = scheduler;
    }

    /** Emits a report; transport failures become an unhealthy report instead of an error. */
    @NonNull
    public Single<HealthReport> check() {
        return Single.fromCallable(this::probe)
                .subscribeOn(scheduler)
                .onErrorReturn(error -> new HealthReport(false, -1, -1, error.getMessage()));
    }

    @NonNull
    private HealthReport probe() throws IOException {
        long start = System.nanoTime();
        Request request = new Request.Builder().url(healthUrl).get().build();
        try (Response response = client.newCall(request).execute()) {
            long latency = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - start);
            String detail = response.isSuccessful() ? null : response.message();
            return new HealthReport(response.isSuccessful(), response.code(), latency, detail);
        }
    }

    public static final class HealthReport {
        private final boolean healthy;
        private final int httpCode;
        private final long latencyMillis;
        @Nullable
        private final String detail;

        HealthReport(boolean healthy, int httpCode, long latencyMillis, @Nullable String detail) {
            this.healthy = healthy;
            this.httpCode = httpCode;
            this.latencyMillis = latencyMillis;
            this.detail = detail;
        }

        public boolean isHealthy() {
            return healthy;
        }

        public int getHttpCode() {
            return httpCode;
        }

        public long getLatencyMillis() {
            return latencyMillis;
        }

        @Nullable
        public String getDetail() {
            return detail;
        }

        @NonNull
        public String getSummary() {
            return LegacyDiagnosticsHelper.formatSummary(healthy, httpCode, latencyMillis, detail);
        }
    }
}
