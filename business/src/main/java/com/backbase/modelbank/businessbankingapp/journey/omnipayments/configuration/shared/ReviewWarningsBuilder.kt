package com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared

import android.content.Context
import androidx.fragment.app.FragmentManager
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.components.TransferDetailsReviewViewV2_
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.utils.CountryResolver
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.view.WarningsListDialogFragment
import com.backbase.android.business.journey.common.extensions.getDimensionFromAttr
import com.backbase.android.business.journey.omnipayments.OPJDialogFragmentFactory
import com.backbase.android.business.journey.omnipayments.configuration.DetailedTransferAccountReviewViewConfiguration
import com.backbase.android.business.journey.omnipayments.configuration.PaymentDetailFetcherConfiguration
import com.backbase.android.business.journey.omnipayments.configuration.PaymentStatusTextConfiguration
import com.backbase.android.business.journey.omnipayments.hooks.ViewMutator
import com.backbase.android.business.journey.omnipayments.model.DialogScreenState
import com.backbase.android.business.journey.omnipayments.model.ViewMargin
import com.backbase.android.business.journey.omnipayments.model.usecase.Warning
import com.backbase.android.business.journey.omnipayments.model.usecase.response.GetPaymentOrderResponse
import com.backbase.android.business.journey.omnipayments.view.epoxy.model.AccountDetailsView_
import com.backbase.android.business.journey.omnipayments.view.epoxy.model.InlineAlertView_
import com.backbase.android.business.journey.omnipayments.view.epoxy.model.PaymentStatusView_
import com.backbase.android.business.journey.omnipayments.view.epoxy.viewdata.FromAccountViewData
import com.backbase.android.business.journey.omnipayments.view.epoxy.viewdata.ToAccountViewData
import com.backbase.android.design.inlinealert.InlineAlert
import com.backbase.android.design.inlinealert.warning
import com.backbase.deferredresources.DeferredText
import com.backbase.android.business.journey.omnipayments.R as OmniPaymentsR

/**
 * Class contains logic for warnings on Review Screen
 */
internal object ReviewWarningsBuilder {

    /** Known warnings keys from BE */

    private const val KEY_WARNING_DUPLICATE_PAYMENT = "payment-order.api.Validation.duplicate_payment_order"
    private const val KEY_WARNING_NSF = "payment-order.api.non-sufficient-balance"

    private const val PAYMENT_DUPLICATE_CONTEXT = "paymentId"

    /**
     * Configuration map to provide title for the warning with respective key,
     * if new warning needs to be supported, add new warningKey-titleStringRes pair here
     */
    private val warningTitleMap = mapOf<String, Int>(
        KEY_WARNING_DUPLICATE_PAYMENT to R.string.business_omnipayments_warning_title_duplicate_payment,
        KEY_WARNING_NSF to R.string.business_omnipayments_warning_title_nsf
    )

    /**
     * Configuration map to provide message for the warning with respective key,
     * if new warning needs to be supported, add new warningKey-titleStringRes pair here.
     */
    private val warningMessageMap = mapOf<String, Int>(
        KEY_WARNING_DUPLICATE_PAYMENT to R.string.business_omnipayments_warning_message_duplicate_payment,
        KEY_WARNING_NSF to R.string.business_omnipayments_warning_message_nsf
    )

    /**
     * Default warning title for the warning with unknown key.
     * Message of such warning will fallback to message from BE
     */
    private val warningDefaultTitle = R.string.business_omnipayments_warning_title_default

    /**
     * Builds a EpoxyModel Warning View to be used in StepLayout following this logic:
     * - if there no warnings, returns null
     * - if there is only one warning (either regular or duplicate payment) returns its EpoxyModel
     * - if there is multiple warnings, return aggregated "N warnings found" warning EpoxyModel with warning list details button
     */
    fun buildReviewWarnings(
        context : Context, fragmentManager: FragmentManager,
        warnings : List<Warning>?,
        rootViewId : Long,
        spacing : Int
    ) : InlineAlertView_? {
        if(warnings.isNullOrEmpty()) {
            return null
        }

        return if(warnings.size == 1) {
            val warning = warnings[0]

            if(warning.isDuplicatePaymentWarning()) {
                buildDuplicatePaymentWarningEpoxyView(
                    context, fragmentManager, warning, rootViewId, spacing)
            } else {
                buildWarningEpoxyView(context, warning, rootViewId, spacing)
            }
        } else {
            buildMultipleWarningsEpoxyView(context, fragmentManager, warnings, rootViewId, spacing)
        }
    }

    /**
     * Builds a native MDS InlineAlert view from warning to show in Warnings List Additional screen
     */
    fun buildWarningView(context: Context,
                         fragmentManager : FragmentManager,
                         warning: Warning) = InlineAlert(context).apply {
        warning()
        title = warning.getWarningLocalizedTitle().resolve(context)
        subtitle = warning.getWarningLocalizedMessage().resolve(context)

        //handle special duplicate payment warning case to show payment details
        if(warning.isDuplicatePaymentWarning()) {
            val buttonDef = DeferredText.Resource(R.string.business_omnipayments_warning_btn_duplicate_payment)
            primaryActionText = buttonDef.resolve(context)
            setOnPrimaryActionClickListener {
                showDuplicatePaymentDetails(fragmentManager, warning)
            }
        }
    }

    /**
     * Returns a DeferredText from warningTitleMap based on warning key
     * or warningDefaultTitle if no key found in map
     */
    private fun Warning.getWarningLocalizedTitle() : DeferredText =
        DeferredText.Resource(warningTitleMap[key] ?: warningDefaultTitle)

    /**
     * Returns a DeferredText from warningMessageMap based on warning key
     * or warning.message from BE if no key found in map
     */
    private fun Warning.getWarningLocalizedMessage() : DeferredText =
        if(warningMessageMap.containsKey(key)) {
            DeferredText.Resource(warningMessageMap[key]!!)
        } else {
            DeferredText.Constant(message ?: "")
        }

    private fun Warning.isDuplicatePaymentWarning() = KEY_WARNING_DUPLICATE_PAYMENT == key

    private fun buildWarningEpoxyView(context: Context, warning: Warning,
                                      rootViewId: Long, spacing: Int) : InlineAlertView_ {
        return InlineAlertView_().apply {
            val warningTitle = warning.getWarningLocalizedTitle()
            val warningSubtitle = warning.getWarningLocalizedMessage()

            id(rootViewId)
            state = State {
                margin = { ViewMargin(spacing, spacing, spacing, spacing) }
                title = { warningTitle.resolve(context) }
                subtitle = { warningSubtitle.resolve(context) }
            }
        }
    }

    private fun buildMultipleWarningsEpoxyView(context : Context, fragmentManager: FragmentManager,
                                               warnings : List<Warning>,
                                               rootViewId: Long, spacing: Int) : InlineAlertView_ {
        return InlineAlertView_().apply {
            val warningTitle = context.getString(R.string.business_omnipayments_multiple_warnings_message, warnings.size)
            val warningsDetailsButtonText = context.getString(R.string.business_omnipayments_multiple_warnings_button_text)

            id(rootViewId)
            state = State {
                margin = { ViewMargin(spacing, spacing, spacing, spacing) }
                title = { warningTitle }
                primaryActionText = { warningsDetailsButtonText }
            }
            listeners = Listeners {
                onPrimaryActionClickListener = {
                    WarningsListDialogFragment.newInstance(ArrayList(warnings))
                        .show(fragmentManager, "Warnings List")
                }
            }
        }
    }

    private fun buildDuplicatePaymentWarningEpoxyView(context : Context, fragmentManager: FragmentManager,
                                                      duplicatePaymentWarning: Warning,
                                                      rootViewId : Long,
                                                      spacing : Int,) : InlineAlertView_? {
        if(duplicatePaymentWarning.key != KEY_WARNING_DUPLICATE_PAYMENT) {
            return null
        }

        return InlineAlertView_().apply {
            val titleDef = duplicatePaymentWarning.getWarningLocalizedTitle()
            val subtitleDef = duplicatePaymentWarning.getWarningLocalizedMessage()

            id(rootViewId)
            state =  State {
                margin = { ViewMargin(spacing, spacing, spacing, spacing) }
                title = { titleDef.resolve(context) }
                subtitle = { subtitleDef.resolve(context) }
                primaryActionText = { DeferredText.Resource(R.string.business_omnipayments_warning_btn_duplicate_payment).resolve(context) }
            }
            listeners = Listeners {
                onPrimaryActionClickListener = {
                    showDuplicatePaymentDetails(fragmentManager, duplicatePaymentWarning)
                }
            }
        }
    }

    private fun showDuplicatePaymentDetails(fragmentManager: FragmentManager, warning: Warning) {
        val titleDef = warning.getWarningLocalizedTitle()

        val paymentId : String = ((warning.context as? Map<*, *>)
            ?.get(PAYMENT_DUPLICATE_CONTEXT) as? String) ?: ""

        OPJDialogFragmentFactory.createPaymentDetailFetcherDialogFragment(
            PaymentDetailFetcherConfiguration {
                analyticsLabel = "potential_duplicate"
                title = titleDef
                paymentOrderId = paymentId
                detailsStack = getDetailsStack()
            }
        ).show(fragmentManager, "Duplicate Payment Warning")
    }

    private fun getDetailsStack() :
                (dialogScreenState : DialogScreenState, response : GetPaymentOrderResponse, viewMutator : ViewMutator) -> Unit =
        { dialogScreenState, response, viewMutator ->
            val context = dialogScreenState.context
            val spacerXSmall = context.getDimensionFromAttr(OmniPaymentsR.attr.spacerXSmall)
            val viewList = listOf(
                PaymentStatusView_().apply {
                    id(0)
                    status = response.status
                    accountName = response.createdBy
                    createdAt = response.createdAt
                    textConfig = PaymentStatusTextConfiguration {

                    }
                    margin(ViewMargin(spacerXSmall, spacerXSmall, spacerXSmall, 0))
                },
                AccountDetailsView_()
                    .apply {
                        id(1)
                        state = State {
                            fromAccount = {
                                FromAccountViewData {
                                    name = response.originator?.name
                                    accountNumber = response.originatorAccount?.identification?.identification
                                    fromLabelText = DeferredText.Resource(R.string.business_omnipayments_from_label)
                                }
                            }
                            toAccount = {
                                ToAccountViewData {
                                    name = response.transferTransactionInformation?.counterparty?.name
                                    accountNumber = response.transferTransactionInformation
                                        ?.counterpartyAccount?.identification?.identification
                                    toLabelText = DeferredText.Resource(R.string.business_omnipayments_to_label)
                                }
                            }
                            configuration = {
                                DetailedTransferAccountReviewViewConfiguration {
                                    countryNameResolver = CountryResolver.buildCountryNameResolver()
                                    countryImageResolver = CountryResolver.buildCountryImageResolver(context)
                                }
                            }
                            margin = { ViewMargin(spacerXSmall, spacerXSmall, spacerXSmall, 0) }
                        }
                    },
                TransferDetailsReviewViewV2_().apply {
                    id(2)
                    margin(ViewMargin(spacerXSmall, spacerXSmall, spacerXSmall, 0))
                    amount(
                        PaymentReviewScreenTextProvider.amountDuplicatePaymentDetails(
                            context,
                            response
                        )
                    )
                    sections(
                        PaymentReviewScreenTextProvider.listDuplicatePaymentReviewSections(
                            context,
                            response
                        )
                    )
                }
            )
            viewMutator.setViews(viewList)
        }

}