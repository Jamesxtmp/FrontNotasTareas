package com.example.biometricos8b.componentes

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun SimpleChart(tareasCount: Int, notasCount: Int) {
    val tCount = tareasCount.toFloat()
    val nCount = notasCount.toFloat()

    val colorTareas = MaterialTheme.colorScheme.primary
    val colorNotas = MaterialTheme.colorScheme.secondary

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Resumen de Registros", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))

        Canvas(
            modifier = Modifier
                .size(200.dp)
        ) {
            val canvasWidth = size.width
            val canvasHeight = size.height
            val barWidth = 60.dp.toPx()
            val spacing = 40.dp.toPx()

            val maxVal = if (tCount > nCount) (tCount + 1) else (nCount + 1)
            val unitHeight = if (maxVal > 0) canvasHeight / maxVal else 0f
            
            // Tareas Bar
            val tareaBarHeight = tCount * unitHeight
            drawRect(
                color = colorTareas,
                topLeft = Offset(canvasWidth / 2 - barWidth - spacing / 2, canvasHeight - tareaBarHeight),
                size = Size(barWidth, tareaBarHeight)
            )

            // Notas Bar
            val notaBarHeight = nCount * unitHeight
            drawRect(
                color = colorNotas,
                topLeft = Offset(canvasWidth / 2 + spacing / 2, canvasHeight - notaBarHeight),
                size = Size(barWidth, notaBarHeight)
            )
            
            // Base Line
            drawLine(
                color = Color.Gray,
                start = Offset(0f, canvasHeight),
                end = Offset(canvasWidth, canvasHeight),
                strokeWidth = 2.dp.toPx()
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
            LegendItem(color = colorTareas, label = "Tareas ($tareasCount)")
            LegendItem(color = colorNotas, label = "Notas ($notasCount)")
        }
    }
}

@Composable
fun LegendItem(color: Color, label: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Canvas(modifier = Modifier.size(12.dp)) {
            drawCircle(color = color)
        }
        Spacer(modifier = Modifier.width(4.dp))
        Text(text = label, style = MaterialTheme.typography.bodySmall)
    }
}
