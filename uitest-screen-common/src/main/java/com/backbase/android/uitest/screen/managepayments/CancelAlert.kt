package com.backbase.android.uitest.screen.managepayments

import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton

object CancelAlert : Screen<CancelAlert>() {

    private val okButton = KButton { withId(android.R.id.button1) }
    private val notNowButton = KButton { withId(android.R.id.button2) }

    fun clickConfirm() {
        okButton.click()
    }

    fun clickNotNow() {
        notNowButton.click()
    }
}
