@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.ui.input

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(10)

fun GetRawInputData(hRawInput: CPointer<*>?, uiCommand: UInt, pData: CPointer<*>?, pcbSize: CPointer<*>?, cbSizeHeader: UInt): UInt = proc(procs, 0, "USER32.dll", "GetRawInputData").toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Int>>()!!(address(hRawInput), uiCommand.toInt(), address(pData), address(pcbSize), cbSizeHeader.toInt()).toUInt()

fun GetRawInputData(hRawInput: CValuesRef<*>?, uiCommand: UInt, pData: CValuesRef<*>?, pcbSize: CValuesRef<*>?, cbSizeHeader: UInt): UInt = memScoped { GetRawInputData(hRawInput?.getPointer(this), uiCommand, pData?.getPointer(this), pcbSize?.getPointer(this), cbSizeHeader) }

fun GetRawInputDeviceInfoA(hDevice: CPointer<*>?, uiCommand: UInt, pData: CPointer<*>?, pcbSize: CPointer<*>?): UInt = proc(procs, 1, "USER32.dll", "GetRawInputDeviceInfoA").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hDevice), uiCommand.toInt(), address(pData), address(pcbSize)).toUInt()

fun GetRawInputDeviceInfoA(hDevice: CValuesRef<*>?, uiCommand: UInt, pData: CValuesRef<*>?, pcbSize: CValuesRef<*>?): UInt = memScoped { GetRawInputDeviceInfoA(hDevice?.getPointer(this), uiCommand, pData?.getPointer(this), pcbSize?.getPointer(this)) }

fun GetRawInputDeviceInfoW(hDevice: CPointer<*>?, uiCommand: UInt, pData: CPointer<*>?, pcbSize: CPointer<*>?): UInt = proc(procs, 2, "USER32.dll", "GetRawInputDeviceInfoW").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hDevice), uiCommand.toInt(), address(pData), address(pcbSize)).toUInt()

fun GetRawInputDeviceInfoW(hDevice: CValuesRef<*>?, uiCommand: UInt, pData: CValuesRef<*>?, pcbSize: CValuesRef<*>?): UInt = memScoped { GetRawInputDeviceInfoW(hDevice?.getPointer(this), uiCommand, pData?.getPointer(this), pcbSize?.getPointer(this)) }

fun GetRawInputBuffer(pData: CPointer<*>?, pcbSize: CPointer<*>?, cbSizeHeader: UInt): UInt = proc(procs, 3, "USER32.dll", "GetRawInputBuffer").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pData), address(pcbSize), cbSizeHeader.toInt()).toUInt()

fun GetRawInputBuffer(pData: CValuesRef<*>?, pcbSize: CValuesRef<*>?, cbSizeHeader: UInt): UInt = memScoped { GetRawInputBuffer(pData?.getPointer(this), pcbSize?.getPointer(this), cbSizeHeader) }

fun RegisterRawInputDevices(pRawInputDevices: CPointer<*>?, uiNumDevices: UInt, cbSize: UInt): Int = proc(procs, 4, "USER32.dll", "RegisterRawInputDevices").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(pRawInputDevices), uiNumDevices.toInt(), cbSize.toInt())

fun RegisterRawInputDevices(pRawInputDevices: CValuesRef<*>?, uiNumDevices: UInt, cbSize: UInt): Int = memScoped { RegisterRawInputDevices(pRawInputDevices?.getPointer(this), uiNumDevices, cbSize) }

fun GetRegisteredRawInputDevices(pRawInputDevices: CPointer<*>?, puiNumDevices: CPointer<*>?, cbSize: UInt): UInt = proc(procs, 5, "USER32.dll", "GetRegisteredRawInputDevices").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pRawInputDevices), address(puiNumDevices), cbSize.toInt()).toUInt()

fun GetRegisteredRawInputDevices(pRawInputDevices: CValuesRef<*>?, puiNumDevices: CValuesRef<*>?, cbSize: UInt): UInt = memScoped { GetRegisteredRawInputDevices(pRawInputDevices?.getPointer(this), puiNumDevices?.getPointer(this), cbSize) }

fun GetRawInputDeviceList(pRawInputDeviceList: CPointer<*>?, puiNumDevices: CPointer<*>?, cbSize: UInt): UInt = proc(procs, 6, "USER32.dll", "GetRawInputDeviceList").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pRawInputDeviceList), address(puiNumDevices), cbSize.toInt()).toUInt()

fun GetRawInputDeviceList(pRawInputDeviceList: CValuesRef<*>?, puiNumDevices: CValuesRef<*>?, cbSize: UInt): UInt = memScoped { GetRawInputDeviceList(pRawInputDeviceList?.getPointer(this), puiNumDevices?.getPointer(this), cbSize) }

fun DefRawInputProc(paRawInput: CPointer<*>?, nInput: Int, cbSizeHeader: UInt): Long = proc(procs, 7, "USER32.dll", "DefRawInputProc").toCPointer<CFunction<(Long, Int, Int) -> Long>>()!!(address(paRawInput), nInput, cbSizeHeader.toInt())

fun DefRawInputProc(paRawInput: CValuesRef<*>?, nInput: Int, cbSizeHeader: UInt): Long = memScoped { DefRawInputProc(paRawInput?.getPointer(this), nInput, cbSizeHeader) }

fun GetCurrentInputMessageSource(inputMessageSource: CPointer<*>?): Int = proc(procs, 8, "USER32.dll", "GetCurrentInputMessageSource").toCPointer<CFunction<(Long) -> Int>>()!!(address(inputMessageSource))

fun GetCurrentInputMessageSource(inputMessageSource: CValuesRef<*>?): Int = memScoped { GetCurrentInputMessageSource(inputMessageSource?.getPointer(this)) }

fun GetCIMSSM(inputMessageSource: CPointer<*>?): Int = proc(procs, 9, "USER32.dll", "GetCIMSSM").toCPointer<CFunction<(Long) -> Int>>()!!(address(inputMessageSource))

fun GetCIMSSM(inputMessageSource: CValuesRef<*>?): Int = memScoped { GetCIMSSM(inputMessageSource?.getPointer(this)) }

typealias HRAWINPUT = COpaquePointer?

typealias INPUT_MESSAGE_DEVICE_TYPE = Int

const val IMDT_UNAVAILABLE: Int = 0

const val IMDT_KEYBOARD: Int = 1

const val IMDT_MOUSE: Int = 2

const val IMDT_TOUCH: Int = 4

const val IMDT_PEN: Int = 8

const val IMDT_TOUCHPAD: Int = 16

typealias INPUT_MESSAGE_ORIGIN_ID = Int

const val IMO_UNAVAILABLE: Int = 0

const val IMO_HARDWARE: Int = 1

const val IMO_INJECTED: Int = 2

const val IMO_SYSTEM: Int = 4

class INPUT_MESSAGE_SOURCE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var deviceType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var originId: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

typealias MOUSE_STATE = UShort

const val MOUSE_MOVE_RELATIVE: UShort = 0u

const val MOUSE_MOVE_ABSOLUTE: UShort = 1u

const val MOUSE_VIRTUAL_DESKTOP: UShort = 2u

const val MOUSE_ATTRIBUTES_CHANGED: UShort = 4u

const val MOUSE_MOVE_NOCOALESCE: UShort = 8u

class RAWHID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var dwSizeHid: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val bRawData: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

class RAWINPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    class _data_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(24, 4)

        val mouse: RAWMOUSE get() = memberAt(0L)
        val keyboard: RAWKEYBOARD get() = memberAt(0L)
        val hid: RAWHID get() = memberAt(0L)
    }

    val header: RAWINPUTHEADER get() = memberAt(0L)
    val data: _data_e__Union get() = memberAt(24L)
}

class RAWINPUTDEVICE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var usUsagePage: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var usUsage: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hwndTarget: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class RAWINPUTDEVICELIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var hDevice: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwType: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias RAWINPUTDEVICE_FLAGS = UInt

const val RIDEV_REMOVE: UInt = 0x1u

const val RIDEV_EXCLUDE: UInt = 0x10u

const val RIDEV_PAGEONLY: UInt = 0x20u

const val RIDEV_NOLEGACY: UInt = 0x30u

const val RIDEV_INPUTSINK: UInt = 0x100u

const val RIDEV_CAPTUREMOUSE: UInt = 0x200u

const val RIDEV_NOHOTKEYS: UInt = 0x200u

const val RIDEV_APPKEYS: UInt = 0x400u

const val RIDEV_EXINPUTSINK: UInt = 0x1000u

const val RIDEV_DEVNOTIFY: UInt = 0x2000u

class RAWINPUTHEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var dwType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hDevice: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var wParam: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
}

class RAWKEYBOARD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var MakeCode: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Flags: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Reserved: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var VKey: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var Message: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ExtraInformation: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class RAWMOUSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 2)

            var usButtonFlags: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
            var usButtonData: UShort
                get() = memberAt<UShortVar>(2L).value
                set(value) {
                    memberAt<UShortVar>(2L).value = value
                }
        }

        var ulButtons: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    var usFlags: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(4L)
    var ulRawButtons: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var lLastX: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var lLastY: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var ulExtraInformation: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

typealias RAW_INPUT_DATA_COMMAND_FLAGS = UInt

const val RID_HEADER: UInt = 0x10000005u

const val RID_INPUT: UInt = 0x10000003u

typealias RAW_INPUT_DEVICE_INFO_COMMAND = UInt

const val RIDI_PREPARSEDDATA: UInt = 0x20000005u

const val RIDI_DEVICENAME: UInt = 0x20000007u

const val RIDI_DEVICEINFO: UInt = 0x2000000bu

class RID_DEVICE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(24, 4)

        val mouse: RID_DEVICE_INFO_MOUSE get() = memberAt(0L)
        val keyboard: RID_DEVICE_INFO_KEYBOARD get() = memberAt(0L)
        val hid: RID_DEVICE_INFO_HID get() = memberAt(0L)
    }

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

class RID_DEVICE_INFO_HID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var dwVendorId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwProductId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwVersionNumber: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var usUsagePage: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var usUsage: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
}

class RID_DEVICE_INFO_KEYBOARD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var dwType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwSubType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwKeyboardMode: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwNumberOfFunctionKeys: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwNumberOfIndicators: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwNumberOfKeysTotal: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class RID_DEVICE_INFO_MOUSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var dwId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwNumberOfButtons: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwSampleRate: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var fHasHorizontalWheel: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
}

typealias RID_DEVICE_INFO_TYPE = UInt

const val RIM_TYPEMOUSE: UInt = 0x0u

const val RIM_TYPEKEYBOARD: UInt = 0x1u

const val RIM_TYPEHID: UInt = 0x2u

