@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ai.agents.mcp

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIMcpMessageFilterExperimental_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), a4.toInt())

private fun abiIMcpMessageFilterExperimental_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

class IMcpMessageFilterExperimental(ptr: COpaquePointer) : Inspectable(ptr) {
    fun initialize(clientAppUserModelId: String, clientProcessId: UInt, serverIdentity: String, serverName: String, serverProcessId: UInt): Unit = memScoped {
        val h0 = hstringOf(clientAppUserModelId)
        val h2 = hstringOf(serverIdentity)
        val h3 = hstringOf(serverName)
        checkHresult(abiIMcpMessageFilterExperimental_6(ptr, h0, clientProcessId, h2, h3, serverProcessId))
        Unit
    }
    fun onMessage(message: String, direction: Int, filterResponse: windows.ai.agents.mcp.McpMessageFilterResponse?): Unit = memScoped {
        val h0 = hstringOf(message)
        checkHresult(abiIMcpMessageFilterExperimental_7(ptr, h0, direction, filterResponse?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc5f8f821u, 0x895cu, 0x5241u, 0xb45a92e249a7d873uL)
    }
}

private fun abiIMcpMessageFilterExperimental2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4), address(a5))

private fun abiIMcpMessageFilterExperimental2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

class IMcpMessageFilterExperimental2(ptr: COpaquePointer) : Inspectable(ptr) {
    fun initialize(clientProcessIdentifier: String, clientProcessId: UInt, serverProcessIdentifier: String, serverProcessId: UInt, serverId: String): Boolean = memScoped {
        val h0 = hstringOf(clientProcessIdentifier)
        val h2 = hstringOf(serverProcessIdentifier)
        val h4 = hstringOf(serverId)
        val out = alloc<UByteVar>()
        checkHresult(abiIMcpMessageFilterExperimental2_6(ptr, h0, clientProcessId, h2, serverProcessId, h4, out.ptr))
        out.value.toInt() != 0
    }
    fun onMessage(message: String, direction: Int, filterResponse: windows.ai.agents.mcp.McpMessageFilterResponse?): Unit = memScoped {
        val h0 = hstringOf(message)
        checkHresult(abiIMcpMessageFilterExperimental2_7(ptr, h0, direction, filterResponse?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8127e075u, 0x4652u, 0x5645u, 0xb2eb0e5772ee5c6fuL)
    }
}

private fun abiIMcpMessageFilterResponseExperimental_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMcpMessageFilterResponseExperimental_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMcpMessageFilterResponseExperimental_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMcpMessageFilterResponseExperimental_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IMcpMessageFilterResponseExperimental(ptr: COpaquePointer) : Inspectable(ptr) {
    var isAllowed: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMcpMessageFilterResponseExperimental_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMcpMessageFilterResponseExperimental_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var messageIfNotAllowed: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMcpMessageFilterResponseExperimental_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMcpMessageFilterResponseExperimental_9(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe215b5f2u, 0xcb02u, 0x56cfu, 0xaab084aef65d1665uL)
    }
}

private fun abiIMcpMessageFilterResponseExperimental2_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMcpMessageFilterResponseExperimental2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IMcpMessageFilterResponseExperimental2(ptr: COpaquePointer) : Inspectable(ptr) {
    fun allow(): Unit = memScoped {
        checkHresult(abiIMcpMessageFilterResponseExperimental2_6(ptr))
        Unit
    }
    fun reject(reason: String): Unit = memScoped {
        val h0 = hstringOf(reason)
        checkHresult(abiIMcpMessageFilterResponseExperimental2_7(ptr, h0))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10f4b099u, 0x6632u, 0x505au, 0xa638e704c7e47abfuL)
    }
}

object McpMessageDirection {
    const val ClientToServer: Int = 0
    const val ServerToClient: Int = 1
}

class McpMessageFilterResponse(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x363ce02cu, 0x7098u, 0x5e13u, 0xa4087b43e1f452acuL)
    }
}

