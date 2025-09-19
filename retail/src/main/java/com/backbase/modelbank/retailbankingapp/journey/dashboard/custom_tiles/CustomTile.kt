package com.backbase.modelbank.retailbankingapp.journey.dashboard.custom_tiles


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.navigation.findNavController
import com.backbase.android.dashboard.core.view.Tile
import com.backbase.modelbank.retailbankingapp.R

/**
 * Example custom tile that uses CustomTileConfiguration.
 */
class CustomTile(
    private val config: CustomTileConfiguration
) : Tile<CustomTileConfiguration>(config) {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? =
        inflater.inflate(R.layout.bb_dashboard_journey_custom_tile, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val titleView: TextView = view.findViewById(R.id.customTileTitle)
        val messageView: TextView = view.findViewById(R.id.customTileMessage)
//        val iconView: ImageView = view.findViewById(R.id.customTileIcon)

        titleView.text = config.title.resolve(requireContext())
        messageView.text = config.message.resolve(requireContext())
//        config.iconRes?.let { iconView.setImageResource(it) }

        view.setOnClickListener {
            view.findNavController().navigate(R.id.action_bb_dashboard_journey_dashboardFragment_to_reorderTilesFragment)
        }

    }
}
