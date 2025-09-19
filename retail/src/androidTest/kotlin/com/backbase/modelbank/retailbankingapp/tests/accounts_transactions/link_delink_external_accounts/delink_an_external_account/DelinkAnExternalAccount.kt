package com.backbase.modelbank.retailbankingapp.tests.accounts_transactions.link_delink_external_accounts.delink_an_external_account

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
    feature = "Link Delink External Accounts",
    subfeature = "Delink An External Account"
)
class DelinkAnExternalAccount : BaseTest() {

    @Before
    fun setUp() {
        application(appInitializationRule) {
            MainBottomMenuScreen {
                openAccounts(R.id.retailAccountsTab)
            }

            ExternalAccountManager.linkExternalAccountIfNeeded()
        }
    }

    @After
    fun tearDown() {
        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    @Test
    @Ignore("Skipped because of the rate limitation from Yodlee, there is a Maint already created for this")
    fun link_delink_external_accounts_delink_an_external_account() = run {
        val accountName = AccountsScreen.getFirstExternalAccountName()

        step("select external account from the list") {
            AccountsScreen {
                tapAccountWithName(accountName)
            }
        }

        step("unlink external account") {
            AccountsTransactionsScreen {
                tapOnUnlinkButton()
                tapOnUnlinkButtonFromAlert()
            }
        }

        step("assert if unlinked account not in the accounts list anymore") {
            AccountsScreen {
                assertIfAccountsScreenIsDisplayed()
                assertIfAccountByNameIsNotVisible(accountName)
            }
        }
    }
}