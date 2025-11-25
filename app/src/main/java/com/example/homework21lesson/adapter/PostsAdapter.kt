package com.example.homework21lesson.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.homework21lesson.model.ListItem
import com.example.homework21lesson.R

class PostsAdapter : RecyclerView.Adapter<RecyclerView.ViewHolder>() {
    private var items = emptyList<ListItem>()

    companion object {
        const val TYPE_AUTHOR = 0
        const val TYPE_BUTTON = 1
    }

    override fun getItemViewType(position: Int): Int {
        return when (items[position]) {
            is ListItem.AuthorPost -> TYPE_AUTHOR
            is ListItem.TextWithButtonPost -> TYPE_BUTTON
        }
    }

    fun updateList(newItems: List<ListItem>) {
        val diffCallback = PostsDiffCallback(items, newItems)
        val diffResult = DiffUtil.calculateDiff(diffCallback)
        items = newItems
        diffResult.dispatchUpdatesTo(this)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return when (viewType) {
            TYPE_AUTHOR -> AuthorViewHolder(
                LayoutInflater.from(parent.context).inflate(R.layout.item_author, parent, false)
            )
            TYPE_BUTTON -> ButtonViewHolder(
                LayoutInflater.from(parent.context).inflate(R.layout.item_button, parent, false)
            )
            else -> throw IllegalArgumentException("Unknown view type")
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (val item = items[position]) {
            is ListItem.AuthorPost -> (holder as AuthorViewHolder).bind(item)
            is ListItem.TextWithButtonPost -> (holder as ButtonViewHolder).bind(item)
        }
    }

    override fun getItemCount() = items.size

    inner class AuthorViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvAuthor: TextView = itemView.findViewById(R.id.tvAuthor)
        private val tvText: TextView = itemView.findViewById(R.id.tvText)

        fun bind(item: ListItem.AuthorPost) {
            tvAuthor.text = item.author
            tvText.text = item.text
        }
    }

    inner class ButtonViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvText: TextView = itemView.findViewById(R.id.tvText)
        private val button: Button = itemView.findViewById(R.id.btnAction)

        fun bind(item: ListItem.TextWithButtonPost) {
            tvText.text = item.text
            button.isEnabled = !item.isButtonClicked
            button.setOnClickListener {
                item.isButtonClicked = true
                button.isEnabled = false
                notifyItemChanged(adapterPosition)
            }
        }
    }
}