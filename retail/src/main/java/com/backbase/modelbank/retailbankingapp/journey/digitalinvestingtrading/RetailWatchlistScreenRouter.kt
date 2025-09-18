package com.backbase.modelbank.retailbankingapp.journey.digitalinvestingtrading

import com.backbase.android.app.AppRouting
import com.backbase.android.wealth.journey.digitalinvesting.DigitalInvestingJourney
import com.backbase.android.wealth.journey.digitalinvesting.R
import com.backbase.android.wealth.journey.digitalinvesting.instrumentView.WealthDigitalInvestingInstrumentViewScreen
import com.backbase.android.wealth.journey.digitalinvesting.models.WealthInstrumentInfo
import com.backbase.android.wealth.journey.digitalinvesting.routing.WealthDigitalInvestingWatchlistScreenRouter
import com.backbase.modelbank.retailbankingapp.journey.digitalinvestingtrading.BottomTabDigitalInvestingTradingQualifiers.TRADING_INVEST_BOTTOM_TAB_INSTRUMENT

/**
 * An implementation of the [WealthDigitalInvestingWatchlistScreenRouter]. Used by the [DigitalInvestingJourney]
 * instance by the Watchlist Screen.
 *
 * @property appRouter is an instance of the [AppRouting] to navigate the [DigitalInvestingJourney]
 * through the Application.
 * @property delegate is a delegate that holds the implementation of the rest functions, where custom
 * implementation is not need.
 */
internal class RetailWatchlistScreenRouter(
    private val appRouter: AppRouting,
    private val delegate: WealthDigitalInvestingWatchlistScreenRouter
): WealthDigitalInvestingWatchlistScreenRouter by delegate {

    /**
     * Invokes when the user clicks on the instrument item from the Watchlist list
     *
     * @param portfolioId is an Id of the tradable portfolio.
     * @param instrument is an instance of the instrument from the Watchlist.
     */
    override fun onWatchlistInstrumentClick(
        portfolioId: String?,
        instrument: WealthInstrumentInfo
    ) {
        appRouter.navigateToInvestment(
            startDestArgs = WealthDigitalInvestingInstrumentViewScreen.buildArgs(instrument, portfolioId),
            startDestId = R.id.wealthManagement_digitalInvesting_instrumentView_screen,
            instanceIdName = TRADING_INVEST_BOTTOM_TAB_INSTRUMENT
        )
    }
}