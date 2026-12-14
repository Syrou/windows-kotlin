@file:OptIn(ExperimentalForeignApi::class)

import kotlinx.cinterop.*
import windows.win32.system.power.GetSystemPowerStatus
import windows.win32.system.power.SYSTEM_POWER_STATUS

fun main() = memScoped {
    val power = alloc<SYSTEM_POWER_STATUS>()
    if (GetSystemPowerStatus(power.ptr) == 0) {
        println("cannot read the power status")
        return@memScoped
    }
    val source = when (power.ACLineStatus.toInt()) {
        0 -> "battery"
        1 -> "mains power"
        else -> "an unknown power source"
    }
    val battery = when {
        power.BatteryFlag.toInt() and 128 != 0 -> "no battery"
        power.BatteryLifePercent.toInt() == 255 -> "battery charge unknown"
        else -> "battery at ${power.BatteryLifePercent}%"
    }
    println("running on $source, $battery")
}
