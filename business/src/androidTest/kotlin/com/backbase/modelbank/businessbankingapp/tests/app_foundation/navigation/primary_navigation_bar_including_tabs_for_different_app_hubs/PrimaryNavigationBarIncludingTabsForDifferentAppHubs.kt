package com.backbase.modelbank.businessbankingapp.tests.app_foundation.navigation.primary_navigation_bar_including_tabs_for_different_app_hubs

import com.backbase.android.uitest.screen.account_and_transactions.AccountsScreen
import com.backbase.android.uitest.screen.dashboard.DashboardScreen
import com.backbase.android.uitest.screen.managepayments.PaymentsListScreen
import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.tests.common.BottomHub
import com.backbase.modelbank.businessbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.Before
import org.junit.Test

@Tag("App Foundation")
@TestMapping(
    journey = "App Foundation",
    feature = "Navigation",
    subfeature = "Primary navigation bar including tabs for different app 'hubs'"
)
class PrimaryNavigationBarIncludingTabsForDifferentAppHubs: BaseTest() {

    @Before
    fun setUp() = run {
        step("Authorize user") {
            authorize()
        }
    }

    @Test
    fun primaryNavigationBarIncludingTabsForDifferentAppHubs() = run {
        step("Check if dashboard screen is displayed") {
            DashboardScreen {
                validateDashboardScreenIsDisplayed()
            }
        }
        step("Check if user is able to navigate with bottom hub") {
            BottomHub {
                openMoveMoneyHub()
            }
            PaymentsListScreen {
                assertPaymentListScreenDisplayed()
            }
            BottomHub {
                openAccountsHub()
            }
            AccountsScreen {
                assertIfAccountsScreenIsDisplayed()
            }
        }
    }
}