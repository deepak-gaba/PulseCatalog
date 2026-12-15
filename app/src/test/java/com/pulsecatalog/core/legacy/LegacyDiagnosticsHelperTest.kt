package com.pulsecatalog.core.legacy

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class LegacyDiagnosticsHelperTest {

    @Test
    fun `grades latency into buckets`() {
        assertEquals("n/a", LegacyDiagnosticsHelper.latencyGrade(-1))
        assertEquals("fast", LegacyDiagnosticsHelper.latencyGrade(120))
        assertEquals("ok", LegacyDiagnosticsHelper.latencyGrade(300))
        assertEquals("slow", LegacyDiagnosticsHelper.latencyGrade(1_000))
    }

    @Test
    fun `sanitizes detail text`() {
        assertNull(LegacyDiagnosticsHelper.sanitizeDetail(null))
        assertNull(LegacyDiagnosticsHelper.sanitizeDetail("   "))
        assertEquals("timeout", LegacyDiagnosticsHelper.sanitizeDetail("  timeout "))
        assertEquals(121, LegacyDiagnosticsHelper.sanitizeDetail("x".repeat(500))?.length)
    }

    @Test
    fun `formats a full summary`() {
        assertEquals(
            "DEGRADED · HTTP 502 · 1500 ms (slow) · Bad Gateway",
            LegacyDiagnosticsHelper.formatSummary(false, 502, 1_500, "Bad Gateway"),
        )
    }
}
