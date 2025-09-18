package com.backbase.modelbank.businessbankingapp.journey.accounts_and_transactions

import androidx.navigation.NavHostController
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.Test

class EditAccountsNavigationUpImplTest {

    private var mockNavController: NavHostController = mockk()

    @Test
    fun testEditAccountsNavigationUp() {
        val navigationAction = EditAccountsNavigationUpImpl(mockNavController)
        every { mockNavController.popBackStack() } returns true
        navigationAction.navigate()
        verify {
            mockNavController.popBackStack()
        }
    }
}