package io.github.jewnix.limudim

import kotlinx.datetime.LocalDate
import kotlinx.datetime.daysUntil

/** The cycle began on 20 May 1947 (1 Sivan 5707). */
public val mishnaYomiStart: LocalDate = LocalDate(1947, 5, 20)

/**
 * Describes a mishna to be read.
 *
 * @property k tractate name in Sephardic transliteration (e.g. "Berakhot", "Moed Katan")
 * @property v verse (e.g. "2:1")
 */
public data class MishnaYomi(
    val k: String,
    val v: String,
)

/**
 * A program of daily learning in which participants study two mishnayot each day in order to finish the entire Mishna in
 * about 6 years.
 *
 * Construct the index once and call [lookup] for each day you need.
 */
public class MishnaYomiIndex {
    private val days: List<List<MishnaYomi>> =
        mishnayot
            .flatMap { (k, v) ->
                v.flatMapIndexed { chap, numv -> (1..numv).map { verse -> MishnaYomi(k, "${chap + 1}:$verse") } }
            }.chunked(2)

    /**
     * Returns the two mishnayot to study on the given date. They are usually consecutive within the same tractate but
     * can straddle a tractate boundary on the last day of a tractate.
     *
     * @throws IllegalArgumentException if [date] is before 20 May 1947.
     */
    public fun lookup(date: LocalDate): List<MishnaYomi> {
        checkTooEarly(date, mishnaYomiStart, "Mishna Yomi")
        return days[mishnaYomiStart.daysUntil(date) % days.size]
    }
}
