package com.backbase.android.uitest.screen.cards.spending_limits

import android.view.View
import com.backbase.android.retail.journey.cardsmanagement.R
import com.backbase.android.uitest.screen.common.getText
import io.github.kakaocup.kakao.image.KImageView
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher
import org.hamcrest.MatcherAssert.assertThat


object SpendingLimitsSelectFrequencyScreen : Screen<SpendingLimitsSelectFrequencyScreen>() {

    private val selectFrequencyRecyclerView = KRecyclerView(builder = { withId(R.id.cardsManagementJourney_selectFrequencyScreen_recyclerView) },
        itemTypeBuilder = { itemType(::FrequencyItem) }
    )
    private val dailyLimitItem = selectFrequencyRecyclerView.childWith<FrequencyItem> {
        withDescendant {
            withText(R.string.cardsManagement_spendingLimitOptionDetails_labels_dailyLimitTitle)
        }
    }

    internal class FrequencyItem(parent: Matcher<View>) : KRecyclerItem<FrequencyItem>(parent) {
        private val frequencyItemImg = KImageView (parent) { withId(R.id.card_management_journey_selectFrequencyScreen_frequencyItem_imageView) }
        private val frequencyItemLimitAmountTxt = KTextView (parent) { withId(R.id.card_management_journey_selectFrequencyScreen_frequencyItem_titleEndTextView) }
        private val frequencyItemTitleTxt = KTextView (parent) { withId(R.id.card_management_journey_selectFrequencyScreen_frequencyItem_titleStartTextView) }
        private val frequencyItemMaxLimitAmountTxt = KTextView (parent) { withId(R.id.card_management_journey_selectFrequencyScreen_frequencyItem_subtitleEndTextView) }
        private val frequencyItemMaxLimitLabelTxt = KTextView (parent) { withId(R.id.card_management_journey_selectFrequencyScreen_frequencyItem_subtitleStartTextView) }

        fun validateFrequencyItem() {
            frequencyItemImg.isDisplayed()
            frequencyItemLimitAmountTxt.hasAnyText()
            frequencyItemTitleTxt.hasAnyText()
            frequencyItemMaxLimitAmountTxt.hasAnyText()
            frequencyItemMaxLimitLabelTxt.hasAnyText()
        }

        fun getCurrentLimitAmount(): String {
            return frequencyItemLimitAmountTxt.view.interaction.getText()
        }
    }

    fun tapOnDailyLimitOption() {
        dailyLimitItem {
            isDisplayed()
            click()
        }
    }

    fun validateDailyLimitOption() {
        dailyLimitItem {
            isDisplayed()
            validateFrequencyItem()
        }
    }

    fun validateDailyLimitOptionHasValue(value: String) {
        dailyLimitItem.isDisplayed()
        val currentDailyLimitValue = dailyLimitItem.getCurrentLimitAmount().replace(Regex("[^0-9]"), "")
        assertThat( "The daily limit value is not equal to $value (found value is $currentDailyLimitValue)",
            value == currentDailyLimitValue)
    }
}