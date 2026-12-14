@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.webui

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIActivatedDeferral_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class ActivatedDeferral(ptr: COpaquePointer) : Inspectable(ptr) {
    fun complete(): Unit = memScoped {
        checkHresult(abiIActivatedDeferral_6(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc3bd1978u, 0xa431u, 0x49d8u, 0xa76a395a4e03dcf3uL)
    }
}

private fun abiIActivatedOperation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ActivatedOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getDeferral(): windows.ui.webui.ActivatedDeferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedOperation_6(ptr, out.ptr))
        out.value?.let { windows.ui.webui.ActivatedDeferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb6a0b4bcu, 0xc6cau, 0x42fdu, 0x981871904e45fed7uL)
    }
}

private fun abiIBackgroundActivatedEventArgs_6_23632(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BackgroundActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val taskInstance: windows.applicationmodel.background.IBackgroundTaskInstance? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundActivatedEventArgs_6_23632(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.background.IBackgroundTaskInstance(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xab14bee0u, 0xe760u, 0x440eu, 0xa91c44796de3a92duL)
    }
}

private fun abiIEnteredBackgroundEventArgs_6_23633(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EnteredBackgroundEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEnteredBackgroundEventArgs_6_23633(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf722dcc2u, 0x9827u, 0x403du, 0xaaedecca9ac17398uL)
    }
}

private fun abiIHtmlPrintDocumentSource_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHtmlPrintDocumentSource_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIHtmlPrintDocumentSource_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHtmlPrintDocumentSource_9(self: COpaquePointer?, a0: Float): Int = method(self, 9).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIHtmlPrintDocumentSource_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHtmlPrintDocumentSource_11(self: COpaquePointer?, a0: Float): Int = method(self, 11).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIHtmlPrintDocumentSource_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHtmlPrintDocumentSource_13(self: COpaquePointer?, a0: Float): Int = method(self, 13).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIHtmlPrintDocumentSource_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHtmlPrintDocumentSource_15(self: COpaquePointer?, a0: Float): Int = method(self, 15).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIHtmlPrintDocumentSource_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHtmlPrintDocumentSource_17(self: COpaquePointer?, a0: UByte): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIHtmlPrintDocumentSource_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHtmlPrintDocumentSource_19(self: COpaquePointer?, a0: UByte): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIHtmlPrintDocumentSource_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHtmlPrintDocumentSource_21(self: COpaquePointer?, a0: Float): Int = method(self, 21).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIHtmlPrintDocumentSource_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHtmlPrintDocumentSource_23(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIClosable_6_23652(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class HtmlPrintDocumentSource(ptr: COpaquePointer) : Inspectable(ptr) {
    var content: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHtmlPrintDocumentSource_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIHtmlPrintDocumentSource_7(ptr, value))
        }
    var leftMargin: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIHtmlPrintDocumentSource_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIHtmlPrintDocumentSource_9(ptr, value))
        }
    var topMargin: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIHtmlPrintDocumentSource_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIHtmlPrintDocumentSource_11(ptr, value))
        }
    var rightMargin: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIHtmlPrintDocumentSource_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIHtmlPrintDocumentSource_13(ptr, value))
        }
    var bottomMargin: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIHtmlPrintDocumentSource_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIHtmlPrintDocumentSource_15(ptr, value))
        }
    var enableHeaderFooter: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHtmlPrintDocumentSource_16(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIHtmlPrintDocumentSource_17(ptr, (if (value) 1 else 0).toUByte()))
        }
    var shrinkToFit: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHtmlPrintDocumentSource_18(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIHtmlPrintDocumentSource_19(ptr, (if (value) 1 else 0).toUByte()))
        }
    var percentScale: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIHtmlPrintDocumentSource_20(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIHtmlPrintDocumentSource_21(ptr, value))
        }
    val pageRange: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHtmlPrintDocumentSource_22(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun trySetPageRange(strPageRange: String): Boolean = memScoped {
        val h0 = hstringOf(strPageRange)
        val out = alloc<UByteVar>()
        checkHresult(abiIHtmlPrintDocumentSource_23(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_23652(query(this@HtmlPrintDocumentSource.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcea6469au, 0xe05u, 0x467au, 0xabc936ec1d4cdcb6uL)
    }
}

private fun abiIActivatedEventArgsDeferral_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IActivatedEventArgsDeferral(ptr: COpaquePointer) : Inspectable(ptr) {
    val activatedOperation: windows.ui.webui.ActivatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsDeferral_6(ptr, out.ptr))
        out.value?.let { windows.ui.webui.ActivatedOperation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xca6d5f74u, 0x63c2u, 0x44a6u, 0xb97bd9a03c20bc9buL)
    }
}

private fun abiIWebUIBackgroundTaskInstance_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebUIBackgroundTaskInstance_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class IWebUIBackgroundTaskInstance(ptr: COpaquePointer) : Inspectable(ptr) {
    var succeeded: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWebUIBackgroundTaskInstance_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIWebUIBackgroundTaskInstance_7(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x23f12c25u, 0xe2f7u, 0x4741u, 0xbc9c394595de24dcuL)
    }
}

private fun abiIWebUINavigatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IWebUINavigatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val navigatedOperation: windows.ui.webui.WebUINavigatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebUINavigatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.webui.WebUINavigatedOperation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa75841b8u, 0x2499u, 0x4030u, 0xa69d15d2d9cfe524uL)
    }
}

private fun abiILeavingBackgroundEventArgs_6_23657(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LeavingBackgroundEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILeavingBackgroundEventArgs_6_23657(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x39c6ec9au, 0xae6eu, 0x46f9u, 0xa07acfc23f88733euL)
    }
}

private fun abiINewWebUIViewCreatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINewWebUIViewCreatedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINewWebUIViewCreatedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINewWebUIViewCreatedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class NewWebUIViewCreatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val webUIView: windows.ui.webui.WebUIView? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINewWebUIViewCreatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.webui.WebUIView(it) }
    }
    val activatedEventArgs: windows.applicationmodel.activation.IActivatedEventArgs? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINewWebUIViewCreatedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.activation.IActivatedEventArgs(it) }
    }
    val hasPendingNavigate: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiINewWebUIViewCreatedEventArgs_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINewWebUIViewCreatedEventArgs_9(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe8e1b216u, 0xbe2bu, 0x4c9eu, 0x85e7083143ec4be7uL)
    }
}

object PrintContent {
    const val AllPages: Int = 0
    const val CurrentPage: Int = 1
    const val CustomPageRange: Int = 2
    const val CurrentSelection: Int = 3
}

private fun abiISuspendingDeferral_6_23662(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class SuspendingDeferral(ptr: COpaquePointer) : Inspectable(ptr) {
    fun complete(): Unit = memScoped {
        checkHresult(abiISuspendingDeferral_6_23662(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x59140509u, 0x8bc9u, 0x4eb4u, 0xb636dabdc4f46f66uL)
    }
}

private fun abiISuspendingEventArgs_6_23663(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SuspendingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val suspendingOperation: windows.applicationmodel.SuspendingOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISuspendingEventArgs_6_23663(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.SuspendingOperation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96061c05u, 0x2dbau, 0x4d08u, 0xb0bd2b30a131c6aauL)
    }
}

private fun abiISuspendingOperation_6_23664(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISuspendingOperation_7_23665(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SuspendingOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getDeferral(): windows.applicationmodel.SuspendingDeferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISuspendingOperation_6_23664(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.SuspendingDeferral(it) }
    }
    val deadline: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISuspendingOperation_7_23665(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9da4ca41u, 0x20e1u, 0x4e9bu, 0x9f65a9f435340c3auL)
    }
}

private fun abiIWebUIActivationStatics2_10(self: COpaquePointer?, a0: UByte): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

val IID_IAsyncOperation_AppRestartFailureReason: CValue<GUID> get() = guidOf(0x938905du, 0x54c0u, 0x572fu, 0x84514bfd2b52eddauL)

private fun abiIWebUIActivationStatics3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWebUIActivationStatics3_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class WebUIApplication(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun onLeavingBackground(handler: (Inspectable?, windows.applicationmodel.ILeavingBackgroundEventArgs?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.UI.WebUI.WebUIApplication", guidOf(0xc8e88696u, 0x4d78u, 0x4aa4u, 0x8f062a9eadc6c40auL)), 6, 7, delegate2(guidOf(0xb4ccd9u, 0x7a9cu, 0x4b6bu, 0x9ac413474f268bc4uL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { windows.applicationmodel.ILeavingBackgroundEventArgs(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun onEnteredBackground(handler: (Inspectable?, windows.applicationmodel.IEnteredBackgroundEventArgs?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.UI.WebUI.WebUIApplication", guidOf(0xc8e88696u, 0x4d78u, 0x4aa4u, 0x8f062a9eadc6c40auL)), 8, 9, delegate2(guidOf(0x2b09a173u, 0xb68eu, 0x4defu, 0x88c18de84e5aab2fuL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { windows.applicationmodel.IEnteredBackgroundEventArgs(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun enablePrelaunch(value0: Boolean): Unit = memScoped {
            checkHresult(abiIWebUIActivationStatics2_10(factory("Windows.UI.WebUI.WebUIApplication", guidOf(0xc8e88696u, 0x4d78u, 0x4aa4u, 0x8f062a9eadc6c40auL)), (if (value0) 1 else 0).toUByte()))
            Unit
        }
    
        fun onActivated(handler: (Inspectable?, windows.applicationmodel.activation.IActivatedEventArgs?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.UI.WebUI.WebUIApplication", guidOf(0x351b86bdu, 0x43b3u, 0x482bu, 0x85db35d87b517ad9uL)), 6, 7, delegate2(guidOf(0x50f1e730u, 0xc5d1u, 0x4b6bu, 0x9adb8a11756be29cuL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { windows.applicationmodel.activation.IActivatedEventArgs(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun onSuspending(handler: (Inspectable?, windows.applicationmodel.ISuspendingEventArgs?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.UI.WebUI.WebUIApplication", guidOf(0x351b86bdu, 0x43b3u, 0x482bu, 0x85db35d87b517ad9uL)), 8, 9, delegate2(guidOf(0x509c429cu, 0x78e2u, 0x4883u, 0xabc88960dcde1b5cuL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { windows.applicationmodel.ISuspendingEventArgs(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun onResuming(handler: (Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.UI.WebUI.WebUIApplication", guidOf(0x351b86bdu, 0x43b3u, 0x482bu, 0x85db35d87b517ad9uL)), 10, 11, delegate1(guidOf(0x26599ba9u, 0xa22du, 0x4806u, 0xa728acadc1d075fauL)) { a0 ->
                val p0 = lent(a0) { Inspectable(it) }
                handler(p0)
                p0?.release()
            })
        }
    
        fun onNavigated(handler: (Inspectable?, windows.ui.webui.IWebUINavigatedEventArgs?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.UI.WebUI.WebUIApplication", guidOf(0x351b86bdu, 0x43b3u, 0x482bu, 0x85db35d87b517ad9uL)), 12, 13, delegate2(guidOf(0x7af46fe6u, 0x40cau, 0x4e49u, 0xa7d6dbdb330cd1a3uL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { windows.ui.webui.IWebUINavigatedEventArgs(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun onNewWebUIViewCreated(handler: (Inspectable?, windows.ui.webui.NewWebUIViewCreatedEventArgs?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.UI.WebUI.WebUIApplication", guidOf(0x5e391429u, 0x183fu, 0x478du, 0x8a2567f80d03935buL)), 6, 7, delegate2(guidOf(0x4b085412u, 0xb382u, 0x5bb4u, 0x8ceda40f247917dduL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { windows.ui.webui.NewWebUIViewCreatedEventArgs(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun onBackgroundActivated(handler: (Inspectable?, windows.applicationmodel.activation.IBackgroundActivatedEventArgs?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.UI.WebUI.WebUIApplication", guidOf(0x5e391429u, 0x183fu, 0x478du, 0x8a2567f80d03935buL)), 8, 9, delegate2(guidOf(0xedb19fbbu, 0x761u, 0x47ccu, 0x9a7724d7072965cauL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { windows.applicationmodel.activation.IBackgroundActivatedEventArgs(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        suspend fun requestRestartAsync(launchArguments: String): Int {
            val operation = memScoped {
                val h0 = hstringOf(launchArguments)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebUIActivationStatics3_6(factory("Windows.UI.WebUI.WebUIApplication", guidOf(0x91abb686u, 0x1af5u, 0x4445u, 0xb49f9459f40fc8deuL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xdcec478au, 0x9f27u, 0x5c5du, 0xafdbc91aee4f1f02uL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
        suspend fun requestRestartForUserAsync(user: windows.system.User?, launchArguments: String): Int {
            val operation = memScoped {
                val h1 = hstringOf(launchArguments)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebUIActivationStatics3_7(factory("Windows.UI.WebUI.WebUIApplication", guidOf(0x91abb686u, 0x1af5u, 0x4445u, 0xb49f9459f40fc8deuL)), user?.ptr, h1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xdcec478au, 0x9f27u, 0x5c5du, 0xafdbc91aee4f1f02uL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
    }
}

private fun abiIAppointmentsProviderAddAppointmentActivatedEventArgs_6_23669(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentsProviderActivatedEventArgs_6_23670(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivatedEventArgs_6_23671(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivatedEventArgs_7_23672(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivatedEventArgs_8_23673(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivatedEventArgsWithUser_6_23674(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebUIAppointmentsProviderAddAppointmentActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val addAppointmentOperation: windows.applicationmodel.appointments.appointmentsprovider.AddAppointmentOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentsProviderAddAppointmentActivatedEventArgs_6_23669(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.appointmentsprovider.AddAppointmentOperation(it) }
    }
    val verb: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentsProviderActivatedEventArgs_6_23670(query(this@WebUIAppointmentsProviderAddAppointmentActivatedEventArgs.ptr, guidOf(0x3364c405u, 0x933cu, 0x4e7du, 0xa034500fb8dcd9f3uL)), out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_23671(query(this@WebUIAppointmentsProviderAddAppointmentActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_23672(query(this@WebUIAppointmentsProviderAddAppointmentActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_23673(query(this@WebUIAppointmentsProviderAddAppointmentActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val activatedOperation: windows.ui.webui.ActivatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsDeferral_6(query(this@WebUIAppointmentsProviderAddAppointmentActivatedEventArgs.ptr, guidOf(0xca6d5f74u, 0x63c2u, 0x44a6u, 0xb97bd9a03c20bc9buL)), out.ptr))
        out.value?.let { windows.ui.webui.ActivatedOperation(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6_23674(query(this@WebUIAppointmentsProviderAddAppointmentActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa2861367u, 0xcee5u, 0x4e4du, 0x9ed741c34ec18b02uL)
    }
}

private fun abiIAppointmentsProviderRemoveAppointmentActivatedEventArgs_6_23675(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebUIAppointmentsProviderRemoveAppointmentActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val removeAppointmentOperation: windows.applicationmodel.appointments.appointmentsprovider.RemoveAppointmentOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentsProviderRemoveAppointmentActivatedEventArgs_6_23675(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.appointmentsprovider.RemoveAppointmentOperation(it) }
    }
    val verb: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentsProviderActivatedEventArgs_6_23670(query(this@WebUIAppointmentsProviderRemoveAppointmentActivatedEventArgs.ptr, guidOf(0x3364c405u, 0x933cu, 0x4e7du, 0xa034500fb8dcd9f3uL)), out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_23671(query(this@WebUIAppointmentsProviderRemoveAppointmentActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_23672(query(this@WebUIAppointmentsProviderRemoveAppointmentActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_23673(query(this@WebUIAppointmentsProviderRemoveAppointmentActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val activatedOperation: windows.ui.webui.ActivatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsDeferral_6(query(this@WebUIAppointmentsProviderRemoveAppointmentActivatedEventArgs.ptr, guidOf(0xca6d5f74u, 0x63c2u, 0x44a6u, 0xb97bd9a03c20bc9buL)), out.ptr))
        out.value?.let { windows.ui.webui.ActivatedOperation(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6_23674(query(this@WebUIAppointmentsProviderRemoveAppointmentActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x751f3ab8u, 0xb8eu, 0x451cu, 0x9f15966e699bac25uL)
    }
}

private fun abiIAppointmentsProviderReplaceAppointmentActivatedEventArgs_6_23676(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebUIAppointmentsProviderReplaceAppointmentActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val replaceAppointmentOperation: windows.applicationmodel.appointments.appointmentsprovider.ReplaceAppointmentOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentsProviderReplaceAppointmentActivatedEventArgs_6_23676(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.appointments.appointmentsprovider.ReplaceAppointmentOperation(it) }
    }
    val verb: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentsProviderActivatedEventArgs_6_23670(query(this@WebUIAppointmentsProviderReplaceAppointmentActivatedEventArgs.ptr, guidOf(0x3364c405u, 0x933cu, 0x4e7du, 0xa034500fb8dcd9f3uL)), out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_23671(query(this@WebUIAppointmentsProviderReplaceAppointmentActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_23672(query(this@WebUIAppointmentsProviderReplaceAppointmentActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_23673(query(this@WebUIAppointmentsProviderReplaceAppointmentActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val activatedOperation: windows.ui.webui.ActivatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsDeferral_6(query(this@WebUIAppointmentsProviderReplaceAppointmentActivatedEventArgs.ptr, guidOf(0xca6d5f74u, 0x63c2u, 0x44a6u, 0xb97bd9a03c20bc9buL)), out.ptr))
        out.value?.let { windows.ui.webui.ActivatedOperation(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6_23674(query(this@WebUIAppointmentsProviderReplaceAppointmentActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1551b7d4u, 0xa981u, 0x4067u, 0x8a620524e4ade121uL)
    }
}

val IID_IReference_DateTime: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)

private fun abiIReference_1_6_23677(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_DateTime(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_23677(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)
    }
}

private fun abiIAppointmentsProviderShowAppointmentDetailsActivatedEventArgs_6_23678(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentsProviderShowAppointmentDetailsActivatedEventArgs_7_23679(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentsProviderShowAppointmentDetailsActivatedEventArgs_8_23680(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebUIAppointmentsProviderShowAppointmentDetailsActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val instanceStartDate: windows.ui.webui.IReference_DateTime? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentsProviderShowAppointmentDetailsActivatedEventArgs_6_23678(ptr, out.ptr))
        out.value?.let { windows.ui.webui.IReference_DateTime(it) }
    }
    val localId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentsProviderShowAppointmentDetailsActivatedEventArgs_7_23679(ptr, out.ptr))
        takeHstring(out.value)
    }
    val roamingId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentsProviderShowAppointmentDetailsActivatedEventArgs_8_23680(ptr, out.ptr))
        takeHstring(out.value)
    }
    val verb: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentsProviderActivatedEventArgs_6_23670(query(this@WebUIAppointmentsProviderShowAppointmentDetailsActivatedEventArgs.ptr, guidOf(0x3364c405u, 0x933cu, 0x4e7du, 0xa034500fb8dcd9f3uL)), out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_23671(query(this@WebUIAppointmentsProviderShowAppointmentDetailsActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_23672(query(this@WebUIAppointmentsProviderShowAppointmentDetailsActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_23673(query(this@WebUIAppointmentsProviderShowAppointmentDetailsActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val activatedOperation: windows.ui.webui.ActivatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsDeferral_6(query(this@WebUIAppointmentsProviderShowAppointmentDetailsActivatedEventArgs.ptr, guidOf(0xca6d5f74u, 0x63c2u, 0x44a6u, 0xb97bd9a03c20bc9buL)), out.ptr))
        out.value?.let { windows.ui.webui.ActivatedOperation(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6_23674(query(this@WebUIAppointmentsProviderShowAppointmentDetailsActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3958f065u, 0x9841u, 0x4ca5u, 0x999b885198b9ef2auL)
    }
}

private fun abiIAppointmentsProviderShowTimeFrameActivatedEventArgs_6_23681(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppointmentsProviderShowTimeFrameActivatedEventArgs_7_23682(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebUIAppointmentsProviderShowTimeFrameActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val timeToShow: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAppointmentsProviderShowTimeFrameActivatedEventArgs_6_23681(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val duration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAppointmentsProviderShowTimeFrameActivatedEventArgs_7_23682(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val verb: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppointmentsProviderActivatedEventArgs_6_23670(query(this@WebUIAppointmentsProviderShowTimeFrameActivatedEventArgs.ptr, guidOf(0x3364c405u, 0x933cu, 0x4e7du, 0xa034500fb8dcd9f3uL)), out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_23671(query(this@WebUIAppointmentsProviderShowTimeFrameActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_23672(query(this@WebUIAppointmentsProviderShowTimeFrameActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_23673(query(this@WebUIAppointmentsProviderShowTimeFrameActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val activatedOperation: windows.ui.webui.ActivatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsDeferral_6(query(this@WebUIAppointmentsProviderShowTimeFrameActivatedEventArgs.ptr, guidOf(0xca6d5f74u, 0x63c2u, 0x44a6u, 0xb97bd9a03c20bc9buL)), out.ptr))
        out.value?.let { windows.ui.webui.ActivatedOperation(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6_23674(query(this@WebUIAppointmentsProviderShowTimeFrameActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9baeaba6u, 0xe0bu, 0x49aau, 0xbabc12b1dc774986uL)
    }
}

private fun abiIWebUIBackgroundTaskInstanceStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebUIBackgroundTaskInstance(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val current: windows.ui.webui.IWebUIBackgroundTaskInstance? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWebUIBackgroundTaskInstanceStatics_6(factory("Windows.UI.WebUI.WebUIBackgroundTaskInstance", guidOf(0x9c7a5291u, 0x19aeu, 0x4ca3u, 0xb94bfe4ec744a740uL)), out.ptr))
            out.value?.let { windows.ui.webui.IWebUIBackgroundTaskInstance(it) }
        }
    
    }
}

private fun abiIBackgroundTaskInstance_7_23684(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTaskInstance_8_23685(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTaskInstance_9_23686(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBackgroundTaskInstance_10_23687(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTaskInstance_13_23688(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTaskInstance_14_23689(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebUIBackgroundTaskInstanceRuntimeClass(ptr: COpaquePointer) : Inspectable(ptr) {
    var succeeded: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWebUIBackgroundTaskInstance_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIWebUIBackgroundTaskInstance_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    val task: windows.applicationmodel.background.BackgroundTaskRegistration? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTaskInstance_7_23684(query(this@WebUIBackgroundTaskInstanceRuntimeClass.ptr, guidOf(0x865bda7au, 0x21d8u, 0x4573u, 0x8f32928a1b0641f6uL)), out.ptr))
        out.value?.let { windows.applicationmodel.background.BackgroundTaskRegistration(it) }
    }
    var progress: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIBackgroundTaskInstance_8_23685(query(this@WebUIBackgroundTaskInstanceRuntimeClass.ptr, guidOf(0x865bda7au, 0x21d8u, 0x4573u, 0x8f32928a1b0641f6uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBackgroundTaskInstance_9_23686(query(this@WebUIBackgroundTaskInstanceRuntimeClass.ptr, guidOf(0x865bda7au, 0x21d8u, 0x4573u, 0x8f32928a1b0641f6uL)), value))
        }
    val triggerDetails: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTaskInstance_10_23687(query(this@WebUIBackgroundTaskInstanceRuntimeClass.ptr, guidOf(0x865bda7au, 0x21d8u, 0x4573u, 0x8f32928a1b0641f6uL)), out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun onCanceled(handler: (windows.applicationmodel.background.IBackgroundTaskInstance?, Int) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@WebUIBackgroundTaskInstanceRuntimeClass.ptr, guidOf(0x865bda7au, 0x21d8u, 0x4573u, 0x8f32928a1b0641f6uL)), 11, 12, delegate2(guidOf(0xa6c4bac0u, 0x51f8u, 0x4c57u, 0xac3f156dd1680c4fuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.background.IBackgroundTaskInstance(it) }
            handler(p0, a1.toInt())
            p0?.release()
        })
    }
    val suspendedCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIBackgroundTaskInstance_13_23688(query(this@WebUIBackgroundTaskInstanceRuntimeClass.ptr, guidOf(0x865bda7au, 0x21d8u, 0x4573u, 0x8f32928a1b0641f6uL)), out.ptr))
        out.value
    }
    fun getDeferral(): windows.applicationmodel.background.BackgroundTaskDeferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTaskInstance_14_23689(query(this@WebUIBackgroundTaskInstanceRuntimeClass.ptr, guidOf(0x865bda7au, 0x21d8u, 0x4573u, 0x8f32928a1b0641f6uL)), out.ptr))
        out.value?.let { windows.applicationmodel.background.BackgroundTaskDeferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x23f12c25u, 0xe2f7u, 0x4741u, 0xbc9c394595de24dcuL)
    }
}

private fun abiIBarcodeScannerPreviewActivatedEventArgs_6_23690(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebUIBarcodeScannerPreviewActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val connectionId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarcodeScannerPreviewActivatedEventArgs_6_23690(ptr, out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_23671(query(this@WebUIBarcodeScannerPreviewActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_23672(query(this@WebUIBarcodeScannerPreviewActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_23673(query(this@WebUIBarcodeScannerPreviewActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6_23674(query(this@WebUIBarcodeScannerPreviewActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }
    val activatedOperation: windows.ui.webui.ActivatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsDeferral_6(query(this@WebUIBarcodeScannerPreviewActivatedEventArgs.ptr, guidOf(0xca6d5f74u, 0x63c2u, 0x44a6u, 0xb97bd9a03c20bc9buL)), out.ptr))
        out.value?.let { windows.ui.webui.ActivatedOperation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6772797cu, 0x99bfu, 0x4349u, 0xaf22e4123560371cuL)
    }
}

private fun abiICachedFileUpdaterActivatedEventArgs_6_23691(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebUICachedFileUpdaterActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val cachedFileUpdaterUI: windows.storage.provider.CachedFileUpdaterUI? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICachedFileUpdaterActivatedEventArgs_6_23691(ptr, out.ptr))
        out.value?.let { windows.storage.provider.CachedFileUpdaterUI(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_23671(query(this@WebUICachedFileUpdaterActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_23672(query(this@WebUICachedFileUpdaterActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_23673(query(this@WebUICachedFileUpdaterActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val activatedOperation: windows.ui.webui.ActivatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsDeferral_6(query(this@WebUICachedFileUpdaterActivatedEventArgs.ptr, guidOf(0xca6d5f74u, 0x63c2u, 0x44a6u, 0xb97bd9a03c20bc9buL)), out.ptr))
        out.value?.let { windows.ui.webui.ActivatedOperation(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6_23674(query(this@WebUICachedFileUpdaterActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd06eb1c7u, 0x3805u, 0x4ecbu, 0xb7576cf15e26fef3uL)
    }
}

private fun abiICameraSettingsActivatedEventArgs_6_23692(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICameraSettingsActivatedEventArgs_7_23693(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebUICameraSettingsActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val videoDeviceController: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICameraSettingsActivatedEventArgs_6_23692(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val videoDeviceExtension: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICameraSettingsActivatedEventArgs_7_23693(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_23671(query(this@WebUICameraSettingsActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_23672(query(this@WebUICameraSettingsActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_23673(query(this@WebUICameraSettingsActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val activatedOperation: windows.ui.webui.ActivatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsDeferral_6(query(this@WebUICameraSettingsActivatedEventArgs.ptr, guidOf(0xca6d5f74u, 0x63c2u, 0x44a6u, 0xb97bd9a03c20bc9buL)), out.ptr))
        out.value?.let { windows.ui.webui.ActivatedOperation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfb67a508u, 0x2dadu, 0x490au, 0x9170dca036eb114buL)
    }
}

private fun abiICommandLineActivatedEventArgs_6_23694(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebUICommandLineActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val operation: windows.applicationmodel.activation.CommandLineActivationOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICommandLineActivatedEventArgs_6_23694(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.activation.CommandLineActivationOperation(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_23671(query(this@WebUICommandLineActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_23672(query(this@WebUICommandLineActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_23673(query(this@WebUICommandLineActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6_23674(query(this@WebUICommandLineActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }
    val activatedOperation: windows.ui.webui.ActivatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsDeferral_6(query(this@WebUICommandLineActivatedEventArgs.ptr, guidOf(0xca6d5f74u, 0x63c2u, 0x44a6u, 0xb97bd9a03c20bc9buL)), out.ptr))
        out.value?.let { windows.ui.webui.ActivatedOperation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4506472cu, 0x6au, 0x48ebu, 0x8afbd07ab25e3366uL)
    }
}

private fun abiIContactCallActivatedEventArgs_6_23695(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactCallActivatedEventArgs_7_23696(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactCallActivatedEventArgs_8_23697(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactActivatedEventArgs_6_23698(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebUIContactCallActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val serviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactCallActivatedEventArgs_6_23695(ptr, out.ptr))
        takeHstring(out.value)
    }
    val serviceUserId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactCallActivatedEventArgs_7_23696(ptr, out.ptr))
        takeHstring(out.value)
    }
    val contact: windows.applicationmodel.contacts.Contact? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactCallActivatedEventArgs_8_23697(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.Contact(it) }
    }
    val verb: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactActivatedEventArgs_6_23698(query(this@WebUIContactCallActivatedEventArgs.ptr, guidOf(0xd627a1c4u, 0xc025u, 0x4c41u, 0x9deff1eafad075e7uL)), out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_23671(query(this@WebUIContactCallActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_23672(query(this@WebUIContactCallActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_23673(query(this@WebUIContactCallActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val activatedOperation: windows.ui.webui.ActivatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsDeferral_6(query(this@WebUIContactCallActivatedEventArgs.ptr, guidOf(0xca6d5f74u, 0x63c2u, 0x44a6u, 0xb97bd9a03c20bc9buL)), out.ptr))
        out.value?.let { windows.ui.webui.ActivatedOperation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc2df14c7u, 0x30ebu, 0x41c6u, 0xb3bc5b1694f9dab3uL)
    }
}

private fun abiIContactMapActivatedEventArgs_6_23699(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactMapActivatedEventArgs_7_23700(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebUIContactMapActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val address: windows.applicationmodel.contacts.ContactAddress? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactMapActivatedEventArgs_6_23699(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactAddress(it) }
    }
    val contact: windows.applicationmodel.contacts.Contact? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactMapActivatedEventArgs_7_23700(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.Contact(it) }
    }
    val verb: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactActivatedEventArgs_6_23698(query(this@WebUIContactMapActivatedEventArgs.ptr, guidOf(0xd627a1c4u, 0xc025u, 0x4c41u, 0x9deff1eafad075e7uL)), out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_23671(query(this@WebUIContactMapActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_23672(query(this@WebUIContactMapActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_23673(query(this@WebUIContactMapActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val activatedOperation: windows.ui.webui.ActivatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsDeferral_6(query(this@WebUIContactMapActivatedEventArgs.ptr, guidOf(0xca6d5f74u, 0x63c2u, 0x44a6u, 0xb97bd9a03c20bc9buL)), out.ptr))
        out.value?.let { windows.ui.webui.ActivatedOperation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb32bf870u, 0xeee7u, 0x4ad2u, 0xaaf1a87effcf00a4uL)
    }
}

private fun abiIContactMessageActivatedEventArgs_6_23701(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactMessageActivatedEventArgs_7_23702(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactMessageActivatedEventArgs_8_23703(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebUIContactMessageActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val serviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactMessageActivatedEventArgs_6_23701(ptr, out.ptr))
        takeHstring(out.value)
    }
    val serviceUserId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactMessageActivatedEventArgs_7_23702(ptr, out.ptr))
        takeHstring(out.value)
    }
    val contact: windows.applicationmodel.contacts.Contact? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactMessageActivatedEventArgs_8_23703(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.Contact(it) }
    }
    val verb: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactActivatedEventArgs_6_23698(query(this@WebUIContactMessageActivatedEventArgs.ptr, guidOf(0xd627a1c4u, 0xc025u, 0x4c41u, 0x9deff1eafad075e7uL)), out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_23671(query(this@WebUIContactMessageActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_23672(query(this@WebUIContactMessageActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_23673(query(this@WebUIContactMessageActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val activatedOperation: windows.ui.webui.ActivatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsDeferral_6(query(this@WebUIContactMessageActivatedEventArgs.ptr, guidOf(0xca6d5f74u, 0x63c2u, 0x44a6u, 0xb97bd9a03c20bc9buL)), out.ptr))
        out.value?.let { windows.ui.webui.ActivatedOperation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xde598db2u, 0xe03u, 0x43b0u, 0xbf56bcc40b3162dfuL)
    }
}

private fun abiIContactPanelActivatedEventArgs_6_23704(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactPanelActivatedEventArgs_7_23705(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebUIContactPanelActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val contactPanel: windows.applicationmodel.contacts.ContactPanel? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactPanelActivatedEventArgs_6_23704(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactPanel(it) }
    }
    val contact: windows.applicationmodel.contacts.Contact? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactPanelActivatedEventArgs_7_23705(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.Contact(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_23671(query(this@WebUIContactPanelActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_23672(query(this@WebUIContactPanelActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_23673(query(this@WebUIContactPanelActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val activatedOperation: windows.ui.webui.ActivatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsDeferral_6(query(this@WebUIContactPanelActivatedEventArgs.ptr, guidOf(0xca6d5f74u, 0x63c2u, 0x44a6u, 0xb97bd9a03c20bc9buL)), out.ptr))
        out.value?.let { windows.ui.webui.ActivatedOperation(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6_23674(query(this@WebUIContactPanelActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x52bb63e4u, 0xd3d4u, 0x4b63u, 0x80514af2082cab80uL)
    }
}

private fun abiIContactPickerActivatedEventArgs_6_23706(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebUIContactPickerActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val contactPickerUI: windows.applicationmodel.contacts.provider.ContactPickerUI? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactPickerActivatedEventArgs_6_23706(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.provider.ContactPickerUI(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_23671(query(this@WebUIContactPickerActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_23672(query(this@WebUIContactPickerActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_23673(query(this@WebUIContactPickerActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val activatedOperation: windows.ui.webui.ActivatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsDeferral_6(query(this@WebUIContactPickerActivatedEventArgs.ptr, guidOf(0xca6d5f74u, 0x63c2u, 0x44a6u, 0xb97bd9a03c20bc9buL)), out.ptr))
        out.value?.let { windows.ui.webui.ActivatedOperation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xce57aae7u, 0x6449u, 0x45a7u, 0x971fd113be7a8936uL)
    }
}

private fun abiIContactPostActivatedEventArgs_6_23707(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactPostActivatedEventArgs_7_23708(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactPostActivatedEventArgs_8_23709(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebUIContactPostActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val serviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactPostActivatedEventArgs_6_23707(ptr, out.ptr))
        takeHstring(out.value)
    }
    val serviceUserId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactPostActivatedEventArgs_7_23708(ptr, out.ptr))
        takeHstring(out.value)
    }
    val contact: windows.applicationmodel.contacts.Contact? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactPostActivatedEventArgs_8_23709(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.Contact(it) }
    }
    val verb: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactActivatedEventArgs_6_23698(query(this@WebUIContactPostActivatedEventArgs.ptr, guidOf(0xd627a1c4u, 0xc025u, 0x4c41u, 0x9deff1eafad075e7uL)), out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_23671(query(this@WebUIContactPostActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_23672(query(this@WebUIContactPostActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_23673(query(this@WebUIContactPostActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val activatedOperation: windows.ui.webui.ActivatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsDeferral_6(query(this@WebUIContactPostActivatedEventArgs.ptr, guidOf(0xca6d5f74u, 0x63c2u, 0x44a6u, 0xb97bd9a03c20bc9buL)), out.ptr))
        out.value?.let { windows.ui.webui.ActivatedOperation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb35a3c67u, 0xf1e7u, 0x4655u, 0xad6e4857588f552fuL)
    }
}

private fun abiIContactVideoCallActivatedEventArgs_6_23710(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactVideoCallActivatedEventArgs_7_23711(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactVideoCallActivatedEventArgs_8_23712(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebUIContactVideoCallActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val serviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactVideoCallActivatedEventArgs_6_23710(ptr, out.ptr))
        takeHstring(out.value)
    }
    val serviceUserId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactVideoCallActivatedEventArgs_7_23711(ptr, out.ptr))
        takeHstring(out.value)
    }
    val contact: windows.applicationmodel.contacts.Contact? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactVideoCallActivatedEventArgs_8_23712(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.Contact(it) }
    }
    val verb: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContactActivatedEventArgs_6_23698(query(this@WebUIContactVideoCallActivatedEventArgs.ptr, guidOf(0xd627a1c4u, 0xc025u, 0x4c41u, 0x9deff1eafad075e7uL)), out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_23671(query(this@WebUIContactVideoCallActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_23672(query(this@WebUIContactVideoCallActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_23673(query(this@WebUIContactVideoCallActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val activatedOperation: windows.ui.webui.ActivatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsDeferral_6(query(this@WebUIContactVideoCallActivatedEventArgs.ptr, guidOf(0xca6d5f74u, 0x63c2u, 0x44a6u, 0xb97bd9a03c20bc9buL)), out.ptr))
        out.value?.let { windows.ui.webui.ActivatedOperation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x61079db8u, 0xe3e7u, 0x4b4fu, 0x858d5c63a96ef684uL)
    }
}

private fun abiIDeviceActivatedEventArgs_6_23713(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceActivatedEventArgs_7_23714(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApplicationViewActivatedEventArgs_6_23715(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebUIDeviceActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceInformationId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeviceActivatedEventArgs_6_23713(ptr, out.ptr))
        takeHstring(out.value)
    }
    val verb: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeviceActivatedEventArgs_7_23714(ptr, out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_23671(query(this@WebUIDeviceActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_23672(query(this@WebUIDeviceActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_23673(query(this@WebUIDeviceActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val currentlyShownApplicationViewId: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIApplicationViewActivatedEventArgs_6_23715(query(this@WebUIDeviceActivatedEventArgs.ptr, guidOf(0x930cef4bu, 0xb829u, 0x40fcu, 0x88f48513e8a64738uL)), out.ptr))
        out.value
    }
    val activatedOperation: windows.ui.webui.ActivatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsDeferral_6(query(this@WebUIDeviceActivatedEventArgs.ptr, guidOf(0xca6d5f74u, 0x63c2u, 0x44a6u, 0xb97bd9a03c20bc9buL)), out.ptr))
        out.value?.let { windows.ui.webui.ActivatedOperation(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6_23674(query(this@WebUIDeviceActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcd50b9a9u, 0xce10u, 0x44d2u, 0x8234c355a073ef33uL)
    }
}

private fun abiIDevicePairingActivatedEventArgs_6_23716(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebUIDevicePairingActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceInformation: windows.devices.enumeration.DeviceInformation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDevicePairingActivatedEventArgs_6_23716(ptr, out.ptr))
        out.value?.let { windows.devices.enumeration.DeviceInformation(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_23671(query(this@WebUIDevicePairingActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_23672(query(this@WebUIDevicePairingActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_23673(query(this@WebUIDevicePairingActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val activatedOperation: windows.ui.webui.ActivatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsDeferral_6(query(this@WebUIDevicePairingActivatedEventArgs.ptr, guidOf(0xca6d5f74u, 0x63c2u, 0x44a6u, 0xb97bd9a03c20bc9buL)), out.ptr))
        out.value?.let { windows.ui.webui.ActivatedOperation(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6_23674(query(this@WebUIDevicePairingActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba0d1e4u, 0xecc6u, 0x4148u, 0x94edf4b37ec05b3euL)
    }
}

private fun abiIDialReceiverActivatedEventArgs_6_23717(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILaunchActivatedEventArgs_6_23718(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILaunchActivatedEventArgs_7_23719(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebUIDialReceiverActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val appName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDialReceiverActivatedEventArgs_6_23717(ptr, out.ptr))
        takeHstring(out.value)
    }
    val arguments: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILaunchActivatedEventArgs_6_23718(query(this@WebUIDialReceiverActivatedEventArgs.ptr, guidOf(0xfbc93e26u, 0xa14au, 0x4b4fu, 0x82b033bed920af52uL)), out.ptr))
        takeHstring(out.value)
    }
    val tileId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILaunchActivatedEventArgs_7_23719(query(this@WebUIDialReceiverActivatedEventArgs.ptr, guidOf(0xfbc93e26u, 0xa14au, 0x4b4fu, 0x82b033bed920af52uL)), out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_23671(query(this@WebUIDialReceiverActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_23672(query(this@WebUIDialReceiverActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_23673(query(this@WebUIDialReceiverActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val currentlyShownApplicationViewId: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIApplicationViewActivatedEventArgs_6_23715(query(this@WebUIDialReceiverActivatedEventArgs.ptr, guidOf(0x930cef4bu, 0xb829u, 0x40fcu, 0x88f48513e8a64738uL)), out.ptr))
        out.value
    }
    val activatedOperation: windows.ui.webui.ActivatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsDeferral_6(query(this@WebUIDialReceiverActivatedEventArgs.ptr, guidOf(0xca6d5f74u, 0x63c2u, 0x44a6u, 0xb97bd9a03c20bc9buL)), out.ptr))
        out.value?.let { windows.ui.webui.ActivatedOperation(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6_23674(query(this@WebUIDialReceiverActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfb777ed7u, 0x85eeu, 0x456eu, 0xa44d85d730e70aeduL)
    }
}

val IID_IVectorView_IStorageItem: CValue<GUID> get() = guidOf(0x85575a41u, 0x6cbu, 0x58d0u, 0xb98a7c8f06e6e9d7uL)

private fun abiIVectorView_1_6_23720(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_23721(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_IStorageItem(ptr: COpaquePointer) : ComVector<windows.storage.IStorageItem?>(ptr) {
    override operator fun get(index: UInt): windows.storage.IStorageItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_23720(ptr, index, out.ptr))
        out.value?.let { windows.storage.IStorageItem(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_23721(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85575a41u, 0x6cbu, 0x58d0u, 0xb98a7c8f06e6e9d7uL)
    }
}

private fun abiIFileActivatedEventArgs_6_23722(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileActivatedEventArgs_7_23723(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileActivatedEventArgsWithNeighboringFiles_6_23724(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebUIFileActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val files: windows.ui.webui.IVectorView_IStorageItem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileActivatedEventArgs_6_23722(ptr, out.ptr))
        out.value?.let { windows.ui.webui.IVectorView_IStorageItem(it) }
    }
    val verb: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileActivatedEventArgs_7_23723(ptr, out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_23671(query(this@WebUIFileActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_23672(query(this@WebUIFileActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_23673(query(this@WebUIFileActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val currentlyShownApplicationViewId: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIApplicationViewActivatedEventArgs_6_23715(query(this@WebUIFileActivatedEventArgs.ptr, guidOf(0x930cef4bu, 0xb829u, 0x40fcu, 0x88f48513e8a64738uL)), out.ptr))
        out.value
    }
    val activatedOperation: windows.ui.webui.ActivatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsDeferral_6(query(this@WebUIFileActivatedEventArgs.ptr, guidOf(0xca6d5f74u, 0x63c2u, 0x44a6u, 0xb97bd9a03c20bc9buL)), out.ptr))
        out.value?.let { windows.ui.webui.ActivatedOperation(it) }
    }
    val neighboringFilesQuery: windows.storage.search.StorageFileQueryResult? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileActivatedEventArgsWithNeighboringFiles_6_23724(query(this@WebUIFileActivatedEventArgs.ptr, guidOf(0x433ba1a4u, 0xe1e2u, 0x48fdu, 0xb7fcb5d6eee65033uL)), out.ptr))
        out.value?.let { windows.storage.search.StorageFileQueryResult(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6_23674(query(this@WebUIFileActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb2afc33u, 0x93b1u, 0x42edu, 0x8b26236dd9c78496uL)
    }
}

private fun abiIFileOpenPickerActivatedEventArgs_6_23725(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileOpenPickerActivatedEventArgs2_6_23726(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebUIFileOpenPickerActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val fileOpenPickerUI: windows.storage.pickers.provider.FileOpenPickerUI? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileOpenPickerActivatedEventArgs_6_23725(ptr, out.ptr))
        out.value?.let { windows.storage.pickers.provider.FileOpenPickerUI(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_23671(query(this@WebUIFileOpenPickerActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_23672(query(this@WebUIFileOpenPickerActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_23673(query(this@WebUIFileOpenPickerActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val callerPackageFamilyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileOpenPickerActivatedEventArgs2_6_23726(query(this@WebUIFileOpenPickerActivatedEventArgs.ptr, guidOf(0x5e731f66u, 0x8d1fu, 0x45fbu, 0xaf1d73205c8fc7a1uL)), out.ptr))
        takeHstring(out.value)
    }
    val activatedOperation: windows.ui.webui.ActivatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsDeferral_6(query(this@WebUIFileOpenPickerActivatedEventArgs.ptr, guidOf(0xca6d5f74u, 0x63c2u, 0x44a6u, 0xb97bd9a03c20bc9buL)), out.ptr))
        out.value?.let { windows.ui.webui.ActivatedOperation(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6_23674(query(this@WebUIFileOpenPickerActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x72827082u, 0x5525u, 0x4bf2u, 0xbc091f5095d4964duL)
    }
}

val IID_IVectorView_StorageFile: CValue<GUID> get() = guidOf(0x80646519u, 0x5e2au, 0x595du, 0xa8cd2a24b4067f1buL)

class IVectorView_StorageFile(ptr: COpaquePointer) : ComVector<windows.storage.StorageFile?>(ptr) {
    override operator fun get(index: UInt): windows.storage.StorageFile? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_23720(ptr, index, out.ptr))
        out.value?.let { windows.storage.StorageFile(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_23721(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80646519u, 0x5e2au, 0x595du, 0xa8cd2a24b4067f1buL)
    }
}

private fun abiIFileOpenPickerContinuationEventArgs_6_23727(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContinuationActivatedEventArgs_6_23728(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebUIFileOpenPickerContinuationEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val files: windows.ui.webui.IVectorView_StorageFile? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileOpenPickerContinuationEventArgs_6_23727(ptr, out.ptr))
        out.value?.let { windows.ui.webui.IVectorView_StorageFile(it) }
    }
    val continuationData: windows.foundation.collections.ValueSet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContinuationActivatedEventArgs_6_23728(query(this@WebUIFileOpenPickerContinuationEventArgs.ptr, guidOf(0xe58106b5u, 0x155fu, 0x4a94u, 0xa742c7e08f4e188cuL)), out.ptr))
        out.value?.let { windows.foundation.collections.ValueSet(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_23671(query(this@WebUIFileOpenPickerContinuationEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_23672(query(this@WebUIFileOpenPickerContinuationEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_23673(query(this@WebUIFileOpenPickerContinuationEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val activatedOperation: windows.ui.webui.ActivatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsDeferral_6(query(this@WebUIFileOpenPickerContinuationEventArgs.ptr, guidOf(0xca6d5f74u, 0x63c2u, 0x44a6u, 0xb97bd9a03c20bc9buL)), out.ptr))
        out.value?.let { windows.ui.webui.ActivatedOperation(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6_23674(query(this@WebUIFileOpenPickerContinuationEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf0fa3f3au, 0xd4e8u, 0x4ad3u, 0x9c342308f32fcec9uL)
    }
}

private fun abiIFileSavePickerActivatedEventArgs_6_23729(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSavePickerActivatedEventArgs2_6_23730(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSavePickerActivatedEventArgs2_7_23731(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebUIFileSavePickerActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val fileSavePickerUI: windows.storage.pickers.provider.FileSavePickerUI? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileSavePickerActivatedEventArgs_6_23729(ptr, out.ptr))
        out.value?.let { windows.storage.pickers.provider.FileSavePickerUI(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_23671(query(this@WebUIFileSavePickerActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_23672(query(this@WebUIFileSavePickerActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_23673(query(this@WebUIFileSavePickerActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val callerPackageFamilyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileSavePickerActivatedEventArgs2_6_23730(query(this@WebUIFileSavePickerActivatedEventArgs.ptr, guidOf(0x6b73fe13u, 0x2cf2u, 0x4d48u, 0x8cbcaf67d23f1ce7uL)), out.ptr))
        takeHstring(out.value)
    }
    val enterpriseId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileSavePickerActivatedEventArgs2_7_23731(query(this@WebUIFileSavePickerActivatedEventArgs.ptr, guidOf(0x6b73fe13u, 0x2cf2u, 0x4d48u, 0x8cbcaf67d23f1ce7uL)), out.ptr))
        takeHstring(out.value)
    }
    val activatedOperation: windows.ui.webui.ActivatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsDeferral_6(query(this@WebUIFileSavePickerActivatedEventArgs.ptr, guidOf(0xca6d5f74u, 0x63c2u, 0x44a6u, 0xb97bd9a03c20bc9buL)), out.ptr))
        out.value?.let { windows.ui.webui.ActivatedOperation(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6_23674(query(this@WebUIFileSavePickerActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x81c19cf1u, 0x74e6u, 0x4387u, 0x82ebbb8fd64b4346uL)
    }
}

private fun abiIFileSavePickerContinuationEventArgs_6_23732(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebUIFileSavePickerContinuationEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val file: windows.storage.StorageFile? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileSavePickerContinuationEventArgs_6_23732(ptr, out.ptr))
        out.value?.let { windows.storage.StorageFile(it) }
    }
    val continuationData: windows.foundation.collections.ValueSet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContinuationActivatedEventArgs_6_23728(query(this@WebUIFileSavePickerContinuationEventArgs.ptr, guidOf(0xe58106b5u, 0x155fu, 0x4a94u, 0xa742c7e08f4e188cuL)), out.ptr))
        out.value?.let { windows.foundation.collections.ValueSet(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_23671(query(this@WebUIFileSavePickerContinuationEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_23672(query(this@WebUIFileSavePickerContinuationEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_23673(query(this@WebUIFileSavePickerContinuationEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val activatedOperation: windows.ui.webui.ActivatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsDeferral_6(query(this@WebUIFileSavePickerContinuationEventArgs.ptr, guidOf(0xca6d5f74u, 0x63c2u, 0x44a6u, 0xb97bd9a03c20bc9buL)), out.ptr))
        out.value?.let { windows.ui.webui.ActivatedOperation(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6_23674(query(this@WebUIFileSavePickerContinuationEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c846fe1u, 0x3badu, 0x4f33u, 0x8c8be46fae824b4buL)
    }
}

private fun abiIFolderPickerContinuationEventArgs_6_23733(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebUIFolderPickerContinuationEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val folder: windows.storage.StorageFolder? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFolderPickerContinuationEventArgs_6_23733(ptr, out.ptr))
        out.value?.let { windows.storage.StorageFolder(it) }
    }
    val continuationData: windows.foundation.collections.ValueSet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContinuationActivatedEventArgs_6_23728(query(this@WebUIFolderPickerContinuationEventArgs.ptr, guidOf(0xe58106b5u, 0x155fu, 0x4a94u, 0xa742c7e08f4e188cuL)), out.ptr))
        out.value?.let { windows.foundation.collections.ValueSet(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_23671(query(this@WebUIFolderPickerContinuationEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_23672(query(this@WebUIFolderPickerContinuationEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_23673(query(this@WebUIFolderPickerContinuationEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val activatedOperation: windows.ui.webui.ActivatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsDeferral_6(query(this@WebUIFolderPickerContinuationEventArgs.ptr, guidOf(0xca6d5f74u, 0x63c2u, 0x44a6u, 0xb97bd9a03c20bc9buL)), out.ptr))
        out.value?.let { windows.ui.webui.ActivatedOperation(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6_23674(query(this@WebUIFolderPickerContinuationEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51882366u, 0x9f4bu, 0x498fu, 0xbeb042684f6e1c29uL)
    }
}

private fun abiIPrelaunchActivatedEventArgs_6_23734(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILaunchActivatedEventArgs2_6_23735(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebUILaunchActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val arguments: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILaunchActivatedEventArgs_6_23718(ptr, out.ptr))
        takeHstring(out.value)
    }
    val tileId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILaunchActivatedEventArgs_7_23719(ptr, out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_23671(query(this@WebUILaunchActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_23672(query(this@WebUILaunchActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_23673(query(this@WebUILaunchActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val prelaunchActivated: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPrelaunchActivatedEventArgs_6_23734(query(this@WebUILaunchActivatedEventArgs.ptr, guidOf(0xc44717bu, 0x19f7u, 0x48d6u, 0xb046cf22826eaa74uL)), out.ptr))
        out.value.toInt() != 0
    }
    val currentlyShownApplicationViewId: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIApplicationViewActivatedEventArgs_6_23715(query(this@WebUILaunchActivatedEventArgs.ptr, guidOf(0x930cef4bu, 0xb829u, 0x40fcu, 0x88f48513e8a64738uL)), out.ptr))
        out.value
    }
    val activatedOperation: windows.ui.webui.ActivatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsDeferral_6(query(this@WebUILaunchActivatedEventArgs.ptr, guidOf(0xca6d5f74u, 0x63c2u, 0x44a6u, 0xb97bd9a03c20bc9buL)), out.ptr))
        out.value?.let { windows.ui.webui.ActivatedOperation(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6_23674(query(this@WebUILaunchActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }
    val tileActivatedInfo: windows.applicationmodel.activation.TileActivatedInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILaunchActivatedEventArgs2_6_23735(query(this@WebUILaunchActivatedEventArgs.ptr, guidOf(0xfd37ebcu, 0x9dc9u, 0x46b5u, 0x9acebd95d4565345uL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.TileActivatedInfo(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfbc93e26u, 0xa14au, 0x4b4fu, 0x82b033bed920af52uL)
    }
}

private fun abiILockScreenActivatedEventArgs_6_23736(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebUILockScreenActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val info: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILockScreenActivatedEventArgs_6_23736(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_23671(query(this@WebUILockScreenActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_23672(query(this@WebUILockScreenActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_23673(query(this@WebUILockScreenActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val currentlyShownApplicationViewId: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIApplicationViewActivatedEventArgs_6_23715(query(this@WebUILockScreenActivatedEventArgs.ptr, guidOf(0x930cef4bu, 0xb829u, 0x40fcu, 0x88f48513e8a64738uL)), out.ptr))
        out.value
    }
    val activatedOperation: windows.ui.webui.ActivatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsDeferral_6(query(this@WebUILockScreenActivatedEventArgs.ptr, guidOf(0xca6d5f74u, 0x63c2u, 0x44a6u, 0xb97bd9a03c20bc9buL)), out.ptr))
        out.value?.let { windows.ui.webui.ActivatedOperation(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6_23674(query(this@WebUILockScreenActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3ca77966u, 0x6108u, 0x4a41u, 0x8220ee7d133c8532uL)
    }
}

private fun abiILockScreenCallActivatedEventArgs_6_23737(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebUILockScreenCallActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val callUI: windows.applicationmodel.calls.LockScreenCallUI? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILockScreenCallActivatedEventArgs_6_23737(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.calls.LockScreenCallUI(it) }
    }
    val arguments: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILaunchActivatedEventArgs_6_23718(query(this@WebUILockScreenCallActivatedEventArgs.ptr, guidOf(0xfbc93e26u, 0xa14au, 0x4b4fu, 0x82b033bed920af52uL)), out.ptr))
        takeHstring(out.value)
    }
    val tileId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILaunchActivatedEventArgs_7_23719(query(this@WebUILockScreenCallActivatedEventArgs.ptr, guidOf(0xfbc93e26u, 0xa14au, 0x4b4fu, 0x82b033bed920af52uL)), out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_23671(query(this@WebUILockScreenCallActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_23672(query(this@WebUILockScreenCallActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_23673(query(this@WebUILockScreenCallActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val currentlyShownApplicationViewId: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIApplicationViewActivatedEventArgs_6_23715(query(this@WebUILockScreenCallActivatedEventArgs.ptr, guidOf(0x930cef4bu, 0xb829u, 0x40fcu, 0x88f48513e8a64738uL)), out.ptr))
        out.value
    }
    val activatedOperation: windows.ui.webui.ActivatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsDeferral_6(query(this@WebUILockScreenCallActivatedEventArgs.ptr, guidOf(0xca6d5f74u, 0x63c2u, 0x44a6u, 0xb97bd9a03c20bc9buL)), out.ptr))
        out.value?.let { windows.ui.webui.ActivatedOperation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6f37fbeu, 0xb5f2u, 0x448bu, 0xb13ee328ac1c516auL)
    }
}

class WebUILockScreenComponentActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_23671(ptr, out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_23672(ptr, out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_23673(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val activatedOperation: windows.ui.webui.ActivatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsDeferral_6(query(this@WebUILockScreenComponentActivatedEventArgs.ptr, guidOf(0xca6d5f74u, 0x63c2u, 0x44a6u, 0xb97bd9a03c20bc9buL)), out.ptr))
        out.value?.let { windows.ui.webui.ActivatedOperation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)
    }
}

private fun abiIWebUINavigatedDeferral_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class WebUINavigatedDeferral(ptr: COpaquePointer) : Inspectable(ptr) {
    fun complete(): Unit = memScoped {
        checkHresult(abiIWebUINavigatedDeferral_6(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd804204du, 0x831fu, 0x46e2u, 0xb4323afce211f962uL)
    }
}

class WebUINavigatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val navigatedOperation: windows.ui.webui.WebUINavigatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebUINavigatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.webui.WebUINavigatedOperation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa75841b8u, 0x2499u, 0x4030u, 0xa69d15d2d9cfe524uL)
    }
}

private fun abiIWebUINavigatedOperation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebUINavigatedOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getDeferral(): windows.ui.webui.WebUINavigatedDeferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebUINavigatedOperation_6(ptr, out.ptr))
        out.value?.let { windows.ui.webui.WebUINavigatedDeferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7a965f08u, 0x8182u, 0x4a89u, 0xab678492e8750d4buL)
    }
}

class WebUIPhoneCallActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_23671(query(this@WebUIPhoneCallActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_23672(query(this@WebUIPhoneCallActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_23673(query(this@WebUIPhoneCallActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6_23674(query(this@WebUIPhoneCallActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }
    val activatedOperation: windows.ui.webui.ActivatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsDeferral_6(query(this@WebUIPhoneCallActivatedEventArgs.ptr, guidOf(0xca6d5f74u, 0x63c2u, 0x44a6u, 0xb97bd9a03c20bc9buL)), out.ptr))
        out.value?.let { windows.ui.webui.ActivatedOperation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x54615221u, 0xa3c1u, 0x4cedu, 0xb62f8c60523619aduL)
    }
}

private fun abiIPrint3DWorkflowActivatedEventArgs_6_23740(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebUIPrint3DWorkflowActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val workflow: windows.devices.printers.extensions.Print3DWorkflow? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrint3DWorkflowActivatedEventArgs_6_23740(ptr, out.ptr))
        out.value?.let { windows.devices.printers.extensions.Print3DWorkflow(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_23671(query(this@WebUIPrint3DWorkflowActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_23672(query(this@WebUIPrint3DWorkflowActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_23673(query(this@WebUIPrint3DWorkflowActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val activatedOperation: windows.ui.webui.ActivatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsDeferral_6(query(this@WebUIPrint3DWorkflowActivatedEventArgs.ptr, guidOf(0xca6d5f74u, 0x63c2u, 0x44a6u, 0xb97bd9a03c20bc9buL)), out.ptr))
        out.value?.let { windows.ui.webui.ActivatedOperation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3f57e78bu, 0xf2acu, 0x4619u, 0x8302ef855e1c9b90uL)
    }
}

private fun abiIPrintTaskSettingsActivatedEventArgs_6_23741(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebUIPrintTaskSettingsActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val configuration: windows.devices.printers.extensions.PrintTaskConfiguration? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTaskSettingsActivatedEventArgs_6_23741(ptr, out.ptr))
        out.value?.let { windows.devices.printers.extensions.PrintTaskConfiguration(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_23671(query(this@WebUIPrintTaskSettingsActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_23672(query(this@WebUIPrintTaskSettingsActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_23673(query(this@WebUIPrintTaskSettingsActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val activatedOperation: windows.ui.webui.ActivatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsDeferral_6(query(this@WebUIPrintTaskSettingsActivatedEventArgs.ptr, guidOf(0xca6d5f74u, 0x63c2u, 0x44a6u, 0xb97bd9a03c20bc9buL)), out.ptr))
        out.value?.let { windows.ui.webui.ActivatedOperation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xee30a0c9u, 0xce56u, 0x4865u, 0xba8e8954ac271107uL)
    }
}

class WebUIPrintWorkflowForegroundTaskActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_23671(ptr, out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_23672(ptr, out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_23673(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val activatedOperation: windows.ui.webui.ActivatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsDeferral_6(query(this@WebUIPrintWorkflowForegroundTaskActivatedEventArgs.ptr, guidOf(0xca6d5f74u, 0x63c2u, 0x44a6u, 0xb97bd9a03c20bc9buL)), out.ptr))
        out.value?.let { windows.ui.webui.ActivatedOperation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)
    }
}

private fun abiIProtocolActivatedEventArgs_6_23742(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProtocolActivatedEventArgsWithCallerPackageFamilyNameAndData_6_23743(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProtocolActivatedEventArgsWithCallerPackageFamilyNameAndData_7_23744(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebUIProtocolActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val uri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProtocolActivatedEventArgs_6_23742(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_23671(query(this@WebUIProtocolActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_23672(query(this@WebUIProtocolActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_23673(query(this@WebUIProtocolActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val callerPackageFamilyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProtocolActivatedEventArgsWithCallerPackageFamilyNameAndData_6_23743(query(this@WebUIProtocolActivatedEventArgs.ptr, guidOf(0xd84a0c12u, 0x5c8fu, 0x438cu, 0x83cbc28fcc0b2fdbuL)), out.ptr))
        takeHstring(out.value)
    }
    val data: windows.foundation.collections.ValueSet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProtocolActivatedEventArgsWithCallerPackageFamilyNameAndData_7_23744(query(this@WebUIProtocolActivatedEventArgs.ptr, guidOf(0xd84a0c12u, 0x5c8fu, 0x438cu, 0x83cbc28fcc0b2fdbuL)), out.ptr))
        out.value?.let { windows.foundation.collections.ValueSet(it) }
    }
    val currentlyShownApplicationViewId: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIApplicationViewActivatedEventArgs_6_23715(query(this@WebUIProtocolActivatedEventArgs.ptr, guidOf(0x930cef4bu, 0xb829u, 0x40fcu, 0x88f48513e8a64738uL)), out.ptr))
        out.value
    }
    val activatedOperation: windows.ui.webui.ActivatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsDeferral_6(query(this@WebUIProtocolActivatedEventArgs.ptr, guidOf(0xca6d5f74u, 0x63c2u, 0x44a6u, 0xb97bd9a03c20bc9buL)), out.ptr))
        out.value?.let { windows.ui.webui.ActivatedOperation(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6_23674(query(this@WebUIProtocolActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6095f4ddu, 0xb7c0u, 0x46abu, 0x81fed90f36d00d24uL)
    }
}

private fun abiIProtocolForResultsActivatedEventArgs_6_23745(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebUIProtocolForResultsActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val protocolForResultsOperation: windows.system.ProtocolForResultsOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProtocolForResultsActivatedEventArgs_6_23745(ptr, out.ptr))
        out.value?.let { windows.system.ProtocolForResultsOperation(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_23671(query(this@WebUIProtocolForResultsActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_23672(query(this@WebUIProtocolForResultsActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_23673(query(this@WebUIProtocolForResultsActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val uri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProtocolActivatedEventArgs_6_23742(query(this@WebUIProtocolForResultsActivatedEventArgs.ptr, guidOf(0x6095f4ddu, 0xb7c0u, 0x46abu, 0x81fed90f36d00d24uL)), out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val callerPackageFamilyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProtocolActivatedEventArgsWithCallerPackageFamilyNameAndData_6_23743(query(this@WebUIProtocolForResultsActivatedEventArgs.ptr, guidOf(0xd84a0c12u, 0x5c8fu, 0x438cu, 0x83cbc28fcc0b2fdbuL)), out.ptr))
        takeHstring(out.value)
    }
    val data: windows.foundation.collections.ValueSet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProtocolActivatedEventArgsWithCallerPackageFamilyNameAndData_7_23744(query(this@WebUIProtocolForResultsActivatedEventArgs.ptr, guidOf(0xd84a0c12u, 0x5c8fu, 0x438cu, 0x83cbc28fcc0b2fdbuL)), out.ptr))
        out.value?.let { windows.foundation.collections.ValueSet(it) }
    }
    val currentlyShownApplicationViewId: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIApplicationViewActivatedEventArgs_6_23715(query(this@WebUIProtocolForResultsActivatedEventArgs.ptr, guidOf(0x930cef4bu, 0xb829u, 0x40fcu, 0x88f48513e8a64738uL)), out.ptr))
        out.value
    }
    val activatedOperation: windows.ui.webui.ActivatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsDeferral_6(query(this@WebUIProtocolForResultsActivatedEventArgs.ptr, guidOf(0xca6d5f74u, 0x63c2u, 0x44a6u, 0xb97bd9a03c20bc9buL)), out.ptr))
        out.value?.let { windows.ui.webui.ActivatedOperation(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6_23674(query(this@WebUIProtocolForResultsActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe75132c2u, 0x7ae7u, 0x4517u, 0x80acdbe8d7cc5b9cuL)
    }
}

private fun abiIRestrictedLaunchActivatedEventArgs_6_23746(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebUIRestrictedLaunchActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val sharedContext: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRestrictedLaunchActivatedEventArgs_6_23746(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_23671(query(this@WebUIRestrictedLaunchActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_23672(query(this@WebUIRestrictedLaunchActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_23673(query(this@WebUIRestrictedLaunchActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val activatedOperation: windows.ui.webui.ActivatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsDeferral_6(query(this@WebUIRestrictedLaunchActivatedEventArgs.ptr, guidOf(0xca6d5f74u, 0x63c2u, 0x44a6u, 0xb97bd9a03c20bc9buL)), out.ptr))
        out.value?.let { windows.ui.webui.ActivatedOperation(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6_23674(query(this@WebUIRestrictedLaunchActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe0b7ac81u, 0xbfc3u, 0x4344u, 0xa5da19fd5a27baaeuL)
    }
}

private fun abiISearchActivatedEventArgs_6_23747(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchActivatedEventArgs_7_23748(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchActivatedEventArgsWithLinguisticDetails_6_23749(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebUISearchActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val queryText: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISearchActivatedEventArgs_6_23747(ptr, out.ptr))
        takeHstring(out.value)
    }
    val language: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISearchActivatedEventArgs_7_23748(ptr, out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_23671(query(this@WebUISearchActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_23672(query(this@WebUISearchActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_23673(query(this@WebUISearchActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val linguisticDetails: windows.applicationmodel.search.SearchPaneQueryLinguisticDetails? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISearchActivatedEventArgsWithLinguisticDetails_6_23749(query(this@WebUISearchActivatedEventArgs.ptr, guidOf(0xc09f33dau, 0x8abu, 0x4931u, 0x9b7c451025f21f81uL)), out.ptr))
        out.value?.let { windows.applicationmodel.search.SearchPaneQueryLinguisticDetails(it) }
    }
    val currentlyShownApplicationViewId: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIApplicationViewActivatedEventArgs_6_23715(query(this@WebUISearchActivatedEventArgs.ptr, guidOf(0x930cef4bu, 0xb829u, 0x40fcu, 0x88f48513e8a64738uL)), out.ptr))
        out.value
    }
    val activatedOperation: windows.ui.webui.ActivatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsDeferral_6(query(this@WebUISearchActivatedEventArgs.ptr, guidOf(0xca6d5f74u, 0x63c2u, 0x44a6u, 0xb97bd9a03c20bc9buL)), out.ptr))
        out.value?.let { windows.ui.webui.ActivatedOperation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8cb36951u, 0x58c8u, 0x43e3u, 0x94bc41d33f8b630euL)
    }
}

private fun abiIShareTargetActivatedEventArgs_6_23750(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebUIShareTargetActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val shareOperation: windows.applicationmodel.datatransfer.sharetarget.ShareOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIShareTargetActivatedEventArgs_6_23750(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.datatransfer.sharetarget.ShareOperation(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_23671(query(this@WebUIShareTargetActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_23672(query(this@WebUIShareTargetActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_23673(query(this@WebUIShareTargetActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val activatedOperation: windows.ui.webui.ActivatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsDeferral_6(query(this@WebUIShareTargetActivatedEventArgs.ptr, guidOf(0xca6d5f74u, 0x63c2u, 0x44a6u, 0xb97bd9a03c20bc9buL)), out.ptr))
        out.value?.let { windows.ui.webui.ActivatedOperation(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6_23674(query(this@WebUIShareTargetActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4bdaf9c8u, 0xcdb2u, 0x4acbu, 0xbfc36648563378ecuL)
    }
}

private fun abiIStartupTaskActivatedEventArgs_6_23751(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebUIStartupTaskActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val taskId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStartupTaskActivatedEventArgs_6_23751(ptr, out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_23671(query(this@WebUIStartupTaskActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_23672(query(this@WebUIStartupTaskActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_23673(query(this@WebUIStartupTaskActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6_23674(query(this@WebUIStartupTaskActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }
    val activatedOperation: windows.ui.webui.ActivatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsDeferral_6(query(this@WebUIStartupTaskActivatedEventArgs.ptr, guidOf(0xca6d5f74u, 0x63c2u, 0x44a6u, 0xb97bd9a03c20bc9buL)), out.ptr))
        out.value?.let { windows.ui.webui.ActivatedOperation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3b11a58u, 0x5276u, 0x4d91u, 0x862154611864d5fauL)
    }
}

private fun abiIToastNotificationActivatedEventArgs_6_23752(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToastNotificationActivatedEventArgs_7_23753(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebUIToastNotificationActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val argument: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIToastNotificationActivatedEventArgs_6_23752(ptr, out.ptr))
        takeHstring(out.value)
    }
    val userInput: windows.foundation.collections.ValueSet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIToastNotificationActivatedEventArgs_7_23753(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.ValueSet(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_23671(query(this@WebUIToastNotificationActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_23672(query(this@WebUIToastNotificationActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_23673(query(this@WebUIToastNotificationActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val activatedOperation: windows.ui.webui.ActivatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsDeferral_6(query(this@WebUIToastNotificationActivatedEventArgs.ptr, guidOf(0xca6d5f74u, 0x63c2u, 0x44a6u, 0xb97bd9a03c20bc9buL)), out.ptr))
        out.value?.let { windows.ui.webui.ActivatedOperation(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6_23674(query(this@WebUIToastNotificationActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x92a86f82u, 0x5290u, 0x431du, 0xbe85c4aaeeb8685fuL)
    }
}

private fun abiIUserDataAccountProviderActivatedEventArgs_6_23754(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebUIUserDataAccountProviderActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val operation: windows.applicationmodel.userdataaccounts.provider.IUserDataAccountProviderOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDataAccountProviderActivatedEventArgs_6_23754(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.userdataaccounts.provider.IUserDataAccountProviderOperation(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_23671(query(this@WebUIUserDataAccountProviderActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_23672(query(this@WebUIUserDataAccountProviderActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_23673(query(this@WebUIUserDataAccountProviderActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val activatedOperation: windows.ui.webui.ActivatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsDeferral_6(query(this@WebUIUserDataAccountProviderActivatedEventArgs.ptr, guidOf(0xca6d5f74u, 0x63c2u, 0x44a6u, 0xb97bd9a03c20bc9buL)), out.ptr))
        out.value?.let { windows.ui.webui.ActivatedOperation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1bc9f723u, 0x8ef1u, 0x4a51u, 0xa63afe711eeab607uL)
    }
}

private fun abiIWebUIView_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebUIView_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebUIView_12(self: COpaquePointer?, a0: UByte): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWebViewControl_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControl_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControl_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControl_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControl_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControl_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControl_11(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIWebViewControl_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControl_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_WebViewControlDeferredPermissionRequest: CValue<GUID> get() = guidOf(0xbffd3dcfu, 0x1974u, 0x53a2u, 0x8d88966d84ba98e0uL)

class IVectorView_WebViewControlDeferredPermissionRequest(ptr: COpaquePointer) : ComVector<windows.web.ui.WebViewControlDeferredPermissionRequest?>(ptr) {
    override operator fun get(index: UInt): windows.web.ui.WebViewControlDeferredPermissionRequest? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_23720(ptr, index, out.ptr))
        out.value?.let { windows.web.ui.WebViewControlDeferredPermissionRequest(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_23721(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbffd3dcfu, 0x1974u, 0x53a2u, 0x8d88966d84ba98e0uL)
    }
}

private fun abiIWebViewControl_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControl_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWebViewControl_17(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWebViewControl_18(self: COpaquePointer?): Int = method(self, 18).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWebViewControl_19(self: COpaquePointer?): Int = method(self, 19).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWebViewControl_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControl_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControl_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWebViewControl_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_String: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)

val IID_IIterator_String: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)

private fun abiIIterator_1_6_23776(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_23777(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_23778(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_String(ptr: COpaquePointer) : ComIterator<String>(ptr) {
    override val current: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_23776(ptr, out.ptr))
        takeHstring(out.value)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_23777(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_23778(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)
    }
}

private fun abiIIterable_1_6_23779(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_String(ptr: COpaquePointer) : ComIterable<String>(ptr) {
    override fun first(): windows.ui.webui.IIterator_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_23779(ptr, out.ptr))
        out.value?.let { windows.ui.webui.IIterator_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)
    }
}

val IID_IAsyncOperation_String: CValue<GUID> get() = guidOf(0x3e1fe603u, 0xf897u, 0x5263u, 0xb3280806426b8a79uL)

private fun abiIWebViewControl_24(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWebViewControl_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_DataPackage: CValue<GUID> get() = guidOf(0xa16f2d07u, 0xead3u, 0x53e4u, 0x949075bdbaeb7a5buL)

private fun abiIWebViewControl_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebViewControl_27(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWebViewControl2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_WebUIView: CValue<GUID> get() = guidOf(0x43b17969u, 0xe5dfu, 0x5639u, 0x9a5c8f18477c637euL)

private fun abiIWebUIViewStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebUIViewStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class WebUIView(ptr: COpaquePointer) : Inspectable(ptr) {
    val applicationViewId: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWebUIView_6(ptr, out.ptr))
        out.value
    }
    fun onClosed(handler: (windows.ui.webui.WebUIView?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 7, 8, delegate2(guidOf(0x46fce4c3u, 0x528au, 0x5192u, 0xa3890d521b17cc24uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.webui.WebUIView(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onActivated(handler: (windows.ui.webui.WebUIView?, windows.applicationmodel.activation.IActivatedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0x8a4231a8u, 0xc4cbu, 0x5130u, 0xba5bb4963b42b60duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.webui.WebUIView(it) }
            val p1 = lent(a1) { windows.applicationmodel.activation.IActivatedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    var ignoreApplicationContentUriRulesNavigationRestrictions: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWebUIView_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIWebUIView_12(ptr, (if (value) 1 else 0).toUByte()))
        }
    var source: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebViewControl_6(query(this@WebUIView.ptr, guidOf(0x3f921316u, 0xbc70u, 0x4bdau, 0x9136c94370899fabuL)), out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIWebViewControl_7(query(this@WebUIView.ptr, guidOf(0x3f921316u, 0xbc70u, 0x4bdau, 0x9136c94370899fabuL)), value?.ptr))
        }
    val documentTitle: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebViewControl_8(query(this@WebUIView.ptr, guidOf(0x3f921316u, 0xbc70u, 0x4bdau, 0x9136c94370899fabuL)), out.ptr))
        takeHstring(out.value)
    }
    val canGoBack: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWebViewControl_9(query(this@WebUIView.ptr, guidOf(0x3f921316u, 0xbc70u, 0x4bdau, 0x9136c94370899fabuL)), out.ptr))
        out.value.toInt() != 0
    }
    val canGoForward: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWebViewControl_10(query(this@WebUIView.ptr, guidOf(0x3f921316u, 0xbc70u, 0x4bdau, 0x9136c94370899fabuL)), out.ptr))
        out.value.toInt() != 0
    }
    var defaultBackgroundColor: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIWebViewControl_12(query(this@WebUIView.ptr, guidOf(0x3f921316u, 0xbc70u, 0x4bdau, 0x9136c94370899fabuL)), out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIWebViewControl_11(query(this@WebUIView.ptr, guidOf(0x3f921316u, 0xbc70u, 0x4bdau, 0x9136c94370899fabuL)), byValue(s0, 4L)))
        }
    val containsFullScreenElement: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWebViewControl_13(query(this@WebUIView.ptr, guidOf(0x3f921316u, 0xbc70u, 0x4bdau, 0x9136c94370899fabuL)), out.ptr))
        out.value.toInt() != 0
    }
    val settings: windows.web.ui.WebViewControlSettings? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebViewControl_14(query(this@WebUIView.ptr, guidOf(0x3f921316u, 0xbc70u, 0x4bdau, 0x9136c94370899fabuL)), out.ptr))
        out.value?.let { windows.web.ui.WebViewControlSettings(it) }
    }
    val deferredPermissionRequests: windows.ui.webui.IVectorView_WebViewControlDeferredPermissionRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebViewControl_15(query(this@WebUIView.ptr, guidOf(0x3f921316u, 0xbc70u, 0x4bdau, 0x9136c94370899fabuL)), out.ptr))
        out.value?.let { windows.ui.webui.IVectorView_WebViewControlDeferredPermissionRequest(it) }
    }
    fun goForward(): Unit = memScoped {
        checkHresult(abiIWebViewControl_16(query(this@WebUIView.ptr, guidOf(0x3f921316u, 0xbc70u, 0x4bdau, 0x9136c94370899fabuL))))
        Unit
    }
    fun goBack(): Unit = memScoped {
        checkHresult(abiIWebViewControl_17(query(this@WebUIView.ptr, guidOf(0x3f921316u, 0xbc70u, 0x4bdau, 0x9136c94370899fabuL))))
        Unit
    }
    fun refresh(): Unit = memScoped {
        checkHresult(abiIWebViewControl_18(query(this@WebUIView.ptr, guidOf(0x3f921316u, 0xbc70u, 0x4bdau, 0x9136c94370899fabuL))))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIWebViewControl_19(query(this@WebUIView.ptr, guidOf(0x3f921316u, 0xbc70u, 0x4bdau, 0x9136c94370899fabuL))))
        Unit
    }
    fun navigate(source: windows.foundation.Uri?): Unit = memScoped {
        checkHresult(abiIWebViewControl_20(query(this@WebUIView.ptr, guidOf(0x3f921316u, 0xbc70u, 0x4bdau, 0x9136c94370899fabuL)), source?.ptr))
        Unit
    }
    fun navigateToString(text: String): Unit = memScoped {
        val h0 = hstringOf(text)
        checkHresult(abiIWebViewControl_21(query(this@WebUIView.ptr, guidOf(0x3f921316u, 0xbc70u, 0x4bdau, 0x9136c94370899fabuL)), h0))
        Unit
    }
    fun navigateToLocalStreamUri(source: windows.foundation.Uri?, streamResolver: Inspectable?): Unit = memScoped {
        val q1 = streamResolver?.let { query(it.ptr, guidOf(0xb0aba86au, 0x9aebu, 0x4d3au, 0x9590003e3ca7e290uL)) }
        checkHresult(abiIWebViewControl_22(query(this@WebUIView.ptr, guidOf(0x3f921316u, 0xbc70u, 0x4bdau, 0x9136c94370899fabuL)), source?.ptr, q1))
        Unit
    }
    fun navigateWithHttpRequestMessage(requestMessage: windows.web.http.HttpRequestMessage?): Unit = memScoped {
        checkHresult(abiIWebViewControl_23(query(this@WebUIView.ptr, guidOf(0x3f921316u, 0xbc70u, 0x4bdau, 0x9136c94370899fabuL)), requestMessage?.ptr))
        Unit
    }
    suspend fun invokeScriptAsync(scriptName: String, arguments: Inspectable?): String {
        val operation = memScoped {
            val h0 = hstringOf(scriptName)
            val q1 = arguments?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWebViewControl_24(query(this@WebUIView.ptr, guidOf(0x3f921316u, 0xbc70u, 0x4bdau, 0x9136c94370899fabuL)), h0, q1, out.ptr))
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
            checkHresult(abiIWebViewControl_25(query(this@WebUIView.ptr, guidOf(0x3f921316u, 0xbc70u, 0x4bdau, 0x9136c94370899fabuL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun captureSelectedContentToDataPackageAsync(): windows.applicationmodel.datatransfer.DataPackage? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWebViewControl_26(query(this@WebUIView.ptr, guidOf(0x3f921316u, 0xbc70u, 0x4bdau, 0x9136c94370899fabuL)), out.ptr))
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
        checkHresult(abiIWebViewControl_27(query(this@WebUIView.ptr, guidOf(0x3f921316u, 0xbc70u, 0x4bdau, 0x9136c94370899fabuL)), h0, h1, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    fun onNavigationStarting(handler: (windows.web.ui.IWebViewControl?, windows.web.ui.WebViewControlNavigationStartingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@WebUIView.ptr, guidOf(0x3f921316u, 0xbc70u, 0x4bdau, 0x9136c94370899fabuL)), 29, 30, delegate2(guidOf(0xe92e0bccu, 0x9ae9u, 0x5b9bu, 0xa68483dd8ee57775uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.web.ui.IWebViewControl(it) }
            val p1 = lent(a1) { windows.web.ui.WebViewControlNavigationStartingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onContentLoading(handler: (windows.web.ui.IWebViewControl?, windows.web.ui.WebViewControlContentLoadingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@WebUIView.ptr, guidOf(0x3f921316u, 0xbc70u, 0x4bdau, 0x9136c94370899fabuL)), 31, 32, delegate2(guidOf(0x357154feu, 0xec1au, 0x5fcau, 0xb86062f03dece49duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.web.ui.IWebViewControl(it) }
            val p1 = lent(a1) { windows.web.ui.WebViewControlContentLoadingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onDOMContentLoaded(handler: (windows.web.ui.IWebViewControl?, windows.web.ui.WebViewControlDOMContentLoadedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@WebUIView.ptr, guidOf(0x3f921316u, 0xbc70u, 0x4bdau, 0x9136c94370899fabuL)), 33, 34, delegate2(guidOf(0xd7dc333eu, 0xb521u, 0x5b76u, 0xa7ff48b454f597e5uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.web.ui.IWebViewControl(it) }
            val p1 = lent(a1) { windows.web.ui.WebViewControlDOMContentLoadedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onNavigationCompleted(handler: (windows.web.ui.IWebViewControl?, windows.web.ui.WebViewControlNavigationCompletedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@WebUIView.ptr, guidOf(0x3f921316u, 0xbc70u, 0x4bdau, 0x9136c94370899fabuL)), 35, 36, delegate2(guidOf(0x57a87c53u, 0x47a5u, 0x5864u, 0x9881fd4c00f230a9uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.web.ui.IWebViewControl(it) }
            val p1 = lent(a1) { windows.web.ui.WebViewControlNavigationCompletedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onFrameNavigationStarting(handler: (windows.web.ui.IWebViewControl?, windows.web.ui.WebViewControlNavigationStartingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@WebUIView.ptr, guidOf(0x3f921316u, 0xbc70u, 0x4bdau, 0x9136c94370899fabuL)), 37, 38, delegate2(guidOf(0xe92e0bccu, 0x9ae9u, 0x5b9bu, 0xa68483dd8ee57775uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.web.ui.IWebViewControl(it) }
            val p1 = lent(a1) { windows.web.ui.WebViewControlNavigationStartingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onFrameContentLoading(handler: (windows.web.ui.IWebViewControl?, windows.web.ui.WebViewControlContentLoadingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@WebUIView.ptr, guidOf(0x3f921316u, 0xbc70u, 0x4bdau, 0x9136c94370899fabuL)), 39, 40, delegate2(guidOf(0x357154feu, 0xec1au, 0x5fcau, 0xb86062f03dece49duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.web.ui.IWebViewControl(it) }
            val p1 = lent(a1) { windows.web.ui.WebViewControlContentLoadingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onFrameDOMContentLoaded(handler: (windows.web.ui.IWebViewControl?, windows.web.ui.WebViewControlDOMContentLoadedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@WebUIView.ptr, guidOf(0x3f921316u, 0xbc70u, 0x4bdau, 0x9136c94370899fabuL)), 41, 42, delegate2(guidOf(0xd7dc333eu, 0xb521u, 0x5b76u, 0xa7ff48b454f597e5uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.web.ui.IWebViewControl(it) }
            val p1 = lent(a1) { windows.web.ui.WebViewControlDOMContentLoadedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onFrameNavigationCompleted(handler: (windows.web.ui.IWebViewControl?, windows.web.ui.WebViewControlNavigationCompletedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@WebUIView.ptr, guidOf(0x3f921316u, 0xbc70u, 0x4bdau, 0x9136c94370899fabuL)), 43, 44, delegate2(guidOf(0x57a87c53u, 0x47a5u, 0x5864u, 0x9881fd4c00f230a9uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.web.ui.IWebViewControl(it) }
            val p1 = lent(a1) { windows.web.ui.WebViewControlNavigationCompletedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onScriptNotify(handler: (windows.web.ui.IWebViewControl?, windows.web.ui.WebViewControlScriptNotifyEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@WebUIView.ptr, guidOf(0x3f921316u, 0xbc70u, 0x4bdau, 0x9136c94370899fabuL)), 45, 46, delegate2(guidOf(0xee8b81d3u, 0xbbc2u, 0x55b0u, 0x877b6ba86e3ad899uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.web.ui.IWebViewControl(it) }
            val p1 = lent(a1) { windows.web.ui.WebViewControlScriptNotifyEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onLongRunningScriptDetected(handler: (windows.web.ui.IWebViewControl?, windows.web.ui.WebViewControlLongRunningScriptDetectedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@WebUIView.ptr, guidOf(0x3f921316u, 0xbc70u, 0x4bdau, 0x9136c94370899fabuL)), 47, 48, delegate2(guidOf(0xbd29249eu, 0x4112u, 0x533du, 0x96a20a1c01519cafuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.web.ui.IWebViewControl(it) }
            val p1 = lent(a1) { windows.web.ui.WebViewControlLongRunningScriptDetectedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onUnsafeContentWarningDisplaying(handler: (windows.web.ui.IWebViewControl?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@WebUIView.ptr, guidOf(0x3f921316u, 0xbc70u, 0x4bdau, 0x9136c94370899fabuL)), 49, 50, delegate2(guidOf(0xb5089479u, 0xabd8u, 0x5985u, 0x8a934c208a85e3a4uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.web.ui.IWebViewControl(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onUnviewableContentIdentified(handler: (windows.web.ui.IWebViewControl?, windows.web.ui.WebViewControlUnviewableContentIdentifiedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@WebUIView.ptr, guidOf(0x3f921316u, 0xbc70u, 0x4bdau, 0x9136c94370899fabuL)), 51, 52, delegate2(guidOf(0x571626e3u, 0x9780u, 0x5b37u, 0xbe8aab8e4e7898cfuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.web.ui.IWebViewControl(it) }
            val p1 = lent(a1) { windows.web.ui.WebViewControlUnviewableContentIdentifiedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPermissionRequested(handler: (windows.web.ui.IWebViewControl?, windows.web.ui.WebViewControlPermissionRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@WebUIView.ptr, guidOf(0x3f921316u, 0xbc70u, 0x4bdau, 0x9136c94370899fabuL)), 53, 54, delegate2(guidOf(0xe5cacc26u, 0x2a68u, 0x5e0au, 0xb82bb3d756e10a56uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.web.ui.IWebViewControl(it) }
            val p1 = lent(a1) { windows.web.ui.WebViewControlPermissionRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onUnsupportedUriSchemeIdentified(handler: (windows.web.ui.IWebViewControl?, windows.web.ui.WebViewControlUnsupportedUriSchemeIdentifiedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@WebUIView.ptr, guidOf(0x3f921316u, 0xbc70u, 0x4bdau, 0x9136c94370899fabuL)), 55, 56, delegate2(guidOf(0x8658050cu, 0x5e47u, 0x5516u, 0xb25b57fae22c4b88uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.web.ui.IWebViewControl(it) }
            val p1 = lent(a1) { windows.web.ui.WebViewControlUnsupportedUriSchemeIdentifiedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onNewWindowRequested(handler: (windows.web.ui.IWebViewControl?, windows.web.ui.WebViewControlNewWindowRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@WebUIView.ptr, guidOf(0x3f921316u, 0xbc70u, 0x4bdau, 0x9136c94370899fabuL)), 57, 58, delegate2(guidOf(0x317111dfu, 0x10c6u, 0x559cu, 0x85a1847eb0a1b2d5uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.web.ui.IWebViewControl(it) }
            val p1 = lent(a1) { windows.web.ui.WebViewControlNewWindowRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onContainsFullScreenElementChanged(handler: (windows.web.ui.IWebViewControl?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@WebUIView.ptr, guidOf(0x3f921316u, 0xbc70u, 0x4bdau, 0x9136c94370899fabuL)), 59, 60, delegate2(guidOf(0xb5089479u, 0xabd8u, 0x5985u, 0x8a934c208a85e3a4uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.web.ui.IWebViewControl(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onWebResourceRequested(handler: (windows.web.ui.IWebViewControl?, windows.web.ui.WebViewControlWebResourceRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@WebUIView.ptr, guidOf(0x3f921316u, 0xbc70u, 0x4bdau, 0x9136c94370899fabuL)), 61, 62, delegate2(guidOf(0x3a6ed2bcu, 0x32bu, 0x5ec7u, 0xa20ac1ef49250c3cuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.web.ui.IWebViewControl(it) }
            val p1 = lent(a1) { windows.web.ui.WebViewControlWebResourceRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun addInitializeScript(script: String): Unit = memScoped {
        val h0 = hstringOf(script)
        checkHresult(abiIWebViewControl2_6(query(this@WebUIView.ptr, guidOf(0x4d3c06f9u, 0xc8dfu, 0x41ccu, 0x8bd52a947b204503uL)), h0))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6783f64fu, 0x52dau, 0x4fd7u, 0xbe698ef6284b423cuL)
        suspend fun createAsync(): windows.ui.webui.WebUIView? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebUIViewStatics_6(factory("Windows.UI.WebUI.WebUIView", guidOf(0xb591e668u, 0x8e59u, 0x44f9u, 0x88031b24c9149d30uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x4ca655ddu, 0x3902u, 0x5030u, 0xbd605b4f472fd535uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.ui.webui.WebUIView(it) }
                }
            }
        }
    
        suspend fun createAsync(uri: windows.foundation.Uri?): windows.ui.webui.WebUIView? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebUIViewStatics_7(factory("Windows.UI.WebUI.WebUIView", guidOf(0xb591e668u, 0x8e59u, 0x44f9u, 0x88031b24c9149d30uL)), uri?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x4ca655ddu, 0x3902u, 0x5030u, 0xbd605b4f472fd535uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.ui.webui.WebUIView(it) }
                }
            }
        }
    
    }
}

private fun abiIVoiceCommandActivatedEventArgs_6_23787(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebUIVoiceCommandActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val result: windows.media.speechrecognition.SpeechRecognitionResult? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVoiceCommandActivatedEventArgs_6_23787(ptr, out.ptr))
        out.value?.let { windows.media.speechrecognition.SpeechRecognitionResult(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_23671(query(this@WebUIVoiceCommandActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_23672(query(this@WebUIVoiceCommandActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_23673(query(this@WebUIVoiceCommandActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val activatedOperation: windows.ui.webui.ActivatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsDeferral_6(query(this@WebUIVoiceCommandActivatedEventArgs.ptr, guidOf(0xca6d5f74u, 0x63c2u, 0x44a6u, 0xb97bd9a03c20bc9buL)), out.ptr))
        out.value?.let { windows.ui.webui.ActivatedOperation(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6_23674(query(this@WebUIVoiceCommandActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xab92dcfdu, 0x8d43u, 0x4de6u, 0x977520704b581b00uL)
    }
}

private fun abiIWalletActionActivatedEventArgs_6_23788(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletActionActivatedEventArgs_7_23789(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletActionActivatedEventArgs_8_23790(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebUIWalletActionActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val itemId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWalletActionActivatedEventArgs_6_23788(ptr, out.ptr))
        takeHstring(out.value)
    }
    val actionKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWalletActionActivatedEventArgs_7_23789(ptr, out.ptr))
        out.value
    }
    val actionId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWalletActionActivatedEventArgs_8_23790(ptr, out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_23671(query(this@WebUIWalletActionActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_23672(query(this@WebUIWalletActionActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_23673(query(this@WebUIWalletActionActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val activatedOperation: windows.ui.webui.ActivatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsDeferral_6(query(this@WebUIWalletActionActivatedEventArgs.ptr, guidOf(0xca6d5f74u, 0x63c2u, 0x44a6u, 0xb97bd9a03c20bc9buL)), out.ptr))
        out.value?.let { windows.ui.webui.ActivatedOperation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfcfc027bu, 0x1a1au, 0x4d22u, 0x923fae6f45fa52d9uL)
    }
}

private fun abiIWebAccountProviderActivatedEventArgs_6_23791(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebUIWebAccountProviderActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val operation: windows.security.authentication.web.provider.IWebAccountProviderOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAccountProviderActivatedEventArgs_6_23791(ptr, out.ptr))
        out.value?.let { windows.security.authentication.web.provider.IWebAccountProviderOperation(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_23671(query(this@WebUIWebAccountProviderActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_23672(query(this@WebUIWebAccountProviderActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_23673(query(this@WebUIWebAccountProviderActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val activatedOperation: windows.ui.webui.ActivatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsDeferral_6(query(this@WebUIWebAccountProviderActivatedEventArgs.ptr, guidOf(0xca6d5f74u, 0x63c2u, 0x44a6u, 0xb97bd9a03c20bc9buL)), out.ptr))
        out.value?.let { windows.ui.webui.ActivatedOperation(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6_23674(query(this@WebUIWebAccountProviderActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x72b71774u, 0x98eau, 0x4ccfu, 0x975246d9051004f1uL)
    }
}

private fun abiIWebAuthenticationBrokerContinuationEventArgs_6_23792(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebUIWebAuthenticationBrokerContinuationEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val webAuthenticationResult: windows.security.authentication.web.WebAuthenticationResult? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAuthenticationBrokerContinuationEventArgs_6_23792(ptr, out.ptr))
        out.value?.let { windows.security.authentication.web.WebAuthenticationResult(it) }
    }
    val continuationData: windows.foundation.collections.ValueSet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContinuationActivatedEventArgs_6_23728(query(this@WebUIWebAuthenticationBrokerContinuationEventArgs.ptr, guidOf(0xe58106b5u, 0x155fu, 0x4a94u, 0xa742c7e08f4e188cuL)), out.ptr))
        out.value?.let { windows.foundation.collections.ValueSet(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_23671(query(this@WebUIWebAuthenticationBrokerContinuationEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_23672(query(this@WebUIWebAuthenticationBrokerContinuationEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_23673(query(this@WebUIWebAuthenticationBrokerContinuationEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val activatedOperation: windows.ui.webui.ActivatedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsDeferral_6(query(this@WebUIWebAuthenticationBrokerContinuationEventArgs.ptr, guidOf(0xca6d5f74u, 0x63c2u, 0x44a6u, 0xb97bd9a03c20bc9buL)), out.ptr))
        out.value?.let { windows.ui.webui.ActivatedOperation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75dda3d4u, 0x7714u, 0x453du, 0xb7ffb95e3a1709dauL)
    }
}

