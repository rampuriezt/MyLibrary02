package com.example.mylibrary02.model

data class BorrowedBook(
    val id: String,
    val userId: String,
    val bookId: String,
    val title: String,
    val author: String,
    val borrowDate: String,
    val returnDate: String,
    val status: String
)
