package com.backbase.modelbank.businessbankingapp.journey.account_statements

import androidx.navigation.NavHostController
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.Test

class BusinessAccountStatementsRouterTest {

    private var mockNavController: NavHostController = mockk()

    @Test
    fun testPopAccountStatementsJourneyImpl() {
        val navigationAction = BusinessAccountStatementsRouter(mockNavController)
        every { mockNavController.popBackStack() } returns true
        navigationAction.popAccountStatementsJourney()
        verify {
            mockNavController.popBackStack()
        }
    }
}