@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.input

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIClosable_6_21788(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class AttachableInputObject(ptr: COpaquePointer) : Inspectable(ptr) {
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_21788(query(this@AttachableInputObject.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b822734u, 0xa3c1u, 0x542au, 0xb2f40e32b773fb07uL)
    }
}

data class CrossSlideThresholds(val selectionStart: Float, val speedBumpStart: Float, val speedBumpEnd: Float, val rearrangeStart: Float) {
    fun write(memory: COpaquePointer) {
        fieldAt<FloatVar>(memory, 0L).value = selectionStart
        fieldAt<FloatVar>(memory, 4L).value = speedBumpStart
        fieldAt<FloatVar>(memory, 8L).value = speedBumpEnd
        fieldAt<FloatVar>(memory, 12L).value = rearrangeStart
    }

    companion object {
        fun read(memory: COpaquePointer): CrossSlideThresholds = CrossSlideThresholds(fieldAt<FloatVar>(memory, 0L).value, fieldAt<FloatVar>(memory, 4L).value, fieldAt<FloatVar>(memory, 8L).value, fieldAt<FloatVar>(memory, 12L).value)
    }
}

private fun abiICrossSlidingEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICrossSlidingEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICrossSlidingEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICrossSlidingEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CrossSlidingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val pointerDeviceType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICrossSlidingEventArgs_6(ptr, out.ptr))
        out.value
    }
    val position: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICrossSlidingEventArgs_7(ptr, out))
        windows.foundation.Point.read(out)
    }
    val crossSlidingState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICrossSlidingEventArgs_8(ptr, out.ptr))
        out.value
    }
    val contactCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICrossSlidingEventArgs2_6(query(this@CrossSlidingEventArgs.ptr, guidOf(0xeefb7d48u, 0xc070u, 0x59f3u, 0x8dabbcaf621d8687uL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe9374738u, 0x6f88u, 0x41d9u, 0x872078e08e398349uL)
    }
}

object CrossSlidingState {
    const val Started: Int = 0
    const val Dragging: Int = 1
    const val Selecting: Int = 2
    const val SelectSpeedBumping: Int = 3
    const val SpeedBumping: Int = 4
    const val Rearranging: Int = 5
    const val Completed: Int = 6
}

private fun abiIDraggingEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDraggingEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDraggingEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDraggingEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DraggingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val pointerDeviceType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDraggingEventArgs_6(ptr, out.ptr))
        out.value
    }
    val position: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDraggingEventArgs_7(ptr, out))
        windows.foundation.Point.read(out)
    }
    val draggingState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDraggingEventArgs_8(ptr, out.ptr))
        out.value
    }
    val contactCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIDraggingEventArgs2_6(query(this@DraggingEventArgs.ptr, guidOf(0x71efdbf9u, 0x382au, 0x55cau, 0xb4b9008123c1bf1auL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1c905384u, 0x83cu, 0x4bd3u, 0xb559179cddeb33ecuL)
    }
}

object DraggingState {
    const val Started: Int = 0
    const val Continuing: Int = 1
    const val Completed: Int = 2
}

private fun abiIEdgeGestureStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EdgeGesture(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onStarting(handler: (windows.ui.input.EdgeGesture?, windows.ui.input.EdgeGestureEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xb62d7f11u, 0xc7b1u, 0x5bf0u, 0xa3473366252db4ceuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.EdgeGesture(it) }
            val p1 = lent(a1) { windows.ui.input.EdgeGestureEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onCompleted(handler: (windows.ui.input.EdgeGesture?, windows.ui.input.EdgeGestureEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0xb62d7f11u, 0xc7b1u, 0x5bf0u, 0xa3473366252db4ceuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.EdgeGesture(it) }
            val p1 = lent(a1) { windows.ui.input.EdgeGestureEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onCanceled(handler: (windows.ui.input.EdgeGesture?, windows.ui.input.EdgeGestureEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0xb62d7f11u, 0xc7b1u, 0x5bf0u, 0xa3473366252db4ceuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.EdgeGesture(it) }
            val p1 = lent(a1) { windows.ui.input.EdgeGestureEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x580d5292u, 0x2ab1u, 0x49aau, 0xa7f033bd3f8df9f1uL)
        fun getForCurrentView(): windows.ui.input.EdgeGesture? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEdgeGestureStatics_6(factory("Windows.UI.Input.EdgeGesture", guidOf(0xbc6a8519u, 0x18eeu, 0x4043u, 0x98394fc584d60a14uL)), out.ptr))
            out.value?.let { windows.ui.input.EdgeGesture(it) }
        }
    
    }
}

private fun abiIEdgeGestureEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EdgeGestureEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIEdgeGestureEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x44fa4a24u, 0x2d09u, 0x42e1u, 0x8b5e368208796a4cuL)
    }
}

object EdgeGestureKind {
    const val Touch: Int = 0
    const val Keyboard: Int = 1
    const val Mouse: Int = 2
}

private fun abiIGamepadNavigationConfiguration_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGamepadNavigationConfiguration_7(self: COpaquePointer?, a0: UByte, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIGamepadNavigationConfigurationStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGamepadNavigationConfigurationStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GamepadNavigationConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {
    val navigationEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGamepadNavigationConfiguration_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun trySetNavigationEnabled(enabled: Boolean): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGamepadNavigationConfiguration_7(ptr, (if (enabled) 1 else 0).toUByte(), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb8abab2du, 0xe7f5u, 0x59a7u, 0xa3d59746bfbf224duL)
        fun tryGetForCurrentProcess(): windows.ui.input.GamepadNavigationConfiguration? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGamepadNavigationConfigurationStatics_6(factory("Windows.UI.Input.GamepadNavigationConfiguration", guidOf(0x9c7c3e1du, 0x2affu, 0x5de0u, 0x88f1904acc561f68uL)), out.ptr))
            out.value?.let { windows.ui.input.GamepadNavigationConfiguration(it) }
        }
    
        val isSupported: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGamepadNavigationConfigurationStatics_7(factory("Windows.UI.Input.GamepadNavigationConfiguration", guidOf(0x9c7c3e1du, 0x2affu, 0x5de0u, 0x88f1904acc561f68uL)), out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

object GazeInputAccessStatus {
    const val Unspecified: Int = 0
    const val Allowed: Int = 1
    const val DeniedByUser: Int = 2
    const val DeniedBySystem: Int = 3
}

private fun abiIGestureRecognizer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGestureRecognizer_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIGestureRecognizer_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGestureRecognizer_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGestureRecognizer_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGestureRecognizer_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIGestureRecognizer_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGestureRecognizer_13(self: COpaquePointer?, a0: Long): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIGestureRecognizer_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGestureRecognizer_15(self: COpaquePointer?, a0: Float): Int = method(self, 15).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIGestureRecognizer_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGestureRecognizer_17(self: COpaquePointer?, a0: Float): Int = method(self, 17).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIGestureRecognizer_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGestureRecognizer_19(self: COpaquePointer?, a0: Float): Int = method(self, 19).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIGestureRecognizer_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGestureRecognizer_21(self: COpaquePointer?, a0: Float): Int = method(self, 21).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIGestureRecognizer_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGestureRecognizer_23(self: COpaquePointer?, a0: Float): Int = method(self, 23).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIGestureRecognizer_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGestureRecognizer_25(self: COpaquePointer?, a0: Float): Int = method(self, 25).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIGestureRecognizer_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGestureRecognizer_27(self: COpaquePointer?, a0: Float): Int = method(self, 27).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIGestureRecognizer_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGestureRecognizer_29(self: COpaquePointer?, a0: UByte): Int = method(self, 29).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIGestureRecognizer_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGestureRecognizer_31(self: COpaquePointer?, a0: Long): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIGestureRecognizer_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGestureRecognizer_33(self: COpaquePointer?, a0: UByte): Int = method(self, 33).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIGestureRecognizer_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGestureRecognizer_35(self: COpaquePointer?, a0: UByte): Int = method(self, 35).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIGestureRecognizer_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGestureRecognizer_37(self: COpaquePointer?, a0: UByte): Int = method(self, 37).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIGestureRecognizer_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGestureRecognizer_39(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIGestureRecognizer_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_PointerPoint: CValue<GUID> get() = guidOf(0xdfa655cfu, 0xfde7u, 0x5048u, 0xb4bfc909231b7edbuL)

private fun abiIVector_1_6_21838(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_21839(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_PointerPoint: CValue<GUID> get() = guidOf(0xf0f57411u, 0x7786u, 0x5174u, 0x87524c5e834b6da2uL)

private fun abiIVectorView_1_6_21840(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_21841(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_PointerPoint(ptr: COpaquePointer) : ComVector<windows.ui.input.PointerPoint?>(ptr) {
    override operator fun get(index: UInt): windows.ui.input.PointerPoint? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_21840(ptr, index, out.ptr))
        out.value?.let { windows.ui.input.PointerPoint(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_21841(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf0f57411u, 0x7786u, 0x5174u, 0x87524c5e834b6da2uL)
    }
}

private fun abiIVector_1_8_21842(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_21843(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_21844(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_21845(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_21846(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_21847(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_21848(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_PointerPoint(ptr: COpaquePointer) : ComVector<windows.ui.input.PointerPoint?>(ptr) {
    override operator fun get(index: UInt): windows.ui.input.PointerPoint? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_21838(ptr, index, out.ptr))
        out.value?.let { windows.ui.input.PointerPoint(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_21839(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.input.IVectorView_PointerPoint? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_21842(ptr, out.ptr))
        out.value?.let { windows.ui.input.IVectorView_PointerPoint(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.input.PointerPoint?): Unit = memScoped {
        checkHresult(abiIVector_1_10_21843(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.input.PointerPoint?): Unit = memScoped {
        checkHresult(abiIVector_1_11_21844(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_21845(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.input.PointerPoint?): Unit = memScoped {
        checkHresult(abiIVector_1_13_21846(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_21847(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_21848(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdfa655cfu, 0xfde7u, 0x5048u, 0xb4bfc909231b7edbuL)
    }
}

private fun abiIGestureRecognizer_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGestureRecognizer_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGestureRecognizer_43(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte, a2: UByte): Int = method(self, 43).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiIGestureRecognizer_44(self: COpaquePointer?): Int = method(self, 44).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIGestureRecognizer_45(self: COpaquePointer?): Int = method(self, 45).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIGestureRecognizer2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGestureRecognizer2_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIGestureRecognizer2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGestureRecognizer2_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIGestureRecognizer2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGestureRecognizer2_11(self: COpaquePointer?, a0: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIGestureRecognizer2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGestureRecognizer2_13(self: COpaquePointer?, a0: UInt): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIGestureRecognizer2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGestureRecognizer2_15(self: COpaquePointer?, a0: Float): Int = method(self, 15).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIGestureRecognizer2_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGestureRecognizer2_17(self: COpaquePointer?, a0: Long): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIGestureRecognizer2_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGestureRecognizer2_19(self: COpaquePointer?, a0: UInt): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIGestureRecognizer2_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGestureRecognizer2_21(self: COpaquePointer?, a0: UInt): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class GestureRecognizer(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Input.GestureRecognizer"))
    var gestureSettings: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIGestureRecognizer_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGestureRecognizer_7(ptr, value))
        }
    val isInertial: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGestureRecognizer_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isActive: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGestureRecognizer_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var showGestureFeedback: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGestureRecognizer_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIGestureRecognizer_11(ptr, (if (value) 1 else 0).toUByte()))
        }
    var pivotCenter: windows.foundation.Point
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIGestureRecognizer_12(ptr, out))
        windows.foundation.Point.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIGestureRecognizer_13(ptr, byValue(s0, 8L)))
        }
    var pivotRadius: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIGestureRecognizer_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGestureRecognizer_15(ptr, value))
        }
    var inertiaTranslationDeceleration: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIGestureRecognizer_16(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGestureRecognizer_17(ptr, value))
        }
    var inertiaRotationDeceleration: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIGestureRecognizer_18(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGestureRecognizer_19(ptr, value))
        }
    var inertiaExpansionDeceleration: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIGestureRecognizer_20(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGestureRecognizer_21(ptr, value))
        }
    var inertiaTranslationDisplacement: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIGestureRecognizer_22(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGestureRecognizer_23(ptr, value))
        }
    var inertiaRotationAngle: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIGestureRecognizer_24(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGestureRecognizer_25(ptr, value))
        }
    var inertiaExpansion: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIGestureRecognizer_26(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGestureRecognizer_27(ptr, value))
        }
    var manipulationExact: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGestureRecognizer_28(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIGestureRecognizer_29(ptr, (if (value) 1 else 0).toUByte()))
        }
    var crossSlideThresholds: windows.ui.input.CrossSlideThresholds
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIGestureRecognizer_30(ptr, out))
        windows.ui.input.CrossSlideThresholds.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiIGestureRecognizer_31(ptr, byValue(s0, 16L)))
        }
    var crossSlideHorizontally: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGestureRecognizer_32(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIGestureRecognizer_33(ptr, (if (value) 1 else 0).toUByte()))
        }
    var crossSlideExact: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGestureRecognizer_34(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIGestureRecognizer_35(ptr, (if (value) 1 else 0).toUByte()))
        }
    var autoProcessInertia: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGestureRecognizer_36(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIGestureRecognizer_37(ptr, (if (value) 1 else 0).toUByte()))
        }
    val mouseWheelParameters: windows.ui.input.MouseWheelParameters? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGestureRecognizer_38(ptr, out.ptr))
        out.value?.let { windows.ui.input.MouseWheelParameters(it) }
    }
    fun canBeDoubleTap(value0: windows.ui.input.PointerPoint?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGestureRecognizer_39(ptr, value0?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun processDownEvent(value0: windows.ui.input.PointerPoint?): Unit = memScoped {
        checkHresult(abiIGestureRecognizer_40(ptr, value0?.ptr))
        Unit
    }
    fun processMoveEvents(value0: Inspectable?): Unit = memScoped {
        val q0 = value0?.let { query(it.ptr, guidOf(0xdfa655cfu, 0xfde7u, 0x5048u, 0xb4bfc909231b7edbuL)) }
        checkHresult(abiIGestureRecognizer_41(ptr, q0))
        Unit
    }
    fun processUpEvent(value0: windows.ui.input.PointerPoint?): Unit = memScoped {
        checkHresult(abiIGestureRecognizer_42(ptr, value0?.ptr))
        Unit
    }
    fun processMouseWheelEvent(value0: windows.ui.input.PointerPoint?, isShiftKeyDown: Boolean, isControlKeyDown: Boolean): Unit = memScoped {
        checkHresult(abiIGestureRecognizer_43(ptr, value0?.ptr, (if (isShiftKeyDown) 1 else 0).toUByte(), (if (isControlKeyDown) 1 else 0).toUByte()))
        Unit
    }
    fun processInertia(): Unit = memScoped {
        checkHresult(abiIGestureRecognizer_44(ptr))
        Unit
    }
    fun completeGesture(): Unit = memScoped {
        checkHresult(abiIGestureRecognizer_45(ptr))
        Unit
    }
    fun onTapped(handler: (windows.ui.input.GestureRecognizer?, windows.ui.input.TappedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 46, 47, delegate2(guidOf(0x27f3ad57u, 0x8994u, 0x5712u, 0x8b83a93ba17c03c2uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.GestureRecognizer(it) }
            val p1 = lent(a1) { windows.ui.input.TappedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onRightTapped(handler: (windows.ui.input.GestureRecognizer?, windows.ui.input.RightTappedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 48, 49, delegate2(guidOf(0x8420d242u, 0xba34u, 0x5b17u, 0x92f38f767f1d0de4uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.GestureRecognizer(it) }
            val p1 = lent(a1) { windows.ui.input.RightTappedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onHolding(handler: (windows.ui.input.GestureRecognizer?, windows.ui.input.HoldingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 50, 51, delegate2(guidOf(0x27bdf5u, 0x6948u, 0x53f7u, 0xafbed4d8fe500febuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.GestureRecognizer(it) }
            val p1 = lent(a1) { windows.ui.input.HoldingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onDragging(handler: (windows.ui.input.GestureRecognizer?, windows.ui.input.DraggingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 52, 53, delegate2(guidOf(0xbe7cca42u, 0x98ddu, 0x5d72u, 0x9e91976113d7985euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.GestureRecognizer(it) }
            val p1 = lent(a1) { windows.ui.input.DraggingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onManipulationStarted(handler: (windows.ui.input.GestureRecognizer?, windows.ui.input.ManipulationStartedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 54, 55, delegate2(guidOf(0x110d75c8u, 0xba5eu, 0x5462u, 0x8b2d4a1582574b61uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.GestureRecognizer(it) }
            val p1 = lent(a1) { windows.ui.input.ManipulationStartedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onManipulationUpdated(handler: (windows.ui.input.GestureRecognizer?, windows.ui.input.ManipulationUpdatedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 56, 57, delegate2(guidOf(0xeb5216f5u, 0x20au, 0x5e40u, 0x9c4b48912c690e2duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.GestureRecognizer(it) }
            val p1 = lent(a1) { windows.ui.input.ManipulationUpdatedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onManipulationInertiaStarting(handler: (windows.ui.input.GestureRecognizer?, windows.ui.input.ManipulationInertiaStartingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 58, 59, delegate2(guidOf(0x350a72abu, 0x34a5u, 0x5193u, 0x913d3d4c5983842cuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.GestureRecognizer(it) }
            val p1 = lent(a1) { windows.ui.input.ManipulationInertiaStartingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onManipulationCompleted(handler: (windows.ui.input.GestureRecognizer?, windows.ui.input.ManipulationCompletedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 60, 61, delegate2(guidOf(0xc24f5605u, 0x3059u, 0x52ccu, 0xbdf37098146d34d7uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.GestureRecognizer(it) }
            val p1 = lent(a1) { windows.ui.input.ManipulationCompletedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onCrossSliding(handler: (windows.ui.input.GestureRecognizer?, windows.ui.input.CrossSlidingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 62, 63, delegate2(guidOf(0x1fc1eb70u, 0xc26u, 0x5cf0u, 0x9e50843a34083613uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.GestureRecognizer(it) }
            val p1 = lent(a1) { windows.ui.input.CrossSlidingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    var tapMinContactCount: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIGestureRecognizer2_6(query(this@GestureRecognizer.ptr, guidOf(0xd646097fu, 0x6ef7u, 0x5746u, 0x8ba88ff2206e6f3buL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGestureRecognizer2_7(query(this@GestureRecognizer.ptr, guidOf(0xd646097fu, 0x6ef7u, 0x5746u, 0x8ba88ff2206e6f3buL)), value))
        }
    var tapMaxContactCount: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIGestureRecognizer2_8(query(this@GestureRecognizer.ptr, guidOf(0xd646097fu, 0x6ef7u, 0x5746u, 0x8ba88ff2206e6f3buL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGestureRecognizer2_9(query(this@GestureRecognizer.ptr, guidOf(0xd646097fu, 0x6ef7u, 0x5746u, 0x8ba88ff2206e6f3buL)), value))
        }
    var holdMinContactCount: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIGestureRecognizer2_10(query(this@GestureRecognizer.ptr, guidOf(0xd646097fu, 0x6ef7u, 0x5746u, 0x8ba88ff2206e6f3buL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGestureRecognizer2_11(query(this@GestureRecognizer.ptr, guidOf(0xd646097fu, 0x6ef7u, 0x5746u, 0x8ba88ff2206e6f3buL)), value))
        }
    var holdMaxContactCount: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIGestureRecognizer2_12(query(this@GestureRecognizer.ptr, guidOf(0xd646097fu, 0x6ef7u, 0x5746u, 0x8ba88ff2206e6f3buL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGestureRecognizer2_13(query(this@GestureRecognizer.ptr, guidOf(0xd646097fu, 0x6ef7u, 0x5746u, 0x8ba88ff2206e6f3buL)), value))
        }
    var holdRadius: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIGestureRecognizer2_14(query(this@GestureRecognizer.ptr, guidOf(0xd646097fu, 0x6ef7u, 0x5746u, 0x8ba88ff2206e6f3buL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGestureRecognizer2_15(query(this@GestureRecognizer.ptr, guidOf(0xd646097fu, 0x6ef7u, 0x5746u, 0x8ba88ff2206e6f3buL)), value))
        }
    var holdStartDelay: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIGestureRecognizer2_16(query(this@GestureRecognizer.ptr, guidOf(0xd646097fu, 0x6ef7u, 0x5746u, 0x8ba88ff2206e6f3buL)), out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIGestureRecognizer2_17(query(this@GestureRecognizer.ptr, guidOf(0xd646097fu, 0x6ef7u, 0x5746u, 0x8ba88ff2206e6f3buL)), byValue(s0, 8L)))
        }
    var translationMinContactCount: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIGestureRecognizer2_18(query(this@GestureRecognizer.ptr, guidOf(0xd646097fu, 0x6ef7u, 0x5746u, 0x8ba88ff2206e6f3buL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGestureRecognizer2_19(query(this@GestureRecognizer.ptr, guidOf(0xd646097fu, 0x6ef7u, 0x5746u, 0x8ba88ff2206e6f3buL)), value))
        }
    var translationMaxContactCount: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIGestureRecognizer2_20(query(this@GestureRecognizer.ptr, guidOf(0xd646097fu, 0x6ef7u, 0x5746u, 0x8ba88ff2206e6f3buL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGestureRecognizer2_21(query(this@GestureRecognizer.ptr, guidOf(0xd646097fu, 0x6ef7u, 0x5746u, 0x8ba88ff2206e6f3buL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb47a37bfu, 0x3d6bu, 0x4f88u, 0x83e86dcb4012ffb0uL)
    }
}

object GestureSettings {
    const val None: Int = 0
    const val Tap: Int = 1
    const val DoubleTap: Int = 2
    const val Hold: Int = 4
    const val HoldWithMouse: Int = 8
    const val RightTap: Int = 16
    const val Drag: Int = 32
    const val ManipulationTranslateX: Int = 64
    const val ManipulationTranslateY: Int = 128
    const val ManipulationTranslateRailsX: Int = 256
    const val ManipulationTranslateRailsY: Int = 512
    const val ManipulationRotate: Int = 1024
    const val ManipulationScale: Int = 2048
    const val ManipulationTranslateInertia: Int = 4096
    const val ManipulationRotateInertia: Int = 8192
    const val ManipulationScaleInertia: Int = 16384
    const val CrossSlide: Int = 32768
    const val ManipulationMultipleFingerPanning: Int = 65536
}

private fun abiIHoldingEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHoldingEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHoldingEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHoldingEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHoldingEventArgs2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HoldingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val pointerDeviceType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHoldingEventArgs_6(ptr, out.ptr))
        out.value
    }
    val position: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIHoldingEventArgs_7(ptr, out))
        windows.foundation.Point.read(out)
    }
    val holdingState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHoldingEventArgs_8(ptr, out.ptr))
        out.value
    }
    val contactCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIHoldingEventArgs2_6(query(this@HoldingEventArgs.ptr, guidOf(0x141da9eau, 0x4c79u, 0x5674u, 0xafea493fdeb91f19uL)), out.ptr))
        out.value
    }
    val currentContactCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIHoldingEventArgs2_7(query(this@HoldingEventArgs.ptr, guidOf(0x141da9eau, 0x4c79u, 0x5674u, 0xafea493fdeb91f19uL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2bf755c5u, 0xe799u, 0x41b4u, 0xbb40242f40959b71uL)
    }
}

object HoldingState {
    const val Started: Int = 0
    const val Completed: Int = 1
    const val Canceled: Int = 2
}

private fun abiIPointerPointTransform_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerPointTransform_8(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

class IPointerPointTransform(ptr: COpaquePointer) : Inspectable(ptr) {
    val inverse: windows.ui.input.IPointerPointTransform? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPointerPointTransform_6(ptr, out.ptr))
        out.value?.let { windows.ui.input.IPointerPointTransform(it) }
    }
    fun transformBounds(rect: windows.foundation.Rect): windows.foundation.Rect = memScoped {
        val s0 = allocArray<LongVar>(2)
        rect.write(s0)
        val out = allocArray<LongVar>(2)
        checkHresult(abiIPointerPointTransform_8(ptr, byValue(s0, 16L), out))
        windows.foundation.Rect.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4d5fe14fu, 0xb87cu, 0x4028u, 0xbc9c59e9947fb056uL)
    }
}

private fun abiIInputActivationListener_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class InputActivationListener(ptr: COpaquePointer) : Inspectable(ptr) {
    val state: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInputActivationListener_6(ptr, out.ptr))
        out.value
    }
    fun onInputActivationChanged(handler: (windows.ui.input.InputActivationListener?, windows.ui.input.InputActivationListenerActivationChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 7, 8, delegate2(guidOf(0x27256541u, 0xca03u, 0x5192u, 0xbb2e8ef1daf0bdebuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.InputActivationListener(it) }
            val p1 = lent(a1) { windows.ui.input.InputActivationListenerActivationChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5d6d4ed2u, 0x28c7u, 0x5ae3u, 0xaa74c918a9f243cauL)
    }
}

private fun abiIInputActivationListenerActivationChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class InputActivationListenerActivationChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val state: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInputActivationListenerActivationChangedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7699b465u, 0x1dcfu, 0x5791u, 0xb4b96cafbeed2056uL)
    }
}

object InputActivationState {
    const val None: Int = 0
    const val Deactivated: Int = 1
    const val ActivatedNotForeground: Int = 2
    const val ActivatedInForeground: Int = 3
}

private fun abiIKeyboardDeliveryInterceptor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyboardDeliveryInterceptor_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIKeyboardDeliveryInterceptorStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class KeyboardDeliveryInterceptor(ptr: COpaquePointer) : Inspectable(ptr) {
    var isInterceptionEnabledWhenInForeground: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIKeyboardDeliveryInterceptor_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIKeyboardDeliveryInterceptor_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun onKeyDown(handler: (windows.ui.input.KeyboardDeliveryInterceptor?, windows.ui.core.KeyEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x2c1caf11u, 0x9d6fu, 0x5e0fu, 0xa9ea4c7c734d73d6uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.KeyboardDeliveryInterceptor(it) }
            val p1 = lent(a1) { windows.ui.core.KeyEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onKeyUp(handler: (windows.ui.input.KeyboardDeliveryInterceptor?, windows.ui.core.KeyEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x2c1caf11u, 0x9d6fu, 0x5e0fu, 0xa9ea4c7c734d73d6uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.KeyboardDeliveryInterceptor(it) }
            val p1 = lent(a1) { windows.ui.core.KeyEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb4baf068u, 0x8f49u, 0x446cu, 0x8db58c0ffe85cc9euL)
        fun getForCurrentView(): windows.ui.input.KeyboardDeliveryInterceptor? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKeyboardDeliveryInterceptorStatics_6(factory("Windows.UI.Input.KeyboardDeliveryInterceptor", guidOf(0xf9f63ba2u, 0xcebau, 0x4755u, 0x8a7e14c0ffecd239uL)), out.ptr))
            out.value?.let { windows.ui.input.KeyboardDeliveryInterceptor(it) }
        }
    
    }
}

private fun abiIManipulationCompletedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationCompletedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationCompletedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

data class ManipulationDelta(val translation: windows.foundation.Point, val scale: Float, val rotation: Float, val expansion: Float) {
    fun write(memory: COpaquePointer) {
        translation.write(shifted(memory, 0L))
        fieldAt<FloatVar>(memory, 8L).value = scale
        fieldAt<FloatVar>(memory, 12L).value = rotation
        fieldAt<FloatVar>(memory, 16L).value = expansion
    }

    companion object {
        fun read(memory: COpaquePointer): ManipulationDelta = ManipulationDelta(windows.foundation.Point.read(shifted(memory, 0L)), fieldAt<FloatVar>(memory, 8L).value, fieldAt<FloatVar>(memory, 12L).value, fieldAt<FloatVar>(memory, 16L).value)
    }
}

private fun abiIManipulationCompletedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

data class ManipulationVelocities(val linear: windows.foundation.Point, val angular: Float, val expansion: Float) {
    fun write(memory: COpaquePointer) {
        linear.write(shifted(memory, 0L))
        fieldAt<FloatVar>(memory, 8L).value = angular
        fieldAt<FloatVar>(memory, 12L).value = expansion
    }

    companion object {
        fun read(memory: COpaquePointer): ManipulationVelocities = ManipulationVelocities(windows.foundation.Point.read(shifted(memory, 0L)), fieldAt<FloatVar>(memory, 8L).value, fieldAt<FloatVar>(memory, 12L).value)
    }
}

private fun abiIManipulationCompletedEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationCompletedEventArgs2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ManipulationCompletedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val pointerDeviceType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIManipulationCompletedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val position: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIManipulationCompletedEventArgs_7(ptr, out))
        windows.foundation.Point.read(out)
    }
    val cumulative: windows.ui.input.ManipulationDelta get() = memScoped {
        val out = allocArray<LongVar>(3)
        checkHresult(abiIManipulationCompletedEventArgs_8(ptr, out))
        windows.ui.input.ManipulationDelta.read(out)
    }
    val velocities: windows.ui.input.ManipulationVelocities get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIManipulationCompletedEventArgs_9(ptr, out))
        windows.ui.input.ManipulationVelocities.read(out)
    }
    val contactCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIManipulationCompletedEventArgs2_6(query(this@ManipulationCompletedEventArgs.ptr, guidOf(0xf0c0dce7u, 0x30a9u, 0x5b96u, 0x886f6560a85e4757uL)), out.ptr))
        out.value
    }
    val currentContactCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIManipulationCompletedEventArgs2_7(query(this@ManipulationCompletedEventArgs.ptr, guidOf(0xf0c0dce7u, 0x30a9u, 0x5b96u, 0x886f6560a85e4757uL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb34ab22bu, 0xd19bu, 0x46ffu, 0x9f38dec7754bb9e7uL)
    }
}

private fun abiIManipulationInertiaStartingEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationInertiaStartingEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationInertiaStartingEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationInertiaStartingEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationInertiaStartingEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationInertiaStartingEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ManipulationInertiaStartingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val pointerDeviceType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIManipulationInertiaStartingEventArgs_6(ptr, out.ptr))
        out.value
    }
    val position: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIManipulationInertiaStartingEventArgs_7(ptr, out))
        windows.foundation.Point.read(out)
    }
    val delta: windows.ui.input.ManipulationDelta get() = memScoped {
        val out = allocArray<LongVar>(3)
        checkHresult(abiIManipulationInertiaStartingEventArgs_8(ptr, out))
        windows.ui.input.ManipulationDelta.read(out)
    }
    val cumulative: windows.ui.input.ManipulationDelta get() = memScoped {
        val out = allocArray<LongVar>(3)
        checkHresult(abiIManipulationInertiaStartingEventArgs_9(ptr, out))
        windows.ui.input.ManipulationDelta.read(out)
    }
    val velocities: windows.ui.input.ManipulationVelocities get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIManipulationInertiaStartingEventArgs_10(ptr, out))
        windows.ui.input.ManipulationVelocities.read(out)
    }
    val contactCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIManipulationInertiaStartingEventArgs2_6(query(this@ManipulationInertiaStartingEventArgs.ptr, guidOf(0xc25409b8u, 0xf9fau, 0x5a45u, 0xbd97dcbbb2201860uL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdd37a898u, 0x26bfu, 0x467au, 0x9ce5ccf3fb11371euL)
    }
}

private fun abiIManipulationStartedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationStartedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationStartedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationStartedEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ManipulationStartedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val pointerDeviceType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIManipulationStartedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val position: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIManipulationStartedEventArgs_7(ptr, out))
        windows.foundation.Point.read(out)
    }
    val cumulative: windows.ui.input.ManipulationDelta get() = memScoped {
        val out = allocArray<LongVar>(3)
        checkHresult(abiIManipulationStartedEventArgs_8(ptr, out))
        windows.ui.input.ManipulationDelta.read(out)
    }
    val contactCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIManipulationStartedEventArgs2_6(query(this@ManipulationStartedEventArgs.ptr, guidOf(0x2da3db4eu, 0xe583u, 0x5055u, 0xafaa16fd986531a6uL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xddec873eu, 0xcfceu, 0x4932u, 0x8c1d3c3d011a34c0uL)
    }
}

private fun abiIManipulationUpdatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationUpdatedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationUpdatedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationUpdatedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationUpdatedEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationUpdatedEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManipulationUpdatedEventArgs2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ManipulationUpdatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val pointerDeviceType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIManipulationUpdatedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val position: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIManipulationUpdatedEventArgs_7(ptr, out))
        windows.foundation.Point.read(out)
    }
    val delta: windows.ui.input.ManipulationDelta get() = memScoped {
        val out = allocArray<LongVar>(3)
        checkHresult(abiIManipulationUpdatedEventArgs_8(ptr, out))
        windows.ui.input.ManipulationDelta.read(out)
    }
    val cumulative: windows.ui.input.ManipulationDelta get() = memScoped {
        val out = allocArray<LongVar>(3)
        checkHresult(abiIManipulationUpdatedEventArgs_9(ptr, out))
        windows.ui.input.ManipulationDelta.read(out)
    }
    val velocities: windows.ui.input.ManipulationVelocities get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIManipulationUpdatedEventArgs_10(ptr, out))
        windows.ui.input.ManipulationVelocities.read(out)
    }
    val contactCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIManipulationUpdatedEventArgs2_6(query(this@ManipulationUpdatedEventArgs.ptr, guidOf(0xf3dfb96au, 0x3306u, 0x5903u, 0xa1c5ff9757a8689euL)), out.ptr))
        out.value
    }
    val currentContactCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIManipulationUpdatedEventArgs2_7(query(this@ManipulationUpdatedEventArgs.ptr, guidOf(0xf3dfb96au, 0x3306u, 0x5903u, 0xa1c5ff9757a8689euL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcb354ce5u, 0xabb8u, 0x4f9fu, 0xb3ce8181aa61ad82uL)
    }
}

private fun abiIMouseWheelParameters_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMouseWheelParameters_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIMouseWheelParameters_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMouseWheelParameters_9(self: COpaquePointer?, a0: Float): Int = method(self, 9).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIMouseWheelParameters_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMouseWheelParameters_11(self: COpaquePointer?, a0: Float): Int = method(self, 11).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIMouseWheelParameters_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMouseWheelParameters_13(self: COpaquePointer?, a0: Long): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class MouseWheelParameters(ptr: COpaquePointer) : Inspectable(ptr) {
    var charTranslation: windows.foundation.Point
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMouseWheelParameters_6(ptr, out))
        windows.foundation.Point.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIMouseWheelParameters_7(ptr, byValue(s0, 8L)))
        }
    var deltaScale: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIMouseWheelParameters_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMouseWheelParameters_9(ptr, value))
        }
    var deltaRotationAngle: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIMouseWheelParameters_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMouseWheelParameters_11(ptr, value))
        }
    var pageTranslation: windows.foundation.Point
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMouseWheelParameters_12(ptr, out))
        windows.foundation.Point.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIMouseWheelParameters_13(ptr, byValue(s0, 8L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xead0ca44u, 0x9dedu, 0x4037u, 0x81495e4cc2564468uL)
    }
}

private fun abiIPhysicalGestureRecognizer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhysicalGestureRecognizer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhysicalGestureRecognizer_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPhysicalGestureRecognizer_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhysicalGestureRecognizer_10(self: COpaquePointer?, a0: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPhysicalGestureRecognizer_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhysicalGestureRecognizer_12(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPhysicalGestureRecognizer_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhysicalGestureRecognizer_14(self: COpaquePointer?, a0: UInt): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPhysicalGestureRecognizer_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhysicalGestureRecognizer_16(self: COpaquePointer?, a0: UInt): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPhysicalGestureRecognizer_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhysicalGestureRecognizer_18(self: COpaquePointer?, a0: Float): Int = method(self, 18).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIPhysicalGestureRecognizer_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhysicalGestureRecognizer_20(self: COpaquePointer?, a0: Long): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIPhysicalGestureRecognizer_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhysicalGestureRecognizer_22(self: COpaquePointer?, a0: UInt): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPhysicalGestureRecognizer_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhysicalGestureRecognizer_24(self: COpaquePointer?, a0: UInt): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPhysicalGestureRecognizer_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhysicalGestureRecognizer_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhysicalGestureRecognizer_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhysicalGestureRecognizer_28(self: COpaquePointer?): Int = method(self, 28).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class PhysicalGestureRecognizer(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Input.PhysicalGestureRecognizer"))
    val isActive: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPhysicalGestureRecognizer_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var gestureSettings: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPhysicalGestureRecognizer_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPhysicalGestureRecognizer_8(ptr, value))
        }
    var tapMinContactCount: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPhysicalGestureRecognizer_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPhysicalGestureRecognizer_10(ptr, value))
        }
    var tapMaxContactCount: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPhysicalGestureRecognizer_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPhysicalGestureRecognizer_12(ptr, value))
        }
    var holdMinContactCount: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPhysicalGestureRecognizer_13(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPhysicalGestureRecognizer_14(ptr, value))
        }
    var holdMaxContactCount: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPhysicalGestureRecognizer_15(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPhysicalGestureRecognizer_16(ptr, value))
        }
    var holdRadius: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIPhysicalGestureRecognizer_17(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPhysicalGestureRecognizer_18(ptr, value))
        }
    var holdStartDelay: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPhysicalGestureRecognizer_19(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIPhysicalGestureRecognizer_20(ptr, byValue(s0, 8L)))
        }
    var translationMinContactCount: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPhysicalGestureRecognizer_21(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPhysicalGestureRecognizer_22(ptr, value))
        }
    var translationMaxContactCount: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPhysicalGestureRecognizer_23(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPhysicalGestureRecognizer_24(ptr, value))
        }
    fun processDownEvent(value0: windows.ui.input.PointerPoint?): Unit = memScoped {
        checkHresult(abiIPhysicalGestureRecognizer_25(ptr, value0?.ptr))
        Unit
    }
    fun processMoveEvents(value0: Inspectable?): Unit = memScoped {
        val q0 = value0?.let { query(it.ptr, guidOf(0xdfa655cfu, 0xfde7u, 0x5048u, 0xb4bfc909231b7edbuL)) }
        checkHresult(abiIPhysicalGestureRecognizer_26(ptr, q0))
        Unit
    }
    fun processUpEvent(value0: windows.ui.input.PointerPoint?): Unit = memScoped {
        checkHresult(abiIPhysicalGestureRecognizer_27(ptr, value0?.ptr))
        Unit
    }
    fun completeGesture(): Unit = memScoped {
        checkHresult(abiIPhysicalGestureRecognizer_28(ptr))
        Unit
    }
    fun onManipulationStarted(handler: (windows.ui.input.PhysicalGestureRecognizer?, windows.ui.input.ManipulationStartedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 29, 30, delegate2(guidOf(0x80fefaa0u, 0x335u, 0x5b09u, 0x8fe133854fe7e8c0uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.PhysicalGestureRecognizer(it) }
            val p1 = lent(a1) { windows.ui.input.ManipulationStartedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onManipulationUpdated(handler: (windows.ui.input.PhysicalGestureRecognizer?, windows.ui.input.ManipulationUpdatedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 31, 32, delegate2(guidOf(0xfd08d645u, 0x934u, 0x5c84u, 0xa498fe313030966duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.PhysicalGestureRecognizer(it) }
            val p1 = lent(a1) { windows.ui.input.ManipulationUpdatedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onManipulationCompleted(handler: (windows.ui.input.PhysicalGestureRecognizer?, windows.ui.input.ManipulationCompletedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 33, 34, delegate2(guidOf(0x7577ec2cu, 0x6f2bu, 0x5de1u, 0x8dbb205f02dc46e4uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.PhysicalGestureRecognizer(it) }
            val p1 = lent(a1) { windows.ui.input.ManipulationCompletedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onTapped(handler: (windows.ui.input.PhysicalGestureRecognizer?, windows.ui.input.TappedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 35, 36, delegate2(guidOf(0xdde6ff59u, 0xbe05u, 0x528au, 0x947cda5db69f8e6auL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.PhysicalGestureRecognizer(it) }
            val p1 = lent(a1) { windows.ui.input.TappedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onHolding(handler: (windows.ui.input.PhysicalGestureRecognizer?, windows.ui.input.HoldingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 37, 38, delegate2(guidOf(0xadaa5f37u, 0xba59u, 0x5c13u, 0x83e1811a8c1c26eeuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.PhysicalGestureRecognizer(it) }
            val p1 = lent(a1) { windows.ui.input.HoldingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79a29f4du, 0x32a6u, 0x5aa5u, 0xa99942b0b420c66duL)
    }
}

private fun abiIPointerPoint_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerPoint_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerPoint_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerPoint_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerPoint_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerPoint_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerPoint_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerPoint_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerPointPhysicalPosition_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerPointPhysicalPosition_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerPointStatics_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIPointerPointStatics_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIPointerPointStatics_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIPointerPointStatics_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

class PointerPoint(ptr: COpaquePointer) : Inspectable(ptr) {
    val pointerDevice: windows.devices.input.PointerDevice? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPointerPoint_6(ptr, out.ptr))
        out.value?.let { windows.devices.input.PointerDevice(it) }
    }
    val position: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPointerPoint_7(ptr, out))
        windows.foundation.Point.read(out)
    }
    val rawPosition: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPointerPoint_8(ptr, out))
        windows.foundation.Point.read(out)
    }
    val pointerId: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPointerPoint_9(ptr, out.ptr))
        out.value
    }
    val frameId: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPointerPoint_10(ptr, out.ptr))
        out.value
    }
    val timestamp: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIPointerPoint_11(ptr, out.ptr))
        out.value
    }
    val isInContact: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPointerPoint_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val properties: windows.ui.input.PointerPointProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPointerPoint_13(ptr, out.ptr))
        out.value?.let { windows.ui.input.PointerPointProperties(it) }
    }
    val isPhysicalPositionSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPointerPointPhysicalPosition_6(query(this@PointerPoint.ptr, guidOf(0x3185a3u, 0xa5e7u, 0x4859u, 0x9c0b89340204806cuL)), out.ptr))
        out.value.toInt() != 0
    }
    val physicalPosition: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPointerPointPhysicalPosition_7(query(this@PointerPoint.ptr, guidOf(0x3185a3u, 0xa5e7u, 0x4859u, 0x9c0b89340204806cuL)), out))
        windows.foundation.Point.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe995317du, 0x7296u, 0x42d9u, 0x8233c5be73b74a4auL)
        fun getCurrentPoint(pointerId: UInt): windows.ui.input.PointerPoint? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPointerPointStatics_6(factory("Windows.UI.Input.PointerPoint", guidOf(0xa506638du, 0x2a1au, 0x413eu, 0xbc759f38381cc069uL)), pointerId, out.ptr))
            out.value?.let { windows.ui.input.PointerPoint(it) }
        }
    
        fun getIntermediatePoints(pointerId: UInt): windows.ui.input.IVector_PointerPoint? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPointerPointStatics_7(factory("Windows.UI.Input.PointerPoint", guidOf(0xa506638du, 0x2a1au, 0x413eu, 0xbc759f38381cc069uL)), pointerId, out.ptr))
            out.value?.let { windows.ui.input.IVector_PointerPoint(it) }
        }
    
        fun getCurrentPoint(pointerId: UInt, transform: Inspectable?): windows.ui.input.PointerPoint? = memScoped {
            val q1 = transform?.let { query(it.ptr, guidOf(0x4d5fe14fu, 0xb87cu, 0x4028u, 0xbc9c59e9947fb056uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPointerPointStatics_8(factory("Windows.UI.Input.PointerPoint", guidOf(0xa506638du, 0x2a1au, 0x413eu, 0xbc759f38381cc069uL)), pointerId, q1, out.ptr))
            out.value?.let { windows.ui.input.PointerPoint(it) }
        }
    
        fun getIntermediatePoints(pointerId: UInt, transform: Inspectable?): windows.ui.input.IVector_PointerPoint? = memScoped {
            val q1 = transform?.let { query(it.ptr, guidOf(0x4d5fe14fu, 0xb87cu, 0x4028u, 0xbc9c59e9947fb056uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPointerPointStatics_9(factory("Windows.UI.Input.PointerPoint", guidOf(0xa506638du, 0x2a1au, 0x413eu, 0xbc759f38381cc069uL)), pointerId, q1, out.ptr))
            out.value?.let { windows.ui.input.IVector_PointerPoint(it) }
        }
    
    }
}

private fun abiIPointerPointProperties_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerPointProperties_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerPointProperties_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerPointProperties_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerPointProperties_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerPointProperties_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerPointProperties_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerPointProperties_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerPointProperties_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerPointProperties_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerPointProperties_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerPointProperties_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerPointProperties_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerPointProperties_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerPointProperties_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerPointProperties_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerPointProperties_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerPointProperties_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerPointProperties_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerPointProperties_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerPointProperties_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerPointProperties_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerPointProperties_28(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIPointerPointProperties_29(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

val IID_IReference_Single: CValue<GUID> get() = guidOf(0x719cc2bau, 0x3e76u, 0x5defu, 0x9f1a38d85a145ea8uL)

private fun abiIReference_1_6_21974(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_Single(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIReference_1_6_21974(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x719cc2bau, 0x3e76u, 0x5defu, 0x9f1a38d85a145ea8uL)
    }
}

private fun abiIPointerPointProperties2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PointerPointProperties(ptr: COpaquePointer) : Inspectable(ptr) {
    val pressure: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIPointerPointProperties_6(ptr, out.ptr))
        out.value
    }
    val isInverted: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPointerPointProperties_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isEraser: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPointerPointProperties_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val orientation: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIPointerPointProperties_9(ptr, out.ptr))
        out.value
    }
    val xTilt: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIPointerPointProperties_10(ptr, out.ptr))
        out.value
    }
    val yTilt: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIPointerPointProperties_11(ptr, out.ptr))
        out.value
    }
    val twist: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIPointerPointProperties_12(ptr, out.ptr))
        out.value
    }
    val contactRect: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIPointerPointProperties_13(ptr, out))
        windows.foundation.Rect.read(out)
    }
    val contactRectRaw: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIPointerPointProperties_14(ptr, out))
        windows.foundation.Rect.read(out)
    }
    val touchConfidence: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPointerPointProperties_15(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isLeftButtonPressed: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPointerPointProperties_16(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isRightButtonPressed: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPointerPointProperties_17(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isMiddleButtonPressed: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPointerPointProperties_18(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val mouseWheelDelta: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPointerPointProperties_19(ptr, out.ptr))
        out.value
    }
    val isHorizontalMouseWheel: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPointerPointProperties_20(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isPrimary: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPointerPointProperties_21(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isInRange: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPointerPointProperties_22(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isCanceled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPointerPointProperties_23(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isBarrelButtonPressed: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPointerPointProperties_24(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isXButton1Pressed: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPointerPointProperties_25(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isXButton2Pressed: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPointerPointProperties_26(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val pointerUpdateKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPointerPointProperties_27(ptr, out.ptr))
        out.value
    }
    fun hasUsage(usagePage: UInt, usageId: UInt): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPointerPointProperties_28(ptr, usagePage, usageId, out.ptr))
        out.value.toInt() != 0
    }
    fun getUsageValue(usagePage: UInt, usageId: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPointerPointProperties_29(ptr, usagePage, usageId, out.ptr))
        out.value
    }
    val zDistance: windows.ui.input.IReference_Single? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPointerPointProperties2_6(query(this@PointerPointProperties.ptr, guidOf(0x22c3433au, 0xc83bu, 0x41c0u, 0xa2965e232d64d6afuL)), out.ptr))
        out.value?.let { windows.ui.input.IReference_Single(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc79d8a4bu, 0xc163u, 0x4ee7u, 0x803f67ce79f9972duL)
    }
}

object PointerUpdateKind {
    const val Other: Int = 0
    const val LeftButtonPressed: Int = 1
    const val LeftButtonReleased: Int = 2
    const val RightButtonPressed: Int = 3
    const val RightButtonReleased: Int = 4
    const val MiddleButtonPressed: Int = 5
    const val MiddleButtonReleased: Int = 6
    const val XButton1Pressed: Int = 7
    const val XButton1Released: Int = 8
    const val XButton2Pressed: Int = 9
    const val XButton2Released: Int = 10
}

private fun abiIPointerVisualizationSettings_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerVisualizationSettings_6(self: COpaquePointer?, a0: UByte): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPointerVisualizationSettings_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerVisualizationSettings_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPointerVisualizationSettingsStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PointerVisualizationSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    var isContactFeedbackEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPointerVisualizationSettings_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPointerVisualizationSettings_6(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isBarrelButtonFeedbackEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPointerVisualizationSettings_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPointerVisualizationSettings_8(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4d1e6461u, 0x84f7u, 0x499du, 0xbd912a36e2b7aaa2uL)
        fun getForCurrentView(): windows.ui.input.PointerVisualizationSettings? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPointerVisualizationSettingsStatics_6(factory("Windows.UI.Input.PointerVisualizationSettings", guidOf(0x68870edbu, 0x165bu, 0x4214u, 0xb4f3584eca8c8a69uL)), out.ptr))
            out.value?.let { windows.ui.input.PointerVisualizationSettings(it) }
        }
    
    }
}

private fun abiIRadialController_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRadialController_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRadialController_8(self: COpaquePointer?, a0: Double): Int = method(self, 8).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIRadialController_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRadialController_10(self: COpaquePointer?, a0: UByte): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRadialControllerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRadialControllerStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RadialController(ptr: COpaquePointer) : Inspectable(ptr) {
    val menu: windows.ui.input.RadialControllerMenu? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRadialController_6(ptr, out.ptr))
        out.value?.let { windows.ui.input.RadialControllerMenu(it) }
    }
    var rotationResolutionInDegrees: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIRadialController_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIRadialController_8(ptr, value))
        }
    var useAutomaticHapticFeedback: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRadialController_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIRadialController_10(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun onScreenContactStarted(handler: (windows.ui.input.RadialController?, windows.ui.input.RadialControllerScreenContactStartedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0x1f2d584eu, 0x3ad8u, 0x5049u, 0xb4513a44a102fa82uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.RadialController(it) }
            val p1 = lent(a1) { windows.ui.input.RadialControllerScreenContactStartedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onScreenContactEnded(handler: (windows.ui.input.RadialController?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 13, 14, delegate2(guidOf(0x5e0f93b1u, 0xc2f2u, 0x5351u, 0x82aa6cf5f4c2d068uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.RadialController(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onScreenContactContinued(handler: (windows.ui.input.RadialController?, windows.ui.input.RadialControllerScreenContactContinuedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 15, 16, delegate2(guidOf(0x30579e67u, 0xfb4fu, 0x5d38u, 0x83b49cb610090defuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.RadialController(it) }
            val p1 = lent(a1) { windows.ui.input.RadialControllerScreenContactContinuedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onControlLost(handler: (windows.ui.input.RadialController?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 17, 18, delegate2(guidOf(0x5e0f93b1u, 0xc2f2u, 0x5351u, 0x82aa6cf5f4c2d068uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.RadialController(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onRotationChanged(handler: (windows.ui.input.RadialController?, windows.ui.input.RadialControllerRotationChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 19, 20, delegate2(guidOf(0x8fe73ac9u, 0x8a36u, 0x5152u, 0x815d03310ee8bf85uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.RadialController(it) }
            val p1 = lent(a1) { windows.ui.input.RadialControllerRotationChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onButtonClicked(handler: (windows.ui.input.RadialController?, windows.ui.input.RadialControllerButtonClickedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 21, 22, delegate2(guidOf(0xd09d9fccu, 0xedb8u, 0x56c0u, 0x856d70e477a9ddf3uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.RadialController(it) }
            val p1 = lent(a1) { windows.ui.input.RadialControllerButtonClickedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onControlAcquired(handler: (windows.ui.input.RadialController?, windows.ui.input.RadialControllerControlAcquiredEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 23, 24, delegate2(guidOf(0x4ec5f3fdu, 0xb217u, 0x5452u, 0xa2bd9725ce9f6675uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.RadialController(it) }
            val p1 = lent(a1) { windows.ui.input.RadialControllerControlAcquiredEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onButtonPressed(handler: (windows.ui.input.RadialController?, windows.ui.input.RadialControllerButtonPressedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@RadialController.ptr, guidOf(0x3d577effu, 0x4ceeu, 0x11e6u, 0xb535001bdc06ab3buL)), 6, 7, delegate2(guidOf(0x660bee4au, 0x4fedu, 0x5a62u, 0xaa5d8113b477bc69uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.RadialController(it) }
            val p1 = lent(a1) { windows.ui.input.RadialControllerButtonPressedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onButtonHolding(handler: (windows.ui.input.RadialController?, windows.ui.input.RadialControllerButtonHoldingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@RadialController.ptr, guidOf(0x3d577effu, 0x4ceeu, 0x11e6u, 0xb535001bdc06ab3buL)), 8, 9, delegate2(guidOf(0x4c44f2ffu, 0x3a4au, 0x51bau, 0xa01f9f2002471f59uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.RadialController(it) }
            val p1 = lent(a1) { windows.ui.input.RadialControllerButtonHoldingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onButtonReleased(handler: (windows.ui.input.RadialController?, windows.ui.input.RadialControllerButtonReleasedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@RadialController.ptr, guidOf(0x3d577effu, 0x4ceeu, 0x11e6u, 0xb535001bdc06ab3buL)), 10, 11, delegate2(guidOf(0xc22ff62cu, 0xc642u, 0x5d50u, 0x9340fe163122720cuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.RadialController(it) }
            val p1 = lent(a1) { windows.ui.input.RadialControllerButtonReleasedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3055d1c8u, 0xdf51u, 0x43d4u, 0xb23b0e1037467a09uL)
        fun isSupported(): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIRadialControllerStatics_6(factory("Windows.UI.Input.RadialController", guidOf(0xfaded0b7u, 0xb84cu, 0x4894u, 0x87aa8f25aa5f288buL)), out.ptr))
            out.value.toInt() != 0
        }
    
        fun createForCurrentView(): windows.ui.input.RadialController? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRadialControllerStatics_7(factory("Windows.UI.Input.RadialController", guidOf(0xfaded0b7u, 0xb84cu, 0x4894u, 0x87aa8f25aa5f288buL)), out.ptr))
            out.value?.let { windows.ui.input.RadialController(it) }
        }
    
    }
}

private fun abiIRadialControllerButtonClickedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRadialControllerButtonClickedEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RadialControllerButtonClickedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val contact: windows.ui.input.RadialControllerScreenContact? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRadialControllerButtonClickedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.input.RadialControllerScreenContact(it) }
    }
    val simpleHapticsController: windows.devices.haptics.SimpleHapticsController? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRadialControllerButtonClickedEventArgs2_6(query(this@RadialControllerButtonClickedEventArgs.ptr, guidOf(0x3d577ef3u, 0x3ceeu, 0x11e6u, 0xb535001bdc06ab3buL)), out.ptr))
        out.value?.let { windows.devices.haptics.SimpleHapticsController(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x206aa438u, 0xe651u, 0x11e5u, 0xbf622c27d7404e85uL)
    }
}

private fun abiIRadialControllerButtonHoldingEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRadialControllerButtonHoldingEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RadialControllerButtonHoldingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val contact: windows.ui.input.RadialControllerScreenContact? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRadialControllerButtonHoldingEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.input.RadialControllerScreenContact(it) }
    }
    val simpleHapticsController: windows.devices.haptics.SimpleHapticsController? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRadialControllerButtonHoldingEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.devices.haptics.SimpleHapticsController(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d577eeeu, 0x3ceeu, 0x11e6u, 0xb535001bdc06ab3buL)
    }
}

private fun abiIRadialControllerButtonPressedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRadialControllerButtonPressedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RadialControllerButtonPressedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val contact: windows.ui.input.RadialControllerScreenContact? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRadialControllerButtonPressedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.input.RadialControllerScreenContact(it) }
    }
    val simpleHapticsController: windows.devices.haptics.SimpleHapticsController? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRadialControllerButtonPressedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.devices.haptics.SimpleHapticsController(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d577eedu, 0x4ceeu, 0x11e6u, 0xb535001bdc06ab3buL)
    }
}

private fun abiIRadialControllerButtonReleasedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRadialControllerButtonReleasedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RadialControllerButtonReleasedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val contact: windows.ui.input.RadialControllerScreenContact? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRadialControllerButtonReleasedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.input.RadialControllerScreenContact(it) }
    }
    val simpleHapticsController: windows.devices.haptics.SimpleHapticsController? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRadialControllerButtonReleasedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.devices.haptics.SimpleHapticsController(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d577eefu, 0x3ceeu, 0x11e6u, 0xb535001bdc06ab3buL)
    }
}

val IID_IIterable_RadialControllerSystemMenuItemKind: CValue<GUID> get() = guidOf(0x4516010fu, 0xfd98u, 0x5e1du, 0xbf3faeaf79f1f3dauL)

val IID_IIterator_RadialControllerSystemMenuItemKind: CValue<GUID> get() = guidOf(0x3fbc1858u, 0xa43eu, 0x54dcu, 0xb0e28b098bddacf6uL)

private fun abiIIterator_1_6_21996(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_21997(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_21998(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_RadialControllerSystemMenuItemKind(ptr: COpaquePointer) : ComIterator<Int>(ptr) {
    override val current: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIIterator_1_6_21996(ptr, out.ptr))
        out.value
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_21997(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_21998(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3fbc1858u, 0xa43eu, 0x54dcu, 0xb0e28b098bddacf6uL)
    }
}

private fun abiIIterable_1_6_21999(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_RadialControllerSystemMenuItemKind(ptr: COpaquePointer) : ComIterable<Int>(ptr) {
    override fun first(): windows.ui.input.IIterator_RadialControllerSystemMenuItemKind? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_21999(ptr, out.ptr))
        out.value?.let { windows.ui.input.IIterator_RadialControllerSystemMenuItemKind(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4516010fu, 0xfd98u, 0x5e1du, 0xbf3faeaf79f1f3dauL)
    }
}

private fun abiIRadialControllerConfiguration_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRadialControllerConfiguration_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRadialControllerConfiguration_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIRadialControllerConfiguration2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRadialControllerConfiguration2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRadialControllerConfiguration2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRadialControllerConfiguration2_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRadialControllerConfigurationStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRadialControllerConfigurationStatics2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRadialControllerConfigurationStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRadialControllerConfigurationStatics2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRadialControllerConfigurationStatics2_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class RadialControllerConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {
    fun setDefaultMenuItems(buttons: Inspectable?): Unit = memScoped {
        val q0 = buttons?.let { query(it.ptr, guidOf(0x4516010fu, 0xfd98u, 0x5e1du, 0xbf3faeaf79f1f3dauL)) }
        checkHresult(abiIRadialControllerConfiguration_6(ptr, q0))
        Unit
    }
    fun resetToDefaultMenuItems(): Unit = memScoped {
        checkHresult(abiIRadialControllerConfiguration_7(ptr))
        Unit
    }
    fun trySelectDefaultMenuItem(type: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRadialControllerConfiguration_8(ptr, type, out.ptr))
        out.value.toInt() != 0
    }
    var activeControllerWhenMenuIsSuppressed: windows.ui.input.RadialController?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRadialControllerConfiguration2_7(query(this@RadialControllerConfiguration.ptr, guidOf(0x3d577ef7u, 0x3ceeu, 0x11e6u, 0xb535001bdc06ab3buL)), out.ptr))
        out.value?.let { windows.ui.input.RadialController(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIRadialControllerConfiguration2_6(query(this@RadialControllerConfiguration.ptr, guidOf(0x3d577ef7u, 0x3ceeu, 0x11e6u, 0xb535001bdc06ab3buL)), value?.ptr))
        }
    var isMenuSuppressed: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRadialControllerConfiguration2_9(query(this@RadialControllerConfiguration.ptr, guidOf(0x3d577ef7u, 0x3ceeu, 0x11e6u, 0xb535001bdc06ab3buL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIRadialControllerConfiguration2_8(query(this@RadialControllerConfiguration.ptr, guidOf(0x3d577ef7u, 0x3ceeu, 0x11e6u, 0xb535001bdc06ab3buL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa6b79ecbu, 0x6a52u, 0x4430u, 0x910c56370a9d6b42uL)
        fun getForCurrentView(): windows.ui.input.RadialControllerConfiguration? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRadialControllerConfigurationStatics_6(factory("Windows.UI.Input.RadialControllerConfiguration", guidOf(0x79b6b0e5u, 0x69au, 0x4486u, 0xa99d8db772b9642fuL)), out.ptr))
            out.value?.let { windows.ui.input.RadialControllerConfiguration(it) }
        }
    
        var appController: windows.ui.input.RadialController?
            get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRadialControllerConfigurationStatics2_7(factory("Windows.UI.Input.RadialControllerConfiguration", guidOf(0x53e08b17u, 0xe205u, 0x48d3u, 0x9caf80ff47c4d7c7uL)), out.ptr))
            out.value?.let { windows.ui.input.RadialController(it) }
        }
            set(value) = memScoped {
                checkHresult(abiIRadialControllerConfigurationStatics2_6(factory("Windows.UI.Input.RadialControllerConfiguration", guidOf(0x53e08b17u, 0xe205u, 0x48d3u, 0x9caf80ff47c4d7c7uL)), value?.ptr))
            }
    
        var isAppControllerEnabled: Boolean
            get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIRadialControllerConfigurationStatics2_9(factory("Windows.UI.Input.RadialControllerConfiguration", guidOf(0x53e08b17u, 0xe205u, 0x48d3u, 0x9caf80ff47c4d7c7uL)), out.ptr))
            out.value.toInt() != 0
        }
            set(value) = memScoped {
                checkHresult(abiIRadialControllerConfigurationStatics2_8(factory("Windows.UI.Input.RadialControllerConfiguration", guidOf(0x53e08b17u, 0xe205u, 0x48d3u, 0x9caf80ff47c4d7c7uL)), (if (value) 1 else 0).toUByte()))
            }
    
    }
}

private fun abiIRadialControllerControlAcquiredEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRadialControllerControlAcquiredEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRadialControllerControlAcquiredEventArgs2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RadialControllerControlAcquiredEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val contact: windows.ui.input.RadialControllerScreenContact? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRadialControllerControlAcquiredEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.input.RadialControllerScreenContact(it) }
    }
    val isButtonPressed: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRadialControllerControlAcquiredEventArgs2_6(query(this@RadialControllerControlAcquiredEventArgs.ptr, guidOf(0x3d577ef4u, 0x3ceeu, 0x11e6u, 0xb535001bdc06ab3buL)), out.ptr))
        out.value.toInt() != 0
    }
    val simpleHapticsController: windows.devices.haptics.SimpleHapticsController? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRadialControllerControlAcquiredEventArgs2_7(query(this@RadialControllerControlAcquiredEventArgs.ptr, guidOf(0x3d577ef4u, 0x3ceeu, 0x11e6u, 0xb535001bdc06ab3buL)), out.ptr))
        out.value?.let { windows.devices.haptics.SimpleHapticsController(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x206aa439u, 0xe651u, 0x11e5u, 0xbf622c27d7404e85uL)
    }
}

val IID_IVector_RadialControllerMenuItem: CValue<GUID> get() = guidOf(0xbfde94e7u, 0x70f8u, 0x5cc0u, 0x98e28c0f8ce524abuL)

val IID_IVectorView_RadialControllerMenuItem: CValue<GUID> get() = guidOf(0xb91a7342u, 0x3fcbu, 0x512bu, 0xaef1fda4712e5817uL)

class IVectorView_RadialControllerMenuItem(ptr: COpaquePointer) : ComVector<windows.ui.input.RadialControllerMenuItem?>(ptr) {
    override operator fun get(index: UInt): windows.ui.input.RadialControllerMenuItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_21840(ptr, index, out.ptr))
        out.value?.let { windows.ui.input.RadialControllerMenuItem(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_21841(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb91a7342u, 0x3fcbu, 0x512bu, 0xaef1fda4712e5817uL)
    }
}

class IVector_RadialControllerMenuItem(ptr: COpaquePointer) : ComVector<windows.ui.input.RadialControllerMenuItem?>(ptr) {
    override operator fun get(index: UInt): windows.ui.input.RadialControllerMenuItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_21838(ptr, index, out.ptr))
        out.value?.let { windows.ui.input.RadialControllerMenuItem(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_21839(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.input.IVectorView_RadialControllerMenuItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_21842(ptr, out.ptr))
        out.value?.let { windows.ui.input.IVectorView_RadialControllerMenuItem(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.input.RadialControllerMenuItem?): Unit = memScoped {
        checkHresult(abiIVector_1_10_21843(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.input.RadialControllerMenuItem?): Unit = memScoped {
        checkHresult(abiIVector_1_11_21844(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_21845(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.input.RadialControllerMenuItem?): Unit = memScoped {
        checkHresult(abiIVector_1_13_21846(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_21847(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_21848(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbfde94e7u, 0x70f8u, 0x5cc0u, 0x98e28c0f8ce524abuL)
    }
}

private fun abiIRadialControllerMenu_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRadialControllerMenu_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRadialControllerMenu_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRadialControllerMenu_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRadialControllerMenu_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRadialControllerMenu_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RadialControllerMenu(ptr: COpaquePointer) : Inspectable(ptr) {
    val items: windows.ui.input.IVector_RadialControllerMenuItem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRadialControllerMenu_6(ptr, out.ptr))
        out.value?.let { windows.ui.input.IVector_RadialControllerMenuItem(it) }
    }
    var isEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRadialControllerMenu_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIRadialControllerMenu_8(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun getSelectedMenuItem(): windows.ui.input.RadialControllerMenuItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRadialControllerMenu_9(ptr, out.ptr))
        out.value?.let { windows.ui.input.RadialControllerMenuItem(it) }
    }
    fun selectMenuItem(menuItem: windows.ui.input.RadialControllerMenuItem?): Unit = memScoped {
        checkHresult(abiIRadialControllerMenu_10(ptr, menuItem?.ptr))
        Unit
    }
    fun trySelectPreviouslySelectedMenuItem(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRadialControllerMenu_11(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8506b35du, 0xf640u, 0x4412u, 0xaba0bad077e5ea8auL)
    }
}

private fun abiIRadialControllerMenuItem_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRadialControllerMenuItem_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRadialControllerMenuItem_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRadialControllerMenuItemStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIRadialControllerMenuItemStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIRadialControllerMenuItemStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIRadialControllerMenuItemStatics2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

class RadialControllerMenuItem(ptr: COpaquePointer) : Inspectable(ptr) {
    val displayText: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRadialControllerMenuItem_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    var tag: Inspectable?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRadialControllerMenuItem_7(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIRadialControllerMenuItem_8(ptr, value?.ptr))
        }
    fun onInvoked(handler: (windows.ui.input.RadialControllerMenuItem?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0x5c90d6fbu, 0xe4f8u, 0x5be2u, 0x85449de33f82c41auL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.RadialControllerMenuItem(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc80fc98du, 0xad0bu, 0x4c9cu, 0x8f2f136a2373a6bauL)
        fun createFromIcon(displayText: String, icon: windows.storage.streams.RandomAccessStreamReference?): windows.ui.input.RadialControllerMenuItem? = memScoped {
            val h0 = hstringOf(displayText)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRadialControllerMenuItemStatics_6(factory("Windows.UI.Input.RadialControllerMenuItem", guidOf(0x249e0887u, 0xd842u, 0x4524u, 0x9df8e0d647edc887uL)), h0, icon?.ptr, out.ptr))
            out.value?.let { windows.ui.input.RadialControllerMenuItem(it) }
        }
    
        fun createFromKnownIcon(displayText: String, value0: Int): windows.ui.input.RadialControllerMenuItem? = memScoped {
            val h0 = hstringOf(displayText)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRadialControllerMenuItemStatics_7(factory("Windows.UI.Input.RadialControllerMenuItem", guidOf(0x249e0887u, 0xd842u, 0x4524u, 0x9df8e0d647edc887uL)), h0, value0, out.ptr))
            out.value?.let { windows.ui.input.RadialControllerMenuItem(it) }
        }
    
        fun createFromFontGlyph(displayText: String, glyph: String, fontFamily: String): windows.ui.input.RadialControllerMenuItem? = memScoped {
            val h0 = hstringOf(displayText)
            val h1 = hstringOf(glyph)
            val h2 = hstringOf(fontFamily)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRadialControllerMenuItemStatics2_6(factory("Windows.UI.Input.RadialControllerMenuItem", guidOf(0xcbb70beu, 0x7e3eu, 0x48bdu, 0xbe042c7fcaa9c1ffuL)), h0, h1, h2, out.ptr))
            out.value?.let { windows.ui.input.RadialControllerMenuItem(it) }
        }
    
        fun createFromFontGlyph(displayText: String, glyph: String, fontFamily: String, fontUri: windows.foundation.Uri?): windows.ui.input.RadialControllerMenuItem? = memScoped {
            val h0 = hstringOf(displayText)
            val h1 = hstringOf(glyph)
            val h2 = hstringOf(fontFamily)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRadialControllerMenuItemStatics2_7(factory("Windows.UI.Input.RadialControllerMenuItem", guidOf(0xcbb70beu, 0x7e3eu, 0x48bdu, 0xbe042c7fcaa9c1ffuL)), h0, h1, h2, fontUri?.ptr, out.ptr))
            out.value?.let { windows.ui.input.RadialControllerMenuItem(it) }
        }
    
    }
}

object RadialControllerMenuKnownIcon {
    const val Scroll: Int = 0
    const val Zoom: Int = 1
    const val UndoRedo: Int = 2
    const val Volume: Int = 3
    const val NextPreviousTrack: Int = 4
    const val Ruler: Int = 5
    const val InkColor: Int = 6
    const val InkThickness: Int = 7
    const val PenType: Int = 8
}

private fun abiIRadialControllerRotationChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRadialControllerRotationChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRadialControllerRotationChangedEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRadialControllerRotationChangedEventArgs2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RadialControllerRotationChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val rotationDeltaInDegrees: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIRadialControllerRotationChangedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val contact: windows.ui.input.RadialControllerScreenContact? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRadialControllerRotationChangedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.ui.input.RadialControllerScreenContact(it) }
    }
    val isButtonPressed: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRadialControllerRotationChangedEventArgs2_6(query(this@RadialControllerRotationChangedEventArgs.ptr, guidOf(0x3d577eecu, 0x4ceeu, 0x11e6u, 0xb535001bdc06ab3buL)), out.ptr))
        out.value.toInt() != 0
    }
    val simpleHapticsController: windows.devices.haptics.SimpleHapticsController? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRadialControllerRotationChangedEventArgs2_7(query(this@RadialControllerRotationChangedEventArgs.ptr, guidOf(0x3d577eecu, 0x4ceeu, 0x11e6u, 0xb535001bdc06ab3buL)), out.ptr))
        out.value?.let { windows.devices.haptics.SimpleHapticsController(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x206aa435u, 0xe651u, 0x11e5u, 0xbf622c27d7404e85uL)
    }
}

private fun abiIRadialControllerScreenContact_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRadialControllerScreenContact_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RadialControllerScreenContact(ptr: COpaquePointer) : Inspectable(ptr) {
    val bounds: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIRadialControllerScreenContact_6(ptr, out))
        windows.foundation.Rect.read(out)
    }
    val position: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIRadialControllerScreenContact_7(ptr, out))
        windows.foundation.Point.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x206aa434u, 0xe651u, 0x11e5u, 0xbf622c27d7404e85uL)
    }
}

private fun abiIRadialControllerScreenContactContinuedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRadialControllerScreenContactContinuedEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRadialControllerScreenContactContinuedEventArgs2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RadialControllerScreenContactContinuedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val contact: windows.ui.input.RadialControllerScreenContact? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRadialControllerScreenContactContinuedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.input.RadialControllerScreenContact(it) }
    }
    val isButtonPressed: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRadialControllerScreenContactContinuedEventArgs2_6(query(this@RadialControllerScreenContactContinuedEventArgs.ptr, guidOf(0x3d577ef1u, 0x3ceeu, 0x11e6u, 0xb535001bdc06ab3buL)), out.ptr))
        out.value.toInt() != 0
    }
    val simpleHapticsController: windows.devices.haptics.SimpleHapticsController? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRadialControllerScreenContactContinuedEventArgs2_7(query(this@RadialControllerScreenContactContinuedEventArgs.ptr, guidOf(0x3d577ef1u, 0x3ceeu, 0x11e6u, 0xb535001bdc06ab3buL)), out.ptr))
        out.value?.let { windows.devices.haptics.SimpleHapticsController(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x206aa437u, 0xe651u, 0x11e5u, 0xbf622c27d7404e85uL)
    }
}

private fun abiIRadialControllerScreenContactEndedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRadialControllerScreenContactEndedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RadialControllerScreenContactEndedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val isButtonPressed: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRadialControllerScreenContactEndedEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val simpleHapticsController: windows.devices.haptics.SimpleHapticsController? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRadialControllerScreenContactEndedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.devices.haptics.SimpleHapticsController(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d577ef2u, 0x3ceeu, 0x11e6u, 0xb535001bdc06ab3buL)
    }
}

private fun abiIRadialControllerScreenContactStartedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRadialControllerScreenContactStartedEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRadialControllerScreenContactStartedEventArgs2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RadialControllerScreenContactStartedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val contact: windows.ui.input.RadialControllerScreenContact? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRadialControllerScreenContactStartedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.input.RadialControllerScreenContact(it) }
    }
    val isButtonPressed: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRadialControllerScreenContactStartedEventArgs2_6(query(this@RadialControllerScreenContactStartedEventArgs.ptr, guidOf(0x3d577ef0u, 0x3ceeu, 0x11e6u, 0xb535001bdc06ab3buL)), out.ptr))
        out.value.toInt() != 0
    }
    val simpleHapticsController: windows.devices.haptics.SimpleHapticsController? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRadialControllerScreenContactStartedEventArgs2_7(query(this@RadialControllerScreenContactStartedEventArgs.ptr, guidOf(0x3d577ef0u, 0x3ceeu, 0x11e6u, 0xb535001bdc06ab3buL)), out.ptr))
        out.value?.let { windows.devices.haptics.SimpleHapticsController(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x206aa436u, 0xe651u, 0x11e5u, 0xbf622c27d7404e85uL)
    }
}

object RadialControllerSystemMenuItemKind {
    const val Scroll: Int = 0
    const val Zoom: Int = 1
    const val UndoRedo: Int = 2
    const val Volume: Int = 3
    const val NextPreviousTrack: Int = 4
}

private fun abiIRightTappedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRightTappedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRightTappedEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RightTappedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val pointerDeviceType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIRightTappedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val position: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIRightTappedEventArgs_7(ptr, out))
        windows.foundation.Point.read(out)
    }
    val contactCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIRightTappedEventArgs2_6(query(this@RightTappedEventArgs.ptr, guidOf(0x61c7b7bbu, 0x9f57u, 0x5857u, 0xa33cc58c3dfa959euL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4cbf40bdu, 0xaf7au, 0x4a36u, 0x9476b1dce141709auL)
    }
}

private fun abiISystemButtonEventControllerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class SystemButtonEventController(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onSystemFunctionButtonPressed(handler: (windows.ui.input.SystemButtonEventController?, windows.ui.input.SystemFunctionButtonEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xb19c7b2au, 0xa907u, 0x5297u, 0x8279adba1140218duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.SystemButtonEventController(it) }
            val p1 = lent(a1) { windows.ui.input.SystemFunctionButtonEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onSystemFunctionButtonReleased(handler: (windows.ui.input.SystemButtonEventController?, windows.ui.input.SystemFunctionButtonEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0xb19c7b2au, 0xa907u, 0x5297u, 0x8279adba1140218duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.SystemButtonEventController(it) }
            val p1 = lent(a1) { windows.ui.input.SystemFunctionButtonEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onSystemFunctionLockChanged(handler: (windows.ui.input.SystemButtonEventController?, windows.ui.input.SystemFunctionLockChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x52c14f10u, 0xff66u, 0x5358u, 0xbbfe022df20e79eauL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.SystemButtonEventController(it) }
            val p1 = lent(a1) { windows.ui.input.SystemFunctionLockChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onSystemFunctionLockIndicatorChanged(handler: (windows.ui.input.SystemButtonEventController?, windows.ui.input.SystemFunctionLockIndicatorChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0xe0846333u, 0x428u, 0x5440u, 0x93d71829d3ca674fuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.SystemButtonEventController(it) }
            val p1 = lent(a1) { windows.ui.input.SystemFunctionLockIndicatorChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x59b893a9u, 0x73bcu, 0x52b5u, 0xba4182511b2cb46cuL)
        fun createForDispatcherQueue(queue: windows.system.DispatcherQueue?): windows.ui.input.SystemButtonEventController? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISystemButtonEventControllerStatics_6(factory("Windows.UI.Input.SystemButtonEventController", guidOf(0x632fb07bu, 0x20bdu, 0x5e15u, 0xaf4a00dbf2064ffauL)), queue?.ptr, out.ptr))
            out.value?.let { windows.ui.input.SystemButtonEventController(it) }
        }
    
    }
}

private fun abiISystemFunctionButtonEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemFunctionButtonEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemFunctionButtonEventArgs_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class SystemFunctionButtonEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val timestamp: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiISystemFunctionButtonEventArgs_6(ptr, out.ptr))
        out.value
    }
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISystemFunctionButtonEventArgs_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISystemFunctionButtonEventArgs_8(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4833896fu, 0x80d1u, 0x5dd6u, 0x92a762a508ffef5auL)
    }
}

private fun abiISystemFunctionLockChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemFunctionLockChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemFunctionLockChangedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemFunctionLockChangedEventArgs_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class SystemFunctionLockChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val timestamp: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiISystemFunctionLockChangedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val isLocked: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISystemFunctionLockChangedEventArgs_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISystemFunctionLockChangedEventArgs_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISystemFunctionLockChangedEventArgs_9(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcd040608u, 0xfcf9u, 0x585cu, 0xbeabf1d2eaf364abuL)
    }
}

private fun abiISystemFunctionLockIndicatorChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemFunctionLockIndicatorChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemFunctionLockIndicatorChangedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemFunctionLockIndicatorChangedEventArgs_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class SystemFunctionLockIndicatorChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val timestamp: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiISystemFunctionLockIndicatorChangedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val isIndicatorOn: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISystemFunctionLockIndicatorChangedEventArgs_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISystemFunctionLockIndicatorChangedEventArgs_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISystemFunctionLockIndicatorChangedEventArgs_9(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb212b94eu, 0x7a6fu, 0x58aeu, 0xb304bae61d0371b9uL)
    }
}

private fun abiITappedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITappedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITappedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITappedEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TappedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val pointerDeviceType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITappedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val position: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiITappedEventArgs_7(ptr, out))
        windows.foundation.Point.read(out)
    }
    val tapCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiITappedEventArgs_8(ptr, out.ptr))
        out.value
    }
    val contactCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiITappedEventArgs2_6(query(this@TappedEventArgs.ptr, guidOf(0x294388f2u, 0x177eu, 0x51d5u, 0xbe56ee0866fa968cuL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcfa126e4u, 0x253au, 0x4c3cu, 0x953b395c37aed309uL)
    }
}

private fun abiITouchpadGesturesController_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITouchpadGesturesController_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITouchpadGesturesController_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITouchpadGesturesController_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITouchpadGesturesControllerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITouchpadGesturesControllerStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TouchpadGesturesController(ptr: COpaquePointer) : Inspectable(ptr) {
    var enabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITouchpadGesturesController_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiITouchpadGesturesController_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var supportedGestures: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiITouchpadGesturesController_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITouchpadGesturesController_9(ptr, value))
        }
    fun onPointerPressed(handler: (windows.ui.input.TouchpadGesturesController?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0xb05a28cu, 0x2064u, 0x5b06u, 0x94f3324fb004ece0uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.TouchpadGesturesController(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerMoved(handler: (windows.ui.input.TouchpadGesturesController?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0xb05a28cu, 0x2064u, 0x5b06u, 0x94f3324fb004ece0uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.TouchpadGesturesController(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerReleased(handler: (windows.ui.input.TouchpadGesturesController?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0xb05a28cu, 0x2064u, 0x5b06u, 0x94f3324fb004ece0uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.TouchpadGesturesController(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onGlobalActionPerformed(handler: (windows.ui.input.TouchpadGesturesController?, windows.ui.input.TouchpadGlobalActionEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 16, 17, delegate2(guidOf(0x3fdb14d0u, 0xc3b2u, 0x576eu, 0xb900aaa14e0ff77cuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.TouchpadGesturesController(it) }
            val p1 = lent(a1) { windows.ui.input.TouchpadGlobalActionEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x28c13cddu, 0xe068u, 0x549fu, 0x89c61a440c6fc327uL)
        fun isSupported(): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiITouchpadGesturesControllerStatics_6(factory("Windows.UI.Input.TouchpadGesturesController", guidOf(0x207ef171u, 0x1a73u, 0x51cdu, 0xa6948840e09dbafauL)), out.ptr))
            out.value.toInt() != 0
        }
    
        fun createForProcess(): windows.ui.input.TouchpadGesturesController? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITouchpadGesturesControllerStatics_7(factory("Windows.UI.Input.TouchpadGesturesController", guidOf(0x207ef171u, 0x1a73u, 0x51cdu, 0xa6948840e09dbafauL)), out.ptr))
            out.value?.let { windows.ui.input.TouchpadGesturesController(it) }
        }
    
    }
}

object TouchpadGlobalAction {
    const val ThreeFingerTap: Int = 0
    const val FourFingerTap: Int = 1
    const val FiveFingerTap: Int = 2
    const val ThreeFingerPress: Int = 3
    const val FourFingerPress: Int = 4
    const val FiveFingerPress: Int = 5
    const val ThreeFingerRelease: Int = 6
    const val FourFingerRelease: Int = 7
    const val FiveFingerRelease: Int = 8
}

private fun abiITouchpadGlobalActionEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITouchpadGlobalActionEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TouchpadGlobalActionEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val action: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITouchpadGlobalActionEventArgs_6(ptr, out.ptr))
        out.value
    }
    val pointerDevice: windows.devices.input.PointerDevice? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITouchpadGlobalActionEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.devices.input.PointerDevice(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6edad206u, 0xe4e3u, 0x5f39u, 0x9d138575e8e2a12buL)
    }
}

object TouchpadGlobalGestureKinds {
    const val None: Int = 0
    const val ThreeFingerManipulations: Int = 1
    const val FourFingerManipulations: Int = 2
    const val FiveFingerManipulations: Int = 4
    const val ThreeFingerActions: Int = 8
    const val FourFingerActions: Int = 16
    const val FiveFingerActions: Int = 32
}

