@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.system.diagnostics.telemetry

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIPlatformTelemetryClientStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPlatformTelemetryClientStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class PlatformTelemetryClient(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun register(id: String): windows.system.diagnostics.telemetry.PlatformTelemetryRegistrationResult? = memScoped {
            val h0 = hstringOf(id)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPlatformTelemetryClientStatics_6(factory("Windows.System.Diagnostics.Telemetry.PlatformTelemetryClient", guidOf(0x9bf3f25du, 0xd5c3u, 0x4eeau, 0x8dbe9c8dbb0d9d8fuL)), h0, out.ptr))
            out.value?.let { windows.system.diagnostics.telemetry.PlatformTelemetryRegistrationResult(it) }
        }
    
        fun register(id: String, settings: windows.system.diagnostics.telemetry.PlatformTelemetryRegistrationSettings?): windows.system.diagnostics.telemetry.PlatformTelemetryRegistrationResult? = memScoped {
            val h0 = hstringOf(id)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPlatformTelemetryClientStatics_7(factory("Windows.System.Diagnostics.Telemetry.PlatformTelemetryClient", guidOf(0x9bf3f25du, 0xd5c3u, 0x4eeau, 0x8dbe9c8dbb0d9d8fuL)), h0, settings?.ptr, out.ptr))
            out.value?.let { windows.system.diagnostics.telemetry.PlatformTelemetryRegistrationResult(it) }
        }
    
    }
}

private fun abiIPlatformTelemetryRegistrationResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PlatformTelemetryRegistrationResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPlatformTelemetryRegistrationResult_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4d8518abu, 0x2292u, 0x49bdu, 0xa15a3d71d2145112uL)
    }
}

private fun abiIPlatformTelemetryRegistrationSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlatformTelemetryRegistrationSettings_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPlatformTelemetryRegistrationSettings_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlatformTelemetryRegistrationSettings_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class PlatformTelemetryRegistrationSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.System.Diagnostics.Telemetry.PlatformTelemetryRegistrationSettings"))
    var storageSize: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPlatformTelemetryRegistrationSettings_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPlatformTelemetryRegistrationSettings_7(ptr, value))
        }
    var uploadQuotaSize: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPlatformTelemetryRegistrationSettings_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPlatformTelemetryRegistrationSettings_9(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x819a8582u, 0xca19u, 0x415eu, 0xbb799c224bfa3a73uL)
    }
}

object PlatformTelemetryRegistrationStatus {
    const val Success: Int = 0
    const val SettingsOutOfRange: Int = 1
    const val UnknownFailure: Int = 2
}

