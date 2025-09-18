package com.backbase.modelbank.businessbankingapp.tests.account_statements.list_account_statements_and_display_the_statement_generated_date_category_and_description

import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.android.uitest.screen.accounts_statements.AccountsStatementScreen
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
    feature = "List Account Statements",
    subfeature = "List Account Statements And Display The Statement Generated Date Category And Description"
)
class ListAccountStatementsAndDisplayTheStatementGeneratedDateCategoryAndDescription : BaseTest() {

    @Before
    fun setUp() {
        authorize()
        BottomHub {
            openAccountsHub()
        }
    }

    @Test
    fun list_account_statements_list_account_statements_and_display_the_statement_generated_date_category_and_description() =
        run {
            HeaderTab {
                tapOnHeaderTabWithText(R.string.bb_statements_tab)
            }
            AccountsStatementScreen {
                assertAccountsStatementsIsDisplayed()
            }
        }
}