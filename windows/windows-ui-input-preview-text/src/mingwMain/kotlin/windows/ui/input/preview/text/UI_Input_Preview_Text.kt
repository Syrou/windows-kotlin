@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.input.preview.text

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIConversionModeChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ConversionModeChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val newConversionMode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIConversionModeChangedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb49761f9u, 0x5b21u, 0x513cu, 0xb6c078f27d26b010uL)
    }
}

private fun abiIFocusEnteredEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FocusEnteredEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val focusedTextBoxInfo: windows.ui.input.preview.text.TextBoxInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFocusEnteredEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.input.preview.text.TextBoxInfo(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xca4dc200u, 0x875fu, 0x501du, 0xaf14413a0aa1ed5fuL)
    }
}

private fun abiIInputDelegationModeChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class InputDelegationModeChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val delegationOn: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInputDelegationModeChangedEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4bb448b2u, 0x67bau, 0x5215u, 0x8783b444bd28eed3uL)
    }
}

object KeyEventDeviceType {
    const val Undefined: Int = 0
    const val HardwareKeyboard: Int = 1
    const val SoftwareKeyboard: Int = 2
    const val Gamepad: Int = 3
    const val Injection: Int = 4
}

private fun abiIKeyEventReceivedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyEventReceivedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyEventReceivedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyEventReceivedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyEventReceivedEventArgs_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIKeyEventReceivedEventArgs_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIKeyEventReceivedEventArgs_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyEventReceivedEventArgs_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyEventReceivedEventArgs_14(self: COpaquePointer?, a0: UByte): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class KeyEventReceivedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val virtualKey: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIKeyEventReceivedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val keyStatus: windows.ui.core.CorePhysicalKeyStatus get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIKeyEventReceivedEventArgs_7(ptr, out))
        windows.ui.core.CorePhysicalKeyStatus.read(out)
    }
    val unicode: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyEventReceivedEventArgs_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val source: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIKeyEventReceivedEventArgs_9(ptr, out.ptr))
        out.value
    }
    fun isKeyPressed(vkey: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIKeyEventReceivedEventArgs_10(ptr, vkey, out.ptr))
        out.value.toInt() != 0
    }
    fun isToggleKeyOn(vkey: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIKeyEventReceivedEventArgs_11(ptr, vkey, out.ptr))
        out.value.toInt() != 0
    }
    val editSession: windows.ui.input.preview.text.TextEditSession? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyEventReceivedEventArgs_12(ptr, out.ptr))
        out.value?.let { windows.ui.input.preview.text.TextEditSession(it) }
    }
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIKeyEventReceivedEventArgs_13(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIKeyEventReceivedEventArgs_14(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc30f686u, 0xa058u, 0x5eccu, 0xabd29cc861c1185buL)
    }
}

private fun abiIKeyboardInputProcessor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyboardInputProcessor_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyboardInputProcessor_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyboardInputProcessor_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

data class TextBoxId(val value: UInt) {
    fun write(memory: COpaquePointer) {
        fieldAt<UIntVar>(memory, 0L).value = value
    }

    companion object {
        fun read(memory: COpaquePointer): TextBoxId = TextBoxId(fieldAt<UIntVar>(memory, 0L).value)
    }
}

private fun abiIKeyboardInputProcessor_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_Rect: CValue<GUID> get() = guidOf(0x80423f11u, 0x54fu, 0x5eacu, 0xafd363b6ce15e77buL)

private fun abiIReference_1_6_22417(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_Rect(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIReference_1_6_22417(ptr, out))
        windows.foundation.Rect.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80423f11u, 0x54fu, 0x5eacu, 0xafd363b6ce15e77buL)
    }
}

private fun abiIKeyboardInputProcessor_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyboardInputProcessor_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyboardInputProcessor_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyboardInputProcessor_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIKeyboardInputProcessor_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class KeyboardInputProcessor(ptr: COpaquePointer) : Inspectable(ptr) {
    val inputProfile: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyboardInputProcessor_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val isActive: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIKeyboardInputProcessor_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val hasFocusedTextBox: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIKeyboardInputProcessor_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val focusedTextBoxId: windows.ui.input.preview.text.TextBoxId get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIKeyboardInputProcessor_9(ptr, out))
        windows.ui.input.preview.text.TextBoxId.read(out)
    }
    val focusedTextBoxInfo: windows.ui.input.preview.text.TextBoxInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyboardInputProcessor_10(ptr, out.ptr))
        out.value?.let { windows.ui.input.preview.text.TextBoxInfo(it) }
    }
    val focusedTextBoxBounds: windows.ui.input.preview.text.IReference_Rect? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyboardInputProcessor_11(ptr, out.ptr))
        out.value?.let { windows.ui.input.preview.text.IReference_Rect(it) }
    }
    val selectionBounds: windows.ui.input.preview.text.IReference_Rect? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyboardInputProcessor_12(ptr, out.ptr))
        out.value?.let { windows.ui.input.preview.text.IReference_Rect(it) }
    }
    var conversionMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIKeyboardInputProcessor_13(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIKeyboardInputProcessor_14(ptr, value))
        }
    fun createEditSession(): windows.ui.input.preview.text.TextEditSession? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyboardInputProcessor_15(ptr, out.ptr))
        out.value?.let { windows.ui.input.preview.text.TextEditSession(it) }
    }
    fun onActivated(handler: (windows.ui.input.preview.text.KeyboardInputProcessor?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 16, 17, delegate2(guidOf(0xf2171eb7u, 0xe800u, 0x51cfu, 0xa5bfdbd9e384bca8uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.preview.text.KeyboardInputProcessor(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onDeactivated(handler: (windows.ui.input.preview.text.KeyboardInputProcessor?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 18, 19, delegate2(guidOf(0xf2171eb7u, 0xe800u, 0x51cfu, 0xa5bfdbd9e384bca8uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.preview.text.KeyboardInputProcessor(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onKeyEventReceived(handler: (windows.ui.input.preview.text.KeyboardInputProcessor?, windows.ui.input.preview.text.KeyEventReceivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 20, 21, delegate2(guidOf(0xae1de89eu, 0x6baeu, 0x5995u, 0x94c2a62e2fbdaf69uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.preview.text.KeyboardInputProcessor(it) }
            val p1 = lent(a1) { windows.ui.input.preview.text.KeyEventReceivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onFocusEntered(handler: (windows.ui.input.preview.text.KeyboardInputProcessor?, windows.ui.input.preview.text.FocusEnteredEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 22, 23, delegate2(guidOf(0xc50c0eeau, 0x7187u, 0x5086u, 0xab7fb4bcb6cce480uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.preview.text.KeyboardInputProcessor(it) }
            val p1 = lent(a1) { windows.ui.input.preview.text.FocusEnteredEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onFocusRemoved(handler: (windows.ui.input.preview.text.KeyboardInputProcessor?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 24, 25, delegate2(guidOf(0xf2171eb7u, 0xe800u, 0x51cfu, 0xa5bfdbd9e384bca8uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.preview.text.KeyboardInputProcessor(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onConversionModeChanged(handler: (windows.ui.input.preview.text.KeyboardInputProcessor?, windows.ui.input.preview.text.ConversionModeChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 26, 27, delegate2(guidOf(0xaf7aff76u, 0x8345u, 0x5ae5u, 0xa80a92ee36b4a233uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.preview.text.KeyboardInputProcessor(it) }
            val p1 = lent(a1) { windows.ui.input.preview.text.ConversionModeChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onTextBoxInfoChanged(handler: (windows.ui.input.preview.text.KeyboardInputProcessor?, windows.ui.input.preview.text.TextBoxInfoChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 28, 29, delegate2(guidOf(0xffba82d2u, 0xe603u, 0x5a55u, 0xb161a5bd7b38b793uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.preview.text.KeyboardInputProcessor(it) }
            val p1 = lent(a1) { windows.ui.input.preview.text.TextBoxInfoChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onTextBoxContentChanged(handler: (windows.ui.input.preview.text.KeyboardInputProcessor?, windows.ui.input.preview.text.TextBoxContentChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 30, 31, delegate2(guidOf(0x473fd59du, 0xca4du, 0x5ce6u, 0x97c8d5362596d1cauL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.preview.text.KeyboardInputProcessor(it) }
            val p1 = lent(a1) { windows.ui.input.preview.text.TextBoxContentChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onCompositionTerminated(handler: (windows.ui.input.preview.text.KeyboardInputProcessor?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 32, 33, delegate2(guidOf(0xf2171eb7u, 0xe800u, 0x51cfu, 0xa5bfdbd9e384bca8uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.preview.text.KeyboardInputProcessor(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onReconversionRequested(handler: (windows.ui.input.preview.text.KeyboardInputProcessor?, windows.ui.input.preview.text.ReconversionRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 34, 35, delegate2(guidOf(0xb4830ed2u, 0xe0fbu, 0x5c01u, 0xb4694dfae2946aaeuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.preview.text.KeyboardInputProcessor(it) }
            val p1 = lent(a1) { windows.ui.input.preview.text.ReconversionRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2afe79b6u, 0x5818u, 0x50e0u, 0x8fa881bc96428c46uL)
    }
}

object PayloadResult {
    const val InEditing: Int = 0
    const val Pending: Int = 1
    const val Completed: Int = 2
    const val Overridden: Int = 3
    const val Outrun: Int = 4
    const val Rejected: Int = 5
    const val Canceled: Int = 6
}

private fun abiIReconversionRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ReconversionRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val range: windows.ui.text.core.CoreTextRange get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReconversionRequestedEventArgs_6(ptr, out))
        windows.ui.text.core.CoreTextRange.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x73852244u, 0xd202u, 0x55feu, 0x9edfbeb7ec19f937uL)
    }
}

object TextBoxContentAttribute {
    const val None: Int = 0
    const val Selection: Int = 1
    const val Text: Int = 2
    const val Property: Int = 3
    const val Layout: Int = 4
}

private fun abiITextBoxContentChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextBoxContentChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextBoxContentChangedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextBoxContentChangedEventArgs_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class TextBoxContentChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val textBoxId: windows.ui.input.preview.text.TextBoxId get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiITextBoxContentChangedEventArgs_6(ptr, out))
        windows.ui.input.preview.text.TextBoxId.read(out)
    }
    val source: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextBoxContentChangedEventArgs_7(ptr, out.ptr))
        out.value
    }
    val selectionBounds: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiITextBoxContentChangedEventArgs_8(ptr, out))
        windows.foundation.Rect.read(out)
    }
    fun isContentAttributeChanged(value0: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITextBoxContentChangedEventArgs_9(ptr, value0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cb70a41u, 0x5aedu, 0x58c5u, 0xb4c18ee4e1492f9euL)
    }
}

object TextBoxFeatures {
    const val None: Int = 0
    const val ReadText: Int = 1
    const val WriteText: Int = 2
    const val AugmentText: Int = 4
}

private fun abiITextBoxInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextBoxInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextBoxInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextBoxInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextBoxInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextBoxInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TextBoxInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: windows.ui.input.preview.text.TextBoxId get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiITextBoxInfo_6(ptr, out))
        windows.ui.input.preview.text.TextBoxId.read(out)
    }
    val inputScope: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextBoxInfo_7(ptr, out.ptr))
        out.value
    }
    val appName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextBoxInfo_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val url: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextBoxInfo_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val settings: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiITextBoxInfo_10(ptr, out.ptr))
        out.value
    }
    val disabledFeatures: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiITextBoxInfo_11(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb122443du, 0xe8f7u, 0x5f8bu, 0x813daaa0941d5fa0uL)
    }
}

private fun abiITextBoxInfoChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TextBoxInfoChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val textBoxInfo: windows.ui.input.preview.text.TextBoxInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextBoxInfoChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.input.preview.text.TextBoxInfo(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac1275afu, 0x648cu, 0x5bacu, 0xb29fd1ea17e9e6d6uL)
    }
}

object TextBoxSettings {
    const val None: Int = 0
    const val Private: Int = 1
    const val Multiline: Int = 2
    const val VerticalWriting: Int = 4
}

object TextChangeSource {
    const val External: Int = 0
    const val HardwareKeyTyped: Int = 1
    const val SoftwareKeyTyped: Int = 2
    const val KeyboardImeInsertion: Int = 3
    const val OtherImeInsertion: Int = 4
    const val Reconversion: Int = 5
    const val AutoCompletion: Int = 6
    const val Mixed: Int = 7
}

private fun abiITextComposition_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextComposition_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextComposition_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextComposition_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextComposition_10(self: COpaquePointer?, a0: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITextComposition_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITextComposition_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITextComposition_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITextComposition_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class TextComposition(ptr: COpaquePointer) : Inspectable(ptr) {
    val text: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextComposition_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val firstSegment: windows.ui.input.preview.text.TextCompositionSegment? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextComposition_7(ptr, out.ptr))
        out.value?.let { windows.ui.input.preview.text.TextCompositionSegment(it) }
    }
    val selectedSegment: windows.ui.input.preview.text.TextCompositionSegment? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextComposition_8(ptr, out.ptr))
        out.value?.let { windows.ui.input.preview.text.TextCompositionSegment(it) }
    }
    var caretPosition: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiITextComposition_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextComposition_10(ptr, value))
        }
    fun insertText(text: String): windows.ui.input.preview.text.TextCompositionSegment? = memScoped {
        val h0 = hstringOf(text)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextComposition_11(ptr, h0, out.ptr))
        out.value?.let { windows.ui.input.preview.text.TextCompositionSegment(it) }
    }
    fun complete(): Unit = memScoped {
        checkHresult(abiITextComposition_12(ptr))
        Unit
    }
    fun completeUnconverted(): Unit = memScoped {
        checkHresult(abiITextComposition_13(ptr))
        Unit
    }
    fun completeFirstSegment(): Unit = memScoped {
        checkHresult(abiITextComposition_14(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5cea9aeau, 0x524du, 0x50a4u, 0xb08ac83d8d25ec6euL)
    }
}

private fun abiITextCompositionSegment_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextCompositionSegment_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextCompositionSegment_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextCompositionSegment_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextCompositionSegment_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextCompositionSegment_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextCompositionSegment_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextCompositionSegment_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextCompositionSegment_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextCompositionSegment_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextCompositionSegment_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextCompositionSegment_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

data class TextStyle(val mask: UInt, val textColor: windows.ui.Color, val backgroundColor: windows.ui.Color, val underlineColor: windows.ui.Color, val underlineType: Int) {
    fun write(memory: COpaquePointer) {
        fieldAt<UIntVar>(memory, 0L).value = mask
        textColor.write(shifted(memory, 4L))
        backgroundColor.write(shifted(memory, 8L))
        underlineColor.write(shifted(memory, 12L))
        fieldAt<IntVar>(memory, 16L).value = underlineType
    }

    companion object {
        fun read(memory: COpaquePointer): TextStyle = TextStyle(fieldAt<UIntVar>(memory, 0L).value, windows.ui.Color.read(shifted(memory, 4L)), windows.ui.Color.read(shifted(memory, 8L)), windows.ui.Color.read(shifted(memory, 12L)), fieldAt<IntVar>(memory, 16L).value)
    }
}

private fun abiITextCompositionSegment_18(self: COpaquePointer?, a0: Long): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class TextCompositionSegment(ptr: COpaquePointer) : Inspectable(ptr) {
    var text: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextCompositionSegment_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiITextCompositionSegment_7(ptr, h0))
        }
    var convertedText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextCompositionSegment_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiITextCompositionSegment_9(ptr, h0))
        }
    var unconvertedText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextCompositionSegment_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiITextCompositionSegment_11(ptr, h0))
        }
    val range: windows.ui.text.core.CoreTextRange get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiITextCompositionSegment_12(ptr, out))
        windows.ui.text.core.CoreTextRange.read(out)
    }
    var conversionState: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextCompositionSegment_13(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextCompositionSegment_14(ptr, value))
        }
    val next: windows.ui.input.preview.text.TextCompositionSegment? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextCompositionSegment_15(ptr, out.ptr))
        out.value?.let { windows.ui.input.preview.text.TextCompositionSegment(it) }
    }
    val previous: windows.ui.input.preview.text.TextCompositionSegment? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextCompositionSegment_16(ptr, out.ptr))
        out.value?.let { windows.ui.input.preview.text.TextCompositionSegment(it) }
    }
    fun getTextStyle(): windows.ui.input.preview.text.TextStyle = memScoped {
        val out = allocArray<LongVar>(3)
        checkHresult(abiITextCompositionSegment_17(ptr, out))
        windows.ui.input.preview.text.TextStyle.read(out)
    }
    fun setTextStyle(value0: windows.ui.input.preview.text.TextStyle): Unit = memScoped {
        val s0 = allocArray<LongVar>(3)
        value0.write(s0)
        checkHresult(abiITextCompositionSegment_18(ptr, byValue(s0, 20L)))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x543f6c6u, 0xeb98u, 0x56d6u, 0x88082eca6d02f6a5uL)
    }
}

object TextConversionMode {
    const val Undefined: Int = 0
    const val AlphanumericHalfWidth: Int = 1
    const val AlphanumericFullWidth: Int = 2
    const val NativeHalfWidth: Int = 3
    const val NativeFullWidth: Int = 4
    const val KatakanaHalfWidth: Int = 5
    const val KatakanaFullWidth: Int = 6
    const val NativeHalfWidthNativeSymbol: Int = 7
    const val NativeFullWidthNativeSymbol: Int = 8
    const val NoConversion: Int = 9
    const val RequestConversion: Int = 10
    const val NativeEudc: Int = 11
}

private fun abiITextEditSession_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextEditSession_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextEditSession_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextEditSession_9(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiITextEditSession_10(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiITextEditSession_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextEditSession_12(self: COpaquePointer?, a0: Long): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiITextEditSession_13(self: COpaquePointer?, a0: Long, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiITextEditSession_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextEditSession_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextEditSession_16(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiITextEditSession_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_PayloadResult: CValue<GUID> get() = guidOf(0xf560216cu, 0xced4u, 0x5ff5u, 0xae234013064239c2uL)

private fun abiITextEditSession_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TextEditSession(ptr: COpaquePointer) : Inspectable(ptr) {
    val textBoxId: windows.ui.input.preview.text.TextBoxId get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiITextEditSession_6(ptr, out))
        windows.ui.input.preview.text.TextBoxId.read(out)
    }
    val textLength: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextEditSession_7(ptr, out.ptr))
        out.value
    }
    val populatedRange: windows.ui.text.core.CoreTextRange get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiITextEditSession_8(ptr, out))
        windows.ui.text.core.CoreTextRange.read(out)
    }
    suspend fun populateAsync(range: windows.ui.text.core.CoreTextRange): Unit {
        val operation = memScoped {
            val s0 = allocArray<LongVar>(1)
            range.write(s0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITextEditSession_9(ptr, byValue(s0, 8L), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun getText(range: windows.ui.text.core.CoreTextRange): String = memScoped {
        val s0 = allocArray<LongVar>(1)
        range.write(s0)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextEditSession_10(ptr, byValue(s0, 8L), out.ptr))
        takeHstring(out.value)
    }
    fun getSelectedRange(): windows.ui.text.core.CoreTextRange = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiITextEditSession_11(ptr, out))
        windows.ui.text.core.CoreTextRange.read(out)
    }
    fun setSelectedRange(value0: windows.ui.text.core.CoreTextRange): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        value0.write(s0)
        checkHresult(abiITextEditSession_12(ptr, byValue(s0, 8L)))
        Unit
    }
    fun replaceText(replaceRange: windows.ui.text.core.CoreTextRange, text: String): windows.ui.text.core.CoreTextRange = memScoped {
        val s0 = allocArray<LongVar>(1)
        replaceRange.write(s0)
        val h1 = hstringOf(text)
        val out = allocArray<LongVar>(1)
        checkHresult(abiITextEditSession_13(ptr, byValue(s0, 8L), h1, out))
        windows.ui.text.core.CoreTextRange.read(out)
    }
    val composition: windows.ui.input.preview.text.TextComposition? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextEditSession_14(ptr, out.ptr))
        out.value?.let { windows.ui.input.preview.text.TextComposition(it) }
    }
    fun startComposition(): windows.ui.input.preview.text.TextComposition? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextEditSession_15(ptr, out.ptr))
        out.value?.let { windows.ui.input.preview.text.TextComposition(it) }
    }
    fun startReconversion(range: windows.ui.text.core.CoreTextRange): windows.ui.input.preview.text.TextComposition? = memScoped {
        val s0 = allocArray<LongVar>(1)
        range.write(s0)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextEditSession_16(ptr, byValue(s0, 8L), out.ptr))
        out.value?.let { windows.ui.input.preview.text.TextComposition(it) }
    }
    fun submitPayload(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITextEditSession_17(ptr, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun submitPayloadAsync(): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITextEditSession_18(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x2a6f5a44u, 0x1662u, 0x54ccu, 0xaca51ce4346f0408uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbcad18au, 0xd31bu, 0x5787u, 0xaff9995ee743aea8uL)
    }
}

private fun abiITextInputProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

data class TextInputServiceSubscription(val requiredEnabledFeatures: UInt, val requiredDisabledFeatures: UInt) {
    fun write(memory: COpaquePointer) {
        fieldAt<UIntVar>(memory, 0L).value = requiredEnabledFeatures
        fieldAt<UIntVar>(memory, 4L).value = requiredDisabledFeatures
    }

    companion object {
        fun read(memory: COpaquePointer): TextInputServiceSubscription = TextInputServiceSubscription(fieldAt<UIntVar>(memory, 0L).value, fieldAt<UIntVar>(memory, 4L).value)
    }
}

private fun abiITextInputProvider_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiITextInputProvider_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextInputProvider_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextInputProvider_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextInputProvider_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextInputProvider_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextInputProvider_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextInputProvider_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextInputProvider_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class TextInputProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getSubscription(): windows.ui.input.preview.text.TextInputServiceSubscription = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiITextInputProvider_6(ptr, out))
        windows.ui.input.preview.text.TextInputServiceSubscription.read(out)
    }
    fun setSubscription(subscription: windows.ui.input.preview.text.TextInputServiceSubscription): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        subscription.write(s0)
        checkHresult(abiITextInputProvider_7(ptr, byValue(s0, 8L)))
        Unit
    }
    val hasFocusedTextBox: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITextInputProvider_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val focusedTextBoxId: windows.ui.input.preview.text.TextBoxId get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiITextInputProvider_9(ptr, out))
        windows.ui.input.preview.text.TextBoxId.read(out)
    }
    val focusedTextBoxInfo: windows.ui.input.preview.text.TextBoxInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextInputProvider_10(ptr, out.ptr))
        out.value?.let { windows.ui.input.preview.text.TextBoxInfo(it) }
    }
    val focusedTextBoxBounds: windows.ui.input.preview.text.IReference_Rect? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextInputProvider_11(ptr, out.ptr))
        out.value?.let { windows.ui.input.preview.text.IReference_Rect(it) }
    }
    val selectionBounds: windows.ui.input.preview.text.IReference_Rect? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextInputProvider_12(ptr, out.ptr))
        out.value?.let { windows.ui.input.preview.text.IReference_Rect(it) }
    }
    fun createEditSession(): windows.ui.input.preview.text.TextEditSession? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextInputProvider_13(ptr, out.ptr))
        out.value?.let { windows.ui.input.preview.text.TextEditSession(it) }
    }
    fun tryStartDelegation(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITextInputProvider_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun stopDelegation(): Unit = memScoped {
        checkHresult(abiITextInputProvider_15(ptr))
        Unit
    }
    fun onFocusEntered(handler: (windows.ui.input.preview.text.TextInputProvider?, windows.ui.input.preview.text.FocusEnteredEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 16, 17, delegate2(guidOf(0xda602ecbu, 0x4884u, 0x5c20u, 0xaaf06396e84141a4uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.preview.text.TextInputProvider(it) }
            val p1 = lent(a1) { windows.ui.input.preview.text.FocusEnteredEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onFocusRemoved(handler: (windows.ui.input.preview.text.TextInputProvider?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 18, 19, delegate2(guidOf(0xb97b97e2u, 0xa03du, 0x57f8u, 0x83e0295b41fc772fuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.preview.text.TextInputProvider(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onTextBoxInfoChanged(handler: (windows.ui.input.preview.text.TextInputProvider?, windows.ui.input.preview.text.TextBoxInfoChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 20, 21, delegate2(guidOf(0x8eee49d4u, 0x5410u, 0x50cau, 0xbc92a63cefc9f510uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.preview.text.TextInputProvider(it) }
            val p1 = lent(a1) { windows.ui.input.preview.text.TextBoxInfoChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onTextBoxContentChanged(handler: (windows.ui.input.preview.text.TextInputProvider?, windows.ui.input.preview.text.TextBoxContentChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 22, 23, delegate2(guidOf(0xe71f949eu, 0xb40eu, 0x5f14u, 0x9a378e4e3380b510uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.preview.text.TextInputProvider(it) }
            val p1 = lent(a1) { windows.ui.input.preview.text.TextBoxContentChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onCompositionTerminated(handler: (windows.ui.input.preview.text.TextInputProvider?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 24, 25, delegate2(guidOf(0xb97b97e2u, 0xa03du, 0x57f8u, 0x83e0295b41fc772fuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.preview.text.TextInputProvider(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onReconversionRequested(handler: (windows.ui.input.preview.text.TextInputProvider?, windows.ui.input.preview.text.ReconversionRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 26, 27, delegate2(guidOf(0x89f1e494u, 0x9a28u, 0x5e03u, 0x82b3cb54a6e8cfa8uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.preview.text.TextInputProvider(it) }
            val p1 = lent(a1) { windows.ui.input.preview.text.ReconversionRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onInputDelegationModeChanged(handler: (windows.ui.input.preview.text.TextInputProvider?, windows.ui.input.preview.text.InputDelegationModeChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 28, 29, delegate2(guidOf(0x858b18cdu, 0xd7f5u, 0x52d9u, 0x93b5154d4468d57euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.preview.text.TextInputProvider(it) }
            val p1 = lent(a1) { windows.ui.input.preview.text.InputDelegationModeChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb0885fb7u, 0xe9f8u, 0x5849u, 0xb0eff8155ecf60d1uL)
    }
}

private fun abiITextInputService_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITextInputService_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITextInputServiceStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TextInputService(ptr: COpaquePointer) : Inspectable(ptr) {
    fun createKeyboardInputProcessor(inputProfile: String): windows.ui.input.preview.text.KeyboardInputProcessor? = memScoped {
        val h0 = hstringOf(inputProfile)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextInputService_6(ptr, h0, out.ptr))
        out.value?.let { windows.ui.input.preview.text.KeyboardInputProcessor(it) }
    }
    fun createTextInputProvider(inputProfile: String): windows.ui.input.preview.text.TextInputProvider? = memScoped {
        val h0 = hstringOf(inputProfile)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextInputService_7(ptr, h0, out.ptr))
        out.value?.let { windows.ui.input.preview.text.TextInputProvider(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8e23f89cu, 0xab1fu, 0x551au, 0x87517d4f29e34d88uL)
        fun getForCurrentThread(): windows.ui.input.preview.text.TextInputService? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITextInputServiceStatics_6(factory("Windows.UI.Input.Preview.Text.TextInputService", guidOf(0x91b68f5eu, 0x2edu, 0x4e09u, 0xae89dfd735cf10bcuL)), out.ptr))
            out.value?.let { windows.ui.input.preview.text.TextInputService(it) }
        }
    
    }
}

object TextStyleAttributes {
    const val None: Int = 0
    const val TextColor: Int = 1
    const val BackgroundColor: Int = 2
    const val UnderlineColor: Int = 4
    const val UnderlineType: Int = 8
}

