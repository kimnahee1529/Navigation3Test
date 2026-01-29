package com.example.mytestnavigation.util

import android.os.SystemClock

fun heavyCpuWork(ms: Long): Long {
    val end = SystemClock.elapsedRealtime() + ms
    var acc = 0L
    var i = 0
    while (SystemClock.elapsedRealtime() < end) {
        // CPU 태우기
        acc = acc * 31 + i
        if ((acc and 1023L) == 0L) acc = acc xor (acc shl 1)
        i++
    }
    return acc
}