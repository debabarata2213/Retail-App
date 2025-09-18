/*
* Created by Backbase R&D B.V. on 26/09/2024.
*/
package com.backbase.modelbank.businessbankingapp.journey.omnipayments

import androidx.navigation.NavController
import com.backbase.android.business.journey.omnipayments.navigation.OmniPaymentRouting

internal class OmniPaymentRouter: OmniPaymentRouting {

    private var navController: NavController? = null

    override fun setNavController(navController: NavController?) { this.navController = navController }

    override fun exitNavController(): NavController? = navController

}