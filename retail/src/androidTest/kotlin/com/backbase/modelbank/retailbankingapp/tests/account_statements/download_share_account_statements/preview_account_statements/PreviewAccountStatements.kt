package com.backbase.modelbank.retailbankingapp.tests.account_statements.download_share_account_statements.preview_account_statements

import com.backbase.android.uitest.screen.account_and_transactions.AccountsScreen
import com.backbase.android.uitest.screen.account_and_transactions.AccountsTransactionsScreen
import com.backbase.android.uitest.screen.accounts_statements.AccountsStatementScreen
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
    feature = "Download And Share Account Statements",
    subfeature = "Preview Account Statements"
)
class PreviewAccountStatements : BaseTest() {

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
    fun download_and_share_account_statements_preview_account_statements() =
        run {
            AccountsScreen {
                tapOnFirstAccount()
            }
            AccountsTransactionsScreen {
                tapStatementsButton()
            }
            AccountsStatementScreen {
                assertAccountsStatementsIsDisplayed()
            }
        }
}