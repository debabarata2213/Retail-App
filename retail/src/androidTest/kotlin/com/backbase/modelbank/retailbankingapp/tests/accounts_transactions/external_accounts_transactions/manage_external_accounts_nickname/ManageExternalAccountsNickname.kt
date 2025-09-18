package com.backbase.modelbank.retailbankingapp.tests.accounts_transactions.external_accounts_transactions.manage_external_accounts_nickname

import com.backbase.android.uitest.screen.account_and_transactions.AccountsDetailScreen
import com.backbase.android.uitest.screen.account_and_transactions.AccountsScreen
import com.backbase.android.uitest.screen.account_and_transactions.AccountsTransactionsScreen
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.tests.accounts_transactions.ExternalAccountManager
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Before
import org.junit.Ignore
import org.junit.Test

@Tag("Accounts Transactions")
@TestMapping(
    journey = "Accounts Transactions",
    feature = "External Accounts Transactions",
    subfeature = "Manage External Accounts Nickname"
)
class ManageExternalAccountsNickname : BaseTest() {

    private lateinit var initialAccountName: String

    @Before
    fun setUp() {
        application(appInitializationRule) {
            MainBottomMenuScreen {
                openAccounts(R.id.retailAccountsTab)
            }

            ExternalAccountManager.linkExternalAccountIfNeeded()
            initialAccountName = AccountsScreen.getFirstExternalAccountName()
        }
    }

    @After
    fun tearDown() = run {
        step("revert account name to original state") {
            AccountsDetailScreen {
                editTheAccountName(initialAccountName)
            }
        }

        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    @Test
    @Ignore("Skipped because of the rate limitation from Yodlee, there is a Maint already created for this")
    fun external_accounts_transactions_manage_external_accounts_nickname() = run {
        step("open first external account details from account list") {
            AccountsScreen {
                assertIfAccountsScreenIsDisplayed()
            }

            AccountsScreen {
                tapOnFirstExternalAccount()
            }

            AccountsTransactionsScreen {
                tapDetailsButton()
            }
        }

        step("edit account name assert if New Account Name exist") {
            val newAccountName = "New account name"

            AccountsDetailScreen {
                assertIfAccountsDetailScreenIsDisplayed()
                editTheAccountName(newAccountName)
                assertAccountNameIsDisplayed(newAccountName)
            }
        }
    }
}