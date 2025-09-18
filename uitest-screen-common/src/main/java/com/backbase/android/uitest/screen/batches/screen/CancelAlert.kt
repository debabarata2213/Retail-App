package com.backbase.android.uitest.screen.batches.screen

import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton

object CancelAlert : Screen<CancelAlert>() {

    private val okButton = KButton { withId(android.R.id.button1) }

    fun clickOk() {
        okButton.click()
    }
}
