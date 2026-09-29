package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Timeline
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.model.CertificateType
import com.example.ui.BiharSevaViewModel
import com.example.ui.screens.CertificateFormScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.ProfilesScreen
import com.example.ui.screens.ToolsScreen
import com.example.ui.screens.TrackingScreen
import com.example.ui.theme.BiharSevaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BiharSevaTheme {
                BiharSevaApp()
            }
        }
    }
}

@Composable
fun BiharSevaApp(viewModel: BiharSevaViewModel = viewModel()) {
    val selectedTab by viewModel.selectedTab.collectAsStateWithLifecycle()
    val isHindi by viewModel.isHindiMode.collectAsStateWithLifecycle()

    // Handle system back navigation to return to Home screen
    if (selectedTab != 0) {
        BackHandler {
            viewModel.setTab(0)
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            NavigationBar(
                windowInsets = WindowInsets.navigationBars,
                containerColor = MaterialTheme.colorScheme.surface,
                tonalElevation = 4.dp
            ) {
                NavigationBarItem(
                    selected = selectedTab == 0,
                    onClick = { viewModel.setTab(0) },
                    icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                    label = { Text(if (isHindi) "होम" else "Home", fontSize = 11.sp) },
                    modifier = Modifier.testTag("nav_home"),
                    colors = NavigationBarItemDefaults.colors(
                        indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                        selectedIconColor = MaterialTheme.colorScheme.primary
                    )
                )

                NavigationBarItem(
                    selected = selectedTab == 1,
                    onClick = { viewModel.setTab(1) },
                    icon = { Icon(Icons.Default.Assignment, contentDescription = "Apply") },
                    label = { Text(if (isHindi) "आवेदन" else "Apply", fontSize = 11.sp) },
                    modifier = Modifier.testTag("nav_apply"),
                    colors = NavigationBarItemDefaults.colors(
                        indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                        selectedIconColor = MaterialTheme.colorScheme.primary
                    )
                )

                NavigationBarItem(
                    selected = selectedTab == 2,
                    onClick = { viewModel.setTab(2) },
                    icon = { Icon(Icons.Default.Timeline, contentDescription = "Track") },
                    label = { Text(if (isHindi) "ट्रैकर" else "Track", fontSize = 11.sp) },
                    modifier = Modifier.testTag("nav_track"),
                    colors = NavigationBarItemDefaults.colors(
                        indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                        selectedIconColor = MaterialTheme.colorScheme.primary
                    )
                )

                NavigationBarItem(
                    selected = selectedTab == 3,
                    onClick = { viewModel.setTab(3) },
                    icon = { Icon(Icons.Default.Badge, contentDescription = "Profiles") },
                    label = { Text(if (isHindi) "प्रोफ़ाइल" else "Profiles", fontSize = 11.sp) },
                    modifier = Modifier.testTag("nav_profiles"),
                    colors = NavigationBarItemDefaults.colors(
                        indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                        selectedIconColor = MaterialTheme.colorScheme.primary
                    )
                )

                NavigationBarItem(
                    selected = selectedTab == 4,
                    onClick = { viewModel.setTab(4) },
                    icon = { Icon(Icons.Default.Build, contentDescription = "Tools") },
                    label = { Text(if (isHindi) "टूलकिट" else "Tools", fontSize = 11.sp) },
                    modifier = Modifier.testTag("nav_tools"),
                    colors = NavigationBarItemDefaults.colors(
                        indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                        selectedIconColor = MaterialTheme.colorScheme.primary
                    )
                )
            }
        }
    ) { innerPadding ->
        androidx.compose.foundation.layout.Box(modifier = Modifier.padding(innerPadding)) {
            when (selectedTab) {
                0 -> HomeScreen(
                    viewModel = viewModel,
                    onNavigateToTrack = { refNo ->
                        if (refNo != null) {
                            viewModel.trackApplicationByRef(refNo)
                        }
                        viewModel.setTab(2)
                    },
                    onNavigateToProfiles = {
                        viewModel.setTab(3)
                    }
                )
                1 -> CertificateFormScreen(
                    viewModel = viewModel,
                    onBackToHome = { viewModel.setTab(0) }
                )
                2 -> TrackingScreen(
                    viewModel = viewModel
                )
                3 -> ProfilesScreen(
                    viewModel = viewModel,
                    onStartApplicationWithProfile = { type, profile ->
                        viewModel.fillFromProfile(profile)
                        viewModel.startNewApplication(type)
                    }
                )
                4 -> ToolsScreen(
                    viewModel = viewModel
                )
            }
        }
    }
}
