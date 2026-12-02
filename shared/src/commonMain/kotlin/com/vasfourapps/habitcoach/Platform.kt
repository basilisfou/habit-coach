package com.vasfourapps.habitcoach

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform