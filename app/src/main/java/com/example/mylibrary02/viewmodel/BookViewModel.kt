package com.example.mylibrary02.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import kotlinx.coroutines.launch

import com.example.mylibrary02.model.Book
import com.example.mylibrary02.network.RetrofitClient

class BookViewModel : ViewModel() {

    var books by mutableStateOf<List<Book>>(emptyList())
        private set

    init {
        loadBooks()
    }

    private fun loadBooks() {
        viewModelScope.launch {
            try {
                books = RetrofitClient.api.getBooks()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
