package com.larrain.miviaje

import android.graphics.Color
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.github.mikephil.charting.charts.BarChart
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter

class GraficoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_grafico)

        val nombres = listOf(
            "C. Sepulveda", "S. Munoz", "R. Valenzuela",
            "V. Herrera", "A. Morales", "C. Riquelme"
        )
        val viajes = listOf(142f, 128f, 115f, 98f, 87f, 76f)
        val entradas = viajes.mapIndexed { i, v -> BarEntry(i.toFloat(), v) }

        val dataSet = BarDataSet(entradas, "Cantidad de Viajes").apply {
            colors = listOf(
                Color.parseColor("#1E88E5"),
                Color.parseColor("#42A5F5"),
                Color.parseColor("#1565C0"),
                Color.parseColor("#90CAF9"),
                Color.parseColor("#1976D2"),
                Color.parseColor("#64B5F6")
            )
            valueTextColor = Color.WHITE
            valueTextSize = 12f
        }

        val barChart = findViewById<BarChart>(R.id.barChart)
        barChart.apply {
            data = BarData(dataSet)
            description.isEnabled = false
            setBackgroundColor(Color.parseColor("#0D1B2A"))
            xAxis.apply {
                valueFormatter = IndexAxisValueFormatter(nombres)
                position = XAxis.XAxisPosition.BOTTOM
                granularity = 1f
                setDrawGridLines(false)
                textColor = Color.WHITE
                labelRotationAngle = -30f
            }
            axisLeft.apply {
                axisMinimum = 0f
                textColor = Color.WHITE
                gridColor = Color.parseColor("#1E3A5F")
            }
            axisRight.isEnabled = false
            legend.textColor = Color.WHITE
            animateY(1200)
            invalidate()
        }
    }
}