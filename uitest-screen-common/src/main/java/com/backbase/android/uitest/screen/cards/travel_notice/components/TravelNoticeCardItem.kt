package com.backbase.android.uitest.screen.cards.travel_notice.components

import android.view.View
import androidx.test.espresso.matcher.ViewMatchers
import com.backbase.android.retail.journey.cardsmanagement.R
import com.backbase.android.uitest.screen.common.KViewsExtension.checkCondition
import com.backbase.android.uitest.screen.common.getText
import io.github.kakaocup.kakao.image.KImageView
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.switch.KSwitch
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher
import org.hamcrest.MatcherAssert.assertThat
import org.hamcrest.Matchers.anyOf

class TravelNoticeCardItem(private val position: Int) {

    private val cardItems = KRecyclerView(
        {
            withMatcher(
                anyOf(
                    ViewMatchers.withId(R.id.cardsManagementJourney_travelNoticeCardSelection_items),
                    ViewMatchers.withId(R.id.cardsManagementJourney_travelNoticeVisualizationScreen_travelNoticeCardSelection_cards),
                    ViewMatchers.withId(R.id.cardsManagementJourney_travelNoticeReviewScreen_travelNoticeCardSelection_cards)
                )
            )
        },
        itemTypeBuilder = {
        itemType(::CardItem)
        }
    )

    private class CardItem(parent: Matcher<View>) : KRecyclerItem<CardItem>(parent) {
        private val cardTitleTxt = KTextView(parent) {
            withMatcher(
                anyOf(
                    ViewMatchers.withId(R.id.cardsManagementJourney_travelNoticeCardSelectionItem_title),
                    ViewMatchers.withId(R.id.cardsManagementJourney_travelNoticeVisualizationScreen_selectedCardItem_title),
                    ViewMatchers.withId(R.id.cardsManagementJourney_travelNoticeReviewScreen_selectedCardItem_title)
                )
            )
        }
        private val cardDescriptionTxt = KTextView(parent) {
            withMatcher(
                anyOf(
                    ViewMatchers.withId(R.id.cardsManagementJourney_travelNoticeCardSelectionItem_description),
                    ViewMatchers.withId(R.id.cardsManagementJourney_travelNoticeVisualizationScreen_selectedCardItem_description),
                    ViewMatchers.withId(R.id.cardsManagementJourney_travelNoticeReviewScreen_selectedCardItem_description)
                )
            )
        }
        private val cardImg = KImageView(parent) {
            withMatcher(
                anyOf(
                    ViewMatchers.withId(R.id.cardsManagementJourney_travelNoticeCardSelectionItem_image),
                    ViewMatchers.withId(R.id.cardsManagementJourney_travelNoticeVisualizationScreen_selectedCardItem_image),
                    ViewMatchers.withId(R.id.cardsManagementJourney_travelNoticeReviewScreen_selectedCardItem_image)
                )
            )
        }
        private val selectCardSwitch = KSwitch { withId(R.id.cardsManagementJourney_travelNoticeCardSelectionItem_switch) }

        fun selectCard(checked: Boolean) {
            selectCardSwitch.isDisplayed()
            if (checked && !selectCardSwitch.checkCondition { isChecked() }) {
                selectCardSwitch {
                    isClickable()
                    click()
                    isChecked()
                }
            }
            if (checked && !selectCardSwitch.checkCondition { isChecked() }) {
                selectCardSwitch {
                    isClickable()
                    click()
                    isNotChecked()
                }
            }
        }

        fun getCardLast4Digits(): String {
            cardDescriptionTxt.isDisplayed()
            return cardDescriptionTxt.view.interaction.getText().split(" ")[2]
        }

        fun validateCardItem(shouldHaveCardSwitch: Boolean = false) {
            cardTitleTxt.isDisplayed()
            cardDescriptionTxt.isDisplayed()
            cardImg.isDisplayed()
            if (shouldHaveCardSwitch) {
                selectCardSwitch.isDisplayed()
            }
        }

        fun validateCardLast4Digits(cardNumber: String) {
            cardDescriptionTxt {
                isDisplayed()
                val cardNumberValue = view.interaction.getText().split(" ")[2]
                assertThat( "The selected card number is not equal to $cardNumber (found position is $cardNumberValue)",
                    cardNumber == cardNumberValue)
            }
        }
    }

    fun validateCard(shouldHaveCardSwitch: Boolean = false) {
        cardItems.childAt<CardItem>(this.position) {
            validateCardItem(shouldHaveCardSwitch)
        }
    }

    fun setCardSwitchTo(checked: Boolean) {
        cardItems.childAt<CardItem>(this.position) {
            selectCard(checked)
        }
    }

    fun getCardLast4Digits(): String {
        var cardLast4Digits = ""
        cardItems.childAt<CardItem>(this.position) {
            cardLast4Digits = getCardLast4Digits()
        }
        return cardLast4Digits
    }

    fun validateCardLast4Digits(cardNumber: String) {
        cardItems.childAt<CardItem>(this.position) {
            validateCardLast4Digits(cardNumber)
        }
    }
}