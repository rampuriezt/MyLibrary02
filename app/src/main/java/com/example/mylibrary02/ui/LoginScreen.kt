package com.example.mylibrary01.ui

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*

import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import android.util.Log // Add this import

@Composable
fun LoginScreen(onLoginSuccess: () -> Unit) {

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(Modifier.padding(16.dp)) {

        Text("Login", style = MaterialTheme.typography.headlineMedium)

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") }
        )

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") }
        )

        Button(
            //onClick = {
                //onLoginSuccess()

                //},
            onClick = {
                Log.d("LOGIN_DEBUG", "Login button clicked! Email: $email")
                onLoginSuccess()
            },
            modifier = Modifier.padding(top = 16.dp)

        ) {
            Text("Login")
        }
    }
}
