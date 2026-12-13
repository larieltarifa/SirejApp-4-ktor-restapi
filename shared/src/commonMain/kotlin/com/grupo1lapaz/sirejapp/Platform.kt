package com.grupo1lapaz.sirejapp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
