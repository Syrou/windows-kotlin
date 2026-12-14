@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.ui.input.pointer

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(34)

fun GetUnpredictedMessagePos(): UInt = proc(procs, 0, "USER32.dll", "GetUnpredictedMessagePos").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun InitializeTouchInjection(maxCount: UInt, dwMode: UInt): Int = proc(procs, 1, "USER32.dll", "InitializeTouchInjection").toCPointer<CFunction<(Int, Int) -> Int>>()!!(maxCount.toInt(), dwMode.toInt())

fun InjectTouchInput(count: UInt, contacts: CPointer<*>?): Int = proc(procs, 2, "USER32.dll", "InjectTouchInput").toCPointer<CFunction<(Int, Long) -> Int>>()!!(count.toInt(), address(contacts))

fun InjectTouchInput(count: UInt, contacts: CValuesRef<*>?): Int = memScoped { InjectTouchInput(count, contacts?.getPointer(this)) }

fun GetPointerType(pointerId: UInt, pointerType: CPointer<*>?): Int = proc(procs, 3, "USER32.dll", "GetPointerType").toCPointer<CFunction<(Int, Long) -> Int>>()!!(pointerId.toInt(), address(pointerType))

fun GetPointerType(pointerId: UInt, pointerType: CValuesRef<*>?): Int = memScoped { GetPointerType(pointerId, pointerType?.getPointer(this)) }

fun GetPointerCursorId(pointerId: UInt, cursorId: CPointer<*>?): Int = proc(procs, 4, "USER32.dll", "GetPointerCursorId").toCPointer<CFunction<(Int, Long) -> Int>>()!!(pointerId.toInt(), address(cursorId))

fun GetPointerCursorId(pointerId: UInt, cursorId: CValuesRef<*>?): Int = memScoped { GetPointerCursorId(pointerId, cursorId?.getPointer(this)) }

fun GetPointerInfo(pointerId: UInt, pointerInfo: CPointer<*>?): Int = proc(procs, 5, "USER32.dll", "GetPointerInfo").toCPointer<CFunction<(Int, Long) -> Int>>()!!(pointerId.toInt(), address(pointerInfo))

fun GetPointerInfo(pointerId: UInt, pointerInfo: CValuesRef<*>?): Int = memScoped { GetPointerInfo(pointerId, pointerInfo?.getPointer(this)) }

fun GetPointerInfoHistory(pointerId: UInt, entriesCount: CPointer<*>?, pointerInfo: CPointer<*>?): Int = proc(procs, 6, "USER32.dll", "GetPointerInfoHistory").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(pointerId.toInt(), address(entriesCount), address(pointerInfo))

fun GetPointerInfoHistory(pointerId: UInt, entriesCount: CValuesRef<*>?, pointerInfo: CValuesRef<*>?): Int = memScoped { GetPointerInfoHistory(pointerId, entriesCount?.getPointer(this), pointerInfo?.getPointer(this)) }

fun GetPointerFrameInfo(pointerId: UInt, pointerCount: CPointer<*>?, pointerInfo: CPointer<*>?): Int = proc(procs, 7, "USER32.dll", "GetPointerFrameInfo").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(pointerId.toInt(), address(pointerCount), address(pointerInfo))

fun GetPointerFrameInfo(pointerId: UInt, pointerCount: CValuesRef<*>?, pointerInfo: CValuesRef<*>?): Int = memScoped { GetPointerFrameInfo(pointerId, pointerCount?.getPointer(this), pointerInfo?.getPointer(this)) }

fun GetPointerFrameInfoHistory(pointerId: UInt, entriesCount: CPointer<*>?, pointerCount: CPointer<*>?, pointerInfo: CPointer<*>?): Int = proc(procs, 8, "USER32.dll", "GetPointerFrameInfoHistory").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(pointerId.toInt(), address(entriesCount), address(pointerCount), address(pointerInfo))

fun GetPointerFrameInfoHistory(pointerId: UInt, entriesCount: CValuesRef<*>?, pointerCount: CValuesRef<*>?, pointerInfo: CValuesRef<*>?): Int = memScoped { GetPointerFrameInfoHistory(pointerId, entriesCount?.getPointer(this), pointerCount?.getPointer(this), pointerInfo?.getPointer(this)) }

fun GetPointerTouchInfo(pointerId: UInt, touchInfo: CPointer<*>?): Int = proc(procs, 9, "USER32.dll", "GetPointerTouchInfo").toCPointer<CFunction<(Int, Long) -> Int>>()!!(pointerId.toInt(), address(touchInfo))

fun GetPointerTouchInfo(pointerId: UInt, touchInfo: CValuesRef<*>?): Int = memScoped { GetPointerTouchInfo(pointerId, touchInfo?.getPointer(this)) }

fun GetPointerTouchInfoHistory(pointerId: UInt, entriesCount: CPointer<*>?, touchInfo: CPointer<*>?): Int = proc(procs, 10, "USER32.dll", "GetPointerTouchInfoHistory").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(pointerId.toInt(), address(entriesCount), address(touchInfo))

fun GetPointerTouchInfoHistory(pointerId: UInt, entriesCount: CValuesRef<*>?, touchInfo: CValuesRef<*>?): Int = memScoped { GetPointerTouchInfoHistory(pointerId, entriesCount?.getPointer(this), touchInfo?.getPointer(this)) }

fun GetPointerFrameTouchInfo(pointerId: UInt, pointerCount: CPointer<*>?, touchInfo: CPointer<*>?): Int = proc(procs, 11, "USER32.dll", "GetPointerFrameTouchInfo").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(pointerId.toInt(), address(pointerCount), address(touchInfo))

fun GetPointerFrameTouchInfo(pointerId: UInt, pointerCount: CValuesRef<*>?, touchInfo: CValuesRef<*>?): Int = memScoped { GetPointerFrameTouchInfo(pointerId, pointerCount?.getPointer(this), touchInfo?.getPointer(this)) }

fun GetPointerFrameTouchInfoHistory(pointerId: UInt, entriesCount: CPointer<*>?, pointerCount: CPointer<*>?, touchInfo: CPointer<*>?): Int = proc(procs, 12, "USER32.dll", "GetPointerFrameTouchInfoHistory").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(pointerId.toInt(), address(entriesCount), address(pointerCount), address(touchInfo))

fun GetPointerFrameTouchInfoHistory(pointerId: UInt, entriesCount: CValuesRef<*>?, pointerCount: CValuesRef<*>?, touchInfo: CValuesRef<*>?): Int = memScoped { GetPointerFrameTouchInfoHistory(pointerId, entriesCount?.getPointer(this), pointerCount?.getPointer(this), touchInfo?.getPointer(this)) }

fun GetPointerPenInfo(pointerId: UInt, penInfo: CPointer<*>?): Int = proc(procs, 13, "USER32.dll", "GetPointerPenInfo").toCPointer<CFunction<(Int, Long) -> Int>>()!!(pointerId.toInt(), address(penInfo))

fun GetPointerPenInfo(pointerId: UInt, penInfo: CValuesRef<*>?): Int = memScoped { GetPointerPenInfo(pointerId, penInfo?.getPointer(this)) }

fun GetPointerPenInfoHistory(pointerId: UInt, entriesCount: CPointer<*>?, penInfo: CPointer<*>?): Int = proc(procs, 14, "USER32.dll", "GetPointerPenInfoHistory").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(pointerId.toInt(), address(entriesCount), address(penInfo))

fun GetPointerPenInfoHistory(pointerId: UInt, entriesCount: CValuesRef<*>?, penInfo: CValuesRef<*>?): Int = memScoped { GetPointerPenInfoHistory(pointerId, entriesCount?.getPointer(this), penInfo?.getPointer(this)) }

fun GetPointerFramePenInfo(pointerId: UInt, pointerCount: CPointer<*>?, penInfo: CPointer<*>?): Int = proc(procs, 15, "USER32.dll", "GetPointerFramePenInfo").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(pointerId.toInt(), address(pointerCount), address(penInfo))

fun GetPointerFramePenInfo(pointerId: UInt, pointerCount: CValuesRef<*>?, penInfo: CValuesRef<*>?): Int = memScoped { GetPointerFramePenInfo(pointerId, pointerCount?.getPointer(this), penInfo?.getPointer(this)) }

fun GetPointerFramePenInfoHistory(pointerId: UInt, entriesCount: CPointer<*>?, pointerCount: CPointer<*>?, penInfo: CPointer<*>?): Int = proc(procs, 16, "USER32.dll", "GetPointerFramePenInfoHistory").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(pointerId.toInt(), address(entriesCount), address(pointerCount), address(penInfo))

fun GetPointerFramePenInfoHistory(pointerId: UInt, entriesCount: CValuesRef<*>?, pointerCount: CValuesRef<*>?, penInfo: CValuesRef<*>?): Int = memScoped { GetPointerFramePenInfoHistory(pointerId, entriesCount?.getPointer(this), pointerCount?.getPointer(this), penInfo?.getPointer(this)) }

fun GetPointerTouchpadInfo(pointerId: UInt, touchpadInfo: CPointer<*>?): Int = proc(procs, 17, "USER32.dll", "GetPointerTouchpadInfo").toCPointer<CFunction<(Int, Long) -> Int>>()!!(pointerId.toInt(), address(touchpadInfo))

fun GetPointerTouchpadInfo(pointerId: UInt, touchpadInfo: CValuesRef<*>?): Int = memScoped { GetPointerTouchpadInfo(pointerId, touchpadInfo?.getPointer(this)) }

fun GetPointerTouchpadInfoHistory(pointerId: UInt, entriesCount: CPointer<*>?, touchpadInfo: CPointer<*>?): Int = proc(procs, 18, "USER32.dll", "GetPointerTouchpadInfoHistory").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(pointerId.toInt(), address(entriesCount), address(touchpadInfo))

fun GetPointerTouchpadInfoHistory(pointerId: UInt, entriesCount: CValuesRef<*>?, touchpadInfo: CValuesRef<*>?): Int = memScoped { GetPointerTouchpadInfoHistory(pointerId, entriesCount?.getPointer(this), touchpadInfo?.getPointer(this)) }

fun GetPointerFrameTouchpadInfo(pointerId: UInt, pointerCount: CPointer<*>?, touchpadInfo: CPointer<*>?): Int = proc(procs, 19, "USER32.dll", "GetPointerFrameTouchpadInfo").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(pointerId.toInt(), address(pointerCount), address(touchpadInfo))

fun GetPointerFrameTouchpadInfo(pointerId: UInt, pointerCount: CValuesRef<*>?, touchpadInfo: CValuesRef<*>?): Int = memScoped { GetPointerFrameTouchpadInfo(pointerId, pointerCount?.getPointer(this), touchpadInfo?.getPointer(this)) }

fun GetPointerFrameTouchpadInfoHistory(pointerId: UInt, entriesCount: CPointer<*>?, pointerCount: CPointer<*>?, touchpadInfo: CPointer<*>?): Int = proc(procs, 20, "USER32.dll", "GetPointerFrameTouchpadInfoHistory").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(pointerId.toInt(), address(entriesCount), address(pointerCount), address(touchpadInfo))

fun GetPointerFrameTouchpadInfoHistory(pointerId: UInt, entriesCount: CValuesRef<*>?, pointerCount: CValuesRef<*>?, touchpadInfo: CValuesRef<*>?): Int = memScoped { GetPointerFrameTouchpadInfoHistory(pointerId, entriesCount?.getPointer(this), pointerCount?.getPointer(this), touchpadInfo?.getPointer(this)) }

fun SkipPointerFrameMessages(pointerId: UInt): Int = proc(procs, 21, "USER32.dll", "SkipPointerFrameMessages").toCPointer<CFunction<(Int) -> Int>>()!!(pointerId.toInt())

fun InjectSyntheticPointerInput(device: CPointer<*>?, pointerInfo: CPointer<*>?, count: UInt): Int = proc(procs, 22, "USER32.dll", "InjectSyntheticPointerInput").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(device), address(pointerInfo), count.toInt())

fun InjectSyntheticPointerInput(device: CValuesRef<*>?, pointerInfo: CValuesRef<*>?, count: UInt): Int = memScoped { InjectSyntheticPointerInput(device?.getPointer(this), pointerInfo?.getPointer(this), count) }

fun DestroySyntheticPointerDevice(device: CPointer<*>?): Unit = proc(procs, 23, "USER32.dll", "DestroySyntheticPointerDevice").toCPointer<CFunction<(Long) -> Unit>>()!!(address(device))

fun DestroySyntheticPointerDevice(device: CValuesRef<*>?): Unit = memScoped { DestroySyntheticPointerDevice(device?.getPointer(this)) }

fun InjectTouchpadAction(hDevice: CPointer<*>?, action: Int): Int = proc(procs, 24, "USER32.dll", "InjectTouchpadAction").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hDevice), action)

fun InjectTouchpadAction(hDevice: CValuesRef<*>?, action: Int): Int = memScoped { InjectTouchpadAction(hDevice?.getPointer(this), action) }

fun EnableMouseInPointer(fEnable: Int): Int = proc(procs, 25, "USER32.dll", "EnableMouseInPointer").toCPointer<CFunction<(Int) -> Int>>()!!(fEnable)

fun IsMouseInPointerEnabled(): Int = proc(procs, 26, "USER32.dll", "IsMouseInPointerEnabled").toCPointer<CFunction<() -> Int>>()!!()

fun GetPointerInputTransform(pointerId: UInt, historyCount: UInt, inputTransform: CPointer<*>?): Int = proc(procs, 27, "USER32.dll", "GetPointerInputTransform").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(pointerId.toInt(), historyCount.toInt(), address(inputTransform))

fun GetPointerInputTransform(pointerId: UInt, historyCount: UInt, inputTransform: CValuesRef<*>?): Int = memScoped { GetPointerInputTransform(pointerId, historyCount, inputTransform?.getPointer(this)) }

fun GetPointerDevices(deviceCount: CPointer<*>?, pointerDevices: CPointer<*>?): Int = proc(procs, 28, "USER32.dll", "GetPointerDevices").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(deviceCount), address(pointerDevices))

fun GetPointerDevices(deviceCount: CValuesRef<*>?, pointerDevices: CValuesRef<*>?): Int = memScoped { GetPointerDevices(deviceCount?.getPointer(this), pointerDevices?.getPointer(this)) }

fun GetPointerDevice(device: CPointer<*>?, pointerDevice: CPointer<*>?): Int = proc(procs, 29, "USER32.dll", "GetPointerDevice").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(device), address(pointerDevice))

fun GetPointerDevice(device: CValuesRef<*>?, pointerDevice: CValuesRef<*>?): Int = memScoped { GetPointerDevice(device?.getPointer(this), pointerDevice?.getPointer(this)) }

fun GetPointerDeviceProperties(device: CPointer<*>?, propertyCount: CPointer<*>?, pointerProperties: CPointer<*>?): Int = proc(procs, 30, "USER32.dll", "GetPointerDeviceProperties").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(device), address(propertyCount), address(pointerProperties))

fun GetPointerDeviceProperties(device: CValuesRef<*>?, propertyCount: CValuesRef<*>?, pointerProperties: CValuesRef<*>?): Int = memScoped { GetPointerDeviceProperties(device?.getPointer(this), propertyCount?.getPointer(this), pointerProperties?.getPointer(this)) }

fun GetPointerDeviceRects(device: CPointer<*>?, pointerDeviceRect: CPointer<*>?, displayRect: CPointer<*>?): Int = proc(procs, 31, "USER32.dll", "GetPointerDeviceRects").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(device), address(pointerDeviceRect), address(displayRect))

fun GetPointerDeviceRects(device: CValuesRef<*>?, pointerDeviceRect: CValuesRef<*>?, displayRect: CValuesRef<*>?): Int = memScoped { GetPointerDeviceRects(device?.getPointer(this), pointerDeviceRect?.getPointer(this), displayRect?.getPointer(this)) }

fun GetPointerDeviceCursors(device: CPointer<*>?, cursorCount: CPointer<*>?, deviceCursors: CPointer<*>?): Int = proc(procs, 32, "USER32.dll", "GetPointerDeviceCursors").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(device), address(cursorCount), address(deviceCursors))

fun GetPointerDeviceCursors(device: CValuesRef<*>?, cursorCount: CValuesRef<*>?, deviceCursors: CValuesRef<*>?): Int = memScoped { GetPointerDeviceCursors(device?.getPointer(this), cursorCount?.getPointer(this), deviceCursors?.getPointer(this)) }

fun GetRawPointerDeviceData(pointerId: UInt, historyCount: UInt, propertiesCount: UInt, pProperties: CPointer<*>?, pValues: CPointer<*>?): Int = proc(procs, 33, "USER32.dll", "GetRawPointerDeviceData").toCPointer<CFunction<(Int, Int, Int, Long, Long) -> Int>>()!!(pointerId.toInt(), historyCount.toInt(), propertiesCount.toInt(), address(pProperties), address(pValues))

fun GetRawPointerDeviceData(pointerId: UInt, historyCount: UInt, propertiesCount: UInt, pProperties: CValuesRef<*>?, pValues: CValuesRef<*>?): Int = memScoped { GetRawPointerDeviceData(pointerId, historyCount, propertiesCount, pProperties?.getPointer(this), pValues?.getPointer(this)) }

typealias HSYNTHETICPOINTERDEVICE = COpaquePointer?

class INPUT_INJECTION_VALUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var page: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var usage: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var value: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var index: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
}

class INPUT_TRANSFORM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(64, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(64, 4)

            var _11: Float
                get() = memberAt<FloatVar>(0L).value
                set(value) {
                    memberAt<FloatVar>(0L).value = value
                }
            var _12: Float
                get() = memberAt<FloatVar>(4L).value
                set(value) {
                    memberAt<FloatVar>(4L).value = value
                }
            var _13: Float
                get() = memberAt<FloatVar>(8L).value
                set(value) {
                    memberAt<FloatVar>(8L).value = value
                }
            var _14: Float
                get() = memberAt<FloatVar>(12L).value
                set(value) {
                    memberAt<FloatVar>(12L).value = value
                }
            var _21: Float
                get() = memberAt<FloatVar>(16L).value
                set(value) {
                    memberAt<FloatVar>(16L).value = value
                }
            var _22: Float
                get() = memberAt<FloatVar>(20L).value
                set(value) {
                    memberAt<FloatVar>(20L).value = value
                }
            var _23: Float
                get() = memberAt<FloatVar>(24L).value
                set(value) {
                    memberAt<FloatVar>(24L).value = value
                }
            var _24: Float
                get() = memberAt<FloatVar>(28L).value
                set(value) {
                    memberAt<FloatVar>(28L).value = value
                }
            var _31: Float
                get() = memberAt<FloatVar>(32L).value
                set(value) {
                    memberAt<FloatVar>(32L).value = value
                }
            var _32: Float
                get() = memberAt<FloatVar>(36L).value
                set(value) {
                    memberAt<FloatVar>(36L).value = value
                }
            var _33: Float
                get() = memberAt<FloatVar>(40L).value
                set(value) {
                    memberAt<FloatVar>(40L).value = value
                }
            var _34: Float
                get() = memberAt<FloatVar>(44L).value
                set(value) {
                    memberAt<FloatVar>(44L).value = value
                }
            var _41: Float
                get() = memberAt<FloatVar>(48L).value
                set(value) {
                    memberAt<FloatVar>(48L).value = value
                }
            var _42: Float
                get() = memberAt<FloatVar>(52L).value
                set(value) {
                    memberAt<FloatVar>(52L).value = value
                }
            var _43: Float
                get() = memberAt<FloatVar>(56L).value
                set(value) {
                    memberAt<FloatVar>(56L).value = value
                }
            var _44: Float
                get() = memberAt<FloatVar>(60L).value
                set(value) {
                    memberAt<FloatVar>(60L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        val m: CPointer<FloatVar> get() = arrayMemberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
}

typealias POINTER_BUTTON_CHANGE_TYPE = Int

const val POINTER_CHANGE_NONE: Int = 0

const val POINTER_CHANGE_FIRSTBUTTON_DOWN: Int = 1

const val POINTER_CHANGE_FIRSTBUTTON_UP: Int = 2

const val POINTER_CHANGE_SECONDBUTTON_DOWN: Int = 3

const val POINTER_CHANGE_SECONDBUTTON_UP: Int = 4

const val POINTER_CHANGE_THIRDBUTTON_DOWN: Int = 5

const val POINTER_CHANGE_THIRDBUTTON_UP: Int = 6

const val POINTER_CHANGE_FOURTHBUTTON_DOWN: Int = 7

const val POINTER_CHANGE_FOURTHBUTTON_UP: Int = 8

const val POINTER_CHANGE_FIFTHBUTTON_DOWN: Int = 9

const val POINTER_CHANGE_FIFTHBUTTON_UP: Int = 10

class POINTER_DEVICE_CURSOR_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var cursorId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cursor: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

typealias POINTER_DEVICE_CURSOR_TYPE = Int

const val POINTER_DEVICE_CURSOR_TYPE_UNKNOWN: Int = 0

const val POINTER_DEVICE_CURSOR_TYPE_TIP: Int = 1

const val POINTER_DEVICE_CURSOR_TYPE_ERASER: Int = 2

const val POINTER_DEVICE_CURSOR_TYPE_MAX: Int = -1

class POINTER_DEVICE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1080, 8)

    var displayOrientation: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var device: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pointerDeviceType: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var monitor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var startingCursorId: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var maxActiveContacts: UShort
        get() = memberAt<UShortVar>(36L).value
        set(value) {
            memberAt<UShortVar>(36L).value = value
        }
    val productString: CPointer<UShortVar> get() = arrayMemberAt(38L)
}

class POINTER_DEVICE_PROPERTY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var logicalMin: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var logicalMax: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var physicalMin: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var physicalMax: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var unit: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var unitExponent: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var usagePageId: UShort
        get() = memberAt<UShortVar>(24L).value
        set(value) {
            memberAt<UShortVar>(24L).value = value
        }
    var usageId: UShort
        get() = memberAt<UShortVar>(26L).value
        set(value) {
            memberAt<UShortVar>(26L).value = value
        }
}

typealias POINTER_DEVICE_TYPE = Int

const val POINTER_DEVICE_TYPE_INTEGRATED_PEN: Int = 1

const val POINTER_DEVICE_TYPE_EXTERNAL_PEN: Int = 2

const val POINTER_DEVICE_TYPE_TOUCH: Int = 3

const val POINTER_DEVICE_TYPE_TOUCH_PAD: Int = 4

const val POINTER_DEVICE_TYPE_MAX: Int = -1

typealias POINTER_FEEDBACK_MODE = Int

const val POINTER_FEEDBACK_DEFAULT: Int = 1

const val POINTER_FEEDBACK_INDIRECT: Int = 2

const val POINTER_FEEDBACK_NONE: Int = 3

typealias POINTER_FLAGS = UInt

const val POINTER_FLAG_NONE: UInt = 0x0u

const val POINTER_FLAG_NEW: UInt = 0x1u

const val POINTER_FLAG_INRANGE: UInt = 0x2u

const val POINTER_FLAG_INCONTACT: UInt = 0x4u

const val POINTER_FLAG_FIRSTBUTTON: UInt = 0x10u

const val POINTER_FLAG_SECONDBUTTON: UInt = 0x20u

const val POINTER_FLAG_THIRDBUTTON: UInt = 0x40u

const val POINTER_FLAG_FOURTHBUTTON: UInt = 0x80u

const val POINTER_FLAG_FIFTHBUTTON: UInt = 0x100u

const val POINTER_FLAG_PRIMARY: UInt = 0x2000u

const val POINTER_FLAG_CONFIDENCE: UInt = 0x4000u

const val POINTER_FLAG_CANCELED: UInt = 0x8000u

const val POINTER_FLAG_DOWN: UInt = 0x10000u

const val POINTER_FLAG_UPDATE: UInt = 0x20000u

const val POINTER_FLAG_UP: UInt = 0x40000u

const val POINTER_FLAG_WHEEL: UInt = 0x80000u

const val POINTER_FLAG_HWHEEL: UInt = 0x100000u

const val POINTER_FLAG_CAPTURECHANGED: UInt = 0x200000u

const val POINTER_FLAG_HASTRANSFORM: UInt = 0x400000u

class POINTER_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var pointerType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var pointerId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var frameId: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pointerFlags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var sourceDevice: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var hwndTarget: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val ptPixelLocation: platform.windows.POINT get() = memberAt(32L)
    val ptHimetricLocation: platform.windows.POINT get() = memberAt(40L)
    val ptPixelLocationRaw: platform.windows.POINT get() = memberAt(48L)
    val ptHimetricLocationRaw: platform.windows.POINT get() = memberAt(56L)
    var dwTime: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var historyCount: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var InputData: Int
        get() = memberAt<IntVar>(72L).value
        set(value) {
            memberAt<IntVar>(72L).value = value
        }
    var dwKeyStates: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var PerformanceCount: ULong
        get() = memberAt<ULongVar>(80L).value
        set(value) {
            memberAt<ULongVar>(80L).value = value
        }
    var ButtonChangeType: Int
        get() = memberAt<IntVar>(88L).value
        set(value) {
            memberAt<IntVar>(88L).value = value
        }
}

class POINTER_PEN_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 8)

    val pointerInfo: POINTER_INFO get() = memberAt(0L)
    var penFlags: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var penMask: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    var pressure: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var rotation: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var tiltX: Int
        get() = memberAt<IntVar>(112L).value
        set(value) {
            memberAt<IntVar>(112L).value = value
        }
    var tiltY: Int
        get() = memberAt<IntVar>(116L).value
        set(value) {
            memberAt<IntVar>(116L).value = value
        }
}

class POINTER_TOUCH_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(144, 8)

    val pointerInfo: POINTER_INFO get() = memberAt(0L)
    var touchFlags: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var touchMask: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    val rcContact: platform.windows.RECT get() = memberAt(104L)
    val rcContactRaw: platform.windows.RECT get() = memberAt(120L)
    var orientation: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    var pressure: UInt
        get() = memberAt<UIntVar>(140L).value
        set(value) {
            memberAt<UIntVar>(140L).value = value
        }
}

class POINTER_TYPE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(152, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(144, 8)

        val pointerInfo: POINTER_INFO get() = memberAt(0L)
        val touchInfo: POINTER_TOUCH_INFO get() = memberAt(0L)
        val penInfo: POINTER_PEN_INFO get() = memberAt(0L)
    }

    var type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

typealias TOUCHPAD_ACTION = Int

const val TA_3FINGER_TAP: Int = 0

const val TA_3FINGER_PRESS: Int = 1

const val TA_3FINGER_RELEASE: Int = 2

const val TA_4FINGER_TAP: Int = 3

const val TA_4FINGER_PRESS: Int = 4

const val TA_4FINGER_RELEASE: Int = 5

const val TA_5FINGER_TAP: Int = 6

const val TA_5FINGER_PRESS: Int = 7

const val TA_5FINGER_RELEASE: Int = 8

const val TA_INERTIA_STOP: Int = 9

const val TA_INERTIA_END: Int = 10

typealias TOUCH_FEEDBACK_MODE = UInt

const val TOUCH_FEEDBACK_DEFAULT: UInt = 0x1u

const val TOUCH_FEEDBACK_INDIRECT: UInt = 0x2u

const val TOUCH_FEEDBACK_NONE: UInt = 0x3u

