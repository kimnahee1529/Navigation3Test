package com.example.mytestnavigation

import android.app.Application
import timber.log.Timber

class MyTestNavigation: Application() {
    override fun onCreate() {
        super.onCreate()
        // 레시피/테스트라면 debug 체크 없이 심어도 OK
        Timber.plant(Timber.DebugTree())
    }
}