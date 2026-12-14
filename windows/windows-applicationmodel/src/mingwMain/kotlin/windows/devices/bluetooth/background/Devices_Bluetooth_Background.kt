@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.bluetooth.background

import kotlinx.cinterop.*
import windows.runtime.*

object BluetoothEventTriggeringMode {
    const val Serial: Int = 0
    const val Batch: Int = 1
    const val KeepLatest: Int = 2
}

private fun abiIBluetoothLEAdvertisementPublisherTriggerDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementPublisherTriggerDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_Int16: CValue<GUID> get() = guidOf(0x6ec9e41bu, 0x6709u, 0x5647u, 0x9918a1270110fc4euL)

private fun abiIReference_1_6_5183(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_Int16(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Short get() = memScoped {
        val out = alloc<ShortVar>()
        checkHresult(abiIReference_1_6_5183(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6ec9e41bu, 0x6709u, 0x5647u, 0x9918a1270110fc4euL)
    }
}

private fun abiIBluetoothLEAdvertisementPublisherTriggerDetails2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BluetoothLEAdvertisementPublisherTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBluetoothLEAdvertisementPublisherTriggerDetails_6(ptr, out.ptr))
        out.value
    }
    val error: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBluetoothLEAdvertisementPublisherTriggerDetails_7(ptr, out.ptr))
        out.value
    }
    val selectedTransmitPowerLevelInDBm: windows.devices.bluetooth.background.IReference_Int16? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothLEAdvertisementPublisherTriggerDetails2_6(query(this@BluetoothLEAdvertisementPublisherTriggerDetails.ptr, guidOf(0xd4a3d025u, 0xc601u, 0x42d6u, 0x98294ccb3f5cd77fuL)), out.ptr))
        out.value?.let { windows.devices.bluetooth.background.IReference_Int16(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x610eca86u, 0x3480u, 0x41c9u, 0xa9187ddadf207e00uL)
    }
}

private fun abiIBluetoothLEAdvertisementWatcherTriggerDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_BluetoothLEAdvertisementReceivedEventArgs: CValue<GUID> get() = guidOf(0x8aef9bcau, 0xfe7du, 0x5966u, 0x9789fede24cb41c4uL)

private fun abiIVectorView_1_6_5186(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_5187(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_BluetoothLEAdvertisementReceivedEventArgs(ptr: COpaquePointer) : ComVector<windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementReceivedEventArgs?>(ptr) {
    override operator fun get(index: UInt): windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementReceivedEventArgs? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_5186(ptr, index, out.ptr))
        out.value?.let { windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementReceivedEventArgs(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_5187(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8aef9bcau, 0xfe7du, 0x5966u, 0x9789fede24cb41c4uL)
    }
}

private fun abiIBluetoothLEAdvertisementWatcherTriggerDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementWatcherTriggerDetails_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BluetoothLEAdvertisementWatcherTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val error: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBluetoothLEAdvertisementWatcherTriggerDetails_6(ptr, out.ptr))
        out.value
    }
    val advertisements: windows.devices.bluetooth.background.IVectorView_BluetoothLEAdvertisementReceivedEventArgs? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothLEAdvertisementWatcherTriggerDetails_7(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.background.IVectorView_BluetoothLEAdvertisementReceivedEventArgs(it) }
    }
    val signalStrengthFilter: windows.devices.bluetooth.BluetoothSignalStrengthFilter? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothLEAdvertisementWatcherTriggerDetails_8(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.BluetoothSignalStrengthFilter(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa7db5ad7u, 0x2257u, 0x4e69u, 0x9784fee645c1dce0uL)
    }
}

private fun abiIGattCharacteristicNotificationTriggerDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattCharacteristicNotificationTriggerDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattCharacteristicNotificationTriggerDetails2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattCharacteristicNotificationTriggerDetails2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_GattValueChangedEventArgs: CValue<GUID> get() = guidOf(0x3f96e85fu, 0xca51u, 0x5303u, 0xbd1bacec7773baf6uL)

class IVectorView_GattValueChangedEventArgs(ptr: COpaquePointer) : ComVector<windows.devices.bluetooth.genericattributeprofile.GattValueChangedEventArgs?>(ptr) {
    override operator fun get(index: UInt): windows.devices.bluetooth.genericattributeprofile.GattValueChangedEventArgs? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_5186(ptr, index, out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattValueChangedEventArgs(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_5187(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3f96e85fu, 0xca51u, 0x5303u, 0xbd1bacec7773baf6uL)
    }
}

private fun abiIGattCharacteristicNotificationTriggerDetails2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GattCharacteristicNotificationTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val characteristic: windows.devices.bluetooth.genericattributeprofile.GattCharacteristic? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattCharacteristicNotificationTriggerDetails_6(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattCharacteristic(it) }
    }
    val value: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattCharacteristicNotificationTriggerDetails_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val error: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGattCharacteristicNotificationTriggerDetails2_6(query(this@GattCharacteristicNotificationTriggerDetails.ptr, guidOf(0x727a50dcu, 0x949du, 0x454au, 0xb192983467e3d50fuL)), out.ptr))
        out.value
    }
    val eventTriggeringMode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGattCharacteristicNotificationTriggerDetails2_7(query(this@GattCharacteristicNotificationTriggerDetails.ptr, guidOf(0x727a50dcu, 0x949du, 0x454au, 0xb192983467e3d50fuL)), out.ptr))
        out.value
    }
    val valueChangedEvents: windows.devices.bluetooth.background.IVectorView_GattValueChangedEventArgs? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattCharacteristicNotificationTriggerDetails2_8(query(this@GattCharacteristicNotificationTriggerDetails.ptr, guidOf(0x727a50dcu, 0x949du, 0x454au, 0xb192983467e3d50fuL)), out.ptr))
        out.value?.let { windows.devices.bluetooth.background.IVectorView_GattValueChangedEventArgs(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9ba03b18u, 0xfecu, 0x436au, 0x93b1f46c697532a2uL)
    }
}

private fun abiIGattServiceProviderConnection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattServiceProviderConnection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattServiceProviderConnection_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIGattServiceProviderConnection2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMapView_String_GattServiceProviderConnection: CValue<GUID> get() = guidOf(0x94eccb06u, 0x19adu, 0x5e4fu, 0x953e12c4aec054e9uL)

private fun abiIMapView_2_6_5199(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_5200(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_5201(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_GattServiceProviderConnection(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): windows.devices.bluetooth.background.GattServiceProviderConnection? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_5199(ptr, h0, out.ptr))
        out.value?.let { windows.devices.bluetooth.background.GattServiceProviderConnection(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_5200(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_5201(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x94eccb06u, 0x19adu, 0x5e4fu, 0x953e12c4aec054e9uL)
    }
}

private fun abiIGattServiceProviderConnectionStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GattServiceProviderConnection(ptr: COpaquePointer) : Inspectable(ptr) {
    val triggerId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattServiceProviderConnection_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val service: windows.devices.bluetooth.genericattributeprofile.GattLocalService? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattServiceProviderConnection_7(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattLocalService(it) }
    }
    fun start(): Unit = memScoped {
        checkHresult(abiIGattServiceProviderConnection_8(ptr))
        Unit
    }
    fun updateAdvertisingParameters(parameters: windows.devices.bluetooth.genericattributeprofile.GattServiceProviderAdvertisingParameters?): Unit = memScoped {
        checkHresult(abiIGattServiceProviderConnection2_6(query(this@GattServiceProviderConnection.ptr, guidOf(0x90d12be0u, 0xebc0u, 0x484fu, 0xae0a7eb8b6266bacuL)), parameters?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7fa1b9b9u, 0x2f13u, 0x40b5u, 0x95828eb78e98ef13uL)
        val allServices: windows.devices.bluetooth.background.IMapView_String_GattServiceProviderConnection? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGattServiceProviderConnectionStatics_6(factory("Windows.Devices.Bluetooth.Background.GattServiceProviderConnection", guidOf(0x3d509f4bu, 0xb0eu, 0x4466u, 0xb8cd6ebdda1fa17duL)), out.ptr))
            out.value?.let { windows.devices.bluetooth.background.IMapView_String_GattServiceProviderConnection(it) }
        }
    
    }
}

private fun abiIGattServiceProviderTriggerDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GattServiceProviderTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val connection: windows.devices.bluetooth.background.GattServiceProviderConnection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattServiceProviderTriggerDetails_6(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.background.GattServiceProviderConnection(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae8c0625u, 0x5ffu, 0x4afbu, 0xb16ade95f3cf0158uL)
    }
}

private fun abiIRfcommConnectionTriggerDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRfcommConnectionTriggerDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRfcommConnectionTriggerDetails_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RfcommConnectionTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val socket: windows.networking.sockets.StreamSocket? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRfcommConnectionTriggerDetails_6(ptr, out.ptr))
        out.value?.let { windows.networking.sockets.StreamSocket(it) }
    }
    val incoming: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRfcommConnectionTriggerDetails_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val remoteDevice: windows.devices.bluetooth.BluetoothDevice? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRfcommConnectionTriggerDetails_8(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.BluetoothDevice(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf922734du, 0x2e3cu, 0x4efcu, 0xab59fc5cf96f97e3uL)
    }
}

private fun abiIRfcommInboundConnectionInformation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRfcommInboundConnectionInformation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRfcommInboundConnectionInformation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRfcommInboundConnectionInformation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRfcommInboundConnectionInformation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRfcommInboundConnectionInformation_11(self: COpaquePointer?, a0: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class RfcommInboundConnectionInformation(ptr: COpaquePointer) : Inspectable(ptr) {
    var sdpRecord: windows.storage.streams.IBuffer?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRfcommInboundConnectionInformation_6(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            checkHresult(abiIRfcommInboundConnectionInformation_7(ptr, q0))
        }
    var localServiceId: windows.devices.bluetooth.rfcomm.RfcommServiceId?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRfcommInboundConnectionInformation_8(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.rfcomm.RfcommServiceId(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIRfcommInboundConnectionInformation_9(ptr, value?.ptr))
        }
    var serviceCapabilities: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIRfcommInboundConnectionInformation_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIRfcommInboundConnectionInformation_11(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6d3e75a8u, 0x5429u, 0x4059u, 0x92e31e8b65528707uL)
    }
}

private fun abiIRfcommOutboundConnectionInformation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRfcommOutboundConnectionInformation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RfcommOutboundConnectionInformation(ptr: COpaquePointer) : Inspectable(ptr) {
    var remoteServiceId: windows.devices.bluetooth.rfcomm.RfcommServiceId?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRfcommOutboundConnectionInformation_6(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.rfcomm.RfcommServiceId(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIRfcommOutboundConnectionInformation_7(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb091227bu, 0xf434u, 0x4cb0u, 0x99b14ab8cedaedd7uL)
    }
}

