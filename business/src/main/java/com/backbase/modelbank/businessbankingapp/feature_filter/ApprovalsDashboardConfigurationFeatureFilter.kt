package com.backbase.modelbank.businessbankingapp.feature_filter

import com.backbase.android.app.feature_filter.DefaultsUserEntitlementFeature.APPROVALS
import com.backbase.android.app.feature_filter.DefaultsUserEntitlementFeature.CONTACTS_APPROVALS
import com.backbase.android.app.feature_filter.DefaultsUserEntitlementFeature.CONTACTS_MANAGEMENT
import com.backbase.android.app.feature_filter.UserEntitlementFeature
import com.backbase.android.business.journey.approvals_dashboard.config.ApprovalsDashboardJourneyConfiguration
import com.backbase.android.business.journey.approvals_dashboard.config.ApprovalsDashboardScreenConfiguration
import com.backbase.android.business.journey.approvals_dashboard.config.mapper.ApprovalsDashboardSectionUiDataMapper
import com.backbase.android.business.journey.approvals_dashboard.config.model.ApprovalsDashboardItem
import com.backbase.android.business.journey.approvals_dashboard.config.model.ApprovalsDashboardItem.Contacts
import com.backbase.android.business.journey.approvals_dashboard.config.model.ApprovalsDashboardItem.Transfers
import com.backbase.android.business.journey.approvals_dashboard.config.model.ApprovalsDashboardSection
import com.backbase.android.business.journey.approvals_dashboard.config.model.ApprovalsDashboardSection.Exceptions
import com.backbase.android.business.journey.approvals_dashboard.config.model.ApprovalsDashboardSection.MyRequests
import com.backbase.android.business.journey.approvals_dashboard.config.model.ApprovalsDashboardSection.PendingApprovals
import com.backbase.android.business.journey.common.user.UserRepository
import com.backbase.modelbank.businessbankingapp.journey.approvals_dashboard.ApprovalDashboardFilter
import org.koin.java.KoinJavaComponent.getKoin

internal class ApprovalsDashboardConfigurationFeatureFilter :
    ConfigurationFeatureFilter<UserEntitlementFeature, ApprovalsDashboardJourneyConfiguration> {

    override suspend fun createConfigurationWithAllowedFeatures(
        allowedFeatures: Set<UserEntitlementFeature>
    ): ApprovalsDashboardJourneyConfiguration =
        ApprovalsDashboardJourneyConfiguration {
            approvalsDashboardScreen = ApprovalsDashboardScreenConfiguration {
                sectionUiDataMapper = ApprovalsDashboardSectionUiDataMapper {
                    items = { getSectionItems(it, allowedFeatures) }
                }
                serviceAgreementId = {
                    getKoin().get<UserRepository>().getUserInfo().serviceAgreementId.orEmpty()
                }
                counterFunctionFilter = ApprovalDashboardFilter::filter
            }
        }

    private fun getSectionItems(
        section: ApprovalsDashboardSection,
        allowedFeatures: Collection<UserEntitlementFeature>
    ): Set<ApprovalsDashboardItem> =
        when (section) {
            is PendingApprovals -> getPendingApprovalsItems(allowedFeatures)
            is Exceptions -> getExceptionsItems(allowedFeatures)
            is MyRequests -> getMyRequestsItems(allowedFeatures)
        }

    private fun getPendingApprovalsItems(
        allowedFeatures: Collection<UserEntitlementFeature>
    ): Set<ApprovalsDashboardItem> = buildSet {
        if (allowedFeatures.contains(APPROVALS)) {
            add(Transfers)
        }
        if (allowedFeatures.contains(CONTACTS_APPROVALS)) {
            add(Contacts)
        }
    }

    private fun getExceptionsItems(
        allowedFeatures: Collection<UserEntitlementFeature>
    ): Set<ApprovalsDashboardItem> = buildSet { }

    private fun getMyRequestsItems(
        allowedFeatures: Collection<UserEntitlementFeature>
    ): Set<ApprovalsDashboardItem> = buildSet {
        if (allowedFeatures.containsAny(CONTACTS_APPROVALS, CONTACTS_MANAGEMENT)) {
            add(Contacts)
        }
    }

    @Suppress("SameParameterValue")
    private fun <T> Collection<T>.containsAny(vararg elements: T) =
        elements.any { it in this }
}