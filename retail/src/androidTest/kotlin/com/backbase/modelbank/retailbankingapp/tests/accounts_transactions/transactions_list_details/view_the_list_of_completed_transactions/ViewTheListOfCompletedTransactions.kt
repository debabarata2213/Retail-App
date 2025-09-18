package com.backbase.modelbank.retailbankingapp.tests.accounts_transactions.transactions_list_details.view_the_list_of_completed_transactions

import com.backbase.android.uitest.screen.account_and_transactions.AccountsScreen
import com.backbase.android.uitest.screen.account_and_transactions.AccountsTransactionsScreen
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.tests.common.scrollToTheEndOfTransactionsList
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Before
import org.junit.Test

@Tag("Accounts Transactions")
@TestMapping(
    journey = "Accounts Transactions",
    feature = "Transaction List Details",
    subfeature = "View The List Of Completed Transactions"
)
class ViewTheListOfCompletedTransactions : BaseTest() {

    @Before
    fun setUp() {
        application(appInitializationRule) {
            MainBottomMenuScreen {
                openAccounts(R.id.retailAccountsTab)
            }
        }
    }

    @After
    fun tearDown() {
        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    @Test
    fun transaction_list_details_view_the_list_of_completed_transactions() = run {
        step("Tapping on first account to display the completed transactions") {
            AccountsScreen {
                tapOnFirstAccount()
            }
            AccountsTransactionsScreen {
                checkCompletedTransactionViewDisplayed()
                scrollToTheEndOfTransactionsList(this@run)
            }
        }
    }
}