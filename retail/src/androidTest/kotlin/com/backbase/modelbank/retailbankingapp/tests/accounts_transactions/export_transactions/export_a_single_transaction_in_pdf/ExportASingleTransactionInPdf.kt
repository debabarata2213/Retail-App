package com.backbase.modelbank.retailbankingapp.tests.accounts_transactions.export_transactions.export_a_single_transaction_in_pdf

import com.backbase.android.uitest.screen.account_and_transactions.AccountsScreen
import com.backbase.android.uitest.screen.account_and_transactions.AccountsTransactionsDetailScreen
import com.backbase.android.uitest.screen.account_and_transactions.AccountsTransactionsScreen
import com.backbase.android.uitest.screen.account_and_transactions.TransactionsExportScreen
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import io.github.kakaocup.kakao.screen.Screen
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Before
import org.junit.Test

@Tag("Accounts Transactions")
@TestMapping(
    journey = "Accounts Transactions",
    feature = "Export Transactions",
    subfeature = "Export A Single Transaction In Pdf"
)
class ExportASingleTransactionInPdf : BaseTest() {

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
    fun account_overview_details_export_a_single_transaction_in_pdf() = run {
        step("Export a single transaction from the transaction details screen") {
            AccountsScreen {
                tapOnFirstAccount()
            }

            AccountsTransactionsScreen {
                tapFirstTransaction()
            }

            AccountsTransactionsDetailScreen {
                exportTransaction()
            }

            TransactionsExportScreen {
                Screen.idle(duration = 3000L)
                checkDocumentIsGenerated()
                checkDocumentIsShareable()
            }
        }
    }
}