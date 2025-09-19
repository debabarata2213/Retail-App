package com.backbase.android.uitest.screen.help

import android.view.View
import com.backbase.android.uitest.screen.R
import com.backbase.android.retail.journey.more.R as mR
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher

object HelpScreen: Screen<HelpScreen>() {

    private val messagesBtn =
        KButton { withContentDescription(R.string.usApp_moreMenu_item_messages_title) }
    private val placesBtn =
        KButton { withContentDescription(R.string.usApp_moreMenu_item_places_title) }
    private val rtcBtn = KButton { withContentDescription(R.string.usApp_moreMenu_item_rtc_title) }
    private val appointmentBtn = KButton {withContentDescription(R.string.usApp_moreMenu_item_appointments_title) }

    fun openMessages() {
        messagesBtn.click()
    }

    fun openPlaces() {
        placesBtn.click()
    }

    fun openLiveChat() {
        entryPointsRecycler.childWith<Item> {
            withDescendant {
                withText(R.string.usApp_moreMenu_item_rtc_title)
            }
        }.click()
    }

    fun openAppointment() {
        appointmentBtn.click()
    }

    fun checkIfHelpScreenIsDisplayed() {
        messagesBtn.isDisplayed()
        placesBtn.isDisplayed()
        rtcBtn.isDisplayed()
        appointmentBtn.isDisplayed()
    }

    private val entryPointsRecycler = KRecyclerView(
        builder = {
            withId(mR.id.menu_item_list)
            isDescendantOfA {
                withId(mR.id.menu_section_list)
            }
        },
        itemTypeBuilder = { itemType(::Item) }
    )

    internal class Item(parent: Matcher<View>) : KRecyclerItem<Item>(parent) {
        val title = KTextView(parent) {
            withId(mR.id.title)
            withSibling { withId(mR.id.subtitle) }
        }
    }
}