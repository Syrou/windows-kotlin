@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.bluetooth.rfcomm

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIRfcommDeviceService_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRfcommDeviceService_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRfcommDeviceService_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRfcommDeviceService_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRfcommDeviceService_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IMapView_UInt32_IBuffer: CValue<GUID> get() = guidOf(0xd4904dedu, 0xbc1du, 0x5933u, 0xaecfe42c5d465bffuL)

private fun abiIRfcommDeviceService_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_6_5442(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMapView_2_7_5443(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_5444(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class IMapView_UInt32_IBuffer(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: UInt): windows.storage.streams.IBuffer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_5442(ptr, key, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_5443(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: UInt): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_5444(ptr, key, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x57dc41e6u, 0x8b4du, 0x5910u, 0x9703d7c668436852uL)
    }
}

private fun abiIRfcommDeviceService_12(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIRfcommDeviceService2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosable_6_5447(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRfcommDeviceService3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_DeviceAccessStatus: CValue<GUID> get() = guidOf(0xc00bc2f2u, 0xa7f8u, 0x5f3fu, 0x80d12808ef6bca10uL)

private fun abiIRfcommDeviceService3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRfcommDeviceServiceStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRfcommDeviceServiceStatics2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIRfcommDeviceServiceStatics2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIRfcommDeviceServiceStatics2_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

val IID_IAsyncOperation_RfcommDeviceService: CValue<GUID> get() = guidOf(0xdf56bd7u, 0xc8f6u, 0x5c32u, 0x9644aa0bcf28d78cuL)

private fun abiIRfcommDeviceServiceStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRfcommDeviceServiceStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class RfcommDeviceService(ptr: COpaquePointer) : Inspectable(ptr) {
    val connectionHostName: windows.networking.HostName? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRfcommDeviceService_6(ptr, out.ptr))
        out.value?.let { windows.networking.HostName(it) }
    }
    val connectionServiceName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRfcommDeviceService_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val serviceId: windows.devices.bluetooth.rfcomm.RfcommServiceId? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRfcommDeviceService_8(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.rfcomm.RfcommServiceId(it) }
    }
    val protectionLevel: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIRfcommDeviceService_9(ptr, out.ptr))
        out.value
    }
    val maxProtectionLevel: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIRfcommDeviceService_10(ptr, out.ptr))
        out.value
    }
    suspend fun getSdpRawAttributesAsync(): windows.devices.bluetooth.rfcomm.IMapView_UInt32_IBuffer? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRfcommDeviceService_11(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x92c2e4d0u, 0x7c25u, 0x596bu, 0x913510d1472e6968uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.bluetooth.rfcomm.IMapView_UInt32_IBuffer(it) }
            }
        }
    }
    suspend fun getSdpRawAttributesAsync(cacheMode: Int): windows.devices.bluetooth.rfcomm.IMapView_UInt32_IBuffer? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRfcommDeviceService_12(ptr, cacheMode, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x92c2e4d0u, 0x7c25u, 0x596bu, 0x913510d1472e6968uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.bluetooth.rfcomm.IMapView_UInt32_IBuffer(it) }
            }
        }
    }
    val device: windows.devices.bluetooth.BluetoothDevice? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRfcommDeviceService2_6(query(this@RfcommDeviceService.ptr, guidOf(0x536ced14u, 0xebcdu, 0x49feu, 0xbf9f40efc689b20duL)), out.ptr))
        out.value?.let { windows.devices.bluetooth.BluetoothDevice(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_5447(query(this@RfcommDeviceService.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    val deviceAccessInformation: windows.devices.enumeration.DeviceAccessInformation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRfcommDeviceService3_6(query(this@RfcommDeviceService.ptr, guidOf(0x1c22ace6u, 0xdd44u, 0x4d23u, 0x866d8f3486ee6490uL)), out.ptr))
        out.value?.let { windows.devices.enumeration.DeviceAccessInformation(it) }
    }
    suspend fun requestAccessAsync(): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRfcommDeviceService3_7(query(this@RfcommDeviceService.ptr, guidOf(0x1c22ace6u, 0xdd44u, 0x4d23u, 0x866d8f3486ee6490uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xee154d83u, 0x805bu, 0x53e8u, 0x846990715036d013uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae81ff1fu, 0xc5a1u, 0x4c40u, 0x8c28f3efd69062f3uL)
        fun getDeviceSelectorForBluetoothDevice(bluetoothDevice: windows.devices.bluetooth.BluetoothDevice?): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRfcommDeviceServiceStatics2_6(factory("Windows.Devices.Bluetooth.Rfcomm.RfcommDeviceService", guidOf(0xaa8cb1c9u, 0xe78du, 0x4be4u, 0x80760a3d87a0a05fuL)), bluetoothDevice?.ptr, out.ptr))
            takeHstring(out.value)
        }
    
        fun getDeviceSelectorForBluetoothDevice(bluetoothDevice: windows.devices.bluetooth.BluetoothDevice?, cacheMode: Int): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRfcommDeviceServiceStatics2_7(factory("Windows.Devices.Bluetooth.Rfcomm.RfcommDeviceService", guidOf(0xaa8cb1c9u, 0xe78du, 0x4be4u, 0x80760a3d87a0a05fuL)), bluetoothDevice?.ptr, cacheMode, out.ptr))
            takeHstring(out.value)
        }
    
        fun getDeviceSelectorForBluetoothDeviceAndServiceId(bluetoothDevice: windows.devices.bluetooth.BluetoothDevice?, serviceId: windows.devices.bluetooth.rfcomm.RfcommServiceId?): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRfcommDeviceServiceStatics2_8(factory("Windows.Devices.Bluetooth.Rfcomm.RfcommDeviceService", guidOf(0xaa8cb1c9u, 0xe78du, 0x4be4u, 0x80760a3d87a0a05fuL)), bluetoothDevice?.ptr, serviceId?.ptr, out.ptr))
            takeHstring(out.value)
        }
    
        fun getDeviceSelectorForBluetoothDeviceAndServiceId(bluetoothDevice: windows.devices.bluetooth.BluetoothDevice?, serviceId: windows.devices.bluetooth.rfcomm.RfcommServiceId?, cacheMode: Int): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRfcommDeviceServiceStatics2_9(factory("Windows.Devices.Bluetooth.Rfcomm.RfcommDeviceService", guidOf(0xaa8cb1c9u, 0xe78du, 0x4be4u, 0x80760a3d87a0a05fuL)), bluetoothDevice?.ptr, serviceId?.ptr, cacheMode, out.ptr))
            takeHstring(out.value)
        }
    
        suspend fun fromIdAsync(deviceId: String): windows.devices.bluetooth.rfcomm.RfcommDeviceService? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIRfcommDeviceServiceStatics_6(factory("Windows.Devices.Bluetooth.Rfcomm.RfcommDeviceService", guidOf(0xa4a149efu, 0x626du, 0x41acu, 0xb25387ac5c27e28auL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x5c772518u, 0x442fu, 0x58edu, 0x80cb538d34b88295uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.bluetooth.rfcomm.RfcommDeviceService(it) }
                }
            }
        }
    
        fun getDeviceSelector(serviceId: windows.devices.bluetooth.rfcomm.RfcommServiceId?): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRfcommDeviceServiceStatics_7(factory("Windows.Devices.Bluetooth.Rfcomm.RfcommDeviceService", guidOf(0xa4a149efu, 0x626du, 0x41acu, 0xb25387ac5c27e28auL)), serviceId?.ptr, out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiIRfcommDeviceServicesResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_RfcommDeviceService: CValue<GUID> get() = guidOf(0x97df6b82u, 0xd15cu, 0x597eu, 0xba69492207a1c108uL)

private fun abiIVectorView_1_6_5457(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_5458(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_RfcommDeviceService(ptr: COpaquePointer) : ComVector<windows.devices.bluetooth.rfcomm.RfcommDeviceService?>(ptr) {
    override operator fun get(index: UInt): windows.devices.bluetooth.rfcomm.RfcommDeviceService? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_5457(ptr, index, out.ptr))
        out.value?.let { windows.devices.bluetooth.rfcomm.RfcommDeviceService(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_5458(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97df6b82u, 0xd15cu, 0x597eu, 0xba69492207a1c108uL)
    }
}

private fun abiIRfcommDeviceServicesResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RfcommDeviceServicesResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val error: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIRfcommDeviceServicesResult_6(ptr, out.ptr))
        out.value
    }
    val services: windows.devices.bluetooth.rfcomm.IVectorView_RfcommDeviceService? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRfcommDeviceServicesResult_7(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.rfcomm.IVectorView_RfcommDeviceService(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3b48388cu, 0x7ccfu, 0x488eu, 0x9625d259a5732d55uL)
    }
}

private fun abiIRfcommServiceId_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRfcommServiceId_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRfcommServiceIdStatics_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIRfcommServiceIdStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRfcommServiceIdStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRfcommServiceIdStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRfcommServiceIdStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRfcommServiceIdStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRfcommServiceIdStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RfcommServiceId(ptr: COpaquePointer) : Inspectable(ptr) {
    fun asShortId(): UInt = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIRfcommServiceId_7(ptr, out.ptr))
        out.value
    }
    fun asString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRfcommServiceId_8(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x22629204u, 0x7e02u, 0x4017u, 0x8136da1b6a1b9bbfuL)
        fun fromShortId(shortId: UInt): windows.devices.bluetooth.rfcomm.RfcommServiceId? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRfcommServiceIdStatics_7(factory("Windows.Devices.Bluetooth.Rfcomm.RfcommServiceId", guidOf(0x2a179ebau, 0xa975u, 0x46e3u, 0xb56b08ffd783a5feuL)), shortId, out.ptr))
            out.value?.let { windows.devices.bluetooth.rfcomm.RfcommServiceId(it) }
        }
    
        val serialPort: windows.devices.bluetooth.rfcomm.RfcommServiceId? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRfcommServiceIdStatics_8(factory("Windows.Devices.Bluetooth.Rfcomm.RfcommServiceId", guidOf(0x2a179ebau, 0xa975u, 0x46e3u, 0xb56b08ffd783a5feuL)), out.ptr))
            out.value?.let { windows.devices.bluetooth.rfcomm.RfcommServiceId(it) }
        }
    
        val obexObjectPush: windows.devices.bluetooth.rfcomm.RfcommServiceId? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRfcommServiceIdStatics_9(factory("Windows.Devices.Bluetooth.Rfcomm.RfcommServiceId", guidOf(0x2a179ebau, 0xa975u, 0x46e3u, 0xb56b08ffd783a5feuL)), out.ptr))
            out.value?.let { windows.devices.bluetooth.rfcomm.RfcommServiceId(it) }
        }
    
        val obexFileTransfer: windows.devices.bluetooth.rfcomm.RfcommServiceId? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRfcommServiceIdStatics_10(factory("Windows.Devices.Bluetooth.Rfcomm.RfcommServiceId", guidOf(0x2a179ebau, 0xa975u, 0x46e3u, 0xb56b08ffd783a5feuL)), out.ptr))
            out.value?.let { windows.devices.bluetooth.rfcomm.RfcommServiceId(it) }
        }
    
        val phoneBookAccessPce: windows.devices.bluetooth.rfcomm.RfcommServiceId? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRfcommServiceIdStatics_11(factory("Windows.Devices.Bluetooth.Rfcomm.RfcommServiceId", guidOf(0x2a179ebau, 0xa975u, 0x46e3u, 0xb56b08ffd783a5feuL)), out.ptr))
            out.value?.let { windows.devices.bluetooth.rfcomm.RfcommServiceId(it) }
        }
    
        val phoneBookAccessPse: windows.devices.bluetooth.rfcomm.RfcommServiceId? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRfcommServiceIdStatics_12(factory("Windows.Devices.Bluetooth.Rfcomm.RfcommServiceId", guidOf(0x2a179ebau, 0xa975u, 0x46e3u, 0xb56b08ffd783a5feuL)), out.ptr))
            out.value?.let { windows.devices.bluetooth.rfcomm.RfcommServiceId(it) }
        }
    
        val genericFileTransfer: windows.devices.bluetooth.rfcomm.RfcommServiceId? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRfcommServiceIdStatics_13(factory("Windows.Devices.Bluetooth.Rfcomm.RfcommServiceId", guidOf(0x2a179ebau, 0xa975u, 0x46e3u, 0xb56b08ffd783a5feuL)), out.ptr))
            out.value?.let { windows.devices.bluetooth.rfcomm.RfcommServiceId(it) }
        }
    
    }
}

private fun abiIRfcommServiceProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMap_UInt32_IBuffer: CValue<GUID> get() = guidOf(0x5d2591dfu, 0x48c5u, 0x5734u, 0x9ef1bd639b032007uL)

private fun abiIMap_2_6_5470(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMap_2_7_5471(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_8_5472(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

val IID_IMapView_UInt32_IBuffer: CValue<GUID> get() = guidOf(0x57dc41e6u, 0x8b4du, 0x5910u, 0x9703d7c668436852uL)

private fun abiIMap_2_9_5473(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_10_5474(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIMap_2_11_5475(self: COpaquePointer?, a0: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMap_2_12_5476(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IMap_UInt32_IBuffer(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: UInt): windows.storage.streams.IBuffer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6_5470(ptr, key, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_5471(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: UInt): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_5472(ptr, key, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.devices.bluetooth.rfcomm.IMapView_UInt32_IBuffer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_5473(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.rfcomm.IMapView_UInt32_IBuffer(it) }
    }
    fun insert(key: UInt, value0: Inspectable?): Boolean = memScoped {
        val q1 = value0?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_5474(ptr, key, q1, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: UInt): Unit = memScoped {
        checkHresult(abiIMap_2_11_5475(ptr, key))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_5476(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5d2591dfu, 0x48c5u, 0x5734u, 0x9ef1bd639b032007uL)
    }
}

private fun abiIRfcommServiceProvider_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRfcommServiceProvider_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRfcommServiceProvider_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRfcommServiceProvider2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

val IID_IAsyncOperation_RfcommServiceProvider: CValue<GUID> get() = guidOf(0xfed44828u, 0xe232u, 0x554du, 0x85d12f04d1322e69uL)

private fun abiIRfcommServiceProviderStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class RfcommServiceProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    val serviceId: windows.devices.bluetooth.rfcomm.RfcommServiceId? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRfcommServiceProvider_6(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.rfcomm.RfcommServiceId(it) }
    }
    val sdpRawAttributes: windows.devices.bluetooth.rfcomm.IMap_UInt32_IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRfcommServiceProvider_7(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.rfcomm.IMap_UInt32_IBuffer(it) }
    }
    fun startAdvertising(listener: windows.networking.sockets.StreamSocketListener?): Unit = memScoped {
        checkHresult(abiIRfcommServiceProvider_8(ptr, listener?.ptr))
        Unit
    }
    fun stopAdvertising(): Unit = memScoped {
        checkHresult(abiIRfcommServiceProvider_9(ptr))
        Unit
    }
    fun startAdvertising(listener: windows.networking.sockets.StreamSocketListener?, radioDiscoverable: Boolean): Unit = memScoped {
        checkHresult(abiIRfcommServiceProvider2_6(query(this@RfcommServiceProvider.ptr, guidOf(0x736bdfc6u, 0x3c81u, 0x4d1eu, 0xbaf2ddbb81284512uL)), listener?.ptr, (if (radioDiscoverable) 1 else 0).toUByte()))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeadbfdc4u, 0xb1f6u, 0x44ffu, 0x9f7ce7a82ab86821uL)
        suspend fun createAsync(serviceId: windows.devices.bluetooth.rfcomm.RfcommServiceId?): windows.devices.bluetooth.rfcomm.RfcommServiceProvider? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIRfcommServiceProviderStatics_6(factory("Windows.Devices.Bluetooth.Rfcomm.RfcommServiceProvider", guidOf(0x98888303u, 0x69cau, 0x413au, 0x84f74344c7292997uL)), serviceId?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x446a7f50u, 0x8f2eu, 0x51f0u, 0xaebb1bc3d192905fuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.bluetooth.rfcomm.RfcommServiceProvider(it) }
                }
            }
        }
    
    }
}

