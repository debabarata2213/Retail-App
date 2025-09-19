package com.backbase.modelbank.businessbankingapp.tests.account_statements.download_share_account_statements.preview_account_statements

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
    feature = "Download And Share Account Statements",
    subfeature = "Preview Account Statements"
)
class PreviewAccountStatements : BaseTest() {

    @Before
    fun setUp() {
        authorize()
        BottomHub {
            openAccountsHub()
        }
    }

    @Test
    fun download_and_share_account_statements_preview_account_statements() =
        run {
            HeaderTab {
                tapOnHeaderTabWithText(R.string.bb_statements_tab)
            }
            AccountsStatementScreen {
                assertAccountsStatementsIsDisplayed()
            }
        }
}