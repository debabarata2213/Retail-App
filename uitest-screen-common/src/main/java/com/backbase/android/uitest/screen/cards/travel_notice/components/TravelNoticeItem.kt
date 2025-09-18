package com.backbase.android.uitest.screen.cards.travel_notice.components

import android.view.View
import com.backbase.android.retail.journey.cardsmanagement.R
import com.backbase.android.uitest.screen.common.DateFormatter.parseDateFromString
import com.backbase.android.uitest.screen.common.KViewsExtension.checkCondition
import com.backbase.android.uitest.screen.common.getText
import io.github.kakaocup.kakao.image.KImageView
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher
import org.hamcrest.MatcherAssert.assertThat
import java.util.Date

class TravelNoticeItem(
    position: Int? = null,
    contactNumber: String? = null,
    departureDate: String? = null,
    returnDate: String? = null,
) {

    private val position: Int
    private val contactNumber: String
    private val departureDate: String
    private val returnDate: String
    private var travelNoticeItems = KRecyclerView({ withId(R.id.cardsManagementJourney_travelNoticeOverviewScreen_recyclerView) },
        itemTypeBuilder = { itemType(::TravelNoticeItem) })

    init {
        this.contactNumber = contactNumber ?: ""
        this.departureDate = departureDate ?: ""
        this.returnDate = returnDate ?: ""

        if (!contactNumber.isNullOrEmpty()) {
            this.position = getTravelNoticePositionByContactNumber(contactNumber)
        } else if (position != null) {
            this.position = position
        } else {
            this.position = -1
        }
    }

    private class TravelNoticeItem(parent: Matcher<View>) : KRecyclerItem<TravelNoticeItem>(parent) {
        private val datesTxt = KTextView(parent) { withId(R.id.cardsManagementJourney_travelNoticeOverviewItem_datesTextView) }
        private val destinationsTxt = KTextView(parent) { withId(R.id.cardsManagementJourney_travelNoticeOverviewItem_destinationsTextView) }
        private val contactNumberTxt= KTextView(parent) { withId(R.id.cardsManagementJourney_travelNoticeOverviewItem_contactPhoneNumberTextView) }
        private val deleteBtn = KButton(parent) { withId(R.id.cardsManagementJourney_travelNoticeOverviewItem_deleteIcon) }
        private val itemImg = KImageView(parent) { withId(R.id.cardsManagementJourney_travelNoticeOverviewItem_imageView) }

        fun getContactNumber(): String? {
            if (contactNumberTxt.checkCondition { isDisplayed() }) {
                contactNumberTxt.isDisplayed()
                return contactNumberTxt.view.interaction.getText().replace("[()\\-\\s]".toRegex(), "")
            }
           return null
        }

        fun getDates(): Pair<String, String> {
            datesTxt.isDisplayed()
            val dates: List<String> = datesTxt.view.interaction.getText().split(" – ")
            return Pair(dates[0], dates[1])
        }

        fun getDestinationsAsList(): MutableList<String> {
            var destinations = mutableListOf<String>()
            destinationsTxt {
                isDisplayed()
                val destinationsValue = view.interaction.getText()
                destinations = destinationsValue.split(", ").filter { it.isNotEmpty() }.toMutableList()
            }
            return destinations
        }

        fun tapOnDeleteButton() {
            deleteBtn {
                isDisplayed()
                click()
            }
        }

        fun validateTravelNoticeItem() {
            datesTxt.isDisplayed()
            destinationsTxt.isDisplayed()
            deleteBtn.isDisplayed()
            itemImg.isDisplayed()
            if (contactNumberTxt.checkCondition { isDisplayed() }) {
                contactNumberTxt.isDisplayed()
            }
        }

        fun validateDestinations(destinations: MutableList<String>) {
            destinationsTxt {
                isDisplayed()
                hasText(destinations.joinToString(separator = ", "))
            }
        }

        fun validateDates(departureDate: String, returnDate: String) {
            datesTxt {
                isDisplayed()
                hasText("$departureDate – $returnDate")
            }
        }
    }

    fun validateTravelNoticeItem() {
        travelNoticeItems.childAt<TravelNoticeItem>(position) {
            validateTravelNoticeItem()
        }
    }

    fun validateDestinations(destinations: MutableList<String>) {
        travelNoticeItems.childAt<TravelNoticeItem>(position) {
            validateDestinations(destinations)
        }
    }

    fun validateDates(departureDate: String, returnDate: String) {
        travelNoticeItems.childAt<TravelNoticeItem>(position) {
            validateDates(departureDate, returnDate)
        }
    }

    fun getDates(): Pair<String, String> {
        var dates: Pair<String, String> = Pair("", "")
        travelNoticeItems.childAt<TravelNoticeItem>(position) {
            dates =  getDates()
        }
        return dates
    }

    fun getDestinationsAsList(): MutableList<String> {
        var destinations = mutableListOf<String>()
        travelNoticeItems.childAt<TravelNoticeItem>(position) {
            destinations = getDestinationsAsList()
        }
        return destinations
    }

    fun getContactNumber(): String {
        var contactNumber = ""
        travelNoticeItems.childAt<TravelNoticeItem>(position) {
            contactNumber = getContactNumber() ?: ""
        }
        return contactNumber
    }

    fun getCurrentPosition(): Int {
        return position
    }

    fun tapOnDeleteButton() {
        travelNoticeItems.childAt<TravelNoticeItem>(position) {
            tapOnDeleteButton()
        }
    }

    fun openTravelNotice() {
        travelNoticeItems.childAt<TravelNoticeItem>(position) {
            click()
        }
    }

    fun isTravelNoticeListDisplayed(): Boolean {
        return travelNoticeItems.checkCondition { isDisplayed() }
    }

    fun isExist(): Boolean {
        if (contactNumber.isNotEmpty()) {
            val position = getTravelNoticePositionByContactNumber(contactNumber)
            return position != -1
        } else if (departureDate.isNotEmpty() && returnDate.isNotEmpty()) {
            val position = getTravelNoticePositionByDates(departureDate, returnDate)
            return position != -1
        }
        return position != -1
    }

    fun getTravelNoticePositionWithDepartureDateInFuture(date: Date): Int {
        val travelNoticesCount = travelNoticeItems.getSize()
        for(i in 0..< travelNoticesCount) {
            travelNoticeItems.childAt<TravelNoticeItem>(i) {
                val (departureDateStr, returnDateStr) = getDates()
                val  departureDate = parseDateFromString(departureDateStr, "MMM dd, yyyy")
                if (departureDate!!.after(date) || departureDate == date) {
                    return i
                }
            }
        }
        return -1
    }

    private fun getTravelNoticePositionByContactNumber(contactNumber: String): Int {
        var index = -1
        travelNoticeItems.isDisplayed()
        val travelNoticesCount = travelNoticeItems.getSize()
        for(i in 0..< travelNoticesCount) {
            travelNoticeItems.childAt<TravelNoticeItem>(i) {
                val contactNumberVal = getContactNumber()
                if (contactNumberVal == contactNumber) {
                        index = i
                        return index
                }
            }
        }
        return index
    }

   private  fun getTravelNoticePositionByDates(departureDate: String, returnDate: String): Int {
        var index = -1
        val travelNoticesCount = travelNoticeItems.getSize()
        for(i in 0..< travelNoticesCount) {
            travelNoticeItems.childAt<TravelNoticeItem>(i) {
                val datesValue = getDates()
                if (datesValue == Pair(departureDate, returnDate)) {
                    index = i
                    return index
                }
            }
        }
        return index
   }
}