package com.backbase.modelbank.retailbankingapp.journey.digitalinvestingtrading

import android.app.Application
import androidx.navigation.NavController
import com.backbase.android.app.apiRoot
import com.backbase.android.clients.investmentapiv2.api.AllocationApi
import com.backbase.android.clients.investmentapiv2.api.AssetUniverseApi
import com.backbase.android.clients.investmentapiv2.api.InvestmentApi
import com.backbase.android.clients.investmentapiv2.api.PortfolioApi
import com.backbase.android.clients.investmentapiv2.api.WatchlistsApi
import com.backbase.android.wealth.journey.diDashboard.DiDashboardJourney
import com.backbase.android.wealth.journey.digitalinvesting.DigitalInvestingConfiguration
import com.backbase.android.wealth.journey.digitalinvesting.DigitalInvestingJourney
import com.backbase.android.wealth.journey.digitalinvesting.DigitalInvestingJourneyInstanceId
import com.backbase.android.wealth.journey.digitalinvesting.DigitalInvestingJourneyScope
import com.backbase.android.wealth.journey.digitalinvesting.portfolioDetails.PortfolioDetailsScreenConfiguration
import com.backbase.android.wealth.journey.digitalinvesting.routing.DefaultDigitalInvestingInstrumentSearchRouter
import com.backbase.android.wealth.journey.digitalinvesting.routing.DefaultDigitalInvestingOrderDetailsScreenRouter
import com.backbase.android.wealth.journey.digitalinvesting.routing.DefaultDigitalInvestingOrderInitiationScreenRouter
import com.backbase.android.wealth.journey.digitalinvesting.routing.DefaultDigitalInvestingOrderListRouter
import com.backbase.android.wealth.journey.digitalinvesting.routing.DefaultDigitalInvestingOrderReviewScreenRouter
import com.backbase.android.wealth.journey.digitalinvesting.routing.DefaultDigitalInvestingOrderStatusScreenRouter
import com.backbase.android.wealth.journey.digitalinvesting.routing.DefaultDigitalInvestingPortfolioDetailsRouter
import com.backbase.android.wealth.journey.digitalinvesting.routing.DefaultDigitalInvestingPositionListRouter
import com.backbase.android.wealth.journey.digitalinvesting.routing.DefaultDigitalInvestingStatisticsInfoRouter
import com.backbase.android.wealth.journey.digitalinvesting.routing.DefaultDigitalInvestingWatchlistScreenRouter
import com.backbase.android.wealth.journey.digitalinvesting.routing.DefaultInstrumentViewScreenRouter
import com.backbase.android.wealth.journey.digitalinvesting.routing.DigitalInvestingInstrumentSearchRouter
import com.backbase.android.wealth.journey.digitalinvesting.routing.DigitalInvestingInstrumentViewScreenRouter
import com.backbase.android.wealth.journey.digitalinvesting.routing.DigitalInvestingOrderListRouter
import com.backbase.android.wealth.journey.digitalinvesting.routing.DigitalInvestingPortfolioDetailsRouter
import com.backbase.android.wealth.journey.digitalinvesting.routing.DigitalInvestingPositionListRouter
import com.backbase.android.wealth.journey.digitalinvesting.routing.DigitalInvestingStatisticsInfoRouter
import com.backbase.android.wealth.journey.digitalinvesting.routing.WealthDigitalInvestingOrderDetailsScreenRouter
import com.backbase.android.wealth.journey.digitalinvesting.routing.WealthDigitalInvestingOrderInitiationScreenRouter
import com.backbase.android.wealth.journey.digitalinvesting.routing.WealthDigitalInvestingOrderReviewScreenRouter
import com.backbase.android.wealth.journey.digitalinvesting.routing.WealthDigitalInvestingOrderStatusScreenRouter
import com.backbase.android.wealth.journey.digitalinvesting.routing.WealthDigitalInvestingWatchlistScreenRouter
import com.backbase.android.wealth.journey.digitalinvesting.tile.orders.OrdersTileRouter
import com.backbase.android.wealth.journey.digitalinvesting.tile.watchlist.WatchlistTileRouter
import com.backbase.android.wealth.journey.digitalinvesting.usecase.DigitalInvestingUseCase
import com.backbase.android.wealth.journey.digitalinvesting.usecase.gen.GenDigitalInvestingUseCase
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardDigitalInvestingTradingQualifiers.TRADING_WATCHLIST_TILE
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardDigitalInvestingTradingQualifiers.TRADING_INSTRUMENT_TILE
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardDigitalInvestingTradingQualifiers.TRADING_ORDERS_TILE
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardDigitalInvestingTradingQualifiers.TRADING_ORDER_DETAILS_TILE
import com.backbase.modelbank.retailbankingapp.journey.digitalinvestingtrading.BottomTabDigitalInvestingTradingQualifiers.TRADING_INVEST_BOTTOM_TAB
import com.backbase.modelbank.retailbankingapp.journey.digitalinvestingtrading.BottomTabDigitalInvestingTradingQualifiers.TRADING_INVEST_BOTTOM_TAB_INSTRUMENT
import com.backbase.modelbank.retailbankingapp.journey.digitalinvestingtrading.BottomTabDigitalInvestingTradingQualifiers.TRADING_INVEST_BOTTOM_TAB_ORDER_DETAILS_TAB
import org.koin.core.definition.Definition
import org.koin.core.module.Module
import org.koin.dsl.ScopeDSL
import org.koin.dsl.module
import java.net.URI

/**
 * Provides a Koin module for configuring dependencies within the Digital Investing Trading journey.
 * This module allows customization of the Deposit menu configuration.
 *
 * @param block A lambda function to configure the Digital Investing dependencies.
 */
internal fun Module.investingModule(block: RetailDigitalInvestingTradingDependenciesScope.() -> Unit) {
    val dependencies = RetailDigitalInvestingTradingDependenciesScope().apply(block)

    scope<DigitalInvestingJourneyScope> {

        apis()

        with(dependencies) {

            scoped(definition = digitalInvestingTradingConfiguration)
            scoped(definition = digitalInvestingTradingUseCase)

            factory(definition = digitalInvestingTradingPortfolioDetailsRouter)
            factory(definition = digitalInvestingTradingWatchlistScreenRouter)
            factory(
                definition = digitalInvestingTradingWatchlistScreenDashboardRouter,
                qualifier = DigitalInvestingJourneyInstanceId.Custom(TRADING_WATCHLIST_TILE)
            )
            factory(
                definition = digitalInvestingTradingWatchlistScreenTabRouter,
                qualifier = DigitalInvestingJourneyInstanceId.Custom(TRADING_INVEST_BOTTOM_TAB)
            )
            factory(definition = digitalInvestingTradingInstrumentViewScreenRouter)
            factory(
                definition = digitalInvestingTradingInstrumentViewScreenDashboardRouter,
                qualifier = DigitalInvestingJourneyInstanceId.Custom(TRADING_INSTRUMENT_TILE)
            )
            factory(
                definition = digitalInvestingTradingInstrumentViewScreenTabRouter,
                qualifier = DigitalInvestingJourneyInstanceId.Custom(TRADING_INVEST_BOTTOM_TAB_INSTRUMENT)
            )
            factory(definition = digitalInvestingTradingOrderInitiationScreenRouter)
            factory(definition = digitalInvestingTradingOrderReviewScreenRouter)
            factory(definition = digitalInvestingTradingOrderStatusScreenRouter)
            factory(definition = digitalInvestingTradingInstrumentSearchRouter)
            factory(
                definition = digitalInvestingTradingInstrumentSearchTabRouter,
                qualifier = DigitalInvestingJourneyInstanceId.Custom(TRADING_INVEST_BOTTOM_TAB)
            )
            factory(definition = digitalInvestingTradingOrderListRouter)
            factory(
                definition = digitalInvestingTradingOrdersListScreenTabRouter,
                qualifier = DigitalInvestingJourneyInstanceId.Custom(TRADING_INVEST_BOTTOM_TAB)
            )
            factory(
                definition = digitalInvestingTradingOrdersListScreenDashboardRouter,
                qualifier = DigitalInvestingJourneyInstanceId.Custom(TRADING_ORDERS_TILE)
            )
            factory(definition = digitalInvestingTradingOrderDetailsScreenRouter)
            factory(
                definition = dependencies.digitalInvestingTradingOrderDetailsScreenDashboardRouter,
                qualifier = DigitalInvestingJourneyInstanceId.Custom(TRADING_ORDER_DETAILS_TILE)
            )
            factory(
                definition = digitalInvestingTradingOrderDetailsScreenTabRouter,
                qualifier = DigitalInvestingJourneyInstanceId.Custom(TRADING_INVEST_BOTTOM_TAB_ORDER_DETAILS_TAB)
            )
            factory(definition = digitalInvestingTradingPositionListRouter)
            factory(
                definition = digitalInvestingTradingPositionListTabRouter,
                qualifier = DigitalInvestingJourneyInstanceId.Custom(TRADING_INVEST_BOTTOM_TAB)
            )
            factory(definition = digitalInvestingTradingInfoRouter)
            scoped(definition = digitalInvestingTradingWatchlistTileRouterDefinition)
            scoped(definition = digitalInvestingTradingOrdersTileRouterDefinition)
        }
    }
}

internal fun investingModule(): Module = module {
    investingModule {
        digitalInvestingTradingUseCase = {
            GenDigitalInvestingUseCase(
                assetsClient = get(),
                watchlistApi = get(),
                portfolioApi = get(),
                allocationApi = get(),
                investmentApi = get()
            )
        }

        digitalInvestingTradingConfiguration = {
            DigitalInvestingConfiguration {
                useNeoNav = false
                // Remove 'Add money' and 'Withdraw' buttons for now. Wait until
                // the features would e developed
                discoverScreenConfiguration = PortfolioDetailsScreenConfiguration {
                    addMoneyButtonConfiguration = null
                    withdrawButtonConfiguration = null
                }
            }
        }

        digitalInvestingTradingPortfolioDetailsRouter = { (navController: NavController) ->
            RetailPortfolioDetailsScreenRouter(
                appRouter = get(),
                delegate = DefaultDigitalInvestingPortfolioDetailsRouter(navController)
            )
        }
        digitalInvestingTradingWatchlistScreenRouter = { (navController: NavController) ->
            RetailWatchlistScreenRouter(
                appRouter = get(),
                delegate = DefaultDigitalInvestingWatchlistScreenRouter(navController)
            )
        }
        digitalInvestingTradingWatchlistScreenDashboardRouter = { (navController: NavController) ->
            RetailWatchlistScreenBottomlessRouter(
                appRouter = get(),
                delegate = DefaultDigitalInvestingWatchlistScreenRouter(navController)
            )
        }
        digitalInvestingTradingWatchlistScreenTabRouter = { (navController: NavController) ->
            RetailWatchlistScreenBottomlessRouter(
                appRouter = get(),
                delegate = DefaultDigitalInvestingWatchlistScreenRouter(navController)
            )
        }
        digitalInvestingTradingInstrumentViewScreenRouter = { (navController: NavController) ->
            DefaultInstrumentViewScreenRouter(navController)
        }
        digitalInvestingTradingInstrumentViewScreenDashboardRouter = { (navController: NavController) ->
            RetailInstrumentViewScreenRouter(
                appRouter = get(),
                delegate = DefaultInstrumentViewScreenRouter(navController)
            )
        }
        digitalInvestingTradingInstrumentViewScreenTabRouter = { (navController: NavController) ->
            RetailInstrumentViewScreenRouter(
                appRouter = get(),
                delegate = DefaultInstrumentViewScreenRouter(navController)
            )
        }
        digitalInvestingTradingOrderInitiationScreenRouter = { (navController: NavController) ->
            DefaultDigitalInvestingOrderInitiationScreenRouter(navController)
        }
        digitalInvestingTradingOrderReviewScreenRouter = { (navController: NavController) ->
            DefaultDigitalInvestingOrderReviewScreenRouter(navController)
        }
        digitalInvestingTradingOrderStatusScreenRouter = { (navController: NavController) ->
            DefaultDigitalInvestingOrderStatusScreenRouter(navController)
        }
        digitalInvestingTradingInstrumentSearchRouter = { (navController: NavController) ->
            RetailInstrumentSearchScreenRouter(
                appRouter = get(),
                delegate = DefaultDigitalInvestingInstrumentSearchRouter(navController)
            )
        }
        digitalInvestingTradingInstrumentSearchTabRouter = { (navController: NavController) ->
            RetailInstrumentSearchScreenBottomlessRouter(
                appRouter = get(),
                delegate = DefaultDigitalInvestingInstrumentSearchRouter(navController)
            )
        }
        digitalInvestingTradingOrderListRouter = { (navController: NavController) ->
            RetailOrderListScreenRouter(
                appRouter = get(),
                delegate = DefaultDigitalInvestingOrderListRouter(navController)
            )
        }
        digitalInvestingTradingOrdersListScreenDashboardRouter = { (navController: NavController) ->
            RetailOrderListScreenBottomlessRouter(
                appRouter = get(),
                delegate = DefaultDigitalInvestingOrderListRouter(navController)
            )
        }
        digitalInvestingTradingOrdersListScreenTabRouter = { (navController: NavController) ->
            RetailOrderListScreenBottomlessRouter(
                appRouter = get(),
                delegate = DefaultDigitalInvestingOrderListRouter(navController)
            )
        }
        digitalInvestingTradingOrderDetailsScreenRouter = { (navController: NavController) ->
            DefaultDigitalInvestingOrderDetailsScreenRouter(navController)
        }
        digitalInvestingTradingOrderDetailsScreenDashboardRouter = { (navController: NavController) ->
            RetailOrderDetailsScreenRouter(
                appRouter = get(),
                delegate = DefaultDigitalInvestingOrderDetailsScreenRouter(navController)
            )
        }
        digitalInvestingTradingOrderDetailsScreenTabRouter = { (navController: NavController) ->
            RetailOrderDetailsScreenRouter(
                appRouter = get(),
                delegate = DefaultDigitalInvestingOrderDetailsScreenRouter(navController)
            )
        }
        digitalInvestingTradingPositionListRouter = { (navController: NavController) ->
            RetailPositionListScreenRouter(
                appRouter = get(),
                DefaultDigitalInvestingPositionListRouter(navController)
            )
        }
        digitalInvestingTradingPositionListTabRouter = { (navController: NavController) ->
            RetailPositionListScreenBottomlessRouter(
                appRouter = get(),
                DefaultDigitalInvestingPositionListRouter(navController)
            )
        }
        digitalInvestingTradingOrdersTileRouterDefinition = {
            RetailOrdersTileRouter(appRouter = get(), appBottomMenuSelector = get())
        }
        digitalInvestingTradingWatchlistTileRouterDefinition = {
            RetailWatchlistTileRouter(appRouter = get(), appBottomMenuSelector = get())
        }
        digitalInvestingTradingInfoRouter = { (navController: NavController) ->
            DefaultDigitalInvestingStatisticsInfoRouter(navController)
        }
    }
}

private fun ScopeDSL.apis() {
    scoped {
        AssetUniverseApi(
            context = get<Application>(),
            moshi = get(),
            parser = get(),
            serverUri = URI.create("${apiRoot()}/investment"),
            provider = get(),
            backbase = get()
        )
    }

    scoped {
        WatchlistsApi(
            context = get<Application>(),
            moshi = get(),
            parser = get(),
            serverUri = URI.create("${apiRoot()}/investment"),
            provider = get(),
            backbase = get()
        )
    }

    scoped {
        PortfolioApi(
            context = get<Application>(),
            moshi = get(),
            parser = get(),
            serverUri = URI.create("${apiRoot()}/investment"),
            provider = get(),
            backbase = get()
        )
    }

    scoped {
        AllocationApi(
            context = get<Application>(),
            moshi = get(),
            parser = get(),
            serverUri = URI.create("${apiRoot()}/investment"),
            provider = get(),
            backbase = get()
        )
    }

    scoped {
        InvestmentApi(
            context = get<Application>(),
            moshi = get(),
            parser = get(),
            serverUri = URI.create("${apiRoot()}/investment"),
            provider = get(),
            backbase = get()
        )
    }
}

/**
 * A scope class used to define dependencies for the Digital Investing Trading module.
 *
 * This class allows you to specify the providers for the configuration, routers and usecase
 * required by the Digital Investing feature.
 */
internal class RetailDigitalInvestingTradingDependenciesScope {

    /**
     * The definition for the [DigitalInvestingConfiguration] to be used within the scope.
     */
    lateinit var digitalInvestingTradingConfiguration: Definition<DigitalInvestingConfiguration>

    /**
     * The definition for the [DigitalInvestingUseCase] to be used within the scope.
     */
    lateinit var digitalInvestingTradingUseCase: Definition<DigitalInvestingUseCase>

    /**
     * The definition for the [DigitalInvestingPortfolioDetailsRouter] to be used within the scope.
     * This router definition used by default Digital Investing Journey instance.
     */
    lateinit var digitalInvestingTradingPortfolioDetailsRouter: Definition<DigitalInvestingPortfolioDetailsRouter>

    /**
     * The definition for the [WealthDigitalInvestingWatchlistScreenRouter] to be used within the scope.
     * This definition used as default
     */
    lateinit var digitalInvestingTradingWatchlistScreenRouter: Definition<WealthDigitalInvestingWatchlistScreenRouter>

    /**
     * The definition for the [WealthDigitalInvestingWatchlistScreenRouter] to be used within the scope.
     * This definition used as definition for instance, created from Tile.
     */
    lateinit var digitalInvestingTradingWatchlistScreenDashboardRouter: Definition<WealthDigitalInvestingWatchlistScreenRouter>

    /**
     * The definition for the [WealthDigitalInvestingWatchlistScreenRouter] to be used within the scope.
     * This definition used as definition for instance of the tab.
     */
    lateinit var digitalInvestingTradingWatchlistScreenTabRouter: Definition<WealthDigitalInvestingWatchlistScreenRouter>

    /**
     * The definition for the [DigitalInvestingInstrumentViewScreenRouter] to be used within the scope.
     */
    lateinit var digitalInvestingTradingInstrumentViewScreenRouter: Definition<DigitalInvestingInstrumentViewScreenRouter>

    /**
     * The definition for the [DigitalInvestingInstrumentViewScreenRouter] to be used within the scope.
     * This definition used as definition for instance, created from Tile.
     */
    lateinit var digitalInvestingTradingInstrumentViewScreenDashboardRouter: Definition<DigitalInvestingInstrumentViewScreenRouter>

    /**
     * The definition for the [DigitalInvestingInstrumentViewScreenRouter] to be used within the scope.
     * This definition used as definition for instance of the tab.
     */
    lateinit var digitalInvestingTradingInstrumentViewScreenTabRouter: Definition<DigitalInvestingInstrumentViewScreenRouter>

    /**
     * The definition for the [WealthDigitalInvestingOrderInitiationScreenRouter] to be used within the scope.
     */
    lateinit var digitalInvestingTradingOrderInitiationScreenRouter: Definition<WealthDigitalInvestingOrderInitiationScreenRouter>

    /**
     * The definition for the [WealthDigitalInvestingOrderReviewScreenRouter] to be used within the scope.
     */
    lateinit var digitalInvestingTradingOrderReviewScreenRouter: Definition<WealthDigitalInvestingOrderReviewScreenRouter>

    /**
     * The definition for the [WealthDigitalInvestingOrderStatusScreenRouter] to be used within the scope.
     */
    lateinit var digitalInvestingTradingOrderStatusScreenRouter: Definition<WealthDigitalInvestingOrderStatusScreenRouter>

    /**
     * The definition for the [DigitalInvestingInstrumentSearchRouter] to be used within the scope.
     * This instance is used by default
     */
    lateinit var digitalInvestingTradingInstrumentSearchRouter: Definition<DigitalInvestingInstrumentSearchRouter>

    /**
     * The definition for the [DigitalInvestingInstrumentSearchRouter] to be used within the scope.
     * This instance is used by instance, created from tab.
     */
    lateinit var digitalInvestingTradingInstrumentSearchTabRouter: Definition<DigitalInvestingInstrumentSearchRouter>

    /**
     * The definition for the [DigitalInvestingOrderListRouter] to be used within the scope.
     */
    lateinit var digitalInvestingTradingOrderListRouter: Definition<DigitalInvestingOrderListRouter>

    /**
     * The definition for the [DigitalInvestingOrderListRouter] to be used within the scope.
     */
    lateinit var digitalInvestingTradingOrdersListScreenDashboardRouter: Definition<DigitalInvestingOrderListRouter>

    /**
     * The definition for the [DigitalInvestingOrderListRouter] to be used within the scope.
     */
    lateinit var digitalInvestingTradingOrdersListScreenTabRouter: Definition<DigitalInvestingOrderListRouter>

    /**
     * The definition for the [WealthDigitalInvestingOrderDetailsScreenRouter] to be used within the scope.
     */
    lateinit var digitalInvestingTradingOrderDetailsScreenRouter: Definition<WealthDigitalInvestingOrderDetailsScreenRouter>

    /**
     * The definition for the [WealthDigitalInvestingOrderDetailsScreenRouter] to be used within the scope.
     * Router used by Digital Investing Journey journey order details screen in home tab. Used by [OrdersTile] at the Dashboard screen.
     */
    lateinit var digitalInvestingTradingOrderDetailsScreenDashboardRouter: Definition<WealthDigitalInvestingOrderDetailsScreenRouter>

    /**
     * The definition for the [WealthDigitalInvestingOrderDetailsScreenRouter] to be used within the scope.
     */
    lateinit var digitalInvestingTradingOrderDetailsScreenTabRouter: Definition<WealthDigitalInvestingOrderDetailsScreenRouter>

    /**
     * The definition for the [DigitalInvestingPositionListRouter] to be used within the scope.
     */
    lateinit var digitalInvestingTradingPositionListRouter: Definition<DigitalInvestingPositionListRouter>

    /**
     * The definition for the [DigitalInvestingPositionListRouter] to be used within the scope.
     */
    lateinit var digitalInvestingTradingPositionListTabRouter: Definition<DigitalInvestingPositionListRouter>

    /**
     * The definition for the [DigitalInvestingPositionListRouter] to be used within the scope.
     */
    lateinit var digitalInvestingTradingInfoRouter: Definition<DigitalInvestingStatisticsInfoRouter>

    /**
     * The definition for the [WatchlistTileRouter] to be used within the scope.
     */
    lateinit var digitalInvestingTradingWatchlistTileRouterDefinition: Definition<WatchlistTileRouter>

    /**
     * The definition for the [OrdersTileRouter] to be used within the scope.
     */
    lateinit var digitalInvestingTradingOrdersTileRouterDefinition: Definition<OrdersTileRouter>

}

