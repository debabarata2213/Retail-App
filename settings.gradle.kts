enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

rootProject.name = "android-banking-apps"

// settings.gradle.kts in android-banking-apps

pluginManagement {
    includeBuild("build-logic")

    repositories {
        google()
        gradlePluginPortal()
        mavenCentral()
        maven {
            name = "backbaseRepo"
            url = uri("https://repo.backbase.com/repo")
            credentials(PasswordCredentials::class)
        }
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version("0.5.0")
}

include(":app-common")
include(":business")
include(":retail")
include(":uitest-screen-common")

dependencyResolutionManagement {

    @Suppress("UnstableApiUsage")
    repositories {
        google()
        mavenCentral()
        maven { setUrl("https://jitpack.io") }
        maven {
            name = "backbaseRepo"
            url = uri("https://repo.backbase.com/repo")
            credentials(PasswordCredentials::class)
        }

        exclusiveContent {
            forRepository {
                maven {
                    url = uri("https://jitpack.io")
                }
            }
            filter {
                includeGroup("com.github.PhilJay")
                includeGroup("com.github.midorikocak")
            }
        }

        exclusiveContent {
            forRepository {
                maven {
                    url = uri("https://repo.mobile.jumio.ai")
                }
            }
            filter {
                includeGroup("com.jumio.android")
                includeGroup("com.iproov.sdk")
            }
        }
    }

    versionCatalogs {
        create("thirdPartyLibs") { from("com.backbase.android.platform:catalog-third-parties:2025.07.01") }
        create("foundationLibs") { from("com.backbase.android.platform:catalog-foundation:2025.07.04") }
        create("midTierLibs") { from("com.backbase.android.platform:catalog-mid-tier:2025.07.02") }
        create("clientLibs") { from("com.backbase.android.platform:catalog-clients:2025.07.03") }
        create("backbase") {
            from(files("gradle/backbase.versions.toml"))
        }
    }
}
