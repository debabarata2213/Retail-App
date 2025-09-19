package com.backbase.modelbank.retailbankingapp.tests.appointments.self_serve_appointments.customer_can_book_a_meeting_with_the_bank_via_appointments

import com.backbase.android.uitest.screen.appointments.AppointmentScreen
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.help.HelpScreen
import com.backbase.modelbank.retailbankingapp.screen.TopBar
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import org.junit.After
import org.junit.Before
import org.junit.Test

class AppointmentFlowTest: BaseTest() {

    @Before
    fun setUp() {
        application(appInitializationRule) {
            TopBar {
                openHelp()
            }
            HelpScreen {
                openAppointment()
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
    fun givenAppointmentJourneyOpened_ThenAppointmentWebViewIsDisplayed() =
        run {
            AppointmentScreen {
                verifyAppointmentWebView()
            }
        }
}