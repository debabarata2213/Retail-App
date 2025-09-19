package com.backbase.modelbank.retailbankingapp.tests.accounts_transactions.search_filter_transactions.quick_filters_based_on_debit_credit_amount_range_date_range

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
    feature = "Search Filter Transactions",
    subfeature = "Quick Filters Based On Debit Credit Amount Range Date Range"
)
class QuickFiltersBasedOnDebitCreditAmountRangeDateRange : BaseTest() {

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
    fun search_filter_transactions_quick_filters_based_on_debit_credit_amount_range_date_range() =
        run {

            step("select first account on open transaction search screen") {
                AccountsScreen {
                    tapOnFirstAccount()
                }
                AccountsTransactionsScreen {
                    AccountsData.firstTransactionTitle = getFirstTransactionName()
                    AccountsData.firstTransactionAmount = getFirstTransactionAmount()
                    tapOnSearchIcon()
                }
            }

            step("search by transaction title and assert the result") {
                AccountsTransactionSearchScreen {
                    search(query = AccountsData.firstTransactionTitle)
                    searchResultVisible()
                }
            }

            step("filter transaction by amount and assert the result") {
                AccountsTransactionSearchScreen {
                    tapFilterAmount()
                    fillMaxAmountField(AccountsData.firstTransactionAmount)
                    tapOnFilterAmountApplyButton()
                    searchResultVisible()
                }
            }

            step("filter transaction by booking date and assert the result") {
                AccountsTransactionSearchScreen {
                    tapFilterBookingDate()
                    assertBookingDates()
                    tapOnFilterBookingDateApplyButton()
                    searchResultVisible()
                }
            }

            step("assert if selected transaction is displayed in search result") {
                AccountsTransactionsScreen {
                    checkTransactionByNameDisplayed(AccountsData.firstTransactionTitle)
                    checkTransactionByAmountDisplayed(AccountsData.firstTransactionAmount)
                }
            }
        }
}