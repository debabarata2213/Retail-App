package com.backbase.android.uitest.screen.dashboard

import androidx.constraintlayout.widget.ConstraintLayout
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.doesNotExist
import androidx.test.espresso.matcher.ViewMatchers.isDescendantOfA
import androidx.test.espresso.matcher.ViewMatchers.withId
import com.backbase.android.retail.journey.test.view.withIndex
import com.backbase.android.uitest.screen.common.clickOnViewWithId
import com.backbase.android.uitest.screen.common.navigateUp
import com.backbase.android.uitest.screen.common.scrollRecyclerViewToPosition
import com.backbase.android.uitest.screen.common.swipeUp
import com.backbase.android.uitest.screen.common.viewWithIdIsDisplayed
import com.backbase.android.uitest.screen.common.waitForView
import org.hamcrest.CoreMatchers.allOf
import org.hamcrest.CoreMatchers.instanceOf
import java.util.concurrent.TimeUnit
import com.backbase.android.journey.dashboard.R as dashboardR
import com.backbase.android.retail.journey.accounts_and_transactions.R as accountsR


fun dashboardTab(
    func: DashboardTab.() -> Unit
) = DashboardTab().apply {
    func()
}

class DashboardTab {

    private val accountList = allOf(
        isDescendantOfA(withId(accountsR.id.accountsAndTransactionsJourney_accountsTileScreen_listView)),
        instanceOf(ConstraintLayout::class.java)
    )

    private val transactionList = allOf(
        isDescendantOfA(withId(accountsR.id.accountsAndTransactionsJourney_transactionsTileScreen_listView)),
        instanceOf(ConstraintLayout::class.java)
    )

    fun validateDashboardTilesScreen() {
        waitForView(
            dashboardR.id.bb_dashboard_journey_tiles_list_view, timeout, TimeUnit.SECONDS
        )
        viewWithIdIsDisplayed(dashboardR.id.bb_dashboard_journey_tiles_list_view)
    }

    fun validateTotalBalanceTileIsDisplayed() {
        scrollRecyclerViewToPosition(dashboardR.id.bb_dashboard_journey_tiles_list_view, 0)
        waitForView(
            accountsR.id.totalBalanceList, timeout, TimeUnit.SECONDS
        )
        viewWithIdIsDisplayed(accountsR.id.totalBalanceList)
    }

    fun tapOnTotalBalance() {
        clickOnViewWithId(accountsR.id.totalBalanceList)
    }

    fun validateTotalBalanceDetailIsDisplayed() {
        viewWithIdIsDisplayed(accountsR.id.accountsAndTransactionsJourney_totalBalanceScreen_titleView)
        viewWithIdIsDisplayed(accountsR.id.accountsAndTransactionsJourney_totalBalanceScreen_totalBalanceFlagView)
        viewWithIdIsDisplayed(accountsR.id.accountsAndTransactionsJourney_totalBalanceScreen_totalBalanceTextView)
        viewWithIdIsDisplayed(accountsR.id.accountsAndTransactionsJourney_totalBalanceScreen_totalBalanceAccountSize)
        viewWithIdIsDisplayed(accountsR.id.accountsAndTransactionsJourney_totalBalanceScreen_revAggregationProductKind)
    }
    /*
        fun validateQuickActionIsDisplayed() {
            scrollRecyclerViewToPosition(dashboardR.id.bb_dashboard_journey_tiles_list_view, 1)
            waitForView(
                R.id.bb_dashboard_journey_quick_action_button_container,
                timeout,
                TimeUnit.SECONDS
            )
            viewWithIdIsDisplayed(R.id.bb_dashboard_journey_quick_action_button_container)
        }

        fun tapOnQuickActionButtonNewPayment() {
            onView(
                allOf(
                    withId(R.id.text_bellow), withText(R.string.bb_dashboard_quick_action_new_payment)
                )
            ).perform(click())
        }

        fun tapOnQuickActionButtonAddContact() {
            onView(
                allOf(
                    withId(R.id.text_bellow), withText(R.string.bb_dashboard_quick_action_add_contact)
                )
            ).perform(click())
        }

        fun tapOnQuickActionButtonDepositCheck() {
            onView(
                allOf(
                    withId(R.id.text_bellow), withText(R.string.bb_dashboard_quick_action_deposit)
                )
            ).perform(click())
        }

        fun validateDepositCheckScreenIsDisplayed() {
            waitForText(
                R.string.rdc_tutorial_screen_bottom_button_text, timeout, TimeUnit.SECONDS
            )
            viewWithTextIsDisplayed(R.string.rdc_tutorial_screen_bottom_button_text)
        }*/

    fun validateAccountTileIsDisplayed() {
        scrollRecyclerViewToPosition(dashboardR.id.bb_dashboard_journey_tiles_list_view, 2)
        waitForView(
            accountsR.id.accountsAndTransactionsJourney_accountsTileScreen_listView,
            timeout,
            TimeUnit.SECONDS
        )
        viewWithIdIsDisplayed(accountsR.id.accountsAndTransactionsJourney_accountsTileScreen_listView)
    }

    /*
        fun validateAccountListIsDisplayed() {
            waitForView(
                accountsR.id.collapsingToolbarLayout, timeout, TimeUnit.SECONDS
            )
            viewWithTextIsDisplayed("Current Accounts")
        }*/

    fun tapOnAccount(index: Int) {
        waitForView(
            accountsR.id.accountsAndTransactionsJourney_accountsTileScreen_listView,
            timeout,
            TimeUnit.SECONDS
        )
        onView(withIndex(accountList, index)).perform(click())
    }

    fun validateAccountsDetailIsOpened() {
        waitForView(
            accountsR.id.transactionsJourney_summaryStackView, timeout, TimeUnit.SECONDS
        )
        viewWithIdIsDisplayed(accountsR.id.transactionsJourney_summaryStackView)
    }

    fun validateLatestTransactionTileIsDisplayed() {
        scrollRecyclerViewToPosition(dashboardR.id.bb_dashboard_journey_tiles_list_view, 3)
        waitForView(
            accountsR.id.accountsAndTransactionsJourney_transactionsTileScreen_listView,
            timeout,
            TimeUnit.SECONDS
        )
        swipeUp(dashboardR.id.bb_dashboard_journey_tiles_list_view, 20)
        viewWithIdIsDisplayed(accountsR.id.accountsAndTransactionsJourney_transactionsTileScreen_listView)
    }

    fun validateLatestTransactionTileIsNotDisplayed() {
        scrollRecyclerViewToPosition(dashboardR.id.bb_dashboard_journey_tiles_list_view, 3)
        onView(withId(accountsR.id.accountsAndTransactionsJourney_transactionsTileScreen_listView)).check(
            doesNotExist()
        )
    }

    fun tapOnTransaction(index: Int) {
        onView(withIndex(transactionList, index)).perform(click())
    }

    fun validateTransactionDetailIsOpened() {
        waitForView(
            accountsR.id.transactionsJourney_transactionsDetailScreen_scrollView,
            timeout,
            TimeUnit.SECONDS
        )
        viewWithIdIsDisplayed(accountsR.id.transactionsJourney_transactionsDetailScreen_scrollView)
    }

    fun pressBackButton() {
        navigateUp()
    }

    private companion object {
        const val timeout = 15
    }
}