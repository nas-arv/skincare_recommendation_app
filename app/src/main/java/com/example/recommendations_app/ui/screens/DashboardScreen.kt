package com.example.recommendations_app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Assignment
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.example.recommendations_app.Routes
import com.example.recommendations_app.ui.components.DashboardButton
import com.example.recommendations_app.ui.components.SectionHeader
import com.example.recommendations_app.ui.viewmodel.UserViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    viewModel: UserViewModel,
    onNavigate: (String) -> (Unit)
) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Text(
                    text = "Welcome",
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.headlineSmall
                )

                if (viewModel.isLoggedIn) {
                    NavigationDrawerItem(label = { Text("Recommendation History") }, selected = false,
                        onClick = {
                            onNavigate(Routes.RecommendationsHistory)
                        })

                    NavigationDrawerItem(label = { Text("Favorites") }, selected = false,
                        onClick = {
                            onNavigate(Routes.Favorites)
                        })

                    NavigationDrawerItem(label = { Text("Export Data") }, selected = false,
                        onClick = {
                            onNavigate(Routes.ExportData)
                        })

                    NavigationDrawerItem(label = { Text("App Settings") }, selected = false,
                        onClick = {
                            onNavigate(Routes.Settings)
                        })

                    NavigationDrawerItem(label = { Text("Logout") }, selected = false,
                        onClick = {
                        viewModel.logout()
                        onNavigate(Routes.Dashboard)
                        })

                } else {
                    NavigationDrawerItem(label = { Text("Login") }, selected = false,
                        onClick = {
                            onNavigate(Routes.Login)
                        })

                    NavigationDrawerItem(label = { Text("Register") }, selected = false,
                        onClick = {
                            onNavigate(Routes.Register)
                        })
                }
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
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                // section 1: recs
                item {
                    if (viewModel.isLoggedIn) {
                        SectionHeader("Recommendations")
                        DashboardButton("New Questionnaire", Icons.AutoMirrored.Filled.Assignment) {
                            onNavigate(Routes.Questionnaire) //since u need to login now
                        }
                        DashboardButton("New Product Entry", Icons.Default.AddCircle) {
                            onNavigate(Routes.ProductEntry)
                        }
                        DashboardButton("Browse Products", Icons.Default.Search) {
                            onNavigate(Routes.BrowseProducts)
                        }
                    }
                    else {
                        SectionHeader("Products List")
                        DashboardButton("Browse Products", Icons.Default.Search) {
                            onNavigate(Routes.BrowseProducts)
                        }
                    }
                }

                // section 2: wiki
                item {
                    SectionHeader("Skin Wiki")
                    DashboardButton("Routine Basics", Icons.AutoMirrored.Filled.List) {
                        onNavigate(Routes.RoutineBasics)
                    }
                    DashboardButton("Skin Concerns", Icons.Default.Face) {
                        onNavigate(Routes.SkinConcerns)
                    }
                    DashboardButton("Popular Ingredients", Icons.Default.Science) {
                        onNavigate(Routes.PopularIngredients)
                    }
                    DashboardButton("Safety & Contraindications", Icons.Default.Warning) {
                        onNavigate(Routes.SafetyContraindications)
                    }
                }
            }
        }
    }
}



