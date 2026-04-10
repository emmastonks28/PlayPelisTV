package com.playpelis.tv.ui.home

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

class ContentCardAdapter(
    private val onItemClick: (ContentItem) -> Unit
) : ListAdapter<ContentItem, ContentCardAdapter.CardViewHolder>(DIFF_CALLBACK) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CardViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_content_card, parent, false)
        return CardViewHolder(view, onItemClick)
    }

    override fun onBindViewHolder(holder: CardViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class CardViewHolder(
        itemView: View,
        private val onItemClick: (ContentItem) -> Unit
    ) : RecyclerView.ViewHolder(itemView) {

        private val ivPoster: ImageView = itemView.findViewById(R.id.iv_poster)
        private val tvTitle: TextView = itemView.findViewById(R.id.tv_card_title)
        private val tvYear: TextView = itemView.findViewById(R.id.tv_card_year)
        private val tvRating: TextView = itemView.findViewById(R.id.tv_card_rating)
        private val tvType: TextView = itemView.findViewById(R.id.tv_card_type)

        private var currentItem: ContentItem? = null

        init {
            itemView.isFocusable = true
            itemView.isFocusableInTouchMode = true

            itemView.setOnClickListener {
                currentItem?.let { item -> onItemClick(item) }
            }

            itemView.setOnFocusChangeListener { view, hasFocus ->
                animateFocus(view, hasFocus)
            }
        }

        fun bind(item: ContentItem) {
            currentItem = item
            tvTitle.text = item.title
            tvYear.text = item.getYear()
            tvRating.text = "★ ${item.getRatingFormatted()}"
            tvType.text = if (item.mediaType == "movie") "PELÍCULA" else "SERIE"

            Glide.with(itemView.context)
                .load(item.getPosterUrl("w342"))
                .placeholder(R.drawable.placeholder_poster)
                .error(R.drawable.placeholder_poster)
                .transition(DrawableTransitionOptions.withCrossFade())
                .into(ivPoster)
        }

        private fun animateFocus(view: View, hasFocus: Boolean) {
            val scale = if (hasFocus) 1.08f else 1.0f
            val elevation = if (hasFocus) 12f else 2f

            val scaleX = ObjectAnimator.ofFloat(view, View.SCALE_X, scale)
            val scaleY = ObjectAnimator.ofFloat(view, View.SCALE_Y, scale)
            scaleX.duration = 150
            scaleY.duration = 150

            AnimatorSet().apply {
                playTogether(scaleX, scaleY)
                start()
            }

            view.elevation = elevation
            view.isSelected = hasFocus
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
