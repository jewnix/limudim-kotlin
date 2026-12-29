package io.github.jewnix.limudim

import kotlinx.datetime.LocalDate
import kotlinx.datetime.daysUntil

// On 9 July 2020 all three tracks completed the Rambam learning cycle. The 3 chapter daily track completed its 39th
// cycle while the one chapter daily track completed its 13th. https://en.wikipedia.org/wiki/Daily_Rambam_Study

internal const val RAMBAM1_CYCLE_LEN = 1017

/** The cycle of Rambam began on Sunday, 27 Nissan, 5744 - Apr. 29, 1984. */
public val rambam1Start: LocalDate = LocalDate(1984, 4, 29)

private val first4verses =
    listOf(
        listOf("1-21", "22-33", "34-45"), // Transmission of the Oral Law
        listOf("1-83", "84-166", "167-248"), // Positive Mitzvot
        listOf("1-122", "123-245", "246-365"), // Negative Mitzvot
        listOf("1:1-4:8", "5:1-9:9", "10:1-14:10"), // Overview of Mishneh Torah Contents
    )

/**
 * One section/chapter of the Mishneh Torah, as scheduled by the Daily Rambam cycle.
 *
 * @property name English name of the section within the Mishneh Torah, e.g. "Foundations of the Torah", "Sabbath".
 * @property perek Chapter number. Usually one number, but can be a range like "4-5" when adjacent chapters are combined
 *   into one day, or a verse range like "1:1-4:8" for the introductory sections of the Mishneh Torah.
 */
public data class RambamReading(
    val name: String,
    val perek: String,
)

/**
 * Calculates the Daily Rambam (Mishneh Torah) reading for the 1 chapter a day cycle.
 *
 * The cycle began on Sunday, 27 Nisan 5744 (29 April 1984) and completes one pass through the Mishneh Torah every 1,017
 * days. The cycle then repeats indefinitely.
 *
 * @throws IllegalArgumentException if [date] is before 29 April 1984.
 */
public fun dailyRambam1(date: LocalDate): RambamReading {
    checkTooEarly(date, rambam1Start, "Daily Rambam 1")
    val dno = rambam1Start.daysUntil(date) % RAMBAM1_CYCLE_LEN
    val reading = getChap(dno, mishnehTorah)
    // https://www.chabad.org/dailystudy/rambam.asp?tdate=8/8/2023
    if (reading == RambamReading("The Order of Prayer", "4")) {
        return reading.copy(perek = "4-5")
    }
    return reading
}

internal fun getChap(
    idx: Int,
    mishnehTorah: Map<String, Int>,
): RambamReading {
    var total = idx
    mishnehTorah.entries.forEachIndexed { j, (name, ch) ->
        if (total < ch) {
            return RambamReading(name, if (j < 4) first4verses[j][total] else "${total + 1}")
        }
        total -= ch
    }
    error("Internal error, this code should be unreachable")
}
