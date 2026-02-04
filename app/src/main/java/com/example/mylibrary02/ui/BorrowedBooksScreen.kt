package com.example.mylibrary02.ui

import BookRepository
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mylibrary02.model.BorrowedBook

//@Composable
//fun BorrowedScreen() {
//    Text("Borrowed Books History")
//}
@Composable
fun BorrowedScreen(onNavigateHome: () -> Unit) {
    val repository = remember { BookRepository() }
    var books by remember { mutableStateOf<List<BorrowedBook>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        try {
            //books = RetrofitClient.instance.getBooks()
            books = repository.fetchBorrowed()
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
        Text("Your Borrowed Books 📖", style = MaterialTheme.typography.headlineMedium)

        // List of books would go here...

        //Spacer(modifier = Modifier.weight(1f)) // Pushes button to the bottom
        Spacer(modifier = Modifier.height(16.dp))

        if (isLoading) {
            // Use Box to center the spinner
            Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            // Everything inside the 'else' block
            LazyColumn(modifier = Modifier.weight(1f)) {
                items(books) { books ->
                    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(text = books.title, style = MaterialTheme.typography.titleLarge)
                            Text(
                                text = "By ${books.author}",
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                }
            }
        }

        Button(
            onClick = onNavigateHome,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back to Home")
        }
    }
}