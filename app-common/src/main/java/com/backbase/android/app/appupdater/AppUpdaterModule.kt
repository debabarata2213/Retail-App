/*
* Created by Backbase R&D B.V. on 15/07/2024.
*/
package com.backbase.android.app.appupdater

import com.backbase.android.updater.AppUpdaterConfiguration
import com.backbase.android.updater.AppUpdaterJourneyScope
import com.backbase.android.updater.AppUpdaterRouter
import com.backbase.android.updater.usecase.AppUpdaterUseCase
import org.koin.core.definition.Definition
import org.koin.core.module.Module

/**
 * Configures and registers dependencies for the app updater module.
 *
 * This function allows you to set up the dependencies required for the app updater
 * functionality within a Koin [Module]. You can provide
 * custom implementations for the updater use case, configuration, and router
 * by passing a block that initializes the [AppUpdaterDependenciesScope].
 *
 * Example usage:
 * ```
 * appUpdaterModule {
 *     configuration = { ... }
 *     appUpdaterRouter = { ... }
 *     appUpdaterUseCase = { ... }
 * }
 * ```
 *
 * @receiver The Koin [Module] in which to register the app updater dependencies.
 * @param block A lambda with [AppUpdaterDependenciesScope] as its receiver to configure
 *              custom definitions for app updater dependencies.
 */
fun Module.appUpdaterModule(block: AppUpdaterDependenciesScope.() -> Unit) {
    val dependencies = AppUpdaterDependenciesScope().apply(block)
    single<AppUpdaterUseCase>(definition = dependencies.appUpdaterUseCase)
    scope<AppUpdaterJourneyScope> {
        scoped(definition = dependencies.configuration)
        factory<AppUpdaterRouter>(definition = dependencies.appUpdaterRouter)
    }
}

/**
 * A scope for defining dependencies required by the app updater module.
 *
 * This class holds the definitions for the various components necessary for the
 * app updater feature, including the use case, router, and configuration. These
 * definitions are intended to be set via a lambda block passed to the
 * [appUpdaterModule] function.
 */
class AppUpdaterDependenciesScope internal constructor() {
    /**
     * The definition for the [AppUpdaterConfiguration] to be used within the scope.
     */
    lateinit var configuration: Definition<AppUpdaterConfiguration>

    /**
     * The definition for the [AppUpdaterRouter] responsible for navigation related to the app updater feature.
     */
    lateinit var appUpdaterRouter: Definition<AppUpdaterRouter>

    /**
     * The definition for the [AppUpdaterUseCase] which contains the business logic for updating the app.
     */
    lateinit var appUpdaterUseCase: Definition<AppUpdaterUseCase>
}
