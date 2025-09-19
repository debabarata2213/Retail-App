package com.backbase.android.uitest.screen.cards.request_pin

import com.backbase.android.retail.journey.cardsmanagement.R
import com.backbase.android.uitest.screen.common.waitForView
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import java.util.concurrent.TimeUnit

object RequestPinScreen : Screen<RequestPinScreen>() {
    private val backBtn =
        KTextView { withContentDescription(R.string.cardsManagement_requestpin_requestPinScreen_navigation_back_contentDescription) }
    private val screenTitleTxt =
        KTextView { withText(R.string.cardsManagement_requestpin_requestPinScreen_labels_screenTitle) }
    private val deliveryAddressTitle = KView { withId(R.id.cardsManagementJourney_requestPinScreen_addressTitleTextView) }
    private val deliveryAddressCard = KView { withId(R.id.cardsManagementJourney_requestPinScreen_deliveryAddressCard) }
    private val deliveryTimeTitle = KView { withId(R.id.cardsManagementJourney_requestPinScreen_deliveryTimeTitleTextView) }
    private val deliveryTimeCard = KView { withId(R.id.cardsManagementJourney_replaceCardAddressConfirmationScreen_deliveryTimeCard) }
    private val requestPinBtn = KButton { withId(R.id.cardsManagementJourney_requestPinScreen_requestNewPinButton) }

    fun validateToolbar() {
        backBtn.isDisplayed()
        screenTitleTxt.isDisplayed()
    }

    fun tapRequestPin() {
        requestPinBtn.click()
    }

    fun hasDeliveryAddress() {
        waitForView(
            R.id.cardsManagementJourney_requestPinScreen_requestNewPinButton,
            5,
            TimeUnit.SECONDS
        )
        deliveryAddressTitle.isDisplayed()
        deliveryAddressCard.isDisplayed()
        deliveryTimeTitle.isDisplayed()
        deliveryTimeCard.isDisplayed()
    }
}
