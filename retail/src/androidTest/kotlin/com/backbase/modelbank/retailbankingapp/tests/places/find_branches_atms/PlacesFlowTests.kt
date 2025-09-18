package com.backbase.modelbank.retailbankingapp.tests.places.find_branches_atms

import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.help.HelpScreen
import com.backbase.modelbank.retailbankingapp.screen.TopBar
import com.backbase.modelbank.retailbankingapp.screen.places.PlacesMapScreen
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import org.junit.After
import org.junit.Before
import org.junit.Test

class PlacesFlowTests : BaseTest() {

    @Before
    fun setUp() {
        application(appInitializationRule) {
            TopBar {
                openHelp()
            }
            HelpScreen {
                openPlaces()
            }
        }
    }

    @After
    fun tearDown() {
        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    @Test
    fun givenMoreMenuLaunchedAndUserClickedFindUs_WhenLocationPermissionDenied_ThenMapLoadsWithDefaultLatLng() = run {
        PlacesMapScreen {
            if(denyRationaleAlert()) {
                checkMapViewVisible()
            }
            else {
                if(checkNoResultsFoundAlert()) {
                    clickOkOnNoResultFoundAlert()
                }
                checkMapViewVisible()
            }
        }
    }

    @Test
    fun givenMoreMenuLaunchedAndUserClickedFindUs_WhenUserClickOnSearchIcon_ThenOpenSearchScreen() = run {
        PlacesMapScreen {
            if(denyRationaleAlert()) {
                checkMapViewVisible()
                tapSearchButton()
                verifySearchScreenIsOpened()
            }
            else {
                if(checkNoResultsFoundAlert()) {
                    clickOkOnNoResultFoundAlert()
                }
                checkMapViewVisible()
                tapSearchButton()
                verifySearchScreenIsOpened()
            }
        }
    }
}