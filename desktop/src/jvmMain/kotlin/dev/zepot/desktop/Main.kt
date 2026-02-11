// SPDX-License-Identifier: FSL-1.1-Apache-2.0

package dev.zepot.desktop

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import dev.zepot.core.ui.theme.ZepotTheme

fun main() =
    application {
        Window(
            onCloseRequest = ::exitApplication,
            title = "Zepot",
        ) {
            ZepotTheme {
                DesktopApp()
            }
        }
    }

@Composable
fun DesktopApp(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize().safeContentPadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text("Zepot Desktop", style = MaterialTheme.typography.headlineMedium)
    }
}
