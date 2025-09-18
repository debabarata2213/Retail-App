package com.backbase.modelbank.retailbankingapp.journey.di_dashboard

import com.backbase.android.app.AppRouting
import com.backbase.android.wealth.journey.diDashboard.DiDashboardJourney
import com.backbase.android.wealth.journey.diDashboard.routing.DiNewsInsightsRouter

/**
 * An implementation of the [DiNewsInsightsRouter]. Used by the [DiDashboardJourney] instance by
 * the News Insights Screen.
 *
 * @property appRouter is an instance of the [AppRouting] to navigate the [DiDashboardJourney]
 * through the Application.
 * @property delegate is a delegate that holds the implementation of the rest functions, where custom
 * implementation is not need.
 */
class RetailDiNewsInsightsRouter(
    private val appRouter: AppRouting,
    private val delegate: DiNewsInsightsRouter
) : DiNewsInsightsRouter by delegate {

    /**
     * Handles navigation when the up button is clicked in the toolbar of News Insights Screen.
     */
    override fun onNavigateUp() {
        appRouter.getNavController().popBackStack()
    }
}