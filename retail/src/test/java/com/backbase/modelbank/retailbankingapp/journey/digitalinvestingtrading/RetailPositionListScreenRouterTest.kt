package com.backbase.modelbank.retailbankingapp.journey.digitalinvestingtrading

import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.android.wealth.journey.digitalinvesting.DigitalInvestingJourney.Arg
import com.backbase.android.wealth.journey.digitalinvesting.routing.DefaultDigitalInvestingPositionListRouter
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.RetailAppRouter
import com.google.common.truth.Truth.assertThat
import io.mockk.Runs
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.verify
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import java.util.UUID

@RunWith(RobolectricTestRunner::class)
internal class RetailPositionListScreenRouterTest {

    private val navController = mockk<NavController>().apply {
        every { navigate(resId = any(), args = any()) } just Runs
    }
    private val appRouting: AppRouting = RetailAppRouter().apply {
        bind(navController)
    }
    private val router = RetailPositionListScreenRouter(
        appRouter = appRouting,
        delegate = DefaultDigitalInvestingPositionListRouter(navController)
    )

    @Test
    fun `verify the Instrument View screen opens when on Position click called`() {
        val expectedNavId = R.id.action_to_digitalInvestingTradingJourney
        val expectedDiJourneyStartDestId = com.backbase.android.wealth.journey.digitalinvesting.R.id.wealthManagement_digitalInvesting_instrumentView_screen
        val expectedPortfolioId = UUID.randomUUID().toString()
        val instrumentInfo = createInstrument(expectedPortfolioId)
        val positionItem = createPositionItem()

        router.onPositionClick(
            portfolioId = expectedPortfolioId,
            position = positionItem,
            instrument = instrumentInfo
        )

        verify {
            navController.navigate(
                eq(expectedNavId),
                withArg {
                    val diJouneyArgs = it.getParcelable<Arg>("arg_di_trading_journey")

                    val actualStartDestId = requireNotNull(diJouneyArgs).startDestination
                    assertThat(actualStartDestId).isEqualTo(expectedDiJourneyStartDestId)
                }
            )
        }
    }

    @Test
    fun `verify the Instrument View screen opens when on Position click called, with null params`() {
        val expectedNavId = R.id.action_to_digitalInvestingTradingJourney
        val expectedDiJourneyStartDestId = com.backbase.android.wealth.journey.digitalinvesting.R.id.wealthManagement_digitalInvesting_instrumentView_screen
        val expectedPortfolioId = UUID.randomUUID().toString()
        val instrumentInfo = createInstrument(expectedPortfolioId)

        router.onPositionClick(
            portfolioId = null,
            position = null,
            instrument = instrumentInfo
        )

        verify {
            navController.navigate(
                eq(expectedNavId),
                withArg {
                    val diJouneyArgs = it.getParcelable<Arg>("arg_di_trading_journey")

                    val actualStartDestId = requireNotNull(diJouneyArgs).startDestination
                    assertThat(actualStartDestId).isEqualTo(expectedDiJourneyStartDestId)
                }
            )
        }
    }
}