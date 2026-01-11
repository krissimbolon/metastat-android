package com.bps.metastat.ui.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bps.metastat.data.model.ActivityResponse
import com.bps.metastat.data.repository.ActivityRepository
import com.bps.metastat.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(private val repo: ActivityRepository) : ViewModel() {
    private val _state = MutableStateFlow<Resource<ActivityResponse>>(Resource.Idle())
    val state: StateFlow<Resource<ActivityResponse>> = _state

    fun load(id: Long) {
        viewModelScope.launch {
            repo.getActivityDetail(id).collectLatest { resource ->
                when (resource) {
                    is Resource.Loading -> _state.value = Resource.Loading()
                    is Resource.Success -> _state.value = Resource.Success(resource.data!!)
                    is Resource.Error -> _state.value = Resource.Error(resource.message ?: "Failed to load")
                    else -> Unit
                }
            }
        }
    }
}
