package com.backbase.modelbank.businessbankingapp.journey.accounts_and_transactions

import androidx.navigation.NavHostController
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.Test

class TransactionsScreenNavigateUpActionImplTest {

    private var mockNavController: NavHostController = mockk()

    @Test
    fun testTransactionsScreenNavigateUpActionImpl() {
        val navigationAction = FavoriteNavigationUpImpl(mockNavController)
        every { mockNavController.popBackStack() } returns true
        navigationAction.navigate()
        verify {
            mockNavController.popBackStack()
        }
    }

}