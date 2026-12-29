package io.github.jewnix.limudim

import kotlinx.datetime.LocalDate
import kotlinx.datetime.daysUntil

/** Cycle began on 1 Cheshvan 5784 = October 16, 2023. */
public val dirshuAmudYomiStart: LocalDate = LocalDate(2023, 10, 16)

private val totalAmudim = shas.values.sum()

/**
 * One amud (side of a page) of the Babylonian Talmud as scheduled by the Dirshu Amud HaYomi program.
 *
 * @property name Tractate name in Sephardic transliteration (e.g. "Berachot", "Baba Metzia").
 * @property amud Page number (daf), starting from 2 for the first amud of each tractate.
 * @property side Side of the page: 'a' or 'b'.
 */
public data class DirshuAmudYomi(
    val name: String,
    val amud: Int,
    val side: Char,
)

/**
 * Calculates the Dirshu Amud HaYomi for a given date: one amud of the Babylonian Talmud per day.
 *
 * The cycle began on Monday, 16 October 2023 (1 Cheshvan 5784) and continues indefinitely, restarting from Berachot 2a
 * after the final amud of Niddah.
 *
 * @throws IllegalArgumentException if [date] is before 16 October 2023.
 */
public fun calculateDirshuAmud(date: LocalDate): DirshuAmudYomi {
    checkTooEarly(date, dirshuAmudYomiStart, "Dirshu Amud HaYomi")
    val dno = dirshuAmudYomiStart.daysUntil(date) % totalAmudim

    var total = 0
    for ((name, amudim) in shas) {
        if (dno < total + amudim) {
            val idx = dno - total
            val amud = 2 + idx / 2
            val side = if (idx % 2 == 0) 'a' else 'b'
            return DirshuAmudYomi(name, amud, side)
        }
        total += amudim
    }
    error("Internal error: Dirshu Amud HaYomi calculation failed")
}
