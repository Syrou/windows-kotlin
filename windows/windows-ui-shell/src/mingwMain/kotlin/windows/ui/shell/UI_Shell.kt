@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.shell

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIAdaptiveCardBuilderStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class AdaptiveCardBuilder(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun createAdaptiveCardFromJson(value0: String): windows.ui.shell.IAdaptiveCard? = memScoped {
            val h0 = hstringOf(value0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAdaptiveCardBuilderStatics_6(factory("Windows.UI.Shell.AdaptiveCardBuilder", guidOf(0x766d8f08u, 0xd3feu, 0x4347u, 0xa0bcb9ea9a6dc28euL)), h0, out.ptr))
            out.value?.let { windows.ui.shell.IAdaptiveCard(it) }
        }
    
    }
}

private fun abiIFocusSession_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFocusSession_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class FocusSession(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFocusSession_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun end(): Unit = memScoped {
        checkHresult(abiIFocusSession_7(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x69fbab8u, 0xe84u, 0x5f2fu, 0x86149b6544326277uL)
    }
}

private fun abiIFocusSessionManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFocusSessionManager_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFocusSessionManager_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFocusSessionManager_9(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFocusSessionManager_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFocusSessionManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFocusSessionManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FocusSessionManager(ptr: COpaquePointer) : Inspectable(ptr) {
    val isFocusActive: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFocusSessionManager_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun getSession(id: String): windows.ui.shell.FocusSession? = memScoped {
        val h0 = hstringOf(id)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFocusSessionManager_7(ptr, h0, out.ptr))
        out.value?.let { windows.ui.shell.FocusSession(it) }
    }
    fun tryStartFocusSession(): windows.ui.shell.FocusSession? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFocusSessionManager_8(ptr, out.ptr))
        out.value?.let { windows.ui.shell.FocusSession(it) }
    }
    fun tryStartFocusSession(endTime: windows.foundation.DateTime): windows.ui.shell.FocusSession? = memScoped {
        val s0 = allocArray<LongVar>(1)
        endTime.write(s0)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFocusSessionManager_9(ptr, byValue(s0, 8L), out.ptr))
        out.value?.let { windows.ui.shell.FocusSession(it) }
    }
    fun deactivateFocus(): Unit = memScoped {
        checkHresult(abiIFocusSessionManager_10(ptr))
        Unit
    }
    fun onIsFocusActiveChanged(handler: (windows.ui.shell.FocusSessionManager?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0x88ebdc98u, 0x220du, 0x59cdu, 0x9cefa34a27c36f98uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.shell.FocusSessionManager(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe7ffbaa9u, 0xd8beu, 0x5dbfu, 0xbac649364842e37euL)
        fun getDefault(): windows.ui.shell.FocusSessionManager? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFocusSessionManagerStatics_6(factory("Windows.UI.Shell.FocusSessionManager", guidOf(0x834df764u, 0xcb9au, 0x5d0au, 0xaa9f73df4f249395uL)), out.ptr))
            out.value?.let { windows.ui.shell.FocusSessionManager(it) }
        }
    
        val isSupported: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIFocusSessionManagerStatics_7(factory("Windows.UI.Shell.FocusSessionManager", guidOf(0x834df764u, 0xcb9au, 0x5d0au, 0xaa9f73df4f249395uL)), out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

private fun abiIAdaptiveCard_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IAdaptiveCard(ptr: COpaquePointer) : Inspectable(ptr) {
    fun toJson(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveCard_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x72d0568cu, 0xa274u, 0x41cdu, 0x82a8989d40b9b05euL)
    }
}

class IAdaptiveCardBuilderStatics(ptr: COpaquePointer) : Inspectable(ptr) {
    fun createAdaptiveCardFromJson(value0: String): windows.ui.shell.IAdaptiveCard? = memScoped {
        val h0 = hstringOf(value0)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveCardBuilderStatics_6(ptr, h0, out.ptr))
        out.value?.let { windows.ui.shell.IAdaptiveCard(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x766d8f08u, 0xd3feu, 0x4347u, 0xa0bcb9ea9a6dc28euL)
    }
}

object SecurityAppKind {
    const val WebProtection: Int = 0
}

class SecurityAppManager(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Shell.SecurityAppManager"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96ac500cu, 0xaed4u, 0x561du, 0xbde8953520343a2duL)
    }
}

object SecurityAppState {
    const val Disabled: Int = 0
    const val Enabled: Int = 1
}

object SecurityAppSubstatus {
    const val Undetermined: Int = 0
    const val NoActionNeeded: Int = 1
    const val ActionRecommended: Int = 2
    const val ActionNeeded: Int = 3
}

object ShareWindowCommand {
    const val None: Int = 0
    const val StartSharing: Int = 1
    const val StopSharing: Int = 2
}

private fun abiIShareWindowCommandEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShareWindowCommandEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShareWindowCommandEventArgs_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class ShareWindowCommandEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val windowId: windows.ui.WindowId get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIShareWindowCommandEventArgs_6(ptr, out))
        windows.ui.WindowId.read(out)
    }
    var command: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIShareWindowCommandEventArgs_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIShareWindowCommandEventArgs_8(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4578dc09u, 0xa523u, 0x5756u, 0xa995e4feb991fff0uL)
    }
}

private fun abiIShareWindowCommandSource_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIShareWindowCommandSource_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIShareWindowCommandSource_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIShareWindowCommandSourceStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ShareWindowCommandSource(ptr: COpaquePointer) : Inspectable(ptr) {
    fun start(): Unit = memScoped {
        checkHresult(abiIShareWindowCommandSource_6(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIShareWindowCommandSource_7(ptr))
        Unit
    }
    fun reportCommandChanged(): Unit = memScoped {
        checkHresult(abiIShareWindowCommandSource_8(ptr))
        Unit
    }
    fun onCommandRequested(handler: (windows.ui.shell.ShareWindowCommandSource?, windows.ui.shell.ShareWindowCommandEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0xe42513f4u, 0xd11bu, 0x511du, 0xaedc9f44ee28df04uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.shell.ShareWindowCommandSource(it) }
            val p1 = lent(a1) { windows.ui.shell.ShareWindowCommandEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onCommandInvoked(handler: (windows.ui.shell.ShareWindowCommandSource?, windows.ui.shell.ShareWindowCommandEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0xe42513f4u, 0xd11bu, 0x511du, 0xaedc9f44ee28df04uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.shell.ShareWindowCommandSource(it) }
            val p1 = lent(a1) { windows.ui.shell.ShareWindowCommandEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcb3b7ae3u, 0x6b9cu, 0x561eu, 0xbccc61e68e0abfefuL)
        fun getForCurrentView(): windows.ui.shell.ShareWindowCommandSource? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIShareWindowCommandSourceStatics_6(factory("Windows.UI.Shell.ShareWindowCommandSource", guidOf(0xb0eb6656u, 0x9cacu, 0x517cu, 0xb6c78ef715084295uL)), out.ptr))
            out.value?.let { windows.ui.shell.ShareWindowCommandSource(it) }
        }
    
    }
}

private fun abiITaskbarManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskbarManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiITaskbarManager_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskbarManager_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITaskbarManager_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITaskbarManager_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITaskbarManager2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITaskbarManager2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITaskbarManager2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITaskbarManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TaskbarManager(ptr: COpaquePointer) : Inspectable(ptr) {
    val isSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITaskbarManager_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isPinningAllowed: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITaskbarManager_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun isCurrentAppPinnedAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITaskbarManager_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    suspend fun isAppListEntryPinnedAsync(appListEntry: windows.applicationmodel.core.AppListEntry?): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITaskbarManager_9(ptr, appListEntry?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    suspend fun requestPinCurrentAppAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITaskbarManager_10(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    suspend fun requestPinAppListEntryAsync(appListEntry: windows.applicationmodel.core.AppListEntry?): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITaskbarManager_11(ptr, appListEntry?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    suspend fun isSecondaryTilePinnedAsync(tileId: String): Boolean {
        val operation = memScoped {
            val h0 = hstringOf(tileId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITaskbarManager2_6(query(this@TaskbarManager.ptr, guidOf(0x79f0a06eu, 0x7b02u, 0x4911u, 0x918cdee0bbd20ba4uL)), h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    suspend fun requestPinSecondaryTileAsync(secondaryTile: windows.ui.startscreen.SecondaryTile?): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITaskbarManager2_7(query(this@TaskbarManager.ptr, guidOf(0x79f0a06eu, 0x7b02u, 0x4911u, 0x918cdee0bbd20ba4uL)), secondaryTile?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    suspend fun tryUnpinSecondaryTileAsync(tileId: String): Boolean {
        val operation = memScoped {
            val h0 = hstringOf(tileId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITaskbarManager2_8(query(this@TaskbarManager.ptr, guidOf(0x79f0a06eu, 0x7b02u, 0x4911u, 0x918cdee0bbd20ba4uL)), h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x87490a19u, 0x1ad9u, 0x49f4u, 0xb2e886738dc5ac40uL)
        fun getDefault(): windows.ui.shell.TaskbarManager? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITaskbarManagerStatics_6(factory("Windows.UI.Shell.TaskbarManager", guidOf(0xdb32ab74u, 0xde52u, 0x4fe6u, 0xb7b695ff9f8395dfuL)), out.ptr))
            out.value?.let { windows.ui.shell.TaskbarManager(it) }
        }
    
    }
}

private fun abiIWindowTab_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowTab_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowTab_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowTab_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowTab_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowTab_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowTab_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowTab_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowTab_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowTab_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowTab_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class WindowTab(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Shell.WindowTab"))
    var tag: Inspectable?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowTab_6(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIWindowTab_7(ptr, value?.ptr))
        }
    var title: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowTab_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIWindowTab_9(ptr, h0))
        }
    var icon: windows.ui.shell.WindowTabIcon?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowTab_10(ptr, out.ptr))
        out.value?.let { windows.ui.shell.WindowTabIcon(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIWindowTab_11(ptr, value?.ptr))
        }
    var treatAsSecondaryTileId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowTab_12(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIWindowTab_13(ptr, h0))
        }
    var group: windows.ui.shell.WindowTabGroup?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowTab_14(ptr, out.ptr))
        out.value?.let { windows.ui.shell.WindowTabGroup(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIWindowTab_15(ptr, value?.ptr))
        }
    fun reportThumbnailAvailable(): Unit = memScoped {
        checkHresult(abiIWindowTab_16(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x551e776au, 0x7928u, 0x4d60u, 0xbdd9672b5a5758ebuL)
    }
}

private fun abiIWindowTabCloseRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WindowTabCloseRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val tab: windows.ui.shell.WindowTab? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowTabCloseRequestedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.shell.WindowTab(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x477282e9u, 0xeec4u, 0x5882u, 0x98892dd64d0f9fb6uL)
    }
}

private fun abiIWindowTabCollection_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIVector_1_6_22931(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_22932(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_WindowTab: CValue<GUID> get() = guidOf(0xa0a0bbd2u, 0x9503u, 0x516fu, 0xb079d2b3a1842c0fuL)

private fun abiIVectorView_1_6_22933(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_22934(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_WindowTab(ptr: COpaquePointer) : ComVector<windows.ui.shell.WindowTab?>(ptr) {
    override operator fun get(index: UInt): windows.ui.shell.WindowTab? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_22933(ptr, index, out.ptr))
        out.value?.let { windows.ui.shell.WindowTab(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_22934(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa0a0bbd2u, 0x9503u, 0x516fu, 0xb079d2b3a1842c0fuL)
    }
}

private fun abiIVector_1_8_22935(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_22936(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_22937(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_22938(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_22939(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_22940(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_22941(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IIterator_WindowTab: CValue<GUID> get() = guidOf(0xcadda39du, 0x4148u, 0x5cbeu, 0x870bc1ffaa000f16uL)

private fun abiIIterator_1_6_22942(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_22943(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_22944(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_WindowTab(ptr: COpaquePointer) : ComIterator<windows.ui.shell.WindowTab?>(ptr) {
    override val current: windows.ui.shell.WindowTab? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_22942(ptr, out.ptr))
        out.value?.let { windows.ui.shell.WindowTab(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_22943(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_22944(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcadda39du, 0x4148u, 0x5cbeu, 0x870bc1ffaa000f16uL)
    }
}

private fun abiIIterable_1_6_22945(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WindowTabCollection(ptr: COpaquePointer) : ComVector<windows.ui.shell.WindowTab?>(ptr) {
    fun moveTab(tab: windows.ui.shell.WindowTab?, index: UInt): Unit = memScoped {
        checkHresult(abiIWindowTabCollection_6(ptr, tab?.ptr, index))
        Unit
    }
    override operator fun get(index: UInt): windows.ui.shell.WindowTab? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_22931(query(this@WindowTabCollection.ptr, guidOf(0xd2ee7da1u, 0x79au, 0x5571u, 0xac1ee0761baa92e7uL)), index, out.ptr))
        out.value?.let { windows.ui.shell.WindowTab(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_22932(query(this@WindowTabCollection.ptr, guidOf(0xd2ee7da1u, 0x79au, 0x5571u, 0xac1ee0761baa92e7uL)), out.ptr))
        out.value
    }
    fun getView(): windows.ui.shell.IVectorView_WindowTab? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_22935(query(this@WindowTabCollection.ptr, guidOf(0xd2ee7da1u, 0x79au, 0x5571u, 0xac1ee0761baa92e7uL)), out.ptr))
        out.value?.let { windows.ui.shell.IVectorView_WindowTab(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.shell.WindowTab?): Unit = memScoped {
        checkHresult(abiIVector_1_10_22936(query(this@WindowTabCollection.ptr, guidOf(0xd2ee7da1u, 0x79au, 0x5571u, 0xac1ee0761baa92e7uL)), index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.shell.WindowTab?): Unit = memScoped {
        checkHresult(abiIVector_1_11_22937(query(this@WindowTabCollection.ptr, guidOf(0xd2ee7da1u, 0x79au, 0x5571u, 0xac1ee0761baa92e7uL)), index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_22938(query(this@WindowTabCollection.ptr, guidOf(0xd2ee7da1u, 0x79au, 0x5571u, 0xac1ee0761baa92e7uL)), index))
        Unit
    }
    fun append(value0: windows.ui.shell.WindowTab?): Unit = memScoped {
        checkHresult(abiIVector_1_13_22939(query(this@WindowTabCollection.ptr, guidOf(0xd2ee7da1u, 0x79au, 0x5571u, 0xac1ee0761baa92e7uL)), value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_22940(query(this@WindowTabCollection.ptr, guidOf(0xd2ee7da1u, 0x79au, 0x5571u, 0xac1ee0761baa92e7uL))))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_22941(query(this@WindowTabCollection.ptr, guidOf(0xd2ee7da1u, 0x79au, 0x5571u, 0xac1ee0761baa92e7uL))))
        Unit
    }
    fun first(): windows.ui.shell.IIterator_WindowTab? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_22945(query(this@WindowTabCollection.ptr, guidOf(0xcf5a6d72u, 0xcc50u, 0x51b6u, 0xb34dfdd7e59d33ebuL)), out.ptr))
        out.value?.let { windows.ui.shell.IIterator_WindowTab(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaccd0d6cu, 0xed07u, 0x519au, 0x8c3317e02e7e9b0fuL)
    }
}

private fun abiIWindowTabGroup_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowTabGroup_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowTabGroup_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowTabGroup_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WindowTabGroup(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Shell.WindowTabGroup"))
    var title: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowTabGroup_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIWindowTabGroup_7(ptr, h0))
        }
    var icon: windows.ui.shell.WindowTabIcon?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowTabGroup_8(ptr, out.ptr))
        out.value?.let { windows.ui.shell.WindowTabIcon(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIWindowTabGroup_9(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa9c2c4feu, 0x6cfeu, 0x449cu, 0x8b575756771abe56uL)
    }
}

private fun abiIWindowTabIconStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWindowTabIconStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIWindowTabIconStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class WindowTabIcon(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf92f398fu, 0x3669u, 0x4d0cu, 0xa18314ddae6f6538uL)
        fun createFromFontGlyph(glyph: String, fontFamily: String): windows.ui.shell.WindowTabIcon? = memScoped {
            val h0 = hstringOf(glyph)
            val h1 = hstringOf(fontFamily)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWindowTabIconStatics_6(factory("Windows.UI.Shell.WindowTabIcon", guidOf(0x2e18d95eu, 0x2cbbu, 0x4084u, 0xaf0c36ee1c2d54b1uL)), h0, h1, out.ptr))
            out.value?.let { windows.ui.shell.WindowTabIcon(it) }
        }
    
        fun createFromFontGlyph(glyph: String, fontFamily: String, fontUri: windows.foundation.Uri?): windows.ui.shell.WindowTabIcon? = memScoped {
            val h0 = hstringOf(glyph)
            val h1 = hstringOf(fontFamily)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWindowTabIconStatics_7(factory("Windows.UI.Shell.WindowTabIcon", guidOf(0x2e18d95eu, 0x2cbbu, 0x4084u, 0xaf0c36ee1c2d54b1uL)), h0, h1, fontUri?.ptr, out.ptr))
            out.value?.let { windows.ui.shell.WindowTabIcon(it) }
        }
    
        fun createFromImage(image: Inspectable?): windows.ui.shell.WindowTabIcon? = memScoped {
            val q0 = image?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWindowTabIconStatics_8(factory("Windows.UI.Shell.WindowTabIcon", guidOf(0x2e18d95eu, 0x2cbbu, 0x4084u, 0xaf0c36ee1c2d54b1uL)), q0, out.ptr))
            out.value?.let { windows.ui.shell.WindowTabIcon(it) }
        }
    
    }
}

private fun abiIWindowTabManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowTabManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowTabManagerStatics_6(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWindowTabManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowTabManagerStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WindowTabManager(ptr: COpaquePointer) : Inspectable(ptr) {
    val tabs: windows.ui.shell.WindowTabCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowTabManager_6(ptr, out.ptr))
        out.value?.let { windows.ui.shell.WindowTabCollection(it) }
    }
    fun setActiveTab(tab: windows.ui.shell.WindowTab?): Unit = memScoped {
        checkHresult(abiIWindowTabManager_7(ptr, tab?.ptr))
        Unit
    }
    fun onTabSwitchRequested(handler: (windows.ui.shell.WindowTabManager?, windows.ui.shell.WindowTabSwitchRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x92487ba4u, 0x93a1u, 0x5258u, 0x83a08bc055e89a25uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.shell.WindowTabManager(it) }
            val p1 = lent(a1) { windows.ui.shell.WindowTabSwitchRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onTabCloseRequested(handler: (windows.ui.shell.WindowTabManager?, windows.ui.shell.WindowTabCloseRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x963aec04u, 0x63d6u, 0x5d5fu, 0xb18d785ca3d6850buL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.shell.WindowTabManager(it) }
            val p1 = lent(a1) { windows.ui.shell.WindowTabCloseRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onTabTearOutRequested(handler: (windows.ui.shell.WindowTabManager?, windows.ui.shell.WindowTabTearOutRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0x9771fcc2u, 0x90a8u, 0x5353u, 0x8a7ffc1ce40923cbuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.shell.WindowTabManager(it) }
            val p1 = lent(a1) { windows.ui.shell.WindowTabTearOutRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onTabThumbnailRequested(handler: (windows.ui.shell.WindowTabManager?, windows.ui.shell.WindowTabThumbnailRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0xf07b88f9u, 0xf897u, 0x5ce5u, 0x9d2a54778447fbdbuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.shell.WindowTabManager(it) }
            val p1 = lent(a1) { windows.ui.shell.WindowTabThumbnailRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97b3c697u, 0xf43au, 0x43e7u, 0xb3a2e889a9835599uL)
        fun getForWindow(id: windows.ui.WindowId): windows.ui.shell.WindowTabManager? = memScoped {
            val s0 = allocArray<LongVar>(1)
            id.write(s0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWindowTabManagerStatics_6(factory("Windows.UI.Shell.WindowTabManager", guidOf(0x76755668u, 0x45f0u, 0x4e0bu, 0x81724e6d9d0f87bduL)), byValue(s0, 8L), out.ptr))
            out.value?.let { windows.ui.shell.WindowTabManager(it) }
        }
    
        fun isSupported(): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIWindowTabManagerStatics_7(factory("Windows.UI.Shell.WindowTabManager", guidOf(0x76755668u, 0x45f0u, 0x4e0bu, 0x81724e6d9d0f87bduL)), out.ptr))
            out.value.toInt() != 0
        }
    
        fun isTabTearOutSupported(): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIWindowTabManagerStatics_8(factory("Windows.UI.Shell.WindowTabManager", guidOf(0x76755668u, 0x45f0u, 0x4e0bu, 0x81724e6d9d0f87bduL)), out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

private fun abiIWindowTabSwitchRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WindowTabSwitchRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val tab: windows.ui.shell.WindowTab? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowTabSwitchRequestedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.shell.WindowTab(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7cbc421au, 0x58a4u, 0x568bu, 0xa351f8a947a5aad8uL)
    }
}

private fun abiIWindowTabTearOutRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowTabTearOutRequestedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowTabTearOutRequestedEventArgs_8(self: COpaquePointer?, a0: ULong): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIWindowTabTearOutRequestedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WindowTabTearOutRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val tab: windows.ui.shell.WindowTab? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowTabTearOutRequestedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.shell.WindowTab(it) }
    }
    var windowId: ULong
        get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIWindowTabTearOutRequestedEventArgs_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIWindowTabTearOutRequestedEventArgs_8(ptr, value))
        }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowTabTearOutRequestedEventArgs_9(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x17d66659u, 0x5005u, 0x5eceu, 0x99af566306e73642uL)
    }
}

private fun abiIWindowTabThumbnailRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowTabThumbnailRequestedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowTabThumbnailRequestedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowTabThumbnailRequestedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowTabThumbnailRequestedEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowTabThumbnailRequestedEventArgs_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WindowTabThumbnailRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val tab: windows.ui.shell.WindowTab? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowTabThumbnailRequestedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.shell.WindowTab(it) }
    }
    val requestedSize: windows.graphics.imaging.BitmapSize get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIWindowTabThumbnailRequestedEventArgs_7(ptr, out))
        windows.graphics.imaging.BitmapSize.read(out)
    }
    var image: windows.storage.streams.IRandomAccessStreamReference?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowTabThumbnailRequestedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStreamReference(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
            checkHresult(abiIWindowTabThumbnailRequestedEventArgs_9(ptr, q0))
        }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWindowTabThumbnailRequestedEventArgs_10(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }
    val isCompositedOnWindow: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWindowTabThumbnailRequestedEventArgs_11(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2d558e54u, 0x9c4eu, 0x5abcu, 0xab723350fb4937a0uL)
    }
}

