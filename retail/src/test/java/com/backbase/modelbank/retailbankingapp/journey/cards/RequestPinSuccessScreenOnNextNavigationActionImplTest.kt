package com.backbase.modelbank.retailbankingapp.journey.cards

import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.cardsmanagement.success.RequestPinSuccessScreenExitParams
import com.backbase.android.retail.journey.cardsmanagement.success.RequestPinSuccessScreenOnNextNavigationAction
import com.backbase.modelbank.retailbankingapp.RetailAppRouter
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.Test

internal class RequestPinSuccessScreenOnNextNavigationActionImplTest {

    @Test
    fun `verify popBackStack is called when on RequestPinSuccessScreenOnNextNavigationAction is called`() {
        val navController: NavController = mockk<NavController>().apply {
            every { popBackStack() } returns true
        }
        val appRouting: AppRouting = RetailAppRouter().apply {
            bind(navController)
        }
        val exitParams: RequestPinSuccessScreenExitParams = mockk()

        val action: RequestPinSuccessScreenOnNextNavigationAction =
            RequestPinSuccessScreenOnNextNavigationActionImpl(appRouting)
        action.navigate(exitParams)

        verify { navController.popBackStack() }
    }
}
