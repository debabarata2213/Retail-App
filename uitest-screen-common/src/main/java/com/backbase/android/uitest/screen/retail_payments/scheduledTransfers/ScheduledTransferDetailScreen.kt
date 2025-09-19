package com.backbase.android.uitest.screen.retail_payments.scheduledTransfers

import com.backbase.android.retail.journey.payments.upcoming.R
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton

object ScheduledTransferDetailScreen : Screen<ScheduledTransferDetailScreen>() {

    private val cancelBtn = KButton { withId(R.id.delete_button) }
    private val cancelTransferPopupBtn = KButton { withText(R.string.upcoming_payments_alerts_delete_payment_options_delete_title) }
    private val editBtn = KButton { withId(R.id.edit_button_layout) }

    fun tapOnCancel() {
        cancelBtn.click()
    }

    fun tapOnCancelTransferOnPopup() {
        cancelTransferPopupBtn.click()
    }

    fun tapOnEdit() {
        editBtn.click()
    }

    fun tapOnBack() {
        pressBack()
    }
}