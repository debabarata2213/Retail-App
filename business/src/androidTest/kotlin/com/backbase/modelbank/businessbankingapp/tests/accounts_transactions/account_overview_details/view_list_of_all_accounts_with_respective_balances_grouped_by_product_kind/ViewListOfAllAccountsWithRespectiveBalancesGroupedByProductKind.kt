package com.backbase.modelbank.businessbankingapp.tests.accounts_transactions.account_overview_details.view_list_of_all_accounts_with_respective_balances_grouped_by_product_kind

import com.backbase.android.uitest.screen.account_and_transactions.AccountsScreen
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
    subfeature = "View List Of All Accounts With Respective Balances Grouped By Product Kind"
)
class ViewListOfAllAccountsWithRespectiveBalancesGroupedByProductKind : BaseTest() {

    @Before
    fun setup() {
        authorize()
        BottomHub {
            openAccountsHub()
        }
    }

    @Test
    fun account_overview_details_view_list_of_all_accounts_with_respective_balances_grouped_by_product_kind() = run {
        step("assert that product kind sections displayed") {
            AccountsScreen {
                assertThatCurrentAccountsSectionTitleDisplayed()
                assertThatLoanAccountsSectionTitleDisplayed()
                assertThatSavingAccountsSectionTitleDisplayed()
            }
        }
    }
}