/*
 * Created by Backbase R&D B.V. on 17/07/2024.
 */
package com.backbase.android.app.feature_filter

import androidx.annotation.VisibleForTesting
import com.backbase.android.retail.feature_filter.FeatureCondition
import com.backbase.android.retail.feature_filter.and
import com.backbase.android.retail.feature_filter.entitlements.UserEntitlement
import com.backbase.android.retail.feature_filter.entitlements.and
import com.backbase.android.retail.feature_filter.entitlements.asFeatureCondition
import com.backbase.android.retail.feature_filter.entitlements.or
import com.backbase.android.retail.feature_filter.or

//resources
private const val personalFinance = "Personal Finance Management"

//permissions
private const val view = "view"
private const val create = "create"
private const val execute = "execute"
private const val edit = "edit"
private const val approve = "approve"
private const val delete = "delete"

// region User Entitlements
internal val actions_manageActionRecipes_view =
    UserEntitlement("Actions", "Manage Action Recipes", view)

internal val batches_any_view = UserEntitlement("Batch", "*", view)

internal val bill_pay_sso_create = UserEntitlement("Billpay", "Billpay SSO", create)

internal val contacts_contacts_view = UserEntitlement("Contacts", "Contacts", view)

internal val contacts_contacts_approve = UserEntitlement("Contacts", "Contacts", approve)

internal val contacts_contacts_create = UserEntitlement("Contacts", "Contacts", create)

internal val contacts_contacts_edit = UserEntitlement("Contacts", "Contacts", edit)

internal val contacts_contacts_delete = UserEntitlement("Contacts", "Contacts", delete)

internal val credit_score_savvyMoney_view =
    UserEntitlement("Credit Score", "Credit Score SSO", view)

internal val credit_score_savvyMoney_create =
    UserEntitlement("Credit Score", "Credit Score SSO", create)

internal val credit_score_savvyMoney_execute =
    UserEntitlement("Credit Score", "Credit Score SSO", execute)

internal val direct_deposit_switch_view =
    UserEntitlement("Direct Deposit", "Direct Deposit Switch", view)

internal val direct_deposit_switch_create =
    UserEntitlement("Direct Deposit", "Direct Deposit Switch", create)

internal val externalAccount_create =
    UserEntitlement("External Accounts", "Manage External Accounts", create)

internal val general_notification_preference_view =
    UserEntitlement("Communication Preferences", "General Notification Preferences", view)

internal val manageFamily_create =
    UserEntitlement("Family Banking", "Manage Family Banking", create)

internal val manageFamily_view =
    UserEntitlement("Family Banking", "Manage Family Banking", view)

internal val messageCenter_manageMessages_view =
    UserEntitlement("Message Center", "Messages", view)

internal val notifications_manageNotifications_view =
    UserEntitlement("Notifications", "Manage Notifications", view)

internal val personalFinance_financialInsights_view =
    UserEntitlement(personalFinance, "Financial Insights", view)

internal val cardManagement_cardholderData_view =
    UserEntitlement("Card Management", "Cardholder Data", view)

internal val payments_a2aTransfer_view = UserEntitlement("Payments", "A2A Transfer", view)

internal val payments_family_transfer_create = UserEntitlement("Payments", "Manage Family Transfers", create)

internal val payments_family_allowance_create =
    UserEntitlement("Payments", "Manage Family Allowances", create)

internal val payments_family_allowance_view =
    UserEntitlement("Payments", "Manage Family Allowances", view)

internal val payments_family_allowance_edit =
    UserEntitlement("Payments", "Manage Family Allowances", edit)

internal val payments_family_allowance_delete =
    UserEntitlement("Payments", "Manage Family Allowances", delete)

internal val payments_rdc_view = UserEntitlement("Payments", "Remote Deposit Capture", view)

internal val payments_sepaCT_view = UserEntitlement("Payments", "SEPA CT", view)

internal val personalFinance_managePockets_view =
    UserEntitlement(personalFinance, "Manage Pockets", view)

internal val portfolio_managePortfolio_view =
    UserEntitlement("Portfolio", "Manage Portfolio", view)

val productSummary_productSummary_view =
    UserEntitlement("Product Summary", "Product Summary", view)

@VisibleForTesting
val payments_any_approve = UserEntitlement("Payments", "*", approve)

internal val payments_any_view = UserEntitlement("Payments", "*", view)

internal val rtc_rtc_view =
    UserEntitlement("Real Time Communications", "RTC Support Request", execute)

internal val self_serve_appointments_execute =
    UserEntitlement("Appointments", "Self-serve Appointments", execute)

internal val statements_manage_view =
    UserEntitlement("Account Statements", "Manage Statements", view)

// endregion

/**
 * Map of features with their required condition of user entitlement.
 */
val userEntitlementFeatureFilterMap: Map<UserEntitlementFeature, FeatureCondition<UserEntitlement>> =
    mapOf(
        DefaultsUserEntitlementFeature.ACCOUNTS_TRANSACTIONS to productSummary_productSummary_view.asFeatureCondition(),

        DefaultsUserEntitlementFeature.APPROVALS to payments_any_approve.asFeatureCondition(),

        DefaultsUserEntitlementFeature.BATCHES to batches_any_view.asFeatureCondition(),

        DefaultsUserEntitlementFeature.BILL_PAY_SSO to bill_pay_sso_create.asFeatureCondition(),

        DefaultsUserEntitlementFeature.CARDS to cardManagement_cardholderData_view.asFeatureCondition(),

        DefaultsUserEntitlementFeature.CONTACTS to contacts_contacts_view.asFeatureCondition(),

        DefaultsUserEntitlementFeature.CONTACTS_APPROVALS to contacts_contacts_approve.asFeatureCondition(),

        DefaultsUserEntitlementFeature.CONTACTS_MANAGEMENT to
                (contacts_contacts_create.asFeatureCondition() or
                        contacts_contacts_edit.asFeatureCondition() or
                        contacts_contacts_delete.asFeatureCondition()),

        DefaultsUserEntitlementFeature.CREDIT_SCORE_SAVVYMONEY to (credit_score_savvyMoney_view or credit_score_savvyMoney_create or credit_score_savvyMoney_execute),

        DefaultsUserEntitlementFeature.DIRECT_DEPOSIT_SWITCH to (direct_deposit_switch_view and direct_deposit_switch_create),

        DefaultsUserEntitlementFeature.EXTERNAL_ACCOUNT to externalAccount_create.asFeatureCondition(),

        DefaultsUserEntitlementFeature.FINANCIAL_INSIGHTS to personalFinance_financialInsights_view.asFeatureCondition(),

        DefaultsUserEntitlementFeature.FAMILY_ALLOWANCE_VIEW to payments_family_allowance_view.asFeatureCondition(),

        DefaultsUserEntitlementFeature.FAMILY_ALLOWANCE_CREATE to payments_family_allowance_create.asFeatureCondition(),

        DefaultsUserEntitlementFeature.FAMILY_BANKING to manageFamily_view.asFeatureCondition(),

        DefaultsUserEntitlementFeature.FAMILY_TRANSFER to payments_family_transfer_create.asFeatureCondition(),

        DefaultsUserEntitlementFeature.KIDS_DEVICE_REGISTRATION to manageFamily_create.asFeatureCondition(),

        DefaultsUserEntitlementFeature.HISTORY_PAYMENTS to (payments_a2aTransfer_view or payments_sepaCT_view),

        DefaultsUserEntitlementFeature.MAKE_TRANSFER to ((payments_a2aTransfer_view or payments_sepaCT_view) and productSummary_productSummary_view),

        DefaultsUserEntitlementFeature.MANAGE_PORTFOLIO to portfolio_managePortfolio_view.asFeatureCondition(),

        DefaultsUserEntitlementFeature.MESSAGES to messageCenter_manageMessages_view.asFeatureCondition(),

        DefaultsUserEntitlementFeature.MOVE_MONEY to (payments_a2aTransfer_view or payments_sepaCT_view or payments_rdc_view),

        DefaultsUserEntitlementFeature.NOTIFICATIONS to (productSummary_productSummary_view and general_notification_preference_view),

        DefaultsUserEntitlementFeature.POCKETS to personalFinance_managePockets_view.asFeatureCondition(),

        DefaultsUserEntitlementFeature.PAYMENTS to payments_any_view.asFeatureCondition(),

        DefaultsUserEntitlementFeature.REAL_TIME_COMMUNICATIONS to rtc_rtc_view.asFeatureCondition(),

        DefaultsUserEntitlementFeature.REMOTE_DEPOSIT_CAPTURE to payments_rdc_view.asFeatureCondition(),

        DefaultsUserEntitlementFeature.SCHEDULED_PAYMENTS to (payments_a2aTransfer_view or payments_sepaCT_view),

        DefaultsUserEntitlementFeature.STATEMENTS to statements_manage_view.asFeatureCondition(),

        DefaultsUserEntitlementFeature.SELF_SERVE_APPOINTMENTS to self_serve_appointments_execute.asFeatureCondition()
    )
