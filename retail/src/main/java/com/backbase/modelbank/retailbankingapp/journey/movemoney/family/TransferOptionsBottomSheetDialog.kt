/**
 * Created by Backbase R&D B.V. on 08/10/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.movemoney.family

import android.os.Bundle
import android.os.Parcelable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.accessibility.AccessibilityEvent
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.backbase.android.design.icon.IconView
import com.backbase.deferredresources.DeferredColor
import com.backbase.deferredresources.DeferredDrawable
import com.backbase.deferredresources.DeferredText
import com.backbase.modelbank.retailbankingapp.R
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import kotlinx.parcelize.Parcelize
import kotlinx.parcelize.RawValue
import com.backbase.android.design.R as DesignSystem

internal class TransferOptionsBottomSheetDialog(
    private var title: DeferredText? = null,
    private var options: List<OptionItem>? = null
) : BottomSheetDialogFragment() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            title = it.getParcelable(ARG_TITLE)
            options = it.getParcelableArrayList(ARG_TRANSFER_OPTIONS)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.transfer_bottom_sheet, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        view.findViewById<TextView>(R.id.transferSheetOptionsTitle).apply {
            title?.let { text = it.resolve(context) }
        }

        val recyclerView = view.findViewById<RecyclerView>(R.id.transferSheetRecyclerViewOptions)
        recyclerView.layoutManager = LinearLayoutManager(context)
        recyclerView.adapter = TransferOptionsAdapter(options ?: listOf())

        // set first a11y focus on the first item of the [RecyclerView]
        recyclerView.post {
            recyclerView.findViewHolderForLayoutPosition(0)?.apply {
                itemView.sendAccessibilityEvent(AccessibilityEvent.TYPE_VIEW_FOCUSED)
            }
        }
    }

    companion object {
        const val ARG_TITLE = "arg_title"
        const val ARG_TRANSFER_OPTIONS = "arg_transfer_options"
    }

    @Parcelize
    data class OptionItem(
        val iconResDrawable: @RawValue DeferredDrawable,
        val title: @RawValue DeferredText,
        val onClick: () -> Unit
    ) : Parcelable

    class TransferOptionsAdapter(private val options: List<OptionItem>) :
        RecyclerView.Adapter<TransferOptionsAdapter.ViewHolder>() {

        inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
            val transferOptionText: TextView = view.findViewById(R.id.transferOptionText)
            val transferOptionIcon: IconView = view.findViewById(R.id.transferOptionIcon)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.transfer_bottom_sheet_item, parent, false)
            return ViewHolder(view)
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            val option = options[position]
            holder.transferOptionText.apply {
                text = option.title.resolve(context)
            }
            holder.transferOptionIcon.apply {
                icon = option.iconResDrawable.resolve(context)
                iconColor = DeferredColor.Attribute(DesignSystem.attr.colorOnBackgroundBrandSubtle).resolve(context)
                backgroundTintList = DeferredColor.Attribute(DesignSystem.attr.colorBackgroundBrandSubtle).resolveToStateList(context)
            }
            holder.itemView.setOnClickListener { option.onClick() }
        }

        override fun getItemCount(): Int = options.size
    }
}