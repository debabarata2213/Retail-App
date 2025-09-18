package com.backbase.modelbank.businessbankingapp.journey.account_statements

import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.Test

class BusinessAccountsStatementsMoreMenuRouterTest {

    private val appRouting: AppRouting = mockk()
    private val mockNavController: NavController = mockk()

    @Test
    fun testPopAccountStatementsJourneyFromMoreMenuImpl() {
        val navigationAction = BusinessAccountsStatementsMoreMenuRouter(appRouting)
        every { appRouting.getNavController() } returns mockNavController
        every { mockNavController.popBackStack() } returns true
        navigationAction.popAccountStatementsJourney()
        verify {
            mockNavController.popBackStack()
        }
    }

}