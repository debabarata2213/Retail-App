package com.backbase.modelbank.retailbankingapp.journey.cards

import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.cardsmanagement.activatecard.success.ActivateCardSuccessScreenExitParams
import com.backbase.android.retail.journey.cardsmanagement.activatecard.success.ActivateCardSuccessScreenOnDoneNavigationAction
import com.backbase.modelbank.retailbankingapp.RetailAppRouter
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.Test

internal class ActivateCardSuccessScreenOnDoneNavigationActionImplTest {

    @Test
    fun `verify popBackStack is called when on ActivateCardSuccessScreenOnDoneNavigationAction`() {
        val navController: NavController = mockk<NavController>().apply {
            every { popBackStack() } returns true
        }
        val appRouting: AppRouting = RetailAppRouter().apply {
            bind(navController)
        }
        val exitParams: ActivateCardSuccessScreenExitParams = mockk()

        val action: ActivateCardSuccessScreenOnDoneNavigationAction =
            ActivateCardSuccessScreenOnDoneNavigationActionImpl(appRouting)
        action.navigate(exitParams)

        verify { navController.popBackStack() }
    }
}
