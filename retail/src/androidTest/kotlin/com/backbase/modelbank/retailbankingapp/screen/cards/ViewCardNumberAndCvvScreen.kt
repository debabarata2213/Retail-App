package com.backbase.modelbank.retailbankingapp.screen.cards

import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KTextView
import fr.antelop.sdk.R as AntelopR

object ViewCardNumberAndCvvScreen : Screen<ViewCardNumberAndCvvScreen>() {
    private val closeBtn = KView { withId(AntelopR.id.cardSecureDisplay_act_img_close) }
    private val panNumberTxt = KTextView { withId(AntelopR.id.cardSecureDisplay_act_text_pan) }
    private val expireDateTxt = KTextView { withId(AntelopR.id.cardSecureDisplay_act_text_expiry_date) }
    private val cvvTxt = KTextView { withId(AntelopR.id.cardSecureDisplay_act_text_cvx2) }
    private val copyPanBtn = KView { withId(AntelopR.id.cardSecureDisplay_act_btn_copy_pan) }

    fun tapCloseBtn() {
        try {
            closeBtn.isClickable()
            closeBtn.click()
        } catch (e: Exception) {
            pressBack()
        }
    }

    fun checkViewCardNumberAndCvvScreen() {
        panNumberTxt.isDisplayed()
        expireDateTxt.isDisplayed()
        cvvTxt.isDisplayed()
        copyPanBtn.isClickable()
        closeBtn.isClickable()
    }

    fun tapCopyPanBtn() {
        copyPanBtn.isClickable()
        copyPanBtn.click()
    }
}