@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.input.preview.injection

import kotlinx.cinterop.*
import windows.runtime.*

object InjectedInputButtonChangeKind {
    const val None: Int = 0
    const val FirstButtonDown: Int = 1
    const val FirstButtonUp: Int = 2
    const val SecondButtonDown: Int = 3
    const val SecondButtonUp: Int = 4
    const val ThirdButtonDown: Int = 5
    const val ThirdButtonUp: Int = 6
    const val FourthButtonDown: Int = 7
    const val FourthButtonUp: Int = 8
    const val FifthButtonDown: Int = 9
    const val FifthButtonUp: Int = 10
}

private fun abiIInjectedInputGamepadInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInjectedInputGamepadInfo_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInjectedInputGamepadInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInjectedInputGamepadInfo_9(self: COpaquePointer?, a0: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIInjectedInputGamepadInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInjectedInputGamepadInfo_11(self: COpaquePointer?, a0: Double): Int = method(self, 11).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIInjectedInputGamepadInfo_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInjectedInputGamepadInfo_13(self: COpaquePointer?, a0: Double): Int = method(self, 13).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIInjectedInputGamepadInfo_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInjectedInputGamepadInfo_15(self: COpaquePointer?, a0: Double): Int = method(self, 15).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIInjectedInputGamepadInfo_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInjectedInputGamepadInfo_17(self: COpaquePointer?, a0: Double): Int = method(self, 17).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIInjectedInputGamepadInfo_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInjectedInputGamepadInfo_19(self: COpaquePointer?, a0: Double): Int = method(self, 19).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIInjectedInputGamepadInfoFactory_6(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

class InjectedInputGamepadInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Input.Preview.Injection.InjectedInputGamepadInfo"))
    constructor(reading: windows.gaming.input.GamepadReading) : this(newInjectedInputGamepadInfo0(reading))
    var buttons: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIInjectedInputGamepadInfo_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInjectedInputGamepadInfo_7(ptr, value))
        }
    var leftThumbstickX: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIInjectedInputGamepadInfo_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInjectedInputGamepadInfo_9(ptr, value))
        }
    var leftThumbstickY: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIInjectedInputGamepadInfo_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInjectedInputGamepadInfo_11(ptr, value))
        }
    var leftTrigger: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIInjectedInputGamepadInfo_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInjectedInputGamepadInfo_13(ptr, value))
        }
    var rightThumbstickX: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIInjectedInputGamepadInfo_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInjectedInputGamepadInfo_15(ptr, value))
        }
    var rightThumbstickY: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIInjectedInputGamepadInfo_16(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInjectedInputGamepadInfo_17(ptr, value))
        }
    var rightTrigger: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIInjectedInputGamepadInfo_18(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInjectedInputGamepadInfo_19(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20ae9a3fu, 0xdf11u, 0x4572u, 0xa9abd75b8a5e48aduL)
    }
}

private fun newInjectedInputGamepadInfo0(reading: windows.gaming.input.GamepadReading): COpaquePointer = memScoped {
    val s0 = allocArray<LongVar>(8)
    reading.write(s0)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIInjectedInputGamepadInfoFactory_6(factory("Windows.UI.Input.Preview.Injection.InjectedInputGamepadInfo", guidOf(0x59596876u, 0x6c39u, 0x4ec4u, 0x8b2a29ef7de18acauL)), byValue(s0, 64L), out.ptr))
    out.value!!
}

object InjectedInputKeyOptions {
    const val None: Int = 0
    const val ExtendedKey: Int = 1
    const val KeyUp: Int = 2
    const val ScanCode: Int = 8
    const val Unicode: Int = 4
}

private fun abiIInjectedInputKeyboardInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInjectedInputKeyboardInfo_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInjectedInputKeyboardInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInjectedInputKeyboardInfo_9(self: COpaquePointer?, a0: UShort): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInjectedInputKeyboardInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInjectedInputKeyboardInfo_11(self: COpaquePointer?, a0: UShort): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class InjectedInputKeyboardInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Input.Preview.Injection.InjectedInputKeyboardInfo"))
    var keyOptions: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIInjectedInputKeyboardInfo_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInjectedInputKeyboardInfo_7(ptr, value))
        }
    var scanCode: UShort
        get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIInjectedInputKeyboardInfo_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInjectedInputKeyboardInfo_9(ptr, value))
        }
    var virtualKey: UShort
        get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIInjectedInputKeyboardInfo_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInjectedInputKeyboardInfo_11(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4b46d140u, 0x2b6au, 0x5ffau, 0x7eaebd077b052acduL)
    }
}

private fun abiIInjectedInputMouseInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInjectedInputMouseInfo_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInjectedInputMouseInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInjectedInputMouseInfo_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInjectedInputMouseInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInjectedInputMouseInfo_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInjectedInputMouseInfo_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInjectedInputMouseInfo_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInjectedInputMouseInfo_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInjectedInputMouseInfo_15(self: COpaquePointer?, a0: UInt): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class InjectedInputMouseInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Input.Preview.Injection.InjectedInputMouseInfo"))
    var mouseOptions: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIInjectedInputMouseInfo_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInjectedInputMouseInfo_7(ptr, value))
        }
    var mouseData: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIInjectedInputMouseInfo_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInjectedInputMouseInfo_9(ptr, value))
        }
    var deltaY: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInjectedInputMouseInfo_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInjectedInputMouseInfo_11(ptr, value))
        }
    var deltaX: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInjectedInputMouseInfo_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInjectedInputMouseInfo_13(ptr, value))
        }
    var timeOffsetInMilliseconds: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIInjectedInputMouseInfo_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInjectedInputMouseInfo_15(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96f56e6bu, 0xe47au, 0x5cf4u, 0x418d8a5fb9670c7duL)
    }
}

object InjectedInputMouseOptions {
    const val None: Int = 0
    const val Move: Int = 1
    const val LeftDown: Int = 2
    const val LeftUp: Int = 4
    const val RightDown: Int = 8
    const val RightUp: Int = 16
    const val MiddleDown: Int = 32
    const val MiddleUp: Int = 64
    const val XDown: Int = 128
    const val XUp: Int = 256
    const val Wheel: Int = 2048
    const val HWheel: Int = 4096
    const val MoveNoCoalesce: Int = 8192
    const val VirtualDesk: Int = 16384
    const val Absolute: Int = 32768
}

object InjectedInputPenButtons {
    const val None: Int = 0
    const val Barrel: Int = 1
    const val Inverted: Int = 2
    const val Eraser: Int = 4
}

private fun abiIInjectedInputPenInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

data class InjectedInputPoint(val positionX: Int, val positionY: Int) {
    fun write(memory: COpaquePointer) {
        fieldAt<IntVar>(memory, 0L).value = positionX
        fieldAt<IntVar>(memory, 4L).value = positionY
    }

    companion object {
        fun read(memory: COpaquePointer): InjectedInputPoint = InjectedInputPoint(fieldAt<IntVar>(memory, 0L).value, fieldAt<IntVar>(memory, 4L).value)
    }
}

data class InjectedInputPointerInfo(val pointerId: UInt, val pointerOptions: UInt, val pixelLocation: windows.ui.input.preview.injection.InjectedInputPoint, val timeOffsetInMilliseconds: UInt, val performanceCount: ULong) {
    fun write(memory: COpaquePointer) {
        fieldAt<UIntVar>(memory, 0L).value = pointerId
        fieldAt<UIntVar>(memory, 4L).value = pointerOptions
        pixelLocation.write(shifted(memory, 8L))
        fieldAt<UIntVar>(memory, 16L).value = timeOffsetInMilliseconds
        fieldAt<ULongVar>(memory, 24L).value = performanceCount
    }

    companion object {
        fun read(memory: COpaquePointer): InjectedInputPointerInfo = InjectedInputPointerInfo(fieldAt<UIntVar>(memory, 0L).value, fieldAt<UIntVar>(memory, 4L).value, windows.ui.input.preview.injection.InjectedInputPoint.read(shifted(memory, 8L)), fieldAt<UIntVar>(memory, 16L).value, fieldAt<ULongVar>(memory, 24L).value)
    }
}

private fun abiIInjectedInputPenInfo_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIInjectedInputPenInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInjectedInputPenInfo_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInjectedInputPenInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInjectedInputPenInfo_11(self: COpaquePointer?, a0: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInjectedInputPenInfo_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInjectedInputPenInfo_13(self: COpaquePointer?, a0: Double): Int = method(self, 13).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIInjectedInputPenInfo_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInjectedInputPenInfo_15(self: COpaquePointer?, a0: Double): Int = method(self, 15).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIInjectedInputPenInfo_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInjectedInputPenInfo_17(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInjectedInputPenInfo_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInjectedInputPenInfo_19(self: COpaquePointer?, a0: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class InjectedInputPenInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Input.Preview.Injection.InjectedInputPenInfo"))
    var pointerInfo: windows.ui.input.preview.injection.InjectedInputPointerInfo
        get() = memScoped {
        val out = allocArray<LongVar>(4)
        checkHresult(abiIInjectedInputPenInfo_6(ptr, out))
        windows.ui.input.preview.injection.InjectedInputPointerInfo.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(4)
            value.write(s0)
            checkHresult(abiIInjectedInputPenInfo_7(ptr, byValue(s0, 32L)))
        }
    var penButtons: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIInjectedInputPenInfo_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInjectedInputPenInfo_9(ptr, value))
        }
    var penParameters: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIInjectedInputPenInfo_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInjectedInputPenInfo_11(ptr, value))
        }
    var pressure: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIInjectedInputPenInfo_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInjectedInputPenInfo_13(ptr, value))
        }
    var rotation: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIInjectedInputPenInfo_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInjectedInputPenInfo_15(ptr, value))
        }
    var tiltX: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInjectedInputPenInfo_16(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInjectedInputPenInfo_17(ptr, value))
        }
    var tiltY: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInjectedInputPenInfo_18(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInjectedInputPenInfo_19(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b40ad03u, 0xca1eu, 0x5527u, 0x7e022828540bb1d4uL)
    }
}

object InjectedInputPenParameters {
    const val None: Int = 0
    const val Pressure: Int = 1
    const val Rotation: Int = 2
    const val TiltX: Int = 4
    const val TiltY: Int = 8
}

object InjectedInputPointerOptions {
    const val None: Int = 0
    const val New: Int = 1
    const val InRange: Int = 2
    const val InContact: Int = 4
    const val FirstButton: Int = 16
    const val SecondButton: Int = 32
    const val Primary: Int = 8192
    const val Confidence: Int = 16384
    const val Canceled: Int = 32768
    const val PointerDown: Int = 65536
    const val Update: Int = 131072
    const val PointerUp: Int = 262144
    const val CaptureChanged: Int = 2097152
}

data class InjectedInputRectangle(val left: Int, val top: Int, val bottom: Int, val right: Int) {
    fun write(memory: COpaquePointer) {
        fieldAt<IntVar>(memory, 0L).value = left
        fieldAt<IntVar>(memory, 4L).value = top
        fieldAt<IntVar>(memory, 8L).value = bottom
        fieldAt<IntVar>(memory, 12L).value = right
    }

    companion object {
        fun read(memory: COpaquePointer): InjectedInputRectangle = InjectedInputRectangle(fieldAt<IntVar>(memory, 0L).value, fieldAt<IntVar>(memory, 4L).value, fieldAt<IntVar>(memory, 8L).value, fieldAt<IntVar>(memory, 12L).value)
    }
}

object InjectedInputShortcut {
    const val Back: Int = 0
    const val Start: Int = 1
    const val Search: Int = 2
}

private fun abiIInjectedInputTouchInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInjectedInputTouchInfo_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIInjectedInputTouchInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInjectedInputTouchInfo_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInjectedInputTouchInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInjectedInputTouchInfo_11(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIInjectedInputTouchInfo_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInjectedInputTouchInfo_13(self: COpaquePointer?, a0: Double): Int = method(self, 13).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIInjectedInputTouchInfo_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInjectedInputTouchInfo_15(self: COpaquePointer?, a0: UInt): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class InjectedInputTouchInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Input.Preview.Injection.InjectedInputTouchInfo"))
    var contact: windows.ui.input.preview.injection.InjectedInputRectangle
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIInjectedInputTouchInfo_6(ptr, out))
        windows.ui.input.preview.injection.InjectedInputRectangle.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiIInjectedInputTouchInfo_7(ptr, byValue(s0, 16L)))
        }
    var orientation: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInjectedInputTouchInfo_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInjectedInputTouchInfo_9(ptr, value))
        }
    var pointerInfo: windows.ui.input.preview.injection.InjectedInputPointerInfo
        get() = memScoped {
        val out = allocArray<LongVar>(4)
        checkHresult(abiIInjectedInputTouchInfo_10(ptr, out))
        windows.ui.input.preview.injection.InjectedInputPointerInfo.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(4)
            value.write(s0)
            checkHresult(abiIInjectedInputTouchInfo_11(ptr, byValue(s0, 32L)))
        }
    var pressure: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIInjectedInputTouchInfo_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInjectedInputTouchInfo_13(ptr, value))
        }
    var touchParameters: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIInjectedInputTouchInfo_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInjectedInputTouchInfo_15(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x224fd1dfu, 0x43e8u, 0x5ef5u, 0x510a69ca8c9b4c28uL)
    }
}

object InjectedInputTouchParameters {
    const val None: Int = 0
    const val Contact: Int = 1
    const val Orientation: Int = 2
    const val Pressure: Int = 4
}

object InjectedInputVisualizationMode {
    const val None: Int = 0
    const val Default: Int = 1
    const val Indirect: Int = 2
}

val IID_IIterable_InjectedInputKeyboardInfo: CValue<GUID> get() = guidOf(0x15d6330fu, 0x9c97u, 0x5705u, 0xb677872585664fb5uL)

val IID_IIterator_InjectedInputKeyboardInfo: CValue<GUID> get() = guidOf(0x500e5efeu, 0x3bc1u, 0x5d9bu, 0xbcfcc1f439505f12uL)

private fun abiIIterator_1_6_22382(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_22383(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_22384(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_InjectedInputKeyboardInfo(ptr: COpaquePointer) : ComIterator<windows.ui.input.preview.injection.InjectedInputKeyboardInfo?>(ptr) {
    override val current: windows.ui.input.preview.injection.InjectedInputKeyboardInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_22382(ptr, out.ptr))
        out.value?.let { windows.ui.input.preview.injection.InjectedInputKeyboardInfo(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_22383(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_22384(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x500e5efeu, 0x3bc1u, 0x5d9bu, 0xbcfcc1f439505f12uL)
    }
}

private fun abiIIterable_1_6_22385(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_InjectedInputKeyboardInfo(ptr: COpaquePointer) : ComIterable<windows.ui.input.preview.injection.InjectedInputKeyboardInfo?>(ptr) {
    override fun first(): windows.ui.input.preview.injection.IIterator_InjectedInputKeyboardInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_22385(ptr, out.ptr))
        out.value?.let { windows.ui.input.preview.injection.IIterator_InjectedInputKeyboardInfo(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x15d6330fu, 0x9c97u, 0x5705u, 0xb677872585664fb5uL)
    }
}

private fun abiIInputInjector_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_InjectedInputMouseInfo: CValue<GUID> get() = guidOf(0x6c34e5bdu, 0xfa4u, 0x5244u, 0x89fb04bfd480ecd8uL)

val IID_IIterator_InjectedInputMouseInfo: CValue<GUID> get() = guidOf(0x9604d1d9u, 0x1744u, 0x5bd3u, 0xb5b9d47b9434facbuL)

class IIterator_InjectedInputMouseInfo(ptr: COpaquePointer) : ComIterator<windows.ui.input.preview.injection.InjectedInputMouseInfo?>(ptr) {
    override val current: windows.ui.input.preview.injection.InjectedInputMouseInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_22382(ptr, out.ptr))
        out.value?.let { windows.ui.input.preview.injection.InjectedInputMouseInfo(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_22383(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_22384(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9604d1d9u, 0x1744u, 0x5bd3u, 0xb5b9d47b9434facbuL)
    }
}

class IIterable_InjectedInputMouseInfo(ptr: COpaquePointer) : ComIterable<windows.ui.input.preview.injection.InjectedInputMouseInfo?>(ptr) {
    override fun first(): windows.ui.input.preview.injection.IIterator_InjectedInputMouseInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_22385(ptr, out.ptr))
        out.value?.let { windows.ui.input.preview.injection.IIterator_InjectedInputMouseInfo(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6c34e5bdu, 0xfa4u, 0x5244u, 0x89fb04bfd480ecd8uL)
    }
}

private fun abiIInputInjector_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInputInjector_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

val IID_IIterable_InjectedInputTouchInfo: CValue<GUID> get() = guidOf(0xac5fac0bu, 0x82a0u, 0x5436u, 0x9284e7db0bf4e615uL)

val IID_IIterator_InjectedInputTouchInfo: CValue<GUID> get() = guidOf(0x4bc92e92u, 0xd32eu, 0x597au, 0xae24b38861c5fb08uL)

class IIterator_InjectedInputTouchInfo(ptr: COpaquePointer) : ComIterator<windows.ui.input.preview.injection.InjectedInputTouchInfo?>(ptr) {
    override val current: windows.ui.input.preview.injection.InjectedInputTouchInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_22382(ptr, out.ptr))
        out.value?.let { windows.ui.input.preview.injection.InjectedInputTouchInfo(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_22383(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_22384(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4bc92e92u, 0xd32eu, 0x597au, 0xae24b38861c5fb08uL)
    }
}

class IIterable_InjectedInputTouchInfo(ptr: COpaquePointer) : ComIterable<windows.ui.input.preview.injection.InjectedInputTouchInfo?>(ptr) {
    override fun first(): windows.ui.input.preview.injection.IIterator_InjectedInputTouchInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_22385(ptr, out.ptr))
        out.value?.let { windows.ui.input.preview.injection.IIterator_InjectedInputTouchInfo(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac5fac0bu, 0x82a0u, 0x5436u, 0x9284e7db0bf4e615uL)
    }
}

private fun abiIInputInjector_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInputInjector_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIInputInjector_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInputInjector_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInputInjector_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIInputInjector_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInputInjector2_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIInputInjector2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInputInjector2_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIInputInjectorStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInputInjectorStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class InputInjector(ptr: COpaquePointer) : Inspectable(ptr) {
    fun injectKeyboardInput(input: Inspectable?): Unit = memScoped {
        val q0 = input?.let { query(it.ptr, guidOf(0x15d6330fu, 0x9c97u, 0x5705u, 0xb677872585664fb5uL)) }
        checkHresult(abiIInputInjector_6(ptr, q0))
        Unit
    }
    fun injectMouseInput(input: Inspectable?): Unit = memScoped {
        val q0 = input?.let { query(it.ptr, guidOf(0x6c34e5bdu, 0xfa4u, 0x5244u, 0x89fb04bfd480ecd8uL)) }
        checkHresult(abiIInputInjector_7(ptr, q0))
        Unit
    }
    fun initializeTouchInjection(visualMode: Int): Unit = memScoped {
        checkHresult(abiIInputInjector_8(ptr, visualMode))
        Unit
    }
    fun injectTouchInput(input: Inspectable?): Unit = memScoped {
        val q0 = input?.let { query(it.ptr, guidOf(0xac5fac0bu, 0x82a0u, 0x5436u, 0x9284e7db0bf4e615uL)) }
        checkHresult(abiIInputInjector_9(ptr, q0))
        Unit
    }
    fun uninitializeTouchInjection(): Unit = memScoped {
        checkHresult(abiIInputInjector_10(ptr))
        Unit
    }
    fun initializePenInjection(visualMode: Int): Unit = memScoped {
        checkHresult(abiIInputInjector_11(ptr, visualMode))
        Unit
    }
    fun injectPenInput(input: windows.ui.input.preview.injection.InjectedInputPenInfo?): Unit = memScoped {
        checkHresult(abiIInputInjector_12(ptr, input?.ptr))
        Unit
    }
    fun uninitializePenInjection(): Unit = memScoped {
        checkHresult(abiIInputInjector_13(ptr))
        Unit
    }
    fun injectShortcut(shortcut: Int): Unit = memScoped {
        checkHresult(abiIInputInjector_14(ptr, shortcut))
        Unit
    }
    fun initializeGamepadInjection(): Unit = memScoped {
        checkHresult(abiIInputInjector2_6(query(this@InputInjector.ptr, guidOf(0x8e7a905du, 0x1453u, 0x43a7u, 0x9bcb06d6d7b305f7uL))))
        Unit
    }
    fun injectGamepadInput(input: windows.ui.input.preview.injection.InjectedInputGamepadInfo?): Unit = memScoped {
        checkHresult(abiIInputInjector2_7(query(this@InputInjector.ptr, guidOf(0x8e7a905du, 0x1453u, 0x43a7u, 0x9bcb06d6d7b305f7uL)), input?.ptr))
        Unit
    }
    fun uninitializeGamepadInjection(): Unit = memScoped {
        checkHresult(abiIInputInjector2_8(query(this@InputInjector.ptr, guidOf(0x8e7a905du, 0x1453u, 0x43a7u, 0x9bcb06d6d7b305f7uL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8ec26f84u, 0xb02u, 0x4bd2u, 0xad7a3d4658be3e18uL)
        fun tryCreateForAppBroadcastOnly(): windows.ui.input.preview.injection.InputInjector? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInputInjectorStatics2_6(factory("Windows.UI.Input.Preview.Injection.InputInjector", guidOf(0xa4db38fbu, 0xdd8cu, 0x414fu, 0x95eaf87ef4c0ae6cuL)), out.ptr))
            out.value?.let { windows.ui.input.preview.injection.InputInjector(it) }
        }
    
        fun tryCreate(): windows.ui.input.preview.injection.InputInjector? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInputInjectorStatics_6(factory("Windows.UI.Input.Preview.Injection.InputInjector", guidOf(0xdeae6943u, 0x7402u, 0x4141u, 0xa5c60c01aa57b16auL)), out.ptr))
            out.value?.let { windows.ui.input.preview.injection.InputInjector(it) }
        }
    
    }
}

