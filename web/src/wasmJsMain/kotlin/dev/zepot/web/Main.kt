package dev.zepot.web

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.ComposeViewport
import dev.zepot.core.ui.theme.ZepotTheme

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    ComposeViewport {
        ZepotTheme {
            WebApp()
        }
    }
}
