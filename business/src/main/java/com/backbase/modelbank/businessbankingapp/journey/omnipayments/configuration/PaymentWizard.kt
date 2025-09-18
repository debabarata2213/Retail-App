package com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration

import android.content.Context
import com.airbnb.epoxy.EpoxyModel
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.components.TransferDetailsReviewViewV2
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.components.TransferDetailsReviewViewV2_
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentReviewScreenTextProvider
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentReviewScreenTextProvider.toAddressString
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentTypesUtils
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentTypesUtils.formatAccountAmount
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentTypesUtils.getAvailableBalanceViewData
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentTypesUtils.getBookedBalanceViewData
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.ReviewWarningsBuilder.buildReviewWarnings
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.utils.CountryResolver.buildCountryImageResolver
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.utils.CountryResolver.buildCountryNameResolver
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.utils.buildValidationResult
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.utils.chargeBearerNotEmpty
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.utils.defaultBankCodeKeyLabel
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.utils.deliveryOptionsNotEmpty
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.utils.insufficientFunds
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.utils.isAmountRequired
import com.backbase.android.business.journey.common.extensions.getDimensionFromAttr
import com.backbase.android.business.journey.common.extensions.navigateSafe
import com.backbase.android.business.journey.omnipayments.configuration.*
import com.backbase.android.business.journey.omnipayments.configuration.AccountFetchParameters.BusinessFunction
import com.backbase.android.business.journey.omnipayments.configuration.international.BusinessCalendarConfiguration
import com.backbase.android.business.journey.omnipayments.configuration.international.PaymentChargeBearer
import com.backbase.android.business.journey.omnipayments.configuration.international.PaymentPriority
import com.backbase.android.business.journey.omnipayments.helper.StringHelper
import com.backbase.android.business.journey.omnipayments.model.*
import com.backbase.android.business.journey.omnipayments.model.TrackerScreenName.PaymentStep
import com.backbase.android.business.journey.omnipayments.model.TrackerScreenName.PaymentStep.CREATE_BENEFICIARY
import com.backbase.android.business.journey.omnipayments.model.TrackerScreenName.PaymentStep.EDIT_BENEFICIARY
import com.backbase.android.business.journey.omnipayments.model.TrackerScreenName.PaymentStep.INTERNATIONAL
import com.backbase.android.business.journey.omnipayments.model.TrackerScreenName.PaymentStep.SELECT_BENEFICIARY
import com.backbase.android.business.journey.omnipayments.model.TrackerScreenName.PaymentStep.SELECT_ORIGINATOR
import com.backbase.android.business.journey.omnipayments.model.paymentoption.Bank
import com.backbase.android.business.journey.omnipayments.model.paymentoption.CounterpartyIdentification
import com.backbase.android.business.journey.omnipayments.model.paymentoption.Currency
import com.backbase.android.business.journey.omnipayments.model.paymentoption.PaymentOption
import com.backbase.android.business.journey.omnipayments.model.paymentoption.PostPaymentOptionRequest
import com.backbase.android.business.journey.omnipayments.model.paymentoption.PostPaymentOptionResponse
import com.backbase.android.business.journey.omnipayments.model.paymentoption.PostalAddress
import com.backbase.android.business.journey.omnipayments.model.paymentoption.Schedule
import com.backbase.android.business.journey.omnipayments.model.paymentoption.TitleDescriptionModel
import com.backbase.android.business.journey.omnipayments.model.usecase.*
import com.backbase.android.business.journey.omnipayments.model.usecase.paymentorderoptions.SanctionedCountry
import com.backbase.android.business.journey.omnipayments.model.usecase.response.PostValidatePaymentOrdersResponse
import com.backbase.android.business.journey.omnipayments.state.CallState
import com.backbase.android.business.journey.omnipayments.util.BankCodeLabelUtil
import com.backbase.android.business.journey.omnipayments.util.FormatterUtil.getFormattedAccountNumber
import com.backbase.android.business.journey.omnipayments.validation.ValidationResult
import com.backbase.android.business.journey.omnipayments.view.epoxy.model.*
import com.backbase.android.business.journey.omnipayments.view.epoxy.viewdata.AccountImage
import com.backbase.android.business.journey.omnipayments.view.epoxy.viewdata.FromAccountViewData
import com.backbase.android.business.journey.omnipayments.view.epoxy.viewdata.ToAccountViewData
import com.backbase.android.business.journey.omnipayments.view.util.DateFormatter
import com.backbase.android.common.utils.formatter.SepaFormatter
import com.backbase.android.core.errorhandling.ErrorCodes
import com.backbase.android.design.state.template.LoadingFailed
import com.backbase.android.design.state.template.NoInternetConnection
import com.backbase.android.retail.feature_filter.entitlements.UserEntitlement
import com.backbase.android.utils.net.response.Response
import com.backbase.deferredresources.DeferredColor
import com.backbase.deferredresources.DeferredDrawable
import com.backbase.deferredresources.DeferredText
import com.backbase.deferredresources.text.resolveToString
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PayloadBuilder
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentTypesUtils.clearPaymentDetailsData
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentTypesUtils.clearPaymentRoutingData
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentTypesUtils.clearPaymentTypeData
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentTypesUtils.getInitials
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentTypesUtils.isOwnAccount
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentTypesUtils.saveTransferToAccountInitialCurrency
import com.mynameismidori.currencypicker.ExtendedCurrency
import java.math.BigDecimal
import java.util.*
import com.backbase.android.business.journey.omnipayments.R as OmniPaymentsR

/**
 * Created by Backbase R&D B.V on 19/05/2021
 * Payment wizard configurations
 */
object PaymentWizard {

    private const val AVATAR_ADDITION_KEY = "avatar"
    private const val ACCOUNT_NUMBER_ADDITION_KEY = "account-number"
    private const val ACCOUNT_BANK_CODE_KEY = "bank-code"
    private const val IBAN = "IBAN"
    private const val BBAN = "BBAN"

    private val businessFunctions = listOf(
        BusinessFunction.PRODUCT_SUMMARY,
        BusinessFunction.SEPA_CT,
        BusinessFunction.US_DOMESTIC_WIRE,
        BusinessFunction.US_FOREIGN_WIRE,
    ).joinToString(separator = ",")

    private var selectedPaymentType: String = ""
    private var selectedTransferFee: Currency? = null
    private val businessCalendar = BusinessCalendarConfiguration {
        executionStrategy = BusinessCalendarConfiguration.ExecutionStrategy.BLOCKING
    }

    /** Balance configuration start **/

    private val accountToBalanceViewDataMapping = { context : Context, productSummary : ProductSummary ->
        val balances: ArrayList<AccountListUiDataMapper.BalanceViewData> = ArrayList()
        getAvailableBalanceViewData(context, productSummary)?.let { balances.add(it) }
        getBookedBalanceViewData(context, productSummary)?.let { balances.add(it) }
        balances
    }

    private val accountToBalanceMapping = { productSummary : ProductSummary ->
        PaymentTypesUtils.getBothBalances(productSummary)
    }

    private val availableFundsLabel = { context : Context, paymentAccount : PaymentAccount ->
        val accountOrigin = paymentAccount.originObject

        if(accountOrigin != null && accountOrigin is ProductSummary) {
            val balanceViewData = accountToBalanceViewDataMapping(
                context,
                accountOrigin
            ).firstOrNull()
            balanceViewData?.balanceValue ?: ""
        } else ""
    }

    /** Balance configuration end **/

    val payment = Payment {
        icon = DeferredDrawable.Resource(OmniPaymentsR.drawable.ic_baseline_add_payment)
        title = DeferredText.Resource(R.string.business_omnipayments_payment_menu_payment_wizard)
        subtitle = DeferredText.Resource(R.string.business_omnipayments_payment_menu_payment_wizard_desc)
        routerName = "payment_wizard"
        configuration = OmniPaymentsConfiguration {
            navigationGraph = R.navigation.navigation_payment_wizard
            shouldPreloadSanctionedCountries = true
            relatedEntitlements = listOf(
                UserEntitlement("Payments", "SEPA CT", "create"),
                UserEntitlement("Payments", "SEPA CT - closed", "create"),
                UserEntitlement("Payments", "SEPA CT - Intracompany", "create"),
                UserEntitlement("Payments", "US Foreign Wire", "create")
            )
            steps = Steps {
                +Step {
                    id = R.id.fromAccount
                    analyticsLabel = { SELECT_ORIGINATOR }
                    subTitle = DeferredText.Resource(R.string.business_omnipayments_from_account_screen_title)
                    layoutBuilder = { context, fragmentManager, navController, omniPayment ->
                        AccountsListLayout {
                            enableSearch = true
                            accountFetchParameters = AccountFetchParameters {
                                businessFunction = businessFunctions
                                resourceName = AccountFetchParameters.ResourceName.PAYMENTS
                                accountType = AccountFetchParameters.AccountType.UNSPECIFIED
                                privilege = AccountFetchParameters.Privilege.CREATE
                                accountType = AccountFetchParameters.AccountType.DEBIT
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
                    layoutBuilder = { _, _, navController, omniPaymentModel ->
                        BeneficiarySelectionLayout {
                            accountsStepLayout = TabbedAccountsListLayout {
                                accountFetchParameters = AccountFetchParameters {
                                    businessFunction = businessFunctions
                                    resourceName = AccountFetchParameters.ResourceName.PAYMENTS
                                    accountType = AccountFetchParameters.AccountType.CREDIT
                                    privilege = AccountFetchParameters.Privilege.CREATE
                                }
                                shouldLoadSanctionedCountries = true
                                analyticsLabel = "select_beneficiary_own_accounts"
                                filter = { productSummary ->
                                    productSummary.id != omniPaymentModel.fromAccount.accountId
                                }
                                uiMapper = AccountListUiDataMapper {
                                    balances = accountToBalanceViewDataMapping
                                }
                                accountMapper = AccountMapper {
                                    balances = accountToBalanceMapping
                                }
                            }
                            contactsStepLayout = TabbedContactsListLayout {
                                text = ContactsListTextConfiguration {
                                    listButtonText = DeferredText.Resource(R.string.business_omnipayments_add_beneficiary_button)
                                }
                                image = ContactsListImageConfiguration {
                                    listButtonImage =
                                        DeferredDrawable.Resource(R.drawable.ic_outline_person_add_24)
                                }
                                listButton = { isVisible, onClick ->
                                    isVisible(true)
                                    onClick {
                                        omniPaymentModel.toAccount = PaymentAccount()
                                        omniPaymentModel.isOwnAccount = false
                                        navController.navigateSafe(R.id.action_transferTo_to_editBeneficiary)
                                    }
                                }
                                analyticsLabel = "select_beneficiary_contacts"
                            }
                        }
                    }
                    onComplete =
                        { _, navController, _, omniPaymentModel, _ ->
                            handleBankBranchCode(omniPaymentModel)
                            saveTransferToAccountInitialCurrency(omniPaymentModel)
                            clearPaymentDetailsData(omniPaymentModel)
                            if (omniPaymentModel.toAccount.isOwnAccount || shouldSkipBeneficiaryDetailsStep(
                                    omniPaymentModel,
                                    MandatoryBeneficiaryExtraFields()
                                )
                            ) {
                                omniPaymentModel.isOwnAccount = true
                                navController.navigateSafe(R.id.action_transferTo_to_paymentDetails)
                            } else {
                                omniPaymentModel.isOwnAccount = false
                                navController.navigateSafe(R.id.action_transferTo_to_editBeneficiary)
                            }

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
                        StackLayout {
                            text = StackLayoutTextConfiguration {
                                continueButton =
                                    DeferredText.Resource(R.string.business_omnipayments_continue_label)
                            }

                            stackDynamic = { stackState ->

                                fun changeViewVisibility(
                                    view : EpoxyModel<*>,
                                    addAfterId : Long,
                                    currentVisible : Boolean, newVisible : Boolean) {
                                    if(currentVisible == newVisible) {
                                        return
                                    }

                                    if(currentVisible) {
                                        stackState.viewMutator.removeView(view.id())
                                    } else {
                                        stackState.viewMutator.addViewAfter(view, addAfterId)
                                    }
                                }

                                /** Dimensions **/
                                val spacerSmall = context.getDimensionFromAttr(OmniPaymentsR.attr.spacerSmall)
                                val spacerXSmall = context.getDimensionFromAttr(OmniPaymentsR.attr.spacerXSmall)
                                val spacerLarge = context.getDimensionFromAttr(OmniPaymentsR.attr.spacerLarge)
                                val defaultMarginDp = ViewMargin(spacerSmall, 0, spacerSmall, 0)

                                /** State variables **/
                                var selectedCountryIso : String? = omniPaymentModel.toAccount.bankCountryIsoCode
                                var isBankCodeInputVisible = isBankCodeInputVisible(omniPaymentModel, selectedCountryIso)
                                var isSwiftInputVisible = shouldDisplayExtraBeneficiaryDetails(
                                    omniPaymentModel, selectedCountryIso)

                                val initials = getInitials(omniPaymentModel.toAccount.contactName)

                                val avatarView = asAdditionV2(
                                    omniPaymentModel,
                                    AVATAR_ADDITION_KEY,
                                    AvatarView_().apply {
                                        id(1L)
                                        margin = ViewMargin(0, spacerLarge, 0, spacerLarge)
                                        initials(initials)
                                    })

                                val accountNameInputView = InlineTextInputV2_().apply {
                                    val primaryLabelValue = DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_beneficiary_account_name)

                                    id(3L)
                                    state = State {
                                        margin = { defaultMarginDp }
                                        initialInput = { omniPaymentModel.toAccount.contactName }
                                        primaryLabel = { primaryLabelValue }
                                        submitValidators = {
                                            getBeneficiaryInputValidators(
                                                context = context,
                                                primaryLabel = primaryLabelValue,
                                                inputRequiredErrorMessage = DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_beneficiary_name_requirement_error),
                                                isMandatory = true
                                            )
                                        }
                                    }
                                    listeners = Listeners {
                                        onInputChange = { name ->
                                            beneficiaryNameChanged(name, omniPaymentModel)
                                        }
                                    }
                                }

                                val accountInfoTitleView = TextView_().apply {
                                    id(4L)
                                    margin(ViewMargin(spacerSmall, spacerXSmall, spacerSmall, spacerSmall))
                                    textValue {
                                        DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_beneficiary_account_info)
                                            .resolveToString(context)
                                    }
                                    textAppearance(OmniPaymentsR.attr.textAppearanceHeadline6)
                                }

                                val accountNumberInputView = InlineTextInputV2_().apply {
                                    val primaryLabelValue = DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_beneficiary_account_number_BBAN)

                                    id(5L)
                                    state = State {
                                        margin = { defaultMarginDp }
                                        initialInput = { getAccountNumber(omniPaymentModel.toAccount) }
                                        primaryLabel = { primaryLabelValue }
                                        submitValidators = {
                                            val inputFieldData = omniPaymentModel.sanctionedCountries.getInputDataByCountry(
                                                selectedCountryIso, ACCOUNT_NUMBER_ADDITION_KEY)

                                            getBeneficiaryInputValidators(
                                                context = context,
                                                primaryLabel = primaryLabelValue,
                                                inputRequiredErrorMessage = DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_beneficiary_account_number_BBAN_requirement_error),
                                                regexPattern = inputFieldData?.regex,
                                                isMandatory = true
                                            )
                                        }
                                    }
                                    listeners = Listeners {
                                        onInputChange = { accountNumber ->
                                            val accountFormat =
                                                omniPaymentModel.sanctionedCountries.getInputDataByCountry(
                                                    omniPaymentModel.toAccount.bankCountryIsoCode,
                                                    ACCOUNT_NUMBER_ADDITION_KEY
                                                )?.format ?: BBAN

                                            if (accountFormat == BBAN) {
                                                omniPaymentModel.toAccount.bban =
                                                    accountNumber.toString()
                                                omniPaymentModel.toAccount.iban = ""
                                            } else {
                                                omniPaymentModel.toAccount.iban =
                                                    accountNumber.toString()

                                                omniPaymentModel.toAccount.bban = ""
                                            }
                                        }
                                    }
                                }

                                val bankCodeInputView = InlineTextInputV2_().apply {
                                    id(6L)
                                    state = State {
                                        margin = { defaultMarginDp }
                                        initialInput = { omniPaymentModel.toAccount.bankCode }
                                        primaryLabel = {
                                            getBankCodeInputLabel(
                                                omniPaymentModel,
                                                selectedCountryIso)
                                        }
                                        submitValidators = {
                                            getBankCodeInputValidators(
                                                context,
                                                omniPaymentModel,
                                                selectedCountryIso
                                            )
                                        }
                                    }
                                    listeners = Listeners {
                                        onInputChange = { bankCode ->
                                            omniPaymentModel.toAccount.bankCode = bankCode.toString()
                                        }
                                    }
                                }

                                val swiftInputView = InlineTextInputV2_().apply {
                                    // Swift/BIC code field
                                    val primaryLabelValue =
                                        DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_beneficiary_bank_code_swiftBicCode)

                                    val BANK_SWIFT_CODE_REGEX = "^[A-Z]{6}[A-Z0-9]{2}([A-Z0-9]{3})?\$"

                                    id(7L)
                                    state = State {
                                        margin = { defaultMarginDp }
                                        initialInput = { omniPaymentModel.toAccount.bankSwift }
                                        primaryLabel = { primaryLabelValue }
                                        submitValidators = {
                                            getBeneficiaryInputValidators(
                                                context,
                                                primaryLabel = primaryLabelValue,
                                                inputRequiredErrorMessage = DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_beneficiary_bank_code_swiftBicCode_requirement_error),
                                                regexPattern = BANK_SWIFT_CODE_REGEX,
                                                isMandatory = MandatoryBeneficiaryExtraFields().isSwiftMandatory
                                            )
                                        }
                                    }
                                    listeners = Listeners {
                                        onInputChange = { swiftBIC ->
                                            omniPaymentModel.toAccount.bankSwift = swiftBIC.toString()
                                        }
                                    }
                                }

                                // Bank name field
                                val bankNameInputView = InlineTextInputV2_().apply {
                                    val bankNameLabel =
                                        DeferredText.Resource(R.string.business_omnipayments_international_bank_name)
                                    val bankNameSecondaryLabel =
                                        DeferredText.Resource(R.string.business_omnipayments_payment_wizard_beneficiary_bankNameSecondaryTitle)

                                    val isBankNameOptional =
                                        !MandatoryBeneficiaryExtraFields().isNameMandatory

                                    id(8L)
                                    state = State {
                                        margin = { defaultMarginDp }
                                        initialInput = { omniPaymentModel.toAccount.bankName }
                                        primaryLabel = { bankNameLabel }
                                        secondaryLabel = {
                                            if(isBankNameOptional) bankNameSecondaryLabel else null }
                                        submitValidators = {
                                            getBeneficiaryInputValidators(
                                                context = context,
                                                primaryLabel = bankNameLabel,
                                                inputRequiredErrorMessage = DeferredText.Resource(R.string.business_omnipayments_international_bank_name_required_error),
                                                isMandatory = !isBankNameOptional
                                            )
                                        }
                                    }
                                    listeners = Listeners {
                                        onInputChange = { name ->
                                            omniPaymentModel.toAccount.bankName = name.toString()
                                        }
                                    }
                                }

                                val countryPickerView = SanctionedCountriesPicker_().apply {
                                    val countryPickerConfiguration = SanctionedEntryPickerConfiguration {
                                        text = SanctionedEntriesPickerTextConfiguration {
                                            inputLabel = DeferredText.Resource(R.string.business_omnipayments_country_label)
                                        }
                                        isSearchEnabled = { true }
                                        countryNameResolver = buildCountryNameResolver()
                                        countryImageResolver = buildCountryImageResolver(context)
                                        analyticsLabel = "country_picker"
                                    }

                                    id(2L)
                                    val textConfig = countryPickerConfiguration.text
                                    text(textConfig)
                                    margin(defaultMarginDp)
                                    submitValidators(listOf { value ->
                                        val label = textConfig.inputLabel?.resolve(context)
                                        val errorFormat =
                                            DeferredText.Resource(R.string.business_omnipayments_country_empty_validation_error)
                                                .resolveToString(context)

                                        val isCountrySupportedBool =
                                            isCountrySupported(omniPaymentModel)

                                        buildValidationResult(
                                            validationResult = value.isNotBlank() && isCountrySupportedBool,
                                            errorMessage = when {
                                                value.isNullOrEmpty() -> DeferredText.Constant(
                                                    String.format(
                                                        errorFormat,
                                                        label
                                                    )
                                                )
                                                !isCountrySupportedBool ->
                                                    DeferredText.Constant(
                                                        String.format(
                                                            DeferredText.Resource(R.string.business_omnipayments_payment_wizard_beneficiary_unsupportedCountryErrorLabel)
                                                                .resolveToString(context),
                                                            value
                                                        )
                                                    )
                                                else -> {
                                                    DeferredText.Constant(
                                                        String.format(
                                                            errorFormat,
                                                            label
                                                        )
                                                    )
                                                }
                                            }
                                        )
                                    })

                                    analyticsLabel("country_picker")
                                    countryNameResolver(countryPickerConfiguration.countryNameResolver)
                                    countryImageResolver(countryPickerConfiguration.countryImageResolver)
                                    errorUiDataMapper(countryPickerConfiguration.errorUiDataMapper)
                                    omniPaymentModel.toAccount.bankCountryIsoCode?.let { iso ->
                                        initialValue {
                                            SanctionedEntry {
                                                isoCode = iso
                                                name =
                                                    countryPickerConfiguration.countryNameResolver(iso)
                                                image =
                                                    countryPickerConfiguration.countryImageResolver(iso)
                                            }
                                        }
                                    }
                                    onCountrySelected { entry ->
                                        selectedCountryIso = entry.isoCode

                                        val oldAddress = omniPaymentModel.toAccount.bankPostalAddress
                                        omniPaymentModel.toAccount.bankPostalAddress = PostalAddress {
                                            addressLine1 = oldAddress?.addressLine1
                                            addressLine2 = oldAddress?.addressLine2
                                            streetName = oldAddress?.streetName
                                            postCode = oldAddress?.postCode
                                            town = oldAddress?.town
                                            countrySubDivision = oldAddress?.countrySubDivision
                                            country = selectedCountryIso
                                            additions = oldAddress?.additions
                                        }

                                        accountNumberInputView.resetFromState()
                                        bankCodeInputView.resetFromState()

                                        val newIsSwiftInputVisible = shouldDisplayExtraBeneficiaryDetails(
                                            omniPaymentModel, selectedCountryIso)
                                        changeViewVisibility(
                                            swiftInputView, accountNumberInputView.id(),
                                            isSwiftInputVisible, newIsSwiftInputVisible)
                                        isSwiftInputVisible = newIsSwiftInputVisible

                                        val newIsBankCodeInputVisible = isBankCodeInputVisible(
                                            omniPaymentModel, selectedCountryIso)
                                        changeViewVisibility(
                                            bankCodeInputView, accountNumberInputView.id(),
                                            isBankCodeInputVisible, newIsBankCodeInputVisible)
                                        isBankCodeInputVisible = newIsBankCodeInputVisible
                                    }
                                }

                                val initialViews = mutableListOf(
                                    avatarView,
                                    countryPickerView,
                                    accountNameInputView,
                                    accountInfoTitleView,
                                    accountNumberInputView
                                )
                                if(isBankCodeInputVisible) {
                                    initialViews.add(bankCodeInputView)
                                }
                                if(isSwiftInputVisible) {
                                    initialViews.add(swiftInputView)
                                }
                                initialViews.add(bankNameInputView)

                                stackState.viewMutator.setViews(initialViews)
                            }
                        }
                    }
                    onComplete =
                        { _, navController, _, omniPaymentModel, _ ->
                            handleBankBranchCode(omniPaymentModel)
                            clearPaymentDetailsData(omniPaymentModel)
                            navController.navigateSafe(R.id.action_newBeneficiary_to_paymentDetails)
                        }
                }

                +Step {
                    id = R.id.paymentDetails
                    analyticsLabel = { PaymentStep.TRANSFER_DETAILS }
                    subTitle = DeferredText.Resource(R.string.business_omnipayments_transfer_details_screen_title)
                    shouldSubTitleBeExpandable = false
                    layoutBuilder = { context, fragmentManager, navController, omniPaymentModel ->
                        val spacerSmall = context.getDimensionFromAttr(OmniPaymentsR.attr.spacerSmall)
                        val spacerXSmall = context.getDimensionFromAttr(OmniPaymentsR.attr.spacerXSmall)

                        StackLayout {
                            text = StackLayoutTextConfiguration {
                                continueButton =
                                    DeferredText.Resource(R.string.business_omnipayments_continue_label)
                            }
                            backgroundColor =
                                DeferredColor.Attribute(R.attr.colorBackgroundPage)
                            stackDynamic = { stackState ->
                                val fromAccount = FromAccountViewData {
                                    name = omniPaymentModel.fromAccount.displayName
                                    accountNumber =
                                        getDisplayAccountNumber(omniPaymentModel.fromAccount)
                                    this.balances = listOf(
                                        availableFundsLabel(context, omniPaymentModel.fromAccount).let {
                                            FromAccountViewData.BalanceViewData(
                                                balanceValue = it
                                            )
                                        })
                                    avatar = AccountImage.Icon(
                                        DeferredDrawable.Resource(omniPaymentModel.fromAccount.accountImage)
                                    ).takeIf { omniPaymentModel.fromAccount.accountImage != 0 }
                                }

                                val accountDetailsView = AccountDetailsView_()
                                    .apply {
                                        id(1L)
                                        state = State {
                                            this.fromAccount = { fromAccount }
                                            toAccount = {
                                                getToAccountViewData(
                                                    omniPaymentModel,
                                                    toAccountAmount = null)
                                            }
                                            configuration = {
                                                DetailedTransferAccountReviewViewConfiguration {
                                                    countryNameResolver = buildCountryNameResolver()
                                                    countryImageResolver = buildCountryImageResolver(context)
                                                }
                                            }
                                            margin = {
                                                ViewMargin(
                                                    spacerSmall,
                                                    spacerXSmall,
                                                    spacerSmall,
                                                    spacerSmall
                                                )
                                            }
                                        }
                                    }

                                val amountView = AdaptiveAmountView_().apply {
                                    id(2)
                                    margin(ViewMargin(spacerSmall, 0, spacerSmall, spacerSmall))
                                    text = AdaptiveAmountViewTextConfiguration {
                                        currencyPicker = SanctionedEntriesPickerTextConfiguration {
                                            title =
                                                DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_currency_list_title)
                                        }
                                        youPayValue = {
                                            if (omniPaymentModel.amount == BigDecimal.ZERO ||
                                                omniPaymentModel.exchangeRate == BigDecimal.ZERO ||
                                                omniPaymentModel.exchangeRate == BigDecimal.ONE
                                            ) {
                                                ""
                                            } else {
                                                val totalAmount =
                                                    PaymentTypesUtils.getAmountInOwnCurrency(
                                                        omniPaymentModel.amount,
                                                        omniPaymentModel.exchangeRate,
                                                        false
                                                    )

                                                "≈ ${formatAccountAmount(context, totalAmount,
                                                    omniPaymentModel.fromAccount.currencyCode)}"
                                            }
                                        }
                                    }
                                    initialAmountValue(omniPaymentModel.amount)
                                    shouldSelectorDisplayCurrencySymbol = { PaymentTypesUtils.enableIsoFormat.not() }
                                    enableIsoFormat = { PaymentTypesUtils.enableIsoFormat }
                                    baseCurrencyIso { omniPaymentModel.fromAccount.currencyCode }
                                    initialCurrencyIso {
                                        if(omniPaymentModel.toAccount.currencyCode.isNullOrEmpty()) {
                                            omniPaymentModel.fromAccount.currencyCode
                                        } else {
                                            omniPaymentModel.toAccount.currencyCode
                                        }
                                    }
                                    initialConversionRate { omniPaymentModel.exchangeRate }
                                    currencyPickerEnabled { true }
                                    submitValidators(listOf({ value ->
                                        insufficientFunds(value, omniPaymentModel)
                                    }, ::isAmountRequired))
                                    onValidatedAmount { value ->
                                        omniPaymentModel.amount = value
                                    }
                                    amountViewListener { iso, amount, rate ->
                                        omniPaymentModel.exchangeRate = rate
                                        omniPaymentModel.amount = amount
                                        omniPaymentModel.toAccount.currencyCode = iso
                                        setYouPayValue()
                                        validateInRealtime(listOf { value ->
                                            insufficientFunds(value, omniPaymentModel)
                                        })
                                    }
                                    currencyPickerAnalyticsLabel("currency_picker")
                                    currencySearchEnabled { true }
                                    currencyNameResolver {
                                        DeferredText.Constant(java.util.Currency.getInstance(it).displayName)
                                    }
                                    currencyImageResolver { iso ->
                                        val currencyByIso =
                                            ExtendedCurrency.getCurrencyByISO(iso) ?: null
                                        currencyByIso?.let { DeferredDrawable.Resource(it.flag) }
                                            ?: DeferredDrawable.Constant(null)
                                    }
                                    youPayLabelAppearance(OmniPaymentsR.attr.textAppearanceSubtitle1Medium)
                                    youPayMargin(ViewMargin(spacerXSmall, spacerXSmall, 0, 0))
                                    youPayValueAppearance(OmniPaymentsR.attr.textAppearanceSubtitle1Medium)
                                }

                                val transferSchedulerView = PaymentScheduler_().apply {
                                    id(3)
                                    schedule {
                                        omniPaymentModel.schedule
                                    }
                                    onScheduleInput = { schedule ->
                                        omniPaymentModel.schedule = schedule
                                        amountView.validateInRealtime(listOf { value ->
                                            insufficientFunds(
                                                value,
                                                omniPaymentModel
                                            )
                                        })
                                    }
                                    scheduleSections = setOf(
                                        Schedule.ScheduleSection.TODAY,
                                        Schedule.ScheduleSection.SCHEDULE,
                                        Schedule.ScheduleSection.REPEAT,
                                    )
                                    margin(
                                        ViewMargin(
                                            spacerSmall,
                                            spacerSmall,
                                            spacerSmall,
                                            spacerSmall
                                        )
                                    )
                                }

                                val transferDescriptionInputView = TextInputCardView_().apply {
                                    id(4)
                                    margin = ViewMargin(spacerSmall, 0, spacerSmall, spacerSmall)
                                    primaryLabel =
                                        DeferredText.Resource(R.string.business_omnipayments_payment_wizard_payment_description_header)
                                    maxInputLength = 140
                                    requiredValue = false
                                    isClearTextEndIconVisible = false
                                    shouldValidateOnInput = true
                                    allowedCharacters = "[a-zA-Z0-9=:;().&@,\\-*#'?\\/ ]+"
                                    initialText = omniPaymentModel.description
                                    hintOnInputField(DeferredText.Resource(R.string.business_omnipayments_payment_wizard_payment_description_enter))
                                    submitValidators(listOf { value ->
                                        val label = primaryLabel?.resolve(context)
                                        val regex = allowedCharacters
                                        val errorFormat =
                                            DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_general_requirement_error_label)
                                                .resolveToString(context)
                                        val regexErrorFormat =
                                            DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_general_regex_error_label)
                                                .resolveToString(context)
                                        val errorLimitMessage =
                                            DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_general_description_field_limit_message)
                                                .resolveToString(context)
                                        val isValueValid =
                                            (regex.let {
                                                Regex(
                                                    it.replace(
                                                        "/",
                                                        ""
                                                    )
                                                ).matches(value)
                                            })
                                        val isValueBiggerThenLimit = value.length > maxInputLength
                                        val validateEmptyFieldIfValueRequired = if (requiredValue) {
                                            value.isNotEmpty() && !isValueBiggerThenLimit
                                        } else {
                                            value.isEmpty()
                                        }

                                        buildValidationResult(
                                            validationResult = validateEmptyFieldIfValueRequired || isValueValid && !isValueBiggerThenLimit,
                                            errorMessage = when {
                                                value.isBlank() -> DeferredText.Constant(
                                                    String.format(errorFormat, label)
                                                )

                                                (value.length > maxInputLength) -> DeferredText.Constant(
                                                    String.format(errorLimitMessage, label)
                                                )

                                                else -> DeferredText.Constant(
                                                    String.format(regexErrorFormat, label)
                                                )
                                            }
                                        )
                                    })
                                    onValidatedInput { input ->
                                        omniPaymentModel.description = input
                                    }
                                }

                                stackState.viewMutator.setViews(listOf(
                                    accountDetailsView,
                                    amountView,
                                    transferSchedulerView,
                                    transferDescriptionInputView
                                ))
                            }
                        }
                    }
                    onComplete =
                        { _, navController, _, omniPaymentModel, _ ->
                            clearPaymentTypeData(omniPaymentModel)

                            val identification = Identification {
                                identification = omniPaymentModel.fromAccount.accountId
                                schemeName = SchemeNames.ID
                                additions = omniPaymentModel.fromAccount.additions
                            }

                            val amountInstructed = Currency {
                                amount = omniPaymentModel.amount.toString()
                                currencyCode = omniPaymentModel.toAccount.currencyCode
                            }

                            val scheme: SchemeNames
                            val toAccount: String

                            if (omniPaymentModel.toAccount.isOwnAccount) {
                                scheme = SchemeNames.ID
                                toAccount = omniPaymentModel.toAccount.accountId
                            } else if (omniPaymentModel.toAccount.iban.isBlank()) {
                                scheme = SchemeNames.BBAN
                                toAccount = omniPaymentModel.toAccount.bban
                            } else {
                                scheme = SchemeNames.IBAN
                                toAccount = omniPaymentModel.toAccount.iban
                            }

                            val counterpartyBank = when {
                                omniPaymentModel.toAccount.bankSwift.isEmpty() -> Bank {
                                    bankBranchCode =
                                        omniPaymentModel.toAccount.bankCode.takeUnless { it.isBlank() }
                                    name =
                                        omniPaymentModel.toAccount.bankName.takeUnless { it.isBlank() }
                                    bankAddress = omniPaymentModel.toAccount.bankPostalAddress
                                }
                                else -> Bank {
                                    bic = omniPaymentModel.toAccount.bankSwift
                                    name =
                                        omniPaymentModel.toAccount.bankName.takeUnless { it.isBlank() }
                                    bankBranchCode =
                                        omniPaymentModel.toAccount.bankCode.takeUnless { it.isBlank() }
                                    bankAddress = omniPaymentModel.toAccount.bankPostalAddress
                                }
                            }

                            val payload = PostPaymentOptionRequest {
                                originatorAccount = identification
                                counterpartyAccount = CounterpartyIdentification {
                                    this.identification = toAccount
                                    this.schemeName = scheme
                                    this.bankBranchCode = counterpartyBank.bankBranchCode
                                }
                                instructedAmount = amountInstructed
                                counterpartyCountry = getToCountryISOCode(omniPaymentModel)
                                requestedExecutionDate = omniPaymentModel.schedule.startDate
                            }

                            @kotlin.Suppress("UNCHECKED_CAST")
                            val postPaymentOptions =
                                omniPaymentModel.anyAdditions["postPaymentOrder"]
                                        as (PostPaymentOptionRequest, onResult: (CallState<out PostPaymentOptionResponse>) -> Unit) -> Unit

                            postPaymentOptions(payload) { result ->
                                when (result) {
                                    is CallState.Error -> {
                                        omniPaymentModel.paymentOption = PaymentOption {
                                            request = payload
                                            error = result.errorResponse
                                        }
                                        navController.navigateSafe(R.id.action_paymentDetails_to_paymentOption)
                                    }
                                    is CallState.Success -> {
                                        val paymentOption = PaymentOption {
                                            request = payload
                                            response = result.data
                                        }

                                        omniPaymentModel.paymentOption = paymentOption

                                        // Logic to show/hide the payment options step
                                        val isBusinessCalendarEnabled = businessCalendar.executionStrategy != null
                                        if (shouldShowPaymentOptions(omniPaymentModel.paymentOption?.response, isBusinessCalendarEnabled)) {
                                            navController.navigateSafe(R.id.action_paymentDetails_to_paymentOption)
                                        } else {
                                            val deliveryOption =
                                                saveDeliveryOptions(omniPaymentModel, result.data)
                                            deliveryOption?.let {
                                                selectedPaymentType = it.paymentType
                                                selectedTransferFee = it.priorityOption.transferFee
                                            }
                                            omniPaymentModel.paymentType = deliveryOption?.paymentType
                                            omniPaymentModel.instructionPriority = deliveryOption?.priorityOption?.instructionPriority

                                            clearPaymentRoutingData(omniPaymentModel)
                                            if (shouldShowInternationalScreen()) {
                                                navController.navigateSafe(R.id.action_paymentDetails_to_paymentInternationalDetails)
                                            } else {
                                                createPayloadBuilder(omniPaymentModel).validatePayment { omniPaymentResult ->
                                                    navController.navigateSafe(R.id.action_paymentDetails_to_review)
                                                }
                                            }
                                        }
                                    }
                                    else -> Unit
                                }
                            }
                        }
                }
                +Step {
                    id = R.id.paymentOption
                    analyticsLabel = { PaymentStep.PAYMENT_OPTIONS }
                    subTitle = DeferredText.Resource(R.string.business_omnipayments_transfer_options_screen_title)
                    shouldSubTitleBeExpandable = false
                    layoutBuilder = { context, fragmentManager, navController, omniPaymentModel ->
                        PaymentOptionLayout {
                            errorState = { error ->
                                //Check for error code and provide your custom messages
                                generateErrorViewStateConfiguration(error)
                            }

                            paymentPriority = PaymentPriority {
                                submitValidators = listOf(::deliveryOptionsNotEmpty)
                                enableIsoFormat = PaymentTypesUtils.enableIsoFormat
                                shouldAbbreviate = PaymentTypesUtils.shouldAbbreviate
                            }

                            businessCalendarConfiguration = businessCalendar
                            onPaymentOptionsDataSelected = { paymentOptionData ->
                                selectedPaymentType = paymentOptionData.paymentType
                                selectedTransferFee = paymentOptionData.priorityOption.transferFee
                                omniPaymentModel.paymentType = paymentOptionData.paymentType
                                omniPaymentModel.instructionPriority = paymentOptionData.priorityOption.instructionPriority
                            }

                            paymentChargeBearer = PaymentChargeBearer {
                                label =
                                    DeferredText.Resource(R.string.business_omnipayments_international_how_fees_are_paid)
                                hint =
                                    DeferredText.Resource(R.string.business_omnipayments_payment_wizard_charge_bearer_hint)
                                title =
                                    DeferredText.Resource(R.string.business_omnipayments_international_how_fees_are_paid)
                                submitValidators = listOf { value: String ->
                                    chargeBearerNotEmpty(
                                        value = value
                                    )
                                }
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
                        }
                    }
                    onComplete =
                        { _, navController, _, omniPaymentModel, _ ->
                            clearPaymentRoutingData(omniPaymentModel)
                            if (shouldShowInternationalScreen()) {
                                navController.navigateSafe(R.id.action_paymentOption_to_paymentInternationalDetails)
                            } else {
                                createPayloadBuilder(omniPaymentModel).validatePayment { omniPaymentResult ->
                                    navController.navigateSafe(R.id.action_paymentOption_to_review)
                                }
                            }
                        }

                }
                +Step {
                    id = R.id.paymentInternationalDetails
                    analyticsLabel = { INTERNATIONAL }
                    subTitle = DeferredText.Resource(R.string.business_omnipayments_transfer_details_screen_title)
                    shouldSubTitleBeExpandable = false
                    layoutBuilder = { context, fragmentManager, navController, omniPaymentModel ->
                        val spacerSmall = context.getDimensionFromAttr(OmniPaymentsR.attr.spacerSmall)
                        val spacerXSmall = context.getDimensionFromAttr(OmniPaymentsR.attr.spacerXSmall)

                        StackLayout {
                            stackDynamic = { stackState ->

                                val paymentPurposeView = PaymentPurpose_().apply {
                                    id(0)
                                    margin(
                                        ViewMargin(
                                            spacerSmall,
                                            spacerXSmall,
                                            spacerSmall,
                                            spacerSmall
                                        )
                                    )
                                    sanctionedCountry =
                                        omniPaymentModel.sanctionedCountries.firstOrNull { sanctionedCountry ->
                                            sanctionedCountry.country == omniPaymentModel.toAccount.bankCountryIsoCode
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

                                val paymentRoutingView = PaymentRoutingProvider_().apply {
                                    id(1)
                                    margin(ViewMargin(spacerSmall, 0, spacerSmall, spacerSmall))
                                    val titleConfig = InlineTextInputConfiguration {
                                        primaryLabel =
                                            DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_payment_routing_title)
                                        secondaryLabel =
                                            DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_payment_routing_optional)
                                    }
                                    val subtitleConfig = InlineTextInputConfiguration {
                                        primaryLabel =
                                            DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_payment_routing_subtitle)
                                    }

                                    val correspondentSwitchConfig = InlineTextInputConfiguration {
                                        primaryLabel =
                                            DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_payment_routing_correspondent_bank)
                                    }

                                    val intermediarySwitchConfig = InlineTextInputConfiguration {
                                        primaryLabel =
                                            DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_payment_routing_intermediary_bank)
                                    }

                                    val correspondentBankAddressConfig =
                                        AddressInputPreviewConfiguration {
                                            text = AddressInputPreviewTextConfiguration {
                                                newAddressTitle =
                                                    DeferredText.Resource(R.string.business_omnipayments_international_bank_address_new)
                                                editAddressTitle =
                                                    DeferredText.Resource(R.string.business_omnipayments_international_bank_address_edit)
                                            }
                                            countryPicker = SanctionedEntryPickerConfiguration {
                                                countryNameResolver = buildCountryNameResolver()
                                                countryImageResolver =
                                                    buildCountryImageResolver(context)
                                                analyticsLabel = "country_picker"
                                            }
                                            analyticsLabel =
                                                TrackerScreenName.ViewComponent.CORRESPONDENT_BANK_ADDRESS
                                        }
                                    val intermediaryBankAddressConfig =
                                        AddressInputPreviewConfiguration {
                                            text = AddressInputPreviewTextConfiguration {
                                                newAddressTitle =
                                                    DeferredText.Resource(R.string.business_omnipayments_international_bank_address_new)
                                                editAddressTitle =
                                                    DeferredText.Resource(R.string.business_omnipayments_international_bank_address_edit)
                                            }
                                            countryPicker = SanctionedEntryPickerConfiguration {
                                                countryNameResolver = buildCountryNameResolver()
                                                countryImageResolver =
                                                    buildCountryImageResolver(context)
                                                analyticsLabel = "country_picker"
                                            }
                                            analyticsLabel =
                                                TrackerScreenName.ViewComponent.INTERMEDIARY_BANK_ADDRESS
                                        }

                                    val swiftCodeInputConfig = TextInputConfiguration {
                                        label = InlineTextInputConfiguration {
                                            primaryLabel =
                                                DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_payment_routing_bank_swift_label)
                                            secondaryLabel =
                                                DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_payment_routing_optional)
                                        }
                                        regex = "^[A-Z]{6}[A-Z0-9]{2}([A-Z0-9]{3})?\$"
                                    }

                                    val bankNameInputConfig = TextInputConfiguration {
                                        label = InlineTextInputConfiguration {
                                            primaryLabel =
                                                DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_payment_routing_bank_name_label)
                                            secondaryLabel =
                                                DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_payment_routing_optional)
                                        }
                                    }

                                    configuration = PaymentRoutingConfiguration {
                                        showCorrespondentBank = true
                                        showIntermediaryBank = true
                                        correspondentBankMandatoryFields =
                                            BankInfoMandatoryFields {}
                                        intermediaryBankMandatoryFields = BankInfoMandatoryFields {}
                                        title = titleConfig
                                        subtitle = subtitleConfig
                                        inputCorrespondentAddress = correspondentBankAddressConfig
                                        inputIntermediaryAddress = intermediaryBankAddressConfig
                                        inputCorrespondentTitle = correspondentSwitchConfig
                                        inputIntermediaryTitle = intermediarySwitchConfig
                                        correspondentBankSwiftBICTextInput = swiftCodeInputConfig
                                        correspondentBankNameTextInput = bankNameInputConfig
                                        intermediaryBankSwiftBICTextInput = swiftCodeInputConfig
                                        intermediaryBankNameTextInput = bankNameInputConfig
                                    }

                                    this.fragmentManager = fragmentManager

                                    initialCorrespondentBank = omniPaymentModel.correspondentBank

                                    initialIntermediaryBank = omniPaymentModel.intermediaryBank

                                    didUpdateCorrespondentBank = {
                                        omniPaymentModel.correspondentBank = it
                                    }

                                    didUpdateIntermediaryBank = {
                                        omniPaymentModel.intermediaryBank = it
                                    }
                                }

                                stackState.viewMutator.setViews(listOf(
                                    paymentPurposeView,
                                    paymentRoutingView
                                ))
                            }
                        }
                    }
                    onComplete =
                        { _, navController, _, omniPaymentModel, _ ->
                            createPayloadBuilder(omniPaymentModel).validatePayment { omniPaymentResult ->
                                navController.navigateSafe(R.id.action_paymentInternationalDetails_to_review)
                            }
                        }
                }

                // Review payment

                +Step {
                    id = R.id.review
                    analyticsLabel = { omniPayment ->
                        if (isOwnPayment(omniPayment.paymentType))
                            PaymentStep.PAYMENT_REVIEW_OWN
                        else if (isSepa(omniPayment.paymentType))
                            PaymentStep.PAYMENT_REVIEW_SEPA
                        else
                            PaymentStep.PAYMENT_REVIEW_INTERNATIONAL
                    }
                    subTitle = DeferredText.Resource(R.string.business_omnipayments_review_transfer_screen_title)
                    shouldSubTitleBeExpandable = false
                    layoutBuilder = { context, fragmentManager, _, omniPayment ->
                        val spacerSmall = context.getDimensionFromAttr(OmniPaymentsR.attr.spacerSmall)
                        val spacerXSmall = context.getDimensionFromAttr(OmniPaymentsR.attr.spacerXSmall)

                        PaymentReviewLayout {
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

                                createPayloadBuilder(omniPayment).validatePayment(onCompleteV2)
                            }

                            stackDynamic = { stackState ->

                                val list: MutableList<EpoxyModel<*>> = mutableListOf()

                                operator fun EpoxyModel<*>.unaryPlus() {
                                    list.add(this)
                                }

                                +PaymentTitle_().apply {
                                    id(5)
                                    margin(ViewMargin(spacerSmall, spacerXSmall, spacerSmall, 0))
                                    paymentType(omniPayment.paymentType)
                                    instructionPriority(omniPayment.instructionPriority)
                                }

                                val rootWarningView = buildReviewWarnings(
                                    context, fragmentManager, omniPayment.warnings,
                                    60, spacerXSmall)

                                if(rootWarningView != null) {
                                    +rootWarningView
                                }

                                val balanceViewDataList =
                                    (omniPayment.fromAccount.originObject as? ProductSummary)
                                        ?.let { fromAccountOrigin ->
                                            accountToBalanceViewDataMapping(context, fromAccountOrigin)
                                                .map {
                                                    FromAccountViewData.BalanceViewData(
                                                        it.balanceLabel,
                                                        it.balanceValue
                                                    )
                                                }
                                        } ?: emptyList()

                                val fromAccount = FromAccountViewData {
                                    name = omniPayment.fromAccount.displayName
                                    accountNumber =
                                        getDisplayAccountNumber(omniPayment.fromAccount)
                                    balances = balanceViewDataList
                                    avatar = AccountImage.Icon(
                                        DeferredDrawable.Resource(omniPayment.fromAccount.accountImage)
                                    ).takeIf { omniPayment.fromAccount.accountImage != 0 }
                                    fromLabelText = DeferredText.Resource(R.string.business_omnipayments_from_label)
                                }

                                +AccountDetailsView_()
                                    .apply {
                                        id(1L)
                                        state = State {
                                            this.fromAccount = { fromAccount }
                                            toAccount = { getToAccountViewData(
                                                omniPayment,
                                                toAccountAmount = null,
                                                toLabel = DeferredText.Resource(R.string.business_omnipayments_to_label))
                                            }
                                            configuration = {
                                                DetailedTransferAccountReviewViewConfiguration {
                                                    countryNameResolver = buildCountryNameResolver()
                                                    countryImageResolver = buildCountryImageResolver(context)
                                                }
                                            }
                                            margin = { ViewMargin(spacerXSmall, spacerXSmall, spacerXSmall, spacerXSmall) }
                                        }
                                    }
                                +TransferDetailsReviewViewV2_().apply {
                                    id(3)
                                    margin(ViewMargin(spacerXSmall, 0, spacerXSmall, spacerXSmall))
                                    amount(Pair(
                                        context.getString(R.string.business_omnipayments_amount),
                                        formatAccountAmount(context, omniPayment.amount,
                                            omniPayment.toAccount.currencyCode))
                                    )
                                    youPay(getReviewYouPay(context, omniPayment))
                                    transferFee(getReviewTransferFee(context, omniPayment))
                                    exchangeRate(getReviewExchangeRate(context, omniPayment))
                                    conditions(getReviewConditions(context, omniPayment))
                                    sections(listReviewSections(context, omniPayment))
                                }

                                stackState.viewMutator.setViews(list)
                            }
                        }
                    }
                    onComplete = { _, navController, createPayment, omniPayment, _ ->
                        val payload = createPayloadBuilder(omniPayment).buildPaymentOrderPost()
                        if (omniPayment.canBeApproved) {
                            val showBottomSheet =
                                omniPayment.anyAdditions["submitBottomSheet"] as (PaymentOrderPost, onResult: (OmniPaymentResult) -> Unit) -> Unit
                            showBottomSheet(payload) {
                                navController.navigateSafe(R.id.action_review_to_result)
                            }
                        } else {
                            createPayment(payload) {
                                navController.navigateSafe(R.id.action_review_to_result)
                            }
                        }
                    }
                }

                +Step {
                    id = R.id.paymentConfirmationPdfFragment
                    analyticsLabel = { PaymentStep.PAYMENT_CONFIRMATION }
                    layoutBuilder = { context, fragmentManager, navController, omniPaymentModel ->
                        ProofOfPaymentLayout {

                        }
                    }
                }

            }
        }
    }

    private fun createPayloadBuilder(omniPayment: OmniPayment) =
        PayloadBuilder(omniPayment)

    private fun getToAccountViewData(
        omniPaymentModel: OmniPayment,
        toAccountAmount: String?,
        toLabel: DeferredText? = null
    ): ToAccountViewData {
        val toInitials =
            getInitials(omniPaymentModel.toAccount.contactName)
        val toAvatar: AccountImage? = when {
            omniPaymentModel.toAccount.accountImage != 0 -> AccountImage.Icon(
                DeferredDrawable.Resource(omniPaymentModel.toAccount.accountImage)
            )

            omniPaymentModel.toAccount.contactName.isNotBlank() -> AccountImage.Initial(
                toInitials
            )

            else -> null
        }

        return ToAccountViewData {
            name = if (omniPaymentModel.toAccount.isOwnAccount) {
                omniPaymentModel.toAccount.displayName.takeUnless { it.isBlank() }
                    ?: omniPaymentModel.toAccount.contactAccountName
            } else {
                omniPaymentModel.toAccount.contactAccountName
            }
            accountNumber = getDisplayAccountNumber(omniPaymentModel.toAccount)
            this.amount = toAccountAmount
            countryISOCode = getToCountryISOCode(omniPaymentModel)
            avatar = toAvatar
            toLabelText = toLabel
        }
    }

    private fun getToCountryISOCode(omniPaymentModel: OmniPayment): String? {
        val defaultOwnAccountCountry = omniPaymentModel.sanctionedCountries
            .firstOrNull { it.isDefault == true }?.country

        return if (omniPaymentModel.toAccount.isOwnAccount) {
            defaultOwnAccountCountry
        } else {
            omniPaymentModel.toAccount.bankCountryIsoCode
        }
    }

    private fun getReviewYouPay(context: Context, omniPayment: OmniPayment): Pair<CharSequence, CharSequence>? {
        if (isInternational(omniPayment.paymentType)) {
            val from = omniPayment.fromAccount.currencyCode
            val to = omniPayment.toAccount.currencyCode
            val exchangeRate = omniPayment.exchangeRate

            if (from != to && exchangeRate != BigDecimal.ZERO) {
                return Pair(
                    context.getString(R.string.business_omnipayments_international_you_pay),
                    PaymentReviewScreenTextProvider.formatYouPay(context, omniPayment)
                )
            }
        }
        return null
    }

    private fun getReviewTransferFee(context: Context, omniPayment: OmniPayment): Pair<CharSequence, CharSequence>? {
        return if (isInternational(omniPayment.paymentType) && omniPayment.transferFee != BigDecimal.ZERO) {
            Pair(
                context.getString(R.string.business_omnipayments_transfer_fee_review_label),
                formatAccountAmount(context, omniPayment.transferFee, omniPayment.transferFeeCurrencyCode))
        } else {
            null
        }
    }

    private fun getReviewExchangeRate(context: Context, omniPayment: OmniPayment): String? {
        return if (isInternational(omniPayment.paymentType))
            PaymentReviewScreenTextProvider.formatExchangeRate(context, omniPayment)
        else
            null
    }

    private fun getReviewConditions(context: Context, omniPayment: OmniPayment): String? {
        return if (isInternational(omniPayment.paymentType))
            PaymentReviewScreenTextProvider.formatPaymentConditions(context, omniPayment)
        else
            null
    }

    private fun listReviewSections(context: Context, omniPayment: OmniPayment): List<TransferDetailsReviewViewV2.ReviewSection> {
        val sections: MutableList<TransferDetailsReviewViewV2.ReviewSection> = mutableListOf(
            TransferDetailsReviewViewV2.ReviewSection(
                label = DeferredText.Resource(R.string.business_omnipayments_execution_date).resolve(context),
                value = PaymentReviewScreenTextProvider.formatExecutionDate(context, omniPayment)
            ))

        sections.add(
            TransferDetailsReviewViewV2.ReviewSection(
                label = DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_scheduler_frequency).resolve(context),
                value = PaymentReviewScreenTextProvider.formatTransferFrequency(context, omniPayment)
            ))

        if (omniPayment.description.isNotEmpty()) {
            sections.add(
                TransferDetailsReviewViewV2.ReviewSection(
                    label = DeferredText.Resource(R.string.business_omnipayments_transfer_desc).resolve(context),
                    value = omniPayment.description
                ))
        }

        omniPayment.correspondentBank?.let {
            val subtitle = formatBank(context, it)
            if (subtitle.isNotEmpty()) {
                val title = DeferredText.Resource(R.string.business_omnipayments_international_correspondent_bank).resolve(context)
                sections.add(TransferDetailsReviewViewV2.ReviewSection(
                    label = title,
                    value = subtitle,
                    caption = it.bankAddress.toAddressString()))
            }
        }

        omniPayment.intermediaryBank?.let {
            val subtitle = formatBank(context, it)
            if (subtitle.isNotEmpty()) {
                val title = DeferredText.Resource(R.string.business_omnipayments_international_intermediary_bank).resolve(context)
                sections.add(TransferDetailsReviewViewV2.ReviewSection(
                    label = title,
                    value = subtitle,
                    caption = it.bankAddress.toAddressString()))
            }
        }

        omniPayment.purposeOfPaymentOmniPaymentStructured?.let { purpose ->
            val text = if (purpose.code.isNotEmpty()) {
                "${purpose.code} - ${purpose.description}"
            } else {
                purpose.freeText
            }

            if (text.isNotEmpty()) {
                sections.add(
                    TransferDetailsReviewViewV2.ReviewSection(
                        label = DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_payment_purpose_title).resolve(context),
                        value = text
                    )
                )
            }
        }

        if (omniPayment.messageToBank.isNotEmpty()) {
            sections.add(
                TransferDetailsReviewViewV2.ReviewSection(
                    label = DeferredText.Resource(R.string.business_omnipayments_international_message_to_beneficiary).resolve(context),
                    value = omniPayment.messageToBank
                ))
        }

        return sections
    }

    private fun formatBank(context: Context, bank: Bank): String {
        val subtitle = StringBuilder()

        if (!bank.bic.isNullOrEmpty()) {
            val label = context.getString(R.string.business_omnipayments_international_swift_bic_label)
            subtitle.append("$label ${bank.bic}")
        }

        if (!bank.name.isNullOrEmpty()) {
            subtitle.appendLine()
            subtitle.append(bank.name)
        }

        return subtitle.toString().trim()
    }

    private fun generateErrorViewStateConfiguration(error: Response): ErrorViewStateConfiguration {
        val responseCode = error.responseCode
        return when (responseCode) {
            ErrorCodes.NO_INTERNET.code -> ErrorViewStateConfiguration {
                template = NoInternetConnection
                title =
                    DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_general_error_no_internet_title)
                description =
                    DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_general_error_no_internet_message)
                primaryButtonText =
                    DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_general_try_again_button)
            }

            else -> ErrorViewStateConfiguration {
                template = LoadingFailed
                title =
                    DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_general_error_loading_failed_title)
                description =
                    DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_general_error_loading_failed_message)
                primaryButtonText =
                    DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_general_try_again_button)
            }
        }
    }

    private fun shouldShowInternationalScreen(): Boolean {
        return selectedPaymentType.contains("INTERNATIONAL")
    }

    private fun isInternational(paymentType: String?): Boolean {
        return "INTERNATIONAL_TRANSFER".equals(paymentType)
    }

    private fun isOwnPayment(paymentType: String?): Boolean {
        return "INTERNAL".equals(paymentType)
    }

    private fun isSepa(paymentType: String?): Boolean {
        return "SEPA_CREDIT_TRANSFER".equals(paymentType) or "SEPA_CT_CLOSED".equals(paymentType)
    }

    // Stores info about mandatory extra fields for beneficiary details
    data class MandatoryBeneficiaryExtraFields(
        val isSwiftMandatory: Boolean = true,
        val isNameMandatory: Boolean = false
    )

    // Checks whether selected account country is supported by sanctioned countries
    private fun isCountrySupported(omniPaymentModel: OmniPayment): Boolean {
        val country = omniPaymentModel.sanctionedCountries.firstOrNull { sanctionedCountry ->
            sanctionedCountry.country == omniPaymentModel.toAccount.bankCountryIsoCode
        }
        return country != null
    }

    private fun areAllBeneficiaryExtraFieldsValid(
        omniPaymentModel: OmniPayment,
        mandatoryExtraFields: MandatoryBeneficiaryExtraFields
    ): Boolean {
        var areAllExtraFieldsFilled = false
        if (shouldDisplayExtraBeneficiaryDetails(
                omniPaymentModel,
                omniPaymentModel.toAccount.bankCountryIsoCode
            )
        ) {
            val isSwiftNotEmpty = omniPaymentModel.toAccount.bankSwift.isNotEmpty()
            val isSwiftValid = mandatoryExtraFields.isSwiftMandatory || isSwiftNotEmpty
            areAllExtraFieldsFilled = isSwiftValid
        }
        return areAllExtraFieldsFilled
    }

    // Whether beneficiary details screen should display extra input fields
    // Equals to the reverse value of country's `isDefault` property
    private fun shouldDisplayExtraBeneficiaryDetails(
        omniPaymentModel: OmniPayment,
        countryIsoCode: String?
    ): Boolean {
        val country = omniPaymentModel.sanctionedCountries.firstOrNull { sanctionedCountry ->
            sanctionedCountry.country == countryIsoCode
        }
        return if (country != null) {
            country.isDefault != true
        } else {
            false
        }
    }

    // The logic on this function makes sure that:
    // - There are no missing fields
    // - Skipping the display of the edit beneficiary screen for own accounts
    // - Selected country is supported (if exists)
    // The logic within this function can be easily redefined as the user pleases
    private fun shouldSkipBeneficiaryDetailsStep(
        omniPaymentModel: OmniPayment,
        mandatoryExtraFields: MandatoryBeneficiaryExtraFields
    ): Boolean {
        if (omniPaymentModel.toAccount.isOwnAccount) return true

        val selectedCountry = omniPaymentModel.toAccount.bankCountryIsoCode
        val regexPattern = omniPaymentModel.sanctionedCountries.getInputDataByCountry(
            selectedCountry, ACCOUNT_NUMBER_ADDITION_KEY)?.regex
        val accountNumber = getAvailableAccountNumber(
            omniPaymentModel.toAccount,
            omniPaymentModel.sanctionedCountries
        ).replace(" ", "")
        val isAccountNumberValid = regexPattern?.let {
            Regex(it.replace("/", "")).matches(accountNumber)
        } ?: accountNumber.isNotBlank()

        val isNameNotBlank = omniPaymentModel.toAccount.contactAccountName.isNotBlank()

        val isCountrySelected = !selectedCountry.isNullOrBlank()

        val isCountrySupported = isCountrySelected && isCountrySupported(omniPaymentModel)

        val isBankNameNotEmpty = omniPaymentModel.toAccount.accountName.isNotEmpty()
        val isBankNameValid = mandatoryExtraFields.isNameMandatory || isBankNameNotEmpty

        val isAllExtraFieldsFilled =
            areAllBeneficiaryExtraFieldsValid(omniPaymentModel, mandatoryExtraFields)

        return isAccountNumberValid && isNameNotBlank && isCountrySelected
                && isCountrySupported && isBankNameValid && isAllExtraFieldsFilled
    }

    private fun shouldShowPaymentOptions(data: PostPaymentOptionResponse?, isBusinessCalendarEnabled: Boolean): Boolean {
        val optionsResponse = data?.options ?: return false
        var deliveryOptionsCount = 0
        var chargeBearersCount = 0
        optionsResponse.forEach { option ->
            option.paymentType ?: return@forEach
            option.priorityOptions ?: return@forEach

            option.priorityOptions?.forEach { priorityOption ->
                ++deliveryOptionsCount
                priorityOption.chargeBearer?.forEach { _ ->
                    ++chargeBearersCount
                }
            }
        }

        val totalOptionCount = deliveryOptionsCount + chargeBearersCount
        return if (totalOptionCount == 0 || (totalOptionCount <= 1 && isBusinessCalendarEnabled.not())) {
            false
        } else {
            true
        }
    }

    private fun saveDeliveryOptions(
        omniPaymentModel: OmniPayment,
        data: PostPaymentOptionResponse
    ): PaymentOptionsData? {
        val paymentOptionsUseCaseModels = data.options.takeIf { it.isNotEmpty() } ?: return null
        val paymentOptionsUseCaseModel = paymentOptionsUseCaseModels.firstOrNull() ?: return null

        val paymentType = paymentOptionsUseCaseModel.paymentType ?: return null
        val priorityOption =
            paymentOptionsUseCaseModel.priorityOptions?.firstOrNull() ?: return null
        val instructionPriority = priorityOption.instructionPriority ?: return null
        val transferFee = priorityOption.transferFee

        val selectedDeliveryOption = "${paymentType}_${instructionPriority.name}"
        omniPaymentModel.deliveryOption = selectedDeliveryOption
        omniPaymentModel.priority = priorityOption
        omniPaymentModel.transferFee =
            transferFee?.amount?.let { BigDecimal(it) } ?: BigDecimal.ZERO
        omniPaymentModel.transferFeeCurrencyCode = transferFee?.currencyCode
        omniPaymentModel.chargeBearer = priorityOption.chargeBearer?.firstOrNull()?.value ?: ""

        return PaymentOptionsData {
            this.paymentType = paymentType
            this.priorityOption = priorityOption
        }
    }

    private fun getAccountNumber(paymentAccount: PaymentAccount): String {
        return when {
            paymentAccount.iban.isNotEmpty() -> paymentAccount.iban
            paymentAccount.bban.isNotEmpty() -> paymentAccount.bban
            else -> ""
        }
    }

    private fun handleBankBranchCode(omniPaymentModel: OmniPayment) {
        if (omniPaymentModel.toAccount.isOwnAccount) return

        val bankCodeInputField = omniPaymentModel.sanctionedCountries.getInputDataByCountry(
            omniPaymentModel.toAccount.bankCountryIsoCode, ACCOUNT_BANK_CODE_KEY)

        val shouldIncludeBankCode =
            (bankCodeInputField != null && bankCodeInputField.mandatory == true)

        if (!shouldIncludeBankCode) {
            omniPaymentModel.toAccount.bankCode = ""
        }
    }

    private fun getAvailableAccountNumber(
        paymentAccount: PaymentAccount,
        sanctionedCountries: List<SanctionedCountry>
    ): String {
        val selectedCountry = paymentAccount.bankCountryIsoCode
        var accountFormat = sanctionedCountries.getInputDataByCountry(
            selectedCountry, ACCOUNT_NUMBER_ADDITION_KEY)?.format

        if (accountFormat == null) {
            accountFormat = if (paymentAccount.iban.isEmpty()) BBAN else IBAN
        }

        return when (accountFormat) {
            IBAN -> SepaFormatter.format(paymentAccount.iban)
            BBAN -> paymentAccount.bban
            else -> throw IllegalStateException("No valid identification number found")
        }
    }

    private fun getDisplayAccountNumber(model: PaymentAccount): String {
        val formattedBban =
            getFormattedAccountNumber(
                model.bban,
                SchemeNames.BBAN
            )
        val abaNumber = model.bankCode ?: ""
        val formattedABAPlusBBAN = StringHelper.joinNotEmptyOf(abaNumber,formattedBban, separator = " / ")

        val formattedIban =
            getFormattedAccountNumber(
                model.iban,
                SchemeNames.IBAN
            )

        return if (model.iban.isBlank()) formattedABAPlusBBAN else formattedIban
    }

    // Take first non-null country iso code from valid properties, otherwise null
    // Current priorities of country iso code usage:
    // 1. Use country iso code stored in the bank address
    // 2. Use country iso code stored in the deprecated bank address
    private val PaymentAccount.bankCountryIsoCode: String?
        get() = bankPostalAddress?.country

    private fun beneficiaryNameChanged(name: CharSequence, omniPaymentModel: OmniPayment) {
        if (omniPaymentModel.isOwnAccount == true) {
            omniPaymentModel.toAccount.accountName = name.toString().trim()
        } else {
            omniPaymentModel.toAccount.contactName = name.toString().trim()
        }
        (omniPaymentModel.anyAdditions[AVATAR_ADDITION_KEY] as AvatarView).apply {
            initials = getInitials(name.toString())
            update()
        }
    }

    private fun List<SanctionedCountry>.getInputDataByCountry(
        selectedCountryIso: String?,
        key : String) = firstOrNull { it.country == selectedCountryIso }
        ?.inputFormSettings?.firstOrNull { it.key == key }

    private fun getBankCodeInputLabel(
        omniPaymentModel: OmniPayment,
        selectedCountryIso: String?
    ) : DeferredText? {
        val bankCodeInputField = omniPaymentModel.sanctionedCountries
            .getInputDataByCountry(selectedCountryIso, ACCOUNT_BANK_CODE_KEY)

        if(selectedCountryIso == null || bankCodeInputField == null) {
            return null
        }

        val label = bankCodeInputField.label
        val labelKey = label?.keys?.firstOrNull()
        val defaultLabel = label?.values?.firstOrNull()
        val deferredDefaultLabel = defaultLabel?.let { DeferredText.Constant(it) }
        val resolvedLabel = labelKey?.let {
            BankCodeLabelUtil.getBankCodeLabel(
                labelKey = it,
                selectedCountry = selectedCountryIso,
                defaultFallbackLabel = deferredDefaultLabel,
                labelTextConfiguration = defaultBankCodeKeyLabel
            )
        }

        return resolvedLabel
    }

    private fun getBankCodeInputValidators(
        context : Context,
        omniPaymentModel: OmniPayment,
        selectedCountryIso: String?,
    ) : List<(input: CharSequence) -> ValidationResult> {
        val primaryLabel = getBankCodeInputLabel(omniPaymentModel, selectedCountryIso)

        val inputFieldData = omniPaymentModel.sanctionedCountries.getInputDataByCountry(
            selectedCountryIso, ACCOUNT_BANK_CODE_KEY)

        val regexPattern = inputFieldData?.regex
        val isMandatory = inputFieldData?.mandatory ?: false

        val labelKey = inputFieldData?.label?.keys?.firstOrNull()

        val inputRequiredErrorMessage: DeferredText? = getInputRequiredErrorMessage(labelKey, selectedCountryIso)

        return getBeneficiaryInputValidators(
            context = context,
            primaryLabel = primaryLabel,
            inputRequiredErrorMessage = inputRequiredErrorMessage,
            regexPattern = regexPattern,
            isMandatory = isMandatory
        )
    }

    private fun getInputRequiredErrorMessage(
        labelKey: String?,
        selectedCountryIso: String?
    ) = when (labelKey) {
        "bsb" ->
            DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_beneficiary_bank_code_bsb_requirement_error)

        "routing-number" ->
            when (selectedCountryIso) {
                "CA" ->
                    DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_beneficiary_bank_code_routing_number_CA_requirement_error)

                "US" ->
                    DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_beneficiary_bank_code_routing_number_US_requirement_error)

                else ->
                    null
            }

        "sort-code" ->
            DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_beneficiary_bank_code_sort_code_requirement_error)

        "clearing" ->
            DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_beneficiary_bank_code_clearing_requirement_error)

        "ifsc" ->
            DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_beneficiary_bank_code_ifsc_requirement_error)

        "bik" ->
            DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_beneficiary_bank_code_bik_requirement_error)

        "za-code" ->
            DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_beneficiary_bank_code_za_code_requirement_error)

        else ->
            null
    }

    private fun isBankCodeInputVisible(
        omniPaymentModel: OmniPayment,
        selectedCountryIso: String?
    ) : Boolean {
        val inputFieldData = omniPaymentModel.sanctionedCountries.getInputDataByCountry(
            selectedCountryIso, ACCOUNT_BANK_CODE_KEY)

        return !(inputFieldData?.notApplicable ?: true)
    }

    private fun getBeneficiaryInputValidators(
        context : Context,
        primaryLabel : DeferredText?,
        inputRequiredErrorMessage: DeferredText?,
        regexPattern : String? = null,
        isMandatory : Boolean = false
    ) : List<(input: CharSequence) -> ValidationResult> {
        val validators = mutableListOf<(input: CharSequence) -> ValidationResult>()

        if(isMandatory) {
            validators.add { value ->
                val usedLabel = primaryLabel?.resolve(context)
                val errorFormat =
                    DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_general_requirement_error_label)
                        .resolveToString(context)

                buildValidationResult(
                    validationResult = value.isNotBlank(),
                    errorMessage = inputRequiredErrorMessage
                        ?: DeferredText.Constant(
                            String.format(errorFormat, usedLabel.toString().lowercase())
                        )
                )
            }
        }

        if(regexPattern != null) {
            validators.add { value ->
                val usedLabel = primaryLabel?.resolve(context)
                val regexErrorFormat =
                    DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_general_regex_error_label)
                        .resolveToString(context)

                //if value isBlank in this case, we can skip regex check cause
                //that means that field is optional
                //otherwise it would have not passed first "isMandatory" validator
                buildValidationResult(
                    validationResult = value.isBlank() ||
                            Regex(regexPattern.replace("/", "")).matches(value),
                    errorMessage = DeferredText.Constant(
                        String.format(regexErrorFormat, usedLabel)
                    )
                )
            }
        }

        return validators
    }
}
