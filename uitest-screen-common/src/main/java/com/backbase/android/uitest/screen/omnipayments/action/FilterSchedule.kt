package com.backbase.android.uitest.screen.omnipayments.action

import com.backbase.android.business.journey.managepayments.R
import com.backbase.android.business.journey.managepayments.usecase.model.PaymentMode

enum class FilterSchedule(val value: PaymentMode, val switchId: Int) {

    ONE_OFF(PaymentMode.SINGLE, R.id.checkBoxScheduleOneOff),
    STANDING(PaymentMode.RECURRING, R.id.checkBoxScheduleStanding)
}