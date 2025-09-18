package com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.view

import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import androidx.fragment.app.DialogFragment
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.ReviewWarningsBuilder
import com.backbase.android.business.journey.common.extensions.getDimensionFromAttr
import com.backbase.android.business.journey.omnipayments.model.usecase.Warning
import com.google.android.material.appbar.MaterialToolbar
import com.backbase.android.business.journey.omnipayments.R as OmniPaymentsR

/**
 * Warnings List Dialog Fragment
 */
internal class WarningsListDialogFragment : DialogFragment(R.layout.opj_fragment_warnings_list) {

    private val warnings: List<Warning> by lazy {
        arguments?.getParcelableArrayList(EXTRA_WARNINGS) ?: listOf()
    }

    private val toolbar: MaterialToolbar
        get() = requireView().findViewById(R.id.toolbar)
    private val containerWarningsList: LinearLayout
        get() = requireView().findViewById(R.id.containerWarningsList)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setStyle(STYLE_NORMAL, OmniPaymentsR.style.FullScreenDialog)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        dialog?.window?.attributes?.windowAnimations =
            OmniPaymentsR.style.FullScreenDialog_Animations

        val spacing = requireContext().getDimensionFromAttr(OmniPaymentsR.attr.spacerMedium)

        toolbar.title = getString(R.string.business_omnipayments_warnings_list_title, warnings.size)
        toolbar.setNavigationOnClickListener { dismiss() }

        warnings.map {
            ReviewWarningsBuilder.buildWarningView(
                requireContext(), childFragmentManager, it
            )
        }.forEach {
            containerWarningsList.addView(it,
                LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply {
                    setMargins(spacing, spacing, spacing, 0)
                })
        }
    }

    companion object {
        private const val EXTRA_WARNINGS = "EXTRA_WARNINGS"

        fun newInstance(warnings: ArrayList<Warning>) = WarningsListDialogFragment().apply {
            arguments = Bundle().apply {
                putParcelableArrayList(EXTRA_WARNINGS, warnings)
            }
        }
    }
}