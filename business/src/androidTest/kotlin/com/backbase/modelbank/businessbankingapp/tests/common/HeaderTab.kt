package com.backbase.modelbank.businessbankingapp.tests.common

import androidx.annotation.IdRes
import androidx.annotation.StringRes
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.matcher.ViewMatchers.isDescendantOfA
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import com.backbase.android.uitest.screen.common.waitForView
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton
import com.google.android.material.textview.MaterialTextView
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.screen.Screen
import org.hamcrest.CoreMatchers.allOf
import org.hamcrest.Matchers
import java.util.concurrent.TimeUnit
import com.backbase.android.journey.dashboard.R as dashboardR

object HeaderTab : Screen<HeaderTab>() {

    private val tabLayout = KView { withId(dashboardR.id.tab_layout) }
    private val avatarIcon = KView {
        isInstanceOf(MaterialTextView::class.java)
        withId(dashboardR.id.avatar)
    }
    private val notificationBellIcon = KView { withId(dashboardR.id.notification_bell_icon)}

    fun tapOnHeaderTabWithText(@StringRes stringId: Int) {
        waitForTabLayout()
        onView(
            allOf(
                isDescendantOfA(withId(dashboardR.id.tab_layout)),
                withText(stringId)
            )
        ).perform(ViewActions.doubleClick())
    }

    fun tapOnAvatar() {
        waitForTabLayout()
        avatarIcon.click()
    }

    fun tapOnNotificationBell() {
        notificationBellIcon {
            isDisplayed()
            click()
        }
    }

    fun tapOnFabWithId(@IdRes id: Int) {
        waitForView(
            id,
            TIMEOUT,
            TimeUnit.SECONDS
        )
        onView(
            allOf(
                Matchers.instanceOf(ExtendedFloatingActionButton::class.java),
                withId(id)
            )
        ).perform(click())
    }

    private fun waitForTabLayout() {
        waitForView(
            dashboardR.id.tab_layout,
            TIMEOUT,
            TimeUnit.SECONDS
        )
        tabLayout.isDisplayed()
    }

    private const val TIMEOUT = 5
}