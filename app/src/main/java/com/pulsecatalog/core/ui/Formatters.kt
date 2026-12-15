package com.pulsecatalog.core.ui

import java.text.NumberFormat
import java.util.Locale

private val usd: NumberFormat = NumberFormat.getCurrencyInstance(Locale.US)

fun formatPrice(amount: Double): String = synchronized(usd) { usd.format(amount) }

/** "home-decoration" -> "Home decoration" */
fun categoryLabel(slug: String): String = slug.replace('-', ' ').replaceFirstChar { it.titlecase(Locale.getDefault()) }

fun formatRating(rating: Double): String = "★ " + String.format(Locale.US, "%.1f", rating)
