package com.backbase.modelbank.retailbankingapp.journey.digitalinvestingtrading

import android.content.Context
import androidx.navigation.NavController
import com.backbase.android.app.AppBottomMenuNavSelection
import com.backbase.android.app.AppRouting
import com.backbase.android.app.SelectBottomItem
import com.backbase.android.wealth.journey.digitalinvesting.DigitalInvestingJourney.Arg
import com.backbase.deferredresources.text.resolveToString
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.RetailAppRouter
import com.google.common.truth.Truth.assertThat
import io.mockk.CapturingSlot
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

@RunWith(RobolectricTestRunner::class)
internal class RetailWatchlistTileRouterTest {

    @Test
    fun `verify the Order Details Screen opens when order clicked on tile card`() {
        val navController = mockk<NavController> {
            every { navigate(resId = any(), args = any()) } just Runs
        }
        val appRouting: AppRouting = RetailAppRouter().apply {
            bind(navController)
        }
        val appBottomMenuSelector: AppBottomMenuNavSelection = mockk()

        val expectedNavId = R.id.action_to_digitalInvestingTradingJourney
        val expectedDiJourneyStartDestId =
            com.backbase.android.wealth.journey.digitalinvesting.R.id.wealthManagement_digitalInvesting_instrumentView_screen
        val expectedPortfolioId = UUID.randomUUID().toString()
        val expectedInstrumentInfo = createInstrument(expectedPortfolioId)

        val router = RetailWatchlistTileRouter(
            appRouter = appRouting,
            appBottomMenuSelector = appBottomMenuSelector,
        )

        router.onInstrumentClick(expectedInstrumentInfo)

        verify {
            navController.navigate(
                eq(expectedNavId),
                withArg {
                    val diJourneyArgs = it.getParcelable<Arg>("arg_di_trading_journey")

                    val actualStartDestId = requireNotNull(diJourneyArgs).startDestination
                    assertThat(actualStartDestId).isEqualTo(expectedDiJourneyStartDestId)
                }
            )
        }
        confirmVerified(navController, appBottomMenuSelector)
    }

    @Test
    fun `verify the Investing tab opens when view all clicked`() {
        val navController = mockk<NavController>()
        val testTitle = "Test Title"
        val resIdSlot = CapturingSlot<Int>()
        val titleSlot = CapturingSlot<SelectBottomItem>()
        val context = mockk<Context> {
            every { getString(capture(resIdSlot)) } returns testTitle
        }
        val appRouting: AppRouting = RetailAppRouter().apply {
            bind(navController)
        }
        val appBottomMenuSelector: AppBottomMenuNavSelection = mockk {
            every { select(capture(titleSlot)) } just Runs
        }

        val expectedTitleResId = R.string.usApp_mainMenu_investing

        val router = RetailWatchlistTileRouter(
            appRouter = appRouting,
            appBottomMenuSelector = appBottomMenuSelector,
        )

        router.onButtonClick()

        assertThat(titleSlot.captured.title.resolveToString(context)).isEqualTo(testTitle)
        assertThat(resIdSlot.captured).isEqualTo(expectedTitleResId)
        verify {
            appBottomMenuSelector.select(any())
            context.getString(expectedTitleResId)
        }
        confirmVerified(navController, appBottomMenuSelector, context)
    }
}