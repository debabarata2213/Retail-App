/*
 * Created by Backbase R&D B.V. on 23/10/2024
 */
package com.backbase.modelbank.businessbankingapp.journey.notifications

import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.annotation.IdRes
import androidx.core.view.AccessibilityDelegateCompat
import androidx.core.view.ViewCompat
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat
import androidx.core.view.doOnDetach
import androidx.lifecycle.lifecycleScope
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.android.app.ext.getLifeCycleOwner
import com.backbase.android.app.menu.MenuItemTransformer
import com.backbase.android.app.notifications.UnreadNotificationsDisplayMode
import com.backbase.android.design.badge.BadgedNotificationIcon
import com.backbase.android.utils.net.response.Response
import com.backbase.deferredresources.DeferredColor
import com.backbase.engagementchannels.unreadnotifications.gen_2_notification_client_3.GetUnreadNotificationsRequest
import com.backbase.engagementchannels.unreadnotifications.gen_2_notification_client_3.Result
import com.backbase.engagementchannels.unreadnotifications.gen_2_notification_client_3.UnreadNotificationCount
import com.backbase.engagementchannels.unreadnotifications.gen_2_notification_client_3.UnreadNotificationsUseCase
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import com.backbase.android.design.R as DesignSystem

/**
 * Transformer for the notification menu item.
 *
 * @property itemId The ID of the menu item.
 * @property unreadNotificationUseCase The use case for retrieving unread notifications.
 * @property unreadNotificationsCachedTimeInSeconds The time in seconds for cached unread notifications. It is 5 seconds by default.
 * @property unreadNotificationsDisplayMode The display mode for unread notifications. It is [UnreadNotificationsDisplayMode.DOT] by default.
 * @property dispatcher The coroutine dispatcher for executing coroutines. It is [Dispatchers.IO] by default.
 */
class BusinessNotificationMenuItemTransformer(
    @IdRes
    private val itemId: Int,
    private val unreadNotificationUseCase: UnreadNotificationsUseCase,
    private val unreadNotificationsCachedTimeInSeconds: Int = 5,
    private val unreadNotificationsDisplayMode: UnreadNotificationsDisplayMode = UnreadNotificationsDisplayMode.DOT,
    private val dispatcher: CoroutineDispatcher = Dispatchers.IO,
) : MenuItemTransformer {

    override fun transform(menuItem: MenuItem): Boolean {
        if (menuItem.itemId != itemId) return false

        with(menuItem) {
            val actionViewParent = actionView as ViewGroup
            val badgedNotificationIcon =
                actionViewParent.findViewById<BadgedNotificationIcon>(R.id.top_bar_notifications_icon)
            badgedNotificationIcon.notificationIconColor =
                DeferredColor.Attribute(DesignSystem.attr.colorTabHeaderTitle)
                    .resolve(badgedNotificationIcon.context)

            ViewCompat.setAccessibilityDelegate(
                badgedNotificationIcon,
                object : AccessibilityDelegateCompat() {
                    override fun onInitializeAccessibilityNodeInfo(
                        host: View,
                        info: AccessibilityNodeInfoCompat
                    ) {
                        super.onInitializeAccessibilityNodeInfo(host, info)
                        info.className = Button::class.java.name
                    }
                }
            )

            val lifecycleOwner = badgedNotificationIcon.context.getLifeCycleOwner()
            val job = lifecycleOwner?.lifecycleScope?.launch {
                val result = withContext(dispatcher) {
                    unreadNotificationUseCase.getUnreadNotificationCount2(
                        GetUnreadNotificationsRequest {
                            cachedTimeInSeconds = unreadNotificationsCachedTimeInSeconds
                        }
                    )
                }

                badgedNotificationIcon.badgeCount =
                    result.getUnreadNotificationCount(unreadNotificationsDisplayMode)

                if (badgedNotificationIcon.badgeCount == -1 || badgedNotificationIcon.badgeCount > 0) {
                    badgedNotificationIcon.contentDescription =
                        badgedNotificationIcon.context.getString(
                            R.string.bb_notifications_unread_contentDescription
                        )
                } else {
                    badgedNotificationIcon.contentDescription =
                        badgedNotificationIcon.context.getString(
                            R.string.bb_notifications_notifications_contentDescription
                        )
                }
            }

            actionViewParent.doOnDetach {
                job?.cancel()
            }

            return true
        }
    }
}

/**
 * Extension function to get the unread notification count based on the display mode.
 *
 * @param unreadNotificationsDisplayMode The display mode for unread notifications.
 */
internal fun Result<UnreadNotificationCount, Response>.getUnreadNotificationCount(
    unreadNotificationsDisplayMode: UnreadNotificationsDisplayMode
): Int {
    return when (this) {
        is Result.OnSuccess -> {
            when (unreadNotificationsDisplayMode) {
                UnreadNotificationsDisplayMode.DOT -> {
                    if (response.unread > 0)
                        BadgedNotificationIcon.NO_BADGE
                    else 0
                }

                UnreadNotificationsDisplayMode.COUNTER -> {
                    response.unread
                }
            }
        }

        else -> {
            0
        }
    }
}
