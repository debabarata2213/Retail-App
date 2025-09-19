plugins {
    alias(thirdPartyLibs.plugins.android.lib)
    alias(thirdPartyLibs.plugins.kotlin.android)
    alias(thirdPartyLibs.plugins.poko)
}

android {
    namespace = "com.backbase.android.app"

    compileSdk = 35
    defaultConfig {
        minSdk = 26

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("proguard-rules.pro")
    }

    buildFeatures {
        viewBinding = true
    }

    compileOptions {
        isCoreLibraryDesugaringEnabled = true
    }

    kotlin {
        jvmToolchain(17)
    }

    @Suppress("UnstableApiUsage")
    testOptions {
        unitTests {
            isReturnDefaultValues = true
        }
    }

    // JUnit 5 will bundle in files with identical paths; exclude them
    packaging {
        resources.excludes.addAll(
            listOf(
                "META-INF/{AL2.0,LGPL2.1}",
                "META-INF/DEPENDENCIES",
                "META-INF/gradle/incremental.annotation.processors",
                "META-INF/NOTICE",
                "META-INF/LICENSE",
                "META-INF/LICENSE.md",
                "META-INF/LICENSE-notice.md",
                "META-INF/NOTICE",
                "META-INF/INDEX.LIST",
                "META-INF/AL2.0",
                "META-INF/LGPL2.1",
                "META-INF/ASL2.0",
                "META-INF/licenses/ASM",
                "META-INF/*.kotlin_module",
                "**/*.txt",
                "**/*.xml",
                "**/*.md",
                "**/*.properties",
            )
        )
    }
}

dependencies {
    // libs
    implementation(backbase.app.updater)
    implementation(backbase.bundles.feature.filter)
    implementation(foundationLibs.observability)
    implementation(backbase.push.notifications.core)
    implementation(backbase.push.notifications.interaction.usecase)
    implementation(midTierLibs.remoteConfig)
    implementation(foundationLibs.secureStorage)
    implementation(backbase.user.manager.client.gen1)
    implementation(clientLibs.metric)
    implementation(clientLibs.messages)

    // 3rd-parties libraries
    coreLibraryDesugaring(thirdPartyLibs.coreLibraryDesugaring)
    implementation(thirdPartyLibs.androidx.navigation.uiKtx)
    implementation(thirdPartyLibs.androidx.navigation.fragmentKtx)
    implementation(thirdPartyLibs.deferredResources.lottie)
    implementation(backbase.bundles.app.rating)


    testImplementation(thirdPartyLibs.coroutines.test)
    testImplementation(thirdPartyLibs.mockK)
    testImplementation(thirdPartyLibs.koin.test)
    testImplementation(thirdPartyLibs.koin.test.junit4)
    // this will be replaced after this dependency is added to version catalog.
    testImplementation("org.junit.jupiter:junit-jupiter-api:5.10.3")
    testImplementation(thirdPartyLibs.truth)

    // bundles
    implementation(backbase.bundles.authentication)
    implementation(midTierLibs.retail.journey.common)
    implementation(midTierLibs.business.journeyCommon)
    implementation(midTierLibs.retail.journey.commonKoin)
    implementation(midTierLibs.retail.journey.test)
    implementation(midTierLibs.clients.coroutines)
    implementation(backbase.bundles.more)
    implementation(backbase.bundles.overlays)
    implementation(backbase.bundles.workspaces)
    implementation(backbase.bundles.carousel.banner)

    //Will be removed during 2025.10 breaking changes
    implementation(clientLibs.engagementPreferences)

    implementation("com.backbase.android.identity:identitysdk:8.0.0")


}