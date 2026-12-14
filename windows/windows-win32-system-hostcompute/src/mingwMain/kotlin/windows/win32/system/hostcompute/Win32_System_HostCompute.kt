@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.hostcompute

import kotlinx.cinterop.*
import windows.runtime.*

typealias HCS_CALLBACK = COpaquePointer?

