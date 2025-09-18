package com.backbase.modelbank.retailbankingapp.journey.di_dashboard

import com.backbase.android.app.AppRouting
import com.backbase.android.wealth.journey.diDashboard.DiDashboardJourney
import com.backbase.android.wealth.journey.diDashboard.models.PortfolioAllocationCombinedInfo
import com.backbase.android.wealth.journey.diDashboard.models.ProductType
import com.backbase.android.wealth.journey.diDashboard.routing.DiDashboardRouter
import com.backbase.android.wealth.journey.digitalinvesting.portfolioDetails.DigitalInvestingPortfolioDetailsScreen
import com.backbase.android.wealth.journey.digitalinvesting.routing.args.PortfolioDetailsArgs
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardDigitalInvestingTradingQualifiers.TRADING_ORDER_DETAILS_TILE
import com.backbase.modelbank.retailbankingapp.journey.digitalinvestingtrading.navigateToInvestment
import com.backbase.android.wealth.journey.diDashboard.R as DiDashboardR
import com.backbase.android.wealth.journey.digitalinvesting.R as DigitalInvestingR

/**
 * An implementation of the [DiDashboardRouter]. Used by the [DiDashboardJourney] instance by
 * the News Insights Screen.
 *
 * @property appRouter is an instance of the [AppRouting] to navigate the [DiDashboardJourney]
 * through the Application.
 * @property delegate is a delegate that holds the implementation of the rest functions, where custom
 * implementation is not need.
 */
class RetailDiDashboardRouter(
    private val appRouter: AppRouting,
    private val delegate: DiDashboardRouter
) : DiDashboardRouter by delegate {

    override fun onPortfolioClick(portfolio: PortfolioAllocationCombinedInfo) {
        navigateToDiTradingPortfolioDetails(portfolio)
    }

    override fun onNewsViewAllClick() {
        appRouter.navigateToDiDashboard(
            startDestId = DiDashboardR.id.wealthManagement_dashboard_news_insights_screen,
        )
    }

    /**
     * Navigates to the old design Portfolio details screen in Trading journey.
     */
    private fun navigateToDiTradingPortfolioDetails(portfolio: PortfolioAllocationCombinedInfo) {
        val screenArgs = DigitalInvestingPortfolioDetailsScreen.buildArgs(
            PortfolioDetailsArgs(portfolio.id.toString())
        )
        appRouter.navigateToInvestment(
            startDestArgs = screenArgs,
            startDestId = DigitalInvestingR.id.wealthManagement_digitalInvesting_old_overview_screen,
            instanceIdName = TRADING_ORDER_DETAILS_TILE
        )
    }
}