package io.github.jewnix.limudim

import kotlinx.datetime.LocalDate

/** Event wrapper around a Mishna Yomi reading: the two consecutive mishnayot studied each day. */
public class MishnaYomiEvent(
    date: LocalDate,
    public val mishnaYomi: List<MishnaYomi>,
) : DailyLearningEvent(date) {
    /** Returns Mishna Yomi name (e.g. "Bava Metzia 10:5-6" or "Berakhot 9:5-Peah 1:1"). */
    override fun render(locale: Locale): String {
        val (k1, cv1) = mishnaYomi[0]
        val mishna1 = "${locale.gettext(k1)} $cv1"
        val (k2, cv2) = mishnaYomi[1]
        if (k1 != k2) {
            return "$mishna1-${locale.gettext(k2)} $cv2"
        }
        val p1 = cv1.split(':')
        val p2 = cv2.split(':')
        if (p1[0] == p2[0]) {
            return "$mishna1-${p2[1]}"
        }
        return "$mishna1-$cv2"
    }
}
