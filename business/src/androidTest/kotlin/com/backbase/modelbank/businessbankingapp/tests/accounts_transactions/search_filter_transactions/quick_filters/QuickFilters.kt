package com.backbase.modelbank.businessbankingapp.tests.accounts_transactions.search_filter_transactions.quick_filters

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
    subfeature = "Quick Filters"
)
class QuickFilters : BaseTest() {

    @Before
    fun setup() {
        authorize()
        BottomHub {
            openAccountsHub()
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