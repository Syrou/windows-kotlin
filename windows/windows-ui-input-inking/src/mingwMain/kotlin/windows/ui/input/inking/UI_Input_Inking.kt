@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.input.inking

import kotlinx.cinterop.*
import windows.runtime.*

object HandwritingLineHeight {
    const val Small: Int = 0
    const val Medium: Int = 1
    const val Large: Int = 2
}

private fun abiIInkPointFactory_6(self: COpaquePointer?, a0: Long, a1: Float, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Float, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

class IInkPointFactory(ptr: COpaquePointer) : Inspectable(ptr) {
    fun createInkPoint(position: windows.foundation.Point, pressure: Float): windows.ui.input.inking.InkPoint? = memScoped {
        val s0 = allocArray<LongVar>(1)
        position.write(s0)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkPointFactory_6(ptr, byValue(s0, 8L), pressure, out.ptr))
        out.value?.let { windows.ui.input.inking.InkPoint(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x29e5d51cu, 0xc98fu, 0x405du, 0x9f3be53e31068d4duL)
    }
}

private fun abiIInkPresenterRulerFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IInkPresenterRulerFactory(ptr: COpaquePointer) : Inspectable(ptr) {
    fun create(inkPresenter: windows.ui.input.inking.InkPresenter?): windows.ui.input.inking.InkPresenterRuler? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkPresenterRulerFactory_6(ptr, inkPresenter?.ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.InkPresenterRuler(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x34361bebu, 0x9001u, 0x4a4bu, 0xa69069dbaf63e501uL)
    }
}

private fun abiIInkPresenterStencil_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPresenterStencil_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPresenterStencil_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInkPresenterStencil_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPresenterStencil_10(self: COpaquePointer?, a0: Long): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIInkPresenterStencil_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPresenterStencil_12(self: COpaquePointer?, a0: Long): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIInkPresenterStencil_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPresenterStencil_14(self: COpaquePointer?, a0: Long): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class IInkPresenterStencil(ptr: COpaquePointer) : Inspectable(ptr) {
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInkPresenterStencil_6(ptr, out.ptr))
        out.value
    }
    var isVisible: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInkPresenterStencil_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIInkPresenterStencil_8(ptr, (if (value) 1 else 0).toUByte()))
        }
    var backgroundColor: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIInkPresenterStencil_9(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIInkPresenterStencil_10(ptr, byValue(s0, 4L)))
        }
    var foregroundColor: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIInkPresenterStencil_11(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIInkPresenterStencil_12(ptr, byValue(s0, 4L)))
        }
    var transform: windows.foundation.numerics.Matrix3x2
        get() = memScoped {
        val out = allocArray<LongVar>(3)
        checkHresult(abiIInkPresenterStencil_13(ptr, out))
        windows.foundation.numerics.Matrix3x2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(3)
            value.write(s0)
            checkHresult(abiIInkPresenterStencil_14(ptr, byValue(s0, 24L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30d12d6du, 0x3e06u, 0x4d02u, 0xb116277fb5d8addcuL)
    }
}

private fun abiIInkRecognizerContainer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVectorView_InkRecognitionResult: CValue<GUID> get() = guidOf(0xb1923f59u, 0xd674u, 0x5365u, 0xb99a3f1e52268c7fuL)

private fun abiIInkRecognizerContainer_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIVectorView_1_6_22086(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_22087(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_InkRecognitionResult(ptr: COpaquePointer) : ComVector<windows.ui.input.inking.InkRecognitionResult?>(ptr) {
    override operator fun get(index: UInt): windows.ui.input.inking.InkRecognitionResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_22086(ptr, index, out.ptr))
        out.value?.let { windows.ui.input.inking.InkRecognitionResult(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_22087(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xecfc4f0bu, 0x112cu, 0x5cd3u, 0xacf0d746d6bdfeb5uL)
    }
}

val IID_IVectorView_InkRecognizer: CValue<GUID> get() = guidOf(0x8eadfa4fu, 0x27efu, 0x5a5du, 0xb0b87fd5c0ce6b39uL)

class IVectorView_InkRecognizer(ptr: COpaquePointer) : ComVector<windows.ui.input.inking.InkRecognizer?>(ptr) {
    override operator fun get(index: UInt): windows.ui.input.inking.InkRecognizer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_22086(ptr, index, out.ptr))
        out.value?.let { windows.ui.input.inking.InkRecognizer(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_22087(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8eadfa4fu, 0x27efu, 0x5a5du, 0xb0b87fd5c0ce6b39uL)
    }
}

private fun abiIInkRecognizerContainer_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IInkRecognizerContainer(ptr: COpaquePointer) : Inspectable(ptr) {
    fun setDefaultRecognizer(recognizer: windows.ui.input.inking.InkRecognizer?): Unit = memScoped {
        checkHresult(abiIInkRecognizerContainer_6(ptr, recognizer?.ptr))
        Unit
    }
    suspend fun recognizeAsync(strokeCollection: windows.ui.input.inking.InkStrokeContainer?, recognitionTarget: Int): windows.ui.input.inking.IVectorView_InkRecognitionResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInkRecognizerContainer_7(ptr, strokeCollection?.ptr, recognitionTarget, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xece8567fu, 0x8080u, 0x5cedu, 0x8988bb0364c803d4uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.ui.input.inking.IVectorView_InkRecognitionResult(it) }
            }
        }
    }
    fun getRecognizers(): windows.ui.input.inking.IVectorView_InkRecognizer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkRecognizerContainer_8(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.IVectorView_InkRecognizer(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa74d9a31u, 0x8047u, 0x4698u, 0xa912f82a5085012fuL)
    }
}

private fun abiIInkStrokeContainer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStrokeContainer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStrokeContainer_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStrokeContainer_9(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IIterable_Point: CValue<GUID> get() = guidOf(0xc192280du, 0x3a09u, 0x5423u, 0x9dc567b83ebde41duL)

val IID_IIterator_Point: CValue<GUID> get() = guidOf(0xc602b59eu, 0xa8eu, 0x5e99u, 0xb4782b564585278duL)

private fun abiIIterator_1_6_22093(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_22094(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_22095(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_Point(ptr: COpaquePointer) : ComIterator<windows.foundation.Point>(ptr) {
    override val current: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIIterator_1_6_22093(ptr, out))
        windows.foundation.Point.read(out)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_22094(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_22095(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc602b59eu, 0xa8eu, 0x5e99u, 0xb4782b564585278duL)
    }
}

private fun abiIIterable_1_6_22096(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_Point(ptr: COpaquePointer) : ComIterable<windows.foundation.Point>(ptr) {
    override fun first(): windows.ui.input.inking.IIterator_Point? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_22096(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.IIterator_Point(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc192280du, 0x3a09u, 0x5423u, 0x9dc567b83ebde41duL)
    }
}

private fun abiIInkStrokeContainer_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIInkStrokeContainer_11(self: COpaquePointer?, a0: Long, a1: Long, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIInkStrokeContainer_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIInkStrokeContainer_13(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIInkStrokeContainer_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncActionWithProgress_UInt64: CValue<GUID> get() = guidOf(0x43f713d0u, 0xc49du, 0x5e55u, 0xaebfaf395768351euL)

private fun abiIInkStrokeContainer_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperationWithProgress_UInt32_UInt32: CValue<GUID> get() = guidOf(0xeccb574au, 0xc684u, 0x5572u, 0xa6796b0842cfb57fuL)

private fun abiIInkStrokeContainer_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IVectorView_InkRecognitionResult: CValue<GUID> get() = guidOf(0xecfc4f0bu, 0x112cu, 0x5cd3u, 0xacf0d746d6bdfeb5uL)

private fun abiIInkStrokeContainer_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_InkStroke: CValue<GUID> get() = guidOf(0x6744f458u, 0xb242u, 0x5767u, 0xa643996e01dff0e4uL)

class IVectorView_InkStroke(ptr: COpaquePointer) : ComVector<windows.ui.input.inking.InkStroke?>(ptr) {
    override operator fun get(index: UInt): windows.ui.input.inking.InkStroke? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_22086(ptr, index, out.ptr))
        out.value?.let { windows.ui.input.inking.InkStroke(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_22087(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6744f458u, 0xb242u, 0x5767u, 0xa643996e01dff0e4uL)
    }
}

private fun abiIInkStrokeContainer_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStrokeContainer_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IInkStrokeContainer(ptr: COpaquePointer) : Inspectable(ptr) {
    val boundingRect: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIInkStrokeContainer_6(ptr, out))
        windows.foundation.Rect.read(out)
    }
    fun addStroke(stroke: windows.ui.input.inking.InkStroke?): Unit = memScoped {
        checkHresult(abiIInkStrokeContainer_7(ptr, stroke?.ptr))
        Unit
    }
    fun deleteSelected(): windows.foundation.Rect = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIInkStrokeContainer_8(ptr, out))
        windows.foundation.Rect.read(out)
    }
    fun moveSelected(translation: windows.foundation.Point): windows.foundation.Rect = memScoped {
        val s0 = allocArray<LongVar>(1)
        translation.write(s0)
        val out = allocArray<LongVar>(2)
        checkHresult(abiIInkStrokeContainer_9(ptr, byValue(s0, 8L), out))
        windows.foundation.Rect.read(out)
    }
    fun selectWithPolyLine(polyline: Inspectable?): windows.foundation.Rect = memScoped {
        val q0 = polyline?.let { query(it.ptr, guidOf(0xc192280du, 0x3a09u, 0x5423u, 0x9dc567b83ebde41duL)) }
        val out = allocArray<LongVar>(2)
        checkHresult(abiIInkStrokeContainer_10(ptr, q0, out))
        windows.foundation.Rect.read(out)
    }
    fun selectWithLine(from: windows.foundation.Point, to: windows.foundation.Point): windows.foundation.Rect = memScoped {
        val s0 = allocArray<LongVar>(1)
        from.write(s0)
        val s1 = allocArray<LongVar>(1)
        to.write(s1)
        val out = allocArray<LongVar>(2)
        checkHresult(abiIInkStrokeContainer_11(ptr, byValue(s0, 8L), byValue(s1, 8L), out))
        windows.foundation.Rect.read(out)
    }
    fun copySelectedToClipboard(): Unit = memScoped {
        checkHresult(abiIInkStrokeContainer_12(ptr))
        Unit
    }
    fun pasteFromClipboard(position: windows.foundation.Point): windows.foundation.Rect = memScoped {
        val s0 = allocArray<LongVar>(1)
        position.write(s0)
        val out = allocArray<LongVar>(2)
        checkHresult(abiIInkStrokeContainer_13(ptr, byValue(s0, 8L), out))
        windows.foundation.Rect.read(out)
    }
    fun canPasteFromClipboard(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInkStrokeContainer_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun loadAsync(inputStream: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = inputStream?.let { query(it.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInkStrokeContainer_15(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xe6ff857bu, 0xf160u, 0x571au, 0xa9342c61f98c862duL)) { op ->
            results(op, 10)
        }
    }
    suspend fun saveAsync(outputStream: Inspectable?): UInt {
        val operation = memScoped {
            val q0 = outputStream?.let { query(it.ptr, guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInkStrokeContainer_16(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x1e466dc5u, 0x840fu, 0x54f9u, 0xb8775e3a9f4b6c74uL)) { op ->
            memScoped {
                val out = alloc<UIntVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value
            }
        }
    }
    fun updateRecognitionResults(recognitionResults: Inspectable?): Unit = memScoped {
        val q0 = recognitionResults?.let { query(it.ptr, guidOf(0xecfc4f0bu, 0x112cu, 0x5cd3u, 0xacf0d746d6bdfeb5uL)) }
        checkHresult(abiIInkStrokeContainer_17(ptr, q0))
        Unit
    }
    fun getStrokes(): windows.ui.input.inking.IVectorView_InkStroke? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkStrokeContainer_18(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.IVectorView_InkStroke(it) }
    }
    fun getRecognitionResults(): windows.ui.input.inking.IVectorView_InkRecognitionResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkStrokeContainer_19(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.IVectorView_InkRecognitionResult(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x22accbc6u, 0xfaa9u, 0x4f14u, 0xb68cf6cee670ae16uL)
    }
}

private fun abiIInkDrawingAttributes_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkDrawingAttributes_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIInkDrawingAttributes_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkDrawingAttributes_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkDrawingAttributes_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkDrawingAttributes_11(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIInkDrawingAttributes_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkDrawingAttributes_13(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInkDrawingAttributes_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkDrawingAttributes_15(self: COpaquePointer?, a0: UByte): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInkDrawingAttributes2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkDrawingAttributes2_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIInkDrawingAttributes2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkDrawingAttributes2_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInkDrawingAttributes3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkDrawingAttributes3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkDrawingAttributes4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkDrawingAttributes4_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInkDrawingAttributes5_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkDrawingAttributesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class InkDrawingAttributes(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Input.Inking.InkDrawingAttributes"))
    var color: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIInkDrawingAttributes_6(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIInkDrawingAttributes_7(ptr, byValue(s0, 4L)))
        }
    var penTip: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInkDrawingAttributes_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInkDrawingAttributes_9(ptr, value))
        }
    var size: windows.foundation.Size
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIInkDrawingAttributes_10(ptr, out))
        windows.foundation.Size.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIInkDrawingAttributes_11(ptr, byValue(s0, 8L)))
        }
    var ignorePressure: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInkDrawingAttributes_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIInkDrawingAttributes_13(ptr, (if (value) 1 else 0).toUByte()))
        }
    var fitToCurve: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInkDrawingAttributes_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIInkDrawingAttributes_15(ptr, (if (value) 1 else 0).toUByte()))
        }
    var penTipTransform: windows.foundation.numerics.Matrix3x2
        get() = memScoped {
        val out = allocArray<LongVar>(3)
        checkHresult(abiIInkDrawingAttributes2_6(query(this@InkDrawingAttributes.ptr, guidOf(0x7cab6508u, 0x8ec4u, 0x42fdu, 0xa5a5e4b7d1d5316duL)), out))
        windows.foundation.numerics.Matrix3x2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(3)
            value.write(s0)
            checkHresult(abiIInkDrawingAttributes2_7(query(this@InkDrawingAttributes.ptr, guidOf(0x7cab6508u, 0x8ec4u, 0x42fdu, 0xa5a5e4b7d1d5316duL)), byValue(s0, 24L)))
        }
    var drawAsHighlighter: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInkDrawingAttributes2_8(query(this@InkDrawingAttributes.ptr, guidOf(0x7cab6508u, 0x8ec4u, 0x42fdu, 0xa5a5e4b7d1d5316duL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIInkDrawingAttributes2_9(query(this@InkDrawingAttributes.ptr, guidOf(0x7cab6508u, 0x8ec4u, 0x42fdu, 0xa5a5e4b7d1d5316duL)), (if (value) 1 else 0).toUByte()))
        }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInkDrawingAttributes3_6(query(this@InkDrawingAttributes.ptr, guidOf(0x72020002u, 0x7d5bu, 0x4690u, 0x8af4e664cbe2b74fuL)), out.ptr))
        out.value
    }
    val pencilProperties: windows.ui.input.inking.InkDrawingAttributesPencilProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkDrawingAttributes3_7(query(this@InkDrawingAttributes.ptr, guidOf(0x72020002u, 0x7d5bu, 0x4690u, 0x8af4e664cbe2b74fuL)), out.ptr))
        out.value?.let { windows.ui.input.inking.InkDrawingAttributesPencilProperties(it) }
    }
    var ignoreTilt: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInkDrawingAttributes4_6(query(this@InkDrawingAttributes.ptr, guidOf(0xef65dc25u, 0x9f19u, 0x456du, 0x91a3bc3a3d91c5fbuL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIInkDrawingAttributes4_7(query(this@InkDrawingAttributes.ptr, guidOf(0xef65dc25u, 0x9f19u, 0x456du, 0x91a3bc3a3d91c5fbuL)), (if (value) 1 else 0).toUByte()))
        }
    val modelerAttributes: windows.ui.input.inking.InkModelerAttributes? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkDrawingAttributes5_6(query(this@InkDrawingAttributes.ptr, guidOf(0xd11aa0bbu, 0x775u, 0x4852u, 0xae6441143a7ae6c9uL)), out.ptr))
        out.value?.let { windows.ui.input.inking.InkModelerAttributes(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97a2176cu, 0x6774u, 0x48adu, 0x84f048f5a9be74f9uL)
        fun createForPencil(): windows.ui.input.inking.InkDrawingAttributes? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInkDrawingAttributesStatics_6(factory("Windows.UI.Input.Inking.InkDrawingAttributes", guidOf(0xf731e03fu, 0x1a65u, 0x4862u, 0x96cb6e1665e17f6duL)), out.ptr))
            out.value?.let { windows.ui.input.inking.InkDrawingAttributes(it) }
        }
    
    }
}

object InkDrawingAttributesKind {
    const val Default: Int = 0
    const val Pencil: Int = 1
}

private fun abiIInkDrawingAttributesPencilProperties_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkDrawingAttributesPencilProperties_7(self: COpaquePointer?, a0: Double): Int = method(self, 7).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

class InkDrawingAttributesPencilProperties(ptr: COpaquePointer) : Inspectable(ptr) {
    var opacity: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIInkDrawingAttributesPencilProperties_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInkDrawingAttributesPencilProperties_7(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4f2534cbu, 0x2d86u, 0x41bbu, 0xb0e8e4c2a0253c52uL)
    }
}

object InkHighContrastAdjustment {
    const val UseSystemColorsWhenNecessary: Int = 0
    const val UseSystemColors: Int = 1
    const val UseOriginalColors: Int = 2
}

private fun abiIInkInputConfiguration_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkInputConfiguration_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInkInputConfiguration_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkInputConfiguration_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInkInputConfiguration2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkInputConfiguration2_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class InkInputConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {
    var isPrimaryBarrelButtonInputEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInkInputConfiguration_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIInkInputConfiguration_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isEraserInputEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInkInputConfiguration_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIInkInputConfiguration_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isPenHapticFeedbackEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInkInputConfiguration2_6(query(this@InkInputConfiguration.ptr, guidOf(0x6ac2272eu, 0x81b4u, 0x5cc4u, 0xa36dd057c387dfdauL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIInkInputConfiguration2_7(query(this@InkInputConfiguration.ptr, guidOf(0x6ac2272eu, 0x81b4u, 0x5cc4u, 0xa36dd057c387dfdauL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x93a68dc4u, 0xb7bu, 0x49d7u, 0xb34f9901e524dcf2uL)
    }
}

private fun abiIInkInputProcessingConfiguration_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkInputProcessingConfiguration_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkInputProcessingConfiguration_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkInputProcessingConfiguration_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class InkInputProcessingConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {
    var mode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInkInputProcessingConfiguration_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInkInputProcessingConfiguration_7(ptr, value))
        }
    var rightDragAction: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInkInputProcessingConfiguration_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInkInputProcessingConfiguration_9(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2778d85eu, 0x33cau, 0x4b06u, 0xa6d3ac3945116d37uL)
    }
}

object InkInputProcessingMode {
    const val None: Int = 0
    const val Inking: Int = 1
    const val Erasing: Int = 2
}

object InkInputRightDragAction {
    const val LeaveUnprocessed: Int = 0
    const val AllowProcessing: Int = 1
}

private fun abiIInkManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkManager_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkManager_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkManager_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIInkManager_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIInkManager_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkManager_12(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class InkManager(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Input.Inking.InkManager"))
    var mode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInkManager_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInkManager_7(ptr, value))
        }
    fun processPointerDown(pointerPoint: windows.ui.input.PointerPoint?): Unit = memScoped {
        checkHresult(abiIInkManager_8(ptr, pointerPoint?.ptr))
        Unit
    }
    fun processPointerUpdate(pointerPoint: windows.ui.input.PointerPoint?): Inspectable? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkManager_9(ptr, pointerPoint?.ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun processPointerUp(pointerPoint: windows.ui.input.PointerPoint?): windows.foundation.Rect = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIInkManager_10(ptr, pointerPoint?.ptr, out))
        windows.foundation.Rect.read(out)
    }
    fun setDefaultDrawingAttributes(drawingAttributes: windows.ui.input.inking.InkDrawingAttributes?): Unit = memScoped {
        checkHresult(abiIInkManager_11(ptr, drawingAttributes?.ptr))
        Unit
    }
    suspend fun recognizeAsync(recognitionTarget: Int): windows.ui.input.inking.IVectorView_InkRecognitionResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInkManager_12(ptr, recognitionTarget, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xece8567fu, 0x8080u, 0x5cedu, 0x8988bb0364c803d4uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.ui.input.inking.IVectorView_InkRecognitionResult(it) }
            }
        }
    }
    fun setDefaultRecognizer(recognizer: windows.ui.input.inking.InkRecognizer?): Unit = memScoped {
        checkHresult(abiIInkRecognizerContainer_6(query(this@InkManager.ptr, guidOf(0xa74d9a31u, 0x8047u, 0x4698u, 0xa912f82a5085012fuL)), recognizer?.ptr))
        Unit
    }
    suspend fun recognizeAsync(strokeCollection: windows.ui.input.inking.InkStrokeContainer?, recognitionTarget: Int): windows.ui.input.inking.IVectorView_InkRecognitionResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInkRecognizerContainer_7(query(this@InkManager.ptr, guidOf(0xa74d9a31u, 0x8047u, 0x4698u, 0xa912f82a5085012fuL)), strokeCollection?.ptr, recognitionTarget, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xece8567fu, 0x8080u, 0x5cedu, 0x8988bb0364c803d4uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.ui.input.inking.IVectorView_InkRecognitionResult(it) }
            }
        }
    }
    fun getRecognizers(): windows.ui.input.inking.IVectorView_InkRecognizer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkRecognizerContainer_8(query(this@InkManager.ptr, guidOf(0xa74d9a31u, 0x8047u, 0x4698u, 0xa912f82a5085012fuL)), out.ptr))
        out.value?.let { windows.ui.input.inking.IVectorView_InkRecognizer(it) }
    }
    val boundingRect: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIInkStrokeContainer_6(query(this@InkManager.ptr, guidOf(0x22accbc6u, 0xfaa9u, 0x4f14u, 0xb68cf6cee670ae16uL)), out))
        windows.foundation.Rect.read(out)
    }
    fun addStroke(stroke: windows.ui.input.inking.InkStroke?): Unit = memScoped {
        checkHresult(abiIInkStrokeContainer_7(query(this@InkManager.ptr, guidOf(0x22accbc6u, 0xfaa9u, 0x4f14u, 0xb68cf6cee670ae16uL)), stroke?.ptr))
        Unit
    }
    fun deleteSelected(): windows.foundation.Rect = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIInkStrokeContainer_8(query(this@InkManager.ptr, guidOf(0x22accbc6u, 0xfaa9u, 0x4f14u, 0xb68cf6cee670ae16uL)), out))
        windows.foundation.Rect.read(out)
    }
    fun moveSelected(translation: windows.foundation.Point): windows.foundation.Rect = memScoped {
        val s0 = allocArray<LongVar>(1)
        translation.write(s0)
        val out = allocArray<LongVar>(2)
        checkHresult(abiIInkStrokeContainer_9(query(this@InkManager.ptr, guidOf(0x22accbc6u, 0xfaa9u, 0x4f14u, 0xb68cf6cee670ae16uL)), byValue(s0, 8L), out))
        windows.foundation.Rect.read(out)
    }
    fun selectWithPolyLine(polyline: Inspectable?): windows.foundation.Rect = memScoped {
        val q0 = polyline?.let { query(it.ptr, guidOf(0xc192280du, 0x3a09u, 0x5423u, 0x9dc567b83ebde41duL)) }
        val out = allocArray<LongVar>(2)
        checkHresult(abiIInkStrokeContainer_10(query(this@InkManager.ptr, guidOf(0x22accbc6u, 0xfaa9u, 0x4f14u, 0xb68cf6cee670ae16uL)), q0, out))
        windows.foundation.Rect.read(out)
    }
    fun selectWithLine(from: windows.foundation.Point, to: windows.foundation.Point): windows.foundation.Rect = memScoped {
        val s0 = allocArray<LongVar>(1)
        from.write(s0)
        val s1 = allocArray<LongVar>(1)
        to.write(s1)
        val out = allocArray<LongVar>(2)
        checkHresult(abiIInkStrokeContainer_11(query(this@InkManager.ptr, guidOf(0x22accbc6u, 0xfaa9u, 0x4f14u, 0xb68cf6cee670ae16uL)), byValue(s0, 8L), byValue(s1, 8L), out))
        windows.foundation.Rect.read(out)
    }
    fun copySelectedToClipboard(): Unit = memScoped {
        checkHresult(abiIInkStrokeContainer_12(query(this@InkManager.ptr, guidOf(0x22accbc6u, 0xfaa9u, 0x4f14u, 0xb68cf6cee670ae16uL))))
        Unit
    }
    fun pasteFromClipboard(position: windows.foundation.Point): windows.foundation.Rect = memScoped {
        val s0 = allocArray<LongVar>(1)
        position.write(s0)
        val out = allocArray<LongVar>(2)
        checkHresult(abiIInkStrokeContainer_13(query(this@InkManager.ptr, guidOf(0x22accbc6u, 0xfaa9u, 0x4f14u, 0xb68cf6cee670ae16uL)), byValue(s0, 8L), out))
        windows.foundation.Rect.read(out)
    }
    fun canPasteFromClipboard(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInkStrokeContainer_14(query(this@InkManager.ptr, guidOf(0x22accbc6u, 0xfaa9u, 0x4f14u, 0xb68cf6cee670ae16uL)), out.ptr))
        out.value.toInt() != 0
    }
    suspend fun loadAsync(inputStream: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = inputStream?.let { query(it.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInkStrokeContainer_15(query(this@InkManager.ptr, guidOf(0x22accbc6u, 0xfaa9u, 0x4f14u, 0xb68cf6cee670ae16uL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xe6ff857bu, 0xf160u, 0x571au, 0xa9342c61f98c862duL)) { op ->
            results(op, 10)
        }
    }
    suspend fun saveAsync(outputStream: Inspectable?): UInt {
        val operation = memScoped {
            val q0 = outputStream?.let { query(it.ptr, guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInkStrokeContainer_16(query(this@InkManager.ptr, guidOf(0x22accbc6u, 0xfaa9u, 0x4f14u, 0xb68cf6cee670ae16uL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x1e466dc5u, 0x840fu, 0x54f9u, 0xb8775e3a9f4b6c74uL)) { op ->
            memScoped {
                val out = alloc<UIntVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value
            }
        }
    }
    fun updateRecognitionResults(recognitionResults: Inspectable?): Unit = memScoped {
        val q0 = recognitionResults?.let { query(it.ptr, guidOf(0xecfc4f0bu, 0x112cu, 0x5cd3u, 0xacf0d746d6bdfeb5uL)) }
        checkHresult(abiIInkStrokeContainer_17(query(this@InkManager.ptr, guidOf(0x22accbc6u, 0xfaa9u, 0x4f14u, 0xb68cf6cee670ae16uL)), q0))
        Unit
    }
    fun getStrokes(): windows.ui.input.inking.IVectorView_InkStroke? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkStrokeContainer_18(query(this@InkManager.ptr, guidOf(0x22accbc6u, 0xfaa9u, 0x4f14u, 0xb68cf6cee670ae16uL)), out.ptr))
        out.value?.let { windows.ui.input.inking.IVectorView_InkStroke(it) }
    }
    fun getRecognitionResults(): windows.ui.input.inking.IVectorView_InkRecognitionResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkStrokeContainer_19(query(this@InkManager.ptr, guidOf(0x22accbc6u, 0xfaa9u, 0x4f14u, 0xb68cf6cee670ae16uL)), out.ptr))
        out.value?.let { windows.ui.input.inking.IVectorView_InkRecognitionResult(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4744737du, 0x671bu, 0x4163u, 0x9c954e8d7a035fe1uL)
    }
}

object InkManipulationMode {
    const val Inking: Int = 0
    const val Erasing: Int = 1
    const val Selecting: Int = 2
}

private fun abiIInkModelerAttributes_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkModelerAttributes_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIInkModelerAttributes_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkModelerAttributes_9(self: COpaquePointer?, a0: Float): Int = method(self, 9).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIInkModelerAttributes2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkModelerAttributes2_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class InkModelerAttributes(ptr: COpaquePointer) : Inspectable(ptr) {
    var predictionTime: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIInkModelerAttributes_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIInkModelerAttributes_7(ptr, byValue(s0, 8L)))
        }
    var scalingFactor: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIInkModelerAttributes_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInkModelerAttributes_9(ptr, value))
        }
    var useVelocityBasedPressure: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInkModelerAttributes2_6(query(this@InkModelerAttributes.ptr, guidOf(0x86d1d09au, 0x4ef8u, 0x5e25u, 0xb7bcb65424f16bb3uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIInkModelerAttributes2_7(query(this@InkModelerAttributes.ptr, guidOf(0x86d1d09au, 0x4ef8u, 0x5e25u, 0xb7bcb65424f16bb3uL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbad31f27u, 0xcd9u, 0x4bfdu, 0xb6f39e03ba8d7454uL)
    }
}

object InkPersistenceFormat {
    const val GifWithEmbeddedIsf: Int = 0
    const val Isf: Int = 1
}

private fun abiIInkPoint_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPoint_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPoint2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPoint2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPoint2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPointFactory2_6(self: COpaquePointer?, a0: Long, a1: Float, a2: Float, a3: Float, a4: ULong, a5: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Float, Float, Float, Long, Long) -> Int>>()!!(address(self), a0, a1, a2, a3, a4.toLong(), address(a5))

class InkPoint(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(position: windows.foundation.Point, pressure: Float) : this(newInkPoint0(position, pressure))
    constructor(position: windows.foundation.Point, pressure: Float, tiltX: Float, tiltY: Float, timestamp: ULong) : this(newInkPoint0(position, pressure, tiltX, tiltY, timestamp))
    val position: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIInkPoint_6(ptr, out))
        windows.foundation.Point.read(out)
    }
    val pressure: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIInkPoint_7(ptr, out.ptr))
        out.value
    }
    val tiltX: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIInkPoint2_6(query(this@InkPoint.ptr, guidOf(0xfba9c3f7u, 0xae56u, 0x4d5cu, 0xbd2f0ac45f5e4af9uL)), out.ptr))
        out.value
    }
    val tiltY: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIInkPoint2_7(query(this@InkPoint.ptr, guidOf(0xfba9c3f7u, 0xae56u, 0x4d5cu, 0xbd2f0ac45f5e4af9uL)), out.ptr))
        out.value
    }
    val timestamp: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIInkPoint2_8(query(this@InkPoint.ptr, guidOf(0xfba9c3f7u, 0xae56u, 0x4d5cu, 0xbd2f0ac45f5e4af9uL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f87272bu, 0x858cu, 0x46a5u, 0x9b41d195970459fduL)
    }
}

private fun newInkPoint0(position: windows.foundation.Point, pressure: Float): COpaquePointer = memScoped {
    val s0 = allocArray<LongVar>(1)
    position.write(s0)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIInkPointFactory_6(factory("Windows.UI.Input.Inking.InkPoint", guidOf(0x29e5d51cu, 0xc98fu, 0x405du, 0x9f3be53e31068d4duL)), byValue(s0, 8L), pressure, out.ptr))
    out.value!!
}

private fun newInkPoint0(position: windows.foundation.Point, pressure: Float, tiltX: Float, tiltY: Float, timestamp: ULong): COpaquePointer = memScoped {
    val s0 = allocArray<LongVar>(1)
    position.write(s0)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIInkPointFactory2_6(factory("Windows.UI.Input.Inking.InkPoint", guidOf(0xe0145e85u, 0xdaffu, 0x45f2u, 0xad69050d8256a209uL)), byValue(s0, 8L), pressure, tiltX, tiltY, timestamp, out.ptr))
    out.value!!
}

private fun abiIInkPresenter_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPresenter_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInkPresenter_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPresenter_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInkPresenter_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPresenter_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPresenter_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPresenter_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPresenter_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPresenter_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPresenter_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPresenter_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPresenter_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkPresenter2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPresenter2_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInkPresenter3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class InkPresenter(ptr: COpaquePointer) : Inspectable(ptr) {
    var isInputEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInkPresenter_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIInkPresenter_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var inputDeviceTypes: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIInkPresenter_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInkPresenter_9(ptr, value))
        }
    val unprocessedInput: windows.ui.input.inking.InkUnprocessedInput? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkPresenter_10(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.InkUnprocessedInput(it) }
    }
    val strokeInput: windows.ui.input.inking.InkStrokeInput? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkPresenter_11(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.InkStrokeInput(it) }
    }
    val inputProcessingConfiguration: windows.ui.input.inking.InkInputProcessingConfiguration? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkPresenter_12(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.InkInputProcessingConfiguration(it) }
    }
    var strokeContainer: windows.ui.input.inking.InkStrokeContainer?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkPresenter_13(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.InkStrokeContainer(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIInkPresenter_14(ptr, value?.ptr))
        }
    fun copyDefaultDrawingAttributes(): windows.ui.input.inking.InkDrawingAttributes? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkPresenter_15(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.InkDrawingAttributes(it) }
    }
    fun updateDefaultDrawingAttributes(value0: windows.ui.input.inking.InkDrawingAttributes?): Unit = memScoped {
        checkHresult(abiIInkPresenter_16(ptr, value0?.ptr))
        Unit
    }
    fun activateCustomDrying(): windows.ui.input.inking.InkSynchronizer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkPresenter_17(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.InkSynchronizer(it) }
    }
    fun setPredefinedConfiguration(value0: Int): Unit = memScoped {
        checkHresult(abiIInkPresenter_18(ptr, value0))
        Unit
    }
    fun onStrokesCollected(handler: (windows.ui.input.inking.InkPresenter?, windows.ui.input.inking.InkStrokesCollectedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 19, 20, delegate2(guidOf(0x176bfa8fu, 0xc0deu, 0x5b3au, 0xb28c0f3931ca52d3uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.inking.InkPresenter(it) }
            val p1 = lent(a1) { windows.ui.input.inking.InkStrokesCollectedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onStrokesErased(handler: (windows.ui.input.inking.InkPresenter?, windows.ui.input.inking.InkStrokesErasedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 21, 22, delegate2(guidOf(0x30fec929u, 0x14d0u, 0x550fu, 0x84f2137fc6a9f08fuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.inking.InkPresenter(it) }
            val p1 = lent(a1) { windows.ui.input.inking.InkStrokesErasedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    var highContrastAdjustment: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInkPresenter2_6(query(this@InkPresenter.ptr, guidOf(0xcf53e612u, 0x9a34u, 0x11e6u, 0x9f33a24fc0d9649cuL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInkPresenter2_7(query(this@InkPresenter.ptr, guidOf(0xcf53e612u, 0x9a34u, 0x11e6u, 0x9f33a24fc0d9649cuL)), value))
        }
    val inputConfiguration: windows.ui.input.inking.InkInputConfiguration? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkPresenter3_6(query(this@InkPresenter.ptr, guidOf(0x51e1ce89u, 0xd37du, 0x4a90u, 0x83fc7f5e9dfbf217uL)), out.ptr))
        out.value?.let { windows.ui.input.inking.InkInputConfiguration(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa69b70e2u, 0x887bu, 0x458fu, 0xb1734fe4438930a3uL)
    }
}

object InkPresenterPredefinedConfiguration {
    const val SimpleSinglePointer: Int = 0
    const val SimpleMultiplePointer: Int = 1
}

private fun abiIInkPresenterProtractor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPresenterProtractor_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInkPresenterProtractor_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPresenterProtractor_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInkPresenterProtractor_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPresenterProtractor_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInkPresenterProtractor_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPresenterProtractor_13(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInkPresenterProtractor_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPresenterProtractor_15(self: COpaquePointer?, a0: UByte): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInkPresenterProtractor_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPresenterProtractor_17(self: COpaquePointer?, a0: Double): Int = method(self, 17).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIInkPresenterProtractor_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPresenterProtractor_19(self: COpaquePointer?, a0: Long): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIInkPresenterProtractorFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class InkPresenterProtractor(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(inkPresenter: windows.ui.input.inking.InkPresenter?) : this(newInkPresenterProtractor0(inkPresenter))
    var areTickMarksVisible: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInkPresenterProtractor_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIInkPresenterProtractor_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var areRaysVisible: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInkPresenterProtractor_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIInkPresenterProtractor_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isCenterMarkerVisible: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInkPresenterProtractor_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIInkPresenterProtractor_11(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isAngleReadoutVisible: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInkPresenterProtractor_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIInkPresenterProtractor_13(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isResizable: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInkPresenterProtractor_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIInkPresenterProtractor_15(ptr, (if (value) 1 else 0).toUByte()))
        }
    var radius: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIInkPresenterProtractor_16(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInkPresenterProtractor_17(ptr, value))
        }
    var accentColor: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIInkPresenterProtractor_18(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIInkPresenterProtractor_19(ptr, byValue(s0, 4L)))
        }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInkPresenterStencil_6(query(this@InkPresenterProtractor.ptr, guidOf(0x30d12d6du, 0x3e06u, 0x4d02u, 0xb116277fb5d8addcuL)), out.ptr))
        out.value
    }
    var isVisible: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInkPresenterStencil_7(query(this@InkPresenterProtractor.ptr, guidOf(0x30d12d6du, 0x3e06u, 0x4d02u, 0xb116277fb5d8addcuL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIInkPresenterStencil_8(query(this@InkPresenterProtractor.ptr, guidOf(0x30d12d6du, 0x3e06u, 0x4d02u, 0xb116277fb5d8addcuL)), (if (value) 1 else 0).toUByte()))
        }
    var backgroundColor: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIInkPresenterStencil_9(query(this@InkPresenterProtractor.ptr, guidOf(0x30d12d6du, 0x3e06u, 0x4d02u, 0xb116277fb5d8addcuL)), out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIInkPresenterStencil_10(query(this@InkPresenterProtractor.ptr, guidOf(0x30d12d6du, 0x3e06u, 0x4d02u, 0xb116277fb5d8addcuL)), byValue(s0, 4L)))
        }
    var foregroundColor: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIInkPresenterStencil_11(query(this@InkPresenterProtractor.ptr, guidOf(0x30d12d6du, 0x3e06u, 0x4d02u, 0xb116277fb5d8addcuL)), out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIInkPresenterStencil_12(query(this@InkPresenterProtractor.ptr, guidOf(0x30d12d6du, 0x3e06u, 0x4d02u, 0xb116277fb5d8addcuL)), byValue(s0, 4L)))
        }
    var transform: windows.foundation.numerics.Matrix3x2
        get() = memScoped {
        val out = allocArray<LongVar>(3)
        checkHresult(abiIInkPresenterStencil_13(query(this@InkPresenterProtractor.ptr, guidOf(0x30d12d6du, 0x3e06u, 0x4d02u, 0xb116277fb5d8addcuL)), out))
        windows.foundation.numerics.Matrix3x2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(3)
            value.write(s0)
            checkHresult(abiIInkPresenterStencil_14(query(this@InkPresenterProtractor.ptr, guidOf(0x30d12d6du, 0x3e06u, 0x4d02u, 0xb116277fb5d8addcuL)), byValue(s0, 24L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7de3f2aau, 0xef6cu, 0x4e91u, 0xa73b5b70d56fbd17uL)
    }
}

private fun newInkPresenterProtractor0(inkPresenter: windows.ui.input.inking.InkPresenter?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIInkPresenterProtractorFactory_6(factory("Windows.UI.Input.Inking.InkPresenterProtractor", guidOf(0x320103c9u, 0x68fau, 0x47e9u, 0x81278370711fc46cuL)), inkPresenter?.ptr, out.ptr))
    out.value!!
}

private fun abiIInkPresenterRuler_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPresenterRuler_7(self: COpaquePointer?, a0: Double): Int = method(self, 7).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIInkPresenterRuler_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPresenterRuler_9(self: COpaquePointer?, a0: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIInkPresenterRuler2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPresenterRuler2_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInkPresenterRuler2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkPresenterRuler2_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class InkPresenterRuler(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(inkPresenter: windows.ui.input.inking.InkPresenter?) : this(newInkPresenterRuler0(inkPresenter))
    var length: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIInkPresenterRuler_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInkPresenterRuler_7(ptr, value))
        }
    var width: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIInkPresenterRuler_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInkPresenterRuler_9(ptr, value))
        }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInkPresenterStencil_6(query(this@InkPresenterRuler.ptr, guidOf(0x30d12d6du, 0x3e06u, 0x4d02u, 0xb116277fb5d8addcuL)), out.ptr))
        out.value
    }
    var isVisible: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInkPresenterStencil_7(query(this@InkPresenterRuler.ptr, guidOf(0x30d12d6du, 0x3e06u, 0x4d02u, 0xb116277fb5d8addcuL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIInkPresenterStencil_8(query(this@InkPresenterRuler.ptr, guidOf(0x30d12d6du, 0x3e06u, 0x4d02u, 0xb116277fb5d8addcuL)), (if (value) 1 else 0).toUByte()))
        }
    var backgroundColor: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIInkPresenterStencil_9(query(this@InkPresenterRuler.ptr, guidOf(0x30d12d6du, 0x3e06u, 0x4d02u, 0xb116277fb5d8addcuL)), out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIInkPresenterStencil_10(query(this@InkPresenterRuler.ptr, guidOf(0x30d12d6du, 0x3e06u, 0x4d02u, 0xb116277fb5d8addcuL)), byValue(s0, 4L)))
        }
    var foregroundColor: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIInkPresenterStencil_11(query(this@InkPresenterRuler.ptr, guidOf(0x30d12d6du, 0x3e06u, 0x4d02u, 0xb116277fb5d8addcuL)), out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIInkPresenterStencil_12(query(this@InkPresenterRuler.ptr, guidOf(0x30d12d6du, 0x3e06u, 0x4d02u, 0xb116277fb5d8addcuL)), byValue(s0, 4L)))
        }
    var transform: windows.foundation.numerics.Matrix3x2
        get() = memScoped {
        val out = allocArray<LongVar>(3)
        checkHresult(abiIInkPresenterStencil_13(query(this@InkPresenterRuler.ptr, guidOf(0x30d12d6du, 0x3e06u, 0x4d02u, 0xb116277fb5d8addcuL)), out))
        windows.foundation.numerics.Matrix3x2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(3)
            value.write(s0)
            checkHresult(abiIInkPresenterStencil_14(query(this@InkPresenterRuler.ptr, guidOf(0x30d12d6du, 0x3e06u, 0x4d02u, 0xb116277fb5d8addcuL)), byValue(s0, 24L)))
        }
    var areTickMarksVisible: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInkPresenterRuler2_6(query(this@InkPresenterRuler.ptr, guidOf(0x45130dc1u, 0xbc61u, 0x44d4u, 0xa42354712ae671c4uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIInkPresenterRuler2_7(query(this@InkPresenterRuler.ptr, guidOf(0x45130dc1u, 0xbc61u, 0x44d4u, 0xa42354712ae671c4uL)), (if (value) 1 else 0).toUByte()))
        }
    var isCompassVisible: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInkPresenterRuler2_8(query(this@InkPresenterRuler.ptr, guidOf(0x45130dc1u, 0xbc61u, 0x44d4u, 0xa42354712ae671c4uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIInkPresenterRuler2_9(query(this@InkPresenterRuler.ptr, guidOf(0x45130dc1u, 0xbc61u, 0x44d4u, 0xa42354712ae671c4uL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6cda7d5au, 0xdec7u, 0x4dd7u, 0x877a2133f183d48auL)
    }
}

private fun newInkPresenterRuler0(inkPresenter: windows.ui.input.inking.InkPresenter?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIInkPresenterRulerFactory_6(factory("Windows.UI.Input.Inking.InkPresenterRuler", guidOf(0x34361bebu, 0x9001u, 0x4a4bu, 0xa69069dbaf63e501uL)), inkPresenter?.ptr, out.ptr))
    out.value!!
}

object InkPresenterStencilKind {
    const val Other: Int = 0
    const val Ruler: Int = 1
    const val Protractor: Int = 2
}

private fun abiIInkRecognitionResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_22086(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_22087(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIInkRecognitionResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkRecognitionResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class InkRecognitionResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val boundingRect: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIInkRecognitionResult_6(ptr, out))
        windows.foundation.Rect.read(out)
    }
    fun getTextCandidates(): windows.ui.input.inking.IVectorView_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkRecognitionResult_7(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.IVectorView_String(it) }
    }
    fun getStrokes(): windows.ui.input.inking.IVectorView_InkStroke? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkRecognitionResult_8(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.IVectorView_InkStroke(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x36461a94u, 0x5068u, 0x40efu, 0x8a052c2fb60908a2uL)
    }
}

object InkRecognitionTarget {
    const val All: Int = 0
    const val Selected: Int = 1
    const val Recent: Int = 2
}

private fun abiIInkRecognizer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class InkRecognizer(ptr: COpaquePointer) : Inspectable(ptr) {
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkRecognizer_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x77ccea3u, 0x904du, 0x442au, 0xb151aaca3631c43buL)
    }
}

class InkRecognizerContainer(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Input.Inking.InkRecognizerContainer"))
    fun setDefaultRecognizer(recognizer: windows.ui.input.inking.InkRecognizer?): Unit = memScoped {
        checkHresult(abiIInkRecognizerContainer_6(ptr, recognizer?.ptr))
        Unit
    }
    suspend fun recognizeAsync(strokeCollection: windows.ui.input.inking.InkStrokeContainer?, recognitionTarget: Int): windows.ui.input.inking.IVectorView_InkRecognitionResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInkRecognizerContainer_7(ptr, strokeCollection?.ptr, recognitionTarget, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xece8567fu, 0x8080u, 0x5cedu, 0x8988bb0364c803d4uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.ui.input.inking.IVectorView_InkRecognitionResult(it) }
            }
        }
    }
    fun getRecognizers(): windows.ui.input.inking.IVectorView_InkRecognizer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkRecognizerContainer_8(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.IVectorView_InkRecognizer(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa74d9a31u, 0x8047u, 0x4698u, 0xa912f82a5085012fuL)
    }
}

private fun abiIInkStroke_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStroke_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStroke_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStroke_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStroke_10(self: COpaquePointer?, a0: UByte): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInkStroke_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_InkStrokeRenderingSegment: CValue<GUID> get() = guidOf(0xf39ea41du, 0x4714u, 0x5d80u, 0x87de973dd26da269uL)

class IVectorView_InkStrokeRenderingSegment(ptr: COpaquePointer) : ComVector<windows.ui.input.inking.InkStrokeRenderingSegment?>(ptr) {
    override operator fun get(index: UInt): windows.ui.input.inking.InkStrokeRenderingSegment? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_22086(ptr, index, out.ptr))
        out.value?.let { windows.ui.input.inking.InkStrokeRenderingSegment(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_22087(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf39ea41du, 0x4714u, 0x5d80u, 0x87de973dd26da269uL)
    }
}

private fun abiIInkStroke_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStroke_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStroke2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStroke2_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

val IID_IVectorView_InkPoint: CValue<GUID> get() = guidOf(0xd1ac414bu, 0xc87du, 0x540fu, 0x8ab14e0d09d9d283uL)

class IVectorView_InkPoint(ptr: COpaquePointer) : ComVector<windows.ui.input.inking.InkPoint?>(ptr) {
    override operator fun get(index: UInt): windows.ui.input.inking.InkPoint? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_22086(ptr, index, out.ptr))
        out.value?.let { windows.ui.input.inking.InkPoint(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_22087(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd1ac414bu, 0xc87du, 0x540fu, 0x8ab14e0d09d9d283uL)
    }
}

private fun abiIInkStroke2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStroke3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_DateTime: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)

private fun abiIReference_1_6_22213(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_DateTime(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_22213(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)
    }
}

private fun abiIInkStroke3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStroke3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_TimeSpan: CValue<GUID> get() = guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)

class IReference_TimeSpan(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_22213(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)
    }
}

private fun abiIInkStroke3_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStroke3_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStroke4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class InkStroke(ptr: COpaquePointer) : Inspectable(ptr) {
    var drawingAttributes: windows.ui.input.inking.InkDrawingAttributes?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkStroke_6(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.InkDrawingAttributes(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIInkStroke_7(ptr, value?.ptr))
        }
    val boundingRect: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIInkStroke_8(ptr, out))
        windows.foundation.Rect.read(out)
    }
    var selected: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInkStroke_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIInkStroke_10(ptr, (if (value) 1 else 0).toUByte()))
        }
    val recognized: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInkStroke_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun getRenderingSegments(): windows.ui.input.inking.IVectorView_InkStrokeRenderingSegment? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkStroke_12(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.IVectorView_InkStrokeRenderingSegment(it) }
    }
    fun clone(): windows.ui.input.inking.InkStroke? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkStroke_13(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.InkStroke(it) }
    }
    var pointTransform: windows.foundation.numerics.Matrix3x2
        get() = memScoped {
        val out = allocArray<LongVar>(3)
        checkHresult(abiIInkStroke2_6(query(this@InkStroke.ptr, guidOf(0x5db9e4f4u, 0xbafau, 0x4de1u, 0x89d3201b1ed7d89buL)), out))
        windows.foundation.numerics.Matrix3x2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(3)
            value.write(s0)
            checkHresult(abiIInkStroke2_7(query(this@InkStroke.ptr, guidOf(0x5db9e4f4u, 0xbafau, 0x4de1u, 0x89d3201b1ed7d89buL)), byValue(s0, 24L)))
        }
    fun getInkPoints(): windows.ui.input.inking.IVectorView_InkPoint? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkStroke2_8(query(this@InkStroke.ptr, guidOf(0x5db9e4f4u, 0xbafau, 0x4de1u, 0x89d3201b1ed7d89buL)), out.ptr))
        out.value?.let { windows.ui.input.inking.IVectorView_InkPoint(it) }
    }
    val id: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIInkStroke3_6(query(this@InkStroke.ptr, guidOf(0x4a807374u, 0x9499u, 0x411du, 0xa1c468855d03d65fuL)), out.ptr))
        out.value
    }
    var strokeStartedTime: windows.ui.input.inking.IReference_DateTime?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkStroke3_7(query(this@InkStroke.ptr, guidOf(0x4a807374u, 0x9499u, 0x411du, 0xa1c468855d03d65fuL)), out.ptr))
        out.value?.let { windows.ui.input.inking.IReference_DateTime(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)) }
            checkHresult(abiIInkStroke3_8(query(this@InkStroke.ptr, guidOf(0x4a807374u, 0x9499u, 0x411du, 0xa1c468855d03d65fuL)), q0))
        }
    var strokeDuration: windows.ui.input.inking.IReference_TimeSpan?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkStroke3_9(query(this@InkStroke.ptr, guidOf(0x4a807374u, 0x9499u, 0x411du, 0xa1c468855d03d65fuL)), out.ptr))
        out.value?.let { windows.ui.input.inking.IReference_TimeSpan(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)) }
            checkHresult(abiIInkStroke3_10(query(this@InkStroke.ptr, guidOf(0x4a807374u, 0x9499u, 0x411du, 0xa1c468855d03d65fuL)), q0))
        }
    val pointerId: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIInkStroke4_6(query(this@InkStroke.ptr, guidOf(0xcd5b62e5u, 0xb6e9u, 0x5b91u, 0xa5771921d2348690uL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x15144d60u, 0xcce3u, 0x4fcfu, 0x9d5211518ab6afd4uL)
    }
}

private fun abiIInkStrokeBuilder_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStrokeBuilder_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIInkStrokeBuilder_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIInkStrokeBuilder_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIInkStrokeBuilder_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_InkPoint: CValue<GUID> get() = guidOf(0x630c0efu, 0xa4e2u, 0x5af6u, 0xb2e98e042e294e17uL)

val IID_IIterator_InkPoint: CValue<GUID> get() = guidOf(0x47415452u, 0xdb79u, 0x567eu, 0x84d5e9912330f944uL)

class IIterator_InkPoint(ptr: COpaquePointer) : ComIterator<windows.ui.input.inking.InkPoint?>(ptr) {
    override val current: windows.ui.input.inking.InkPoint? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_22093(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.InkPoint(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_22094(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_22095(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x47415452u, 0xdb79u, 0x567eu, 0x84d5e9912330f944uL)
    }
}

class IIterable_InkPoint(ptr: COpaquePointer) : ComIterable<windows.ui.input.inking.InkPoint?>(ptr) {
    override fun first(): windows.ui.input.inking.IIterator_InkPoint? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_22096(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.IIterator_InkPoint(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x630c0efu, 0xa4e2u, 0x5af6u, 0xb2e98e042e294e17uL)
    }
}

private fun abiIInkStrokeBuilder2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIInkStrokeBuilder3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3), address(a4))

class InkStrokeBuilder(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Input.Inking.InkStrokeBuilder"))
    fun beginStroke(pointerPoint: windows.ui.input.PointerPoint?): Unit = memScoped {
        checkHresult(abiIInkStrokeBuilder_6(ptr, pointerPoint?.ptr))
        Unit
    }
    fun appendToStroke(pointerPoint: windows.ui.input.PointerPoint?): windows.ui.input.PointerPoint? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkStrokeBuilder_7(ptr, pointerPoint?.ptr, out.ptr))
        out.value?.let { windows.ui.input.PointerPoint(it) }
    }
    fun endStroke(pointerPoint: windows.ui.input.PointerPoint?): windows.ui.input.inking.InkStroke? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkStrokeBuilder_8(ptr, pointerPoint?.ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.InkStroke(it) }
    }
    fun createStroke(points: Inspectable?): windows.ui.input.inking.InkStroke? = memScoped {
        val q0 = points?.let { query(it.ptr, guidOf(0xc192280du, 0x3a09u, 0x5423u, 0x9dc567b83ebde41duL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkStrokeBuilder_9(ptr, q0, out.ptr))
        out.value?.let { windows.ui.input.inking.InkStroke(it) }
    }
    fun setDefaultDrawingAttributes(drawingAttributes: windows.ui.input.inking.InkDrawingAttributes?): Unit = memScoped {
        checkHresult(abiIInkStrokeBuilder_10(ptr, drawingAttributes?.ptr))
        Unit
    }
    fun createStrokeFromInkPoints(inkPoints: Inspectable?, transform: windows.foundation.numerics.Matrix3x2): windows.ui.input.inking.InkStroke? = memScoped {
        val q0 = inkPoints?.let { query(it.ptr, guidOf(0x630c0efu, 0xa4e2u, 0x5af6u, 0xb2e98e042e294e17uL)) }
        val s1 = allocArray<LongVar>(3)
        transform.write(s1)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkStrokeBuilder2_6(query(this@InkStrokeBuilder.ptr, guidOf(0xbd82bc27u, 0x731fu, 0x4cbcu, 0xbbbf6d468044f1e5uL)), q0, byValue(s1, 24L), out.ptr))
        out.value?.let { windows.ui.input.inking.InkStroke(it) }
    }
    fun createStrokeFromInkPoints(inkPoints: Inspectable?, transform: windows.foundation.numerics.Matrix3x2, strokeStartedTime: Inspectable?, strokeDuration: Inspectable?): windows.ui.input.inking.InkStroke? = memScoped {
        val q0 = inkPoints?.let { query(it.ptr, guidOf(0x630c0efu, 0xa4e2u, 0x5af6u, 0xb2e98e042e294e17uL)) }
        val s1 = allocArray<LongVar>(3)
        transform.write(s1)
        val q2 = strokeStartedTime?.let { query(it.ptr, guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)) }
        val q3 = strokeDuration?.let { query(it.ptr, guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkStrokeBuilder3_6(query(this@InkStrokeBuilder.ptr, guidOf(0xb2c71fcdu, 0x5472u, 0x46b1u, 0xa81dc37a3d169441uL)), q0, byValue(s1, 24L), q2, q3, out.ptr))
        out.value?.let { windows.ui.input.inking.InkStroke(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x82bbd1dcu, 0x1c63u, 0x41dcu, 0x9e074b4a70ced801uL)
    }
}

val IID_IIterable_InkStroke: CValue<GUID> get() = guidOf(0xbbc11401u, 0x89d0u, 0x5305u, 0xa3b336c887714b9buL)

val IID_IIterator_InkStroke: CValue<GUID> get() = guidOf(0x5608d5a9u, 0xe7e4u, 0x5a0bu, 0x941fb7fed76b35bfuL)

class IIterator_InkStroke(ptr: COpaquePointer) : ComIterator<windows.ui.input.inking.InkStroke?>(ptr) {
    override val current: windows.ui.input.inking.InkStroke? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_22093(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.InkStroke(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_22094(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_22095(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5608d5a9u, 0xe7e4u, 0x5a0bu, 0x941fb7fed76b35bfuL)
    }
}

class IIterable_InkStroke(ptr: COpaquePointer) : ComIterable<windows.ui.input.inking.InkStroke?>(ptr) {
    override fun first(): windows.ui.input.inking.IIterator_InkStroke? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_22096(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.IIterator_InkStroke(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbbc11401u, 0x89d0u, 0x5305u, 0xa3b336c887714b9buL)
    }
}

private fun abiIInkStrokeContainer2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStrokeContainer2_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIInkStrokeContainer3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIInkStrokeContainer3_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class InkStrokeContainer(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Input.Inking.InkStrokeContainer"))
    val boundingRect: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIInkStrokeContainer_6(ptr, out))
        windows.foundation.Rect.read(out)
    }
    fun addStroke(stroke: windows.ui.input.inking.InkStroke?): Unit = memScoped {
        checkHresult(abiIInkStrokeContainer_7(ptr, stroke?.ptr))
        Unit
    }
    fun deleteSelected(): windows.foundation.Rect = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIInkStrokeContainer_8(ptr, out))
        windows.foundation.Rect.read(out)
    }
    fun moveSelected(translation: windows.foundation.Point): windows.foundation.Rect = memScoped {
        val s0 = allocArray<LongVar>(1)
        translation.write(s0)
        val out = allocArray<LongVar>(2)
        checkHresult(abiIInkStrokeContainer_9(ptr, byValue(s0, 8L), out))
        windows.foundation.Rect.read(out)
    }
    fun selectWithPolyLine(polyline: Inspectable?): windows.foundation.Rect = memScoped {
        val q0 = polyline?.let { query(it.ptr, guidOf(0xc192280du, 0x3a09u, 0x5423u, 0x9dc567b83ebde41duL)) }
        val out = allocArray<LongVar>(2)
        checkHresult(abiIInkStrokeContainer_10(ptr, q0, out))
        windows.foundation.Rect.read(out)
    }
    fun selectWithLine(from: windows.foundation.Point, to: windows.foundation.Point): windows.foundation.Rect = memScoped {
        val s0 = allocArray<LongVar>(1)
        from.write(s0)
        val s1 = allocArray<LongVar>(1)
        to.write(s1)
        val out = allocArray<LongVar>(2)
        checkHresult(abiIInkStrokeContainer_11(ptr, byValue(s0, 8L), byValue(s1, 8L), out))
        windows.foundation.Rect.read(out)
    }
    fun copySelectedToClipboard(): Unit = memScoped {
        checkHresult(abiIInkStrokeContainer_12(ptr))
        Unit
    }
    fun pasteFromClipboard(position: windows.foundation.Point): windows.foundation.Rect = memScoped {
        val s0 = allocArray<LongVar>(1)
        position.write(s0)
        val out = allocArray<LongVar>(2)
        checkHresult(abiIInkStrokeContainer_13(ptr, byValue(s0, 8L), out))
        windows.foundation.Rect.read(out)
    }
    fun canPasteFromClipboard(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInkStrokeContainer_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun loadAsync(inputStream: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = inputStream?.let { query(it.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInkStrokeContainer_15(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xe6ff857bu, 0xf160u, 0x571au, 0xa9342c61f98c862duL)) { op ->
            results(op, 10)
        }
    }
    suspend fun saveAsync(outputStream: Inspectable?): UInt {
        val operation = memScoped {
            val q0 = outputStream?.let { query(it.ptr, guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInkStrokeContainer_16(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x1e466dc5u, 0x840fu, 0x54f9u, 0xb8775e3a9f4b6c74uL)) { op ->
            memScoped {
                val out = alloc<UIntVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value
            }
        }
    }
    fun updateRecognitionResults(recognitionResults: Inspectable?): Unit = memScoped {
        val q0 = recognitionResults?.let { query(it.ptr, guidOf(0xecfc4f0bu, 0x112cu, 0x5cd3u, 0xacf0d746d6bdfeb5uL)) }
        checkHresult(abiIInkStrokeContainer_17(ptr, q0))
        Unit
    }
    fun getStrokes(): windows.ui.input.inking.IVectorView_InkStroke? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkStrokeContainer_18(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.IVectorView_InkStroke(it) }
    }
    fun getRecognitionResults(): windows.ui.input.inking.IVectorView_InkRecognitionResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkStrokeContainer_19(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.IVectorView_InkRecognitionResult(it) }
    }
    fun addStrokes(strokes: Inspectable?): Unit = memScoped {
        val q0 = strokes?.let { query(it.ptr, guidOf(0xbbc11401u, 0x89d0u, 0x5305u, 0xa3b336c887714b9buL)) }
        checkHresult(abiIInkStrokeContainer2_6(query(this@InkStrokeContainer.ptr, guidOf(0x8901d364u, 0xda36u, 0x4bcfu, 0x9e5cd195825995b4uL)), q0))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIInkStrokeContainer2_7(query(this@InkStrokeContainer.ptr, guidOf(0x8901d364u, 0xda36u, 0x4bcfu, 0x9e5cd195825995b4uL))))
        Unit
    }
    suspend fun saveAsync(outputStream: Inspectable?, inkPersistenceFormat: Int): UInt {
        val operation = memScoped {
            val q0 = outputStream?.let { query(it.ptr, guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInkStrokeContainer3_6(query(this@InkStrokeContainer.ptr, guidOf(0x3d07bea5u, 0xbaeau, 0x4c82u, 0xa7197b83da1067d2uL)), q0, inkPersistenceFormat, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x1e466dc5u, 0x840fu, 0x54f9u, 0xb8775e3a9f4b6c74uL)) { op ->
            memScoped {
                val out = alloc<UIntVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value
            }
        }
    }
    fun getStrokeById(id: UInt): windows.ui.input.inking.InkStroke? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkStrokeContainer3_7(query(this@InkStrokeContainer.ptr, guidOf(0x3d07bea5u, 0xbaeau, 0x4c82u, 0xa7197b83da1067d2uL)), id, out.ptr))
        out.value?.let { windows.ui.input.inking.InkStroke(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x22accbc6u, 0xfaa9u, 0x4f14u, 0xb68cf6cee670ae16uL)
    }
}

private fun abiIInkStrokeInput_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class InkStrokeInput(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onStrokeStarted(handler: (windows.ui.input.inking.InkStrokeInput?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xbf66b962u, 0x702du, 0x5c07u, 0xa2d515f21583c43auL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.inking.InkStrokeInput(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onStrokeContinued(handler: (windows.ui.input.inking.InkStrokeInput?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0xbf66b962u, 0x702du, 0x5c07u, 0xa2d515f21583c43auL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.inking.InkStrokeInput(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onStrokeEnded(handler: (windows.ui.input.inking.InkStrokeInput?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0xbf66b962u, 0x702du, 0x5c07u, 0xa2d515f21583c43auL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.inking.InkStrokeInput(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onStrokeCanceled(handler: (windows.ui.input.inking.InkStrokeInput?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0xbf66b962u, 0x702du, 0x5c07u, 0xa2d515f21583c43auL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.inking.InkStrokeInput(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val inkPresenter: windows.ui.input.inking.InkPresenter? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkStrokeInput_14(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.InkPresenter(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcf2ffe7bu, 0x5e10u, 0x43c6u, 0xa08088f26e1dc67duL)
    }
}

private fun abiIInkStrokeRenderingSegment_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStrokeRenderingSegment_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStrokeRenderingSegment_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStrokeRenderingSegment_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStrokeRenderingSegment_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStrokeRenderingSegment_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkStrokeRenderingSegment_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class InkStrokeRenderingSegment(ptr: COpaquePointer) : Inspectable(ptr) {
    val position: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIInkStrokeRenderingSegment_6(ptr, out))
        windows.foundation.Point.read(out)
    }
    val bezierControlPoint1: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIInkStrokeRenderingSegment_7(ptr, out))
        windows.foundation.Point.read(out)
    }
    val bezierControlPoint2: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIInkStrokeRenderingSegment_8(ptr, out))
        windows.foundation.Point.read(out)
    }
    val pressure: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIInkStrokeRenderingSegment_9(ptr, out.ptr))
        out.value
    }
    val tiltX: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIInkStrokeRenderingSegment_10(ptr, out.ptr))
        out.value
    }
    val tiltY: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIInkStrokeRenderingSegment_11(ptr, out.ptr))
        out.value
    }
    val twist: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIInkStrokeRenderingSegment_12(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x68510f1fu, 0x88e3u, 0x477au, 0xa2fa569f5f1f9bd5uL)
    }
}

private fun abiIInkStrokesCollectedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class InkStrokesCollectedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val strokes: windows.ui.input.inking.IVectorView_InkStroke? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkStrokesCollectedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.IVectorView_InkStroke(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc4f3f229u, 0x1938u, 0x495cu, 0xb4d96de4b08d4811uL)
    }
}

private fun abiIInkStrokesErasedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class InkStrokesErasedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val strokes: windows.ui.input.inking.IVectorView_InkStroke? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkStrokesErasedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.IVectorView_InkStroke(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa4216a22u, 0x1503u, 0x4ebfu, 0x8ff52de84584a8aauL)
    }
}

private fun abiIInkSynchronizer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInkSynchronizer_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class InkSynchronizer(ptr: COpaquePointer) : Inspectable(ptr) {
    fun beginDry(): windows.ui.input.inking.IVectorView_InkStroke? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkSynchronizer_6(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.IVectorView_InkStroke(it) }
    }
    fun endDry(): Unit = memScoped {
        checkHresult(abiIInkSynchronizer_7(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b9ea160u, 0xae9bu, 0x45f9u, 0x84074b493b163661uL)
    }
}

private fun abiIInkUnprocessedInput_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class InkUnprocessedInput(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onPointerEntered(handler: (windows.ui.input.inking.InkUnprocessedInput?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x4a86bd78u, 0x5bcfu, 0x5edeu, 0x8f65a8c65235055cuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.inking.InkUnprocessedInput(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerHovered(handler: (windows.ui.input.inking.InkUnprocessedInput?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x4a86bd78u, 0x5bcfu, 0x5edeu, 0x8f65a8c65235055cuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.inking.InkUnprocessedInput(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerExited(handler: (windows.ui.input.inking.InkUnprocessedInput?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x4a86bd78u, 0x5bcfu, 0x5edeu, 0x8f65a8c65235055cuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.inking.InkUnprocessedInput(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerPressed(handler: (windows.ui.input.inking.InkUnprocessedInput?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0x4a86bd78u, 0x5bcfu, 0x5edeu, 0x8f65a8c65235055cuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.inking.InkUnprocessedInput(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerMoved(handler: (windows.ui.input.inking.InkUnprocessedInput?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0x4a86bd78u, 0x5bcfu, 0x5edeu, 0x8f65a8c65235055cuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.inking.InkUnprocessedInput(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerReleased(handler: (windows.ui.input.inking.InkUnprocessedInput?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 16, 17, delegate2(guidOf(0x4a86bd78u, 0x5bcfu, 0x5edeu, 0x8f65a8c65235055cuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.inking.InkUnprocessedInput(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPointerLost(handler: (windows.ui.input.inking.InkUnprocessedInput?, windows.ui.core.PointerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 18, 19, delegate2(guidOf(0x4a86bd78u, 0x5bcfu, 0x5edeu, 0x8f65a8c65235055cuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.inking.InkUnprocessedInput(it) }
            val p1 = lent(a1) { windows.ui.core.PointerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val inkPresenter: windows.ui.input.inking.InkPresenter? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInkUnprocessedInput_20(ptr, out.ptr))
        out.value?.let { windows.ui.input.inking.InkPresenter(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdb4445e0u, 0x8398u, 0x4921u, 0xac3bab978c5ba256uL)
    }
}

private fun abiIPenAndInkSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPenAndInkSettings_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPenAndInkSettings_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPenAndInkSettings_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPenAndInkSettings_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPenAndInkSettings_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPenAndInkSettings2_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPenAndInkSettingsStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PenAndInkSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    val isHandwritingDirectlyIntoTextFieldEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPenAndInkSettings_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val penHandedness: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPenAndInkSettings_7(ptr, out.ptr))
        out.value
    }
    val handwritingLineHeight: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPenAndInkSettings_8(ptr, out.ptr))
        out.value
    }
    val fontFamilyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPenAndInkSettings_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val userConsentsToHandwritingTelemetryCollection: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPenAndInkSettings_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isTouchHandwritingEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPenAndInkSettings_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun setPenHandedness(value0: Int): Unit = memScoped {
        checkHresult(abiIPenAndInkSettings2_6(query(this@PenAndInkSettings.ptr, guidOf(0x3262da53u, 0x1f44u, 0x55e2u, 0x9929ebf77e5481b8uL)), value0))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbc2ceb8fu, 0x66u, 0x44a8u, 0xbb7ab839b3deb8f5uL)
        fun getDefault(): windows.ui.input.inking.PenAndInkSettings? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPenAndInkSettingsStatics_6(factory("Windows.UI.Input.Inking.PenAndInkSettings", guidOf(0xed6dd036u, 0x5708u, 0x5c3cu, 0x96dbf2f552eab641uL)), out.ptr))
            out.value?.let { windows.ui.input.inking.PenAndInkSettings(it) }
        }
    
    }
}

object PenHandedness {
    const val Right: Int = 0
    const val Left: Int = 1
}

object PenTipShape {
    const val Circle: Int = 0
    const val Rectangle: Int = 1
}

