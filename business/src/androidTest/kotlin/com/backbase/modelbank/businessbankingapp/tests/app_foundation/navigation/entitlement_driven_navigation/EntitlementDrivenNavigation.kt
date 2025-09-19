package com.backbase.modelbank.businessbankingapp.tests.app_foundation.navigation.entitlement_driven_navigation

import com.backbase.android.uitest.screen.account_and_transactions.AccountsScreen
import com.backbase.android.uitest.screen.batches.screen.BatchesListScreen
import com.backbase.android.uitest.screen.contacts_business.ContactListScreen
import com.backbase.android.uitest.screen.dashboard.DashboardScreen
import com.backbase.android.uitest.screen.managepayments.PaymentsListScreen
import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.modelbank.businessbankingapp.tests.common.BottomHub
import com.backbase.modelbank.businessbankingapp.tests.common.HeaderTab
import com.backbase.modelbank.businessbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.Before
import org.junit.Test

@Tag("App Foundation")
@TestMapping(
    journey = "App Foundation",
    feature = "Navigation",
    subfeature = "Entitlement-driven navigation"
)
class EntitlementDrivenNavigation: BaseTest() {

    @Before
    fun setUp() = run {
        step("Authorize user") {
            authorize()
        }
    }

    @Test
    fun entitlementDrivenNavigation() = run {
        step("Check if dashboard screen is displayed") {
            DashboardScreen {
                validateDashboardScreenIsDisplayed()
            }
        }
        step("Check if user is able to see Move Money journeys") {
            BottomHub {
                openMoveMoneyHub()
            }
            PaymentsListScreen {
                assertPaymentListScreenDisplayed()
            }
            HeaderTab {
                tapOnHeaderTabWithText(R.string.bb_batches_tab)
            }
            BatchesListScreen {
                checkBatchesJourneyIsDisplayed()
            }
            HeaderTab {
                tapOnHeaderTabWithText(R.string.bb_contacts)
            }
            ContactListScreen {
                hasContactsList()
            }
        }
        step("Check if user is able to see Accounts related journeys") {
            BottomHub {
                openAccountsHub()
            }
            AccountsScreen {
                assertIfAccountsScreenIsDisplayed()
            }
        }
    }
}