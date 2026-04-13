package com.fatec.finance_system

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "finance_system",
    ) {
        App()
    }
}