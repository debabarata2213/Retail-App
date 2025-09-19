package com.backbase.modelbank.retailbankingapp.screen.locale_selector

import com.backbase.android.retail.journey.locale_selector.R
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton

object LocaleSelectorScreen : Screen<LocaleSelectorScreen>() {

    private val continueBtn = KButton { withId(R.id.rlsj_selectLocaleScreen_continueButton) }

    internal fun tapOnContinue() {
        continueBtn.click()
    }
}
