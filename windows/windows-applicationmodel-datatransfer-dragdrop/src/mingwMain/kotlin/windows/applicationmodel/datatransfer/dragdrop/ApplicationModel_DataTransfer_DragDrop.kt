@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.datatransfer.dragdrop

import kotlinx.cinterop.*
import windows.runtime.*

object DragDropModifiers {
    const val None: Int = 0
    const val Shift: Int = 1
    const val Control: Int = 2
    const val Alt: Int = 4
    const val LeftButton: Int = 8
    const val MiddleButton: Int = 16
    const val RightButton: Int = 32
}

