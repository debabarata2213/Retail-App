package com.backbase.modelbank.businessbankingapp.tests.accounts_transactions.transactions_list_details.view_the_paid_and_credit_check_images

import com.backbase.android.uitest.screen.account_and_transactions.AccountsScreen
import com.backbase.android.uitest.screen.account_and_transactions.AccountsTransactionsDetailScreen
import com.backbase.android.uitest.screen.account_and_transactions.AccountsTransactionsScreen
import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.tests.common.BottomHub
import com.backbase.modelbank.businessbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.Before
import org.junit.Test

@Tag("Account Transactions")
@TestMapping(
    journey = "Account Transactions",
    feature = "Transaction List Details",
    subfeature = "View The Paid And Credit Check Images"
)
class ViewThePaidAndCreditCheckImages : BaseTest() {

    @Before
    fun setup() {
        authorize()
        BottomHub {
            openAccountsHub()
        }
    }

    @Test
    fun transaction_list_details_view_the_paid_and_credit_check_images() = run {
        step("Tapping on first transaction from first account") {
            AccountsScreen {
                tapOnFirstAccount()
            }
            AccountsTransactionsScreen {
                tapFirstTransaction()
            }
        }
        step("assert whether transactions details with check images are displayed") {
            AccountsTransactionsDetailScreen {
                assertIfTransactionDetailElementsAreDisplayed()
                checkIfCheckImagesDisplayed()
            }
        }
    }
}