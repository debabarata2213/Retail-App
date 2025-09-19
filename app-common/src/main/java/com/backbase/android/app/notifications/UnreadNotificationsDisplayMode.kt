/*
 * Created by Backbase R&D B.V. on 23/10/2024
 */
package com.backbase.android.app.notifications

/**
 * Display mode for BadgedNotificationIcon. Supports two modes: with and without a counter
 */
enum class UnreadNotificationsDisplayMode {
    /**
     * Display mode which renders a dot with a counter
     */
    COUNTER,

    /**
     * Display mode which renders a small dot without a counter
     */
    DOT
}
