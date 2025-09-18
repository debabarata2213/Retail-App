package com.backbase.android.uitest.screen.cards.travel_notice

import com.backbase.android.retail.journey.cardsmanagement.R
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView

fun TravelNoticeReviewScreen(func: TravelNoticeReviewScreen.() -> Unit): TravelNoticeReviewScreen {
    return TravelNoticeReviewScreen().apply(func)
}

class TravelNoticeReviewScreen : TravelNoticeInfoBaseScreen() {

    private val reviewBtn = KButton { withId(R.id.cardsManagementJourney_travelNoticeReviewScreen_button) }
    private val backBtn = KButton { withContentDescription(R.string.cardsManagement_travelNotice_travelNoticeReviewScreen_navigation_back_contentDescription) }
    private val screenTitleTxt = KTextView { withText(R.string.cardsManagement_travelNotice_travelNoticeReviewScreen_labels_screenTitle) }

    fun validateToolbar() {
        backBtn.isDisplayed()
        screenTitleTxt.isDisplayed()
    }

    fun tapOnCreateTravelNotice() {
        reviewBtn {
            isDisplayed()
            isClickable()
            click()
        }
    }
}