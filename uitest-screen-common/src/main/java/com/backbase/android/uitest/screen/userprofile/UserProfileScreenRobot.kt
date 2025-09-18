package com.backbase.android.uitest.screen.userprofile

import androidx.annotation.IdRes
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.ViewInteraction
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.doesNotExist
import androidx.test.espresso.contrib.RecyclerViewActions
import androidx.test.espresso.matcher.ViewMatchers.isDescendantOfA
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import com.backbase.android.identity.journey.userprofile.R
import com.backbase.android.uitest.screen.common.GetRecyclerViewItemCountAction
import com.backbase.android.uitest.screen.common.descendantViewIsNotDisplayed
import com.backbase.android.uitest.screen.common.isDisplayed
import com.backbase.android.uitest.screen.common.waitForView
import org.hamcrest.Matchers.allOf
import org.hamcrest.Matchers.not
import java.util.concurrent.TimeUnit

fun <T> userProfileScreen(
    func: UserProfileScreenRobot.() -> T
): T = with(UserProfileScreenRobot()) {
    return func()
}

class UserProfileScreenRobot {
    private val emailAddressCardContent: ViewInteraction = onView(
        allOf(
            withId(R.id.userProfileJourney_personalInformationScreen_cardContent_recyclerView),
            isDescendantOfA(withId(R.id.userProfileJourney_personalInformationScreen_emailCard))
        )
    )

    private val phoneCardContent: ViewInteraction = onView(
        allOf(
            withId(R.id.userProfileJourney_personalInformationScreen_cardContent_recyclerView),
            isDescendantOfA(withId(R.id.userProfileJourney_personalInformationScreen_phoneNumberCard))
        )
    )

    private val addressCardContent: ViewInteraction =
        onView(
            allOf(
                withId(R.id.userProfileJourney_personalInformationScreen_cardContent_recyclerView),
                isDescendantOfA(withId(R.id.userProfileJourney_personalInformationScreen_addressCard)),
            ),
        )

    private fun waitForDisplay() {
        waitForView(
            R.id.userProfileJourney_personalInformationScreen_scrollingContainer,
            screenDisplayTimeout,
            TimeUnit.SECONDS
        )
    }

    fun screenIsDisplayed() {
        waitForDisplay()
        onView(withId(R.id.userProfileJourney_personalInformationScreen_container))
            .isDisplayed()
    }

    fun tapOnAddEmailAddress() {
        waitForView(R.id.userProfileJourney_personalInformationScreen_emailCard,2,TimeUnit.SECONDS)
        onView(
            allOf(
                withId(R.id.userProfileJourney_personalInformationScreen_addDataTitle),
                isDescendantOfA(withId(R.id.userProfileJourney_personalInformationScreen_emailCard))
            )
        ).perform(click())
    }

    fun tapOnAddPhoneNumber() {
        waitForDisplay()
        onView(
            allOf(
                withId(R.id.userProfileJourney_personalInformationScreen_addDataTitle),
                isDescendantOfA(withId(R.id.userProfileJourney_personalInformationScreen_phoneNumberCard))
            )
        ).perform(click())
    }

    private fun getTypeViewInteraction(
        @IdRes rootViewId: Int,
        type: String,
        isPrimary: Boolean
    ): ViewInteraction {
        return onView(
            allOf(
                isDescendantOfA(withId(rootViewId)),
                withText(type),
                if (isPrimary) {
                    withText(PRIMARY_TITLE)
                } else {
                    not(withText(PRIMARY_TITLE))
                }
            )
        )
    }

    private fun getValueViewInteraction(
        @IdRes rootViewId: Int,
        value: String
    ): ViewInteraction {
        return onView(allOf(isDescendantOfA(withId(rootViewId)), withText(value)))
    }

    fun isEmailVisible(email: String, type: String, isPrimary: Boolean = false): Boolean {
        waitForDisplay()
        return getTypeViewInteraction(emailCardId, type, isPrimary).isDisplayed() &&
                getValueViewInteraction(emailCardId, email).isDisplayed()
    }

    fun isEmailNotVisible(email: String, type: String, isPrimary: Boolean = false) {
        waitForDisplay()
        getTypeViewInteraction(emailCardId, type, isPrimary).check(doesNotExist())
        getValueViewInteraction(emailCardId, email).check(doesNotExist())
    }

    fun editEmailAddress(emailAddress: String) {
        waitForDisplay()
        onView(withText(emailAddress)).perform(click())
    }

    private fun editLastEmailAddress(itemCount: Int) {
        waitForDisplay()
        emailAddressCardContent.perform(
            RecyclerViewActions.actionOnItemAtPosition<ViewHolder>(itemCount - 1, click())
        )
    }

    private fun editLastPhoneNumber(itemCount: Int) {
        waitForDisplay()
        phoneCardContent.perform(
            RecyclerViewActions.actionOnItemAtPosition<ViewHolder>(itemCount - 1, click())
        )
    }

    fun checkAddressCardIsDisplayed() {
        waitForDisplay()
        addressCardContent.isDisplayed()
    }

    fun isPhoneNumberVisible(
        phoneNumber: String,
        type: String,
        isPrimary: Boolean = false
    ): Boolean {
        waitForDisplay()
        return getTypeViewInteraction(phoneCardId, type, isPrimary).isDisplayed() &&
                getValueViewInteraction(phoneCardId, phoneNumber).isDisplayed()
    }

    fun isAddressVisible(
        address: String,
        type: String,
        isPrimary: Boolean = false
    ): Boolean {
        waitForDisplay()
        return getTypeViewInteraction(addressCardId, type, isPrimary).isDisplayed() &&
                getValueViewInteraction(addressCardId, address).isDisplayed()
    }

    fun isPhoneNumberNotVisible(phoneNumber: String, type: String, isPrimary: Boolean = false) {
        waitForDisplay()
        getTypeViewInteraction(phoneCardId, type, isPrimary).check(doesNotExist())
        getValueViewInteraction(phoneCardId, phoneNumber).check(doesNotExist())
    }

    fun editPhoneNumber(phoneNumber: String) {
        waitForDisplay()
        onView(withText(phoneNumber)).perform(click())
    }

    fun deleteEmailsIfMoreThanOne() {
        waitForDisplay()
        val recyclerViewItemCountAction = GetRecyclerViewItemCountAction()
        emailAddressCardContent.perform(recyclerViewItemCountAction)
        var itemCount = recyclerViewItemCountAction.getItemCount()
        while (itemCount > 1) {
            editLastEmailAddress(itemCount)

            userProfileEmailScreen {
                deleteEmail()
            }
            itemCount--
        }
    }

    fun deletePhonesIfMoreThanOne() {
        waitForDisplay()
        val recyclerViewItemCountAction = GetRecyclerViewItemCountAction()
        phoneCardContent.perform(recyclerViewItemCountAction)
        var itemCount = recyclerViewItemCountAction.getItemCount()
        while (itemCount > 1) {
            editLastPhoneNumber(itemCount)

            userProfilePhoneNumberScreen {
                deletePhoneNumber()
            }
            itemCount--
        }
    }

    fun editingIsDisabled() {
        waitForDisplay()

        isPhoneNumberEditDisabled()
        isEmailAddressEditDisabled()
        isPostalAddressEditDisabled()
    }

    private fun isPhoneNumberEditDisabled() {
        descendantViewIsNotDisplayed(
            R.id.userProfileJourney_personalInformationScreen_phoneNumberCard,
            R.id.userProfileJourney_personalInformationScreen_cardEditIcon
        )

        descendantViewIsNotDisplayed(
            R.id.userProfileJourney_personalInformationScreen_phoneNumberCard,
            R.id.userProfileJourney_personalInformationScreen_addDataTitle
        )
    }

    private fun isEmailAddressEditDisabled() {
        descendantViewIsNotDisplayed(
            R.id.userProfileJourney_personalInformationScreen_emailCard,
            R.id.userProfileJourney_personalInformationScreen_cardEditIcon
        )

        descendantViewIsNotDisplayed(
            R.id.userProfileJourney_personalInformationScreen_emailCard,
            R.id.userProfileJourney_personalInformationScreen_addDataTitle
        )
    }

    private fun isPostalAddressEditDisabled() {
        descendantViewIsNotDisplayed(
            R.id.userProfileJourney_personalInformationScreen_addressCard,
            R.id.userProfileJourney_personalInformationScreen_cardEditIcon
        )

        descendantViewIsNotDisplayed(
            R.id.userProfileJourney_personalInformationScreen_addressCard,
            R.id.userProfileJourney_personalInformationScreen_addDataTitle
        )
    }

    private companion object {
        const val screenDisplayTimeout = 5 // in seconds
        const val PRIMARY_TITLE = "(Primary)"
        val emailCardId = R.id.userProfileJourney_personalInformationScreen_emailCard
        val phoneCardId = R.id.userProfileJourney_personalInformationScreen_phoneNumberCard
        val addressCardId = R.id.userProfileJourney_personalInformationScreen_addressCard
    }
}