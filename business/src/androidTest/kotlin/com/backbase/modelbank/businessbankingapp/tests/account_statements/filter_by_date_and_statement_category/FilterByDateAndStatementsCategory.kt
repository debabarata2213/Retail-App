package com.backbase.modelbank.businessbankingapp.tests.account_statements.filter_by_date_and_statement_category

import com.backbase.android.uitest.screen.account_and_transactions.AccountsData
import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.android.uitest.screen.accounts_statements.AccountsStatementScreen
import com.backbase.android.uitest.screen.accounts_statements.AccountsStatementsFilterScreen
import com.backbase.android.uitest.screen.accounts_statements.AccountsStatementsFilterScreen.checkFilteredStatementIsDisplayed
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.modelbank.businessbankingapp.tests.common.BottomHub
import com.backbase.modelbank.businessbankingapp.tests.common.HeaderTab
import com.backbase.modelbank.businessbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.Before
import org.junit.Test

@Tag("Account Statements")
@TestMapping(
    journey = "Account Statements",
    feature = "Filter Account Statements",
    subfeature = "Filter By Date And Statements Category"
)
class FilterByDateAndStatementsCategory : BaseTest() {

    @Before
    fun setUp() {
        authorize()
        BottomHub {
            openAccountsHub()
        }
    }

    @Test
    fun filter_account_statements_filter_by_date_and_statement_category() =
        run {
            HeaderTab {
                tapOnHeaderTabWithText(R.string.bb_statements_tab)
            }
            AccountsStatementScreen {
                assertAccountsStatementsIsDisplayed()
                tapFilterButtonOnRefreshLayout()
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