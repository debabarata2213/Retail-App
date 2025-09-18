package com.backbase.modelbank.retailbankingapp.journey.digitalinvestingtrading

import com.backbase.android.app.AppRouting
import com.backbase.android.wealth.journey.digitalinvesting.DigitalInvestingJourney
import com.backbase.android.wealth.journey.digitalinvesting.routing.WealthDigitalInvestingOrderDetailsScreenRouter

/**
 * An implementation of the [WealthDigitalInvestingOrderDetailsScreenRouter]. Used by the [DigitalInvestingJourney]
 * instance by the Order Details Screen
 *
 * @property appRouter is an instance of the [AppRouting] to navigate the [DigitalInvestingJourney]
 * through the Application.
 * @property delegate is a delegate that holds the implementation of the rest functions, where custom
 * implementation is not need.
 */
internal class RetailOrderDetailsScreenRouter(
    private val appRouter: AppRouting,
    private val delegate: WealthDigitalInvestingOrderDetailsScreenRouter
): WealthDigitalInvestingOrderDetailsScreenRouter by delegate {

    /**
     * Function, called when the user clicks back button at the toolbar of the Screen.
     */
    override fun onOrderDetailsNavigateUp() {
        appRouter.getNavController().navigateUp()
    }
}