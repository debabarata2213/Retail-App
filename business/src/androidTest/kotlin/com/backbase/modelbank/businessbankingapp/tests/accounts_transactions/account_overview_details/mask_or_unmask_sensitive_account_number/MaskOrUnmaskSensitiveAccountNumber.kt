package com.backbase.modelbank.businessbankingapp.tests.accounts_transactions.account_overview_details.mask_or_unmask_sensitive_account_number

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.backbase.android.uitest.screen.account_and_transactions.AccountsData
import com.backbase.android.uitest.screen.account_and_transactions.AccountsDetailScreen
import com.backbase.android.uitest.screen.account_and_transactions.AccountsFavoritesScreenRetail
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
    subfeature = "Mask Or Unmask Sensitive Account Number"
)
class MaskOrUnmaskSensitiveAccountNumber : BaseTest() {

    @Before
    fun setup() {
        authorize()
        BottomHub {
            openAccountsHub()
        }
    }

    @Test
    fun account_overview_details_mask_unmask_sensitive_account_details() = run {
        val context = ApplicationProvider.getApplicationContext<Context>()
        step("Copy and Mask/Unmask account number in account details screen") {
            AccountsScreen {
                tapOnFirstCurrentAccount()
            }
            AccountsTransactionsScreen {
                tapDetailsButton()
            }

            AccountsDetailScreen {
                assertIfAccountsDetailScreenIsDisplayed()
                verifyShareIfCopyButtonIsDisplayed(context)
            }
        }
    }
}