package com.backbase.modelbank.retailbankingapp.journey.digitalinvestingtrading

import com.backbase.android.app.AppBottomMenuNavSelection
import com.backbase.android.app.AppRouting
import com.backbase.android.app.SelectBottomItem
import com.backbase.android.wealth.journey.diDashboard.DiDashboardJourney
import com.backbase.android.wealth.journey.digitalinvesting.DigitalInvestingJourney
import com.backbase.android.wealth.journey.digitalinvesting.models.OrderInfo
import com.backbase.android.wealth.journey.digitalinvesting.orderDetails.WealthDigitalInvestingOrderDetailsScreen
import com.backbase.android.wealth.journey.digitalinvesting.routing.args.OrderDetailsArgs
import com.backbase.android.wealth.journey.digitalinvesting.tile.orders.OrdersTileRouter
import com.backbase.deferredresources.DeferredText
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.android.wealth.journey.digitalinvesting.R as WR
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardDigitalInvestingTradingQualifiers.TRADING_ORDER_DETAILS_TILE

/**
 * Is an implementation of the [OrdersTileRouter], which is used by the Order Tile Card, placed at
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
internal class RetailOrdersTileRouter(
    private val appRouter: AppRouting,
    private val appBottomMenuSelector: AppBottomMenuNavSelection,
) : OrdersTileRouter {

    /**
     * Invokes when the user clicks the order item on the order list inside the card.
     *
     * @param orderInfo is an instance of the clicked item.
     */
    override fun onOrderClick(orderInfo: OrderInfo) {
        appRouter.navigateToInvestment(
            startDestArgs = WealthDigitalInvestingOrderDetailsScreen.buildArgs(
                OrderDetailsArgs(orderId = orderInfo.id.toString())
            ),
            startDestId = WR.id.wealthManagement_digitalInvesting_orderDetails_screen,
            instanceIdName = TRADING_ORDER_DETAILS_TILE
        )
    }

    /**
     * Invokes when the user clicks the 'View all' button, placed at the right top of the card.
     */
    @Deprecated(message = "Ignored as this button is no longer supported.")
    override fun onViewAllClick() {
        appBottomMenuSelector.select(
            SelectBottomItem {
                title = DeferredText.Resource(R.string.usApp_mainMenu_investing)
            }
        )
    }
}