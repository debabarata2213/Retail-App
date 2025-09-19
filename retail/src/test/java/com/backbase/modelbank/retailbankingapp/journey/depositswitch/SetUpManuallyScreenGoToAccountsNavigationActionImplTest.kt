package com.backbase.modelbank.retailbankingapp.journey.depositswitch

import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.modelbank.retailbankingapp.RetailAppRouter
import com.backbase.android.retail.journey.directdepositswitch.navigation.SetUpManuallyScreenGoToAccountsNavigationAction
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.Test

internal class SetUpManuallyScreenGoToAccountsNavigationActionImplTest {

    @Test
    fun testNavigate() {
        val navController = mockk<NavController>(relaxed = true) {
            every { popBackStack() } returns true
        }
        val appRouting: AppRouting = RetailAppRouter().apply {
            bind(navController)
        }

        val action: SetUpManuallyScreenGoToAccountsNavigationAction =
            SetUpManuallyScreenGoToAccountsNavigationActionImpl(appRouting)
        action.navigate()

        verify { navController.popBackStack() }
    }
}