@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.web.http.diagnostics

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIHttpDiagnosticProvider_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIHttpDiagnosticProvider_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIHttpDiagnosticProviderStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class HttpDiagnosticProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    fun start(): Unit = memScoped {
        checkHresult(abiIHttpDiagnosticProvider_6(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIHttpDiagnosticProvider_7(ptr))
        Unit
    }
    fun onRequestSent(handler: (windows.web.http.diagnostics.HttpDiagnosticProvider?, windows.web.http.diagnostics.HttpDiagnosticProviderRequestSentEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0xf8e10321u, 0x47bdu, 0x526au, 0xa9b23bf12f725f8buL)) { a0, a1 ->
            val p0 = lent(a0) { windows.web.http.diagnostics.HttpDiagnosticProvider(it) }
            val p1 = lent(a1) { windows.web.http.diagnostics.HttpDiagnosticProviderRequestSentEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onResponseReceived(handler: (windows.web.http.diagnostics.HttpDiagnosticProvider?, windows.web.http.diagnostics.HttpDiagnosticProviderResponseReceivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x2eef1846u, 0x8176u, 0x52afu, 0x8d2be0c932512e9fuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.web.http.diagnostics.HttpDiagnosticProvider(it) }
            val p1 = lent(a1) { windows.web.http.diagnostics.HttpDiagnosticProviderResponseReceivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onRequestResponseCompleted(handler: (windows.web.http.diagnostics.HttpDiagnosticProvider?, windows.web.http.diagnostics.HttpDiagnosticProviderRequestResponseCompletedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0x2281ad23u, 0x9c8du, 0x5d82u, 0x9b20bcf157b04fd9uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.web.http.diagnostics.HttpDiagnosticProvider(it) }
            val p1 = lent(a1) { windows.web.http.diagnostics.HttpDiagnosticProviderRequestResponseCompletedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbd811501u, 0xa056u, 0x4d39u, 0xb174833b7b03b02cuL)
        fun createFromProcessDiagnosticInfo(processDiagnosticInfo: windows.system.diagnostics.ProcessDiagnosticInfo?): windows.web.http.diagnostics.HttpDiagnosticProvider? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpDiagnosticProviderStatics_6(factory("Windows.Web.Http.Diagnostics.HttpDiagnosticProvider", guidOf(0x5b824ec1u, 0x6a6cu, 0x47ccu, 0xafec1e86bc26053buL)), processDiagnosticInfo?.ptr, out.ptr))
            out.value?.let { windows.web.http.diagnostics.HttpDiagnosticProvider(it) }
        }
    
    }
}

private fun abiIHttpDiagnosticProviderRequestResponseCompletedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpDiagnosticProviderRequestResponseCompletedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpDiagnosticProviderRequestResponseCompletedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpDiagnosticProviderRequestResponseCompletedEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpDiagnosticProviderRequestResponseCompletedEventArgs_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_HttpDiagnosticSourceLocation: CValue<GUID> get() = guidOf(0xe9af27d3u, 0x80e8u, 0x5affu, 0xa7e51b221787f096uL)

private fun abiIVectorView_1_6_32032(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_32033(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_HttpDiagnosticSourceLocation(ptr: COpaquePointer) : ComVector<windows.web.http.diagnostics.HttpDiagnosticSourceLocation?>(ptr) {
    override operator fun get(index: UInt): windows.web.http.diagnostics.HttpDiagnosticSourceLocation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_32032(ptr, index, out.ptr))
        out.value?.let { windows.web.http.diagnostics.HttpDiagnosticSourceLocation(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_32033(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe9af27d3u, 0x80e8u, 0x5affu, 0xa7e51b221787f096uL)
    }
}

private fun abiIHttpDiagnosticProviderRequestResponseCompletedEventArgs_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HttpDiagnosticProviderRequestResponseCompletedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val timestamps: windows.web.http.diagnostics.HttpDiagnosticProviderRequestResponseTimestamps? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpDiagnosticProviderRequestResponseCompletedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.web.http.diagnostics.HttpDiagnosticProviderRequestResponseTimestamps(it) }
    }
    val requestedUri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpDiagnosticProviderRequestResponseCompletedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val processId: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIHttpDiagnosticProviderRequestResponseCompletedEventArgs_9(ptr, out.ptr))
        out.value
    }
    val threadId: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIHttpDiagnosticProviderRequestResponseCompletedEventArgs_10(ptr, out.ptr))
        out.value
    }
    val initiator: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHttpDiagnosticProviderRequestResponseCompletedEventArgs_11(ptr, out.ptr))
        out.value
    }
    val sourceLocations: windows.web.http.diagnostics.IVectorView_HttpDiagnosticSourceLocation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpDiagnosticProviderRequestResponseCompletedEventArgs_12(ptr, out.ptr))
        out.value?.let { windows.web.http.diagnostics.IVectorView_HttpDiagnosticSourceLocation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x735f98eeu, 0x94f6u, 0x4532u, 0xb26e61e1b1e4efd4uL)
    }
}

val IID_IReference_DateTime: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)

private fun abiIReference_1_6_32035(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_DateTime(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_32035(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)
    }
}

private fun abiIHttpDiagnosticProviderRequestResponseTimestamps_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpDiagnosticProviderRequestResponseTimestamps_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpDiagnosticProviderRequestResponseTimestamps_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpDiagnosticProviderRequestResponseTimestamps_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpDiagnosticProviderRequestResponseTimestamps_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpDiagnosticProviderRequestResponseTimestamps_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpDiagnosticProviderRequestResponseTimestamps_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpDiagnosticProviderRequestResponseTimestamps_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpDiagnosticProviderRequestResponseTimestamps_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HttpDiagnosticProviderRequestResponseTimestamps(ptr: COpaquePointer) : Inspectable(ptr) {
    val cacheCheckedTimestamp: windows.web.http.diagnostics.IReference_DateTime? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpDiagnosticProviderRequestResponseTimestamps_6(ptr, out.ptr))
        out.value?.let { windows.web.http.diagnostics.IReference_DateTime(it) }
    }
    val connectionInitiatedTimestamp: windows.web.http.diagnostics.IReference_DateTime? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpDiagnosticProviderRequestResponseTimestamps_7(ptr, out.ptr))
        out.value?.let { windows.web.http.diagnostics.IReference_DateTime(it) }
    }
    val nameResolvedTimestamp: windows.web.http.diagnostics.IReference_DateTime? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpDiagnosticProviderRequestResponseTimestamps_8(ptr, out.ptr))
        out.value?.let { windows.web.http.diagnostics.IReference_DateTime(it) }
    }
    val sslNegotiatedTimestamp: windows.web.http.diagnostics.IReference_DateTime? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpDiagnosticProviderRequestResponseTimestamps_9(ptr, out.ptr))
        out.value?.let { windows.web.http.diagnostics.IReference_DateTime(it) }
    }
    val connectionCompletedTimestamp: windows.web.http.diagnostics.IReference_DateTime? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpDiagnosticProviderRequestResponseTimestamps_10(ptr, out.ptr))
        out.value?.let { windows.web.http.diagnostics.IReference_DateTime(it) }
    }
    val requestSentTimestamp: windows.web.http.diagnostics.IReference_DateTime? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpDiagnosticProviderRequestResponseTimestamps_11(ptr, out.ptr))
        out.value?.let { windows.web.http.diagnostics.IReference_DateTime(it) }
    }
    val requestCompletedTimestamp: windows.web.http.diagnostics.IReference_DateTime? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpDiagnosticProviderRequestResponseTimestamps_12(ptr, out.ptr))
        out.value?.let { windows.web.http.diagnostics.IReference_DateTime(it) }
    }
    val responseReceivedTimestamp: windows.web.http.diagnostics.IReference_DateTime? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpDiagnosticProviderRequestResponseTimestamps_13(ptr, out.ptr))
        out.value?.let { windows.web.http.diagnostics.IReference_DateTime(it) }
    }
    val responseCompletedTimestamp: windows.web.http.diagnostics.IReference_DateTime? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpDiagnosticProviderRequestResponseTimestamps_14(ptr, out.ptr))
        out.value?.let { windows.web.http.diagnostics.IReference_DateTime(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe0afde10u, 0x55cfu, 0x4c01u, 0x91d4a20557d849f0uL)
    }
}

private fun abiIHttpDiagnosticProviderRequestSentEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpDiagnosticProviderRequestSentEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpDiagnosticProviderRequestSentEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpDiagnosticProviderRequestSentEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpDiagnosticProviderRequestSentEventArgs_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpDiagnosticProviderRequestSentEventArgs_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HttpDiagnosticProviderRequestSentEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val timestamp: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIHttpDiagnosticProviderRequestSentEventArgs_6(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val message: windows.web.http.HttpRequestMessage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpDiagnosticProviderRequestSentEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.web.http.HttpRequestMessage(it) }
    }
    val processId: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIHttpDiagnosticProviderRequestSentEventArgs_9(ptr, out.ptr))
        out.value
    }
    val threadId: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIHttpDiagnosticProviderRequestSentEventArgs_10(ptr, out.ptr))
        out.value
    }
    val initiator: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHttpDiagnosticProviderRequestSentEventArgs_11(ptr, out.ptr))
        out.value
    }
    val sourceLocations: windows.web.http.diagnostics.IVectorView_HttpDiagnosticSourceLocation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpDiagnosticProviderRequestSentEventArgs_12(ptr, out.ptr))
        out.value?.let { windows.web.http.diagnostics.IVectorView_HttpDiagnosticSourceLocation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3f5196d0u, 0x4c1fu, 0x4ebeu, 0xa57a06930771c50duL)
    }
}

private fun abiIHttpDiagnosticProviderResponseReceivedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpDiagnosticProviderResponseReceivedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HttpDiagnosticProviderResponseReceivedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val timestamp: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIHttpDiagnosticProviderResponseReceivedEventArgs_6(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val message: windows.web.http.HttpResponseMessage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpDiagnosticProviderResponseReceivedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.web.http.HttpResponseMessage(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa0a2566cu, 0xab5fu, 0x4d66u, 0xbb2d084cf41635d0uL)
    }
}

object HttpDiagnosticRequestInitiator {
    const val ParsedElement: Int = 0
    const val Script: Int = 1
    const val Image: Int = 2
    const val Link: Int = 3
    const val Style: Int = 4
    const val XmlHttpRequest: Int = 5
    const val Media: Int = 6
    const val HtmlDownload: Int = 7
    const val Prefetch: Int = 8
    const val Other: Int = 9
    const val CrossOriginPreFlight: Int = 10
    const val Fetch: Int = 11
    const val Beacon: Int = 12
}

private fun abiIHttpDiagnosticSourceLocation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpDiagnosticSourceLocation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpDiagnosticSourceLocation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HttpDiagnosticSourceLocation(ptr: COpaquePointer) : Inspectable(ptr) {
    val sourceUri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpDiagnosticSourceLocation_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val lineNumber: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIHttpDiagnosticSourceLocation_7(ptr, out.ptr))
        out.value
    }
    val columnNumber: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIHttpDiagnosticSourceLocation_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x54a9d260u, 0x8860u, 0x423fu, 0xb6fad77716f647a7uL)
    }
}

