@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.foundation.metadata

import kotlinx.cinterop.*
import windows.runtime.*

typealias Architecture = Int

const val None: Int = 0

const val X86: Int = 1

const val X64: Int = 2

const val Arm64: Int = 4

const val All: Int = 7

