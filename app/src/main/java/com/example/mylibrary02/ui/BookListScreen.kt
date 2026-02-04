package com.example.mylibrary02.ui

import BookRepository
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items // CRITICAL: Must import this for 'items' to work
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
// Make sure these match where you defined your Retrofit and Book class
import com.example.mylibrary02.network.RetrofitClient
import com.example.mylibrary02.model.Book

@Composable
fun BookListScreen(onBookClick: () -> Unit) {
    // These require: import androidx.compose.runtime.*
    val repository = remember { BookRepository() }
    var books by remember { mutableStateOf<List<Book>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        try {
            //books = RetrofitClient.instance.getBooks()
            books = repository.fetchBooks()
        } catch (e: Exception) {
            // Log the error so you can see it in Logcat
            e.printStackTrace()
        } finally {
            isLoading = false
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Books Collections 📖", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(16.dp))

        if (isLoading) {
            // Use Box to center the spinner
            Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            // Everything inside the 'else' block
            LazyColumn(modifier = Modifier.weight(1f)) {
                items(books) { book ->
                    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(text = book.title, style = MaterialTheme.typography.titleLarge)
                            Text(text = "By ${book.author}", style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        }

        // Move the button OUTSIDE the LazyColumn and the 'else' block
        // to keep it visible at the bottom
        Button(
            onClick = onBookClick,
            modifier = Modifier.fillMaxWidth().padding(top = 16.dp)
        ) {
            Text("View Borrowed Books")
        }
    }
}