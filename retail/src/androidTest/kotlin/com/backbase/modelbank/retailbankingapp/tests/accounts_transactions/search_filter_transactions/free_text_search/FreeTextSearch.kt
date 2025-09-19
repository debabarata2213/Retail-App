package com.backbase.modelbank.retailbankingapp.tests.accounts_transactions.search_filter_transactions.free_text_search

import com.backbase.android.uitest.screen.account_and_transactions.AccountsData
import com.backbase.android.uitest.screen.account_and_transactions.AccountsScreen
import com.backbase.android.uitest.screen.account_and_transactions.AccountsTransactionSearchScreen
import com.backbase.android.uitest.screen.account_and_transactions.AccountsTransactionsScreen
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Before
import org.junit.Test

@Tag("Accounts Transactions")
@TestMapping(
    journey = "Accounts Transactions",
    feature = "Manage Accounts",
    subfeature = "Free Text Search"
)
class FreeTextSearch : BaseTest() {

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
    fun manage_accounts_free_text_search() = run {
        step("Search transactions") {
            AccountsScreen {
                tapOnFirstAccount()
            }

            AccountsTransactionsScreen {
                AccountsData.firstTransactionTitle = getFirstTransactionName()
                AccountsData.firstTransactionAmount = getFirstTransactionAmount()
                tapOnSearchIcon()
            }

            AccountsTransactionSearchScreen {
                search(query = AccountsData.firstTransactionTitle)
                searchResultVisible()
            }

            AccountsTransactionsScreen {
                checkTransactionByNameDisplayed(AccountsData.firstTransactionTitle)
                checkTransactionByAmountDisplayed(AccountsData.firstTransactionAmount)
            }
        }
    }
}