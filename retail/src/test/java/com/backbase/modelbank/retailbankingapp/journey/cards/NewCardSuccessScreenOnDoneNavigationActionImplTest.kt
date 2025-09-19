package com.backbase.modelbank.retailbankingapp.journey.cards

import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.cardsmanagement.newcard.success.NewCardSuccessScreenExitParams
import com.backbase.android.retail.journey.cardsmanagement.newcard.success.NewCardSuccessScreenOnDoneNavigationAction
import com.backbase.modelbank.retailbankingapp.RetailAppRouter
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.Test

internal class NewCardSuccessScreenOnDoneNavigationActionImplTest {

    @Test
    fun `verify popBackStack is called when on NewCardSuccessScreenOnDoneNavigationAction is called`() {
        val navController: NavController = mockk<NavController>().apply {
            every { popBackStack() } returns true
        }
        val appRouting: AppRouting = RetailAppRouter().apply {
            bind(navController)
        }
        val exitParams: NewCardSuccessScreenExitParams = mockk()

        val action: NewCardSuccessScreenOnDoneNavigationAction =
            NewCardSuccessScreenOnDoneNavigationActionImpl(appRouting)
        action.navigate(exitParams)

        verify { navController.popBackStack() }
    }
}
