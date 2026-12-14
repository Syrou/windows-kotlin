@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.xaml.printing

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIAddPagesEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AddPagesEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Printing.AddPagesEventArgs"))
    val printTaskOptions: windows.graphics.printing.PrintTaskOptions? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAddPagesEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.PrintTaskOptions(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2e52be5u, 0x56cu, 0x4420u, 0x9795cb3526ce0c20uL)
    }
}

private fun abiIGetPreviewPageEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GetPreviewPageEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Printing.GetPreviewPageEventArgs"))
    val pageNumber: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGetPreviewPageEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa43d703du, 0xdea9u, 0x4df6u, 0xa7ed35049cd485c7uL)
    }
}

private fun abiIPaginateEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaginateEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PaginateEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Printing.PaginateEventArgs"))
    val printTaskOptions: windows.graphics.printing.PrintTaskOptions? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaginateEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.PrintTaskOptions(it) }
    }
    val currentPreviewPageNumber: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPaginateEventArgs_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xed945fd6u, 0x79abu, 0x42b7u, 0x930a3d6e09011d21uL)
    }
}

object PreviewPageCountType {
    const val Final: Int = 0
    const val Intermediate: Int = 1
}

private fun abiIPrintDocument_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintDocument_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintDocument_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPrintDocument_15(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIPrintDocument_16(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIPrintDocument_17(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPrintDocumentStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintDocument(ptr: COpaquePointer) : Inspectable(ptr) {
    val documentSource: windows.graphics.printing.IPrintDocumentSource? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintDocument_6(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.IPrintDocumentSource(it) }
    }
    fun onPaginate(handler: (Inspectable?, windows.ui.xaml.printing.PaginateEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 7, 8, delegate2(guidOf(0xcc05b61u, 0x811bu, 0x4a32u, 0x996513eb78dbb01buL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.printing.PaginateEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onGetPreviewPage(handler: (Inspectable?, windows.ui.xaml.printing.GetPreviewPageEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0xccb3e9edu, 0x9c11u, 0x4e50u, 0xab49e98086bbfdefuL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.printing.GetPreviewPageEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onAddPages(handler: (Inspectable?, windows.ui.xaml.printing.AddPagesEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0xd4b57970u, 0x57a0u, 0x4209u, 0x847cc093b54bc729uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.printing.AddPagesEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun addPage(pageVisual: windows.ui.xaml.UIElement?): Unit = memScoped {
        checkHresult(abiIPrintDocument_13(ptr, pageVisual?.ptr))
        Unit
    }
    fun addPagesComplete(): Unit = memScoped {
        checkHresult(abiIPrintDocument_14(ptr))
        Unit
    }
    fun setPreviewPageCount(count: Int, type: Int): Unit = memScoped {
        checkHresult(abiIPrintDocument_15(ptr, count, type))
        Unit
    }
    fun setPreviewPage(pageNumber: Int, pageVisual: windows.ui.xaml.UIElement?): Unit = memScoped {
        checkHresult(abiIPrintDocument_16(ptr, pageNumber, pageVisual?.ptr))
        Unit
    }
    fun invalidatePreview(): Unit = memScoped {
        checkHresult(abiIPrintDocument_17(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe44327c3u, 0xa999u, 0x485bu, 0xb1d872dc517821e6uL)
        val documentSourceProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPrintDocumentStatics_6(factory("Windows.UI.Xaml.Printing.PrintDocument", guidOf(0xfd970a3cu, 0xb152u, 0x49e0u, 0xa6bd6aa6477e43c7uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

