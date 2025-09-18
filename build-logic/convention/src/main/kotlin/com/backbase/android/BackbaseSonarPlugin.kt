package com.backbase.android

import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.getByType
import org.sonarqube.gradle.SonarExtension

open class BackbaseSonarExtension {
    var projectKey: String = ""
    var projectName: String = ""
}

class BackbaseSonarPlugin : Plugin<Project> {

    override fun apply(project: Project) {
        with(project) {
            plugins.apply("org.sonarqube")

            setupSonarQube()
        }
    }

    private fun Project.setupSonarQube() {
        val extension =
            project.extensions.create("BackbaseSonar", BackbaseSonarExtension::class.java)

        extensions.getByType<SonarExtension>().run {
            properties {
                property("sonar.host.url", "https://sonarcloud.io")
                property("sonar.organization", "baas-devops-reference")
                property("sonar.projectKey", extension.projectKey)
                property("sonar.projectName", extension.projectName)
                property("sonar.projectVersion", "${project.version}")

                val branch: String = System.getenv("GIT_BRANCH") ?: "unknown"
                val pullRequestId: String? = System.getenv("PULL_REQUEST_ID")
                val targetBranch: String = System.getenv("GIT_BRANCH_DEST") ?: "unknown"

                if (pullRequestId != null) {
                    property("sonar.pullrequest.key", pullRequestId)
                    property("sonar.pullrequest.branch", branch)
                    property("sonar.pullrequest.base", targetBranch)
                } else {
                    property("sonar.branch.name", branch)
                }

                property("sonar.sourceEncoding", "UTF-8")
                // fixme take paths of the sources from android extension
                property(
                    "sonar.sources",
                    layout.projectDirectory.files("src/main/java", "src/main/kotlin")
                        .filter { it.exists() }
                        .map { it.absolutePath }
                )
                property(
                    "sonar.java.binaries",
                    "build/intermediates/javac/debug/classes,build/tmp/kotlin-classes/debug"
                )

                property("sonar.android.lint.reportPaths", "build/reports/lint-results.xml")
                // ignore coverage until we have
                property("sonar.coverage.exclusions", "**/*")
                //ignore these files for duplication
                property("sonar.cpd.exclusions", "**/PaymentWizard.kt, **/Sepa.kt, **/International.kt, **/USWire.kt")
            }
        }
    }
}
