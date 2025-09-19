package com.backbase.android

import com.android.build.api.dsl.CommonExtension
import com.android.build.gradle.internal.dsl.BaseAppModuleExtension
import org.gradle.api.JavaVersion
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.dsl.KotlinAndroidProjectExtension
import org.jetbrains.kotlin.gradle.dsl.KotlinJvmProjectExtension
import org.jetbrains.kotlin.gradle.dsl.KotlinTopLevelExtension

class AndroidApplicationPlugin : Plugin<Project> {

    override fun apply(target: Project) = with(target) {
        with(pluginManager) {
            apply("com.android.application")
            apply("org.jetbrains.kotlin.android")
            apply("org.jetbrains.kotlin.plugin.parcelize")
            apply("dev.drewhamilton.poko")
            apply("common.gradle.plugin.bb-mobile")
        }

        extensions.configure<BaseAppModuleExtension> {
            configureAndroidSdk { targetSdk -> defaultConfig.targetSdk = targetSdk }

            defaultConfig {
                multiDexEnabled = true

                vectorDrawables { useSupportLibrary = true }
            }

            buildFeatures {
                viewBinding = true
                buildConfig = true
            }

            signingConfigs {
                getByName("debug") {
                    // a common debug keystore so that everyone has the same keystore
                    // and can use features that depend on it.
                    storeFile = file("../debug.keystore")
                }
            }

            buildTypes {
                release {
                    isDebuggable = false
                    isMinifyEnabled = false //TODO turn back on and fix minifying
                    isShrinkResources = false //TODO turn back on and fix minifying

                    proguardFiles(
                        getDefaultProguardFile("proguard-android-optimize.txt"),
                        "proguard-rules.pro"
                    )

                    buildConfigField(type = "Boolean", name = "DEBUG_MODE", value = "false")
                }
                debug {
                    isDebuggable = true
                    isMinifyEnabled = false
                    isShrinkResources = false

                    buildConfigField(type = "Boolean", name = "DEBUG_MODE", value = "true")

                    signingConfig = signingConfigs.getByName("debug")
                }
            }

            compileOptions {
                isCoreLibraryDesugaringEnabled = true

                sourceCompatibility(JavaVersion.VERSION_17)
                targetCompatibility(JavaVersion.VERSION_17)
            }

            configureKotlin<KotlinAndroidProjectExtension>()

            @Suppress("UnstableApiUsage")
            testOptions {
                animationsDisabled = true
                unitTests {
                    isReturnDefaultValues = true
                    all {
                        it.jvmArgs = listOf(
                            "--add-opens=java.base/java.lang=ALL-UNNAMED",
                            "--add-opens=java.base/java.lang.reflect=ALL-UNNAMED"
                        )
                    }
                }
            }

            // JUnit 5 will bundle in files with identical paths; exclude them
            packaging {
                resources.excludes.addAll(
                    listOf(
                        "MANIFEST.MF",
                        "META-INF/{AL2.0,LGPL2.1}",
                        "META-INF/core_release.kotlin_module",
                        "META-INF/DEPENDENCIES",
                        "META-INF/gradle/incremental.annotation.processors",
                        "META-INF/journey-common_release.kotlin_module",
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
    }

    private fun CommonExtension<*, *, *, *, *, *>.configureAndroidSdk(block: (targetSdk: Int) -> Unit) {
        buildToolsVersion = "35.0.0"

        compileSdk = 35
        block(35)

        defaultConfig { minSdk = 26 }
    }

    private inline fun <reified T : KotlinTopLevelExtension> Project.configureKotlin() =
        configure<T> {
            when (this) {
                is KotlinAndroidProjectExtension -> compilerOptions
                is KotlinJvmProjectExtension -> compilerOptions
                else -> TODO(reason = "Unsupported project extension $this ${T::class}")
            }.apply { jvmTarget.set(JvmTarget.JVM_17) }
        }
}