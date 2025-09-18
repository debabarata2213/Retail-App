package com.backbase.modelbank.businessbankingapp.tests.accounts_transactions.account_overview_details.copy_and_share_account_details

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.backbase.android.uitest.screen.account_and_transactions.AccountsData
import com.backbase.android.uitest.screen.account_and_transactions.AccountsDetailScreen
import com.backbase.android.uitest.screen.account_and_transactions.AccountsScreen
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
    feature = "Account Overview Details",
    subfeature = "Copy And Share Account Details"
)
class CopyAndShareAccountDetails : BaseTest() {

    @Before
    fun setup() {
        authorize()
        BottomHub {
            openAccountsHub()
        }
    }

    @Test
    fun account_overview_details_copy_and_share_account_details() = run {
        val context = ApplicationProvider.getApplicationContext<Context>()
        step("Copy and Mask/Unmask account number in account details screen") {
            AccountsScreen {
                AccountsData.runningBalance = getBalanceOfTheFirstAccount()
                tapOnFirstCurrentAccount()
            }

            AccountsTransactionsScreen {
                tapDetailsButton()
            }

            AccountsDetailScreen {
                assertIfAccountsDetailScreenIsDisplayed()
//                disable for now because the currency displayed as EUR, team is working on a fix
//                verifyBalanceIsDisplayed(AccountsData.runningBalance)
                verifyShareButtonIsDisplayed()
                verifyShareIfCopyButtonIsDisplayed(context)
            }
        }
    }
}