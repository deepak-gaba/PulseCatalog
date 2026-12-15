package com.pulsecatalog.core.analytics

import javax.inject.Inject

/** Fans every event out to all registered trackers (Hilt multibinding set). */
class CompositeAnalyticsTracker @Inject constructor(
    private val trackers: Set<@JvmSuppressWildcards AnalyticsTracker>,
) : AnalyticsTracker {
    override fun track(event: AnalyticsEvent) = trackers.forEach { it.track(event) }
}
