/*
 * Created by Backbase R&D B.V. on 16/09/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.pockets

import androidx.core.os.bundleOf
import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.pockets.PocketsJourney
import com.backbase.android.retail.journey.pockets.PocketsJourneyArguments
import com.backbase.android.retail.journey.pockets.PocketsLaunchScreen
import com.backbase.android.retail.journey.pockets.overview.OverviewPocketSelectedExitParams
import com.backbase.android.retail.journey.pockets.overview.OverviewScreenOnPocketSelectedAction
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.journey.households.targetLegalEntityIdentifier

/**
 * An implementation of [OverviewScreenOnPocketSelectedAction] that navigates to the pockets journey.
 *
 * @property appRouting The [AppRouting] instance to be used to navigate to the pockets journey.
 */
internal class OverviewScreenOnPocketSelectedActionImpl(
    private val appRouting: AppRouting,
) : OverviewScreenOnPocketSelectedAction {

    override fun navigate(exitParams: OverviewPocketSelectedExitParams) {
        // because [PocketsJourney] tries to unwrap bundle as bundle not parcelable(twice)
        // and it causes exception logs in the logcat, we need to wrap it in another bundle.
        val bundle = bundleOf(
            PocketsJourney.START_DESTINATION_ARGS to PocketsJourneyArguments {
                pocketsLaunchScreen = PocketsLaunchScreen.POCKET_DETAILS
                pocket = exitParams.pocket
                legalEntityId = targetLegalEntityIdentifier()
            }
        )

        appRouting.getNavController().navigate(R.id.action_to_pocketsJourney, bundle)
    }
}
