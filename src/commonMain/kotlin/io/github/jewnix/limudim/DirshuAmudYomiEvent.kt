package io.github.jewnix.limudim

import kotlinx.datetime.LocalDate

/**
 * Event wrapper around a Dirshu Amud HaYomi reading: one amud of the Babylonian Talmud per day.
 *
 * @throws IllegalArgumentException if the date is before 16 October 2023.
 */
public class DirshuAmudYomiEvent(
    date: LocalDate,
) : DailyLearningEvent(date) {
    public val amud: DirshuAmudYomi = calculateDirshuAmud(date)

    /**
     * Returns the name with "Dirshu Amud HaYomi: " prefix (e.g. "Dirshu Amud HaYomi: Shekalim 4b").
     * In Hebrew, uses full amud notation with "דף" and "ע״א"/"ע״ב" (e.g. "פסחים דף פ״ד ע״ב").
     */
    override fun render(locale: Locale): String {
        val prefix = locale.gettext("Dirshu Amud HaYomi")
        val name = locale.gettext(amud.name)
        val amudStr =
            if (locale == Locale.HE) {
                val sideStr = if (amud.side == 'a') "ע״א" else "ע״ב"
                "$name דף ${gematriya(amud.amud)} $sideStr"
            } else {
                "$name ${amud.amud}${amud.side}"
            }
        return "$prefix: $amudStr"
    }

    /**
     * Returns name of tractate and amud (e.g. "Shekalim 4b").
     * In Hebrew, uses short notation without "דף" and with plain "א"/"ב" (e.g. "פסחים פ״ד ב").
     */
    override fun renderBrief(locale: Locale): String {
        val name = locale.gettext(amud.name)
        if (locale == Locale.HE) {
            val sideStr = if (amud.side == 'a') "א" else "ב"
            return "$name ${gematriya(amud.amud)} $sideStr"
        }
        return "$name ${amud.amud}${amud.side}"
    }
}
