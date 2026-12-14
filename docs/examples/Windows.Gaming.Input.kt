@file:OptIn(ExperimentalForeignApi::class)

import kotlin.math.roundToInt
import kotlinx.cinterop.ExperimentalForeignApi
import windows.gaming.input.Gamepad
import windows.gaming.input.GamepadButtons
import windows.gaming.input.GamepadReading
import windows.runtime.WindowsException
import windows.win32.system.threading.Sleep

val faceButtons = listOf(GamepadButtons.A to "A", GamepadButtons.B to "B", GamepadButtons.X to "X", GamepadButtons.Y to "Y")

fun main() {
    try {
        val gamepads = connected()
        if (gamepads.isEmpty()) println("no gamepad is connected")
        for (gamepad in gamepads) println(describe(gamepad.getCurrentReading()))
    } catch (e: WindowsException) {
        println("cannot read the gamepads: ${e.message}")
    }
}

fun connected(): List<Gamepad> {
    repeat(10) {
        val gamepads = Gamepad.gamepads ?: return emptyList()
        if (gamepads.size > 0u) return gamepads.filterNotNull()
        Sleep(100u)
    }
    return emptyList()
}

fun describe(reading: GamepadReading): String {
    val held = faceButtons.filter { (bit, _) -> reading.buttons.toInt() and bit != 0 }.map { it.second }
    val triggers = "triggers at ${(reading.leftTrigger * 100).roundToInt()}% and ${(reading.rightTrigger * 100).roundToInt()}%"
    return "a gamepad, $triggers, " + if (held.isEmpty()) "no face button held" else "holding ${held.joinToString()}"
}
