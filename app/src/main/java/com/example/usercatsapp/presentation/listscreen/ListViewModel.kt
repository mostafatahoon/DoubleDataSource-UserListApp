package com.example.usercatsapp.presentation.listscreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.usercatsapp.domain.model.User
import com.example.usercatsapp.domain.usecase.GetUsersUseCase
import com.example.usercatsapp.domain.usecase.SendDataUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ListViewModel @Inject constructor(
    private val getUsersUseCase: GetUsersUseCase,
    private val sendDataUseCase: SendDataUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<ListUiState>(ListUiState.Loading)
    val uiState: StateFlow<ListUiState> = _uiState.asStateFlow()

    init {
        loadUsers()
    }

    private fun loadUsers() {
        viewModelScope.launch {
            getUsersUseCase()
                .catch { _uiState.value = ListUiState.Error }
                .collect { users ->
                    _uiState.value = if (users.isEmpty()) {
                        ListUiState.Empty
                    } else {
                        ListUiState.Success(users)
                    }
                }
        }
    }

    fun sendDataToN8n(data: Map<String, String>) {
        viewModelScope.launch {
            val result = sendDataUseCase(data)
            result.onSuccess {
                // Handle success (e.g., update UI state or show message)
            }.onFailure {
                // Handle failure
            }
        }
    }
}

sealed class ListUiState {
    object Loading : ListUiState()
    object Empty : ListUiState()
    object Error : ListUiState()
    data class Success(val users: List<User>) : ListUiState()
}