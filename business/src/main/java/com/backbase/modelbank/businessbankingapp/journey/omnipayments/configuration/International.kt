package com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration

import android.content.Context
import com.airbnb.epoxy.EpoxyModel
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentReviewScreenTextProvider
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentReviewScreenTextProvider.toAddressString
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentTypesUtils
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentTypesUtils.formatAccountAmount
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.ReviewWarningsBuilder.buildReviewWarnings
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.utils.CountryResolver.buildCountryImageResolver
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.utils.CountryResolver.buildCountryNameResolver
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.utils.chargeBearerNotEmpty
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.utils.deliveryOptionsNotEmpty
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.utils.isNotZero
import com.backbase.android.business.journey.common.extensions.getDimensionFromAttr
import com.backbase.android.business.journey.common.extensions.navigateSafe
import com.backbase.android.business.journey.omnipayments.configuration.*
import com.backbase.android.business.journey.omnipayments.configuration.international.*
import com.backbase.android.business.journey.omnipayments.ext.getAvailableAccountNumber
import com.backbase.android.business.journey.omnipayments.model.OmniPayment
import com.backbase.android.business.journey.omnipayments.model.OmniPaymentResult
import com.backbase.android.business.journey.omnipayments.model.OmniPaymentResultV2
import com.backbase.android.business.journey.omnipayments.model.PaymentAccount
import com.backbase.android.business.journey.omnipayments.model.TrackerScreenName.PaymentStep.CREATE_BENEFICIARY
import com.backbase.android.business.journey.omnipayments.model.TrackerScreenName.PaymentStep.EDIT_BENEFICIARY
import com.backbase.android.business.journey.omnipayments.model.TrackerScreenName.PaymentStep.PAYMENT_CONFIRMATION
import com.backbase.android.business.journey.omnipayments.model.TrackerScreenName.PaymentStep.PAYMENT_REVIEW
import com.backbase.android.business.journey.omnipayments.model.TrackerScreenName.PaymentStep.SELECT_BENEFICIARY
import com.backbase.android.business.journey.omnipayments.model.TrackerScreenName.PaymentStep.SELECT_ORIGINATOR
import com.backbase.android.business.journey.omnipayments.model.TrackerScreenName.PaymentStep.TRANSFER_DETAILS
import com.backbase.android.business.journey.omnipayments.model.TrackerScreenName.ViewComponent.ADDRESS
import com.backbase.android.business.journey.omnipayments.model.TrackerScreenName.ViewComponent.BANK_ADDRESS
import com.backbase.android.business.journey.omnipayments.model.TrackerScreenName.ViewComponent.CORRESPONDENT_BANK_ADDRESS
import com.backbase.android.business.journey.omnipayments.model.TrackerScreenName.ViewComponent.DESCRIPTION
import com.backbase.android.business.journey.omnipayments.model.TrackerScreenName.ViewComponent.INTERMEDIARY_BANK_ADDRESS
import com.backbase.android.business.journey.omnipayments.model.ViewMargin
import com.backbase.android.business.journey.omnipayments.model.paymentoption.Schedule
import com.backbase.android.business.journey.omnipayments.model.paymentoption.TitleDescriptionModel
import com.backbase.android.business.journey.omnipayments.model.usecase.ProductSummary
import com.backbase.android.business.journey.omnipayments.model.usecase.response.PostValidatePaymentOrdersResponse
import com.backbase.android.business.journey.omnipayments.view.epoxy.model.*
import com.backbase.android.business.journey.omnipayments.view.epoxy.viewdata.FromAccountViewData
import com.backbase.android.common.utils.formatter.SepaFormatter
import com.backbase.android.retail.feature_filter.entitlements.UserEntitlement
import com.backbase.deferredresources.DeferredDrawable
import com.backbase.deferredresources.DeferredText
import com.backbase.deferredresources.DeferredTextArray
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PayloadBuilder
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentTypesUtils.clearPaymentDetailsData
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentTypesUtils.clearPaymentRoutingData
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentTypesUtils.clearPaymentTypeData
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentTypesUtils.getAvailableBalanceViewData
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentTypesUtils.getBookedBalanceViewData
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentTypesUtils.insufficientFundsValidator
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentTypesUtils.saveTransferToAccountInitialCurrency
import com.mynameismidori.currencypicker.ExtendedCurrency
import java.math.BigDecimal
import java.util.ArrayList
import java.util.Currency
import com.backbase.android.business.journey.omnipayments.R as OmniPaymentsR

/**
 * Created by Backbase R&D B.V on 03/11/2020.
 * International payments configurations
 */
object International {

    private const val PAYMENT_TYPE = "INTERNATIONAL_TRANSFER"

    /** Balance configuration start **/

    private val accountToBalanceViewDataMapping = { context : Context, productSummary : ProductSummary ->
        val balances: ArrayList<AccountListUiDataMapper.BalanceViewData> = ArrayList()
        PaymentTypesUtils.getBalanceViewDataNoLabel(
            context,
            productSummary.availableBalance,
            productSummary.currency
        )?.let { balances.add(it) }
        balances
    }

    private val accountToBalanceMapping = { productSummary : ProductSummary ->
        PaymentTypesUtils.getAvailableBalance(productSummary)
    }

    private val availableFundsLabel = { context : Context, omniPayment : OmniPayment ->
        val fromAccountOrigin = omniPayment.fromAccount.originObject

        if(fromAccountOrigin != null && fromAccountOrigin is ProductSummary) {
            val balanceViewData = accountToBalanceViewDataMapping(context, fromAccountOrigin).firstOrNull()
            balanceViewData?.let {
                balanceViewData.balanceLabel?.let {
                    "${balanceViewData.balanceLabel} ${balanceViewData.balanceValue}"
                } ?: "Available ${balanceViewData.balanceValue}"
            } ?: ""
        } else ""
    }

    /** Balance configuration end **/

    val payment = Payment {
        icon = DeferredDrawable.Resource(R.drawable.ic_baseline_international_24)
        title = DeferredText.Resource(R.string.business_omnipayments_payment_menu_international)
        subtitle = DeferredText.Resource(R.string.business_omnipayments_payment_menu_international_desc)
        routerName = "international"
        configuration = OmniPaymentsConfiguration {
            navigationGraph = R.navigation.navigation_international
            relatedEntitlements = listOf(
                UserEntitlement("Payments", "US Foreign Wire", "create")
            )
            steps = Steps {
                +Step {
                    id = R.id.fromAccount
                    analyticsLabel = { SELECT_ORIGINATOR }
                    subTitle = DeferredText.Resource(R.string.business_omnipayments_from_account_screen_title)
                    layoutBuilder = { context, fragmentManager, navController, omniPaymentModel ->
                        AccountsListLayout {
                            enableSearch = true
                            accountFetchParameters = AccountFetchParameters {
                                businessFunction =
                                    AccountFetchParameters.BusinessFunction.US_FOREIGN_WIRE
                                resourceName = AccountFetchParameters.ResourceName.PAYMENTS
                                accountType = AccountFetchParameters.AccountType.DEBIT
                                privilege = AccountFetchParameters.Privilege.CREATE
                            }
                            text = AccountsListTextConfiguration {
                                searchHint = DeferredText.Resource(R.string.business_omnipayments_accounts_search_hint)
                            }
                            uiMapper = AccountListUiDataMapper {
                                balances = accountToBalanceViewDataMapping
                            }
                            accountMapper = AccountMapper {
                                balances = accountToBalanceMapping
                            }
                        }
                    }
                    onComplete =
                        { _, navController, _, _, _ ->
                            navController.navigateSafe(R.id.action_fromAccount_to_transferTo)
                        }
                }
                +Step {
                    id = R.id.transferTo
                    analyticsLabel = { SELECT_BENEFICIARY }
                    subTitle = DeferredText.Resource(R.string.business_omnipayments_transfer_to_screen_title)
                    layoutBuilder = { context, fragmentManager, navController, omniPaymentModel ->
                        ContactsListLayout {
                            enableSearch = true
                            listButton = { isVisible, onClick ->
                                isVisible(true)
                                onClick {
                                    omniPaymentModel.toAccount = PaymentAccount()
                                    navController.navigateSafe(R.id.action_transferTo_to_newBeneficiary)
                                }
                            }
                            text = ContactsListTextConfiguration {
                                searchHint = DeferredText.Resource(R.string.business_omnipayments_beneficiaries_search_hint)
                                listButtonText = DeferredText.Resource(R.string.business_omnipayments_add_beneficiary_button)
                            }
                            image = ContactsListImageConfiguration {
                                listButtonImage =
                                    DeferredDrawable.Resource(R.drawable.ic_outline_person_add_24)
                            }

                            uiMapper = ContactListUiDataMapper { }

                            contactMapper = ContactMapper { }
                        }
                    }
                    onComplete =
                        { _, navController, _, omniPaymentModel, _ ->
                            saveTransferToAccountInitialCurrency(omniPaymentModel)
                            navController.navigateSafe(R.id.action_transferTo_to_newBeneficiary)
                        }
                }
                +Step {
                    id = R.id.newBeneficiary
                    analyticsLabel = { omniPayment ->
                        if (omniPayment.toAccount.accountName.isBlank() && omniPayment.toAccount.contactName.isBlank())
                            CREATE_BENEFICIARY
                        else
                            EDIT_BENEFICIARY
                    }
                    subTitle = DeferredText.Resource(R.string.business_omnipayments_beneficiary_details_screen_title)
                    shouldSubTitleBeExpandable = false
                    layoutBuilder = { context, fragmentManager, navController, omniPaymentModel ->
                        InternationalLayout.Beneficiary {

                            requirementErrorMessage = null
                            val countryPickerConfiguration = SanctionedEntryPickerConfiguration {
                                text = SanctionedEntriesPickerTextConfiguration {
                                    inputLabel = DeferredText.Resource(R.string.business_omnipayments_country_label)
                                }
                                isSearchEnabled = { true }
                                countryNameResolver = buildCountryNameResolver()
                                countryImageResolver = buildCountryImageResolver(context)
                                analyticsLabel = "country_picker"
                            }

                            bankCountryPicker = countryPickerConfiguration

                            beneficiaryAddress = AddressInputPreviewConfiguration {
                                text = AddressInputPreviewTextConfiguration {
                                    newAddressTitle =
                                        DeferredText.Resource(R.string.business_omnipayments_international_beneficiary_address_new)
                                    editAddressTitle =
                                        DeferredText.Resource(R.string.business_omnipayments_international_beneficiary_address_edit)
                                }
                                countryPicker = countryPickerConfiguration
                                isRequired = false
                                analyticsLabel = ADDRESS
                            }
                            bankName = InlineTextInputConfiguration {
                                primaryLabel =
                                    DeferredText.Resource(R.string.business_omnipayments_international_bank_name)
                                secondaryLabel =
                                    DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_general_optional_indicator_label)
                            }
                            bankAddress = AddressInputPreviewConfiguration {
                                text = AddressInputPreviewTextConfiguration {
                                    newAddressTitle =
                                        DeferredText.Resource(R.string.business_omnipayments_international_bank_address_new)
                                    editAddressTitle =
                                        DeferredText.Resource(R.string.business_omnipayments_international_bank_address_edit)
                                }
                                countryPicker = countryPickerConfiguration
                                isRequired = false
                                analyticsLabel = BANK_ADDRESS
                            }
                        }
                    }
                    onComplete =
                        { _, navController, _, omniPaymentModel, skipStep ->
                            clearPaymentDetailsData(omniPaymentModel)
                            clearPaymentTypeData(omniPaymentModel)
                            clearPaymentRoutingData(omniPaymentModel)
                            if (skipStep == true) {
                                navController.popBackStack()
                                navController.navigateSafe(R.id.action_transferTo_to_paymentDetails)
                            } else
                                navController.navigateSafe(R.id.action_newBeneficiary_to_paymentDetails)
                        }
                }
                +Step {
                    id = R.id.paymentDetails
                    analyticsLabel = { TRANSFER_DETAILS }
                    subTitle = DeferredText.Resource(R.string.business_omnipayments_transfer_details_screen_title)
                    shouldSubTitleBeExpandable = false
                    layoutBottomOffset = R.dimen.bottom_offset_payment_details
                    layoutBuilder = { context, fragmentManager, navController, omniPaymentModel ->
                        InternationalLayout.PaymentDetails {
                            fromAccount = { omniPaymentModel.fromAccount.displayName }
                            beneficiaryAccount = { omniPaymentModel.toAccount.contactName }
                            bottomSheet = InternationalLayout.PaymentDetailsBottomSheet {
                                transferAmount = TransferAmountOverview {
                                    title = DeferredText.Resource(R.string.business_omnipayments_amount_to_transfer)
                                    titleTextAppearance = R.style.InternationalSubtitle1Medium
                                    subtitleTextAppearance = R.style.InternationalSubtitle1Medium
                                    shouldUseIsoFormat = { PaymentTypesUtils.enableIsoFormat }
                                    shouldAbbreviate = PaymentTypesUtils.shouldAbbreviate
                                }

                                transferAmountConverted = TransferAmountOverview {
                                    title = DeferredText.Resource(R.string.business_omnipayments_international_you_pay)
                                    titleTextAppearance = OmniPaymentsR.attr.textAppearanceSubtitle2
                                    subtitleTextAppearance = OmniPaymentsR.attr.textAppearanceSubtitle2
                                    shouldUseIsoFormat = { PaymentTypesUtils.enableIsoFormat }
                                    shouldAbbreviate = PaymentTypesUtils.shouldAbbreviate
                                }

                                transferFeeAmount = TransferAmountOverview {
                                    title = DeferredText.Resource(R.string.business_omnipayments_transfer_fee_label)
                                    titleTextAppearance = OmniPaymentsR.attr.textAppearanceSubtitle2
                                    subtitleTextAppearance = OmniPaymentsR.attr.textAppearanceSubtitle2
                                    shouldUseIsoFormat = { PaymentTypesUtils.enableIsoFormat }
                                    shouldAbbreviate = PaymentTypesUtils.shouldAbbreviate
                                }
                            }
                            paymentDescription = PaymentDescription {
                                text = TextInputPreviewTextConfiguration {
                                    //preview
                                    previewTitle = DeferredText.Resource(R.string.business_omnipayments_transfer_desc)
                                    previewDescription =
                                        DeferredText.Resource(R.string.business_omnipayments_payment_optional)
                                    //input
                                    inputTitle = DeferredText.Resource(R.string.business_omnipayments_payment_input_title)
                                    inputDescription =
                                        DeferredText.Resource(R.string.business_omnipayments_payment_input_desc)
                                    inputAllowedCharactersDescription =
                                        DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_text_input_allowed_character_label)
                                    inputSuggestions = DeferredTextArray.Resource(
                                        R.array.description_suggestions,
                                        DeferredTextArray.Resource.Type.STRING
                                    )
                                }
                                value = { omniPaymentModel.description }
                                requiredValue = false
                                forbiddenCharacters = charArrayOf('\\')
                                analyticsLabel = DESCRIPTION
                            }
                            amount = PaymentAmount {
                                submitValidators = listOf(insufficientFundsValidator(omniPaymentModel), ::isNotZero)
                                availableFunds = {
                                    availableFundsLabel(context, omniPaymentModel)
                                }
                                shouldSelectorDisplayCurrencySymbol = {
                                    PaymentTypesUtils.enableIsoFormat.not()
                                }
                                currencyNameResolver = { iso ->
                                    DeferredText.Constant(Currency.getInstance(iso).displayName)
                                }
                                currencyImageResolver = { iso ->
                                    val currency = ExtendedCurrency.getCurrencyByISO(iso) ?: null
                                    currency?.let { DeferredDrawable.Resource(it.flag) }
                                        ?: DeferredDrawable.Constant(null)
                                }
                                currencyPickerAnalyticsLabel = "currency_picker"
                                fundsValidator = insufficientFundsValidator(omniPaymentModel)
                            }
                            val bankNameConfig = InlineTextInputConfiguration {
                                primaryLabel =
                                    DeferredText.Resource(R.string.business_omnipayments_international_bank_name)
                                secondaryLabel =
                                    DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_general_optional_indicator_label)
                            }
                            val correspondentBankAddressConfig = AddressInputPreviewConfiguration {
                                text = AddressInputPreviewTextConfiguration {
                                    newAddressTitle =
                                        DeferredText.Resource(R.string.business_omnipayments_international_bank_address_new)
                                    editAddressTitle =
                                        DeferredText.Resource(R.string.business_omnipayments_international_bank_address_edit)
                                }
                                countryPicker = SanctionedEntryPickerConfiguration {
                                    countryNameResolver = buildCountryNameResolver()
                                    countryImageResolver = buildCountryImageResolver(context)
                                    analyticsLabel = "country_picker"
                                }
                                analyticsLabel = CORRESPONDENT_BANK_ADDRESS
                            }
                            val intermediaryBankAddressConfig = AddressInputPreviewConfiguration {
                                text = AddressInputPreviewTextConfiguration {
                                    newAddressTitle =
                                        DeferredText.Resource(R.string.business_omnipayments_international_bank_address_new)
                                    editAddressTitle =
                                        DeferredText.Resource(R.string.business_omnipayments_international_bank_address_edit)
                                }
                                countryPicker = SanctionedEntryPickerConfiguration {
                                    countryNameResolver = buildCountryNameResolver()
                                    countryImageResolver = buildCountryImageResolver(context)
                                    analyticsLabel = "country_picker"
                                }
                                analyticsLabel = INTERMEDIARY_BANK_ADDRESS
                            }
                            paymentRouting = PaymentRouting {
                                text = RoutingInputPreviewTextConfiguration {
                                    inputCorrespondentNameLabel = bankNameConfig
                                    inputCorrespondentAddress = correspondentBankAddressConfig
                                    inputIntermediaryNameLabel = bankNameConfig
                                    inputIntermediaryAddress = intermediaryBankAddressConfig
                                }
                                analyticsLabel = "transfer_routing"
                            }
                            paymentSchedule = PaymentSchedule {
                                text = ScheduleInputPreviewTextConfiguration { }
                                showDotExitLine = false
                                analytics = ScheduleInputAnalyticsConfiguration {
                                    rootAnalyticsLabel = "execution_date"
                                    todayAnalyticsLabel = "execution_date_today"
                                    scheduleAnalyticsLabel = "execution_date_schedule"
                                    repeatAnalyticsLabel = "execution_date_repeat"
                                }
                                scheduleSections = setOf(
                                    Schedule.ScheduleSection.TODAY,
                                    Schedule.ScheduleSection.SCHEDULE,
                                    Schedule.ScheduleSection.REPEAT,
                                )
                                paymentTypeIdentifier = PAYMENT_TYPE
                                executionStrategy = PaymentSchedule.ExecutionStrategy.BLOCKING
                            }

                            paymentPriority = PaymentPriority {
                                submitValidators = listOf(::deliveryOptionsNotEmpty)
                                enableIsoFormat = PaymentTypesUtils.enableIsoFormat
                                shouldAbbreviate = PaymentTypesUtils.shouldAbbreviate
                            }

                            paymentChargeBearer = PaymentChargeBearer {
                                label =
                                    DeferredText.Resource(R.string.business_omnipayments_international_how_fees_are_paid)
                                hint =
                                    DeferredText.Resource(R.string.business_omnipayments_international_charge_bearer_hint)
                                title =
                                    DeferredText.Resource(R.string.business_omnipayments_international_how_fees_are_paid)
                                submitValidators = listOf(::chargeBearerNotEmpty)
                                listMapper = { itemId ->
                                    when (itemId) {
                                        "OUR" -> TitleDescriptionModel {
                                            id = "OUR"
                                            title =
                                                DeferredText.Resource(R.string.business_omnipayments_international_charge_bearer_our_title)
                                            description =
                                                DeferredText.Resource(R.string.business_omnipayments_international_charge_bearer_our_desc)
                                        }
                                        "BEN" -> TitleDescriptionModel {
                                            id = "BEN"
                                            title =
                                                DeferredText.Resource(R.string.business_omnipayments_international_charge_bearer_ben_title)
                                            description =
                                                DeferredText.Resource(R.string.business_omnipayments_international_charge_bearer_ben_desc)
                                        }
                                        "SHA" -> TitleDescriptionModel {
                                            id = "SHA"
                                            title =
                                                DeferredText.Resource(R.string.business_omnipayments_international_charge_bearer_sha_title)
                                            description =
                                                DeferredText.Resource(R.string.business_omnipayments_international_charge_bearer_sha_desc)
                                        }
                                        else -> TitleDescriptionModel { }
                                    }
                                }
                                analyticsLabel = "charge_bearer"
                            }
                            purposeOfPayment = PurposeOfPaymentConfig {
                                sanctionedCountry =
                                    omniPaymentModel.sanctionedCountries.firstOrNull { sanctionedCountry ->
                                        sanctionedCountry.country == omniPaymentModel.toAccount.bankPostalAddress?.country
                                    }

                                didChangeMessageText = {
                                    omniPaymentModel.messageToBank = it.toString()
                                }
                                didChangePurposeOfPayment = { purposeOfPayment ->
                                    omniPaymentModel.purposeOfPaymentOmniPaymentStructured =
                                        purposeOfPayment
                                }
                                initialPurposeOfPayment = {
                                    omniPaymentModel.purposeOfPaymentOmniPaymentStructured
                                }
                                initialMessageToBeneficiaryBank = {
                                    omniPaymentModel.messageToBank
                                }
                            }

                        }
                    }
                    onComplete =
                        { _, navController, _, omniPayment, _ ->
                            createPayloadBuilder(omniPayment).validatePayment {
                                navController.navigateSafe(R.id.action_paymentDetails_to_review)
                            }
                        }
                }
                +Step {
                    id = R.id.review
                    analyticsLabel = { PAYMENT_REVIEW }
                    subTitle = DeferredText.Resource(R.string.business_omnipayments_review_transfer_screen_title)
                    layoutBuilder = { context, fragmentManager, navController, omniPaymentModel ->
                        PaymentReviewLayout {
                            val spacerSmall = context.getDimensionFromAttr(OmniPaymentsR.attr.spacerSmall)
                            val spacerXSmall = context.getDimensionFromAttr(OmniPaymentsR.attr.spacerXSmall)
                            val spacer2XSmall = context.getDimensionFromAttr(OmniPaymentsR.attr.spacer2XS)
                            text = PaymentReviewTextConfiguration {
                                continueButton = DeferredText.Resource(R.string.business_omnipayments_submit_label)
                            }
                            retryHandler = { onComplete ->
                                val onCompleteV2: (OmniPaymentResultV2<PostValidatePaymentOrdersResponse>) -> Unit = { result ->
                                    when(result) {
                                        is OmniPaymentResultV2.OnSuccess -> {
                                            onComplete(OmniPaymentResult.OnSuccess)
                                        }
                                        is OmniPaymentResultV2.OnError -> {
                                            onComplete(OmniPaymentResult.OnError(result.response))
                                        }
                                    }
                                }

                                createPayloadBuilder(omniPaymentModel).validatePayment(onCompleteV2)
                            }
                            stackDynamic = { stackState ->

                                val list: MutableList<EpoxyModel<*>> = mutableListOf()

                                operator fun EpoxyModel<*>.unaryPlus() {
                                    list.add(this)
                                }

                                val rootWarningView = buildReviewWarnings(
                                    context, fragmentManager, omniPaymentModel.warnings,
                                    60, spacerXSmall)

                                if(rootWarningView != null) {
                                    +rootWarningView
                                }

                                val balanceViewDataList =
                                    (omniPaymentModel.fromAccount.originObject as? ProductSummary)
                                        ?.let { fromAccountOrigin ->
                                            accountToBalanceViewDataMapping(context, fromAccountOrigin)
                                                .map {
                                                    FromAccountViewData.BalanceViewData(
                                                        it.balanceLabel,
                                                        it.balanceValue
                                                    )
                                                }
                                        } ?: emptyList()

                                +TransferAccountReviewView_().apply {
                                    id(1)
                                    margin(ViewMargin(spacerSmall,spacerXSmall,spacerSmall,spacerSmall,))
                                    fromLabel(DeferredText.Resource(R.string.business_omnipayments_from_label))
                                    fromAccountName(omniPaymentModel.fromAccount.displayName)
                                    fromAccountNumber(SepaFormatter.format(omniPaymentModel.fromAccount.getAvailableAccountNumber()))
                                    fromBalances(balanceViewDataList)
                                    toLabel(DeferredText.Resource(R.string.business_omnipayments_to_label))
                                    toAccountName(omniPaymentModel.toAccount.contactAccountName)
                                    toAccountNumber(SepaFormatter.format(omniPaymentModel.toAccount.getAvailableAccountNumber()))
                                }
                                +TransferTitleSubtitlePreviewView_().apply {
                                    id(2)
                                    margin(ViewMargin(spacer2XSmall,0,0,0))
                                    title(DeferredText.Resource(R.string.business_omnipayments_amount_to_transfer))
                                    blankSubtitlePlaceholder(DeferredText.Resource(R.string.business_omnipayments_no_amount))
                                    subtitle {
                                        formatAccountAmount(context,
                                            omniPaymentModel.amount,
                                            omniPaymentModel.toAccount.currencyCode)
                                    }
                                    subtitleTextAppearance(R.style.PaymentReviewAmount)
                                    hideBottomSeparator { true }
                                }

                                val from = omniPaymentModel.fromAccount.currencyCode
                                val to = omniPaymentModel.toAccount.currencyCode
                                val exchangeRate = omniPaymentModel.exchangeRate

                                if (from != to && exchangeRate != BigDecimal.ZERO) {
                                    +HorizontalTitleSubtitlePreviewView_().apply {
                                        id(3)
                                        margin(ViewMargin(spacerSmall,spacerXSmall,spacerSmall,0))
                                        titleTextAppearance(R.style.PaymentReviewBody2MSecondary)
                                        subtitleTextAppearance(R.style.PaymentReviewBody1MSecondary)
                                        titleValue { context.getString(R.string.business_omnipayments_international_you_pay) }
                                        subtitleValue {
                                            val amount = PaymentTypesUtils.getAmountInOwnCurrency(
                                                omniPaymentModel.amount, omniPaymentModel.exchangeRate, false)
                                            val currency = omniPaymentModel.fromAccount.currencyCode
                                            val formattedValue = currency?.let { safeCurrency ->
                                                formatAccountAmount(context,
                                                    amount, safeCurrency)
                                            } ?: amount

                                            "≈ $formattedValue"
                                        }
                                    }
                                }
                                +HorizontalTitleSubtitlePreviewView_().apply {
                                    id(4)
                                    margin(ViewMargin(spacerSmall,spacerXSmall,spacerSmall,0,))
                                    titleTextAppearance(R.style.PaymentReviewBody2MSecondary)
                                    subtitleTextAppearance(R.style.PaymentReviewBody1MSecondary)
                                    titleValue { context.getString(R.string.business_omnipayments_transfer_fee_review_label) }
                                    subtitleValue {
                                        val currency = omniPaymentModel.transferFeeCurrencyCode
                                        val formattedValue = currency?.let { safeCurrency ->
                                            formatAccountAmount(context,
                                                omniPaymentModel.transferFee,
                                                safeCurrency)
                                        } ?: BigDecimal.ZERO

                                        "$formattedValue"
                                    }
                                }
                                when {
                                    exchangeRate == BigDecimal.ZERO -> +TextView_().apply {
                                        id(5)
                                        margin(
                                            ViewMargin(
                                                spacerSmall,
                                                spacerXSmall,
                                                spacerSmall,
                                                0
                                            )
                                        )
                                        textAppearance(R.style.PaymentReviewSubtitle2Secondary)
                                        textValue {
                                            context.getString(OmniPaymentsR.string.business_omnipayments_currency_exchange_unavailable_error)
                                        }
                                    }

                                    from != to -> +TextView_().apply {
                                        id(5)
                                        margin(
                                            ViewMargin(
                                                spacerSmall,
                                                spacerXSmall,
                                                spacerXSmall,
                                                0,
                                            )
                                        )
                                        textAppearance(R.style.PaymentReviewSubtitle2Secondary)
                                        textValue {
                                            val rate = omniPaymentModel.exchangeRate.toString()
                                            val label =
                                                context.getString(R.string.business_omnipayments_international_exchange_rate_label)
                                            "$label 1 $from ≈ $rate $to"
                                        }
                                    }
                                }
                                +TextView_().apply {
                                    id(6)
                                    margin(ViewMargin(spacerSmall, spacerXSmall, spacerSmall, 0,))
                                    textAppearance(R.style.PaymentReviewSubtitle2Secondary)
                                    textValue {
                                        PaymentReviewScreenTextProvider.formatPaymentConditions(
                                            context,
                                            omniPaymentModel
                                        )
                                    }
                                }
                                +SeparatorView_().apply {
                                    id(7)
                                    margin(ViewMargin(spacerSmall, spacerSmall, 0, 0))
                                }

                                omniPaymentModel.correspondentBank?.apply {
                                    val hasBankBranchCode = !bankBranchCode.isNullOrEmpty()
                                    val hasName = !name.isNullOrEmpty()
                                    val hasPostalAddress = !bankAddress?.postCode.isNullOrEmpty()

                                    when {
                                        hasBankBranchCode && hasName && hasPostalAddress -> {
                                            +TransferTitleSubtitlePreviewView_().apply {
                                                id(8)
                                                margin(
                                                    ViewMargin(
                                                        spacer2XSmall,
                                                        spacerSmall,
                                                        0,
                                                        0,
                                                    )
                                                )

                                                title(DeferredText.Resource(R.string.business_omnipayments_international_correspondent_bank))
                                                subtitle {
                                                    val label =
                                                        context.getString(R.string.business_omnipayments_international_swift_bic_label)
                                                    "$label $bankBranchCode"
                                                }
                                                subtitleTextAppearance(R.style.PaymentReviewBody1MSecondary)
                                                hideBottomSeparator { true }
                                            }
                                            +TextView_().apply {
                                                id(81)
                                                margin(ViewMargin(spacerSmall,spacerXSmall,spacerSmall,0,))
                                                textAppearance(R.style.PaymentReviewBody1MSecondary)
                                                textValue { name }
                                            }
                                            +TextView_().apply {
                                                id(82)
                                                margin(ViewMargin(spacerSmall,spacerXSmall,spacerSmall,0,))
                                                textAppearance(R.style.PaymentReviewSubtitle2Secondary)
                                                textValue {
                                                    bankAddress.toAddressString()
                                                }
                                            }
                                            +SeparatorView_().apply {
                                                id(82)
                                                margin(ViewMargin(spacerSmall,spacerSmall,0,0))

                                            }
                                        }
                                        hasBankBranchCode && hasName -> {
                                            +TransferTitleSubtitlePreviewView_().apply {
                                                id(8)
                                                margin(ViewMargin(spacer2XSmall,spacerSmall,0,0,))
                                                title(DeferredText.Resource(R.string.business_omnipayments_international_correspondent_bank))
                                                subtitle {
                                                    val label =
                                                        context.getString(R.string.business_omnipayments_international_swift_bic_label)
                                                    "$label $bankBranchCode"
                                                }
                                                subtitleTextAppearance(R.style.PaymentReviewBody1MSecondary)
                                                hideBottomSeparator { true }
                                            }
                                            +TextView_().apply {
                                                id(81)
                                                margin(ViewMargin(spacerSmall,spacerXSmall,spacerSmall,0))
                                                textAppearance(R.style.PaymentReviewBody1MSecondary)
                                                textValue { name }
                                            }
                                            +SeparatorView_().apply {
                                                id(82)
                                                margin(ViewMargin(spacerSmall,spacerSmall,0,0))
                                            }
                                        }
                                        hasBankBranchCode && hasPostalAddress -> {
                                            +TransferTitleSubtitlePreviewView_().apply {
                                                id(8)
                                                margin(ViewMargin(spacer2XSmall,spacerSmall,0,0))
                                                title(DeferredText.Resource(R.string.business_omnipayments_international_correspondent_bank))
                                                subtitle {
                                                    val label =
                                                        context.getString(R.string.business_omnipayments_international_swift_bic_label)
                                                    "$label $bankBranchCode"
                                                }
                                                subtitleTextAppearance(R.style.PaymentReviewBody1MSecondary)
                                                hideBottomSeparator { true }
                                            }
                                            +TextView_().apply {
                                                id(82)
                                                margin(ViewMargin(spacerSmall,spacerXSmall,spacerSmall,0,))
                                                textAppearance(R.style.PaymentReviewSubtitle2Secondary)
                                                textValue {
                                                    bankAddress.toAddressString()
                                                }
                                            }
                                            +SeparatorView_().apply {
                                                id(82)
                                                margin(ViewMargin(spacerSmall,spacerSmall,0,0))
                                            }
                                        }
                                        hasBankBranchCode -> {
                                            +TransferTitleSubtitlePreviewView_().apply {
                                                id(8)
                                                margin(ViewMargin(spacer2XSmall,spacerSmall,0,0))
                                                title(DeferredText.Resource(R.string.business_omnipayments_international_correspondent_bank))
                                                subtitle {
                                                    val label =
                                                        context.getString(R.string.business_omnipayments_international_swift_bic_label)
                                                    "$label $bankBranchCode"
                                                }
                                                subtitleTextAppearance(R.style.PaymentReviewBody1MSecondary)
                                                hideBottomSeparator { false }
                                            }
                                        }
                                    }
                                }

                                omniPaymentModel.intermediaryBank?.apply {
                                    val hasBankBranchCode = !bankBranchCode.isNullOrEmpty()
                                    val hasName = !name.isNullOrEmpty()
                                    val hasPostalAddress = !bankAddress?.postCode.isNullOrEmpty()

                                    when {
                                        hasBankBranchCode && hasName && hasPostalAddress -> {
                                            +TransferTitleSubtitlePreviewView_().apply {
                                                id(9)
                                                margin(ViewMargin(spacer2XSmall, spacerSmall, 0, 0))
                                                title(DeferredText.Resource(R.string.business_omnipayments_international_intermediary_bank))
                                                subtitle {
                                                    val label =
                                                        context.getString(R.string.business_omnipayments_international_swift_bic_label)
                                                    "$label $bankBranchCode"
                                                }
                                                subtitleTextAppearance(R.style.PaymentReviewBody1MSecondary)
                                                hideBottomSeparator { true }
                                            }
                                            +TextView_().apply {
                                                id(91)
                                                margin(
                                                    ViewMargin(
                                                        spacerSmall,
                                                        spacerXSmall,
                                                        spacerSmall,
                                                        0
                                                    )
                                                )

                                                textAppearance(R.style.PaymentReviewBody1MSecondary)
                                                textValue { name }
                                            }
                                            +TextView_().apply {
                                                id(92)
                                                margin(ViewMargin(spacerSmall,spacerXSmall,spacerSmall,0))
                                                textAppearance(R.style.PaymentReviewSubtitle2Secondary)
                                                textValue {
                                                    bankAddress.toAddressString()
                                                }
                                            }
                                            +SeparatorView_().apply {
                                                id(93)
                                                margin(ViewMargin(spacerSmall,spacerSmall,0,0))
                                            }
                                        }
                                        hasBankBranchCode && hasName -> {
                                            +TransferTitleSubtitlePreviewView_().apply {
                                                id(8)
                                                margin(ViewMargin(spacer2XSmall,spacerSmall,0,0))
                                                title(DeferredText.Resource(R.string.business_omnipayments_international_intermediary_bank))
                                                subtitle {
                                                    val label =
                                                        context.getString(R.string.business_omnipayments_international_swift_bic_label)
                                                    "$label $bankBranchCode"
                                                }
                                                subtitleTextAppearance(R.style.PaymentReviewBody1MSecondary)
                                                hideBottomSeparator { true }
                                            }
                                            +TextView_().apply {
                                                id(81)
                                                margin(ViewMargin(spacerSmall,spacerXSmall,spacerSmall,0))
                                                textAppearance(R.style.PaymentReviewBody1MSecondary)
                                                textValue { name }
                                            }
                                            +SeparatorView_().apply {
                                                id(82)
                                                margin(ViewMargin(spacerSmall,spacerSmall,0,0))
                                            }
                                        }
                                        hasBankBranchCode && hasPostalAddress -> {
                                            +TransferTitleSubtitlePreviewView_().apply {
                                                id(9)
                                                margin(ViewMargin(spacer2XSmall,spacerSmall,0,0))
                                                title(DeferredText.Resource(R.string.business_omnipayments_international_intermediary_bank))
                                                subtitle {
                                                    val label =
                                                        context.getString(R.string.business_omnipayments_international_swift_bic_label)
                                                    "$label $bankBranchCode"
                                                }
                                                subtitleTextAppearance(R.style.PaymentReviewBody1MSecondary)
                                                hideBottomSeparator { true }
                                            }
                                            +TextView_().apply {
                                                id(91)
                                                margin(ViewMargin(spacerSmall,spacerXSmall,spacerSmall,0))
                                                textAppearance(R.style.PaymentReviewSubtitle2Secondary)
                                                textValue {
                                                    bankAddress.toAddressString()
                                                }
                                            }
                                            +SeparatorView_().apply {
                                                id(92)
                                                margin(ViewMargin(spacerSmall,spacerSmall,0,0))
                                            }
                                        }
                                        hasBankBranchCode -> {
                                            +TransferTitleSubtitlePreviewView_().apply {
                                                id(9)
                                                margin(ViewMargin(spacer2XSmall,spacerSmall,0,0))
                                                title(DeferredText.Resource(R.string.business_omnipayments_international_intermediary_bank))
                                                subtitle {
                                                    val label =
                                                        context.getString(R.string.business_omnipayments_international_swift_bic_label)
                                                    "$label $bankBranchCode"
                                                }
                                                subtitleTextAppearance(R.style.PaymentReviewBody1MSecondary)
                                                hideBottomSeparator { false }
                                            }
                                        }
                                    }
                                }

                                +TransferTitleSubtitlePreviewView_().apply {
                                    id(13)
                                    margin(ViewMargin(spacer2XSmall, spacerSmall, 0, 0))
                                    title(DeferredText.Resource(R.string.business_omnipayments_execution_date))
                                    subtitle {
                                        PaymentReviewScreenTextProvider.formatExecutionDate(
                                            context,
                                            omniPaymentModel
                                        )
                                    }
                                    subtitleTextAppearance(R.style.PaymentReviewBody1MSecondary)
                                    hideBottomSeparator { false }
                                }

                                +TransferTitleSubtitlePreviewView_().apply {
                                    id(14)
                                    title(DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_scheduler_frequency))
                                    margin(ViewMargin(spacer2XSmall, spacerSmall, 0, 0))
                                    subtitle {
                                        PaymentReviewScreenTextProvider.formatTransferFrequency(
                                            context,
                                            omniPaymentModel
                                        )
                                    }
                                    subtitleTextAppearance(R.style.PaymentReviewBody1MSecondary)
                                    hideBottomSeparator { false }
                                }

                                if (omniPaymentModel.description.isNotEmpty()) {
                                    +TransferTitleSubtitlePreviewView_().apply {
                                        id(15)
                                        margin(ViewMargin(spacer2XSmall, spacerSmall, 0, 0))
                                        title(DeferredText.Resource(R.string.business_omnipayments_transfer_desc))
                                        subtitle { omniPaymentModel.description }
                                        subtitleTextAppearance(R.style.PaymentReviewBody1MSecondary)
                                    }
                                }

                                omniPaymentModel.purposeOfPaymentOmniPaymentStructured?.let { purpose ->
                                    val text = if (purpose.code.isNotEmpty()) {
                                        "${purpose.code} - ${purpose.description}"
                                    } else {
                                        purpose.freeText
                                    }
                                    if (text.isNotEmpty()) {
                                        +TransferTitleSubtitlePreviewView_().apply {
                                            id(16)
                                            margin(ViewMargin(spacer2XSmall, spacerSmall, 0, 0,))
                                            title(DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_payment_purpose_title))
                                            subtitle { text }
                                            subtitleTextAppearance(R.style.PaymentReviewBody1MSecondary)
                                        }
                                    }
                                }


                                if (omniPaymentModel.messageToBank.isNotEmpty()) {
                                    +TransferTitleSubtitlePreviewView_().apply {
                                        id(16)
                                        margin(ViewMargin(spacer2XSmall, spacerSmall, 0, 0,))
                                        title(DeferredText.Resource(R.string.business_omnipayments_international_message_to_beneficiary))
                                        subtitle { omniPaymentModel.messageToBank }
                                        subtitleTextAppearance(R.style.PaymentReviewBody1MSecondary)
                                        hideBottomSeparator { true }
                                    }
                                }

                                +CenterTextView_().apply {
                                    id(5)
                                    margin(ViewMargin(0, spacerSmall, 0, 0,))
                                    textAppearance(R.style.PaymentReviewSubtitle2Secondary)
                                    textValue {
                                        context.getString(R.string.business_omnipayments_transfer_dates_timezone)
                                    }
                                }

                                stackState.viewMutator.setViews(list)
                            }
                        }
                    }
                    onComplete =
                        { _, navController, createPayment, omniPaymentModel, _ ->
                            val payload = createPayloadBuilder(omniPaymentModel).buildPaymentOrderPost()
                            createPayment(payload) {
                                navController.navigateSafe(R.id.action_review_to_result)
                            }
                        }
                }
                +Step {
                    id = R.id.paymentConfirmationPdfFragment
                    analyticsLabel = { PAYMENT_CONFIRMATION }
                    layoutBuilder = { context, fragmentManager, navController, omniPaymentModel ->
                        ProofOfPaymentLayout {

                        }
                    }
                }
            }
        }
    }

    private fun createPayloadBuilder(omniPayment: OmniPayment) =
        PayloadBuilder(omniPayment,
            paymentTypeCustom = PAYMENT_TYPE)
}