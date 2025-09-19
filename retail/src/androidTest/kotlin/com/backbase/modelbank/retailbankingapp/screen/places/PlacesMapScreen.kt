package com.backbase.modelbank.retailbankingapp.screen.places

import androidx.test.espresso.NoMatchingViewException
import com.backbase.android.retail.journey.places.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView

object PlacesMapScreen : Screen<PlacesMapScreen>() {

    private val mapView = KView { withId(R.id.rpj_mapView) }
    private val rpi = KView { withId(R.id.rpj_navHostFragmentContainer) }
    private val negativeBtn = KTextView { withText(R.string.rpj_places_maps_rationale_alert_negative_button_text)}

    private fun waitForMapViewDisplay() {
        mapView.isDisplayed()
    }

    private fun waitForDisplay() {
        rpi.isDisplayed()
    }

    fun denyLocationPermission() {
        waitForMapViewDisplay()
        KButton { withText("DON'T ALLOW") }.click()
        //clickDenyPermissionAlert()
    }

    fun denyRationaleAlert(): Boolean {
        return try {
            negativeBtn.isDisplayed()
            negativeBtn.click()
            true
        } catch (exception: NoMatchingViewException) {
            false
        }
    }

    fun checkNoResultsFoundAlert() : Boolean {
        return try {
            KView { withText(R.string.rpj_places_maps_no_results_found_title) }.isDisplayed()
            true
        } catch (exception: NoMatchingViewException) {
            false
        }
    }

    fun clickOkOnNoResultFoundAlert() {
        KButton { withText(R.string.rpj_places_maps_no_results_found_action_button_title) }.click()
    }

    fun checkMapViewVisible() {
        waitForMapViewDisplay()
        mapView.isDisplayed()
    }

    fun tapSearchButton() {
        KButton { withContentDescription(R.string.rpj_search_place_title) }.click()
    }

    fun verifySearchScreenIsOpened() {
        KView { withContentDescription("Powered by Google") }.isDisplayed()
    }
}