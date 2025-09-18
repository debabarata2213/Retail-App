package com.backbase.modelbank.retailbankingapp.journey.creditscore

import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.credit_score.creditScreen.CreditScoreScreenNavigateUpAction
import com.backbase.modelbank.retailbankingapp.RetailAppRouter
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.Test

internal class RetailCreditScoreScreenNavigateActionTest {

    @Test
    fun `verify popBackStack is called when on CreditScoreScreenNavigateUpAction is called`() {
        val navController: NavController = mockk<NavController>().apply {
            every { popBackStack() } returns true
        }
        val appRouting: AppRouting = RetailAppRouter().apply {
            bind(navController)
        }

        val action: CreditScoreScreenNavigateUpAction =
            RetailCreditScoreScreenNavigateAction(appRouting)
        action.onNavigateUp()

        verify { navController.popBackStack() }
    }
}
