@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.input.inking.core

import kotlinx.cinterop.*
import windows.runtime.*

val IID_IIterable_InkPoint: CValue<GUID> get() = guidOf(0x630c0efu, 0xa4e2u, 0x5af6u, 0xb2e98e042e294e17uL)

val IID_IIterator_InkPoint: CValue<GUID> get() = guidOf(0x47415452u, 0xdb79u, 0x567eu, 0x84d5e9912330f944uL)

private fun abiIIterator_1_6_22289(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_22290(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_22291(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_InkPoint(ptr: COpaquePointer) : ComIterator<windows.ui.input.inking.InkPoint?>(ptr) {
    override val current: windows.ui.input.inking.InkPoint? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_22289(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.InkPoint(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_22290(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_22291(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x47415452u, 0xdb79u, 0x567eu, 0x84d5e9912330f944uL)
    }
}

private fun abiIIterable_1_6_22292(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_InkPoint(ptr: COpaquePointer) : ComIterable<windows.ui.input.inking.InkPoint?>(ptr) {
    override fun first(): windows.ui.input.inking.core.IIterator_InkPoint? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_22292(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.core.IIterator_InkPoint(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x630c0efu, 0xa4e2u, 0x5af6u, 0xb2e98e042e294e17uL)
    }
}

private fun abiICoreIncrementalInkStroke_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICoreIncrementalInkStroke_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreIncrementalInkStroke_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreIncrementalInkStroke_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreIncrementalInkStroke_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreIncrementalInkStrokeFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

class CoreIncrementalInkStroke(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(drawingAttributes: windows.ui.input.inking.InkDrawingAttributes?, pointTransform: windows.foundation.numerics.Matrix3x2) : this(newCoreIncrementalInkStroke0(drawingAttributes, pointTransform))
    fun appendInkPoints(inkPoints: Inspectable?): windows.foundation.Rect = memScoped {
        val q0 = inkPoints?.let { query(it.ptr, guidOf(0x630c0efu, 0xa4e2u, 0x5af6u, 0xb2e98e042e294e17uL)) }
        val out = allocArray<LongVar>(2)
        checkHresult(abiICoreIncrementalInkStroke_6(ptr, q0, out))
        windows.foundation.Rect.read(out)
    }
    fun createInkStroke(): windows.ui.input.inking.InkStroke? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreIncrementalInkStroke_7(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.InkStroke(it) }
    }
    val drawingAttributes: windows.ui.input.inking.InkDrawingAttributes? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreIncrementalInkStroke_8(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.InkDrawingAttributes(it) }
    }
    val pointTransform: windows.foundation.numerics.Matrix3x2 get() = memScoped {
        val out = allocArray<LongVar>(3)
        checkHresult(abiICoreIncrementalInkStroke_9(ptr, out))
        windows.foundation.numerics.Matrix3x2.read(out)
    }
    val boundingRect: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiICoreIncrementalInkStroke_10(ptr, out))
        windows.foundation.Rect.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfda015d3u, 0x9d66u, 0x4f7du, 0xa57fcc70b9cfaa76uL)
    }
}

private fun newCoreIncrementalInkStroke0(drawingAttributes: windows.ui.input.inking.InkDrawingAttributes?, pointTransform: windows.foundation.numerics.Matrix3x2): COpaquePointer = memScoped {
    val s1 = allocArray<LongVar>(3)
    pointTransform.write(s1)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiICoreIncrementalInkStrokeFactory_6(factory("Windows.UI.Input.Inking.Core.CoreIncrementalInkStroke", guidOf(0xd7c59f46u, 0x8da8u, 0x4f70u, 0x9751e53bb6df4596uL)), drawingAttributes?.ptr, byValue(s1, 24L), out.ptr))
    out.value!!
}

private fun abiICoreInkIndependentInputSource_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreInkIndependentInputSource2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreInkIndependentInputSource2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreInkIndependentInputSourceStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class CoreInkIndependentInputSource(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onPointerEntering(handler: (windows.ui.input.inking.core.CoreInkIndependentInputSource?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xb83fbe98u, 0x882au, 0x5b69u, 0xbd1cc66690707fefuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.inking.core.CoreInkIndependentInputSource(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerHovering(handler: (windows.ui.input.inking.core.CoreInkIndependentInputSource?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0xb83fbe98u, 0x882au, 0x5b69u, 0xbd1cc66690707fefuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.inking.core.CoreInkIndependentInputSource(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerExiting(handler: (windows.ui.input.inking.core.CoreInkIndependentInputSource?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0xb83fbe98u, 0x882au, 0x5b69u, 0xbd1cc66690707fefuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.inking.core.CoreInkIndependentInputSource(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerPressing(handler: (windows.ui.input.inking.core.CoreInkIndependentInputSource?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0xb83fbe98u, 0x882au, 0x5b69u, 0xbd1cc66690707fefuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.inking.core.CoreInkIndependentInputSource(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerMoving(handler: (windows.ui.input.inking.core.CoreInkIndependentInputSource?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0xb83fbe98u, 0x882au, 0x5b69u, 0xbd1cc66690707fefuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.inking.core.CoreInkIndependentInputSource(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerReleasing(handler: (windows.ui.input.inking.core.CoreInkIndependentInputSource?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 16, 17, delegate2(guidOf(0xb83fbe98u, 0x882au, 0x5b69u, 0xbd1cc66690707fefuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.inking.core.CoreInkIndependentInputSource(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerLost(handler: (windows.ui.input.inking.core.CoreInkIndependentInputSource?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 18, 19, delegate2(guidOf(0xb83fbe98u, 0x882au, 0x5b69u, 0xbd1cc66690707fefuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.inking.core.CoreInkIndependentInputSource(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val inkPresenter: windows.ui.input.inking.InkPresenter? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreInkIndependentInputSource_20(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.InkPresenter(it) }
    }
    var pointerCursor: windows.ui.core.CoreCursor?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreInkIndependentInputSource2_6(query(this@CoreInkIndependentInputSource.ptr, guidOf(0x2846b012u, 0xb59u, 0x5bb9u, 0xa3c5becb7cf03a33uL)), out.ptr))
        out.value?.let { windows.ui.core.CoreCursor(it) }
    }
        set(value) = memScoped {
            checkHresult(abiICoreInkIndependentInputSource2_7(query(this@CoreInkIndependentInputSource.ptr, guidOf(0x2846b012u, 0xb59u, 0x5bb9u, 0xa3c5becb7cf03a33uL)), value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x39b38da9u, 0x7639u, 0x4499u, 0xa5b5191d00e35b16uL)
        fun create(inkPresenter: windows.ui.input.inking.InkPresenter?): windows.ui.input.inking.core.CoreInkIndependentInputSource? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICoreInkIndependentInputSourceStatics_6(factory("Windows.UI.Input.Inking.Core.CoreInkIndependentInputSource", guidOf(0x73e6011bu, 0x80c0u, 0x4dfbu, 0x9b6610ba7f3f9c84uL)), inkPresenter?.ptr, out.ptr))
            out.value?.let { windows.ui.input.inking.core.CoreInkIndependentInputSource(it) }
        }
    
    }
}

private fun abiICoreInkPresenterHost_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreInkPresenterHost_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreInkPresenterHost_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CoreInkPresenterHost(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Input.Inking.Core.CoreInkPresenterHost"))
    val inkPresenter: windows.ui.input.inking.InkPresenter? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreInkPresenterHost_6(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.InkPresenter(it) }
    }
    var rootVisual: windows.ui.composition.ContainerVisual?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreInkPresenterHost_7(ptr, out.ptr))
        out.value?.let { windows.ui.composition.ContainerVisual(it) }
    }
        set(value) = memScoped {
            checkHresult(abiICoreInkPresenterHost_8(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x396e89e6u, 0x7d55u, 0x4617u, 0x9e5868c70c9169b9uL)
    }
}

object CoreWetStrokeDisposition {
    const val Inking: Int = 0
    const val Completed: Int = 1
    const val Canceled: Int = 2
}

val IID_IVector_InkPoint: CValue<GUID> get() = guidOf(0x10c47202u, 0x47abu, 0x58bcu, 0x91ded5000f1a74c0uL)

private fun abiIVector_1_6_22306(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_22307(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_InkPoint: CValue<GUID> get() = guidOf(0xd1ac414bu, 0xc87du, 0x540fu, 0x8ab14e0d09d9d283uL)

private fun abiIVectorView_1_6_22308(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_22309(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_InkPoint(ptr: COpaquePointer) : ComVector<windows.ui.input.inking.InkPoint?>(ptr) {
    override operator fun get(index: UInt): windows.ui.input.inking.InkPoint? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_22308(ptr, index, out.ptr))
        out.value?.let { windows.ui.input.inking.InkPoint(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_22309(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd1ac414bu, 0xc87du, 0x540fu, 0x8ab14e0d09d9d283uL)
    }
}

private fun abiIVector_1_8_22310(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_22311(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_22312(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_22313(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_22314(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_22315(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_22316(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_InkPoint(ptr: COpaquePointer) : ComVector<windows.ui.input.inking.InkPoint?>(ptr) {
    override operator fun get(index: UInt): windows.ui.input.inking.InkPoint? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_22306(ptr, index, out.ptr))
        out.value?.let { windows.ui.input.inking.InkPoint(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_22307(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.input.inking.core.IVectorView_InkPoint? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_22310(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.core.IVectorView_InkPoint(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.input.inking.InkPoint?): Unit = memScoped {
        checkHresult(abiIVector_1_10_22311(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.input.inking.InkPoint?): Unit = memScoped {
        checkHresult(abiIVector_1_11_22312(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_22313(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.input.inking.InkPoint?): Unit = memScoped {
        checkHresult(abiIVector_1_13_22314(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_22315(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_22316(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10c47202u, 0x47abu, 0x58bcu, 0x91ded5000f1a74c0uL)
    }
}

private fun abiICoreWetStrokeUpdateEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreWetStrokeUpdateEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreWetStrokeUpdateEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreWetStrokeUpdateEventArgs_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class CoreWetStrokeUpdateEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val newInkPoints: windows.ui.input.inking.core.IVector_InkPoint? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreWetStrokeUpdateEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.core.IVector_InkPoint(it) }
    }
    val pointerId: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICoreWetStrokeUpdateEventArgs_7(ptr, out.ptr))
        out.value
    }
    var disposition: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICoreWetStrokeUpdateEventArgs_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICoreWetStrokeUpdateEventArgs_9(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfb07d14cu, 0x3380u, 0x457au, 0xa987991357896c1buL)
    }
}

private fun abiICoreWetStrokeUpdateSource_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreWetStrokeUpdateSourceStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class CoreWetStrokeUpdateSource(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onWetStrokeStarting(handler: (windows.ui.input.inking.core.CoreWetStrokeUpdateSource?, windows.ui.input.inking.core.CoreWetStrokeUpdateEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x67ff75e8u, 0x2a4u, 0x5254u, 0xa9650b254c7d0788uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.inking.core.CoreWetStrokeUpdateSource(it) }
            val p1 = lent(a1) { windows.ui.input.inking.core.CoreWetStrokeUpdateEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onWetStrokeContinuing(handler: (windows.ui.input.inking.core.CoreWetStrokeUpdateSource?, windows.ui.input.inking.core.CoreWetStrokeUpdateEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x67ff75e8u, 0x2a4u, 0x5254u, 0xa9650b254c7d0788uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.inking.core.CoreWetStrokeUpdateSource(it) }
            val p1 = lent(a1) { windows.ui.input.inking.core.CoreWetStrokeUpdateEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onWetStrokeStopping(handler: (windows.ui.input.inking.core.CoreWetStrokeUpdateSource?, windows.ui.input.inking.core.CoreWetStrokeUpdateEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x67ff75e8u, 0x2a4u, 0x5254u, 0xa9650b254c7d0788uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.inking.core.CoreWetStrokeUpdateSource(it) }
            val p1 = lent(a1) { windows.ui.input.inking.core.CoreWetStrokeUpdateEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onWetStrokeCompleted(handler: (windows.ui.input.inking.core.CoreWetStrokeUpdateSource?, windows.ui.input.inking.core.CoreWetStrokeUpdateEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0x67ff75e8u, 0x2a4u, 0x5254u, 0xa9650b254c7d0788uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.inking.core.CoreWetStrokeUpdateSource(it) }
            val p1 = lent(a1) { windows.ui.input.inking.core.CoreWetStrokeUpdateEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onWetStrokeCanceled(handler: (windows.ui.input.inking.core.CoreWetStrokeUpdateSource?, windows.ui.input.inking.core.CoreWetStrokeUpdateEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0x67ff75e8u, 0x2a4u, 0x5254u, 0xa9650b254c7d0788uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.inking.core.CoreWetStrokeUpdateSource(it) }
            val p1 = lent(a1) { windows.ui.input.inking.core.CoreWetStrokeUpdateEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val inkPresenter: windows.ui.input.inking.InkPresenter? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreWetStrokeUpdateSource_16(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.InkPresenter(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1f718e22u, 0xee52u, 0x4e00u, 0x82094c3e5b21a3ccuL)
        fun create(inkPresenter: windows.ui.input.inking.InkPresenter?): windows.ui.input.inking.core.CoreWetStrokeUpdateSource? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICoreWetStrokeUpdateSourceStatics_6(factory("Windows.UI.Input.Inking.Core.CoreWetStrokeUpdateSource", guidOf(0x3dad9cbau, 0x1d3du, 0x46aeu, 0xab9d8647486c6f90uL)), inkPresenter?.ptr, out.ptr))
            out.value?.let { windows.ui.input.inking.core.CoreWetStrokeUpdateSource(it) }
        }
    
    }
}

