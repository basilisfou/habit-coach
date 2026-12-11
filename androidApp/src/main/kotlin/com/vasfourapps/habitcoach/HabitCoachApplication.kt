package com.vasfourapps.habitcoach

import android.app.Application
import com.vasfourapps.habitcoach.di.initKoin
import org.koin.android.ext.koin.androidContext

class HabitCoachApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin { androidContext(this@HabitCoachApplication) }
    }
}
