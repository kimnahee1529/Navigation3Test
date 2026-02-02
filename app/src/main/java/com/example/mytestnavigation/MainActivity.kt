package com.example.mytestnavigation

import CpuOnMain
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.ui.NavDisplay
import kotlinx.coroutines.flow.distinctUntilChanged
import timber.log.Timber


private data object LoginA
private data class LoginB(val id: String)
private data object CpuOnDefault
private data object CpuOnMain
private data object NetworkWaitOnIo
private data object NetworkWaitMain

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
                               onGoLoginB = {
                                   backStack.clear()
                                   backStack.add(LoginB(id="123"))}
                            )
                        }
                        is LoginB -> NavEntry(key) {
                            LoginB(
                                id = key.id,
                                onGoToCpuTest = {
                                    backStack.add(CpuOnDefault)
                                },
                                onGoToNetworkTest = {
                                    backStack.add(NetworkWaitOnIo)
                                }
                            )
                        }
                        is CpuOnDefault -> NavEntry(key) {
                            CpuOnDefault(
                                onGoMainB = {
                                    backStack.add(CpuOnMain)
                                }
                            )
                        }
                        is CpuOnMain -> NavEntry(key) {
                            CpuOnMain(
                                onGoMainA = {
                                    backStack.add(CpuOnDefault)
                                }
                            )
                        }

                        is NetworkWaitOnIo -> NavEntry(key) {
                            NetworkWaitOnIo(
                                onGoNext = {
                                    backStack.add(NetworkWaitMain)
                                }
                            )
                        }

                        is NetworkWaitMain -> NavEntry(key) {
                            NetworkWaitMain(
                                onGoNext = {
                                    backStack.add(NetworkWaitOnIo)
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