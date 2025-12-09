package org.wickedcoder.mymood

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.ComposeViewport
import kotlinx.browser.document

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    // This tells Kotlin to find the <canvas> or <div> with id "ComposeTarget"
    // and draw the App() inside it.
    ComposeViewport(viewportContainerId = "ComposeTarget") {
        App()
    }
}

