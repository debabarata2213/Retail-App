package com.backbase.android.uitest.screen.settings

import com.backbase.android.uitest.screen.R
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton

object SettingsScreen : Screen<SettingsScreen>() {

    private val personalInformationBtn = KButton { withContentDescription(R.string.usApp_moreMenu_item_settings_userprofile_title) }
    private val changePasswordBtn = KButton { withContentDescription(R.string.usApp_moreMenu_item_settings_password_title) }
    private val changePasscodeBtn = KButton { withContentDescription(R.string.usApp_moreMenu_item_settings_passcode_title) }
    private val enableBiometricsBtn = KButton { withContentDescription(R.string.usApp_moreMenu_item_settings_biometrics_title) }

    fun openUserProfile() {
        personalInformationBtn.click()
    }

    fun openChangePassword() {
        changePasswordBtn.click()
    }

    fun openChangePasscode() {
        changePasscodeBtn.click()
    }

    fun hasChangePassword() {
        changePasswordBtn.isDisplayed()
    }

    fun hasBiometricToggle() {
        enableBiometricsBtn.isDisplayed()
    }
}