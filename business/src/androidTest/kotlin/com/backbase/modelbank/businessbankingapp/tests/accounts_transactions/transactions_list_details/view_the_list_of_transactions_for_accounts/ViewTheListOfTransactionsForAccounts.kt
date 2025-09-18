package com.backbase.modelbank.businessbankingapp.tests.accounts_transactions.transactions_list_details.view_the_list_of_transactions_for_accounts

import com.backbase.android.uitest.screen.account_and_transactions.AccountsScreen
import com.backbase.android.uitest.screen.account_and_transactions.AccountsTransactionsScreen
import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.tests.common.BottomHub
import com.backbase.modelbank.businessbankingapp.tests.common.scrollToTheEndOfTransactionsList
import com.backbase.modelbank.businessbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.Before
import org.junit.Test

@Tag("Account Transactions")
@TestMapping(
    journey = "Account Transactions",
    feature = "Transaction List Details",
    subfeature = "View The List Of Transactions For Accounts"
)
class ViewTheListOfTransactionsForAccounts : BaseTest() {

    @Before
    fun setup() {
        authorize()
        BottomHub {
            openAccountsHub()
        }
    }

    @Test
    fun transaction_list_details_view_the_list_of_transactions_for_accounts() = run {
        step("Tapping on first account to display account detail screen") {
            AccountsScreen {
                tapOnFirstAccount()
            }
            AccountsTransactionsScreen {
                assertTransactionViewIsDisplayed()
                scrollToTheEndOfTransactionsList(this@run)
            }
        }
    }
}