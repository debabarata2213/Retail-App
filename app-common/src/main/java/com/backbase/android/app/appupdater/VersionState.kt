/*
* Created by Backbase R&D B.V. on 05/07/2024.
*/
package com.backbase.android.app.appupdater

/**
 * Different states of version update status.
 */
sealed class VersionState {
    /**
     * Default state.
     */
    object Unspecified : VersionState()

    /**
     * Version is up-to-date.
     */
    object UpToDate : VersionState()

    /**
     * Update is required.
     */
    object NeedMandatoryUpdate : VersionState()

    /**
     * Update is optional.
     */
    object CanBeUpdated : VersionState()

    /**
     * Error state.
     */
    object Error : VersionState()
}
