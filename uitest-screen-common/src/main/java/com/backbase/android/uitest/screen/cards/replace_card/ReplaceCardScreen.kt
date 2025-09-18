package com.backbase.android.uitest.screen.cards.replace_card

import android.view.View
import androidx.annotation.StringRes
import com.backbase.android.retail.journey.cardsmanagement.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.image.KImageView
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher

object ReplaceCardScreen : Screen<ReplaceCardScreen>() {

    private val replaceReasonRecyclerView = KRecyclerView(builder = { withId(R.id.cardsManagementJourney_replaceCardScreen_recyclerView) },
        itemTypeBuilder = { itemType(::ReplaceReasonItem) }
    )

    internal class ReplaceReasonItem(parent: Matcher<View>) : KRecyclerItem<ReplaceReasonItem>(parent) {
        private val replaceReasonItemImg = KImageView (parent) { withId(R.id.card_management_journey_replaceCardReason_imageViewStart) }
        private val replaceReasonTitleTxt = KTextView (parent) { withId(R.id.card_management_journey_replaceCardReason_titleTextView) }
        private val replaceReasonSubtitleTxt = KTextView (parent) { withId(R.id.card_management_journey_replaceCardReason_subtitleTextView) }

        fun validateFrequencyItem() {
            replaceReasonItemImg.isDisplayed()
            replaceReasonTitleTxt.isDisplayed()
            replaceReasonSubtitleTxt.isDisplayed()
        }

        fun replaceReasonHasSubtitleText(@StringRes text: Int) {
            replaceReasonSubtitleTxt {
                isDisplayed()
                hasText(text)
            }
        }
    }

    private val damagedReplaceReasonBtn = replaceReasonRecyclerView.childWith<ReplaceReasonItem> {
        withDescendant {
            withText(R.string.cardsManagement_replacecard_damagedcard_labels_title)
        }
    }
    private val stolenReplaceReasonBtn = replaceReasonRecyclerView.childWith<ReplaceReasonItem> {
        withDescendant {
            withText(R.string.cardsManagement_replacecard_stolencard_labels_title)
        }
    }
    private val lostReplaceReasonBtn = replaceReasonRecyclerView.childWith<ReplaceReasonItem> {
        withDescendant {
            withText(R.string.cardsManagement_replacecard_lostcard_labels_title)
        }
    }
    private val paymentCardView = KView { withId(R.id.cardsManagementJourney_replaceCardScreen_paymentCard) }
    private val replaceCardSubtitleTxt = KTextView { withId(R.id.cardsManagementJourney_replaceCardScreen_subtitle) }

    fun validateReplaceCardScreen() {
        damagedReplaceReasonBtn {
            validateFrequencyItem()
            replaceReasonHasSubtitleText(R.string.cardsManagement_replacecard_damagedcard_labels_subtitle)
        }
        stolenReplaceReasonBtn {
            validateFrequencyItem()
            replaceReasonHasSubtitleText(R.string.cardsManagement_replacecard_stolencard_labels_subtitle)
        }
        lostReplaceReasonBtn  {
            validateFrequencyItem()
            replaceReasonHasSubtitleText(R.string.cardsManagement_replacecard_lostcard_labels_subtitle)
        }
        paymentCardView.isDisplayed()
        replaceCardSubtitleTxt.isDisplayed()
    }

    fun tapOnDamagedCardReason() {
        damagedReplaceReasonBtn.isDisplayed()
        damagedReplaceReasonBtn.click()
    }
}