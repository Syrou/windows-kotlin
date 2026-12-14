@file:OptIn(ExperimentalForeignApi::class)

import kotlinx.cinterop.*
import windows.win32.ui.input.xboxcontroller.*

val levels = listOf("empty", "low", "half full", "full")

fun main() = memScoped {
    val state = alloc<XINPUT_STATE>()
    val battery = alloc<XINPUT_BATTERY_INFORMATION>()
    var connected = 0
    for (slot in 0u until XUSER_MAX_COUNT) {
        if (XInputGetState(slot, state.ptr) != 0u) continue
        connected++
        val power = when {
            XInputGetBatteryInformation(slot, BATTERY_DEVTYPE_GAMEPAD, battery.ptr) != 0u -> "power unknown"
            battery.BatteryType == BATTERY_TYPE_WIRED -> "wired"
            battery.BatteryType == BATTERY_TYPE_UNKNOWN -> "battery level unknown"
            else -> "battery ${levels[battery.BatteryLevel.toInt()]}"
        }
        val start = state.Gamepad.wButtons and XINPUT_GAMEPAD_START != 0.toUShort()
        println("controller ${slot + 1u}: $power" + if (start) ", start held" else "")
    }
    if (connected == 0) println("no controllers connected")
}
