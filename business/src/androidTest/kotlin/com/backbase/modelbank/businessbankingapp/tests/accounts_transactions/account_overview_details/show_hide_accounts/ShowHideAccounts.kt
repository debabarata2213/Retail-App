package com.backbase.modelbank.businessbankingapp.tests.accounts_transactions.account_overview_details.show_hide_accounts

import androidx.test.espresso.matcher.ViewMatchers.assertThat
import com.backbase.android.uitest.screen.account_and_transactions.AccountsData
import com.backbase.android.uitest.screen.account_and_transactions.AccountsScreen
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.modelbank.businessbankingapp.tests.common.BottomHub
import com.backbase.modelbank.businessbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.hamcrest.CoreMatchers.equalTo
import org.hamcrest.CoreMatchers.`is`
import org.hamcrest.CoreMatchers.not
import org.junit.Before
import org.junit.Test

@Tag("Account Transactions")
@TestMapping(
    journey = "Account Transactions",
    feature = "Account Overview Details",
    subfeature = "Show Hide Accounts"
)
class ShowHideAccounts : BaseTest() {

    @Before
    fun setup() {
        authorize()
        BottomHub {
            openAccountsHub()
        }
    }

    @Test
    fun account_overview_details_show_hide_accounts() = run {
        step("Toggle account to display/not-display and verify if displayed/not-displayed") {
            AccountsScreen {
                val numberOfAccountsBeforeEdit = getNumberOfAccounts(numberOfHeadersForAccount = 3)
                tapEditAccountsButtonOnNeoNav()
                AccountsData.editAccount = false
                tapSwitchToHideOrUnhideFirstAccount()
                MainBottomMenuScreen {
                    openAccounts(R.id.accountsTabBusiness)
                }
                val numberOfAccountsAfterEdit = getNumberOfAccounts(numberOfHeadersForAccount = 3)
                assertThat("Validate that account list number is different after change", numberOfAccountsBeforeEdit, `is`(
                    not(equalTo(numberOfAccountsAfterEdit))
                )
                )
                tapEditAccountsButtonOnNeoNav()
                tapSwitchToHideOrUnhideFirstAccount()
            }
        }
    }
}