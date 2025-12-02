package com.example.levelupgamer.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.levelupgamer.data.database.AppDatabase
import com.example.levelupgamer.data.repository.AuthRepository
import com.example.levelupgamer.ui.login.LoginUiState
import kotlinx.coroutines.launch

class LoginViewModel(application: Application) : AndroidViewModel(application) {

    private val repo: AuthRepository by lazy {
        val db = AppDatabase.getInstance(application)
        AuthRepository(db.credentialDao())
    }

    var uiState by mutableStateOf(LoginUiState())
        private set

    fun onEmailChange(value: String) {
        uiState = uiState.copy(email = value, error = null)
    }

    fun onPasswordChange(value: String) {
        uiState = uiState.copy(password = value, error = null)
    }

    fun login(onSuccess: (String, String) -> Unit) {
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, error = null)

            val user = repo.login(uiState.email.trim(), uiState.password.trim())

            uiState = uiState.copy(isLoading = false)

            if (user != null) {
                onSuccess(user.username, user.email)
            } else {
                uiState = uiState.copy(error = "Invalid credentials")
            }
        }
    }
}
