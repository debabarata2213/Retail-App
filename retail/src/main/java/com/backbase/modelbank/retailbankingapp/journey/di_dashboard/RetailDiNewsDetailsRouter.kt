package com.backbase.modelbank.retailbankingapp.journey.di_dashboard

import com.backbase.android.app.AppRouting
import com.backbase.android.wealth.journey.diDashboard.DiDashboardJourney
import com.backbase.android.wealth.journey.diDashboard.routing.DiNewsDetailsRouter

/**
 * An implementation of the [DiNewsDetailsRouter]. Not used anywhere in the [DiDashboardJourney].
 * Subject to removal in the future.
 *
 * @property appRouter is an instance of the [AppRouting] to navigate the [DiDashboardJourney]
 * through the Application.
 * @property delegate is a delegate that holds the implementation of the rest functions, where custom
 * implementation is not need.
 */
class RetailDiNewsDetailsRouter(
    private val appRouter: AppRouting,
    private val delegate: DiNewsDetailsRouter
) : DiNewsDetailsRouter by delegate {
}