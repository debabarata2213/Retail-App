package com.backbase.modelbank.retailbankingapp.journey.digitalinvestingtrading

import android.os.Bundle
import com.backbase.android.app.AppRouting
import com.backbase.android.wealth.journey.digitalinvesting.DigitalInvestingJourney
import com.backbase.android.wealth.journey.digitalinvesting.DigitalInvestingJourneyInstanceId
import com.backbase.modelbank.retailbankingapp.R

/**
 * Internal util extension for [DigitalInvestingJourney] navigation. Simply not to duplicate
 * parameters
 *
 * @param startDestId is an id among the [DigitalInvestingJourney] screens. Basically am Id of screen.
 * @param startDestArgs is a start destination arguments of the screen that we are trying to pass.
 * @param instanceIdName is a name of the [DigitalInvestingJourneyInstanceId], that should be created
 * during creating a new instance of the [DigitalInvestingJourney].
 */
internal fun AppRouting.navigateToInvestment(
    startDestId: Int,
    startDestArgs: Bundle? = null,
    instanceIdName: String? = null,
) {
    getNavController().navigate(
        R.id.action_to_digitalInvestingTradingJourney,
        prepareJourneyArgs(startDestId, startDestArgs, instanceIdName)
    )
}

private fun prepareJourneyArgs(
    startDestId: Int,
    startDestArgs: Bundle? = null,
    instanceIdName: String? = null,
): Bundle {
    return DigitalInvestingJourney.buildArgs(
        startDestArgs = startDestArgs,
        startDestination = startDestId,
        instanceId = instanceIdName?.let { DigitalInvestingJourneyInstanceId.Custom(instanceIdName) }
    )
}