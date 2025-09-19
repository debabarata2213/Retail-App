package com.backbase.modelbank.businessbankingapp.tests.accounts_transactions.export_transactions_in_pdf

import com.backbase.android.uitest.screen.account_and_transactions.AccountsScreen
import com.backbase.android.uitest.screen.account_and_transactions.AccountsTransactionSearchScreen
import com.backbase.android.uitest.screen.account_and_transactions.AccountsTransactionsScreen
import com.backbase.android.uitest.screen.account_and_transactions.TransactionsExportScreen
import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.tests.common.BottomHub
import com.backbase.modelbank.businessbankingapp.utils.TestMapping
import io.github.kakaocup.kakao.screen.Screen
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.Before
import org.junit.Test

@Tag("Account Transactions")
@TestMapping(
    journey = "Account Transactions",
    feature = "Export Transactions",
    subfeature = "Export Transactions In Pdf"
)
class ExportTransactionsInPdf : BaseTest() {

    @Before
    fun setup() {
        authorize()
        BottomHub {
            openAccountsHub()
        }
    }

    @Test
    fun export_transactions_export_transactions_in_pdf() = run {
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