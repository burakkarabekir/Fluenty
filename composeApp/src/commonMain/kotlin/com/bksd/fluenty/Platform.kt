package com.bksd.fluenty

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform