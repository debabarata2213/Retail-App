package com.backbase.modelbank.retailbankingapp.tests.accounts_transactions.manage_accounts.show_hide_accounts

import androidx.test.espresso.matcher.ViewMatchers.assertThat
import com.backbase.android.uitest.screen.account_and_transactions.AccountsData
import com.backbase.android.uitest.screen.account_and_transactions.AccountsScreen
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.hamcrest.CoreMatchers.equalTo
import org.hamcrest.CoreMatchers.`is`
import org.hamcrest.CoreMatchers.not
import org.junit.After
import org.junit.Before
import org.junit.Test

@Tag("Accounts Transactions")
@TestMapping(
    journey = "Accounts Transactions",
    feature = "Manage Accounts",
    subfeature = "Show Hide Accounts"
)
class ShowHideAccounts : BaseTest() {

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
    fun manage_accounts_show_hide_accounts() = run {
        step("Toggle account to display/not-display and verify if displayed/not-displayed") {
            AccountsScreen {
                val numberOfAccountsBeforeEdit = getNumberOfAccounts(numberOfHeadersForAccount = 3)
                tapEditAccountsButtonOnNeoNav()
                AccountsData.editAccount = false
                tapSwitchToHideOrUnhideFirstAccount()
                MainBottomMenuScreen {
                    openAccounts(R.id.retailAccountsTab)
                }
                val numberOfAccountsAfterEdit = getNumberOfAccounts(numberOfHeadersForAccount = 3)
                assertThat("Validate that account list number is different after change", numberOfAccountsBeforeEdit, `is`(not(equalTo(numberOfAccountsAfterEdit))))
                tapEditAccountsButtonOnNeoNav()
                tapSwitchToHideOrUnhideFirstAccount()
            }
        }
    }
}