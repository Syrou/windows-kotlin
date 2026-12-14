@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.ui.input.xboxcontroller

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(7)

const val XINPUT_DLL_A: String = "xinput1_4.dll"

const val XINPUT_DLL_W: String = "xinput1_4.dll"

const val XINPUT_DLL: String = "xinput1_4.dll"

const val XUSER_MAX_COUNT: UInt = 0x4u

const val XUSER_INDEX_ANY: UInt = 0xffu

fun XInputGetState(dwUserIndex: UInt, pState: CPointer<*>?): UInt = proc(procs, 0, "xinput1_4.dll", "XInputGetState").toCPointer<CFunction<(Int, Long) -> Int>>()!!(dwUserIndex.toInt(), address(pState)).toUInt()

fun XInputGetState(dwUserIndex: UInt, pState: CValuesRef<*>?): UInt = memScoped { XInputGetState(dwUserIndex, pState?.getPointer(this)) }

fun XInputSetState(dwUserIndex: UInt, pVibration: CPointer<*>?): UInt = proc(procs, 1, "xinput1_4.dll", "XInputSetState").toCPointer<CFunction<(Int, Long) -> Int>>()!!(dwUserIndex.toInt(), address(pVibration)).toUInt()

fun XInputSetState(dwUserIndex: UInt, pVibration: CValuesRef<*>?): UInt = memScoped { XInputSetState(dwUserIndex, pVibration?.getPointer(this)) }

fun XInputGetCapabilities(dwUserIndex: UInt, dwFlags: UInt, pCapabilities: CPointer<*>?): UInt = proc(procs, 2, "xinput1_4.dll", "XInputGetCapabilities").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(dwUserIndex.toInt(), dwFlags.toInt(), address(pCapabilities)).toUInt()

fun XInputGetCapabilities(dwUserIndex: UInt, dwFlags: UInt, pCapabilities: CValuesRef<*>?): UInt = memScoped { XInputGetCapabilities(dwUserIndex, dwFlags, pCapabilities?.getPointer(this)) }

fun XInputEnable(enable: Int): Unit = proc(procs, 3, "xinput1_4.dll", "XInputEnable").toCPointer<CFunction<(Int) -> Unit>>()!!(enable)

fun XInputGetAudioDeviceIds(dwUserIndex: UInt, pRenderDeviceId: CPointer<*>?, pRenderCount: CPointer<*>?, pCaptureDeviceId: CPointer<*>?, pCaptureCount: CPointer<*>?): UInt = proc(procs, 4, "xinput1_4.dll", "XInputGetAudioDeviceIds").toCPointer<CFunction<(Int, Long, Long, Long, Long) -> Int>>()!!(dwUserIndex.toInt(), address(pRenderDeviceId), address(pRenderCount), address(pCaptureDeviceId), address(pCaptureCount)).toUInt()

fun XInputGetAudioDeviceIds(dwUserIndex: UInt, pRenderDeviceId: CValuesRef<*>?, pRenderCount: CValuesRef<*>?, pCaptureDeviceId: CValuesRef<*>?, pCaptureCount: CValuesRef<*>?): UInt = memScoped { XInputGetAudioDeviceIds(dwUserIndex, pRenderDeviceId?.getPointer(this), pRenderCount?.getPointer(this), pCaptureDeviceId?.getPointer(this), pCaptureCount?.getPointer(this)) }

fun XInputGetBatteryInformation(dwUserIndex: UInt, devType: UByte, pBatteryInformation: CPointer<*>?): UInt = proc(procs, 5, "xinput1_4.dll", "XInputGetBatteryInformation").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(dwUserIndex.toInt(), devType.toInt(), address(pBatteryInformation)).toUInt()

fun XInputGetBatteryInformation(dwUserIndex: UInt, devType: UByte, pBatteryInformation: CValuesRef<*>?): UInt = memScoped { XInputGetBatteryInformation(dwUserIndex, devType, pBatteryInformation?.getPointer(this)) }

fun XInputGetKeystroke(dwUserIndex: UInt, dwReserved: UInt, pKeystroke: CPointer<*>?): UInt = proc(procs, 6, "xinput1_4.dll", "XInputGetKeystroke").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(dwUserIndex.toInt(), dwReserved.toInt(), address(pKeystroke)).toUInt()

fun XInputGetKeystroke(dwUserIndex: UInt, dwReserved: UInt, pKeystroke: CValuesRef<*>?): UInt = memScoped { XInputGetKeystroke(dwUserIndex, dwReserved, pKeystroke?.getPointer(this)) }

typealias BATTERY_DEVTYPE = UByte

const val BATTERY_DEVTYPE_GAMEPAD: UByte = 0u

const val BATTERY_DEVTYPE_HEADSET: UByte = 1u

typealias BATTERY_LEVEL = UByte

const val BATTERY_LEVEL_EMPTY: UByte = 0u

const val BATTERY_LEVEL_LOW: UByte = 1u

const val BATTERY_LEVEL_MEDIUM: UByte = 2u

const val BATTERY_LEVEL_FULL: UByte = 3u

typealias BATTERY_TYPE = UByte

const val BATTERY_TYPE_DISCONNECTED: UByte = 0u

const val BATTERY_TYPE_WIRED: UByte = 1u

const val BATTERY_TYPE_ALKALINE: UByte = 2u

const val BATTERY_TYPE_NIMH: UByte = 3u

const val BATTERY_TYPE_UNKNOWN: UByte = 255u

class XINPUT_BATTERY_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    var BatteryType: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var BatteryLevel: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
}

class XINPUT_CAPABILITIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 2)

    var Type: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var SubType: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Flags: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val Gamepad: XINPUT_GAMEPAD get() = memberAt(4L)
    val Vibration: XINPUT_VIBRATION get() = memberAt(16L)
}

typealias XINPUT_CAPABILITIES_FLAGS = UShort

const val XINPUT_CAPS_VOICE_SUPPORTED: UShort = 4u

const val XINPUT_CAPS_FFB_SUPPORTED: UShort = 1u

const val XINPUT_CAPS_WIRELESS: UShort = 2u

const val XINPUT_CAPS_PMD_SUPPORTED: UShort = 8u

const val XINPUT_CAPS_NO_NAVIGATION: UShort = 16u

typealias XINPUT_DEVSUBTYPE = UByte

const val XINPUT_DEVSUBTYPE_GAMEPAD: UByte = 1u

const val XINPUT_DEVSUBTYPE_UNKNOWN: UByte = 0u

const val XINPUT_DEVSUBTYPE_WHEEL: UByte = 2u

const val XINPUT_DEVSUBTYPE_ARCADE_STICK: UByte = 3u

const val XINPUT_DEVSUBTYPE_FLIGHT_STICK: UByte = 4u

const val XINPUT_DEVSUBTYPE_DANCE_PAD: UByte = 5u

const val XINPUT_DEVSUBTYPE_GUITAR: UByte = 6u

const val XINPUT_DEVSUBTYPE_GUITAR_ALTERNATE: UByte = 7u

const val XINPUT_DEVSUBTYPE_DRUM_KIT: UByte = 8u

const val XINPUT_DEVSUBTYPE_GUITAR_BASS: UByte = 11u

const val XINPUT_DEVSUBTYPE_ARCADE_PAD: UByte = 19u

typealias XINPUT_DEVTYPE = UByte

const val XINPUT_DEVTYPE_GAMEPAD: UByte = 1u

typealias XINPUT_FLAG = UInt

const val XINPUT_FLAG_ALL: UInt = 0x0u

const val XINPUT_FLAG_GAMEPAD: UInt = 0x1u

class XINPUT_GAMEPAD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 2)

    var wButtons: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var bLeftTrigger: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var bRightTrigger: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var sThumbLX: Short
        get() = memberAt<ShortVar>(4L).value
        set(value) {
            memberAt<ShortVar>(4L).value = value
        }
    var sThumbLY: Short
        get() = memberAt<ShortVar>(6L).value
        set(value) {
            memberAt<ShortVar>(6L).value = value
        }
    var sThumbRX: Short
        get() = memberAt<ShortVar>(8L).value
        set(value) {
            memberAt<ShortVar>(8L).value = value
        }
    var sThumbRY: Short
        get() = memberAt<ShortVar>(10L).value
        set(value) {
            memberAt<ShortVar>(10L).value = value
        }
}

typealias XINPUT_GAMEPAD_BUTTON_FLAGS = UShort

const val XINPUT_GAMEPAD_DPAD_UP: UShort = 1u

const val XINPUT_GAMEPAD_DPAD_DOWN: UShort = 2u

const val XINPUT_GAMEPAD_DPAD_LEFT: UShort = 4u

const val XINPUT_GAMEPAD_DPAD_RIGHT: UShort = 8u

const val XINPUT_GAMEPAD_START: UShort = 16u

const val XINPUT_GAMEPAD_BACK: UShort = 32u

const val XINPUT_GAMEPAD_LEFT_THUMB: UShort = 64u

const val XINPUT_GAMEPAD_RIGHT_THUMB: UShort = 128u

const val XINPUT_GAMEPAD_LEFT_SHOULDER: UShort = 256u

const val XINPUT_GAMEPAD_RIGHT_SHOULDER: UShort = 512u

const val XINPUT_GAMEPAD_A: UShort = 4096u

const val XINPUT_GAMEPAD_B: UShort = 8192u

const val XINPUT_GAMEPAD_X: UShort = 16384u

const val XINPUT_GAMEPAD_Y: UShort = 32768u

const val XINPUT_GAMEPAD_LEFT_THUMB_DEADZONE: UShort = 7849u

const val XINPUT_GAMEPAD_RIGHT_THUMB_DEADZONE: UShort = 8689u

const val XINPUT_GAMEPAD_TRIGGER_THRESHOLD: UShort = 30u

class XINPUT_KEYSTROKE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 2)

    var VirtualKey: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Unicode: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Flags: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var UserIndex: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var HidCode: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
}

typealias XINPUT_KEYSTROKE_FLAGS = UShort

const val XINPUT_KEYSTROKE_KEYDOWN: UShort = 1u

const val XINPUT_KEYSTROKE_KEYUP: UShort = 2u

const val XINPUT_KEYSTROKE_REPEAT: UShort = 4u

class XINPUT_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var dwPacketNumber: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Gamepad: XINPUT_GAMEPAD get() = memberAt(4L)
}

class XINPUT_VIBRATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var wLeftMotorSpeed: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wRightMotorSpeed: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

typealias XINPUT_VIRTUAL_KEY = UShort

const val VK_PAD_A: UShort = 22528u

const val VK_PAD_B: UShort = 22529u

const val VK_PAD_X: UShort = 22530u

const val VK_PAD_Y: UShort = 22531u

const val VK_PAD_RSHOULDER: UShort = 22532u

const val VK_PAD_LSHOULDER: UShort = 22533u

const val VK_PAD_LTRIGGER: UShort = 22534u

const val VK_PAD_RTRIGGER: UShort = 22535u

const val VK_PAD_DPAD_UP: UShort = 22544u

const val VK_PAD_DPAD_DOWN: UShort = 22545u

const val VK_PAD_DPAD_LEFT: UShort = 22546u

const val VK_PAD_DPAD_RIGHT: UShort = 22547u

const val VK_PAD_START: UShort = 22548u

const val VK_PAD_BACK: UShort = 22549u

const val VK_PAD_LTHUMB_PRESS: UShort = 22550u

const val VK_PAD_RTHUMB_PRESS: UShort = 22551u

const val VK_PAD_LTHUMB_UP: UShort = 22560u

const val VK_PAD_LTHUMB_DOWN: UShort = 22561u

const val VK_PAD_LTHUMB_RIGHT: UShort = 22562u

const val VK_PAD_LTHUMB_LEFT: UShort = 22563u

const val VK_PAD_LTHUMB_UPLEFT: UShort = 22564u

const val VK_PAD_LTHUMB_UPRIGHT: UShort = 22565u

const val VK_PAD_LTHUMB_DOWNRIGHT: UShort = 22566u

const val VK_PAD_LTHUMB_DOWNLEFT: UShort = 22567u

const val VK_PAD_RTHUMB_UP: UShort = 22576u

const val VK_PAD_RTHUMB_DOWN: UShort = 22577u

const val VK_PAD_RTHUMB_RIGHT: UShort = 22578u

const val VK_PAD_RTHUMB_LEFT: UShort = 22579u

const val VK_PAD_RTHUMB_UPLEFT: UShort = 22580u

const val VK_PAD_RTHUMB_UPRIGHT: UShort = 22581u

const val VK_PAD_RTHUMB_DOWNRIGHT: UShort = 22582u

const val VK_PAD_RTHUMB_DOWNLEFT: UShort = 22583u

