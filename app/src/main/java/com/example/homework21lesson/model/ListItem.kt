package com.example.homework21lesson.model

sealed class ListItem {
    data class AuthorPost(val author: String, val text: String) : ListItem()
    data class TextWithButtonPost(val text: String, var isButtonClicked: Boolean = false) : ListItem()
}