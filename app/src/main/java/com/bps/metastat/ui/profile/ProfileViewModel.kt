package com.bps.metastat.ui.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bps.metastat.data.local.TokenManager
import com.bps.metastat.data.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val tokenManager: TokenManager,
    private val authRepository: AuthRepository
) : ViewModel() {
    private val _token = MutableStateFlow<String?>(null)
    val token: StateFlow<String?> = _token

    init {
        viewModelScope.launch {
            tokenManager.getToken().collect { token ->
                _token.value = token
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            authRepository.logout()
            _token.value = null
        }
    }
}
