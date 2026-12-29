package io.github.jewnix.limudim

import kotlinx.datetime.LocalDate
import kotlin.test.assertEquals

/** Checks one day for each line of [expected]: the date, a space and what the day's event renders. */
internal fun assertRendersDays(
    expected: String,
    event: (LocalDate) -> DailyLearningEvent,
) {
    val lines = expected.trimIndent().lines()
    assertEquals(
        lines,
        lines.map { LocalDate.parse(it.substringBefore(' ')) }.map { "$it ${event(it).render()}" },
    )
}
