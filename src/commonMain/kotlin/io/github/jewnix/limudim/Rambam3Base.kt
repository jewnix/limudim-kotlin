package io.github.jewnix.limudim

import kotlinx.datetime.LocalDate
import kotlinx.datetime.daysUntil

private const val RAMBAM3_CYCLE_LEN = RAMBAM1_CYCLE_LEN / 3

private val mishnehTorah3 =
    mishnehTorah +
        mapOf(
            // The Order of Prayer has an extra day in the 3-day cycle (4 => 5)
            "The Order of Prayer" to 5,
            // The final 2 chapters of Leavened and Unleavened Bread
            // are combined on a single day in the 3-day cycle (9 => 8)
            // https://www.chabad.org/dailystudy/rambam.asp?rambamchapters=3&tdate=09/03/2020
            //   Chametz U'Matzah - Chapter 8
            //   Chametz U'Matzah - Text of the Haggadah (Sefaria calls this Ch 9)
            //   Shofar, Sukkah, vLulav - Chapter 1
            //   Shofar, Sukkah, vLulav - Chapter 2
            "Leavened and Unleavened Bread" to 8,
        )

/**
 * Calculates the Daily Rambam (Mishneh Torah) reading for the 3 chapters a day cycle.
 *
 * The cycle shares its 29 April 1984 start date with the [1-chapter cycle][dailyRambam1] but completes the entire
 * Mishneh Torah in 339 days. The cycle differs from the 1-chapter schedule in two places to keep the three daily
 * chapters logically grouped: "The Order of Prayer" has an extra day, and the final two chapters of "Leavened and
 * Unleavened Bread" are combined into a single day.
 *
 * @return exactly three [RambamReading] objects, in the order they are studied during the day. Adjacent readings may
 *   share a name; [DailyRambam3Event] collapses these for display.
 * @throws IllegalArgumentException if [date] is before 29 April 1984.
 */
public fun dailyRambam3(date: LocalDate): List<RambamReading> {
    checkTooEarly(date, rambam1Start, "Daily Rambam 3")
    val dno = rambam1Start.daysUntil(date) % RAMBAM3_CYCLE_LEN
    val idx = dno * 3
    var r1 = getChap(idx, mishnehTorah3)
    if (r1 == RambamReading("Leavened and Unleavened Bread", "8")) {
        r1 = r1.copy(perek = "8-9")
    }
    val r2 = getChap(idx + 1, mishnehTorah3)
    val r3 = getChap(idx + 2, mishnehTorah3)
    return listOf(r1, r2, r3)
}
