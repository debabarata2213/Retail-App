package com.backbase.android.uitest.screen.dashboard

import android.annotation.SuppressLint
import android.view.View
import android.view.ViewGroup
import androidx.compose.ui.text.capitalize
import androidx.compose.ui.text.intl.Locale
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.NoMatchingViewException
import androidx.test.espresso.matcher.ViewMatchers
import androidx.test.espresso.matcher.ViewMatchers.withId
import com.backbase.android.retail.journey.test.view.withIndex
import com.backbase.android.retail.journey.test.waitForUiThread
import com.backbase.android.uitest.screen.R
import com.backbase.android.uitest.screen.common.KViewsExtension.checkCondition
import com.backbase.android.uitest.screen.common.clickBypassConstraint
import com.backbase.android.uitest.screen.common.clickOnViewWithText
import com.backbase.android.uitest.screen.common.getText
import com.backbase.android.uitest.screen.common.isDisplayedWithId
import com.backbase.android.uitest.screen.common.isDisplayedWithText
import com.backbase.android.uitest.screen.common.swipeUp
import com.backbase.android.uitest.screen.dashboard.tiles.WatchlistTileComponent
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.pager2.KViewPager2
import io.github.kakaocup.kakao.pager2.KViewPagerItem
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher
import org.hamcrest.core.AnyOf.anyOf
import java.util.concurrent.TimeUnit
import com.backbase.android.journey.dashboard.R as dashboardR
import com.backbase.android.retail.journey.accounts_and_transactions.R as accountsR
import com.backbase.android.retail.journey.cardsmanagement.R as cardsR
import com.backbase.android.retail.journey.financialinsights.R as insightsR
import com.backbase.android.retail.journey.pockets.R as pockectR
import com.backbase.android.wealth.journey.diDashboard.R as diDashboardR
import com.backbase.android.wealth.journey.digitalinvesting.R as investingR

object DashboardScreen : Screen<DashboardScreen>() {

    private val tilesRecyclerView: KRecyclerView = KRecyclerView({
        isDescendantOfA {
            withMatcher(
                anyOf(
                    ViewMatchers.withId(dashboardR.id.accountStatementJourney_filterScreen_nestedScrollView),
                    ViewMatchers.withId(dashboardR.id.bb_dashboard_journey_coordinatorLayout)
                )
            )
        }
        withId(dashboardR.id.bb_dashboard_journey_tiles_list_view)
    }, itemTypeBuilder = {
        itemType(::TileItems)
    })

    class TileItems(parent: Matcher<View>) : KRecyclerItem<TileItems>(parent) {
        private val item = KView { isInstanceOf(ViewGroup::class.java) }
    }

    private val totalBalanceList: KViewPager2 = KViewPager2({
        withId(accountsR.id.totalBalanceList)
    }, itemTypeBuilder = {
        itemType(::TotalBalanceItem)
    })

    private val accountTileLst: KRecyclerView = KRecyclerView({
        withId(accountsR.id.accountsAndTransactionsJourney_accountsTileScreen_listView)
    }, itemTypeBuilder = {
        itemType(::AccountItem)
    })

    private val pocketsTileList: KRecyclerView = KRecyclerView({
        withId(pockectR.id.pocketsJourney_pocketsOverviewTileScreen_listView)
    }, itemTypeBuilder = {
        itemType(::PocketItem)
    })

    private class TotalBalanceItem(parent: Matcher<View>) :
        KViewPagerItem<TotalBalanceItem>(parent) {
        private val item = KView { isInstanceOf(ConstraintLayout::class.java) }
    }

    private val pocketsTileTitle =
        KTextView { withId(pockectR.id.pocketsJourney_pocketsOverviewTile_titleView) }

    private val cashFlowTileTitle =
        KTextView { withId(insightsR.id.financial_insights_journey_cash_flow_tile_titleView) }

    private val pocketsTile =
        KView { withId(pockectR.id.pockets_journey_pockets_overview_tile_screen) }

    private val topSpendTile =
        KView { withId(insightsR.id.financial_insights_journey_topspend_tile) }

    private val budgetsTile =
        KView { withId(insightsR.id.financial_insights_journey_budgets_list_tile_shimmer) }

    private val cashFlowTile =
        KView { withId(insightsR.id.financial_insights_journey_left_to_spend_tile_layout) }

    private val topSpendTileTitle =
        KTextView { withId(insightsR.id.financial_insights_journey_topspend_tile_titleView) }

    private val totalBalanceDetailTitleView =
        KView { withId(accountsR.id.accountsAndTransactionsJourney_totalBalanceScreen_titleView) }
    private val totalBalanceFlagView =
        KView { withId(accountsR.id.accountsAndTransactionsJourney_totalBalanceScreen_totalBalanceFlagView) }
    private val totalBalanceTextView =
        KTextView { withId(accountsR.id.accountsAndTransactionsJourney_totalBalanceScreen_totalBalanceTextView) }
    private val totalBalanceAccountSizeView =
        KTextView { withId(accountsR.id.accountsAndTransactionsJourney_totalBalanceScreen_totalBalanceAccountSize) }

    private val totalBalanceAggregationProductKind: KRecyclerView = KRecyclerView({
        withId(accountsR.id.accountsAndTransactionsJourney_totalBalanceScreen_revAggregationProductKind)
    }, itemTypeBuilder = {
        itemType(::TotalBalanceProductKindItem)
    })

    private val latestTransactionTileLst: KRecyclerView = KRecyclerView({
        withId(accountsR.id.accountsAndTransactionsJourney_transactionsTileScreen_listView)
    }, itemTypeBuilder = {
        itemType(::TransactionItem)
    })

    private val topSpendTileList: KRecyclerView = KRecyclerView({
        withId(insightsR.id.financial_insights_journey_topspend_tile_listView)
    }, itemTypeBuilder = {
        itemType(::TopSpendItem)
    })

    private val valueOverTimeTileView = KView { withId(investingR.id.digitalInvesting_vot_shimmer) }
    private val valueOverTImeViewAllButton = KButton {
        withId(diDashboardR.id.diDashboard_vot_button)
    }

    private class TotalBalanceProductKindItem(parent: Matcher<View>) :
        KRecyclerItem<TotalBalanceProductKindItem>(parent) {
        val productKindName =
            KTextView(parent) { withId(accountsR.id.accountsAndTransactionsJourney_totalBalanceScreen_productKindName) }
        val totalBalance =
            KTextView(parent) { withId(accountsR.id.accountsAndTransactionsJourney_totalBalanceScreen_balance) }
    }

    private class PocketItem(parent: Matcher<View>) : KRecyclerItem<PocketItem>(parent)
    private class BudgetItem(parent: Matcher<View>) : KRecyclerItem<BudgetItem>(parent)
    private class TopSpendItem(parent: Matcher<View>) : KRecyclerItem<TopSpendItem>(parent)

    private val customizeDashboardButton = KButton {
        withId(dashboardR.id.bb_dashboard_journey_edit_action_button)
    }

    private val quickActionContainer =
        KView { withId(dashboardR.id.bb_dashboard_journey_quick_action_button_container) }

    private val quickActionNewPayment = KButton {
        withId(dashboardR.id.text_bellow)
        withText("Transfer")
    }

    private val quickActionGetChildApp = KButton {
        withId(dashboardR.id.text_bellow)
        withText("Get child's app")
    }

    private val quickActionDepositCheck = KButton {
        withId(dashboardR.id.text_bellow)
        withText("Deposit Check")
    }
    private val beginCheckDepositButton = KButton {
        withText("Begin check deposit")
    }
    private val beginCheckDepositErrorButton = KButton {
        withText("Try again")
    }
    private val quickActionAddContact = KButton {
        withId(dashboardR.id.text_bellow)
        withText("Add contact")
    }

    private val budgetTitle =
        KTextView { withId(insightsR.id.financial_insights_journey_budgets_tile_titleView) }
    private val userProfileMenuItem = KView { withId(dashboardR.id.dashboard_menu_item) }
    private val firstOrderItem = KView { withIndex(0) {
        withId(investingR.id.wealthDigitalInvesting_order_item) }
    }
    private val firstFollowedInstrument = KView { withIndex(0) {
        withId(investingR.id.wealth_instrument_root) }
    }

    fun tapOnQuickActionTransfer() {
        validateDashboardScreenIsDisplayed()
        swipeUp(dashboardR.id.bb_dashboard_journey_quick_action_button_container, 30)
        onView(ViewMatchers.withContentDescription(R.string.usApp_mainMenu_dashboard_quickAction_payment)).perform(
            clickBypassConstraint()
        )
    }

    fun validateTopSpendTile() {
        if (isTileAvailable(topSpendTile)) {
            topSpendTileTitle.isDisplayed()
            validateTopSpendTileNavigations()
            pressBack()
        }
    }

    fun validateTopSpendTileIsDisplayed() {
        tilesRecyclerView {
            scrollTo(3)
        }
        waitForUiThread(2, TimeUnit.SECONDS)
    }

    fun tapOnFirstTransaction() {
        latestTransactionTileLst {
            childAt<TransactionItem>(1) {
                click()
            }
        }
    }


    fun validateTransactionTileNavigations() {
        if (isDisplayedWithId(
                accountsR.id.accountsAndTransactionsJourney_transactionTileScreen_errorStateView,
                2
            )
        ) {
            clickOnViewWithText(accountsR.string.accountsAndTransactions_transactions_errors_noTransactions_subtitle)
        } else {
            tapOnFirstTransaction()
            validateTransactionDetailIsOpened()
        }
    }

    private val accountTileTitle =
        KTextView { withId(accountsR.id.accountsAndTransactionsJourney_accountsTileScreen_titleView) }

    private val accountTileListView: KRecyclerView = KRecyclerView({
        withId(accountsR.id.accountsAndTransactionsJourney_accountsTileScreen_listView)
    }, itemTypeBuilder = {
        itemType(::AccountItem)
    })

    private class AccountItem(parent: Matcher<View>) : KRecyclerItem<AccountItem>(parent) {
        val accountName =
            KTextView(parent) { withId(accountsR.id.accountsAndTransactionsJourney_accountsScreen_title) }
        val balance =
            KTextView(parent) { withId(accountsR.id.accountsAndTransactionsJourney_accountsScreen_rightAccessoryText) }
        val maskedAccountNumber =
            KTextView(parent) { withId(accountsR.id.accountsAndTransactionsJourney_accountsScreen_subtitle) }
    }

    private val latestTransactionTileListView: KRecyclerView = KRecyclerView({
        withId(accountsR.id.accountsAndTransactionsJourney_transactionsTileScreen_listView)
    }, itemTypeBuilder = {
        itemType(::TransactionItem)
    })

    private val latestTransactionTileTitle =
        KTextView { withId(accountsR.id.accountsAndTransactionsJourney_transactionTileScreen_titleView) }

    private val budgetTileListView: KRecyclerView = KRecyclerView({
        withId(insightsR.id.financial_insights_journey_budgets_tile_listView)
    }, itemTypeBuilder = {
        itemType(::BudgetItem)
    })

    private class TransactionItem(parent: Matcher<View>) : KRecyclerItem<TransactionItem>(parent) {
        val transactionName =
            KTextView(parent) { withId(accountsR.id.backbaseRetail_transactionView_name) }
        val subtitle =
            KTextView(parent) { withId(accountsR.id.backbaseRetail_transactionView_subtitle) }
        val amount =
            KTextView(parent) { withId(accountsR.id.backbaseRetail_transactionView_amount) }
        val runningBalance =
            KTextView(parent) { withId(accountsR.id.backbaseRetail_transactionView_runningBalance) }
    }

    private val accountDetailView =
        KView { withId(accountsR.id.accountsAndTransactionsJourney_transactionsScreen_buttonGroup) }
    private val accountList: KRecyclerView = KRecyclerView({
        withId(accountsR.id.accountsAndTransactionsJourney_accountsScreen_productsListView)
    }, itemTypeBuilder = {
        itemType(::AccountItem)
    })
    private val transactionDetailView =
        KView { withId(accountsR.id.transactionsJourney_transactionsDetailScreen_scrollView) }

    // Cards tile
    private val cardsTileRootView =
        KView { withId(cardsR.id.cardsManagementJourney_cardsTile_root) }
    private val cardsTileHeaderText =
        KTextView { withId(cardsR.id.cardsManagementJourney_cardsTile_header) }
    private val cardsTileMiniCardView =
        KView { withId(cardsR.id.cardsManagementJourney_cardsTile_miniCardView) }
    private val cardsTileTitleText =
        KTextView { withId(cardsR.id.cardsManagementJourney_cardsTile_title) }
    private val cardsTileSubTitleText =
        KTextView { withId(cardsR.id.cardsManagementJourney_cardsTile_subTitle) }
    private val cardsTileBadgeText =
        KTextView { withId(cardsR.id.cardsManagementJourney_cardsTile_badge) }
    private val cardsTileNewCardButton: KButton = KButton({
        withParent { withId(cardsR.id.cardsManagementJourney_cardsTile_errorStateView) }
        withId(cardsR.id.state_view_primary_action)
    })

    fun isNewCardButtonIsDisplayedInCardsTile(position: Int = 4): Boolean {
        scrollTo(position)
        return cardsTileNewCardButton.checkCondition { isDisplayed() }

    }

    fun tapNewCardButtonInCardsTile(position: Int = 4) {
        scrollTo(position)
        cardsTileNewCardButton {
            isDisplayed()
            click()
        }
    }

    fun validateCardsTile(position: Int = 4) {
        waitForUiThread()
        scrollTo(position)
        cardsTileRootView.isDisplayed()
        cardsTileMiniCardView.isDisplayed()
        cardsTileHeaderText.isDisplayed()
        cardsTileTitleText.isDisplayed()
        cardsTileSubTitleText.isDisplayed()
    }

    fun validateBadgeInCardsTile(badgeText: String, isDisplayed: Boolean = true) {
        if (isDisplayed) {
            cardsTileBadgeText.isDisplayed()
        } else {
            cardsTileBadgeText.isNotDisplayed()
        }
        cardsTileBadgeText.containsText(badgeText.capitalize(locale = Locale.current))
    }

    fun navigateToTheCardsJourneyViaTile() {
        cardsTileRootView.isDisplayed()
        cardsTileRootView.click()
    }

    fun getCardLast4DigitsFromCardsTile(): String {
        cardsTileSubTitleText.isDisplayed()
        return cardsTileSubTitleText.view.interaction.getText().split(" ")[2]
    }

    private fun scrollTo(position: Int) {
        tilesRecyclerView {
            childAt<TileItems>(position) {
                isDisplayed()
            }
        }
    }

    fun validateDashboardScreenIsDisplayed() {
        tilesRecyclerView.isDisplayed()
    }
    fun isTotalBalanceTileDisplayed(): Boolean {
        return isKViewPager2Available(totalBalanceList)
    }
    fun validateTotalBalanceTileIsDisplayed() {
        totalBalanceList.isDisplayed()
    }
    fun validateTotalBalanceTileIsDoesNotExist() {
        totalBalanceList.doesNotExist()
    }

    fun tapOnTotalBalance() {
        totalBalanceList {
            childAt<TotalBalanceItem>(0) {
                click()
            }
        }

    }

    fun tapBackButton() {
        pressBack()
    }

    fun validateTotalBalanceDetailIsDisplayed() {
        totalBalanceDetailTitleView.isDisplayed()
        totalBalanceTextView.isDisplayed()
        totalBalanceFlagView.isDisplayed()
        totalBalanceAccountSizeView.isDisplayed()
        totalBalanceAggregationProductKind.isDisplayed()
    }

    fun isAccountTileIsDisplayed(): Boolean {
        return isKTextViewAvailable(accountTileTitle)
    }

    fun validateAccountTileIsDisplayed() {
        accountTileTitle.isDisplayed()
        accountTileListView.isDisplayed()
    }

    fun validateAccountTileIsDoesNotExist() {
        accountTileTitle.doesNotExist()
        accountTileListView.doesNotExist()
    }

    fun validateAccountsTileForFamilyBankIsDisplayed() {
        accountTileTitle.isDisplayed()
        accountTileListView.isDisplayed()
        accountTileListView {
            childAt<AccountItem>(0) {
                accountName.isDisplayed()
                maskedAccountNumber.isDisplayed()
                balance.isDisplayed()
            }
        }
    }

    fun getFirstAccountName(): String {
        return onView(
            withIndex(
                withId(accountsR.id.accountsAndTransactionsJourney_accountsScreen_title),
                index = 0
            )
        ).getText()
    }

    fun getBalanceOfTheFirstAccount(): String {
        return onView(
            com.backbase.android.retail.journey.test.view.withIndex(
                withId(accountsR.id.accountsAndTransactionsJourney_accountsScreen_rightAccessoryText),
                index = 0
            )
        ).getText()
    }

    @SuppressLint("ResourceType")
    fun validateTopSpendTileNavigations() {
        if (isDisplayedWithId(
                insightsR.id.financial_insights_journey_topspend_tile_errorStateView,
                2
            )
        ) {
            isDisplayedWithText(R.string.financialInsights_topspend_tile_empty_state_title, 1)
        } else {
            topSpendTileList {
                childAt<TopSpendItem>(0) {
                    click()
                }
            }
            isDisplayedWithId(
                insightsR.id.financialInsightsJourney_categoryDetailsScreen_rootView,
                1
            )
        }
    }

    fun validatePocketsTileIsDisplayed() {
        if (isTileAvailable(pocketsTile)) {
            pocketsTileTitle.isDisplayed()
        }
    }

    fun validatePocketsTile() {
        if (isTileAvailable(pocketsTile)) {
            pocketsTileTitle.isDisplayed()
            validatePocketTileNavigations()
        }
    }

    private fun validateValueOvertimeDisplayed() {
        valueOverTimeTileView.isDisplayed()
    }

    @SuppressLint("ResourceType")
    fun validatePocketTileNavigations() {
        if (isDisplayedWithId(
                pockectR.id.pocketsJourney_pocketsOverviewTileScreen_errorStateView,
                2
            )
        ) {
            clickOnViewWithText(pockectR.string.pockets_overview_tile_empty_state_action_text)
            isDisplayedWithText(pockectR.string.pockets_create_nameAndIcon_labels_title, 1)
        } else {
            pocketsTileList {
                childAt<PocketItem>(0) {
                    click()
                }
            }
            isDisplayedWithId(pockectR.id.pocketsJourney_pocketDetailsScreen_rootView, 1)
        }
    }

    fun tapOnAccount(index: Int) {
        accountTileListView {
            childAt<AccountItem>(index) {
                click()
            }
        }
    }

    fun tapOnFirstAccount() {
        accountTileLst {
            firstChild<AccountItem> {
                click()
            }
        }
    }

    fun validateAccountDetailIsOpened() {
        accountDetailView.isDisplayed()
    }

    fun validateQuickActionIsDisplayed() {
        scrollToQuickAction()
        quickActionContainer.isDisplayed()
    }

    fun validateQuickActionIsDoesNotExist() {
        quickActionDepositCheck.doesNotExist()
    }

    fun validateAddContactQuickActionIsDoesNotExist() {
        quickActionAddContact.doesNotExist()
    }

    fun validateTransferQuickActionIsDoesNotExist() {
        quickActionNewPayment.doesNotExist()
    }


    fun validateQuickActionIsAvailable(name: String): Boolean {
        return try {
            quickActionContainer.isDisplayed() // Check if Quick Action Container is displayed
            when {
                name == "Deposit Check" -> {
                    quickActionDepositCheck.containsText(name)
                }

                name == "Transfer" -> {
                    quickActionNewPayment.containsText(name)
                }

                name == "Add contact" -> {
                    quickActionAddContact.containsText(name)
                }

                name == "Get child's app" -> {
                    quickActionGetChildApp.containsText(name)
                }

                else -> {
                    return false
                }
            }
            true // If both checks pass, return true
        } catch (e: NoMatchingViewException) {
            false // If an exception occurs (element not found), return false
        } catch (e: Exception) {
            false // If an exception occurs (element not found), return false
        }
    }

    fun isLatestTransactionTileDisplayed(): Boolean {
        return isKTextViewAvailable(latestTransactionTileTitle)
    }
    fun validateLatestTransactionTileIsDoesNotExist() {
        latestTransactionTileTitle.doesNotExist()
    }
    fun validateLatestTransactionIsDisplayed() {
        latestTransactionTileTitle.isDisplayed()
        latestTransactionTileListView {
            childAt<TransactionItem>(1) {
                transactionName.isDisplayed()
                subtitle.isDisplayed()
                amount.isDisplayed()
                runningBalance.isDisplayed()
            }
        }
    }

    fun validateBudgetTile() {
        if (isTileAvailable(budgetsTile)) {
            budgetTitle.isDisplayed()
            validateBudgetTileNavigations()
            pressBack()
        }
    }

    @SuppressLint("ResourceType")
    fun validateBudgetTileNavigations() {
        if (isDisplayedWithId(
                insightsR.id.financial_insights_journey_budgets_tile_errorStateView,
                2
            )
        ) {
            isDisplayedWithText(R.string.financialInsights_budgets_tile_empty_state_title, 1)
        } else {
            budgetTileListView {
                childAt<BudgetItem>(0) {
                    click()
                }
            }
            isDisplayedWithId(
                insightsR.id.financialInsightsJourney_categoryDetailsScreen_rootView,
                1
            )
        }
    }

    fun validateBudgetTileIsDisplayed() {
        tilesRecyclerView {
            scrollTo(4)
        }
        budgetTitle.isDisplayed()
    }

    fun validateLatestTransactionDoesNotExist() {
        latestTransactionTileListView.doesNotExist()
    }

    fun validateAccountListIsDisplayed() {
        accountList.isDisplayed()
    }

    fun tapOnTransaction(index: Int) {
        scrollTo(3)
        latestTransactionTileListView {
            childAt<TransactionItem>(index + 1) {
                click()
            }
        }
    }

    fun validateTransactionDetailIsOpened() {
        transactionDetailView.isDisplayed()
    }

    fun tapOnQuickActionNewPayment() {
        scrollToQuickAction()
        quickActionNewPayment {
            isDisplayed()
            click()
        }
    }

    fun tapOnQuickActionDepositCheck() {
        scrollToQuickAction()
        quickActionDepositCheck {
            isDisplayed()
            click()
        }
    }

    fun tapOnQuickActionGetChildApp() {
        scrollToQuickAction()
        quickActionGetChildApp {
            isDisplayed()
            click()
        }
    }

    fun tapOnQuickActionAddContact() {
        scrollToQuickAction()
        quickActionAddContact {
            isDisplayed()
            click()
        }
    }

    fun validateDepositCheckScreenIsDisplayed() {
        if (!isKButtonAvailable(beginCheckDepositButton)) {
            beginCheckDepositErrorButton.isDisplayed()
        }
    }

    fun tapOnCustomizeDashboard() {
        swipeUp(dashboardR.id.bb_dashboard_journey_tiles_list_view, 10)
        swipeUp(dashboardR.id.bb_dashboard_journey_tiles_list_view, 10)
        swipeUp(dashboardR.id.bb_dashboard_journey_tiles_list_view, 10)
        scrollTo(tilesRecyclerView.getSize() - 1)
        customizeDashboardButton {
            isDisplayed()
            click()
        }
    }

    fun validateCashFlowTileIsDisplayed() {
        if (isTileAvailable(cashFlowTile)) {
            cashFlowTileTitle.isDisplayed()
        }
    }

    fun validateDashboardJourney() {
        validateDashboardScreenIsDisplayed()
        tapOnTotalBalance()
        validateTotalBalanceDetailIsDisplayed()
        pressBack()
    }

    fun validateValueOverTimeTile() {
        if (isTileAvailable(valueOverTimeTileView)) {
            validateValueOvertimeDisplayed()
        }
    }

    private fun isTileAvailable(view: KView): Boolean {
        return try {
            view.isDisplayed() // Check if Quick Action Container is displayed
            true // If both checks pass, return true
        } catch (e: NoMatchingViewException) {
            false // If an exception occurs (element not found), return false
        } catch (e: Exception) {
            false // If an exception occurs (element not found), return false
        }
    }

    private fun isKButtonAvailable(view: KButton): Boolean {
        return try {
            view.isDisplayed() // Check if KButton is displayed
            true // If both checks pass, return true
        } catch (e: NoMatchingViewException) {
            false // If an exception occurs (element not found), return false
        } catch (e: Exception) {
            false // If an exception occurs (element not found), return false
        }
    }

    private fun isKViewPager2Available(view: KViewPager2): Boolean {
        return try {
            view.isDisplayed() // Check if KButton is displayed
            true // If both checks pass, return true
        } catch (e: NoMatchingViewException) {
            false // If an exception occurs (element not found), return false
        } catch (e: Exception) {
            false // If an exception occurs (element not found), return false
        }
    }

    private fun isKTextViewAvailable(view: KTextView): Boolean {
        return try {
            view.isDisplayed() // Check if KButton is displayed
            true // If both checks pass, return true
        } catch (e: NoMatchingViewException) {
            false // If an exception occurs (element not found), return false
        } catch (e: Exception) {
            false // If an exception occurs (element not found), return false
        }
    }

    fun tapOnUserProfileMenuItem() {
        userProfileMenuItem {
            click()
        }
    }

    private fun scrollToQuickAction() {
        val recyclerSize = tilesRecyclerView.getSize()
        for (i in 0 until recyclerSize) {
            tilesRecyclerView.scrollTo(i)
            try {
                quickActionContainer.isDisplayed()
                break
            } catch (_: Exception) {
            }
        }
    }

    fun clickOnValueOverTimeViewAllButton() {
        valueOverTImeViewAllButton.click()
    }

    fun watchlistTile(func: WatchlistTileComponent.() -> Unit): WatchlistTileComponent {
        return WatchlistTileComponent.apply(func)
    }

    fun assertIfOrderTileIsDisplayed() {
        tilesRecyclerView.childWith<TileItems> {
            withDescendant {
                withId(investingR.id.wealthDigitalInvesting_ordersCard_tile_list)
            }
        }.isDisplayed()
    }

    fun tapOnFirstOrder() {
        firstOrderItem.click()
    }

    fun assertIfWatchlistTileIsDisplayed() {
        tilesRecyclerView.childWith<TileItems> {
            withDescendant {
                withId(investingR.id.wealthDigitalInvesting_watchlistTile_instrumentsList)
            }
        }.isDisplayed()
    }

    fun tapOnFirstFollowedInstrument() {
        firstFollowedInstrument.click()
    }
}