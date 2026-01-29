package com.example.mytestnavigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mytestnavigation.ui.theme.MyTestNavigationTheme
import com.example.mytestnavigation.util.TimerOverlay
import com.example.mytestnavigation.util.heavyCpuWork
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import timber.log.Timber
import kotlin.system.measureTimeMillis

@Composable
fun CpuOnDefault(onGoMainB: () -> Unit = {}) {
    val scope = rememberCoroutineScope()
    var isRunning by remember { mutableStateOf(false) }
    var lastMs by remember { mutableLongStateOf(0L) }

    val items = remember { List(2000) { i -> "Item #$i" } }

    Box(
        Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Column(Modifier.fillMaxSize()) {
            Text("Default 스레드에서 연산하는 화면", fontSize = 24.sp)
            Spacer(Modifier.height(8.dp))
            Text("걸린 연산 시간: ${lastMs}ms", fontSize = 20.sp)
            Spacer(Modifier.height(8.dp))
            TimerOverlay()

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = onGoMainB) { Text("화면 이동") }

                Button(
                    enabled = !isRunning,
                    onClick = {
                        isRunning = true
                        scope.launch {
                            val elapsed = measureTimeMillis {
                                withContext(Dispatchers.Default) {
                                    heavyCpuWork(ms = 1500)
                                }
                            }
                            lastMs = elapsed
                            isRunning = false
                            Timber.tag("JankTest").d("MainA(Default) done: ${elapsed}ms")
                        }
                    }
                ) {
                    Text(if (isRunning) "실행중..." else "무거운 연산하기")
                }
            }

            Spacer(Modifier.height(12.dp))

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .background(color = Color.Gray),
                contentPadding = PaddingValues(bottom = 24.dp)
            ) {
                items(items) { label ->
                    Text(
                        text = label,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 20.dp, horizontal = 12.dp)
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CpuOnDefaultPreview() {
    MyTestNavigationTheme {
        CpuOnDefault()
    }
}
