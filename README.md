# limudim-kotlin

Daily learning schedules for Kotlin Multiplatform: what is learned on any date, in Hebrew and in English letters.

| Schedule | | A cycle |
|---|---|---|
| `DirshuAmudYomiEvent` | Dirshu's Amud HaYomi, one amud of Shas a day | 5,406 days |
| `MishnaYomiEvent` | two mishnayos a day | 2,096 days |
| `DailyRambamEvent` | the Rambam, one perek a day | 1,017 days |
| `DailyRambam3Event` | the Rambam, three perakim a day | 339 days |

```kotlin
val date = LocalDate(2026, 12, 29)

val amud = DirshuAmudYomiEvent(date)
amud.renderBrief(Locale.ASHKENAZI) // Sukkah 37b
amud.renderBrief(Locale.HE)        // סוכה ל״ז ב

val mishnaYomi = MishnaYomiIndex() // keep one and use it again
MishnaYomiEvent(date, mishnaYomi.lookup(date)).render() // Negaim 12:1-2

DailyRambamEvent(date, dailyRambam1(date)).render()           // Vows 6
DailyRambamEvent(date, dailyRambam1(date)).render(Locale.HE)  // הלכות נדרים פרק ו
DailyRambam3Event(date, dailyRambam3(date)).render()          // Rebels 4-6
```

A date before the first cycle of a schedule throws an `IllegalArgumentException`; each schedule has its first day, such
as `dirshuAmudYomiStart`.

It runs on the JVM, on Android (with the JVM library) and on iPhones. For Daf Yomi, use
[KosherKotlin](https://github.com/kdroidFilter/KosherKotlin).

It is on Maven Central. [Releases](https://github.com/jewnix/limudim-kotlin/releases) has the newest version:

```kotlin
implementation("io.github.jewnix:limudim-kotlin:0.1.0")
```

## Where it comes from

This is a port of part of [hebcal-learning](https://github.com/hebcal/hebcal-learning), by Michael J. Radwin and
Hebcal's contributors. Each Kotlin file is a translation of the TypeScript file of the same name, and the tests are
translated too. The tables and the names in every language are written from Hebcal's by a script. One more test
compares the text with Hebcal's own, in every language, for every day of a whole cycle and the first of every month
until 2100.

Not ported: the other schedules, and what the events carry only for Hebcal's own calendar (the links to Sefaria, the
memos, the categories and the registry of schedules), with the tests of those. Dates and Hebrew numerals come from
kotlinx-datetime and KosherKotlin. Hebcal's GPL libraries, `@hebcal/core` and `@hebcal/hdate`, are not in this library;
they only run beside hebcal-learning when the script writes the answers for the tests.

## Working on it

Everything runs in Docker:

```bash
docker compose run --rm gradle jvmTest ktlintCheck
```

On a computer where your user is not number 1000, set `HOST_UID` and `HOST_GID` first. The iPhone tests need a Mac:
`./gradlew iosSimulatorArm64Test`.

### When Hebcal has a new version

Dependabot opens a pull request that raises `@hebcal/learning` in `tools/hebcal/package.json`. The check then writes the
tables and the answers again with that version. If nothing changed, it passes and there is nothing to port. If
something did, it fails and shows the difference. Then, on that pull request's branch:

```bash
docker compose run --rm hebcal
```

Commit what it wrote and run the tests. A changed table is then done. When a test still fails, Hebcal changed a
calculation, and the change has to be ported by hand.

### Releasing a version

Publish a release on GitHub with a new tag in the form `v0.1.0`. The tag is the version: a workflow builds that version,
signs it and uploads it to [Maven Central](https://central.sonatype.com/publishing/deployments), where it waits until
someone presses Publish. A published version can never be changed or removed.

## License

[BSD-2-Clause](LICENSE), as hebcal-learning is. It depends on KosherKotlin, which is under the LGPL 2.1, so an app that
uses this library also ships KosherKotlin and has to keep to that license too.
