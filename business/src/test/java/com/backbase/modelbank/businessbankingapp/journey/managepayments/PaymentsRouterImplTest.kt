package com.backbase.modelbank.businessbankingapp.journey.managepayments

import android.os.Bundle
import com.backbase.android.business.journey.common.extensions.setBottomNavigationBehaviour
import com.backbase.android.business.journey.common.navigation.BottomNavigationMode.HIDE
import com.backbase.android.business.journey.managepayments.navigation.PaymentsRoutingDirections
import com.backbase.modelbank.businessbankingapp.R.id
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.Assert.assertEquals
import org.junit.Test

class PaymentsRouterImplTest {

    private val bundleFactoryMock = mockk<() -> Bundle>()

    private val tested = PaymentsRouterImpl(
        bundleFactoryMock
    )

    @Test
    fun `returns new payment screen entry directions`() {
        val args = mockk<Bundle>(relaxed = true)
        val expected = PaymentsRoutingDirections(id.action_show_payment_wizard, args)

        every { bundleFactoryMock() } returns args

        val result = tested.newPaymentScreenEnter()

        verify { args.setBottomNavigationBehaviour(HIDE) }
        assertEquals(expected, result)
    }
}