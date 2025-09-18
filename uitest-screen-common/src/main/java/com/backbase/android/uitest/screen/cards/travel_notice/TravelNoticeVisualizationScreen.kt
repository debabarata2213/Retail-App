package com.backbase.android.uitest.screen.cards.travel_notice

import com.backbase.android.retail.journey.cardsmanagement.R
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView

fun TravelNoticeVisualizationScreen(func: TravelNoticeVisualizationScreen.() -> Unit): TravelNoticeVisualizationScreen {
    return TravelNoticeVisualizationScreen().apply(func)
}

class TravelNoticeVisualizationScreen : TravelNoticeInfoBaseScreen() {
    private val editBtn = KButton { withId(R.id.cardsManagementJourney_travelNoticeVisualization_editNoticeAction) }
    private val backBtn = KButton { withContentDescription(R.string.cardsManagement_travelNotice_travelNoticeVisualizationScreen_navigation_back_contentDescription) }
    private val screenTitleTxt = KTextView { withText(R.string.cardsManagement_travelNotice_travelNoticeVisualizationScreen_labels_screenTitle) }

    fun validateToolbar() {
        backBtn.isDisplayed()
        screenTitleTxt.isDisplayed()
    }

    fun tapOnEditTravelNotice() {
        editBtn  {
            isDisplayed()
            isClickable()
            click()
        }
    }

    fun tapBackButton() {
        backBtn {
            isDisplayed()
            isClickable()
            click()
        }
    }
}