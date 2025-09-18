package com.backbase.android.uitest.screen.cards.travel_notice

import com.backbase.android.retail.journey.cardsmanagement.R
import com.backbase.android.uitest.screen.cards.travel_notice.components.TravelNoticeItem
import com.backbase.android.uitest.screen.common.KViewsExtension.checkCondition
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.MatcherAssert.assertThat

object TravelNoticeOverviewScreen : Screen<TravelNoticeOverviewScreen>() {

    private val createNewTravelNoticeActionBtn = KButton {
        withText(R.string.cardsManagement_travelNotice_travelNoticeScreen_labels_createNewNotice)
        withId(R.id.state_view_primary_action)
    }
    private val createNewTravelNoticeListBtn = KButton { withId(R.id.cardsManagementJourney_travelNoticeOverview_createNewNoticeAction) }
    private val deleteTravelNoticeDialogTitleTxt =  KTextView { withText(R.string.cardsManagement_travelNotice_travelNoticeScreen_labels_deleteConfirmationDialog_title) }
    private val deleteTravelNoticeDialogMessageTxt = KTextView { withText(R.string.cardsManagement_travelNotice_travelNoticeScreen_labels_deleteConfirmationDialog_message) }
    private val deleteTravelNoticeDialogKeepItBtn = KButton { withText(R.string.cardsManagement_travelNotice_travelNoticeScreen_labels_deleteConfirmationDialog_keepItActionText) }
    private val deleteTravelNoticeDialogDeleteBtn = KButton  { withText(R.string.cardsManagement_travelNotice_travelNoticeScreen_labels_deleteConfirmationDialog_deleteActionText) }
    private val backBtn = KButton { withContentDescription(R.string.cardsManagement_travelNotice_travelNoticeScreen_navigation_back_contentDescription) }
    private val screenTitleTxt = KTextView { withContentDescription(R.string.cardsManagement_travelNotice_travelNoticeScreen_labels_screenTitle) }

    fun validateToolbar() {
        backBtn.isDisplayed()
        screenTitleTxt.isDisplayed()
    }

    fun tapOnCreateNewTravelNoticeToolbarItem() {
        if (createNewTravelNoticeActionBtn.checkCondition { isDisplayed() }) {
            createNewTravelNoticeActionBtn.click()
        } else {
            createNewTravelNoticeListBtn.click()
        }
    }

    fun hasTravelNoticeList(): Boolean {
        if (createNewTravelNoticeActionBtn.checkCondition { isDisplayed() }) {
            return false
        }
        return TravelNoticeItem().isTravelNoticeListDisplayed()
    }

    fun tapOnDeleteDialogAction() {
        deleteTravelNoticeDialogDeleteBtn {
            isDisplayed()
            click()
        }
    }

    fun hasDeleteDialogWarning() {
        deleteTravelNoticeDialogTitleTxt.isDisplayed()
        deleteTravelNoticeDialogMessageTxt.isDisplayed()
        deleteTravelNoticeDialogKeepItBtn.isDisplayed()
        deleteTravelNoticeDialogDeleteBtn.isDisplayed()
    }

    fun validateIfTravelNoticeIsDeleted(departureDate: String, returnDate: String, contactNumber: String): Boolean {
        val createNewTravelNoticeButtonState = createNewTravelNoticeActionBtn.checkCondition { isDisplayed() }
        if (createNewTravelNoticeButtonState) {
            assertThat(
                "Expected the 'Create New Travel Notice' button to be displayed when no travel notice is present",
                createNewTravelNoticeButtonState
            )
            return true
        } else {
            val isExist = TravelNoticeItem(contactNumber = contactNumber, departureDate = departureDate,
                returnDate = returnDate).isExist()
            assertThat("Expected no travel notice with contact number $contactNumber and/or dates $departureDate - $returnDate",
                !isExist)
            return !isExist
        }
    }

    fun travelNoticeItemWith(contactNumber: String? = null, departureDate: String? = null,
        returnDate: String? = null, func: TravelNoticeItem.() -> Unit
    ): TravelNoticeItem {
        return TravelNoticeItem(contactNumber = contactNumber, departureDate = departureDate,
            returnDate = returnDate).apply(func)
    }

    fun travelNoticeItemAt(position: Int, func: TravelNoticeItem.() -> Unit): TravelNoticeItem {
        return TravelNoticeItem(position).apply(func)
    }
}