@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.system.remotedesktop.input

import kotlinx.cinterop.*
import windows.runtime.*

object RemoteKeyEventAttributes {
    const val None: Int = 0
    const val KeyUp: Int = 1
    const val Repeat: Int = 2
    const val Extended: Int = 4
    const val Extended1: Int = 8
}

private fun abiIRemoteTextConnection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteTextConnection_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRemoteTextConnection_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRemoteTextConnection_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRemoteTextConnection2_6(self: COpaquePointer?, a0: UShort, a1: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIClosable_6_20146(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class RemoteTextConnection(ptr: COpaquePointer) : Inspectable(ptr) {
    var isEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRemoteTextConnection_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIRemoteTextConnection_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun registerThread(threadId: UInt): Unit = memScoped {
        checkHresult(abiIRemoteTextConnection_8(ptr, threadId))
        Unit
    }
    fun unregisterThread(threadId: UInt): Unit = memScoped {
        checkHresult(abiIRemoteTextConnection_9(ptr, threadId))
        Unit
    }
    fun reportPredictedKeyEvent(scanCode: UShort, attributes: UInt): Unit = memScoped {
        checkHresult(abiIRemoteTextConnection2_6(query(this@RemoteTextConnection.ptr, guidOf(0x5f99345u, 0x84c8u, 0x56c5u, 0x934f73ea00f8c2d5uL)), scanCode, attributes))
        Unit
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_20146(query(this@RemoteTextConnection.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4e7bb02au, 0x183eu, 0x5e66u, 0xb5e43e6e5c570cf1uL)
    }
}

object RemoteTextConnectionOptions {
    const val None: Int = 0
    const val EnablePredictedKeyReporting: Int = 1
}

