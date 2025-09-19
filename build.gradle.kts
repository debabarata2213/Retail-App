// Top-level build file where you can add configuration options common to all sub-projects/modules.
repositories {
     mavenCentral()
    maven {
        url =uri("https://repo.backbase.com/android-identity")
        credentials {
            username = "cloudkaptan_20260208"
            password = "AP8XPGdkHaX6fN7X5rooeJLD1gTwvkAiJhMXT"
        }
    }
}
plugins {
    alias(backbase.plugins.mobile.plugin) apply false
    alias(thirdPartyLibs.plugins.android.app) apply false
    alias(thirdPartyLibs.plugins.android.lib) apply false
    alias(thirdPartyLibs.plugins.google.services) apply false
    alias(thirdPartyLibs.plugins.kotlin.android) apply false
    alias(thirdPartyLibs.plugins.kotlin.parcelize) apply false
    alias(thirdPartyLibs.plugins.poko) apply false
    alias(thirdPartyLibs.plugins.sonarqube) apply false
    id("com.google.android.libraries.mapsplatform.secrets-gradle-plugin") version("2.0.1")
    id("com.google.firebase.crashlytics") version "3.0.2" apply false //TODO bring to backbase BOM
    alias(foundationLibs.plugins.visualiser) apply false
}
allprojects {
    configurations.all {
       // todo remove these changes, added for just to avoid compile error before rc versions.
        exclude(group = "com.backbase.android.journey", module = "dashboard-core")

        resolutionStrategy {
            force(foundationLibs.msdk)
        }
    }
}