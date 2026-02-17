package com.example.windows

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform