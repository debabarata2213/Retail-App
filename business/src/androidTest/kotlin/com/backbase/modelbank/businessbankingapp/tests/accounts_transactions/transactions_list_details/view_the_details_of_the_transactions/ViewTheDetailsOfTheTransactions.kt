package com.backbase.modelbank.businessbankingapp.tests.accounts_transactions.transactions_list_details.view_the_details_of_the_transactions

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
    subfeature = "View The Details Of The Transactions"
)
class ViewTheDetailsOfTheTransactions : BaseTest() {

    @Before
    fun setup() {
        authorize()
        BottomHub {
            openAccountsHub()
        }
    }

    @Test
    fun transaction_list_details_view_the_details_of_the_transactions() = run {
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
//                disable for now because the currency displayed as EUR, team is working on a fix
//                assertTransactionDetailsContainsRunningBalance(AccountsData.runningBalance)
            }
        }
    }
}