@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.storage.pickers.provider

import kotlinx.cinterop.*
import windows.runtime.*

object AddFileResult {
    const val Added: Int = 0
    const val AlreadyAdded: Int = 1
    const val NotAllowed: Int = 2
    const val Unavailable: Int = 3
}

private fun abiIFileOpenPickerUI_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIFileOpenPickerUI_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileOpenPickerUI_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFileOpenPickerUI_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

private fun abiIVectorView_1_6_19240(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_19241(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_19240(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_19241(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIFileOpenPickerUI_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileOpenPickerUI_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileOpenPickerUI_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileOpenPickerUI_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileOpenPickerUI_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FileOpenPickerUI(ptr: COpaquePointer) : Inspectable(ptr) {
    fun addFile(id: String, file: Inspectable?): Int = memScoped {
        val h0 = hstringOf(id)
        val q1 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
        val out = alloc<IntVar>()
        checkHresult(abiIFileOpenPickerUI_6(ptr, h0, q1, out.ptr))
        out.value
    }
    fun removeFile(id: String): Unit = memScoped {
        val h0 = hstringOf(id)
        checkHresult(abiIFileOpenPickerUI_7(ptr, h0))
        Unit
    }
    fun containsFile(id: String): Boolean = memScoped {
        val h0 = hstringOf(id)
        val out = alloc<UByteVar>()
        checkHresult(abiIFileOpenPickerUI_8(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    fun canAddFile(file: Inspectable?): Boolean = memScoped {
        val q0 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
        val out = alloc<UByteVar>()
        checkHresult(abiIFileOpenPickerUI_9(ptr, q0, out.ptr))
        out.value.toInt() != 0
    }
    val allowedFileTypes: windows.storage.pickers.provider.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileOpenPickerUI_10(ptr, out.ptr))
        out.value?.let { windows.storage.pickers.provider.IVectorView_String(it) }
    }
    val selectionMode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIFileOpenPickerUI_11(ptr, out.ptr))
        out.value
    }
    val settingsIdentifier: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileOpenPickerUI_12(ptr, out.ptr))
        takeHstring(out.value)
    }
    var title: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileOpenPickerUI_13(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIFileOpenPickerUI_14(ptr, h0))
        }
    fun onFileRemoved(handler: (windows.storage.pickers.provider.FileOpenPickerUI?, windows.storage.pickers.provider.FileRemovedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 15, 16, delegate2(guidOf(0xf1fb2939u, 0x695bu, 0x5f56u, 0x841aa52a7d148572uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.storage.pickers.provider.FileOpenPickerUI(it) }
            val p1 = lent(a1) { windows.storage.pickers.provider.FileRemovedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onClosing(handler: (windows.storage.pickers.provider.FileOpenPickerUI?, windows.storage.pickers.provider.PickerClosingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 17, 18, delegate2(guidOf(0x2b06bdacu, 0x983bu, 0x5552u, 0xb5c9b0990a2db3a1uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.storage.pickers.provider.FileOpenPickerUI(it) }
            val p1 = lent(a1) { windows.storage.pickers.provider.PickerClosingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdda45a10u, 0xf9d4u, 0x40c4u, 0x8af5c5b6b5a61d1duL)
    }
}

private fun abiIFileRemovedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FileRemovedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileRemovedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x13043da7u, 0x7fcau, 0x4c2bu, 0x9eca6890f9f00185uL)
    }
}

private fun abiIFileSavePickerUI_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSavePickerUI_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSavePickerUI_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSavePickerUI_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSavePickerUI_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSavePickerUI_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class FileSavePickerUI(ptr: COpaquePointer) : Inspectable(ptr) {
    var title: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileSavePickerUI_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIFileSavePickerUI_7(ptr, h0))
        }
    val allowedFileTypes: windows.storage.pickers.provider.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileSavePickerUI_8(ptr, out.ptr))
        out.value?.let { windows.storage.pickers.provider.IVectorView_String(it) }
    }
    val settingsIdentifier: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileSavePickerUI_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val fileName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileSavePickerUI_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun trySetFileName(value0: String): Int = memScoped {
        val h0 = hstringOf(value0)
        val out = alloc<IntVar>()
        checkHresult(abiIFileSavePickerUI_11(ptr, h0, out.ptr))
        out.value
    }
    fun onFileNameChanged(handler: (windows.storage.pickers.provider.FileSavePickerUI?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0xf1e6a632u, 0xf97fu, 0x54d9u, 0x9e1ba714edc3ff06uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.storage.pickers.provider.FileSavePickerUI(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onTargetFileRequested(handler: (windows.storage.pickers.provider.FileSavePickerUI?, windows.storage.pickers.provider.TargetFileRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0xd3e1f8c7u, 0x45c5u, 0x5249u, 0xb336a111bfaa985buL)) { a0, a1 ->
            val p0 = lent(a0) { windows.storage.pickers.provider.FileSavePickerUI(it) }
            val p1 = lent(a1) { windows.storage.pickers.provider.TargetFileRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9656c1e7u, 0x3e56u, 0x43ccu, 0x8a3933c73d9d542buL)
    }
}

object FileSelectionMode {
    const val Single: Int = 0
    const val Multiple: Int = 1
}

private fun abiIPickerClosingDeferral_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class PickerClosingDeferral(ptr: COpaquePointer) : Inspectable(ptr) {
    fun complete(): Unit = memScoped {
        checkHresult(abiIPickerClosingDeferral_6(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7af7f71eu, 0x1a67u, 0x4a31u, 0xae80e907708a619buL)
    }
}

private fun abiIPickerClosingEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPickerClosingEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PickerClosingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val closingOperation: windows.storage.pickers.provider.PickerClosingOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPickerClosingEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.storage.pickers.provider.PickerClosingOperation(it) }
    }
    val isCanceled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPickerClosingEventArgs_7(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7e59f224u, 0xb332u, 0x4f12u, 0x8b9fa8c2f06b32cduL)
    }
}

private fun abiIPickerClosingOperation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPickerClosingOperation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PickerClosingOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getDeferral(): windows.storage.pickers.provider.PickerClosingDeferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPickerClosingOperation_6(ptr, out.ptr))
        out.value?.let { windows.storage.pickers.provider.PickerClosingDeferral(it) }
    }
    val deadline: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPickerClosingOperation_7(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4ce9fb84u, 0xbeeeu, 0x4e39u, 0xa773fc5f0eae328duL)
    }
}

object SetFileNameResult {
    const val Succeeded: Int = 0
    const val NotAllowed: Int = 1
    const val Unavailable: Int = 2
}

private fun abiITargetFileRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetFileRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetFileRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TargetFileRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    var targetFile: windows.storage.IStorageFile?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITargetFileRequest_6(ptr, out.ptr))
        out.value?.let { windows.storage.IStorageFile(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
            checkHresult(abiITargetFileRequest_7(ptr, q0))
        }
    fun getDeferral(): windows.storage.pickers.provider.TargetFileRequestDeferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITargetFileRequest_8(ptr, out.ptr))
        out.value?.let { windows.storage.pickers.provider.TargetFileRequestDeferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x42bd3355u, 0x7f88u, 0x478bu, 0x8e81690b20340678uL)
    }
}

private fun abiITargetFileRequestDeferral_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class TargetFileRequestDeferral(ptr: COpaquePointer) : Inspectable(ptr) {
    fun complete(): Unit = memScoped {
        checkHresult(abiITargetFileRequestDeferral_6(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4aee9d91u, 0xbf15u, 0x4da9u, 0x95f6f6b7d558225buL)
    }
}

private fun abiITargetFileRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TargetFileRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.storage.pickers.provider.TargetFileRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITargetFileRequestedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.storage.pickers.provider.TargetFileRequest(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb163dbc1u, 0x1b51u, 0x4c89u, 0xa5910fd40b3c57c9uL)
    }
}

