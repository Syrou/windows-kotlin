@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.gaming.ui

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIGameBarStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameBarStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GameBar(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun onVisibilityChanged(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Gaming.UI.GameBar", guidOf(0x1db9a292u, 0xcc78u, 0x4173u, 0xbe45b61e67283ea7uL)), 6, 7, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun onIsInputRedirectedChanged(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Gaming.UI.GameBar", guidOf(0x1db9a292u, 0xcc78u, 0x4173u, 0xbe45b61e67283ea7uL)), 8, 9, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        val visible: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGameBarStatics_10(factory("Windows.Gaming.UI.GameBar", guidOf(0x1db9a292u, 0xcc78u, 0x4173u, 0xbe45b61e67283ea7uL)), out.ptr))
            out.value.toInt() != 0
        }
    
        val isInputRedirected: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGameBarStatics_11(factory("Windows.Gaming.UI.GameBar", guidOf(0x1db9a292u, 0xcc78u, 0x4173u, 0xbe45b61e67283ea7uL)), out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

object GameChatMessageOrigin {
    const val Voice: Int = 0
    const val Text: Int = 1
}

private fun abiIGameChatMessageReceivedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameChatMessageReceivedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameChatMessageReceivedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameChatMessageReceivedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameChatMessageReceivedEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GameChatMessageReceivedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val appId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameChatMessageReceivedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val appDisplayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameChatMessageReceivedEventArgs_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val senderName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameChatMessageReceivedEventArgs_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val message: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameChatMessageReceivedEventArgs_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val origin: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGameChatMessageReceivedEventArgs_10(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa28201f1u, 0x3fb9u, 0x4e42u, 0xa4037afce2023b1euL)
    }
}

private fun abiIGameChatOverlay_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameChatOverlay_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIGameChatOverlay_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIGameChatOverlayStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GameChatOverlay(ptr: COpaquePointer) : Inspectable(ptr) {
    var desiredPosition: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGameChatOverlay_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGameChatOverlay_7(ptr, value))
        }
    fun addMessage(sender: String, message: String, origin: Int): Unit = memScoped {
        val h0 = hstringOf(sender)
        val h1 = hstringOf(message)
        checkHresult(abiIGameChatOverlay_8(ptr, h0, h1, origin))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfbc64865u, 0xf6fcu, 0x4a48u, 0xae0703ac6ed43704uL)
        fun getDefault(): windows.gaming.ui.GameChatOverlay? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGameChatOverlayStatics_6(factory("Windows.Gaming.UI.GameChatOverlay", guidOf(0x89acf614u, 0x7867u, 0x49f7u, 0x968725d9dbf444d1uL)), out.ptr))
            out.value?.let { windows.gaming.ui.GameChatOverlay(it) }
        }
    
    }
}

private fun abiIGameChatOverlayMessageSource_8(self: COpaquePointer?, a0: Long): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class GameChatOverlayMessageSource(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Gaming.UI.GameChatOverlayMessageSource"))
    fun onMessageReceived(handler: (windows.gaming.ui.GameChatOverlayMessageSource?, windows.gaming.ui.GameChatMessageReceivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xfe4f13bfu, 0x689cu, 0x5fe3u, 0xb7ad55bc57f92466uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.gaming.ui.GameChatOverlayMessageSource(it) }
            val p1 = lent(a1) { windows.gaming.ui.GameChatMessageReceivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun setDelayBeforeClosingAfterMessageReceived(value0: windows.foundation.TimeSpan): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        value0.write(s0)
        checkHresult(abiIGameChatOverlayMessageSource_8(ptr, byValue(s0, 8L)))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1e177397u, 0x59fbu, 0x4f4fu, 0x8e9a80acf817743cuL)
    }
}

object GameChatOverlayPosition {
    const val BottomCenter: Int = 0
    const val BottomLeft: Int = 1
    const val BottomRight: Int = 2
    const val MiddleRight: Int = 3
    const val MiddleLeft: Int = 4
    const val TopCenter: Int = 5
    const val TopLeft: Int = 6
    const val TopRight: Int = 7
}

private fun abiIGameUIProviderActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameUIProviderActivatedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivatedEventArgs_6_9409(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivatedEventArgs_7_9410(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivatedEventArgs_8_9411(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GameUIProviderActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val gameUIArgs: windows.foundation.collections.ValueSet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameUIProviderActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.ValueSet(it) }
    }
    fun reportCompleted(results: windows.foundation.collections.ValueSet?): Unit = memScoped {
        checkHresult(abiIGameUIProviderActivatedEventArgs_7(ptr, results?.ptr))
        Unit
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_9409(query(this@GameUIProviderActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_9410(query(this@GameUIProviderActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_9411(query(this@GameUIProviderActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa7b3203eu, 0xcaf7u, 0x4dedu, 0xbbd247de43bb6dd5uL)
    }
}

