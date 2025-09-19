package com.backbase.modelbank.retailbankingapp.tests.accounts_transactions.export_transactions.export_search_transactions_result_in_pdf

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.backbase.android.uitest.screen.account_and_transactions.AccountsScreen
import com.backbase.android.uitest.screen.account_and_transactions.AccountsTransactionsScreen
import com.backbase.android.uitest.screen.account_and_transactions.TransactionsExportScreen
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
    feature = "Export Transactions",
    subfeature = "Export Transactions In Pdf"
)
class ExportTransactionsInPdf : BaseTest() {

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
    fun account_overview_details_export_transactions_in_pdf() = run {
        val context = ApplicationProvider.getApplicationContext<Context>()
        step("Export all the transactions from selected account") {
            AccountsScreen {
                tapOnFirstAccount()
            }

            AccountsTransactionsScreen {
                tapExportButton()
            }

            TransactionsExportScreen {
                flakySafely(16000) {
                    checkDocumentIsGenerated()
                    checkDocumentIsShareable()
                }
            }
        }
    }
}