package com.example.mytestnavigation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.ui.NavDisplay
import com.example.mytestnavigation.ui.theme.MyTestNavigationTheme
import kotlinx.coroutines.flow.distinctUntilChanged
import timber.log.Timber


private data object LoginA
private data class LoginB(val id: String)
private data object MainA
private data object MainB

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        setEdgeToEdgeConfig()
        super.onCreate(savedInstanceState)
        setContent {
            val backStack = remember { mutableStateListOf<Any>(LoginA) }

            // backStack 변화 로그 (네가 원하던 “쌓이는 화면 확인”)
            LaunchedEffect(Unit) {
                snapshotFlow { backStack.toList() }
                    .distinctUntilChanged()
                    .collect { list ->
                        Timber.tag("Nav3").d("backStack=$list")
                    }
            }

            NavDisplay(
                modifier = Modifier.safeDrawingPadding(),
                backStack = backStack,
                onBack = {
                    // 루트 보호 (A에서 더 못 빠지게)
                    if (backStack.size > 1) backStack.removeLastOrNull()
                },
                entryProvider = { key ->
                    when (key) {
                        is LoginA -> NavEntry(key) {
                            LoginA(
                               onGoLoginB = { backStack.add(LoginB(id="123"))}
                            )
                        }
                        is LoginB -> NavEntry(key) {
                            LoginB(
                                id = key.id,
                                onGoMainA = {
                                    backStack.clear()
                                    backStack.add(MainA)
                                }
                            )
                        }
                        is MainA -> NavEntry(key) {
                            MainA(
                                onGoMainB = {
                                    backStack.add(MainB)
                                }
                            )
                        }
                        is MainB -> NavEntry(key) {
                            MainB(
                                onGoMainA = {
                                    backStack.clear()
                                    backStack.add(MainA)
                                }
                            )
                        }

                        else -> error("Unknown route: $key")
                    }
                }
            )
        }
    }
}