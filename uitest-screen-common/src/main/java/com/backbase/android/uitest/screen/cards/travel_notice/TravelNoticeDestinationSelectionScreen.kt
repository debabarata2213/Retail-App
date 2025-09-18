package com.backbase.android.uitest.screen.cards.travel_notice

import android.view.View
import com.backbase.android.retail.journey.cardsmanagement.R
import com.backbase.android.uitest.screen.common.KViewsExtension.checkCondition
import com.backbase.android.uitest.screen.common.getText
import io.github.kakaocup.kakao.check.KCheckBox
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import org.hamcrest.Matcher

object TravelNoticeDestinationSelectionScreen : Screen<TravelNoticeDestinationSelectionScreen>() {

    private val doneBtn = KButton { withText(R.string.cardsManagement_travel_destinationSelectionScreen_labels_menu_done) }
    private val destinationList = KRecyclerView({ withId(R.id.cardsManagementJourney_travelDestinationSelectionScreen_recyclerView) }, itemTypeBuilder = {
        itemType(::DestinationItem)
    })
    private class DestinationItem(parent: Matcher<View>) : KRecyclerItem<DestinationItem>(parent) {
        val destinationCheckbox = KCheckBox(parent) {
            withId(R.id.card_management_journey_travelDestinationItem_checkBox)
        }
        fun getValue(): String {
            return destinationCheckbox.view.interaction.getText()
        }
        fun selectUnselectDestination(checked: Boolean) {
            if (checked && destinationCheckbox.checkCondition { isNotChecked() }) {
                destinationCheckbox {
                    click()
                    isChecked()
                }
            }
            if (!checked && destinationCheckbox.checkCondition { isChecked() }) {
                destinationCheckbox {
                    click()
                    isNotChecked()
                }
            }
        }
    }

    fun checkTravelDestinationByName(name: String) {
        selectTravelDestinationByValue(name, true)
    }

    fun uncheckTravelDestinationByName(name: String) {
        selectTravelDestinationByValue(name, false)
    }

    fun checkMultipleTravelDestinationsFromList(destinations: MutableList<String>) {
        for (destination in destinations) {
            checkTravelDestinationByName(destination)
        }
    }

    fun uncheckMultipleTravelDestinationsFromList(destinations: MutableList<String>) {
        for (destination in destinations) {
            uncheckTravelDestinationByName(destination)
        }
    }

    fun tapOnDoneButton() {
        doneBtn {
            isDisplayed()
            isClickable()
            click()
        }
    }

    private fun selectTravelDestinationByValue(value: String, checked: Boolean) {
        val targetDestination = destinationList.childWith<DestinationItem> {
            withDescendant { withText(value) }
        }
        targetDestination {
            scrollTo()
            selectUnselectDestination(checked)
        }
    }
}