package com.backbase.modelbank.retailbankingapp.journey.digitalinvestingtrading

import com.backbase.android.app.AppBottomMenuNavSelection
import com.backbase.android.app.AppRouting
import com.backbase.android.app.SelectBottomItem
import com.backbase.android.wealth.journey.diDashboard.DiDashboardJourney
import com.backbase.android.wealth.journey.digitalinvesting.DigitalInvestingJourney
import com.backbase.android.wealth.journey.digitalinvesting.instrumentView.WealthDigitalInvestingInstrumentViewScreen
import com.backbase.android.wealth.journey.digitalinvesting.models.WealthInstrumentInfo
import com.backbase.android.wealth.journey.digitalinvesting.tile.watchlist.WatchlistTileRouter
import com.backbase.deferredresources.DeferredText
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.android.wealth.journey.digitalinvesting.R as WR
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardDigitalInvestingTradingQualifiers.TRADING_INSTRUMENT_TILE

/**
 * Is an implementation of the [WatchlistTileRouter], which is used by the Watchlist Tile Card, placed at
 * the Dashboard screen.
 *
 * @property appRouter is an instance of the [AppRouting] to navigate the [DigitalInvestingJourney]
 * through the Application.
 *
 * @property appBottomMenuSelector is an instance of the [AppBottomMenuNavSelection] to navigate the
 * [DiDashboardJourney] through the Application. By default - clicks the 'Investing' tab on the
 * Bottom Nav Menu.
 *
 */
internal class RetailWatchlistTileRouter(
    private val appRouter: AppRouting,
    private val appBottomMenuSelector: AppBottomMenuNavSelection,
) : WatchlistTileRouter {

    /**
     * Invokes when the use click 'View all' button. Programmatically selects the 'Investing' tab.
     */
    @Deprecated(message = "Ignored as this button is no longer supported.")
    override fun onButtonClick() {
        appBottomMenuSelector.select(
            SelectBottomItem {
                title = DeferredText.Resource(R.string.usApp_mainMenu_investing)
            }
        )
    }

    /**
     * Invokes when the user clicks at the instrument item, presented in the Watchlist Tile Card.
     */
    override fun onInstrumentClick(instrument: WealthInstrumentInfo) {
        appRouter.navigateToInvestment(
            startDestArgs = WealthDigitalInvestingInstrumentViewScreen.buildArgs(
                instrument = instrument
            ),
            startDestId = WR.id.wealthManagement_digitalInvesting_instrumentView_screen,
            instanceIdName = TRADING_INSTRUMENT_TILE
        )
    }
}