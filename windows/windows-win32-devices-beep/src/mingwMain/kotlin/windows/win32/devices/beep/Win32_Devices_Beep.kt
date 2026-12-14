@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.devices.beep

import kotlinx.cinterop.*
import windows.runtime.*

const val DD_BEEP_DEVICE_NAME: String = "\\Device\\Beep"

const val DD_BEEP_DEVICE_NAME_U: String = "\\Device\\Beep"

const val IOCTL_BEEP_SET: UInt = 0x10000u

const val BEEP_FREQUENCY_MINIMUM: UInt = 0x25u

const val BEEP_FREQUENCY_MAXIMUM: UInt = 0x7fffu

class BEEP_SET_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Frequency: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Duration: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

