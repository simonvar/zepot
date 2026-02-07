/*
 * SPDX-License-Identifier: FSL-1.1-Apache-2.0
 * Copyright © 2026-present Simon Varivoda (@simonvar)
 */

package dev.zepot.cli

import com.github.ajalt.clikt.core.CliktCommand
import com.github.ajalt.clikt.core.main

class RootCommand : CliktCommand(name = "zepot") {
    override fun run() {
        echo("Zepot CLI — Self-hosted app distribution")
    }
}

fun main(args: Array<String>) = RootCommand().main(args)
