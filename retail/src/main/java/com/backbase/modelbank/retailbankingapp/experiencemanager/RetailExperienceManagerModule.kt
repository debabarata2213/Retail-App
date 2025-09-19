package com.backbase.modelbank.retailbankingapp.experiencemanager

import com.backbase.android.app.AppRouting
import com.backbase.android.app.COMMON_API_ROOT_QUALIFIER
import com.backbase.android.app.COMMON_MAIN_COROUTINE_SCOPE_QUALIFIER
import com.backbase.android.app.apiRoot
import com.backbase.android.app.feature_filter.UserEntitlementFeature
import com.backbase.android.clients.planmanagerapiv1.api.UserPlansApi
import com.backbase.android.remoteconfig.RemoteConfig
import com.backbase.android.retail.journey.experience_manager.ExperienceManagerConfiguration
import com.backbase.android.retail.journey.experience_manager.ExperienceManagerJourney
import com.backbase.android.retail.journey.experience_manager.ExperienceManagerJourneyScope
import com.backbase.android.retail.journey.experience_manager.ExperienceManagerUseCase
import com.backbase.android.retail.journey.experience_manager.experiencemanagerscreen.ExperienceManagerNavigationAction
import com.backbase.android.retail.journey.experience_manager.gen2_client.Gen2ClientRemoteConfigExperienceManagerUseCaseImpl
import com.backbase.modelbank.retailbankingapp.experiencemanager.QuickActionQualifiers.EXPERIENCE_MANAGER_REMOTE_CONFIG
import kotlinx.coroutines.Dispatchers
import org.koin.core.definition.Definition
import org.koin.core.module.Module
import org.koin.core.qualifier.StringQualifier
import org.koin.dsl.module
import java.net.URI


/**
 * Provides a Koin module for configuring the [ExperienceManagerJourney] dependencies.
 *
 * @param block A lambda function to configure the dependencies.
 */
internal fun Module.experienceManagerModule(block: ExperienceManagerDependenciesScope.() -> Unit) {
    val dependencies = ExperienceManagerDependenciesScope().apply(block)

    scope<ExperienceManagerJourneyScope> {
        scoped {
            UserPlansApi(
                context = get(),
                moshi = get(),
                parser = get(),
                serverUri = URI.create("${apiRoot()}/plan-manager"),
                provider = get(),
                backbase = get(),
            )
        }

        scoped(qualifier = EXPERIENCE_MANAGER_REMOTE_CONFIG) {
            RemoteConfig(
                context = get(),
                serviceUri = URI.create("${get<String>(COMMON_API_ROOT_QUALIFIER)}/remote-config"),
                projectName = "backbase-retail-mobile",
                appName = "backbase-retail-android-us",
                dataProvider = get(),
                coroutineContext = Dispatchers.IO,
            )
        }
        scoped(definition = dependencies.experienceManagerConfiguration)
        scoped(definition = dependencies.experienceManagerUseCase)
        scoped(definition = dependencies.experienceManagerNavigationAction)
    }
}

internal object QuickActionQualifiers {
    val EXPERIENCE_MANAGER_REMOTE_CONFIG = StringQualifier("experienceManagerRemoteConfig")
}

/**
 * Creates a default Koin module for [ExperienceManagerJourney] with standard configurations.
 *
 * @return A Koin [Module] with [ExperienceManagerJourney] dependencies.
 */
internal fun experienceManagerModule(allowedFeatures: Set<UserEntitlementFeature>): Module =
    module {
        experienceManagerModule {
            experienceManagerConfiguration = {
                ExperienceManagerConfiguration {}
            }

            experienceManagerUseCase = {
                Gen2ClientRemoteConfigExperienceManagerUseCaseImpl(
                    userPlansApi = get(),
                    remoteConfig = get(qualifier = EXPERIENCE_MANAGER_REMOTE_CONFIG)
                )
            }

            experienceManagerNavigationAction = {
                ExperienceManagerNavigationActionImpl(
                    appRouting = get<AppRouting>(),
                    allowedFeatures = allowedFeatures,
                    menuConfiguration = get(),
                    context = get(),
                    overlaysManager = get(),
                    coroutineScope = get(qualifier = COMMON_MAIN_COROUTINE_SCOPE_QUALIFIER),
                    appRatingHandler = get(),
                    remoteConfig = get(qualifier = EXPERIENCE_MANAGER_REMOTE_CONFIG)
                )
            }

        }
    }

/**
 * A scope class for defining dependencies for the [ExperienceManagerJourney].
 */
internal class ExperienceManagerDependenciesScope {

    /**
     * The journey configuration for the [ExperienceManagerJourney].
     */
    lateinit var experienceManagerConfiguration: Definition<ExperienceManagerConfiguration>

    /**
     * The use case definition for the [ExperienceManagerUseCase] to be used within the scope.
     */
    lateinit var experienceManagerUseCase: Definition<ExperienceManagerUseCase>

    /**
     * The router used to navigate when the user finished experience manager Screen in [ExperienceManagerJourney].
     */
    lateinit var experienceManagerNavigationAction: Definition<ExperienceManagerNavigationAction>
}

