package com.example.mylibrary02

//import BookListScreen
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import com.example.mylibrary02.ui.BookListScreen
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.*
import com.example.mylibrary01.ui.LoginScreen
import com.example.mylibrary02.ui.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //setContent {
        //    MaterialTheme {
        //        //Text("Library App 📚")
        //        BookListScreen()
        //    }
        setContent {
            App()
        }

        }
    }


@Composable
fun App() {
    val navController = rememberNavController()

    MaterialTheme {
        Surface {
            NavHost(navController, startDestination = "login") {

                composable("login") {
                    LoginScreen {
                        navController.navigate("home") {
                            popUpTo("login") { inclusive = true }
                        }
                    }
                }

                composable("home") {
                    // This now matches the updated HomeScreen definition below
                    HomeScreen(
                        onBrowseBooks = { navController.navigate("books") },
                        onViewBorrowed = { navController.navigate("borrowed") },
                        onLogout = {
                            navController.navigate("login") {
                                popUpTo("home") { inclusive = true }
                            }
                        }
                    )
                }

                composable("books") {
                    // This matches your BookListScreen(onBookClick: () -> Unit)
                    BookListScreen {
                        navController.navigate("borrowed")
                    }
                }

                composable("borrowed") {
                    BorrowedScreen(onNavigateHome = {
                        navController.navigate("home") {
                            popUpTo("home") { inclusive = true }
                        }
                    })
                }
            }
        }
    }
}

// UPDATE: The parameters here MUST match the calls in the NavHost above
@Composable
fun HomeScreen(
    onBrowseBooks: () -> Unit,
    onViewBorrowed: () -> Unit,
    onLogout: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Welcome Back! 📚", style = MaterialTheme.typography.headlineLarge)

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = onBrowseBooks) {
            Text("Browse Library")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = onViewBorrowed) {
            Text("My Borrowed Books")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = onLogout) {
            Text("Logout")
        }
    }
}
@Composable
fun HomeScreen(onNavigateToBooks: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Welcome Back! 📚", style = MaterialTheme.typography.headlineLarge)

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = onNavigateToBooks) {
            Text("Browse Library")
        }
    }
}