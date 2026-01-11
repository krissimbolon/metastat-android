package com.bps.metastat.ui.detail

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.bps.metastat.ui.components.LoadingIndicator
import com.bps.metastat.util.Resource

@Composable
fun DetailScreen(
    activityId: Long,
    navController: NavController,
    viewModel: DetailViewModel = hiltViewModel()
) {
    LaunchedEffect(activityId) { viewModel.load(activityId) }
    val state by viewModel.state.collectAsStateWithLifecycle()

    when (state) {
        is Resource.Loading -> LoadingIndicator()
        is Resource.Success -> {
            val item = (state as Resource.Success).data
            Column(modifier = Modifier.padding(16.dp)) {
                Text(text = item.title)
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = item.description ?: "")
            }
        }
        is Resource.Error -> Text(text = (state as Resource.Error).message ?: "Error", modifier = Modifier.padding(16.dp))
        else -> Unit
    }
}
