package com.backbase.android.uitest.screen.omnipayments

import com.backbase.android.business.journey.omnipayments.R
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KTextView

object DuplicatePaymentScreen: Screen<DuplicatePaymentScreen>() {

    private val paymentStatus = KTextView {
        withId(R.id.statusLabel)
        isDescendantOfA {
            withId(R.id.paymentDetailFetcherList)
        }
    }
    private val fromAccountName = KTextView {
        withId(R.id.fromPrimaryText)
        isDescendantOfA {
            withId(R.id.fromAccountCard)
        }
        isDescendantOfA {
            withId(R.id.paymentDetailFetcherList)
        }
    }
    private val toAccountName = KTextView {
        withId(R.id.toPrimaryText)
        isDescendantOfA {
            withId(R.id.toAccountCard)
        }
        isDescendantOfA {
            withId(R.id.paymentDetailFetcherList)
        }
    }

    fun hasPaymentStatus(expectedPaymentStatus: String) {
        paymentStatus.containsText(expectedPaymentStatus)
    }

    fun hasFromAccountName(expectedName: String) {
        fromAccountName.hasText(expectedName)
    }

    fun hasToAccountName(expectedName: String) {
        toAccountName.hasText(expectedName)
    }
}
