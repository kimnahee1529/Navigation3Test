package com.example.mytestnavigation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.mytestnavigation.ui.theme.MyTestNavigationTheme

@Composable
fun LoginB(id: String, onGoToCpuTest: () -> Unit = {}, onGoToNetworkTest: () -> Unit = {}) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize(),
        verticalArrangement = Arrangement.Center,
    ) {
        Text("LoginB", fontSize = 20.sp)
        Text("id=$id", fontSize = 16.sp)
        Button(onClick = onGoToCpuTest) {
            Text("CPU 연산 테스트")
        }
        Button(onClick = onGoToNetworkTest) {
            Text("네트워크 테스트")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LoginBPreview() {
    MyTestNavigationTheme {
        LoginB(id = "123")
    }
}