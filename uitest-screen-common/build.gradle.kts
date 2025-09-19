plugins {
    alias(thirdPartyLibs.plugins.android.lib)
    alias(thirdPartyLibs.plugins.kotlin.android)
}

android {
    namespace = "com.backbase.android.uitest.screen"

    compileSdk = 35
    defaultConfig {
        minSdk = 26

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("consumer-rules.pro")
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
    implementation(projects.appCommon)

    implementation(thirdPartyLibs.androidx.uiAutomator)
    implementation(thirdPartyLibs.koin.core)
    implementation(midTierLibs.retail.journey.test)
    implementation(foundationLibs.secureStorage)

    //Journeys
    implementation(backbase.bundles.accounts)
    implementation(backbase.bundles.account.statements)
    implementation(backbase.bundles.appointments.journey)
    implementation(backbase.bundles.authentication)
    implementation(backbase.bundles.business.batches.journey)
    implementation(backbase.bundles.business.mpj.journey)
    implementation(backbase.bundles.business.omnipayments.journey)
    implementation(backbase.bundles.cards.journey)
    implementation(backbase.bundles.clients)
    implementation(backbase.bundles.contacts)
    implementation(backbase.bundles.dashboard)
    implementation(backbase.bundles.digital.investing)
    implementation(backbase.bundles.di.dashboard)
    implementation(backbase.bundles.financial.insights)
    implementation(backbase.bundles.households)
    implementation(backbase.bundles.more)
    implementation(backbase.bundles.messages.journey)
    implementation(backbase.bundles.rdc.journey)
    implementation(backbase.bundles.rdh.journey)
    implementation(backbase.bundles.contacts)
    implementation(backbase.bundles.retail.payments)
    implementation(backbase.bundles.rtc.journey)
    implementation(backbase.bundles.pockets)
    implementation(backbase.bundles.push.notifications)
    implementation(backbase.bundles.notifications.journey)
    implementation(backbase.bundles.carousel.banner)
    implementation(backbase.bundles.user.profile)
    implementation(backbase.bundles.workspaces)
    implementation(backbase.bundles.approvals.dashboard.journey)

    //Will be removed during 2025.10 breaking changes
    implementation(clientLibs.engagementPreferences)

    implementation(backbase.kakao)

    implementation("com.backbase.android.business.test:test-library:1.1.0")

    //region 3rd libraries
    implementation(thirdPartyLibs.androidx.navigation.fragmentKtx)
    implementation(thirdPartyLibs.androidx.navigation.uiKtx)
    implementation(thirdPartyLibs.compose.ui.test.junit4)
    implementation("androidx.test.espresso:espresso-web:3.6.1")
    implementation("com.mailosaur:mailosaur-java:8.3.0")

    androidTestImplementation(thirdPartyLibs.compose.ui.test.junit4)
    coreLibraryDesugaring(thirdPartyLibs.coreLibraryDesugaring)
}
