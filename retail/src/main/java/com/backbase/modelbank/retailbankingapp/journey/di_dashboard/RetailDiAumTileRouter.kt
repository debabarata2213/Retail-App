package com.backbase.modelbank.retailbankingapp.journey.di_dashboard

import com.backbase.android.app.AppBottomMenuNavSelection
import com.backbase.android.app.SelectBottomItem
import com.backbase.android.wealth.journey.diDashboard.DiDashboardJourney
import com.backbase.android.wealth.journey.diDashboard.tile.aum.AumTileRouter
import com.backbase.deferredresources.DeferredText
import com.backbase.modelbank.retailbankingapp.R

/**
 * Is an implementation of the [AumTileRouter], which is used by the AUM Tile Card, placed at
 * the Dashboard screen.
 *
 * @property appBottomMenuSelector is an instance of the [AppBottomMenuNavSelection] to navigate the
 * [DiDashboardJourney] through the Application. By default - clicks the 'Investing' tab on the
 * Bottom Nav Menu.
 *
 */
internal class RetailDiAumTileRouter(
    private val appBottomMenuSelector: AppBottomMenuNavSelection
) : AumTileRouter {

    /**
     * Invokes when the user clicks 'View all' button at the top of the AUM Tile card.
     * Programmatically selects the 'Investing' tab.
     */
    override fun onButtonClick() {
        appBottomMenuSelector.select(
            SelectBottomItem {
                title = DeferredText.Resource(R.string.usApp_mainMenu_investing)
            }
        )
    }
}