package com.bps.metastat

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.ui.Modifier
import androidx.core.view.WindowCompat
import androidx.navigation.compose.rememberNavController
import com.bps.metastat.data.local.TokenManager
import com.bps.metastat.ui.navigation.NavGraph
import com.bps.metastat.ui.theme.MetastatTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    
    @Inject
    lateinit var tokenManager: TokenManager
    
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // edge-to-edge
        WindowCompat.setDecorFitsSystemWindows(window, false)
        setContent {
            MetastatTheme {
                val navController = rememberNavController()
                NavGraph(
                    navController = navController,
                    tokenManager = tokenManager
                )
            }
        }
    }
}
