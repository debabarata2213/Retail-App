package com.backbase.modelbank.businessbankingapp.journey.accounts_and_transactions

import androidx.core.os.bundleOf
import androidx.navigation.NavHostController
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsJourney
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsJourneyArgs
import com.backbase.android.retail.journey.accounts_and_transactions.DestinationScreen
import com.backbase.modelbank.businessbankingapp.R
import io.mockk.Runs
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.verify
import org.junit.Test

class AccountsScreenShowFavoritesNavigationActionImplTest {

    private var mockNavController: NavHostController = mockk()

    @Test
    fun testAccountsScreenShowFavoritesNavigationActionAction() {
        val navigationAction =
            AccountsScreenSearchNavigationActionImpl(mockNavController)

        every { mockNavController.navigate(resId = any(), any()) } just Runs

        navigationAction.navigate()

        val expectedArgs = bundleOf(
            AccountsAndTransactionsJourney.DETAILS_SCREEN_ARGS to AccountsAndTransactionsJourneyArgs {
                destinationScreen = DestinationScreen.ACCOUNT_SEARCH
            },
            AccountsAndTransactionsJourney.INSTANCE_ID to "AccountsScreenToTransactionsNeoDesign"
        )

        verify {
            mockNavController.navigate(
                eq(R.id.action_accountTransactions_to_accountsAndTransactionsJourney),
                match { bundle -> bundle.keySet() == expectedArgs.keySet() }
            )
        }
    }
}
