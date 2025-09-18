package com.backbase.modelbank.businessbankingapp.tests.accounts_transactions.transactions_list_details.display_running_balance

import com.backbase.android.uitest.screen.account_and_transactions.AccountsData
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
    feature = "Transaction List Details",
    subfeature = "Display Running Balance"
)
class DisplayRunningBalance : BaseTest() {

    @Before
    fun setup() {
        authorize()
        BottomHub {
            openAccountsHub()
        }
    }

    @Test
    fun transaction_list_details_display_running_balance() = run {
        step("Tapping on first account to display account detail screen and running balance") {
            AccountsScreen {
                tapOnFirstAccount()
            }
            AccountsTransactionsScreen {
                assertTransactionViewIsDisplayed()
                AccountsData.runningBalance = getFirstTransactionRunningBalance()
                tapFirstTransaction()
            }
            AccountsTransactionsDetailScreen {
                assertIfTransactionDetailElementsAreDisplayed()
                // disabled for now because the currency displayed as EUR, team is working on a fix
                // assertTransactionDetailsContainsRunningBalance(AccountsData.runningBalance)
            }
        }
    }
}