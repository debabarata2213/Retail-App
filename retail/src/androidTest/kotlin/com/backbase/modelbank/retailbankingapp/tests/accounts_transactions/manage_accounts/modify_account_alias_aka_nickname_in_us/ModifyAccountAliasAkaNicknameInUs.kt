package com.backbase.modelbank.retailbankingapp.tests.accounts_transactions.manage_accounts.modify_account_alias_aka_nickname_in_us

import com.backbase.android.uitest.screen.account_and_transactions.AccountsDetailScreen
import com.backbase.android.uitest.screen.account_and_transactions.AccountsScreen
import com.backbase.android.uitest.screen.account_and_transactions.AccountsTransactionsScreen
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
    feature = "Manage Accounts",
    subfeature = "Modify Account Alias Aka Nickname In Us"
)
class ModifyAccountAliasAkaNicknameInUs : BaseTest() {

    private lateinit var initialAccountName: String

    @Before
    fun setUp() {
        application(appInitializationRule) {
            MainBottomMenuScreen {
                openAccounts(R.id.retailAccountsTab)
            }
            initialAccountName = AccountsScreen.getFirstAccountName()
        }

        initialAccountName = AccountsScreen.getFirstAccountName()
    }

    @After
    fun tearDown() = run {
        step("revert account name to original state") {
            AccountsDetailScreen {
                editTheAccountName(initialAccountName)
            }
        }

        application(appInitializationRule) {
            AccountsDetailScreen {
                editTheAccountName(initialAccountName)
            }
            resetAuthenticate()
        }
    }

    @Test
    fun manage_accounts_modify_account_alias_aka_nickname_in_us() = run {
        step("open first account from account list") {
            AccountsScreen {
                tapOnFirstAccount()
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