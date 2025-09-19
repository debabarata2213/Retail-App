/*
 * Created by Backbase R&D B.V. on 02/10/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.depositswitch

import android.app.Application
import com.backbase.android.app.AppRouting
import com.backbase.android.app.apiRoot
import com.backbase.android.clients.directdepositswitchapiv1.api.DepositSwitchActivityApi
import com.backbase.android.clients.directdepositswitchapiv1.api.DepositSwitchSessionApi
import com.backbase.android.retail.journey.direct_deposit_switch_provider.DirectDepositSwitchProviderImpl
import com.backbase.android.retail.journey.directdepositswitch.DirectDepositSwitchConfiguration
import com.backbase.android.retail.journey.directdepositswitch.DirectDepositSwitchJourney
import com.backbase.android.retail.journey.directdepositswitch.DirectDepositSwitchJourneyScope
import com.backbase.android.retail.journey.directdepositswitch.DirectDepositSwitchProvider
import com.backbase.android.retail.journey.directdepositswitch.DirectDepositSwitchUseCase
import com.backbase.android.retail.journey.directdepositswitch.navigation.DirectDepositSwitchExitNavigationAction
import com.backbase.android.retail.journey.directdepositswitch.navigation.SetUpManuallyScreenGoToAccountsNavigationAction
import com.backbase.android.retail.journey.gen_directdepositswitch_client_use_case.DirectDepositSwitchUseCaseImpl
import org.koin.core.definition.Definition
import org.koin.core.module.Module
import org.koin.dsl.module
import java.net.URI

/**
 * Extension function to define the dependencies for the [DirectDepositSwitchJourney].
 *
 * @param block The block to configure the dependencies.
 */
internal fun Module.directDepositSwitchModule(block: DirectDepositSwitchDependenciesScope.() -> Unit) {
    val dependencies = DirectDepositSwitchDependenciesScope().apply(block)

    scope<DirectDepositSwitchJourneyScope> {
        scoped<DepositSwitchActivityApi> {
            DepositSwitchActivityApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = URI("${apiRoot()}/direct-deposit-switcher"),
                provider = get(),
                backbase = get()
            )
        }
        scoped<DepositSwitchSessionApi> {
            DepositSwitchSessionApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = URI("${apiRoot()}/direct-deposit-switcher"),
                provider = get(),
                backbase = get()
            )
        }

        scoped(definition = dependencies.ddsJourneyConfiguration)
        scoped(definition = dependencies.ddsUseCase)
        scoped(definition = dependencies.ddsExitNavigationAction)
        scoped(definition = dependencies.ddsProvider)
        scoped(definition = dependencies.setUpManuallyScreenGoToAccountsNavigationAction)
    }
}

/**
 * Creates a Koin module for the [DirectDepositSwitchJourneyScope].
 *
 * @return A Koin [Module] that includes the [DirectDepositSwitchJourney] dependencies.
 */
internal fun directDepositSwitchModule(): Module = module {
    directDepositSwitchModule {
        ddsJourneyConfiguration = {
            DirectDepositSwitchConfiguration {}
        }
        ddsUseCase = {
            DirectDepositSwitchUseCaseImpl(
                directDepositSwitchActivityApi = get<DepositSwitchActivityApi>(),
                directDepositSessionApi = get<DepositSwitchSessionApi>()
            )
        }
        ddsExitNavigationAction = {
            DirectDepositSwitchExitNavigationActionImpl(get<AppRouting>())
        }
        ddsProvider = {
            DirectDepositSwitchProviderImpl(get<AppRouting>().getNavController().context)
        }
        setUpManuallyScreenGoToAccountsNavigationAction = {
            SetUpManuallyScreenGoToAccountsNavigationActionImpl(get<AppRouting>())
        }
    }
}

class DirectDepositSwitchDependenciesScope internal constructor() {

    /**
     * The definition for the [DirectDepositSwitchConfiguration] to be used within the scope.
     */
    lateinit var ddsJourneyConfiguration: Definition<DirectDepositSwitchConfiguration>

    /**
     * The definition for the [DirectDepositSwitchUseCase] to be used within the scope.
     */
    lateinit var ddsUseCase: Definition<DirectDepositSwitchUseCase>

    /**
     * The definition for the [DirectDepositSwitchExitNavigationAction] used to navigate when the user clicks on exit button
     */
    lateinit var ddsExitNavigationAction: Definition<DirectDepositSwitchExitNavigationAction>

    /**
     * The definition of the router used to navigate when the user clicks on Begin Setup/Edit setup button
     */
    lateinit var ddsProvider: Definition<DirectDepositSwitchProvider>

    /**
     * The definition of the router used to navigate when the user clicks on CreditScore widget
     */
    lateinit var setUpManuallyScreenGoToAccountsNavigationAction: Definition<SetUpManuallyScreenGoToAccountsNavigationAction>
}
