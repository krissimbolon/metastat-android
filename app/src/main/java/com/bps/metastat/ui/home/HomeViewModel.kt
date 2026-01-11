package com.bps.metastat.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bps.metastat.data.model.ActivityResponse
import com.bps.metastat.data.model.PagedResponse
import com.bps.metastat.data.repository.ActivityRepository
import com.bps.metastat.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class HomeUiState {
    object Loading : HomeUiState()
    data class Success(val data: PagedResponse<ActivityResponse>) : HomeUiState()
    data class Error(val message: String) : HomeUiState()
}

@HiltViewModel
class HomeViewModel @Inject constructor(private val repo: ActivityRepository) : ViewModel() {
    private val _uiState = MutableStateFlow<HomeUiState>(HomeUiState.Loading)
    val uiState: StateFlow<HomeUiState> = _uiState

    init {
        loadActivities()
    }

    fun loadActivities(page: Int = 0, size: Int = 20) {
        viewModelScope.launch {
            repo.getActivities(page = page, size = size).collectLatest { resource ->
                when (resource) {
                    is Resource.Loading -> _uiState.value = HomeUiState.Loading
                    is Resource.Success -> _uiState.value = HomeUiState.Success(resource.data!!)
                    is Resource.Error -> _uiState.value = HomeUiState.Error(resource.message ?: "Unknown error")
                    else -> Unit
                }
            }
        }
    }
}
