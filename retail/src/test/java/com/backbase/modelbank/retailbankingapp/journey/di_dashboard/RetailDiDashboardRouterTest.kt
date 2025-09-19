@file:Suppress("INVISIBLE_MEMBER", "INVISIBLE_REFERENCE")

package com.backbase.modelbank.retailbankingapp.journey.di_dashboard

import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.android.wealth.journey.diDashboard.routing.DefaultDiDashboardRouter
import com.backbase.android.wealth.journey.digitalinvesting.DigitalInvestingJourney.Arg
import com.backbase.android.wealth.journey.digitalinvesting.DigitalInvestingJourneyInstanceId
import com.backbase.android.wealth.journey.digitalinvesting.routing.args.PortfolioDetailsArgs
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.RetailAppRouter
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardDigitalInvestingTradingQualifiers.TRADING_ORDER_DETAILS_TILE
import com.backbase.modelbank.retailbankingapp.journey.digitalinvestingtrading.createPortfolio
import com.google.common.truth.Truth.assertThat
import io.mockk.Runs
import io.mockk.confirmVerified
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.verify
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import java.util.UUID
import com.backbase.android.wealth.journey.diDashboard.DiDashboardJourney.Arg as DiDashboardArg

@RunWith(RobolectricTestRunner::class)
class RetailDiDashboardRouterTest {

    @Test
    fun `verify the Trading journey opens when portfolio is clicked`() {
        val navController = mockk<NavController> {
            every { navigate(resId = any(), args = any()) } just Runs
        }
        val appRouting: AppRouting = RetailAppRouter().apply {
            bind(navController)
        }

        val expectedNavId = R.id.action_to_digitalInvestingTradingJourney
        val expectedDiJourneyStartDestId =
            com.backbase.android.wealth.journey.digitalinvesting.R.id.wealthManagement_digitalInvesting_old_overview_screen
        val expectedPortfolioId = UUID.randomUUID()
        val expectedPortfolio = createPortfolio(expectedPortfolioId)

        val router = RetailDiDashboardRouter(
            appRouter = appRouting,
            delegate = DefaultDiDashboardRouter(navController, null),
        )

        router.onPortfolioClick(expectedPortfolio)

        verify {
            navController.navigate(
                eq(expectedNavId),
                withArg {
                    val diJourneyArgs = it.getParcelable<Arg>("arg_di_trading_journey")

                    val actualStartDestId = requireNotNull(diJourneyArgs).startDestination
                    val instanceId = diJourneyArgs.instanceId

                    val portfolioDetailsArgs =
                        diJourneyArgs.startDestArgs?.getParcelable<PortfolioDetailsArgs>("arg_di_trading_portfolio_details")
                    val portfolioId = requireNotNull(portfolioDetailsArgs?.portfolioId)

                    assertThat(actualStartDestId).isEqualTo(expectedDiJourneyStartDestId)
                    assertThat(instanceId).isInstanceOf(DigitalInvestingJourneyInstanceId.Custom::class.java)
                    assertThat(instanceId?.value).isEqualTo(TRADING_ORDER_DETAILS_TILE)
                    assertThat(portfolioId).isEqualTo(expectedPortfolioId.toString())
                }
            )
        }
        confirmVerified(navController)
    }

    @Test
    fun `verify the News Insights Screen opens when News View all is clicked`() {
        val navController = mockk<NavController> {
            every { navigate(resId = any(), args = any()) } just Runs
        }
        val appRouting: AppRouting = RetailAppRouter().apply {
            bind(navController)
        }

        val expectedNavId = R.id.action_to_diDashboardJourney
        val expectedDiJourneyStartDestId =
            com.backbase.android.wealth.journey.diDashboard.R.id.wealthManagement_dashboard_news_insights_screen

        val router = RetailDiDashboardRouter(
            appRouter = appRouting,
            delegate = DefaultDiDashboardRouter(navController, null),
        )

        router.onNewsViewAllClick()

        verify {
            navController.navigate(
                eq(expectedNavId),
                withArg {
                    val diJourneyArgs = it.getParcelable<DiDashboardArg>("arg_di_dashboard_journey")

                    val actualStartDestId = requireNotNull(diJourneyArgs).startDestination

                    assertThat(actualStartDestId).isEqualTo(expectedDiJourneyStartDestId)
                }
            )
        }
        confirmVerified(navController)
    }
}