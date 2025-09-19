package com.backbase.modelbank.businessbankingapp.journey.accounts_and_transactions

import androidx.navigation.NavController
import io.mockk.confirmVerified
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.Test

/**
 * Created by Backbase RnD BV on 31/10/2024.
 */
class BusinessAccountsSearchNavigationUpTest {

    @Test
    fun `navigate given navController calls navigateUp`() {
        val navController: NavController = mockk {
            every { navigateUp() } returns true
        }
        val businessAccountsSearchNavigationUp = BusinessAccountsSearchNavigationUp(navController)
        businessAccountsSearchNavigationUp.navigate()
        verify { navController.navigateUp() }
        confirmVerified(navController) // no other interactions but navigateUp
    }
}