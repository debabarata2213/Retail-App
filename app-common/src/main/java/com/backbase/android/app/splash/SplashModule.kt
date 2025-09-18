/*
* Created by Backbase R&D B.V. on 02/07/2024.
*/
package com.backbase.android.app.splash

import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.core.definition.Definition
import org.koin.core.module.Module

/**
 * Configures and registers dependencies for the splash screen module.
 *
 * This function sets up the dependencies required for the splash screen functionality
 * within a Koin [Module]. It allows you to provide custom implementations for the
 * splash animation provider and splash router through a lambda block that initializes
 * the [SplashDependenciesScope].
 *
 * The function also registers a `SplashViewModel` using Koin's `viewModel` function,
 * which depends on the `remoteConfigInitializer`, `appUpdaterUseCase`, and `splashRouter`.
 *
 * Example usage:
 * ```
 * splashModule {
 *     splashAnimationProvider = {
 *          SplashAnimationProvider {
 *              DeferredLottieDrawable.Resource(
 *                  rawResId = R.raw.splash_lottie
 *              ) {
 *                   repeatCount = LottieDrawable.RESTART
 *                   playAnimation()
 *                 }
 *           }
 *     }
 *     splashRouter = { MySplashRouter() }
 * }
 * ```
 *
 * @param block A lambda with [SplashDependenciesScope] as its receiver to configure
 *              custom definitions for splash screen dependencies.
 */
fun Module.splashModule(block: SplashDependenciesScope.() -> Unit) {
    val dependencies = SplashDependenciesScope().apply(block)
    factory(definition = dependencies.splashAnimationProvider)
    factory<SplashRouter>(definition = dependencies.splashRouter)
    viewModel {
        SplashViewModel(
            remoteConfigInitializer = get(),
            appUpdaterUseCase = get(),
            splashRouter = get()
        )
    }
}

/**
 * A scope class used to define dependencies for the Splash module.
 *
 * This class allows you to specify the providers for the animation, routing, and other
 * components required by the Splash feature.
 */
class SplashDependenciesScope internal constructor() {
    /**
     * The definition for the `SplashAnimationProvider`.*
     * This provider is responsible for providing animations used in the Splash screen.
     */
    lateinit var splashAnimationProvider: Definition<SplashAnimationProvider>

    /**
     * The definition for the `SplashRouter`.
     *
     * This router handles navigation from the Splash screen to other parts of the application.
     */
    lateinit var splashRouter: Definition<SplashRouter>
}
