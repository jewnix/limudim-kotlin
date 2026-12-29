import org.gradle.jvm.tasks.Jar
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.ktlint)
    alias(libs.plugins.maven.publish)
}

group = "io.github.jewnix"

kotlin {
    explicitApi()

    // Android apps use the JVM library: nothing here needs Android itself.
    jvm {
        compilerOptions {
            jvmTarget = JvmTarget.JVM_17
        }
    }
    iosArm64()
    iosSimulatorArm64()

    sourceSets {
        commonMain.dependencies {
            api(libs.kotlinx.datetime)
            // The Hebrew numerals, and two masechtos that Hebcal translates elsewhere.
            implementation(libs.kosherkotlin)
        }
        commonTest.dependencies {
            implementation(kotlin("test"))
        }
    }
}

// The Jar that Gradle imports by itself is a narrower one, which leaves out the iPhone libraries' jars.
tasks.withType<Jar>().configureEach {
    from("LICENSE") { into("META-INF") }
}

mavenPublishing {
    publishToMavenCentral()
    signAllPublications()

    pom {
        name = "limudim-kotlin"
        description = "Daily learning schedules (Amud Yomi, Mishna Yomis, daily Rambam) for Kotlin Multiplatform"
        url = "https://github.com/jewnix/limudim-kotlin"
        licenses {
            license {
                name = "BSD-2-Clause"
                url = "https://opensource.org/license/bsd-2-clause"
            }
        }
        developers {
            developer {
                id = "jewnix"
                name = "David Twersky"
                url = "https://github.com/jewnix"
            }
        }
        scm {
            url = "https://github.com/jewnix/limudim-kotlin"
            connection = "scm:git:https://github.com/jewnix/limudim-kotlin.git"
        }
    }
}
