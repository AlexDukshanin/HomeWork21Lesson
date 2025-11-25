package com.example.homework21lesson

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.homework21lesson.adapter.PostsAdapter
import com.example.homework21lesson.databinding.ActivityMainBinding
import com.example.homework21lesson.decoration.PostsItemDecoration
import com.example.homework21lesson.model.ListItem

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: PostsAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupClickListeners()
        loadInitialData()
    }

    private fun setupRecyclerView() {
        adapter = PostsAdapter()
        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            addItemDecoration(PostsItemDecoration())
            adapter = this@MainActivity.adapter
        }
    }

    private fun setupClickListeners() {
        binding.fabRefresh.setOnClickListener {
            refreshData()
        }
    }

    private fun loadInitialData() {
        val items = createSampleData()
        adapter.updateList(items)
    }

    private fun refreshData() {
        val newItems = createSampleData().shuffled() // Перемешиваем для демонстрации обновления
        adapter.updateList(newItems)
    }

    private fun createSampleData(): List<ListItem> {
        return listOf(
            ListItem.AuthorPost("Иван Иванов", "Это первый пост с автором."),
            ListItem.TextWithButtonPost("Пост с кнопкой."),
            ListItem.AuthorPost("Петр Петров", "Еще один интересный пост от другого автора."),
            ListItem.TextWithButtonPost("Пост с кнопкой."),
            ListItem.AuthorPost("Анна Смирнова", "Третий пример поста с информацией об авторе."),
            ListItem.TextWithButtonPost("Пост с кнопкой.")
        )
    }
}