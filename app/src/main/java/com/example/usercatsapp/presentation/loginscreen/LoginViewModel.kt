package com.example.usercatsapp.presentation.loginscreen

import com.example.usercatsapp.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject



import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val repository: AuthRepository
) : ViewModel() {

    var uiState by mutableStateOf(LoginUiState())
        private set

    fun onUsernameChange(value: String) {
        uiState = uiState.copy(username = value)
    }

    fun onPasswordChange(value: String) {
        uiState = uiState.copy(password = value)
    }

    fun login() {

        if (uiState.username.isBlank() || uiState.password.isBlank()) {
            uiState = uiState.copy(error = "Fields cannot be empty")
            return
        }

        viewModelScope.launch {

            uiState = uiState.copy(isLoading = true, error = null)

            try {
                val response = repository.login(
                    uiState.username,
                    uiState.password
                )

                if (response.isSuccessful) {
                    uiState = uiState.copy(
                        isLoading = false,
                        isLoggedIn = true
                    )
                } else {
                    uiState = uiState.copy(
                        isLoading = false,
                        error = "Login failed"
                    )
                }

            } catch (e: Exception) {
                uiState = uiState.copy(
                    isLoading = false,
                    error = e.message ?: "Unknown error"
                )
            }
        }
    }
}