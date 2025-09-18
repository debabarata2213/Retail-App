package com.backbase.android.uitest.screen.cards.card_details

import android.content.res.Resources
import android.view.View
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.platform.app.InstrumentationRegistry.getInstrumentation
import androidx.viewpager2.widget.ViewPager2
import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.common.getText
import com.backbase.android.uitest.screen.common.setChecked
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.pager2.KViewPager2
import io.github.kakaocup.kakao.pager2.KViewPagerItem
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.toolbar.KToolbar
import org.hamcrest.Matcher
import com.backbase.android.retail.journey.cardsmanagement.R
import com.backbase.android.uitest.screen.common.KViewsExtension.checkCondition
import io.github.kakaocup.kakao.image.KImageView
import io.github.kakaocup.kakao.switch.KSwitch
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.MatcherAssert.assertThat

object CardDetailsScreen : Screen<CardDetailsScreen>() {

    private val resources: Resources = getInstrumentation().targetContext.resources

    private val titleTxt = KToolbar { withContentDescription(R.string.cardsManagement_details_labels_title) }
    private val inlineAlertViewMatcher: Matcher<View> = withId(R.id.cardsManagementJourney_cardDetailsScreen_additionalInfoInlineAlert)
    private val inlineAlertView = KView(inlineAlertViewMatcher) { isInstanceOf(ConstraintLayout::class.java)}
    private val inlineAlertTitleTxt = KTextView(inlineAlertViewMatcher) { withId(R.id.titleView) }
    private val inlineAlertMessageTxt =  KTextView(inlineAlertViewMatcher) { withId(R.id.subtitleView) }
    private val inlineAlertDismissBtn =  KButton(inlineAlertViewMatcher) { withId(R.id.dismissIconView) }
    private val inlineAlertIconImg =  KImageView(inlineAlertViewMatcher) { withId(R.id.alertIconView) }
    // Lock card
    private val lockCardSwitch = KSwitch { withId(R.id.card_management_journey_cardLock_switch) }
    private val lockCardOptionTxt = KTextView { withText(R.string.cardsManagement_details_lockUnlockView_labels_title) }
    private val lockCardOptionDescriptionTxt = KTextView { withText(R.string.cardsManagement_details_lockUnlockView_labels_subtitle) }

    private val changePinBtn = KTextView { withText(R.string.cardsManagement_details_changePinView_labels_title) }
    // Replace card
    private val replaceCardBtn = KButton { withText(R.string.cardsManagement_details_replaceCardView_labels_title) }
    private val replaceCardOptionDescriptionTxt = KTextView { withText(R.string.cardsManagement_details_replaceCardView_labels_subtitle) }

    private val requestPinBtn = KButton { withText(R.string.cardsManagement_details_requestPinView_labels_title) }
    // Activate card
    private val activationPendingAlertActiveNowBtn = KButton(inlineAlertViewMatcher) { withText(R.string.cardsManagement_details_alert_inactiveCard_labels_link) }
    // Spending limits
    private val spendingLimitsBtn = KButton { withText(R.string.cardsManagement_details_spendingLimitOption_labels_title) }
    private val spendingLimitsOptionDescriptionTxt = KTextView { withText(R.string.cardsManagement_details_spendingLimitOption_labels_subtitle) }
    // Travel notice
    private val travelNoticeBtn = KButton { withText(R.string.cardsManagement_details_travelNotice_labels_title) }
    private val travelNoticeOptionDescriptionTxt = KTextView { withText(R.string.cardsManagement_details_travelNotice_labels_subtitle) }
    // Cancel card
    private val cancelCardBtn = KButton { withText(R.string.cardsManagement_details_cancelCardView_labels_title) }
    private val cancelCardOptionDescriptionTxt = KTextView { withText(R.string.cardsManagement_details_cancelCardView_labels_subtitle) }
    private val cancelCardDialogSubtitleTxt = KTextView { withText(R.string.cardsManagement_details_cancelCardView_warningDialog_labels_subtitle) }
    private val cancelCardDialogKeepItBtn = KButton { withText(R.string.cardsManagement_details_cancelCardView_warningDialog_button_negative) }
    private val cancelCardDialogCancelCardBtn = KButton { withText(R.string.cardsManagement_details_cancelCardView_warningDialog_button_positive) }

    private val newCardBtn = KButton { withId(R.id.cardsManagementJourney_cardDetailsScreen_newCardButton) }
    private val addToWalletBtn = KView { withId(R.id.cardsManagementJourney_cardDetailsScreen_googlePayButton) }
    private val addedToWalletIndicatorTxt = KView { withId(R.id.cardsManagementJourney_cardDetailsScreen_addedToWalletIndicator) }
    private val addToWalletConfirmationBtn = KView { withId(R.id.add) }
    private val viewCardDetailsBtn = KView {
        withParent { withId( R.id.cardsManagementJourney_cardDetailsScreen_quickActionButtonGroup) }
        withContentDescription(R.string.cardsManagement_details_cardQuickOptions_viewCardDetails_labels_title)
    }
    private val viewCardNumberAndCvvBtn = KTextView {
        withText(R.string.cardsManagement_details_cardQuickOptions_viewCardNumberAndCVV_labels_title)
    }
    private val viewCardPinBtn = KTextView {
        withText(R.string.cardsManagement_details_cardQuickOptions_viewCardPIN_labels_title)
    }
    private val backBtn = KView { withContentDescription(R.string.cardsManagement_details_navigation_back_contentDescription) }
    private val cardsPagerView = KViewPager2({ withId(R.id.cardsManagementJourney_cardDetailsScreen_viewPager ) }, itemTypeBuilder = {
        itemType(::CardItem)
    })

    private class CardItem(parent: Matcher<View>) : KViewPagerItem<CardItem>(parent) {
        private val paymentCardTypeTxt = KTextView(parent) { withId(R.id.card_type_text_view) }
        private val paymentCardLockedStatusTxt = KTextView(parent) { withId(R.id.payment_card_disabled_text_view)  }
        private val paymentCardPanTxt = KTextView(parent) { withId(R.id.card_pan_text_view) }
        private val paymentCardVirtualTagTxt = KTextView(parent) { withId(R.id.virtual_tag_text_view) }
        private val paymentCardImg = KImageView(parent) { withId(R.id.background_image_view) }
        private val paymentCardCardholderNameTxt = KSwitch(parent) { withId(R.id.card_holder_text_view) }
        private val paymentCardExpiryDateTxt = KSwitch(parent) { withId(R.id.card_expiry_text_view) }

        fun getCardType(): String {
            return paymentCardTypeTxt.view.interaction.getText().lowercase()
        }
        fun getLockedStatus(): String {
            return paymentCardLockedStatusTxt.view.interaction.getText().lowercase()
        }
        fun getCardLast4Digits(): String {
            return paymentCardPanTxt.view.interaction.getText().split(" ")[3]
        }
        fun getVirtualTag(): String {
            if (paymentCardVirtualTagTxt.checkCondition { isDisplayed() }) {
                return paymentCardVirtualTagTxt.view.interaction.getText()
            }
            return ""
        }
        fun validateCardView() {
            paymentCardImg.isDisplayed()
            paymentCardTypeTxt {
                isDisplayed()
                hasAnyText()
            }
            paymentCardPanTxt {
                isDisplayed()
                hasAnyText()
            }
            paymentCardCardholderNameTxt {
                isDisplayed()
                hasAnyText()
            }
            paymentCardExpiryDateTxt {
                isDisplayed()
                hasAnyText()
            }
        }
    }

    private fun getCurrentCardIdx(): Int {
        var currentPageIndex = -1
        cardsPagerView.view.interaction.check { view, _ ->
            currentPageIndex = (view as ViewPager2).currentItem
        }
        return currentPageIndex
    }

    private fun switchToCard(predicate: (position: Int) -> Boolean): Boolean {
        waitForLoading()
        val cardsCount = cardsPagerView.getSize()
        cardsPagerView.scrollToStart()
        for (i in 0..< cardsCount) {
            cardsPagerView.scrollTo(i)
            if(predicate(i)) {
                return true
            }
        }
        cardsPagerView.scrollToStart()
        return false
    }

    fun getCardsCount(): Int {
        return cardsPagerView.getSize()
    }

    fun getCurrentCardLockedStatus(): String {
        val currentPageIndex = getCurrentCardIdx()
        var lockedStatus = TestData.CardStatus.ACTIVE
        cardsPagerView.childAt<CardItem>(currentPageIndex) {
            if (getLockedStatus() != "") {
                lockedStatus = getLockedStatus()
            }
        }
        return lockedStatus
    }

    fun getCurrentCardLast4Digits(): String {
        val currentPageIndex = getCurrentCardIdx()
        var cardNumber = ""
        cardsPagerView.childAt<CardItem>(currentPageIndex) {
            cardNumber = getCardLast4Digits()
        }
        return cardNumber
    }

    fun getCurrentCardType(): String {
        val currentPageIndex = getCurrentCardIdx()
        var cardType = ""
        cardsPagerView.childAt<CardItem>(currentPageIndex) {
            cardType = getCardType()
        }
        return cardType
    }

    fun checkCardOptionsForActiveCard() {
        val currentPageIndex = getCurrentCardIdx()
        var virtualTag = ""
        cardsPagerView.childAt<CardItem>(currentPageIndex) {
            virtualTag = getVirtualTag()
        }
        lockCardSwitch.isDisplayed()
        lockCardOptionTxt.isDisplayed()
        lockCardOptionDescriptionTxt.isDisplayed()
        if (virtualTag != TestData.CardInfo.VIRTUAL) {
            replaceCardBtn {
                scrollTo()
                isDisplayed()
            }
        }
        if (getCurrentCardType() == TestData.CardType.CREDIT) {
            requestPinBtn {
                scrollTo()
                isDisplayed()
            }
        } else {
            changePinBtn {
                scrollTo()
                isDisplayed()
            }
        }
        spendingLimitsBtn {
            scrollTo()
            isDisplayed()
        }
        travelNoticeBtn {
            scrollTo()
            isDisplayed()
        }
        cancelCardBtn {
            scrollTo()
            isDisplayed()
        }
    }

    fun checkCurrentCardView() {
        val currentPageIndex = getCurrentCardIdx()
        cardsPagerView.childAt<CardItem>(currentPageIndex) {
            validateCardView()
        }
    }

    fun validateCurrentCardVirtualTag(tagText: String) {
        val currentPageIndex = getCurrentCardIdx()
        var virtualTag = ""
        cardsPagerView.childAt<CardItem>(currentPageIndex) {
            virtualTag = getVirtualTag()
        }
        assertThat("The current card virtual tag text is not equal to $tagText (found tag text is $virtualTag)",
            virtualTag == tagText)
    }

    fun validateCurrentCardNumber(cardNumber: String) {
        val currentPageIndex = getCurrentCardIdx()
        var number = ""
        cardsPagerView.childAt<CardItem>(currentPageIndex) {
            number = getCardLast4Digits()
        }
        assertThat("The current card number is not equal to $cardNumber (found card has number - $number)",
            number == cardNumber)
    }

    fun switchToCardWithType(cardType: String): Boolean {
        val cardTypePredicate = { position: Int ->
            var currentCardType = ""
            var lockedStatus = ""
            var isFound = false
            cardsPagerView.childAt<CardItem>(position) {
                currentCardType = getCardType()
                lockedStatus = getLockedStatus()
            }
            if (cardType == currentCardType && lockedStatus != TestData.CardStatus.CANCELLED && lockedStatus != TestData.CardStatus.BLOCKED) {
                isFound = true
            }
            isFound
        }
        val (_, position) = switchToActiveCard()
        if (cardTypePredicate(position)) {
            return true
        }
        return switchToCard(cardTypePredicate)
    }

    fun switchToPhysicalCard(): Boolean {
        val physicalCardPredicate = { position: Int ->
            var isVirtual = false
            cardsPagerView.childAt<CardItem>(position) {
                isVirtual = getVirtualTag() != TestData.CardInfo.VIRTUAL
            }
            isVirtual
        }
        val (_, position) = switchToActiveCard()
        if (physicalCardPredicate(position)) {
            return true
        }
        return switchToCard(physicalCardPredicate)
    }

    fun switchToCardWithStatus(status: String): Boolean {
        val inactiveCardPredicate = { position: Int ->
            var lockedStatus = ""
            cardsPagerView.childAt<CardItem>(position) {
                lockedStatus = getLockedStatus()
            }
            lockedStatus == status
        }
        return switchToCard(inactiveCardPredicate)
    }

    fun checkIfCardExist(cardNumber: String): Boolean {
        val cardNumberPredicate = { position: Int ->
            var currentCardNumber = ""
            var isFound = false
            cardsPagerView.childAt<CardItem>(position) {
                currentCardNumber = getCardLast4Digits()
            }
            if (cardNumber == currentCardNumber) {
                isFound = true
            }
            isFound
        }
        return switchToCard(cardNumberPredicate)
    }

    fun validateCardExists(cardNumber: String, isExist: Boolean) {
        val cardExists = checkIfCardExist(cardNumber)
        assertThat("The presence of the card with $cardNumber in the cards carousel should be $isExist, but found $cardExists",
            cardExists == isExist)
    }

    fun validateCurrentCardPosition(position: Int) {
        val currentCardIndex = getCurrentCardIdx()
        assertThat("The current card position in the card carousel is not equal to $position (found position is $currentCardIndex)",
            currentCardIndex == position)
    }

    fun switchToActiveCard(): Pair<String, Int> {
        var currentCardType = ""
        var currentCardIdx = 0
        val activeCardPredicate = { position: Int ->
            var lockedStatus = ""
            var isFound = false
            cardsPagerView.childAt<CardItem>(position) {
                lockedStatus = getLockedStatus()
            }
            if (lockedStatus != TestData.CardStatus.INACTIVE && lockedStatus != TestData.CardStatus.CANCELLED && lockedStatus != TestData.CardStatus.BLOCKED) {
                isFound = true
            }
            isFound
        }
        switchToCard(activeCardPredicate)
        currentCardIdx = getCurrentCardIdx()
        cardsPagerView.childAt<CardItem>(currentCardIdx) {
            currentCardType = getCardType()
        }
        return Pair(currentCardType, currentCardIdx)
    }

    fun hasTitle() {
        titleTxt.isDisplayed()
    }

    fun waitForLoading() {
        newCardBtn.isDisplayed()
    }

    fun tapBackButton() {
        backBtn.isDisplayed()
        backBtn.click()
    }

    fun setLockUnlockCardSwitchTo(checked: Boolean) {
        lockCardSwitch.isDisplayed()
        lockCardOptionTxt.isDisplayed()
        lockCardOptionDescriptionTxt.isDisplayed()
        if (checked) {
            lockCardSwitch {
                view.interaction.perform(setChecked(checked))
                isChecked()
            }
            inlineAlertView.isDisplayed()
        }
        if (!checked) {
            lockCardSwitch {
                view.interaction.perform(setChecked(checked))
                isNotChecked()
            }
            inlineAlertView.isNotDisplayed()
        }
    }

    fun validateCardLockedAlert() {
        inlineAlertTitleTxt.isDisplayed()
        inlineAlertMessageTxt.isDisplayed()
        inlineAlertDismissBtn.isDisplayed()
        inlineAlertIconImg.isDisplayed()
        inlineAlertTitleTxt.hasText(R.string.cardsManagement_details_alert_lockedCard_labels_title)
        inlineAlertMessageTxt.hasText(R.string.cardsManagement_details_alert_lockedCard_labels_subtitle)
    }

    fun validateInactiveCardAlert() {
        inlineAlertTitleTxt.isDisplayed()
        inlineAlertMessageTxt.isDisplayed()
        inlineAlertDismissBtn.isNotDisplayed()
        inlineAlertIconImg.isDisplayed()
        inlineAlertTitleTxt.hasText(R.string.cardsManagement_details_alert_inactiveCard_labels_title)
        inlineAlertMessageTxt.hasText(R.string.cardsManagement_details_alert_inactiveCard_labels_subtitle)
        activationPendingAlertActiveNowBtn.isDisplayed()
    }

    fun validateInlineAlertIsNotDisplayed() {
        inlineAlertView.isNotDisplayed()
    }


    fun validateCardStatus(status: String) {
        val currentCardStatus = getCurrentCardLockedStatus()
        assertThat("The card status should be $status, but found $currentCardStatus",
            currentCardStatus == status)
    }

    fun tapChangePin() {
        changePinBtn.scrollTo()
        changePinBtn.click()
    }

    fun tapOnNewCardProductButton() {
        newCardBtn.isDisplayed()
        newCardBtn.click()
    }

    fun tapRequestPin() {
        requestPinBtn.scrollTo()
        requestPinBtn.click()
    }

    fun tapReplaceCard() {
        replaceCardOptionDescriptionTxt.isDisplayed()
        replaceCardBtn {
            scrollTo()
            isDisplayed()
            click()
        }
    }

    fun tapActivateCard() {
        activationPendingAlertActiveNowBtn {
            isDisplayed()
            click()
        }
    }

    fun tapCardSpendingLimits() {
        spendingLimitsOptionDescriptionTxt {
            scrollTo()
            isDisplayed()
        }
        spendingLimitsBtn {
            isDisplayed()
            click()
        }
    }

    fun tapOnTravelNoticeOption() {
        travelNoticeBtn.scrollTo()
        travelNoticeOptionDescriptionTxt.isDisplayed()
        travelNoticeBtn {
            isDisplayed()
            click()
        }
    }

    fun checkIfCardScreenDisplayed() {
        if(isActivateCardButtonIsDisplayed()) {
            activationPendingAlertActiveNowBtn.isDisplayed()
        } else {
            replaceCardBtn.isDisplayed()
        }
    }

    fun isActivateCardButtonIsDisplayed(): Boolean {
        return activationPendingAlertActiveNowBtn.checkCondition { isDisplayed() }
    }

    fun validateThatAddToWalletButtonIsVisible() {
        addToWalletBtn.isDisplayed()
    }

    fun validateThatAddToWalletButtonIsNotVisible() {
        addToWalletBtn.isNotDisplayed()
    }

    fun tapOnAddToWalletButton() {
        addToWalletBtn {
            isDisplayed()
            click()
        }
    }

    fun tapOnAddToWalletConfirmationButton() {
        addToWalletConfirmationBtn.click()
    }

    fun validateAddedToWalletTextIsVisible() {
        addedToWalletIndicatorTxt.isDisplayed()
    }

    fun checkCardDetailsQuickActionIsDisplayed() {
        viewCardDetailsBtn.isDisplayed()
    }

    fun tapCardDetailsQuickAction() {
        viewCardDetailsBtn {
            isDisplayed()
            click()
        }
        viewCardNumberAndCvvBtn.isDisplayed()
        viewCardPinBtn.isDisplayed()
    }

    fun tapViewCardNumberAndCvv() {
        viewCardNumberAndCvvBtn {
            isDisplayed()
            click()
        }
    }

    fun tapViewCardPin() {
        viewCardPinBtn {
            isDisplayed()
            click()
        }
    }

    fun tapCancelCard() {
        cancelCardBtn.scrollTo()
        cancelCardOptionDescriptionTxt.isDisplayed()
        cancelCardBtn {
            isDisplayed()
            click()
        }
    }

    fun validateCancelCardDialog(cardBrand: String, cardType: String, cardNumber: String) {
        val cancelCardDialogTitleTextValue = resources.getString(
            R.string.cardsManagement_details_cancelCardView_warningDialog_labels_title,
            cardBrand,
            cardType,
            cardNumber
        )
        val cancelCardDialogTitleText = KTextView {
            withText(cancelCardDialogTitleTextValue)
        }
        cancelCardDialogTitleText.isDisplayed()
        cancelCardDialogSubtitleTxt.isDisplayed()
        cancelCardDialogKeepItBtn.isDisplayed()
        cancelCardDialogCancelCardBtn.isDisplayed()
    }

    fun tapCancelCardInCancelCardDialog() {
        cancelCardDialogCancelCardBtn {
            isDisplayed()
            isClickable()
            click()
        }
    }
}
