/*
* Created by Backbase R&D B.V. on 22/08/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.pockets

import android.app.Application
import com.backbase.android.Backbase
import com.backbase.android.app.AppRouting
import com.backbase.android.clients.arrangementmanagerapiv2.api.ArrangementsApi
import com.backbase.android.clients.arrangementmanagerapiv2.api.ProductSummaryApi
import com.backbase.android.clients.paymentorderapiv3.api.PaymentOrdersApi
import com.backbase.android.clients.pockettailorapiv2.api.PocketTailorClientApi
import com.backbase.android.clients.transactionsapiv2.api.TransactionClientApi
import com.backbase.android.retail.journey.gen_2_arrangements_client_2_arrangements_use_case.PocketsArrangementsUseCaseImpl
import com.backbase.android.retail.journey.gen_2_pockets_transactions_client_2_use_case.TransactionsUseCaseImpl
import com.backbase.android.retail.journey.gen_pockets_client_2_use_case.PocketsUseCaseImpl
import com.backbase.android.retail.journey.pockets.CurrencyInfo
import com.backbase.android.retail.journey.pockets.PocketsEditPaymentCompleteNavigationAction
import com.backbase.android.retail.journey.pockets.PocketsEditPaymentRouter
import com.backbase.android.retail.journey.pockets.PocketsJourneyConfiguration
import com.backbase.android.retail.journey.pockets.PocketsJourneyScope
import com.backbase.android.retail.journey.pockets.PocketsUseCase
import com.backbase.android.retail.journey.pockets.add_money.AddMoneyScreenConfiguration
import com.backbase.android.retail.journey.pockets.arrangements_use_case.PocketsArrangementsUseCase
import com.backbase.android.retail.journey.pockets.create.CreatePocketImageAndNameScreenNavigateUpAction
import com.backbase.android.retail.journey.pockets.details.PocketDetailsScreenNavigateUpAction
import com.backbase.android.retail.journey.pockets.overview.OverviewScreenConfiguration
import com.backbase.android.retail.journey.pockets.overview.OverviewScreenOnCreateNavigationAction
import com.backbase.android.retail.journey.pockets.overview.OverviewScreenOnPocketSelectedAction
import com.backbase.android.retail.journey.pockets.overview.PocketsOverviewScreenNavigateUpAction
import com.backbase.android.retail.journey.pockets.payment.PaymentUseCase
import com.backbase.android.retail.journey.pockets.tile.overview.PocketsTileOnCreatePocketNavigationAction
import com.backbase.android.retail.journey.pockets.tile.overview.PocketsTileOnPocketSelectedNavigationAction
import com.backbase.android.retail.journey.pockets.tile.overview.PocketsTileViewAllNavigationAction
import com.backbase.android.retail.journey.pockets.transactions.TransactionsUseCase
import com.backbase.deferredresources.DeferredDrawable
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.journey.banner.carousel.BannerPocketsQualifiers.POCKETS_BANNER_INSTANCE_ID
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardPocketsQualifiers.POCKET_TILE_INSTANCE_ID
import com.backbase.modelbank.retailbankingapp.journey.households.isAdultInHouseholdContext
import com.backbase.modelbank.retailbankingapp.journey.households.isJuniorInHouseholdContext
import com.example.gen2_pockets_paymentorder_client_3_payment_service_use_case.PocketsPaymentOrderUseCaseImpl
import org.koin.core.definition.Definition
import org.koin.core.module.Module
import org.koin.dsl.ScopeDSL
import org.koin.dsl.module
import java.net.URI
import java.util.Currency

internal fun Module.pocketsModule(
    block: PocketsDependenciesScope.() -> Unit
) {
    val dependencies = PocketsDependenciesScope().apply(block)

    single(definition = dependencies.journeyConfiguration)
    scope<PocketsJourneyScope> {
        scoped {
            PocketTailorClientApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = URI("${Backbase.requireInstance().configuration.experienceConfiguration.apiRoot}/pocket-tailor"),
                backbase = get()
            )
        }
        scoped {
            PaymentOrdersApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = URI("${Backbase.requireInstance().configuration.experienceConfiguration.apiRoot}/payment-order-service"),
                backbase = get()
            )
        }
        scoped {
            ProductSummaryApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                backbase = get(),
                serverUri = URI("${Backbase.requireInstance().configuration.experienceConfiguration.apiRoot}/arrangement-manager"),
            )
        }
        scoped {
            TransactionClientApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = URI("${Backbase.requireInstance().configuration.experienceConfiguration.apiRoot}/transaction-manager"),
                backbase = get()
            )
        }
        scoped {
            ArrangementsApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                backbase = get(),
                provider = get(),
                serverUri = URI("${Backbase.requireInstance().configuration.experienceConfiguration.apiRoot}/arrangement-manager"),
            )
        }

        scoped(definition = dependencies.pocketsUseCase)
        scoped(definition = dependencies.pocketsArrangementsUseCase)
        scoped(definition = dependencies.pocketsPaymentsUseCase)
        scoped(definition = dependencies.pocketsTransactionsUseCase)

        factory<OverviewScreenOnPocketSelectedAction> {
            OverviewScreenOnPocketSelectedActionImpl(get<AppRouting>())
        }
        factory<PocketDetailsScreenNavigateUpAction> {
            PocketDetailsScreenNavigateUpActionImpl(get<AppRouting>())
        }
        factory<OverviewScreenOnCreateNavigationAction> {
            OverviewScreenOnCreateNavigationActionImpl(get<AppRouting>())
        }
        factory<PocketsEditPaymentRouter> {
            PocketsEditPaymentRouterImpl(get<AppRouting>())
        }
        factory<PocketsEditPaymentCompleteNavigationAction> {
            PocketsEditPaymentCompleteNavigationActionImpl(get<AppRouting>())
        }
        factory<CreatePocketImageAndNameScreenNavigateUpAction> {
            CreatePocketImageAndNameScreenNavigateUpActionImpl(get<AppRouting>())
        }

        definePocketsForDashboardTiles()
        definePocketsForBanners()
    }
}

internal fun ScopeDSL.definePocketsForDashboardTiles() {
    scoped(qualifier = POCKET_TILE_INSTANCE_ID) {
        defaultPocketsJourneyConfiguration {
            disableScreenAppBar = false
        }
    }
    scoped<PocketsUseCase>(qualifier = POCKET_TILE_INSTANCE_ID) {
        PocketsUseCaseImpl(
            client = get()
        )
    }
    scoped<PocketsArrangementsUseCase>(qualifier = POCKET_TILE_INSTANCE_ID) {
        PocketsArrangementsUseCaseImpl(
            client = get(),
            arrangementsApi = get(),
        )
    }
    scoped<PaymentUseCase>(qualifier = POCKET_TILE_INSTANCE_ID) {
        PocketsPaymentOrderUseCaseImpl(
            paymentOrdersApi = get<PaymentOrdersApi>()
        )
    }
    scoped<TransactionsUseCase>(qualifier = POCKET_TILE_INSTANCE_ID) {
        TransactionsUseCaseImpl(
            client = get()
        )
    }

    scoped<PocketsTileOnPocketSelectedNavigationAction>(qualifier = POCKET_TILE_INSTANCE_ID) {
        PocketsTileOnPocketSelectedActionImpl(
            appRouting = get<AppRouting>(),
            instanceId = POCKET_TILE_INSTANCE_ID
        )
    }
    scoped<PocketDetailsScreenNavigateUpAction>(qualifier = POCKET_TILE_INSTANCE_ID) {
        PocketDetailsScreenNavigateUpActionImpl(get<AppRouting>())
    }
    scoped<CreatePocketImageAndNameScreenNavigateUpAction>(qualifier = POCKET_TILE_INSTANCE_ID) {
        CreatePocketImageAndNameScreenNavigateUpActionImpl(get<AppRouting>())
    }
    scoped<PocketsTileOnCreatePocketNavigationAction>(qualifier = POCKET_TILE_INSTANCE_ID) {
        PocketsTileOnCreatePocketNavigationActionImpl(
            appRouting = get<AppRouting>(),
            instanceId = POCKET_TILE_INSTANCE_ID
        )
    }
    scoped<PocketsTileViewAllNavigationAction>(qualifier = POCKET_TILE_INSTANCE_ID) {
        PocketsTileViewAllNavigationActionImpl(
            appRouting = get<AppRouting>(),
            instanceId = POCKET_TILE_INSTANCE_ID
        )
    }
    scoped<PocketsOverviewScreenNavigateUpAction>(qualifier = POCKET_TILE_INSTANCE_ID) {
        PocketsOverviewScreenNavigateUpActionImpl(get<AppRouting>())
    }
}

internal fun ScopeDSL.definePocketsForBanners() {
    scoped(qualifier = POCKETS_BANNER_INSTANCE_ID) {
        defaultPocketsJourneyConfiguration {
            disableScreenAppBar = false
        }
    }
    scoped<PocketsUseCase>(qualifier = POCKETS_BANNER_INSTANCE_ID) {
        PocketsUseCaseImpl(
            client = get()
        )
    }
    scoped<PocketsArrangementsUseCase>(qualifier = POCKETS_BANNER_INSTANCE_ID) {
        PocketsArrangementsUseCaseImpl(
            client = get(),
            arrangementsApi = get(),
        )
    }
    scoped<PaymentUseCase>(qualifier = POCKETS_BANNER_INSTANCE_ID) {
        PocketsPaymentOrderUseCaseImpl(
            paymentOrdersApi = get<PaymentOrdersApi>()
        )
    }
    scoped<TransactionsUseCase>(qualifier = POCKETS_BANNER_INSTANCE_ID) {
        TransactionsUseCaseImpl(
            client = get()
        )
    }
    scoped<PocketsOverviewScreenNavigateUpAction>(qualifier = POCKETS_BANNER_INSTANCE_ID) {
        PocketsOverviewScreenNavigateUpActionImpl(get<AppRouting>())
    }
}

internal fun pocketsModule(): Module = module {
    pocketsModule {
        journeyConfiguration = {
            defaultPocketsJourneyConfiguration()
        }
        pocketsUseCase = {
            PocketsUseCaseImpl(
                client = get()
            )
        }
        pocketsArrangementsUseCase = {
            PocketsArrangementsUseCaseImpl(
                client = get(),
                arrangementsApi = get(),
            )
        }
        pocketsPaymentsUseCase = {
            PocketsPaymentOrderUseCaseImpl(
                paymentOrdersApi = get<PaymentOrdersApi>()
            )
        }
        pocketsTransactionsUseCase = {
            TransactionsUseCaseImpl(
                client = get()
            )
        }
    }
}

/**
 * A scope class used to define dependencies for the Pockets module.
 *
 * This class allows you to specify the providers for the configuration and usecase
 * required by the Pockets feature.
 */
internal class PocketsDependenciesScope internal constructor() {
    /**
     * The definition for the [PocketsJourneyConfiguration] to be used within the scope.
     */
    lateinit var journeyConfiguration: Definition<PocketsJourneyConfiguration>

    /**
     * The definition for the [PocketsUseCase] to be used within the scope.
     */
    lateinit var pocketsUseCase: Definition<PocketsUseCase>

    /**
     * The definition for the [PocketsArrangementsUseCase] to be used within the scope.
     */
    lateinit var pocketsArrangementsUseCase: Definition<PocketsArrangementsUseCase>

    /**
     * The definition for the [PaymentUseCase] to be used within the scope.
     */
    lateinit var pocketsPaymentsUseCase: Definition<PaymentUseCase>

    /**
     * The definition for the [TransactionsUseCase] to be used within the scope.
     */
    lateinit var pocketsTransactionsUseCase: Definition<TransactionsUseCase>
}

/**
 * Creates a default [PocketsJourneyConfiguration] with the provided [initializer].
 *
 * @param initializer A lambda function that can be used to customize the [PocketsJourneyConfiguration].
 */
fun defaultPocketsJourneyConfiguration(
    initializer: PocketsJourneyConfiguration.Builder.() -> Unit = {}
) = PocketsJourneyConfiguration.Builder().apply {
    addMoneyScreenConfiguration = AddMoneyScreenConfiguration {
        enableScheduleTransfer = shouldEnableScheduleTransfer()
    }
    currencyInfo = CurrencyInfo {
        currency = Currency.getInstance("USD")
    }
    overviewScreenConfiguration = OverviewScreenConfiguration {
        topBannersCarouselViewProvider = CarouselBannerPocketsViewProvider()
    }
    disableScreenAppBar = true
}.apply(initializer).build()


fun shouldEnableScheduleTransfer():Boolean {
    return (isAdultInHouseholdContext() || isJuniorInHouseholdContext()).not()
}