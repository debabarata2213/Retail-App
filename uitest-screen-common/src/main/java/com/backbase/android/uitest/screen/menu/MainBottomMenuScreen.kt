package com.backbase.android.uitest.screen.menu

import android.annotation.SuppressLint
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.matcher.ViewMatchers.hasDescendant
import androidx.test.espresso.matcher.ViewMatchers.isDescendantOfA
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import com.backbase.android.app.R
import com.backbase.android.retail.journey.test.waitForUiThread
import com.backbase.android.uitest.screen.common.waitForView
import io.github.kakaocup.kakao.bottomnav.KBottomNavigationView
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.screen.Screen
import org.hamcrest.CoreMatchers.allOf
import org.hamcrest.CoreMatchers.instanceOf
import java.util.concurrent.TimeUnit

object MainBottomMenuScreen : Screen<MainBottomMenuScreen>() {

    private val menuView = KBottomNavigationView { withId(R.id.bottomNavigationView) }

    fun screenIsDisplayed() {
        waitForView(
            R.id.bottomNavigationView,
            10,
            TimeUnit.SECONDS
        )
        menuView.isDisplayed()
    }

    fun openDashboard() {
        openBottomTab(0)
    }

    @SuppressLint("CheckResult")
    fun checkIfBottomItemWithNameDisplayed(bottomMenuItem: String) {
        onView(
            allOf(
                withId(R.id.bottomNavigationView),
                isDescendantOfA(instanceOf(KBottomNavigationView::class.java)),
                hasDescendant(withText(bottomMenuItem))
            )
        )
    }

    fun checkIfBottomItemWithNameIsSelected(bottomMenuItemName: Int) {
        KView(withId(com.backbase.android.design.R.id.navigation_bar_item_labels_group)) {
            withId(com.backbase.android.design.R.id.navigation_bar_item_small_label_view)
            withText(bottomMenuItemName)
        }.isSelected()
    }

    fun openAccounts(bottomMenuPosition: Int) {
        waitForUiThread()
        openBottomTab(bottomMenuPosition)
    }

    fun openInvesting(bottomMenuPosition: Int) {
        waitForUiThread()
        openBottomTab(bottomMenuPosition)
    }

    fun openPockets() {
        openBottomTab(1)
    }

    fun openCards() {
        openBottomTab(3)
    }

    fun openCards(menuId: Int) {
        openBottomTab(menuId)
    }

    fun openMoreMenu() {
        openBottomTab(4)
    }

    fun openTab(bottomMenuPosition: Int) {
        waitForUiThread()
        openBottomTab(bottomMenuPosition)
    }

    private fun openBottomTab(index: Int) {
        waitForView(
            R.id.bottomNavigationView,
            10,
            TimeUnit.SECONDS
        )
        menuView.setSelectedItem(index)
    }
}