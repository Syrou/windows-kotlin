@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.search.core

import kotlinx.cinterop.*
import windows.runtime.*

class RequestingFocusOnKeyboardInputEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1195f27u, 0xb1a7u, 0x41a2u, 0x879d6a68687e5985uL)
    }
}

private fun abiISearchSuggestion_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchSuggestion_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchSuggestion_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchSuggestion_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchSuggestion_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchSuggestion_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SearchSuggestion(ptr: COpaquePointer) : Inspectable(ptr) {
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISearchSuggestion_6(ptr, out.ptr))
        out.value
    }
    val text: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISearchSuggestion_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val tag: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISearchSuggestion_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val detailText: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISearchSuggestion_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val image: windows.storage.streams.IRandomAccessStreamReference? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISearchSuggestion_10(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStreamReference(it) }
    }
    val imageAlternateText: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISearchSuggestion_11(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5b5554b0u, 0x1527u, 0x437bu, 0x95c58d18d2b8af55uL)
    }
}

object SearchSuggestionKind {
    const val Query: Int = 0
    const val Result: Int = 1
    const val Separator: Int = 2
}

private fun abiISearchSuggestionManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchSuggestionManager_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISearchSuggestionManager_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchSuggestionManager_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchSuggestionManager_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchSuggestionManager_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchSuggestionManager_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISearchSuggestionManager_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

val IID_IObservableVector_SearchSuggestion: CValue<GUID> get() = guidOf(0xe885956cu, 0x72c1u, 0x514fu, 0xad9a2943b880ae13uL)

class IObservableVector_SearchSuggestion(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onVectorChanged(handler: (windows.applicationmodel.search.core.IObservableVector_SearchSuggestion?, windows.foundation.collections.IVectorChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xcb7b988bu, 0x468au, 0x5eaeu, 0xafe4df8b005f80afuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.search.core.IObservableVector_SearchSuggestion(it) }
            val p1 = lent(a1) { windows.foundation.collections.IVectorChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe885956cu, 0x72c1u, 0x514fu, 0xad9a2943b880ae13uL)
    }
}

private fun abiISearchSuggestionManager_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchSuggestionManager_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchSuggestionManager_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISearchSuggestionManager_17(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class SearchSuggestionManager(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Search.Core.SearchSuggestionManager"))
    var searchHistoryEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISearchSuggestionManager_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISearchSuggestionManager_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var searchHistoryContext: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISearchSuggestionManager_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISearchSuggestionManager_9(ptr, h0))
        }
    fun setLocalContentSuggestionSettings(settings: windows.applicationmodel.search.LocalContentSuggestionSettings?): Unit = memScoped {
        checkHresult(abiISearchSuggestionManager_10(ptr, settings?.ptr))
        Unit
    }
    fun setQuery(queryText: String): Unit = memScoped {
        val h0 = hstringOf(queryText)
        checkHresult(abiISearchSuggestionManager_11(ptr, h0))
        Unit
    }
    fun setQuery(queryText: String, language: String): Unit = memScoped {
        val h0 = hstringOf(queryText)
        val h1 = hstringOf(language)
        checkHresult(abiISearchSuggestionManager_12(ptr, h0, h1))
        Unit
    }
    fun setQuery(queryText: String, language: String, linguisticDetails: windows.applicationmodel.search.SearchQueryLinguisticDetails?): Unit = memScoped {
        val h0 = hstringOf(queryText)
        val h1 = hstringOf(language)
        checkHresult(abiISearchSuggestionManager_13(ptr, h0, h1, linguisticDetails?.ptr))
        Unit
    }
    val suggestions: windows.applicationmodel.search.core.IObservableVector_SearchSuggestion? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISearchSuggestionManager_14(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.search.core.IObservableVector_SearchSuggestion(it) }
    }
    fun addToHistory(queryText: String): Unit = memScoped {
        val h0 = hstringOf(queryText)
        checkHresult(abiISearchSuggestionManager_15(ptr, h0))
        Unit
    }
    fun addToHistory(queryText: String, language: String): Unit = memScoped {
        val h0 = hstringOf(queryText)
        val h1 = hstringOf(language)
        checkHresult(abiISearchSuggestionManager_16(ptr, h0, h1))
        Unit
    }
    fun clearHistory(): Unit = memScoped {
        checkHresult(abiISearchSuggestionManager_17(ptr))
        Unit
    }
    fun onSuggestionsRequested(handler: (windows.applicationmodel.search.core.SearchSuggestionManager?, windows.applicationmodel.search.core.SearchSuggestionsRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 18, 19, delegate2(guidOf(0x7e7f3cdfu, 0x80d9u, 0x5646u, 0x8743ec1e38645d68uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.search.core.SearchSuggestionManager(it) }
            val p1 = lent(a1) { windows.applicationmodel.search.core.SearchSuggestionsRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onRequestingFocusOnKeyboardInput(handler: (windows.applicationmodel.search.core.SearchSuggestionManager?, windows.applicationmodel.search.core.RequestingFocusOnKeyboardInputEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 20, 21, delegate2(guidOf(0xbb198760u, 0x4739u, 0x5559u, 0x80e6f0e1af5355fduL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.search.core.SearchSuggestionManager(it) }
            val p1 = lent(a1) { windows.applicationmodel.search.core.RequestingFocusOnKeyboardInputEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3f0c50a1u, 0xcb9du, 0x497bu, 0xb5003c04ac959ad2uL)
    }
}

private fun abiISearchSuggestionsRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchSuggestionsRequestedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchSuggestionsRequestedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchSuggestionsRequestedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SearchSuggestionsRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val queryText: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISearchSuggestionsRequestedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val language: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISearchSuggestionsRequestedEventArgs_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val linguisticDetails: windows.applicationmodel.search.SearchQueryLinguisticDetails? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISearchSuggestionsRequestedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.search.SearchQueryLinguisticDetails(it) }
    }
    val request: windows.applicationmodel.search.SearchSuggestionsRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISearchSuggestionsRequestedEventArgs_9(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.search.SearchSuggestionsRequest(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6fd519e5u, 0x9e7eu, 0x4ab4u, 0x8be3c76b1bd4344auL)
    }
}

