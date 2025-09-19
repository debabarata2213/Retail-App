package com.backbase.android.uitest.screen.moremenu

import com.backbase.android.retail.journey.more.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton

object MoreMenuScreen : Screen<MoreMenuScreen>() {

    private val moreMenuList = KView { withId(R.id.menu_section_list) }

    private val workspaceSwitcher = KButton { withId(R.id.workspaceSwitcher) }

    fun checkIfScreenIsDisplayed() {
        moreMenuList.isDisplayed()
    }

    fun tapOnSwitchWorkspace() {
        checkIfScreenIsDisplayed()
        workspaceSwitcher.click()
    }
}
