/*
 * Created by Backbase R&D B.V. on 01/10/2024.
 */
package com.backbase.android.app.overlay

import android.app.Application
import com.backbase.android.app.apiRoot
import com.backbase.android.clients.contentcardapiv1.api.OverlaysApi
import com.backbase.android.identity.journey.authentication.use_case.api.AuthenticationUseCase
import com.backbase.engagementchannels.banners.overlays.OverlaysConfiguration
import com.backbase.engagementchannels.banners.overlays.OverlaysManager
import com.backbase.engagementchannels.banners.overlays.usecase.OverlaysUseCase
import org.koin.core.definition.Definition
import org.koin.core.module.Module
import org.koin.core.parameter.emptyParametersHolder
import java.net.URI

/**
 * Configures and registers dependencies for the [OverlaysManager].
 *
 * This function sets up the dependencies required for the [OverlaysManager] functionality
 * within a Koin [Module]. It allows you to provide custom implementations for the
 * configuration with router and usecase through a lambda block that initializes
 * the [OverlayDependenciesScope].
 *
 * Example usage:
 * ```
 * overlayModule {
 *    overlaysUseCase = {
 *        ContentCardClient1OverlaysUseCaseImpl(getKoin().get<OverlaysApi>())
 *    }
 *    overlayConfiguration = OverlaysConfiguration {
 *        deepRouter = OverlaysDeepRouterImpl(getKoin().get<NotificationRouter>())
 *    }
 * }
 * ```
 *
 * @param block A lambda with [OverlayDependenciesScope] as its receiver to configure
 *              custom definitions for [OverlaysManager] dependencies.
 */
fun Module.overlayModule(block: OverlayDependenciesScope.() -> Unit) {
    val dependencies = OverlayDependenciesScope().apply(block)

    single {
        OverlaysApi(
            context = get<Application>(),
            moshi = get(),
            parser = get(),
            serverUri = URI("${apiRoot()}/content-card"),
            provider = get(),
            backbase = get()
        )
    }

    single(definition = dependencies.overlaysUseCase)
    single {
        OverlaysManager {
            configuration = dependencies.overlayConfiguration(this@single, emptyParametersHolder())
            overlaysUseCase = dependencies.overlaysUseCase(this@single, emptyParametersHolder())
        }.apply {
            isUserRegistered = get<AuthenticationUseCase>().isDeviceRegistered()
        }
    }
}

/**
 * A scope class used to define dependencies for the [OverlaysManager].
 *
 * This class allows you to specify the providers for the [OverlaysConfiguration], and [OverlaysUseCase]
 * components required by the [OverlaysManager].
 */
class OverlayDependenciesScope internal constructor() {

    /**
     * The configuration for the [OverlaysManager].
     */
    lateinit var overlayConfiguration: Definition<OverlaysConfiguration>

    /**
     * The use case for the [OverlaysManager].
     */
    lateinit var overlaysUseCase: Definition<OverlaysUseCase>
}
