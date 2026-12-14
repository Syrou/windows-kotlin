@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.system.remotedesktop.provider

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIPerformLocalActionRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PerformLocalActionRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val action: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPerformLocalActionRequestedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x59359f4fu, 0x862u, 0x53a3u, 0xa3b3c932fb718cdcuL)
    }
}

private fun abiIRemoteDesktopConnectionInfo_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIRemoteDesktopConnectionInfo_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRemoteDesktopConnectionInfo2_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIRemoteDesktopConnectionInfoStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

class RemoteDesktopConnectionInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    fun setConnectionStatus(value0: Int): Unit = memScoped {
        checkHresult(abiIRemoteDesktopConnectionInfo_6(ptr, value0))
        Unit
    }
    fun switchToLocalSession(): Unit = memScoped {
        checkHresult(abiIRemoteDesktopConnectionInfo_7(ptr))
        Unit
    }
    fun performLocalActionFromRemote(action: Int): Unit = memScoped {
        checkHresult(abiIRemoteDesktopConnectionInfo2_6(query(this@RemoteDesktopConnectionInfo.ptr, guidOf(0x871c0b26u, 0x23bfu, 0x5d3cu, 0xbc35a85c405e25e6uL)), action))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x68bd69d6u, 0x6deau, 0x543bu, 0xb737f347919f5093uL)
        fun getForLaunchUri(launchUri: windows.foundation.Uri?, windowId: windows.ui.WindowId): windows.system.remotedesktop.provider.RemoteDesktopConnectionInfo? = memScoped {
            val s1 = allocArray<LongVar>(1)
            windowId.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRemoteDesktopConnectionInfoStatics_6(factory("Windows.System.RemoteDesktop.Provider.RemoteDesktopConnectionInfo", guidOf(0x4a7dc5a1u, 0x3368u, 0x5a75u, 0xbb78807df7ebc439uL)), launchUri?.ptr, byValue(s1, 8L), out.ptr))
            out.value?.let { windows.system.remotedesktop.provider.RemoteDesktopConnectionInfo(it) }
        }
    
    }
}

private fun abiIRemoteDesktopConnectionRemoteInfo_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIClosable_6_20153(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRemoteDesktopConnectionRemoteInfoStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteDesktopConnectionRemoteInfoStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class RemoteDesktopConnectionRemoteInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    fun reportSwitched(): Unit = memScoped {
        checkHresult(abiIRemoteDesktopConnectionRemoteInfo_6(ptr))
        Unit
    }
    fun onSwitchToLocalSessionRequested(handler: (windows.system.remotedesktop.provider.RemoteDesktopConnectionRemoteInfo?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 7, 8, delegate2(guidOf(0xff5f83b6u, 0x18e5u, 0x5787u, 0xbf03974ca9929275uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.system.remotedesktop.provider.RemoteDesktopConnectionRemoteInfo(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPerformLocalActionRequested(handler: (windows.system.remotedesktop.provider.RemoteDesktopConnectionRemoteInfo?, windows.system.remotedesktop.provider.PerformLocalActionRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0x6bf735e4u, 0x8eafu, 0x53acu, 0x90534b2a415428a3uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.system.remotedesktop.provider.RemoteDesktopConnectionRemoteInfo(it) }
            val p1 = lent(a1) { windows.system.remotedesktop.provider.PerformLocalActionRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_20153(query(this@RemoteDesktopConnectionRemoteInfo.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2a3dfa7eu, 0xa7abu, 0x547eu, 0x9a6a4c565bbb8d71uL)
        fun isSwitchSupported(): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIRemoteDesktopConnectionRemoteInfoStatics_6(factory("Windows.System.RemoteDesktop.Provider.RemoteDesktopConnectionRemoteInfo", guidOf(0xb590e64au, 0xe4c9u, 0x53e8u, 0xb83da0db3676246auL)), out.ptr))
            out.value.toInt() != 0
        }
    
        fun getForLaunchUri(launchUri: windows.foundation.Uri?): windows.system.remotedesktop.provider.RemoteDesktopConnectionRemoteInfo? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRemoteDesktopConnectionRemoteInfoStatics_7(factory("Windows.System.RemoteDesktop.Provider.RemoteDesktopConnectionRemoteInfo", guidOf(0xb590e64au, 0xe4c9u, 0x53e8u, 0xb83da0db3676246auL)), launchUri?.ptr, out.ptr))
            out.value?.let { windows.system.remotedesktop.provider.RemoteDesktopConnectionRemoteInfo(it) }
        }
    
    }
}

object RemoteDesktopConnectionStatus {
    const val Connecting: Int = 0
    const val Connected: Int = 1
    const val UserInputNeeded: Int = 2
    const val Disconnected: Int = 3
}

private fun abiIRemoteDesktopInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteDesktopInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteDesktopInfoFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class RemoteDesktopInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(id: String, displayName: String) : this(newRemoteDesktopInfo0(id, displayName))
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteDesktopInfo_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteDesktopInfo_7(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd185bb25u, 0x2f1eu, 0x5098u, 0xb9e0f46d6358c5c4uL)
    }
}

private fun newRemoteDesktopInfo0(id: String, displayName: String): COpaquePointer = memScoped {
    val h0 = hstringOf(id)
    val h1 = hstringOf(displayName)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIRemoteDesktopInfoFactory_6(factory("Windows.System.RemoteDesktop.Provider.RemoteDesktopInfo", guidOf(0xad0e8d58u, 0xb56fu, 0x5a8bu, 0xb4198002ee0c5ee9uL)), h0, h1, out.ptr))
    out.value!!
}

object RemoteDesktopLocalAction {
    const val ShowBluetoothSettings: Int = 0
    const val ShowSystemSoundSettings: Int = 1
    const val ShowSystemDisplaySettings: Int = 2
    const val ShowSystemAccountSettings: Int = 3
    const val ShowLocalSettings: Int = 4
}

val IID_IVector_RemoteDesktopInfo: CValue<GUID> get() = guidOf(0xd009032u, 0xec6bu, 0x5789u, 0x9a69eb769e0a1644uL)

private fun abiIVector_1_6_20159(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_20160(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_RemoteDesktopInfo: CValue<GUID> get() = guidOf(0x6ef3e49u, 0x753eu, 0x57deu, 0xa409c3852f347c90uL)

private fun abiIVectorView_1_6_20161(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_20162(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_RemoteDesktopInfo(ptr: COpaquePointer) : ComVector<windows.system.remotedesktop.provider.RemoteDesktopInfo?>(ptr) {
    override operator fun get(index: UInt): windows.system.remotedesktop.provider.RemoteDesktopInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_20161(ptr, index, out.ptr))
        out.value?.let { windows.system.remotedesktop.provider.RemoteDesktopInfo(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_20162(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6ef3e49u, 0x753eu, 0x57deu, 0xa409c3852f347c90uL)
    }
}

private fun abiIVector_1_8_20163(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_20164(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_20165(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_20166(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_20167(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_20168(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_20169(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_RemoteDesktopInfo(ptr: COpaquePointer) : ComVector<windows.system.remotedesktop.provider.RemoteDesktopInfo?>(ptr) {
    override operator fun get(index: UInt): windows.system.remotedesktop.provider.RemoteDesktopInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_20159(ptr, index, out.ptr))
        out.value?.let { windows.system.remotedesktop.provider.RemoteDesktopInfo(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_20160(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.system.remotedesktop.provider.IVectorView_RemoteDesktopInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_20163(ptr, out.ptr))
        out.value?.let { windows.system.remotedesktop.provider.IVectorView_RemoteDesktopInfo(it) }
    }
    operator fun set(index: UInt, value0: windows.system.remotedesktop.provider.RemoteDesktopInfo?): Unit = memScoped {
        checkHresult(abiIVector_1_10_20164(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.system.remotedesktop.provider.RemoteDesktopInfo?): Unit = memScoped {
        checkHresult(abiIVector_1_11_20165(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_20166(ptr, index))
        Unit
    }
    fun append(value0: windows.system.remotedesktop.provider.RemoteDesktopInfo?): Unit = memScoped {
        checkHresult(abiIVector_1_13_20167(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_20168(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_20169(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd009032u, 0xec6bu, 0x5789u, 0x9a69eb769e0a1644uL)
    }
}

private fun abiIRemoteDesktopRegistrarStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteDesktopRegistrarStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RemoteDesktopRegistrar(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val desktopInfos: windows.system.remotedesktop.provider.IVector_RemoteDesktopInfo? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRemoteDesktopRegistrarStatics_6(factory("Windows.System.RemoteDesktop.Provider.RemoteDesktopRegistrar", guidOf(0x687c2750u, 0x46d9u, 0x5de3u, 0x8dc384a9202cecfbuL)), out.ptr))
            out.value?.let { windows.system.remotedesktop.provider.IVector_RemoteDesktopInfo(it) }
        }
    
        fun isSwitchToLocalSessionEnabled(): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIRemoteDesktopRegistrarStatics_7(factory("Windows.System.RemoteDesktop.Provider.RemoteDesktopRegistrar", guidOf(0x687c2750u, 0x46d9u, 0x5de3u, 0x8dc384a9202cecfbuL)), out.ptr))
            out.value.toInt() != 0
        }
    
        fun onConnectionCenterRequested(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.System.RemoteDesktop.Provider.RemoteDesktopRegistrar", guidOf(0x4139976du, 0x4f8eu, 0x5bb4u, 0xb953d6447cac4e5fuL)), 6, 7, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
    }
}

