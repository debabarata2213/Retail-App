package com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.components

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import com.airbnb.epoxy.EpoxyAttribute
import com.airbnb.epoxy.EpoxyModelClass
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.android.business.journey.common.epoxy.KotlinEpoxyHolder
import com.backbase.android.business.journey.common.epoxy.KotlinEpoxyModelWithHolder
import com.backbase.android.business.journey.common.extensions.hide
import com.backbase.android.business.journey.common.extensions.setOrHideView
import com.backbase.android.business.journey.common.extensions.show
import com.backbase.android.business.journey.omnipayments.model.ViewMargin
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentTypesUtils.toPx
import com.backbase.android.design.amount.AmountTextView
import com.google.android.material.textview.MaterialTextView

/**
 * Created by Backbase R&D B.V on 30/05/2024
 * Summary view to display details about the payment
 */
@EpoxyModelClass
abstract class TransferDetailsReviewViewV2 :
    KotlinEpoxyModelWithHolder<TransferDetailsReviewViewV2.Holder>(R.layout.opj_view_transfer_details_review_v2) {

    @EpoxyAttribute
    var margin: ViewMargin = ViewMargin(0, 0, 0, 0)

    @EpoxyAttribute
    var amount: Pair<CharSequence, CharSequence>? = null

    @EpoxyAttribute
    var youPay: Pair<CharSequence, CharSequence>? = null

    @EpoxyAttribute
    var transferFee: Pair<CharSequence, CharSequence>? = null

    @EpoxyAttribute
    var exchangeRate: String? = null

    @EpoxyAttribute
    var conditions: String? = null

    @EpoxyAttribute
    var sections: List<ReviewSection> = listOf()

    override fun bind(holder: Holder) {
        val pxMargin = margin.toPx(holder.root.context)

        val context = holder.root.context as Context

        holder.apply {
            (root.layoutParams as ViewGroup.MarginLayoutParams)
                .setMargins(pxMargin.left, pxMargin.top, pxMargin.right, pxMargin.bottom)

            amount?.let {
                amountLabel.show()
                amountValue.show()
                amountLabel.text = it.first
                amountValue.text = it.second
            } ?: run {
                amountLabel.hide()
                amountValue.hide()
            }

            if (youPay != null) {
                youPayLabel.show()
                youPayValue.show()
                youPay?.let { youPay ->
                    youPayLabel.text = youPay.first
                    youPayValue.text = youPay.second
                }
            } else {
                youPayLabel.hide()
                youPayValue.hide()
            }

            if (transferFee != null) {
                transferFeeLabel.show()
                transferFeeValue.show()
                transferFee?.let { transferFee ->
                    transferFeeLabel.text = transferFee.first
                    transferFeeValue.text = transferFee.second
                }
            } else {
                transferFeeLabel.hide()
                transferFeeValue.hide()
            }

            exchangeRateLabel.setOrHideView(exchangeRate)
            deliveryConditions.setOrHideView(conditions)

            sectionContainer.removeAllViews()
            for (section in sections) {
                val view = LayoutInflater.from(context).inflate(
                    R.layout.opj_view_transfer_details_section_v2,
                    sectionContainer, false)
                val sectionLabel = view.findViewById<MaterialTextView>(R.id.sectionLabel)
                val sectionValue = view.findViewById<MaterialTextView>(R.id.sectionValue)
                val sectionCaption = view.findViewById<MaterialTextView>(R.id.sectionCaption)

                sectionLabel.setOrHideView(section.label)
                sectionValue.setOrHideView(section.value)
                sectionCaption.setOrHideView(section.caption)

                sectionContainer.addView(view)
            }

            if (amount == null && youPay == null && transferFee == null && exchangeRate == null && conditions == null) {
                sectionContainer.findViewById<View>(R.id.sectionSeparator).hide()
                sectionContainer.findViewById<View>(R.id.sectionSpace).hide()
            }
        }
    }

    data class ReviewSection(
        val label : CharSequence = "",
        val value : CharSequence = "",
        val caption : CharSequence = ""
    )

    inner class Holder : KotlinEpoxyHolder() {
        val root: View by bind(R.id.root)
        val amountLabel: MaterialTextView by bind(R.id.amountLabel)
        val amountValue: AmountTextView by bind(R.id.amountValue)
        val youPayLabel: MaterialTextView by bind(R.id.youPayLabel)
        val youPayValue: MaterialTextView by bind(R.id.youPayValue)
        val transferFeeLabel: MaterialTextView by bind(R.id.transferFeeLabel)
        val transferFeeValue: AmountTextView by bind(R.id.transferFeeValue)
        val exchangeRateLabel: MaterialTextView by bind(R.id.exchangeRateLabel)
        val deliveryConditions: MaterialTextView by bind(R.id.deliveryConditions)
        val sectionContainer: LinearLayout by bind(R.id.sectionContainer)
    }

}