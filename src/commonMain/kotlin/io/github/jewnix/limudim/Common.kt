package io.github.jewnix.limudim

import io.github.kdroidfilter.kosherkotlin.hebrewcalendar.HebrewDateFormatter
import kotlinx.datetime.LocalDate

/**
 * Guards against querying a learning cycle before it began, throwing a descriptive error naming the requested date and
 * the cycle's start date.
 */
internal fun checkTooEarly(
    date: LocalDate,
    start: LocalDate,
    name: String,
) = require(date >= start) { "Date $date too early; $name cycle began on $start" }

/** Renders a number as a Hebrew numeral, such as פ״ד. */
internal fun gematriya(num: Int): String = HebrewDateFormatter().formatHebrewNumber(num)

/** Renders a number as a Hebrew numeral, without the geresh and gershayim that [gematriya] inserts. */
internal fun gematriyaNN(num: Int): String =
    HebrewDateFormatter().apply { isUseGershGershayim = false }.formatHebrewNumber(num)
