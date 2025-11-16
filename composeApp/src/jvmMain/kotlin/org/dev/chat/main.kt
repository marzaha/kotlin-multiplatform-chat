package org.dev.chat

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.WindowPosition
import androidx.compose.ui.window.WindowState
import androidx.compose.ui.window.application
import org.dev.chat.preferences.AppPreferences
import org.dev.chat.preferences.appPreferences
import kotlinx.coroutines.flow.first

fun main() = application {
    AppPreferences.init()
    val state = remember { mutableStateOf(WindowState()) }
    Window(
        title = "kotlin_multiplatform_chat",
        icon = painterResource("logo.ico"),
        resizable = false,
        state = state.value,
        onCloseRequest = { exitApplication() }
    ) {
        val loginState = remember { mutableStateOf(false) }
        LaunchedEffect(loginState) {
            loginState.value = appPreferences.getLoginState().first()
        }
        if (loginState.value) {
            state.value.size = DpSize(1000.dp, 800.dp)
            state.value.position = WindowPosition(Alignment.Center)
            DesktopMainNav(loginState)
        } else {
            state.value.size = DpSize(600.dp, 600.dp)
            state.value.position = WindowPosition(Alignment.Center)
            LoginScreen(loginState)
        }
    }
}