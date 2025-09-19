/*
 * Created by Backbase R&D B.V. on 16/09/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.pockets

import androidx.core.os.bundleOf
import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.pockets.PocketsJourney
import com.backbase.android.retail.journey.pockets.PocketsJourneyArguments
import com.backbase.android.retail.journey.pockets.PocketsLaunchScreen
import com.backbase.android.retail.journey.pockets.overview.OverviewScreenOnCreateNavigationAction
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.journey.households.targetLegalEntityIdentifier

/**
 * An implementation of [OverviewScreenOnCreateNavigationAction] that navigates to the pockets journey.
 *
 * @property appRouting The [AppRouting] instance to be used to navigate to the pockets journey.
 */
internal class OverviewScreenOnCreateNavigationActionImpl(
    private val appRouting: AppRouting,
) : OverviewScreenOnCreateNavigationAction {

    override fun navigate() {
        val bundle = bundleOf(
            PocketsJourney.START_DESTINATION_ARGS to PocketsJourneyArguments {
                pocketsLaunchScreen = PocketsLaunchScreen.CREATE_POCKET
                legalEntityId = targetLegalEntityIdentifier()
            }
        )

        appRouting.getNavController().navigate(R.id.action_to_pocketsJourney, bundle)
    }
}
