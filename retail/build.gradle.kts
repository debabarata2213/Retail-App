import org.gradle.configurationcache.extensions.capitalized

plugins {
    alias(backbase.plugins.base.android.app)
    alias(thirdPartyLibs.plugins.google.services)
    alias(backbase.plugins.backbase.sonar)
    id("com.google.android.libraries.mapsplatform.secrets-gradle-plugin")
    id("com.google.firebase.crashlytics") // TODO make it come from Backbase BOM
    alias(foundationLibs.plugins.visualiser)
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
    mobileCliConfigFile = "${project.rootDir}/bb-mobile-cli-config.json"
}

BackbaseSonar {
    projectKey = "baas-devops-reference_android-banking-apps_retail"
    projectName = "android-banking-apps-retail"
}

android {
    val googleMapApiKey = "unknown"
    namespace = "com.backbase.modelbank.retailbankingapp"

    defaultConfig {
        applicationId = "com.backbase.modelbank.retailbankingapp"
        manifestPlaceholders["googleMapApiKey"] = googleMapApiKey

        testInstrumentationRunner = "com.kaspersky.kaspresso.runner.KaspressoRunner"
        testInstrumentationRunnerArguments["clearPackageData"] = "true"

        versionCode = project.properties["versionCode"]?.toString()?.toIntOrNull() ?: 1
        versionName = project.properties["versionName"]?.toString() ?: "1.0.0"

        val googleMapsApiKey = System.getProperty("GOOGLE_MAPS_API_KEY") ?: "unknown"
        manifestPlaceholders["GOOGLE_MAPS_API_KEY"] = googleMapsApiKey
        buildConfigField("String", "GOOGLE_MAPS_API_KEY", "\"${googleMapsApiKey}\"")

        val identityMailosaurApiKey = System.getProperty("IDENTITY_MAILOSAUR_API_KEY") ?: "unknown"
        manifestPlaceholders["IDENTITY_MAILOSAUR_API_KEY"] = identityMailosaurApiKey
        buildConfigField("String", "IDENTITY_MAILOSAUR_API_KEY", "\"${identityMailosaurApiKey}\"")

        val shouldMockGooglePayApp = project.findProperty("mockGooglePayApp")?.toString() ?: "true"
        manifestPlaceholders["antelop_mock_google_pay"] = shouldMockGooglePayApp
        manifestPlaceholders["antelop_application_id"] = "<add-your-app-key-for-dev-here>"
        manifestPlaceholders["antelop_issuer_id"] = "<add-your-issuer-id-for-dev-here>"

        var matrixTestSuite = project.findProperty("testSuite")
        matrixTestSuite = matrixTestSuite?.toString()?.lowercase()

        when (matrixTestSuite) {
            "smoke", "regression" ->
                testInstrumentationRunnerArguments["class"] =
                    applicationId + ".test." + matrixTestSuite.toString().capitalized()
        }

        testInstrumentationRunnerArguments["matrix_env"] =
            project.findProperty("matrix_env").toString()
    }

    flavorDimensions.addAll(listOf("retail"))
    productFlavors {
        create("dev") {
            dimension = "retail"
            applicationIdSuffix = ".dev"
        }
        create("stg") {
            dimension = "retail"
            applicationIdSuffix = ".stg"

            manifestPlaceholders["antelop_application_id"] = "4194500585191463807"
            manifestPlaceholders["antelop_issuer_id"] = "backbase_us"
        }
        create("prod") {
            dimension = "retail"
            isDefault = true

            manifestPlaceholders["antelop_application_id"] = "2082383824699197433"
            manifestPlaceholders["antelop_issuer_id"] = "backbase_us"
        }
        create("integration") {
            dimension = "retail"
            applicationIdSuffix = ".dev"
        }
        create("1rtDev") {
            dimension = "retail"
            applicationIdSuffix = ".dev"

            manifestPlaceholders["antelop_application_id"] = "2313494511383460953"
            manifestPlaceholders["antelop_issuer_id"] = "backbase"
        }
        create("1rtStg") {
            dimension = "retail"
            applicationIdSuffix = ".stg"

            manifestPlaceholders["antelop_application_id"] = "4194500585191463807"
            manifestPlaceholders["antelop_issuer_id"] = "backbase_us"
        }
        create("1rtProd") {
            dimension = "retail"

            manifestPlaceholders["antelop_application_id"] = "2082383824699197433"
            manifestPlaceholders["antelop_issuer_id"] = "backbase_us"
        }
    }

    @Suppress("UnstableApiUsage")
    testOptions {
        animationsDisabled = true
        execution = "ANDROIDX_TEST_ORCHESTRATOR"
    }

    packaging {
        jniLibs {
            keepDebugSymbols += setOf("**/libscm.so")
            useLegacyPackaging = true
        }
        resources {
            excludes += "META-INF/versions/9/OSGI-INF/MANIFEST.MF"
        }
    }
}

@Suppress("UnstableApiUsage")
configurations {
    all {
        exclude("com.google.protobuf", "protobuf-javalite")
    }
}

dependencies {
    implementation(projects.appCommon)
    implementation(projects.uitestScreenCommon)

    //region Backbase libraries
    // bundles
    implementation(backbase.bundles.accounts)
    implementation(backbase.bundles.account.statements)
    implementation(backbase.bundles.access.control.client)
    implementation(backbase.bundles.appointments.journey)
    implementation(clientLibs.appointments.api.v1)
    implementation(backbase.bundles.arrangements.client.v2)
    implementation(backbase.bundles.authentication)
    implementation(backbase.bundles.bill.pay)
    implementation(clientLibs.bill.pay.integrator.api)
    implementation(backbase.bundles.cards.journey)
    implementation(backbase.bundles.carousel.banner)
    implementation(backbase.bundles.credit.score)
    implementation(clientLibs.creditScore)
    implementation(midTierLibs.retail.journey.common)
    implementation(midTierLibs.business.journeyCommon)
    implementation(midTierLibs.retail.journey.commonKoin)
    implementation(midTierLibs.retail.journey.test)
    implementation(midTierLibs.clients.coroutines)
    implementation(backbase.bundles.contacts)
    implementation(backbase.bundles.dashboard)
    implementation(midTierLibs.dashboard.core)
    implementation(backbase.bundles.digital.investing)
    implementation(midTierLibs.wealth.common.core)
    implementation(backbase.bundles.di.dashboard)
    implementation(backbase.bundles.direct.deposit.switch)
    implementation(clientLibs.direct.deposit.switch.api)
    implementation(backbase.bundles.experience.manager)
    implementation(backbase.bundles.feature.filter)
    implementation(backbase.bundles.financial.insights)
    implementation(clientLibs.budget.planner.api)
    implementation(clientLibs.income.expense.analyzer.api)
    implementation(clientLibs.transaction.category.api.v2)
    implementation(clientLibs.transaction.api.v2)
    implementation(backbase.bundles.flow)
    implementation(backbase.bundles.households)
    implementation(clientLibs.household.manager.api)
    implementation(backbase.bundles.locale.selector)
    implementation(backbase.bundles.messages.journey)
    implementation(backbase.bundles.more)
    implementation(backbase.bundles.notifications.journey)
    implementation(backbase.bundles.overlays)
    implementation(backbase.bundles.places)
    implementation(clientLibs.places)
    implementation(backbase.bundles.pockets)
    implementation(clientLibs.pocket.tailor.api)
    implementation(clientLibs.payment.order.api.v3)
    implementation(clientLibs.transaction.api.v3)
    implementation(backbase.bundles.push.notifications)
    implementation(backbase.bundles.rdc.journey)
    implementation(backbase.bundles.rdh.journey)
    implementation(clientLibs.remote.deposit.capturer.api)
    implementation(backbase.bundles.retail.payments)
    implementation(backbase.bundles.rtc.journey)
    implementation(clientLibs.rtc)
    implementation(foundationLibs.msdk)
    implementation(backbase.bundles.workspaces)
    implementation(foundationLibs.designSystem)
    implementation(backbase.bundles.user.profile)
    implementation(clientLibs.metric)
    implementation(clientLibs.messages)

    //Will be removed during 2025.10 breaking changes
    implementation(clientLibs.engagementPreferences)

    // libraries
    implementation(backbase.app.updater)
    implementation(foundationLibs.observability)
    implementation(midTierLibs.remoteConfig)
    implementation(foundationLibs.secureStorage)
    implementation(backbase.self.enrollment.journey)
    implementation(backbase.user.manager.client)
    implementation(backbase.user.manager.client.gen1)
    implementation(backbase.google.play.services.code.scanner)
    //endregion

    //region 3rd libraries
    coreLibraryDesugaring(thirdPartyLibs.coreLibraryDesugaring)
    implementation(thirdPartyLibs.androidx.navigation.uiKtx)
    implementation(thirdPartyLibs.androidx.navigation.fragmentKtx)
    implementation(thirdPartyLibs.deferredResources.lottie)
    implementation(thirdPartyLibs.google.services.gradle)
    implementation(thirdPartyLibs.glide)
    implementation(platform("com.google.firebase:firebase-bom:33.5.0")) //TODO bring to Backbase BOM
    implementation("com.google.firebase:firebase-analytics") //TODO bring to Backbase BOM
    implementation("com.google.firebase:firebase-crashlytics") //TODO bring to Backbase BOM
    implementation(backbase.paging.common)
    implementation(backbase.paging.runtime)
    testImplementation(backbase.authentication.journey.fake)
    testImplementation(thirdPartyLibs.coroutines.test)
    testImplementation(thirdPartyLibs.mockK)
    testImplementation(thirdPartyLibs.koin.test)
    testImplementation(thirdPartyLibs.koin.test.junit4)
    testImplementation(thirdPartyLibs.robolectric)
    testImplementation(thirdPartyLibs.truth)

    "1rtDevImplementation"(thirdPartyLibs.entrust.universal.sdk.debug)
    "stgImplementation"(thirdPartyLibs.entrust.us.sdk.debug)
    "1rtStgImplementation"(thirdPartyLibs.entrust.us.sdk.debug)
    "prodImplementation"(thirdPartyLibs.entrust.us.sdk)
    "1rtProdImplementation"(thirdPartyLibs.entrust.us.sdk)
    //endregion

    androidTestUtil(thirdPartyLibs.androidx.test.orchestrator)
    androidTestImplementation(thirdPartyLibs.coroutines.test)
    androidTestImplementation(thirdPartyLibs.coroutines.test.jvm)
    androidTestImplementation(thirdPartyLibs.compose.ui.test.junit4)
    androidTestImplementation(backbase.locale.selector.journey)
    androidTestImplementation(backbase.self.enrollment.journey)
    androidTestImplementation(backbase.rdc.journey)
    androidTestImplementation(backbase.bundles.flow.testing)
    androidTestImplementation("com.kaspersky.android-components:kaspresso:1.5.4")
    androidTestImplementation("com.kaspersky.android-components:kaspresso-allure-support:1.5.4")
    androidTestImplementation(thirdPartyLibs.compose.ui.test.junit4)


    implementation("com.backbase.android.design:country-core:4.0.1")
    implementation("com.backbase.android.design:country-icons:4.0.1")

    implementation("com.backbase.android.retail.journey:more-journey:8.0.1")

    implementation("com.backbase.android.identity:identitysdk:8.0.0")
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
