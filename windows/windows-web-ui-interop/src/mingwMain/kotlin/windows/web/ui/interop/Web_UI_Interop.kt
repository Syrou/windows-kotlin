@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.web.ui.interop

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIWebViewControl_6_32568(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControl_7_32569(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControl_8_32570(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControl_9_32571(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControl_10_32572(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControl_12_32573(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControl_11_32574(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIWebViewControl_13_32575(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControl_14_32576(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_WebViewControlDeferredPermissionRequest: CValue<GUID> get() = guidOf(0xbffd3dcfu, 0x1974u, 0x53a2u, 0x8d88966d84ba98e0uL)

private fun abiIVectorView_1_6_32577(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_32578(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_WebViewControlDeferredPermissionRequest(ptr: COpaquePointer) : ComVector<windows.web.ui.WebViewControlDeferredPermissionRequest?>(ptr) {
    override operator fun get(index: UInt): windows.web.ui.WebViewControlDeferredPermissionRequest? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_32577(ptr, index, out.ptr))
        out.value?.let { windows.web.ui.WebViewControlDeferredPermissionRequest(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_32578(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbffd3dcfu, 0x1974u, 0x53a2u, 0x8d88966d84ba98e0uL)
    }
}

private fun abiIWebViewControl_15_32579(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControl_16_32580(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWebViewControl_17_32581(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWebViewControl_18_32582(self: COpaquePointer?): Int = method(self, 18).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWebViewControl_19_32583(self: COpaquePointer?): Int = method(self, 19).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWebViewControl_20_32584(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControl_21_32585(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControl_22_32586(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWebViewControl_23_32587(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_String: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)

val IID_IIterator_String: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)

private fun abiIIterator_1_6_32588(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_32589(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_32590(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_String(ptr: COpaquePointer) : ComIterator<String>(ptr) {
    override val current: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_32588(ptr, out.ptr))
        takeHstring(out.value)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_32589(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_32590(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)
    }
}

private fun abiIIterable_1_6_32591(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_String(ptr: COpaquePointer) : ComIterable<String>(ptr) {
    override fun first(): windows.web.ui.interop.IIterator_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_32591(ptr, out.ptr))
        out.value?.let { windows.web.ui.interop.IIterator_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)
    }
}

val IID_IAsyncOperation_String: CValue<GUID> get() = guidOf(0x3e1fe603u, 0xf897u, 0x5263u, 0xb3280806426b8a79uL)

private fun abiIWebViewControl_24_32592(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWebViewControl_25_32593(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_DataPackage: CValue<GUID> get() = guidOf(0xa16f2d07u, 0xead3u, 0x53e4u, 0x949075bdbaeb7a5buL)

private fun abiIWebViewControl_26_32594(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControl_27_32595(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWebViewControlSite_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControlSite_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControlSite_7(self: COpaquePointer?, a0: Double): Int = method(self, 7).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIWebViewControlSite_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControlSite_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIWebViewControlSite_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControlSite_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWebViewControlSite_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWebViewControlSite_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWebViewControl2_6_32605(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebViewControl(ptr: COpaquePointer) : Inspectable(ptr) {
    var source: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebViewControl_6_32568(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIWebViewControl_7_32569(ptr, value?.ptr))
        }
    val documentTitle: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebViewControl_8_32570(ptr, out.ptr))
        takeHstring(out.value)
    }
    val canGoBack: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWebViewControl_9_32571(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val canGoForward: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWebViewControl_10_32572(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var defaultBackgroundColor: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIWebViewControl_12_32573(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIWebViewControl_11_32574(ptr, byValue(s0, 4L)))
        }
    val containsFullScreenElement: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWebViewControl_13_32575(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val settings: windows.web.ui.WebViewControlSettings? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebViewControl_14_32576(ptr, out.ptr))
        out.value?.let { windows.web.ui.WebViewControlSettings(it) }
    }
    val deferredPermissionRequests: windows.web.ui.interop.IVectorView_WebViewControlDeferredPermissionRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebViewControl_15_32579(ptr, out.ptr))
        out.value?.let { windows.web.ui.interop.IVectorView_WebViewControlDeferredPermissionRequest(it) }
    }
    fun goForward(): Unit = memScoped {
        checkHresult(abiIWebViewControl_16_32580(ptr))
        Unit
    }
    fun goBack(): Unit = memScoped {
        checkHresult(abiIWebViewControl_17_32581(ptr))
        Unit
    }
    fun refresh(): Unit = memScoped {
        checkHresult(abiIWebViewControl_18_32582(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIWebViewControl_19_32583(ptr))
        Unit
    }
    fun navigate(source: windows.foundation.Uri?): Unit = memScoped {
        checkHresult(abiIWebViewControl_20_32584(ptr, source?.ptr))
        Unit
    }
    fun navigateToString(text: String): Unit = memScoped {
        val h0 = hstringOf(text)
        checkHresult(abiIWebViewControl_21_32585(ptr, h0))
        Unit
    }
    fun navigateToLocalStreamUri(source: windows.foundation.Uri?, streamResolver: Inspectable?): Unit = memScoped {
        val q1 = streamResolver?.let { query(it.ptr, guidOf(0xb0aba86au, 0x9aebu, 0x4d3au, 0x9590003e3ca7e290uL)) }
        checkHresult(abiIWebViewControl_22_32586(ptr, source?.ptr, q1))
        Unit
    }
    fun navigateWithHttpRequestMessage(requestMessage: windows.web.http.HttpRequestMessage?): Unit = memScoped {
        checkHresult(abiIWebViewControl_23_32587(ptr, requestMessage?.ptr))
        Unit
    }
    suspend fun invokeScriptAsync(scriptName: String, arguments: Inspectable?): String {
        val operation = memScoped {
            val h0 = hstringOf(scriptName)
            val q1 = arguments?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWebViewControl_24_32592(ptr, h0, q1, out.ptr))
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
            checkHresult(abiIWebViewControl_25_32593(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun captureSelectedContentToDataPackageAsync(): windows.applicationmodel.datatransfer.DataPackage? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWebViewControl_26_32594(ptr, out.ptr))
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
        checkHresult(abiIWebViewControl_27_32595(ptr, h0, h1, out.ptr))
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
    val process: windows.web.ui.interop.WebViewControlProcess? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebViewControlSite_6(query(this@WebViewControl.ptr, guidOf(0x133f47c6u, 0x12dcu, 0x4898u, 0xbd4704967de648bauL)), out.ptr))
        out.value?.let { windows.web.ui.interop.WebViewControlProcess(it) }
    }
    var scale: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIWebViewControlSite_8(query(this@WebViewControl.ptr, guidOf(0x133f47c6u, 0x12dcu, 0x4898u, 0xbd4704967de648bauL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIWebViewControlSite_7(query(this@WebViewControl.ptr, guidOf(0x133f47c6u, 0x12dcu, 0x4898u, 0xbd4704967de648bauL)), value))
        }
    var bounds: windows.foundation.Rect
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIWebViewControlSite_10(query(this@WebViewControl.ptr, guidOf(0x133f47c6u, 0x12dcu, 0x4898u, 0xbd4704967de648bauL)), out))
        windows.foundation.Rect.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiIWebViewControlSite_9(query(this@WebViewControl.ptr, guidOf(0x133f47c6u, 0x12dcu, 0x4898u, 0xbd4704967de648bauL)), byValue(s0, 16L)))
        }
    var isVisible: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWebViewControlSite_12(query(this@WebViewControl.ptr, guidOf(0x133f47c6u, 0x12dcu, 0x4898u, 0xbd4704967de648bauL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIWebViewControlSite_11(query(this@WebViewControl.ptr, guidOf(0x133f47c6u, 0x12dcu, 0x4898u, 0xbd4704967de648bauL)), (if (value) 1 else 0).toUByte()))
        }
    fun close(): Unit = memScoped {
        checkHresult(abiIWebViewControlSite_13(query(this@WebViewControl.ptr, guidOf(0x133f47c6u, 0x12dcu, 0x4898u, 0xbd4704967de648bauL))))
        Unit
    }
    fun moveFocus(reason: Int): Unit = memScoped {
        checkHresult(abiIWebViewControlSite_14(query(this@WebViewControl.ptr, guidOf(0x133f47c6u, 0x12dcu, 0x4898u, 0xbd4704967de648bauL)), reason))
        Unit
    }
    fun onMoveFocusRequested(handler: (windows.web.ui.interop.WebViewControl?, windows.web.ui.interop.WebViewControlMoveFocusRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@WebViewControl.ptr, guidOf(0x133f47c6u, 0x12dcu, 0x4898u, 0xbd4704967de648bauL)), 15, 16, delegate2(guidOf(0x234d40c0u, 0x2c51u, 0x5128u, 0xb919003f1c0a8a26uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.web.ui.interop.WebViewControl(it) }
            val p1 = lent(a1) { windows.web.ui.interop.WebViewControlMoveFocusRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onAcceleratorKeyPressed(handler: (windows.web.ui.interop.WebViewControl?, windows.web.ui.interop.WebViewControlAcceleratorKeyPressedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@WebViewControl.ptr, guidOf(0x133f47c6u, 0x12dcu, 0x4898u, 0xbd4704967de648bauL)), 17, 18, delegate2(guidOf(0xb24e7b5bu, 0xb804u, 0x5346u, 0x97b502e6d9b6cba8uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.web.ui.interop.WebViewControl(it) }
            val p1 = lent(a1) { windows.web.ui.interop.WebViewControlAcceleratorKeyPressedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun addInitializeScript(script: String): Unit = memScoped {
        val h0 = hstringOf(script)
        checkHresult(abiIWebViewControl2_6_32605(query(this@WebViewControl.ptr, guidOf(0x4d3c06f9u, 0xc8dfu, 0x41ccu, 0x8bd52a947b204503uL)), h0))
        Unit
    }
    fun onGotFocus(handler: (windows.web.ui.interop.WebViewControl?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@WebViewControl.ptr, guidOf(0xd13b2e3fu, 0x48eeu, 0x4730u, 0x8243d2ed0c05606auL)), 6, 7, delegate2(guidOf(0x34a6446fu, 0x5467u, 0x5063u, 0xbdc07fb0657510d1uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.web.ui.interop.WebViewControl(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onLostFocus(handler: (windows.web.ui.interop.WebViewControl?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@WebViewControl.ptr, guidOf(0xd13b2e3fu, 0x48eeu, 0x4730u, 0x8243d2ed0c05606auL)), 8, 9, delegate2(guidOf(0x34a6446fu, 0x5467u, 0x5063u, 0xbdc07fb0657510d1uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.web.ui.interop.WebViewControl(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3f921316u, 0xbc70u, 0x4bdau, 0x9136c94370899fabuL)
    }
}

private fun abiIWebViewControlAcceleratorKeyPressedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControlAcceleratorKeyPressedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControlAcceleratorKeyPressedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControlAcceleratorKeyPressedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControlAcceleratorKeyPressedEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControlAcceleratorKeyPressedEventArgs_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class WebViewControlAcceleratorKeyPressedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val eventType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWebViewControlAcceleratorKeyPressedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val virtualKey: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWebViewControlAcceleratorKeyPressedEventArgs_7(ptr, out.ptr))
        out.value
    }
    val keyStatus: windows.ui.core.CorePhysicalKeyStatus get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIWebViewControlAcceleratorKeyPressedEventArgs_8(ptr, out))
        windows.ui.core.CorePhysicalKeyStatus.read(out)
    }
    val routingStage: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWebViewControlAcceleratorKeyPressedEventArgs_9(ptr, out.ptr))
        out.value
    }
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWebViewControlAcceleratorKeyPressedEventArgs_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIWebViewControlAcceleratorKeyPressedEventArgs_11(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x77a2a53eu, 0x7c74u, 0x437du, 0xa2903ac0d8cd5655uL)
    }
}

object WebViewControlAcceleratorKeyRoutingStage {
    const val Tunneling: Int = 0
    const val Bubbling: Int = 1
}

object WebViewControlMoveFocusReason {
    const val Programmatic: Int = 0
    const val Next: Int = 1
    const val Previous: Int = 2
}

private fun abiIWebViewControlMoveFocusRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebViewControlMoveFocusRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val reason: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWebViewControlMoveFocusRequestedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b2a340du, 0x4bd0u, 0x405eu, 0xb7c11e72a492f446uL)
    }
}

private fun abiIWebViewControlProcess_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControlProcess_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControlProcess_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_WebViewControl: CValue<GUID> get() = guidOf(0xac3d28acu, 0x8362u, 0x51c6u, 0xb2cc16f3672758f1uL)

private fun abiIWebViewControlProcess_9(self: COpaquePointer?, a0: Long, a1: Long, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

val IID_IVectorView_WebViewControl: CValue<GUID> get() = guidOf(0x5ecbd5c0u, 0x8282u, 0x5fe1u, 0xad39374cde70e0cduL)

class IVectorView_WebViewControl(ptr: COpaquePointer) : ComVector<windows.web.ui.interop.WebViewControl?>(ptr) {
    override operator fun get(index: UInt): windows.web.ui.interop.WebViewControl? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_32577(ptr, index, out.ptr))
        out.value?.let { windows.web.ui.interop.WebViewControl(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_32578(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5ecbd5c0u, 0x8282u, 0x5fe1u, 0xad39374cde70e0cduL)
    }
}

private fun abiIWebViewControlProcess_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControlProcess_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWebViewControlProcessFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class WebViewControlProcess(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(processOptions: windows.web.ui.interop.WebViewControlProcessOptions?) : this(newWebViewControlProcess0(processOptions))
    constructor() : this(activate("Windows.Web.UI.Interop.WebViewControlProcess"))
    val processId: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIWebViewControlProcess_6(ptr, out.ptr))
        out.value
    }
    val enterpriseId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebViewControlProcess_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val isPrivateNetworkClientServerCapabilityEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWebViewControlProcess_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun createWebViewControlAsync(hostWindowHandle: Long, bounds: windows.foundation.Rect): windows.web.ui.interop.WebViewControl? {
        val operation = memScoped {
            val s1 = allocArray<LongVar>(2)
            bounds.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWebViewControlProcess_9(ptr, hostWindowHandle, byValue(s1, 16L), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xd61963d6u, 0x806du, 0x50a8u, 0xa81c75d9356ad5d7uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.web.ui.interop.WebViewControl(it) }
            }
        }
    }
    fun getWebViewControls(): windows.web.ui.interop.IVectorView_WebViewControl? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebViewControlProcess_10(ptr, out.ptr))
        out.value?.let { windows.web.ui.interop.IVectorView_WebViewControl(it) }
    }
    fun terminate(): Unit = memScoped {
        checkHresult(abiIWebViewControlProcess_11(ptr))
        Unit
    }
    fun onProcessExited(handler: (windows.web.ui.interop.WebViewControlProcess?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0xc4182f4u, 0xcc4cu, 0x55f3u, 0xb421d4e749eb80a1uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.web.ui.interop.WebViewControlProcess(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c723ecu, 0x98d6u, 0x424au, 0xb63ec6136c36a0f2uL)
    }
}

private fun newWebViewControlProcess0(processOptions: windows.web.ui.interop.WebViewControlProcessOptions?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWebViewControlProcessFactory_6(factory("Windows.Web.UI.Interop.WebViewControlProcess", guidOf(0x47b65cf9u, 0xa2d2u, 0x453cu, 0xb097f6779d4b8e02uL)), processOptions?.ptr, out.ptr))
    out.value!!
}

object WebViewControlProcessCapabilityState {
    const val Default: Int = 0
    const val Disabled: Int = 1
    const val Enabled: Int = 2
}

private fun abiIWebViewControlProcessOptions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControlProcessOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControlProcessOptions_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControlProcessOptions_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class WebViewControlProcessOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Web.UI.Interop.WebViewControlProcessOptions"))
    var enterpriseId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebViewControlProcessOptions_7(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIWebViewControlProcessOptions_6(ptr, h0))
        }
    var privateNetworkClientServerCapability: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWebViewControlProcessOptions_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIWebViewControlProcessOptions_8(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1cca72a7u, 0x3bd6u, 0x4826u, 0x82616c8189505d89uL)
    }
}

