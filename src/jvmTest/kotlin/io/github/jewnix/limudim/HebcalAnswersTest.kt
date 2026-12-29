package io.github.jewnix.limudim

import kotlinx.datetime.LocalDate
import kotlin.test.Test
import kotlin.test.assertEquals

/**
 * Compares the library with Hebcal's own answers, which tools/hebcal/update.mjs writes in every language: each day of a
 * whole cycle, and the first of every month until 2100.
 */
class HebcalAnswersTest {
    @Test
    fun dirshuAmudYomi() = compare("dirshuAmudYomi", ::DirshuAmudYomiEvent)

    @Test
    fun mishnaYomi() {
        val index = MishnaYomiIndex()
        compare("mishnaYomi") { MishnaYomiEvent(it, index.lookup(it)) }
    }

    @Test
    fun rambam1() = compare("rambam1") { DailyRambamEvent(it, dailyRambam1(it)) }

    @Test
    fun rambam3() = compare("rambam3") { DailyRambam3Event(it, dailyRambam3(it)) }

    private fun compare(
        file: String,
        event: (LocalDate) -> DailyLearningEvent,
    ) {
        val hebcals = checkNotNull(javaClass.getResource("/hebcal/$file.tsv")).readText().trim().lines()
        val ours =
            hebcals.map { line ->
                val date = LocalDate.parse(line.substringBefore('\t'))
                val texts = event(date).run { Locale.entries.flatMap { listOf(render(it), renderBrief(it)) } }
                (listOf(date) + texts).joinToString("\t")
            }
        assertEquals(emptyList(), hebcals.zip(ours).filter { (hebcal, our) -> hebcal != our })
    }
}
