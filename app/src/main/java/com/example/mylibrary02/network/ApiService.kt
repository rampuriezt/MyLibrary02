package com.example.mylibrary02.network
import com.example.mylibrary02.model.Book
import com.example.mylibrary02.model.BorrowedBook

import retrofit2.http.GET
//import com.example.mylibrary01.model.Book// Replace with your actual package for Book
//import com.example.mylibrary01.model.Borrowed  // Replace with your actual package for Borrowed

interface ApiService {

    @GET("books")
    suspend fun getBooks(): List<Book>

    @GET("borrowed")
    suspend fun getBorrowed(): List<BorrowedBook>
}
