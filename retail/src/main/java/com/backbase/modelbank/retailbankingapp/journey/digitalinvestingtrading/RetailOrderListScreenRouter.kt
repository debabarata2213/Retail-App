package com.backbase.modelbank.retailbankingapp.journey.digitalinvestingtrading

import com.backbase.android.app.AppRouting
import com.backbase.android.wealth.journey.digitalinvesting.DigitalInvestingJourney
import com.backbase.android.wealth.journey.digitalinvesting.R
import com.backbase.android.wealth.journey.digitalinvesting.models.OrderInfo
import com.backbase.android.wealth.journey.digitalinvesting.orderDetails.WealthDigitalInvestingOrderDetailsScreen
import com.backbase.android.wealth.journey.digitalinvesting.routing.DigitalInvestingOrderListRouter
import com.backbase.android.wealth.journey.digitalinvesting.routing.WealthDigitalInvestingOrderDetailsScreenRouter
import com.backbase.android.wealth.journey.digitalinvesting.routing.args.OrderDetailsArgs
import com.backbase.modelbank.retailbankingapp.journey.digitalinvestingtrading.BottomTabDigitalInvestingTradingQualifiers.TRADING_INVEST_BOTTOM_TAB_ORDER_DETAILS_TAB

/**
 * An implementation of the [WealthDigitalInvestingOrderDetailsScreenRouter]. Used by the [DigitalInvestingJourney]
 * instance by the Order Details Screen.
 *
 * @property appRouter is an instance of the [AppRouting] to navigate the [DigitalInvestingJourney]
 * through the Application.
 * @property delegate is a delegate that holds the implementation of the rest functions, where custom
 * implementation is not need.
 */
internal class RetailOrderListScreenRouter(
    private val appRouter: AppRouting,
    private val delegate: DigitalInvestingOrderListRouter
): DigitalInvestingOrderListRouter by delegate {

    /**
     * Invokes when the user clicks the order item on the order list.
     *
     * @param order is an instance of the clicked item.
     */
    override fun onOrderClick(order: OrderInfo) {
        val detailsArgs = OrderDetailsArgs(order.id.toString())
        appRouter.navigateToInvestment(
            startDestArgs = WealthDigitalInvestingOrderDetailsScreen.buildArgs(detailsArgs),
            startDestId = R.id.wealthManagement_digitalInvesting_orderDetails_screen,
            instanceIdName = TRADING_INVEST_BOTTOM_TAB_ORDER_DETAILS_TAB
        )
    }
}