package com.example.recommendations_app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Assignment
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.recommendations_app.ui.components.DashboardButton
import com.example.recommendations_app.ui.components.SectionHeader
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen() {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Text("Your Local Profile", modifier = Modifier.padding(16.dp), style = MaterialTheme.typography.headlineSmall)
                NavigationDrawerItem(label = { Text("Profile Settings") }, selected = false, onClick = { /* Navigate to Profile */ })
                NavigationDrawerItem(label = { Text("Data & Export") }, selected = false, onClick = { /* Navigate to Export */ })
                NavigationDrawerItem(label = { Text("App Settings") }, selected = false, onClick = { /* Navigate to Settings */ })
            }
        }
    ) {
        Scaffold(
            topBar = {
                CenterAlignedTopAppBar(
                    title = { Text("Skincare Recs") },
                    navigationIcon = {
                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                            Icon(Icons.Default.Menu, contentDescription = "Menu")
                        }
                    }
                )
            }
        ) { paddingValues ->
            // This is your scrollable content
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                // SECTION 1: RECOMMENDATIONS
                item {
                    SectionHeader("Recommendations")
                    DashboardButton("New Questionnaire", Icons.AutoMirrored.Filled.Assignment) { /* Action */ }
                    DashboardButton("New Product Entry", Icons.Default.AddCircle) { /* Action */ }
                    DashboardButton("Browse Products", Icons.Default.Search) { /* Action */ }
                }

                // SECTION 2: WIKI
                item {
                    SectionHeader("Skin Wiki")
                    DashboardButton("Routine Basics", Icons.AutoMirrored.Filled.List) { /* Action */ }
                    DashboardButton("Skin Concerns", Icons.Default.Face) { /* Action */ }
                    DashboardButton("Popular Ingredients", Icons.Default.Science) { /* Action */ }
                    DashboardButton("Safety & Contraindications", Icons.Default.Warning) { /* Action */ }
                }
            }
        }
    }
}



