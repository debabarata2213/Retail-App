package com.backbase.modelbank.retailbankingapp.journey.digitalinvestingtrading

import com.backbase.android.app.AppRouting
import com.backbase.android.wealth.journey.digitalinvesting.DigitalInvestingJourney
import com.backbase.android.wealth.journey.digitalinvesting.routing.DigitalInvestingInstrumentSearchRouter

/**
 * An implementation of the [DigitalInvestingInstrumentSearchRouter]. Used by the [DigitalInvestingJourney]
 * instance, when we are showing a second level of the Journey without [BottomMenu].
 *
 * @property appRouter is an instance of the [AppRouting] to navigate the [DigitalInvestingJourney]
 *  * through the Application.
 * @property delegate is a delegate that holds the implementation of the rest functions, where custom
 * implementation is not need
 */
class RetailInstrumentSearchScreenBottomlessRouter(
    private val appRouter: AppRouting,
    private val delegate: DigitalInvestingInstrumentSearchRouter
): DigitalInvestingInstrumentSearchRouter by delegate {

    /**
     * Invokes when user clicks back toolbar back button on search button screen.
     */
    override fun onNavigateUp() {
        appRouter.getNavController().navigateUp()
    }
}