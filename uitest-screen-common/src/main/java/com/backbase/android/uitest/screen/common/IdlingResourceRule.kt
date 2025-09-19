/*
 * Created by Backbase R&D B.V. on 09/08/2024.
 */
package com.backbase.android.uitest.screen.common

import android.view.View
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.IdlingRegistry
import androidx.test.espresso.IdlingResource
import androidx.test.espresso.UiController
import androidx.test.espresso.ViewAction
import androidx.test.espresso.matcher.ViewMatchers.isRoot
import org.hamcrest.Matcher
import org.hamcrest.Matchers
import org.junit.rules.ExternalResource

/**
 * A test rule that waits for an [IdlingResource] to be idle.
 */
class IdlingResourceRule(
    private val idlingResource: IdlingResource
) : ExternalResource() {

    private val idlingRegistry = IdlingRegistry.getInstance()

    /**
     * Block the current thread until the [IdlingResource] is idle.
     */
    fun waitForIdle() {
        idlingRegistry.register(idlingResource)

        // Espresso must be called for the IdlingResource to have any effect:
        onView(isRoot()).perform(NoAction)
    }

    /**
     * Unregister the [IdlingResource] after the test.
     */
    override fun after() {
        idlingRegistry.unregister(idlingResource)
    }

    /**
     * A no-op [ViewAction], useful when relying on Espresso IdlingResources but not otherwise performing Espresso actions.
     */
    internal object NoAction : ViewAction {
        override fun getConstraints(): Matcher<View> = Matchers.any(View::class.java)
        override fun getDescription(): String = "Takes no action on any view"
        override fun perform(uiController: UiController, view: View) = Unit
    }
}