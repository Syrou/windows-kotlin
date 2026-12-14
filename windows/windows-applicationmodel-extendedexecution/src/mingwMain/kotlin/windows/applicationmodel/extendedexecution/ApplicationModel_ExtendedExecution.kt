@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.extendedexecution

import kotlinx.cinterop.*
import windows.runtime.*

object ExtendedExecutionReason {
    const val Unspecified: Int = 0
    const val LocationTracking: Int = 1
    const val SavingData: Int = 2
}

object ExtendedExecutionResult {
    const val Allowed: Int = 0
    const val Denied: Int = 1
}

private fun abiIExtendedExecutionRevokedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ExtendedExecutionRevokedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val reason: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIExtendedExecutionRevokedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbfbc9f16u, 0x63b5u, 0x4c0bu, 0xaad6828af5373ec3uL)
    }
}

object ExtendedExecutionRevokedReason {
    const val Resumed: Int = 0
    const val SystemPolicy: Int = 1
}

private fun abiIExtendedExecutionSession_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIExtendedExecutionSession_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIExtendedExecutionSession_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIExtendedExecutionSession_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIExtendedExecutionSession_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIExtendedExecutionSession_11(self: COpaquePointer?, a0: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

val IID_IAsyncOperation_ExtendedExecutionResult: CValue<GUID> get() = guidOf(0x1dbb1bc9u, 0x6cd7u, 0x5947u, 0x8cd129632b5aa950uL)

private fun abiIExtendedExecutionSession_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosable_6_3200(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class ExtendedExecutionSession(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.ExtendedExecution.ExtendedExecutionSession"))
    var reason: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIExtendedExecutionSession_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIExtendedExecutionSession_7(ptr, value))
        }
    var description: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIExtendedExecutionSession_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIExtendedExecutionSession_9(ptr, h0))
        }
    var percentProgress: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIExtendedExecutionSession_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIExtendedExecutionSession_11(ptr, value))
        }
    fun onRevoked(handler: (Inspectable?, windows.applicationmodel.extendedexecution.ExtendedExecutionRevokedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0xb6d68d9cu, 0x9546u, 0x50b3u, 0x8af69c985a372ba8uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.applicationmodel.extendedexecution.ExtendedExecutionRevokedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    suspend fun requestExtensionAsync(): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIExtendedExecutionSession_14(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x873c5c7au, 0xc638u, 0x5a33u, 0x9b03215c72471663uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_3200(query(this@ExtendedExecutionSession.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaf908a2du, 0x118bu, 0x48f1u, 0x93080c4fc41e200fuL)
    }
}

