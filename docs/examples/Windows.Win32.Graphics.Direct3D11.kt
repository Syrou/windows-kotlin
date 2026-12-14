@file:OptIn(ExperimentalForeignApi::class)

import kotlinx.cinterop.*
import windows.win32.graphics.direct3d.D3D_DRIVER_TYPE_HARDWARE
import windows.win32.graphics.direct3d.D3D_DRIVER_TYPE_WARP
import windows.win32.graphics.direct3d.D3D_FEATURE_LEVEL_10_0
import windows.win32.graphics.direct3d.D3D_FEATURE_LEVEL_11_0
import windows.win32.graphics.direct3d.D3D_FEATURE_LEVEL_11_1
import windows.win32.graphics.direct3d.D3D_FEATURE_LEVEL_12_0
import windows.win32.graphics.direct3d.D3D_FEATURE_LEVEL_12_1
import windows.win32.graphics.direct3d11.D3D11CreateDevice
import windows.win32.graphics.direct3d11.D3D11_SDK_VERSION
import windows.win32.graphics.direct3d11.ID3D11Device

val drivers = listOf(D3D_DRIVER_TYPE_HARDWARE to "the graphics card", D3D_DRIVER_TYPE_WARP to "the WARP software renderer")

val levels = intArrayOf(D3D_FEATURE_LEVEL_12_1, D3D_FEATURE_LEVEL_12_0, D3D_FEATURE_LEVEL_11_1, D3D_FEATURE_LEVEL_11_0, D3D_FEATURE_LEVEL_10_0)

fun main() {
    for ((driver, name) in drivers) {
        val level = featureLevel(driver) ?: continue
        println("$name runs Direct3D 11 at feature level $level")
        return
    }
    println("no Direct3D 11 device can be made here")
}

fun featureLevel(driver: Int): String? = memScoped {
    val device = alloc<COpaquePointerVar>()
    val level = alloc<IntVar>()
    if (D3D11CreateDevice(null, driver, null, 0u, levels.toCValues(), levels.size.toUInt(), D3D11_SDK_VERSION, device.ptr, level.ptr, null) < 0) return null
    ID3D11Device(device.value!!).release()
    "${level.value shr 12}.${level.value shr 8 and 0xf}"
}
