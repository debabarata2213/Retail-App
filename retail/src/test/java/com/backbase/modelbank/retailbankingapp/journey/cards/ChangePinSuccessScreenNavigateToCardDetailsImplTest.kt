package com.backbase.modelbank.retailbankingapp.journey.cards

import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.cardsmanagement.success.ChangePinSuccessScreenExitParams
import com.backbase.android.retail.journey.cardsmanagement.success.ChangePinSuccessScreenNavigateToCardDetails
import com.backbase.modelbank.retailbankingapp.RetailAppRouter
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.Test

internal class ChangePinSuccessScreenNavigateToCardDetailsImplTest {

    private val navController: NavController = mockk<NavController>().apply {
        every { popBackStack() } returns true
    }
    private val appRouting: AppRouting = RetailAppRouter().apply {
        bind(navController)
    }

    private val action: ChangePinSuccessScreenNavigateToCardDetails =
        ChangePinSuccessScreenNavigateToCardDetailsImpl(appRouting)

    @Test
    fun `verify popBackStack is called when ChangePinSuccessScreenNavigateToCardDetails is called`() {
        action.navigate(null)

        verify { navController.popBackStack() }
    }

    @Test
    fun `verify popBackStack is called when ChangePinSuccessScreenNavigateToCardDetails with exitParams is called`() {
        val exitParams: ChangePinSuccessScreenExitParams = mockk()

        action.navigate(exitParams)

        verify { navController.popBackStack() }
    }
}
