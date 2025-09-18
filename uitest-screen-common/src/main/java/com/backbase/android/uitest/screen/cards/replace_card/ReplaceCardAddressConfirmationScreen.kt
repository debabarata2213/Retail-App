package com.backbase.android.uitest.screen.cards.replace_card

import android.view.View
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.test.espresso.matcher.ViewMatchers.withId
import com.backbase.android.retail.journey.cardsmanagement.R
import com.backbase.android.uitest.screen.cards.AddressConfirmationBaseScreen
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.image.KImageView
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher

fun ReplaceCardAddressConfirmationScreen(func: ReplaceCardAddressConfirmationScreen.() -> Unit): ReplaceCardAddressConfirmationScreen {
    return ReplaceCardAddressConfirmationScreen().apply(func)
}

class ReplaceCardAddressConfirmationScreen : AddressConfirmationBaseScreen() {

    private val orderNewCardBtn = KButton { withId(R.id.cardsManagementJourney_replaceCardAddressConfirmationScreen_orderNewCardButton) }
    private val deliveryFeeSectionTitleTxt = KTextView { withId(R.id.cardsManagementJourney_replaceCardAddressConfirmationScreen_replacementFeeTitleTextView) }
    private val deliveryFeeValueTxt = KTextView { withId(R.id.cardsManagementJourney_replaceCardAddressConfirmationScreen_replacementFeeSubtitleTextView) }
    private val inlineAlertViewMatcher: Matcher<View> = withId(R.id.cardsManagementJourney_replaceCardAddressConfirmationScreen_deactivationCardInfo)
    private val inlineAlertView = KView(inlineAlertViewMatcher) { isInstanceOf(ConstraintLayout::class.java) }
    private val inlineAlertTitleTxt = KTextView(inlineAlertViewMatcher) { withId(R.id.titleView) }
    private val inlineAlertMessageTxt =  KTextView(inlineAlertViewMatcher) { withId(R.id.subtitleView) }
    private val inlineAlertDismissBtn =  KButton(inlineAlertViewMatcher) { withId(R.id.dismissIconView) }
    private val inlineAlertIconImg =  KImageView(inlineAlertViewMatcher) { withId(R.id.alertIconView) }

    fun validateDeliveryDetails() {
        validateDeliveryAddressSection(R.string.cardsManagement_replacecard_addressconfirmation_deliveryaddress_labels_title)
        validateDeliveryTimeSection(R.string.cardsManagement_replacecard_addressconfirmation_deliverytime_labels_title)
        deliveryFeeSectionTitleTxt {
            isDisplayed()
            hasText(R.string.cardsManagement_replacecard_addressconfirmation_replacementfee_labels_title)
        }
        deliveryFeeValueTxt {
            isDisplayed()
            hasAnyText()
        }
    }

    fun validateReplaceCardAlert() {
        inlineAlertView.isDisplayed()
        inlineAlertTitleTxt.isDisplayed()
        inlineAlertMessageTxt.isDisplayed()
        inlineAlertDismissBtn.isNotDisplayed()
        inlineAlertIconImg.isDisplayed()
        inlineAlertTitleTxt.hasText(R.string.cardsManagement_replacecard_addressconfirmation_cancelledcard_title)
        inlineAlertMessageTxt.hasText(R.string.cardsManagement_replacecard_addressconfirmation_cancelledcard_subtitle)
    }

    fun tapOnReplaceCard() {
        orderNewCardBtn.isDisplayed()
        orderNewCardBtn.click()
    }
}