/*
 * Created by Backbase R&D B.V. on 28/09/2024.
 */
package com.backbase.android.app.ext

import androidx.navigation.NavController

/**
 * Extension function to check if a fragment is in the back stack.
 *
 * @param destinationId The ID of the destination fragment.
 * @return true if the fragment is in the back stack, false otherwise.
 */
fun NavController.isFragmentInBackStack(destinationId: Int) =
    try {
        getBackStackEntry(destinationId)
        true
    } catch (e: Exception) {
        false
    }
