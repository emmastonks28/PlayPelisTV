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
import com.playpelis.tv.data.model.Cast

class CastAdapter : ListAdapter<Cast, CastAdapter.CastViewHolder>(DIFF_CALLBACK) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CastViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cast, parent, false)
        return CastViewHolder(view)
    }

    override fun onBindViewHolder(holder: CastViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class CastViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        private val ivProfile: ImageView = itemView.findViewById(R.id.iv_cast_profile)
        private val tvName: TextView = itemView.findViewById(R.id.tv_cast_name)
        private val tvCharacter: TextView = itemView.findViewById(R.id.tv_cast_character)

        init {
            itemView.isFocusable = true
            itemView.isFocusableInTouchMode = true
            itemView.setOnFocusChangeListener { view, hasFocus ->
                val scale = if (hasFocus) 1.08f else 1.0f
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

        fun bind(cast: Cast) {
            tvName.text = cast.name
            tvCharacter.text = cast.character

            Glide.with(itemView.context)
                .load(cast.getProfileUrl("w185"))
                .placeholder(R.drawable.placeholder_person)
                .error(R.drawable.placeholder_person)
                .circleCrop()
                .transition(DrawableTransitionOptions.withCrossFade())
                .into(ivProfile)
        }
    }

    companion object {
        private val DIFF_CALLBACK = object : DiffUtil.ItemCallback<Cast>() {
            override fun areItemsTheSame(oldItem: Cast, newItem: Cast) = oldItem.id == newItem.id
            override fun areContentsTheSame(oldItem: Cast, newItem: Cast) = oldItem == newItem
        }
    }
}
