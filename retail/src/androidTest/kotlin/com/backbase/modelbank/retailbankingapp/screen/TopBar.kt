package com.backbase.modelbank.retailbankingapp.screen

import com.backbase.android.uitest.screen.common.clickOnViewWithPosition
import com.backbase.android.uitest.screen.common.waitForView
import com.backbase.modelbank.retailbankingapp.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.tabs.KTabLayout
import io.github.kakaocup.kakao.text.KTextView
import java.util.concurrent.TimeUnit
import com.backbase.android.design.R as DesignSystem

object TopBar : Screen<TopBar>() {

    private val insightsBtn = KTextView {
        withText(R.string.usApp_mainMenu_home_insights)
        isVisible()
    }
    private val notificationIcon = KView { withId(R.id.top_bar_notifications_icon) }
    private val pocketsBtn = KTextView { withText(R.string.usApp_accounts_tabMenu_pockets) }
    private val familyBtn = KTextView { withText(R.string.usApp_accounts_tabMenu_family) }
    private val statementsBtn = KTextView { withText(R.string.usApp_accounts_tabMenu_statements) }
    private val moveMoneyBtn =
        KTextView { withContentDescription(R.string.usApp_moveMoney_tab_moveMoney_title) }
    private val scheduledTransfersBtn =
        KTextView { withContentDescription(R.string.usApp_moveMoney_tab_scheduled_title) }
    private val depositCheckBtn =
        KTextView { withText(R.string.usApp_moreMenu_item_remote_deposits_title) }
    private val historyBtn =
        KTextView { withContentDescription(R.string.usApp_moveMoney_tab_history_title) }
    private val dashboardBtn =
        KTextView { withContentDescription(R.string.usApp_mainMenu_dashboard) }
    private val tabLayout = KTabLayout { withId(DesignSystem.id.tab_layout) }

    fun openInsightsFromTopBar() {
        tabLayout.selectTabByText(R.string.usApp_mainMenu_home_insights)
    }

    fun clickOnAvatar() {
        waitForView(DesignSystem.id.avatar, 10, TimeUnit.SECONDS)
        clickOnViewWithPosition(DesignSystem.id.avatar, 1)
    }

    fun openNotifications() {
        notificationIcon.doubleClick()
    }

    fun openPockets() {
        tabLayout {
            isDisplayed()
            selectTabByText(R.string.usApp_accounts_tabMenu_pockets)
        }
    }

    fun openFamily() {
        familyBtn.click()
    }

    fun openHelp() {
        tabLayout {
            isDisplayed()
            selectTabByText(R.string.usApp_mainMenu_help)
        }
    }

    fun openCards() {
        tabLayout {
            isDisplayed()
            selectTabByText(R.string.usApp_mainMenu_cards)
        }
    }

    fun openStatements() {
        statementsBtn.doubleClick()
    }

    fun openMoveMoney() {
        moveMoneyBtn.click()
    }

    fun openHistory() {
        historyBtn.click()
    }

    fun openScheduledTransfers() {
        scheduledTransfersBtn.click()
    }

    fun openDashboard() {
        dashboardBtn.click()
    }

    fun openDepositCheck() {
        depositCheckBtn.scrollTo()
        depositCheckBtn.click()
    }
}