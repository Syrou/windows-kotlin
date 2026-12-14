@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.media.appbroadcasting

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIAppBroadcastingMonitor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppBroadcastingMonitor(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.AppBroadcasting.AppBroadcastingMonitor"))
    val isCurrentAppBroadcasting: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppBroadcastingMonitor_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun onIsCurrentAppBroadcastingChanged(handler: (windows.media.appbroadcasting.AppBroadcastingMonitor?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 7, 8, delegate2(guidOf(0xdc64118bu, 0x4f9u, 0x5161u, 0xa7c0e6a96070a8d1uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.appbroadcasting.AppBroadcastingMonitor(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf95a68u, 0x8907u, 0x48a0u, 0xb8ef24d208137542uL)
    }
}

private fun abiIAppBroadcastingStatus_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastingStatus_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppBroadcastingStatus(ptr: COpaquePointer) : Inspectable(ptr) {
    val canStartBroadcast: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppBroadcastingStatus_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val details: windows.media.appbroadcasting.AppBroadcastingStatusDetails? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastingStatus_7(ptr, out.ptr))
        out.value?.let { windows.media.appbroadcasting.AppBroadcastingStatusDetails(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1225e4dfu, 0x3a1u, 0x42f8u, 0x8b80c9228cd9cf2euL)
    }
}

private fun abiIAppBroadcastingStatusDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastingStatusDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastingStatusDetails_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastingStatusDetails_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastingStatusDetails_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastingStatusDetails_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastingStatusDetails_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastingStatusDetails_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppBroadcastingStatusDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val isAnyAppBroadcasting: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppBroadcastingStatusDetails_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isCaptureResourceUnavailable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppBroadcastingStatusDetails_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isGameStreamInProgress: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppBroadcastingStatusDetails_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isGpuConstrained: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppBroadcastingStatusDetails_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isAppInactive: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppBroadcastingStatusDetails_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isBlockedForApp: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppBroadcastingStatusDetails_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isDisabledByUser: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppBroadcastingStatusDetails_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isDisabledBySystem: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppBroadcastingStatusDetails_13(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x69dada4u, 0xb573u, 0x4e3cu, 0x8e191bafacd09713uL)
    }
}

private fun abiIAppBroadcastingUI_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastingUI_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAppBroadcastingUIStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppBroadcastingUIStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class AppBroadcastingUI(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getStatus(): windows.media.appbroadcasting.AppBroadcastingStatus? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppBroadcastingUI_6(ptr, out.ptr))
        out.value?.let { windows.media.appbroadcasting.AppBroadcastingStatus(it) }
    }
    fun showBroadcastUI(): Unit = memScoped {
        checkHresult(abiIAppBroadcastingUI_7(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe56f9f8fu, 0xee99u, 0x4dcau, 0xa3c370af3db44f5fuL)
        fun getDefault(): windows.media.appbroadcasting.AppBroadcastingUI? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppBroadcastingUIStatics_6(factory("Windows.Media.AppBroadcasting.AppBroadcastingUI", guidOf(0x55a8a79du, 0x23cbu, 0x4579u, 0x9c34886fe02c045auL)), out.ptr))
            out.value?.let { windows.media.appbroadcasting.AppBroadcastingUI(it) }
        }
    
        fun getForUser(user: windows.system.User?): windows.media.appbroadcasting.AppBroadcastingUI? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppBroadcastingUIStatics_7(factory("Windows.Media.AppBroadcasting.AppBroadcastingUI", guidOf(0x55a8a79du, 0x23cbu, 0x4579u, 0x9c34886fe02c045auL)), user?.ptr, out.ptr))
            out.value?.let { windows.media.appbroadcasting.AppBroadcastingUI(it) }
        }
    
    }
}

