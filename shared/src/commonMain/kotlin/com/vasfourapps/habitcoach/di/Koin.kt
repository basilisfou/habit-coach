package com.vasfourapps.habitcoach.di

import org.koin.core.context.startKoin
import org.koin.core.module.Module
import org.koin.dsl.KoinAppDeclaration

/** Every Koin module in the app. Empty until there is something to inject. */
val appModules: List<Module> = emptyList()

/** Starts Koin. Call once per process; [config] adds platform setup such as the Android context. */
fun initKoin(config: KoinAppDeclaration? = null) {
    startKoin {
        config?.invoke(this)
        modules(appModules)
    }
}
