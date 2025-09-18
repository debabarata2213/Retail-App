package com.backbase.modelbank.retailbankingapp.journey.digitalinvestingtrading

import com.backbase.android.app.AppRouting
import com.backbase.android.wealth.journey.digitalinvesting.DigitalInvestingJourney
import com.backbase.android.wealth.journey.digitalinvesting.R
import com.backbase.android.wealth.journey.digitalinvesting.instrumentView.WealthDigitalInvestingInstrumentViewScreen
import com.backbase.android.wealth.journey.digitalinvesting.models.PositionItem
import com.backbase.android.wealth.journey.digitalinvesting.models.WealthInstrumentInfo
import com.backbase.android.wealth.journey.digitalinvesting.routing.DigitalInvestingPositionListRouter
import com.backbase.modelbank.retailbankingapp.journey.digitalinvestingtrading.BottomTabDigitalInvestingTradingQualifiers.TRADING_INVEST_BOTTOM_TAB_INSTRUMENT

/**
 * Is an implementation of the [DigitalInvestingPositionListRouter] which is used by the
 * Digital investing Trading Journey's Positions List Screen. This implementation
 * injected into the [DigitalInvestingJourney] instance in case if the second level should be with a bottom
 * nav menu.
 *
 * @property appRouter is an instance of the [AppRouting] to navigate the [DigitalInvestingJourney]
 * through the Application.
 * @property delegate is a delegate that holds the implementation of the rest functions, where custom
 * implementation is not need.
 */
internal class RetailPositionListScreenRouter(
    private val appRouter: AppRouting,
    private val delegate: DigitalInvestingPositionListRouter
): DigitalInvestingPositionListRouter by delegate {

    /**
     * Invokes when the user clicks on holding item
     *
     * @param portfolioId is an id of the related tradable Portfolio.
     * @param position is a related holding info.
     * @param instrument is an instrument,related to the clicked holding
     */
    override fun onPositionClick(
        portfolioId: String?,
        position: PositionItem?,
        instrument: WealthInstrumentInfo?
    ) {
        appRouter.navigateToInvestment(
            startDestArgs = WealthDigitalInvestingInstrumentViewScreen.buildArgs(instrument!!, portfolioId),
            startDestId = R.id.wealthManagement_digitalInvesting_instrumentView_screen,
            instanceIdName = TRADING_INVEST_BOTTOM_TAB_INSTRUMENT
        )
    }
}