package com.backbase.android.uitest.screen.account_and_transactions

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.matcher.ViewMatchers.withContentDescription
import com.backbase.android.retail.journey.accounts_and_transactions.R
import com.backbase.android.uitest.screen.common.viewStartingWithStringExists
import io.github.kakaocup.kakao.chip.KChip
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.image.KImageView
import io.github.kakaocup.kakao.screen.Screen

object AccountsTransactionsDetailScreen : Screen<AccountsTransactionsDetailScreen>() {

    private val transactionDetailInfoContainerView =
        KView { withId(R.id.transactionsJourney_transactionsDetailScreen_genericInformationContainer) }
    private val transactionSummaryContainerView =
        KView { withId(R.id.transactionsJourney_transactionDetail_summaryStackView) }
    private val transactionImageView = KImageView { withId(R.id.transactionIcon) }
    private val exportMenuItem = KView { withId(R.id.menu_export) }
    private val checkFrontImageView =
        KImageView { withId(R.id.transactionsJourney_transactionsDetailScreen_checkFrontImage) }
    private val checkBackImageView =
        KImageView { withId(R.id.transactionsJourney_transactionsDetailScreen_checkBackImage) }
    private val verticalCheckImageView =
        KImageView { withId(R.id.accountsAndTransactionsJourney_checkImageScreen_container) }

    fun checkIfTransactionIsSuccessful(paymentDescription: String) {
        viewStartingWithStringExists(paymentDescription)
    }

    fun exportTransaction() {
        exportMenuItem.click()
    }

    fun assertIfTransactionDetailElementsAreDisplayed() {
        transactionDetailInfoContainerView.isDisplayed()
        transactionImageView.isDisplayed()
    }

    fun assertTransactionDetailsContainsTitle(name: String) {
        transactionSummaryContainerView {
            isDisplayed()
            hasDescendant {
                containsText(name)
            }
        }
    }

    fun tapOnChipWithText(text: String) {
        val chipToClick = KChip {
            withText(text)
        }
        chipToClick {
            isDisplayed()
            click()
        }
    }

    fun assertTransactionDetailsContainsRunningBalance(amount: String) {
        transactionDetailInfoContainerView {
            isDisplayed()
            hasDescendant {
                containsText(amount)
            }
        }
    }

    private fun tapOnCloseBtn() {
        onView(withContentDescription("Navigate up")).perform(click())
    }

    fun checkIfCheckImagesDisplayed() {
        checkFrontImageView.click()
        verticalCheckImageView.isDisplayed()
        tapOnCloseBtn()
        checkBackImageView.click()
        verticalCheckImageView.isDisplayed()
        tapOnCloseBtn()
    }
}