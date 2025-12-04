package com.example.uxtrace.dashboard

import NavigationDrawer
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import kotlinx.coroutines.launch
import androidx.lifecycle.viewmodel.compose.viewModel
import android.util.Log
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.ui.geometry.Offset
import kotlinx.coroutines.CoroutineScope
import kotlin.math.max

@Composable
fun ChartLegend(
    series: List<SeriesData>,
    modifier: Modifier = Modifier
) {
    LazyRow(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(horizontal = 4.dp)
    ) {
        items(series) { seriesData ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(2.dp)
            ) {
                // Kotak warna
                Box(
                    modifier = Modifier
                        .size(12.dp)
                        .background(
                            color = seriesData.color,
                            shape = RoundedCornerShape(2.dp)
                        )
                )
                Spacer(modifier = Modifier.width(4.dp))
                // Nama series
                Text(
                    text = seriesData.name,
                    fontSize = 10.sp,
                    color = Color.Black,
                    maxLines = 1
                )
            }
        }
    }
}

@Composable
fun MultiSeriesLineChart(
    graphData: GraphData,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        if (graphData.series.isEmpty() && graphData.singleSeries.isEmpty()) {
            Box(
                modifier = Modifier.weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Text("No data", color = Color.Gray)
            }
            return
        }

        // Chart area
        Canvas(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            if (size.width > 0 && size.height > 0) {
                val width = size.width
                val height = size.height
                val margin = height * 0.1f
                val chartHeight = height * 0.8f
                
                // Determine data to draw
                val seriesToDraw = if (graphData.series.isNotEmpty()) {
                    graphData.series
                } else {
                    listOf(
                        SeriesData(
                            name = "Single",
                            entries = graphData.singleSeries,
                            color = Color.Blue
                        )
                    )
                }
                
                // Find global min/max across all series - fix the flatMap operation
                val allValues = seriesToDraw.flatMap { seriesData ->
                    seriesData.entries.map { chartEntry -> chartEntry.y }
                }
                
                if (allValues.isEmpty()) return@Canvas
                
                val maxValue = allValues.maxOrNull() ?: 1f
                val minValue = allValues.minOrNull() ?: 0f
                val range = max(maxValue - minValue, 1f)
                
                // Determine step size based on the longest series
                val maxDataPoints = seriesToDraw.maxOfOrNull { it.entries.size } ?: 1
                val stepX = if (maxDataPoints > 1) width / (maxDataPoints - 1) else width / 2f
                
                // Draw each series
                seriesToDraw.forEach { seriesData ->
                    if (seriesData.entries.isNotEmpty()) {
                        var previousPoint: Offset? = null
                        val seriesColor = seriesData.color
                        
                        seriesData.entries.forEachIndexed { index, entry ->
                            val x = index * stepX
                            val normalizedValue = if (range > 0) (entry.y - minValue) / range else 0.5f
                            val y = height - (normalizedValue * chartHeight) - margin
                            
                            val currentPoint = Offset(x, y)
                            
                            // Draw line to previous point
                            previousPoint?.let { prevPoint ->
                                drawLine(
                                    color = seriesColor,
                                    start = prevPoint,
                                    end = currentPoint,
                                    strokeWidth = 2.dp.toPx()
                                )
                            }
                            
                            // Draw point
                            drawCircle(
                                color = seriesColor,
                                radius = 3.dp.toPx(),
                                center = currentPoint
                            )
                            
                            previousPoint = currentPoint
                        }
                    }
                }
            }
        }
        
        // Legend area
        val seriesToShow = if (graphData.series.isNotEmpty()) {
            graphData.series
        } else {
            listOf(
                SeriesData(
                    name = "Data",
                    entries = graphData.singleSeries,
                    color = Color.Blue
                )
            )
        }
        
        if (seriesToShow.isNotEmpty()) {
            Spacer(modifier = Modifier.height(4.dp))
            ChartLegend(
                series = seriesToShow,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun DashboardScreen(
//    viewModel: DashboardViewModel = viewModel(),
//    onGraphClick: (GraphData) -> Unit = {},
//    onMenuClick: (String) -> Unit = {}
//) {
//    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
//    val scope = rememberCoroutineScope()
//
//    LaunchedEffect(Unit) {
//        Log.d("DashboardScreen", "Dashboard initialized")
//    }
//
//    val isLoading by remember { derivedStateOf { viewModel.isLoading } }
//    val graphList by remember { derivedStateOf { viewModel.graphList } }
//
//    ModalNavigationDrawer(
//        drawerState = drawerState,
//        drawerContent = {
//            ModalDrawerSheet(
//                modifier = Modifier.width(200.dp)
//            ) {
//                Column(
//                    modifier = Modifier
//                        .fillMaxSize()
//                        .background(
//                            Brush.verticalGradient(
//                                colors = listOf(Color(0xFF1565C0), Color(0xFF0D47A1))
//                            )
//                        )
//                        .padding(16.dp)
//                ) {
//                    Text(
//                        "UXTrace",
//                        color = Color.White,
//                        fontWeight = FontWeight.Bold,
//                        fontSize = 18.sp
//                    )
//                    Spacer(Modifier.height(24.dp))
//
//                    // Menu items
//                    listOf("Home", "Enter Page", "Stay Page", "Slide Page",
//                           "Button Show", "Button Click", "Confirm Value", "Confirm Result").forEach { menu ->
//                        Text(
//                            text = menu,
//                            color = Color.White,
//                            modifier = Modifier
//                                .fillMaxWidth()
//                                .clickable {
//                                    scope.launch {
//                                        drawerState.close()
//                                        onMenuClick(menu)
//                                    }
//                                }
//                                .padding(vertical = 8.dp),
//                            fontSize = 14.sp
//                        )
//                    }
//
//                    Spacer(Modifier.weight(1f))
//
//                    Text(
//                        "Logout",
//                        color = Color.White,
//                        modifier = Modifier
//                            .clickable {
//                                scope.launch { drawerState.close() }
//                            }
//                            .padding(8.dp)
//                    )
//                }
//            }
//        }
//    ) {
//        Scaffold(
//            topBar = {
//                TopAppBar(
//                    title = { Text("Dashboard") },
//                    navigationIcon = {
//                        IconButton(onClick = {
//                            scope.launch {
//                                if (drawerState.isClosed) {
//                                    drawerState.open()
//                                } else {
//                                    drawerState.close()
//                                }
//                            }
//                        }) {
//                            Icon(Icons.Default.Menu, contentDescription = "Menu")
//                        }
//                    },
//                    actions = {
//                        Row(verticalAlignment = Alignment.CenterVertically) {
//                            Column(horizontalAlignment = Alignment.End) {
//                                Text(
//                                    "Kur Jogja",
//                                    fontWeight = FontWeight.Bold,
//                                    fontSize = 14.sp
//                                )
//                                Text(
//                                    "Admin",
//                                    fontSize = 12.sp,
//                                    color = Color.Gray
//                                )
//                            }
//                            Spacer(Modifier.width(8.dp))
//                            Icon(
//                                Icons.Default.Person,
//                                contentDescription = "Profile",
//                                modifier = Modifier
//                                    .size(32.dp)
//                                    .background(Color.LightGray, RoundedCornerShape(16.dp))
//                                    .padding(4.dp)
//                            )
//                        }
//                    }
//                )
//            }
//        ) { paddingValues ->
//            Box(
//                modifier = Modifier
//                    .fillMaxSize()
//                    .padding(paddingValues)
//            ) {
//                if (isLoading) {
//                    Box(
//                        modifier = Modifier.fillMaxSize(),
//                        contentAlignment = Alignment.Center
//                    ) {
//                        CircularProgressIndicator()
//                    }
//                } else if (graphList.isEmpty()) {
//                    Box(
//                        modifier = Modifier.fillMaxSize(),
//                        contentAlignment = Alignment.Center
//                    ) {
//                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
//                            Text("No data available", fontSize = 16.sp, color = Color.Gray)
//                            Spacer(Modifier.height(8.dp))
//                            Button(onClick = { viewModel.loadGraphs() }) {
//                                Text("Retry")
//                            }
//                        }
//                    }
//                } else {
//                    LazyColumn(
//                        modifier = Modifier
//                            .fillMaxSize()
//                            .padding(16.dp),
//                        verticalArrangement = Arrangement.spacedBy(12.dp)
//                    ) {
//                        items(
//                            items = graphList,
//                            key = { it.name }
//                        ) { graphData ->
//                            Card(
//                                modifier = Modifier
//                                    .fillMaxWidth()
//                                    .height(200.dp) // Increase height for legend
//                                    .clickable {
//                                        try {
//                                            onGraphClick(graphData)
//                                        } catch (e: Exception) {
//                                            Log.e("DashboardScreen", "Error clicking graph", e)
//                                        }
//                                    },
//                                colors = CardDefaults.cardColors(containerColor = Color.White),
//                                elevation = CardDefaults.cardElevation(2.dp)
//                            ) {
//                                Column {
//                                    Box(
//                                        modifier = Modifier
//                                            .fillMaxWidth()
//                                            .background(Color(0xFF1565C0))
//                                            .padding(8.dp)
//                                    ) {
//                                        Text(
//                                            graphData.name,
//                                            color = Color.White,
//                                            fontWeight = FontWeight.Bold,
//                                            fontSize = 12.sp
//                                        )
//                                    }
//
//                                    MultiSeriesLineChart(
//                                        graphData = graphData,
//                                        modifier = Modifier
//                                            .fillMaxSize()
//                                            .padding(8.dp)
//                                    )
//                                }
//                            }
//                        }
//                    }
//                }
//            }
//        }
//    }
//}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    viewModel: DashboardViewModel = viewModel(),
    onGraphClick: (GraphData) -> Unit = {},
    onMenuClick: (String) -> Unit = {}
) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        Log.d("DashboardScreen", "Dashboard initialized")
    }

    val isLoading by remember { derivedStateOf { viewModel.isLoading } }
    val graphList by remember { derivedStateOf { viewModel.graphList } }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            NavigationDrawer(
                drawerState = drawerState,
                scope = scope,
                onMenuClick = onMenuClick
            )
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Dashboard") },
                    navigationIcon = {
                        IconButton(
                            onClick = {
                                scope.launch {
                                    if (drawerState.isClosed) drawerState.open()
                                    else drawerState.close()
                                }
                            }
                        ) {
                            Icon(Icons.Default.Menu, contentDescription = "Menu")
                        }
                    },
                    actions = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Column(horizontalAlignment = Alignment.End) {
                                Text(
                                    "Kur Jogja",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp
                                )
                                Text(
                                    "Admin",
                                    fontSize = 12.sp,
                                    color = Color.Gray
                                )
                            }
                            Spacer(Modifier.width(8.dp))
                            Icon(
                                Icons.Default.Person,
                                contentDescription = "Profile",
                                modifier = Modifier
                                    .size(32.dp)
                                    .background(Color.LightGray, RoundedCornerShape(16.dp))
                                    .padding(4.dp)
                            )
                        }
                    }
                )
            }
        ) { paddingValues ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {
                when {
                    isLoading -> {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator()
                        }
                    }

                    graphList.isEmpty() -> {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    "No data available",
                                    fontSize = 16.sp,
                                    color = Color.Gray
                                )
                                Spacer(Modifier.height(8.dp))
                                Button(
                                    onClick = { viewModel.loadGraphs() }
                                ) {
                                    Text("Retry")
                                }
                            }
                        }
                    }

                    else -> {
                        LazyColumn(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(
                                items = graphList,
                                key = { it.name }
                            ) { graphData ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(200.dp)
                                        .clickable {
                                            try {
                                                onGraphClick(graphData)
                                            } catch (e: Exception) {
                                                Log.e(
                                                    "DashboardScreen",
                                                    "Error clicking graph",
                                                    e
                                                )
                                            }
                                        },
                                    colors = CardDefaults.cardColors(containerColor = Color.White),
                                    elevation = CardDefaults.cardElevation(2.dp)
                                ) {
                                    Column {
                                        Box(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .background(Color(0xFF1565C0))
                                                .padding(8.dp)
                                        ) {
                                            Text(
                                                graphData.name,
                                                color = Color.White,
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 12.sp
                                            )
                                        }

                                        MultiSeriesLineChart(
                                            graphData = graphData,
                                            modifier = Modifier
                                                .fillMaxSize()
                                                .padding(8.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}


@Preview(showBackground = true, widthDp = 360, heightDp = 720)
@Composable
fun DashboardScreenPreview() {
    DashboardScreen()
}