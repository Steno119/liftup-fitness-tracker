package com.example.fitnessappcs446team14.ui.pages.kpis

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.fitnessappcs446team14.types.KpiItem
import com.example.fitnessappcs446team14.ui.pages.kpis.userActions.KpiEvent
import com.example.fitnessappcs446team14.ui.pages.kpis.userActions.KpiUIState
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.ui.unit.LayoutDirection

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KpiScreen(
    navController: NavHostController,
    uiState: KpiUIState,
    onEvent: (KpiEvent) -> Unit
) {
    // Trigger fetching KPIs when the screen is first composed
    LaunchedEffect(Unit) {
        onEvent(KpiEvent.GetKPIs(userId = "user123")) // Pass the correct userId
    }

    // Scaffold to handle the layout with top bar
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("KPI Page") },
                navigationIcon = {
                    // Back arrow icon for navigating back
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ChevronLeft, contentDescription = "Back")
                    }
                }
            )
        },
        content = { paddingValues ->
            // Display a 2x3 grid of KPIs inside the content of the scaffold
            LazyVerticalGrid(
                columns = GridCells.Fixed(2), // 2 columns in the grid
                contentPadding = PaddingValues(
                    start = 16.dp + paddingValues.calculateLeftPadding(LayoutDirection.Ltr),
                    top = 16.dp + paddingValues.calculateTopPadding(),
                    end = 16.dp + paddingValues.calculateRightPadding(LayoutDirection.Ltr),
                    bottom = paddingValues.calculateBottomPadding()
                ),
                modifier = Modifier.fillMaxSize()
            ) {
                items(uiState.listOfKpis) { kpiItem ->
                    KpiCard(kpiItem = kpiItem)
                }
            }
        }
    )
}


@Composable
fun KpiCard(kpiItem: KpiItem) {
    Card(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp),
        shape = RoundedCornerShape(8.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = kpiItem.IntroLine,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            Text(
                text = "${kpiItem.Value} ${kpiItem.Unit}",
                style = MaterialTheme.typography.bodyMedium,
            )
        }
    }
}
