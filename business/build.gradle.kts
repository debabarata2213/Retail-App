import org.gradle.configurationcache.extensions.capitalized

plugins {
    alias(backbase.plugins.base.android.app)
    alias(backbase.plugins.backbase.sonar)
    alias(thirdPartyLibs.plugins.google.services)
    id("com.google.firebase.crashlytics") // TODO make it come from Backbase BOM
    alias(foundationLibs.plugins.visualiser)
    kotlin("kapt")
}

visualizer {
    themes {
        register("Theme.Backbase.Default") {
            jsonFile = layout.projectDirectory.file("themes/DefaultTokens.json")
        }
        register("Theme.Backbase.Thrive") {
            jsonFile = layout.projectDirectory.file("themes/ThriveTokens.json")
        }
    }
}

mobile {
    mobileCliConfigFile="${project.rootDir}/bb-mobile-cli-config.json"
}

BackbaseSonar {
    projectKey = "baas-devops-reference_android-banking-apps_business"
    projectName = "android-banking-apps-business"
}

android {
    namespace = "com.backbase.modelbank.businessbankingapp"

    defaultConfig {
        applicationId = "com.backbase.modelbank.businessbankingapp"

        testInstrumentationRunner = "com.kaspersky.kaspresso.runner.KaspressoRunner"

        versionCode = project.properties["versionCode"]?.toString()?.toIntOrNull() ?: 1
        versionName = project.properties["versionName"]?.toString() ?: "1.0.0"

        @Suppress("UnstableApiUsage")
        testOptions {
            execution = "ANDROIDX_TEST_ORCHESTRATOR"
            animationsDisabled = true
        }

        var matrixTestSuite = project.findProperty("testSuite")
        matrixTestSuite = matrixTestSuite?.toString()?.lowercase()

        when (matrixTestSuite) {
            "smoke", "regression" ->
                testInstrumentationRunnerArguments["class"] =
                    applicationId + "." + matrixTestSuite.toString().capitalized()
        }
        testInstrumentationRunnerArguments["clearPackageData"] = "true"
        testInstrumentationRunnerArguments["matrix_env"] =
            project.findProperty("matrix_env").toString()
    }

    flavorDimensions.addAll(listOf("business"))
    productFlavors {
        productFlavors.all {
            buildConfigField("Boolean", "IS_1RT", if (name.startsWith("1rt")) "true" else "false")
        }
        create("dev") {
            isDefault = true
            dimension = "business"
            applicationIdSuffix = ".dev"
        }
        create("stg") {
            dimension = "business"
            applicationIdSuffix = ".stg"
        }
        create("prod") {
            dimension = "business"
        }
        create("1rtDev") {
            dimension = "business"
            applicationIdSuffix = ".dev"
        }
        create("1rtStg") {
            dimension = "business"
            applicationIdSuffix = ".stg"
        }
        create("1rtProd") {
            dimension = "business"
        }
    }
}

dependencies {
    implementation(projects.appCommon)
    implementation(projects.uitestScreenCommon)

    //region Backbase libraries
    implementation(backbase.bundles.accounts)
    implementation(backbase.bundles.account.statements)
    implementation(backbase.bundles.access.control.client)
    implementation(backbase.bundles.appointments.journey)
    implementation(clientLibs.appointments.api.v1)
    implementation(backbase.bundles.approvals.dashboard.journey)
    implementation(backbase.bundles.arrangements.client.v2)
    implementation(backbase.bundles.authentication)
    implementation(backbase.bundles.cards.journey)
    implementation(backbase.bundles.carousel.banner)
    implementation(backbase.bundles.business.omnipayments.journey)
    implementation(backbase.bundles.cards.journey)
    implementation(backbase.bundles.carousel.banner)
    implementation(midTierLibs.retail.journey.common)
    implementation(midTierLibs.business.journeyCommon)
    implementation(midTierLibs.retail.journey.commonKoin)
    implementation(midTierLibs.retail.journey.test)
    implementation(midTierLibs.clients.coroutines)
    implementation(backbase.bundles.dashboard)
    implementation(midTierLibs.dashboard.core)
    implementation(backbase.bundles.feature.filter)
    implementation(backbase.bundles.more)
    implementation(backbase.bundles.overlays)
    implementation(backbase.bundles.business.mpj.journey)
    implementation(backbase.bundles.business.batches.journey)
    implementation(backbase.bundles.clients)
    implementation(backbase.bundles.workspaces)
    implementation(backbase.bundles.notifications.journey)
    implementation(backbase.bundles.push.notifications)
    implementation(backbase.bundles.retail.payments)
    implementation(backbase.bundles.rdc.journey)
    implementation(backbase.bundles.rdh.journey)
    implementation(clientLibs.remote.deposit.capturer.api)
    implementation(backbase.bundles.rtc.journey)
    implementation(clientLibs.rtc)
    implementation(foundationLibs.msdk)
    implementation(backbase.bundles.workspaces)
    implementation(foundationLibs.designSystem)
    implementation(backbase.bundles.user.profile)
    implementation(backbase.bundles.messages.journey)
    implementation(backbase.bundles.contacts)
    implementation(backbase.app.updater)
    implementation(foundationLibs.observability)
    implementation(backbase.push.notifications.core)
    implementation(backbase.push.notifications.firebase)
    implementation(midTierLibs.remoteConfig)
    implementation(foundationLibs.secureStorage)
    implementation(backbase.user.manager.client)
    implementation(backbase.user.manager.client.gen1)
    implementation(clientLibs.metric)
    implementation(clientLibs.messages)

    //Will be removed during 2025.10 breaking changes
    implementation(clientLibs.engagementPreferences)

    //endregion

    //region 3rd libraries
    coreLibraryDesugaring(thirdPartyLibs.coreLibraryDesugaring)
    implementation(thirdPartyLibs.androidx.navigation.uiKtx)
    implementation(thirdPartyLibs.androidx.navigation.fragmentKtx)
    implementation(thirdPartyLibs.deferredResources.lottie)
    implementation(thirdPartyLibs.google.services.gradle)
    implementation(thirdPartyLibs.glide)
    implementation(platform("com.google.firebase:firebase-bom:33.4.0")) //TODO bring to Backbase BOM
    implementation("com.google.firebase:firebase-analytics") //TODO bring to Backbase BOM
    implementation("com.google.firebase:firebase-crashlytics") //TODO bring to Backbase BOM
    implementation(backbase.paging.common)
    implementation(backbase.paging.runtime)
    //endregion

    //tests
    androidTestUtil(thirdPartyLibs.androidx.test.orchestrator)
    testImplementation(thirdPartyLibs.coroutines.test)
    testImplementation(thirdPartyLibs.mockK)
    testImplementation(thirdPartyLibs.koin.test)
    testImplementation(thirdPartyLibs.koin.test.junit4)
    //Move this to catalog libs
    androidTestImplementation("com.kaspersky.android-components:kaspresso:1.5.4")
    androidTestImplementation("com.kaspersky.android-components:kaspresso-allure-support:1.5.4")
    androidTestImplementation(thirdPartyLibs.compose.ui.test.junit4)
    // this will be replaced after this dependency is added to version catalog.
    testImplementation(thirdPartyLibs.truth)

    implementation("com.github.midorikocak:currency-picker-android:1.2.1")
    implementation("com.airbnb.android:epoxy:4.6.4")
    kapt("com.airbnb.android:epoxy-processor:4.6.4")

    implementation("com.backbase.android.design:country-core:4.0.1")
    implementation("com.backbase.android.design:country-icons:4.0.1")
}

val allureReportDirectory = "$buildDir/reports/allure-results"
val allureDownloadsDirectory = "/sdcard/Documents/allure-results"

task<Exec>("clearAllureResultOnEmulator") {
    executable("${android.adbExecutable}")
    args("shell", "rm", "-r", allureDownloadsDirectory)
}

task<Exec>("createAllureDirectoryOnEmulator") {
    executable("${android.adbExecutable}")
    args("shell", "mkdir", "-p", allureDownloadsDirectory)
}

task<Exec>("createLocalAllureReportDirectory") {
    commandLine("mkdir", "-p", allureReportDirectory)
}

task<Delete>("cleanLocalAllureReport") {
    delete(allureReportDirectory)
}

task<Exec>("fetchAllureReportFromEmulator") {
    dependsOn(
        tasks.named("cleanLocalAllureReport"),
        tasks.named("createLocalAllureReportDirectory"),
        tasks.named("createAllureDirectoryOnEmulator")
    )
    executable("${android.adbExecutable}")
    args("pull", "$allureDownloadsDirectory/.", allureReportDirectory)
    finalizedBy(tasks.named("clearAllureResultOnEmulator"))
}

val isSauceLabs: Boolean by extra {
    project.findProperty("sauceLabs")?.toString()?.toBoolean() ?: false
}

tasks.configureEach {
    if (name.contains("AndroidTest") && !isSauceLabs) {
        finalizedBy(tasks.named("fetchAllureReportFromEmulator"))
    }
}
