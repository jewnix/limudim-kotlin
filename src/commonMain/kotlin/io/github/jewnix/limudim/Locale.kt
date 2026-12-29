package io.github.jewnix.limudim

import io.github.kdroidfilter.kosherkotlin.hebrewcalendar.Daf

/** The languages a reading can be rendered in. */
public enum class Locale {
    /** English, with Sephardic transliteration. */
    EN,

    /** English, with Ashkenazi transliteration. */
    ASHKENAZI,

    /** Hebrew. */
    HE,
    ;

    /** The name in this language, or the name itself when it has no translation. */
    internal fun gettext(name: String): String =
        when (this) {
            EN -> name
            ASHKENAZI -> poAshkenazi[name] ?: notInPo[name]?.masechtaTransliterated ?: name
            HE -> poHe[name] ?: notInPo[name]?.masechta ?: name
        }
}

/** The masechtos that Hebcal translates in another library of its own, under the GPL. These are KosherKotlin's. */
private val notInPo = mapOf("Shabbat" to Daf(1, 2), "Rosh Hashana" to Daf(8, 2))
