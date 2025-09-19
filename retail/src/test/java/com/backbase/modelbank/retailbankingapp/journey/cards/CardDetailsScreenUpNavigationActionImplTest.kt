package com.backbase.modelbank.retailbankingapp.journey.cards

import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreenNavigateUpAction
import com.backbase.modelbank.retailbankingapp.RetailAppRouter
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.Test

internal class CardDetailsScreenUpNavigationActionImplTest {

    @Test
    fun `verify popBackStack is called when CardDetailsScreenNavigateUpAction is called`() {
        val navController: NavController = mockk<NavController>().apply {
            every { popBackStack() } returns true
        }
        val appRouting: AppRouting = RetailAppRouter().apply {
            bind(navController)
        }

        val action: CardDetailsScreenNavigateUpAction =
            CardDetailsScreenUpNavigationActionImpl(appRouting)
        action.navigate()

        verify { navController.popBackStack() }
    }
}
