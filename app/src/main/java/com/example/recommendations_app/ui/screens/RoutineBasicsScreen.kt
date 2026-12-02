package com.example.recommendations_app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RoutineBasicsScreen(onBackClick: () -> Unit) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val scrollState = rememberLazyListState()
    var selectedTabIndex by remember { mutableIntStateOf(0) }

    val skinCareRoutineTips = listOf(
        SkinCareRoutineTip(
            "AM",
            "The morning routine should mainly include hydration, sun protection, and optional cleansing. A simple approach would be " +
                    "to splash face with water, use a lightweight moisturizer for example and a good sunscreen. Serums that do not make skin photosensitive " +
                    "can also be used sometimes, and it is good to reapply sunscreen if out for a long time."
        ),
        SkinCareRoutineTip(
            "PM",
            "The night routine starts with cleansing or double cleansing if there is makeup and/or sunscreen." +
                    " After cleansing treatments and serums can be applied. " +
                    "The final steps is moisturizing."
        ),
        SkinCareRoutineTip(
            "Order of Applying Products",
            "AM: \n" +
                    "Cleanser\n" +
                    "Serum\n" +
                    "Moisturizer\n" +
                    "Sunscreen\n\n" +
                    "PM: \n" +
                    "Oil-based cleanser or micellar water (if makeup/sunscreen is used)\n" +
                    "Cleanser\n" +
                    "Actives/Treatments (retinoids, AHA/BHA)\n" +
                    "Eye cream (optional)\n" +
                    "Moisturizer"
        )
    )

    Scaffold(
        topBar = {
            Column {
                CenterAlignedTopAppBar(
                    title = { Text("Routine Basics") },
                    navigationIcon = {
                        IconButton(onClick = onBackClick) { //for going back
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                        }
                    }
                )
                // sticky tabs for quick navigation
                ScrollableTabRow(
                    selectedTabIndex = selectedTabIndex,
                    edgePadding = 16.dp,
                    containerColor = MaterialTheme.colorScheme.surface,
                    divider = {}
                ) {
                    skinCareRoutineTips.forEachIndexed { index, ingredient ->
                        Tab(
                            selected = selectedTabIndex == index,
                            onClick = {
                                selectedTabIndex = index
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
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    "Learn basic tips about how to form a routine.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            // wiki sections
            items(skinCareRoutineTips.size) { index ->
                val item = skinCareRoutineTips[index]
                RoutineSection(item)
            }

            item { Spacer(modifier = Modifier.height(100.dp)) }
        }
    }
}

@Composable
fun RoutineSection(skinCareRoutineTip: SkinCareRoutineTip) {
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
                    text = skinCareRoutineTip.name,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
            }
            Text(
                text = skinCareRoutineTip.description,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}

data class SkinCareRoutineTip(val name: String, val description: String)





