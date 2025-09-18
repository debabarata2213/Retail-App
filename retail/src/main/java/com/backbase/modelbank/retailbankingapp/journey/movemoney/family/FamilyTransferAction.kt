/*
* Created by Backbase R&D B.V. on 08/11/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.movemoney.family

import androidx.annotation.IdRes
import androidx.core.os.bundleOf
import androidx.navigation.NavController
import com.backbase.android.business.journey.common.extensions.put
import com.backbase.android.retail.journey.payments.PaymentJourney
import com.backbase.android.retail.journey.payments.PaymentJourneyType
import com.backbase.android.retail.journey.payments.model.PaymentParty
import com.backbase.deferredresources.DeferredDrawable
import com.backbase.deferredresources.DeferredText
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.journey.accounts_transactions.qab.FromPaymentPartyProvider
import com.backbase.modelbank.retailbankingapp.journey.accounts_transactions.qab.ToPaymentPartyProvider

internal fun NavController.showFamilyTransferPaymentOptions(
    @IdRes navigationActionId: Int,
    paymentParty: PaymentParty? = null
) = navigate(
    navigationActionId, bundleOf(
        TransferOptionsBottomSheetDialog.ARG_TITLE to DeferredText.Resource(R.string.retail_payments_transfer_dialog_header_title),
        TransferOptionsBottomSheetDialog.ARG_TRANSFER_OPTIONS to arrayListOf(
            TransferOptionsBottomSheetDialog.OptionItem(
                title = DeferredText.Resource(R.string.retail_payments_transfer_dialog_add_money_title),
                iconResDrawable = DeferredDrawable.Attribute(com.backbase.android.design.R.attr.iconCallReceived),
                onClick = {
                    navigate(
                        R.id.action_global_paymentJourney_transfer,
                        bundleOf(
                            PaymentJourney.PAYMENT_JOURNEY_TYPE to PaymentJourneyType.FamilyTransfer(
                                type = PaymentJourneyType.FamilyTransfer.TransferType.ADD_MONEY
                            )
                        ).apply {
                            paymentParty?.let {
                                put(
                                    PaymentJourney.PAYMENT_JOURNEY_ARGS,
                                    ToPaymentPartyProvider.provide(
                                        paymentParty,
                                        null
                                    )
                                )
                            }
                        }
                    )
                }
            ),
            TransferOptionsBottomSheetDialog.OptionItem(
                title = DeferredText.Resource(R.string.retail_payments_transfer_dialog_withdraw_money_title),
                iconResDrawable = DeferredDrawable.Attribute(com.backbase.android.design.R.attr.iconCallMade),
                onClick = {
                    navigate(
                        R.id.action_global_paymentJourney_transfer,
                        bundleOf(
                            PaymentJourney.PAYMENT_JOURNEY_TYPE to PaymentJourneyType.FamilyTransfer(
                                type = PaymentJourneyType.FamilyTransfer.TransferType.WITHDRAW_MONEY
                            )
                        ).apply {
                            paymentParty?.let {
                                put(
                                    PaymentJourney.PAYMENT_JOURNEY_ARGS,
                                    FromPaymentPartyProvider.provide(paymentParty, null)
                                )
                            }
                        }
                    )
                }
            )
        )
    )
)