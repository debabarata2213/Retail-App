package com.backbase.modelbank.retailbankingapp.journey.di_dashboard

import android.app.Application
import androidx.navigation.NavController
import com.backbase.android.app.apiRoot
import com.backbase.android.clients.investmentapiv2.api.AllocationApi
import com.backbase.android.clients.investmentapiv2.api.ClientApi
import com.backbase.android.clients.investmentapiv2.api.ContentApi
import com.backbase.android.clients.investmentapiv2.api.PlatformApi
import com.backbase.android.clients.investmentapiv2.api.PortfolioApi
import com.backbase.android.wealth.journey.diDashboard.DiDashboardConfiguration
import com.backbase.android.wealth.journey.diDashboard.DiDashboardJourneyScope
import com.backbase.android.wealth.journey.diDashboard.routing.DefaultDiDashboardRouter
import com.backbase.android.wealth.journey.diDashboard.routing.DefaultDiNewsDetailsScreenRouter
import com.backbase.android.wealth.journey.diDashboard.routing.DefaultDiNewsInsightsScreenRouter
import com.backbase.android.wealth.journey.diDashboard.routing.DiDashboardRouter
import com.backbase.android.wealth.journey.diDashboard.routing.DiNewsDetailsRouter
import com.backbase.android.wealth.journey.diDashboard.routing.DiNewsInsightsRouter
import com.backbase.android.wealth.journey.diDashboard.tile.aum.AumTileRouter
import com.backbase.android.wealth.journey.diDashboard.usecase.DiDashboardUseCase
import com.backbase.android.wealth.journey.diDashboard.usecase.GenDiDashboardUseCase
import org.koin.core.definition.Definition
import org.koin.core.module.Module
import org.koin.dsl.ScopeDSL
import org.koin.dsl.module
import java.net.URI

/**
 * Provides a Koin module for configuring dependencies within the Digital Investing Dashboard journey.
 * This module allows customization of the Investing menu configuration.
 *
 * @param block A lambda function to configure the Digital Investing Dashboard dependencies.
 */
internal fun Module.diDashboardModule(block: RetailDiDashboardDependenciesScope.() -> Unit) {
    val dependencies = RetailDiDashboardDependenciesScope().apply(block)

    scope<DiDashboardJourneyScope> {

        apis()

        with(dependencies) {

            scoped(definition = diDashboardConfiguration)
            scoped(definition = diDashboardUseCase)

            factory(definition = diDashboardRouter)
            factory(definition = diNewsDetailsRouter)
            factory(definition = diNewsInsightsRouter)

            scoped(definition = diAumTileRouterDefinition)
        }
    }
}

internal fun diDashboardModule(): Module = module {
    diDashboardModule {
        diDashboardUseCase = {
            GenDiDashboardUseCase(
                portfolioApi = get(),
                allocationApi = get(),
                contentApi = get(),
                platformApi = get(),
                clientApi = get(),
            )
        }

        diDashboardConfiguration = {
            DiDashboardConfiguration {}
        }

        diDashboardRouter = { (navController: NavController) ->
            RetailDiDashboardRouter(
                appRouter = get(),
                delegate = DefaultDiDashboardRouter(navController, get())
            )
        }

        diNewsDetailsRouter = { (navController: NavController) ->
            RetailDiNewsDetailsRouter(
                appRouter = get(),
                delegate = DefaultDiNewsDetailsScreenRouter(navController)
            )
        }

        diNewsInsightsRouter = { (navController: NavController) ->
            RetailDiNewsInsightsRouter(
                appRouter = get(),
                delegate = DefaultDiNewsInsightsScreenRouter(navController, get())
            )
        }

        diAumTileRouterDefinition = {
            RetailDiAumTileRouter(appBottomMenuSelector = get())
        }
    }
}

private fun ScopeDSL.apis() {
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
        ContentApi(
            context = get<Application>(),
            moshi = get(),
            parser = get(),
            serverUri = URI.create("${apiRoot()}/investment"),
            provider = get(),
            backbase = get()
        )
    }
    scoped {
        PlatformApi(
            context = get<Application>(),
            moshi = get(),
            parser = get(),
            serverUri = URI.create("${apiRoot()}/investment"),
            provider = get(),
            backbase = get()
        )
    }
    scoped {
        ClientApi(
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
 * A scope class used to define dependencies for the Digital Investing Dashboard module.
 *
 * This class allows you to specify the providers for the configuration, routers and usecase
 * required by the Digital Investing Dashboard feature.
 */
internal class RetailDiDashboardDependenciesScope {

    /**
     * The definition for the [DiDashboardConfiguration] to be used within the scope.
     */
    lateinit var diDashboardConfiguration: Definition<DiDashboardConfiguration>

    /**
     * The definition for the [DiDashboardUseCase] to be used within the scope.
     */
    lateinit var diDashboardUseCase: Definition<DiDashboardUseCase>

    /**
     * The definition for the [DiDashboardRouter] to be used within the scope.
     */
    lateinit var diDashboardRouter: Definition<DiDashboardRouter>

    /**
     * The definition for the [DiNewsDetailsRouter] to be used within the scope.
     */
    lateinit var diNewsDetailsRouter: Definition<DiNewsDetailsRouter>

    /**
     * The definition for the [DiNewsInsightsRouter] to be used within the scope.
     */
    lateinit var diNewsInsightsRouter: Definition<DiNewsInsightsRouter>

    /**
     * The definition for the [AumTileRouter] to be used within the scope.
     */
    lateinit var diAumTileRouterDefinition: Definition<AumTileRouter>
}