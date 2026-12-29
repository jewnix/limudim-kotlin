package io.github.jewnix.limudim

import kotlinx.datetime.LocalDate
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

/** Hebcal's test/mishnaYomi.spec.js and test/MishnaYomiEvent.spec.js. */
class MishnaYomiTest {
    private val index = MishnaYomiIndex()

    @Test
    fun year1() {
        assertLookup("1947-05-20", MishnaYomi("Berakhot", "1:1"), MishnaYomi("Berakhot", "1:2"))
        assertLookup("1947-05-26", MishnaYomi("Berakhot", "2:8"), MishnaYomi("Berakhot", "3:1"))
        assertLookup("1947-05-29", MishnaYomi("Berakhot", "3:6"), MishnaYomi("Berakhot", "4:1"))
    }

    @Test
    fun startDates() {
        val dates =
            """
            1947-05-20 1953-02-13 1958-11-10 1964-08-06 1970-05-03 1976-01-28 1981-10-24
            1987-07-21 1993-04-16 1999-01-11 2004-10-07 2010-07-04 2016-03-30 2021-12-25
            2027-09-21 2033-06-17 2039-03-14 2044-12-08 2050-09-04 2056-05-31
            """.trim().split(Regex("\\s+"))
        for (date in dates) {
            assertLookup(date, MishnaYomi("Berakhot", "1:1"), MishnaYomi("Berakhot", "1:2"))
        }
    }

    @Test
    fun tooEarlyThrows() {
        val error = assertFailsWith<IllegalArgumentException> { index.lookup(LocalDate(1923, 2, 1)) }
        assertEquals("Date 1923-02-01 too early; Mishna Yomi cycle began on 1947-05-20", error.message)
    }

    @Test
    fun cycleOf2021() {
        assertLookup("2021-12-25", MishnaYomi("Berakhot", "1:1"), MishnaYomi("Berakhot", "1:2"))
        assertLookup("2022-01-03", MishnaYomi("Berakhot", "3:6"), MishnaYomi("Berakhot", "4:1"))
        assertLookup("2022-01-22", MishnaYomi("Berakhot", "9:5"), MishnaYomi("Peah", "1:1"))
        assertLookup("2022-08-01", MishnaYomi("Terumot", "11:3"), MishnaYomi("Terumot", "11:4"))
        assertLookup("2023-03-26", MishnaYomi("Pesachim", "3:8"), MishnaYomi("Pesachim", "4:1"))
        assertLookup("2024-04-05", MishnaYomi("Nedarim", "11:12"), MishnaYomi("Nazir", "1:1"))
        assertLookup("2024-11-05", MishnaYomi("Bava Metzia", "10:5"), MishnaYomi("Bava Metzia", "10:6"))
        assertLookup("2027-09-20", MishnaYomi("Oktzin", "3:11"), MishnaYomi("Oktzin", "3:12"))
    }

    @Test
    fun eventRender() {
        val date = LocalDate(1947, 5, 29)
        val event = MishnaYomiEvent(date, index.lookup(date))
        assertEquals("Berakhot 3:6-4:1", event.render(Locale.EN))
        assertEquals("Berakhos 3:6-4:1", event.render(Locale.ASHKENAZI))
        assertEquals("ברכות 3:6-4:1", event.render(Locale.HE))
    }

    private fun assertLookup(
        date: String,
        vararg expected: MishnaYomi,
    ) = assertEquals(expected.toList(), index.lookup(LocalDate.parse(date)), date)
}
