// SPDX-License-Identifier: FSL-1.1-Apache-2.0

package dev.zepot.cli

import com.github.ajalt.clikt.core.CliktCommand
import com.github.ajalt.clikt.core.main
import com.github.ajalt.clikt.core.subcommands

class RootCommand : CliktCommand(name = "zepot") {
    override fun run() {
        echo("Zepot CLI — Self-hosted app distribution")
    }
}

fun main(args: Array<String>) =
    RootCommand()
        .subcommands(PushCommand())
        .main(args)
