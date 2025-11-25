package com.example.homework21lesson.adapter

import androidx.recyclerview.widget.DiffUtil
import com.example.homework21lesson.model.ListItem

class PostsDiffCallback(
    private val oldList: List<ListItem>,
    private val newList: List<ListItem>
) : DiffUtil.Callback() {
    override fun getOldListSize() = oldList.size
    override fun getNewListSize() = newList.size

    override fun areItemsTheSame(oldItemPosition: Int, newItemPosition: Int): Boolean {
        val oldItem = oldList[oldItemPosition]
        val newItem = newList[newItemPosition]
        return when {
            oldItem is ListItem.AuthorPost && newItem is ListItem.AuthorPost ->
                oldItem.author == newItem.author && oldItem.text == newItem.text
            oldItem is ListItem.TextWithButtonPost && newItem is ListItem.TextWithButtonPost ->
                oldItem.text == newItem.text
            else -> false
        }
    }

    override fun areContentsTheSame(oldItemPosition: Int, newItemPosition: Int): Boolean {
        return oldList[oldItemPosition] == newList[newItemPosition]
    }
}