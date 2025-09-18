package com.backbase.android.uitest.screen.cards.spending_limits

import com.backbase.android.retail.journey.cardsmanagement.R
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView

object SpendingLimitsSelectOptionScreen : Screen<SpendingLimitsSelectOptionScreen>() {

    private val subtitleTxt = KTextView { withText(R.string.cardsManagement_spendingLimitsSelectLimitOption_labels_spendingLimitOptionsDescription) }
    private val screenTitleTxt = KTextView { withText(R.string.cardsManagement_spendingLimitsSelectLimitOption_labels_title) }
    private val backBtn = KButton { withContentDescription(R.string.cardsManagement_spendingLimitsSelectLimitOption_navigation_back_contentDescription) }
    private val atmLimitOptionBtn = KTextView { withText(R.string.cardsManagement_spendingLimitsSelectLimitOption_labels_options_atmTitle) }
    private val atmLimitOptionDescriptionTxt = KTextView { withText(R.string.cardsManagement_spendingLimitsSelectLimitOption_labels_options_atmSubtitle) }
    private val onlinePaymentsLimitOptionBtn = KTextView { withText(R.string.cardsManagement_spendingLimitsSelectLimitOption_labels_options_onlineTitle) }
    private val onlinePaymentsLimitOptionDescriptionTxt = KTextView { withText(R.string.cardsManagement_spendingLimitsSelectLimitOption_labels_options_onlineSubtitle) }

    fun validateDefaultLimitOptions() {
        atmLimitOptionBtn.isDisplayed()
        atmLimitOptionDescriptionTxt.isDisplayed()
        onlinePaymentsLimitOptionBtn.isDisplayed()
        onlinePaymentsLimitOptionDescriptionTxt.isDisplayed()
    }

    fun validateSpendingLimitsSelectOptionScreen() {
        screenTitleTxt.isDisplayed()
        backBtn.isDisplayed()
        subtitleTxt.isDisplayed()
    }
    fun tapOnAtmLimitType() {
        atmLimitOptionBtn {
            isDisplayed()
            click()
        }
    }
}