/*
 This script substitutes Journey dependencies from Artifactory with local copies of the project. Locally change any
 of the following values to `true` to use your local copy of that project.

 In source control these values should always remain set to `false`.
 */

val useLocalAccountsAndTransactionsJourney = false
val useLocalAccountsStatementsJourney = false
val useLocalAppCommon = false
val useLocalBillPaySsoJourney = false
val useLocalCardsManagementJourney = false
val useLocalContactsJourney = false
val useLocalFeatureFilterUseCase = false
val useLocalJourneyCommon = false
val useLocalFinancialInsightsJourney = false
val useLocalHouseholdsourney = false
val useLocalLocaleSelectorJourney = false
val useLocalMoreMenu = false
val useLocalPaymentsJourney = false
val useLocalPocketsJourney = false
val useLocalRetailDesign = false
val useLocalUpcomingPaymentsJourney = false
val useLocalRdcJourney = false
val useLocalRdhJourney = false
val useBusinessWorkspacesJourney = false
val useLocalEngagementChannelsJourneys = false
val useLocalPlacesJourney = false
val useLocalRtcJourney = false
val useLocalSmartBanking = false
val useLocalCreditScoreJourney = false
val useLocalDashboardJourney = false
val useLocalBannersCarousel = false
val useLocalDirectDepositSwitchJourney = false
val useLocalMessagesJourney = false
val useLocalNotificationsJourney = false

// region Enable composite builds based on flags
if (useLocalEngagementChannelsJourneys) {
    val groupName: String = "com.backbase.engagementchannels"

    enableComposite(
        "engagement-channels-collection-android",
        listOf(
            ArtifactSubstitution("core", ":core", groupName),
            ArtifactSubstitution(
                "gen-2-engagements-client-1-notification-settings-usecase",
                ":gen-2-engagements-client-1-notification-settings-usecase",
                groupName
            ),
            ArtifactSubstitution(
                "gen-notification-client-2-notifications-use-case",
                ":gen-notification-client-2-notifications-use-case",
                groupName
            ),
            ArtifactSubstitution(
                "gen-notification-client-2-unread-notifications-use-case",
                ":gen-notification-client-2-unread-notifications-use-case",
                groupName
            ),
            ArtifactSubstitution(
                "message-center-client-7-messages-use-case",
                ":message-center-client-7-messages-use-case",
                groupName
            ),
            ArtifactSubstitution("messages-journey", ":messages-journey", groupName),
            ArtifactSubstitution(
                "notifications-client-7-notifications-use-case",
                ":notifications-client-7-notifications-use-case",
                groupName
            ),
            ArtifactSubstitution("notifications-journey", ":notifications-journey", groupName)
        )
    )
}

if (useLocalAppCommon) {
    enableComposite(
        "mb-retail-app-common-android",
        listOf(
            ArtifactSubstitution("app-common")
        )
    )
}


if (useLocalPocketsJourney) {
    enableComposite(
        "mb-retail-pockets-journey-android",
        listOf(
            ArtifactSubstitution("pockets-journey"),
            ArtifactSubstitution("gen2-pockets-paymentorder-client-3-payment-service-use-case"),
            ArtifactSubstitution("gen-2-arrangements-client-2-arrangements-use-case"),
            ArtifactSubstitution("gen-pockets-client-2-pockets-use-case"),
            ArtifactSubstitution("gen-2-transactions-client-2-pockets-transactions-use-case")
        )
    )
}

if (useLocalJourneyCommon) {
    enableComposite(
        "retail-journey-common-android",
        listOf(
            ArtifactSubstitution("journey-common"),
            ArtifactSubstitution("journey-fake"),
            ArtifactSubstitution("journey-test"),
        )
    )
}

if (useLocalLocaleSelectorJourney) {
    enableComposite(
        "retail-locale-selector-journey-android",
        listOf(
            ArtifactSubstitution("locale-selector-journey"),
            ArtifactSubstitution("persistent-locale-selector-use-case"),
        )
    )
}

if (useLocalAccountsStatementsJourney) {
    enableComposite(
        "mb-wild-mosquitos-android-journeys",
        listOf(
            ArtifactSubstitution(
                "account-statements-journey", ":accountstatementjourney"
            ),
            ArtifactSubstitution("gen-account-statements-client-2-account-statements-use-case"),
        )
    )
}

if (useLocalAccountsAndTransactionsJourney) {
    enableComposite(
        "mb-retail-accounts-and-transactions-journey-android",
        listOf(
            ArtifactSubstitution("accounts-and-transactions-journey"),
            ArtifactSubstitution("gen-transaction-client-2-transactions-use-case"),
            ArtifactSubstitution("gen-arrangements-client-2-accounts-use-case"),
            ArtifactSubstitution("gen-financial-institutions-1-use-case"),
        )
    )
}

if (useLocalDashboardJourney) {
    enableComposite(
        "/dashboard-journey-android",
        listOf(
            ArtifactSubstitution(
                "dashboard-journey", ":dashboard-journey", "com.backbase.android.common.journey"
            ),
            ArtifactSubstitution("dashboard-core", ":dashboard-core", "om.backbase.android.common.journey"),
        )
    )
}

if (useLocalCardsManagementJourney) {
    enableComposite(
        "mb-retail-cards-management-journey-android",
        listOf(
            ArtifactSubstitution("cards-management-journey"),
            ArtifactSubstitution("gen-cards-client-2-cards-management-use-case"),
            ArtifactSubstitution("gen-usermanager-client-2-user-use-case"),
            ArtifactSubstitution("gen-cards-client-2-travel-notice-use-case"),
            ArtifactSubstitution("gen-2-cards-client-2-card-products-use-case"),
            ArtifactSubstitution("entrust-wallet-use-case")
        )
    )
}

if (useLocalContactsJourney) {
    enableComposite(
        "mb-retail-contacts-journey-android",
        listOf(
            ArtifactSubstitution("contacts-journey"),
            ArtifactSubstitution("gen-contactmanager-client-2-contacts-use-case"),
        )
    )
}

if (useLocalFinancialInsightsJourney) {
    enableComposite(
        "mb-retail-financial-insights-journey-android",
        listOf(
            ArtifactSubstitution("financial-insights-journey"),
            ArtifactSubstitution("gen-2-income-expense-analyzer-client-1-use-case"),
            ArtifactSubstitution("gen-2-budgets-client-3-use-case"),
            ArtifactSubstitution("gen-2-transaction-client-2-use-case")
        )
    )
}

if (useLocalHouseholdsourney) {
    enableComposite(
        "mb-retail-household-journey-android",
        listOf(
            ArtifactSubstitution("households-journey"),
            ArtifactSubstitution("gen3-household-manager-client-v1-use-case")
        )
    )
}

if (useLocalPaymentsJourney) {
    enableComposite(
        "mb-omni-payment-journey-android",
        listOf(
            ArtifactSubstitution("payments-journey"),
            ArtifactSubstitution("gen-arrangements-client-2-payments-use-case"),
            ArtifactSubstitution("gen-contactmanager-client-2-payments-use-case"),
            ArtifactSubstitution("gen-paymentordera2a-client-1-accounts-use-case"),
            ArtifactSubstitution("gen2-paymentorder-client-3-payments-use-case"),
            ArtifactSubstitution("gen2-beneficiary-validation-client-2-use-case")
        )
    )
}

if (useLocalUpcomingPaymentsJourney) {
    enableComposite(
        "mb-retail-upcoming-payments-journey-android",
        listOf(
            ArtifactSubstitution("upcoming-payments-journey"),
            ArtifactSubstitution("gen2-paymentorder-client-3-upcoming-payments-use-case"),
        )
    )
}

if (useLocalRdcJourney) {
    enableComposite(
        "retail-remote-deposit-capture-journey-android",
        listOf(
            ArtifactSubstitution("remote-deposit-capture-journey"),
            ArtifactSubstitution("remotedepositcapture-misnap-image-capture-action"),
            ArtifactSubstitution("gen-remotedepositcapturer-client-2-use-case"),
        )
    )
}

if (useLocalRdhJourney) {
    enableComposite(
        "retail-remote-deposit-history-journey-android",
        listOf(
            ArtifactSubstitution("remote-deposit-history-journey"),
            ArtifactSubstitution("gen-remotedepositcapturer-client-2-history-use-case")
        )
    )
}

if (useLocalMoreMenu) {
    enableComposite(
        "retail-more-menu-journey-android",
        listOf(
            ArtifactSubstitution(
                "more-journey", ":more"
            ),
        )
    )
}

if (useLocalRetailDesign) {
    enableComposite(
        "retail-design-android",
        listOf(
            ArtifactSubstitution(
                "retail-design", ":retail-design", "com.backbase.android.retail.design"
            ),
        )
    )
}

if (useBusinessWorkspacesJourney) {
    enableComposite(
        "business-workspaces-journey-android",
        listOf(
            ArtifactSubstitution(
                "workspaces-journey", ":workspaces-journey", "com.backbase.android.business.journey"
            ),
            ArtifactSubstitution(
                "accesscontrol-client-2-workspaces-use-case",
                ":accesscontrol-client-2-workspaces-use-case",
                "com.backbase.android.business.journey.workspaces-journey"
            ),
        )
    )
}

if (useLocalFeatureFilterUseCase) {
    enableComposite(
        "retail-feature-filter-use-case-android",
        listOf(
            ArtifactSubstitution(
                "accesscontrol-client-2-entitlements-use-case",
                ":gen-accesscontrol-client-2-entitlements-use-case",
                "com.backbase.android.retail.feature_filter"
            ),
            ArtifactSubstitution(
                "feature-filter-use-case",
                ":feature-filter-use-case",
                "com.backbase.android.retail.feature_filter"
            ),
        )
    )
}

if (useLocalPlacesJourney) {
    enableComposite(
        "retail-places-journey-android",
        listOf(
            ArtifactSubstitution("places-journey"),
            ArtifactSubstitution("fake-places-use-case"),
            ArtifactSubstitution("gen-placemanager-client-2-places-use-case"),
        )
    )
}

if (useLocalRtcJourney) {
    enableComposite(
        "mb-retail-rtc-journey-android",
        listOf(
            ArtifactSubstitution("rtc-journey"),
            ArtifactSubstitution("fake-rtc-use-case"),
            ArtifactSubstitution("gen2-rtc-client-1-rtc-use-case"),
            ArtifactSubstitution("gen2-rtc-conversation-sdk-use-case"),
        )
    )
}

if (useLocalSmartBanking) {
    enableComposite(
        "sb-smart-banking-android",
        listOf(
            ArtifactSubstitution(
                "core", ":core", "com.backbase.mobilenotifications"
            ),
            ArtifactSubstitution("firebase", ":firebase", "com.backbase.mobilenotifications"),
            ArtifactSubstitution("presentation", ":presentation", "com.backbase.mobilenotifications"),
            ArtifactSubstitution(
                "gen-2-metric-client-1-push-notification-interactions-usecase",
                ":gen-2-metric-client-1-push-notification-interactions-usecase",
                "com.backbase.engagementchannels"
            ),
        )
    )
}

if (useLocalBillPaySsoJourney) {
    enableComposite(
        "mb-retail-bill-pay-sso-journey-android",
        listOf(
            ArtifactSubstitution("retail-bill-pay-sso-journey"),
            ArtifactSubstitution("gen-billpay-integrator-client-bill-pay-sso-use-case")
        )
    )
}

if (useLocalCreditScoreJourney) {
    enableComposite(
        "mb-credit-score-journey-android",
        listOf(
            ArtifactSubstitution("credit-score-journey"),
            ArtifactSubstitution("gen2-credit-score-client-1-credit-score-use-case")
        )
    )
}

if (useLocalBannersCarousel) {
    val groupName = "com.backbase.engagementchannels"
    enableComposite(
        "ce-banners-journey-android",
        listOf(
            ArtifactSubstitution(
                "banners-carousel",
                ":banners-carousel",
                groupName
            ),
            ArtifactSubstitution(
                "gen-2-engagement-client-1-creatives-usecase",
                ":gen-2-engagement-client-1-creatives-usecase",
                groupName
            ),
            ArtifactSubstitution(
                "gen-2-metric-client-1-interactions-usecase",
                ":gen-2-metric-client-1-interactions-usecase",
                groupName
            ),
            ArtifactSubstitution(
                "content-card-client-1-overlays-usecase",
                ":content-card-client-1-overlays-usecase",
                groupName
            ),
            ArtifactSubstitution(
                "overlays",
                ":overlays",
                groupName
            )
        )
    )
}

if (useLocalDirectDepositSwitchJourney) {
    enableComposite(
        "mb-retail-direct-deposit-switch-journey-android",
        listOf(
            ArtifactSubstitution("gen2-directdepositswitch-client-use-case"),
            ArtifactSubstitution("direct-deposit-switch-provider")
        )
    )
}

if (useLocalMessagesJourney) {
    val groupName = "com.backbase.engagementchannels"
    enableComposite(
        "ce-messages-journey-android",
        listOf(
            ArtifactSubstitution(
                "messages-journey",
                ":messages-journey",
                groupName
            ),
            ArtifactSubstitution(
                "gen2-message-client-5-messages-use-case",
                ":gen2-message-client-5-messages-use-case",
                groupName
            ),
            ArtifactSubstitution(
                "gen-2-metric-client-1-messages-metric-use-case",
                ":gen-2-metric-client-1-messages-metric-use-case",
                groupName
            )
        )
    )
}

if (useLocalNotificationsJourney) {
    val groupName = "com.backbase.engagementchannels"
    enableComposite(
        "ce-notifications-journey-android", listOf(
            ArtifactSubstitution(
                "notifications-journey", ":notifications-journey", groupName
            ), ArtifactSubstitution(
                "gen2-notification-client-3-notifications-use-case",
                ":gen2-notification-client-3-notifications-use-case",
                groupName
            ), ArtifactSubstitution(
                "gen-2-notification-client-3-unread-notifications-use-case",
                ":gen-2-notification-client-3-unread-notifications-use-case",
                groupName
            ), ArtifactSubstitution(
                "gen-2-engagements-client-1-notification-settings-usecase",
                ":gen-2-engagements-client-1-notification-settings-usecase",
                groupName
            ), ArtifactSubstitution(
                "gen-2-arrangements-client-2-accounts-use-case",
                ":gen-2-arrangements-client-2-accounts-use-case",
                groupName
            )
        )
    )
}

private fun enableComposite(
    localRepoPath: String,
    artifactSubstitutions: List<ArtifactSubstitution>
) {
    val projectsDirectory = File("$rootDir").parentFile.parentFile
    val repoDirectory = File(localRepoPath)
    if (repoDirectory.exists()) {
        logger.info("Using the local copy of <$repoDirectory> instead of the artifact.")
        includeBuild(repoDirectory.path) {
            dependencySubstitution {
                artifactSubstitutions.forEach {
                    substitute(module("${it.groupName}:${it.artifactName}")).using(project(it.artifactModuleName))
                }
            }
        }
    } else {
        throw StopExecutionException("Local repository for <$repoDirectory> not found")
    }
}

/**
 * Concise representation of a single artifact/module substitution.
 */
class ArtifactSubstitution(
    val artifactName: String,
    val artifactModuleName: String = ":$artifactName",
    val groupName: String = "com.backbase.android.business.journey",
)
//endregion

