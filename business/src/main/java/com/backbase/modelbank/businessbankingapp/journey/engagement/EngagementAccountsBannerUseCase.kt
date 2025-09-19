package com.backbase.modelbank.businessbankingapp.journey.engagement

import android.util.Base64
import com.backbase.android.Backbase
import com.backbase.android.client.gen2.engagementclient1.api.SelectBannerApi
import com.backbase.android.client.gen2.engagementclient1.api.SelectBannerApiParams
import com.backbase.android.client.gen2.engagementclient1.model.SelectedBannerResource
import com.backbase.android.clients.common.ResponseListener
import com.backbase.android.retail.journey.accounts_and_transactions.banner.AccountsBannerResponse
import com.backbase.android.retail.journey.accounts_and_transactions.banner.AccountsBannerUseCase
import com.backbase.android.utils.net.response.Response
import com.backbase.engagementchannels.core.util.Result
import com.backbase.engagementchannels.gen_2_engagements_client_1_banners_usecase.GetBannerRequest
import kotlin.coroutines.resume
import kotlin.coroutines.suspendCoroutine

internal class EngagementAccountsBannerUseCase(
    private val request: GetBannerRequest,
    private val selectBannerApi: SelectBannerApi,
) : AccountsBannerUseCase {

    override suspend fun getBanner(): AccountsBannerResponse {
        val result: Result<SelectedBannerResource, Response> = suspendCoroutine { continuation ->

            val spaceId = "${request.appName}.${request.screenName}.${request.campaignSpaceName}"
            selectBannerApi.selectBanner(
                SelectBannerApiParams.SelectBanner {
                    this.spaceId = spaceId
                    this.dimensions = request.campaignSpaceDimensions
                    this.locale = request.appLocale.toLanguageTag()
                }
            ).enqueue(listener = object : ResponseListener<SelectedBannerResource> {
                override fun onSuccess(payload: SelectedBannerResource) {
                    try {
                        continuation.resume(Result.OnSuccess(payload))
                    } catch (exception: Exception) {
                        continuation.resume(Result.OnFailure(Response(exception)))
                    }
                }

                override fun onError(errorResponse: Response) {
                    continuation.resume(Result.OnFailure(errorResponse))
                }
            })
        }

        return when (result) {
            is Result.OnSuccess -> AccountsBannerResponse {
                this.banner =
                    String(Base64.decode(result.response.creative.content, Base64.NO_WRAP))
                this.targetUrl =
                    "${Backbase.getInstance()!!.configuration.experienceConfiguration.serverURL}/api/engagement${result.response.targetUrl}"
                this.result = AccountsBannerUseCase.AccountsBannerResult.SUCCESS
            }

            else -> AccountsBannerResponse {
                this.result = AccountsBannerUseCase.AccountsBannerResult.FAILURE
            }
        }
    }
}