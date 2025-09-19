rootProject.name = "build-logic"

dependencyResolutionManagement {

    @Suppress("UnstableApiUsage")
    repositories {
        google()
        mavenCentral()

        maven {
            name = "backbaseRepo"
            url = uri("https://repo.backbase.com/repo")
            credentials(PasswordCredentials::class)
        }
        maven {
            url = uri("https://plugins.gradle.org/m2/")
        }
    }

    versionCatalogs {
        create("libs") { from("com.backbase.android.platform:catalog-third-parties:2024.10.03") }
    }
}

include(":convention")
apply(from = "gradleScripts/composites.gradle.kts")