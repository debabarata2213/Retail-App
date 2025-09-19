/*
 * Created by Backbase R&D B.V. on 16/09/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.pockets

import androidx.core.os.bundleOf
import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.pockets.PocketsInstanceId
import com.backbase.android.retail.journey.pockets.PocketsJourney
import com.backbase.android.retail.journey.pockets.PocketsJourneyArguments
import com.backbase.android.retail.journey.pockets.PocketsLaunchScreen
import com.backbase.android.retail.journey.pockets.tile.overview.PocketsTileOnPocketSelectedNavigationAction
import com.backbase.android.retail.journey.pockets.tile.overview.PocketsTilePocketSelectedExitParams
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.journey.households.targetLegalEntityIdentifier

/**
 * An implementation of [PocketsTileOnPocketSelectedNavigationAction] that navigates to the pockets journey.
 *
 * @property appRouting The [AppRouting] instance used to navigate to the pockets journey.
 * @property instanceId The [PocketsInstanceId] used to navigate to the pockets journey.
 */
internal class PocketsTileOnPocketSelectedActionImpl(
    private val appRouting: AppRouting,
    private val instanceId: PocketsInstanceId? = null
) : PocketsTileOnPocketSelectedNavigationAction {

    override fun navigate(exitParams: PocketsTilePocketSelectedExitParams) {
        val bundle = bundleOf(
            PocketsJourney.START_DESTINATION_ARGS to PocketsJourneyArguments {
                pocketsLaunchScreen = PocketsLaunchScreen.POCKET_DETAILS
                pocket = exitParams.pocket
                legalEntityId = targetLegalEntityIdentifier()
            },
            PocketsJourney.INSTANCE_ID to instanceId
        )

        appRouting.getNavController().navigate(
            R.id.action_to_pocketsJourney,
            bundle
        )
    }
}
