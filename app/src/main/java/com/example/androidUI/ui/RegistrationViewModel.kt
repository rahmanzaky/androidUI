package com.example.androidUI.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class RegistrationViewModel : ViewModel() {

    var firstName by mutableStateOf("")
    var lastName by mutableStateOf("")
    var username by mutableStateOf("")
    var email by mutableStateOf("")
    var password by mutableStateOf("")
    var firstNameError by mutableStateOf<String?>(null)
    var lastNameError by mutableStateOf<String?>(null)
    var usernameError by mutableStateOf<String?>(null)
    var emailError by mutableStateOf<String?>(null)
    var passwordError by mutableStateOf<String?>(null)

    var combinedFullName by mutableStateOf<String?>(null)

    private fun validate(): Boolean {
        firstNameError = null
        lastNameError = null
        usernameError = null
        emailError = null
        passwordError = null
        var isValid = true

        if (firstName.isBlank()) {
            firstNameError = "First name cannot be empty"
            isValid = false
        }

        if (lastName.isBlank()) {
            lastNameError = "Last name cannot be empty"
            isValid = false
        }

        if (username.length < 5) {
            usernameError = "Username must be at least 5 characters"
            isValid = false
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailError = "Invalid email format"
            isValid = false
        }

        if (password.length < 8) {
            passwordError = "Password must be at least 8 characters"
            isValid = false
        }

        return isValid
    }

    fun submit() {
        if (validate()) {
            combinedFullName = "$firstName $lastName"
        } else {
            combinedFullName = null
        }
    }
}