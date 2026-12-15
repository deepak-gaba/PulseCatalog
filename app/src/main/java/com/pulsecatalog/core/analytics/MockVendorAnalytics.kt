package com.pulsecatalog.core.analytics

import android.util.Log
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Stand-in for a third-party analytics SDK with its own API shape and naming constraints.
 * Real vendors (Firebase, Amplitude, ...) slot in the same way behind an adapter.
 */
@Singleton
class MockVendorAnalyticsSdk @Inject constructor() {
    fun logEvent(eventName: String, properties: Map<String, Any?>) {
        Log.d("MockVendorSdk", "$eventName $properties")
    }
}

/** Adapts [AnalyticsTracker] calls to the vendor's contract (prefixed snake_case names, max 40 chars). */
class VendorAnalyticsAdapter @Inject constructor(private val sdk: MockVendorAnalyticsSdk) : AnalyticsTracker {

    override fun track(event: AnalyticsEvent) {
        sdk.logEvent(toVendorName(event.name), event.params)
    }

    private fun toVendorName(name: String): String =
        (PREFIX + name.lowercase().replace(INVALID_CHARS, "_")).take(MAX_NAME_LENGTH)

    private companion object {
        const val PREFIX = "pc_"
        const val MAX_NAME_LENGTH = 40
        val INVALID_CHARS = Regex("[^a-z0-9_]")
    }
}
