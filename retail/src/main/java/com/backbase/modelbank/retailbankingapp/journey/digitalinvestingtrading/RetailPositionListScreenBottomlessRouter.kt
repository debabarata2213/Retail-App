package com.backbase.modelbank.retailbankingapp.journey.digitalinvestingtrading

import com.backbase.android.app.AppRouting
import com.backbase.android.wealth.journey.digitalinvesting.DigitalInvestingJourney
import com.backbase.android.wealth.journey.digitalinvesting.routing.DigitalInvestingPositionListRouter

/**
 * Is an implementation of the [DigitalInvestingPositionListRouter] which is used by the
 * Digital investing Trading Journey's Positions List Screen. This implementation
 * injected into the [DigitalInvestingJourney] instance in case if the second level should be without bottom
 * nav menu.
 *
 * @property appRouter is an instance of the [AppRouting] to navigate the [DigitalInvestingJourney]
 * through the Application.
 * @property delegate is a delegate that holds the implementation of the rest functions, where custom
 * implementation is not need.
 */
class RetailPositionListScreenBottomlessRouter(
    private val appRouter: AppRouting,
    private val delegate: DigitalInvestingPositionListRouter
): DigitalInvestingPositionListRouter by delegate {

    /**
     * Invokes when the user clicks the back button at the top of the Toolbar
     * ath the Portfolio List Screen.
     */
    override fun onNavigateUp() {
        appRouter.getNavController().navigateUp()
    }
}