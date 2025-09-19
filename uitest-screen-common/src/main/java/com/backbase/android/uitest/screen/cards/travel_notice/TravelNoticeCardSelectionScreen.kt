package com.backbase.android.uitest.screen.cards.travel_notice


import com.backbase.android.retail.journey.cardsmanagement.R
import com.backbase.android.uitest.screen.cards.travel_notice.components.TravelNoticeCardItem
import com.backbase.android.uitest.screen.common.KViewsExtension.checkCondition
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.switch.KSwitch
import io.github.kakaocup.kakao.text.KButton

object TravelNoticeCardSelectionScreen : Screen<TravelNoticeCardSelectionScreen>() {

    private val selectAllCardsSwitch = KSwitch { withId(R.id.cardsManagementJourney_travelNoticeCardSelection_selectAllSwitch) }
    private val cardSelectionReviewBtn = KButton { withId(R.id.cardsManagementJourney_travelNoticeCardSelection_button) }

    fun setSelectAllCardsSwitchTo(checked: Boolean) {
        if (checked && !selectAllCardsSwitch.checkCondition { isChecked() }) {
            selectAllCardsSwitch {
                isDisplayed()
                click()
                isChecked()
            }
        }
        if (checked && !selectAllCardsSwitch.checkCondition { isChecked() }) {
            selectAllCardsSwitch {
                isDisplayed()
                click()
                isNotChecked()
            }
        }
    }

    fun cardItemAtPosition(position: Int, func: TravelNoticeCardItem.() -> Unit): TravelNoticeCardItem {
        return TravelNoticeCardItem(position).apply(func)
    }

    fun tapOnReview() {
        cardSelectionReviewBtn {
            isDisplayed()
            isClickable()
            click()
        }
    }
}