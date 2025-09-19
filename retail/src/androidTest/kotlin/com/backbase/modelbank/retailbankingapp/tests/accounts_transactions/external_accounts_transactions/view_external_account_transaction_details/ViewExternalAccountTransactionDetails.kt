package com.backbase.modelbank.retailbankingapp.tests.accounts_transactions.external_accounts_transactions.view_external_account_transaction_details

import com.backbase.android.uitest.screen.account_and_transactions.AccountsData
import com.backbase.android.uitest.screen.account_and_transactions.AccountsScreen
import com.backbase.android.uitest.screen.account_and_transactions.AccountsTransactionsDetailScreen
import com.backbase.android.uitest.screen.account_and_transactions.AccountsTransactionsScreen
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.tests.accounts_transactions.ExternalAccountManager
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Before
import org.junit.Ignore
import org.junit.Test

@Tag("Accounts Transactions")
@TestMapping(
    journey = "Accounts Transactions",
    feature = "External Account Transactions",
    subfeature = "View External Account Transaction Details"
)
class ViewExternalAccountTransactionDetails : BaseTest() {

    @Before
    fun setUp() {
        application(appInitializationRule) {
            MainBottomMenuScreen {
                openAccounts(R.id.retailAccountsTab)
            }

            ExternalAccountManager.linkExternalAccountIfNeeded()
        }
    }

    @After
    fun tearDown() {
        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    @Test
    @Ignore("Skipped because of the rate limitation from Yodlee, there is a Maint already created for this")
    fun external_account_transactions_view_external_account_transactions_details() = run {
        step("Tapping on first account to display account detail screen") {
            AccountsScreen {
                tapOnFirstExternalAccount()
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