package com.backbase.modelbank.businessbankingapp.tests.accounts_transactions.search_filter_transactions.transaction_search

import com.backbase.android.uitest.screen.account_and_transactions.AccountsData
import com.backbase.android.uitest.screen.account_and_transactions.AccountsScreen
import com.backbase.android.uitest.screen.account_and_transactions.AccountsTransactionSearchScreen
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
    feature = "Search Filter Transactions",
    subfeature = "Transaction Search"
)
class TransactionSearch : BaseTest() {

    @Before
    fun setup() {
        authorize()
        BottomHub {
            openAccountsHub()
        }
    }

    @Test
    fun search_filter_transactions_search() = run {
        step("Search transactions") {
            AccountsScreen {
                tapOnFirstAccount()
            }

            AccountsTransactionsScreen {
                AccountsData.firstTransactionTitle = getFirstTransactionName()
                AccountsData.firstTransactionAmount = getFirstTransactionAmount()
                tapOnSearchIcon()
                assertPartitioningDaysRangeIsShown()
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