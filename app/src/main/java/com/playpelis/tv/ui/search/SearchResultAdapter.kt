package com.playpelis.tv.ui.search

import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.playpelis.tv.R
import com.playpelis.tv.data.model.ContentItem

class SearchResultAdapter(
    private val onItemClick: (ContentItem) -> Unit
) : ListAdapter<ContentItem, SearchResultAdapter.ResultViewHolder>(DIFF_CALLBACK) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ResultViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_search_result, parent, false)
        return ResultViewHolder(view, onItemClick)
    }

    override fun onBindViewHolder(holder: ResultViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class ResultViewHolder(
        itemView: View,
        private val onItemClick: (ContentItem) -> Unit
    ) : RecyclerView.ViewHolder(itemView) {

        private val ivPoster: ImageView = itemView.findViewById(R.id.iv_search_poster)
        private val tvTitle: TextView = itemView.findViewById(R.id.tv_search_title)
        private val tvYear: TextView = itemView.findViewById(R.id.tv_search_year)
        private val tvType: TextView = itemView.findViewById(R.id.tv_search_type)
        private val tvRating: TextView = itemView.findViewById(R.id.tv_search_rating)
        private val tvOverview: TextView = itemView.findViewById(R.id.tv_search_overview)

        private var currentItem: ContentItem? = null

        init {
            itemView.isFocusable = true
            itemView.isFocusableInTouchMode = true
            itemView.isClickable = true

            itemView.setOnClickListener {
                currentItem?.let { item -> onItemClick(item) }
            }

            itemView.setOnFocusChangeListener { view, hasFocus ->
                val scale = if (hasFocus) 1.04f else 1.0f
                val scaleX = ObjectAnimator.ofFloat(view, View.SCALE_X, scale)
                val scaleY = ObjectAnimator.ofFloat(view, View.SCALE_Y, scale)
                scaleX.duration = 150
                scaleY.duration = 150
                AnimatorSet().apply {
                    playTogether(scaleX, scaleY)
                    start()
                }
                view.isSelected = hasFocus
                view.elevation = if (hasFocus) 8f else 2f
            }
        }

        fun bind(item: ContentItem) {
            currentItem = item
            tvTitle.text = item.title
            tvYear.text = item.getYear()
            tvType.text = if (item.mediaType == "movie") "PELÍCULA" else "SERIE"
            tvRating.text = "★ ${item.getRatingFormatted()}"
            tvOverview.text = item.overview.ifEmpty { "Sin descripción disponible." }

            Glide.with(itemView.context)
                .load(item.getPosterUrl("w185"))
                .placeholder(R.drawable.placeholder_poster)
                .error(R.drawable.placeholder_poster)
                .transition(DrawableTransitionOptions.withCrossFade())
                .into(ivPoster)
        }
    }

    companion object {
        private val DIFF_CALLBACK = object : DiffUtil.ItemCallback<ContentItem>() {
            override fun areItemsTheSame(oldItem: ContentItem, newItem: ContentItem) =
                oldItem.id == newItem.id && oldItem.mediaType == newItem.mediaType
            override fun areContentsTheSame(oldItem: ContentItem, newItem: ContentItem) =
                oldItem == newItem
        }
    }
}
