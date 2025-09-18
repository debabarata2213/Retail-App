/**
 * Created by Backbase R&D B.V on 18/10/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.households

import com.backbase.android.retail.journey.experience_manager.model.UserPlan

/**
 * Represents the selected family banking context.
 *
 * @property participantLegalEntityId holds the selected child's legal entity id. Will be null or
 * blank if no child context is selected.
 *
 * @property userPlanExternalId holds the selected user's [UserPlan.externalId], which is used to
 * decide whether that user is in household parent / child context. By default, the value is `null`
 * and it will be set after [UserPlan] is fetched from server.
 */
data class HouseholdsContext(
    var participantLegalEntityId: String?,
    var userPlanExternalId: String? = null,
    var userId: String? = null,
)