package com.playpelis.tv.ui.detail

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
import com.playpelis.tv.data.model.Episode

class EpisodesAdapter(
    private val onEpisodeClick: (Episode) -> Unit
) : ListAdapter<Episode, EpisodesAdapter.EpisodeViewHolder>(DIFF_CALLBACK) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EpisodeViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_episode, parent, false)
        return EpisodeViewHolder(view, onEpisodeClick)
    }

    override fun onBindViewHolder(holder: EpisodeViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class EpisodeViewHolder(
        itemView: View,
        private val onEpisodeClick: (Episode) -> Unit
    ) : RecyclerView.ViewHolder(itemView) {

        private val ivStill: ImageView = itemView.findViewById(R.id.iv_episode_still)
        private val tvEpisodeNum: TextView = itemView.findViewById(R.id.tv_episode_number)
        private val tvEpisodeName: TextView = itemView.findViewById(R.id.tv_episode_name)
        private val tvEpisodeOverview: TextView = itemView.findViewById(R.id.tv_episode_overview)
        private val tvEpisodeRating: TextView = itemView.findViewById(R.id.tv_episode_rating)

        private var currentEpisode: Episode? = null

        init {
            itemView.isFocusable = true
            itemView.isFocusableInTouchMode = true
            itemView.isClickable = true

            itemView.setOnClickListener {
                currentEpisode?.let { ep -> onEpisodeClick(ep) }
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
            }
        }

        fun bind(episode: Episode) {
            currentEpisode = episode
            tvEpisodeNum.text = episode.getEpisodeLabel()
            tvEpisodeName.text = episode.name
            tvEpisodeOverview.text = episode.overview.ifEmpty { "Sin descripción disponible." }
            tvEpisodeRating.text = "★ ${episode.getRatingFormatted()}"

            Glide.with(itemView.context)
                .load(episode.getStillUrl("w300"))
                .placeholder(R.drawable.placeholder_backdrop)
                .error(R.drawable.placeholder_backdrop)
                .transition(DrawableTransitionOptions.withCrossFade())
                .into(ivStill)
        }
    }

    companion object {
        private val DIFF_CALLBACK = object : DiffUtil.ItemCallback<Episode>() {
            override fun areItemsTheSame(oldItem: Episode, newItem: Episode) = oldItem.id == newItem.id
            override fun areContentsTheSame(oldItem: Episode, newItem: Episode) = oldItem == newItem
        }
    }
}
