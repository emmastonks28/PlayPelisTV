package com.playpelis.tv.ui.home

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.playpelis.tv.R
import com.playpelis.tv.data.model.ContentItem

data class ContentRow(
    val title: String,
    val items: List<ContentItem>
)

class RowAdapter(
    private val onItemClick: (ContentItem) -> Unit
) : RecyclerView.Adapter<RowAdapter.RowViewHolder>() {

    private val rows = mutableListOf<ContentRow>()

    fun submitRows(newRows: List<ContentRow>) {
        rows.clear()
        rows.addAll(newRows)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RowViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_content_row, parent, false)
        return RowViewHolder(view, onItemClick)
    }

    override fun onBindViewHolder(holder: RowViewHolder, position: Int) {
        holder.bind(rows[position])
    }

    override fun getItemCount(): Int = rows.size

    class RowViewHolder(
        itemView: View,
        private val onItemClick: (ContentItem) -> Unit
    ) : RecyclerView.ViewHolder(itemView) {

        private val tvRowTitle: TextView = itemView.findViewById(R.id.tv_row_title)
        private val rvRow: RecyclerView = itemView.findViewById(R.id.rv_row_items)
        private val cardAdapter = ContentCardAdapter(onItemClick)

        init {
            rvRow.apply {
                layoutManager = LinearLayoutManager(
                    itemView.context,
                    LinearLayoutManager.HORIZONTAL,
                    false
                )
                adapter = cardAdapter
                // Prevent nested scroll conflicts
                isNestedScrollingEnabled = false
                setHasFixedSize(false)
            }
        }

        fun bind(row: ContentRow) {
            tvRowTitle.text = row.title
            cardAdapter.submitList(row.items)
        }
    }
}
