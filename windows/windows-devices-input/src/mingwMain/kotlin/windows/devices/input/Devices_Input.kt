@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.input

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIKeyboardCapabilities_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class KeyboardCapabilities(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.Input.KeyboardCapabilities"))
    val keyboardPresent: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIKeyboardCapabilities_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3a3f9b56u, 0x6798u, 0x4bbcu, 0x833e0f34b17c65ffuL)
    }
}

private fun abiIMouseCapabilities_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMouseCapabilities_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMouseCapabilities_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMouseCapabilities_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMouseCapabilities_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MouseCapabilities(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.Input.MouseCapabilities"))
    val mousePresent: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMouseCapabilities_6(ptr, out.ptr))
        out.value
    }
    val verticalWheelPresent: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMouseCapabilities_7(ptr, out.ptr))
        out.value
    }
    val horizontalWheelPresent: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMouseCapabilities_8(ptr, out.ptr))
        out.value
    }
    val swapButtons: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMouseCapabilities_9(ptr, out.ptr))
        out.value
    }
    val numberOfButtons: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMouseCapabilities_10(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbca5e023u, 0x7dd9u, 0x4b6bu, 0x9a9255d43cb38f73uL)
    }
}

data class MouseDelta(val x: Int, val y: Int) {
    fun write(memory: COpaquePointer) {
        fieldAt<IntVar>(memory, 0L).value = x
        fieldAt<IntVar>(memory, 4L).value = y
    }

    companion object {
        fun read(memory: COpaquePointer): MouseDelta = MouseDelta(fieldAt<IntVar>(memory, 0L).value, fieldAt<IntVar>(memory, 4L).value)
    }
}

private fun abiIMouseDeviceStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MouseDevice(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onMouseMoved(handler: (windows.devices.input.MouseDevice?, windows.devices.input.MouseEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x5d72e594u, 0x28e4u, 0x5895u, 0xa34bea910f70fdbbuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.input.MouseDevice(it) }
            val p1 = lent(a1) { windows.devices.input.MouseEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x88edf458u, 0xf2c8u, 0x49f4u, 0xbe1fc256b388bc11uL)
        fun getForCurrentView(): windows.devices.input.MouseDevice? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMouseDeviceStatics_6(factory("Windows.Devices.Input.MouseDevice", guidOf(0x484a9045u, 0x6d70u, 0x49dbu, 0x8e6846ffbd17d38duL)), out.ptr))
            out.value?.let { windows.devices.input.MouseDevice(it) }
        }
    
    }
}

private fun abiIMouseEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MouseEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val mouseDelta: windows.devices.input.MouseDelta get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMouseEventArgs_6(ptr, out))
        windows.devices.input.MouseDelta.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf625aa5du, 0x2354u, 0x4cc7u, 0x923096941c969fdeuL)
    }
}

private fun abiIPenButtonListener_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPenButtonListenerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PenButtonListener(ptr: COpaquePointer) : Inspectable(ptr) {
    fun isSupported(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPenButtonListener_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun onIsSupportedChanged(handler: (windows.devices.input.PenButtonListener?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 7, 8, delegate2(guidOf(0xa0ee5edu, 0x41bu, 0x5569u, 0xb4a4a1e58f1343a2uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.input.PenButtonListener(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onTailButtonClicked(handler: (windows.devices.input.PenButtonListener?, windows.devices.input.PenTailButtonClickedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0x2eda7109u, 0xf1c9u, 0x5f26u, 0xa0543d25062cc0deuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.input.PenButtonListener(it) }
            val p1 = lent(a1) { windows.devices.input.PenTailButtonClickedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onTailButtonDoubleClicked(handler: (windows.devices.input.PenButtonListener?, windows.devices.input.PenTailButtonDoubleClickedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0xe6e58d94u, 0x6f7bu, 0x593fu, 0x81f0033150b4432cuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.input.PenButtonListener(it) }
            val p1 = lent(a1) { windows.devices.input.PenTailButtonDoubleClickedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onTailButtonLongPressed(handler: (windows.devices.input.PenButtonListener?, windows.devices.input.PenTailButtonLongPressedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 13, 14, delegate2(guidOf(0xca6dab1fu, 0x20d6u, 0x52b0u, 0x94ce6dcc75a1a984uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.input.PenButtonListener(it) }
            val p1 = lent(a1) { windows.devices.input.PenTailButtonLongPressedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8245c376u, 0x1ee3u, 0x53f7u, 0xb1f78334a16f2815uL)
        fun getDefault(): windows.devices.input.PenButtonListener? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPenButtonListenerStatics_6(factory("Windows.Devices.Input.PenButtonListener", guidOf(0x19a8a584u, 0x862fu, 0x5f69u, 0xbfea05f6584f133fuL)), out.ptr))
            out.value?.let { windows.devices.input.PenButtonListener(it) }
        }
    
    }
}

private fun abiIPenDevice2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPenDeviceStatics_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class PenDevice(ptr: COpaquePointer) : Inspectable(ptr) {
    val simpleHapticsController: windows.devices.haptics.SimpleHapticsController? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPenDevice2_6(query(this@PenDevice.ptr, guidOf(0x207d327u, 0x7fb8u, 0x5566u, 0x8c34f8342037b7f9uL)), out.ptr))
        out.value?.let { windows.devices.haptics.SimpleHapticsController(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x31856ebau, 0xa738u, 0x5a8cu, 0xb8f6f97ef68d18efuL)
        fun getFromPointerId(pointerId: UInt): windows.devices.input.PenDevice? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPenDeviceStatics_6(factory("Windows.Devices.Input.PenDevice", guidOf(0x9dfbbe01u, 0x966u, 0x5180u, 0xbcb4b85060e39479uL)), pointerId, out.ptr))
            out.value?.let { windows.devices.input.PenDevice(it) }
        }
    
    }
}

private fun abiIPenDockListener_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPenDockListenerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PenDockListener(ptr: COpaquePointer) : Inspectable(ptr) {
    fun isSupported(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPenDockListener_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun onIsSupportedChanged(handler: (windows.devices.input.PenDockListener?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 7, 8, delegate2(guidOf(0x7ceae82fu, 0x499au, 0x5b31u, 0xa1d83b11c53c7871uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.input.PenDockListener(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onDocked(handler: (windows.devices.input.PenDockListener?, windows.devices.input.PenDockedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0x19786a6cu, 0x8e23u, 0x5de7u, 0xa773e711a5a068c5uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.input.PenDockListener(it) }
            val p1 = lent(a1) { windows.devices.input.PenDockedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onUndocked(handler: (windows.devices.input.PenDockListener?, windows.devices.input.PenUndockedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0x51dba508u, 0x3194u, 0x5c91u, 0xa2e7f94637e75a13uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.input.PenDockListener(it) }
            val p1 = lent(a1) { windows.devices.input.PenUndockedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x759f4d90u, 0x1dc0u, 0x55cbu, 0xad18b9101456f592uL)
        fun getDefault(): windows.devices.input.PenDockListener? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPenDockListenerStatics_6(factory("Windows.Devices.Input.PenDockListener", guidOf(0xcab75e9au, 0x16u, 0x5c72u, 0x969ea97e11992a93uL)), out.ptr))
            out.value?.let { windows.devices.input.PenDockListener(it) }
        }
    
    }
}

class PenDockedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd4277c6u, 0xca63u, 0x5d4eu, 0x9ed3a28a54521c8cuL)
    }
}

class PenTailButtonClickedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5d2fb7b6u, 0x6ad3u, 0x5d3eu, 0xab2905ea2410e390uL)
    }
}

class PenTailButtonDoubleClickedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x846321a2u, 0x618au, 0x5478u, 0xb04cb358231da4a7uL)
    }
}

class PenTailButtonLongPressedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf37c606eu, 0xc60au, 0x5f42u, 0xb818a53112406c13uL)
    }
}

class PenUndockedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xccd09150u, 0x261bu, 0x59e6u, 0xa5d4c1964cd03febuL)
    }
}

private fun abiIPointerDevice_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerDevice_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerDevice_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerDevice_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerDevice_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_PointerDeviceUsage: CValue<GUID> get() = guidOf(0x8e5a2c7eu, 0x3830u, 0x50d5u, 0x92ba3163c89cbbd0uL)

private fun abiIVectorView_1_6_6239(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

data class PointerDeviceUsage(val usagePage: UInt, val usage: UInt, val minLogical: Int, val maxLogical: Int, val minPhysical: Int, val maxPhysical: Int, val unit: UInt, val physicalMultiplier: Float) {
    fun write(memory: COpaquePointer) {
        fieldAt<UIntVar>(memory, 0L).value = usagePage
        fieldAt<UIntVar>(memory, 4L).value = usage
        fieldAt<IntVar>(memory, 8L).value = minLogical
        fieldAt<IntVar>(memory, 12L).value = maxLogical
        fieldAt<IntVar>(memory, 16L).value = minPhysical
        fieldAt<IntVar>(memory, 20L).value = maxPhysical
        fieldAt<UIntVar>(memory, 24L).value = unit
        fieldAt<FloatVar>(memory, 28L).value = physicalMultiplier
    }

    companion object {
        fun read(memory: COpaquePointer): PointerDeviceUsage = PointerDeviceUsage(fieldAt<UIntVar>(memory, 0L).value, fieldAt<UIntVar>(memory, 4L).value, fieldAt<IntVar>(memory, 8L).value, fieldAt<IntVar>(memory, 12L).value, fieldAt<IntVar>(memory, 16L).value, fieldAt<IntVar>(memory, 20L).value, fieldAt<UIntVar>(memory, 24L).value, fieldAt<FloatVar>(memory, 28L).value)
    }
}

private fun abiIVectorView_1_7_6240(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_PointerDeviceUsage(ptr: COpaquePointer) : ComVector<windows.devices.input.PointerDeviceUsage>(ptr) {
    override operator fun get(index: UInt): windows.devices.input.PointerDeviceUsage = memScoped {
        val out = allocArray<LongVar>(4)
        checkHresult(abiIVectorView_1_6_6239(ptr, index, out))
        windows.devices.input.PointerDeviceUsage.read(out)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_6240(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8e5a2c7eu, 0x3830u, 0x50d5u, 0x92ba3163c89cbbd0uL)
    }
}

private fun abiIPointerDevice_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerDevice2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerDeviceStatics_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

val IID_IVectorView_PointerDevice: CValue<GUID> get() = guidOf(0xcf5674f1u, 0x9808u, 0x5a2bu, 0x80b85684ed0ea816uL)

class IVectorView_PointerDevice(ptr: COpaquePointer) : ComVector<windows.devices.input.PointerDevice?>(ptr) {
    override operator fun get(index: UInt): windows.devices.input.PointerDevice? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_6239(ptr, index, out.ptr))
        out.value?.let { windows.devices.input.PointerDevice(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_6240(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcf5674f1u, 0x9808u, 0x5a2bu, 0x80b85684ed0ea816uL)
    }
}

private fun abiIPointerDeviceStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PointerDevice(ptr: COpaquePointer) : Inspectable(ptr) {
    val pointerDeviceType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPointerDevice_6(ptr, out.ptr))
        out.value
    }
    val isIntegrated: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPointerDevice_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val maxContacts: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPointerDevice_8(ptr, out.ptr))
        out.value
    }
    val physicalDeviceRect: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIPointerDevice_9(ptr, out))
        windows.foundation.Rect.read(out)
    }
    val screenRect: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIPointerDevice_10(ptr, out))
        windows.foundation.Rect.read(out)
    }
    val supportedUsages: windows.devices.input.IVectorView_PointerDeviceUsage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPointerDevice_11(ptr, out.ptr))
        out.value?.let { windows.devices.input.IVectorView_PointerDeviceUsage(it) }
    }
    val maxPointersWithZDistance: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPointerDevice2_6(query(this@PointerDevice.ptr, guidOf(0xf8a6d2a0u, 0xc484u, 0x489fu, 0xae3e30d2ee1ffd3euL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x93c9bafcu, 0xebcbu, 0x467eu, 0x82c6276feae36b5auL)
        fun getPointerDevice(pointerId: UInt): windows.devices.input.PointerDevice? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPointerDeviceStatics_6(factory("Windows.Devices.Input.PointerDevice", guidOf(0xd8b89aa1u, 0xd1c6u, 0x416eu, 0xbd8d5790914dc563uL)), pointerId, out.ptr))
            out.value?.let { windows.devices.input.PointerDevice(it) }
        }
    
        fun getPointerDevices(): windows.devices.input.IVectorView_PointerDevice? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPointerDeviceStatics_7(factory("Windows.Devices.Input.PointerDevice", guidOf(0xd8b89aa1u, 0xd1c6u, 0x416eu, 0xbd8d5790914dc563uL)), out.ptr))
            out.value?.let { windows.devices.input.IVectorView_PointerDevice(it) }
        }
    
    }
}

object PointerDeviceType {
    const val Touch: Int = 0
    const val Pen: Int = 1
    const val Mouse: Int = 2
    const val Touchpad: Int = 3
}

private fun abiITouchCapabilities_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITouchCapabilities_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TouchCapabilities(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.Input.TouchCapabilities"))
    val touchPresent: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITouchCapabilities_6(ptr, out.ptr))
        out.value
    }
    val contacts: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiITouchCapabilities_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20dd55f9u, 0x13f1u, 0x46c8u, 0x92852c05fa3eda6fuL)
    }
}

