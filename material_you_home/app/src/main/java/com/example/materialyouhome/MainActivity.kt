package com.example.materialyouhome

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.example.materialyouhome.ui.HomeScreen
import com.example.materialyouhome.ui.theme.MaterialYouHomeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
        )
        setContent {
            MaterialYouHomeTheme {
                var selectedTab by rememberSaveable { mutableStateOf(HomeTab.Home.name) }
                var snackbarMessage by rememberSaveable { mutableStateOf<String?>(null) }
                val state = HomeUiState(
                    selectedTab = HomeTab.valueOf(selectedTab),
                    snackbarMessage = snackbarMessage,
                )
                HomeScreen(
                    state = state,
                    onTabSelected = { tab -> selectedTab = tab.name },
                    onAction = { message -> snackbarMessage = message },
                    onSnackbarShown = { snackbarMessage = null },
                )
            }
        }
    }
}
