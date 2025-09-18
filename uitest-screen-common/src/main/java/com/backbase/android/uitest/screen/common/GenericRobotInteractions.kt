/*
 * Created by Backbase R&D B.V. on 09/08/2024.
 */
package com.backbase.android.uitest.screen.common

import android.content.ClipboardManager
import android.content.Context
import android.os.Build
import android.view.View
import android.widget.CheckBox
import android.widget.Checkable
import android.widget.TextView
import androidx.annotation.IdRes
import androidx.annotation.StringRes
import androidx.recyclerview.widget.RecyclerView
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.NoMatchingViewException
import androidx.test.espresso.PerformException
import androidx.test.espresso.UiController
import androidx.test.espresso.ViewAction
import androidx.test.espresso.ViewInteraction
import androidx.test.espresso.action.ViewActions.clearText
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.longClick
import androidx.test.espresso.action.ViewActions.replaceText
import androidx.test.espresso.action.ViewActions.scrollTo
import androidx.test.espresso.action.ViewActions.swipeDown
import androidx.test.espresso.action.ViewActions.swipeLeft
import androidx.test.espresso.action.ViewActions.swipeRight
import androidx.test.espresso.action.ViewActions.swipeUp
import androidx.test.espresso.action.ViewActions.typeText
import androidx.test.espresso.assertion.ViewAssertions.doesNotExist
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.contrib.RecyclerViewActions
import androidx.test.espresso.contrib.RecyclerViewActions.actionOnItemAtPosition
import androidx.test.espresso.contrib.RecyclerViewActions.scrollTo
import androidx.test.espresso.matcher.ViewMatchers
import androidx.test.espresso.matcher.ViewMatchers.hasDescendant
import androidx.test.espresso.matcher.ViewMatchers.isChecked
import androidx.test.espresso.matcher.ViewMatchers.isDescendantOfA
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.isDisplayingAtLeast
import androidx.test.espresso.matcher.ViewMatchers.isEnabled
import androidx.test.espresso.matcher.ViewMatchers.isFocused
import androidx.test.espresso.matcher.ViewMatchers.isRoot
import androidx.test.espresso.matcher.ViewMatchers.withContentDescription
import androidx.test.espresso.matcher.ViewMatchers.withHint
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.espresso.util.HumanReadables
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.uiautomator.By
import androidx.test.uiautomator.SearchCondition
import androidx.test.uiautomator.UiDevice
import androidx.test.uiautomator.UiSelector
import androidx.test.uiautomator.Until
import com.backbase.android.retail.journey.test.scrollToIfShown
import com.backbase.android.retail.journey.test.view.InParent
import com.backbase.android.retail.journey.test.view.ToolbarMatchers.containsNavigationIcon
import com.backbase.android.retail.journey.test.view.ToolbarMatchers.containsNavigationIconAndTitle
import com.backbase.android.retail.journey.test.view.ToolbarMatchers.containsNoNavigationIcon
import com.backbase.android.retail.journey.test.view.atPosition
import com.backbase.android.retail.journey.test.view.checkMatches
import com.backbase.android.retail.journey.test.view.withActionMenuItemTitle
import com.backbase.android.retail.journey.test.view.withCollapsingToolbarTitle
import com.backbase.android.retail.journey.test.view.withIndex
import com.backbase.android.retail.journey.test.view.withText
import com.backbase.android.retail.journey.test.viewActions.ChipViewActions.closeChip
import com.backbase.android.retail.journey.test.viewActions.ScrollWithoutScrollableParent
import com.backbase.android.retail.journey.test.viewActions.TextViewActions.setTextInTextView
import com.backbase.android.retail.journey.test.viewActions.ViewActions.withCustomConstraints
import com.backbase.deferredresources.DeferredText
import com.google.android.material.chip.Chip
import com.google.android.material.textfield.TextInputEditText
import io.github.kakaocup.kakao.edit.KEditText
import org.hamcrest.BaseMatcher
import org.hamcrest.Description
import org.hamcrest.Matcher
import org.hamcrest.Matchers
import org.hamcrest.Matchers.allOf
import org.hamcrest.Matchers.containsString
import org.hamcrest.Matchers.containsStringIgnoringCase
import org.hamcrest.Matchers.instanceOf
import org.hamcrest.Matchers.isA
import org.hamcrest.Matchers.not
import java.util.concurrent.TimeUnit
import kotlin.properties.Delegates


// region Assert interactions
/**
 * Asserts if a Toolbar with id [toolbarViewId] has navigation icon, fails if no icon is found.
 *
 * @param toolbarViewId Resource ID of the toolbar view under test.
 */
internal fun toolbarHasNavigationIcon(@IdRes toolbarViewId: Int) {
    onView(withId(toolbarViewId))
        .checkMatches(containsNavigationIcon())
}

/**
 * Asserts if a Toolbar with id [toolbarViewId] does not have navigation icon, fails if an icon is found.
 *
 * @param toolbarViewId Resource ID of the toolbar view under test.
 */
internal fun toolbarHasNoNavigationIcon(@IdRes toolbarViewId: Int) {
    onView(withId(toolbarViewId))
        .checkMatches(containsNoNavigationIcon())
}

/**
 * Asserts if a Toolbar with id [toolbarViewId] has a navigation icon and [title], fails if either or both
 * of them is not found.
 *
 * @param toolbarViewId Resource ID of the toolbar view under test.
 * @param title Title of the toolbar.
 */
internal fun toolbarHasNavigationIconAndTitle(@IdRes toolbarViewId: Int, title: CharSequence) {
    onView(withId(toolbarViewId))
        .checkMatches(containsNavigationIconAndTitle(title))
}

/**
 * Asserts if a View with id [viewId] is displayed, fails if not.
 *
 * @param viewId Resource ID of the View under test.
 */
fun viewWithIdIsDisplayed(@IdRes viewId: Int) {
    onView(withId(viewId))
        .checkMatches(isDisplayed())
}

/**
 * Asserts if a view has [text] displayed on it, fails otherwise.
 *
 * @param text Text of the view in [StringRes] format.
 */
internal fun viewWithTextIsDisplayed(@StringRes text: Int) {
    onView(withText(text))
        .checkMatches(isDisplayed())
}

/**
 * Asserts if a view has [text] displayed on it, fails otherwise.
 *
 * @param text Text of the view in [String] format.
 */
internal fun viewWithTextIsDisplayed(text: String) {
    onView(withText(text))
        .checkMatches(isDisplayed())
}

/**
 * Asserts if a view has [text] displayed on it, fails otherwise.
 *
 * @param text Text of the view in [String] format.
 * @param index Index of the view
 */
internal fun viewWithTextOnIndexIsDisplayed(text: String, index: Int) {
    onView(withIndex(withText(text), index))
        .checkMatches(isDisplayed())
}

/**
 * Asserts if a view contains [text] displayed on it, fails otherwise.
 *
 * @param text Text of the view in [String] format.
 */
internal fun viewContainsTextIsDisplayed(text: String) {
    onView(withText(containsString(text)))
        .checkMatches(isDisplayed())
}

/**
 * Asserts if a content description with text [textResId] is displayed, fails if not.
 *
 * @param textResId Text set on the View under test.
 */
internal fun viewWithContentDescriptionIsDisplayed(@StringRes textResId: Int) {
    onView(withContentDescription(textResId))
        .checkMatches(isDisplayed())
}

/**
 * Asserts if a action menu item with test [text] is displayed, fails if not.
 *
 * @param text Text set on the View under test.
 */
internal fun viewWithActionMenuTitleIsDisplayed(@StringRes text: Int) {
    onView(withActionMenuItemTitle(text))
        .checkMatches(isDisplayed())
}

/**
 * Asserts if a View with test [text] is disabled, fails if it is enabled.
 *
 * @param text Text set on the View under test in [DeferredText] format.
 */
internal fun viewIsDisabled(text: DeferredText) {
    onView(withText(text))
        .checkMatches(
            not(
                isEnabled()
            )
        )
}

/**
 * Asserts if a View with id [viewId] is displayed inside a [RecyclerView] at position [index], fails if not.
 *
 * @param viewId Resource ID of the View under test.
 * @param index Position of the View under test inside the [RecyclerView].
 */
internal fun viewIsDisplayedByIndex(
    @IdRes viewId: Int,
    index: Int
) {
    onView(withIndex(withId(viewId), index))
        .checkMatches(isDisplayed())
}

/**
 * Asserts if a View with id [viewId] is not displayed inside a [RecyclerView] at position [index], fails otherwise.
 *
 * @param viewId Resource ID of the View under test.
 * @param index Position of the View under test inside the [RecyclerView].
 */
internal fun viewIsNotDisplayedByIndex(
    @IdRes viewId: Int,
    index: Int
) {
    onView(withIndex(withId(viewId), index))
        .checkMatches(not(isDisplayed()))
}

/**
 * Asserts if a View with id [viewId] is checked, fails if not checked.
 *
 * @param viewId Resource ID of the View under test.
 */
internal fun viewIsChecked(@IdRes viewId: Int) {
    onView(withId(viewId))
        .checkMatches((isChecked()))
}

/**
 * Asserts if a View with id [viewId] is not checked, fails if found to be checked.
 *
 * @param viewId Resource ID of the View under test.
 */
internal fun viewIsNotChecked(@IdRes viewId: Int) {
    onView(withId(viewId))
        .checkMatches(not(isChecked()))
}

/**
 * Asserts if a View with id [viewId] does not exist on the screen, fails if displayed.
 *
 * @param viewId Resource ID of the View under test.
 */
internal fun viewDoesNotExist(@IdRes viewId: Int) {
    onView(withId(viewId))
        .check(doesNotExist())
}

/**
 * Asserts if a View with id [viewId] is not displayed on the screen, fails if displayed.
 *
 * @param viewId Resource ID of the View under test.
 */
internal fun viewIsNotDisplayed(@IdRes viewId: Int) {
    onView(withId(viewId))
        .checkMatches(not(isDisplayed()))
}

internal fun descendantViewIsNotDisplayed(
    @IdRes parentViewId: Int,
    @IdRes viewId: Int
) {
    onView(
        allOf(
            withId(viewId),
            isDescendantOfA(withId(parentViewId))
        )
    ).checkMatches(not(isDisplayed()))
}

/**
 * Asserts if a View with text [text] is not displayed on the screen, fails if displayed.
 *
 * @param text Text of the View under test.
 */
internal fun viewContainsTextIsNotDisplayed(text: String) {
    onView(withText(containsStringIgnoringCase(text))).check(doesNotExist())
}

/**
 * Returns text from the text view.
 *
 * @param trimWhitespace if passed string is to be trimmed from whitespaces
 */
fun ViewInteraction.getText(trimWhitespace: Boolean = false): String {
    var text by Delegates.notNull<String>()
    this.perform(object : ViewAction {
        override fun getConstraints(): Matcher<View> {
            return ViewMatchers.isAssignableFrom(TextView::class.java)
        }

        override fun getDescription(): String {
            return "getting text"
        }

        override fun perform(uiController: UiController, view: View) {
            try {
                val textView = view as TextView
                text = if (trimWhitespace) {
                    textView.text.toString().filter { !it.isWhitespace() }
                } else {
                    textView.text.toString()
                }

            } catch (e: Exception) {
                throw PerformException.Builder()
                    .withActionDescription(this.description)
                    .withViewDescription(HumanReadables.describe(view))
                    .withCause(RuntimeException("Failed to get text from the view"))
                    .build()
            }
        }
    })
    return text
}

/**
 * Performs [longClick] operation on a view with ID [viewId] at [position] inside a [RecyclerView] when the index is found
 * fails if the view is not found
 * in a clickable position.
 *
 * @param viewId ID of the view to long click upon.
 * @param position Expected position of the view inside [RecyclerView].
 */
internal fun longClickOnViewWithPosition(
    @IdRes viewId: Int,
    position: Int
) {
    onView(allOf(withIndex(withId(viewId), position)))
        .perform(longClick())
}

/**
 * Asserts if a View with text [text] is displayed on the screen, fails if displayed.
 *
 * @param text String of the View under test.
 */
internal fun textIsDisplayed(text: String) {
    onView(allOf(withText(text))).checkMatches(isDisplayed())
}

/**
 * Asserts if a View with text [text] is not displayed on the screen, fails if displayed.
 *
 * @param text String of the View under test.
 */
internal fun textIsNotDisplayed(text: String) {
    try {
        onView(allOf(withText(text))).checkMatches(not(isDisplayed()))
    } catch (e: NoMatchingViewException) {
        // If NoMatchingViewException is thrown, it means the view is not in the view hierarchy,
        // which can be considered as not visible
        println("View with text '$text' is not visible because it is not found in the view hierarchy.")
    }
}

/**
 * Asserts if a [Chip] view has [text] displayed on it, fails otherwise.
 *
 * @param text Text of [Chip] view in [DeferredText] format.
 */
internal fun hasChipWithText(text: DeferredText) {
    onView(allOf(instanceOf(Chip::class.java), withText(text)))
        .checkMatches(isDisplayed())
}

/**
 * Asserts if a view has [text] displayed on it, fails otherwise.
 *
 * @param text Text of the view in [DeferredText] format.
 */
internal fun hasText(text: DeferredText) {
    onView(withText(text))
        .checkMatches(isDisplayed())
}

/**
 * Asserts if a view has [text] not displayed on it, fails otherwise.
 *
 * @param text Text of the view in [DeferredText] format.
 */
internal fun hasNoText(text: DeferredText) {
    onView(withText(text))
        .check(doesNotExist())
}

/**
 * Asserts if a view with with resource ID [text] does not exist, fails otherwise.
 *
 * @param text Text of the view in [DeferredText] format.
 */
internal fun hasNoText(
    @StringRes text: Int
) {
    onView(allOf(withText(text), isDisplayed()))
        .check(doesNotExist())
}

internal fun navigateUp() {
    onView(withContentDescription("Navigate up")).perform(click())
}

/**
 * Asserts if a view with with ID [viewId] has [text], fails otherwise.
 *
 * @param viewId ID of the view to assert for [text]
 * @param text Text of the view in [String] format.
 */
internal fun viewHasText(
    @IdRes viewId: Int,
    text: String
) {
    onView(withId(viewId))
        .checkMatches(withText(text))
}

/**
 * Asserts if a view with with ID [viewId] has [DeferredText] [text], fails otherwise.
 *
 * @param viewId ID of the view to assert for [text]
 * @param text Text of the view in [DeferredText] format.
 */
internal fun viewHasText(
    @IdRes viewId: Int,
    text: DeferredText
) {
    onView(withId(viewId))
        .checkMatches(withText(text))
}

/**
 * Asserts if a view with with ID [viewId] has resource ID [text], fails otherwise.
 *
 * @param viewId ID of the view to assert for [text].
 * @param text Text of the view in [Int] format.
 */
internal fun viewHasText(
    @IdRes viewId: Int,
    @StringRes text: Int
) {
    onView(withId(viewId))
        .checkMatches(hasDescendant(withText(text)))
}

/**
 * Asserts if a collapsing toolbar layout with with ID [viewId] has [DeferredText] [text], fails otherwise.
 *
 * @param viewId ID of the view to assert for [text].
 * @param text Text of the view in [DeferredText] format.
 */
internal fun collapsibleToolbarHasText(
    @IdRes viewId: Int,
    text: DeferredText
) {
    onView(withId(viewId))
        .checkMatches(
            withCollapsingToolbarTitle(text.resolve(instrumentationContext))
        )
}

/**
 * Asserts if a collapsing toolbar layout with with text resource [textResId] is displayed, fails otherwise.
 *
 * @param textResId Resource ID of the text.
 */
internal fun collapsibleToolbarWithTextIsDisplayed(
    @StringRes textResId: Int,
) {
    onView(withCollapsingToolbarTitle(textResId))
        .checkMatches(isDisplayed())
}

/**
 * Asserts if a view with with ID [viewId] at [index] position in a [RecyclerView] has string [text],
 * fails otherwise.
 *
 * @param viewId ID of the view to assert for [text].
 * @param index Expected position of the view inside a [RecyclerView].
 * @param text Text of the view in [String] format.
 */
internal fun viewWithIndexHasStringText(
    @IdRes viewId: Int,
    index: Int,
    text: String
) {
    onView(withIndex(withId(viewId), index))
        .checkMatches(withText(text))
}

/**
 * Asserts if a view with with ID [viewId] at [index] position in a [RecyclerView] has resource ID [text],
 * fails otherwise.
 *
 * @param viewId ID of the view to assert for [text].
 * @param index Expected position of the view inside a [RecyclerView].
 * @param text Text of the view in [Int] format.
 */
internal fun viewWithIndexHasText(
    @IdRes viewId: Int,
    index: Int,
    @StringRes text: Int
) {
    onView(withIndex(withId(viewId), index))
        .checkMatches(withText(text))
}

/**
 * Asserts if a [RecyclerView] with with ID [viewId] has at [position] a [CheckBox] which [isChecked],
 * fails otherwise.
 *
 * @param viewId ID of the [RecyclerView] which has a child of instance [CheckBox].
 * @param position Expected position of the view inside a [RecyclerView].
 * @param isChecked [Boolean] status of the checked state of the view.
 */
internal fun itemHasChildWithCheckboxAtPosition(
    @IdRes viewId: Int,
    position: Int,
    isChecked: Boolean
) {
    val checkedMatcher = if (isChecked) {
        isChecked()
    } else {
        not(isChecked())
    }

    onView(withId(viewId))
        .checkMatches(
            atPosition(
                hasDescendant(allOf(instanceOf(CheckBox::class.java), checkedMatcher)),
                position
            )
        )
}

/**
 * Asserts if a [RecyclerView] with with ID [viewId] has at [position] a view with [text],
 * fails otherwise.
 *
 * @param viewId ID of the [RecyclerView] which has a child of instance [CheckBox].
 * @param position Expected position of the view inside a [RecyclerView].
 * @param text [String] text of the view inside [RecyclerView].
 */
internal fun itemHasChildWithTextAtPosition(
    @IdRes viewId: Int,
    text: String,
    position: Int
) {
    onView(withId(viewId))
        .checkMatches(atPosition(hasDescendant(withText(text)), position))
}

/**
 * Asserts if a view is available and is disabled with [contentDescription].
 *
 * @param contentDescription Content description of the view to locate inside the display port.
 */
internal fun isViewWithContentDescriptionDisabled(
    contentDescription: String
) {
    onView(withContentDescription(contentDescription))
        .checkMatches(not(isEnabled()))
}
// endregion

// region UIAutomator interactions
/**
 * Pauses the instrumentation thread for a View with id [viewId] for [timeout] amount of [unit] time.
 *
 * @param viewId Resource ID of the View under test.
 * @param timeout Quantity of wait time.
 * @param unit [TimeUnit] of [timeout] amount.
 *
 * @return true if viewId appeared before timeout, false otherwise
 */
fun waitForView(
    @IdRes viewId: Int,
    timeout: Int,
    unit: TimeUnit
) : Boolean {
    val condition = UiDevice.getInstance(InstrumentationRegistry.getInstrumentation())
        .wait(
            Until.findObject(By.res(resourceName(viewId))),
            toMilliseconds(timeout, unit)
        )

    return condition != null
}

/**
 * Pauses the instrumentation thread for a [condition] to be satisfied for [timeout] amount of [unit] time.
 *
 * @param condition [SearchCondition] to wait the thread for.
 * @param timeout Quantity of wait time.
 * @param unit [TimeUnit] of [timeout] amount.
 */
internal fun <R> waitForCondition(
    condition: SearchCondition<R>,
    timeout: Int,
    unit: TimeUnit
) {
    UiDevice.getInstance(InstrumentationRegistry.getInstrumentation())
        .wait(
            condition,
            toMilliseconds(timeout, unit)
        )
}

/**
 * Gets the text from clipboard within the [context].
 *
 * @param context [Context]
 */
fun getTextFromClipboard(context: Context): String? {
    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
    val clipData = clipboard.primaryClip
    return if (clipData != null && clipData.itemCount > 0) {
        clipData.getItemAt(0).coerceToText(context).toString()
    } else {
        null
    }
}

/**
 * Pauses the instrumentation thread for a text with resource id [stringResourceId] for [timeout] amount of [unit] time.
 *
 * @param stringResourceId Resource ID of the text to wait for.
 * @param timeout Quantity of wait time.
 * @param unit [TimeUnit] of [timeout] amount.
 */
fun waitForText(@StringRes stringResourceId: Int, timeout: Int, unit: TimeUnit) {
    UiDevice.getInstance(InstrumentationRegistry.getInstrumentation())
        .wait(
            Until.findObject(By.res(instrumentationContext.getString(stringResourceId))),
            toMilliseconds(timeout, unit)
        )
}
// endregion

// region Perform interactions
/**
 * Performs close operation on a [Chip] view with [text], throws exception if the target view is not found or for
 * any other reason.
 *
 * @param text Text of [Chip] view in [DeferredText] format.
 */
internal fun closeChipWithText(text: DeferredText) {
    onView(allOf(instanceOf(Chip::class.java), withText(text)))
        .perform(closeChip())
}

/**
 * Performs [setTextInTextView] operation on a single [TextInputEditText] on screen, fails if no [TextInputEditText] is found or
 * for any other reason.
 *
 * @param text Text to set to [TextInputEditText]
 */
fun setTextToSingleTextInputEditText(text: String) {
    onView(instanceOf(TextInputEditText::class.java))
        .perform(setTextInTextView(text))
}

/**
 * Checks that one and only one [android.widget.EditText] on screen contains [expectedText].
 * Fails if no [android.widget.EditText] is found or for any other mismatch.
 *
 * @param expectedText Text to check to [android.widget.EditText]
 */
fun checkTextContainedInSingleTextInputEditText(expectedText: String) {
    KEditText { containsText(expectedText) }
}


/**
 * Checks that one and only one [android.widget.EditText] on screen contains [expectedHasFocus].
 * Fails if no [android.widget.EditText] is found or for any other mismatch.
 *
 * @param expectedHasFocus whether [android.widget.EditText] is expected to have focus or not
 */
fun checkFocusInSingleTextInputEditText(expectedHasFocus: Boolean) {
    onView(instanceOf(TextInputEditText::class.java)).check(matches(isFocused()))
}


/**
 * Performs [click] operation on a view with id [viewId], fails if the view is not found in a clickable position.
 *
 * @param viewId ID of the view to click upon.
 */
fun clickOnViewWithId(
    @IdRes viewId: Int
) {
    onView(withId(viewId))
        .perform(click())
}

/**
 * Performs [click] operation on a view with text resource ID [text], fails if the view is not found
 * in a clickable position.
 *
 * @param text Resource ID of the view to click upon.
 */
internal fun clickOnViewWithText(
    @StringRes text: Int
) {
    onView(withText(text))
        .perform(click())
}

/**
 * Performs [click] operation on a view with [text], fails if the view is not found
 * in a clickable position.
 *
 * @param text [String] text of the view to click upon.
 */
internal fun clickOnViewWithText(
    text: String
) {
    onView(allOf(withText(text), isDisplayed()))
        .perform(click())
}

/**
 * Performs [click] operation if a [View] with [viewId] with display [text] is found, fails if the view is not found
 * in a clickable position.
 *
 * @param viewId ID of the view to click upon.
 * @param text [String] text of the view to click upon.
 */
internal fun clickOnViewWithIdInText(
    @IdRes viewId: Int,
    text: String
) {
    onView(allOf(withId(viewId), withText(text)))
        .perform(click())
}

/**
 * Performs [click] operation on a view with [text] when having multiple [text] in the same view, so the [text] in
 * the Index position will be clicked, fails if the view is not found
 * @param text [String] text of the view to click upon.
 */
fun clickOnViewWithTextInIndex(
    text: String,
    index: Int = 0
) {
    onView(allOf(withIndex(withText(text), index), isDisplayed()))
        .perform(click())
}

/**
 * Performs [click] operation on a view with [viewId] of the Index which is found, fails if the view is not found
 * in a clickable position.
 *
 * @param index [Int] id of the view to click upon.
 */
fun clickOnViewWithIdInIndex(
    @IdRes viewId: Int,
    index: Int = 0
) {
    onView(InParent(withId(viewId)).atIndex(index))
        .checkMatches(isDisplayed())
        .perform(click())
}

/**
 * * Performs [click] operation on a view with ID [viewId] located at [position] inside a [RecyclerView],
 * fails if the view is not found in a clickable position.
 *
 * @param viewId ID of the view to click upon.
 * @param position Expected position of the view inside [RecyclerView].
 */
fun clickOnViewWithPosition(
    @IdRes viewId: Int,
    position: Int
) {
    onView(allOf(withIndex(withId(viewId), position)))
        .perform(click())
}

/**
 * Performs [click] operation on a view with [text] [DeferredText], fails if the view is not found
 * in a clickable position.
 *
 * @param text [DeferredText] text of the view to click upon.
 */
fun clickOnViewWithText(
    text: DeferredText
) {
    onView(allOf(withText(text), isDisplayed()))
        .perform(click())
}

/**
 * Performs [click] operation on a view with [contentDescription] [DeferredText], fails if the view is not found
 * in a clickable position.
 *
 * @param contentDescription [DeferredText] text of the view to click upon.
 */
fun clickOnViewWithContentDescription(
    contentDescription: DeferredText
) {
    onView(
        allOf(
            withContentDescription(contentDescription.resolve(instrumentationContext).toString()),
            isDisplayed()
        )
    )
        .perform(click())
}

/**
 * Performs [click] operation on a view with [contentDescription] [Int], fails if the view is not found
 * in a clickable position.
 *
 * @param contentDescription [DeferredText] text of the view to click upon.
 */
internal fun clickOnViewWithContentDescriptionId(
    contentDescription: Int
) {
    onView(withContentDescription(contentDescription))
        .perform(click())
}

/**
 * Performs [longClick] operation on a view with ID [viewId], fails if the view is not found
 * in a clickable position.
 *
 * @param viewId ID of the view to long click upon.
 */
internal fun longClickOnViewWithId(
    @IdRes viewId: Int
) {
    onView(allOf(withId(viewId), isDisplayingAtLeast(VIEW_VISIBILITY_LEVEL)))
        .perform(longClick())
}

/**
 * Performs [click] operation on a view with ID [viewId] and [VIEW_VISIBILITY_LEVEL] visibility,
 * fails if the view is not found in a clickable position.
 *
 * @param viewId ID of the view to long click upon.
 */
internal fun clickOnVisibleViewWithId(
    @IdRes viewId: Int
) {
    onView(allOf(withId(viewId), isDisplayingAtLeast(VIEW_VISIBILITY_LEVEL)))
        .perform(click())
}

/**
 * Performs [swipeLeft] operation on a view with ID [viewId] and [isDisplayingAtLeast] [areaPercentage] of itself,
 * fails if the view is not found in a swipe-able position.
 *
 * @param viewId ID of the view to [swipeLeft].
 * @param areaPercentage Expected visibility percentage of the view to perform operation with.
 */
internal fun swipeLeft(
    @IdRes viewId: Int,
    areaPercentage: Int = 50
) {
    onView(allOf(withId(viewId), isDisplayingAtLeast(areaPercentage)))
        .perform(withCustomConstraints(swipeLeft(), isDisplayingAtLeast(areaPercentage)))
}

/**
 * Performs [swipeRight] operation on a view with ID [viewId] and [isDisplayingAtLeast] [areaPercentage] of itself,
 * fails if the view is not found in a swipe-able position.
 *
 * @param viewId ID of the view to [swipeRight].
 * @param areaPercentage Expected visibility percentage of the view to perform operation with.
 */
internal fun swipeRight(
    @IdRes viewId: Int,
    areaPercentage: Int = 50
) {
    onView(allOf(withId(viewId), isDisplayingAtLeast(areaPercentage)))
        .perform(withCustomConstraints(swipeRight(), isDisplayingAtLeast(areaPercentage)))
}

/**
 * Performs [swipeUp] operation on a view with ID [viewId] and [isDisplayingAtLeast] [areaPercentage] of itself,
 * fails if the view is not found in a swipe-able position.
 *
 * @param viewId ID of the view to [swipeUp].
 * @param areaPercentage Expected visibility percentage of the view to perform operation with.
 */
internal fun swipeUp(
    @IdRes viewId: Int,
    areaPercentage: Int = 80
) {
    onView(allOf(withId(viewId), isDisplayingAtLeast(areaPercentage)))
        .perform(withCustomConstraints(swipeUp(), isDisplayingAtLeast(areaPercentage)))
}

/**
 * Performs [swipeDown] operation on a view with ID [viewId] and [isDisplayingAtLeast] [areaPercentage] of itself,
 * fails if the view is not found in a swipe-able position.
 *
 * @param viewId ID of the view to [swipeDown].
 * @param areaPercentage Expected visibility percentage of the view to perform operation with.
 */
internal fun swipeDown(
    @IdRes viewId: Int,
    areaPercentage: Int = 80
) {
    onView(allOf(withId(viewId), isDisplayingAtLeast(areaPercentage)))
        .perform(withCustomConstraints(swipeDown(), isDisplayingAtLeast(areaPercentage)))
}

/**
 * Performs [scrollTo] operation on a view with ID [viewId] at [position] inside a [RecyclerView],
 * fails if the view is not found in a scrollable position.
 *
 * @param viewId ID of the view to [scrollTo].
 * @param position Expected position of the view inside [RecyclerView].
 */
internal fun scrollToPosition(
    @IdRes viewId: Int,
    position: Int
) {
    onView(withId(viewId))
        .perform(actionOnItemAtPosition<RecyclerView.ViewHolder>(position, scrollTo()))
}

fun scrollToStart(@IdRes resId: Int) {
    onView(withId(resId)).perform(RecyclerViewActions.scrollToPosition<RecyclerView.ViewHolder>(0))
}

fun scrollToEnd(@IdRes resId: Int) {
    onView(withId(resId)).perform(object : ViewAction {
        override fun getDescription() = "Scroll RecyclerView to the bottom"

        override fun getConstraints() = ViewMatchers.isAssignableFrom(RecyclerView::class.java)

        override fun perform(controller: UiController, view: View) {
            if (view is RecyclerView) {
                val position = view.adapter!!.itemCount - 1
                view.scrollToPosition(position)
                controller.loopMainThreadUntilIdle()
                val lastView = view.findViewHolderForLayoutPosition(position)!!.itemView
                view.scrollBy(0, lastView.height)
                controller.loopMainThreadUntilIdle()
            }
        }
    })
}

class GetRecyclerViewItemCountAction : ViewAction {
    private var itemCount: Int = -1 // Initialize with an invalid value

    override fun getConstraints(): Matcher<View> {
        return ViewMatchers.isAssignableFrom(RecyclerView::class.java)
    }

    override fun getDescription(): String {
        return "Getting the number of items in the RecyclerView"
    }

    override fun perform(uiController: UiController, view: View) {
        val recyclerView = view as RecyclerView
        itemCount = recyclerView.adapter?.itemCount ?: 0
    }

    fun getItemCount(): Int {
        return itemCount
    }
}

fun scrollToEndAllOf(resId: ViewInteraction) {
    resId.perform(object : ViewAction {
        override fun getDescription() = "Scroll RecyclerView to the bottom"

        override fun getConstraints() = ViewMatchers.isAssignableFrom(RecyclerView::class.java)

        override fun perform(controller: UiController, view: View) {
            if (view is RecyclerView) {
                val position = view.adapter!!.itemCount - 1
                view.scrollToPosition(position)
                controller.loopMainThreadUntilIdle()
                val lastView = view.findViewHolderForLayoutPosition(position)!!.itemView
                view.scrollBy(0, lastView.height)
                controller.loopMainThreadUntilIdle()
            }
        }
    })
}


fun scrollRecyclerViewToPosition(@IdRes resId: Int, position: Int) {
    onView(withId(resId)).perform(
        RecyclerViewActions.scrollToPosition<RecyclerView.ViewHolder>(
            position
        )
    )
}

/**
 * Performs [scrollTo] operation on a view with display String ID [resId],
 * fails if the view is not found in a scrollable position.
 *
 * @param resId String Resource ID of the view to [scrollTo].
 */
fun scrollToWithText(@StringRes resId: Int) {
    onView(withText(resId)).perform(ScrollWithoutScrollableParent())
}

/**
 * Performs [scrollTo] operation on a view with ID [viewId],
 * fails if the view is not found in a scrollable position.
 *
 * @param viewId ID of the view to [scrollTo].
 */
fun scrollTo(@IdRes viewId: Int) {
    onView(withId(viewId)).perform(ScrollWithoutScrollableParent())
}

/**
 * Performs [click] operation on a view with ID [viewId] at [position] inside a [RecyclerView],
 * fails if the view is not found in a clickable position.
 *
 * @param viewId ID of the view to [click].
 * @param position Expected position of the view inside [RecyclerView].
 */
internal fun clickRecyclerViewAtPosition(
    @IdRes viewId: Int,
    position: Int
) {
    onView(withId(viewId))
        .perform(actionOnItemAtPosition<RecyclerView.ViewHolder>(position, click()))
}

/**
 * Performs [click] operation on a view with ID [viewId] at [position] inside a [RecyclerView] when the index is found
 * , fails if the view is not found in a clickable position.
 *
 * @param viewId ID of the view to [click].
 * @param position Expected position of the view inside [RecyclerView].
 */
internal fun clickRecyclerViewAtPositionInIndex(
    @IdRes viewId: Int,
    position: Int,
    index: Int = 0
) {
    onView(withIndex(withId(viewId), index))
        .perform(actionOnItemAtPosition<RecyclerView.ViewHolder>(position, click()))
}

/**
 * Performs [click] operation on a view with ID [viewId] at [position] inside a [RecyclerView],
 * fails if the view is not found in a clickable position.
 *
 * @param viewId ID of the view to [swipeUp].
 * @param position Expected position of the view inside [RecyclerView].
 */
internal fun clickOnItemAtPosition(
    @IdRes viewId: Int,
    position: Int
) {
    onView(withId(viewId))
        .perform(actionOnItemAtPosition<RecyclerView.ViewHolder>(position, click()))
}

/**
 * Performs [typeText] operation on a view with ID [viewId] with text [value],
 * fails if unable to fill the view with [value].
 *
 * @param viewId ID of the view to [typeText] into.
 * @param value [String] value of the text to fill inside the view.
 */
internal fun enterValueToTextFieldWithId(
    @IdRes viewId: Int,
    value: String
) {
    onView(withId(viewId))
        .perform(clearText())
        .perform(typeText(value))
}

/**
 * Performs [typeText] operation on a view with hint [hintResourceId] with text [value],
 * fails if unable to fill the view with [value].
 *
 * @param hintResourceId Resource ID of the hint used to locate the View.
 * @param value [String] value of the text to fill inside the view.
 */
internal fun enterValueToTextFieldWithHint(
    @StringRes hintResourceId: Int,
    value: String
) {
    onView(withHint(hintResourceId))
        .perform(typeText(value))
}

/**
 * Performs [typeText] operation on a view after scroll to be show with text [value],
 * fails if unable to fill the view with [value].
 *
 * @param viewId Resource ID of the view used to locate the View.
 * @param value [String] value of the text to fill inside the view.
 */
internal fun enterValueToTextFieldWithIdAfterScroll(
    @IdRes viewId: Int,
    value: String
) {
    onView(withId(viewId)).perform(scrollToIfShown(), typeText(value))
}

/**
 * Performs [click] operation on views which have their display text equal to individual letters of [characters],
 * fails if any of the included operation fails
 *
 * @param characters [CharArray] value of the text to fill inside the target views.
 */
fun clickOnViewsWithCharacters(
    characters: CharArray
) {
    for (char in characters) {
        clickOnViewWithText(char.toString())
    }
}

/**
 * Performs [click] operation on an action menu item with title [titleResId], fails if any of
 * the included operation fails.
 *
 * @param titleResId Resource ID [Int] of the title.
 */
internal fun clickOnActionMenuWithTitle(
    @StringRes titleResId: Int
) {
    onView(withActionMenuItemTitle(titleResId))
        .perform(click())
}

/**
 * Performs [click] operation on a specific view which is enabled.
 *
 */
fun tapOnlyEnabledElement(): ViewAction {
    return object : ViewAction {
        override fun getConstraints(): Matcher<View> {
            return isEnabled() // no constraints, they are checked above
        }

        override fun getDescription(): String {
            return "click switch button"
        }

        override fun perform(uiController: UiController?, view: View) {
            view.performClick()
        }
    }
}

/**
 * Performs [replaceText] operation on a View with ID [viewId] by replacing its text with [textToReplace],
 * fails if any of the included operation fails.
 *
 * @param viewId View ID to [replaceText] upon.
 * @param textToReplace Text to replace on the View.
 */
internal fun replaceTextOnViewWithId(
    @IdRes viewId: Int,
    textToReplace: String
) {
    onView(withId(viewId))
        .perform(replaceText(textToReplace))
}
// endregion

/**
 * Method which returns a [Boolean] based on whether
 * the interacted view with Resource id [text] is displayed or not.

 * @param text Resource ID of the view to click upon.
 * @param viewDisplayTimeout Quantity of wait time.
 * @return [Boolean] true if the interacted view is displayed, false otherwise.
 */
fun isDisplayedWithText(@IdRes text: Int, viewDisplayTimeout: Int): Boolean {
    return try {
        waitForView(text, viewDisplayTimeout, TimeUnit.SECONDS)
        onView(withText(text)).checkMatches(isDisplayed())
        true
    } catch (exception: NoMatchingViewException) {
        false
    }
}

/**
 * Asserts if a View is exist based on given [viewMatcher] and returns boolean.
 *
 * @param viewMatcher for example: withText() or withId()
 */
fun doesViewExist(viewMatcher: Matcher<View>): Boolean {
    return try {
        onView(viewMatcher).check(matches(Matchers.anything()))
        true
    } catch (e: NoMatchingViewException) {
        false
    }
}

/**
 * Method which returns a [Boolean] based on whether
 * the interacted view with ID [viewId] is displayed or not.
 *
 * @param viewId Resource ID of the View under test.
 * @param viewDisplayTimeout Quantity of wait time.
 * @return [Boolean] true if the interacted view is displayed, false otherwise.
 */
fun isDisplayedWithId(@IdRes viewId: Int, viewDisplayTimeout: Int): Boolean {
    return try {
        waitForView(viewId, viewDisplayTimeout, TimeUnit.SECONDS)
        onView(withId(viewId)).checkMatches(isDisplayed())
        true
    } catch (error: AssertionError) {
        false
    }
}

/**
 * Method which returns a [Boolean] based on whether
 * the interacted view with ID [viewId] is checked or not.
 *
 * @param viewId Resource ID of the View under test.
 * @param viewDisplayTimeout Quantity of wait time.
 * @return [Boolean] true if the interacted view is displayed, false otherwise.
 */
internal fun isCheckedWithId(@IdRes viewId: Int, viewDisplayTimeout: Int): Boolean {
    return try {
        waitForView(viewId, viewDisplayTimeout, TimeUnit.SECONDS)
        onView(withId(viewId)).checkMatches(isChecked())
        true
    } catch (error: AssertionError) {
        false
    }
}

/**
 * Extension of [ViewInteraction] which returns a [Boolean] based on whether the interacted view is displayed or not.
 *
 * @return [Boolean] true if the interacted view is displayed, false otherwise.
 */
internal fun ViewInteraction.isDisplayed(): Boolean {
    return try {
        checkMatches(ViewMatchers.isDisplayed())
        true
    } catch (exception: NoMatchingViewException) {
        false
    }
}

/**
 * Returns resource name in [String] format of the passed resource [id].
 *
 * @return [String] name of the associated resource [id].
 */
internal fun resourceName(@IdRes id: Int) = instrumentationContext.resources.getResourceName(id)

/**
 *  Returns a [Matcher] of a [View] which is inside [matcher]'s view at first position.
 *
 * @param matcher [Matcher] of the [RecyclerView] which contains the desired [View].
 */
internal fun <T> getFirstMatchedElementFrom(matcher: Matcher<T>): BaseMatcher<T> {
    return object : BaseMatcher<T>() {
        var isFirst = true
        override fun matches(item: Any): Boolean {
            if (isFirst && matcher.matches(item)) {
                isFirst = false
                return true
            }
            return false
        }

        override fun describeTo(description: Description) {
            description.appendText("first item that matches")
        }
    }
}

/**
 * Click on Deny(negative) button of Android System Permission Alert
 */
internal fun clickDenyPermissionAlert() {
    val instrumentation = InstrumentationRegistry.getInstrumentation()
    var denyPermission = UiDevice.getInstance(instrumentation).findObject(
        UiSelector().textStartsWith(
            when (Build.VERSION.SDK_INT) {
                in 24..30 -> "DENY"
                else -> "DON'T ALLOW"
            }
        )
    )
    if (denyPermission.exists()) {
        denyPermission.click()
    } else {
        denyPermission = UiDevice.getInstance(instrumentation).findObject(
            UiSelector().textStartsWith("DON'T ALLOW")
        )
        if (denyPermission.exists()) {
            denyPermission.click()
        }
    }
}

/**
 * Function to check if the screen has a description which starts with give string.
 * This is useful if you are launching any third party library screen like Google Places Search
 * @param string [String] to search which starts with in the view. This is case sensitive
 * @return true if the string starting with is displayed on screen else false
 */
internal fun viewStartingWithStringExists(string: String): Boolean {
    val instrumentation = InstrumentationRegistry.getInstrumentation()
    val result = UiDevice.getInstance(instrumentation).findObject(
        UiSelector().descriptionContains(string)
    )
    return result.exists()
}

private fun toMilliseconds(time: Int, unit: TimeUnit) =
    TimeUnit.MILLISECONDS.convert(time.toLong(), unit)

/**
 * Method which toggle on / of checkable element
 *
 * @param checked status of the checkable view
 */
fun setChecked(checked: Boolean): ViewAction? {
    return object : ViewAction {
        override fun getConstraints(): Matcher<View> {
            return object : BaseMatcher<View>() {
                override fun matches(actual: Any?): Boolean {
                    return isA<Any>(Checkable::class.java).matches(actual)
                }

                override fun describeMismatch(item: Any, mismatchDescription: Description) {}
                override fun describeTo(description: Description) {}
            }
        }

        override fun getDescription(): String {
            return ""
        }

        override fun perform(uiController: UiController?, view: View?) {
            val checkableView = view as Checkable
            checkableView.isChecked = checked
        }
    }
}

/**
 * Perform action of waiting for a specific time.
 */
fun waitFor(millis: Long): ViewAction? {

    return object : ViewAction {
        override fun getConstraints(): Matcher<View?>? {
            return isRoot()
        }

        override fun getDescription(): String? {
            return "Wait for $millis milliseconds."
        }

        override fun perform(uiController: UiController, view: View?) {
            uiController.loopMainThreadForAtLeast(millis)
        }
    }
}

fun clickBypassConstraint(): ViewAction = object : ViewAction {
    override fun getConstraints(): Matcher<View> =
        isEnabled()

    override fun getDescription(): String = ""

    override fun perform(uiController: UiController, view: View) {
        view.performClick()
    }
}

/**
 * Sometimes the part of the View is not on the screen.
 * 75% of the View is always on the screen
 */
private const val VIEW_VISIBILITY_LEVEL = 75

private val instrumentationContext: Context
    get() = InstrumentationRegistry.getInstrumentation().targetContext
