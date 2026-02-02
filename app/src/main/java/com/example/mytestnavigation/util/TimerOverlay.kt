package com.example.mytestnavigation.util

import android.os.SystemClock
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.android.awaitFrame

@Composable
fun TimerOverlay(
    modifier: Modifier = Modifier) {
    val start = remember { SystemClock.elapsedRealtime() }
    var now by remember { mutableLongStateOf(start) }

    LaunchedEffect(Unit) {
        while (true) {
            awaitFrame()
            now = SystemClock.elapsedRealtime()
        }
    }

    val elapsed = now - start
    val sec = elapsed / 1000
    val ms = elapsed % 1000

    Text(
        text = "현재 시간: ${sec}s ${ms}ms",
        fontSize = 20.sp,
        modifier = modifier

    )
}