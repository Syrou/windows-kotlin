@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.search

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiISearchPaneQueryChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchPaneQueryChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchPaneQueryChangedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ISearchPaneQueryChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val queryText: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISearchPaneQueryChangedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val language: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISearchPaneQueryChangedEventArgs_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val linguisticDetails: windows.applicationmodel.search.SearchPaneQueryLinguisticDetails? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISearchPaneQueryChangedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.search.SearchPaneQueryLinguisticDetails(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c064fe9u, 0x2351u, 0x4248u, 0xa5297110f464a785uL)
    }
}

private fun abiILocalContentSuggestionSettings_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILocalContentSuggestionSettings_6(self: COpaquePointer?, a0: UByte): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

val IID_IVector_StorageFolder: CValue<GUID> get() = guidOf(0x6c26b7beu, 0x5f01u, 0x5a60u, 0x9dd7fd17be3a9dd6uL)

private fun abiIVector_1_6_3543(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_3544(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_StorageFolder: CValue<GUID> get() = guidOf(0xe20debc6u, 0xdc4eu, 0x542eu, 0xa2e7a24d19c8dd62uL)

private fun abiIVectorView_1_6_3545(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_3546(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_StorageFolder(ptr: COpaquePointer) : ComVector<windows.storage.StorageFolder?>(ptr) {
    override operator fun get(index: UInt): windows.storage.StorageFolder? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_3545(ptr, index, out.ptr))
        out.value?.let { windows.storage.StorageFolder(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_3546(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe20debc6u, 0xdc4eu, 0x542eu, 0xa2e7a24d19c8dd62uL)
    }
}

private fun abiIVector_1_8_3547(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_3548(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_3549(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_3550(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_3551(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_3552(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_3553(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_StorageFolder(ptr: COpaquePointer) : ComVector<windows.storage.StorageFolder?>(ptr) {
    override operator fun get(index: UInt): windows.storage.StorageFolder? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_3543(ptr, index, out.ptr))
        out.value?.let { windows.storage.StorageFolder(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_3544(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.applicationmodel.search.IVectorView_StorageFolder? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_3547(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.search.IVectorView_StorageFolder(it) }
    }
    operator fun set(index: UInt, value0: windows.storage.StorageFolder?): Unit = memScoped {
        checkHresult(abiIVector_1_10_3548(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.storage.StorageFolder?): Unit = memScoped {
        checkHresult(abiIVector_1_11_3549(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_3550(ptr, index))
        Unit
    }
    fun append(value0: windows.storage.StorageFolder?): Unit = memScoped {
        checkHresult(abiIVector_1_13_3551(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_3552(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_3553(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6c26b7beu, 0x5f01u, 0x5a60u, 0x9dd7fd17be3a9dd6uL)
    }
}

private fun abiILocalContentSuggestionSettings_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILocalContentSuggestionSettings_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILocalContentSuggestionSettings_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_String: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_3545(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_3546(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

class IVector_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_3543(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_3544(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.applicationmodel.search.IVectorView_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_3547(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.search.IVectorView_String(it) }
    }
    operator fun set(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_10_3548(ptr, index, h1))
        Unit
    }
    fun insertAt(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_11_3549(ptr, index, h1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_3550(ptr, index))
        Unit
    }
    fun append(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIVector_1_13_3551(ptr, h0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_3552(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_3553(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)
    }
}

private fun abiILocalContentSuggestionSettings_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LocalContentSuggestionSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Search.LocalContentSuggestionSettings"))
    var enabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILocalContentSuggestionSettings_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiILocalContentSuggestionSettings_6(ptr, (if (value) 1 else 0).toUByte()))
        }
    val locations: windows.applicationmodel.search.IVector_StorageFolder? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILocalContentSuggestionSettings_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.search.IVector_StorageFolder(it) }
    }
    var aqsFilter: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILocalContentSuggestionSettings_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiILocalContentSuggestionSettings_9(ptr, h0))
        }
    val propertiesToMatch: windows.applicationmodel.search.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILocalContentSuggestionSettings_11(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.search.IVector_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeeaeb062u, 0x743du, 0x456eu, 0x84a323f06f2d15d7uL)
    }
}

private fun abiISearchPane_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchPane_6(self: COpaquePointer?, a0: UByte): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISearchPane_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchPane_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchPane_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchPane_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchPane_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchPane_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchPane_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchPane_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchPane_26(self: COpaquePointer?): Int = method(self, 26).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISearchPane_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchPane_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchPane_28(self: COpaquePointer?, a0: UByte): Int = method(self, 28).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISearchPane_30(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISearchPaneStaticsWithHideThisApplication_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISearchPaneStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SearchPane(ptr: COpaquePointer) : Inspectable(ptr) {
    var searchHistoryEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISearchPane_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISearchPane_6(ptr, (if (value) 1 else 0).toUByte()))
        }
    var searchHistoryContext: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISearchPane_9(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISearchPane_8(ptr, h0))
        }
    var placeholderText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISearchPane_11(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISearchPane_10(ptr, h0))
        }
    val queryText: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISearchPane_12(ptr, out.ptr))
        takeHstring(out.value)
    }
    val language: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISearchPane_13(ptr, out.ptr))
        takeHstring(out.value)
    }
    val visible: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISearchPane_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun onVisibilityChanged(handler: (windows.applicationmodel.search.SearchPane?, windows.applicationmodel.search.SearchPaneVisibilityChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 15, 16, delegate2(guidOf(0x3975ff72u, 0x971bu, 0x54b6u, 0x9b5fcc442e2a87f0uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.search.SearchPane(it) }
            val p1 = lent(a1) { windows.applicationmodel.search.SearchPaneVisibilityChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onQueryChanged(handler: (windows.applicationmodel.search.SearchPane?, windows.applicationmodel.search.SearchPaneQueryChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 17, 18, delegate2(guidOf(0x7ccd7da1u, 0x8767u, 0x5eefu, 0x972d31d09f1bf308uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.search.SearchPane(it) }
            val p1 = lent(a1) { windows.applicationmodel.search.SearchPaneQueryChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onSuggestionsRequested(handler: (windows.applicationmodel.search.SearchPane?, windows.applicationmodel.search.SearchPaneSuggestionsRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 19, 20, delegate2(guidOf(0x95088dc0u, 0x6c14u, 0x55b8u, 0x8a8f9df1ca44d1d4uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.search.SearchPane(it) }
            val p1 = lent(a1) { windows.applicationmodel.search.SearchPaneSuggestionsRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onQuerySubmitted(handler: (windows.applicationmodel.search.SearchPane?, windows.applicationmodel.search.SearchPaneQuerySubmittedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 21, 22, delegate2(guidOf(0x5f05121bu, 0x61a6u, 0x5f6bu, 0xb00720816dfe7009uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.search.SearchPane(it) }
            val p1 = lent(a1) { windows.applicationmodel.search.SearchPaneQuerySubmittedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onResultSuggestionChosen(handler: (windows.applicationmodel.search.SearchPane?, windows.applicationmodel.search.SearchPaneResultSuggestionChosenEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 23, 24, delegate2(guidOf(0xec31e5d4u, 0x3b8cu, 0x5757u, 0x96bf14096be946cduL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.search.SearchPane(it) }
            val p1 = lent(a1) { windows.applicationmodel.search.SearchPaneResultSuggestionChosenEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun setLocalContentSuggestionSettings(settings: windows.applicationmodel.search.LocalContentSuggestionSettings?): Unit = memScoped {
        checkHresult(abiISearchPane_25(ptr, settings?.ptr))
        Unit
    }
    fun show(): Unit = memScoped {
        checkHresult(abiISearchPane_26(ptr))
        Unit
    }
    fun show(query: String): Unit = memScoped {
        val h0 = hstringOf(query)
        checkHresult(abiISearchPane_27(ptr, h0))
        Unit
    }
    var showOnKeyboardInput: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISearchPane_29(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISearchPane_28(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun trySetQueryText(query: String): Boolean = memScoped {
        val h0 = hstringOf(query)
        val out = alloc<UByteVar>()
        checkHresult(abiISearchPane_30(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfdacec38u, 0x3700u, 0x4d73u, 0x91a12f998674238auL)
        fun hideThisApplication(): Unit = memScoped {
            checkHresult(abiISearchPaneStaticsWithHideThisApplication_6(factory("Windows.ApplicationModel.Search.SearchPane", guidOf(0x732830u, 0x50f1u, 0x4d03u, 0x99acc6644c8ed8b5uL))))
            Unit
        }
    
        fun getForCurrentView(): windows.applicationmodel.search.SearchPane? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISearchPaneStatics_6(factory("Windows.ApplicationModel.Search.SearchPane", guidOf(0x9572adf1u, 0x8f1du, 0x481fu, 0xa15bc61655f16a0euL)), out.ptr))
            out.value?.let { windows.applicationmodel.search.SearchPane(it) }
        }
    
    }
}

class SearchPaneQueryChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val queryText: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISearchPaneQueryChangedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val language: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISearchPaneQueryChangedEventArgs_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val linguisticDetails: windows.applicationmodel.search.SearchPaneQueryLinguisticDetails? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISearchPaneQueryChangedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.search.SearchPaneQueryLinguisticDetails(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c064fe9u, 0x2351u, 0x4248u, 0xa5297110f464a785uL)
    }
}

private fun abiISearchPaneQueryLinguisticDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchPaneQueryLinguisticDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchPaneQueryLinguisticDetails_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SearchPaneQueryLinguisticDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val queryTextAlternatives: windows.applicationmodel.search.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISearchPaneQueryLinguisticDetails_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.search.IVectorView_String(it) }
    }
    val queryTextCompositionStart: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiISearchPaneQueryLinguisticDetails_7(ptr, out.ptr))
        out.value
    }
    val queryTextCompositionLength: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiISearchPaneQueryLinguisticDetails_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x82fb460eu, 0x940u, 0x4b6du, 0xb8d0642b30989e15uL)
    }
}

private fun abiISearchPaneQuerySubmittedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchPaneQuerySubmittedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchPaneQuerySubmittedEventArgsWithLinguisticDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SearchPaneQuerySubmittedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val queryText: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISearchPaneQuerySubmittedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val language: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISearchPaneQuerySubmittedEventArgs_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val linguisticDetails: windows.applicationmodel.search.SearchPaneQueryLinguisticDetails? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISearchPaneQuerySubmittedEventArgsWithLinguisticDetails_6(query(this@SearchPaneQuerySubmittedEventArgs.ptr, guidOf(0x460c92e5u, 0x4c32u, 0x4538u, 0xa4d4b6b4400d140fuL)), out.ptr))
        out.value?.let { windows.applicationmodel.search.SearchPaneQueryLinguisticDetails(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x143ba4fcu, 0xe9c5u, 0x4736u, 0x91b2e8eb9cb88356uL)
    }
}

private fun abiISearchPaneResultSuggestionChosenEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SearchPaneResultSuggestionChosenEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val tag: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISearchPaneResultSuggestionChosenEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc8316cc0u, 0xaed2u, 0x41e0u, 0xbce0c26ca74f85ecuL)
    }
}

private fun abiISearchPaneSuggestionsRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchPaneSuggestionsRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchPaneSuggestionsRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SearchPaneSuggestionsRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val isCanceled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISearchPaneSuggestionsRequest_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val searchSuggestionCollection: windows.applicationmodel.search.SearchSuggestionCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISearchPaneSuggestionsRequest_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.search.SearchSuggestionCollection(it) }
    }
    fun getDeferral(): windows.applicationmodel.search.SearchPaneSuggestionsRequestDeferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISearchPaneSuggestionsRequest_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.search.SearchPaneSuggestionsRequestDeferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x81b10b1cu, 0xe561u, 0x4093u, 0x9b4d2ad482794a53uL)
    }
}

private fun abiISearchPaneSuggestionsRequestDeferral_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class SearchPaneSuggestionsRequestDeferral(ptr: COpaquePointer) : Inspectable(ptr) {
    fun complete(): Unit = memScoped {
        checkHresult(abiISearchPaneSuggestionsRequestDeferral_6(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa0d009f7u, 0x8748u, 0x4ee2u, 0xad44afa6be997c51uL)
    }
}

private fun abiISearchPaneSuggestionsRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SearchPaneSuggestionsRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.applicationmodel.search.SearchPaneSuggestionsRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISearchPaneSuggestionsRequestedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.search.SearchPaneSuggestionsRequest(it) }
    }
    val queryText: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISearchPaneQueryChangedEventArgs_6(query(this@SearchPaneSuggestionsRequestedEventArgs.ptr, guidOf(0x3c064fe9u, 0x2351u, 0x4248u, 0xa5297110f464a785uL)), out.ptr))
        takeHstring(out.value)
    }
    val language: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISearchPaneQueryChangedEventArgs_7(query(this@SearchPaneSuggestionsRequestedEventArgs.ptr, guidOf(0x3c064fe9u, 0x2351u, 0x4248u, 0xa5297110f464a785uL)), out.ptr))
        takeHstring(out.value)
    }
    val linguisticDetails: windows.applicationmodel.search.SearchPaneQueryLinguisticDetails? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISearchPaneQueryChangedEventArgs_8(query(this@SearchPaneSuggestionsRequestedEventArgs.ptr, guidOf(0x3c064fe9u, 0x2351u, 0x4248u, 0xa5297110f464a785uL)), out.ptr))
        out.value?.let { windows.applicationmodel.search.SearchPaneQueryLinguisticDetails(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc89b8a2fu, 0xac56u, 0x4460u, 0x8d2f80023bec4fc5uL)
    }
}

private fun abiISearchPaneVisibilityChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SearchPaneVisibilityChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val visible: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISearchPaneVisibilityChangedEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c4d3046u, 0xac4bu, 0x49f2u, 0x97d6020e6182cb9cuL)
    }
}

private fun abiISearchQueryLinguisticDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchQueryLinguisticDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchQueryLinguisticDetails_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_String: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)

val IID_IIterator_String: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)

private fun abiIIterator_1_6_3591(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_3592(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_3593(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_String(ptr: COpaquePointer) : ComIterator<String>(ptr) {
    override val current: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_3591(ptr, out.ptr))
        takeHstring(out.value)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_3592(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_3593(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)
    }
}

private fun abiIIterable_1_6_3594(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_String(ptr: COpaquePointer) : ComIterable<String>(ptr) {
    override fun first(): windows.applicationmodel.search.IIterator_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_3594(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.search.IIterator_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)
    }
}

private fun abiISearchQueryLinguisticDetailsFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

class SearchQueryLinguisticDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(queryTextAlternatives: Inspectable?, queryTextCompositionStart: UInt, queryTextCompositionLength: UInt) : this(newSearchQueryLinguisticDetails0(queryTextAlternatives, queryTextCompositionStart, queryTextCompositionLength))
    val queryTextAlternatives: windows.applicationmodel.search.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISearchQueryLinguisticDetails_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.search.IVectorView_String(it) }
    }
    val queryTextCompositionStart: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiISearchQueryLinguisticDetails_7(ptr, out.ptr))
        out.value
    }
    val queryTextCompositionLength: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiISearchQueryLinguisticDetails_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x46a1205bu, 0x69c9u, 0x4745u, 0xb72fa8a4fc8f24aeuL)
    }
}

private fun newSearchQueryLinguisticDetails0(queryTextAlternatives: Inspectable?, queryTextCompositionStart: UInt, queryTextCompositionLength: UInt): COpaquePointer = memScoped {
    val q0 = queryTextAlternatives?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISearchQueryLinguisticDetailsFactory_6(factory("Windows.ApplicationModel.Search.SearchQueryLinguisticDetails", guidOf(0xcac6c3b8u, 0x3c64u, 0x4dfdu, 0xad9f479e4d4065a4uL)), q0, queryTextCompositionStart, queryTextCompositionLength, out.ptr))
    out.value!!
}

private fun abiISearchSuggestionCollection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchSuggestionCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchSuggestionCollection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchSuggestionCollection_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiISearchSuggestionCollection_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SearchSuggestionCollection(ptr: COpaquePointer) : Inspectable(ptr) {
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiISearchSuggestionCollection_6(ptr, out.ptr))
        out.value
    }
    fun appendQuerySuggestion(text: String): Unit = memScoped {
        val h0 = hstringOf(text)
        checkHresult(abiISearchSuggestionCollection_7(ptr, h0))
        Unit
    }
    fun appendQuerySuggestions(suggestions: Inspectable?): Unit = memScoped {
        val q0 = suggestions?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
        checkHresult(abiISearchSuggestionCollection_8(ptr, q0))
        Unit
    }
    fun appendResultSuggestion(text: String, detailText: String, tag: String, image: Inspectable?, imageAlternateText: String): Unit = memScoped {
        val h0 = hstringOf(text)
        val h1 = hstringOf(detailText)
        val h2 = hstringOf(tag)
        val q3 = image?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
        val h4 = hstringOf(imageAlternateText)
        checkHresult(abiISearchSuggestionCollection_9(ptr, h0, h1, h2, q3, h4))
        Unit
    }
    fun appendSearchSeparator(label: String): Unit = memScoped {
        val h0 = hstringOf(label)
        checkHresult(abiISearchSuggestionCollection_10(ptr, h0))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x323a8a4bu, 0xfbeau, 0x4446u, 0xabbc3da7915fdd3auL)
    }
}

private fun abiISearchSuggestionsRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchSuggestionsRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchSuggestionsRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SearchSuggestionsRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val isCanceled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISearchSuggestionsRequest_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val searchSuggestionCollection: windows.applicationmodel.search.SearchSuggestionCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISearchSuggestionsRequest_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.search.SearchSuggestionCollection(it) }
    }
    fun getDeferral(): windows.applicationmodel.search.SearchSuggestionsRequestDeferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISearchSuggestionsRequest_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.search.SearchSuggestionsRequestDeferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4e4e26a7u, 0x44e5u, 0x4039u, 0x90996000ead1f0c6uL)
    }
}

private fun abiISearchSuggestionsRequestDeferral_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class SearchSuggestionsRequestDeferral(ptr: COpaquePointer) : Inspectable(ptr) {
    fun complete(): Unit = memScoped {
        checkHresult(abiISearchSuggestionsRequestDeferral_6(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb71598a9u, 0xc065u, 0x456du, 0xa8451eccec5dc28buL)
    }
}

