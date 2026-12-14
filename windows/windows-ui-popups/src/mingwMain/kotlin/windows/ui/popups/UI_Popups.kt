@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.popups

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIUICommand_6_22854(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUICommand_7_22855(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUICommand_10_22856(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUICommand_11_22857(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IUICommand(ptr: COpaquePointer) : Inspectable(ptr) {
    var label: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUICommand_6_22854(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIUICommand_7_22855(ptr, h0))
        }
    var id: Inspectable?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUICommand_10_22856(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIUICommand_11_22857(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4ff93a75u, 0x4145u, 0x47ffu, 0xac7fdff1c1fa5b0fuL)
    }
}

private fun abiIMessageDialog_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMessageDialog_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_IUICommand: CValue<GUID> get() = guidOf(0x105139a1u, 0xdcb8u, 0x5f65u, 0x97efcb1bf0b75f9duL)

private fun abiIVector_1_6_22860(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_22861(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_IUICommand: CValue<GUID> get() = guidOf(0xed1165e6u, 0xf377u, 0x5b00u, 0x817293c1bd04deb4uL)

private fun abiIVectorView_1_6_22862(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_22863(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_IUICommand(ptr: COpaquePointer) : ComVector<windows.ui.popups.IUICommand?>(ptr) {
    override operator fun get(index: UInt): windows.ui.popups.IUICommand? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_22862(ptr, index, out.ptr))
        out.value?.let { windows.ui.popups.IUICommand(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_22863(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xed1165e6u, 0xf377u, 0x5b00u, 0x817293c1bd04deb4uL)
    }
}

private fun abiIVector_1_8_22864(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_22865(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_22866(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_22867(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_22868(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_22869(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_22870(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_IUICommand(ptr: COpaquePointer) : ComVector<windows.ui.popups.IUICommand?>(ptr) {
    override operator fun get(index: UInt): windows.ui.popups.IUICommand? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_22860(ptr, index, out.ptr))
        out.value?.let { windows.ui.popups.IUICommand(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_22861(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.popups.IVectorView_IUICommand? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_22864(ptr, out.ptr))
        out.value?.let { windows.ui.popups.IVectorView_IUICommand(it) }
    }
    operator fun set(index: UInt, value0: Inspectable?): Unit = memScoped {
        val q1 = value0?.let { query(it.ptr, guidOf(0x4ff93a75u, 0x4145u, 0x47ffu, 0xac7fdff1c1fa5b0fuL)) }
        checkHresult(abiIVector_1_10_22865(ptr, index, q1))
        Unit
    }
    fun insertAt(index: UInt, value0: Inspectable?): Unit = memScoped {
        val q1 = value0?.let { query(it.ptr, guidOf(0x4ff93a75u, 0x4145u, 0x47ffu, 0xac7fdff1c1fa5b0fuL)) }
        checkHresult(abiIVector_1_11_22866(ptr, index, q1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_22867(ptr, index))
        Unit
    }
    fun append(value0: Inspectable?): Unit = memScoped {
        val q0 = value0?.let { query(it.ptr, guidOf(0x4ff93a75u, 0x4145u, 0x47ffu, 0xac7fdff1c1fa5b0fuL)) }
        checkHresult(abiIVector_1_13_22868(ptr, q0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_22869(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_22870(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x105139a1u, 0xdcb8u, 0x5f65u, 0x97efcb1bf0b75f9duL)
    }
}

private fun abiIMessageDialog_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMessageDialog_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMessageDialog_10(self: COpaquePointer?, a0: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMessageDialog_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMessageDialog_12(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMessageDialog_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMessageDialog_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IUICommand: CValue<GUID> get() = guidOf(0xb8770535u, 0x6a4bu, 0x52b1u, 0xb578f3cdc5007a1fuL)

private fun abiIMessageDialog_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMessageDialog_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMessageDialog_17(self: COpaquePointer?, a0: UInt): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMessageDialogFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMessageDialogFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class MessageDialog(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(content: String) : this(newMessageDialog0(content))
    constructor(content: String, title: String) : this(newMessageDialog1(content, title))
    var title: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMessageDialog_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMessageDialog_7(ptr, h0))
        }
    val commands: windows.ui.popups.IVector_IUICommand? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMessageDialog_8(ptr, out.ptr))
        out.value?.let { windows.ui.popups.IVector_IUICommand(it) }
    }
    var defaultCommandIndex: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMessageDialog_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMessageDialog_10(ptr, value))
        }
    var cancelCommandIndex: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMessageDialog_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMessageDialog_12(ptr, value))
        }
    var content: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMessageDialog_13(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMessageDialog_14(ptr, h0))
        }
    suspend fun showAsync(): windows.ui.popups.IUICommand? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMessageDialog_15(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xdd33fd5bu, 0xa24du, 0x5a44u, 0x91fedd6441770103uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.ui.popups.IUICommand(it) }
            }
        }
    }
    var options: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMessageDialog_16(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMessageDialog_17(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x33f59b01u, 0x5325u, 0x43abu, 0x9ab3bdae440e4121uL)
    }
}

private fun newMessageDialog0(content: String): COpaquePointer = memScoped {
    val h0 = hstringOf(content)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIMessageDialogFactory_6(factory("Windows.UI.Popups.MessageDialog", guidOf(0x2d161777u, 0xa66fu, 0x4ea5u, 0xbb87793ffa4941f2uL)), h0, out.ptr))
    out.value!!
}

private fun newMessageDialog1(content: String, title: String): COpaquePointer = memScoped {
    val h0 = hstringOf(content)
    val h1 = hstringOf(title)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIMessageDialogFactory_7(factory("Windows.UI.Popups.MessageDialog", guidOf(0x2d161777u, 0xa66fu, 0x4ea5u, 0xbb87793ffa4941f2uL)), h0, h1, out.ptr))
    out.value!!
}

object MessageDialogOptions {
    const val None: Int = 0
    const val AcceptUserInputAfterDelay: Int = 1
}

object Placement {
    const val Default: Int = 0
    const val Above: Int = 1
    const val Below: Int = 2
    const val Left: Int = 3
    const val Right: Int = 4
}

private fun abiIPopupMenu_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPopupMenu_7(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIPopupMenu_8(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIPopupMenu_9(self: COpaquePointer?, a0: Long, a1: Int, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

class PopupMenu(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Popups.PopupMenu"))
    val commands: windows.ui.popups.IVector_IUICommand? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPopupMenu_6(ptr, out.ptr))
        out.value?.let { windows.ui.popups.IVector_IUICommand(it) }
    }
    suspend fun showAsync(invocationPoint: windows.foundation.Point): windows.ui.popups.IUICommand? {
        val operation = memScoped {
            val s0 = allocArray<LongVar>(1)
            invocationPoint.write(s0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPopupMenu_7(ptr, byValue(s0, 8L), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xdd33fd5bu, 0xa24du, 0x5a44u, 0x91fedd6441770103uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.ui.popups.IUICommand(it) }
            }
        }
    }
    suspend fun showForSelectionAsync(selection: windows.foundation.Rect): windows.ui.popups.IUICommand? {
        val operation = memScoped {
            val s0 = allocArray<LongVar>(2)
            selection.write(s0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPopupMenu_8(ptr, byValue(s0, 16L), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xdd33fd5bu, 0xa24du, 0x5a44u, 0x91fedd6441770103uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.ui.popups.IUICommand(it) }
            }
        }
    }
    suspend fun showForSelectionAsync(selection: windows.foundation.Rect, preferredPlacement: Int): windows.ui.popups.IUICommand? {
        val operation = memScoped {
            val s0 = allocArray<LongVar>(2)
            selection.write(s0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPopupMenu_9(ptr, byValue(s0, 16L), preferredPlacement, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xdd33fd5bu, 0xa24du, 0x5a44u, 0x91fedd6441770103uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.ui.popups.IUICommand(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4e9bc6dcu, 0x880du, 0x47fcu, 0xa0a172b639e62559uL)
    }
}

private fun abiIUICommandFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUICommandFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIUICommandFactory_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

class UICommand(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(label: String) : this(newUICommand0(label))
    constructor(label: String, action: (windows.ui.popups.IUICommand?) -> Unit) : this(newUICommand1(label, action))
    constructor(label: String, action: (windows.ui.popups.IUICommand?) -> Unit, commandId: Inspectable?) : this(newUICommand2(label, action, commandId))
    constructor() : this(activate("Windows.UI.Popups.UICommand"))
    var label: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUICommand_6_22854(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIUICommand_7_22855(ptr, h0))
        }
    var id: Inspectable?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUICommand_10_22856(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIUICommand_11_22857(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4ff93a75u, 0x4145u, 0x47ffu, 0xac7fdff1c1fa5b0fuL)
    }
}

private fun newUICommand0(label: String): COpaquePointer = memScoped {
    val h0 = hstringOf(label)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIUICommandFactory_6(factory("Windows.UI.Popups.UICommand", guidOf(0xa21a8189u, 0x26b0u, 0x4676u, 0xae9454041bc125e8uL)), h0, out.ptr))
    out.value!!
}

private fun newUICommand1(label: String, action: (windows.ui.popups.IUICommand?) -> Unit): COpaquePointer = memScoped {
    val h0 = hstringOf(label)
    val d1 = delegate1(guidOf(0xdaf77a4fu, 0xc27au, 0x4298u, 0x9ac62922c45e7da6uL)) { a0 ->
        val p0 = lent(a0) { windows.ui.popups.IUICommand(it) }
        action(p0)
        p0?.release()
    }
    defer { releaseRef(d1) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIUICommandFactory_7(factory("Windows.UI.Popups.UICommand", guidOf(0xa21a8189u, 0x26b0u, 0x4676u, 0xae9454041bc125e8uL)), h0, d1, out.ptr))
    out.value!!
}

private fun newUICommand2(label: String, action: (windows.ui.popups.IUICommand?) -> Unit, commandId: Inspectable?): COpaquePointer = memScoped {
    val h0 = hstringOf(label)
    val d1 = delegate1(guidOf(0xdaf77a4fu, 0xc27au, 0x4298u, 0x9ac62922c45e7da6uL)) { a0 ->
        val p0 = lent(a0) { windows.ui.popups.IUICommand(it) }
        action(p0)
        p0?.release()
    }
    defer { releaseRef(d1) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIUICommandFactory_8(factory("Windows.UI.Popups.UICommand", guidOf(0xa21a8189u, 0x26b0u, 0x4676u, 0xae9454041bc125e8uL)), h0, d1, commandId?.ptr, out.ptr))
    out.value!!
}

class UICommandSeparator(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Popups.UICommandSeparator"))
    var label: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUICommand_6_22854(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIUICommand_7_22855(ptr, h0))
        }
    var id: Inspectable?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUICommand_10_22856(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIUICommand_11_22857(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4ff93a75u, 0x4145u, 0x47ffu, 0xac7fdff1c1fa5b0fuL)
    }
}

