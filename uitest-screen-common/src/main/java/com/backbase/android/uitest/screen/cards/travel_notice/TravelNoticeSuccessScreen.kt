package com.backbase.android.uitest.screen.cards.travel_notice

import com.backbase.android.retail.journey.cardsmanagement.R
import com.backbase.android.uitest.screen.cards.CardsSuccessBaseScreen
import io.github.kakaocup.kakao.text.KButton

fun TravelNoticeSuccessScreen(func: TravelNoticeSuccessScreen.() -> Unit): TravelNoticeSuccessScreen {
    return TravelNoticeSuccessScreen().apply(func)
}

class TravelNoticeSuccessScreen : CardsSuccessBaseScreen() {

    private val closeBtn = KButton { withContentDescription(R.string.cardsManagement_travelNotice_travelNoticeSuccessScreen_navigation_close_contentDescription) }

    fun validateTravelNoticeCreatedSuccessScreen() {
        validateSuccessScreen(
            title = R.string.cardsManagement_travelNotice_travelNoticeSuccessScreen_labels_title,
            message = R.string.cardsManagement_travelNotice_travelNoticeSuccessScreen_labels_subtitle
        )
        closeBtn.isDisplayed()
    }

    fun validateTravelNoticeEditedSuccessScreen() {
        validateSuccessScreen(
            title = R.string.cardsManagement_travelNotice_travelNoticeSuccessScreen_labels_edit_title,
            message = R.string.cardsManagement_travelNotice_travelNoticeSuccessScreen_labels_edit_subtitle
        )
        closeBtn.isDisplayed()
    }
}