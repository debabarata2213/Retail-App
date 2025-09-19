package com.backbase.modelbank.retailbankingapp.journey.digitalinvestingtrading

import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.android.wealth.journey.digitalinvesting.DigitalInvestingJourney.Arg
import com.backbase.android.wealth.journey.digitalinvesting.routing.DefaultDigitalInvestingOrderListRouter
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
internal class RetailOrderListScreenRouterTest {

    @Test
    fun `verify the Order List Screen opens when order clicked with new DI Journey instance`() {
        val navController = mockk<NavController>().apply {
            every { navigate(resId = any(), args = any()) } just Runs
        }
        val appRouting: AppRouting = RetailAppRouter().apply {
            bind(navController)
        }

        val expectedNavId = R.id.action_to_digitalInvestingTradingJourney
        val expectedDiJourneyStartDestId = com.backbase.android.wealth.journey.digitalinvesting.R.id.wealthManagement_digitalInvesting_orderDetails_screen
        val expectedOrderId = UUID.randomUUID()
        val expectedInstrumentInfo = createWealthOrderInfo(expectedOrderId)

        val router = RetailOrderListScreenRouter(
            appRouter = appRouting,
            delegate = DefaultDigitalInvestingOrderListRouter(navController)
        )

        router.onOrderClick(expectedInstrumentInfo)

        verify {
            navController.navigate(
                eq(expectedNavId),
                withArg {
                    val diJouneyArgs = it.getParcelable<Arg>("arg_di_trading_journey")

                    val actualStartDestId = requireNotNull(diJouneyArgs).startDestination
                    assertThat(expectedDiJourneyStartDestId).isEqualTo(actualStartDestId)
                }
            )
        }
    }
}