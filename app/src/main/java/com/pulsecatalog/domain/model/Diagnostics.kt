package com.pulsecatalog.domain.model

data class DiagnosticEvent(
    val id: Long,
    val name: String,
    val params: Map<String, String>,
    val timestampMillis: Long,
)

data class HealthStatus(
    val healthy: Boolean,
    val httpCode: Int?,
    val latencyMillis: Long?,
    val summary: String,
)
