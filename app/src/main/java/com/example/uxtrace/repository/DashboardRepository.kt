package com.example.uxtrace.repository

import android.util.Log
import com.example.uxtrace.dashboard.GraphData
import com.example.uxtrace.dashboard.ChartEntry
import kotlinx.coroutines.delay

class DashboardRepository {
    
    private fun createEntries(values: List<Float>): List<ChartEntry> {
        return values.mapIndexed { index, value ->
            ChartEntry(index.toFloat(), value)
        }
    }
    
    suspend fun getGraphData(): List<GraphData> {
        return try {
            // Simulate API call delay
            delay(1000)
            
            Log.d("DashboardRepository", "Fetching graph data from API...")
            
            // Simulate API response using the new GraphData structure
            listOf(
                GraphData(name = "Enter Page", singleSeries = createEntries(listOf(15f, 30f, 20f, 40f, 35f, 50f, 45f))),
                GraphData(name = "Stay Page", singleSeries = createEntries(listOf(10f, 20f, 30f, 25f, 35f, 23f, 40f))),
                GraphData(name = "Slide Page", singleSeries = createEntries(listOf(12f, 18f, 22f, 30f, 28f, 24f, 35f))),
                GraphData(name = "Button Show", singleSeries = createEntries(listOf(18f, 24f, 36f, 32f, 40f, 34f, 38f))),
                GraphData(name = "Button Click", singleSeries = createEntries(listOf(8f, 16f, 20f, 24f, 18f, 26f, 22f))),
                GraphData(name = "Confirm Value", singleSeries = createEntries(listOf(6f, 12f, 20f, 16f, 24f, 18f, 22f))),
                GraphData(name = "Confirm Result", singleSeries = createEntries(listOf(4f, 14f, 12f, 20f, 16f, 22f, 19f)))
            )
        } catch (e: Exception) {
            Log.e("DashboardRepository", "Error fetching graph data", e)
            emptyList()
        }
    }
}
