@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.xaml.automation.text

import kotlinx.cinterop.*
import windows.runtime.*

object TextPatternRangeEndpoint {
    const val Start: Int = 0
    const val End: Int = 1
}

object TextUnit {
    const val Character: Int = 0
    const val Format: Int = 1
    const val Word: Int = 2
    const val Line: Int = 3
    const val Paragraph: Int = 4
    const val Page: Int = 5
    const val Document: Int = 6
}

