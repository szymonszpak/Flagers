package com.example.flagers.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.flagers.data.FlagColor
import androidx.core.graphics.toColorInt

@Composable
fun PieChartCanvas(
    colors: List<FlagColor>,
    modifier: Modifier = Modifier,
    size: Dp = 250.dp,
    randomizeOrder: Boolean = true
) {
    val hexStringKey = remember(colors) { 
        colors.joinToString { it.hex } 
    }

    val displayColors = remember(hexStringKey) {
        if (randomizeOrder) colors.shuffled() else colors
    }

    val startRotation = remember(hexStringKey) {
        if (randomizeOrder) kotlin.random.Random.nextFloat() * 360f else -90f
    }

    val totalPercentage = remember(colors) {
        colors.sumOf { it.percentage.toDouble() }.toFloat().let { if (it <= 0f) 1f else it }
    }

    Canvas(modifier = modifier.size(size)) {
        var startAngle = startRotation

        displayColors.forEach { flagColor ->
            val weight = flagColor.percentage / totalPercentage
            val sweepAngle = weight * 360f
            val parseColor = try {
                val hexString = if (flagColor.hex.startsWith("#")) flagColor.hex else "#${flagColor.hex}"
                Color(hexString.toColorInt())
            } catch (e: Exception) {
                Color.Gray
            }

            drawArc(
                color = parseColor,
                startAngle = startAngle,
                sweepAngle = sweepAngle,
                useCenter = true
            )
            startAngle += sweepAngle
        }

        drawCircle(
            color = Color.Black,
            style = Stroke(width = 4f)
        )
    }
}
