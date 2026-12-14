@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.bluetooth

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIBluetoothAdapter_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothAdapter_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothAdapter_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothAdapter_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothAdapter_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothAdapter_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothAdapter_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_Radio: CValue<GUID> get() = guidOf(0xeac62c40u, 0x8dbcu, 0x5854u, 0x8ba0b7b9940e7389uL)

private fun abiIBluetoothAdapter_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothAdapter2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothAdapter2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothAdapter3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothAdapter3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothAdapter4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothAdapter4_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothAdapterStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_BluetoothAdapter: CValue<GUID> get() = guidOf(0x46fce70cu, 0x6c07u, 0x5a3au, 0xb77526f99402553fuL)

private fun abiIBluetoothAdapterStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBluetoothAdapterStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BluetoothAdapter(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothAdapter_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val bluetoothAddress: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIBluetoothAdapter_7(ptr, out.ptr))
        out.value
    }
    val isClassicSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBluetoothAdapter_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isLowEnergySupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBluetoothAdapter_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isPeripheralRoleSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBluetoothAdapter_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isCentralRoleSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBluetoothAdapter_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isAdvertisementOffloadSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBluetoothAdapter_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun getRadioAsync(): windows.devices.radios.Radio? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBluetoothAdapter_13(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x8a5c7e3au, 0x80e2u, 0x585bu, 0x86307a8e777f0354uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.radios.Radio(it) }
            }
        }
    }
    val areClassicSecureConnectionsSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBluetoothAdapter2_6(query(this@BluetoothAdapter.ptr, guidOf(0xac94ceccu, 0x24d5u, 0x41b3u, 0x916d1097c50b102buL)), out.ptr))
        out.value.toInt() != 0
    }
    val areLowEnergySecureConnectionsSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBluetoothAdapter2_7(query(this@BluetoothAdapter.ptr, guidOf(0xac94ceccu, 0x24d5u, 0x41b3u, 0x916d1097c50b102buL)), out.ptr))
        out.value.toInt() != 0
    }
    val isExtendedAdvertisingSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBluetoothAdapter3_6(query(this@BluetoothAdapter.ptr, guidOf(0x8f8624e0u, 0xcba9u, 0x5211u, 0x9f893aac62b4c6b8uL)), out.ptr))
        out.value.toInt() != 0
    }
    val maxAdvertisementDataLength: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIBluetoothAdapter3_7(query(this@BluetoothAdapter.ptr, guidOf(0x8f8624e0u, 0xcba9u, 0x5211u, 0x9f893aac62b4c6b8uL)), out.ptr))
        out.value
    }
    val isLowEnergyUncoded2MPhySupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBluetoothAdapter4_6(query(this@BluetoothAdapter.ptr, guidOf(0xf875f3e1u, 0x6d9au, 0x5d5eu, 0xaee5a17248e5f6dduL)), out.ptr))
        out.value.toInt() != 0
    }
    val isLowEnergyCodedPhySupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBluetoothAdapter4_7(query(this@BluetoothAdapter.ptr, guidOf(0xf875f3e1u, 0x6d9au, 0x5d5eu, 0xaee5a17248e5f6dduL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7974f04cu, 0x5f7au, 0x4a34u, 0x9225a855f84b1a8buL)
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBluetoothAdapterStatics_6(factory("Windows.Devices.Bluetooth.BluetoothAdapter", guidOf(0x8b02fb6au, 0xac4cu, 0x4741u, 0x86618eab7d17ea9fuL)), out.ptr))
            takeHstring(out.value)
        }
    
        suspend fun fromIdAsync(deviceId: String): windows.devices.bluetooth.BluetoothAdapter? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIBluetoothAdapterStatics_7(factory("Windows.Devices.Bluetooth.BluetoothAdapter", guidOf(0x8b02fb6au, 0xac4cu, 0x4741u, 0x86618eab7d17ea9fuL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x10a10a88u, 0x90e0u, 0x511au, 0x9a08d75feb52a19fuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.bluetooth.BluetoothAdapter(it) }
                }
            }
        }
    
        suspend fun getDefaultAsync(): windows.devices.bluetooth.BluetoothAdapter? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIBluetoothAdapterStatics_8(factory("Windows.Devices.Bluetooth.BluetoothAdapter", guidOf(0x8b02fb6au, 0xac4cu, 0x4741u, 0x86618eab7d17ea9fuL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x10a10a88u, 0x90e0u, 0x511au, 0x9a08d75feb52a19fuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.bluetooth.BluetoothAdapter(it) }
                }
            }
        }
    
    }
}

object BluetoothAddressType {
    const val Public: Int = 0
    const val Random: Int = 1
    const val Unspecified: Int = 2
}

object BluetoothCacheMode {
    const val Cached: Int = 0
    const val Uncached: Int = 1
}

private fun abiIBluetoothClassOfDevice_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothClassOfDevice_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothClassOfDevice_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothClassOfDevice_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothClassOfDeviceStatics_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIBluetoothClassOfDeviceStatics_7(self: COpaquePointer?, a0: Int, a1: Int, a2: UInt, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2.toInt(), address(a3))

class BluetoothClassOfDevice(ptr: COpaquePointer) : Inspectable(ptr) {
    val rawValue: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIBluetoothClassOfDevice_6(ptr, out.ptr))
        out.value
    }
    val majorClass: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBluetoothClassOfDevice_7(ptr, out.ptr))
        out.value
    }
    val minorClass: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBluetoothClassOfDevice_8(ptr, out.ptr))
        out.value
    }
    val serviceCapabilities: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIBluetoothClassOfDevice_9(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd640227eu, 0xd7d7u, 0x4661u, 0x945465039ca17a2buL)
        fun fromRawValue(rawValue: UInt): windows.devices.bluetooth.BluetoothClassOfDevice? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBluetoothClassOfDeviceStatics_6(factory("Windows.Devices.Bluetooth.BluetoothClassOfDevice", guidOf(0xe46135bdu, 0xfa2u, 0x416cu, 0x91b4c1e48ca061c1uL)), rawValue, out.ptr))
            out.value?.let { windows.devices.bluetooth.BluetoothClassOfDevice(it) }
        }
    
        fun fromParts(majorClass: Int, minorClass: Int, serviceCapabilities: UInt): windows.devices.bluetooth.BluetoothClassOfDevice? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBluetoothClassOfDeviceStatics_7(factory("Windows.Devices.Bluetooth.BluetoothClassOfDevice", guidOf(0xe46135bdu, 0xfa2u, 0x416cu, 0x91b4c1e48ca061c1uL)), majorClass, minorClass, serviceCapabilities, out.ptr))
            out.value?.let { windows.devices.bluetooth.BluetoothClassOfDevice(it) }
        }
    
    }
}

object BluetoothConnectionStatus {
    const val Disconnected: Int = 0
    const val Connected: Int = 1
}

private fun abiIBluetoothDevice_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothDevice_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothDevice_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothDevice_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_IBuffer: CValue<GUID> get() = guidOf(0xfd944562u, 0x11d6u, 0x5eabu, 0xbd72701993b68facuL)

private fun abiIVectorView_1_6_4919(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_4920(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_IBuffer(ptr: COpaquePointer) : ComVector<windows.storage.streams.IBuffer?>(ptr) {
    override operator fun get(index: UInt): windows.storage.streams.IBuffer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_4919(ptr, index, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_4920(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd944562u, 0x11d6u, 0x5eabu, 0xbd72701993b68facuL)
    }
}

private fun abiIBluetoothDevice_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_RfcommDeviceService: CValue<GUID> get() = guidOf(0x97df6b82u, 0xd15cu, 0x597eu, 0xba69492207a1c108uL)

class IVectorView_RfcommDeviceService(ptr: COpaquePointer) : ComVector<windows.devices.bluetooth.rfcomm.RfcommDeviceService?>(ptr) {
    override operator fun get(index: UInt): windows.devices.bluetooth.rfcomm.RfcommDeviceService? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_4919(ptr, index, out.ptr))
        out.value?.let { windows.devices.bluetooth.rfcomm.RfcommDeviceService(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_4920(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97df6b82u, 0xd15cu, 0x597eu, 0xba69492207a1c108uL)
    }
}

private fun abiIBluetoothDevice_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothDevice_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothDevice_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothDevice2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothDevice3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_DeviceAccessStatus: CValue<GUID> get() = guidOf(0xc00bc2f2u, 0xa7f8u, 0x5f3fu, 0x80d12808ef6bca10uL)

private fun abiIBluetoothDevice3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_RfcommDeviceServicesResult: CValue<GUID> get() = guidOf(0xb7f2f74du, 0xbf9cu, 0x5721u, 0xbf6e03f1b4409588uL)

private fun abiIBluetoothDevice3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothDevice3_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIBluetoothDevice3_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBluetoothDevice3_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIBluetoothDevice4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothDevice5_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosable_6_4934(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIBluetoothDeviceStatics2_6(self: COpaquePointer?, a0: UByte, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIBluetoothDeviceStatics2_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIBluetoothDeviceStatics2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBluetoothDeviceStatics2_9(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiIBluetoothDeviceStatics2_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_BluetoothDevice: CValue<GUID> get() = guidOf(0xb58d8d19u, 0x44bdu, 0x5ac0u, 0xa0d61b50800f3181uL)

private fun abiIBluetoothDeviceStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBluetoothDeviceStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBluetoothDeviceStatics_8(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiIBluetoothDeviceStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BluetoothDevice(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothDevice_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val hostName: windows.networking.HostName? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothDevice_7(ptr, out.ptr))
        out.value?.let { windows.networking.HostName(it) }
    }
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothDevice_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val classOfDevice: windows.devices.bluetooth.BluetoothClassOfDevice? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothDevice_9(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.BluetoothClassOfDevice(it) }
    }
    val sdpRecords: windows.devices.bluetooth.IVectorView_IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothDevice_10(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.IVectorView_IBuffer(it) }
    }
    val rfcommServices: windows.devices.bluetooth.IVectorView_RfcommDeviceService? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothDevice_11(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.IVectorView_RfcommDeviceService(it) }
    }
    val connectionStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBluetoothDevice_12(ptr, out.ptr))
        out.value
    }
    val bluetoothAddress: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIBluetoothDevice_13(ptr, out.ptr))
        out.value
    }
    fun onNameChanged(handler: (windows.devices.bluetooth.BluetoothDevice?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0xdb56ce1cu, 0x5e9fu, 0x5138u, 0x9227b1a66d60bc1buL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.bluetooth.BluetoothDevice(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onSdpRecordsChanged(handler: (windows.devices.bluetooth.BluetoothDevice?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 16, 17, delegate2(guidOf(0xdb56ce1cu, 0x5e9fu, 0x5138u, 0x9227b1a66d60bc1buL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.bluetooth.BluetoothDevice(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onConnectionStatusChanged(handler: (windows.devices.bluetooth.BluetoothDevice?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 18, 19, delegate2(guidOf(0xdb56ce1cu, 0x5e9fu, 0x5138u, 0x9227b1a66d60bc1buL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.bluetooth.BluetoothDevice(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val deviceInformation: windows.devices.enumeration.DeviceInformation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothDevice2_6(query(this@BluetoothDevice.ptr, guidOf(0x133f954u, 0xb156u, 0x4dd0u, 0xb1f5c11bc31a5163uL)), out.ptr))
        out.value?.let { windows.devices.enumeration.DeviceInformation(it) }
    }
    val deviceAccessInformation: windows.devices.enumeration.DeviceAccessInformation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothDevice3_6(query(this@BluetoothDevice.ptr, guidOf(0x57fff78bu, 0x651au, 0x4454u, 0xb90feb21ef0b0d71uL)), out.ptr))
        out.value?.let { windows.devices.enumeration.DeviceAccessInformation(it) }
    }
    suspend fun requestAccessAsync(): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBluetoothDevice3_7(query(this@BluetoothDevice.ptr, guidOf(0x57fff78bu, 0x651au, 0x4454u, 0xb90feb21ef0b0d71uL)), out.ptr))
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
    suspend fun getRfcommServicesAsync(): windows.devices.bluetooth.rfcomm.RfcommDeviceServicesResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBluetoothDevice3_8(query(this@BluetoothDevice.ptr, guidOf(0x57fff78bu, 0x651au, 0x4454u, 0xb90feb21ef0b0d71uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x522c25d1u, 0x866bu, 0x5de4u, 0xbd8e1feb5ae60d47uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.bluetooth.rfcomm.RfcommDeviceServicesResult(it) }
            }
        }
    }
    suspend fun getRfcommServicesAsync(cacheMode: Int): windows.devices.bluetooth.rfcomm.RfcommDeviceServicesResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBluetoothDevice3_9(query(this@BluetoothDevice.ptr, guidOf(0x57fff78bu, 0x651au, 0x4454u, 0xb90feb21ef0b0d71uL)), cacheMode, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x522c25d1u, 0x866bu, 0x5de4u, 0xbd8e1feb5ae60d47uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.bluetooth.rfcomm.RfcommDeviceServicesResult(it) }
            }
        }
    }
    suspend fun getRfcommServicesForIdAsync(serviceId: windows.devices.bluetooth.rfcomm.RfcommServiceId?): windows.devices.bluetooth.rfcomm.RfcommDeviceServicesResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBluetoothDevice3_10(query(this@BluetoothDevice.ptr, guidOf(0x57fff78bu, 0x651au, 0x4454u, 0xb90feb21ef0b0d71uL)), serviceId?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x522c25d1u, 0x866bu, 0x5de4u, 0xbd8e1feb5ae60d47uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.bluetooth.rfcomm.RfcommDeviceServicesResult(it) }
            }
        }
    }
    suspend fun getRfcommServicesForIdAsync(serviceId: windows.devices.bluetooth.rfcomm.RfcommServiceId?, cacheMode: Int): windows.devices.bluetooth.rfcomm.RfcommDeviceServicesResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBluetoothDevice3_11(query(this@BluetoothDevice.ptr, guidOf(0x57fff78bu, 0x651au, 0x4454u, 0xb90feb21ef0b0d71uL)), serviceId?.ptr, cacheMode, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x522c25d1u, 0x866bu, 0x5de4u, 0xbd8e1feb5ae60d47uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.bluetooth.rfcomm.RfcommDeviceServicesResult(it) }
            }
        }
    }
    val bluetoothDeviceId: windows.devices.bluetooth.BluetoothDeviceId? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothDevice4_6(query(this@BluetoothDevice.ptr, guidOf(0x817c34adu, 0xe9cu, 0x42b2u, 0xa8dc3e8094940d12uL)), out.ptr))
        out.value?.let { windows.devices.bluetooth.BluetoothDeviceId(it) }
    }
    val wasSecureConnectionUsedForPairing: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBluetoothDevice5_6(query(this@BluetoothDevice.ptr, guidOf(0xb5e0b385u, 0x5e85u, 0x4559u, 0xa10d1c7281379f96uL)), out.ptr))
        out.value.toInt() != 0
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_4934(query(this@BluetoothDevice.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2335b156u, 0x90d2u, 0x4a04u, 0xaef50e20b9e6b707uL)
        fun getDeviceSelectorFromPairingState(pairingState: Boolean): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBluetoothDeviceStatics2_6(factory("Windows.Devices.Bluetooth.BluetoothDevice", guidOf(0xc29e8e2fu, 0x4e14u, 0x4477u, 0xaa1bb8b47e5b7eceuL)), (if (pairingState) 1 else 0).toUByte(), out.ptr))
            takeHstring(out.value)
        }
    
        fun getDeviceSelectorFromConnectionStatus(connectionStatus: Int): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBluetoothDeviceStatics2_7(factory("Windows.Devices.Bluetooth.BluetoothDevice", guidOf(0xc29e8e2fu, 0x4e14u, 0x4477u, 0xaa1bb8b47e5b7eceuL)), connectionStatus, out.ptr))
            takeHstring(out.value)
        }
    
        fun getDeviceSelectorFromDeviceName(deviceName: String): String = memScoped {
            val h0 = hstringOf(deviceName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBluetoothDeviceStatics2_8(factory("Windows.Devices.Bluetooth.BluetoothDevice", guidOf(0xc29e8e2fu, 0x4e14u, 0x4477u, 0xaa1bb8b47e5b7eceuL)), h0, out.ptr))
            takeHstring(out.value)
        }
    
        fun getDeviceSelectorFromBluetoothAddress(bluetoothAddress: ULong): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBluetoothDeviceStatics2_9(factory("Windows.Devices.Bluetooth.BluetoothDevice", guidOf(0xc29e8e2fu, 0x4e14u, 0x4477u, 0xaa1bb8b47e5b7eceuL)), bluetoothAddress, out.ptr))
            takeHstring(out.value)
        }
    
        fun getDeviceSelectorFromClassOfDevice(classOfDevice: windows.devices.bluetooth.BluetoothClassOfDevice?): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBluetoothDeviceStatics2_10(factory("Windows.Devices.Bluetooth.BluetoothDevice", guidOf(0xc29e8e2fu, 0x4e14u, 0x4477u, 0xaa1bb8b47e5b7eceuL)), classOfDevice?.ptr, out.ptr))
            takeHstring(out.value)
        }
    
        suspend fun fromIdAsync(deviceId: String): windows.devices.bluetooth.BluetoothDevice? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIBluetoothDeviceStatics_6(factory("Windows.Devices.Bluetooth.BluetoothDevice", guidOf(0x991df51u, 0x57dbu, 0x4725u, 0xbbd784f64327ec2cuL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xb2e8cdd1u, 0x66aau, 0x5892u, 0x85a38f0b165e43fcuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.bluetooth.BluetoothDevice(it) }
                }
            }
        }
    
        suspend fun fromHostNameAsync(hostName: windows.networking.HostName?): windows.devices.bluetooth.BluetoothDevice? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIBluetoothDeviceStatics_7(factory("Windows.Devices.Bluetooth.BluetoothDevice", guidOf(0x991df51u, 0x57dbu, 0x4725u, 0xbbd784f64327ec2cuL)), hostName?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xb2e8cdd1u, 0x66aau, 0x5892u, 0x85a38f0b165e43fcuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.bluetooth.BluetoothDevice(it) }
                }
            }
        }
    
        suspend fun fromBluetoothAddressAsync(address0: ULong): windows.devices.bluetooth.BluetoothDevice? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIBluetoothDeviceStatics_8(factory("Windows.Devices.Bluetooth.BluetoothDevice", guidOf(0x991df51u, 0x57dbu, 0x4725u, 0xbbd784f64327ec2cuL)), address0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xb2e8cdd1u, 0x66aau, 0x5892u, 0x85a38f0b165e43fcuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.bluetooth.BluetoothDevice(it) }
                }
            }
        }
    
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBluetoothDeviceStatics_9(factory("Windows.Devices.Bluetooth.BluetoothDevice", guidOf(0x991df51u, 0x57dbu, 0x4725u, 0xbbd784f64327ec2cuL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiIBluetoothDeviceId_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothDeviceId_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothDeviceId_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothDeviceIdStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class BluetoothDeviceId(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothDeviceId_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val isClassicDevice: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBluetoothDeviceId_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isLowEnergyDevice: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBluetoothDeviceId_8(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc17949afu, 0x57c1u, 0x4642u, 0xbccee6c06b20ae76uL)
        fun fromId(deviceId: String): windows.devices.bluetooth.BluetoothDeviceId? = memScoped {
            val h0 = hstringOf(deviceId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBluetoothDeviceIdStatics_6(factory("Windows.Devices.Bluetooth.BluetoothDeviceId", guidOf(0xa7884e67u, 0x3efbu, 0x4f31u, 0xbbc2810e09977404uL)), h0, out.ptr))
            out.value?.let { windows.devices.bluetooth.BluetoothDeviceId(it) }
        }
    
    }
}

object BluetoothError {
    const val Success: Int = 0
    const val RadioNotAvailable: Int = 1
    const val ResourceInUse: Int = 2
    const val DeviceNotConnected: Int = 3
    const val OtherError: Int = 4
    const val DisabledByPolicy: Int = 5
    const val NotSupported: Int = 6
    const val DisabledByUser: Int = 7
    const val ConsentRequired: Int = 8
    const val TransportNotSupported: Int = 9
}

private fun abiIBluetoothLEAppearance_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearance_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearance_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceStatics_6(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIBluetoothLEAppearanceStatics_7(self: COpaquePointer?, a0: UShort, a1: UShort, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

class BluetoothLEAppearance(ptr: COpaquePointer) : Inspectable(ptr) {
    val rawValue: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIBluetoothLEAppearance_6(ptr, out.ptr))
        out.value
    }
    val category: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIBluetoothLEAppearance_7(ptr, out.ptr))
        out.value
    }
    val subCategory: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIBluetoothLEAppearance_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5d2079f2u, 0x66a8u, 0x4258u, 0x985e02b4d9509f18uL)
        fun fromRawValue(rawValue: UShort): windows.devices.bluetooth.BluetoothLEAppearance? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBluetoothLEAppearanceStatics_6(factory("Windows.Devices.Bluetooth.BluetoothLEAppearance", guidOf(0xa193c0c7u, 0x4504u, 0x4f4au, 0x9ba5cd1054e5e065uL)), rawValue, out.ptr))
            out.value?.let { windows.devices.bluetooth.BluetoothLEAppearance(it) }
        }
    
        fun fromParts(appearanceCategory: UShort, appearanceSubCategory: UShort): windows.devices.bluetooth.BluetoothLEAppearance? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBluetoothLEAppearanceStatics_7(factory("Windows.Devices.Bluetooth.BluetoothLEAppearance", guidOf(0xa193c0c7u, 0x4504u, 0x4f4au, 0x9ba5cd1054e5e065uL)), appearanceCategory, appearanceSubCategory, out.ptr))
            out.value?.let { windows.devices.bluetooth.BluetoothLEAppearance(it) }
        }
    
    }
}

private fun abiIBluetoothLEAppearanceCategoriesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceCategoriesStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceCategoriesStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceCategoriesStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceCategoriesStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceCategoriesStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceCategoriesStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceCategoriesStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceCategoriesStatics_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceCategoriesStatics_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceCategoriesStatics_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceCategoriesStatics_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceCategoriesStatics_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceCategoriesStatics_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceCategoriesStatics_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceCategoriesStatics_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceCategoriesStatics_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceCategoriesStatics_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceCategoriesStatics_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceCategoriesStatics_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceCategoriesStatics_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceCategoriesStatics_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BluetoothLEAppearanceCategories(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val uncategorized: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceCategoriesStatics_6(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceCategories", guidOf(0x6d4d54feu, 0x46au, 0x4185u, 0xaab6824cf0610861uL)), out.ptr))
            out.value
        }
    
        val phone: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceCategoriesStatics_7(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceCategories", guidOf(0x6d4d54feu, 0x46au, 0x4185u, 0xaab6824cf0610861uL)), out.ptr))
            out.value
        }
    
        val computer: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceCategoriesStatics_8(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceCategories", guidOf(0x6d4d54feu, 0x46au, 0x4185u, 0xaab6824cf0610861uL)), out.ptr))
            out.value
        }
    
        val watch: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceCategoriesStatics_9(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceCategories", guidOf(0x6d4d54feu, 0x46au, 0x4185u, 0xaab6824cf0610861uL)), out.ptr))
            out.value
        }
    
        val clock: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceCategoriesStatics_10(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceCategories", guidOf(0x6d4d54feu, 0x46au, 0x4185u, 0xaab6824cf0610861uL)), out.ptr))
            out.value
        }
    
        val display: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceCategoriesStatics_11(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceCategories", guidOf(0x6d4d54feu, 0x46au, 0x4185u, 0xaab6824cf0610861uL)), out.ptr))
            out.value
        }
    
        val remoteControl: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceCategoriesStatics_12(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceCategories", guidOf(0x6d4d54feu, 0x46au, 0x4185u, 0xaab6824cf0610861uL)), out.ptr))
            out.value
        }
    
        val eyeGlasses: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceCategoriesStatics_13(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceCategories", guidOf(0x6d4d54feu, 0x46au, 0x4185u, 0xaab6824cf0610861uL)), out.ptr))
            out.value
        }
    
        val tag: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceCategoriesStatics_14(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceCategories", guidOf(0x6d4d54feu, 0x46au, 0x4185u, 0xaab6824cf0610861uL)), out.ptr))
            out.value
        }
    
        val keyring: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceCategoriesStatics_15(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceCategories", guidOf(0x6d4d54feu, 0x46au, 0x4185u, 0xaab6824cf0610861uL)), out.ptr))
            out.value
        }
    
        val mediaPlayer: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceCategoriesStatics_16(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceCategories", guidOf(0x6d4d54feu, 0x46au, 0x4185u, 0xaab6824cf0610861uL)), out.ptr))
            out.value
        }
    
        val barcodeScanner: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceCategoriesStatics_17(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceCategories", guidOf(0x6d4d54feu, 0x46au, 0x4185u, 0xaab6824cf0610861uL)), out.ptr))
            out.value
        }
    
        val thermometer: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceCategoriesStatics_18(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceCategories", guidOf(0x6d4d54feu, 0x46au, 0x4185u, 0xaab6824cf0610861uL)), out.ptr))
            out.value
        }
    
        val heartRate: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceCategoriesStatics_19(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceCategories", guidOf(0x6d4d54feu, 0x46au, 0x4185u, 0xaab6824cf0610861uL)), out.ptr))
            out.value
        }
    
        val bloodPressure: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceCategoriesStatics_20(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceCategories", guidOf(0x6d4d54feu, 0x46au, 0x4185u, 0xaab6824cf0610861uL)), out.ptr))
            out.value
        }
    
        val humanInterfaceDevice: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceCategoriesStatics_21(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceCategories", guidOf(0x6d4d54feu, 0x46au, 0x4185u, 0xaab6824cf0610861uL)), out.ptr))
            out.value
        }
    
        val glucoseMeter: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceCategoriesStatics_22(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceCategories", guidOf(0x6d4d54feu, 0x46au, 0x4185u, 0xaab6824cf0610861uL)), out.ptr))
            out.value
        }
    
        val runningWalking: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceCategoriesStatics_23(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceCategories", guidOf(0x6d4d54feu, 0x46au, 0x4185u, 0xaab6824cf0610861uL)), out.ptr))
            out.value
        }
    
        val cycling: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceCategoriesStatics_24(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceCategories", guidOf(0x6d4d54feu, 0x46au, 0x4185u, 0xaab6824cf0610861uL)), out.ptr))
            out.value
        }
    
        val pulseOximeter: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceCategoriesStatics_25(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceCategories", guidOf(0x6d4d54feu, 0x46au, 0x4185u, 0xaab6824cf0610861uL)), out.ptr))
            out.value
        }
    
        val weightScale: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceCategoriesStatics_26(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceCategories", guidOf(0x6d4d54feu, 0x46au, 0x4185u, 0xaab6824cf0610861uL)), out.ptr))
            out.value
        }
    
        val outdoorSportActivity: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceCategoriesStatics_27(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceCategories", guidOf(0x6d4d54feu, 0x46au, 0x4185u, 0xaab6824cf0610861uL)), out.ptr))
            out.value
        }
    
    }
}

private fun abiIBluetoothLEAppearanceSubcategoriesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceSubcategoriesStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceSubcategoriesStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceSubcategoriesStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceSubcategoriesStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceSubcategoriesStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceSubcategoriesStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceSubcategoriesStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceSubcategoriesStatics_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceSubcategoriesStatics_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceSubcategoriesStatics_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceSubcategoriesStatics_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceSubcategoriesStatics_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceSubcategoriesStatics_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceSubcategoriesStatics_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceSubcategoriesStatics_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceSubcategoriesStatics_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceSubcategoriesStatics_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceSubcategoriesStatics_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceSubcategoriesStatics_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceSubcategoriesStatics_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceSubcategoriesStatics_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceSubcategoriesStatics_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceSubcategoriesStatics_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceSubcategoriesStatics_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceSubcategoriesStatics_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceSubcategoriesStatics_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAppearanceSubcategoriesStatics_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BluetoothLEAppearanceSubcategories(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val generic: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceSubcategoriesStatics_6(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceSubcategories", guidOf(0xe57ba606u, 0x2144u, 0x415au, 0x831271ccf291f8d1uL)), out.ptr))
            out.value
        }
    
        val sportsWatch: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceSubcategoriesStatics_7(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceSubcategories", guidOf(0xe57ba606u, 0x2144u, 0x415au, 0x831271ccf291f8d1uL)), out.ptr))
            out.value
        }
    
        val thermometerEar: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceSubcategoriesStatics_8(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceSubcategories", guidOf(0xe57ba606u, 0x2144u, 0x415au, 0x831271ccf291f8d1uL)), out.ptr))
            out.value
        }
    
        val heartRateBelt: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceSubcategoriesStatics_9(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceSubcategories", guidOf(0xe57ba606u, 0x2144u, 0x415au, 0x831271ccf291f8d1uL)), out.ptr))
            out.value
        }
    
        val bloodPressureArm: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceSubcategoriesStatics_10(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceSubcategories", guidOf(0xe57ba606u, 0x2144u, 0x415au, 0x831271ccf291f8d1uL)), out.ptr))
            out.value
        }
    
        val bloodPressureWrist: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceSubcategoriesStatics_11(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceSubcategories", guidOf(0xe57ba606u, 0x2144u, 0x415au, 0x831271ccf291f8d1uL)), out.ptr))
            out.value
        }
    
        val keyboard: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceSubcategoriesStatics_12(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceSubcategories", guidOf(0xe57ba606u, 0x2144u, 0x415au, 0x831271ccf291f8d1uL)), out.ptr))
            out.value
        }
    
        val mouse: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceSubcategoriesStatics_13(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceSubcategories", guidOf(0xe57ba606u, 0x2144u, 0x415au, 0x831271ccf291f8d1uL)), out.ptr))
            out.value
        }
    
        val joystick: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceSubcategoriesStatics_14(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceSubcategories", guidOf(0xe57ba606u, 0x2144u, 0x415au, 0x831271ccf291f8d1uL)), out.ptr))
            out.value
        }
    
        val gamepad: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceSubcategoriesStatics_15(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceSubcategories", guidOf(0xe57ba606u, 0x2144u, 0x415au, 0x831271ccf291f8d1uL)), out.ptr))
            out.value
        }
    
        val digitizerTablet: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceSubcategoriesStatics_16(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceSubcategories", guidOf(0xe57ba606u, 0x2144u, 0x415au, 0x831271ccf291f8d1uL)), out.ptr))
            out.value
        }
    
        val cardReader: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceSubcategoriesStatics_17(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceSubcategories", guidOf(0xe57ba606u, 0x2144u, 0x415au, 0x831271ccf291f8d1uL)), out.ptr))
            out.value
        }
    
        val digitalPen: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceSubcategoriesStatics_18(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceSubcategories", guidOf(0xe57ba606u, 0x2144u, 0x415au, 0x831271ccf291f8d1uL)), out.ptr))
            out.value
        }
    
        val barcodeScanner: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceSubcategoriesStatics_19(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceSubcategories", guidOf(0xe57ba606u, 0x2144u, 0x415au, 0x831271ccf291f8d1uL)), out.ptr))
            out.value
        }
    
        val runningWalkingInShoe: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceSubcategoriesStatics_20(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceSubcategories", guidOf(0xe57ba606u, 0x2144u, 0x415au, 0x831271ccf291f8d1uL)), out.ptr))
            out.value
        }
    
        val runningWalkingOnShoe: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceSubcategoriesStatics_21(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceSubcategories", guidOf(0xe57ba606u, 0x2144u, 0x415au, 0x831271ccf291f8d1uL)), out.ptr))
            out.value
        }
    
        val runningWalkingOnHip: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceSubcategoriesStatics_22(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceSubcategories", guidOf(0xe57ba606u, 0x2144u, 0x415au, 0x831271ccf291f8d1uL)), out.ptr))
            out.value
        }
    
        val cyclingComputer: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceSubcategoriesStatics_23(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceSubcategories", guidOf(0xe57ba606u, 0x2144u, 0x415au, 0x831271ccf291f8d1uL)), out.ptr))
            out.value
        }
    
        val cyclingSpeedSensor: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceSubcategoriesStatics_24(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceSubcategories", guidOf(0xe57ba606u, 0x2144u, 0x415au, 0x831271ccf291f8d1uL)), out.ptr))
            out.value
        }
    
        val cyclingCadenceSensor: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceSubcategoriesStatics_25(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceSubcategories", guidOf(0xe57ba606u, 0x2144u, 0x415au, 0x831271ccf291f8d1uL)), out.ptr))
            out.value
        }
    
        val cyclingPowerSensor: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceSubcategoriesStatics_26(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceSubcategories", guidOf(0xe57ba606u, 0x2144u, 0x415au, 0x831271ccf291f8d1uL)), out.ptr))
            out.value
        }
    
        val cyclingSpeedCadenceSensor: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceSubcategoriesStatics_27(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceSubcategories", guidOf(0xe57ba606u, 0x2144u, 0x415au, 0x831271ccf291f8d1uL)), out.ptr))
            out.value
        }
    
        val oximeterFingertip: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceSubcategoriesStatics_28(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceSubcategories", guidOf(0xe57ba606u, 0x2144u, 0x415au, 0x831271ccf291f8d1uL)), out.ptr))
            out.value
        }
    
        val oximeterWristWorn: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceSubcategoriesStatics_29(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceSubcategories", guidOf(0xe57ba606u, 0x2144u, 0x415au, 0x831271ccf291f8d1uL)), out.ptr))
            out.value
        }
    
        val locationDisplay: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceSubcategoriesStatics_30(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceSubcategories", guidOf(0xe57ba606u, 0x2144u, 0x415au, 0x831271ccf291f8d1uL)), out.ptr))
            out.value
        }
    
        val locationNavigationDisplay: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceSubcategoriesStatics_31(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceSubcategories", guidOf(0xe57ba606u, 0x2144u, 0x415au, 0x831271ccf291f8d1uL)), out.ptr))
            out.value
        }
    
        val locationPod: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceSubcategoriesStatics_32(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceSubcategories", guidOf(0xe57ba606u, 0x2144u, 0x415au, 0x831271ccf291f8d1uL)), out.ptr))
            out.value
        }
    
        val locationNavigationPod: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIBluetoothLEAppearanceSubcategoriesStatics_33(factory("Windows.Devices.Bluetooth.BluetoothLEAppearanceSubcategories", guidOf(0xe57ba606u, 0x2144u, 0x415au, 0x831271ccf291f8d1uL)), out.ptr))
            out.value
        }
    
    }
}

private fun abiIBluetoothLEConnectionParameters_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEConnectionParameters_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEConnectionParameters_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BluetoothLEConnectionParameters(ptr: COpaquePointer) : Inspectable(ptr) {
    val linkTimeout: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIBluetoothLEConnectionParameters_6(ptr, out.ptr))
        out.value
    }
    val connectionLatency: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIBluetoothLEConnectionParameters_7(ptr, out.ptr))
        out.value
    }
    val connectionInterval: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIBluetoothLEConnectionParameters_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x33cb0771u, 0x8da9u, 0x508fu, 0xa3661ca388c929abuL)
    }
}

private fun abiIBluetoothLEConnectionPhy_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEConnectionPhy_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BluetoothLEConnectionPhy(ptr: COpaquePointer) : Inspectable(ptr) {
    val transmitInfo: windows.devices.bluetooth.BluetoothLEConnectionPhyInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothLEConnectionPhy_6(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.BluetoothLEConnectionPhyInfo(it) }
    }
    val receiveInfo: windows.devices.bluetooth.BluetoothLEConnectionPhyInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothLEConnectionPhy_7(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.BluetoothLEConnectionPhyInfo(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x781e5e48u, 0x621eu, 0x5a7eu, 0x8be61b9561ff63c9uL)
    }
}

private fun abiIBluetoothLEConnectionPhyInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEConnectionPhyInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEConnectionPhyInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BluetoothLEConnectionPhyInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val isUncoded1MPhy: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBluetoothLEConnectionPhyInfo_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isUncoded2MPhy: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBluetoothLEConnectionPhyInfo_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isCodedPhy: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBluetoothLEConnectionPhyInfo_8(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9a100bddu, 0x602eu, 0x5c27u, 0xa1aeb230015a6394uL)
    }
}

private fun abiIBluetoothLEDevice_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEDevice_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_GattDeviceService: CValue<GUID> get() = guidOf(0x7c8e7fddu, 0xa1a1u, 0x528au, 0x81d1296769227a08uL)

class IVectorView_GattDeviceService(ptr: COpaquePointer) : ComVector<windows.devices.bluetooth.genericattributeprofile.GattDeviceService?>(ptr) {
    override operator fun get(index: UInt): windows.devices.bluetooth.genericattributeprofile.GattDeviceService? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_4919(ptr, index, out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattDeviceService(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_4920(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7c8e7fddu, 0xa1a1u, 0x528au, 0x81d1296769227a08uL)
    }
}

private fun abiIBluetoothLEDevice_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEDevice_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEDevice_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEDevice2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEDevice2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEDevice2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEDevice3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEDevice3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_GattDeviceServicesResult: CValue<GUID> get() = guidOf(0xe7c667f6u, 0xe874u, 0x500fu, 0x86ff760ca6f07a58uL)

private fun abiIBluetoothLEDevice3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEDevice3_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIBluetoothLEDevice4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEDevice5_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEDevice6_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEDevice6_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEDevice6_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBluetoothLEDeviceStatics2_6(self: COpaquePointer?, a0: UByte, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIBluetoothLEDeviceStatics2_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIBluetoothLEDeviceStatics2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBluetoothLEDeviceStatics2_9(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiIBluetoothLEDeviceStatics2_10(self: COpaquePointer?, a0: ULong, a1: Int, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), a0.toLong(), a1, address(a2))

private fun abiIBluetoothLEDeviceStatics2_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_BluetoothLEDevice: CValue<GUID> get() = guidOf(0x375f9d67u, 0x74a2u, 0x5f91u, 0xa11d169093718d41uL)

private fun abiIBluetoothLEDeviceStatics2_12(self: COpaquePointer?, a0: ULong, a1: Int, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), a0.toLong(), a1, address(a2))

private fun abiIBluetoothLEDeviceStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBluetoothLEDeviceStatics_7(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiIBluetoothLEDeviceStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BluetoothLEDevice(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothLEDevice_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothLEDevice_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val gattServices: windows.devices.bluetooth.IVectorView_GattDeviceService? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothLEDevice_8(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.IVectorView_GattDeviceService(it) }
    }
    val connectionStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBluetoothLEDevice_9(ptr, out.ptr))
        out.value
    }
    val bluetoothAddress: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIBluetoothLEDevice_10(ptr, out.ptr))
        out.value
    }
    fun onNameChanged(handler: (windows.devices.bluetooth.BluetoothLEDevice?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0xa90661e2u, 0x372eu, 0x5d1eu, 0xbbbbb8a2ce0e7c4duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.bluetooth.BluetoothLEDevice(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onGattServicesChanged(handler: (windows.devices.bluetooth.BluetoothLEDevice?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0xa90661e2u, 0x372eu, 0x5d1eu, 0xbbbbb8a2ce0e7c4duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.bluetooth.BluetoothLEDevice(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onConnectionStatusChanged(handler: (windows.devices.bluetooth.BluetoothLEDevice?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 16, 17, delegate2(guidOf(0xa90661e2u, 0x372eu, 0x5d1eu, 0xbbbbb8a2ce0e7c4duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.bluetooth.BluetoothLEDevice(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val deviceInformation: windows.devices.enumeration.DeviceInformation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothLEDevice2_6(query(this@BluetoothLEDevice.ptr, guidOf(0x26f062b3u, 0x7aeeu, 0x4d31u, 0xbabab1b9775f5916uL)), out.ptr))
        out.value?.let { windows.devices.enumeration.DeviceInformation(it) }
    }
    val appearance: windows.devices.bluetooth.BluetoothLEAppearance? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothLEDevice2_7(query(this@BluetoothLEDevice.ptr, guidOf(0x26f062b3u, 0x7aeeu, 0x4d31u, 0xbabab1b9775f5916uL)), out.ptr))
        out.value?.let { windows.devices.bluetooth.BluetoothLEAppearance(it) }
    }
    val bluetoothAddressType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBluetoothLEDevice2_8(query(this@BluetoothLEDevice.ptr, guidOf(0x26f062b3u, 0x7aeeu, 0x4d31u, 0xbabab1b9775f5916uL)), out.ptr))
        out.value
    }
    val deviceAccessInformation: windows.devices.enumeration.DeviceAccessInformation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothLEDevice3_6(query(this@BluetoothLEDevice.ptr, guidOf(0xaee9e493u, 0x44acu, 0x40dcu, 0xaf33b2c13c01ca46uL)), out.ptr))
        out.value?.let { windows.devices.enumeration.DeviceAccessInformation(it) }
    }
    suspend fun requestAccessAsync(): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBluetoothLEDevice3_7(query(this@BluetoothLEDevice.ptr, guidOf(0xaee9e493u, 0x44acu, 0x40dcu, 0xaf33b2c13c01ca46uL)), out.ptr))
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
    suspend fun getGattServicesAsync(): windows.devices.bluetooth.genericattributeprofile.GattDeviceServicesResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBluetoothLEDevice3_8(query(this@BluetoothLEDevice.ptr, guidOf(0xaee9e493u, 0x44acu, 0x40dcu, 0xaf33b2c13c01ca46uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x74ab0892u, 0xa631u, 0x5d6cu, 0xb1b4bd2e1a741a9buL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattDeviceServicesResult(it) }
            }
        }
    }
    suspend fun getGattServicesAsync(cacheMode: Int): windows.devices.bluetooth.genericattributeprofile.GattDeviceServicesResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBluetoothLEDevice3_9(query(this@BluetoothLEDevice.ptr, guidOf(0xaee9e493u, 0x44acu, 0x40dcu, 0xaf33b2c13c01ca46uL)), cacheMode, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x74ab0892u, 0xa631u, 0x5d6cu, 0xb1b4bd2e1a741a9buL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattDeviceServicesResult(it) }
            }
        }
    }
    val bluetoothDeviceId: windows.devices.bluetooth.BluetoothDeviceId? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothLEDevice4_6(query(this@BluetoothLEDevice.ptr, guidOf(0x2b605031u, 0x2248u, 0x4b2fu, 0xacf07cee36fc5870uL)), out.ptr))
        out.value?.let { windows.devices.bluetooth.BluetoothDeviceId(it) }
    }
    val wasSecureConnectionUsedForPairing: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBluetoothLEDevice5_6(query(this@BluetoothLEDevice.ptr, guidOf(0x9d6a1260u, 0x5287u, 0x458eu, 0x95ba17c8b7bb326euL)), out.ptr))
        out.value.toInt() != 0
    }
    fun getConnectionParameters(): windows.devices.bluetooth.BluetoothLEConnectionParameters? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothLEDevice6_6(query(this@BluetoothLEDevice.ptr, guidOf(0xca7190efu, 0xcaeu, 0x573cu, 0xa1cae1fc5bfc39e2uL)), out.ptr))
        out.value?.let { windows.devices.bluetooth.BluetoothLEConnectionParameters(it) }
    }
    fun getConnectionPhy(): windows.devices.bluetooth.BluetoothLEConnectionPhy? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothLEDevice6_7(query(this@BluetoothLEDevice.ptr, guidOf(0xca7190efu, 0xcaeu, 0x573cu, 0xa1cae1fc5bfc39e2uL)), out.ptr))
        out.value?.let { windows.devices.bluetooth.BluetoothLEConnectionPhy(it) }
    }
    fun requestPreferredConnectionParameters(preferredConnectionParameters: windows.devices.bluetooth.BluetoothLEPreferredConnectionParameters?): windows.devices.bluetooth.BluetoothLEPreferredConnectionParametersRequest? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothLEDevice6_8(query(this@BluetoothLEDevice.ptr, guidOf(0xca7190efu, 0xcaeu, 0x573cu, 0xa1cae1fc5bfc39e2uL)), preferredConnectionParameters?.ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.BluetoothLEPreferredConnectionParametersRequest(it) }
    }
    fun onConnectionParametersChanged(handler: (windows.devices.bluetooth.BluetoothLEDevice?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@BluetoothLEDevice.ptr, guidOf(0xca7190efu, 0xcaeu, 0x573cu, 0xa1cae1fc5bfc39e2uL)), 9, 10, delegate2(guidOf(0xa90661e2u, 0x372eu, 0x5d1eu, 0xbbbbb8a2ce0e7c4duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.bluetooth.BluetoothLEDevice(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onConnectionPhyChanged(handler: (windows.devices.bluetooth.BluetoothLEDevice?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@BluetoothLEDevice.ptr, guidOf(0xca7190efu, 0xcaeu, 0x573cu, 0xa1cae1fc5bfc39e2uL)), 11, 12, delegate2(guidOf(0xa90661e2u, 0x372eu, 0x5d1eu, 0xbbbbb8a2ce0e7c4duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.bluetooth.BluetoothLEDevice(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_4934(query(this@BluetoothLEDevice.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb5ee2f7bu, 0x4ad8u, 0x4642u, 0xac4880a0b500e887uL)
        fun getDeviceSelectorFromPairingState(pairingState: Boolean): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBluetoothLEDeviceStatics2_6(factory("Windows.Devices.Bluetooth.BluetoothLEDevice", guidOf(0x5f12c06bu, 0x3bacu, 0x43e8u, 0xad16563271bd41c2uL)), (if (pairingState) 1 else 0).toUByte(), out.ptr))
            takeHstring(out.value)
        }
    
        fun getDeviceSelectorFromConnectionStatus(connectionStatus: Int): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBluetoothLEDeviceStatics2_7(factory("Windows.Devices.Bluetooth.BluetoothLEDevice", guidOf(0x5f12c06bu, 0x3bacu, 0x43e8u, 0xad16563271bd41c2uL)), connectionStatus, out.ptr))
            takeHstring(out.value)
        }
    
        fun getDeviceSelectorFromDeviceName(deviceName: String): String = memScoped {
            val h0 = hstringOf(deviceName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBluetoothLEDeviceStatics2_8(factory("Windows.Devices.Bluetooth.BluetoothLEDevice", guidOf(0x5f12c06bu, 0x3bacu, 0x43e8u, 0xad16563271bd41c2uL)), h0, out.ptr))
            takeHstring(out.value)
        }
    
        fun getDeviceSelectorFromBluetoothAddress(bluetoothAddress: ULong): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBluetoothLEDeviceStatics2_9(factory("Windows.Devices.Bluetooth.BluetoothLEDevice", guidOf(0x5f12c06bu, 0x3bacu, 0x43e8u, 0xad16563271bd41c2uL)), bluetoothAddress, out.ptr))
            takeHstring(out.value)
        }
    
        fun getDeviceSelectorFromBluetoothAddress(bluetoothAddress: ULong, bluetoothAddressType: Int): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBluetoothLEDeviceStatics2_10(factory("Windows.Devices.Bluetooth.BluetoothLEDevice", guidOf(0x5f12c06bu, 0x3bacu, 0x43e8u, 0xad16563271bd41c2uL)), bluetoothAddress, bluetoothAddressType, out.ptr))
            takeHstring(out.value)
        }
    
        fun getDeviceSelectorFromAppearance(appearance: windows.devices.bluetooth.BluetoothLEAppearance?): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBluetoothLEDeviceStatics2_11(factory("Windows.Devices.Bluetooth.BluetoothLEDevice", guidOf(0x5f12c06bu, 0x3bacu, 0x43e8u, 0xad16563271bd41c2uL)), appearance?.ptr, out.ptr))
            takeHstring(out.value)
        }
    
        suspend fun fromBluetoothAddressAsync(bluetoothAddress: ULong, bluetoothAddressType: Int): windows.devices.bluetooth.BluetoothLEDevice? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIBluetoothLEDeviceStatics2_12(factory("Windows.Devices.Bluetooth.BluetoothLEDevice", guidOf(0x5f12c06bu, 0x3bacu, 0x43e8u, 0xad16563271bd41c2uL)), bluetoothAddress, bluetoothAddressType, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x9156b79fu, 0xc54au, 0x5277u, 0x8f8bd2cc43c7e004uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.bluetooth.BluetoothLEDevice(it) }
                }
            }
        }
    
        suspend fun fromIdAsync(deviceId: String): windows.devices.bluetooth.BluetoothLEDevice? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIBluetoothLEDeviceStatics_6(factory("Windows.Devices.Bluetooth.BluetoothLEDevice", guidOf(0xc8cf1a19u, 0xf0b6u, 0x4bf0u, 0x868941303de2d9f4uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x9156b79fu, 0xc54au, 0x5277u, 0x8f8bd2cc43c7e004uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.bluetooth.BluetoothLEDevice(it) }
                }
            }
        }
    
        suspend fun fromBluetoothAddressAsync(bluetoothAddress: ULong): windows.devices.bluetooth.BluetoothLEDevice? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIBluetoothLEDeviceStatics_7(factory("Windows.Devices.Bluetooth.BluetoothLEDevice", guidOf(0xc8cf1a19u, 0xf0b6u, 0x4bf0u, 0x868941303de2d9f4uL)), bluetoothAddress, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x9156b79fu, 0xc54au, 0x5277u, 0x8f8bd2cc43c7e004uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.bluetooth.BluetoothLEDevice(it) }
                }
            }
        }
    
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBluetoothLEDeviceStatics_8(factory("Windows.Devices.Bluetooth.BluetoothLEDevice", guidOf(0xc8cf1a19u, 0xf0b6u, 0x4bf0u, 0x868941303de2d9f4uL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiIBluetoothLEPreferredConnectionParameters_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEPreferredConnectionParameters_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEPreferredConnectionParameters_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEPreferredConnectionParameters_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEPreferredConnectionParametersStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEPreferredConnectionParametersStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEPreferredConnectionParametersStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BluetoothLEPreferredConnectionParameters(ptr: COpaquePointer) : Inspectable(ptr) {
    val linkTimeout: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIBluetoothLEPreferredConnectionParameters_6(ptr, out.ptr))
        out.value
    }
    val connectionLatency: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIBluetoothLEPreferredConnectionParameters_7(ptr, out.ptr))
        out.value
    }
    val minConnectionInterval: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIBluetoothLEPreferredConnectionParameters_8(ptr, out.ptr))
        out.value
    }
    val maxConnectionInterval: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIBluetoothLEPreferredConnectionParameters_9(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2f44344u, 0x7372u, 0x5f7bu, 0x9b3429c944f5a715uL)
        val balanced: windows.devices.bluetooth.BluetoothLEPreferredConnectionParameters? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBluetoothLEPreferredConnectionParametersStatics_6(factory("Windows.Devices.Bluetooth.BluetoothLEPreferredConnectionParameters", guidOf(0xe3e8edcu, 0x2751u, 0x55aau, 0xa8388faeee818d72uL)), out.ptr))
            out.value?.let { windows.devices.bluetooth.BluetoothLEPreferredConnectionParameters(it) }
        }
    
        val throughputOptimized: windows.devices.bluetooth.BluetoothLEPreferredConnectionParameters? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBluetoothLEPreferredConnectionParametersStatics_7(factory("Windows.Devices.Bluetooth.BluetoothLEPreferredConnectionParameters", guidOf(0xe3e8edcu, 0x2751u, 0x55aau, 0xa8388faeee818d72uL)), out.ptr))
            out.value?.let { windows.devices.bluetooth.BluetoothLEPreferredConnectionParameters(it) }
        }
    
        val powerOptimized: windows.devices.bluetooth.BluetoothLEPreferredConnectionParameters? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBluetoothLEPreferredConnectionParametersStatics_8(factory("Windows.Devices.Bluetooth.BluetoothLEPreferredConnectionParameters", guidOf(0xe3e8edcu, 0x2751u, 0x55aau, 0xa8388faeee818d72uL)), out.ptr))
            out.value?.let { windows.devices.bluetooth.BluetoothLEPreferredConnectionParameters(it) }
        }
    
    }
}

private fun abiIBluetoothLEPreferredConnectionParametersRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BluetoothLEPreferredConnectionParametersRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBluetoothLEPreferredConnectionParametersRequest_6(ptr, out.ptr))
        out.value
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_4934(query(this@BluetoothLEPreferredConnectionParametersRequest.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8a375276u, 0xa528u, 0x5266u, 0xb661cce6a5ff9739uL)
    }
}

object BluetoothLEPreferredConnectionParametersRequestStatus {
    const val Unspecified: Int = 0
    const val Success: Int = 1
    const val DeviceNotAvailable: Int = 2
    const val AccessDenied: Int = 3
}

object BluetoothMajorClass {
    const val Miscellaneous: Int = 0
    const val Computer: Int = 1
    const val Phone: Int = 2
    const val NetworkAccessPoint: Int = 3
    const val AudioVideo: Int = 4
    const val Peripheral: Int = 5
    const val Imaging: Int = 6
    const val Wearable: Int = 7
    const val Toy: Int = 8
    const val Health: Int = 9
}

object BluetoothMinorClass {
    const val Uncategorized: Int = 0
    const val ComputerDesktop: Int = 1
    const val ComputerServer: Int = 2
    const val ComputerLaptop: Int = 3
    const val ComputerHandheld: Int = 4
    const val ComputerPalmSize: Int = 5
    const val ComputerWearable: Int = 6
    const val ComputerTablet: Int = 7
    const val PhoneCellular: Int = 1
    const val PhoneCordless: Int = 2
    const val PhoneSmartPhone: Int = 3
    const val PhoneWired: Int = 4
    const val PhoneIsdn: Int = 5
    const val NetworkFullyAvailable: Int = 0
    const val NetworkUsed01To17Percent: Int = 8
    const val NetworkUsed17To33Percent: Int = 16
    const val NetworkUsed33To50Percent: Int = 24
    const val NetworkUsed50To67Percent: Int = 32
    const val NetworkUsed67To83Percent: Int = 40
    const val NetworkUsed83To99Percent: Int = 48
    const val NetworkNoServiceAvailable: Int = 56
    const val AudioVideoWearableHeadset: Int = 1
    const val AudioVideoHandsFree: Int = 2
    const val AudioVideoMicrophone: Int = 4
    const val AudioVideoLoudspeaker: Int = 5
    const val AudioVideoHeadphones: Int = 6
    const val AudioVideoPortableAudio: Int = 7
    const val AudioVideoCarAudio: Int = 8
    const val AudioVideoSetTopBox: Int = 9
    const val AudioVideoHifiAudioDevice: Int = 10
    const val AudioVideoVcr: Int = 11
    const val AudioVideoVideoCamera: Int = 12
    const val AudioVideoCamcorder: Int = 13
    const val AudioVideoVideoMonitor: Int = 14
    const val AudioVideoVideoDisplayAndLoudspeaker: Int = 15
    const val AudioVideoVideoConferencing: Int = 16
    const val AudioVideoGamingOrToy: Int = 18
    const val PeripheralJoystick: Int = 1
    const val PeripheralGamepad: Int = 2
    const val PeripheralRemoteControl: Int = 3
    const val PeripheralSensing: Int = 4
    const val PeripheralDigitizerTablet: Int = 5
    const val PeripheralCardReader: Int = 6
    const val PeripheralDigitalPen: Int = 7
    const val PeripheralHandheldScanner: Int = 8
    const val PeripheralHandheldGesture: Int = 9
    const val WearableWristwatch: Int = 1
    const val WearablePager: Int = 2
    const val WearableJacket: Int = 3
    const val WearableHelmet: Int = 4
    const val WearableGlasses: Int = 5
    const val ToyRobot: Int = 1
    const val ToyVehicle: Int = 2
    const val ToyDoll: Int = 3
    const val ToyController: Int = 4
    const val ToyGame: Int = 5
    const val HealthBloodPressureMonitor: Int = 1
    const val HealthThermometer: Int = 2
    const val HealthWeighingScale: Int = 3
    const val HealthGlucoseMeter: Int = 4
    const val HealthPulseOximeter: Int = 5
    const val HealthHeartRateMonitor: Int = 6
    const val HealthHealthDataDisplay: Int = 7
    const val HealthStepCounter: Int = 8
    const val HealthBodyCompositionAnalyzer: Int = 9
    const val HealthPeakFlowMonitor: Int = 10
    const val HealthMedicationMonitor: Int = 11
    const val HealthKneeProsthesis: Int = 12
    const val HealthAnkleProsthesis: Int = 13
    const val HealthGenericHealthManager: Int = 14
    const val HealthPersonalMobilityDevice: Int = 15
}

object BluetoothServiceCapabilities {
    const val None: Int = 0
    const val LimitedDiscoverableMode: Int = 1
    const val PositioningService: Int = 8
    const val NetworkingService: Int = 16
    const val RenderingService: Int = 32
    const val CapturingService: Int = 64
    const val ObjectTransferService: Int = 128
    const val AudioService: Int = 256
    const val TelephoneService: Int = 512
    const val InformationService: Int = 1024
}

val IID_IReference_Int16: CValue<GUID> get() = guidOf(0x6ec9e41bu, 0x6709u, 0x5647u, 0x9918a1270110fc4euL)

private fun abiIReference_1_6_5046(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_Int16(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Short get() = memScoped {
        val out = alloc<ShortVar>()
        checkHresult(abiIReference_1_6_5046(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6ec9e41bu, 0x6709u, 0x5647u, 0x9918a1270110fc4euL)
    }
}

private fun abiIBluetoothSignalStrengthFilter_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothSignalStrengthFilter_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothSignalStrengthFilter_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothSignalStrengthFilter_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_TimeSpan: CValue<GUID> get() = guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)

class IReference_TimeSpan(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_5046(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)
    }
}

private fun abiIBluetoothSignalStrengthFilter_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothSignalStrengthFilter_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothSignalStrengthFilter_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothSignalStrengthFilter_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BluetoothSignalStrengthFilter(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.Bluetooth.BluetoothSignalStrengthFilter"))
    var inRangeThresholdInDBm: windows.devices.bluetooth.IReference_Int16?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothSignalStrengthFilter_6(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.IReference_Int16(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x6ec9e41bu, 0x6709u, 0x5647u, 0x9918a1270110fc4euL)) }
            checkHresult(abiIBluetoothSignalStrengthFilter_7(ptr, q0))
        }
    var outOfRangeThresholdInDBm: windows.devices.bluetooth.IReference_Int16?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothSignalStrengthFilter_8(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.IReference_Int16(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x6ec9e41bu, 0x6709u, 0x5647u, 0x9918a1270110fc4euL)) }
            checkHresult(abiIBluetoothSignalStrengthFilter_9(ptr, q0))
        }
    var outOfRangeTimeout: windows.devices.bluetooth.IReference_TimeSpan?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothSignalStrengthFilter_10(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.IReference_TimeSpan(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)) }
            checkHresult(abiIBluetoothSignalStrengthFilter_11(ptr, q0))
        }
    var samplingInterval: windows.devices.bluetooth.IReference_TimeSpan?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothSignalStrengthFilter_12(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.IReference_TimeSpan(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)) }
            checkHresult(abiIBluetoothSignalStrengthFilter_13(ptr, q0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdf7b7391u, 0x6bb5u, 0x4cfeu, 0x90b15d7324edcf7fuL)
    }
}

class BluetoothUuidHelper(ptr: COpaquePointer) : Inspectable(ptr) {
}

