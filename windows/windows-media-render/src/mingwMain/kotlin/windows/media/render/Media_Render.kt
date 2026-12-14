@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.media.render

import kotlinx.cinterop.*
import windows.runtime.*

object AudioRenderCategory {
    const val Other: Int = 0
    const val ForegroundOnlyMedia: Int = 1
    const val BackgroundCapableMedia: Int = 2
    const val Communications: Int = 3
    const val Alerts: Int = 4
    const val SoundEffects: Int = 5
    const val GameEffects: Int = 6
    const val GameMedia: Int = 7
    const val GameChat: Int = 8
    const val Speech: Int = 9
    const val Movie: Int = 10
    const val Media: Int = 11
}

