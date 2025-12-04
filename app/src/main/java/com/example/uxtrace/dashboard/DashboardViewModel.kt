package com.example.uxtrace.dashboard

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import androidx.compose.ui.graphics.Color

data class ChartEntry(
    val x: Float,
    val y: Float
)

data class SeriesData(
    val name: String,
    val entries: List<ChartEntry>,
    val color: Color
)

data class GraphData(
    val name: String,
    val series: List<SeriesData> = emptyList(),
    val singleSeries: List<ChartEntry> = emptyList() // For single line charts
)

class DashboardViewModel : ViewModel() {
    var isLoading by mutableStateOf(false)
        private set

    var graphList by mutableStateOf(getDefaultGraphData())
        private set

    init {
        loadGraphs()
    }

    private fun createEntries(values: List<Float>): List<ChartEntry> {
        return values.mapIndexed { index, value ->
            ChartEntry(index.toFloat(), value)
        }
    }

    private fun getDefaultGraphData(): List<GraphData> {
        return listOf(
            GraphData(
                name = "Enter Page",
                series = listOf(
                    SeriesData("Home", createEntries(listOf(10f, 25f, 15f, 35f, 30f, 45f, 40f)), Color.Blue),
                    SeriesData("Login", createEntries(listOf(8f, 20f, 12f, 30f, 25f, 38f, 35f)), Color.Red),
                    SeriesData("Register", createEntries(listOf(6f, 18f, 10f, 28f, 22f, 35f, 32f)), Color(0xFFFF9800)),
                    SeriesData("Dashboard", createEntries(listOf(12f, 22f, 18f, 32f, 28f, 42f, 38f)), Color(0xFF00BCD4)),
                    SeriesData("Pengajuan", createEntries(listOf(14f, 28f, 20f, 38f, 32f, 48f, 44f)), Color.Green),
                    SeriesData("Akun", createEntries(listOf(5f, 15f, 8f, 25f, 18f, 32f, 28f)), Color(0xFF9C27B0)),
                    SeriesData("Password", createEntries(listOf(7f, 17f, 11f, 27f, 20f, 34f, 30f)), Color(0xFF795548))
                    
                )
            ),
            GraphData(
                name = "Stay Page",
                series = listOf(
                    SeriesData("Home", createEntries(listOf(10f, 25f, 15f, 35f, 30f, 45f, 40f)), Color.Blue),
                    SeriesData("Login", createEntries(listOf(8f, 20f, 12f, 30f, 25f, 38f, 35f)), Color.Red),
                    SeriesData("Register", createEntries(listOf(6f, 18f, 10f, 28f, 22f, 35f, 32f)), Color(0xFFFF9800)),
                    SeriesData("Dashboard", createEntries(listOf(12f, 22f, 18f, 32f, 28f, 42f, 38f)), Color(0xFF00BCD4)),
                    SeriesData("Pengajuan", createEntries(listOf(14f, 28f, 20f, 38f, 32f, 48f, 44f)), Color.Green),
                    SeriesData("Password", createEntries(listOf(7f, 17f, 11f, 27f, 20f, 34f, 30f)), Color(0xFF795548))
                    
                )
            ),
            GraphData(name = "Button Show", series = listOf(
                    SeriesData("Home", createEntries(listOf(10f, 25f, 15f, 35f, 30f, 45f, 40f)), Color.Blue),
                    SeriesData("Login", createEntries(listOf(8f, 20f, 12f, 30f, 25f, 38f, 35f)), Color.Red),
                    SeriesData("Register", createEntries(listOf(6f, 18f, 10f, 28f, 22f, 35f, 32f)), Color(0xFFFF9800)),
                    SeriesData("Dashboard", createEntries(listOf(12f, 22f, 18f, 32f, 28f, 42f, 38f)), Color(0xFF00BCD4)),
                    SeriesData("Pengajuan", createEntries(listOf(14f, 28f, 20f, 38f, 32f, 48f, 44f)), Color.Green),
                    SeriesData("Akun", createEntries(listOf(5f, 15f, 8f, 25f, 18f, 32f, 28f)), Color(0xFF9C27B0)),
                    SeriesData("Password", createEntries(listOf(7f, 17f, 11f, 27f, 20f, 34f, 30f)), Color(0xFF795548))
                    
                )
            ),
            GraphData(name = "Button Click", singleSeries = createEntries(listOf(6f, 14f, 18f, 22f, 16f))),
            GraphData(name = "Confirm Value", singleSeries = createEntries(listOf(4f, 8f, 16f, 12f, 20f)))
        )
    }

    fun loadGraphs() {
        viewModelScope.launch(Dispatchers.IO) {
            isLoading = true
            Log.d("DashboardViewModel", "Starting to load graphs...")
            
            try {
                kotlinx.coroutines.delay(500)
                
                val newData = listOf(
                    GraphData(
                        name = "Enter Page",
                        series = listOf(
                            SeriesData("Home", createEntries(listOf(15f, 30f, 20f, 40f, 35f, 50f, 45f)), Color.Blue),
                            SeriesData("Login", createEntries(listOf(12f, 25f, 18f, 35f, 30f, 45f, 40f)), Color.Red),
                            SeriesData("Register", createEntries(listOf(10f, 22f, 15f, 32f, 28f, 42f, 38f)), Color(0xFFFF9800)),
                            SeriesData("Dashboard", createEntries(listOf(18f, 32f, 25f, 42f, 38f, 52f, 48f)), Color(0xFF00BCD4)),
                            SeriesData("Pengajuan", createEntries(listOf(20f, 35f, 28f, 45f, 40f, 55f, 50f)), Color.Green),
                            SeriesData("Akun", createEntries(listOf(8f, 20f, 12f, 28f, 22f, 38f, 32f)), Color(0xFF9C27B0)),
                            SeriesData("Password", createEntries(listOf(11f, 23f, 16f, 33f, 28f, 43f, 38f)), Color(0xFF795548))
                        )
                    ),
                    GraphData(
                        name = "Stay Page",
                        series = listOf(
                        SeriesData("Home", createEntries(listOf(10f, 25f, 15f, 35f, 30f, 45f, 40f)), Color.Blue),
                        SeriesData("Login", createEntries(listOf(8f, 20f, 12f, 30f, 25f, 38f, 35f)), Color.Red),
                        SeriesData("Register", createEntries(listOf(6f, 18f, 10f, 28f, 22f, 35f, 32f)), Color(0xFFFF9800)),
                        SeriesData("Dashboard", createEntries(listOf(12f, 22f, 18f, 32f, 28f, 42f, 38f)), Color(0xFF00BCD4)),
                        SeriesData("Pengajuan", createEntries(listOf(14f, 28f, 20f, 38f, 32f, 48f, 44f)), Color.Green),
                        SeriesData("Password", createEntries(listOf(7f, 17f, 11f, 27f, 20f, 34f, 30f)), Color(0xFF795548))
                    
                )
            ),
                    GraphData(name = "Button Show", 
                    series = listOf(
                        SeriesData("Home", createEntries(listOf(10f, 25f, 15f, 35f, 30f, 45f, 40f)), Color.Blue),
                        SeriesData("Login", createEntries(listOf(8f, 20f, 12f, 30f, 25f, 38f, 35f)), Color.Red),
                        SeriesData("Register", createEntries(listOf(6f, 18f, 10f, 28f, 22f, 35f, 32f)), Color(0xFFFF9800)),
                        SeriesData("Dashboard", createEntries(listOf(12f, 22f, 18f, 32f, 28f, 42f, 38f)), Color(0xFF00BCD4)),
                        SeriesData("Pengajuan", createEntries(listOf(14f, 28f, 20f, 38f, 32f, 48f, 44f)), Color.Green),
                        SeriesData("Password", createEntries(listOf(7f, 17f, 11f, 27f, 20f, 34f, 30f)), Color(0xFF795548))
                    
                )
            ),
                    
                    GraphData(name = "Button Click", series = listOf(
                    
                    SeriesData("Login", createEntries(listOf(8f, 20f, 12f, 30f, 25f, 38f, 35f)), Color.Red),
                    SeriesData("Register", createEntries(listOf(6f, 18f, 10f, 28f, 22f, 35f, 32f)), Color(0xFFFF9800)),
                    SeriesData("Pengajuan", createEntries(listOf(14f, 28f, 20f, 38f, 32f, 48f, 44f)), Color.Green),
                    
                   
                    
                )
            ),
                    GraphData(name = "Confirm Value", series = listOf(

                    SeriesData("Pengajuan", createEntries(listOf(14f, 28f, 20f, 38f, 32f, 48f, 44f)), Color.Green),
                   
                    
                )
            ),
                )
                
                withContext(Dispatchers.Main) {
                    graphList = newData
                    Log.d("DashboardViewModel", "Graphs loaded successfully: ${graphList.size} items")
                }
                
            } catch (e: Exception) {
                Log.e("DashboardViewModel", "Error loading graphs", e)
                withContext(Dispatchers.Main) {
                    graphList = getDefaultGraphData()
                }
            } finally {
                withContext(Dispatchers.Main) {
                    isLoading = false
                }
                Log.d("DashboardViewModel", "Loading finished")
            }
        }
    }
}