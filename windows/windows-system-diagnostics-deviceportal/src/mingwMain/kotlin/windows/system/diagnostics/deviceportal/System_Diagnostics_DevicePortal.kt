@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.system.diagnostics.deviceportal

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIDevicePortalWebSocketConnection_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDevicePortalWebSocketConnection_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiIDevicePortalWebSocketConnection_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: UInt, a4: UInt, a5: Int, a6: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3.toInt(), a4.toInt(), a5, address(a6))

private fun abiIDevicePortalWebSocketConnection_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDevicePortalWebSocketConnection_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: UByte, a4: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3.toInt(), address(a4))

private fun abiIDevicePortalConnectionStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class DevicePortalConnection(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onClosed(handler: (windows.system.diagnostics.deviceportal.DevicePortalConnection?, windows.system.diagnostics.deviceportal.DevicePortalConnectionClosedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x2aad93a8u, 0x52fau, 0x54b3u, 0x955615d651208b3fuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.system.diagnostics.deviceportal.DevicePortalConnection(it) }
            val p1 = lent(a1) { windows.system.diagnostics.deviceportal.DevicePortalConnectionClosedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onRequestReceived(handler: (windows.system.diagnostics.deviceportal.DevicePortalConnection?, windows.system.diagnostics.deviceportal.DevicePortalConnectionRequestReceivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0xd8e33ff8u, 0x8ac4u, 0x5fd9u, 0xb1848ae87d828eb9uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.system.diagnostics.deviceportal.DevicePortalConnection(it) }
            val p1 = lent(a1) { windows.system.diagnostics.deviceportal.DevicePortalConnectionRequestReceivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun getServerMessageWebSocketForRequest(request: windows.web.http.HttpRequestMessage?): windows.networking.sockets.ServerMessageWebSocket? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDevicePortalWebSocketConnection_6(query(this@DevicePortalConnection.ptr, guidOf(0x67657920u, 0xd65au, 0x42f0u, 0xaef4787808098b7buL)), request?.ptr, out.ptr))
        out.value?.let { windows.networking.sockets.ServerMessageWebSocket(it) }
    }
    fun getServerMessageWebSocketForRequest(request: windows.web.http.HttpRequestMessage?, messageType: Int, protocol: String): windows.networking.sockets.ServerMessageWebSocket? = memScoped {
        val h2 = hstringOf(protocol)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDevicePortalWebSocketConnection_7(query(this@DevicePortalConnection.ptr, guidOf(0x67657920u, 0xd65au, 0x42f0u, 0xaef4787808098b7buL)), request?.ptr, messageType, h2, out.ptr))
        out.value?.let { windows.networking.sockets.ServerMessageWebSocket(it) }
    }
    fun getServerMessageWebSocketForRequest(request: windows.web.http.HttpRequestMessage?, messageType: Int, protocol: String, outboundBufferSizeInBytes: UInt, maxMessageSize: UInt, receiveMode: Int): windows.networking.sockets.ServerMessageWebSocket? = memScoped {
        val h2 = hstringOf(protocol)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDevicePortalWebSocketConnection_8(query(this@DevicePortalConnection.ptr, guidOf(0x67657920u, 0xd65au, 0x42f0u, 0xaef4787808098b7buL)), request?.ptr, messageType, h2, outboundBufferSizeInBytes, maxMessageSize, receiveMode, out.ptr))
        out.value?.let { windows.networking.sockets.ServerMessageWebSocket(it) }
    }
    fun getServerStreamWebSocketForRequest(request: windows.web.http.HttpRequestMessage?): windows.networking.sockets.ServerStreamWebSocket? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDevicePortalWebSocketConnection_9(query(this@DevicePortalConnection.ptr, guidOf(0x67657920u, 0xd65au, 0x42f0u, 0xaef4787808098b7buL)), request?.ptr, out.ptr))
        out.value?.let { windows.networking.sockets.ServerStreamWebSocket(it) }
    }
    fun getServerStreamWebSocketForRequest(request: windows.web.http.HttpRequestMessage?, protocol: String, outboundBufferSizeInBytes: UInt, noDelay: Boolean): windows.networking.sockets.ServerStreamWebSocket? = memScoped {
        val h1 = hstringOf(protocol)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDevicePortalWebSocketConnection_10(query(this@DevicePortalConnection.ptr, guidOf(0x67657920u, 0xd65au, 0x42f0u, 0xaef4787808098b7buL)), request?.ptr, h1, outboundBufferSizeInBytes, (if (noDelay) 1 else 0).toUByte(), out.ptr))
        out.value?.let { windows.networking.sockets.ServerStreamWebSocket(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf447f51u, 0x1198u, 0x4da1u, 0x8d54bdef393e09b6uL)
        fun getForAppServiceConnection(appServiceConnection: windows.applicationmodel.appservice.AppServiceConnection?): windows.system.diagnostics.deviceportal.DevicePortalConnection? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDevicePortalConnectionStatics_6(factory("Windows.System.Diagnostics.DevicePortal.DevicePortalConnection", guidOf(0x4bbe31e7u, 0xe9b9u, 0x4645u, 0x8feda53eea0edbd6uL)), appServiceConnection?.ptr, out.ptr))
            out.value?.let { windows.system.diagnostics.deviceportal.DevicePortalConnection(it) }
        }
    
    }
}

private fun abiIDevicePortalConnectionClosedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DevicePortalConnectionClosedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val reason: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDevicePortalConnectionClosedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfcf70e38u, 0x7032u, 0x428cu, 0x9f50945c15a9f0cbuL)
    }
}

object DevicePortalConnectionClosedReason {
    const val Unknown: Int = 0
    const val ResourceLimitsExceeded: Int = 1
    const val ProtocolError: Int = 2
    const val NotAuthorized: Int = 3
    const val UserNotPresent: Int = 4
    const val ServiceTerminated: Int = 5
}

private fun abiIDevicePortalConnectionRequestReceivedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDevicePortalConnectionRequestReceivedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDevicePortalWebSocketConnectionRequestReceivedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

private fun abiIVectorView_1_6_19975(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_19976(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_19975(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_19976(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIDevicePortalWebSocketConnectionRequestReceivedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDevicePortalWebSocketConnectionRequestReceivedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DevicePortalConnectionRequestReceivedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val requestMessage: windows.web.http.HttpRequestMessage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDevicePortalConnectionRequestReceivedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.web.http.HttpRequestMessage(it) }
    }
    val responseMessage: windows.web.http.HttpResponseMessage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDevicePortalConnectionRequestReceivedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.web.http.HttpResponseMessage(it) }
    }
    val isWebSocketUpgradeRequest: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDevicePortalWebSocketConnectionRequestReceivedEventArgs_6(query(this@DevicePortalConnectionRequestReceivedEventArgs.ptr, guidOf(0x79fdcabau, 0x175cu, 0x4739u, 0x9f74dda797c35b3fuL)), out.ptr))
        out.value.toInt() != 0
    }
    val webSocketProtocolsRequested: windows.system.diagnostics.deviceportal.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDevicePortalWebSocketConnectionRequestReceivedEventArgs_7(query(this@DevicePortalConnectionRequestReceivedEventArgs.ptr, guidOf(0x79fdcabau, 0x175cu, 0x4739u, 0x9f74dda797c35b3fuL)), out.ptr))
        out.value?.let { windows.system.diagnostics.deviceportal.IVectorView_String(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDevicePortalWebSocketConnectionRequestReceivedEventArgs_8(query(this@DevicePortalConnectionRequestReceivedEventArgs.ptr, guidOf(0x79fdcabau, 0x175cu, 0x4739u, 0x9f74dda797c35b3fuL)), out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x64dae045u, 0x6fdau, 0x4459u, 0x9ebdecce22e38559uL)
    }
}

