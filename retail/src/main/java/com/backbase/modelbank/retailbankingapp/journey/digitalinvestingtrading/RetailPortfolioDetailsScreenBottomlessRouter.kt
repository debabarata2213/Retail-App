package com.backbase.modelbank.retailbankingapp.journey.digitalinvestingtrading

import android.os.Bundle
import com.backbase.android.app.AppRouting
import com.backbase.android.wealth.journey.digitalinvesting.DigitalInvestingJourney
import com.backbase.android.wealth.journey.digitalinvesting.R
import com.backbase.android.wealth.journey.digitalinvesting.instrumentSearch.DigitalInvestingInstrumentSearchScreen
import com.backbase.android.wealth.journey.digitalinvesting.instrumentView.WealthDigitalInvestingInstrumentViewScreen
import com.backbase.android.wealth.journey.digitalinvesting.models.OrderInfo
import com.backbase.android.wealth.journey.digitalinvesting.models.PositionItem
import com.backbase.android.wealth.journey.digitalinvesting.models.WealthInstrumentInfo
import com.backbase.android.wealth.journey.digitalinvesting.orderDetails.WealthDigitalInvestingOrderDetailsScreen
import com.backbase.android.wealth.journey.digitalinvesting.positionList.DigitalInvestingPositionListScreen
import com.backbase.android.wealth.journey.digitalinvesting.routing.DigitalInvestingPortfolioDetailsRouter
import com.backbase.android.wealth.journey.digitalinvesting.routing.args.OrderDetailsArgs
import com.backbase.android.wealth.journey.digitalinvesting.watchlistAssets.WealthDigitalInvestingWatchlistScreen
import com.backbase.modelbank.retailbankingapp.journey.digitalinvestingtrading.BottomTabDigitalInvestingTradingQualifiers.TRADING_INVEST_BOTTOM_TAB
import com.backbase.modelbank.retailbankingapp.journey.digitalinvestingtrading.BottomTabDigitalInvestingTradingQualifiers.TRADING_INVEST_BOTTOM_TAB_INSTRUMENT
import com.backbase.modelbank.retailbankingapp.journey.digitalinvestingtrading.BottomTabDigitalInvestingTradingQualifiers.TRADING_INVEST_BOTTOM_TAB_ORDER_DETAILS_TAB

/**
 * Is an implementation of the [DigitalInvestingPortfolioDetailsRouter] which is used by the
 * Digital investing Trading Journey's Portfolio Details Screen. Apparently, - the first screen in the
 * whole journey's hierarchy (the first one you could see at the 'Investing' tab). This implementation
 * injected into the [DigitalInvestingJourney] instance in case if the second level should be without bottom
 * bar.
 *
 * @property appRouter is an instance of the [AppRouting] to navigate the [DigitalInvestingJourney]
 * through the Application.
 * @property delegate is a delegate that holds the implementation of the rest functions, where custom
 * implementation is not need.
 */
internal class RetailPortfolioDetailsScreenBottomlessRouter(
    private val appRouter: AppRouting,
    private val delegate: DigitalInvestingPortfolioDetailsRouter
): DigitalInvestingPortfolioDetailsRouter by delegate {

    /**
     * Invokes when the user clicks the order item of the Order's card.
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

    /**
     * Invokes when the user clicks the holding item of the Holding's card.
     *
     * @param portfolioId is an id of the related tradable portfolio.
     * @param position is an instance of the position, clicked by user.
     * @param instrument in an instance of the related the clicked holding instrument.
     */
    override fun onPositionsClick(
        portfolioId: String?,
        position: PositionItem,
        instrument: WealthInstrumentInfo
    ) {
        appRouter.navigateToInvestment(
            startDestArgs = WealthDigitalInvestingInstrumentViewScreen.buildArgs(instrument, portfolioId),
            startDestId = R.id.wealthManagement_digitalInvesting_instrumentView_screen,
            instanceIdName = TRADING_INVEST_BOTTOM_TAB_INSTRUMENT
        )
    }

    /**
     * Invokes when the user clicks the search field, placed at the top.
     *
     * @param portfolioId is an id of the related tradable portfolio.
     */
    override fun onSearchForInstrumentsClick(portfolioId: String?) {
        navigateToInvestmentScreen(
            args = DigitalInvestingInstrumentSearchScreen.buildArgs(portfolioId),
            screenId = R.id.wealthManagement_digitalInvesting_instrumentSearch_screen
        )
    }

    /**
     * Invokes when the user clicks the 'View all' button on the Orders Card.
     */
    override fun onSeeAllOrdersClick() {
        navigateToInvestmentScreen(
            args = null,
            screenId = R.id.wealthManagement_digitalInvesting_orderList_screen
        )
    }

    /**
     * Invokes when the user clicks the 'View all' button on the Holdings Card.
     *
     * @param portfolioId is an id of the related tradable portfolio.
     */
    override fun onSeeAllPositionsClick(portfolioId: String) {
        navigateToInvestmentScreen(
            args = DigitalInvestingPositionListScreen.buildArgs(portfolioId),
            screenId = R.id.wealthManagement_digitalInvesting_positionList_screen
        )
    }

    /**
     * Invokes when the user clicks the 'View all' button on the Watchlist Card.
     *
     * @param portfolioId is an id of the related tradable portfolio.
     */
    override fun onSeeAllWatchlistClick(portfolioId: String?) {
        navigateToInvestmentScreen(
            args = WealthDigitalInvestingWatchlistScreen.buildArgs(portfolioId),
            screenId = R.id.wealthManagement_digitalInvesting_watchlist_screen
        )
    }

    /**
     * Invokes when the user clicks the item of the Holding's card, Watchlist card
     *
     * @param portfolioId is an id of the related tradable portfolio.
     * @param instrument is an instance of the clicked item.
     */
    override fun onInstrumentClick(portfolioId: String?, instrument: WealthInstrumentInfo) {
        appRouter.navigateToInvestment(
            startDestArgs = WealthDigitalInvestingInstrumentViewScreen.buildArgs(instrument, portfolioId),
            startDestId = R.id.wealthManagement_digitalInvesting_instrumentView_screen,
            instanceIdName = TRADING_INVEST_BOTTOM_TAB_INSTRUMENT
        )
    }

    /**
     * A private function not simply duplicate the code.
     */
    private fun navigateToInvestmentScreen(
        screenId: Int,
        args: Bundle? = null
    ) {
        appRouter.navigateToInvestment(
            startDestArgs = args,
            startDestId = screenId,
            instanceIdName = TRADING_INVEST_BOTTOM_TAB
        )
    }
}