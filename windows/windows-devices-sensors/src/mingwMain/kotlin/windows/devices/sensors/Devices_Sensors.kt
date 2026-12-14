@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.sensors

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIAccelerometer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAccelerometer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAccelerometer_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAccelerometer_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAccelerometerDeviceId_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAccelerometer2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAccelerometer2_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAccelerometer3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAccelerometer3_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAccelerometer3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAccelerometer4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAccelerometer5_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAccelerometerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_Accelerometer: CValue<GUID> get() = guidOf(0xfc761d3bu, 0x5e4du, 0x5148u, 0xa6187b677059d0b8uL)

private fun abiIAccelerometerStatics3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAccelerometerStatics3_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIAccelerometerStatics2_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class Accelerometer(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getCurrentReading(): windows.devices.sensors.AccelerometerReading? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAccelerometer_6(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.AccelerometerReading(it) }
    }
    val minimumReportInterval: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAccelerometer_7(ptr, out.ptr))
        out.value
    }
    var reportInterval: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAccelerometer_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAccelerometer_8(ptr, value))
        }
    fun onReadingChanged(handler: (windows.devices.sensors.Accelerometer?, windows.devices.sensors.AccelerometerReadingChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0xa5e83e40u, 0xb597u, 0x5b83u, 0x92f55bed3926ca80uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.sensors.Accelerometer(it) }
            val p1 = lent(a1) { windows.devices.sensors.AccelerometerReadingChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onShaken(handler: (windows.devices.sensors.Accelerometer?, windows.devices.sensors.AccelerometerShakenEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0x3e5d6eafu, 0xf169u, 0x5d60u, 0x92b098cd6bd8f808uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.sensors.Accelerometer(it) }
            val p1 = lent(a1) { windows.devices.sensors.AccelerometerShakenEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAccelerometerDeviceId_6(query(this@Accelerometer.ptr, guidOf(0x7eac64a9u, 0x97d5u, 0x446du, 0xab5a917df9b96a2cuL)), out.ptr))
        takeHstring(out.value)
    }
    var readingTransform: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAccelerometer2_7(query(this@Accelerometer.ptr, guidOf(0xe8f092eeu, 0x4964u, 0x401au, 0xb602220d7153c60auL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAccelerometer2_6(query(this@Accelerometer.ptr, guidOf(0xe8f092eeu, 0x4964u, 0x401au, 0xb602220d7153c60auL)), value))
        }
    var reportLatency: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAccelerometer3_7(query(this@Accelerometer.ptr, guidOf(0x87e0022au, 0xed80u, 0x49ebu, 0xbf8aa4ea31e5cd84uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAccelerometer3_6(query(this@Accelerometer.ptr, guidOf(0x87e0022au, 0xed80u, 0x49ebu, 0xbf8aa4ea31e5cd84uL)), value))
        }
    val maxBatchSize: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAccelerometer3_8(query(this@Accelerometer.ptr, guidOf(0x87e0022au, 0xed80u, 0x49ebu, 0xbf8aa4ea31e5cd84uL)), out.ptr))
        out.value
    }
    val readingType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAccelerometer4_6(query(this@Accelerometer.ptr, guidOf(0x1d373c4fu, 0x42d3u, 0x45b2u, 0x8144ab7fb665eb59uL)), out.ptr))
        out.value
    }
    val reportThreshold: windows.devices.sensors.AccelerometerDataThreshold? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAccelerometer5_6(query(this@Accelerometer.ptr, guidOf(0x7e7e7021u, 0xdef4u, 0x53a6u, 0xaf43806fd538edf6uL)), out.ptr))
        out.value?.let { windows.devices.sensors.AccelerometerDataThreshold(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdf184548u, 0x2711u, 0x4da7u, 0x80984b82205d3c7duL)
        fun getDefault(): windows.devices.sensors.Accelerometer? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAccelerometerStatics_6(factory("Windows.Devices.Sensors.Accelerometer", guidOf(0xa5e28b74u, 0x5a87u, 0x4a2du, 0xbecc0f906ea061dduL)), out.ptr))
            out.value?.let { windows.devices.sensors.Accelerometer(it) }
        }
    
        suspend fun fromIdAsync(deviceId: String): windows.devices.sensors.Accelerometer? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIAccelerometerStatics3_6(factory("Windows.Devices.Sensors.Accelerometer", guidOf(0x9de218cfu, 0x455du, 0x4cf3u, 0x820070e1410340f8uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xc7c339b6u, 0x7527u, 0x502au, 0x8a4ccb9befe15840uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.sensors.Accelerometer(it) }
                }
            }
        }
    
        fun getDeviceSelector(readingType: Int): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAccelerometerStatics3_7(factory("Windows.Devices.Sensors.Accelerometer", guidOf(0x9de218cfu, 0x455du, 0x4cf3u, 0x820070e1410340f8uL)), readingType, out.ptr))
            takeHstring(out.value)
        }
    
        fun getDefault(readingType: Int): windows.devices.sensors.Accelerometer? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAccelerometerStatics2_6(factory("Windows.Devices.Sensors.Accelerometer", guidOf(0xc4c4842fu, 0xd86bu, 0x4685u, 0xb2d73396f798d57buL)), readingType, out.ptr))
            out.value?.let { windows.devices.sensors.Accelerometer(it) }
        }
    
    }
}

private fun abiIAccelerometerDataThreshold_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAccelerometerDataThreshold_7(self: COpaquePointer?, a0: Double): Int = method(self, 7).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIAccelerometerDataThreshold_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAccelerometerDataThreshold_9(self: COpaquePointer?, a0: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIAccelerometerDataThreshold_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAccelerometerDataThreshold_11(self: COpaquePointer?, a0: Double): Int = method(self, 11).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

class AccelerometerDataThreshold(ptr: COpaquePointer) : Inspectable(ptr) {
    var xAxisInGForce: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAccelerometerDataThreshold_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAccelerometerDataThreshold_7(ptr, value))
        }
    var yAxisInGForce: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAccelerometerDataThreshold_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAccelerometerDataThreshold_9(ptr, value))
        }
    var zAxisInGForce: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAccelerometerDataThreshold_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAccelerometerDataThreshold_11(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf92c1b68u, 0x6320u, 0x5577u, 0x879e9942621c3dd9uL)
    }
}

private fun abiIAccelerometerReading_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAccelerometerReading_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAccelerometerReading_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAccelerometerReading_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_TimeSpan: CValue<GUID> get() = guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)

private fun abiIReference_1_6_7779(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_TimeSpan(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_7779(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)
    }
}

private fun abiIAccelerometerReading2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMapView_String_Object: CValue<GUID> get() = guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)

private fun abiIMapView_2_6_7781(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_7782(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_7783(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): Inspectable? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_7781(ptr, h0, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_7782(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_7783(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)
    }
}

private fun abiIAccelerometerReading2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AccelerometerReading(ptr: COpaquePointer) : Inspectable(ptr) {
    val timestamp: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAccelerometerReading_6(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val accelerationX: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAccelerometerReading_7(ptr, out.ptr))
        out.value
    }
    val accelerationY: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAccelerometerReading_8(ptr, out.ptr))
        out.value
    }
    val accelerationZ: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAccelerometerReading_9(ptr, out.ptr))
        out.value
    }
    val performanceCount: windows.devices.sensors.IReference_TimeSpan? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAccelerometerReading2_6(query(this@AccelerometerReading.ptr, guidOf(0xa864aa2u, 0x15aeu, 0x4a40u, 0xbe55db58d7de7389uL)), out.ptr))
        out.value?.let { windows.devices.sensors.IReference_TimeSpan(it) }
    }
    val properties: windows.devices.sensors.IMapView_String_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAccelerometerReading2_7(query(this@AccelerometerReading.ptr, guidOf(0xa864aa2u, 0x15aeu, 0x4a40u, 0xbe55db58d7de7389uL)), out.ptr))
        out.value?.let { windows.devices.sensors.IMapView_String_Object(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb9fe7acbu, 0xd351u, 0x40afu, 0x8bb67aa9ae641fb7uL)
    }
}

private fun abiIAccelerometerReadingChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AccelerometerReadingChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val reading: windows.devices.sensors.AccelerometerReading? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAccelerometerReadingChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.AccelerometerReading(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x95c65bu, 0xb6acu, 0x475au, 0x9f448b32d35a3f25uL)
    }
}

object AccelerometerReadingType {
    const val Standard: Int = 0
    const val Linear: Int = 1
    const val Gravity: Int = 2
}

private fun abiIAccelerometerShakenEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AccelerometerShakenEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val timestamp: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAccelerometerShakenEventArgs_6(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x95ff01d1u, 0x4a28u, 0x4f35u, 0x98e88178aae4084auL)
    }
}

val IID_IAsyncOperation_ActivitySensorReading: CValue<GUID> get() = guidOf(0x79a87969u, 0x327fu, 0x5b7au, 0xa0d373eab16de21cuL)

private fun abiIActivitySensor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_ActivityType: CValue<GUID> get() = guidOf(0xe3e660d6u, 0xd041u, 0x5ecdu, 0xb18bfa254e4a860fuL)

private fun abiIVector_1_6_7788(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_7789(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_ActivityType: CValue<GUID> get() = guidOf(0xfc7a0488u, 0x2803u, 0x505cu, 0x9e629200afe416c6uL)

private fun abiIVectorView_1_6_7790(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_7791(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_ActivityType(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_7790(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_7791(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfc7a0488u, 0x2803u, 0x505cu, 0x9e629200afe416c6uL)
    }
}

private fun abiIVector_1_8_7792(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_7793(self: COpaquePointer?, a0: UInt, a1: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIVector_1_11_7794(self: COpaquePointer?, a0: UInt, a1: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIVector_1_12_7795(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_7796(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIVector_1_14_7797(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_7798(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_ActivityType(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVector_1_6_7788(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_7789(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.devices.sensors.IVectorView_ActivityType? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_7792(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.IVectorView_ActivityType(it) }
    }
    operator fun set(index: UInt, value0: Int): Unit = memScoped {
        checkHresult(abiIVector_1_10_7793(ptr, index, value0))
        Unit
    }
    fun insertAt(index: UInt, value0: Int): Unit = memScoped {
        checkHresult(abiIVector_1_11_7794(ptr, index, value0))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_7795(ptr, index))
        Unit
    }
    fun append(value0: Int): Unit = memScoped {
        checkHresult(abiIVector_1_13_7796(ptr, value0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_7797(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_7798(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe3e660d6u, 0xd041u, 0x5ecdu, 0xb18bfa254e4a860fuL)
    }
}

private fun abiIActivitySensor_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivitySensor_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivitySensor_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivitySensor_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivitySensor_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_ActivitySensor: CValue<GUID> get() = guidOf(0xc33003aeu, 0xe7aeu, 0x572bu, 0x8d557db197356c30uL)

private fun abiIActivitySensorStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivitySensorStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivitySensorStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_IVectorView_ActivitySensorReading: CValue<GUID> get() = guidOf(0xcd781b82u, 0x7900u, 0x51a3u, 0x80ce903e2e0a4f0euL)

private fun abiIActivitySensorStatics_9(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

class IVectorView_ActivitySensorReading(ptr: COpaquePointer) : ComVector<windows.devices.sensors.ActivitySensorReading?>(ptr) {
    override operator fun get(index: UInt): windows.devices.sensors.ActivitySensorReading? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_7790(ptr, index, out.ptr))
        out.value?.let { windows.devices.sensors.ActivitySensorReading(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_7791(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x726234a9u, 0x7137u, 0x55c4u, 0xa444352dcdc30d77uL)
    }
}

private fun abiIActivitySensorStatics_10(self: COpaquePointer?, a0: Long, a1: Long, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

class ActivitySensor(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun getCurrentReadingAsync(): windows.devices.sensors.ActivitySensorReading? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIActivitySensor_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xadc48d5du, 0xb343u, 0x5a58u, 0x84546e2bc2e0475cuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.sensors.ActivitySensorReading(it) }
            }
        }
    }
    val subscribedActivities: windows.devices.sensors.IVector_ActivityType? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivitySensor_7(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.IVector_ActivityType(it) }
    }
    val powerInMilliwatts: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIActivitySensor_8(ptr, out.ptr))
        out.value
    }
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivitySensor_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val supportedActivities: windows.devices.sensors.IVectorView_ActivityType? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivitySensor_10(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.IVectorView_ActivityType(it) }
    }
    val minimumReportInterval: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIActivitySensor_11(ptr, out.ptr))
        out.value
    }
    fun onReadingChanged(handler: (windows.devices.sensors.ActivitySensor?, windows.devices.sensors.ActivitySensorReadingChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0xa5b72e01u, 0x546cu, 0x5fbbu, 0xb84749200aaaaac5uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.sensors.ActivitySensor(it) }
            val p1 = lent(a1) { windows.devices.sensors.ActivitySensorReadingChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcd7a630cu, 0xfb5fu, 0x48ebu, 0xb09ba2708d1c61efuL)
        suspend fun getDefaultAsync(): windows.devices.sensors.ActivitySensor? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIActivitySensorStatics_6(factory("Windows.Devices.Sensors.ActivitySensor", guidOf(0xa71e0e9du, 0xee8bu, 0x45d1u, 0xb25b08cc0df92ab6uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xfb0594f4u, 0x93d9u, 0x5c2fu, 0xb8eb90f1e9258fdcuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.sensors.ActivitySensor(it) }
                }
            }
        }
    
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIActivitySensorStatics_7(factory("Windows.Devices.Sensors.ActivitySensor", guidOf(0xa71e0e9du, 0xee8bu, 0x45d1u, 0xb25b08cc0df92ab6uL)), out.ptr))
            takeHstring(out.value)
        }
    
        suspend fun fromIdAsync(deviceId: String): windows.devices.sensors.ActivitySensor? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIActivitySensorStatics_8(factory("Windows.Devices.Sensors.ActivitySensor", guidOf(0xa71e0e9du, 0xee8bu, 0x45d1u, 0xb25b08cc0df92ab6uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xfb0594f4u, 0x93d9u, 0x5c2fu, 0xb8eb90f1e9258fdcuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.sensors.ActivitySensor(it) }
                }
            }
        }
    
        suspend fun getSystemHistoryAsync(fromTime: windows.foundation.DateTime): windows.devices.sensors.IVectorView_ActivitySensorReading? {
            val operation = memScoped {
                val s0 = allocArray<LongVar>(1)
                fromTime.write(s0)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIActivitySensorStatics_9(factory("Windows.Devices.Sensors.ActivitySensor", guidOf(0xa71e0e9du, 0xee8bu, 0x45d1u, 0xb25b08cc0df92ab6uL)), byValue(s0, 8L), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x179fb953u, 0x2d58u, 0x5991u, 0x8f5bac64219a1101uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.sensors.IVectorView_ActivitySensorReading(it) }
                }
            }
        }
    
        suspend fun getSystemHistoryAsync(fromTime: windows.foundation.DateTime, duration: windows.foundation.TimeSpan): windows.devices.sensors.IVectorView_ActivitySensorReading? {
            val operation = memScoped {
                val s0 = allocArray<LongVar>(1)
                fromTime.write(s0)
                val s1 = allocArray<LongVar>(1)
                duration.write(s1)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIActivitySensorStatics_10(factory("Windows.Devices.Sensors.ActivitySensor", guidOf(0xa71e0e9du, 0xee8bu, 0x45d1u, 0xb25b08cc0df92ab6uL)), byValue(s0, 8L), byValue(s1, 8L), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x179fb953u, 0x2d58u, 0x5991u, 0x8f5bac64219a1101uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.sensors.IVectorView_ActivitySensorReading(it) }
                }
            }
        }
    
    }
}

private fun abiIActivitySensorReading_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivitySensorReading_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivitySensorReading_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ActivitySensorReading(ptr: COpaquePointer) : Inspectable(ptr) {
    val timestamp: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIActivitySensorReading_6(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val activity: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivitySensorReading_7(ptr, out.ptr))
        out.value
    }
    val confidence: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivitySensorReading_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85125a96u, 0x1472u, 0x40a2u, 0xb2aee1ef29226c78uL)
    }
}

private fun abiIActivitySensorReadingChangeReport_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ActivitySensorReadingChangeReport(ptr: COpaquePointer) : Inspectable(ptr) {
    val reading: windows.devices.sensors.ActivitySensorReading? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivitySensorReadingChangeReport_6(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.ActivitySensorReading(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4f3c2915u, 0xd93bu, 0x47bdu, 0x960af20fb2f322b9uL)
    }
}

private fun abiIActivitySensorReadingChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ActivitySensorReadingChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val reading: windows.devices.sensors.ActivitySensorReading? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivitySensorReadingChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.ActivitySensorReading(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xde386717u, 0xaeb6u, 0x4ec7u, 0x946ad9cc19b951ecuL)
    }
}

object ActivitySensorReadingConfidence {
    const val High: Int = 0
    const val Low: Int = 1
}

val IID_IVectorView_ActivitySensorReadingChangeReport: CValue<GUID> get() = guidOf(0x10e48a80u, 0xdd6au, 0x5704u, 0x8f3d3d46111f391euL)

class IVectorView_ActivitySensorReadingChangeReport(ptr: COpaquePointer) : ComVector<windows.devices.sensors.ActivitySensorReadingChangeReport?>(ptr) {
    override operator fun get(index: UInt): windows.devices.sensors.ActivitySensorReadingChangeReport? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_7790(ptr, index, out.ptr))
        out.value?.let { windows.devices.sensors.ActivitySensorReadingChangeReport(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_7791(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10e48a80u, 0xdd6au, 0x5704u, 0x8f3d3d46111f391euL)
    }
}

private fun abiIActivitySensorTriggerDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ActivitySensorTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    fun readReports(): windows.devices.sensors.IVectorView_ActivitySensorReadingChangeReport? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivitySensorTriggerDetails_6(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.IVectorView_ActivitySensorReadingChangeReport(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c9e6612u, 0xb9cau, 0x4677u, 0xb263243297f79d3auL)
    }
}

object ActivityType {
    const val Unknown: Int = 0
    const val Idle: Int = 1
    const val Stationary: Int = 2
    const val Fidgeting: Int = 3
    const val Walking: Int = 4
    const val Running: Int = 5
    const val InVehicle: Int = 6
    const val Biking: Int = 7
}

private fun abiIAdaptiveDimmingOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveDimmingOptions_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class AdaptiveDimmingOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    var allowWhenExternalDisplayConnected: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAdaptiveDimmingOptions_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAdaptiveDimmingOptions_7(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd3213cf7u, 0x89b5u, 0x5732u, 0xb2a0aefe324f54e6uL)
    }
}

private fun abiIAltimeter_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAltimeter_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAltimeter_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAltimeter_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAltimeter_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAltimeter2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAltimeter2_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAltimeter2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAltimeterStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Altimeter(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getCurrentReading(): windows.devices.sensors.AltimeterReading? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAltimeter_6(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.AltimeterReading(it) }
    }
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAltimeter_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val minimumReportInterval: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAltimeter_8(ptr, out.ptr))
        out.value
    }
    var reportInterval: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAltimeter_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAltimeter_9(ptr, value))
        }
    fun onReadingChanged(handler: (windows.devices.sensors.Altimeter?, windows.devices.sensors.AltimeterReadingChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0xd775d699u, 0x9d74u, 0x5473u, 0x9c1bd51a89db6642uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.sensors.Altimeter(it) }
            val p1 = lent(a1) { windows.devices.sensors.AltimeterReadingChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    var reportLatency: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAltimeter2_7(query(this@Altimeter.ptr, guidOf(0xc9471bf9u, 0x2addu, 0x48f5u, 0x9f083d0c7660d938uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAltimeter2_6(query(this@Altimeter.ptr, guidOf(0xc9471bf9u, 0x2addu, 0x48f5u, 0x9f083d0c7660d938uL)), value))
        }
    val maxBatchSize: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAltimeter2_8(query(this@Altimeter.ptr, guidOf(0xc9471bf9u, 0x2addu, 0x48f5u, 0x9f083d0c7660d938uL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x72f057fdu, 0x8f04u, 0x49f1u, 0xb4a7f4e363b701a2uL)
        fun getDefault(): windows.devices.sensors.Altimeter? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAltimeterStatics_6(factory("Windows.Devices.Sensors.Altimeter", guidOf(0x9eb4d7c3u, 0xe5acu, 0x47ceu, 0x8eefd3718168c01fuL)), out.ptr))
            out.value?.let { windows.devices.sensors.Altimeter(it) }
        }
    
    }
}

private fun abiIAltimeterReading_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAltimeterReading_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAltimeterReading2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAltimeterReading2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AltimeterReading(ptr: COpaquePointer) : Inspectable(ptr) {
    val timestamp: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAltimeterReading_6(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val altitudeChangeInMeters: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAltimeterReading_7(ptr, out.ptr))
        out.value
    }
    val performanceCount: windows.devices.sensors.IReference_TimeSpan? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAltimeterReading2_6(query(this@AltimeterReading.ptr, guidOf(0x543a1bd9u, 0x6d0bu, 0x42b2u, 0xbd69bc8fae0f782cuL)), out.ptr))
        out.value?.let { windows.devices.sensors.IReference_TimeSpan(it) }
    }
    val properties: windows.devices.sensors.IMapView_String_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAltimeterReading2_7(query(this@AltimeterReading.ptr, guidOf(0x543a1bd9u, 0x6d0bu, 0x42b2u, 0xbd69bc8fae0f782cuL)), out.ptr))
        out.value?.let { windows.devices.sensors.IMapView_String_Object(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfbe8ef73u, 0x7f5eu, 0x48c8u, 0xaa1af1f3befc1144uL)
    }
}

private fun abiIAltimeterReadingChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AltimeterReadingChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val reading: windows.devices.sensors.AltimeterReading? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAltimeterReadingChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.AltimeterReading(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7069d077u, 0x446du, 0x47f7u, 0x998cebc23b45e4a2uL)
    }
}

private fun abiIBarometer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarometer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarometer_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarometer_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarometer_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBarometer2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarometer2_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBarometer2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarometer3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_Barometer: CValue<GUID> get() = guidOf(0x51876037u, 0x9f36u, 0x5c86u, 0x855d3ddd251df9a8uL)

private fun abiIBarometerStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBarometerStatics2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarometerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Barometer(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getCurrentReading(): windows.devices.sensors.BarometerReading? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarometer_6(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.BarometerReading(it) }
    }
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarometer_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val minimumReportInterval: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIBarometer_8(ptr, out.ptr))
        out.value
    }
    var reportInterval: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIBarometer_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBarometer_9(ptr, value))
        }
    fun onReadingChanged(handler: (windows.devices.sensors.Barometer?, windows.devices.sensors.BarometerReadingChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0xe4caf459u, 0xd101u, 0x5ca5u, 0xa4eadeb0917ae27euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.sensors.Barometer(it) }
            val p1 = lent(a1) { windows.devices.sensors.BarometerReadingChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    var reportLatency: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIBarometer2_7(query(this@Barometer.ptr, guidOf(0x32bcc418u, 0x3eebu, 0x4d04u, 0x95747633a8781f9fuL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBarometer2_6(query(this@Barometer.ptr, guidOf(0x32bcc418u, 0x3eebu, 0x4d04u, 0x95747633a8781f9fuL)), value))
        }
    val maxBatchSize: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIBarometer2_8(query(this@Barometer.ptr, guidOf(0x32bcc418u, 0x3eebu, 0x4d04u, 0x95747633a8781f9fuL)), out.ptr))
        out.value
    }
    val reportThreshold: windows.devices.sensors.BarometerDataThreshold? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarometer3_6(query(this@Barometer.ptr, guidOf(0xe35f0eau, 0x2b5u, 0x5a04u, 0xb03d822084863a54uL)), out.ptr))
        out.value?.let { windows.devices.sensors.BarometerDataThreshold(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x934475a8u, 0x78bfu, 0x452fu, 0xb017f0209ce6dab4uL)
        suspend fun fromIdAsync(deviceId: String): windows.devices.sensors.Barometer? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIBarometerStatics2_6(factory("Windows.Devices.Sensors.Barometer", guidOf(0x8fc6b1e7u, 0x95ffu, 0x44acu, 0x878ed65c8308c34cuL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa15e21d6u, 0x5467u, 0x590cu, 0xafe19c8132dcd8a4uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.sensors.Barometer(it) }
                }
            }
        }
    
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarometerStatics2_7(factory("Windows.Devices.Sensors.Barometer", guidOf(0x8fc6b1e7u, 0x95ffu, 0x44acu, 0x878ed65c8308c34cuL)), out.ptr))
            takeHstring(out.value)
        }
    
        fun getDefault(): windows.devices.sensors.Barometer? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarometerStatics_6(factory("Windows.Devices.Sensors.Barometer", guidOf(0x286b270au, 0x2e3u, 0x4f86u, 0x84fcfdd892b5940fuL)), out.ptr))
            out.value?.let { windows.devices.sensors.Barometer(it) }
        }
    
    }
}

private fun abiIBarometerDataThreshold_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarometerDataThreshold_7(self: COpaquePointer?, a0: Double): Int = method(self, 7).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

class BarometerDataThreshold(ptr: COpaquePointer) : Inspectable(ptr) {
    var hectopascals: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIBarometerDataThreshold_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBarometerDataThreshold_7(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x76b952cu, 0xcb62u, 0x5a90u, 0xa0d1f85e4a936394uL)
    }
}

private fun abiIBarometerReading_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarometerReading_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarometerReading2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarometerReading2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BarometerReading(ptr: COpaquePointer) : Inspectable(ptr) {
    val timestamp: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIBarometerReading_6(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val stationPressureInHectopascals: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIBarometerReading_7(ptr, out.ptr))
        out.value
    }
    val performanceCount: windows.devices.sensors.IReference_TimeSpan? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarometerReading2_6(query(this@BarometerReading.ptr, guidOf(0x85a244ebu, 0x90c5u, 0x4875u, 0x891c3865b4c357e7uL)), out.ptr))
        out.value?.let { windows.devices.sensors.IReference_TimeSpan(it) }
    }
    val properties: windows.devices.sensors.IMapView_String_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarometerReading2_7(query(this@BarometerReading.ptr, guidOf(0x85a244ebu, 0x90c5u, 0x4875u, 0x891c3865b4c357e7uL)), out.ptr))
        out.value?.let { windows.devices.sensors.IMapView_String_Object(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf5b9d2e6u, 0x1df6u, 0x4a1au, 0xa7ad321d4f5db247uL)
    }
}

private fun abiIBarometerReadingChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BarometerReadingChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val reading: windows.devices.sensors.BarometerReading? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarometerReadingChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.BarometerReading(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d84945fu, 0x37bu, 0x404fu, 0x9bbb6232d69543c3uL)
    }
}

private fun abiICompass_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompass_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompass_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompass_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICompassDeviceId_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompass2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompass2_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICompass3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompass3_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICompass3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompass4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompassStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_Compass: CValue<GUID> get() = guidOf(0x5297c24cu, 0xa6fbu, 0x5e03u, 0xa4f8ee143c435df8uL)

private fun abiICompassStatics2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICompassStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Compass(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getCurrentReading(): windows.devices.sensors.CompassReading? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompass_6(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.CompassReading(it) }
    }
    val minimumReportInterval: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICompass_7(ptr, out.ptr))
        out.value
    }
    var reportInterval: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICompass_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompass_8(ptr, value))
        }
    fun onReadingChanged(handler: (windows.devices.sensors.Compass?, windows.devices.sensors.CompassReadingChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0xe787d73du, 0xa121u, 0x5ae6u, 0xb497ab934837e57fuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.sensors.Compass(it) }
            val p1 = lent(a1) { windows.devices.sensors.CompassReadingChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompassDeviceId_6(query(this@Compass.ptr, guidOf(0xd181ca29u, 0xb085u, 0x4b1du, 0x870a4ff57ba74fd4uL)), out.ptr))
        takeHstring(out.value)
    }
    var readingTransform: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICompass2_7(query(this@Compass.ptr, guidOf(0x36f26d09u, 0xc7d7u, 0x434fu, 0xb461979ddfc2322fuL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompass2_6(query(this@Compass.ptr, guidOf(0x36f26d09u, 0xc7d7u, 0x434fu, 0xb461979ddfc2322fuL)), value))
        }
    var reportLatency: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICompass3_7(query(this@Compass.ptr, guidOf(0xa424801bu, 0xc5eau, 0x4d45u, 0xa0ec4b791f041a89uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompass3_6(query(this@Compass.ptr, guidOf(0xa424801bu, 0xc5eau, 0x4d45u, 0xa0ec4b791f041a89uL)), value))
        }
    val maxBatchSize: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICompass3_8(query(this@Compass.ptr, guidOf(0xa424801bu, 0xc5eau, 0x4d45u, 0xa0ec4b791f041a89uL)), out.ptr))
        out.value
    }
    val reportThreshold: windows.devices.sensors.CompassDataThreshold? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompass4_6(query(this@Compass.ptr, guidOf(0x291e7f11u, 0xec32u, 0x5dccu, 0xbfcb0bb39eba5774uL)), out.ptr))
        out.value?.let { windows.devices.sensors.CompassDataThreshold(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x292ffa94u, 0x1b45u, 0x403cu, 0xba06b106dba69a64uL)
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICompassStatics2_6(factory("Windows.Devices.Sensors.Compass", guidOf(0xace0eadu, 0x3baau, 0x4990u, 0x9ce4be0913754ed2uL)), out.ptr))
            takeHstring(out.value)
        }
    
        suspend fun fromIdAsync(deviceId: String): windows.devices.sensors.Compass? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICompassStatics2_7(factory("Windows.Devices.Sensors.Compass", guidOf(0xace0eadu, 0x3baau, 0x4990u, 0x9ce4be0913754ed2uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xcf1e460u, 0xbc2cu, 0x587cu, 0x9822420ba04d0551uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.sensors.Compass(it) }
                }
            }
        }
    
        fun getDefault(): windows.devices.sensors.Compass? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICompassStatics_6(factory("Windows.Devices.Sensors.Compass", guidOf(0x9abc97dfu, 0x56ecu, 0x4c25u, 0xb54d40a68bb5b269uL)), out.ptr))
            out.value?.let { windows.devices.sensors.Compass(it) }
        }
    
    }
}

private fun abiICompassDataThreshold_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompassDataThreshold_7(self: COpaquePointer?, a0: Double): Int = method(self, 7).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

class CompassDataThreshold(ptr: COpaquePointer) : Inspectable(ptr) {
    var degrees: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICompassDataThreshold_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompassDataThreshold_7(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd15b52b3u, 0xd39du, 0x5ec8u, 0xb2e4f193e6ab34eduL)
    }
}

private fun abiICompassReading_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompassReading_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_Double: CValue<GUID> get() = guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)

class IReference_Double(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIReference_1_6_7779(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)
    }
}

private fun abiICompassReading_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompassReadingHeadingAccuracy_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompassReading2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompassReading2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CompassReading(ptr: COpaquePointer) : Inspectable(ptr) {
    val timestamp: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICompassReading_6(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val headingMagneticNorth: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICompassReading_7(ptr, out.ptr))
        out.value
    }
    val headingTrueNorth: windows.devices.sensors.IReference_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompassReading_8(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.IReference_Double(it) }
    }
    val headingAccuracy: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICompassReadingHeadingAccuracy_6(query(this@CompassReading.ptr, guidOf(0xe761354eu, 0x8911u, 0x40f7u, 0x9e166ecc7daec5deuL)), out.ptr))
        out.value
    }
    val performanceCount: windows.devices.sensors.IReference_TimeSpan? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompassReading2_6(query(this@CompassReading.ptr, guidOf(0xb13a661eu, 0x51bbu, 0x4a12u, 0xbeddad47ff87d2e8uL)), out.ptr))
        out.value?.let { windows.devices.sensors.IReference_TimeSpan(it) }
    }
    val properties: windows.devices.sensors.IMapView_String_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompassReading2_7(query(this@CompassReading.ptr, guidOf(0xb13a661eu, 0x51bbu, 0x4a12u, 0xbeddad47ff87d2e8uL)), out.ptr))
        out.value?.let { windows.devices.sensors.IMapView_String_Object(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x82911128u, 0x513du, 0x4dc9u, 0xb7815eedfbf02d0cuL)
    }
}

private fun abiICompassReadingChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CompassReadingChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val reading: windows.devices.sensors.CompassReading? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompassReadingChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.CompassReading(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f1549b0u, 0xe8bcu, 0x4c7eu, 0xb0094e41df137072uL)
    }
}

private fun abiIDetectedPerson_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_UInt32: CValue<GUID> get() = guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)

class IReference_UInt32(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIReference_1_6_7779(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)
    }
}

private fun abiIDetectedPerson_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDetectedPerson_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDetectedPerson_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_Int32: CValue<GUID> get() = guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)

class IReference_Int32(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIReference_1_6_7779(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)
    }
}

private fun abiIDetectedPerson_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DetectedPerson(ptr: COpaquePointer) : Inspectable(ptr) {
    val engagement: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDetectedPerson_6(ptr, out.ptr))
        out.value
    }
    val distanceInMillimeters: windows.devices.sensors.IReference_UInt32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDetectedPerson_7(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.IReference_UInt32(it) }
    }
    val headOrientation: windows.devices.sensors.HeadOrientation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDetectedPerson_8(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.HeadOrientation(it) }
    }
    val headPosition: windows.devices.sensors.HeadPosition? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDetectedPerson_9(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.HeadPosition(it) }
    }
    val personId: windows.devices.sensors.IReference_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDetectedPerson_10(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.IReference_Int32(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x168cc0d9u, 0x3f05u, 0x5029u, 0xa0bfcdcab4be3f9euL)
    }
}

private fun abiIGyrometer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGyrometer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGyrometer_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGyrometer_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIGyrometerDeviceId_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGyrometer2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGyrometer2_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIGyrometer3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGyrometer3_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIGyrometer3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGyrometer4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGyrometerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGyrometerStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_Gyrometer: CValue<GUID> get() = guidOf(0xfcee7abfu, 0x1dcfu, 0x50ccu, 0xb91b7a1f59e0c28buL)

private fun abiIGyrometerStatics2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class Gyrometer(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getCurrentReading(): windows.devices.sensors.GyrometerReading? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGyrometer_6(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.GyrometerReading(it) }
    }
    val minimumReportInterval: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIGyrometer_7(ptr, out.ptr))
        out.value
    }
    var reportInterval: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIGyrometer_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGyrometer_8(ptr, value))
        }
    fun onReadingChanged(handler: (windows.devices.sensors.Gyrometer?, windows.devices.sensors.GyrometerReadingChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x15171524u, 0x5786u, 0x59a5u, 0xaf5ba01245726c44uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.sensors.Gyrometer(it) }
            val p1 = lent(a1) { windows.devices.sensors.GyrometerReadingChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGyrometerDeviceId_6(query(this@Gyrometer.ptr, guidOf(0x1ee5e978u, 0x89a2u, 0x4275u, 0x9e957126f4708760uL)), out.ptr))
        takeHstring(out.value)
    }
    var readingTransform: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIGyrometer2_7(query(this@Gyrometer.ptr, guidOf(0x63df2443u, 0x8ce8u, 0x41c3u, 0xac448698810b557fuL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGyrometer2_6(query(this@Gyrometer.ptr, guidOf(0x63df2443u, 0x8ce8u, 0x41c3u, 0xac448698810b557fuL)), value))
        }
    var reportLatency: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIGyrometer3_7(query(this@Gyrometer.ptr, guidOf(0x5d6f88d5u, 0x8fbcu, 0x4484u, 0x914b528adfd947b1uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGyrometer3_6(query(this@Gyrometer.ptr, guidOf(0x5d6f88d5u, 0x8fbcu, 0x4484u, 0x914b528adfd947b1uL)), value))
        }
    val maxBatchSize: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIGyrometer3_8(query(this@Gyrometer.ptr, guidOf(0x5d6f88d5u, 0x8fbcu, 0x4484u, 0x914b528adfd947b1uL)), out.ptr))
        out.value
    }
    val reportThreshold: windows.devices.sensors.GyrometerDataThreshold? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGyrometer4_6(query(this@Gyrometer.ptr, guidOf(0x628a60cu, 0x4c4bu, 0x5096u, 0x94e6c356df68bef7uL)), out.ptr))
        out.value?.let { windows.devices.sensors.GyrometerDataThreshold(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfdb9a9c4u, 0x84b1u, 0x4ca2u, 0x97639b589506c70cuL)
        fun getDefault(): windows.devices.sensors.Gyrometer? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGyrometerStatics_6(factory("Windows.Devices.Sensors.Gyrometer", guidOf(0x83b6e7c9u, 0xe49du, 0x4b39u, 0x86e6cd554be4c5c1uL)), out.ptr))
            out.value?.let { windows.devices.sensors.Gyrometer(it) }
        }
    
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGyrometerStatics2_6(factory("Windows.Devices.Sensors.Gyrometer", guidOf(0xef83f7a1u, 0xd700u, 0x4204u, 0x961379c6b161df4euL)), out.ptr))
            takeHstring(out.value)
        }
    
        suspend fun fromIdAsync(deviceId: String): windows.devices.sensors.Gyrometer? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIGyrometerStatics2_7(factory("Windows.Devices.Sensors.Gyrometer", guidOf(0xef83f7a1u, 0xd700u, 0x4204u, 0x961379c6b161df4euL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x15799501u, 0x958eu, 0x5315u, 0xa24a0d7d7acbc79cuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.sensors.Gyrometer(it) }
                }
            }
        }
    
    }
}

private fun abiIGyrometerDataThreshold_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGyrometerDataThreshold_7(self: COpaquePointer?, a0: Double): Int = method(self, 7).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIGyrometerDataThreshold_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGyrometerDataThreshold_9(self: COpaquePointer?, a0: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIGyrometerDataThreshold_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGyrometerDataThreshold_11(self: COpaquePointer?, a0: Double): Int = method(self, 11).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

class GyrometerDataThreshold(ptr: COpaquePointer) : Inspectable(ptr) {
    var xAxisInDegreesPerSecond: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIGyrometerDataThreshold_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGyrometerDataThreshold_7(ptr, value))
        }
    var yAxisInDegreesPerSecond: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIGyrometerDataThreshold_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGyrometerDataThreshold_9(ptr, value))
        }
    var zAxisInDegreesPerSecond: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIGyrometerDataThreshold_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGyrometerDataThreshold_11(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8648b31eu, 0x6e52u, 0x5259u, 0xbbad242a69dc38c8uL)
    }
}

private fun abiIGyrometerReading_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGyrometerReading_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGyrometerReading_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGyrometerReading_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGyrometerReading2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGyrometerReading2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GyrometerReading(ptr: COpaquePointer) : Inspectable(ptr) {
    val timestamp: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIGyrometerReading_6(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val angularVelocityX: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIGyrometerReading_7(ptr, out.ptr))
        out.value
    }
    val angularVelocityY: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIGyrometerReading_8(ptr, out.ptr))
        out.value
    }
    val angularVelocityZ: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIGyrometerReading_9(ptr, out.ptr))
        out.value
    }
    val performanceCount: windows.devices.sensors.IReference_TimeSpan? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGyrometerReading2_6(query(this@GyrometerReading.ptr, guidOf(0x16afe13cu, 0x2b89u, 0x44bbu, 0x822bd1e1556ff09buL)), out.ptr))
        out.value?.let { windows.devices.sensors.IReference_TimeSpan(it) }
    }
    val properties: windows.devices.sensors.IMapView_String_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGyrometerReading2_7(query(this@GyrometerReading.ptr, guidOf(0x16afe13cu, 0x2b89u, 0x44bbu, 0x822bd1e1556ff09buL)), out.ptr))
        out.value?.let { windows.devices.sensors.IMapView_String_Object(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb3d6de5cu, 0x1ee4u, 0x456fu, 0x9de7e2493b5c8e03uL)
    }
}

private fun abiIGyrometerReadingChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GyrometerReadingChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val reading: windows.devices.sensors.GyrometerReading? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGyrometerReadingChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.GyrometerReading(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfdf1895u, 0x6f9eu, 0x42ceu, 0x8d58388c0ab8356duL)
    }
}

private fun abiIHeadOrientation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHeadOrientation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHeadOrientation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HeadOrientation(ptr: COpaquePointer) : Inspectable(ptr) {
    val rollInDegrees: windows.devices.sensors.IReference_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHeadOrientation_6(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.IReference_Double(it) }
    }
    val pitchInDegrees: windows.devices.sensors.IReference_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHeadOrientation_7(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.IReference_Double(it) }
    }
    val yawInDegrees: windows.devices.sensors.IReference_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHeadOrientation_8(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.IReference_Double(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x519f54a9u, 0x513eu, 0x55e8u, 0x9c353e8da21dee69uL)
    }
}

private fun abiIHeadPosition_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHeadPosition_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HeadPosition(ptr: COpaquePointer) : Inspectable(ptr) {
    val azimuthInDegrees: windows.devices.sensors.IReference_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHeadPosition_6(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.IReference_Double(it) }
    }
    val altitudeInDegrees: windows.devices.sensors.IReference_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHeadPosition_7(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.IReference_Double(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x585aeb65u, 0xcf35u, 0x5e6du, 0xa76a37db131e17deuL)
    }
}

private fun abiIHingeAngleReading_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHingeAngleReading_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHingeAngleReading_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HingeAngleReading(ptr: COpaquePointer) : Inspectable(ptr) {
    val timestamp: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIHingeAngleReading_6(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val angleInDegrees: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIHingeAngleReading_7(ptr, out.ptr))
        out.value
    }
    val properties: windows.devices.sensors.IMapView_String_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHingeAngleReading_8(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.IMapView_String_Object(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa3cd45b9u, 0x1bf1u, 0x4f65u, 0xa704e2da04f182c0uL)
    }
}

val IID_IAsyncOperation_HingeAngleReading: CValue<GUID> get() = guidOf(0x70c4c5a0u, 0xbccau, 0x5227u, 0x96f017fa53539be8uL)

private fun abiIHingeAngleSensor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHingeAngleSensor_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHingeAngleSensor_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHingeAngleSensor_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHingeAngleSensor_10(self: COpaquePointer?, a0: Double): Int = method(self, 10).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIHingeAngleSensorStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_HingeAngleSensor: CValue<GUID> get() = guidOf(0x4f998177u, 0x4080u, 0x56d8u, 0xa96f9d5b55944e55uL)

private fun abiIHingeAngleSensorStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHingeAngleSensorStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIHingeAngleSensorStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class HingeAngleSensor(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun getCurrentReadingAsync(): windows.devices.sensors.HingeAngleReading? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHingeAngleSensor_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xe0b8b19eu, 0x9472u, 0x5ffdu, 0x9bdeeee64def7c4fuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.sensors.HingeAngleReading(it) }
            }
        }
    }
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHingeAngleSensor_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val minReportThresholdInDegrees: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIHingeAngleSensor_8(ptr, out.ptr))
        out.value
    }
    var reportThresholdInDegrees: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIHingeAngleSensor_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIHingeAngleSensor_10(ptr, value))
        }
    fun onReadingChanged(handler: (windows.devices.sensors.HingeAngleSensor?, windows.devices.sensors.HingeAngleSensorReadingChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0x68de2bf4u, 0x243cu, 0x5aeeu, 0x9dd9d2e5e3165866uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.sensors.HingeAngleSensor(it) }
            val p1 = lent(a1) { windows.devices.sensors.HingeAngleSensorReadingChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe9d3be02u, 0xbfdfu, 0x437fu, 0x8c2988c77393d309uL)
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHingeAngleSensorStatics_6(factory("Windows.Devices.Sensors.HingeAngleSensor", guidOf(0xb7b63910u, 0xfbb1u, 0x4123u, 0x89ce4ea34eb0dfcauL)), out.ptr))
            takeHstring(out.value)
        }
    
        suspend fun getDefaultAsync(): windows.devices.sensors.HingeAngleSensor? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIHingeAngleSensorStatics_7(factory("Windows.Devices.Sensors.HingeAngleSensor", guidOf(0xb7b63910u, 0xfbb1u, 0x4123u, 0x89ce4ea34eb0dfcauL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xac3218c1u, 0x3ab8u, 0x5c26u, 0x936c00be405ac68buL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.sensors.HingeAngleSensor(it) }
                }
            }
        }
    
        suspend fun getRelatedToAdjacentPanelsAsync(firstPanelId: String, secondPanelId: String): windows.devices.sensors.HingeAngleSensor? {
            val operation = memScoped {
                val h0 = hstringOf(firstPanelId)
                val h1 = hstringOf(secondPanelId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIHingeAngleSensorStatics_8(factory("Windows.Devices.Sensors.HingeAngleSensor", guidOf(0xb7b63910u, 0xfbb1u, 0x4123u, 0x89ce4ea34eb0dfcauL)), h0, h1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xac3218c1u, 0x3ab8u, 0x5c26u, 0x936c00be405ac68buL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.sensors.HingeAngleSensor(it) }
                }
            }
        }
    
        suspend fun fromIdAsync(deviceId: String): windows.devices.sensors.HingeAngleSensor? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIHingeAngleSensorStatics_9(factory("Windows.Devices.Sensors.HingeAngleSensor", guidOf(0xb7b63910u, 0xfbb1u, 0x4123u, 0x89ce4ea34eb0dfcauL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xac3218c1u, 0x3ab8u, 0x5c26u, 0x936c00be405ac68buL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.sensors.HingeAngleSensor(it) }
                }
            }
        }
    
    }
}

private fun abiIHingeAngleSensorReadingChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HingeAngleSensorReadingChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val reading: windows.devices.sensors.HingeAngleReading? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHingeAngleSensorReadingChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.HingeAngleReading(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x24d9558bu, 0xfad0u, 0x42b8u, 0xa85478923049a1bauL)
    }
}

object HumanEngagement {
    const val Unknown: Int = 0
    const val Engaged: Int = 1
    const val Unengaged: Int = 2
}

object HumanPresence {
    const val Unknown: Int = 0
    const val Present: Int = 1
    const val NotPresent: Int = 2
}

private fun abiIHumanPresenceFeatures_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_UInt32: CValue<GUID> get() = guidOf(0xe5ce1a07u, 0x8d33u, 0x5007u, 0xba647d2508ccf85cuL)

class IVectorView_UInt32(ptr: COpaquePointer) : ComVector<UInt>(ptr) {
    override operator fun get(index: UInt): UInt = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_6_7790(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_7791(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe5ce1a07u, 0x8d33u, 0x5007u, 0xba647d2508ccf85cuL)
    }
}

private fun abiIHumanPresenceFeatures_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceFeatures_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceFeatures_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceFeatures_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceFeatures2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceFeatures3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HumanPresenceFeatures(ptr: COpaquePointer) : Inspectable(ptr) {
    val sensorId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHumanPresenceFeatures_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val supportedWakeOrLockDistancesInMillimeters: windows.devices.sensors.IVectorView_UInt32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHumanPresenceFeatures_7(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.IVectorView_UInt32(it) }
    }
    val isWakeOnApproachSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHumanPresenceFeatures_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isLockOnLeaveSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHumanPresenceFeatures_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isAttentionAwareDimmingSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHumanPresenceFeatures_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isAdaptiveDimmingSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHumanPresenceFeatures2_6(query(this@HumanPresenceFeatures.ptr, guidOf(0x8a9cddau, 0xd929u, 0x5ec2u, 0x81e2940bafa089cfuL)), out.ptr))
        out.value.toInt() != 0
    }
    val isOnlookerDetectionSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHumanPresenceFeatures3_6(query(this@HumanPresenceFeatures.ptr, guidOf(0xed4e03aau, 0x5ca2u, 0x5c02u, 0xb783262e91295619uL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbdb09fdau, 0x3244u, 0x557au, 0xbd298b004f59f2ccuL)
    }
}

private fun abiIHumanPresenceSensor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceSensor_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceSensor_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceSensor_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceSensor2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceSensor2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceSensor3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceSensor3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceSensor3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceSensor3_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceSensor3_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceSensorStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHumanPresenceSensorStatics2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceSensorStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_HumanPresenceSensor: CValue<GUID> get() = guidOf(0x2d73352eu, 0x5a7u, 0x5a04u, 0x8d54c95566932419uL)

private fun abiIHumanPresenceSensorStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHumanPresenceSensorStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HumanPresenceSensor(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHumanPresenceSensor_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val maxDetectableDistanceInMillimeters: windows.devices.sensors.IReference_UInt32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHumanPresenceSensor_7(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.IReference_UInt32(it) }
    }
    val minDetectableDistanceInMillimeters: windows.devices.sensors.IReference_UInt32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHumanPresenceSensor_8(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.IReference_UInt32(it) }
    }
    fun getCurrentReading(): windows.devices.sensors.HumanPresenceSensorReading? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHumanPresenceSensor_9(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.HumanPresenceSensorReading(it) }
    }
    fun onReadingChanged(handler: (windows.devices.sensors.HumanPresenceSensor?, windows.devices.sensors.HumanPresenceSensorReadingChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x329678bcu, 0x3d7cu, 0x5ff3u, 0x87cb4fc5e9fecf72uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.sensors.HumanPresenceSensor(it) }
            val p1 = lent(a1) { windows.devices.sensors.HumanPresenceSensorReadingChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val isPresenceSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHumanPresenceSensor2_6(query(this@HumanPresenceSensor.ptr, guidOf(0xf8833779u, 0x65feu, 0x541au, 0xb9d61e474a485e7auL)), out.ptr))
        out.value.toInt() != 0
    }
    val isEngagementSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHumanPresenceSensor2_7(query(this@HumanPresenceSensor.ptr, guidOf(0xf8833779u, 0x65feu, 0x541au, 0xb9d61e474a485e7auL)), out.ptr))
        out.value.toInt() != 0
    }
    val maxDetectablePersons: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHumanPresenceSensor3_6(query(this@HumanPresenceSensor.ptr, guidOf(0x963f006du, 0x90du, 0x532cu, 0x9eaf803a9f69285buL)), out.ptr))
        out.value
    }
    val minDetectableAzimuthInDegrees: windows.devices.sensors.IReference_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHumanPresenceSensor3_7(query(this@HumanPresenceSensor.ptr, guidOf(0x963f006du, 0x90du, 0x532cu, 0x9eaf803a9f69285buL)), out.ptr))
        out.value?.let { windows.devices.sensors.IReference_Double(it) }
    }
    val maxDetectableAzimuthInDegrees: windows.devices.sensors.IReference_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHumanPresenceSensor3_8(query(this@HumanPresenceSensor.ptr, guidOf(0x963f006du, 0x90du, 0x532cu, 0x9eaf803a9f69285buL)), out.ptr))
        out.value?.let { windows.devices.sensors.IReference_Double(it) }
    }
    val minDetectableAltitudeInDegrees: windows.devices.sensors.IReference_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHumanPresenceSensor3_9(query(this@HumanPresenceSensor.ptr, guidOf(0x963f006du, 0x90du, 0x532cu, 0x9eaf803a9f69285buL)), out.ptr))
        out.value?.let { windows.devices.sensors.IReference_Double(it) }
    }
    val maxDetectableAltitudeInDegrees: windows.devices.sensors.IReference_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHumanPresenceSensor3_10(query(this@HumanPresenceSensor.ptr, guidOf(0x963f006du, 0x90du, 0x532cu, 0x9eaf803a9f69285buL)), out.ptr))
        out.value?.let { windows.devices.sensors.IReference_Double(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2116788bu, 0xe389u, 0x5cc3u, 0x9a97cb17be1008bduL)
        fun fromId(sensorId: String): windows.devices.sensors.HumanPresenceSensor? = memScoped {
            val h0 = hstringOf(sensorId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHumanPresenceSensorStatics2_6(factory("Windows.Devices.Sensors.HumanPresenceSensor", guidOf(0x5de35843u, 0xd260u, 0x5a87u, 0x995eace91326e1c4uL)), h0, out.ptr))
            out.value?.let { windows.devices.sensors.HumanPresenceSensor(it) }
        }
    
        fun getDefault(): windows.devices.sensors.HumanPresenceSensor? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHumanPresenceSensorStatics2_7(factory("Windows.Devices.Sensors.HumanPresenceSensor", guidOf(0x5de35843u, 0xd260u, 0x5a87u, 0x995eace91326e1c4uL)), out.ptr))
            out.value?.let { windows.devices.sensors.HumanPresenceSensor(it) }
        }
    
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHumanPresenceSensorStatics_6(factory("Windows.Devices.Sensors.HumanPresenceSensor", guidOf(0x2ae89842u, 0xdba9u, 0x56b2u, 0x9f27eac69d621004uL)), out.ptr))
            takeHstring(out.value)
        }
    
        suspend fun fromIdAsync(sensorId: String): windows.devices.sensors.HumanPresenceSensor? {
            val operation = memScoped {
                val h0 = hstringOf(sensorId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIHumanPresenceSensorStatics_7(factory("Windows.Devices.Sensors.HumanPresenceSensor", guidOf(0x2ae89842u, 0xdba9u, 0x56b2u, 0x9f27eac69d621004uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xc0b6a4b5u, 0xb9edu, 0x55b7u, 0xaeecf9cfeff4381cuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.sensors.HumanPresenceSensor(it) }
                }
            }
        }
    
        suspend fun getDefaultAsync(): windows.devices.sensors.HumanPresenceSensor? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIHumanPresenceSensorStatics_8(factory("Windows.Devices.Sensors.HumanPresenceSensor", guidOf(0x2ae89842u, 0xdba9u, 0x56b2u, 0x9f27eac69d621004uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xc0b6a4b5u, 0xb9edu, 0x55b7u, 0xaeecf9cfeff4381cuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.sensors.HumanPresenceSensor(it) }
                }
            }
        }
    
    }
}

private fun abiIHumanPresenceSensorReading_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceSensorReading_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceSensorReading_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceSensorReading_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceSensorReading2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceSensorReading3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_DetectedPerson: CValue<GUID> get() = guidOf(0x1de993d5u, 0x739bu, 0x5f05u, 0x9985c36376df9f39uL)

class IVectorView_DetectedPerson(ptr: COpaquePointer) : ComVector<windows.devices.sensors.DetectedPerson?>(ptr) {
    override operator fun get(index: UInt): windows.devices.sensors.DetectedPerson? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_7790(ptr, index, out.ptr))
        out.value?.let { windows.devices.sensors.DetectedPerson(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_7791(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1de993d5u, 0x739bu, 0x5f05u, 0x9985c36376df9f39uL)
    }
}

private fun abiIHumanPresenceSensorReading3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HumanPresenceSensorReading(ptr: COpaquePointer) : Inspectable(ptr) {
    val timestamp: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIHumanPresenceSensorReading_6(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val presence: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHumanPresenceSensorReading_7(ptr, out.ptr))
        out.value
    }
    val engagement: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHumanPresenceSensorReading_8(ptr, out.ptr))
        out.value
    }
    val distanceInMillimeters: windows.devices.sensors.IReference_UInt32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHumanPresenceSensorReading_9(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.IReference_UInt32(it) }
    }
    val properties: windows.devices.sensors.IMapView_String_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHumanPresenceSensorReading2_6(query(this@HumanPresenceSensorReading.ptr, guidOf(0xc4f0e950u, 0x3bffu, 0x53d6u, 0xa0f8514ea3705c66uL)), out.ptr))
        out.value?.let { windows.devices.sensors.IMapView_String_Object(it) }
    }
    val onlookerPresence: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHumanPresenceSensorReading3_6(query(this@HumanPresenceSensorReading.ptr, guidOf(0xb876d918u, 0xf069u, 0x586fu, 0x90e37c6fa5c5d33auL)), out.ptr))
        out.value
    }
    val detectedPersons: windows.devices.sensors.IVectorView_DetectedPerson? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHumanPresenceSensorReading3_7(query(this@HumanPresenceSensorReading.ptr, guidOf(0xb876d918u, 0xf069u, 0x586fu, 0x90e37c6fa5c5d33auL)), out.ptr))
        out.value?.let { windows.devices.sensors.IVectorView_DetectedPerson(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x83533bf5u, 0xa85au, 0x5d50u, 0x8be46072d745a3bbuL)
    }
}

private fun abiIHumanPresenceSensorReadingChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HumanPresenceSensorReadingChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val reading: windows.devices.sensors.HumanPresenceSensorReading? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHumanPresenceSensorReadingChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.HumanPresenceSensorReading(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa9dc4583u, 0xfd69u, 0x5c5eu, 0xab1f942204eae2dbuL)
    }
}

val IID_IReference_DateTime: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)

class IReference_DateTime(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_7779(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)
    }
}

private fun abiIHumanPresenceSensorReadingUpdate_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceSensorReadingUpdate_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_HumanPresence: CValue<GUID> get() = guidOf(0xbacd473du, 0x348fu, 0x54d0u, 0x95c0ffd5379f8b7fuL)

class IReference_HumanPresence(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIReference_1_6_7779(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbacd473du, 0x348fu, 0x54d0u, 0x95c0ffd5379f8b7fuL)
    }
}

private fun abiIHumanPresenceSensorReadingUpdate_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceSensorReadingUpdate_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_HumanEngagement: CValue<GUID> get() = guidOf(0x148adf95u, 0xeb2cu, 0x5912u, 0x9c406dcec31357bduL)

class IReference_HumanEngagement(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIReference_1_6_7779(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x148adf95u, 0xeb2cu, 0x5912u, 0x9c406dcec31357bduL)
    }
}

private fun abiIHumanPresenceSensorReadingUpdate_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceSensorReadingUpdate_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceSensorReadingUpdate_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceSensorReadingUpdate_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceSensorReadingUpdate2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceSensorReadingUpdate2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HumanPresenceSensorReadingUpdate(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.Sensors.HumanPresenceSensorReadingUpdate"))
    var timestamp: windows.devices.sensors.IReference_DateTime?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHumanPresenceSensorReadingUpdate_6(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.IReference_DateTime(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)) }
            checkHresult(abiIHumanPresenceSensorReadingUpdate_7(ptr, q0))
        }
    var presence: windows.devices.sensors.IReference_HumanPresence?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHumanPresenceSensorReadingUpdate_8(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.IReference_HumanPresence(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xbacd473du, 0x348fu, 0x54d0u, 0x95c0ffd5379f8b7fuL)) }
            checkHresult(abiIHumanPresenceSensorReadingUpdate_9(ptr, q0))
        }
    var engagement: windows.devices.sensors.IReference_HumanEngagement?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHumanPresenceSensorReadingUpdate_10(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.IReference_HumanEngagement(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x148adf95u, 0xeb2cu, 0x5912u, 0x9c406dcec31357bduL)) }
            checkHresult(abiIHumanPresenceSensorReadingUpdate_11(ptr, q0))
        }
    var distanceInMillimeters: windows.devices.sensors.IReference_UInt32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHumanPresenceSensorReadingUpdate_12(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.IReference_UInt32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)) }
            checkHresult(abiIHumanPresenceSensorReadingUpdate_13(ptr, q0))
        }
    var onlookerPresence: windows.devices.sensors.IReference_HumanPresence?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHumanPresenceSensorReadingUpdate2_6(query(this@HumanPresenceSensorReadingUpdate.ptr, guidOf(0xbb95a033u, 0xc688u, 0x546au, 0x8e2db12642e7efebuL)), out.ptr))
        out.value?.let { windows.devices.sensors.IReference_HumanPresence(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xbacd473du, 0x348fu, 0x54d0u, 0x95c0ffd5379f8b7fuL)) }
            checkHresult(abiIHumanPresenceSensorReadingUpdate2_7(query(this@HumanPresenceSensorReadingUpdate.ptr, guidOf(0xbb95a033u, 0xc688u, 0x546au, 0x8e2db12642e7efebuL)), q0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x42419c77u, 0x6d2fu, 0x55a0u, 0x9e01c9cbe7b2d6dfuL)
    }
}

private fun abiIHumanPresenceSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceSettings_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceSettings_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceSettings_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIHumanPresenceSettings_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceSettings_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceSettings_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceSettings_13(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIHumanPresenceSettings_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceSettings_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceSettings_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceSettings_17(self: COpaquePointer?, a0: Long): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIHumanPresenceSettings_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceSettings_19(self: COpaquePointer?, a0: UByte): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIHumanPresenceSettings2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceSettings2_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIHumanPresenceSettings2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceSettings2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceSettings2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceSettings3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceSettings3_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIHumanPresenceSettings3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_HumanPresenceSettings: CValue<GUID> get() = guidOf(0x188393fu, 0xc6b5u, 0x5f2eu, 0xa2c58009113126e8uL)

private fun abiIHumanPresenceSettingsStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceSettingsStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceSettingsStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHumanPresenceSettingsStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_HumanPresenceFeatures: CValue<GUID> get() = guidOf(0x972df9u, 0x560bu, 0x5523u, 0xa611a78ff72f919auL)

private fun abiIHumanPresenceSettingsStatics_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHumanPresenceSettingsStatics_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IVectorView_TimeSpan: CValue<GUID> get() = guidOf(0x6b5828d7u, 0x6b8du, 0x58c4u, 0xba3a9f796710f53cuL)

class IVectorView_TimeSpan(ptr: COpaquePointer) : ComVector<windows.foundation.TimeSpan>(ptr) {
    override operator fun get(index: UInt): windows.foundation.TimeSpan = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIVectorView_1_6_7790(ptr, index, out))
        windows.foundation.TimeSpan.read(out)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_7791(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b5828d7u, 0x6b8du, 0x58c4u, 0xba3a9f796710f53cuL)
    }
}

private fun abiIHumanPresenceSettingsStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HumanPresenceSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    var sensorId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHumanPresenceSettings_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIHumanPresenceSettings_7(ptr, h0))
        }
    var isWakeOnApproachEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHumanPresenceSettings_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIHumanPresenceSettings_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    var wakeOnApproachDistanceInMillimeters: windows.devices.sensors.IReference_UInt32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHumanPresenceSettings_10(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.IReference_UInt32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)) }
            checkHresult(abiIHumanPresenceSettings_11(ptr, q0))
        }
    var isLockOnLeaveEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHumanPresenceSettings_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIHumanPresenceSettings_13(ptr, (if (value) 1 else 0).toUByte()))
        }
    var lockOnLeaveDistanceInMillimeters: windows.devices.sensors.IReference_UInt32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHumanPresenceSettings_14(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.IReference_UInt32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)) }
            checkHresult(abiIHumanPresenceSettings_15(ptr, q0))
        }
    var lockOnLeaveTimeout: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIHumanPresenceSettings_16(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIHumanPresenceSettings_17(ptr, byValue(s0, 8L)))
        }
    var isAttentionAwareDimmingEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHumanPresenceSettings_18(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIHumanPresenceSettings_19(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isAdaptiveDimmingEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHumanPresenceSettings2_6(query(this@HumanPresenceSettings.ptr, guidOf(0xa26f705eu, 0x8696u, 0x5eb4u, 0xb9e126a508de1cd4uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIHumanPresenceSettings2_7(query(this@HumanPresenceSettings.ptr, guidOf(0xa26f705eu, 0x8696u, 0x5eb4u, 0xb9e126a508de1cd4uL)), (if (value) 1 else 0).toUByte()))
        }
    val wakeOptions: windows.devices.sensors.WakeOnApproachOptions? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHumanPresenceSettings2_8(query(this@HumanPresenceSettings.ptr, guidOf(0xa26f705eu, 0x8696u, 0x5eb4u, 0xb9e126a508de1cd4uL)), out.ptr))
        out.value?.let { windows.devices.sensors.WakeOnApproachOptions(it) }
    }
    val dimmingOptions: windows.devices.sensors.AdaptiveDimmingOptions? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHumanPresenceSettings2_9(query(this@HumanPresenceSettings.ptr, guidOf(0xa26f705eu, 0x8696u, 0x5eb4u, 0xb9e126a508de1cd4uL)), out.ptr))
        out.value?.let { windows.devices.sensors.AdaptiveDimmingOptions(it) }
    }
    val lockOptions: windows.devices.sensors.LockOnLeaveOptions? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHumanPresenceSettings2_10(query(this@HumanPresenceSettings.ptr, guidOf(0xa26f705eu, 0x8696u, 0x5eb4u, 0xb9e126a508de1cd4uL)), out.ptr))
        out.value?.let { windows.devices.sensors.LockOnLeaveOptions(it) }
    }
    var isOnlookerDetectionEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHumanPresenceSettings3_6(query(this@HumanPresenceSettings.ptr, guidOf(0x89757226u, 0xacc1u, 0x4f58u, 0x81df47f1d69537f2uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIHumanPresenceSettings3_7(query(this@HumanPresenceSettings.ptr, guidOf(0x89757226u, 0xacc1u, 0x4f58u, 0x81df47f1d69537f2uL)), (if (value) 1 else 0).toUByte()))
        }
    val onlookerDetectionOptions: windows.devices.sensors.OnlookerDetectionOptions? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHumanPresenceSettings3_8(query(this@HumanPresenceSettings.ptr, guidOf(0x89757226u, 0xacc1u, 0x4f58u, 0x81df47f1d69537f2uL)), out.ptr))
        out.value?.let { windows.devices.sensors.OnlookerDetectionOptions(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xef4daf5bu, 0x7b7u, 0x5eb6u, 0x86bbb7ff49ce44fbuL)
        suspend fun getCurrentSettingsAsync(): windows.devices.sensors.HumanPresenceSettings? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIHumanPresenceSettingsStatics_6(factory("Windows.Devices.Sensors.HumanPresenceSettings", guidOf(0x7f343202u, 0xe010u, 0x52c4u, 0xaf0c04a8f1e033dauL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xab6a031bu, 0x43a8u, 0x5e3cu, 0xbcc104244635bda7uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.sensors.HumanPresenceSettings(it) }
                }
            }
        }
    
        fun getCurrentSettings(): windows.devices.sensors.HumanPresenceSettings? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHumanPresenceSettingsStatics_7(factory("Windows.Devices.Sensors.HumanPresenceSettings", guidOf(0x7f343202u, 0xe010u, 0x52c4u, 0xaf0c04a8f1e033dauL)), out.ptr))
            out.value?.let { windows.devices.sensors.HumanPresenceSettings(it) }
        }
    
        suspend fun updateSettingsAsync(settings: windows.devices.sensors.HumanPresenceSettings?): Unit {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIHumanPresenceSettingsStatics_8(factory("Windows.Devices.Sensors.HumanPresenceSettings", guidOf(0x7f343202u, 0xe010u, 0x52c4u, 0xaf0c04a8f1e033dauL)), settings?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        fun updateSettings(settings: windows.devices.sensors.HumanPresenceSettings?): Unit = memScoped {
            checkHresult(abiIHumanPresenceSettingsStatics_9(factory("Windows.Devices.Sensors.HumanPresenceSettings", guidOf(0x7f343202u, 0xe010u, 0x52c4u, 0xaf0c04a8f1e033dauL)), settings?.ptr))
            Unit
        }
    
        suspend fun getSupportedFeaturesForSensorIdAsync(sensorId: String): windows.devices.sensors.HumanPresenceFeatures? {
            val operation = memScoped {
                val h0 = hstringOf(sensorId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIHumanPresenceSettingsStatics_10(factory("Windows.Devices.Sensors.HumanPresenceSettings", guidOf(0x7f343202u, 0xe010u, 0x52c4u, 0xaf0c04a8f1e033dauL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x2f6b31a3u, 0x3d97u, 0x5327u, 0xafbf75e45fdd69f8uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.sensors.HumanPresenceFeatures(it) }
                }
            }
        }
    
        fun getSupportedFeaturesForSensorId(sensorId: String): windows.devices.sensors.HumanPresenceFeatures? = memScoped {
            val h0 = hstringOf(sensorId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHumanPresenceSettingsStatics_11(factory("Windows.Devices.Sensors.HumanPresenceSettings", guidOf(0x7f343202u, 0xe010u, 0x52c4u, 0xaf0c04a8f1e033dauL)), h0, out.ptr))
            out.value?.let { windows.devices.sensors.HumanPresenceFeatures(it) }
        }
    
        fun getSupportedLockOnLeaveTimeouts(): windows.devices.sensors.IVectorView_TimeSpan? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHumanPresenceSettingsStatics_12(factory("Windows.Devices.Sensors.HumanPresenceSettings", guidOf(0x7f343202u, 0xe010u, 0x52c4u, 0xaf0c04a8f1e033dauL)), out.ptr))
            out.value?.let { windows.devices.sensors.IVectorView_TimeSpan(it) }
        }
    
        fun onSettingsChanged(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Devices.Sensors.HumanPresenceSettings", guidOf(0x7f343202u, 0xe010u, 0x52c4u, 0xaf0c04a8f1e033dauL)), 13, 14, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
    }
}

private fun abiIHumanPresenceSensorExtension_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceSensorExtension_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIHumanPresenceSensorExtension_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHumanPresenceSensorExtension_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHumanPresenceSensorExtension_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIHumanPresenceSensorExtension_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIHumanPresenceSensorExtension_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IHumanPresenceSensorExtension(ptr: COpaquePointer) : Inspectable(ptr) {
    fun initialize(deviceInterface: String): Unit = memScoped {
        val h0 = hstringOf(deviceInterface)
        checkHresult(abiIHumanPresenceSensorExtension_6(ptr, h0))
        Unit
    }
    fun start(): Unit = memScoped {
        checkHresult(abiIHumanPresenceSensorExtension_7(ptr))
        Unit
    }
    fun processReading(reading: windows.devices.sensors.HumanPresenceSensorReading?): windows.devices.sensors.HumanPresenceSensorReadingUpdate? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHumanPresenceSensorExtension_8(ptr, reading?.ptr, out.ptr))
        out.value?.let { windows.devices.sensors.HumanPresenceSensorReadingUpdate(it) }
    }
    fun processReadingTimeoutExpired(reading: windows.devices.sensors.HumanPresenceSensorReading?): Unit = memScoped {
        checkHresult(abiIHumanPresenceSensorExtension_9(ptr, reading?.ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIHumanPresenceSensorExtension_10(ptr))
        Unit
    }
    fun uninitialize(): Unit = memScoped {
        checkHresult(abiIHumanPresenceSensorExtension_11(ptr))
        Unit
    }
    fun reset(): Unit = memScoped {
        checkHresult(abiIHumanPresenceSensorExtension_12(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3e526a71u, 0x2d1du, 0x5d43u, 0x8a8ea434a8242ef0uL)
    }
}

class ISensorDataThreshold(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x54daec61u, 0xfe4bu, 0x4e07u, 0xb2603a4cdfbe396euL)
    }
}

private fun abiIInclinometer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInclinometer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInclinometer_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInclinometer_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInclinometerDeviceId_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInclinometer2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInclinometer2_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInclinometer2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInclinometer3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInclinometer3_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIInclinometer3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInclinometer4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInclinometerStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInclinometerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInclinometerStatics4_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IAsyncOperation_Inclinometer: CValue<GUID> get() = guidOf(0x84ebb496u, 0xb69au, 0x53cdu, 0xb690a46189822b01uL)

private fun abiIInclinometerStatics4_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIInclinometerStatics3_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class Inclinometer(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getCurrentReading(): windows.devices.sensors.InclinometerReading? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInclinometer_6(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.InclinometerReading(it) }
    }
    val minimumReportInterval: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIInclinometer_7(ptr, out.ptr))
        out.value
    }
    var reportInterval: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIInclinometer_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInclinometer_8(ptr, value))
        }
    fun onReadingChanged(handler: (windows.devices.sensors.Inclinometer?, windows.devices.sensors.InclinometerReadingChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x6f3b411fu, 0xd147u, 0x59f1u, 0xbbe47bec396c7b6euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.sensors.Inclinometer(it) }
            val p1 = lent(a1) { windows.devices.sensors.InclinometerReadingChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInclinometerDeviceId_6(query(this@Inclinometer.ptr, guidOf(0x1e91982u, 0x41ffu, 0x4406u, 0xae8362210ff16fe3uL)), out.ptr))
        takeHstring(out.value)
    }
    var readingTransform: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIInclinometer2_7(query(this@Inclinometer.ptr, guidOf(0x29f3393u, 0x28b2u, 0x45f8u, 0xbb1661e86a7fae6euL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInclinometer2_6(query(this@Inclinometer.ptr, guidOf(0x29f3393u, 0x28b2u, 0x45f8u, 0xbb1661e86a7fae6euL)), value))
        }
    val readingType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInclinometer2_8(query(this@Inclinometer.ptr, guidOf(0x29f3393u, 0x28b2u, 0x45f8u, 0xbb1661e86a7fae6euL)), out.ptr))
        out.value
    }
    var reportLatency: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIInclinometer3_7(query(this@Inclinometer.ptr, guidOf(0x3a095004u, 0xd765u, 0x4384u, 0xa3d70283f3abe6aeuL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInclinometer3_6(query(this@Inclinometer.ptr, guidOf(0x3a095004u, 0xd765u, 0x4384u, 0xa3d70283f3abe6aeuL)), value))
        }
    val maxBatchSize: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIInclinometer3_8(query(this@Inclinometer.ptr, guidOf(0x3a095004u, 0xd765u, 0x4384u, 0xa3d70283f3abe6aeuL)), out.ptr))
        out.value
    }
    val reportThreshold: windows.devices.sensors.InclinometerDataThreshold? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInclinometer4_6(query(this@Inclinometer.ptr, guidOf(0x43852618u, 0x8fcau, 0x548eu, 0xbbf55c50412b6aa4uL)), out.ptr))
        out.value?.let { windows.devices.sensors.InclinometerDataThreshold(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2648ca6fu, 0x2286u, 0x406fu, 0x9161f0c4bd806ebfuL)
        fun getDefaultForRelativeReadings(): windows.devices.sensors.Inclinometer? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInclinometerStatics2_6(factory("Windows.Devices.Sensors.Inclinometer", guidOf(0x43f9775u, 0x6a1eu, 0x499cu, 0x86e0638c1a864b00uL)), out.ptr))
            out.value?.let { windows.devices.sensors.Inclinometer(it) }
        }
    
        fun getDefault(): windows.devices.sensors.Inclinometer? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInclinometerStatics_6(factory("Windows.Devices.Sensors.Inclinometer", guidOf(0xf22ec551u, 0x9c30u, 0x453au, 0x8b493c3eeb33cb61uL)), out.ptr))
            out.value?.let { windows.devices.sensors.Inclinometer(it) }
        }
    
        fun getDeviceSelector(readingType: Int): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInclinometerStatics4_6(factory("Windows.Devices.Sensors.Inclinometer", guidOf(0xe8ba96f9u, 0x6e85u, 0x4a83u, 0xaed0d7cdcc9856c8uL)), readingType, out.ptr))
            takeHstring(out.value)
        }
    
        suspend fun fromIdAsync(deviceId: String): windows.devices.sensors.Inclinometer? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIInclinometerStatics4_7(factory("Windows.Devices.Sensors.Inclinometer", guidOf(0xe8ba96f9u, 0x6e85u, 0x4a83u, 0xaed0d7cdcc9856c8uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x8f0ede2au, 0x2d0fu, 0x55f6u, 0x95663c21385fae64uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.sensors.Inclinometer(it) }
                }
            }
        }
    
        fun getDefault(sensorReadingtype: Int): windows.devices.sensors.Inclinometer? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInclinometerStatics3_6(factory("Windows.Devices.Sensors.Inclinometer", guidOf(0xbd9a4280u, 0xb91au, 0x4829u, 0x9392abc0b6bdf2b4uL)), sensorReadingtype, out.ptr))
            out.value?.let { windows.devices.sensors.Inclinometer(it) }
        }
    
    }
}

private fun abiIInclinometerDataThreshold_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInclinometerDataThreshold_7(self: COpaquePointer?, a0: Float): Int = method(self, 7).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIInclinometerDataThreshold_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInclinometerDataThreshold_9(self: COpaquePointer?, a0: Float): Int = method(self, 9).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIInclinometerDataThreshold_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInclinometerDataThreshold_11(self: COpaquePointer?, a0: Float): Int = method(self, 11).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

class InclinometerDataThreshold(ptr: COpaquePointer) : Inspectable(ptr) {
    var pitchInDegrees: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIInclinometerDataThreshold_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInclinometerDataThreshold_7(ptr, value))
        }
    var rollInDegrees: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIInclinometerDataThreshold_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInclinometerDataThreshold_9(ptr, value))
        }
    var yawInDegrees: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIInclinometerDataThreshold_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInclinometerDataThreshold_11(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf80a4783u, 0x7bfeu, 0x545eu, 0xbb60a0ebc47bd2fbuL)
    }
}

private fun abiIInclinometerReading_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInclinometerReading_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInclinometerReading_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInclinometerReading_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInclinometerReadingYawAccuracy_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInclinometerReading2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInclinometerReading2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class InclinometerReading(ptr: COpaquePointer) : Inspectable(ptr) {
    val timestamp: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIInclinometerReading_6(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val pitchDegrees: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIInclinometerReading_7(ptr, out.ptr))
        out.value
    }
    val rollDegrees: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIInclinometerReading_8(ptr, out.ptr))
        out.value
    }
    val yawDegrees: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIInclinometerReading_9(ptr, out.ptr))
        out.value
    }
    val yawAccuracy: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInclinometerReadingYawAccuracy_6(query(this@InclinometerReading.ptr, guidOf(0xb453e880u, 0x1fe3u, 0x4986u, 0xa257e6ece2723949uL)), out.ptr))
        out.value
    }
    val performanceCount: windows.devices.sensors.IReference_TimeSpan? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInclinometerReading2_6(query(this@InclinometerReading.ptr, guidOf(0x4f164781u, 0xe90bu, 0x4658u, 0x89150103e08a805auL)), out.ptr))
        out.value?.let { windows.devices.sensors.IReference_TimeSpan(it) }
    }
    val properties: windows.devices.sensors.IMapView_String_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInclinometerReading2_7(query(this@InclinometerReading.ptr, guidOf(0x4f164781u, 0xe90bu, 0x4658u, 0x89150103e08a805auL)), out.ptr))
        out.value?.let { windows.devices.sensors.IMapView_String_Object(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f44f055u, 0xb6f6u, 0x497fu, 0xb1271a775e501458uL)
    }
}

private fun abiIInclinometerReadingChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class InclinometerReadingChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val reading: windows.devices.sensors.InclinometerReading? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInclinometerReadingChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.InclinometerReading(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4ae91dc1u, 0xe7ebu, 0x4938u, 0x8511ae0d6b440438uL)
    }
}

private fun abiILightSensor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILightSensor_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILightSensor_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILightSensor_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiILightSensorDeviceId_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILightSensor2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILightSensor2_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiILightSensor2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILightSensor3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILightSensor4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILightSensorStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_LightSensor: CValue<GUID> get() = guidOf(0x380e592cu, 0x47a0u, 0x5df4u, 0x8de2b2eefa9db8aduL)

private fun abiILightSensorStatics2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILightSensorStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LightSensor(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getCurrentReading(): windows.devices.sensors.LightSensorReading? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILightSensor_6(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.LightSensorReading(it) }
    }
    val minimumReportInterval: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiILightSensor_7(ptr, out.ptr))
        out.value
    }
    var reportInterval: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiILightSensor_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILightSensor_8(ptr, value))
        }
    fun onReadingChanged(handler: (windows.devices.sensors.LightSensor?, windows.devices.sensors.LightSensorReadingChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x1ecf183au, 0x9f0au, 0x5f73u, 0x92255a33eab5594fuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.sensors.LightSensor(it) }
            val p1 = lent(a1) { windows.devices.sensors.LightSensorReadingChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILightSensorDeviceId_6(query(this@LightSensor.ptr, guidOf(0x7fee49f8u, 0xafbu, 0x4f51u, 0x87f06c26375ce94fuL)), out.ptr))
        takeHstring(out.value)
    }
    var reportLatency: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiILightSensor2_7(query(this@LightSensor.ptr, guidOf(0x486b24e8u, 0xa94cu, 0x4090u, 0x8f4809f782a9f7d5uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILightSensor2_6(query(this@LightSensor.ptr, guidOf(0x486b24e8u, 0xa94cu, 0x4090u, 0x8f4809f782a9f7d5uL)), value))
        }
    val maxBatchSize: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiILightSensor2_8(query(this@LightSensor.ptr, guidOf(0x486b24e8u, 0xa94cu, 0x4090u, 0x8f4809f782a9f7d5uL)), out.ptr))
        out.value
    }
    val reportThreshold: windows.devices.sensors.LightSensorDataThreshold? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILightSensor3_6(query(this@LightSensor.ptr, guidOf(0x4876d0ffu, 0x9f4cu, 0x5f72u, 0xadbda3471b063c00uL)), out.ptr))
        out.value?.let { windows.devices.sensors.LightSensorDataThreshold(it) }
    }
    fun isChromaticitySupported(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILightSensor4_6(query(this@LightSensor.ptr, guidOf(0x6167be97u, 0x6390u, 0x404cu, 0x9c19445311c6a1d3uL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf84c0718u, 0xc54u, 0x47aeu, 0x922e789f57fb03a0uL)
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILightSensorStatics2_6(factory("Windows.Devices.Sensors.LightSensor", guidOf(0xec0a650u, 0xddc6u, 0x40abu, 0xace3ec3359d42c51uL)), out.ptr))
            takeHstring(out.value)
        }
    
        suspend fun fromIdAsync(deviceId: String): windows.devices.sensors.LightSensor? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILightSensorStatics2_7(factory("Windows.Devices.Sensors.LightSensor", guidOf(0xec0a650u, 0xddc6u, 0x40abu, 0xace3ec3359d42c51uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x5d04e2bfu, 0x5163u, 0x5238u, 0x8f23ce470b30340duL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.sensors.LightSensor(it) }
                }
            }
        }
    
        fun getDefault(): windows.devices.sensors.LightSensor? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILightSensorStatics_6(factory("Windows.Devices.Sensors.LightSensor", guidOf(0x45db8c84u, 0xc3a8u, 0x471eu, 0x9a536457fad87c0euL)), out.ptr))
            out.value?.let { windows.devices.sensors.LightSensor(it) }
        }
    
    }
}

data class LightSensorChromaticity(val x: Double, val y: Double) {
    fun write(memory: COpaquePointer) {
        fieldAt<DoubleVar>(memory, 0L).value = x
        fieldAt<DoubleVar>(memory, 8L).value = y
    }

    companion object {
        fun read(memory: COpaquePointer): LightSensorChromaticity = LightSensorChromaticity(fieldAt<DoubleVar>(memory, 0L).value, fieldAt<DoubleVar>(memory, 8L).value)
    }
}

private fun abiILightSensorDataThreshold_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILightSensorDataThreshold_7(self: COpaquePointer?, a0: Float): Int = method(self, 7).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiILightSensorDataThreshold_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILightSensorDataThreshold_9(self: COpaquePointer?, a0: Float): Int = method(self, 9).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiILightSensorDataThreshold2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILightSensorDataThreshold2_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class LightSensorDataThreshold(ptr: COpaquePointer) : Inspectable(ptr) {
    var luxPercentage: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiILightSensorDataThreshold_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILightSensorDataThreshold_7(ptr, value))
        }
    var absoluteLux: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiILightSensorDataThreshold_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILightSensorDataThreshold_9(ptr, value))
        }
    var chromaticity: windows.devices.sensors.LightSensorChromaticity
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiILightSensorDataThreshold2_6(query(this@LightSensorDataThreshold.ptr, guidOf(0x6f040fbdu, 0xe08bu, 0x5b97u, 0x8f61dd4ee66b1733uL)), out))
        windows.devices.sensors.LightSensorChromaticity.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiILightSensorDataThreshold2_7(query(this@LightSensorDataThreshold.ptr, guidOf(0x6f040fbdu, 0xe08bu, 0x5b97u, 0x8f61dd4ee66b1733uL)), byValue(s0, 16L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb160afd1u, 0x878fu, 0x5492u, 0x9f2c33dc3ae584a3uL)
    }
}

private fun abiILightSensorReading_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILightSensorReading_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILightSensorReading2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILightSensorReading2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILightSensorReading3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LightSensorReading(ptr: COpaquePointer) : Inspectable(ptr) {
    val timestamp: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILightSensorReading_6(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val illuminanceInLux: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiILightSensorReading_7(ptr, out.ptr))
        out.value
    }
    val performanceCount: windows.devices.sensors.IReference_TimeSpan? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILightSensorReading2_6(query(this@LightSensorReading.ptr, guidOf(0xb7512185u, 0x44a3u, 0x44c9u, 0x81909ef6de0a8a74uL)), out.ptr))
        out.value?.let { windows.devices.sensors.IReference_TimeSpan(it) }
    }
    val properties: windows.devices.sensors.IMapView_String_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILightSensorReading2_7(query(this@LightSensorReading.ptr, guidOf(0xb7512185u, 0x44a3u, 0x44c9u, 0x81909ef6de0a8a74uL)), out.ptr))
        out.value?.let { windows.devices.sensors.IMapView_String_Object(it) }
    }
    val chromaticity: windows.devices.sensors.LightSensorChromaticity get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiILightSensorReading3_6(query(this@LightSensorReading.ptr, guidOf(0xf338ee06u, 0x96afu, 0x4029u, 0xb53061acc05b7cfeuL)), out))
        windows.devices.sensors.LightSensorChromaticity.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xffdf6300u, 0x227cu, 0x4d2bu, 0xb302fc0142485c68uL)
    }
}

private fun abiILightSensorReadingChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LightSensorReadingChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val reading: windows.devices.sensors.LightSensorReading? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILightSensorReadingChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.LightSensorReading(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa3a2f4cfu, 0x258bu, 0x420cu, 0xb8ab8edd601ecf50uL)
    }
}

private fun abiILockOnLeaveOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILockOnLeaveOptions_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class LockOnLeaveOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    var allowWhenExternalDisplayConnected: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILockOnLeaveOptions_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiILockOnLeaveOptions_7(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c6bf8bdu, 0x4c1u, 0x5829u, 0x8d4e70521755b8beuL)
    }
}

private fun abiIMagnetometer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagnetometer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagnetometer_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagnetometer_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMagnetometerDeviceId_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagnetometer2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagnetometer2_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMagnetometer3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagnetometer3_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMagnetometer3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagnetometer4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagnetometerStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_Magnetometer: CValue<GUID> get() = guidOf(0xb0455443u, 0xe790u, 0x5aa3u, 0x87674932032274eeuL)

private fun abiIMagnetometerStatics2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMagnetometerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Magnetometer(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getCurrentReading(): windows.devices.sensors.MagnetometerReading? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagnetometer_6(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.MagnetometerReading(it) }
    }
    val minimumReportInterval: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMagnetometer_7(ptr, out.ptr))
        out.value
    }
    var reportInterval: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMagnetometer_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMagnetometer_8(ptr, value))
        }
    fun onReadingChanged(handler: (windows.devices.sensors.Magnetometer?, windows.devices.sensors.MagnetometerReadingChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0xf9a0da76u, 0xc4fdu, 0x50abu, 0x98b6bfd26d6d3d82uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.sensors.Magnetometer(it) }
            val p1 = lent(a1) { windows.devices.sensors.MagnetometerReadingChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagnetometerDeviceId_6(query(this@Magnetometer.ptr, guidOf(0x58b498c2u, 0x7e4bu, 0x404cu, 0x9fc55de8b40ebae3uL)), out.ptr))
        takeHstring(out.value)
    }
    var readingTransform: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMagnetometer2_7(query(this@Magnetometer.ptr, guidOf(0xb4656c85u, 0x26f6u, 0x444bu, 0xa9e2a23f966cd368uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMagnetometer2_6(query(this@Magnetometer.ptr, guidOf(0xb4656c85u, 0x26f6u, 0x444bu, 0xa9e2a23f966cd368uL)), value))
        }
    var reportLatency: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMagnetometer3_7(query(this@Magnetometer.ptr, guidOf(0xbe93db7cu, 0xa625u, 0x48efu, 0xacf7fac104832671uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMagnetometer3_6(query(this@Magnetometer.ptr, guidOf(0xbe93db7cu, 0xa625u, 0x48efu, 0xacf7fac104832671uL)), value))
        }
    val maxBatchSize: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMagnetometer3_8(query(this@Magnetometer.ptr, guidOf(0xbe93db7cu, 0xa625u, 0x48efu, 0xacf7fac104832671uL)), out.ptr))
        out.value
    }
    val reportThreshold: windows.devices.sensors.MagnetometerDataThreshold? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagnetometer4_6(query(this@Magnetometer.ptr, guidOf(0xdfb17901u, 0x3e0fu, 0x508fu, 0xb24bf2bb75015f40uL)), out.ptr))
        out.value?.let { windows.devices.sensors.MagnetometerDataThreshold(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x484f626eu, 0xd3c9u, 0x4111u, 0xb3f62cf1faa418d5uL)
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMagnetometerStatics2_6(factory("Windows.Devices.Sensors.Magnetometer", guidOf(0x2c0819f0u, 0xffc6u, 0x4f89u, 0xa06f18fa10792933uL)), out.ptr))
            takeHstring(out.value)
        }
    
        suspend fun fromIdAsync(deviceId: String): windows.devices.sensors.Magnetometer? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIMagnetometerStatics2_7(factory("Windows.Devices.Sensors.Magnetometer", guidOf(0x2c0819f0u, 0xffc6u, 0x4f89u, 0xa06f18fa10792933uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x46e0a768u, 0x9645u, 0x51a6u, 0xb6a71e5f4b40e1f3uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.sensors.Magnetometer(it) }
                }
            }
        }
    
        fun getDefault(): windows.devices.sensors.Magnetometer? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMagnetometerStatics_6(factory("Windows.Devices.Sensors.Magnetometer", guidOf(0x853c64ccu, 0x698u, 0x4ddau, 0xa6df9cb9cc4ab40auL)), out.ptr))
            out.value?.let { windows.devices.sensors.Magnetometer(it) }
        }
    
    }
}

object MagnetometerAccuracy {
    const val Unknown: Int = 0
    const val Unreliable: Int = 1
    const val Approximate: Int = 2
    const val High: Int = 3
}

private fun abiIMagnetometerDataThreshold_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagnetometerDataThreshold_7(self: COpaquePointer?, a0: Float): Int = method(self, 7).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIMagnetometerDataThreshold_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagnetometerDataThreshold_9(self: COpaquePointer?, a0: Float): Int = method(self, 9).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIMagnetometerDataThreshold_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagnetometerDataThreshold_11(self: COpaquePointer?, a0: Float): Int = method(self, 11).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

class MagnetometerDataThreshold(ptr: COpaquePointer) : Inspectable(ptr) {
    var xAxisMicroteslas: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIMagnetometerDataThreshold_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMagnetometerDataThreshold_7(ptr, value))
        }
    var yAxisMicroteslas: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIMagnetometerDataThreshold_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMagnetometerDataThreshold_9(ptr, value))
        }
    var zAxisMicroteslas: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIMagnetometerDataThreshold_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMagnetometerDataThreshold_11(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd177cb01u, 0x9063u, 0x5fa5u, 0xb596b445e9dc3401uL)
    }
}

private fun abiIMagnetometerReading_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagnetometerReading_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagnetometerReading_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagnetometerReading_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagnetometerReading_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagnetometerReading2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagnetometerReading2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MagnetometerReading(ptr: COpaquePointer) : Inspectable(ptr) {
    val timestamp: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMagnetometerReading_6(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val magneticFieldX: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIMagnetometerReading_7(ptr, out.ptr))
        out.value
    }
    val magneticFieldY: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIMagnetometerReading_8(ptr, out.ptr))
        out.value
    }
    val magneticFieldZ: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIMagnetometerReading_9(ptr, out.ptr))
        out.value
    }
    val directionalAccuracy: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMagnetometerReading_10(ptr, out.ptr))
        out.value
    }
    val performanceCount: windows.devices.sensors.IReference_TimeSpan? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagnetometerReading2_6(query(this@MagnetometerReading.ptr, guidOf(0xd4c95c61u, 0x61d9u, 0x404bu, 0xa328066f177a1409uL)), out.ptr))
        out.value?.let { windows.devices.sensors.IReference_TimeSpan(it) }
    }
    val properties: windows.devices.sensors.IMapView_String_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagnetometerReading2_7(query(this@MagnetometerReading.ptr, guidOf(0xd4c95c61u, 0x61d9u, 0x404bu, 0xa328066f177a1409uL)), out.ptr))
        out.value?.let { windows.devices.sensors.IMapView_String_Object(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc2cc40du, 0xebfdu, 0x4e5cu, 0xbb11afc29b3cae61uL)
    }
}

private fun abiIMagnetometerReadingChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MagnetometerReadingChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val reading: windows.devices.sensors.MagnetometerReading? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagnetometerReadingChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.MagnetometerReading(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x17eae872u, 0x2eb9u, 0x4ee7u, 0x8ad03127537d949buL)
    }
}

object OnlookerDetectionAction {
    const val Dim: Int = 0
    const val Notify: Int = 1
    const val DimAndNotify: Int = 2
}

object OnlookerDetectionBackOnMode {
    const val Manually: Int = 0
    const val OneHour: Int = 1
    const val FourHours: Int = 2
    const val OneDay: Int = 3
}

private fun abiIOnlookerDetectionOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOnlookerDetectionOptions_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIOnlookerDetectionOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOnlookerDetectionOptions_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class OnlookerDetectionOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    var action: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIOnlookerDetectionOptions_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIOnlookerDetectionOptions_7(ptr, value))
        }
    var backOnMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIOnlookerDetectionOptions_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIOnlookerDetectionOptions_9(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x412b36fu, 0x36e6u, 0x51e2u, 0x876e65197cc53c12uL)
    }
}

private fun abiIOrientationSensor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOrientationSensor_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOrientationSensor_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOrientationSensor_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIOrientationSensorDeviceId_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOrientationSensor2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOrientationSensor2_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIOrientationSensor2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOrientationSensor3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOrientationSensor3_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIOrientationSensor3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOrientationSensorStatics3_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIOrientationSensorStatics3_7(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIOrientationSensorStatics4_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIOrientationSensorStatics4_7(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

val IID_IAsyncOperation_OrientationSensor: CValue<GUID> get() = guidOf(0x8ef36aa8u, 0x6f6du, 0x538bu, 0xa42b37af7369049euL)

private fun abiIOrientationSensorStatics4_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOrientationSensorStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOrientationSensorStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class OrientationSensor(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getCurrentReading(): windows.devices.sensors.OrientationSensorReading? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIOrientationSensor_6(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.OrientationSensorReading(it) }
    }
    val minimumReportInterval: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIOrientationSensor_7(ptr, out.ptr))
        out.value
    }
    var reportInterval: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIOrientationSensor_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIOrientationSensor_8(ptr, value))
        }
    fun onReadingChanged(handler: (windows.devices.sensors.OrientationSensor?, windows.devices.sensors.OrientationSensorReadingChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x91ae0c43u, 0xe1f7u, 0x577du, 0xa1618aaf275eb927uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.sensors.OrientationSensor(it) }
            val p1 = lent(a1) { windows.devices.sensors.OrientationSensorReadingChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIOrientationSensorDeviceId_6(query(this@OrientationSensor.ptr, guidOf(0x5a69b648u, 0x4c29u, 0x49ecu, 0xb28fea1d117b66f0uL)), out.ptr))
        takeHstring(out.value)
    }
    var readingTransform: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIOrientationSensor2_7(query(this@OrientationSensor.ptr, guidOf(0xd924cf9u, 0x2f1fu, 0x49c9u, 0x80424a1813d67760uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIOrientationSensor2_6(query(this@OrientationSensor.ptr, guidOf(0xd924cf9u, 0x2f1fu, 0x49c9u, 0x80424a1813d67760uL)), value))
        }
    val readingType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIOrientationSensor2_8(query(this@OrientationSensor.ptr, guidOf(0xd924cf9u, 0x2f1fu, 0x49c9u, 0x80424a1813d67760uL)), out.ptr))
        out.value
    }
    var reportLatency: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIOrientationSensor3_7(query(this@OrientationSensor.ptr, guidOf(0x2cce578du, 0x646bu, 0x48c5u, 0xb7ee44fdc4c6aafduL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIOrientationSensor3_6(query(this@OrientationSensor.ptr, guidOf(0x2cce578du, 0x646bu, 0x48c5u, 0xb7ee44fdc4c6aafduL)), value))
        }
    val maxBatchSize: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIOrientationSensor3_8(query(this@OrientationSensor.ptr, guidOf(0x2cce578du, 0x646bu, 0x48c5u, 0xb7ee44fdc4c6aafduL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e354635u, 0xcf6bu, 0x4c63u, 0xabd810252b0bf6ecuL)
        fun getDefault(sensorReadingtype: Int): windows.devices.sensors.OrientationSensor? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIOrientationSensorStatics3_6(factory("Windows.Devices.Sensors.OrientationSensor", guidOf(0xd82ce920u, 0x2777u, 0x40ffu, 0x9f59d654b085f12fuL)), sensorReadingtype, out.ptr))
            out.value?.let { windows.devices.sensors.OrientationSensor(it) }
        }
    
        fun getDefault(sensorReadingType: Int, optimizationGoal: Int): windows.devices.sensors.OrientationSensor? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIOrientationSensorStatics3_7(factory("Windows.Devices.Sensors.OrientationSensor", guidOf(0xd82ce920u, 0x2777u, 0x40ffu, 0x9f59d654b085f12fuL)), sensorReadingType, optimizationGoal, out.ptr))
            out.value?.let { windows.devices.sensors.OrientationSensor(it) }
        }
    
        fun getDeviceSelector(readingType: Int): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIOrientationSensorStatics4_6(factory("Windows.Devices.Sensors.OrientationSensor", guidOf(0xa67feb55u, 0x2c85u, 0x4b28u, 0xa0fe58c4b20495f5uL)), readingType, out.ptr))
            takeHstring(out.value)
        }
    
        fun getDeviceSelector(readingType: Int, optimizationGoal: Int): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIOrientationSensorStatics4_7(factory("Windows.Devices.Sensors.OrientationSensor", guidOf(0xa67feb55u, 0x2c85u, 0x4b28u, 0xa0fe58c4b20495f5uL)), readingType, optimizationGoal, out.ptr))
            takeHstring(out.value)
        }
    
        suspend fun fromIdAsync(deviceId: String): windows.devices.sensors.OrientationSensor? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIOrientationSensorStatics4_8(factory("Windows.Devices.Sensors.OrientationSensor", guidOf(0xa67feb55u, 0x2c85u, 0x4b28u, 0xa0fe58c4b20495f5uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x8330b323u, 0x6695u, 0x53d4u, 0xacd7b60c24c1b879uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.sensors.OrientationSensor(it) }
                }
            }
        }
    
        fun getDefaultForRelativeReadings(): windows.devices.sensors.OrientationSensor? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIOrientationSensorStatics2_6(factory("Windows.Devices.Sensors.OrientationSensor", guidOf(0x59da0d0bu, 0xd40au, 0x4c71u, 0x92768a272a0a6619uL)), out.ptr))
            out.value?.let { windows.devices.sensors.OrientationSensor(it) }
        }
    
        fun getDefault(): windows.devices.sensors.OrientationSensor? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIOrientationSensorStatics_6(factory("Windows.Devices.Sensors.OrientationSensor", guidOf(0x10ef8712u, 0xfb4cu, 0x428au, 0x898b2765e409e669uL)), out.ptr))
            out.value?.let { windows.devices.sensors.OrientationSensor(it) }
        }
    
    }
}

private fun abiIOrientationSensorReading_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOrientationSensorReading_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOrientationSensorReading_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOrientationSensorReadingYawAccuracy_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOrientationSensorReading2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOrientationSensorReading2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class OrientationSensorReading(ptr: COpaquePointer) : Inspectable(ptr) {
    val timestamp: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIOrientationSensorReading_6(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val rotationMatrix: windows.devices.sensors.SensorRotationMatrix? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIOrientationSensorReading_7(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.SensorRotationMatrix(it) }
    }
    val quaternion: windows.devices.sensors.SensorQuaternion? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIOrientationSensorReading_8(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.SensorQuaternion(it) }
    }
    val yawAccuracy: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIOrientationSensorReadingYawAccuracy_6(query(this@OrientationSensorReading.ptr, guidOf(0xd1ac9824u, 0x3f5au, 0x49a2u, 0xbc7b1180bc38cd2buL)), out.ptr))
        out.value
    }
    val performanceCount: windows.devices.sensors.IReference_TimeSpan? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIOrientationSensorReading2_6(query(this@OrientationSensorReading.ptr, guidOf(0x576e5fu, 0x49f8u, 0x4c05u, 0x9e0724fac79408c3uL)), out.ptr))
        out.value?.let { windows.devices.sensors.IReference_TimeSpan(it) }
    }
    val properties: windows.devices.sensors.IMapView_String_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIOrientationSensorReading2_7(query(this@OrientationSensorReading.ptr, guidOf(0x576e5fu, 0x49f8u, 0x4c05u, 0x9e0724fac79408c3uL)), out.ptr))
        out.value?.let { windows.devices.sensors.IMapView_String_Object(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4756c993u, 0x6595u, 0x4897u, 0xbcc6d537ee757564uL)
    }
}

private fun abiIOrientationSensorReadingChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class OrientationSensorReadingChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val reading: windows.devices.sensors.OrientationSensorReading? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIOrientationSensorReadingChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.OrientationSensorReading(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x12c1186u, 0xc3bau, 0x46bcu, 0xae657a98996cbfb8uL)
    }
}

private fun abiIPedometer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPedometer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPedometer_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPedometer_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPedometer_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

val IID_IMapView_PedometerStepKind_PedometerReading: CValue<GUID> get() = guidOf(0x64f0c54cu, 0x4865u, 0x56bdu, 0xac9864a98451e362uL)

private fun abiIMapView_2_6_8120(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMapView_2_8_8121(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class IMapView_PedometerStepKind_PedometerReading(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: Int): windows.devices.sensors.PedometerReading? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_8120(ptr, key, out.ptr))
        out.value?.let { windows.devices.sensors.PedometerReading(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_7782(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_8121(ptr, key, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x64f0c54cu, 0x4865u, 0x56bdu, 0xac9864a98451e362uL)
    }
}

private fun abiIPedometer2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_PedometerReading: CValue<GUID> get() = guidOf(0x52076f5cu, 0x7838u, 0x54d9u, 0x95175511eb627952uL)

class IVectorView_PedometerReading(ptr: COpaquePointer) : ComVector<windows.devices.sensors.PedometerReading?>(ptr) {
    override operator fun get(index: UInt): windows.devices.sensors.PedometerReading? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_7790(ptr, index, out.ptr))
        out.value?.let { windows.devices.sensors.PedometerReading(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_7791(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x52076f5cu, 0x7838u, 0x54d9u, 0x95175511eb627952uL)
    }
}

private fun abiIPedometerStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_Pedometer: CValue<GUID> get() = guidOf(0x9414388fu, 0x1b3eu, 0x55f5u, 0x819bab3833646055uL)

private fun abiIPedometerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPedometerStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPedometerStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVectorView_PedometerReading: CValue<GUID> get() = guidOf(0x2aeac503u, 0xa3a8u, 0x57b3u, 0xa8a9e16b0cd4c0a4uL)

private fun abiIPedometerStatics_9(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIPedometerStatics_10(self: COpaquePointer?, a0: Long, a1: Long, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

class Pedometer(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPedometer_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val powerInMilliwatts: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIPedometer_7(ptr, out.ptr))
        out.value
    }
    val minimumReportInterval: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPedometer_8(ptr, out.ptr))
        out.value
    }
    var reportInterval: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPedometer_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPedometer_9(ptr, value))
        }
    fun onReadingChanged(handler: (windows.devices.sensors.Pedometer?, windows.devices.sensors.PedometerReadingChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0xdcd47693u, 0xaad5u, 0x5b3cu, 0x9c8d140b8bc2122buL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.sensors.Pedometer(it) }
            val p1 = lent(a1) { windows.devices.sensors.PedometerReadingChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun getCurrentReadings(): windows.devices.sensors.IMapView_PedometerStepKind_PedometerReading? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPedometer2_6(query(this@Pedometer.ptr, guidOf(0xe5a406dfu, 0x2b81u, 0x4addu, 0xb2ff77ab6c98ba19uL)), out.ptr))
        out.value?.let { windows.devices.sensors.IMapView_PedometerStepKind_PedometerReading(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9a1e013du, 0x3d98u, 0x45f8u, 0x89208e4ecaca5f97uL)
        fun getReadingsFromTriggerDetails(triggerDetails: windows.devices.sensors.SensorDataThresholdTriggerDetails?): windows.devices.sensors.IVectorView_PedometerReading? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPedometerStatics2_6(factory("Windows.Devices.Sensors.Pedometer", guidOf(0x79f5c6bbu, 0xce0eu, 0x4133u, 0xb47e8627ea72f677uL)), triggerDetails?.ptr, out.ptr))
            out.value?.let { windows.devices.sensors.IVectorView_PedometerReading(it) }
        }
    
        suspend fun fromIdAsync(deviceId: String): windows.devices.sensors.Pedometer? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPedometerStatics_6(factory("Windows.Devices.Sensors.Pedometer", guidOf(0x82980a2fu, 0x4083u, 0x4dfbu, 0xb411938ea0f4b946uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa62dbe4eu, 0x51deu, 0x5a13u, 0xba21e76df3bc1396uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.sensors.Pedometer(it) }
                }
            }
        }
    
        suspend fun getDefaultAsync(): windows.devices.sensors.Pedometer? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPedometerStatics_7(factory("Windows.Devices.Sensors.Pedometer", guidOf(0x82980a2fu, 0x4083u, 0x4dfbu, 0xb411938ea0f4b946uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa62dbe4eu, 0x51deu, 0x5a13u, 0xba21e76df3bc1396uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.sensors.Pedometer(it) }
                }
            }
        }
    
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPedometerStatics_8(factory("Windows.Devices.Sensors.Pedometer", guidOf(0x82980a2fu, 0x4083u, 0x4dfbu, 0xb411938ea0f4b946uL)), out.ptr))
            takeHstring(out.value)
        }
    
        suspend fun getSystemHistoryAsync(fromTime: windows.foundation.DateTime): windows.devices.sensors.IVectorView_PedometerReading? {
            val operation = memScoped {
                val s0 = allocArray<LongVar>(1)
                fromTime.write(s0)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPedometerStatics_9(factory("Windows.Devices.Sensors.Pedometer", guidOf(0x82980a2fu, 0x4083u, 0x4dfbu, 0xb411938ea0f4b946uL)), byValue(s0, 8L), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x5bbff840u, 0x59f2u, 0x5108u, 0x9205a0bbf8f9ba68uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.sensors.IVectorView_PedometerReading(it) }
                }
            }
        }
    
        suspend fun getSystemHistoryAsync(fromTime: windows.foundation.DateTime, duration: windows.foundation.TimeSpan): windows.devices.sensors.IVectorView_PedometerReading? {
            val operation = memScoped {
                val s0 = allocArray<LongVar>(1)
                fromTime.write(s0)
                val s1 = allocArray<LongVar>(1)
                duration.write(s1)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPedometerStatics_10(factory("Windows.Devices.Sensors.Pedometer", guidOf(0x82980a2fu, 0x4083u, 0x4dfbu, 0xb411938ea0f4b946uL)), byValue(s0, 8L), byValue(s1, 8L), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x5bbff840u, 0x59f2u, 0x5108u, 0x9205a0bbf8f9ba68uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.sensors.IVectorView_PedometerReading(it) }
                }
            }
        }
    
    }
}

private fun abiIPedometerDataThresholdFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

class PedometerDataThreshold(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(sensor: windows.devices.sensors.Pedometer?, stepGoal: Int) : this(newPedometerDataThreshold0(sensor, stepGoal))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x54daec61u, 0xfe4bu, 0x4e07u, 0xb2603a4cdfbe396euL)
    }
}

private fun newPedometerDataThreshold0(sensor: windows.devices.sensors.Pedometer?, stepGoal: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPedometerDataThresholdFactory_6(factory("Windows.Devices.Sensors.PedometerDataThreshold", guidOf(0xcbad8f50u, 0x7a54u, 0x466bu, 0x901077a162fca5d7uL)), sensor?.ptr, stepGoal, out.ptr))
    out.value!!
}

private fun abiIPedometerReading_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPedometerReading_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPedometerReading_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPedometerReading_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PedometerReading(ptr: COpaquePointer) : Inspectable(ptr) {
    val stepKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPedometerReading_6(ptr, out.ptr))
        out.value
    }
    val cumulativeSteps: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPedometerReading_7(ptr, out.ptr))
        out.value
    }
    val timestamp: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPedometerReading_8(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val cumulativeStepsDuration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPedometerReading_9(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2245dcf4u, 0xa8e1u, 0x432fu, 0x896abe0dd9b02d24uL)
    }
}

private fun abiIPedometerReadingChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PedometerReadingChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val reading: windows.devices.sensors.PedometerReading? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPedometerReadingChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.PedometerReading(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf855e47eu, 0xabbcu, 0x4456u, 0x86a825cf2b333742uL)
    }
}

object PedometerStepKind {
    const val Unknown: Int = 0
    const val Walking: Int = 1
    const val Running: Int = 2
}

private fun abiIProximitySensor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProximitySensor_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProximitySensor_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProximitySensor_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProximitySensor_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_ProximitySensorReading: CValue<GUID> get() = guidOf(0x7a09d76cu, 0x8cedu, 0x5e30u, 0xb7fe1ff74d4d9814uL)

class IVectorView_ProximitySensorReading(ptr: COpaquePointer) : ComVector<windows.devices.sensors.ProximitySensorReading?>(ptr) {
    override operator fun get(index: UInt): windows.devices.sensors.ProximitySensorReading? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_7790(ptr, index, out.ptr))
        out.value?.let { windows.devices.sensors.ProximitySensorReading(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_7791(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7a09d76cu, 0x8cedu, 0x5e30u, 0xb7fe1ff74d4d9814uL)
    }
}

private fun abiIProximitySensorStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIProximitySensorStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProximitySensorStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class ProximitySensor(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProximitySensor_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val maxDistanceInMillimeters: windows.devices.sensors.IReference_UInt32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProximitySensor_7(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.IReference_UInt32(it) }
    }
    val minDistanceInMillimeters: windows.devices.sensors.IReference_UInt32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProximitySensor_8(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.IReference_UInt32(it) }
    }
    fun getCurrentReading(): windows.devices.sensors.ProximitySensorReading? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProximitySensor_9(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.ProximitySensorReading(it) }
    }
    fun onReadingChanged(handler: (windows.devices.sensors.ProximitySensor?, windows.devices.sensors.ProximitySensorReadingChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x9f7e222bu, 0x892au, 0x5e68u, 0xb08a10384b5f92b9uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.sensors.ProximitySensor(it) }
            val p1 = lent(a1) { windows.devices.sensors.ProximitySensorReadingChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun createDisplayOnOffController(): windows.devices.sensors.ProximitySensorDisplayOnOffController? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProximitySensor_12(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.ProximitySensorDisplayOnOffController(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x54c076b8u, 0xecfbu, 0x4944u, 0xb92874fc504d47eeuL)
        fun getReadingsFromTriggerDetails(triggerDetails: windows.devices.sensors.SensorDataThresholdTriggerDetails?): windows.devices.sensors.IVectorView_ProximitySensorReading? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIProximitySensorStatics2_6(factory("Windows.Devices.Sensors.ProximitySensor", guidOf(0xcbf473aeu, 0xe9cau, 0x422fu, 0xad674c3d25df350cuL)), triggerDetails?.ptr, out.ptr))
            out.value?.let { windows.devices.sensors.IVectorView_ProximitySensorReading(it) }
        }
    
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIProximitySensorStatics_6(factory("Windows.Devices.Sensors.ProximitySensor", guidOf(0x29186649u, 0x6269u, 0x4e57u, 0xa5ad82be80813392uL)), out.ptr))
            takeHstring(out.value)
        }
    
        fun fromId(sensorId: String): windows.devices.sensors.ProximitySensor? = memScoped {
            val h0 = hstringOf(sensorId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIProximitySensorStatics_7(factory("Windows.Devices.Sensors.ProximitySensor", guidOf(0x29186649u, 0x6269u, 0x4e57u, 0xa5ad82be80813392uL)), h0, out.ptr))
            out.value?.let { windows.devices.sensors.ProximitySensor(it) }
        }
    
    }
}

private fun abiIProximitySensorDataThresholdFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class ProximitySensorDataThreshold(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(sensor: windows.devices.sensors.ProximitySensor?) : this(newProximitySensorDataThreshold0(sensor))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x54daec61u, 0xfe4bu, 0x4e07u, 0xb2603a4cdfbe396euL)
    }
}

private fun newProximitySensorDataThreshold0(sensor: windows.devices.sensors.ProximitySensor?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIProximitySensorDataThresholdFactory_6(factory("Windows.Devices.Sensors.ProximitySensorDataThreshold", guidOf(0x905ac121u, 0x6d27u, 0x4ad3u, 0x9db56467f2a5ad9duL)), sensor?.ptr, out.ptr))
    out.value!!
}

private fun abiIClosable_6_8144(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class ProximitySensorDisplayOnOffController(ptr: COpaquePointer) : Inspectable(ptr) {
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_8144(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL)
    }
}

private fun abiIProximitySensorReading_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProximitySensorReading_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProximitySensorReading_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ProximitySensorReading(ptr: COpaquePointer) : Inspectable(ptr) {
    val timestamp: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIProximitySensorReading_6(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val isDetected: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIProximitySensorReading_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val distanceInMillimeters: windows.devices.sensors.IReference_UInt32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProximitySensorReading_8(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.IReference_UInt32(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x71228d59u, 0x132du, 0x4d5fu, 0x8ff92f0db8751ceduL)
    }
}

private fun abiIProximitySensorReadingChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ProximitySensorReadingChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val reading: windows.devices.sensors.ProximitySensorReading? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProximitySensorReadingChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.sensors.ProximitySensorReading(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcfc2f366u, 0xc3e8u, 0x40fdu, 0x8cc367e289004938uL)
    }
}

private fun abiISensorDataThresholdTriggerDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISensorDataThresholdTriggerDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SensorDataThresholdTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISensorDataThresholdTriggerDetails_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val sensorType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISensorDataThresholdTriggerDetails_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9106f1b7u, 0xe88du, 0x48b1u, 0xbc90619c7b349391uL)
    }
}

object SensorOptimizationGoal {
    const val Precision: Int = 0
    const val PowerEfficiency: Int = 1
}

private fun abiISensorQuaternion_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISensorQuaternion_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISensorQuaternion_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISensorQuaternion_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SensorQuaternion(ptr: COpaquePointer) : Inspectable(ptr) {
    val w: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiISensorQuaternion_6(ptr, out.ptr))
        out.value
    }
    val x: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiISensorQuaternion_7(ptr, out.ptr))
        out.value
    }
    val y: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiISensorQuaternion_8(ptr, out.ptr))
        out.value
    }
    val z: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiISensorQuaternion_9(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc9c5c827u, 0xc71cu, 0x46e7u, 0x9da336a193b232bcuL)
    }
}

object SensorReadingType {
    const val Absolute: Int = 0
    const val Relative: Int = 1
}

private fun abiISensorRotationMatrix_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISensorRotationMatrix_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISensorRotationMatrix_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISensorRotationMatrix_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISensorRotationMatrix_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISensorRotationMatrix_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISensorRotationMatrix_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISensorRotationMatrix_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISensorRotationMatrix_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SensorRotationMatrix(ptr: COpaquePointer) : Inspectable(ptr) {
    val m11: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiISensorRotationMatrix_6(ptr, out.ptr))
        out.value
    }
    val m12: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiISensorRotationMatrix_7(ptr, out.ptr))
        out.value
    }
    val m13: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiISensorRotationMatrix_8(ptr, out.ptr))
        out.value
    }
    val m21: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiISensorRotationMatrix_9(ptr, out.ptr))
        out.value
    }
    val m22: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiISensorRotationMatrix_10(ptr, out.ptr))
        out.value
    }
    val m23: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiISensorRotationMatrix_11(ptr, out.ptr))
        out.value
    }
    val m31: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiISensorRotationMatrix_12(ptr, out.ptr))
        out.value
    }
    val m32: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiISensorRotationMatrix_13(ptr, out.ptr))
        out.value
    }
    val m33: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiISensorRotationMatrix_14(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa3d5a67u, 0x22f4u, 0x4392u, 0x953865d0bd064aa6uL)
    }
}

object SensorType {
    const val Accelerometer: Int = 0
    const val ActivitySensor: Int = 1
    const val Barometer: Int = 2
    const val Compass: Int = 3
    const val CustomSensor: Int = 4
    const val Gyroscope: Int = 5
    const val ProximitySensor: Int = 6
    const val Inclinometer: Int = 7
    const val LightSensor: Int = 8
    const val OrientationSensor: Int = 9
    const val Pedometer: Int = 10
    const val RelativeInclinometer: Int = 11
    const val RelativeOrientationSensor: Int = 12
    const val SimpleOrientationSensor: Int = 13
}

object SimpleOrientation {
    const val NotRotated: Int = 0
    const val Rotated90DegreesCounterclockwise: Int = 1
    const val Rotated180DegreesCounterclockwise: Int = 2
    const val Rotated270DegreesCounterclockwise: Int = 3
    const val Faceup: Int = 4
    const val Facedown: Int = 5
}

private fun abiISimpleOrientationSensor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISimpleOrientationSensorDeviceId_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISimpleOrientationSensor2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISimpleOrientationSensor2_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISimpleOrientationSensorStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_SimpleOrientationSensor: CValue<GUID> get() = guidOf(0x6b77c9f9u, 0xdcf7u, 0x5647u, 0xadc7f70cf9927044uL)

private fun abiISimpleOrientationSensorStatics2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISimpleOrientationSensorStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SimpleOrientationSensor(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getCurrentOrientation(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISimpleOrientationSensor_6(ptr, out.ptr))
        out.value
    }
    fun onOrientationChanged(handler: (windows.devices.sensors.SimpleOrientationSensor?, windows.devices.sensors.SimpleOrientationSensorOrientationChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 7, 8, delegate2(guidOf(0x92437fa7u, 0xea7bu, 0x5fc5u, 0x8ecf1b911bea2bfcuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.sensors.SimpleOrientationSensor(it) }
            val p1 = lent(a1) { windows.devices.sensors.SimpleOrientationSensorOrientationChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISimpleOrientationSensorDeviceId_6(query(this@SimpleOrientationSensor.ptr, guidOf(0xfbc00acbu, 0x3b76u, 0x41f6u, 0x809130efe646d3cfuL)), out.ptr))
        takeHstring(out.value)
    }
    var readingTransform: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiISimpleOrientationSensor2_7(query(this@SimpleOrientationSensor.ptr, guidOf(0xa277a798u, 0x8870u, 0x453eu, 0x8bd6b8f5d8d7941buL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISimpleOrientationSensor2_6(query(this@SimpleOrientationSensor.ptr, guidOf(0xa277a798u, 0x8870u, 0x453eu, 0x8bd6b8f5d8d7941buL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5ff53856u, 0x214au, 0x4deeu, 0xa3f9616f1ab06ffduL)
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISimpleOrientationSensorStatics2_6(factory("Windows.Devices.Sensors.SimpleOrientationSensor", guidOf(0x848f9c7fu, 0xb138u, 0x4e11u, 0x8910a2a2a3b56d83uL)), out.ptr))
            takeHstring(out.value)
        }
    
        suspend fun fromIdAsync(deviceId: String): windows.devices.sensors.SimpleOrientationSensor? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISimpleOrientationSensorStatics2_7(factory("Windows.Devices.Sensors.SimpleOrientationSensor", guidOf(0x848f9c7fu, 0xb138u, 0x4e11u, 0x8910a2a2a3b56d83uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x69be8a44u, 0x2ccbu, 0x5375u, 0xa8f8f894efba33ebuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.sensors.SimpleOrientationSensor(it) }
                }
            }
        }
    
        fun getDefault(): windows.devices.sensors.SimpleOrientationSensor? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISimpleOrientationSensorStatics_6(factory("Windows.Devices.Sensors.SimpleOrientationSensor", guidOf(0x72ed066fu, 0x70aau, 0x40c6u, 0x9b1b3433f7459b4euL)), out.ptr))
            out.value?.let { windows.devices.sensors.SimpleOrientationSensor(it) }
        }
    
    }
}

private fun abiISimpleOrientationSensorOrientationChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISimpleOrientationSensorOrientationChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SimpleOrientationSensorOrientationChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val timestamp: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISimpleOrientationSensorOrientationChangedEventArgs_6(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val orientation: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISimpleOrientationSensorOrientationChangedEventArgs_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbcd5c660u, 0x23d4u, 0x4b4cu, 0xa22eba81ade0c601uL)
    }
}

private fun abiIWakeOnApproachOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWakeOnApproachOptions_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWakeOnApproachOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWakeOnApproachOptions_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class WakeOnApproachOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    var allowWhenExternalDisplayConnected: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWakeOnApproachOptions_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIWakeOnApproachOptions_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var disableWhenBatterySaverOn: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWakeOnApproachOptions_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIWakeOnApproachOptions_9(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf0b87ae7u, 0x7e1fu, 0x5ea5u, 0x814d6b7e07defc2buL)
    }
}

