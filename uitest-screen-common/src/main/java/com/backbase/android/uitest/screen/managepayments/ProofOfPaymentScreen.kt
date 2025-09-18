package com.backbase.android.uitest.screen.managepayments

import android.content.Intent.ACTION_CHOOSER
import android.content.Intent.ACTION_SEND
import android.content.Intent.EXTRA_STREAM
import androidx.test.espresso.intent.Intents.intended
import androidx.test.espresso.intent.matcher.IntentMatchers.hasAction
import androidx.test.espresso.intent.matcher.IntentMatchers.hasExtraWithKey
import androidx.test.espresso.intent.matcher.IntentMatchers.hasType
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.uiautomator.UiDevice
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.text.KButton
import com.backbase.android.business.journey.managepayments.R
import org.hamcrest.CoreMatchers.anyOf

object ProofOfPaymentScreen : Screen<ProofOfPaymentScreen>() {

    private val pdfViewer = KView { withId(R.id.pdfViewer) }
    private val shareButton = KButton { withId(R.id.sharePDF) }

    fun hasShareButton() {
        shareButton.isDisplayed()
    }

    fun hasPdfViewer() {
        pdfViewer.isDisplayed()
    }

    fun clickShareButton() {
        shareButton.click()
    }

    fun hasSharePopup() {
        intended(
            anyOf(
                hasType("application/pdf"),
                hasAction(ACTION_SEND),
                hasAction(ACTION_CHOOSER),
                hasExtraWithKey(EXTRA_STREAM)
            )
        )
    }

    fun exitShare() {
        val uiDevice = UiDevice.getInstance(InstrumentationRegistry.getInstrumentation())
        uiDevice.pressBack()
    }
}
