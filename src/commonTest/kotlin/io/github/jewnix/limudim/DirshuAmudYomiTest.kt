package io.github.jewnix.limudim

import kotlinx.datetime.DateTimeUnit
import kotlinx.datetime.LocalDate
import kotlinx.datetime.minus
import kotlinx.datetime.plus
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

/** Hebcal's test/dirshuAmudYomi.spec.ts. */
class DirshuAmudYomiTest {
    @Test
    fun cycleStart() {
        assertEquals(DirshuAmudYomi("Berachot", 2, 'a'), calculateDirshuAmud(LocalDate(2023, 10, 16)))
        assertEquals(DirshuAmudYomi("Berachot", 2, 'b'), calculateDirshuAmud(LocalDate(2023, 10, 17)))
    }

    @Test
    fun march23Of2026() = assertEquals(DirshuAmudYomi("Shekalim", 4, 'b'), calculateDirshuAmud(LocalDate(2026, 3, 23)))

    @Test
    fun berachotLastAmud() = assertEquals(DirshuAmudYomi("Berachot", 64, 'a'), amudOfDay(124))

    @Test
    fun shabbatFirstAndLastAmud() {
        assertEquals(DirshuAmudYomi("Shabbat", 2, 'a'), amudOfDay(125))
        assertEquals(DirshuAmudYomi("Shabbat", 157, 'b'), amudOfDay(436))
    }

    @Test
    fun aMiddleAmud() {
        val eruvinStart = shas.values.take(2).sum()
        assertEquals(DirshuAmudYomi("Eruvin", 54, 'b'), amudOfDay(eruvinStart + 105))
    }

    @Test
    fun cycleBoundaryWraps() {
        val totalAmudim = shas.values.sum()
        assertEquals(5406, totalAmudim)
        assertEquals(DirshuAmudYomi("Niddah", 73, 'a'), amudOfDay(totalAmudim - 1))
        assertEquals(DirshuAmudYomi("Berachot", 2, 'a'), amudOfDay(totalAmudim))
    }

    @Test
    fun thereIsNoRoshHashana35b() {
        assertEquals(DirshuAmudYomi("Rosh Hashana", 35, 'a'), calculateDirshuAmud(LocalDate(2027, 6, 30)))
        assertEquals(DirshuAmudYomi("Taanit", 2, 'a'), calculateDirshuAmud(LocalDate(2027, 7, 1)))
    }

    @Test
    fun tooEarlyThrows() {
        val error =
            assertFailsWith<IllegalArgumentException> {
                calculateDirshuAmud(dirshuAmudYomiStart.minus(1, DateTimeUnit.DAY))
            }
        assertEquals(
            "Date 2023-10-15 too early; Dirshu Amud HaYomi cycle began on 2023-10-16",
            error.message,
        )
    }

    @Test
    fun eventRender() {
        val shekalim = DirshuAmudYomiEvent(LocalDate(2026, 3, 23))
        assertEquals("Dirshu Amud HaYomi: Shekalim 4b", shekalim.render(Locale.EN))
        assertEquals("Shekalim 4b", shekalim.renderBrief(Locale.EN))
        val pesachim = DirshuAmudYomiEvent(LocalDate(2026, 1, 2))
        assertEquals("Dirshu Amud HaYomi: פסחים דף פ״ד ע״ב", pesachim.render(Locale.HE))
        assertEquals("פסחים פ״ד ב", pesachim.renderBrief(Locale.HE))
    }

    private fun amudOfDay(day: Int) = calculateDirshuAmud(dirshuAmudYomiStart.plus(day, DateTimeUnit.DAY))
}
