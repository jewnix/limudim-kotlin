package io.github.jewnix.limudim

import kotlinx.datetime.LocalDate

/** Base class for the daily learning of every schedule. */
public abstract class DailyLearningEvent internal constructor(
    public val date: LocalDate,
) {
    /** Returns the name of the reading. */
    public abstract fun render(locale: Locale = Locale.EN): String

    /** Returns the name of the reading, without the name of the schedule. */
    public open fun renderBrief(locale: Locale = Locale.EN): String = render(locale)
}
