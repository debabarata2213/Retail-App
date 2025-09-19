package com.backbase.android.uitest.screen.cards.new_card_product

import android.view.View
import androidx.viewpager2.widget.ViewPager2
import com.backbase.android.retail.journey.cardsmanagement.R
import com.backbase.android.uitest.screen.common.getText
import io.github.kakaocup.kakao.image.KImageView
import io.github.kakaocup.kakao.pager2.KViewPager2
import io.github.kakaocup.kakao.pager2.KViewPagerItem
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher
import org.hamcrest.MatcherAssert.assertThat

object NewCardProductListScreen : Screen<NewCardProductListScreen>() {
    private val backBtn =
        KTextView { withContentDescription(R.string.cardsManagement_newCard_newCardProductListScreen_labels_navigationBack_contentDescription) }
    private val screenTitleTxt =
        KTextView { withText(R.string.cardsManagement_newCard_newCardProductListScreen_labels_title) }
    private val getCardBtn =
        KButton { withId(R.id.cardsManagementJourney_newCard_newCardProductListScreen_button) }
    private val cardProductsPagerView = KViewPager2(
        { withId(R.id.cardsManagementJourney_newCard_newCardProductListScreen_viewPager) },
        itemTypeBuilder = {
            itemType(::CardProduct)
        })

    private class CardProduct(parent: Matcher<View>) : KViewPagerItem<CardProduct>(parent) {
        val cardProductNameTxt =
            KTextView(parent) { withId(R.id.card_management_journey_new_card_product_item_title) }
        val cardProductDescriptionTxt =
            KTextView(parent) { withId(R.id.card_management_journey_new_card_product_item_description) }
        val cardProductFeeTxt =
            KTextView(parent) { withId(R.id.card_management_journey_new_card_product_item_fee) }
        val cardBackgroundImg = KImageView(parent) { withId(R.id.background_image_view) }

        fun getCardProductName(): String {
            return cardProductNameTxt.view.interaction.getText()
        }

        fun getCardProductDescription(): String {
            return cardProductDescriptionTxt.view.interaction.getText()
        }

        fun getCardProductFee(): String {
            return cardProductFeeTxt.view.interaction.getText()
        }
    }

    fun validateToolbar() {
        backBtn.isDisplayed()
        screenTitleTxt.isDisplayed()
    }

    fun getCurrentCardProductIdx(): Int {
        var currentPageIndex = -1
        cardProductsPagerView.view.interaction.check { view, _ ->
            currentPageIndex = (view as ViewPager2).currentItem
        }
        return currentPageIndex
    }

    fun validateCardProduct() {
        val position = getCurrentCardProductIdx()
        cardProductsPagerView.childAt<CardProduct>(position) {
            cardBackgroundImg.isDisplayed()
            cardProductNameTxt {
                isDisplayed()
                hasAnyText()
            }
            cardProductDescriptionTxt {
                isDisplayed()
                hasAnyText()
            }
            cardProductFeeTxt {
                isDisplayed()
                hasAnyText()
            }
        }
    }

    fun switchToCardProduct(productName: String): Boolean {
        val productsCount = cardProductsPagerView.getSize()
        var currentProduct = ""
        cardProductsPagerView.isDisplayed()
        cardProductsPagerView.scrollToStart()
        for (i in 0..<productsCount) {
            cardProductsPagerView.scrollTo(i)
            cardProductsPagerView.childAt<CardProduct>(i) {
                currentProduct = getCardProductName()
            }
            if (productName == currentProduct) {
                return true
            }
        }
        return false
    }

    fun tapOnGetCardButton() {
        getCardBtn {
            isDisplayed()
            isClickable()
            click()
        }
    }

    fun validateAmountOfCardsProducts(expectedAmount: Int) {
        val amount = cardProductsPagerView.getSize()
        assertThat(
            "The current amount of card products is not equal to $expectedAmount (found amount is $amount)",
            amount == expectedAmount
        )
    }
}