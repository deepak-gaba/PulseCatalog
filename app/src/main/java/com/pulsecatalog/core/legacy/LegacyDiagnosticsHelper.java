package com.pulsecatalog.core.legacy;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/** Formatting rules inherited from the legacy ops dashboard. Stateless and Java-only by design. */
public final class LegacyDiagnosticsHelper {

    private static final int MAX_DETAIL_LENGTH = 120;
    private static final long FAST_THRESHOLD_MS = 300;
    private static final long OK_THRESHOLD_MS = 1000;

    private LegacyDiagnosticsHelper() {
    }

    @NonNull
    public static String latencyGrade(long latencyMillis) {
        if (latencyMillis < 0) return "n/a";
        if (latencyMillis < FAST_THRESHOLD_MS) return "fast";
        if (latencyMillis < OK_THRESHOLD_MS) return "ok";
        return "slow";
    }

    /** Returns a trimmed, length-capped detail, or {@code null} when there is nothing to show. */
    @Nullable
    public static String sanitizeDetail(@Nullable String detail) {
        if (detail == null) return null;
        String trimmed = detail.trim();
        if (trimmed.isEmpty()) return null;
        return trimmed.length() <= MAX_DETAIL_LENGTH ? trimmed : trimmed.substring(0, MAX_DETAIL_LENGTH) + "…";
    }

    @NonNull
    public static String formatSummary(boolean healthy, int httpCode, long latencyMillis, @Nullable String detail) {
        StringBuilder summary = new StringBuilder(healthy ? "HEALTHY" : "DEGRADED");
        if (httpCode > 0) summary.append(" · HTTP ").append(httpCode);
        if (latencyMillis >= 0) {
            summary.append(" · ").append(latencyMillis).append(" ms (").append(latencyGrade(latencyMillis)).append(')');
        }
        String cleanDetail = sanitizeDetail(detail);
        if (cleanDetail != null) summary.append(" · ").append(cleanDetail);
        return summary.toString();
    }
}
