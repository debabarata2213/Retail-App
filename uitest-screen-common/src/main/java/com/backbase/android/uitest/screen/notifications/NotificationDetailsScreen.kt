package com.backbase.android.uitest.screen.notifications

import android.view.View
import com.backbase.engagementchannels.notifications.R
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher

object NotificationDetailsScreen : Screen<NotificationDetailsScreen>() {

    fun tapOnLowBalance() {
        settingsRecycler.childAt<Item>(BALANCE_INDEX) {
            value.click()
        }
    }

    fun tapOnDebitsAndCredits() {
        settingsRecycler.childAt<Item>(DEBIT_AND_CREDIT_INDEX) {
            value.click()
        }
    }

    fun checkPushChannelForBalanceIsEnabled() {
        settingsRecycler.childAt<Item>(BALANCE_INDEX) {
            value.hasText("Push")
        }
    }

    fun checkIfBalanceWithDebitsAndCreditsSectionsAreDisplayed() {
        settingsRecycler.childAt<Item>(DEBIT_AND_CREDIT_INDEX) {
            isDisplayed()
        }
        settingsRecycler.childAt<Item>(BALANCE_INDEX) {
            isDisplayed()
        }
    }

    fun checkPushChannelIsEnabled() {
        settingsRecycler.childAt<Item>(DEBIT_AND_CREDIT_INDEX) {
            value.hasText("Push")
        }
    }

    private val settingsRecycler: KRecyclerView = KRecyclerView({
        withId(R.id.recycler)
        withSibling { withId(R.id.state_view) }
        isDescendantOfA {
            withId(R.id.notification_settings_list)
        }
    }, itemTypeBuilder = {
        itemType(::Item)
    })

    private class Item(parent: Matcher<View>) : KRecyclerItem<Item>(parent) {
        val value = KTextView(parent) { withId(R.id.accountNotificationSettingsStatusTextView) }
    }

    private const val DEBIT_AND_CREDIT_INDEX = 1
    private const val BALANCE_INDEX = 0
}