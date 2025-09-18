package com.backbase.modelbank.retailbankingapp.journey.digitalinvestingtrading

import com.backbase.android.app.AppRouting
import com.backbase.android.wealth.journey.digitalinvesting.DigitalInvestingJourney
import com.backbase.android.wealth.journey.digitalinvesting.routing.DigitalInvestingInstrumentViewScreenRouter

/**
 * An implementation of the [DigitalInvestingInstrumentViewScreenRouter]. Used by the [DigitalInvestingJourney]
 * instance by Instrument View Screen
 *
 * @property appRouter is an instance of the [AppRouting] to navigate the [DigitalInvestingJourney]
 * through the Application.
 * @property delegate is a delegate that holds the implementation of the rest functions, where custom
 * implementation is not need
 */
internal class RetailInstrumentViewScreenRouter(
    private val appRouter: AppRouting,
    private val delegate: DigitalInvestingInstrumentViewScreenRouter
): DigitalInvestingInstrumentViewScreenRouter by delegate {

    /**
     * Invokes when user clicks back toolbar back button on Instrument View Screen.
     */
    override fun onNavigateUp() {
        appRouter.getNavController().navigateUp()
    }
}