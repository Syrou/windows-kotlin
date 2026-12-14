@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.web.ui

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIWebViewControl_6_32490(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControl_7_32491(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControl_8_32492(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControl_9_32493(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControl_10_32494(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControl_12_32495(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControl_11_32496(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIWebViewControl_13_32497(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControl_14_32498(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_WebViewControlDeferredPermissionRequest: CValue<GUID> get() = guidOf(0xbffd3dcfu, 0x1974u, 0x53a2u, 0x8d88966d84ba98e0uL)

private fun abiIVectorView_1_6_32499(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_32500(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_WebViewControlDeferredPermissionRequest(ptr: COpaquePointer) : ComVector<windows.web.ui.WebViewControlDeferredPermissionRequest?>(ptr) {
    override operator fun get(index: UInt): windows.web.ui.WebViewControlDeferredPermissionRequest? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_32499(ptr, index, out.ptr))
        out.value?.let { windows.web.ui.WebViewControlDeferredPermissionRequest(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_32500(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbffd3dcfu, 0x1974u, 0x53a2u, 0x8d88966d84ba98e0uL)
    }
}

private fun abiIWebViewControl_15_32501(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControl_16_32502(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWebViewControl_17_32503(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWebViewControl_18_32504(self: COpaquePointer?): Int = method(self, 18).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWebViewControl_19_32505(self: COpaquePointer?): Int = method(self, 19).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWebViewControl_20_32506(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControl_21_32507(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControl_22_32508(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWebViewControl_23_32509(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_String: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)

val IID_IIterator_String: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)

private fun abiIIterator_1_6_32510(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_32511(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_32512(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_String(ptr: COpaquePointer) : ComIterator<String>(ptr) {
    override val current: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_32510(ptr, out.ptr))
        takeHstring(out.value)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_32511(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_32512(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)
    }
}

private fun abiIIterable_1_6_32513(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_String(ptr: COpaquePointer) : ComIterable<String>(ptr) {
    override fun first(): windows.web.ui.IIterator_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_32513(ptr, out.ptr))
        out.value?.let { windows.web.ui.IIterator_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)
    }
}

val IID_IAsyncOperation_String: CValue<GUID> get() = guidOf(0x3e1fe603u, 0xf897u, 0x5263u, 0xb3280806426b8a79uL)

private fun abiIWebViewControl_24_32514(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWebViewControl_25_32515(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_DataPackage: CValue<GUID> get() = guidOf(0xa16f2d07u, 0xead3u, 0x53e4u, 0x949075bdbaeb7a5buL)

private fun abiIWebViewControl_26_32516(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControl_27_32517(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class IWebViewControl(ptr: COpaquePointer) : Inspectable(ptr) {
    var source: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebViewControl_6_32490(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIWebViewControl_7_32491(ptr, value?.ptr))
        }
    val documentTitle: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebViewControl_8_32492(ptr, out.ptr))
        takeHstring(out.value)
    }
    val canGoBack: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWebViewControl_9_32493(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val canGoForward: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWebViewControl_10_32494(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var defaultBackgroundColor: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIWebViewControl_12_32495(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIWebViewControl_11_32496(ptr, byValue(s0, 4L)))
        }
    val containsFullScreenElement: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWebViewControl_13_32497(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val settings: windows.web.ui.WebViewControlSettings? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebViewControl_14_32498(ptr, out.ptr))
        out.value?.let { windows.web.ui.WebViewControlSettings(it) }
    }
    val deferredPermissionRequests: windows.web.ui.IVectorView_WebViewControlDeferredPermissionRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebViewControl_15_32501(ptr, out.ptr))
        out.value?.let { windows.web.ui.IVectorView_WebViewControlDeferredPermissionRequest(it) }
    }
    fun goForward(): Unit = memScoped {
        checkHresult(abiIWebViewControl_16_32502(ptr))
        Unit
    }
    fun goBack(): Unit = memScoped {
        checkHresult(abiIWebViewControl_17_32503(ptr))
        Unit
    }
    fun refresh(): Unit = memScoped {
        checkHresult(abiIWebViewControl_18_32504(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIWebViewControl_19_32505(ptr))
        Unit
    }
    fun navigate(source: windows.foundation.Uri?): Unit = memScoped {
        checkHresult(abiIWebViewControl_20_32506(ptr, source?.ptr))
        Unit
    }
    fun navigateToString(text: String): Unit = memScoped {
        val h0 = hstringOf(text)
        checkHresult(abiIWebViewControl_21_32507(ptr, h0))
        Unit
    }
    fun navigateToLocalStreamUri(source: windows.foundation.Uri?, streamResolver: Inspectable?): Unit = memScoped {
        val q1 = streamResolver?.let { query(it.ptr, guidOf(0xb0aba86au, 0x9aebu, 0x4d3au, 0x9590003e3ca7e290uL)) }
        checkHresult(abiIWebViewControl_22_32508(ptr, source?.ptr, q1))
        Unit
    }
    fun navigateWithHttpRequestMessage(requestMessage: windows.web.http.HttpRequestMessage?): Unit = memScoped {
        checkHresult(abiIWebViewControl_23_32509(ptr, requestMessage?.ptr))
        Unit
    }
    suspend fun invokeScriptAsync(scriptName: String, arguments: Inspectable?): String {
        val operation = memScoped {
            val h0 = hstringOf(scriptName)
            val q1 = arguments?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWebViewControl_24_32514(ptr, h0, q1, out.ptr))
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
    suspend fun capturePreviewToStreamAsync(stream: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = stream?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWebViewControl_25_32515(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun captureSelectedContentToDataPackageAsync(): windows.applicationmodel.datatransfer.DataPackage? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWebViewControl_26_32516(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa93a3b99u, 0xe946u, 0x57ceu, 0xaad9c23d138c353euL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.datatransfer.DataPackage(it) }
            }
        }
    }
    fun buildLocalStreamUri(contentIdentifier: String, relativePath: String): windows.foundation.Uri? = memScoped {
        val h0 = hstringOf(contentIdentifier)
        val h1 = hstringOf(relativePath)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebViewControl_27_32517(ptr, h0, h1, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    fun onNavigationStarting(handler: (windows.web.ui.IWebViewControl?, windows.web.ui.WebViewControlNavigationStartingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 29, 30, delegate2(guidOf(0xe92e0bccu, 0x9ae9u, 0x5b9bu, 0xa68483dd8ee57775uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.web.ui.IWebViewControl(it) }
            val p1 = lent(a1) { windows.web.ui.WebViewControlNavigationStartingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onContentLoading(handler: (windows.web.ui.IWebViewControl?, windows.web.ui.WebViewControlContentLoadingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 31, 32, delegate2(guidOf(0x357154feu, 0xec1au, 0x5fcau, 0xb86062f03dece49duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.web.ui.IWebViewControl(it) }
            val p1 = lent(a1) { windows.web.ui.WebViewControlContentLoadingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onDOMContentLoaded(handler: (windows.web.ui.IWebViewControl?, windows.web.ui.WebViewControlDOMContentLoadedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 33, 34, delegate2(guidOf(0xd7dc333eu, 0xb521u, 0x5b76u, 0xa7ff48b454f597e5uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.web.ui.IWebViewControl(it) }
            val p1 = lent(a1) { windows.web.ui.WebViewControlDOMContentLoadedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onNavigationCompleted(handler: (windows.web.ui.IWebViewControl?, windows.web.ui.WebViewControlNavigationCompletedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 35, 36, delegate2(guidOf(0x57a87c53u, 0x47a5u, 0x5864u, 0x9881fd4c00f230a9uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.web.ui.IWebViewControl(it) }
            val p1 = lent(a1) { windows.web.ui.WebViewControlNavigationCompletedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onFrameNavigationStarting(handler: (windows.web.ui.IWebViewControl?, windows.web.ui.WebViewControlNavigationStartingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 37, 38, delegate2(guidOf(0xe92e0bccu, 0x9ae9u, 0x5b9bu, 0xa68483dd8ee57775uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.web.ui.IWebViewControl(it) }
            val p1 = lent(a1) { windows.web.ui.WebViewControlNavigationStartingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onFrameContentLoading(handler: (windows.web.ui.IWebViewControl?, windows.web.ui.WebViewControlContentLoadingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 39, 40, delegate2(guidOf(0x357154feu, 0xec1au, 0x5fcau, 0xb86062f03dece49duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.web.ui.IWebViewControl(it) }
            val p1 = lent(a1) { windows.web.ui.WebViewControlContentLoadingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onFrameDOMContentLoaded(handler: (windows.web.ui.IWebViewControl?, windows.web.ui.WebViewControlDOMContentLoadedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 41, 42, delegate2(guidOf(0xd7dc333eu, 0xb521u, 0x5b76u, 0xa7ff48b454f597e5uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.web.ui.IWebViewControl(it) }
            val p1 = lent(a1) { windows.web.ui.WebViewControlDOMContentLoadedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onFrameNavigationCompleted(handler: (windows.web.ui.IWebViewControl?, windows.web.ui.WebViewControlNavigationCompletedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 43, 44, delegate2(guidOf(0x57a87c53u, 0x47a5u, 0x5864u, 0x9881fd4c00f230a9uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.web.ui.IWebViewControl(it) }
            val p1 = lent(a1) { windows.web.ui.WebViewControlNavigationCompletedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onScriptNotify(handler: (windows.web.ui.IWebViewControl?, windows.web.ui.WebViewControlScriptNotifyEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 45, 46, delegate2(guidOf(0xee8b81d3u, 0xbbc2u, 0x55b0u, 0x877b6ba86e3ad899uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.web.ui.IWebViewControl(it) }
            val p1 = lent(a1) { windows.web.ui.WebViewControlScriptNotifyEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onLongRunningScriptDetected(handler: (windows.web.ui.IWebViewControl?, windows.web.ui.WebViewControlLongRunningScriptDetectedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 47, 48, delegate2(guidOf(0xbd29249eu, 0x4112u, 0x533du, 0x96a20a1c01519cafuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.web.ui.IWebViewControl(it) }
            val p1 = lent(a1) { windows.web.ui.WebViewControlLongRunningScriptDetectedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onUnsafeContentWarningDisplaying(handler: (windows.web.ui.IWebViewControl?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 49, 50, delegate2(guidOf(0xb5089479u, 0xabd8u, 0x5985u, 0x8a934c208a85e3a4uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.web.ui.IWebViewControl(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onUnviewableContentIdentified(handler: (windows.web.ui.IWebViewControl?, windows.web.ui.WebViewControlUnviewableContentIdentifiedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 51, 52, delegate2(guidOf(0x571626e3u, 0x9780u, 0x5b37u, 0xbe8aab8e4e7898cfuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.web.ui.IWebViewControl(it) }
            val p1 = lent(a1) { windows.web.ui.WebViewControlUnviewableContentIdentifiedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPermissionRequested(handler: (windows.web.ui.IWebViewControl?, windows.web.ui.WebViewControlPermissionRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 53, 54, delegate2(guidOf(0xe5cacc26u, 0x2a68u, 0x5e0au, 0xb82bb3d756e10a56uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.web.ui.IWebViewControl(it) }
            val p1 = lent(a1) { windows.web.ui.WebViewControlPermissionRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onUnsupportedUriSchemeIdentified(handler: (windows.web.ui.IWebViewControl?, windows.web.ui.WebViewControlUnsupportedUriSchemeIdentifiedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 55, 56, delegate2(guidOf(0x8658050cu, 0x5e47u, 0x5516u, 0xb25b57fae22c4b88uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.web.ui.IWebViewControl(it) }
            val p1 = lent(a1) { windows.web.ui.WebViewControlUnsupportedUriSchemeIdentifiedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onNewWindowRequested(handler: (windows.web.ui.IWebViewControl?, windows.web.ui.WebViewControlNewWindowRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 57, 58, delegate2(guidOf(0x317111dfu, 0x10c6u, 0x559cu, 0x85a1847eb0a1b2d5uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.web.ui.IWebViewControl(it) }
            val p1 = lent(a1) { windows.web.ui.WebViewControlNewWindowRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onContainsFullScreenElementChanged(handler: (windows.web.ui.IWebViewControl?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 59, 60, delegate2(guidOf(0xb5089479u, 0xabd8u, 0x5985u, 0x8a934c208a85e3a4uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.web.ui.IWebViewControl(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onWebResourceRequested(handler: (windows.web.ui.IWebViewControl?, windows.web.ui.WebViewControlWebResourceRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 61, 62, delegate2(guidOf(0x3a6ed2bcu, 0x32bu, 0x5ec7u, 0xa20ac1ef49250c3cuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.web.ui.IWebViewControl(it) }
            val p1 = lent(a1) { windows.web.ui.WebViewControlWebResourceRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3f921316u, 0xbc70u, 0x4bdau, 0x9136c94370899fabuL)
    }
}

private fun abiIWebViewControl2_6_32518(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IWebViewControl2(ptr: COpaquePointer) : Inspectable(ptr) {
    fun addInitializeScript(script: String): Unit = memScoped {
        val h0 = hstringOf(script)
        checkHresult(abiIWebViewControl2_6_32518(ptr, h0))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4d3c06f9u, 0xc8dfu, 0x41ccu, 0x8bd52a947b204503uL)
    }
}

private fun abiIWebViewControlContentLoadingEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebViewControlContentLoadingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val uri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebViewControlContentLoadingEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9a3fccb2u, 0xb9bbu, 0x404bu, 0xa22b66dccd1250c6uL)
    }
}

private fun abiIWebViewControlDOMContentLoadedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebViewControlDOMContentLoadedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val uri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebViewControlDOMContentLoadedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbe8bc008u, 0x9541u, 0x4545u, 0x9ff22df585b29f7duL)
    }
}

private fun abiIWebViewControlDeferredPermissionRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControlDeferredPermissionRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControlDeferredPermissionRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControlDeferredPermissionRequest_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWebViewControlDeferredPermissionRequest_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class WebViewControlDeferredPermissionRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIWebViewControlDeferredPermissionRequest_6(ptr, out.ptr))
        out.value
    }
    val uri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebViewControlDeferredPermissionRequest_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val permissionType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWebViewControlDeferredPermissionRequest_8(ptr, out.ptr))
        out.value
    }
    fun allow(): Unit = memScoped {
        checkHresult(abiIWebViewControlDeferredPermissionRequest_9(ptr))
        Unit
    }
    fun deny(): Unit = memScoped {
        checkHresult(abiIWebViewControlDeferredPermissionRequest_10(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2ce349e0u, 0xd759u, 0x445cu, 0x99268995298f152buL)
    }
}

private fun abiIWebViewControlLongRunningScriptDetectedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControlLongRunningScriptDetectedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControlLongRunningScriptDetectedEventArgs_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class WebViewControlLongRunningScriptDetectedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val executionTime: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIWebViewControlLongRunningScriptDetectedEventArgs_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    var stopPageScriptExecution: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWebViewControlLongRunningScriptDetectedEventArgs_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIWebViewControlLongRunningScriptDetectedEventArgs_8(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2a6e5bbau, 0x98b4u, 0x45bcu, 0xbbeb0f69ce49c599uL)
    }
}

private fun abiIWebViewControlNavigationCompletedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControlNavigationCompletedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControlNavigationCompletedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebViewControlNavigationCompletedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val uri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebViewControlNavigationCompletedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val isSuccess: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWebViewControlNavigationCompletedEventArgs_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val webErrorStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWebViewControlNavigationCompletedEventArgs_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20409918u, 0x4a15u, 0x4c46u, 0xa55df79edb0bde8buL)
    }
}

private fun abiIWebViewControlNavigationStartingEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControlNavigationStartingEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControlNavigationStartingEventArgs_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class WebViewControlNavigationStartingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val uri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebViewControlNavigationStartingEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    var cancel: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWebViewControlNavigationStartingEventArgs_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIWebViewControlNavigationStartingEventArgs_8(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc9057c5u, 0xa08u, 0x41c7u, 0x863b71e3a9549137uL)
    }
}

private fun abiIWebViewControlNewWindowRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControlNewWindowRequestedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControlNewWindowRequestedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControlNewWindowRequestedEventArgs_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWebViewControlNewWindowRequestedEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControlNewWindowRequestedEventArgs2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControlNewWindowRequestedEventArgs2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebViewControlNewWindowRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val uri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebViewControlNewWindowRequestedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val referrer: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebViewControlNewWindowRequestedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWebViewControlNewWindowRequestedEventArgs_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIWebViewControlNewWindowRequestedEventArgs_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    var newWindow: windows.web.ui.IWebViewControl?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebViewControlNewWindowRequestedEventArgs2_6(query(this@WebViewControlNewWindowRequestedEventArgs.ptr, guidOf(0xb53c5ca6u, 0x2aaeu, 0x4bfcu, 0x92b9c30e92b48098uL)), out.ptr))
        out.value?.let { windows.web.ui.IWebViewControl(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x3f921316u, 0xbc70u, 0x4bdau, 0x9136c94370899fabuL)) }
            checkHresult(abiIWebViewControlNewWindowRequestedEventArgs2_7(query(this@WebViewControlNewWindowRequestedEventArgs.ptr, guidOf(0xb53c5ca6u, 0x2aaeu, 0x4bfcu, 0x92b9c30e92b48098uL)), q0))
        }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebViewControlNewWindowRequestedEventArgs2_8(query(this@WebViewControlNewWindowRequestedEventArgs.ptr, guidOf(0xb53c5ca6u, 0x2aaeu, 0x4bfcu, 0x92b9c30e92b48098uL)), out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3df44bbbu, 0xa124u, 0x46d5u, 0xa083d02cacdff5aduL)
    }
}

private fun abiIWebViewControlPermissionRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControlPermissionRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControlPermissionRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControlPermissionRequest_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControlPermissionRequest_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWebViewControlPermissionRequest_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWebViewControlPermissionRequest_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class WebViewControlPermissionRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIWebViewControlPermissionRequest_6(ptr, out.ptr))
        out.value
    }
    val uri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebViewControlPermissionRequest_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val permissionType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWebViewControlPermissionRequest_8(ptr, out.ptr))
        out.value
    }
    val state: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWebViewControlPermissionRequest_9(ptr, out.ptr))
        out.value
    }
    fun defer(): Unit = memScoped {
        checkHresult(abiIWebViewControlPermissionRequest_10(ptr))
        Unit
    }
    fun allow(): Unit = memScoped {
        checkHresult(abiIWebViewControlPermissionRequest_11(ptr))
        Unit
    }
    fun deny(): Unit = memScoped {
        checkHresult(abiIWebViewControlPermissionRequest_12(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe5bc836cu, 0xf22fu, 0x40e2u, 0x95b27729f840eb7fuL)
    }
}

private fun abiIWebViewControlPermissionRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebViewControlPermissionRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val permissionRequest: windows.web.ui.WebViewControlPermissionRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebViewControlPermissionRequestedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.web.ui.WebViewControlPermissionRequest(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27204d51u, 0x2488u, 0x4cc5u, 0x968e0a771e59c147uL)
    }
}

object WebViewControlPermissionState {
    const val Unknown: Int = 0
    const val Defer: Int = 1
    const val Allow: Int = 2
    const val Deny: Int = 3
}

object WebViewControlPermissionType {
    const val Geolocation: Int = 0
    const val UnlimitedIndexedDBQuota: Int = 1
    const val Media: Int = 2
    const val PointerLock: Int = 3
    const val WebNotifications: Int = 4
    const val Screen: Int = 5
    const val ImmersiveView: Int = 6
}

private fun abiIWebViewControlScriptNotifyEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControlScriptNotifyEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebViewControlScriptNotifyEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val uri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebViewControlScriptNotifyEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val value: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebViewControlScriptNotifyEventArgs_7(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x491de57bu, 0x6f49u, 0x41bbu, 0xb59151b85b817037uL)
    }
}

private fun abiIWebViewControlSettings_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControlSettings_6(self: COpaquePointer?, a0: UByte): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWebViewControlSettings_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControlSettings_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWebViewControlSettings_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControlSettings_10(self: COpaquePointer?, a0: UByte): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class WebViewControlSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    var isJavaScriptEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWebViewControlSettings_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIWebViewControlSettings_6(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isIndexedDBEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWebViewControlSettings_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIWebViewControlSettings_8(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isScriptNotifyAllowed: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWebViewControlSettings_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIWebViewControlSettings_10(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc9967fbfu, 0x5e98u, 0x4cfdu, 0x8cce27b0911e3de8uL)
    }
}

private fun abiIWebViewControlUnsupportedUriSchemeIdentifiedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControlUnsupportedUriSchemeIdentifiedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControlUnsupportedUriSchemeIdentifiedEventArgs_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class WebViewControlUnsupportedUriSchemeIdentifiedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val uri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebViewControlUnsupportedUriSchemeIdentifiedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWebViewControlUnsupportedUriSchemeIdentifiedEventArgs_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIWebViewControlUnsupportedUriSchemeIdentifiedEventArgs_8(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe3b81944u, 0xe4fcu, 0x43dcu, 0x94caf980f30bc51duL)
    }
}

private fun abiIWebViewControlUnviewableContentIdentifiedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControlUnviewableContentIdentifiedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControlUnviewableContentIdentifiedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebViewControlUnviewableContentIdentifiedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val uri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebViewControlUnviewableContentIdentifiedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val referrer: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebViewControlUnviewableContentIdentifiedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val mediaType: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebViewControlUnviewableContentIdentifiedEventArgs_8(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4a9680dbu, 0x88f2u, 0x4e20u, 0xb693b4e2df4aa581uL)
    }
}

private fun abiIWebViewControlWebResourceRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControlWebResourceRequestedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControlWebResourceRequestedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControlWebResourceRequestedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebViewControlWebResourceRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebViewControlWebResourceRequestedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }
    val request: windows.web.http.HttpRequestMessage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebViewControlWebResourceRequestedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.web.http.HttpRequestMessage(it) }
    }
    var response: windows.web.http.HttpResponseMessage?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebViewControlWebResourceRequestedEventArgs_9(ptr, out.ptr))
        out.value?.let { windows.web.http.HttpResponseMessage(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIWebViewControlWebResourceRequestedEventArgs_8(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x44d6524du, 0x55a4u, 0x4d8bu, 0x891c931d8e25d42euL)
    }
}

