package com.backbase.modelbank.retailbankingapp.screen.deposit

import com.backbase.android.retail.journey.rdh.model.Amount
import java.math.BigDecimal

/**
 * Constants that is used in [RDCJourney] and [RemoteDepositHistoryJourney] UI tests
 */
object DepositJourneyConstants {
    const val textVerifiedCheck = "Verified Check"
    const val textUnverifiedCheck = "Unverified Check"
    const val textRejectedCheck = "Rejected Check"
    val checkAmount3 = Amount(BigDecimal.valueOf(3), "USD")
    const val checkAmount3Text = "3"
    const val checkAmount35Text = "35"
    const val checkMaximumAmount = "11111"

}