@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.text.core

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiICoreTextCompositionCompletedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_CoreTextCompositionSegment: CValue<GUID> get() = guidOf(0x214b64ffu, 0xcf4du, 0x5dd4u, 0x932a7bc66e69036euL)

private fun abiIVectorView_1_6_23349(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_23350(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_CoreTextCompositionSegment(ptr: COpaquePointer) : ComVector<windows.ui.text.core.CoreTextCompositionSegment?>(ptr) {
    override operator fun get(index: UInt): windows.ui.text.core.CoreTextCompositionSegment? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_23349(ptr, index, out.ptr))
        out.value?.let { windows.ui.text.core.CoreTextCompositionSegment(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_23350(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x214b64ffu, 0xcf4du, 0x5dd4u, 0x932a7bc66e69036euL)
    }
}

private fun abiICoreTextCompositionCompletedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreTextCompositionCompletedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CoreTextCompositionCompletedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val isCanceled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreTextCompositionCompletedEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val compositionSegments: windows.ui.text.core.IVectorView_CoreTextCompositionSegment? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreTextCompositionCompletedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.ui.text.core.IVectorView_CoreTextCompositionSegment(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreTextCompositionCompletedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1f34ebb6u, 0xb79fu, 0x4121u, 0xa5e7fda9b8616e30uL)
    }
}

private fun abiICoreTextCompositionSegment_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreTextCompositionSegment_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

data class CoreTextRange(val startCaretPosition: Int, val endCaretPosition: Int) {
    fun write(memory: COpaquePointer) {
        fieldAt<IntVar>(memory, 0L).value = startCaretPosition
        fieldAt<IntVar>(memory, 4L).value = endCaretPosition
    }

    companion object {
        fun read(memory: COpaquePointer): CoreTextRange = CoreTextRange(fieldAt<IntVar>(memory, 0L).value, fieldAt<IntVar>(memory, 4L).value)
    }
}

class CoreTextCompositionSegment(ptr: COpaquePointer) : Inspectable(ptr) {
    val preconversionString: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreTextCompositionSegment_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val range: windows.ui.text.core.CoreTextRange get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICoreTextCompositionSegment_7(ptr, out))
        windows.ui.text.core.CoreTextRange.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x776c6bd9u, 0x4eadu, 0x4da7u, 0x8f473a88b523cc34uL)
    }
}

private fun abiICoreTextCompositionStartedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreTextCompositionStartedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CoreTextCompositionStartedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val isCanceled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreTextCompositionStartedEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreTextCompositionStartedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x276b16a9u, 0x64e7u, 0x4ab0u, 0xbc4ba02d73835bfbuL)
    }
}

private fun abiICoreTextEditContext_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreTextEditContext_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreTextEditContext_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreTextEditContext_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICoreTextEditContext_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreTextEditContext_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICoreTextEditContext_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreTextEditContext_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICoreTextEditContext_32(self: COpaquePointer?): Int = method(self, 32).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICoreTextEditContext_33(self: COpaquePointer?): Int = method(self, 33).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICoreTextEditContext_34(self: COpaquePointer?, a0: Long, a1: Int, a2: Long): Int = method(self, 34).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), a0, a1, a2)

private fun abiICoreTextEditContext_35(self: COpaquePointer?, a0: Long): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiICoreTextEditContext_36(self: COpaquePointer?): Int = method(self, 36).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class CoreTextEditContext(ptr: COpaquePointer) : Inspectable(ptr) {
    var name: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreTextEditContext_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiICoreTextEditContext_7(ptr, h0))
        }
    var inputScope: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICoreTextEditContext_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICoreTextEditContext_9(ptr, value))
        }
    var isReadOnly: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreTextEditContext_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICoreTextEditContext_11(ptr, (if (value) 1 else 0).toUByte()))
        }
    var inputPaneDisplayPolicy: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICoreTextEditContext_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICoreTextEditContext_13(ptr, value))
        }
    fun onTextRequested(handler: (windows.ui.text.core.CoreTextEditContext?, windows.ui.text.core.CoreTextTextRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0xc7e08176u, 0x4134u, 0x50b7u, 0xbc73729e9f9ad22auL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.text.core.CoreTextEditContext(it) }
            val p1 = lent(a1) { windows.ui.text.core.CoreTextTextRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onSelectionRequested(handler: (windows.ui.text.core.CoreTextEditContext?, windows.ui.text.core.CoreTextSelectionRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 16, 17, delegate2(guidOf(0x882e51e1u, 0xf4a3u, 0x57e5u, 0x93926a8c38579181uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.text.core.CoreTextEditContext(it) }
            val p1 = lent(a1) { windows.ui.text.core.CoreTextSelectionRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onLayoutRequested(handler: (windows.ui.text.core.CoreTextEditContext?, windows.ui.text.core.CoreTextLayoutRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 18, 19, delegate2(guidOf(0x1a5f5596u, 0x561cu, 0x57f6u, 0xa4ffcb85013c6544uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.text.core.CoreTextEditContext(it) }
            val p1 = lent(a1) { windows.ui.text.core.CoreTextLayoutRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onTextUpdating(handler: (windows.ui.text.core.CoreTextEditContext?, windows.ui.text.core.CoreTextTextUpdatingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 20, 21, delegate2(guidOf(0xfd896a84u, 0xdf7cu, 0x50d5u, 0x916758f616bddb6euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.text.core.CoreTextEditContext(it) }
            val p1 = lent(a1) { windows.ui.text.core.CoreTextTextUpdatingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onSelectionUpdating(handler: (windows.ui.text.core.CoreTextEditContext?, windows.ui.text.core.CoreTextSelectionUpdatingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 22, 23, delegate2(guidOf(0x6b140a40u, 0xd461u, 0x555au, 0xb6eb5dbb8e2101e5uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.text.core.CoreTextEditContext(it) }
            val p1 = lent(a1) { windows.ui.text.core.CoreTextSelectionUpdatingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onFormatUpdating(handler: (windows.ui.text.core.CoreTextEditContext?, windows.ui.text.core.CoreTextFormatUpdatingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 24, 25, delegate2(guidOf(0x3e4ef599u, 0x4cc2u, 0x5248u, 0xbf2d13f17613b0a6uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.text.core.CoreTextEditContext(it) }
            val p1 = lent(a1) { windows.ui.text.core.CoreTextFormatUpdatingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onCompositionStarted(handler: (windows.ui.text.core.CoreTextEditContext?, windows.ui.text.core.CoreTextCompositionStartedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 26, 27, delegate2(guidOf(0xe671d625u, 0x5b59u, 0x57e6u, 0xa92e40009507853auL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.text.core.CoreTextEditContext(it) }
            val p1 = lent(a1) { windows.ui.text.core.CoreTextCompositionStartedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onCompositionCompleted(handler: (windows.ui.text.core.CoreTextEditContext?, windows.ui.text.core.CoreTextCompositionCompletedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 28, 29, delegate2(guidOf(0xa2d7059eu, 0x68edu, 0x5260u, 0x8d8e1dcf3d25d663uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.text.core.CoreTextEditContext(it) }
            val p1 = lent(a1) { windows.ui.text.core.CoreTextCompositionCompletedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onFocusRemoved(handler: (windows.ui.text.core.CoreTextEditContext?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 30, 31, delegate2(guidOf(0xef53b467u, 0xc472u, 0x5b59u, 0xa82738adc3a9d326uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.text.core.CoreTextEditContext(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun notifyFocusEnter(): Unit = memScoped {
        checkHresult(abiICoreTextEditContext_32(ptr))
        Unit
    }
    fun notifyFocusLeave(): Unit = memScoped {
        checkHresult(abiICoreTextEditContext_33(ptr))
        Unit
    }
    fun notifyTextChanged(modifiedRange: windows.ui.text.core.CoreTextRange, newLength: Int, newSelection: windows.ui.text.core.CoreTextRange): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        modifiedRange.write(s0)
        val s2 = allocArray<LongVar>(1)
        newSelection.write(s2)
        checkHresult(abiICoreTextEditContext_34(ptr, byValue(s0, 8L), newLength, byValue(s2, 8L)))
        Unit
    }
    fun notifySelectionChanged(selection: windows.ui.text.core.CoreTextRange): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        selection.write(s0)
        checkHresult(abiICoreTextEditContext_35(ptr, byValue(s0, 8L)))
        Unit
    }
    fun notifyLayoutChanged(): Unit = memScoped {
        checkHresult(abiICoreTextEditContext_36(ptr))
        Unit
    }
    fun onNotifyFocusLeaveCompleted(handler: (windows.ui.text.core.CoreTextEditContext?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@CoreTextEditContext.ptr, guidOf(0xb1867dbbu, 0x83bu, 0x49e1u, 0xb2812b35d62bf466uL)), 6, 7, delegate2(guidOf(0xef53b467u, 0xc472u, 0x5b59u, 0xa82738adc3a9d326uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.text.core.CoreTextEditContext(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbf6608afu, 0x4041u, 0x47c3u, 0xb263a918eb5eaef2uL)
    }
}

private fun abiICoreTextFormatUpdatingEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_UIElementType: CValue<GUID> get() = guidOf(0xe17e08c9u, 0x7debu, 0x51d1u, 0x8487334eb3fe4691uL)

private fun abiIReference_1_6_23371(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_UIElementType(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIReference_1_6_23371(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe17e08c9u, 0x7debu, 0x51d1u, 0x8487334eb3fe4691uL)
    }
}

private fun abiICoreTextFormatUpdatingEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreTextFormatUpdatingEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreTextFormatUpdatingEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_UnderlineType: CValue<GUID> get() = guidOf(0x1b63ec17u, 0x7b2bu, 0x59feu, 0xab9db60ea4f9c9b8uL)

class IReference_UnderlineType(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIReference_1_6_23371(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1b63ec17u, 0x7b2bu, 0x59feu, 0xab9db60ea4f9c9b8uL)
    }
}

private fun abiICoreTextFormatUpdatingEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreTextFormatUpdatingEventArgs_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreTextFormatUpdatingEventArgs_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreTextFormatUpdatingEventArgs_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICoreTextFormatUpdatingEventArgs_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreTextFormatUpdatingEventArgs_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CoreTextFormatUpdatingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val range: windows.ui.text.core.CoreTextRange get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICoreTextFormatUpdatingEventArgs_6(ptr, out))
        windows.ui.text.core.CoreTextRange.read(out)
    }
    val textColor: windows.ui.text.core.IReference_UIElementType? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreTextFormatUpdatingEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.ui.text.core.IReference_UIElementType(it) }
    }
    val backgroundColor: windows.ui.text.core.IReference_UIElementType? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreTextFormatUpdatingEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.ui.text.core.IReference_UIElementType(it) }
    }
    val underlineColor: windows.ui.text.core.IReference_UIElementType? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreTextFormatUpdatingEventArgs_9(ptr, out.ptr))
        out.value?.let { windows.ui.text.core.IReference_UIElementType(it) }
    }
    val underlineType: windows.ui.text.core.IReference_UnderlineType? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreTextFormatUpdatingEventArgs_10(ptr, out.ptr))
        out.value?.let { windows.ui.text.core.IReference_UnderlineType(it) }
    }
    val reason: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICoreTextFormatUpdatingEventArgs_11(ptr, out.ptr))
        out.value
    }
    var result: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICoreTextFormatUpdatingEventArgs_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICoreTextFormatUpdatingEventArgs_13(ptr, value))
        }
    val isCanceled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreTextFormatUpdatingEventArgs_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreTextFormatUpdatingEventArgs_15(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7310bd33u, 0xb4a8u, 0x43b1u, 0xb37b0724d4aca7abuL)
    }
}

object CoreTextFormatUpdatingReason {
    const val None: Int = 0
    const val CompositionUnconverted: Int = 1
    const val CompositionConverted: Int = 2
    const val CompositionTargetUnconverted: Int = 3
    const val CompositionTargetConverted: Int = 4
}

object CoreTextFormatUpdatingResult {
    const val Succeeded: Int = 0
    const val Failed: Int = 1
}

object CoreTextInputPaneDisplayPolicy {
    const val Automatic: Int = 0
    const val Manual: Int = 1
}

object CoreTextInputScope {
    const val Default: Int = 0
    const val Url: Int = 1
    const val FilePath: Int = 2
    const val FileName: Int = 3
    const val EmailUserName: Int = 4
    const val EmailAddress: Int = 5
    const val UserName: Int = 6
    const val PersonalFullName: Int = 7
    const val PersonalNamePrefix: Int = 8
    const val PersonalGivenName: Int = 9
    const val PersonalMiddleName: Int = 10
    const val PersonalSurname: Int = 11
    const val PersonalNameSuffix: Int = 12
    const val Address: Int = 13
    const val AddressPostalCode: Int = 14
    const val AddressStreet: Int = 15
    const val AddressStateOrProvince: Int = 16
    const val AddressCity: Int = 17
    const val AddressCountryName: Int = 18
    const val AddressCountryShortName: Int = 19
    const val CurrencyAmountAndSymbol: Int = 20
    const val CurrencyAmount: Int = 21
    const val Date: Int = 22
    const val DateMonth: Int = 23
    const val DateDay: Int = 24
    const val DateYear: Int = 25
    const val DateMonthName: Int = 26
    const val DateDayName: Int = 27
    const val Number: Int = 29
    const val SingleCharacter: Int = 30
    const val Password: Int = 31
    const val TelephoneNumber: Int = 32
    const val TelephoneCountryCode: Int = 33
    const val TelephoneAreaCode: Int = 34
    const val TelephoneLocalNumber: Int = 35
    const val Time: Int = 36
    const val TimeHour: Int = 37
    const val TimeMinuteOrSecond: Int = 38
    const val NumberFullWidth: Int = 39
    const val AlphanumericHalfWidth: Int = 40
    const val AlphanumericFullWidth: Int = 41
    const val CurrencyChinese: Int = 42
    const val Bopomofo: Int = 43
    const val Hiragana: Int = 44
    const val KatakanaHalfWidth: Int = 45
    const val KatakanaFullWidth: Int = 46
    const val Hanja: Int = 47
    const val HangulHalfWidth: Int = 48
    const val HangulFullWidth: Int = 49
    const val Search: Int = 50
    const val Formula: Int = 51
    const val SearchIncremental: Int = 52
    const val ChineseHalfWidth: Int = 53
    const val ChineseFullWidth: Int = 54
    const val NativeScript: Int = 55
    const val Text: Int = 57
    const val Chat: Int = 58
    const val NameOrPhoneNumber: Int = 59
    const val EmailUserNameOrAddress: Int = 60
    const val Private: Int = 61
    const val Maps: Int = 62
    const val PasswordNumeric: Int = 63
    const val FormulaNumber: Int = 67
    const val ChatWithoutEmoji: Int = 68
    const val Digits: Int = 28
    const val PinNumeric: Int = 64
    const val PinAlphanumeric: Int = 65
}

private fun abiICoreTextLayoutBounds_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreTextLayoutBounds_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiICoreTextLayoutBounds_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreTextLayoutBounds_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class CoreTextLayoutBounds(ptr: COpaquePointer) : Inspectable(ptr) {
    var textBounds: windows.foundation.Rect
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiICoreTextLayoutBounds_6(ptr, out))
        windows.foundation.Rect.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiICoreTextLayoutBounds_7(ptr, byValue(s0, 16L)))
        }
    var controlBounds: windows.foundation.Rect
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiICoreTextLayoutBounds_8(ptr, out))
        windows.foundation.Rect.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiICoreTextLayoutBounds_9(ptr, byValue(s0, 16L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe972c974u, 0x4436u, 0x4917u, 0x80d0a525e4ca6780uL)
    }
}

private fun abiICoreTextLayoutRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreTextLayoutRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreTextLayoutRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreTextLayoutRequest_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreTextLayoutRequest2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CoreTextLayoutRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val range: windows.ui.text.core.CoreTextRange get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICoreTextLayoutRequest_6(ptr, out))
        windows.ui.text.core.CoreTextRange.read(out)
    }
    val layoutBounds: windows.ui.text.core.CoreTextLayoutBounds? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreTextLayoutRequest_7(ptr, out.ptr))
        out.value?.let { windows.ui.text.core.CoreTextLayoutBounds(it) }
    }
    val isCanceled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreTextLayoutRequest_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreTextLayoutRequest_9(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }
    val layoutBoundsVisualPixels: windows.ui.text.core.CoreTextLayoutBounds? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreTextLayoutRequest2_6(query(this@CoreTextLayoutRequest.ptr, guidOf(0x676de624u, 0xcd3du, 0x4bcdu, 0xbf017f7110954511uL)), out.ptr))
        out.value?.let { windows.ui.text.core.CoreTextLayoutBounds(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2555a8ccu, 0x51fdu, 0x4f03u, 0x98bfac78174d68e0uL)
    }
}

private fun abiICoreTextLayoutRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CoreTextLayoutRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.ui.text.core.CoreTextLayoutRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreTextLayoutRequestedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.text.core.CoreTextLayoutRequest(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb1dc6ae0u, 0x9a7bu, 0x4e9eu, 0xa5664a6b5f8ad676uL)
    }
}

private fun abiICoreTextSelectionRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreTextSelectionRequest_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiICoreTextSelectionRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreTextSelectionRequest_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CoreTextSelectionRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    var selection: windows.ui.text.core.CoreTextRange
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICoreTextSelectionRequest_6(ptr, out))
        windows.ui.text.core.CoreTextRange.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiICoreTextSelectionRequest_7(ptr, byValue(s0, 8L)))
        }
    val isCanceled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreTextSelectionRequest_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreTextSelectionRequest_9(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf0a70403u, 0x208bu, 0x4301u, 0x883c74ca7485fd8duL)
    }
}

private fun abiICoreTextSelectionRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CoreTextSelectionRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.ui.text.core.CoreTextSelectionRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreTextSelectionRequestedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.text.core.CoreTextSelectionRequest(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x13c6682bu, 0xf614u, 0x421au, 0x8f4b9ec8a5a37fcduL)
    }
}

private fun abiICoreTextSelectionUpdatingEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreTextSelectionUpdatingEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreTextSelectionUpdatingEventArgs_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICoreTextSelectionUpdatingEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreTextSelectionUpdatingEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CoreTextSelectionUpdatingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val selection: windows.ui.text.core.CoreTextRange get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICoreTextSelectionUpdatingEventArgs_6(ptr, out))
        windows.ui.text.core.CoreTextRange.read(out)
    }
    var result: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICoreTextSelectionUpdatingEventArgs_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICoreTextSelectionUpdatingEventArgs_8(ptr, value))
        }
    val isCanceled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreTextSelectionUpdatingEventArgs_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreTextSelectionUpdatingEventArgs_10(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd445839fu, 0xfe7fu, 0x4bd5u, 0x8a260922c1b3e639uL)
    }
}

object CoreTextSelectionUpdatingResult {
    const val Succeeded: Int = 0
    const val Failed: Int = 1
}

private fun abiICoreTextServicesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CoreTextServicesConstants(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val hiddenCharacter: Char get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiICoreTextServicesStatics_6(factory("Windows.UI.Text.Core.CoreTextServicesConstants", guidOf(0x91859a46u, 0xeccfu, 0x47a4u, 0x8ae7098a9c6fbb15uL)), out.ptr))
            out.value.toInt().toChar()
        }
    
    }
}

private fun abiICoreTextServicesManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreTextServicesManager_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreTextServicesManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CoreTextServicesManager(ptr: COpaquePointer) : Inspectable(ptr) {
    val inputLanguage: windows.globalization.Language? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreTextServicesManager_6(ptr, out.ptr))
        out.value?.let { windows.globalization.Language(it) }
    }
    fun onInputLanguageChanged(handler: (windows.ui.text.core.CoreTextServicesManager?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 7, 8, delegate2(guidOf(0x112fb01du, 0x260au, 0x51c6u, 0x91985db3e6e9ef3duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.text.core.CoreTextServicesManager(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun createEditContext(): windows.ui.text.core.CoreTextEditContext? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreTextServicesManager_9(ptr, out.ptr))
        out.value?.let { windows.ui.text.core.CoreTextEditContext(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc2507d83u, 0x6e0au, 0x4a8au, 0xbdf81948874854bauL)
        fun getForCurrentView(): windows.ui.text.core.CoreTextServicesManager? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICoreTextServicesManagerStatics_6(factory("Windows.UI.Text.Core.CoreTextServicesManager", guidOf(0x1520a388u, 0xe2cfu, 0x4d65u, 0xaeb9b32d86fe39b9uL)), out.ptr))
            out.value?.let { windows.ui.text.core.CoreTextServicesManager(it) }
        }
    
    }
}

private fun abiICoreTextTextRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreTextTextRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreTextTextRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreTextTextRequest_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreTextTextRequest_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CoreTextTextRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val range: windows.ui.text.core.CoreTextRange get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICoreTextTextRequest_6(ptr, out))
        windows.ui.text.core.CoreTextRange.read(out)
    }
    var text: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreTextTextRequest_7(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiICoreTextTextRequest_8(ptr, h0))
        }
    val isCanceled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreTextTextRequest_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreTextTextRequest_10(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50d950a9u, 0xf51eu, 0x4cc1u, 0x8ca1e6346d1a61beuL)
    }
}

private fun abiICoreTextTextRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CoreTextTextRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.ui.text.core.CoreTextTextRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreTextTextRequestedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.text.core.CoreTextTextRequest(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf096a2d0u, 0x41c6u, 0x4c02u, 0x8b1ad953b00cabb3uL)
    }
}

private fun abiICoreTextTextUpdatingEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreTextTextUpdatingEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreTextTextUpdatingEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreTextTextUpdatingEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreTextTextUpdatingEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreTextTextUpdatingEventArgs_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICoreTextTextUpdatingEventArgs_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreTextTextUpdatingEventArgs_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CoreTextTextUpdatingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val range: windows.ui.text.core.CoreTextRange get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICoreTextTextUpdatingEventArgs_6(ptr, out))
        windows.ui.text.core.CoreTextRange.read(out)
    }
    val text: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreTextTextUpdatingEventArgs_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val newSelection: windows.ui.text.core.CoreTextRange get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICoreTextTextUpdatingEventArgs_8(ptr, out))
        windows.ui.text.core.CoreTextRange.read(out)
    }
    val inputLanguage: windows.globalization.Language? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreTextTextUpdatingEventArgs_9(ptr, out.ptr))
        out.value?.let { windows.globalization.Language(it) }
    }
    var result: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICoreTextTextUpdatingEventArgs_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICoreTextTextUpdatingEventArgs_11(ptr, value))
        }
    val isCanceled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreTextTextUpdatingEventArgs_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreTextTextUpdatingEventArgs_13(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeea7918du, 0xcc2bu, 0x4f03u, 0x8ff602fd217db450uL)
    }
}

object CoreTextTextUpdatingResult {
    const val Succeeded: Int = 0
    const val Failed: Int = 1
}

