package com.backbase.modelbank.businessbankingapp.journey.approvals_dashboard

import com.backbase.android.business.journey.approvals_dashboard.state.CallState
import com.backbase.android.business.journey.approvals_dashboard.usecase.PositivePayAchUseCase
import com.backbase.android.business.journey.approvals_dashboard.usecase.response.ExceptionsCountResponse

internal class FakePositivePayAchUseCase : PositivePayAchUseCase {

    override suspend fun getExceptionsCount(): CallState<out ExceptionsCountResponse> =
        CallState.Success(
            ExceptionsCountResponse {
                exceptionsCount = 0
            }
        )
}