package com.backbase.android.uitest.screen.omnipayments.action

import android.view.View
import androidx.test.espresso.UiController
import androidx.test.espresso.ViewAction
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.util.TreeIterables

/**
 * @author Backbase R&D B.V on 02/04/2024.
 */
object WaitingViewAction {

    fun waitForChildView(viewId: Int, timeout: Long = 5000): ViewAction = object : ViewAction {

        override fun getDescription() = "Waits for view during $timeout ms"

        override fun getConstraints() = isDisplayed()

        override fun perform(uiController: UiController, view: View) {
            val endTime = System.currentTimeMillis() + timeout

            do {
                TreeIterables.breadthFirstViewTraversal(view).forEach { child ->
                    if (withId(viewId).matches(child)) {
                        return
                    }
                }
            } while (System.currentTimeMillis() < endTime)
        }
    }
}