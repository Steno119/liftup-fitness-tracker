package com.example.fitnessappcs446team14.ui.pages.feed

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.fitnessappcs446team14.types.Exercise
import com.example.fitnessappcs446team14.types.KpiType
import com.example.fitnessappcs446team14.types.KpiUnit
import com.example.fitnessappcs446team14.types.Metric
import com.example.fitnessappcs446team14.types.WorkoutItem
import com.example.fitnessappcs446team14.ui.components.BottomNavigationBar
import com.example.fitnessappcs446team14.ui.pages.feed.userActions.FeedEvent
import com.example.fitnessappcs446team14.ui.pages.feed.userActions.FeedUIState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FeedScreen(
    uiState: FeedUIState,
    onFeedEvent: (FeedEvent) -> Unit,
    navController: NavHostController
) {
    val nestedOverScroll = remember {
        object : NestedScrollConnection {
            override fun onPreScroll(available: Offset, source: NestedScrollSource): Offset {
                if (available.y < 0) {
                    onFeedEvent(FeedEvent.GetAdditionalWorkouts)
                }
                return super.onPreScroll(available, source)
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Feed") }
            )
        },
        bottomBar = { BottomNavigationBar(navController) },
        content = { padding ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .nestedScroll(nestedOverScroll)
                    .padding(padding)
            ) {
                items(uiState.workouts) { workout ->
                    WorkoutPost(workout)
                }
            }
        }
    )
}

@Composable
fun WorkoutPost(workout: WorkoutItem) {
    ElevatedCard(
        elevation = CardDefaults.cardElevation(
            defaultElevation = 6.dp
        ),
        colors = CardColors(
            contentColor = Color.Black,
            containerColor = Color.White,
            disabledContainerColor = Color.Gray,
            disabledContentColor = Color.Gray
        ),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 10.dp)
            .wrapContentHeight()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                text = workout.workoutName,
                style = MaterialTheme.typography.titleMedium
            )
            TimeDisplay(start = workout.startTime, end = workout.endTime)
            Column(
                modifier = Modifier
                    .fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                for (exercise in workout.exercises) {
                    Text(
                        text = exercise.name,
                        style = MaterialTheme.typography.titleMedium
                    )
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(exercise.kpis) { kpi ->
                            Column {
                                Text(
                                    text = kpi.name.displayString
                                )
                                Text(
                                    text = kpi.value
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun TimeDisplay(start: String, end: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text(
                text = "Start Time",
                style = MaterialTheme.typography.bodySmall
            )
            Text(
                text = start,
                style = MaterialTheme.typography.bodySmall
            )
        }
        Column {
            Text(
                text = "End Time",
                style = MaterialTheme.typography.bodySmall
            )
            Text(
                text = end,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun DefaultPreview() {
    val previewState = FeedUIState(
        listOf(
            WorkoutItem(
                workoutName = "workout1",
                startTime = "start",
                endTime = "end",
                exercises = listOf(
                    Exercise(
                        name = "exercis1", kpis = listOf(
                            Metric(name = KpiType.REST, value = "100", unit = KpiUnit.KPH),
                            Metric(name = KpiType.REST, value = "50", unit = KpiUnit.KPH),
                            Metric(name = KpiType.REST, value = "50", unit = KpiUnit.KPH),
                            Metric(name = KpiType.REST, value = "50", unit = KpiUnit.KPH),
                            Metric(name = KpiType.REST, value = "50", unit = KpiUnit.KPH)
                        )
                    ),
                    Exercise(
                        name = "exercis2", kpis = listOf(
                            Metric(name = KpiType.REST, value = "50", unit = KpiUnit.KPH)
                        )
                    ),
                    Exercise(
                        name = "exercis3", kpis = listOf(
                            Metric(name = KpiType.REST, value = "10", unit = KpiUnit.KPH)
                        )
                    )
                )
            ),
            WorkoutItem(
                workoutName = "workout2",
                startTime = "start",
                endTime = "end",
                exercises = listOf(
                    Exercise(name = "exercis1", kpis = listOf(
                        Metric(name = KpiType.REST, value = "100", unit = KpiUnit.KPH),
                        Metric(name = KpiType.REST, value = "50", unit = KpiUnit.KPH),
                        Metric(name = KpiType.REST, value = "50", unit = KpiUnit.KPH),
                        Metric(name = KpiType.REST, value = "50", unit = KpiUnit.KPH),
                        Metric(name = KpiType.REST, value = "50", unit = KpiUnit.KPH)
                    )),
                    Exercise(name = "exercis2", kpis = listOf(
                        Metric(name = KpiType.REST, value = "50", unit = KpiUnit.KPH)
                    )),
                    Exercise(name = "exercis3", kpis = listOf(
                        Metric(name = KpiType.REST, value = "10", unit = KpiUnit.KPH)
                    ))
                )
            )
        )
    )

    FeedScreen(
        uiState = previewState,
        onFeedEvent = {},
        navController = NavHostController(LocalContext.current)
    )
}