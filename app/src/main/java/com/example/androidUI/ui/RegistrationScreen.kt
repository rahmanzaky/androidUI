// RegistrationScreen.kt
package com.example.androidUI.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistrationScreen(
    navController: NavController,
    viewModel: RegistrationViewModel = viewModel()
) {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,

    ) {
        Text("Create Account", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(32.dp))

        OutlinedTextField(
            value = viewModel.firstName,
            onValueChange = { viewModel.firstName = it },
            label = { Text("First Name") },
            isError = viewModel.firstNameError != null,
            supportingText = {
                if (viewModel.firstNameError != null) {
                    Text(viewModel.firstNameError!!)
                }
            }
        )

        OutlinedTextField(
            value = viewModel.lastName,
            onValueChange = { viewModel.lastName = it },
            label = { Text("Last Name") },
            isError = viewModel.lastNameError != null,
            supportingText = {
                if (viewModel.lastNameError != null) {
                    Text(viewModel.lastNameError!!)
                }
            }
        )

        OutlinedTextField(
            value = viewModel.username,
            onValueChange = { viewModel.username = it },
            label = { Text("Username") },
            isError = viewModel.usernameError != null,
            supportingText = {
                if (viewModel.usernameError != null) {
                    Text(viewModel.usernameError!!)
                }
            }
        )

        OutlinedTextField(
            value = viewModel.email,
            onValueChange = { viewModel.email = it },
            label = { Text("Email") },
            isError = viewModel.emailError != null,
            supportingText = {
                if (viewModel.emailError != null) {
                    Text(viewModel.emailError!!)
                }
            }
        )

        OutlinedTextField(
            value = viewModel.password,
            onValueChange = { viewModel.password = it },
            label = { Text("Password") },
            visualTransformation = PasswordVisualTransformation(),
            isError = viewModel.passwordError != null,
            supportingText = {
                if (viewModel.passwordError != null) {
                    Text(viewModel.passwordError!!)
                }
            }
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = {
            viewModel.submit()
        }) {
            Text("Save")
        }

        if (viewModel.combinedFullName != null) {
            Spacer(modifier = Modifier.height(16.dp))
            Text("Submission successful!")
            Text("Full Name: ${viewModel.combinedFullName}")
        }
    }
}