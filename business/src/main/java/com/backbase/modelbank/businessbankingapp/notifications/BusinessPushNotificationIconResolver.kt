/*
* Created by Backbase R&D B.V. on 12/07/2024.
*/
package com.backbase.modelbank.businessbankingapp.notifications

import com.backbase.modelbank.businessbankingapp.R
import com.backbase.android.app.notifications.PushNotificationIconResolver
import com.backbase.mobilenotifications.core.model.PushNotification
import com.backbase.mobilenotifications.core.model.Routing

/**
 * Out-of-the-box icon resolver for push notifications.
 * It returns a proper icon corresponding to the level of the given notification.
 */
internal class BusinessPushNotificationIconResolver : PushNotificationIconResolver {

    // TODO: change icon based on the notification type
    override fun invoke(level: PushNotification.Level, routing: Routing?): Int =
        R.drawable.ic_launcher
}
