package com.backbase.modelbank.retailbankingapp.journey.di_dashboard

import android.os.Bundle
import com.backbase.android.app.AppRouting
import com.backbase.android.wealth.journey.diDashboard.DiDashboardJourney
import com.backbase.modelbank.retailbankingapp.R

/**
 * Internal util extension for [DiDashboardJourney] navigation. Simply not to duplicate
 * parameters
 *
 * @param startDestId is an id among the [DiDashboardJourney] screens. Basically am Id of screen.
 * @param startDestArgs is a start destination arguments of the screen that we are trying to pass.
 */
internal fun AppRouting.navigateToDiDashboard(
    startDestId: Int,
    startDestArgs: Bundle? = null,
) {
    getNavController().navigate(
        R.id.action_to_diDashboardJourney,
        prepareJourneyArgs(startDestId, startDestArgs)
    )
}

private fun prepareJourneyArgs(
    startDestId: Int,
    startDestArgs: Bundle? = null,
): Bundle {
    return DiDashboardJourney.buildArgs(
        startDestArgs = startDestArgs,
        startDestination = startDestId,
    )
}