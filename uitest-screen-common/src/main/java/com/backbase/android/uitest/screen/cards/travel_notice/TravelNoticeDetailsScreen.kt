package com.backbase.android.uitest.screen.cards.travel_notice

import androidx.test.espresso.matcher.ViewMatchers
import com.backbase.android.uitest.screen.R
import com.backbase.android.retail.journey.cardsmanagement.R as cardsR
import io.github.kakaocup.kakao.chipgroup.KChipGroup
import io.github.kakaocup.kakao.edit.KEditText
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import com.backbase.android.uitest.screen.common.DateFormatter.getFormattedDateString
import com.backbase.android.uitest.screen.common.KViewsExtension.checkCondition
import com.backbase.android.retail.journey.test.viewActions.ChipViewActions.closeChip
import io.github.kakaocup.kakao.chip.KChip
import org.hamcrest.Matchers.anyOf
import java.util.Calendar
import java.util.Date
import com.google.android.material.R as materialR

object TravelNoticeDetailsScreen : Screen<TravelNoticeDetailsScreen>() {

    private val titleTxt = KTextView { withContentDescription(cardsR.string.cardsManagement_travelNotice_travelNoticeDetailsScreen_labels_screenTitle) }
    private val backBtn = KTextView { withContentDescription(cardsR.string.cardsManagement_travelNotice_travelNoticeDetailsScreen_navigation_back_contentDescription) }
    private val selectDestinationBtn = KButton { withId(cardsR.id.cardsManagementJourney_travelNoticeDetailsScreen_selectDestinationButton) }
    private val departureDateBtn = KButton { withId(cardsR.id.cardsManagementJourney_travelNoticeDetailsScreen_departureDateValue) }
    private val returnDateBtn = KButton { withId(cardsR.id.cardsManagementJourney_travelNoticeDetailsScreen_returnDateValue) }
    private val travelNoticeBtn = KButton { withId(cardsR.id.cardsManagementJourney_travelNoticeDetailsScreen_button) }
    private val contactNumberInput = KEditText { withId(cardsR.id.cardsManagementJourney_travelNoticeDetailsScreen_contactNumberValue) }
    private val destinationsChipGroup = KChipGroup { withId(cardsR.id.cardsManagementJourney_travelNoticeDetailsScreen_selectDestinationsChipGroup) }
    private val editDestinationsBtn = KButton { withId(cardsR.id.cardsManagementJourney_travelNoticeDetailsScreen_editSelectedDestinationsButton) }
    private val calendarChangeToNextMonthBtn = KButton { withId(materialR.id.month_navigation_next) }
    private val calendarChangeToPreviousMonthBtn = KButton { withId(materialR.id.month_navigation_previous) }

    fun validateToolbar() {
        titleTxt.isDisplayed()
        backBtn.isDisplayed()
    }

    fun enterContactNumber(contactNumber: String) {
        contactNumberInput.replaceText(contactNumber)
        closeSoftKeyboard()
    }

    fun validateDestinationChipWithText(text: String) {
        destinationsChipGroup.hasChip(text)
    }

    fun removeDestinationChipWithText(text: String) {
        val destinationChip = KChip {
            withText(text)
        }
        destinationChip {
            isDisplayed()
            view.perform(closeChip())
        }
    }

    fun validateSelectedDestinations(destinations: MutableList<String>) {
        for (destination in destinations) {
            validateDestinationChipWithText(destination)
        }
    }

    fun tapOnSelectDestinationButton() {
        selectDestinationBtn {
            isDisplayed()
            isClickable()
            click()
        }
    }

    fun tapOnDepartureDateButton() {
        departureDateBtn {
            isDisplayed()
            isClickable()
            click()
        }
    }

    fun validateDepartureDateValue(date: String) {
        departureDateBtn {
            isDisplayed()
            hasText(date)
        }
    }

    fun validateReturnDateValue(date: String) {
        returnDateBtn {
            isDisplayed()
            hasText(date)
        }
    }

    fun validateContactNumberValue(contactNumber: String) {
        contactNumberInput {
            isDisplayed()
            hasText(contactNumber)
        }
    }

    fun selectDayInCalendarAndReturnDateString(date: Date = Calendar.getInstance().time, addDays: Int = 0): String {
        val calendar = Calendar.getInstance()
        calendar.time = date
        calendar.add(Calendar.DAY_OF_YEAR, addDays)
        val dayBtn = getDayButton(calendar.time)
        if (!dayBtn.checkCondition { isDisplayed() }) {
            calendarChangeToNextMonthBtn.click()
        }
        dayBtn.click()
        KButton { withText(R.string.ok) }.click()
        return getFormattedDateString(calendar.time, "MMM dd, yyyy")!!
    }

    fun validateDayIsDisabledInCalendar(date: Date, addDays: Int = 0) {
        val calendar = Calendar.getInstance()
        calendar.time = date
        calendar.add(Calendar.DAY_OF_YEAR, addDays)
        val dayBtn = getDayButton(calendar.time)
        if (!dayBtn.checkCondition { isDisplayed() }) {
            calendarChangeToPreviousMonthBtn.click()
        }
        dayBtn.isDisabled()
    }

    fun tapOnReturnDateButton() {
        returnDateBtn {
            isDisplayed()
            isClickable()
            click()
        }
    }

    fun tapOnContinueButton() {
        travelNoticeBtn {
            isDisplayed()
            isClickable()
            click()
        }
    }

    fun tapEditDestinationsBtn() {
        editDestinationsBtn {
            isDisplayed()
            isClickable()
            click()
        }
    }

    private fun getDayButton(date: Date): KButton {
        val dayUS = getFormattedDateString(date, "EEEE, MMMM d")
        val dayGB = getFormattedDateString(date, "EEEE, d MMMM")
        return KButton { withMatcher(
            anyOf(
                ViewMatchers.withContentDescription(dayUS),
                ViewMatchers.withContentDescription(dayGB),
            )
        )}
    }
}