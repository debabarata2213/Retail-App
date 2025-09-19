package com.backbase.modelbank.businessbankingapp.tests.accounts_transactions.account_overview_details.navigate_to_transactions_list_for_particular_account

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.backbase.android.uitest.screen.account_and_transactions.AccountsData
import com.backbase.android.uitest.screen.account_and_transactions.AccountsDetailScreen
import com.backbase.android.uitest.screen.account_and_transactions.AccountsScreen
import com.backbase.android.uitest.screen.account_and_transactions.AccountsTransactionsDetailScreen
import com.backbase.android.uitest.screen.account_and_transactions.AccountsTransactionsScreen
import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.tests.common.BottomHub
import com.backbase.modelbank.businessbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.Before
import org.junit.Test

@Tag("Account Transactions")
@TestMapping(
    journey = "Account Transactions",
    feature = "Account Overview Details",
    subfeature = "Navigate To Transactions List For Particular Account"
)
class NavigateToTransactionsListForParticularAccount : BaseTest() {

    @Before
    fun setup() {
        authorize()
        BottomHub {
            openAccountsHub()
        }
    }

    @Test
    fun account_overview_details_navigate_to_transactions_list_for_particular_account() = run {
        step("Tapping on first account to display account detail screen") {
            AccountsScreen {
                tapOnFirstAccount()
            }
            AccountsTransactionsScreen {
                AccountsData.firstTransactionTitle = getFirstTransactionName()
                AccountsData.runningBalance = getFirstTransactionRunningBalance()
                tapFirstTransaction()
            }
            AccountsTransactionsDetailScreen {
                assertIfTransactionDetailElementsAreDisplayed()
                assertTransactionDetailsContainsTitle(AccountsData.firstTransactionTitle)
                assertTransactionDetailsContainsRunningBalance(AccountsData.runningBalance)
            }
        }
    }
}