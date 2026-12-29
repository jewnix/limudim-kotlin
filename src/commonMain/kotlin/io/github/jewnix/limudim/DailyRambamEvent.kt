package io.github.jewnix.limudim

import kotlinx.datetime.LocalDate

/** Event wrapper around a single chapter from the Mishneh Torah, as scheduled by the 1-chapter-a-day cycle. */
public class DailyRambamEvent(
    date: LocalDate,
    public val reading: RambamReading,
) : DailyLearningEvent(date) {
    /** Returns name of reading (e.g. "Kings and Wars 4", or "הלכות מלכים ומלחמות פרק ד"). */
    override fun render(locale: Locale): String {
        val name = locale.gettext(reading.name)
        if (locale == Locale.HE) {
            val perekStr = reading.perek.toIntOrNull()?.let(::gematriyaNN) ?: reading.perek
            return "$name פרק $perekStr"
        }
        return "$name ${reading.perek}"
    }
}
