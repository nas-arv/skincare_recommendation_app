package com.example.recommendations_app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SafetyContraindicationsScreen() { //todo: put this onBack: () -> Unit later for back function
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val scrollState = rememberLazyListState()

    val safetyContraindications = listOf( //todo: add more
        SafetyContraindication("Sunscreen Usage", ""),
        SafetyContraindication("Exfoliant & Retinoids Usage", ""),
        SafetyContraindication("Acne Factors", ""),
        SafetyContraindication("Allergies", ""),
        SafetyContraindication("Cleansing", "")
    )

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
                Column {
                    CenterAlignedTopAppBar(
                        title = { Text("Safety & Contraindications") },
                        navigationIcon = {
                            IconButton(onClick = { scope.launch { drawerState.open() } }) {
                                Icon(Icons.Default.Menu, contentDescription = "Menu")
                            }
                        }
                    )
                    // sticky tabs for quick navigation
                    ScrollableTabRow(
                        selectedTabIndex = 0,
                        edgePadding = 16.dp,
                        containerColor = MaterialTheme.colorScheme.surface,
                        divider = {}
                    ) {
                        safetyContraindications.forEachIndexed { index, ingredient ->
                            Tab(
                                selected = false,
                                onClick = {
                                    scope.launch { scrollState.animateScrollToItem(index + 1) }
                                },
                                text = { Text(ingredient.name) }
                            )
                        }
                    }
                }
            }
        ) { paddingValues ->
            LazyColumn(
                state = scrollState,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                item {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "Safety & Contraindications",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "Learn a few things about having a safe skincare routine.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                // wiki sections
                items(safetyContraindications.size) { index ->
                    val item = safetyContraindications[index]
                    SafetyContraindicationSection(item)
                }

                item { Spacer(modifier = Modifier.height(100.dp)) }
            }
        }
    }
}

@Composable
fun SafetyContraindicationSection(safetyContraindication: SafetyContraindication) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                Icon(Icons.Default.Info, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = safetyContraindication.name,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
            }
            Text(
                text = safetyContraindication.description,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}

data class SafetyContraindication(val name: String, val description: String)







