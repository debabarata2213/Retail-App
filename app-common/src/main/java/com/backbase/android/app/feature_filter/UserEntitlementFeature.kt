/*
 * Created by Backbase R&D B.V. on 17/07/2024.
 */
package com.backbase.android.app.feature_filter

/**
 * Enumeration of user entitlement based features provided out-of-the-box by the application.
 */
interface UserEntitlementFeature

enum class DefaultsUserEntitlementFeature : UserEntitlementFeature {
    ACCOUNTS_TRANSACTIONS,
    APPROVALS,
    BATCHES,
    BILL_PAY_SSO,
    CARDS,
    CONTACTS,
    CONTACTS_APPROVALS,
    CONTACTS_MANAGEMENT,
    CREDIT_SCORE_SAVVYMONEY,
    DIRECT_DEPOSIT_SWITCH,
    EXTERNAL_ACCOUNT,
    FAMILY_ALLOWANCE_VIEW,
    FAMILY_ALLOWANCE_CREATE,
    FAMILY_BANKING,
    FAMILY_TRANSFER,
    FINANCIAL_INSIGHTS,
    HISTORY_PAYMENTS,
    KIDS_DEVICE_REGISTRATION,
    MAKE_TRANSFER,
    MANAGE_PORTFOLIO,
    MESSAGES,
    MOVE_MONEY,
    NOTIFICATIONS,
    PAYMENTS,
    POCKETS,
    REAL_TIME_COMMUNICATIONS,
    REMOTE_DEPOSIT_CAPTURE,
    SCHEDULED_PAYMENTS,
    SELF_SERVE_APPOINTMENTS,
    STATEMENTS
}
