@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.geolocation.provider

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIGeolocationProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeolocationProvider_7(self: COpaquePointer?, a0: Long, a1: Int, a2: Double, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Double, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

private fun abiIGeolocationProvider_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class GeolocationProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.Geolocation.Provider.GeolocationProvider"))
    val isOverridden: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGeolocationProvider_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun setOverridePosition(newPosition: windows.devices.geolocation.BasicGeoposition, positionSource: Int, accuracyInMeters: Double): Int = memScoped {
        val s0 = allocArray<LongVar>(3)
        newPosition.write(s0)
        val out = alloc<IntVar>()
        checkHresult(abiIGeolocationProvider_7(ptr, byValue(s0, 24L), positionSource, accuracyInMeters, out.ptr))
        out.value
    }
    fun clearOverridePosition(): Unit = memScoped {
        checkHresult(abiIGeolocationProvider_8(ptr))
        Unit
    }
    fun onIsOverriddenChanged(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe4cf071du, 0x3f64u, 0x509fu, 0x8dc20b74a059829duL)
    }
}

object LocationOverrideStatus {
    const val Success: Int = 0
    const val AccessDenied: Int = 1
    const val AlreadyStarted: Int = 2
    const val Other: Int = 3
}

