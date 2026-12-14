@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.devices.pwm

import kotlinx.cinterop.*
import windows.runtime.*

val GUID_DEVINTERFACE_PWM_CONTROLLER: CValue<GUID> get() = guidOf(0x60824b4cu, 0xeed1u, 0x4c9cu, 0xb49c1b961461a819uL)

const val GUID_DEVINTERFACE_PWM_CONTROLLER_WSZ: String = "{60824B4C-EED1-4C9C-B49C-1B961461A819}"

const val IOCTL_PWM_CONTROLLER_GET_INFO: UInt = 0x40000u

const val IOCTL_PWM_CONTROLLER_GET_ACTUAL_PERIOD: UInt = 0x40004u

const val IOCTL_PWM_CONTROLLER_SET_DESIRED_PERIOD: UInt = 0x48008u

const val IOCTL_PWM_PIN_GET_ACTIVE_DUTY_CYCLE_PERCENTAGE: UInt = 0x40190u

const val IOCTL_PWM_PIN_SET_ACTIVE_DUTY_CYCLE_PERCENTAGE: UInt = 0x48194u

const val IOCTL_PWM_PIN_GET_POLARITY: UInt = 0x40198u

const val IOCTL_PWM_PIN_SET_POLARITY: UInt = 0x4819cu

const val IOCTL_PWM_PIN_START: UInt = 0x481a3u

const val IOCTL_PWM_PIN_STOP: UInt = 0x481a7u

const val IOCTL_PWM_PIN_IS_STARTED: UInt = 0x401a8u

const val PWM_IOCTL_ID_CONTROLLER_GET_INFO: Int = 0

const val PWM_IOCTL_ID_CONTROLLER_GET_ACTUAL_PERIOD: Int = 1

const val PWM_IOCTL_ID_CONTROLLER_SET_DESIRED_PERIOD: Int = 2

const val PWM_IOCTL_ID_PIN_GET_ACTIVE_DUTY_CYCLE_PERCENTAGE: Int = 100

const val PWM_IOCTL_ID_PIN_SET_ACTIVE_DUTY_CYCLE_PERCENTAGE: Int = 101

const val PWM_IOCTL_ID_PIN_GET_POLARITY: Int = 102

const val PWM_IOCTL_ID_PIN_SET_POLARITY: Int = 103

const val PWM_IOCTL_ID_PIN_START: Int = 104

const val PWM_IOCTL_ID_PIN_STOP: Int = 105

const val PWM_IOCTL_ID_PIN_IS_STARTED: Int = 106

class PWM_CONTROLLER_GET_ACTUAL_PERIOD_OUTPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var ActualPeriod: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class PWM_CONTROLLER_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var Size: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var PinCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var MinimumPeriod: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var MaximumPeriod: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
}

class PWM_CONTROLLER_SET_DESIRED_PERIOD_INPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var DesiredPeriod: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class PWM_CONTROLLER_SET_DESIRED_PERIOD_OUTPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var ActualPeriod: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class PWM_PIN_GET_ACTIVE_DUTY_CYCLE_PERCENTAGE_OUTPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var Percentage: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class PWM_PIN_GET_POLARITY_OUTPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var Polarity: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class PWM_PIN_IS_STARTED_OUTPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    var IsStarted: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

class PWM_PIN_SET_ACTIVE_DUTY_CYCLE_PERCENTAGE_INPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var Percentage: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class PWM_PIN_SET_POLARITY_INPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var Polarity: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

typealias PWM_POLARITY = Int

const val PWM_ACTIVE_HIGH: Int = 0

const val PWM_ACTIVE_LOW: Int = 1

