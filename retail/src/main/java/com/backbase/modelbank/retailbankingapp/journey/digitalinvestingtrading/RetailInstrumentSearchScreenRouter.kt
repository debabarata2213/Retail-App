package com.backbase.modelbank.retailbankingapp.journey.digitalinvestingtrading

import com.backbase.android.app.AppRouting
import com.backbase.android.wealth.journey.digitalinvesting.DigitalInvestingJourney
import com.backbase.android.wealth.journey.digitalinvesting.R
import com.backbase.android.wealth.journey.digitalinvesting.instrumentView.WealthDigitalInvestingInstrumentViewScreen
import com.backbase.android.wealth.journey.digitalinvesting.models.WealthInstrumentInfo
import com.backbase.android.wealth.journey.digitalinvesting.routing.DigitalInvestingInstrumentSearchRouter
import com.backbase.modelbank.retailbankingapp.journey.digitalinvestingtrading.BottomTabDigitalInvestingTradingQualifiers.TRADING_INVEST_BOTTOM_TAB_INSTRUMENT

/**
 * An implementation of the [DigitalInvestingInstrumentSearchRouter]. Used by the [DigitalInvestingJourney]
 * instance, when we are showing a second level of the Journey with [BottomMenu] presented.
 *
 * @property appRouter is an instance of the [AppRouting] to navigate the [DigitalInvestingJourney]
 * through the Application.
 * @property delegate is a delegate that holds the implementation of the rest functions, where custom
 * implementation is not need
 */
internal class RetailInstrumentSearchScreenRouter(
    private val appRouter: AppRouting,
    private val delegate: DigitalInvestingInstrumentSearchRouter
): DigitalInvestingInstrumentSearchRouter by delegate {

    /**
     * Invokes when the user click on the list item
     *
     * @param portfolioId is an id of the tradable portfolio.
     * @param instrument is an instance of the Instrument, the user clicked on.
     */
    override fun onInstrumentClick(portfolioId: String?, instrument: WealthInstrumentInfo) {
        appRouter.navigateToInvestment(
            startDestArgs = WealthDigitalInvestingInstrumentViewScreen.buildArgs(instrument, portfolioId),
            startDestId = R.id.wealthManagement_digitalInvesting_instrumentView_screen,
            instanceIdName = TRADING_INVEST_BOTTOM_TAB_INSTRUMENT
        )
    }
}