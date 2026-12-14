@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.shell.companionwindows

import kotlinx.cinterop.*
import windows.runtime.*

val IID_IAsyncOperation_CompanionWindowRequestResult: CValue<GUID> get() = guidOf(0x71d91c43u, 0xb325u, 0x5c8au, 0x815e168c1119a2e6uL)

private fun abiICompanionWindowCoordinator_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICompanionWindowCoordinator_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICompanionWindowCoordinator_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompanionWindowCoordinatorStatics_6(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

class CompanionWindowCoordinator(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun requestWindowFromAppAsync(appId: String): windows.ui.shell.companionwindows.CompanionWindowRequestResult? {
        val operation = memScoped {
            val h0 = hstringOf(appId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICompanionWindowCoordinator_6(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf9532e40u, 0xaa97u, 0x5a3du, 0x9d0f42906673448buL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.ui.shell.companionwindows.CompanionWindowRequestResult(it) }
            }
        }
    }
    fun detachCompanionWindow(): Unit = memScoped {
        checkHresult(abiICompanionWindowCoordinator_7(ptr))
        Unit
    }
    val companionWindowId: windows.ui.WindowId get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICompanionWindowCoordinator_8(ptr, out))
        windows.ui.WindowId.read(out)
    }
    fun onChanged(handler: (windows.ui.shell.companionwindows.CompanionWindowCoordinator?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0xc7413260u, 0x4a0du, 0x50d6u, 0xbbf85f0854315716uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.shell.companionwindows.CompanionWindowCoordinator(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5620e87u, 0xb0f7u, 0x59bau, 0xb3a5d614bdc1ebe3uL)
        fun getForWindow(windowId: windows.ui.WindowId): windows.ui.shell.companionwindows.CompanionWindowCoordinator? = memScoped {
            val s0 = allocArray<LongVar>(1)
            windowId.write(s0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICompanionWindowCoordinatorStatics_6(factory("Windows.UI.Shell.CompanionWindows.CompanionWindowCoordinator", guidOf(0x964022fau, 0x380eu, 0x518cu, 0xbfc80f3b84fafea3uL)), byValue(s0, 8L), out.ptr))
            out.value?.let { windows.ui.shell.companionwindows.CompanionWindowCoordinator(it) }
        }
    
    }
}

private fun abiICompanionWindowRequest_6(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICompanionWindowRequest_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICompanionWindowRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompanionWindowRequest_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompanionWindowRequestStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class CompanionWindowRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    fun accept(windowId: windows.ui.WindowId): windows.ui.shell.companionwindows.CompanionWindowCoordinator? = memScoped {
        val s0 = allocArray<LongVar>(1)
        windowId.write(s0)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompanionWindowRequest_6(ptr, byValue(s0, 8L), out.ptr))
        out.value?.let { windows.ui.shell.companionwindows.CompanionWindowCoordinator(it) }
    }
    fun reject(): Unit = memScoped {
        checkHresult(abiICompanionWindowRequest_7(ptr))
        Unit
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompanionWindowRequest_8(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }
    val requestingWindowId: windows.ui.WindowId get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICompanionWindowRequest_9(ptr, out))
        windows.ui.WindowId.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd92c351au, 0x2d66u, 0x59a8u, 0xb34578489562c4d8uL)
        fun getFromLaunchUri(launchUri: windows.foundation.Uri?): windows.ui.shell.companionwindows.CompanionWindowRequest? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICompanionWindowRequestStatics_6(factory("Windows.UI.Shell.CompanionWindows.CompanionWindowRequest", guidOf(0x585e4544u, 0xd474u, 0x506au, 0x96c23597a44882dauL)), launchUri?.ptr, out.ptr))
            out.value?.let { windows.ui.shell.companionwindows.CompanionWindowRequest(it) }
        }
    
    }
}

private fun abiICompanionWindowRequestResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompanionWindowRequestResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompanionWindowRequestResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompanionWindowRequestResult_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CompanionWindowRequestResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val succeeded: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICompanionWindowRequestResult_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICompanionWindowRequestResult_7(ptr, out.ptr))
        out.value
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICompanionWindowRequestResult_8(ptr, out))
        windows.foundation.HResult.read(out)
    }
    val companionWindowId: windows.ui.WindowId get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICompanionWindowRequestResult_9(ptr, out))
        windows.ui.WindowId.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd728d2efu, 0xe6d4u, 0x5cc0u, 0x9ff420c17a2ce72duL)
    }
}

object CompanionWindowRequestResultStatus {
    const val Success: Int = 0
    const val UnknownFailure: Int = 1
    const val RegistrationNotFound: Int = 2
    const val ActivationTimedOut: Int = 3
    const val RejectedByCompanionApp: Int = 4
}

