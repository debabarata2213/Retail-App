package com.backbase.modelbank.retailbankingapp.tests.accounts_transactions.export_transactions.export_transactions_in_pdf

import com.backbase.android.uitest.screen.account_and_transactions.AccountsScreen
import com.backbase.android.uitest.screen.account_and_transactions.AccountsTransactionSearchScreen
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
    subfeature = "Export Search Transactions Result In Pdf"
)
class ExportSearchTransactionsResultInPdf : BaseTest() {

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
        step("Export transactions from the search transactions") {
            AccountsScreen {
                tapOnFirstAccount()
            }

            AccountsTransactionsScreen {
                tapOnSearchIcon()
            }

            AccountsTransactionSearchScreen {
                search(query = "KLM")
                exportTransactions()
            }

            TransactionsExportScreen {
                Screen.idle(duration = 3000L)
                flakySafely(16000) {
                    checkDocumentIsGenerated()
                    checkDocumentIsShareable()
                }
            }
        }
    }
}