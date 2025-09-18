package com.backbase.modelbank.retailbankingapp.journey.digitalinvestingtrading

import com.backbase.android.app.AppRouting
import com.backbase.android.wealth.journey.digitalinvesting.DigitalInvestingJourney
import com.backbase.android.wealth.journey.digitalinvesting.routing.WealthDigitalInvestingWatchlistScreenRouter

/**
 * An implementation of the [WealthDigitalInvestingWatchlistScreenRouter]. Used by the [DigitalInvestingJourney]
 * instance by the Watchlist Screen. This implementation
 * injected into the [DigitalInvestingJourney] instance in case if the second level should be without bottom
 * nav menu.
 *
 * @property appRouter is an instance of the [AppRouting] to navigate the [DigitalInvestingJourney]
 * through the Application.
 * @property delegate is a delegate that holds the implementation of the rest functions, where custom
 * implementation is not need.
 */
internal class RetailWatchlistScreenBottomlessRouter(
    private val appRouter: AppRouting,
    private val delegate: WealthDigitalInvestingWatchlistScreenRouter
): WealthDigitalInvestingWatchlistScreenRouter by delegate {

    /**
     * Invokes when the user clicks the back button at the toolbar of the Watchlist screen.
     */
    override fun onInstrumentsWatchlistNavigateUp() {
        appRouter.getNavController().navigateUp()
    }
}