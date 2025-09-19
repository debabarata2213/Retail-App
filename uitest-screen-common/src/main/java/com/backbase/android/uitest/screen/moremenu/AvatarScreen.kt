package com.backbase.android.uitest.screen.moremenu

import com.backbase.android.uitest.screen.R
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton

object AvatarScreen: Screen<AvatarScreen>() {

    private val logoutBtn = KButton { withText(R.string.usApp_moreMenu_item_logout_title) }
    private val userProfileBtn = KButton { withText(R.string.usApp_moreMenu_item_profileAndSecurity_title) }
    private val marketingPreferencesBtn = KButton { withText(R.string.usApp_moreMenu_item_marketingPreferences_title) }

    fun openProfileAndSecurity() {
        userProfileBtn.click()
    }

    fun clickLogoutButton() {
        logoutBtn.click()
    }

    fun openMarketingPreferences() {
        marketingPreferencesBtn.click()
    }
}