package com.backbase.modelbank.retailbankingapp.journey.digitalinvestingtrading

import com.backbase.android.app.AppRouting
import com.backbase.android.wealth.journey.digitalinvesting.DigitalInvestingJourney
import com.backbase.android.wealth.journey.digitalinvesting.instrumentView.WealthDigitalInvestingInstrumentViewScreen
import com.backbase.android.wealth.journey.digitalinvesting.models.OrderInfo
import com.backbase.android.wealth.journey.digitalinvesting.models.PositionItem
import com.backbase.android.wealth.journey.digitalinvesting.R as WR
import com.backbase.android.wealth.journey.digitalinvesting.models.WealthInstrumentInfo
import com.backbase.android.wealth.journey.digitalinvesting.orderDetails.WealthDigitalInvestingOrderDetailsScreen
import com.backbase.android.wealth.journey.digitalinvesting.routing.DigitalInvestingPortfolioDetailsRouter
import com.backbase.android.wealth.journey.digitalinvesting.routing.args.OrderDetailsArgs
import com.backbase.modelbank.retailbankingapp.journey.digitalinvestingtrading.BottomTabDigitalInvestingTradingQualifiers.TRADING_INVEST_BOTTOM_TAB_INSTRUMENT
import com.backbase.modelbank.retailbankingapp.journey.digitalinvestingtrading.BottomTabDigitalInvestingTradingQualifiers.TRADING_INVEST_BOTTOM_TAB_ORDER_DETAILS_TAB

/**
 * Is an implementation of the [DigitalInvestingPortfolioDetailsRouter] which is used by the
 * Digital investing Trading Journey's Portfolio Details Screen. Apparently, - the first screen in the
 * whole journey's hierarchy (the first one you could see at the 'Investing' tab). This implementation
 * injected into the [DigitalInvestingJourney] instance in case if the second level should be with bottom
 * bar.
 *
 * @property appRouter is an instance of the [AppRouting] to navigate the [DigitalInvestingJourney]
 * through the Application.
 * @property delegate is a delegate that holds the implementation of the rest functions, where custom
 * implementation is not need.
 */
internal class RetailPortfolioDetailsScreenRouter(
    private val appRouter: AppRouting,
    private val delegate: DigitalInvestingPortfolioDetailsRouter
): DigitalInvestingPortfolioDetailsRouter by delegate {

    /**
     * Invokes when the user clicks the back button at the toolbar of the Portfolio details screen.
     */
    override fun onPortfolioDetailsNavigateUp() {
        appRouter.getNavController().navigateUp()
    }

    /**
     * Invokes when the user clicks the order item of the Order's card.
     *
     * @param order is an instance of the clicked item.
     */
    override fun onOrderClick(order: OrderInfo) {
        val detailsArgs = OrderDetailsArgs(order.id.toString())
        appRouter.navigateToInvestment(
            startDestArgs = WealthDigitalInvestingOrderDetailsScreen.buildArgs(detailsArgs),
            startDestId = WR.id.wealthManagement_digitalInvesting_orderDetails_screen,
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
            startDestId = WR.id.wealthManagement_digitalInvesting_instrumentView_screen,
            instanceIdName = TRADING_INVEST_BOTTOM_TAB_INSTRUMENT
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
            startDestId = WR.id.wealthManagement_digitalInvesting_instrumentView_screen,
            instanceIdName = TRADING_INVEST_BOTTOM_TAB_INSTRUMENT
        )
    }
}