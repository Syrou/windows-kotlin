@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.graphics.hlsl

import kotlinx.cinterop.*
import windows.runtime.*

const val D3DCOMPILE_OPTIMIZATION_LEVEL2: UInt = 0xc000u

const val D3D_COMPILE_STANDARD_FILE_INCLUDE: UInt = 0x1u

