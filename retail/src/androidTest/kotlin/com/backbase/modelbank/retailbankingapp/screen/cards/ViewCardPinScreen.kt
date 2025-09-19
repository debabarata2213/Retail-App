package com.backbase.modelbank.retailbankingapp.screen.cards

import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.screen.Screen
import fr.antelop.sdk.R as AntelopR

object ViewCardPinScreen : Screen<ViewCardPinScreen>() {
    private val closeBtn = KView { withId(AntelopR.id.pinSecureDisplay_act_img_close) }
    private val cardImg = KView { withId(AntelopR.id.pinSecureDisplay_act_image_card) }
    private val infoTxt = KView { withId(AntelopR.id.pinSecureDisplay_act_text_title) }
    private val pinTxt = KView { withId(AntelopR.id.pinSecureDisplay_act_text_pin) }

    fun tapCloseBtn() {
        try {
            closeBtn.isClickable()
            closeBtn.click()
        } catch (e: Exception) {
            pressBack()
        }
    }

    fun checkViewCardPinScreen() {
        closeBtn.isDisplayed()
        cardImg.isDisplayed()
        infoTxt.isDisplayed()
        pinTxt.isDisplayed()
    }
}