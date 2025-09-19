package com.backbase.android.uitest.screen.notifications

import android.view.View
import com.backbase.android.uitest.screen.common.getText
import com.backbase.engagementchannels.notifications.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher

object NotificationsScreen : Screen<NotificationsScreen>() {

    private val deleteBtn = KButton { withId(R.id.notification_delete) }
    private val settingsButton = KButton { withId(R.id.menu_notifications_settings) }
    private val markAllAsReadButton = KButton { withId(R.id.menu_notifications_mark_all_read) }

    fun checkSettingsButtonIsDisplayed() {
        settingsButton.isDisplayed()
    }

    fun checkMarkAllAsReadButtonIsDisplayed() {
        markAllAsReadButton.isDisplayed()
    }

    fun checkNotificationListIsDisplayed() {
        notificationsList.isDisplayed()
    }

    fun checkNotificationsAreRead() {
        for (i in 0 .. notificationsList.getSize()) {
            notificationsList.scrollTo(i)
            notificationsList.childAt<Notification>(i) {
                unreadIcon.isNotDisplayed()
            }
        }
    }

    fun checkPreviewTextForFirstNotificationHasNoValue(
        expectedText: String,
        secondNotificationTextIsSame: Boolean,
        notificationsCount: Int
    ) {
        if(secondNotificationTextIsSame)
            assert(notificationsCount > notificationsList.getSize(),
                { "Notification has not been deleted" })
        else {
            notificationsList.childAt<Notification>(0) {
                previewText.hasNoText(expectedText)
            }
        }
    }

    fun tapMarkAllAsReadButton() {
        markAllAsReadButton.click()
    }

    fun tapNotificationSettings() {
        settingsButton.click()
    }

    fun deleteFirstNotification() {
        if(notificationsList.getSize()>0) {
            notificationsList.childAt<Notification>(0) {
                title.longClick()
            }
            tapOnDeleteButton()
        }
    }

    fun getFirstNotificationTitle(): String {
        var notificationTitle = ""
        notificationsList.childAt<Notification>(0) {
            notificationTitle = previewText.view.interaction.getText()
        }
        return notificationTitle
    }

    fun getNotificationsCount(): Int {
        return notificationsList.getSize()
    }

    fun checkIfSecondNotificationTitleIsSame(expectedText: String): Boolean {
        var secondNotificationTitle = ""
        notificationsList.childAt<Notification>(1) {
            secondNotificationTitle = previewText.view.interaction.getText()
        }
        if (secondNotificationTitle.equals(expectedText))
            return true
        else
            return false
    }

    private fun tapOnDeleteButton() {
        deleteBtn.click()
    }

    private val notificationsList: KRecyclerView = KRecyclerView({
        withId(R.id.recycler)
        isDescendantOfA {
            withId(R.id.listContainer)
        }
    }, itemTypeBuilder = {
        itemType(NotificationsScreen::Notification)
    })

    private class Notification(parent: Matcher<View>) : KRecyclerItem<Notification>(parent) {
        val title = KTextView(parent) { withId(R.id.titleText) }
        val previewText = KTextView(parent) { withId(R.id.previewText) }
        val unreadIcon = KView(parent) { withId(R.id.unreadIconView) }
    }
}