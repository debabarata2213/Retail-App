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
import com.backbase.android.retail.journey.pockets.tile.overview.PocketsOverviewTileExitParams
import com.backbase.android.retail.journey.pockets.tile.overview.PocketsTileViewAllNavigationAction
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.journey.households.targetLegalEntityIdentifier

/**
 * An implementation of [PocketsTileViewAllNavigationAction] that navigates to the pockets screen.
 *
 * @property appRouting The [AppRouting] instance to navigate to the pockets journey.
 * @property instanceId The [PocketsInstanceId] of the pockets screen.
 */
internal class PocketsTileViewAllNavigationActionImpl(
    private val appRouting: AppRouting,
    private val instanceId: PocketsInstanceId? = null
) : PocketsTileViewAllNavigationAction {

    override fun navigate(exitParams: PocketsOverviewTileExitParams) {
        appRouting.getNavController().navigate(
            R.id.action_to_pocketsJourney,
            bundleOf(
                PocketsJourney.INSTANCE_ID to instanceId,
                PocketsJourney.START_DESTINATION_ARGS to PocketsJourneyArguments {
                    pocketsLaunchScreen = PocketsLaunchScreen.DEFAULT
                    legalEntityId = targetLegalEntityIdentifier()
                }
            )
        )
    }
}