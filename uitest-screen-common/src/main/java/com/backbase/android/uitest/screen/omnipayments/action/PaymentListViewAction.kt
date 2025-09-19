package com.backbase.android.uitest.screen.omnipayments.action

import android.view.View
import android.view.ViewGroup
import androidx.core.view.descendants
import androidx.recyclerview.widget.RecyclerView
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.UiController
import androidx.test.espresso.ViewAction
import androidx.test.espresso.matcher.ViewMatchers
import androidx.test.espresso.matcher.ViewMatchers.withClassName
import androidx.test.espresso.matcher.ViewMatchers.withId
import com.google.android.material.card.MaterialCardView
import org.hamcrest.Matcher
import org.hamcrest.Matchers.equalTo

object PaymentListViewAction {

    private val paymentsListId =
        com.backbase.android.business.journey.managepayments.R.id.paymentsList

    fun countPaymentRecords() = PaymentCounter().countPayments(paymentsListId)

    private class PaymentCounter : ViewAction {

        private val matchWithClassName = withClassName(equalTo(MaterialCardView::class.java.name))

        private var counter = 0

        override fun getDescription() = String.format("Count payments in the list")

        override fun getConstraints(): Matcher<View> =
            ViewMatchers.isAssignableFrom(RecyclerView::class.java)

        override fun perform(uiController: UiController, view: View) {
            counter = 0
            val recyclerViewGroup = view as? ViewGroup
            recyclerViewGroup?.descendants?.forEach { child ->
                if (matchWithClassName.matches(child)) {
                    counter++
                }
            }
        }

        fun countPayments(viewId: Int): Int {
            onView(withId(viewId)).perform(this)
            return counter
        }
    }
}
