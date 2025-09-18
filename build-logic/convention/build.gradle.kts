plugins {
    `kotlin-dsl`
}

dependencies {
    implementation(libs.agp)
    implementation(libs.kotlin.gradle.plugin)
    implementation(libs.sonarqube)
}

gradlePlugin {
    plugins {
        register("com.backbase.android.application") {
            id = "com.backbase.android.application"
            implementationClass = "com.backbase.android.AndroidApplicationPlugin"
        }
        register("BackbaseSonar") {
            id = "com.backbase.android.sonar"
            implementationClass = "com.backbase.android.BackbaseSonarPlugin"
        }
    }
}
