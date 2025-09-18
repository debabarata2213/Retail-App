/**
* Created by Backbase R&D B.V. on 31/10/2024.
**/
package com.backbase.modelbank.retailbankingapp.journey.movemoney

import com.backbase.android.retail.journey.payments.PaymentUserInfoUseCase
import com.backbase.android.retail.journey.payments.UseCaseResult
import com.backbase.android.retail.journey.payments.model.UserInfo
import com.backbase.modelbank.retailbankingapp.journey.households.targetLegalEntityIdentifier

/**
 * Implementation of [PaymentUserInfoUseCase] that provides [UserInfo] required by payments-journey
 * to filter payable accounts based on a child user's `targetLegalEntityID`. This filter is required
 * when a parent user commits transaction to one of its child service agreement.
 */
class PaymentUserInfoUseCaseImpl: PaymentUserInfoUseCase {
    override suspend fun getUserInfo(): UseCaseResult<UserInfo> {
        val legalEntityId = targetLegalEntityIdentifier() // This gives child legal entity id
        return UseCaseResult.Success(
            UserInfo(
                legalEntityId = "", // Parent legal entity id is not retrieved in app
                children = listOf(
                    UserInfo(
                        legalEntityId = legalEntityId ?: "",
                        children = null
                    ))
            ))
    }
}