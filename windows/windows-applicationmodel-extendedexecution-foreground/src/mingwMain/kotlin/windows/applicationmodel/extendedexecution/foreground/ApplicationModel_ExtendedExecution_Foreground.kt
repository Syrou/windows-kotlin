@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.extendedexecution.foreground

import kotlinx.cinterop.*
import windows.runtime.*

object ExtendedExecutionForegroundReason {
    const val Unspecified: Int = 0
    const val SavingData: Int = 1
    const val BackgroundAudio: Int = 2
    const val Unconstrained: Int = 3
}

object ExtendedExecutionForegroundResult {
    const val Allowed: Int = 0
    const val Denied: Int = 1
}

private fun abiIExtendedExecutionForegroundRevokedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ExtendedExecutionForegroundRevokedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val reason: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIExtendedExecutionForegroundRevokedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb07cd940u, 0x9557u, 0xaea4u, 0x2c99bdd56d9be461uL)
    }
}

object ExtendedExecutionForegroundRevokedReason {
    const val Resumed: Int = 0
    const val SystemPolicy: Int = 1
}

private fun abiIExtendedExecutionForegroundSession_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIExtendedExecutionForegroundSession_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_ExtendedExecutionForegroundResult: CValue<GUID> get() = guidOf(0xb18ea00fu, 0x8c20u, 0x5ac2u, 0x92463ef405271f1auL)

private fun abiIExtendedExecutionForegroundSession_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIExtendedExecutionForegroundSession_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIExtendedExecutionForegroundSession_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIClosable_6_3207(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class ExtendedExecutionForegroundSession(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.ExtendedExecution.Foreground.ExtendedExecutionForegroundSession"))
    var description: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIExtendedExecutionForegroundSession_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIExtendedExecutionForegroundSession_7(ptr, h0))
        }
    fun onRevoked(handler: (Inspectable?, windows.applicationmodel.extendedexecution.foreground.ExtendedExecutionForegroundRevokedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0xf874197au, 0xbf19u, 0x5482u, 0x9ab134923de6738duL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.applicationmodel.extendedexecution.foreground.ExtendedExecutionForegroundRevokedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    suspend fun requestExtensionAsync(): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIExtendedExecutionForegroundSession_10(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x7e1dc01u, 0x18bau, 0x596au, 0xb74579f9cde44cccuL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    var reason: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIExtendedExecutionForegroundSession_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIExtendedExecutionForegroundSession_12(ptr, value))
        }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_3207(query(this@ExtendedExecutionForegroundSession.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfbf440e1u, 0x9d10u, 0x4201u, 0xb01ec83275296f2euL)
    }
}

