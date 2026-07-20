import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    kotlin("multiplatform") version "2.4.10"
    id("com.android.kotlin.multiplatform.library") version "9.3.0"
    kotlin("plugin.serialization") version "2.3.20"
    `maven-publish`
}

group = "dev.softikk.acksy-entities"
version = "1.0.0"

kotlin {
    jvmToolchain(25)

    android {
        namespace = "dev.softikk.acksy.entities"
        compileSdk = 35
        minSdk = 24
    }

    jvm()

    sourceSets {
        commonMain.dependencies {
            implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.11.0")
            implementation("org.jetbrains.kotlinx:kotlinx-datetime:0.8.0")
        }
    }
}

publishing {
    publications {
        withType<MavenPublication>().configureEach {
            artifactId = if (name == "kotlinMultiplatform") {
                "acksy-entities"
            } else {
                "acksy-entities-$name"
            }
        }
    }
}