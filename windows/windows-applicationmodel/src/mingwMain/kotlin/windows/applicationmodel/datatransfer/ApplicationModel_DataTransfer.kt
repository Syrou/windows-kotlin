@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.datatransfer

import kotlinx.cinterop.*
import windows.runtime.*

val IID_IAsyncOperation_ClipboardHistoryItemsResult: CValue<GUID> get() = guidOf(0x677b06b8u, 0x134u, 0x5692u, 0xb4874c8e2408ca01uL)

private fun abiIClipboardStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClipboardStatics2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClipboardStatics2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIClipboardStatics2_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIClipboardStatics2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClipboardStatics2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClipboardStatics2_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIClipboardStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClipboardStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClipboardStatics_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIClipboardStatics_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class Clipboard(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun getHistoryItemsAsync(): windows.applicationmodel.datatransfer.ClipboardHistoryItemsResult? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIClipboardStatics2_6(factory("Windows.ApplicationModel.DataTransfer.Clipboard", guidOf(0xd2ac1b6au, 0xd29fu, 0x554bu, 0xb303f0452345fe02uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x841da82du, 0xa32cu, 0x5997u, 0x8450f54af1d5477euL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.datatransfer.ClipboardHistoryItemsResult(it) }
                }
            }
        }
    
        fun clearHistory(): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIClipboardStatics2_7(factory("Windows.ApplicationModel.DataTransfer.Clipboard", guidOf(0xd2ac1b6au, 0xd29fu, 0x554bu, 0xb303f0452345fe02uL)), out.ptr))
            out.value.toInt() != 0
        }
    
        fun deleteItemFromHistory(item: windows.applicationmodel.datatransfer.ClipboardHistoryItem?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIClipboardStatics2_8(factory("Windows.ApplicationModel.DataTransfer.Clipboard", guidOf(0xd2ac1b6au, 0xd29fu, 0x554bu, 0xb303f0452345fe02uL)), item?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun setHistoryItemAsContent(item: windows.applicationmodel.datatransfer.ClipboardHistoryItem?): Int = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIClipboardStatics2_9(factory("Windows.ApplicationModel.DataTransfer.Clipboard", guidOf(0xd2ac1b6au, 0xd29fu, 0x554bu, 0xb303f0452345fe02uL)), item?.ptr, out.ptr))
            out.value
        }
    
        fun isHistoryEnabled(): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIClipboardStatics2_10(factory("Windows.ApplicationModel.DataTransfer.Clipboard", guidOf(0xd2ac1b6au, 0xd29fu, 0x554bu, 0xb303f0452345fe02uL)), out.ptr))
            out.value.toInt() != 0
        }
    
        fun isRoamingEnabled(): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIClipboardStatics2_11(factory("Windows.ApplicationModel.DataTransfer.Clipboard", guidOf(0xd2ac1b6au, 0xd29fu, 0x554bu, 0xb303f0452345fe02uL)), out.ptr))
            out.value.toInt() != 0
        }
    
        fun setContentWithOptions(content: windows.applicationmodel.datatransfer.DataPackage?, options: windows.applicationmodel.datatransfer.ClipboardContentOptions?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIClipboardStatics2_12(factory("Windows.ApplicationModel.DataTransfer.Clipboard", guidOf(0xd2ac1b6au, 0xd29fu, 0x554bu, 0xb303f0452345fe02uL)), content?.ptr, options?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun onHistoryChanged(handler: (Inspectable?, windows.applicationmodel.datatransfer.ClipboardHistoryChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.ApplicationModel.DataTransfer.Clipboard", guidOf(0xd2ac1b6au, 0xd29fu, 0x554bu, 0xb303f0452345fe02uL)), 13, 14, delegate2(guidOf(0xdf4aac23u, 0x4002u, 0x5d4cu, 0xa2372526e344978duL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { windows.applicationmodel.datatransfer.ClipboardHistoryChangedEventArgs(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun onRoamingEnabledChanged(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.ApplicationModel.DataTransfer.Clipboard", guidOf(0xd2ac1b6au, 0xd29fu, 0x554bu, 0xb303f0452345fe02uL)), 15, 16, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun onHistoryEnabledChanged(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.ApplicationModel.DataTransfer.Clipboard", guidOf(0xd2ac1b6au, 0xd29fu, 0x554bu, 0xb303f0452345fe02uL)), 17, 18, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun getContent(): windows.applicationmodel.datatransfer.DataPackageView? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClipboardStatics_6(factory("Windows.ApplicationModel.DataTransfer.Clipboard", guidOf(0xc627e291u, 0x34e2u, 0x4963u, 0x8eed93cbb0ea3d70uL)), out.ptr))
            out.value?.let { windows.applicationmodel.datatransfer.DataPackageView(it) }
        }
    
        fun setContent(content: windows.applicationmodel.datatransfer.DataPackage?): Unit = memScoped {
            checkHresult(abiIClipboardStatics_7(factory("Windows.ApplicationModel.DataTransfer.Clipboard", guidOf(0xc627e291u, 0x34e2u, 0x4963u, 0x8eed93cbb0ea3d70uL)), content?.ptr))
            Unit
        }
    
        fun flush(): Unit = memScoped {
            checkHresult(abiIClipboardStatics_8(factory("Windows.ApplicationModel.DataTransfer.Clipboard", guidOf(0xc627e291u, 0x34e2u, 0x4963u, 0x8eed93cbb0ea3d70uL))))
            Unit
        }
    
        fun clear(): Unit = memScoped {
            checkHresult(abiIClipboardStatics_9(factory("Windows.ApplicationModel.DataTransfer.Clipboard", guidOf(0xc627e291u, 0x34e2u, 0x4963u, 0x8eed93cbb0ea3d70uL))))
            Unit
        }
    
        fun onContentChanged(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.ApplicationModel.DataTransfer.Clipboard", guidOf(0xc627e291u, 0x34e2u, 0x4963u, 0x8eed93cbb0ea3d70uL)), 10, 11, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
    }
}

private fun abiIClipboardContentOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClipboardContentOptions_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIClipboardContentOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClipboardContentOptions_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

val IID_IVector_String: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)

private fun abiIVector_1_6_2473(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_2474(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

private fun abiIVectorView_1_6_2475(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_2476(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_2475(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_2476(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIVector_1_8_2477(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_2478(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_2479(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_2480(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_2481(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_2482(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_2483(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_2473(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_2474(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.applicationmodel.datatransfer.IVectorView_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_2477(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.IVectorView_String(it) }
    }
    operator fun set(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_10_2478(ptr, index, h1))
        Unit
    }
    fun insertAt(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_11_2479(ptr, index, h1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_2480(ptr, index))
        Unit
    }
    fun append(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIVector_1_13_2481(ptr, h0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_2482(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_2483(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)
    }
}

private fun abiIClipboardContentOptions_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClipboardContentOptions_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ClipboardContentOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.DataTransfer.ClipboardContentOptions"))
    var isRoamable: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIClipboardContentOptions_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIClipboardContentOptions_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isAllowedInHistory: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIClipboardContentOptions_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIClipboardContentOptions_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    val roamingFormats: windows.applicationmodel.datatransfer.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClipboardContentOptions_10(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.IVector_String(it) }
    }
    val historyFormats: windows.applicationmodel.datatransfer.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClipboardContentOptions_11(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.IVector_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe888a98cu, 0xad4bu, 0x5447u, 0xa056ab3556276d2buL)
    }
}

class ClipboardHistoryChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0be453fu, 0x8ea2u, 0x53ceu, 0x9aba8d2212573452uL)
    }
}

private fun abiIClipboardHistoryItem_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClipboardHistoryItem_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClipboardHistoryItem_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ClipboardHistoryItem(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClipboardHistoryItem_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val timestamp: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIClipboardHistoryItem_7(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val content: windows.applicationmodel.datatransfer.DataPackageView? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClipboardHistoryItem_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.DataPackageView(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x173bd8au, 0xafffu, 0x5c50u, 0xab923d19f481ec58uL)
    }
}

private fun abiIClipboardHistoryItemsResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_ClipboardHistoryItem: CValue<GUID> get() = guidOf(0xc91de16du, 0x13ffu, 0x55b0u, 0x897d18a131d57ac9uL)

class IVectorView_ClipboardHistoryItem(ptr: COpaquePointer) : ComVector<windows.applicationmodel.datatransfer.ClipboardHistoryItem?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.datatransfer.ClipboardHistoryItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_2475(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.ClipboardHistoryItem(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_2476(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc91de16du, 0x13ffu, 0x55b0u, 0x897d18a131d57ac9uL)
    }
}

private fun abiIClipboardHistoryItemsResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ClipboardHistoryItemsResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIClipboardHistoryItemsResult_6(ptr, out.ptr))
        out.value
    }
    val items: windows.applicationmodel.datatransfer.IVectorView_ClipboardHistoryItem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClipboardHistoryItemsResult_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.IVectorView_ClipboardHistoryItem(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe6dfdee6u, 0xee2u, 0x52e3u, 0x852bf295db65939auL)
    }
}

object ClipboardHistoryItemsResultStatus {
    const val Success: Int = 0
    const val AccessDenied: Int = 1
    const val ClipboardHistoryDisabled: Int = 2
}

private fun abiIDataPackage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackage_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackage_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDataPackage_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDataPackage_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDataPackage_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackage_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackage_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMap_String_RandomAccessStreamReference: CValue<GUID> get() = guidOf(0xe5d2ccfcu, 0x825au, 0x5a8eu, 0x82aa095ed5dbd5d1uL)

private fun abiIMap_2_6_2500(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMap_2_7_2501(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_8_2502(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IMapView_String_RandomAccessStreamReference: CValue<GUID> get() = guidOf(0xa4ce7a5u, 0xdfe0u, 0x5796u, 0xa438effdfaa31f1buL)

private fun abiIMapView_2_6_2503(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_2504(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_2505(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_RandomAccessStreamReference(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): windows.storage.streams.RandomAccessStreamReference? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_2503(ptr, h0, out.ptr))
        out.value?.let { windows.storage.streams.RandomAccessStreamReference(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_2504(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_2505(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa4ce7a5u, 0xdfe0u, 0x5796u, 0xa438effdfaa31f1buL)
    }
}

private fun abiIMap_2_9_2506(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_10_2507(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMap_2_11_2508(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_12_2509(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IMap_String_RandomAccessStreamReference(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): windows.storage.streams.RandomAccessStreamReference? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6_2500(ptr, h0, out.ptr))
        out.value?.let { windows.storage.streams.RandomAccessStreamReference(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_2501(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_2502(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.applicationmodel.datatransfer.IMapView_String_RandomAccessStreamReference? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_2506(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.IMapView_String_RandomAccessStreamReference(it) }
    }
    fun insert(key: String, value0: windows.storage.streams.RandomAccessStreamReference?): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_2507(ptr, h0, value0?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: String): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiIMap_2_11_2508(ptr, h0))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_2509(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe5d2ccfcu, 0x825au, 0x5a8eu, 0x82aa095ed5dbd5d1uL)
    }
}

private fun abiIDataPackage_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackage_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackage_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_IStorageItem: CValue<GUID> get() = guidOf(0xbb8b8418u, 0x65d1u, 0x544bu, 0xb0836d172f568c73uL)

val IID_IIterator_IStorageItem: CValue<GUID> get() = guidOf(0x5b487c2u, 0x3830u, 0x5d3cu, 0x98da25fa11542dbduL)

private fun abiIIterator_1_6_2513(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_2514(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_2515(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_IStorageItem(ptr: COpaquePointer) : ComIterator<windows.storage.IStorageItem?>(ptr) {
    override val current: windows.storage.IStorageItem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_2513(ptr, out.ptr))
        out.value?.let { windows.storage.IStorageItem(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_2514(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_2515(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5b487c2u, 0x3830u, 0x5d3cu, 0x98da25fa11542dbduL)
    }
}

private fun abiIIterable_1_6_2516(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_IStorageItem(ptr: COpaquePointer) : ComIterable<windows.storage.IStorageItem?>(ptr) {
    override fun first(): windows.applicationmodel.datatransfer.IIterator_IStorageItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_2516(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.IIterator_IStorageItem(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb8b8418u, 0x65d1u, 0x544bu, 0xb0836d172f568c73uL)
    }
}

private fun abiIDataPackage_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackage_23(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDataPackage2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackage2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DataPackage(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.DataTransfer.DataPackage"))
    fun getView(): windows.applicationmodel.datatransfer.DataPackageView? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataPackage_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.DataPackageView(it) }
    }
    val properties: windows.applicationmodel.datatransfer.DataPackagePropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataPackage_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.DataPackagePropertySet(it) }
    }
    var requestedOperation: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIDataPackage_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIDataPackage_9(ptr, value))
        }
    fun onOperationCompleted(handler: (windows.applicationmodel.datatransfer.DataPackage?, windows.applicationmodel.datatransfer.OperationCompletedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0xdd48af6cu, 0xef9au, 0x59cbu, 0xb32657d9e2411f21uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.datatransfer.DataPackage(it) }
            val p1 = lent(a1) { windows.applicationmodel.datatransfer.OperationCompletedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onDestroyed(handler: (windows.applicationmodel.datatransfer.DataPackage?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0xc156b0c3u, 0x1cbcu, 0x5ca4u, 0x901c62c5a8ca5cb5uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.datatransfer.DataPackage(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun setData(formatId: String, value0: Inspectable?): Unit = memScoped {
        val h0 = hstringOf(formatId)
        checkHresult(abiIDataPackage_14(ptr, h0, value0?.ptr))
        Unit
    }
    fun setDataProvider(formatId: String, delayRenderer: (windows.applicationmodel.datatransfer.DataProviderRequest?) -> Unit): Unit = memScoped {
        val h0 = hstringOf(formatId)
        val d1 = delegate1(guidOf(0xe7ecd720u, 0xf2f4u, 0x4a2du, 0x920e170a2f482a27uL)) { a0 ->
            val p0 = lent(a0) { windows.applicationmodel.datatransfer.DataProviderRequest(it) }
            delayRenderer(p0)
            p0?.release()
        }
        defer { releaseRef(d1) }
        checkHresult(abiIDataPackage_15(ptr, h0, d1))
        Unit
    }
    fun setText(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIDataPackage_16(ptr, h0))
        Unit
    }
    fun setUri(value0: windows.foundation.Uri?): Unit = memScoped {
        checkHresult(abiIDataPackage_17(ptr, value0?.ptr))
        Unit
    }
    fun setHtmlFormat(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIDataPackage_18(ptr, h0))
        Unit
    }
    val resourceMap: windows.applicationmodel.datatransfer.IMap_String_RandomAccessStreamReference? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataPackage_19(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.IMap_String_RandomAccessStreamReference(it) }
    }
    fun setRtf(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIDataPackage_20(ptr, h0))
        Unit
    }
    fun setBitmap(value0: windows.storage.streams.RandomAccessStreamReference?): Unit = memScoped {
        checkHresult(abiIDataPackage_21(ptr, value0?.ptr))
        Unit
    }
    fun setStorageItems(value0: Inspectable?): Unit = memScoped {
        val q0 = value0?.let { query(it.ptr, guidOf(0xbb8b8418u, 0x65d1u, 0x544bu, 0xb0836d172f568c73uL)) }
        checkHresult(abiIDataPackage_22(ptr, q0))
        Unit
    }
    fun setStorageItems(value0: Inspectable?, readOnly: Boolean): Unit = memScoped {
        val q0 = value0?.let { query(it.ptr, guidOf(0xbb8b8418u, 0x65d1u, 0x544bu, 0xb0836d172f568c73uL)) }
        checkHresult(abiIDataPackage_23(ptr, q0, (if (readOnly) 1 else 0).toUByte()))
        Unit
    }
    fun setApplicationLink(value0: windows.foundation.Uri?): Unit = memScoped {
        checkHresult(abiIDataPackage2_6(query(this@DataPackage.ptr, guidOf(0x41c1fe9u, 0x2409u, 0x45e1u, 0xa5384c53eeee04a7uL)), value0?.ptr))
        Unit
    }
    fun setWebLink(value0: windows.foundation.Uri?): Unit = memScoped {
        checkHresult(abiIDataPackage2_7(query(this@DataPackage.ptr, guidOf(0x41c1fe9u, 0x2409u, 0x45e1u, 0xa5384c53eeee04a7uL)), value0?.ptr))
        Unit
    }
    fun onShareCompleted(handler: (windows.applicationmodel.datatransfer.DataPackage?, windows.applicationmodel.datatransfer.ShareCompletedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@DataPackage.ptr, guidOf(0x88f31f5du, 0x787bu, 0x4d32u, 0x965aa9838105a056uL)), 6, 7, delegate2(guidOf(0xf8f7e24au, 0x56feu, 0x58dfu, 0xbc152365aec03966uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.datatransfer.DataPackage(it) }
            val p1 = lent(a1) { windows.applicationmodel.datatransfer.ShareCompletedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onShareCanceled(handler: (windows.applicationmodel.datatransfer.DataPackage?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@DataPackage.ptr, guidOf(0x13a24ec8u, 0x9382u, 0x536fu, 0x852a3045e1b29a3buL)), 6, 7, delegate2(guidOf(0xc156b0c3u, 0x1cbcu, 0x5ca4u, 0x901c62c5a8ca5cb5uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.datatransfer.DataPackage(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x61ebf5c7u, 0xefeau, 0x4346u, 0x9554981d7e198ffeuL)
    }
}

object DataPackageOperation {
    const val None: Int = 0
    const val Copy: Int = 1
    const val Move: Int = 2
    const val Link: Int = 4
    const val NewTarget: Int = 1073741824
    const val BackgroundTarget: Int = 536870912
}

private fun abiIDataPackagePropertySet_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackagePropertySet_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackagePropertySet_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackagePropertySet_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackagePropertySet_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackagePropertySet_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackagePropertySet_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackagePropertySet_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackagePropertySet_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackagePropertySet_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackagePropertySet_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMapView_String_Object: CValue<GUID> get() = guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)

class IMapView_String_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): Inspectable? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_2503(ptr, h0, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_2504(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_2505(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)
    }
}

val IID_IIterator_IKeyValuePair_String_Object: CValue<GUID> get() = guidOf(0x5db5fa32u, 0x707cu, 0x5849u, 0xa06b91c8eb9d10e8uL)

val IID_IKeyValuePair_String_Object: CValue<GUID> get() = guidOf(0x9335560u, 0x6c6bu, 0x5a26u, 0x934897b781132b20uL)

private fun abiIKeyValuePair_2_6_2532(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyValuePair_2_7_2533(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IKeyValuePair_String_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    val key: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_6_2532(ptr, out.ptr))
        takeHstring(out.value)
    }
    val value: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_7_2533(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9335560u, 0x6c6bu, 0x5a26u, 0x934897b781132b20uL)
    }
}

class IIterator_IKeyValuePair_String_Object(ptr: COpaquePointer) : ComIterator<windows.applicationmodel.datatransfer.IKeyValuePair_String_Object?>(ptr) {
    override val current: windows.applicationmodel.datatransfer.IKeyValuePair_String_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_2513(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.IKeyValuePair_String_Object(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_2514(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_2515(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5db5fa32u, 0x707cu, 0x5849u, 0xa06b91c8eb9d10e8uL)
    }
}

private fun abiIDataPackagePropertySet2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackagePropertySet2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackagePropertySet2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackagePropertySet2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackagePropertySet2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackagePropertySet2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackagePropertySet2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackagePropertySet2_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackagePropertySet2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackagePropertySet2_15(self: COpaquePointer?, a0: Long): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIDataPackagePropertySet3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackagePropertySet3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackagePropertySet4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackagePropertySet4_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DataPackagePropertySet(ptr: COpaquePointer) : ComIterable<windows.applicationmodel.datatransfer.IKeyValuePair_String_Object?>(ptr) {
    var title: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataPackagePropertySet_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIDataPackagePropertySet_7(ptr, h0))
        }
    var description: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataPackagePropertySet_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIDataPackagePropertySet_9(ptr, h0))
        }
    var thumbnail: windows.storage.streams.IRandomAccessStreamReference?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataPackagePropertySet_10(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStreamReference(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
            checkHresult(abiIDataPackagePropertySet_11(ptr, q0))
        }
    val fileTypes: windows.applicationmodel.datatransfer.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataPackagePropertySet_12(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.IVector_String(it) }
    }
    var applicationName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataPackagePropertySet_13(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIDataPackagePropertySet_14(ptr, h0))
        }
    var applicationListingUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataPackagePropertySet_15(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIDataPackagePropertySet_16(ptr, value?.ptr))
        }
    fun lookup(key: String): Inspectable? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6_2500(query(this@DataPackagePropertySet.ptr, guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)), h0, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_2501(query(this@DataPackagePropertySet.ptr, guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)), out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_2502(query(this@DataPackagePropertySet.ptr, guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)), h0, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.applicationmodel.datatransfer.IMapView_String_Object? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_2506(query(this@DataPackagePropertySet.ptr, guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)), out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.IMapView_String_Object(it) }
    }
    fun insert(key: String, value0: Inspectable?): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_2507(query(this@DataPackagePropertySet.ptr, guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)), h0, value0?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: String): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiIMap_2_11_2508(query(this@DataPackagePropertySet.ptr, guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)), h0))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_2509(query(this@DataPackagePropertySet.ptr, guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL))))
        Unit
    }
    override fun first(): windows.applicationmodel.datatransfer.IIterator_IKeyValuePair_String_Object? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_2516(query(this@DataPackagePropertySet.ptr, guidOf(0xfe2f3d47u, 0x5d47u, 0x5499u, 0x8374430c7cda0204uL)), out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.IIterator_IKeyValuePair_String_Object(it) }
    }
    var contentSourceWebLink: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataPackagePropertySet2_6(query(this@DataPackagePropertySet.ptr, guidOf(0xeb505d4au, 0x9800u, 0x46aau, 0xb1817b6f0f2b919auL)), out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIDataPackagePropertySet2_7(query(this@DataPackagePropertySet.ptr, guidOf(0xeb505d4au, 0x9800u, 0x46aau, 0xb1817b6f0f2b919auL)), value?.ptr))
        }
    var contentSourceApplicationLink: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataPackagePropertySet2_8(query(this@DataPackagePropertySet.ptr, guidOf(0xeb505d4au, 0x9800u, 0x46aau, 0xb1817b6f0f2b919auL)), out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIDataPackagePropertySet2_9(query(this@DataPackagePropertySet.ptr, guidOf(0xeb505d4au, 0x9800u, 0x46aau, 0xb1817b6f0f2b919auL)), value?.ptr))
        }
    var packageFamilyName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataPackagePropertySet2_10(query(this@DataPackagePropertySet.ptr, guidOf(0xeb505d4au, 0x9800u, 0x46aau, 0xb1817b6f0f2b919auL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIDataPackagePropertySet2_11(query(this@DataPackagePropertySet.ptr, guidOf(0xeb505d4au, 0x9800u, 0x46aau, 0xb1817b6f0f2b919auL)), h0))
        }
    var square30x30Logo: windows.storage.streams.IRandomAccessStreamReference?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataPackagePropertySet2_12(query(this@DataPackagePropertySet.ptr, guidOf(0xeb505d4au, 0x9800u, 0x46aau, 0xb1817b6f0f2b919auL)), out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStreamReference(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
            checkHresult(abiIDataPackagePropertySet2_13(query(this@DataPackagePropertySet.ptr, guidOf(0xeb505d4au, 0x9800u, 0x46aau, 0xb1817b6f0f2b919auL)), q0))
        }
    var logoBackgroundColor: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDataPackagePropertySet2_14(query(this@DataPackagePropertySet.ptr, guidOf(0xeb505d4au, 0x9800u, 0x46aau, 0xb1817b6f0f2b919auL)), out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIDataPackagePropertySet2_15(query(this@DataPackagePropertySet.ptr, guidOf(0xeb505d4au, 0x9800u, 0x46aau, 0xb1817b6f0f2b919auL)), byValue(s0, 4L)))
        }
    var enterpriseId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataPackagePropertySet3_6(query(this@DataPackagePropertySet.ptr, guidOf(0x9e87fd9bu, 0x5205u, 0x401bu, 0x874a455653bd39e8uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIDataPackagePropertySet3_7(query(this@DataPackagePropertySet.ptr, guidOf(0x9e87fd9bu, 0x5205u, 0x401bu, 0x874a455653bd39e8uL)), h0))
        }
    var contentSourceUserActivityJson: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataPackagePropertySet4_6(query(this@DataPackagePropertySet.ptr, guidOf(0x6390ebf5u, 0x1739u, 0x4c74u, 0xb22f865fab5e8545uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIDataPackagePropertySet4_7(query(this@DataPackagePropertySet.ptr, guidOf(0x6390ebf5u, 0x1739u, 0x4c74u, 0xb22f865fab5e8545uL)), h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcd1c93ebu, 0x4c4cu, 0x443au, 0xa8d3f5c241e91689uL)
    }
}

private fun abiIDataPackagePropertySetView_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackagePropertySetView_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackagePropertySetView_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackagePropertySetView_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackagePropertySetView_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackagePropertySetView_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackagePropertySetView2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackagePropertySetView2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackagePropertySetView2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackagePropertySetView2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackagePropertySetView2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackagePropertySetView3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackagePropertySetView4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackagePropertySetView5_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DataPackagePropertySetView(ptr: COpaquePointer) : ComIterable<windows.applicationmodel.datatransfer.IKeyValuePair_String_Object?>(ptr) {
    val title: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataPackagePropertySetView_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val description: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataPackagePropertySetView_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val thumbnail: windows.storage.streams.RandomAccessStreamReference? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataPackagePropertySetView_8(ptr, out.ptr))
        out.value?.let { windows.storage.streams.RandomAccessStreamReference(it) }
    }
    val fileTypes: windows.applicationmodel.datatransfer.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataPackagePropertySetView_9(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.IVectorView_String(it) }
    }
    val applicationName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataPackagePropertySetView_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val applicationListingUri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataPackagePropertySetView_11(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val packageFamilyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataPackagePropertySetView2_6(query(this@DataPackagePropertySetView.ptr, guidOf(0x6054509bu, 0x8ebeu, 0x4febu, 0x9c1e75e69de54b84uL)), out.ptr))
        takeHstring(out.value)
    }
    val contentSourceWebLink: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataPackagePropertySetView2_7(query(this@DataPackagePropertySetView.ptr, guidOf(0x6054509bu, 0x8ebeu, 0x4febu, 0x9c1e75e69de54b84uL)), out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val contentSourceApplicationLink: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataPackagePropertySetView2_8(query(this@DataPackagePropertySetView.ptr, guidOf(0x6054509bu, 0x8ebeu, 0x4febu, 0x9c1e75e69de54b84uL)), out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val square30x30Logo: windows.storage.streams.IRandomAccessStreamReference? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataPackagePropertySetView2_9(query(this@DataPackagePropertySetView.ptr, guidOf(0x6054509bu, 0x8ebeu, 0x4febu, 0x9c1e75e69de54b84uL)), out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStreamReference(it) }
    }
    val logoBackgroundColor: windows.ui.Color get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDataPackagePropertySetView2_10(query(this@DataPackagePropertySetView.ptr, guidOf(0x6054509bu, 0x8ebeu, 0x4febu, 0x9c1e75e69de54b84uL)), out))
        windows.ui.Color.read(out)
    }
    val enterpriseId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataPackagePropertySetView3_6(query(this@DataPackagePropertySetView.ptr, guidOf(0xdb764ce5u, 0xd174u, 0x495cu, 0x84fc1a51f6ab45d7uL)), out.ptr))
        takeHstring(out.value)
    }
    val contentSourceUserActivityJson: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataPackagePropertySetView4_6(query(this@DataPackagePropertySetView.ptr, guidOf(0x4474c80du, 0xd16fu, 0x40aeu, 0x95806f8562b94235uL)), out.ptr))
        takeHstring(out.value)
    }
    val isFromRoamingClipboard: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDataPackagePropertySetView5_6(query(this@DataPackagePropertySetView.ptr, guidOf(0x6f0a9445u, 0x3760u, 0x50bbu, 0x8523c4202ded7d78uL)), out.ptr))
        out.value.toInt() != 0
    }
    fun lookup(key: String): Inspectable? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_2503(query(this@DataPackagePropertySetView.ptr, guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)), h0, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_2504(query(this@DataPackagePropertySetView.ptr, guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)), out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_2505(query(this@DataPackagePropertySetView.ptr, guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)), h0, out.ptr))
        out.value.toInt() != 0
    }
    override fun first(): windows.applicationmodel.datatransfer.IIterator_IKeyValuePair_String_Object? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_2516(query(this@DataPackagePropertySetView.ptr, guidOf(0xfe2f3d47u, 0x5d47u, 0x5499u, 0x8374430c7cda0204uL)), out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.IIterator_IKeyValuePair_String_Object(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb94cec01u, 0xc1au, 0x4c57u, 0xbe5575d01289735duL)
    }
}

private fun abiIDataPackageView_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackageView_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackageView_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDataPackageView_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackageView_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_Object: CValue<GUID> get() = guidOf(0xabf53c57u, 0xee50u, 0x5342u, 0xb52a26e3b8cc024fuL)

private fun abiIDataPackageView_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_String: CValue<GUID> get() = guidOf(0x3e1fe603u, 0xf897u, 0x5263u, 0xb3280806426b8a79uL)

private fun abiIDataPackageView_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackageView_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_Uri: CValue<GUID> get() = guidOf(0x641cb9ddu, 0xa28du, 0x59e2u, 0xb8dba227eda6cf2euL)

private fun abiIDataPackageView_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackageView_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IMapView_String_RandomAccessStreamReference: CValue<GUID> get() = guidOf(0xfc012d44u, 0x2dcfu, 0x5162u, 0xbe9a7668675aa590uL)

private fun abiIDataPackageView_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackageView_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_RandomAccessStreamReference: CValue<GUID> get() = guidOf(0xd90442cau, 0x543cu, 0x504bu, 0x9eb9294bcad8a283uL)

private fun abiIDataPackageView_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVectorView_IStorageItem: CValue<GUID> get() = guidOf(0x4b1c0fd7u, 0x7a01u, 0x5e7au, 0xa6febe4500283f23uL)

private fun abiIDataPackageView_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_IStorageItem(ptr: COpaquePointer) : ComVector<windows.storage.IStorageItem?>(ptr) {
    override operator fun get(index: UInt): windows.storage.IStorageItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_2475(ptr, index, out.ptr))
        out.value?.let { windows.storage.IStorageItem(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_2476(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85575a41u, 0x6cbu, 0x58d0u, 0xb98a7c8f06e6e9d7uL)
    }
}

private fun abiIDataPackageView2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackageView2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_ProtectionPolicyEvaluationResult: CValue<GUID> get() = guidOf(0xe8d81715u, 0xc56cu, 0x5a6bu, 0xb7385df6c2775b7buL)

private fun abiIDataPackageView3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackageView3_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDataPackageView3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataPackageView4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DataPackageView(ptr: COpaquePointer) : Inspectable(ptr) {
    val properties: windows.applicationmodel.datatransfer.DataPackagePropertySetView? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataPackageView_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.DataPackagePropertySetView(it) }
    }
    val requestedOperation: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIDataPackageView_7(ptr, out.ptr))
        out.value
    }
    fun reportOperationCompleted(value0: UInt): Unit = memScoped {
        checkHresult(abiIDataPackageView_8(ptr, value0))
        Unit
    }
    val availableFormats: windows.applicationmodel.datatransfer.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataPackageView_9(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.IVectorView_String(it) }
    }
    fun contains(formatId: String): Boolean = memScoped {
        val h0 = hstringOf(formatId)
        val out = alloc<UByteVar>()
        checkHresult(abiIDataPackageView_10(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun getDataAsync(formatId: String): Inspectable? {
        val operation = memScoped {
            val h0 = hstringOf(formatId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDataPackageView_11(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x3f08262eu, 0xa2e1u, 0x5134u, 0x9297e9211f481a2duL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { Inspectable(it) }
            }
        }
    }
    suspend fun getTextAsync(): String {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDataPackageView_12(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                takeHstring(out.value)
            }
        }
    }
    suspend fun getTextAsync(formatId: String): String {
        val operation = memScoped {
            val h0 = hstringOf(formatId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDataPackageView_13(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                takeHstring(out.value)
            }
        }
    }
    suspend fun getUriAsync(): windows.foundation.Uri? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDataPackageView_14(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xad46f1ccu, 0x2bb0u, 0x585cu, 0x988503c2780d4d58uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.foundation.Uri(it) }
            }
        }
    }
    suspend fun getHtmlFormatAsync(): String {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDataPackageView_15(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                takeHstring(out.value)
            }
        }
    }
    suspend fun getResourceMapAsync(): windows.applicationmodel.datatransfer.IMapView_String_RandomAccessStreamReference? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDataPackageView_16(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xd4cb6b80u, 0x821au, 0x5a7bu, 0x898dd58917b31a36uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.datatransfer.IMapView_String_RandomAccessStreamReference(it) }
            }
        }
    }
    suspend fun getRtfAsync(): String {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDataPackageView_17(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                takeHstring(out.value)
            }
        }
    }
    suspend fun getBitmapAsync(): windows.storage.streams.RandomAccessStreamReference? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDataPackageView_18(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x3d203732u, 0xded7u, 0x5d32u, 0x87e6c179781f791fuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.streams.RandomAccessStreamReference(it) }
            }
        }
    }
    suspend fun getStorageItemsAsync(): windows.applicationmodel.datatransfer.IVectorView_IStorageItem? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDataPackageView_19(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x51436e75u, 0xace1u, 0x5a68u, 0xb260f843b846f0dbuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.datatransfer.IVectorView_IStorageItem(it) }
            }
        }
    }
    suspend fun getApplicationLinkAsync(): windows.foundation.Uri? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDataPackageView2_6(query(this@DataPackageView.ptr, guidOf(0x40ecba95u, 0x2450u, 0x4c1du, 0xb6b4ed45463dee9cuL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xad46f1ccu, 0x2bb0u, 0x585cu, 0x988503c2780d4d58uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.foundation.Uri(it) }
            }
        }
    }
    suspend fun getWebLinkAsync(): windows.foundation.Uri? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDataPackageView2_7(query(this@DataPackageView.ptr, guidOf(0x40ecba95u, 0x2450u, 0x4c1du, 0xb6b4ed45463dee9cuL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xad46f1ccu, 0x2bb0u, 0x585cu, 0x988503c2780d4d58uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.foundation.Uri(it) }
            }
        }
    }
    suspend fun requestAccessAsync(): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDataPackageView3_6(query(this@DataPackageView.ptr, guidOf(0xd37771a8u, 0xddadu, 0x4288u, 0x8428d1cae394128buL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x2833ba54u, 0xa4e1u, 0x5c2du, 0x8a7a136e8510c78buL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun requestAccessAsync(enterpriseId: String): Int {
        val operation = memScoped {
            val h0 = hstringOf(enterpriseId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDataPackageView3_7(query(this@DataPackageView.ptr, guidOf(0xd37771a8u, 0xddadu, 0x4288u, 0x8428d1cae394128buL)), h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x2833ba54u, 0xa4e1u, 0x5c2du, 0x8a7a136e8510c78buL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    fun unlockAndAssumeEnterpriseIdentity(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDataPackageView3_8(query(this@DataPackageView.ptr, guidOf(0xd37771a8u, 0xddadu, 0x4288u, 0x8428d1cae394128buL)), out.ptr))
        out.value
    }
    fun setAcceptedFormatId(formatId: String): Unit = memScoped {
        val h0 = hstringOf(formatId)
        checkHresult(abiIDataPackageView4_6(query(this@DataPackageView.ptr, guidOf(0xdfe96f1fu, 0xe042u, 0x4433u, 0xa09f26d6ffda8b85uL)), h0))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7b840471u, 0x5900u, 0x4d85u, 0xa90b10cb85fe3552uL)
    }
}

private fun abiIDataProviderDeferral_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class DataProviderDeferral(ptr: COpaquePointer) : Inspectable(ptr) {
    fun complete(): Unit = memScoped {
        checkHresult(abiIDataProviderDeferral_6(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc2cf2373u, 0x2d26u, 0x43d9u, 0xb69ddcb86d03f6dauL)
    }
}

private fun abiIDataProviderRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataProviderRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataProviderRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataProviderRequest_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DataProviderRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val formatId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataProviderRequest_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val deadline: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDataProviderRequest_7(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    fun getDeferral(): windows.applicationmodel.datatransfer.DataProviderDeferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataProviderRequest_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.DataProviderDeferral(it) }
    }
    fun setData(value0: Inspectable?): Unit = memScoped {
        checkHresult(abiIDataProviderRequest_9(ptr, value0?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xebbc7157u, 0xd3c8u, 0x47dau, 0xacdef82388d5f716uL)
    }
}

private fun abiIDataRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataRequest_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataRequest_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DataRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    var data: windows.applicationmodel.datatransfer.DataPackage?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataRequest_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.DataPackage(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIDataRequest_7(ptr, value?.ptr))
        }
    val deadline: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDataRequest_8(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    fun failWithDisplayText(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIDataRequest_9(ptr, h0))
        Unit
    }
    fun getDeferral(): windows.applicationmodel.datatransfer.DataRequestDeferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataRequest_10(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.DataRequestDeferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4341ae3bu, 0xfc12u, 0x4e53u, 0x8c02ac714c415a27uL)
    }
}

private fun abiIDataRequestDeferral_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class DataRequestDeferral(ptr: COpaquePointer) : Inspectable(ptr) {
    fun complete(): Unit = memScoped {
        checkHresult(abiIDataRequestDeferral_6(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6dc4b89fu, 0x386u, 0x4263u, 0x87c1ed7dce30890euL)
    }
}

private fun abiIDataRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DataRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.applicationmodel.datatransfer.DataRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataRequestedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.DataRequest(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcb8ba807u, 0x6ac5u, 0x43c9u, 0x8ac59ba232163182uL)
    }
}

private fun abiIDataTransferManagerStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataTransferManagerStatics3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataTransferManagerStatics_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDataTransferManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DataTransferManager(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onDataRequested(handler: (windows.applicationmodel.datatransfer.DataTransferManager?, windows.applicationmodel.datatransfer.DataRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xec6f9cc8u, 0x46d0u, 0x5e0eu, 0xb4d27d7773ae37a0uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.datatransfer.DataTransferManager(it) }
            val p1 = lent(a1) { windows.applicationmodel.datatransfer.DataRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onTargetApplicationChosen(handler: (windows.applicationmodel.datatransfer.DataTransferManager?, windows.applicationmodel.datatransfer.TargetApplicationChosenEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0xc4ac1ba2u, 0x7851u, 0x5a44u, 0xbc8d3d7c713f1f41uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.datatransfer.DataTransferManager(it) }
            val p1 = lent(a1) { windows.applicationmodel.datatransfer.TargetApplicationChosenEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onShareProvidersRequested(handler: (windows.applicationmodel.datatransfer.DataTransferManager?, windows.applicationmodel.datatransfer.ShareProvidersRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@DataTransferManager.ptr, guidOf(0x30ae7d71u, 0x8ba8u, 0x4c02u, 0x8e3fddb23b388715uL)), 6, 7, delegate2(guidOf(0x147e2860u, 0x7397u, 0x582fu, 0x80dbb8685383a937uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.datatransfer.DataTransferManager(it) }
            val p1 = lent(a1) { windows.applicationmodel.datatransfer.ShareProvidersRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa5caee9bu, 0x8708u, 0x49d1u, 0x8d3667d25a8da00cuL)
        fun isSupported(): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIDataTransferManagerStatics2_6(factory("Windows.ApplicationModel.DataTransfer.DataTransferManager", guidOf(0xc54ec2ecu, 0x9f97u, 0x4d63u, 0x9868395e271ad8f5uL)), out.ptr))
            out.value.toInt() != 0
        }
    
        fun showShareUI(options: windows.applicationmodel.datatransfer.ShareUIOptions?): Unit = memScoped {
            checkHresult(abiIDataTransferManagerStatics3_6(factory("Windows.ApplicationModel.DataTransfer.DataTransferManager", guidOf(0x5845473u, 0x6c82u, 0x4f5cu, 0xac2362e458361facuL)), options?.ptr))
            Unit
        }
    
        fun showShareUI(): Unit = memScoped {
            checkHresult(abiIDataTransferManagerStatics_6(factory("Windows.ApplicationModel.DataTransfer.DataTransferManager", guidOf(0xa9da01aau, 0xe00eu, 0x4cfeu, 0xaa442dd932dca3d8uL))))
            Unit
        }
    
        fun getForCurrentView(): windows.applicationmodel.datatransfer.DataTransferManager? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDataTransferManagerStatics_7(factory("Windows.ApplicationModel.DataTransfer.DataTransferManager", guidOf(0xa9da01aau, 0xe00eu, 0x4cfeu, 0xaa442dd932dca3d8uL)), out.ptr))
            out.value?.let { windows.applicationmodel.datatransfer.DataTransferManager(it) }
        }
    
    }
}

private fun abiIHtmlFormatHelperStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHtmlFormatHelperStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class HtmlFormatHelper(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun getStaticFragment(htmlFormat: String): String = memScoped {
            val h0 = hstringOf(htmlFormat)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHtmlFormatHelperStatics_6(factory("Windows.ApplicationModel.DataTransfer.HtmlFormatHelper", guidOf(0xe22e7749u, 0xdd70u, 0x446fu, 0xaefc61cee59f655euL)), h0, out.ptr))
            takeHstring(out.value)
        }
    
        fun createHtmlFormat(htmlFragment: String): String = memScoped {
            val h0 = hstringOf(htmlFragment)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHtmlFormatHelperStatics_7(factory("Windows.ApplicationModel.DataTransfer.HtmlFormatHelper", guidOf(0xe22e7749u, 0xdd70u, 0x446fu, 0xaefc61cee59f655euL)), h0, out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiIOperationCompletedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOperationCompletedEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class OperationCompletedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val operation: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIOperationCompletedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val acceptedFormatId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIOperationCompletedEventArgs2_6(query(this@OperationCompletedEventArgs.ptr, guidOf(0x858fa073u, 0x1e19u, 0x4105u, 0xb2f7c8478808d562uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe7af329du, 0x51du, 0x4fabu, 0xb1a947fd77f70a41uL)
    }
}

object SetHistoryItemAsContentStatus {
    const val Success: Int = 0
    const val AccessDenied: Int = 1
    const val ItemDeleted: Int = 2
}

private fun abiIShareCompletedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ShareCompletedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val shareTarget: windows.applicationmodel.datatransfer.ShareTargetInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIShareCompletedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.ShareTargetInfo(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4574c442u, 0xf913u, 0x4f60u, 0x9df7cc4060ab1916uL)
    }
}

private fun abiIShareProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShareProvider_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShareProvider_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShareProvider_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShareProvider_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShareProviderFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Long, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), address(a4))

class ShareProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(title: String, displayIcon: windows.storage.streams.RandomAccessStreamReference?, backgroundColor: windows.ui.Color, handler0: (windows.applicationmodel.datatransfer.ShareProviderOperation?) -> Unit) : this(newShareProvider0(title, displayIcon, backgroundColor, handler0))
    val title: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIShareProvider_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val displayIcon: windows.storage.streams.RandomAccessStreamReference? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIShareProvider_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.RandomAccessStreamReference(it) }
    }
    val backgroundColor: windows.ui.Color get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIShareProvider_8(ptr, out))
        windows.ui.Color.read(out)
    }
    var tag: Inspectable?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIShareProvider_9(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIShareProvider_10(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2fabe026u, 0x443eu, 0x4cdau, 0xaf258d81070efd80uL)
    }
}

private fun newShareProvider0(title: String, displayIcon: windows.storage.streams.RandomAccessStreamReference?, backgroundColor: windows.ui.Color, handler0: (windows.applicationmodel.datatransfer.ShareProviderOperation?) -> Unit): COpaquePointer = memScoped {
    val h0 = hstringOf(title)
    val s2 = allocArray<LongVar>(1)
    backgroundColor.write(s2)
    val d3 = delegate1(guidOf(0xe7f9d9bau, 0xe1bau, 0x4e4du, 0xbd65d43845d3212fuL)) { a0 ->
        val p0 = lent(a0) { windows.applicationmodel.datatransfer.ShareProviderOperation(it) }
        handler0(p0)
        p0?.release()
    }
    defer { releaseRef(d3) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIShareProviderFactory_6(factory("Windows.ApplicationModel.DataTransfer.ShareProvider", guidOf(0x172a174cu, 0xe79eu, 0x4f6du, 0xb07d128f469e0296uL)), h0, displayIcon?.ptr, byValue(s2, 4L), d3, out.ptr))
    out.value!!
}

private fun abiIShareProviderOperation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShareProviderOperation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShareProviderOperation_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class ShareProviderOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    val data: windows.applicationmodel.datatransfer.DataPackageView? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIShareProviderOperation_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.DataPackageView(it) }
    }
    val provider: windows.applicationmodel.datatransfer.ShareProvider? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIShareProviderOperation_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.ShareProvider(it) }
    }
    fun reportCompleted(): Unit = memScoped {
        checkHresult(abiIShareProviderOperation_8(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x19cef937u, 0xd435u, 0x4179u, 0xb6af14e0492b69f6uL)
    }
}

val IID_IVector_ShareProvider: CValue<GUID> get() = guidOf(0xa1687865u, 0x31e2u, 0x5536u, 0x97ec292269a78046uL)

val IID_IVectorView_ShareProvider: CValue<GUID> get() = guidOf(0x946537a2u, 0x932cu, 0x5b77u, 0xab36b70650f0bcd5uL)

class IVectorView_ShareProvider(ptr: COpaquePointer) : ComVector<windows.applicationmodel.datatransfer.ShareProvider?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.datatransfer.ShareProvider? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_2475(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.ShareProvider(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_2476(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x946537a2u, 0x932cu, 0x5b77u, 0xab36b70650f0bcd5uL)
    }
}

class IVector_ShareProvider(ptr: COpaquePointer) : ComVector<windows.applicationmodel.datatransfer.ShareProvider?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.datatransfer.ShareProvider? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_2473(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.ShareProvider(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_2474(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.applicationmodel.datatransfer.IVectorView_ShareProvider? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_2477(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.IVectorView_ShareProvider(it) }
    }
    operator fun set(index: UInt, value0: windows.applicationmodel.datatransfer.ShareProvider?): Unit = memScoped {
        checkHresult(abiIVector_1_10_2478(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.applicationmodel.datatransfer.ShareProvider?): Unit = memScoped {
        checkHresult(abiIVector_1_11_2479(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_2480(ptr, index))
        Unit
    }
    fun append(value0: windows.applicationmodel.datatransfer.ShareProvider?): Unit = memScoped {
        checkHresult(abiIVector_1_13_2481(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_2482(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_2483(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1687865u, 0x31e2u, 0x5536u, 0x97ec292269a78046uL)
    }
}

private fun abiIShareProvidersRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShareProvidersRequestedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShareProvidersRequestedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ShareProvidersRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val providers: windows.applicationmodel.datatransfer.IVector_ShareProvider? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIShareProvidersRequestedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.IVector_ShareProvider(it) }
    }
    val data: windows.applicationmodel.datatransfer.DataPackageView? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIShareProvidersRequestedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.DataPackageView(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIShareProvidersRequestedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf888f356u, 0xa3f8u, 0x4fceu, 0x85e48826e63be799uL)
    }
}

private fun abiIShareTargetInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShareTargetInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ShareTargetInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val appUserModelId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIShareTargetInfo_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val shareProvider: windows.applicationmodel.datatransfer.ShareProvider? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIShareTargetInfo_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.ShareProvider(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x385be607u, 0xc6e8u, 0x4114u, 0xb29428f3bb6f9904uL)
    }
}

private fun abiIShareUIOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShareUIOptions_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

val IID_IReference_Rect: CValue<GUID> get() = guidOf(0x80423f11u, 0x54fu, 0x5eacu, 0xafd363b6ce15e77buL)

private fun abiIReference_1_6_2619(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_Rect(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIReference_1_6_2619(ptr, out))
        windows.foundation.Rect.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80423f11u, 0x54fu, 0x5eacu, 0xafd363b6ce15e77buL)
    }
}

private fun abiIShareUIOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShareUIOptions_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ShareUIOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.DataTransfer.ShareUIOptions"))
    var theme: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIShareUIOptions_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIShareUIOptions_7(ptr, value))
        }
    var selectionRect: windows.applicationmodel.datatransfer.IReference_Rect?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIShareUIOptions_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.IReference_Rect(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x80423f11u, 0x54fu, 0x5eacu, 0xafd363b6ce15e77buL)) }
            checkHresult(abiIShareUIOptions_9(ptr, q0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x72fa8a80u, 0x342fu, 0x4d90u, 0x95512ae04e37680cuL)
    }
}

object ShareUITheme {
    const val Default: Int = 0
    const val Light: Int = 1
    const val Dark: Int = 2
}

private fun abiISharedStorageAccessManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_StorageFile: CValue<GUID> get() = guidOf(0x5e52f8ceu, 0xacedu, 0x5a42u, 0x95b4f674dd84885euL)

private fun abiISharedStorageAccessManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISharedStorageAccessManagerStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SharedStorageAccessManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun addFile(file: Inspectable?): String = memScoped {
            val q0 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISharedStorageAccessManagerStatics_6(factory("Windows.ApplicationModel.DataTransfer.SharedStorageAccessManager", guidOf(0xc6132adau, 0x34b1u, 0x4849u, 0xbd5fd09fee3158c5uL)), q0, out.ptr))
            takeHstring(out.value)
        }
    
        suspend fun redeemTokenForFileAsync(token: String): windows.storage.StorageFile? {
            val operation = memScoped {
                val h0 = hstringOf(token)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISharedStorageAccessManagerStatics_7(factory("Windows.ApplicationModel.DataTransfer.SharedStorageAccessManager", guidOf(0xc6132adau, 0x34b1u, 0x4849u, 0xbd5fd09fee3158c5uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xe521c894u, 0x2c26u, 0x5946u, 0x9e612b5e188d01eduL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.storage.StorageFile(it) }
                }
            }
        }
    
        fun removeFile(token: String): Unit = memScoped {
            val h0 = hstringOf(token)
            checkHresult(abiISharedStorageAccessManagerStatics_8(factory("Windows.ApplicationModel.DataTransfer.SharedStorageAccessManager", guidOf(0xc6132adau, 0x34b1u, 0x4849u, 0xbd5fd09fee3158c5uL)), h0))
            Unit
        }
    
    }
}

private fun abiIStandardDataFormatsStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStandardDataFormatsStatics2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStandardDataFormatsStatics3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStandardDataFormatsStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStandardDataFormatsStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStandardDataFormatsStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStandardDataFormatsStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStandardDataFormatsStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStandardDataFormatsStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StandardDataFormats(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val webLink: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStandardDataFormatsStatics2_6(factory("Windows.ApplicationModel.DataTransfer.StandardDataFormats", guidOf(0x42a254f4u, 0x9d76u, 0x42e8u, 0x861b47c25dd0cf71uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val applicationLink: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStandardDataFormatsStatics2_7(factory("Windows.ApplicationModel.DataTransfer.StandardDataFormats", guidOf(0x42a254f4u, 0x9d76u, 0x42e8u, 0x861b47c25dd0cf71uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val userActivityJsonArray: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStandardDataFormatsStatics3_6(factory("Windows.ApplicationModel.DataTransfer.StandardDataFormats", guidOf(0x3b57b069u, 0x1d4u, 0x474cu, 0x8b5fbc8e27f38b21uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val text: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStandardDataFormatsStatics_6(factory("Windows.ApplicationModel.DataTransfer.StandardDataFormats", guidOf(0x7ed681a1u, 0xa880u, 0x40c9u, 0xb4ed0bee1e15f549uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val uri: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStandardDataFormatsStatics_7(factory("Windows.ApplicationModel.DataTransfer.StandardDataFormats", guidOf(0x7ed681a1u, 0xa880u, 0x40c9u, 0xb4ed0bee1e15f549uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val html: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStandardDataFormatsStatics_8(factory("Windows.ApplicationModel.DataTransfer.StandardDataFormats", guidOf(0x7ed681a1u, 0xa880u, 0x40c9u, 0xb4ed0bee1e15f549uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val rtf: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStandardDataFormatsStatics_9(factory("Windows.ApplicationModel.DataTransfer.StandardDataFormats", guidOf(0x7ed681a1u, 0xa880u, 0x40c9u, 0xb4ed0bee1e15f549uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val bitmap: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStandardDataFormatsStatics_10(factory("Windows.ApplicationModel.DataTransfer.StandardDataFormats", guidOf(0x7ed681a1u, 0xa880u, 0x40c9u, 0xb4ed0bee1e15f549uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val storageItems: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStandardDataFormatsStatics_11(factory("Windows.ApplicationModel.DataTransfer.StandardDataFormats", guidOf(0x7ed681a1u, 0xa880u, 0x40c9u, 0xb4ed0bee1e15f549uL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiITargetApplicationChosenEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TargetApplicationChosenEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val applicationName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITargetApplicationChosenEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xca6fb8acu, 0x2987u, 0x4ee3u, 0x9c54d8afbcb86c1duL)
    }
}

private fun abiITransferTarget_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransferTarget_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransferTarget_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransferTarget_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransferTargetStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class TransferTarget(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITransferTarget_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val label: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITransferTarget_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val displayIcon: windows.storage.streams.IRandomAccessStreamReference? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITransferTarget_8(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStreamReference(it) }
    }
    val isEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITransferTarget_9(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x897e04e5u, 0x60c2u, 0x5eaeu, 0x909fe6257e32c644uL)
        fun createWatcher(options: windows.applicationmodel.datatransfer.TransferTargetDiscoveryOptions?): windows.applicationmodel.datatransfer.TransferTargetWatcher? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITransferTargetStatics_6(factory("Windows.ApplicationModel.DataTransfer.TransferTarget", guidOf(0x815b8804u, 0xe7f1u, 0x5f37u, 0xb52fbe1ceba9a59euL)), options?.ptr, out.ptr))
            out.value?.let { windows.applicationmodel.datatransfer.TransferTargetWatcher(it) }
        }
    
    }
}

private fun abiITransferTargetChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TransferTargetChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val target: windows.applicationmodel.datatransfer.TransferTarget? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITransferTargetChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.TransferTarget(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd513d198u, 0x4174u, 0x53cfu, 0xa06e4cd263d0dfefuL)
    }
}

private fun abiITransferTargetDiscoveryOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransferTargetDiscoveryOptions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransferTargetDiscoveryOptions_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITransferTargetDiscoveryOptionsFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class TransferTargetDiscoveryOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(dataPackage: windows.applicationmodel.datatransfer.DataPackageView?) : this(newTransferTargetDiscoveryOptions0(dataPackage))
    val dataPackage: windows.applicationmodel.datatransfer.DataPackageView? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITransferTargetDiscoveryOptions_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.DataPackageView(it) }
    }
    var maxAppTargets: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITransferTargetDiscoveryOptions_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITransferTargetDiscoveryOptions_8(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x712fe3b5u, 0x644fu, 0x5f6bu, 0x97b63a3400999ed7uL)
    }
}

private fun newTransferTargetDiscoveryOptions0(dataPackage: windows.applicationmodel.datatransfer.DataPackageView?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiITransferTargetDiscoveryOptionsFactory_6(factory("Windows.ApplicationModel.DataTransfer.TransferTargetDiscoveryOptions", guidOf(0xec4b7ffcu, 0xcbc6u, 0x5e12u, 0x8e9bd5e892f2c6f8uL)), dataPackage?.ptr, out.ptr))
    out.value!!
}

private fun abiITransferTargetInvokeResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransferTargetInvokeResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TransferTargetInvokeResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val succeeded: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITransferTargetInvokeResult_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiITransferTargetInvokeResult_7(ptr, out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x15f220a6u, 0xcffeu, 0x56f5u, 0xb403ed44e9c3ad38uL)
    }
}

private fun abiITransferTargetWatcher_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITransferTargetWatcher_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IAsyncOperationWithProgress_TransferTargetInvokeResult_Double: CValue<GUID> get() = guidOf(0x1822bca9u, 0x47a2u, 0x58adu, 0x8c40054c4b5aaf2duL)

private fun abiITransferTargetWatcher_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiITransferTargetWatcherStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class TransferTargetWatcher(ptr: COpaquePointer) : Inspectable(ptr) {
    fun start(): Unit = memScoped {
        checkHresult(abiITransferTargetWatcher_6(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiITransferTargetWatcher_7(ptr))
        Unit
    }
    suspend fun transferToAsync(target: windows.applicationmodel.datatransfer.TransferTarget?, parentWindowHandle: windows.ui.WindowId): windows.applicationmodel.datatransfer.TransferTargetInvokeResult? {
        val operation = memScoped {
            val s1 = allocArray<LongVar>(1)
            parentWindowHandle.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITransferTargetWatcher_8(ptr, target?.ptr, byValue(s1, 8L), out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xb3a0b269u, 0x36e0u, 0x5c7eu, 0xa779f7c4ae4fba85uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.applicationmodel.datatransfer.TransferTargetInvokeResult(it) }
            }
        }
    }
    fun onAdded(handler: (windows.applicationmodel.datatransfer.TransferTargetWatcher?, windows.applicationmodel.datatransfer.TransferTargetChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0x9ebd72fbu, 0x43edu, 0x57a0u, 0x862acda366a68827uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.datatransfer.TransferTargetWatcher(it) }
            val p1 = lent(a1) { windows.applicationmodel.datatransfer.TransferTargetChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onRemoved(handler: (windows.applicationmodel.datatransfer.TransferTargetWatcher?, windows.applicationmodel.datatransfer.TransferTargetChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0x9ebd72fbu, 0x43edu, 0x57a0u, 0x862acda366a68827uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.datatransfer.TransferTargetWatcher(it) }
            val p1 = lent(a1) { windows.applicationmodel.datatransfer.TransferTargetChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onUpdated(handler: (windows.applicationmodel.datatransfer.TransferTargetWatcher?, windows.applicationmodel.datatransfer.TransferTargetChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 13, 14, delegate2(guidOf(0x9ebd72fbu, 0x43edu, 0x57a0u, 0x862acda366a68827uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.datatransfer.TransferTargetWatcher(it) }
            val p1 = lent(a1) { windows.applicationmodel.datatransfer.TransferTargetChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onEnumerationCompleted(handler: (windows.applicationmodel.datatransfer.TransferTargetWatcher?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 15, 16, delegate2(guidOf(0x2d0d4dd2u, 0x4dc7u, 0x533au, 0x960184d15554f6e4uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.datatransfer.TransferTargetWatcher(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onStopped(handler: (windows.applicationmodel.datatransfer.TransferTargetWatcher?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 17, 18, delegate2(guidOf(0x2d0d4dd2u, 0x4dc7u, 0x533au, 0x960184d15554f6e4uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.datatransfer.TransferTargetWatcher(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f85ca29u, 0x100u, 0x5d09u, 0x907cfe554d2fcd1auL)
        fun isSupported(dataPackage: windows.applicationmodel.datatransfer.DataPackageView?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiITransferTargetWatcherStatics_6(factory("Windows.ApplicationModel.DataTransfer.TransferTargetWatcher", guidOf(0xa24b3528u, 0xdb4eu, 0x5bddu, 0x9d30dcb192c701f5uL)), dataPackage?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

