package com.playpelis.tv.ui.detail

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.playpelis.tv.R
import com.playpelis.tv.data.model.Season

class SeasonChipAdapter(
    private val onSeasonClick: (Season) -> Unit
) : ListAdapter<Season, SeasonChipAdapter.SeasonViewHolder>(DIFF_CALLBACK) {

    private var selectedPosition = 0

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SeasonViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_season_chip, parent, false)
        return SeasonViewHolder(view)
    }

    override fun onBindViewHolder(holder: SeasonViewHolder, position: Int) {
        holder.bind(getItem(position), position == selectedPosition) { season, pos ->
            val old = selectedPosition
            selectedPosition = pos
            notifyItemChanged(old)
            notifyItemChanged(pos)
            onSeasonClick(season)
        }
    }

    class SeasonViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        private val tvSeason: TextView = itemView.findViewById(R.id.tv_season_chip)

        init {
            itemView.isFocusable = true
            itemView.isFocusableInTouchMode = true
            itemView.setOnFocusChangeListener { v, hasFocus -> v.isSelected = hasFocus }
        }

        fun bind(season: Season, isSelected: Boolean, onClick: (Season, Int) -> Unit) {
            tvSeason.text = season.name.ifEmpty { "Temporada ${season.seasonNumber}" }
            itemView.isActivated = isSelected
            itemView.setOnClickListener { onClick(season, adapterPosition) }
        }
    }

    companion object {
        private val DIFF_CALLBACK = object : DiffUtil.ItemCallback<Season>() {
            override fun areItemsTheSame(oldItem: Season, newItem: Season) =
                oldItem.seasonNumber == newItem.seasonNumber
            override fun areContentsTheSame(oldItem: Season, newItem: Season) = oldItem == newItem
        }
    }
}
