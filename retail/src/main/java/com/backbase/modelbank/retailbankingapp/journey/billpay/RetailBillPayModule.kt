/*
* Created by Backbase R&D B.V. on 11/09/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.billpay

import android.app.Application
import com.backbase.android.app.apiRoot
import com.backbase.android.clients.billpayintegratorapiv2.api.BillPaySsoApi
import com.backbase.android.retail.journey.billPaySso.BillPayIntegratorSsoJourney
import com.backbase.android.retail.journey.billPaySso.BillPayIntegratorSsoJourneyConfiguration
import com.backbase.android.retail.journey.billPaySso.BillPayIntegratorSsoJourneyScope
import com.backbase.android.retail.journey.billPaySso.BillPayIntegratorSsoRouter
import com.backbase.android.retail.journey.billPaySso.BillPayIntegratorSsoUseCase
import com.backbase.android.retail.journey.billPaySso.genBillPayIntegrator.BillPayIntegratorSsoUseCaseImpl
import org.koin.core.definition.Definition
import org.koin.core.module.Module
import org.koin.dsl.module
import java.net.URI

/**
 * Provides a Koin module for configuring the [BillPayIntegratorSsoJourney] dependencies.
 *
 * This module defines a scope for the [BillPayIntegratorSsoJourney] and its associated components.
 * It allows customization of the journey's configuration, use case, and router.
 *
 * Example usage:
 * ```
 * billPayModule {
 *         billPayIntegratorSsoJourneyConfiguration = {
 *             BillPayIntegratorSsoJourneyConfiguration {}
 *         }
 *         billPayIntegratorSsoUseCase = {
 *             BillPayIntegratorSsoUseCaseImpl(
 *                 billPaySsoApi = get()
 *             )
 *         }
 *         billPayIntegratorSsoRouter = {
 *             RetailBillPayRouter(get())
 *         }
 *     }
 * ```
 *
 * @param block A lambda function to configure the Bill Pay dependencies.
 */
internal fun Module.billPayModule(block: BillPayDependenciesScope.() -> Unit) {
    val dependencies = BillPayDependenciesScope().apply(block)

    scope<BillPayIntegratorSsoJourneyScope> {
        scoped {
            BillPaySsoApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = URI.create("${apiRoot()}/billpay-integrator"),
                provider = get(),
                backbase = get(),
            )
        }

        scoped(definition = dependencies.billPayIntegratorSsoUseCase)
        scoped(definition = dependencies.billPayIntegratorSsoJourneyConfiguration)
        scoped(definition = dependencies.billPayIntegratorSsoRouter)
    }
}

/**
 * Creates a default Koin module for Bill Pay with standard configurations.
 * This module uses default implementations for the journey configuration, use case, and router.
 *
 * @return A Koin [Module] with Bill Pay dependencies.
 */
internal fun billPayModule(): Module = module {
    billPayModule {
        billPayIntegratorSsoJourneyConfiguration = {
            BillPayIntegratorSsoJourneyConfiguration {}
        }
        billPayIntegratorSsoUseCase = {
            BillPayIntegratorSsoUseCaseImpl(
                billPaySsoApi = get()
            )
        }
        billPayIntegratorSsoRouter = {
            RetailBillPayRouter(get())
        }
    }
}

/**
 * A scope class for defining Bill Pay dependencies.
 *
 * This class allows customization of the following components:
 * - [billPayIntegratorSsoJourneyConfiguration]: The journey configuration.
 * - [billPayIntegratorSsoUseCase]: The use case definition.
 * - [billPayIntegratorSsoRouter]: The router definition.
 */
internal class BillPayDependenciesScope {

    /**
     * The journey configuration for the [BillPayIntegratorSsoJourney].
     */
    lateinit var billPayIntegratorSsoJourneyConfiguration: Definition<BillPayIntegratorSsoJourneyConfiguration>

    /**
     * The use case definition for the [BillPayIntegratorSsoUseCase] to be used within the scope.
     */
    lateinit var billPayIntegratorSsoUseCase: Definition<BillPayIntegratorSsoUseCase>

    /**
     * The router definition for the [BillPayIntegratorSsoJourney].
     */
    lateinit var billPayIntegratorSsoRouter: Definition<BillPayIntegratorSsoRouter>
}
