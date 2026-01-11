package com.bps.metastat.ui.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bps.metastat.data.model.LoginRequest
import com.bps.metastat.data.repository.AuthRepository
import com.bps.metastat.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow<LoginUiState>(LoginUiState.Idle)
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()
    
    fun login(email: String, password: String) {
        viewModelScope.launch {
            authRepository.login(
                LoginRequest(
                    email = email.trim(),
                    password = password
                )
            ).collect { result ->
                _uiState.value = when (result) {
                    is Resource.Loading -> LoginUiState.Loading
                    is Resource.Success -> LoginUiState.Success
                    is Resource.Error -> LoginUiState.Error(
                        result.message ?: "Login failed. Please try again."
                    )
                    else -> LoginUiState.Idle
                }
            }
        }
    }
    
    fun resetState() {
        _uiState.value = LoginUiState.Idle
    }
}

sealed interface LoginUiState {
    object Idle : LoginUiState
    object Loading : LoginUiState
    object Success : LoginUiState
    data class Error(val message: String) : LoginUiState
}
