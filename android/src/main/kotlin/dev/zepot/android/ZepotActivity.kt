/*
 * SPDX-License-Identifier: FSL-1.1-Apache-2.0
 * Copyright © 2026-present Simon Varivoda (@simonvar)
 */

package dev.zepot.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import dev.zepot.core.ui.theme.ZepotTheme

class ZepotActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContent {
            ZepotTheme {
                App()
            }
        }
    }
}

@Composable
private fun App() {
    Column(
        modifier = Modifier.fillMaxSize().safeContentPadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text("Zepot Android", style = MaterialTheme.typography.headlineMedium)
    }
}

@Preview
@Composable
private fun AppAndroidPreview() {
    ZepotTheme {
        App()
    }
}
