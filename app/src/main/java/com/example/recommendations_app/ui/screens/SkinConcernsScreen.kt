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
fun SkinConcernsScreen() {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val scrollState = rememberLazyListState()

    val skinConcerns = listOf( //todo: add more skin concerns
        SkinConcern("Acne","Acne can be caused by excess oil, bacteria, clogged pores, hormonal changes, medical conditions, and other factors." +
                " It is most common in oily skin types, however it can appear on any skin type. Acne shows up as pimples, that can be either comedones or inflammatory." +
                " It can be treated with over-the-counter products (such as exfoliants), prescription medication, and gentle skincare."),
        SkinConcern("Dryness","Dry skin can be caused by a lack of moisture, which can come from environmental factors, underlying medical conditions, aging, personal habits, and others." +
                " It can be treated by moisturizing frequently (with thick creams for example), taking shorter baths, using gentle products, protecting your skin" +
                " (from the cold for example), and using a humidifier indoors. If dryness does not improve with self-care, visiting a doctor is required."),
        SkinConcern("Dehydration", "Dehydration is a temporary condition of the skin. Signs that your skin may be dehydrated are increased sensitivity," +
                " tightness, dullness, rough texture, and fine lines that come and go. It can be treated by using moisturizing products, gentle care, drinking plenty of water," +
                " and using a humidifier indoors. Dehydrated skin should not be confused with dry skin, as dry skin lacks sebum (produced from the body) and not just water."),
        SkinConcern("Hyperpigmentation", "Hyperpigmentation is a condition where some patches of skin become darker than the rest of the skin. Factors like sun exposure," +
                " inflammation (like acne), hormones, genetics, and medical conditions can cause hyperpigmentation. It can appear as dark, patchy spots, marks after inflammation or injury" +
                " (from acne for example), sun spots or freckles after sun exposure. It can prevented by wearing sunscreen, and can be treated by applying topical treatments aimed to brighten" +
                " the spots, and professional procedures (for example a peel by a dermatologist)."),
        SkinConcern("Aging", "As people age, it is natural for the skin to become thinner, drier, less elastic and more fragile. This can lead to the appearance of wrinkles, fine" +
                " lines and age spots. Certain factors like lifestyle or environmental factors can speed up or slow down the process. Aging can be slowed down and prevented by" +
                " wearing sunscreen daily, moisturizing daily, maintaining a healthy lifestyle, and using retinoids on the skin. There are also procedures performed by medical professionals," +
                " like botox, chemical peels, fillers, and laser resurfacing for specific skin scenarios."
        )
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
                        title = { Text("Skin Concerns Wiki") },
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
                        skinConcerns.forEachIndexed { index, ingredient ->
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
                        "Common Skincare Concerns",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "Learn a few things about common skincare concerns.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                // wiki sections
                items(skinConcerns.size) { index ->
                    val item = skinConcerns[index]
                    ConcernSection(item)
                }

                item { Spacer(modifier = Modifier.height(100.dp)) }
            }
        }
    }
}

@Composable
fun ConcernSection(skinConcern: SkinConcern) {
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
                    text = skinConcern.name,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
            }
            Text(
                text = skinConcern.description,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}

data class SkinConcern(val name: String, val description: String)





