@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.geolocation.geofencing

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIGeofence_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeofence_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeofence_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeofence_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeofence_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeofence_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeofence_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeofenceFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIGeofenceFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: UByte, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3.toInt(), address(a4))

private fun abiIGeofenceFactory_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: UByte, a4: Long, a5: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3.toInt(), a4, address(a5))

private fun abiIGeofenceFactory_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: UByte, a4: Long, a5: Long, a6: Long, a7: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3.toInt(), a4, a5, a6, address(a7))

class Geofence(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(id: String, geoshape: Inspectable?) : this(newGeofence0(id, geoshape))
    constructor(id: String, geoshape: Inspectable?, monitoredStates: UInt, singleUse: Boolean) : this(newGeofence1(id, geoshape, monitoredStates, singleUse))
    constructor(id: String, geoshape: Inspectable?, monitoredStates: UInt, singleUse: Boolean, dwellTime: windows.foundation.TimeSpan) : this(newGeofence2(id, geoshape, monitoredStates, singleUse, dwellTime))
    constructor(id: String, geoshape: Inspectable?, monitoredStates: UInt, singleUse: Boolean, dwellTime: windows.foundation.TimeSpan, startTime: windows.foundation.DateTime, duration: windows.foundation.TimeSpan) : this(newGeofence3(id, geoshape, monitoredStates, singleUse, dwellTime, startTime, duration))
    val startTime: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIGeofence_6(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val duration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIGeofence_7(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val dwellTime: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIGeofence_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGeofence_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val monitoredStates: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIGeofence_10(ptr, out.ptr))
        out.value
    }
    val geoshape: windows.devices.geolocation.IGeoshape? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGeofence_11(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.IGeoshape(it) }
    }
    val singleUse: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGeofence_12(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9c090823u, 0xedb8u, 0x47e0u, 0x82455bf61d321f2duL)
    }
}

private fun newGeofence0(id: String, geoshape: Inspectable?): COpaquePointer = memScoped {
    val h0 = hstringOf(id)
    val q1 = geoshape?.let { query(it.ptr, guidOf(0xc99ca2afu, 0xc729u, 0x43c1u, 0x8fabd6dec914df7euL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIGeofenceFactory_6(factory("Windows.Devices.Geolocation.Geofencing.Geofence", guidOf(0x841f624bu, 0x325fu, 0x4b90u, 0xbca72b8022a93796uL)), h0, q1, out.ptr))
    out.value!!
}

private fun newGeofence1(id: String, geoshape: Inspectable?, monitoredStates: UInt, singleUse: Boolean): COpaquePointer = memScoped {
    val h0 = hstringOf(id)
    val q1 = geoshape?.let { query(it.ptr, guidOf(0xc99ca2afu, 0xc729u, 0x43c1u, 0x8fabd6dec914df7euL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIGeofenceFactory_7(factory("Windows.Devices.Geolocation.Geofencing.Geofence", guidOf(0x841f624bu, 0x325fu, 0x4b90u, 0xbca72b8022a93796uL)), h0, q1, monitoredStates, (if (singleUse) 1 else 0).toUByte(), out.ptr))
    out.value!!
}

private fun newGeofence2(id: String, geoshape: Inspectable?, monitoredStates: UInt, singleUse: Boolean, dwellTime: windows.foundation.TimeSpan): COpaquePointer = memScoped {
    val h0 = hstringOf(id)
    val q1 = geoshape?.let { query(it.ptr, guidOf(0xc99ca2afu, 0xc729u, 0x43c1u, 0x8fabd6dec914df7euL)) }
    val s4 = allocArray<LongVar>(1)
    dwellTime.write(s4)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIGeofenceFactory_8(factory("Windows.Devices.Geolocation.Geofencing.Geofence", guidOf(0x841f624bu, 0x325fu, 0x4b90u, 0xbca72b8022a93796uL)), h0, q1, monitoredStates, (if (singleUse) 1 else 0).toUByte(), byValue(s4, 8L), out.ptr))
    out.value!!
}

private fun newGeofence3(id: String, geoshape: Inspectable?, monitoredStates: UInt, singleUse: Boolean, dwellTime: windows.foundation.TimeSpan, startTime: windows.foundation.DateTime, duration: windows.foundation.TimeSpan): COpaquePointer = memScoped {
    val h0 = hstringOf(id)
    val q1 = geoshape?.let { query(it.ptr, guidOf(0xc99ca2afu, 0xc729u, 0x43c1u, 0x8fabd6dec914df7euL)) }
    val s4 = allocArray<LongVar>(1)
    dwellTime.write(s4)
    val s5 = allocArray<LongVar>(1)
    startTime.write(s5)
    val s6 = allocArray<LongVar>(1)
    duration.write(s6)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIGeofenceFactory_9(factory("Windows.Devices.Geolocation.Geofencing.Geofence", guidOf(0x841f624bu, 0x325fu, 0x4b90u, 0xbca72b8022a93796uL)), h0, q1, monitoredStates, (if (singleUse) 1 else 0).toUByte(), byValue(s4, 8L), byValue(s5, 8L), byValue(s6, 8L), out.ptr))
    out.value!!
}

private fun abiIGeofenceMonitor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_Geofence: CValue<GUID> get() = guidOf(0x96dc936u, 0x5f66u, 0x5c6eu, 0x95ceef5541fbf4c4uL)

private fun abiIVector_1_6_5958(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_5959(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_Geofence: CValue<GUID> get() = guidOf(0xd8039acau, 0x1a45u, 0x5d13u, 0x8cfd4900c22b8ef1uL)

private fun abiIVectorView_1_6_5960(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_5961(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_Geofence(ptr: COpaquePointer) : ComVector<windows.devices.geolocation.geofencing.Geofence?>(ptr) {
    override operator fun get(index: UInt): windows.devices.geolocation.geofencing.Geofence? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_5960(ptr, index, out.ptr))
        out.value?.let { windows.devices.geolocation.geofencing.Geofence(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_5961(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd8039acau, 0x1a45u, 0x5d13u, 0x8cfd4900c22b8ef1uL)
    }
}

private fun abiIVector_1_8_5962(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_5963(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_5964(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_5965(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_5966(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_5967(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_5968(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_Geofence(ptr: COpaquePointer) : ComVector<windows.devices.geolocation.geofencing.Geofence?>(ptr) {
    override operator fun get(index: UInt): windows.devices.geolocation.geofencing.Geofence? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_5958(ptr, index, out.ptr))
        out.value?.let { windows.devices.geolocation.geofencing.Geofence(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_5959(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.devices.geolocation.geofencing.IVectorView_Geofence? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_5962(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.geofencing.IVectorView_Geofence(it) }
    }
    operator fun set(index: UInt, value0: windows.devices.geolocation.geofencing.Geofence?): Unit = memScoped {
        checkHresult(abiIVector_1_10_5963(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.devices.geolocation.geofencing.Geofence?): Unit = memScoped {
        checkHresult(abiIVector_1_11_5964(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_5965(ptr, index))
        Unit
    }
    fun append(value0: windows.devices.geolocation.geofencing.Geofence?): Unit = memScoped {
        checkHresult(abiIVector_1_13_5966(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_5967(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_5968(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96dc936u, 0x5f66u, 0x5c6eu, 0x95ceef5541fbf4c4uL)
    }
}

private fun abiIGeofenceMonitor_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeofenceMonitor_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_GeofenceStateChangeReport: CValue<GUID> get() = guidOf(0xea91593du, 0xecf4u, 0x5041u, 0x86f2837a282c4d94uL)

class IVectorView_GeofenceStateChangeReport(ptr: COpaquePointer) : ComVector<windows.devices.geolocation.geofencing.GeofenceStateChangeReport?>(ptr) {
    override operator fun get(index: UInt): windows.devices.geolocation.geofencing.GeofenceStateChangeReport? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_5960(ptr, index, out.ptr))
        out.value?.let { windows.devices.geolocation.geofencing.GeofenceStateChangeReport(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_5961(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xea91593du, 0xecf4u, 0x5041u, 0x86f2837a282c4d94uL)
    }
}

private fun abiIGeofenceMonitor_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeofenceMonitorStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GeofenceMonitor(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGeofenceMonitor_6(ptr, out.ptr))
        out.value
    }
    val geofences: windows.devices.geolocation.geofencing.IVector_Geofence? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGeofenceMonitor_7(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.geofencing.IVector_Geofence(it) }
    }
    val lastKnownGeoposition: windows.devices.geolocation.Geoposition? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGeofenceMonitor_8(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.Geoposition(it) }
    }
    fun onGeofenceStateChanged(handler: (windows.devices.geolocation.geofencing.GeofenceMonitor?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0xecc5af2cu, 0xe47au, 0x59ceu, 0x86be9c3066fe26f7uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.geolocation.geofencing.GeofenceMonitor(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun readReports(): windows.devices.geolocation.geofencing.IVectorView_GeofenceStateChangeReport? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGeofenceMonitor_11(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.geofencing.IVectorView_GeofenceStateChangeReport(it) }
    }
    fun onStatusChanged(handler: (windows.devices.geolocation.geofencing.GeofenceMonitor?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0xecc5af2cu, 0xe47au, 0x59ceu, 0x86be9c3066fe26f7uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.geolocation.geofencing.GeofenceMonitor(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c0f5f78u, 0x1c1fu, 0x4621u, 0xbbbd833b92247226uL)
        val current: windows.devices.geolocation.geofencing.GeofenceMonitor? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGeofenceMonitorStatics_6(factory("Windows.Devices.Geolocation.Geofencing.GeofenceMonitor", guidOf(0x2dd32fcfu, 0x7e75u, 0x4899u, 0xace32bd0a65cce06uL)), out.ptr))
            out.value?.let { windows.devices.geolocation.geofencing.GeofenceMonitor(it) }
        }
    
    }
}

object GeofenceMonitorStatus {
    const val Ready: Int = 0
    const val Initializing: Int = 1
    const val NoData: Int = 2
    const val Disabled: Int = 3
    const val NotInitialized: Int = 4
    const val NotAvailable: Int = 5
}

object GeofenceRemovalReason {
    const val Used: Int = 0
    const val Expired: Int = 1
}

object GeofenceState {
    const val None: Int = 0
    const val Entered: Int = 1
    const val Exited: Int = 2
    const val Removed: Int = 4
}

private fun abiIGeofenceStateChangeReport_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeofenceStateChangeReport_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeofenceStateChangeReport_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeofenceStateChangeReport_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GeofenceStateChangeReport(ptr: COpaquePointer) : Inspectable(ptr) {
    val newState: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIGeofenceStateChangeReport_6(ptr, out.ptr))
        out.value
    }
    val geofence: windows.devices.geolocation.geofencing.Geofence? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGeofenceStateChangeReport_7(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.geofencing.Geofence(it) }
    }
    val geoposition: windows.devices.geolocation.Geoposition? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGeofenceStateChangeReport_8(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.Geoposition(it) }
    }
    val removalReason: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGeofenceStateChangeReport_9(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9a243c18u, 0x2464u, 0x4c89u, 0xbe05b3ffff5babc5uL)
    }
}

object MonitoredGeofenceStates {
    const val None: Int = 0
    const val Entered: Int = 1
    const val Exited: Int = 2
    const val Removed: Int = 4
}

