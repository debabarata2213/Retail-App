/*
* Created by Backbase R&D B.V. on 22/08/2024.
*/
package com.backbase.modelbank.retailbankingapp.engagement

import android.util.Base64
import com.backbase.android.Backbase
import com.backbase.android.client.gen2.engagementclient1.api.EngagementMetricsApi
import com.backbase.android.client.gen2.engagementclient1.api.EngagementMetricsApiParams
import com.backbase.android.client.gen2.engagementclient1.api.SelectBannerApi
import com.backbase.android.client.gen2.engagementclient1.api.SelectBannerApiParams
import com.backbase.android.client.gen2.engagementclient1.model.MetricClickPostRequest
import com.backbase.android.client.gen2.engagementclient1.model.SelectedBannerResource
import com.backbase.android.clients.common.ResponseListener
import com.backbase.android.retail.journey.accounts_and_transactions.banner.AccountsBannerEngagementInteractionRequest
import com.backbase.android.retail.journey.accounts_and_transactions.banner.AccountsBannerResponse
import com.backbase.android.retail.journey.accounts_and_transactions.banner.AccountsBannerUseCase
import com.backbase.android.retail.journey.accounts_and_transactions.banner.AccountsDeepRouting
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.CallState
import com.backbase.android.utils.net.response.Response
import com.backbase.engagementchannels.gen_2_engagements_client_1_banners_usecase.GetBannerRequest
import com.backbase.engagementchannels.notifications.core.util.Result
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.net.ssl.HttpsURLConnection
import kotlin.coroutines.resume
import kotlin.coroutines.suspendCoroutine

internal class EngagementAccountsBannerUseCase(
    private val request: GetBannerRequest,
    private val selectBannerApi: SelectBannerApi,
    private val metricsBannerApi: EngagementMetricsApi,
    private val dispatcher: CoroutineDispatcher = Dispatchers.IO,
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
                this.bannerUrl = result.response.bannerUrl
                this.deepRouting = if (result.response.routing != null) AccountsDeepRouting {
                    whereTo = result.response.routing?.whereTo
                    data = result.response.routing?.data
                } else null
                this.destination =
                    result.response.utmConfig?.destination?.run {
                        AccountsBannerResponse.Destination.values().find { it.value == this }
                    } ?: AccountsBannerResponse.Destination.ENGAGEMENT
                this.engagementId = result.response.utmConfig?.engagement
                this.creativeId = result.response.utmConfig?.creative
                this.targetUrl =
                    "${Backbase.getInstance()!!.configuration.experienceConfiguration.serverURL}/api/engagement${result.response.targetUrl}"
                this.result = AccountsBannerUseCase.AccountsBannerResult.SUCCESS
            }

            else -> AccountsBannerResponse {
                this.result = AccountsBannerUseCase.AccountsBannerResult.FAILURE
            }
        }
    }

    override suspend fun captureInteraction(requestParams: AccountsBannerEngagementInteractionRequest): CallState<out Unit> =
        withContext(dispatcher) {
            val response = metricsBannerApi.clickMetric(EngagementMetricsApiParams.ClickMetric {
                metricClickPostRequest = MetricClickPostRequest {
                    this.engagement = requestParams.engagementId
                    this.creative = requestParams.creativeId
                }
            }).execute()
            return@withContext if (response.isErrorResponse) {
                CallState.Error(response)
            } else {
                if (response.responseCode == HttpsURLConnection.HTTP_ACCEPTED || response.responseCode == HttpsURLConnection.HTTP_NO_CONTENT) {
                    CallState.Success(Unit)
                } else {
                    CallState.Error(response)
                }
            }
        }
}
