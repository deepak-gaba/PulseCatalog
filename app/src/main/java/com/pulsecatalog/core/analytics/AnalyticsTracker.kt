package com.pulsecatalog.core.analytics

data class AnalyticsEvent(
    val name: String,
    val params: Map<String, String> = emptyMap(),
)

/** Pluggable sink for product analytics. Features depend only on this interface. */
interface AnalyticsTracker {
    fun track(event: AnalyticsEvent)
}

fun AnalyticsTracker.track(name: String, vararg params: Pair<String, Any?>) =
    track(AnalyticsEvent(name, params.associate { (key, value) -> key to value.toString() }))
