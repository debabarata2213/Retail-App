package com.backbase.android.uitest.screen.appointments

import com.backbase.android.retail.journey.appointments.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.screen.Screen

object AppointmentScreen : Screen<AppointmentScreen>() {

    private val appointmentWebView = KView { withId(R.id.appointments_screen_webView) }

    fun verifyAppointmentWebView() {
        appointmentWebView.isDisplayed()
    }
}
