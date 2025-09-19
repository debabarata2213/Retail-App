/*
* Created by Backbase R&D B.V. on 05/07/2024.
*/
package com.backbase.android.app.splash

/**
 * Router to exit the splash screen and enter the app.
 */
interface SplashRouter {

    /**
     * Splash is done and it is safe to navigate the app.
     */
    fun navigateToApp()

    /**
     * Splash is done and there is an update waiting.
     *
     * @param isMandatory Defines whether the update is mandatory.
     */
    fun navigateToAppUpdater(isMandatory: Boolean)
}
