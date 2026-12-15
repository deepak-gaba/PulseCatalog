package com.pulsecatalog.core.analytics

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.concurrent.atomic.AtomicLong
import javax.inject.Inject
import javax.inject.Singleton

data class LoggedEvent(
    val id: Long,
    val event: AnalyticsEvent,
    val timestampMillis: Long,
)

/** Bounded, newest-first ring of tracked events, surfaced on the Diagnostics screen. */
@Singleton
class InMemoryEventLog @Inject constructor() : AnalyticsTracker {

    private val nextId = AtomicLong()
    private val entries = MutableStateFlow<List<LoggedEvent>>(emptyList())
    val events: StateFlow<List<LoggedEvent>> = entries.asStateFlow()

    override fun track(event: AnalyticsEvent) {
        val logged = LoggedEvent(nextId.incrementAndGet(), event, System.currentTimeMillis())
        entries.update { (listOf(logged) + it).take(CAPACITY) }
    }

    private companion object {
        const val CAPACITY = 100
    }
}
