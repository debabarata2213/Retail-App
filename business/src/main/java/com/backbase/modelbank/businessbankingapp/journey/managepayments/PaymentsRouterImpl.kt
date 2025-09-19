package com.backbase.modelbank.businessbankingapp.journey.managepayments

import android.os.Bundle
import androidx.navigation.NavDirections
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.android.business.journey.common.extensions.setBottomNavigationBehaviour
import com.backbase.android.business.journey.common.navigation.BottomNavigationMode.HIDE
import com.backbase.android.business.journey.managepayments.navigation.PaymentsRoutingDirections
import com.backbase.android.business.journey.managepayments.router.PaymentsRouter

internal class PaymentsRouterImpl(
    private val bundleFactory: () -> Bundle = ::Bundle
) : PaymentsRouter(bundleFactory) {

    override fun newPaymentScreenEnter(): NavDirections =
        PaymentsRoutingDirections(
            R.id.action_show_payment_wizard,
            bundleFactory().apply {
                setBottomNavigationBehaviour(HIDE)
            }
        )
}