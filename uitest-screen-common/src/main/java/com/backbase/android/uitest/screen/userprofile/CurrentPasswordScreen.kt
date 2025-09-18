package com.backbase.android.uitest.screen.userprofile

import com.backbase.android.identity.journey.userprofile.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.edit.KEditText
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton

object CurrentPasswordScreen : Screen<CurrentPasswordScreen>() {

    fun checkIfChangePasswordIsDisplayed() {
        KView { withId(R.string.identity_userprofile_enterpassword_title)}.isDisplayed()
    }

    fun typeCurrentPassword(password: String) {
        KEditText { withId(R.id.password_input_edit_text_view) }.typeText(password)
    }

    fun continueFlow() {
        //hideKeyboard()
        KButton { withId(R.id.identity_currentPasswordScreen_submitButton) }.click()
    }
}