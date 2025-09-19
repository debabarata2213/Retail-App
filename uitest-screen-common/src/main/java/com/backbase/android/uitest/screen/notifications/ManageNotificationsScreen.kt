package com.backbase.android.uitest.screen.notifications

import android.view.View
import androidx.annotation.StringRes
import com.backbase.android.uitest.screen.common.KViewsExtension.checkCondition
import com.backbase.engagementchannels.notifications.R
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.switch.KSwitch
import io.github.kakaocup.kakao.switch.SwitchableActions.Direction.LEFT
import io.github.kakaocup.kakao.switch.SwitchableActions.Direction.RIGHT
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher

object ManageNotificationsScreen : Screen<ManageNotificationsScreen>() {

    private val awaitingYourActionLabel = KTextView { withText(R.string.notifications_journey_notification_settings_approvals_group_awaiting_action) }
    private val requestsYouMadeLabel = KTextView { withText(R.string.notifications_journey_notification_settings_approvals_group_requested) }
    private val turnOffTxt = KButton { withText(R.string.notifications_journey_approval_notification_settings_dialog_turn_off_notifications_button_turn_off) }

    fun clickAwaitingYourAction() {
        awaitingYourActionLabel {
            isDisplayed()
            click()
        }
    }

    fun clickRequestsYouMade() {
        requestsYouMadeLabel {
            isDisplayed()
            click()
        }
    }

    fun tapOnFirstAccount() {
        KButton { withIndex(0) { withId(R.id.accountIconView) } }.click()
    }

    fun confirmTurnOffNotifications() {
        if(turnOffTxt.checkCondition { isDisplayed() }) {
            turnOffTxt.click()
        }
    }

    fun setToggleState(item: ToggleItem, expectedState: Boolean) {
        val index = getTogglePositionFor(item.titleRes)
        notificationsList.childAt<Item>(index) {
            if (expectedState) toggle.swipeSwitchThumb(RIGHT) else toggle.swipeSwitchThumb(LEFT)
        }
    }

    fun checkToggleState(item: ToggleItem, expectedState: Boolean) {
        val index = getTogglePositionFor(item.titleRes)
        notificationsList.childAt<Item>(index) {
            if (expectedState) toggle.isChecked() else toggle.isNotChecked()
        }
    }

    private fun getTogglePositionFor(@StringRes itemTitle: Int): Int {
        notificationsList.isDisplayed()
        return notificationsList.getPosition {
            withDescendant { withText(itemTitle) }
        }
    }

    private val notificationsList: KRecyclerView = KRecyclerView({
        withId(R.id.recycler)
        isDescendantOfA {
            withId(R.id.listContainer)
            isDescendantOfA { withId(R.id.approval_list) }
        }
    }, itemTypeBuilder = {
        itemType(::Item)
    })

    private class Item(parent: Matcher<View>) : KRecyclerItem<Item>(parent) {
        val toggle = KSwitch(parent) { withId(R.id.channelSwitch) }
    }

    enum class ToggleItem(@StringRes val titleRes: Int) {
        CONTACTS(R.string.notifications_journey_approval_notification_settings_item_contact),
        PAYMENTS(R.string.notifications_journey_approval_notification_settings_item_payment),
        BATCHES(R.string.notifications_journey_approval_notification_settings_item_batch)
    }
}