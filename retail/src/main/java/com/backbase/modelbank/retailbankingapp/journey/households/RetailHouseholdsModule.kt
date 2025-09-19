package com.backbase.modelbank.retailbankingapp.journey.households

import android.app.Application
import com.backbase.android.app.AppRouting
import com.backbase.android.app.apiRoot
import com.backbase.android.clients.householdmanagerapiv1.api.ParticipantsApi
import com.backbase.android.retail.journey.households.HouseholdsJourney
import com.backbase.android.retail.journey.households.HouseholdsJourneyConfiguration
import com.backbase.android.retail.journey.households.HouseholdsJourneyScope
import com.backbase.android.retail.journey.households.gen_client.HouseholdsUseCaseImpl
import com.backbase.android.retail.journey.households.participant.ParticipantListScreenConfiguration
import com.backbase.android.retail.journey.households.participant.ParticipantListScreenCreateAccountNavigationAction
import com.backbase.android.retail.journey.households.participant.ParticipantListScreenOnParticipantSelectedAction
import com.backbase.android.retail.journey.households.usecase.HouseholdsUseCase
import org.koin.core.definition.Definition
import org.koin.core.module.Module
import org.koin.dsl.module
import java.net.URI

/**
 * Configures dependency injection for the Households journey.
 *
 * This function enables customization of Households components by providing definitions for:
 * - [HouseholdsJourneyConfiguration]: Configuration of the [HouseholdsJourney].
 * - [HouseholdsUseCase]: Use case for core Household interactions.
 * - [ParticipantListScreenOnParticipantSelectedAction]: Action to navigate when participant selected in participants list screen.
 * - [ParticipantListScreenCreateAccountNavigationAction]: Action to navigate when create new account clicked in participants list screen..
 *
 * It utilizes an [HouseholdsDependenciesScope] to collect these definitions and ensures they are
 * properly scoped within the [HouseholdsJourneyScope] using Koin.
 *
 * @param block The lambda for defining [HouseholdsJourney] dependencies.
 */
internal fun Module.householdsModule(
    block: HouseholdsDependenciesScope.() -> Unit
) {
    val dependencies = HouseholdsDependenciesScope().apply(block)
    scope<HouseholdsJourneyScope> {
        scoped {
            ParticipantsApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = URI.create("${apiRoot()}/household-manager"),
                provider = get(),
                backbase = get()
            )
        }
        scoped(definition = dependencies.journeyConfiguration)
        scoped(definition = dependencies.householdsUseCase)
        scoped(definition = dependencies.participantListScreenOnParticipantSelectedAction)
        scoped(definition = dependencies.participantListScreenCreateAccountNavigationAction)
    }

}


/**
 * Provides a default Koin [Module] for the [HouseholdsJourney].
 *
 * This function establishes a standard configuration with default implementations:
 * - [HouseholdsJourneyConfiguration]: A basic configuration.
 * - [HouseholdsUseCase]: Uses [HouseholdsUseCaseImpl] for Household operations, utilizing the provided APIs.
 * - [ParticipantListScreenOnParticipantSelectedAction]: Uses [ParticipantListScreenOnParticipantSelectedActionImpl] for navigation.
 * - [ParticipantListScreenCreateAccountNavigationAction]: Uses [ParticipantListScreenCreateAccountNavigationActionImpl] for navigation.
 *
 * This function can be used directly for a default setup or as a foundation for customization.
 *
 * @return A Koin [Module] with default [HouseholdsJourney] dependencies.
 */
internal fun householdsModule(): Module = module {
    householdsModule {
        journeyConfiguration = {
            defaultHouseholdsJourneyConfiguration()
        }
        householdsUseCase = {
            HouseholdsUseCaseImpl(
                participantApi = get<ParticipantsApi>()
            )
        }
        participantListScreenOnParticipantSelectedAction = {
            ParticipantListScreenOnParticipantSelectedActionImpl(appRouting = get<AppRouting>())
        }
        participantListScreenCreateAccountNavigationAction = {
            ParticipantListScreenCreateAccountNavigationActionImpl(appRouting = get<AppRouting>())
        }
    }
}

/**
 * A scope class used to define dependencies for the Households module.
 *
 * This class allows you to specify the providers for the configuration and usecase
 * required by the Households feature.
 */
internal class HouseholdsDependenciesScope internal constructor() {
    /**
     * The definition for the [HouseholdsJourneyConfiguration] to be used within the scope.
     */
    lateinit var journeyConfiguration: Definition<HouseholdsJourneyConfiguration>

    /**
     * The definition for the [HouseholdsUseCase] to be used within the scope.
     */
    lateinit var householdsUseCase: Definition<HouseholdsUseCase>

    /**
     * The definition for the [ParticipantListScreenOnParticipantSelectedAction] to be used within the scope.
     */
    lateinit var participantListScreenOnParticipantSelectedAction: Definition<ParticipantListScreenOnParticipantSelectedAction>

    /**
     * The definition for the [ParticipantListScreenCreateAccountNavigationAction] to be used within the scope.
     */
    lateinit var participantListScreenCreateAccountNavigationAction: Definition<ParticipantListScreenCreateAccountNavigationAction>
}

/**
 * Creates a default [HouseholdsJourneyConfiguration] with the provided [initializer].
 *
 * @param initializer A lambda function that can be used to customize the [HouseholdsJourneyConfiguration].
 */
fun defaultHouseholdsJourneyConfiguration(
    initializer: HouseholdsJourneyConfiguration.Builder.() -> Unit = {}
) = HouseholdsJourneyConfiguration.Builder().apply {
    participantListScreenConfiguration = ParticipantListScreenConfiguration {
        allowCreateParticipant = true
    }
}.apply(initializer).build()