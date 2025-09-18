package com.backbase.android.uitest.screen.overlays

import androidx.test.espresso.NoMatchingViewException
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton

object OverlaysScreen : Screen<OverlaysScreen>()  {

    private val overlayDismissBtn = KButton { withContentDescription("Close") }

    fun tapDismissBtnIfDisplayed() {
        if (checkIfOverlayButtonDisplayed()) {
            overlayDismissBtn.click()
        }
    }

    fun checkIfOverlayButtonDisplayed(): Boolean {
        return try {
            overlayDismissBtn.isDisplayed()
            true
        } catch (exception: NoMatchingViewException) {
            false
        }
    }
}