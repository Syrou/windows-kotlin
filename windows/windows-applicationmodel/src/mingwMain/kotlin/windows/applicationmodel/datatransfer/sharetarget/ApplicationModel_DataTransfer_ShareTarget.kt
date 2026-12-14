@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.datatransfer.sharetarget

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIQuickLink_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIQuickLink_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIQuickLink_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIQuickLink_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIQuickLink_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIQuickLink_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_String: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)

private fun abiIVector_1_6_2689(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_2690(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

private fun abiIVectorView_1_6_2691(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_2692(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_2691(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_2692(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIVector_1_8_2693(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_2694(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_2695(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_2696(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_2697(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_2698(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_2699(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_2689(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_2690(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.applicationmodel.datatransfer.sharetarget.IVectorView_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_2693(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.sharetarget.IVectorView_String(it) }
    }
    operator fun set(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_10_2694(ptr, index, h1))
        Unit
    }
    fun insertAt(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_11_2695(ptr, index, h1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_2696(ptr, index))
        Unit
    }
    fun append(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIVector_1_13_2697(ptr, h0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_2698(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_2699(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)
    }
}

private fun abiIQuickLink_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIQuickLink_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class QuickLink(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.DataTransfer.ShareTarget.QuickLink"))
    var title: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIQuickLink_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIQuickLink_7(ptr, h0))
        }
    var thumbnail: windows.storage.streams.RandomAccessStreamReference?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIQuickLink_8(ptr, out.ptr))
        out.value?.let { windows.storage.streams.RandomAccessStreamReference(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIQuickLink_9(ptr, value?.ptr))
        }
    var id: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIQuickLink_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIQuickLink_11(ptr, h0))
        }
    val supportedDataFormats: windows.applicationmodel.datatransfer.sharetarget.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIQuickLink_12(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.sharetarget.IVector_String(it) }
    }
    val supportedFileTypes: windows.applicationmodel.datatransfer.sharetarget.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIQuickLink_13(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.sharetarget.IVector_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x603e4308u, 0xf0beu, 0x4adcu, 0xacc98b27ab9cf556uL)
    }
}

private fun abiIShareOperation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShareOperation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShareOperation_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIShareOperation_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIShareOperation_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIShareOperation_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIShareOperation_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShareOperation_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIShareOperation_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShareOperation2_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IVectorView_Contact: CValue<GUID> get() = guidOf(0x9bca75b8u, 0xb0fau, 0x5761u, 0xb959381927a5f9d0uL)

class IVectorView_Contact(ptr: COpaquePointer) : ComVector<windows.applicationmodel.contacts.Contact?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.contacts.Contact? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_2691(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.Contact(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_2692(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9bca75b8u, 0xb0fau, 0x5761u, 0xb959381927a5f9d0uL)
    }
}

private fun abiIShareOperation3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ShareOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    val data: windows.applicationmodel.datatransfer.DataPackageView? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIShareOperation_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.DataPackageView(it) }
    }
    val quickLinkId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIShareOperation_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun removeThisQuickLink(): Unit = memScoped {
        checkHresult(abiIShareOperation_8(ptr))
        Unit
    }
    fun reportStarted(): Unit = memScoped {
        checkHresult(abiIShareOperation_9(ptr))
        Unit
    }
    fun reportDataRetrieved(): Unit = memScoped {
        checkHresult(abiIShareOperation_10(ptr))
        Unit
    }
    fun reportSubmittedBackgroundTask(): Unit = memScoped {
        checkHresult(abiIShareOperation_11(ptr))
        Unit
    }
    fun reportCompleted(quicklink: windows.applicationmodel.datatransfer.sharetarget.QuickLink?): Unit = memScoped {
        checkHresult(abiIShareOperation_12(ptr, quicklink?.ptr))
        Unit
    }
    fun reportCompleted(): Unit = memScoped {
        checkHresult(abiIShareOperation_13(ptr))
        Unit
    }
    fun reportError(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIShareOperation_14(ptr, h0))
        Unit
    }
    fun dismissUI(): Unit = memScoped {
        checkHresult(abiIShareOperation2_6(query(this@ShareOperation.ptr, guidOf(0xffb97c1u, 0x9778u, 0x4a09u, 0x8e5bcb5e482d0555uL))))
        Unit
    }
    val contacts: windows.applicationmodel.datatransfer.sharetarget.IVectorView_Contact? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIShareOperation3_6(query(this@ShareOperation.ptr, guidOf(0x5ef6b382u, 0xb7a7u, 0x4571u, 0xa2a6994a034988b2uL)), out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.sharetarget.IVectorView_Contact(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2246bab8u, 0xd0f8u, 0x41c1u, 0xa82a4137db6504fbuL)
    }
}

