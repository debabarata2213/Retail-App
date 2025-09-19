/*
 * Created by Backbase R&D B.V. on 17/07/2024.
 */
package com.backbase.android.app.notifications

import android.content.Intent
import android.util.Log
import androidx.annotation.MainThread
import androidx.lifecycle.LifecycleOwner
import com.backbase.android.clients.auth.AuthClient
import com.backbase.android.modules.SessionState
import com.backbase.engagementchannels.banners.overlays.OverlaysManager
import com.backbase.engagementchannels.banners.overlays.OverlaysManager.OverlaysSensitiveEvent
import com.backbase.mobilenotifications.core.NotificationsFramework
import com.backbase.mobilenotifications.core.model.PushNotification
import org.koin.java.KoinJavaComponent.getKoin

/**
 * Extension function which ensures that [com.backbase.mobilenotifications.core.NotificationsFramework] is started on
 * main thread.
 */
@MainThread
fun NotificationsFramework.startOnMainThread(lifecycleOwner: LifecycleOwner) =
    start(lifecycleOwner)

/**
 * Checks if there is a pending notification associated with the given intent.
 *
 * This function consumes the intent to check if it contains a pending notification. If a notification is found,
 * it logs the notification and converts it to a [NotificationRoutingData] object.
 *
 * @param intent The intent to check for pending notifications.
 * @return A [NotificationRoutingData] object representing the pending notification if one exists,
 *         or null if no notification is found or the intent was not consumable.
 */
fun NotificationsFramework.checkPendingNotification(
    intent: Intent,
    overlaysManager: OverlaysManager
): NotificationRoutingData? {
    return if (consumeIntent(intent)) {
        consumePendingNotification()
            ?.also { trackNotification(overlaysManager, it) }
            ?.toNotificationRoutingData()
    } else {
        null
    }
}


/**
 * Tracks the details of the given push notification.
 *
 * This function logs the ID of the provided push notification. This can be useful for debugging
 * purposes or to track the flow of notifications in the application.
 *
 * @param pushNotification The push notification whose details are to be logged.
 */
fun trackNotification(
    overlaysManager: OverlaysManager,
    pushNotification: PushNotification
) {
    // Optionally log the routing data or handle accordingly
    Log.d("NotificationsFramework", "Push notification: ${pushNotification.id}")
    val authClient = getKoin().get<AuthClient>()
    authClient.checkSessionValidity { state, _ ->
        if (state != SessionState.VALID) {
            overlaysManager.trackOverlaysSensitiveEvent(
                OverlaysSensitiveEvent.PUSH_NOTIFICATION_RECEIVED_BEFORE_LOGIN
            )
        }
    }
}
