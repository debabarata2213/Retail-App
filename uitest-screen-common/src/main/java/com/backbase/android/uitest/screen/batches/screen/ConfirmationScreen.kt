package com.backbase.android.uitest.screen.batches.screen

import com.backbase.android.business.journey.batches.R
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton

object ConfirmationScreen : Screen<ConfirmationScreen>() {

    private val doneButton = KButton { withId(R.id.doneButton) }

    fun clickDone() {
        doneButton.isDisplayed()
        doneButton.click()
    }
}