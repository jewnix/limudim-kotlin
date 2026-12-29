package io.github.jewnix.limudim

import kotlinx.datetime.LocalDate
import kotlin.test.Test
import kotlin.test.assertEquals

/** Hebcal's test/rambam.spec.js and test/DailyRambamEvent.spec.ts. */
class Rambam1Test {
    @Test
    fun single() {
        assertReading("2020-07-09", "Kings and Wars", "12")
        assertReading("1986-01-01", "Red Heifer", "8")
        assertReading("1987-01-01", "Testimony", "16")
        assertReading("1987-02-01", "Kings and Wars", "4")
        assertReading("1987-02-08", "Kings and Wars", "11")
        assertReading("1987-02-09", "Kings and Wars", "12")
        assertReading("1987-02-10", "Transmission of the Oral Law", "1-21")
        assertReading("1987-06-01", "Sabbath", "4")
        assertReading("1988-01-01", "Vows", "2")
        assertReading("1989-01-01", "Vessels", "7")
        assertReading("1990-01-01", "Foreign Worship and Customs of the Nations", "4")
        assertReading("1991-01-01", "Second Tithes and Fourth Year's Fruit", "1")
    }

    @Test
    fun firstDaysOf1984() =
        assertRendersDays(
            """
            1984-04-29 Transmission of the Oral Law 1-21
            1984-04-30 Transmission of the Oral Law 22-33
            1984-05-01 Transmission of the Oral Law 34-45
            1984-05-02 Positive Mitzvot 1-83
            1984-05-03 Positive Mitzvot 84-166
            1984-05-04 Positive Mitzvot 167-248
            1984-05-05 Negative Mitzvot 1-122
            1984-05-06 Negative Mitzvot 123-245
            1984-05-07 Negative Mitzvot 246-365
            1984-05-08 Overview of Mishneh Torah Contents 1:1-4:8
            1984-05-09 Overview of Mishneh Torah Contents 5:1-9:9
            1984-05-10 Overview of Mishneh Torah Contents 10:1-14:10
            1984-05-11 Foundations of the Torah 1
            1984-05-12 Foundations of the Torah 2
            1984-05-13 Foundations of the Torah 3
            1984-05-14 Foundations of the Torah 4
            1984-05-15 Foundations of the Torah 5
            1984-05-16 Foundations of the Torah 6
            """,
        ) { DailyRambamEvent(it, dailyRambam1(it)) }

    @Test
    fun eventRender() {
        val date = LocalDate(1987, 2, 1)
        val event = DailyRambamEvent(date, dailyRambam1(date))
        assertEquals("Kings and Wars 4", event.render(Locale.EN))
        assertEquals("Kings and Wars 4", event.render(Locale.ASHKENAZI))
        assertEquals("הלכות מלכים ומלחמות פרק ד", event.render(Locale.HE))
    }

    private fun assertReading(
        date: String,
        name: String,
        perek: String,
    ) = assertEquals(RambamReading(name, perek), dailyRambam1(LocalDate.parse(date)), date)
}
