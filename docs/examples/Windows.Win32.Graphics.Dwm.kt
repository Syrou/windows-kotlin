@file:OptIn(ExperimentalForeignApi::class)

import kotlinx.cinterop.*
import windows.win32.graphics.dwm.DwmGetColorizationColor

fun main() {
    println(frameColour() ?: "the desktop has no accent colour to read")
}

fun frameColour(): String? = memScoped {
    val color = alloc<UIntVar>()
    val opaque = alloc<IntVar>()
    if (DwmGetColorizationColor(color.ptr, opaque.ptr) < 0) return null
    val rgb = (color.value and 0xffffffu).toString(16).padStart(6, '0')
    val alpha = (color.value shr 24).toInt() * 100 / 255
    val blend = if (opaque.value != 0) "opaque" else "translucent"
    "window frames are #$rgb at $alpha% alpha, drawn $blend"
}
