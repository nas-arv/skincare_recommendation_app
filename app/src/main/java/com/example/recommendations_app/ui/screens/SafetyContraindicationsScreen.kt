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
fun SafetyContraindicationsScreen(onBackClick: () -> Unit) { //todo: put this onBack: () -> Unit later for back function
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val scrollState = rememberLazyListState()
    var selectedTabIndex by remember { mutableIntStateOf(0) }

    val safetyContraindications = listOf( //todo: add more
        SafetyContraindication(
            "Sunscreen Usage",
            "It is generally advised to use sunscreen daily, for both aging protection and burns. " +
                    "However, some formulas may trigger breakout if they contain ingredients like oils, or contact dermatitis " +
                    "may be caused by others such as oxybenzone sunscreen filter. People with sensitive skin can choose products " +
                    "that contain physical filters like zinc oxide to avoid irritation and other problems."
        ),
        SafetyContraindication(
            "Exfoliant & Retinoids Usage",
            "Chemical exfoliants like AHA & BHA and retinoids are strong active ingredients that speed up cell turnover " +
                    "and help smooth skin texture or improve acne. It is best to avoid them if there are problems with the skin barrier," +
                    " after dermatological procedures, inflammation and certain conditions. Sunscreen use is also required to protect the " +
                    "sensitized skin."
        ),
        SafetyContraindication(
            "Acne Factors",
            "Acne is a condition in many that compromises they types of products people can use. A lot of ingredients can be " +
                    "comedogenic or trigger acne in other ways. Oils and occlusive creams have to be avoided most of the time. Treatments that " +
                    "cause excessive dryness to the skin also have to be avoided often, since overdrying may cause excess sebum protection " +
                    "and other issues."
        ),
        SafetyContraindication(
            "Allergies",
            "Like other products and consummables, skincare products also may contain ingredients that cause allergies to some. " +
                    "A good tactic when trying a new product is to patch test first, to monitor the skin's reaction to the product on an area " +
                    "other than the face. It is crucial to not ignore any allergies already known when purchasing a product."
        ),
        SafetyContraindication(
            "Cleansing",
            "Proper cleansing is importance since it removes environmental dirt, excess sebum, product residue and others. " +
                    "However, it is better to avoid hash products like alkaline soaps, scrubs, and often sulfates in products. Over-cleansing " +
                    "can strip the skin from the necessary amount of sebum, cause irritation and breakouts, and disrupt the skin barrier."
        )
    )

    Scaffold(
        topBar = {
            Column {
                CenterAlignedTopAppBar(
                    title = { Text("Safety & Contraindications") },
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
                    safetyContraindications.forEachIndexed { index, ingredient ->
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







