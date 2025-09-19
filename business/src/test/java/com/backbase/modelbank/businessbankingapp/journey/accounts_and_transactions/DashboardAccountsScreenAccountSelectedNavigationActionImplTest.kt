package com.backbase.modelbank.businessbankingapp.journey.accounts_and_transactions

import androidx.core.os.bundleOf
import androidx.navigation.NavHostController
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsInstanceId
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsJourney
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsJourneyArgs
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.AccountType
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.AccountsScreenAccountSelectedExitNavigationParams
import com.backbase.modelbank.businessbankingapp.R
import io.mockk.Runs
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.verify
import org.junit.Test

internal class DashboardAccountsScreenAccountSelectedNavigationActionImplTest {

    private var mockNavController: NavHostController = mockk()

    @Test
    fun testAccountsScreenAccountSelectedNavigationAction() {
        val navigationAction =
            AccountsScreenAccountSelectedNavigationActionImpl(mockNavController)


        val mockExitParams: AccountsScreenAccountSelectedExitNavigationParams = mockk()
        every { mockExitParams.account } returns mockk()
        every { mockExitParams.account.accountId } returns "mockk()"
        every { mockExitParams.account.accountType } returns AccountType.CurrentAccount
        every { mockNavController.navigate(resId = any(), any()) } just Runs

        navigationAction.navigate(mockExitParams)

        val expectedArgs = bundleOf(
            AccountsAndTransactionsJourney.DETAILS_SCREEN_ARGS to AccountsAndTransactionsJourneyArgs {
                id = mockExitParams.account.accountId
                destination = "transaction-list-view"
                accountType = mockExitParams.account.accountType
            },
            AccountsAndTransactionsJourney.INSTANCE_ID to AccountsAndTransactionsInstanceId.Custom("AccountsScreenToTransactionsNeoDesign")
        )

        verify {
            mockNavController.navigate(
                eq(R.id.action_accountTransactions_to_accountsAndTransactionsJourney),
                match { bundle -> bundle.keySet() == expectedArgs.keySet() }
            )
        }

    }
}