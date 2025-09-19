package com.backbase.modelbank.businessbankingapp.tests.appointments

import com.backbase.android.uitest.screen.appointments.AppointmentScreen
import com.backbase.android.uitest.screen.moremenu.moreMenuScreen
import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.modelbank.businessbankingapp.tests.common.HeaderTab
import org.junit.Before
import org.junit.Test

class AppointmentFlowTest : BaseTest() {

    @Before
    fun setUp() {
        authorize()
        HeaderTab {
            tapOnAvatar()
        }
        moreMenuScreen {
            waitForDisplay(R.id.more_journey_container)
            tapAppointmentsButton(R.string.bb_more_menu_item_title_appointments)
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