package io.github.jewnix.limudim

import kotlinx.datetime.LocalDate

private fun combinePair(
    r1: RambamReading,
    r2: RambamReading,
) = r1.copy(perek = "${r1.perek.substringBefore('-')}-${r2.perek.substringAfter('-')}")

internal fun collapseAdjacent(r: List<RambamReading>): List<RambamReading> {
    if (r[0].name == r[1].name && r[1].name == r[2].name) {
        return listOf(combinePair(r[0], r[2]))
    }
    if (r[0].name == r[1].name) {
        return listOf(combinePair(r[0], r[1]), r[2])
    }
    if (r[1].name == r[2].name) {
        return listOf(r[0], combinePair(r[1], r[2]))
    }
    return r
}

/**
 * Event wrapper for the Mishneh Torah's 3-chapters-a-day cycle. Each event groups the three chapters studied that day,
 * collapsing adjacent chapters in the same section into a single range (e.g. "Human Dispositions 1-2") for display.
 */
public class DailyRambam3Event(
    date: LocalDate,
    readings: List<RambamReading>,
) : DailyLearningEvent(date) {
    public val readings: List<RambamReading> = collapseAdjacent(readings)

    /** Returns name of reading (e.g. "Foundations of the Torah 10, Human Dispositions 1-2"). */
    override fun render(locale: Locale): String = readings.joinToString { DailyRambamEvent(date, it).render(locale) }
}
