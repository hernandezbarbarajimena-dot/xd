package com.ejemplo.divertido

import android.service.dreams.DreamService
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlin.math.roundToInt

class ReboteDreamService : DreamService() {
    override fun onAttachedToWindow() {
        super.onAttachedToWindow()
        isInteractive = false
        isFullscreen = true

        setContentView(
            ComposeView(this).apply {
                setContent {
                    PantallaRebote()
                }
            }
        )
    }
}

@Composable
private fun PantallaDobleRebote() {
    val colores = listOf(Color.Cyan, Color.Yellow, Color.Magenta, Color.Green, Color.White)

    // Texto 1
    var x1 by remember { mutableFloatStateOf(100f) }
    var y1 by remember { mutableFloatStateOf(120f) }
    var vx1 by remember { mutableFloatStateOf(8f) }
    var vy1 by remember { mutableFloatStateOf(6f) }
    var c1 by remember { mutableIntStateOf(0) }

    // Texto 2
    var x2 by remember { mutableFloatStateOf(600f) }
    var y2 by remember { mutableFloatStateOf(400f) }
    var vx2 by remember { mutableFloatStateOf(-7f) }
    var vy2 by remember { mutableFloatStateOf(5f) }
    var c2 by remember { mutableIntStateOf(2) }

    LaunchedEffect(Unit) {
        while (true) {
            delay(16L)

            x1 += vx1; y1 += vy1
            if (x1 < 0f || x1 > 1500f) { vx1 = -vx1; x1 = x1.coerceIn(0f, 1500f); c1 = (c1 + 1) % colores.size }
            if (y1 < 0f || y1 > 900f)  { vy1 = -vy1; y1 = y1.coerceIn(0f, 900f);  c1 = (c1 + 1) % colores.size }

            x2 += vx2; y2 += vy2
            if (x2 < 0f || x2 > 1500f) { vx2 = -vx2; x2 = x2.coerceIn(0f, 1500f); c2 = (c2 + 1) % colores.size }
            if (y2 < 0f || y2 > 900f)  { vy2 = -vy2; y2 = y2.coerceIn(0f, 900f);  c2 = (c2 + 1) % colores.size }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        Text(
            text = "HTML1",
            color = colores[c1],
            fontSize = 36.sp,
            modifier = Modifier
                .offset { IntOffset(x1.roundToInt(), y1.roundToInt()) }
                .padding(16.dp)
        )
        Text(
            text = "CSS2",
            color = colores[c2],
            fontSize = 36.sp,
            modifier = Modifier
                .offset { IntOffset(x2.roundToInt(), y2.roundToInt()) }
                .padding(16.dp)
        )
    }
}