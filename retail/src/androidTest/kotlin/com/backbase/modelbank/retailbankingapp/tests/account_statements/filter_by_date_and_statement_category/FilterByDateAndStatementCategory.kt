package com.backbase.modelbank.retailbankingapp.tests.account_statements.filter_by_date_and_statement_category

import com.backbase.android.uitest.screen.account_and_transactions.AccountsData
import com.backbase.android.uitest.screen.account_and_transactions.AccountsScreen
import com.backbase.android.uitest.screen.account_and_transactions.AccountsTransactionsScreen
import com.backbase.android.uitest.screen.accounts_statements.AccountsStatementScreen
import com.backbase.android.uitest.screen.accounts_statements.AccountsStatementsFilterScreen
import com.backbase.android.uitest.screen.accounts_statements.AccountsStatementsFilterScreen.checkFilteredStatementIsDisplayed
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Before
import org.junit.Test

@Tag("Account Statements")
@TestMapping(
    journey = "Account Statements",
    feature = "Filter Account Statements",
    subfeature = "Filter By Date And Statement Category"
)
class FilterByDateAndStatementCategory : BaseTest() {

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
    fun filter_account_statements_filter_by_date_and_statement_category() =
        run {
            AccountsScreen {
                tapOnFirstAccount()
            }
            AccountsTransactionsScreen {
                tapStatementsButton()
            }
            AccountsStatementScreen {
                tapFilterButton()
            }
            AccountsStatementsFilterScreen {
                flakySafely(timeoutMs = 16000) {
                    filterByStatementType(statementType = AccountsData.testFilteredStatementType)
                }
            }
            AccountsStatementScreen {
                checkFilteredStatementIsDisplayed(statementType = AccountsData.testFilteredStatementType)
            }
        }

}