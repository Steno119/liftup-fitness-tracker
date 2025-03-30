package com.example.fitnessappcs446team14.ui.pages.createExercise

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Done
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.fitnessappcs446team14.types.Exercise
import com.example.fitnessappcs446team14.types.KpiType
import com.example.fitnessappcs446team14.types.KpiUnit
import com.example.fitnessappcs446team14.types.Metric
import com.example.fitnessappcs446team14.types.WorkoutItem
import com.example.fitnessappcs446team14.ui.pages.createExercise.userActions.CreateExerciseEvent
import com.example.fitnessappcs446team14.ui.pages.createExercise.userActions.CreateExerciseUIState
import com.example.fitnessappcs446team14.ui.pages.createTemplate.userActions.CreateTemplateEvent
import com.example.fitnessappcs446team14.ui.pages.createTemplate.userActions.CreateTemplateUIState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateExerciseScreen(
    navController: NavHostController,
    exerciseId: String,
    uiState: CreateExerciseUIState,
    onEvent: (CreateExerciseEvent) -> Unit
) {
    val snackbarHostState = remember { SnackbarHostState() }

    var exercise = uiState.currentExercise

    LaunchedEffect(exerciseId) {
        onEvent(CreateExerciseEvent.GetExercise(exerciseId))
        exercise = uiState.currentExercise
    }
    LaunchedEffect(uiState.snackbarState) {
        if (uiState.snackbarState.showMessage) {
            snackbarHostState.showSnackbar(uiState.snackbarState.message)
            onEvent(CreateExerciseEvent.DismissSnackbar)
        }
    }

    Scaffold(
        modifier = Modifier.padding(16.dp),
        snackbarHost = { SnackbarHost(snackbarHostState) },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(innerPadding)
        ) {
            TopAppBar(
                title = { Text("Exercise Details") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Filled.ChevronLeft, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = {
                        exercise?.let { onEvent(CreateExerciseEvent.SaveExercise(it)) }
                        navController.popBackStack()
                    }) {
                        Icon(Icons.Filled.Done, contentDescription = "Save")
                    }
                    var showDeleteDialog by remember { mutableStateOf(false) }

                    IconButton(onClick = { showDeleteDialog = true }) {
                        Icon(Icons.Filled.Delete, contentDescription = "Delete")
                    }

                    if (showDeleteDialog) {
                        AlertDialog(
                            onDismissRequest = { showDeleteDialog = false },
                            title = { Text("Delete Template") },
                            text = { Text("Are you sure you want to delete this template? This action cannot be undone.") },
                            confirmButton = {
                                Button(
                                    onClick = {
                                        exercise?.let { onEvent(CreateExerciseEvent.DeleteExercise(it.id)) }
                                        showDeleteDialog = false
                                        navController.popBackStack()
                                    }
                                ) {
                                    Text("Delete")
                                }
                            },
                            dismissButton = {
                                Button(onClick = { showDeleteDialog = false }) {
                                    Text("Cancel")
                                }
                            }
                        )
                    }
                }
            )

            exercise?.let { currentExercise ->
                Column(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
                    OutlinedTextField(
                        value = currentExercise.name,
                        onValueChange = {
                            exercise = currentExercise.copy(name = it)
                            onEvent(CreateExerciseEvent.EditExercise(exercise!!))
                        },
                        label = { Text("Exercise Name") },
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Start) {
                        Button(
                            onClick = {
                                val updatedMetrics = currentExercise.kpis + Metric(KpiType.NA, "", KpiUnit.NA)
                                onEvent(CreateExerciseEvent.EditExercise(currentExercise.copy(kpis = updatedMetrics)))
                            }
                        ) {
                            Text("Add Metric")
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    LazyColumn(
                        modifier = Modifier.fillMaxWidth(),
                        contentPadding = PaddingValues(bottom = 80.dp)
                    ) {
                        itemsIndexed(currentExercise.kpis) { metricIndex, metric ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                val fieldHeight = 56.dp
                                var expandedType by remember { mutableStateOf(false) }
                                Box(modifier = Modifier.weight(1f)) {
                                    OutlinedButton(
                                        onClick = { expandedType = true },
                                        modifier = Modifier.fillMaxWidth().height(fieldHeight),
                                        contentPadding = PaddingValues(0.dp)
                                    ) {
                                        Text(
                                            metric.name.displayString,
                                            textAlign = TextAlign.Center,
                                            fontSize = 18.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                    DropdownMenu(expanded = expandedType, onDismissRequest = { expandedType = false }) {
                                        KpiType.values().forEach { type ->
                                            DropdownMenuItem(
                                                text = { Text(type.displayString) },
                                                onClick = {
                                                    val updatedMetrics = currentExercise.kpis.toMutableList()
                                                    updatedMetrics[metricIndex] = metric.copy(name = type, unit = type.units.first())
                                                    onEvent(CreateExerciseEvent.EditExercise(currentExercise.copy(kpis = updatedMetrics)))
                                                    expandedType = false
                                                }
                                            )
                                        }
                                    }
                                }

                                Spacer(modifier = Modifier.width(8.dp))

                                OutlinedTextField(
                                    value = metric.value,
                                    onValueChange = {
                                        val updatedMetrics = exercise!!.kpis.toMutableList()
                                        updatedMetrics[metricIndex] = metric.copy(value = it)
                                        onEvent(CreateExerciseEvent.EditExercise(currentExercise.copy(kpis = updatedMetrics)))
                                    },
                                    label = { Text("Value") },
                                    modifier = Modifier.weight(1f).fillMaxWidth().heightIn(min = fieldHeight),
                                    singleLine = false,
                                    enabled = false
                                )

                                Spacer(modifier = Modifier.width(8.dp))

                                // Handle single unit KPI styling
                                if (metric.name.units.size > 1) {
                                    var expandedUnit by remember { mutableStateOf(false) }
                                    Box(modifier = Modifier.weight(1f)) {
                                        OutlinedButton(
                                            onClick = { expandedUnit = true },
                                            modifier = Modifier.fillMaxWidth().height(fieldHeight),
                                            contentPadding = PaddingValues(0.dp)
                                        ) {
                                            Text(
                                                metric.unit.displayString,
                                                textAlign = TextAlign.Center,
                                                fontSize = 18.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }

                                        DropdownMenu(expanded = expandedUnit, onDismissRequest = { expandedUnit = false }) {
                                            metric.name.units.forEach { unit ->
                                                DropdownMenuItem(
                                                    text = { Text(unit.displayString) },
                                                    onClick = {
                                                        val updatedMetrics = currentExercise.kpis.toMutableList()
                                                        updatedMetrics[metricIndex] = metric.copy(unit = unit)
                                                        onEvent(CreateExerciseEvent.EditExercise(currentExercise.copy(kpis = updatedMetrics)))
                                                        expandedUnit = false
                                                    }
                                                )
                                            }
                                        }
                                    }
                                } else {
                                    Text(
                                        metric.unit.displayString,
                                        fontSize = 22.sp,  // Make the unit text larger
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier
                                            .weight(1f)
                                            .fillMaxWidth()
                                            .fillMaxHeight(),
                                        textAlign = TextAlign.Center
                                    )
                                }

                                // Add delete button
                                IconButton(
                                    onClick = {
                                        val updatedMetrics = currentExercise.kpis.toMutableList()
                                        updatedMetrics.removeAt(metricIndex)
                                        onEvent(CreateExerciseEvent.EditExercise(currentExercise.copy(kpis = updatedMetrics)))
                                    },
                                    modifier = Modifier
                                        .padding(start = 8.dp)
                                        .size(36.dp)  // Make the delete button bigger if needed
                                ) {
                                    Icon(Icons.Filled.Delete, contentDescription = "Delete Metric")
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
        }
    }
}

