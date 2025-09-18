/*
 * Created by Backbase R&D B.V. on 28/09/2024.
 */
package com.backbase.android.app.notifications

/**
 * A simple store for managing pending notifications that require user action after login.
 *
 * This class holds notifications that cannot be processed immediately due to a login requirement.
 * It allows storing, retrieving, and clearing notifications, ensuring they are processed at
 * an appropriate time (e.g., after the user logs in).
 */
class NotificationStore {

    // Private property holding the pending notification
    private var pendingNotification: NotificationRoutingData? = null

    /**
     * Stores the notification that requires further action.
     *
     * This method saves a pending notification so that it can be processed later
     * when conditions are met, such as the user logging in.
     *
     * @param notification The notification to be stored for later processing.
     */
    fun storeNotification(notification: NotificationRoutingData) {
        pendingNotification = notification
    }

    /**
     * Retrieves the pending notification.
     *
     * This method returns the stored notification, if any, which is awaiting further action.
     *
     * @return The stored notification, or null if no notification is pending.
     */
    fun getPendingNotification(): NotificationRoutingData? {
        return pendingNotification
    }

    /**
     * Clears the stored notification.
     *
     * Once a notification has been processed, this method should be called to remove it
     * from the store, preventing it from being handled again.
     */
    fun clearNotification() {
        pendingNotification = null
    }
}
