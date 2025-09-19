package com.backbase.android.uitest.screen.identity

import com.backbase.android.identity.journey.authentication.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton

object IdentityQrCodeDisplayScreen : Screen<IdentityQrCodeDisplayScreen>() {
    private val qrCodeView = KView { withId(R.id.qr_code_view) }
    private val titleText = KView { withId(R.id.qrcode_title) }
    private val subtitleText = KView { withId(R.id.qrcode_subtitle) }
    private val progressBar =
        KView { withId(R.id.authenticationJourney_start_child_registration_loadingIndicator) }
    private val cancelButton =
        KButton { withId(R.id.authenticationJourney_start_child_registration_screen_close_button) }

    fun isQrCodeVisible() {
        qrCodeView {
            isDisplayed()
        }
    }

    fun areTitleAndSubtitleTextVisible() {
        titleText {
            isDisplayed()
        }
        subtitleText {
            isDisplayed()
        }
    }

    fun waitForDisplay() {
        qrCodeView {
            isDisplayed()
        }
    }

    fun isProgressBarVisible() {
        progressBar {
            isDisplayed()
        }
    }

    fun tapCancelIcon() {
        cancelButton {
            click()
        }
    }
}
