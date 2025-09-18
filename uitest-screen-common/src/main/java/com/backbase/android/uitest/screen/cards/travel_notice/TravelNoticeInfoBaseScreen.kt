package com.backbase.android.uitest.screen.cards.travel_notice

import androidx.test.espresso.matcher.ViewMatchers
import com.backbase.android.retail.journey.cardsmanagement.R
import com.backbase.android.uitest.screen.cards.travel_notice.components.TravelNoticeCardItem
import com.backbase.android.uitest.screen.common.getText
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.MatcherAssert.assertThat
import org.hamcrest.Matchers.anyOf

open class TravelNoticeInfoBaseScreen : Screen<TravelNoticeInfoBaseScreen>() {

    private val travelDetailsSectionTitleTxt = KTextView { withMatcher(
        anyOf(
            ViewMatchers.withText(R.string.cardsManagement_travelNotice_travelNoticeReviewScreen_labels_subtitle),
            ViewMatchers.withText(R.string.cardsManagement_travelNotice_travelNoticeVisualizationScreen_labels_subtitle)
        )
    )}
    private val destinationsTitleTxt = KTextView { withMatcher(
        anyOf(
            ViewMatchers.withId(R.id.cardsManagementJourney_travelNoticeReviewScreen_destinations_titleTextView),
            ViewMatchers.withId(R.id.cardsManagementJourney_travelNoticeVisualizationScreen_destinations_titleTextView)
        )
    )}
    private val destinationsValueTxt = KTextView { withMatcher(
        anyOf(
            ViewMatchers.withId(R.id.cardsManagementJourney_travelNoticeReviewScreen_destinations_valueTextView),
            ViewMatchers.withId(R.id.cardsManagementJourney_travelNoticeVisualizationScreen_destinations_valueTextView)
        )
    )}
    private val departureDateTitleTxt = KTextView { withMatcher(
        anyOf(
            ViewMatchers.withId(R.id.cardsManagementJourney_travelNoticeReviewScreen_departureDate_titleTextView),
            ViewMatchers.withId(R.id.cardsManagementJourney_travelNoticeVisualizationScreen_departureDate_titleTextView)
        )
    )}
    private val departureDateValueTxt = KTextView { withMatcher(
        anyOf(
            ViewMatchers.withId(R.id.cardsManagementJourney_travelNoticeReviewScreen_departureDate_valueTextView),
            ViewMatchers.withId(R.id.cardsManagementJourney_travelNoticeVisualizationScreen_departureDate_valueTextView)
        )
    )}
    private val returnDateTitleTxt = KTextView { withMatcher(
        anyOf(
            ViewMatchers.withId(R.id.cardsManagementJourney_travelNoticeReviewScreen_returnDate_titleTextView),
            ViewMatchers.withId(R.id.cardsManagementJourney_travelNoticeVisualizationScreen_returnDate_titleTextView)
        )
    )}
    private val returnDateValueTxt = KTextView { withMatcher(
        anyOf(
            ViewMatchers.withId(R.id.cardsManagementJourney_travelNoticeReviewScreen_returnDate_valueTextView),
            ViewMatchers.withId(R.id.cardsManagementJourney_travelNoticeVisualizationScreen_returnDate_valueTextView)
        )
    )}
    private val contactNumberTitleTxt = KTextView { withMatcher(
        anyOf(
            ViewMatchers.withId(R.id.cardsManagementJourney_travelNoticeReviewScreen_contactNumber_titleTextView),
            ViewMatchers.withId(R.id.cardsManagementJourney_travelNoticeVisualizationScreen_contactNumber_titleTextView)
        )
    )}
    private val contactNumberValueTxt = KTextView { withMatcher(
        anyOf(
            ViewMatchers.withId(R.id.cardsManagementJourney_travelNoticeReviewScreen_contactNumber_valueTextView),
            ViewMatchers.withId(R.id.cardsManagementJourney_travelNoticeVisualizationScreen_contactNumber_valueTextView)
        )
    )}

    private val selectedCardSectionTitleTxt = KTextView { withMatcher(
        anyOf(
            ViewMatchers.withText(R.string.cardsManagement_travelNotice_travelNoticeReviewScreen_labels_selectedCards_title),
            ViewMatchers.withText(R.string.cardsManagement_travelNotice_travelNoticeVisualizationScreen_labels_selectedCards_title)
        )
    )}


    fun validateDestinations(destinations: MutableList<String>) {
        destinationsTitleTxt.isDisplayed()
        destinationsValueTxt {
            isDisplayed()
            hasText(destinations.joinToString(separator = ", "))
        }
    }

    fun validateDepartureDate(departureDate: String) {
        departureDateTitleTxt.isDisplayed()
       departureDateValueTxt {
            isDisplayed()
            hasText(departureDate)
        }
    }

    fun validateReturnDate(returnDate: String) {
        returnDateTitleTxt.isDisplayed()
        returnDateValueTxt {
            isDisplayed()
            hasText(returnDate)
        }
    }

    fun validateContactNumber(contactNumber: String) {
        contactNumberTitleTxt.isDisplayed()
        contactNumberValueTxt {
            isDisplayed()
            val contactNumberValue = view.interaction.getText().replace("[()\\-\\s]".toRegex(), "")
            assertThat(
                "The contact number is not equal to $contactNumber (found contact number is $contactNumberValue)",
                contactNumber == contactNumberValue
            )
        }
    }

    fun validateTravelDetailsAndSelectedCardTitles() {
        travelDetailsSectionTitleTxt.isDisplayed()
        selectedCardSectionTitleTxt.isDisplayed()
    }

    fun cardItemAtPosition(position: Int, func: TravelNoticeCardItem.() -> Unit): TravelNoticeCardItem {
        return TravelNoticeCardItem(position).apply(func)
    }

}