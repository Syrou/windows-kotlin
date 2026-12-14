@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.preview.notes

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiINotePlacementChangedPreviewEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class NotePlacementChangedPreviewEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val viewId: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiINotePlacementChangedPreviewEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x491d57b7u, 0xf780u, 0x4e7fu, 0xa9399a4caf965214uL)
    }
}

private fun abiINoteVisibilityChangedPreviewEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINoteVisibilityChangedPreviewEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class NoteVisibilityChangedPreviewEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val viewId: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiINoteVisibilityChangedPreviewEventArgs_6(ptr, out.ptr))
        out.value
    }
    val isVisible: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiINoteVisibilityChangedPreviewEventArgs_7(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe34649eu, 0x3815u, 0x4ff6u, 0x83b3a14d17120e24uL)
    }
}

private fun abiINotesWindowManagerPreview_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINotesWindowManagerPreview_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiINotesWindowManagerPreview_8(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiINotesWindowManagerPreview_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiINotesWindowManagerPreview_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiINotesWindowManagerPreview_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiINotesWindowManagerPreview_12(self: COpaquePointer?, a0: Int, a1: Long, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiINotesWindowManagerPreview_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiINotesWindowManagerPreview_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiINotesWindowManagerPreview2_6(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiINotesWindowManagerPreview2_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiINotesWindowManagerPreview2_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiINotesWindowManagerPreview2_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiINotesWindowManagerPreviewStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class NotesWindowManagerPreview(ptr: COpaquePointer) : Inspectable(ptr) {
    val isScreenLocked: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiINotesWindowManagerPreview_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun showNote(noteViewId: Int): Unit = memScoped {
        checkHresult(abiINotesWindowManagerPreview_7(ptr, noteViewId))
        Unit
    }
    fun showNoteRelativeTo(noteViewId: Int, anchorNoteViewId: Int): Unit = memScoped {
        checkHresult(abiINotesWindowManagerPreview_8(ptr, noteViewId, anchorNoteViewId))
        Unit
    }
    fun showNoteWithPlacement(noteViewId: Int, data: Inspectable?): Unit = memScoped {
        val q1 = data?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        checkHresult(abiINotesWindowManagerPreview_9(ptr, noteViewId, q1))
        Unit
    }
    fun hideNote(noteViewId: Int): Unit = memScoped {
        checkHresult(abiINotesWindowManagerPreview_10(ptr, noteViewId))
        Unit
    }
    fun getNotePlacement(noteViewId: Int): windows.storage.streams.IBuffer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINotesWindowManagerPreview_11(ptr, noteViewId, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    fun trySetNoteSize(noteViewId: Int, size: windows.foundation.Size): Boolean = memScoped {
        val s1 = allocArray<LongVar>(1)
        size.write(s1)
        val out = alloc<UByteVar>()
        checkHresult(abiINotesWindowManagerPreview_12(ptr, noteViewId, byValue(s1, 8L), out.ptr))
        out.value.toInt() != 0
    }
    fun setFocusToNextView(): Unit = memScoped {
        checkHresult(abiINotesWindowManagerPreview_13(ptr))
        Unit
    }
    suspend fun setNotesThumbnailAsync(thumbnail: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = thumbnail?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINotesWindowManagerPreview_14(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun onSystemLockStateChanged(handler: (windows.applicationmodel.preview.notes.NotesWindowManagerPreview?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 15, 16, delegate2(guidOf(0x6f2755fbu, 0x6c33u, 0x543cu, 0x9ab4de486bc7bfe2uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.preview.notes.NotesWindowManagerPreview(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onNotePlacementChanged(handler: (windows.applicationmodel.preview.notes.NotesWindowManagerPreview?, windows.applicationmodel.preview.notes.NotePlacementChangedPreviewEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 17, 18, delegate2(guidOf(0xa28af2c7u, 0x4012u, 0x5999u, 0xa3225236b30d995fuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.preview.notes.NotesWindowManagerPreview(it) }
            val p1 = lent(a1) { windows.applicationmodel.preview.notes.NotePlacementChangedPreviewEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onNoteVisibilityChanged(handler: (windows.applicationmodel.preview.notes.NotesWindowManagerPreview?, windows.applicationmodel.preview.notes.NoteVisibilityChangedPreviewEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 19, 20, delegate2(guidOf(0x16d825c8u, 0x5271u, 0x51c8u, 0xa00f0cfb1b029ab6uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.preview.notes.NotesWindowManagerPreview(it) }
            val p1 = lent(a1) { windows.applicationmodel.preview.notes.NoteVisibilityChangedPreviewEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun showNoteRelativeTo(noteViewId: Int, anchorNoteViewId: Int, options: windows.applicationmodel.preview.notes.NotesWindowManagerPreviewShowNoteOptions?): Unit = memScoped {
        checkHresult(abiINotesWindowManagerPreview2_6(query(this@NotesWindowManagerPreview.ptr, guidOf(0xedfe864au, 0x1f54u, 0x4b09u, 0x9823ff477f6fa3bcuL)), noteViewId, anchorNoteViewId, options?.ptr))
        Unit
    }
    fun showNoteWithPlacement(noteViewId: Int, data: Inspectable?, options: windows.applicationmodel.preview.notes.NotesWindowManagerPreviewShowNoteOptions?): Unit = memScoped {
        val q1 = data?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        checkHresult(abiINotesWindowManagerPreview2_7(query(this@NotesWindowManagerPreview.ptr, guidOf(0xedfe864au, 0x1f54u, 0x4b09u, 0x9823ff477f6fa3bcuL)), noteViewId, q1, options?.ptr))
        Unit
    }
    fun setFocusToPreviousView(): Unit = memScoped {
        checkHresult(abiINotesWindowManagerPreview2_8(query(this@NotesWindowManagerPreview.ptr, guidOf(0xedfe864au, 0x1f54u, 0x4b09u, 0x9823ff477f6fa3bcuL))))
        Unit
    }
    suspend fun setThumbnailImageForTaskSwitcherAsync(bitmap: windows.graphics.imaging.SoftwareBitmap?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINotesWindowManagerPreview2_9(query(this@NotesWindowManagerPreview.ptr, guidOf(0xedfe864au, 0x1f54u, 0x4b09u, 0x9823ff477f6fa3bcuL)), bitmap?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdc2ac23eu, 0x4850u, 0x4f13u, 0x9cc7ff487efdfcdeuL)
        fun getForCurrentApp(): windows.applicationmodel.preview.notes.NotesWindowManagerPreview? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINotesWindowManagerPreviewStatics_6(factory("Windows.ApplicationModel.Preview.Notes.NotesWindowManagerPreview", guidOf(0x6668cc88u, 0xa8eu, 0x4127u, 0xa38e995445868a78uL)), out.ptr))
            out.value?.let { windows.applicationmodel.preview.notes.NotesWindowManagerPreview(it) }
        }
    
    }
}

private fun abiINotesWindowManagerPreviewShowNoteOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINotesWindowManagerPreviewShowNoteOptions_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class NotesWindowManagerPreviewShowNoteOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Preview.Notes.NotesWindowManagerPreviewShowNoteOptions"))
    var showWithFocus: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiINotesWindowManagerPreviewShowNoteOptions_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiINotesWindowManagerPreviewShowNoteOptions_7(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x886b09d6u, 0xa6aeu, 0x4007u, 0xa56d1ca70c84c0d2uL)
    }
}

