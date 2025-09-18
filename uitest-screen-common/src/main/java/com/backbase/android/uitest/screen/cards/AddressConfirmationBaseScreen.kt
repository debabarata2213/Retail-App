package com.backbase.android.uitest.screen.cards

import androidx.annotation.StringRes
import androidx.test.espresso.matcher.ViewMatchers.withId as withIdMatcher
import com.backbase.android.retail.journey.cardsmanagement.R
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matchers.anyOf

open class AddressConfirmationBaseScreen : Screen<AddressConfirmationBaseScreen>() {
    private val deliveryAddressSectionTitleTxt = KTextView { withMatcher(
        anyOf(
            withIdMatcher(R.id.cardsManagementJourney_newCardAddressConfirmationScreen_addressTitleTextView),
            withIdMatcher(R.id.cardsManagementJourney_replaceCardAddressConfirmationScreen_addressTitleTextView),
            withIdMatcher(R.id.cardsManagementJourney_requestPinScreen_addressTitleTextView)
        )
    )}
    private val deliveryTimeSectionTitleTxt = KTextView { withMatcher(
        anyOf(
            withIdMatcher(R.id.cardsManagementJourney_newCardAddressConfirmationScreen_deliveryTimeTitleTextView),
            withIdMatcher(R.id.cardsManagementJourney_replaceCardAddressConfirmationScreen_deliveryTimeTitleTextView),
            withIdMatcher(R.id.cardsManagementJourney_requestPinScreen_deliveryTimeTitleTextView)
        )
    )}
    private val deliveryAddressValueTxt = KTextView { withMatcher(
        anyOf(
            withIdMatcher(R.id.cardsManagementJourney_newCardAddressConfirmationScreen_addressSubtitleTextView),
            withIdMatcher(R.id.cardsManagementJourney_replaceCardAddressConfirmationScreen_addressSubtitleTextView),
            withIdMatcher(R.id.cardsManagementJourney_requestPinScreen_addressTextView)
        )
    )}
    private val deliveryTimeValueTxt = KTextView { withMatcher(
        anyOf(
            withIdMatcher(R.id.cardsManagementJourney_newCardAddressConfirmationScreen_deliveryTimeSubtitleTextView),
            withIdMatcher(R.id.cardsManagementJourney_replaceCardAddressConfirmationScreen_deliveryTimeSubtitleTextView),
            withIdMatcher(R.id.cardsManagementJourney_requestPinScreen_deliveryTimeTextView)
        )
    )}

    protected fun validateDeliveryAddressSection(@StringRes addressTitle: Int) {
        deliveryAddressSectionTitleTxt {
            isDisplayed()
            hasText(addressTitle)
        }
        deliveryAddressValueTxt {
            isDisplayed()
            hasAnyText()
        }
    }

    protected fun validateDeliveryTimeSection(@StringRes deliveryTimeTitle: Int) {
        deliveryTimeSectionTitleTxt {
            isDisplayed()
            hasText(deliveryTimeTitle)
        }
        deliveryTimeValueTxt {
            isDisplayed()
            hasAnyText()
        }
    }
}