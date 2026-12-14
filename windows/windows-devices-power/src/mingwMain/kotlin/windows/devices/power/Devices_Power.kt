@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.power

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIBattery_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBattery_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBatteryStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_Battery: CValue<GUID> get() = guidOf(0xdaa3d556u, 0x1529u, 0x56d2u, 0xa5f8bfb6c22a3dfeuL)

private fun abiIBatteryStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBatteryStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Battery(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBattery_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun getReport(): windows.devices.power.BatteryReport? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBattery_7(ptr, out.ptr))
        out.value?.let { windows.devices.power.BatteryReport(it) }
    }
    fun onReportUpdated(handler: (windows.devices.power.Battery?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x4d4aa646u, 0x767fu, 0x5645u, 0xaf5c546464d3ec09uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.power.Battery(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbc894fc6u, 0x72u, 0x47c8u, 0x8b5d614aaa7a437euL)
        val aggregateBattery: windows.devices.power.Battery? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBatteryStatics_6(factory("Windows.Devices.Power.Battery", guidOf(0x79cd72b6u, 0x9e5eu, 0x4452u, 0xbea6dfcd541e597fuL)), out.ptr))
            out.value?.let { windows.devices.power.Battery(it) }
        }
    
        suspend fun fromIdAsync(deviceId: String): windows.devices.power.Battery? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIBatteryStatics_7(factory("Windows.Devices.Power.Battery", guidOf(0x79cd72b6u, 0x9e5eu, 0x4452u, 0xbea6dfcd541e597fuL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x97f82115u, 0x3822u, 0x507bu, 0x82e62777b336e98euL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.power.Battery(it) }
                }
            }
        }
    
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBatteryStatics_8(factory("Windows.Devices.Power.Battery", guidOf(0x79cd72b6u, 0x9e5eu, 0x4452u, 0xbea6dfcd541e597fuL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

val IID_IReference_Int32: CValue<GUID> get() = guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)

private fun abiIReference_1_6_7412(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_Int32(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIReference_1_6_7412(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)
    }
}

private fun abiIBatteryReport_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBatteryReport_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBatteryReport_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBatteryReport_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBatteryReport_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BatteryReport(ptr: COpaquePointer) : Inspectable(ptr) {
    val chargeRateInMilliwatts: windows.devices.power.IReference_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBatteryReport_6(ptr, out.ptr))
        out.value?.let { windows.devices.power.IReference_Int32(it) }
    }
    val designCapacityInMilliwattHours: windows.devices.power.IReference_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBatteryReport_7(ptr, out.ptr))
        out.value?.let { windows.devices.power.IReference_Int32(it) }
    }
    val fullChargeCapacityInMilliwattHours: windows.devices.power.IReference_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBatteryReport_8(ptr, out.ptr))
        out.value?.let { windows.devices.power.IReference_Int32(it) }
    }
    val remainingCapacityInMilliwattHours: windows.devices.power.IReference_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBatteryReport_9(ptr, out.ptr))
        out.value?.let { windows.devices.power.IReference_Int32(it) }
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBatteryReport_10(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc9858c3au, 0x4e13u, 0x420au, 0xa8d024f18f395401uL)
    }
}

private fun abiIPowerGridData_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPowerGridData_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PowerGridData(ptr: COpaquePointer) : Inspectable(ptr) {
    val severity: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIPowerGridData_6(ptr, out.ptr))
        out.value
    }
    val isLowUserExperienceImpact: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPowerGridData_7(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc360fb17u, 0xfc92u, 0x5f6eu, 0x999d16a4cf9d6c40uL)
    }
}

private fun abiIPowerGridForecast_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPowerGridForecast_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_PowerGridData: CValue<GUID> get() = guidOf(0xe204ee85u, 0x7062u, 0x5207u, 0xba917103384d5b97uL)

private fun abiIVectorView_1_6_7422(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_7423(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_PowerGridData(ptr: COpaquePointer) : ComVector<windows.devices.power.PowerGridData?>(ptr) {
    override operator fun get(index: UInt): windows.devices.power.PowerGridData? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_7422(ptr, index, out.ptr))
        out.value?.let { windows.devices.power.PowerGridData(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_7423(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe204ee85u, 0x7062u, 0x5207u, 0xba917103384d5b97uL)
    }
}

private fun abiIPowerGridForecast_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPowerGridForecastStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PowerGridForecast(ptr: COpaquePointer) : Inspectable(ptr) {
    val startTime: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPowerGridForecast_6(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val blockDuration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPowerGridForecast_7(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val forecast: windows.devices.power.IVectorView_PowerGridData? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPowerGridForecast_8(ptr, out.ptr))
        out.value?.let { windows.devices.power.IVectorView_PowerGridData(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x77e4de9u, 0xed60u, 0x58bbu, 0xa850003c6a138685uL)
        fun getForecast(): windows.devices.power.PowerGridForecast? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPowerGridForecastStatics_6(factory("Windows.Devices.Power.PowerGridForecast", guidOf(0x5b78c806u, 0x2e4eu, 0x5bccu, 0xbb34cb81c60f9e12uL)), out.ptr))
            out.value?.let { windows.devices.power.PowerGridForecast(it) }
        }
    
        fun onForecastUpdated(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Devices.Power.PowerGridForecast", guidOf(0x5b78c806u, 0x2e4eu, 0x5bccu, 0xbb34cb81c60f9e12uL)), 7, 8, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
    }
}

