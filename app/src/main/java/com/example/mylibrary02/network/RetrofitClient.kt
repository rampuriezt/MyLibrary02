package com.example.mylibrary02.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
// 1. Define the API Service Interface
//interface ApiService {
//    @GET("books") // Replace "books" with your actual endpoint path
//    suspend fun getBooks(): List<Book>
//}

object RetrofitClient {

    private const val BASE_URL =
        //"https://<your-project>.mockapi.io/api/v1/"
        "https://69818af6c9a606f5d4471290.mockapi.io/api/v1/"
        //"https://69818af6c9a606f5d4471290.mockapi.io/api/v1/books/"

    private val logging = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val client = OkHttpClient.Builder()
        .addInterceptor(logging)
        .build()
    /*
    val api: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
    */

    val api: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client) // Don't forget to add the 'client' you defined!
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}
