package com.backbase.modelbank.businessbankingapp.tests.accounts_transactions.transactions_list_details.export_details_of_a_single_transaction_in_pdf

import com.backbase.android.uitest.screen.account_and_transactions.AccountsScreen
import com.backbase.android.uitest.screen.account_and_transactions.AccountsTransactionsDetailScreen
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
    feature = "Transaction List Details",
    subfeature = "Export Details Of A Single Transaction In Pdf"
)
class ExportDetailsOfASingleTransactionInPdf : BaseTest() {

    @Before
    fun setup() {
        authorize()
        BottomHub {
            openAccountsHub()
        }
    }

    @Test
    fun search_filter_transactions_search() = run {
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
                flakySafely(16000) {
                    checkDocumentIsGenerated()
                    checkDocumentIsShareable()
                }
            }
        }
    }
}