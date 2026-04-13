package com.fatec.finance_system

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform