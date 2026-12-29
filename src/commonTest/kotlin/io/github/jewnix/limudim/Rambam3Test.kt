package io.github.jewnix.limudim

import kotlinx.datetime.LocalDate
import kotlin.test.Test
import kotlin.test.assertEquals

/** Hebcal's test/rambam3.spec.ts and test/DailyRambam3Event.spec.ts. */
class Rambam3Test {
    @Test
    fun collapsesAdjacentReadings() {
        assertEquals(
            listOf(RambamReading("Foobar", "3-5")),
            collapseAdjacent(listOf("3", "4", "5").map { RambamReading("Foobar", it) }),
        )
        assertEquals(
            listOf(RambamReading("Quux", "4-15")),
            collapseAdjacent(listOf("4-6", "7-11", "12-15").map { RambamReading("Quux", it) }),
        )
        assertEquals(
            listOf(RambamReading("Foundations of the Torah", "10"), RambamReading("Human Dispositions", "1-2")),
            collapseAdjacent(
                listOf(
                    RambamReading("Foundations of the Torah", "10"),
                    RambamReading("Human Dispositions", "1"),
                    RambamReading("Human Dispositions", "2"),
                ),
            ),
        )
    }

    @Test
    fun single() {
        assertReadings("2020-07-09", "Kings and Wars" to "10", "Kings and Wars" to "11", "Kings and Wars" to "12")
        assertReadings(
            "1984-05-06",
            "Foundations of the Torah" to "10",
            "Human Dispositions" to "1",
            "Human Dispositions" to "2",
        )
        assertReadings(
            "2024-03-27",
            "Transmission of the Oral Law" to "1-21",
            "Transmission of the Oral Law" to "22-33",
            "Transmission of the Oral Law" to "34-45",
        )
    }

    @Test
    fun spotCheck() {
        assertReadings("2020-08-15", "The Order of Prayer" to "5", "Sabbath" to "1", "Sabbath" to "2")
        assertReadings("2020-08-16", "Sabbath" to "3", "Sabbath" to "4", "Sabbath" to "5")
        assertReadings(
            "2020-09-01",
            "Leavened and Unleavened Bread" to "2",
            "Leavened and Unleavened Bread" to "3",
            "Leavened and Unleavened Bread" to "4",
        )
        assertReadings(
            "2020-12-05",
            "The Chosen Temple" to "5",
            "The Chosen Temple" to "6",
            "The Chosen Temple" to "7",
        )
        assertReadings("2021-01-02", "Trespass" to "2", "Trespass" to "3", "Trespass" to "4")
        assertReadings("2021-01-03", "Trespass" to "5", "Trespass" to "6", "Trespass" to "7")
    }

    @Test
    fun firstDaysOf1984() =
        assertRendersDays(
            """
            1984-04-29 Transmission of the Oral Law 1-45
            1984-04-30 Positive Mitzvot 1-248
            1984-05-01 Negative Mitzvot 1-365
            1984-05-02 Overview of Mishneh Torah Contents 1:1-14:10
            1984-05-03 Foundations of the Torah 1-3
            1984-05-04 Foundations of the Torah 4-6
            1984-05-05 Foundations of the Torah 7-9
            1984-05-06 Foundations of the Torah 10, Human Dispositions 1-2
            1984-05-07 Human Dispositions 3-5
            1984-05-08 Human Dispositions 6-7, Torah Study 1
            1984-05-09 Torah Study 2-4
            1984-05-10 Torah Study 5-7
            1984-05-11 Foreign Worship and Customs of the Nations 1-3
            1984-05-12 Foreign Worship and Customs of the Nations 4-6
            1984-05-13 Foreign Worship and Customs of the Nations 7-9
            1984-05-14 Foreign Worship and Customs of the Nations 10-12
            1984-05-15 Repentance 1-3
            1984-05-16 Repentance 4-6
            1984-05-17 Repentance 7-9
            1984-05-18 Repentance 10, Reading the Shema 1-2
            1984-05-19 Reading the Shema 3-4, Prayer and the Priestly Blessing 1
            1984-05-20 Prayer and the Priestly Blessing 2-4
            """,
        ) { DailyRambam3Event(it, dailyRambam3(it)) }

    @Test
    fun daysOf2020() =
        assertRendersDays(
            """
            2020-08-09 Blessings 1-3
            2020-08-10 Blessings 4-6
            2020-08-11 Blessings 7-9
            2020-08-12 Blessings 10-11, Circumcision 1
            2020-08-13 Circumcision 2-3, The Order of Prayer 1
            2020-08-14 The Order of Prayer 2-4
            2020-08-15 The Order of Prayer 5, Sabbath 1-2
            2020-08-16 Sabbath 3-5
            2020-08-17 Sabbath 6-8
            2020-08-18 Sabbath 9-11
            2020-08-19 Sabbath 12-14
            2020-08-20 Sabbath 15-17
            2020-08-21 Sabbath 18-20
            2020-08-22 Sabbath 21-23
            2020-08-23 Sabbath 24-26
            2020-08-24 Sabbath 27-29
            2020-08-25 Sabbath 30, Eruvin 1-2
            2020-08-26 Eruvin 3-5
            2020-08-27 Eruvin 6-8
            2020-08-28 Rest on the Tenth of Tishrei 1-3
            2020-08-29 Rest on a Holiday 1-3
            2020-08-30 Rest on a Holiday 4-6
            2020-08-31 Rest on a Holiday 7-8, Leavened and Unleavened Bread 1
            2020-09-01 Leavened and Unleavened Bread 2-4
            2020-09-02 Leavened and Unleavened Bread 5-7
            2020-09-03 Leavened and Unleavened Bread 8-9, Shofar, Sukkah and Lulav 1-2
            2020-09-04 Shofar, Sukkah and Lulav 3-5
            2020-09-05 Shofar, Sukkah and Lulav 6-8
            2020-09-06 Sheqel Dues 1-3
            2020-09-07 Sheqel Dues 4, Sanctification of the New Month 1-2
            2020-09-08 Sanctification of the New Month 3-5
            2020-09-09 Sanctification of the New Month 6-8
            2020-09-10 Sanctification of the New Month 9-11
            2020-09-11 Sanctification of the New Month 12-14
            2020-09-12 Sanctification of the New Month 15-17
            2020-09-13 Sanctification of the New Month 18-19, Fasts 1
            2020-09-14 Fasts 2-4
            2020-09-15 Fasts 5, Scroll of Esther and Hanukkah 1-2
            2020-09-16 Scroll of Esther and Hanukkah 3-4, Marriage 1
            2020-09-17 Marriage 2-4
            2020-09-18 Marriage 5-7
            """,
        ) { DailyRambam3Event(it, dailyRambam3(it)) }

    @Test
    fun eventRender() {
        val date = LocalDate(1984, 5, 6)
        val event = DailyRambam3Event(date, dailyRambam3(date))
        assertEquals("Foundations of the Torah 10, Human Dispositions 1-2", event.render(Locale.EN))
        assertEquals("Foundations of the Torah 10, Human Dispositions 1-2", event.render(Locale.ASHKENAZI))
        assertEquals("הלכות יסודי התורה פרק י, הלכות דעות פרק 1-2", event.render(Locale.HE))
    }

    private fun assertReadings(
        date: String,
        vararg expected: Pair<String, String>,
    ) = assertEquals(
        expected.map { (name, perek) -> RambamReading(name, perek) },
        dailyRambam3(LocalDate.parse(date)),
        date,
    )
}
