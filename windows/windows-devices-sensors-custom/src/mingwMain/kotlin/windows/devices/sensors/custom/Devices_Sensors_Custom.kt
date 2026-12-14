@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.sensors.custom

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiICustomSensor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICustomSensor_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICustomSensor_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICustomSensor_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICustomSensor_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICustomSensor2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICustomSensor2_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICustomSensor2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_CustomSensor: CValue<GUID> get() = guidOf(0x7fbfbe55u, 0x9674u, 0x54e3u, 0xa2699caa820ed23cuL)

private fun abiICustomSensorStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class CustomSensor(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getCurrentReading(): windows.devices.sensors.custom.CustomSensorReading? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICustomSensor_6(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.custom.CustomSensorReading(it) }
    }
    val minimumReportInterval: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICustomSensor_7(ptr, out.ptr))
        out.value
    }
    var reportInterval: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICustomSensor_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICustomSensor_8(ptr, value))
        }
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICustomSensor_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun onReadingChanged(handler: (windows.devices.sensors.custom.CustomSensor?, windows.devices.sensors.custom.CustomSensorReadingChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0xaa9460cbu, 0xf08cu, 0x5963u, 0xb232cc4075e984e7uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.sensors.custom.CustomSensor(it) }
            val p1 = lent(a1) { windows.devices.sensors.custom.CustomSensorReadingChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    var reportLatency: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICustomSensor2_7(query(this@CustomSensor.ptr, guidOf(0x20db3111u, 0xec58u, 0x4d9fu, 0xbfbde77825088510uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICustomSensor2_6(query(this@CustomSensor.ptr, guidOf(0x20db3111u, 0xec58u, 0x4d9fu, 0xbfbde77825088510uL)), value))
        }
    val maxBatchSize: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICustomSensor2_8(query(this@CustomSensor.ptr, guidOf(0x20db3111u, 0xec58u, 0x4d9fu, 0xbfbde77825088510uL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa136f9adu, 0x4034u, 0x4b4du, 0x99dd531aac649c09uL)
        suspend fun fromIdAsync(sensorId: String): windows.devices.sensors.custom.CustomSensor? {
            val operation = memScoped {
                val h0 = hstringOf(sensorId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICustomSensorStatics_7(factory("Windows.Devices.Sensors.Custom.CustomSensor", guidOf(0x992052cfu, 0xf422u, 0x4c7du, 0x836be7dc74a7124buL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x808b62d7u, 0x6e02u, 0x5680u, 0xa59e118a98a4e70fuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.sensors.custom.CustomSensor(it) }
                }
            }
        }
    
    }
}

private fun abiICustomSensorReading_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMapView_String_Object: CValue<GUID> get() = guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)

private fun abiIMapView_2_6_8187(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_8188(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_8189(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): Inspectable? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_8187(ptr, h0, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_8188(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_8189(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)
    }
}

private fun abiICustomSensorReading_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_TimeSpan: CValue<GUID> get() = guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)

private fun abiIReference_1_6_8191(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_TimeSpan(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_8191(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)
    }
}

private fun abiICustomSensorReading2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CustomSensorReading(ptr: COpaquePointer) : Inspectable(ptr) {
    val timestamp: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICustomSensorReading_6(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val properties: windows.devices.sensors.custom.IMapView_String_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICustomSensorReading_7(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.custom.IMapView_String_Object(it) }
    }
    val performanceCount: windows.devices.sensors.custom.IReference_TimeSpan? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICustomSensorReading2_6(query(this@CustomSensorReading.ptr, guidOf(0x223c98eau, 0xbf73u, 0x4992u, 0x9a48d3c897594ccbuL)), out.ptr))
        out.value?.let { windows.devices.sensors.custom.IReference_TimeSpan(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x64004f4du, 0x446au, 0x4366u, 0xa87a5f963268ec53uL)
    }
}

private fun abiICustomSensorReadingChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CustomSensorReadingChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val reading: windows.devices.sensors.custom.CustomSensorReading? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICustomSensorReadingChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.custom.CustomSensorReading(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b202023u, 0xcffdu, 0x4cc1u, 0x8ff0e21823d76fccuL)
    }
}

