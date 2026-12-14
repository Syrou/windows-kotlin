@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.bluetooth.advertisement

import kotlinx.cinterop.*
import windows.runtime.*

val IID_IReference_BluetoothLEAdvertisementFlags: CValue<GUID> get() = guidOf(0x91c0ba96u, 0x9e69u, 0x5b82u, 0xbf1d83ab2a509c53uL)

private fun abiIReference_1_6_5055(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_BluetoothLEAdvertisementFlags(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIReference_1_6_5055(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x91c0ba96u, 0x9e69u, 0x5b82u, 0xbf1d83ab2a509c53uL)
    }
}

private fun abiIBluetoothLEAdvertisement_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisement_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisement_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisement_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_Guid: CValue<GUID> get() = guidOf(0x482e676du, 0xb913u, 0x5ec1u, 0xafa85f96922e94aeuL)

private fun abiIVector_1_7_5060(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_Guid: CValue<GUID> get() = guidOf(0x9520e64bu, 0x15b2u, 0x52a6u, 0x98ed3191fa6cf68auL)

private fun abiIVectorView_1_7_5061(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_Guid(ptr: COpaquePointer) : Inspectable(ptr) {
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_5061(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9520e64bu, 0x15b2u, 0x52a6u, 0x98ed3191fa6cf68auL)
    }
}

private fun abiIVector_1_8_5062(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_12_5063(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_14_5064(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_5065(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_Guid(ptr: COpaquePointer) : Inspectable(ptr) {
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_5060(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.devices.bluetooth.advertisement.IVectorView_Guid? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_5062(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.advertisement.IVectorView_Guid(it) }
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_5063(ptr, index))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_5064(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_5065(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x482e676du, 0xb913u, 0x5ec1u, 0xafa85f96922e94aeuL)
    }
}

private fun abiIBluetoothLEAdvertisement_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_BluetoothLEManufacturerData: CValue<GUID> get() = guidOf(0x52d75b45u, 0x1d24u, 0x5eebu, 0xbabb65effae45e46uL)

private fun abiIVector_1_6_5067(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

val IID_IVectorView_BluetoothLEManufacturerData: CValue<GUID> get() = guidOf(0x78ab070eu, 0xad7eu, 0x5912u, 0xa4f17be33e4560afuL)

private fun abiIVectorView_1_6_5068(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class IVectorView_BluetoothLEManufacturerData(ptr: COpaquePointer) : ComVector<windows.devices.bluetooth.advertisement.BluetoothLEManufacturerData?>(ptr) {
    override operator fun get(index: UInt): windows.devices.bluetooth.advertisement.BluetoothLEManufacturerData? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_5068(ptr, index, out.ptr))
        out.value?.let { windows.devices.bluetooth.advertisement.BluetoothLEManufacturerData(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_5061(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x78ab070eu, 0xad7eu, 0x5912u, 0xa4f17be33e4560afuL)
    }
}

private fun abiIVector_1_10_5069(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_5070(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_13_5071(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVector_BluetoothLEManufacturerData(ptr: COpaquePointer) : ComVector<windows.devices.bluetooth.advertisement.BluetoothLEManufacturerData?>(ptr) {
    override operator fun get(index: UInt): windows.devices.bluetooth.advertisement.BluetoothLEManufacturerData? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_5067(ptr, index, out.ptr))
        out.value?.let { windows.devices.bluetooth.advertisement.BluetoothLEManufacturerData(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_5060(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.devices.bluetooth.advertisement.IVectorView_BluetoothLEManufacturerData? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_5062(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.advertisement.IVectorView_BluetoothLEManufacturerData(it) }
    }
    operator fun set(index: UInt, value0: windows.devices.bluetooth.advertisement.BluetoothLEManufacturerData?): Unit = memScoped {
        checkHresult(abiIVector_1_10_5069(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.devices.bluetooth.advertisement.BluetoothLEManufacturerData?): Unit = memScoped {
        checkHresult(abiIVector_1_11_5070(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_5063(ptr, index))
        Unit
    }
    fun append(value0: windows.devices.bluetooth.advertisement.BluetoothLEManufacturerData?): Unit = memScoped {
        checkHresult(abiIVector_1_13_5071(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_5064(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_5065(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x52d75b45u, 0x1d24u, 0x5eebu, 0xbabb65effae45e46uL)
    }
}

private fun abiIBluetoothLEAdvertisement_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_BluetoothLEAdvertisementDataSection: CValue<GUID> get() = guidOf(0xb6f71ad2u, 0xe2cfu, 0x5d54u, 0xb6f190964ee5d4dauL)

val IID_IVectorView_BluetoothLEAdvertisementDataSection: CValue<GUID> get() = guidOf(0xc4f2b8eau, 0x11a8u, 0x5109u, 0x90134047e12c72e8uL)

class IVectorView_BluetoothLEAdvertisementDataSection(ptr: COpaquePointer) : ComVector<windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementDataSection?>(ptr) {
    override operator fun get(index: UInt): windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementDataSection? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_5068(ptr, index, out.ptr))
        out.value?.let { windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementDataSection(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_5061(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc4f2b8eau, 0x11a8u, 0x5109u, 0x90134047e12c72e8uL)
    }
}

class IVector_BluetoothLEAdvertisementDataSection(ptr: COpaquePointer) : ComVector<windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementDataSection?>(ptr) {
    override operator fun get(index: UInt): windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementDataSection? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_5067(ptr, index, out.ptr))
        out.value?.let { windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementDataSection(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_5060(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.devices.bluetooth.advertisement.IVectorView_BluetoothLEAdvertisementDataSection? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_5062(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.advertisement.IVectorView_BluetoothLEAdvertisementDataSection(it) }
    }
    operator fun set(index: UInt, value0: windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementDataSection?): Unit = memScoped {
        checkHresult(abiIVector_1_10_5069(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementDataSection?): Unit = memScoped {
        checkHresult(abiIVector_1_11_5070(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_5063(ptr, index))
        Unit
    }
    fun append(value0: windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementDataSection?): Unit = memScoped {
        checkHresult(abiIVector_1_13_5071(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_5064(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_5065(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb6f71ad2u, 0xe2cfu, 0x5d54u, 0xb6f190964ee5d4dauL)
    }
}

private fun abiIBluetoothLEAdvertisement_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisement_13(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIBluetoothLEAdvertisement_14(self: COpaquePointer?, a0: UByte, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class BluetoothLEAdvertisement(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.Bluetooth.Advertisement.BluetoothLEAdvertisement"))
    var flags: windows.devices.bluetooth.advertisement.IReference_BluetoothLEAdvertisementFlags?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothLEAdvertisement_6(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.advertisement.IReference_BluetoothLEAdvertisementFlags(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x91c0ba96u, 0x9e69u, 0x5b82u, 0xbf1d83ab2a509c53uL)) }
            checkHresult(abiIBluetoothLEAdvertisement_7(ptr, q0))
        }
    var localName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothLEAdvertisement_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIBluetoothLEAdvertisement_9(ptr, h0))
        }
    val serviceUuids: windows.devices.bluetooth.advertisement.IVector_Guid? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothLEAdvertisement_10(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.advertisement.IVector_Guid(it) }
    }
    val manufacturerData: windows.devices.bluetooth.advertisement.IVector_BluetoothLEManufacturerData? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothLEAdvertisement_11(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.advertisement.IVector_BluetoothLEManufacturerData(it) }
    }
    val dataSections: windows.devices.bluetooth.advertisement.IVector_BluetoothLEAdvertisementDataSection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothLEAdvertisement_12(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.advertisement.IVector_BluetoothLEAdvertisementDataSection(it) }
    }
    fun getManufacturerDataByCompanyId(companyId: UShort): windows.devices.bluetooth.advertisement.IVectorView_BluetoothLEManufacturerData? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothLEAdvertisement_13(ptr, companyId, out.ptr))
        out.value?.let { windows.devices.bluetooth.advertisement.IVectorView_BluetoothLEManufacturerData(it) }
    }
    fun getSectionsByType(type: UByte): windows.devices.bluetooth.advertisement.IVectorView_BluetoothLEAdvertisementDataSection? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothLEAdvertisement_14(ptr, type, out.ptr))
        out.value?.let { windows.devices.bluetooth.advertisement.IVectorView_BluetoothLEAdvertisementDataSection(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x66fb2b7u, 0x33d1u, 0x4e7du, 0x8367cf81d0f79653uL)
    }
}

private fun abiIBluetoothLEAdvertisementBytePattern_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementBytePattern_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBluetoothLEAdvertisementBytePattern_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementBytePattern_9(self: COpaquePointer?, a0: Short): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBluetoothLEAdvertisementBytePattern_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementBytePattern_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementBytePatternFactory_6(self: COpaquePointer?, a0: UByte, a1: Short, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3))

class BluetoothLEAdvertisementBytePattern(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.Bluetooth.Advertisement.BluetoothLEAdvertisementBytePattern"))
    constructor(dataType: UByte, offset: Short, data: Inspectable?) : this(newBluetoothLEAdvertisementBytePattern0(dataType, offset, data))
    var dataType: UByte
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBluetoothLEAdvertisementBytePattern_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBluetoothLEAdvertisementBytePattern_7(ptr, value))
        }
    var offset: Short
        get() = memScoped {
        val out = alloc<ShortVar>()
        checkHresult(abiIBluetoothLEAdvertisementBytePattern_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBluetoothLEAdvertisementBytePattern_9(ptr, value))
        }
    var data: windows.storage.streams.IBuffer?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothLEAdvertisementBytePattern_10(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            checkHresult(abiIBluetoothLEAdvertisementBytePattern_11(ptr, q0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfbfad7f2u, 0xb9c5u, 0x4a08u, 0xbc51502f8ef68a79uL)
    }
}

private fun newBluetoothLEAdvertisementBytePattern0(dataType: UByte, offset: Short, data: Inspectable?): COpaquePointer = memScoped {
    val q2 = data?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIBluetoothLEAdvertisementBytePatternFactory_6(factory("Windows.Devices.Bluetooth.Advertisement.BluetoothLEAdvertisementBytePattern", guidOf(0xc2e24d73u, 0xfd5cu, 0x4ec3u, 0xbe2a9ca6fa11b7bduL)), dataType, offset, q2, out.ptr))
    out.value!!
}

private fun abiIBluetoothLEAdvertisementDataSection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementDataSection_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBluetoothLEAdvertisementDataSection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementDataSection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementDataSectionFactory_6(self: COpaquePointer?, a0: UByte, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

class BluetoothLEAdvertisementDataSection(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(dataType: UByte, data: Inspectable?) : this(newBluetoothLEAdvertisementDataSection0(dataType, data))
    constructor() : this(activate("Windows.Devices.Bluetooth.Advertisement.BluetoothLEAdvertisementDataSection"))
    var dataType: UByte
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBluetoothLEAdvertisementDataSection_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBluetoothLEAdvertisementDataSection_7(ptr, value))
        }
    var data: windows.storage.streams.IBuffer?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothLEAdvertisementDataSection_8(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            checkHresult(abiIBluetoothLEAdvertisementDataSection_9(ptr, q0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7213314u, 0x3a43u, 0x40f9u, 0xb6f092bfefc34ae3uL)
    }
}

private fun newBluetoothLEAdvertisementDataSection0(dataType: UByte, data: Inspectable?): COpaquePointer = memScoped {
    val q1 = data?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIBluetoothLEAdvertisementDataSectionFactory_6(factory("Windows.Devices.Bluetooth.Advertisement.BluetoothLEAdvertisementDataSection", guidOf(0xe7a40942u, 0xa845u, 0x4045u, 0xbf7e3e9971db8a6buL)), dataType, q1, out.ptr))
    out.value!!
}

private fun abiIBluetoothLEAdvertisementDataTypesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementDataTypesStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementDataTypesStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementDataTypesStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementDataTypesStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementDataTypesStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementDataTypesStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementDataTypesStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementDataTypesStatics_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementDataTypesStatics_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementDataTypesStatics_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementDataTypesStatics_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementDataTypesStatics_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementDataTypesStatics_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementDataTypesStatics_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementDataTypesStatics_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementDataTypesStatics_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementDataTypesStatics_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementDataTypesStatics_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementDataTypesStatics_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementDataTypesStatics_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementDataTypesStatics_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BluetoothLEAdvertisementDataTypes(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val flags: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIBluetoothLEAdvertisementDataTypesStatics_6(factory("Windows.Devices.Bluetooth.Advertisement.BluetoothLEAdvertisementDataTypes", guidOf(0x3bb6472fu, 0x606u, 0x434bu, 0xa76e74159f0684d3uL)), out.ptr))
            out.value
        }
    
        val incompleteService16BitUuids: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIBluetoothLEAdvertisementDataTypesStatics_7(factory("Windows.Devices.Bluetooth.Advertisement.BluetoothLEAdvertisementDataTypes", guidOf(0x3bb6472fu, 0x606u, 0x434bu, 0xa76e74159f0684d3uL)), out.ptr))
            out.value
        }
    
        val completeService16BitUuids: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIBluetoothLEAdvertisementDataTypesStatics_8(factory("Windows.Devices.Bluetooth.Advertisement.BluetoothLEAdvertisementDataTypes", guidOf(0x3bb6472fu, 0x606u, 0x434bu, 0xa76e74159f0684d3uL)), out.ptr))
            out.value
        }
    
        val incompleteService32BitUuids: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIBluetoothLEAdvertisementDataTypesStatics_9(factory("Windows.Devices.Bluetooth.Advertisement.BluetoothLEAdvertisementDataTypes", guidOf(0x3bb6472fu, 0x606u, 0x434bu, 0xa76e74159f0684d3uL)), out.ptr))
            out.value
        }
    
        val completeService32BitUuids: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIBluetoothLEAdvertisementDataTypesStatics_10(factory("Windows.Devices.Bluetooth.Advertisement.BluetoothLEAdvertisementDataTypes", guidOf(0x3bb6472fu, 0x606u, 0x434bu, 0xa76e74159f0684d3uL)), out.ptr))
            out.value
        }
    
        val incompleteService128BitUuids: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIBluetoothLEAdvertisementDataTypesStatics_11(factory("Windows.Devices.Bluetooth.Advertisement.BluetoothLEAdvertisementDataTypes", guidOf(0x3bb6472fu, 0x606u, 0x434bu, 0xa76e74159f0684d3uL)), out.ptr))
            out.value
        }
    
        val completeService128BitUuids: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIBluetoothLEAdvertisementDataTypesStatics_12(factory("Windows.Devices.Bluetooth.Advertisement.BluetoothLEAdvertisementDataTypes", guidOf(0x3bb6472fu, 0x606u, 0x434bu, 0xa76e74159f0684d3uL)), out.ptr))
            out.value
        }
    
        val shortenedLocalName: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIBluetoothLEAdvertisementDataTypesStatics_13(factory("Windows.Devices.Bluetooth.Advertisement.BluetoothLEAdvertisementDataTypes", guidOf(0x3bb6472fu, 0x606u, 0x434bu, 0xa76e74159f0684d3uL)), out.ptr))
            out.value
        }
    
        val completeLocalName: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIBluetoothLEAdvertisementDataTypesStatics_14(factory("Windows.Devices.Bluetooth.Advertisement.BluetoothLEAdvertisementDataTypes", guidOf(0x3bb6472fu, 0x606u, 0x434bu, 0xa76e74159f0684d3uL)), out.ptr))
            out.value
        }
    
        val txPowerLevel: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIBluetoothLEAdvertisementDataTypesStatics_15(factory("Windows.Devices.Bluetooth.Advertisement.BluetoothLEAdvertisementDataTypes", guidOf(0x3bb6472fu, 0x606u, 0x434bu, 0xa76e74159f0684d3uL)), out.ptr))
            out.value
        }
    
        val peripheralConnectionIntervalRange: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIBluetoothLEAdvertisementDataTypesStatics_16(factory("Windows.Devices.Bluetooth.Advertisement.BluetoothLEAdvertisementDataTypes", guidOf(0x3bb6472fu, 0x606u, 0x434bu, 0xa76e74159f0684d3uL)), out.ptr))
            out.value
        }
    
        val serviceSolicitation16BitUuids: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIBluetoothLEAdvertisementDataTypesStatics_17(factory("Windows.Devices.Bluetooth.Advertisement.BluetoothLEAdvertisementDataTypes", guidOf(0x3bb6472fu, 0x606u, 0x434bu, 0xa76e74159f0684d3uL)), out.ptr))
            out.value
        }
    
        val serviceSolicitation32BitUuids: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIBluetoothLEAdvertisementDataTypesStatics_18(factory("Windows.Devices.Bluetooth.Advertisement.BluetoothLEAdvertisementDataTypes", guidOf(0x3bb6472fu, 0x606u, 0x434bu, 0xa76e74159f0684d3uL)), out.ptr))
            out.value
        }
    
        val serviceSolicitation128BitUuids: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIBluetoothLEAdvertisementDataTypesStatics_19(factory("Windows.Devices.Bluetooth.Advertisement.BluetoothLEAdvertisementDataTypes", guidOf(0x3bb6472fu, 0x606u, 0x434bu, 0xa76e74159f0684d3uL)), out.ptr))
            out.value
        }
    
        val serviceData16BitUuids: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIBluetoothLEAdvertisementDataTypesStatics_20(factory("Windows.Devices.Bluetooth.Advertisement.BluetoothLEAdvertisementDataTypes", guidOf(0x3bb6472fu, 0x606u, 0x434bu, 0xa76e74159f0684d3uL)), out.ptr))
            out.value
        }
    
        val serviceData32BitUuids: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIBluetoothLEAdvertisementDataTypesStatics_21(factory("Windows.Devices.Bluetooth.Advertisement.BluetoothLEAdvertisementDataTypes", guidOf(0x3bb6472fu, 0x606u, 0x434bu, 0xa76e74159f0684d3uL)), out.ptr))
            out.value
        }
    
        val serviceData128BitUuids: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIBluetoothLEAdvertisementDataTypesStatics_22(factory("Windows.Devices.Bluetooth.Advertisement.BluetoothLEAdvertisementDataTypes", guidOf(0x3bb6472fu, 0x606u, 0x434bu, 0xa76e74159f0684d3uL)), out.ptr))
            out.value
        }
    
        val publicTargetAddress: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIBluetoothLEAdvertisementDataTypesStatics_23(factory("Windows.Devices.Bluetooth.Advertisement.BluetoothLEAdvertisementDataTypes", guidOf(0x3bb6472fu, 0x606u, 0x434bu, 0xa76e74159f0684d3uL)), out.ptr))
            out.value
        }
    
        val randomTargetAddress: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIBluetoothLEAdvertisementDataTypesStatics_24(factory("Windows.Devices.Bluetooth.Advertisement.BluetoothLEAdvertisementDataTypes", guidOf(0x3bb6472fu, 0x606u, 0x434bu, 0xa76e74159f0684d3uL)), out.ptr))
            out.value
        }
    
        val appearance: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIBluetoothLEAdvertisementDataTypesStatics_25(factory("Windows.Devices.Bluetooth.Advertisement.BluetoothLEAdvertisementDataTypes", guidOf(0x3bb6472fu, 0x606u, 0x434bu, 0xa76e74159f0684d3uL)), out.ptr))
            out.value
        }
    
        val advertisingInterval: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIBluetoothLEAdvertisementDataTypesStatics_26(factory("Windows.Devices.Bluetooth.Advertisement.BluetoothLEAdvertisementDataTypes", guidOf(0x3bb6472fu, 0x606u, 0x434bu, 0xa76e74159f0684d3uL)), out.ptr))
            out.value
        }
    
        val manufacturerSpecificData: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIBluetoothLEAdvertisementDataTypesStatics_27(factory("Windows.Devices.Bluetooth.Advertisement.BluetoothLEAdvertisementDataTypes", guidOf(0x3bb6472fu, 0x606u, 0x434bu, 0xa76e74159f0684d3uL)), out.ptr))
            out.value
        }
    
    }
}

private fun abiIBluetoothLEAdvertisementFilter_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementFilter_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_BluetoothLEAdvertisementBytePattern: CValue<GUID> get() = guidOf(0x8dd461b7u, 0x9775u, 0x5e82u, 0xa0a66627abd0d010uL)

val IID_IVectorView_BluetoothLEAdvertisementBytePattern: CValue<GUID> get() = guidOf(0xa7d9983au, 0xa11fu, 0x572eu, 0x89fb683ea429bcbcuL)

class IVectorView_BluetoothLEAdvertisementBytePattern(ptr: COpaquePointer) : ComVector<windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementBytePattern?>(ptr) {
    override operator fun get(index: UInt): windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementBytePattern? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_5068(ptr, index, out.ptr))
        out.value?.let { windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementBytePattern(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_5061(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa7d9983au, 0xa11fu, 0x572eu, 0x89fb683ea429bcbcuL)
    }
}

class IVector_BluetoothLEAdvertisementBytePattern(ptr: COpaquePointer) : ComVector<windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementBytePattern?>(ptr) {
    override operator fun get(index: UInt): windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementBytePattern? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_5067(ptr, index, out.ptr))
        out.value?.let { windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementBytePattern(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_5060(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.devices.bluetooth.advertisement.IVectorView_BluetoothLEAdvertisementBytePattern? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_5062(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.advertisement.IVectorView_BluetoothLEAdvertisementBytePattern(it) }
    }
    operator fun set(index: UInt, value0: windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementBytePattern?): Unit = memScoped {
        checkHresult(abiIVector_1_10_5069(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementBytePattern?): Unit = memScoped {
        checkHresult(abiIVector_1_11_5070(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_5063(ptr, index))
        Unit
    }
    fun append(value0: windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementBytePattern?): Unit = memScoped {
        checkHresult(abiIVector_1_13_5071(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_5064(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_5065(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8dd461b7u, 0x9775u, 0x5e82u, 0xa0a66627abd0d010uL)
    }
}

private fun abiIBluetoothLEAdvertisementFilter_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BluetoothLEAdvertisementFilter(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.Bluetooth.Advertisement.BluetoothLEAdvertisementFilter"))
    var advertisement: windows.devices.bluetooth.advertisement.BluetoothLEAdvertisement?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothLEAdvertisementFilter_6(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.advertisement.BluetoothLEAdvertisement(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIBluetoothLEAdvertisementFilter_7(ptr, value?.ptr))
        }
    val bytePatterns: windows.devices.bluetooth.advertisement.IVector_BluetoothLEAdvertisementBytePattern? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothLEAdvertisementFilter_8(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.advertisement.IVector_BluetoothLEAdvertisementBytePattern(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x131eb0d3u, 0xd04eu, 0x47b1u, 0x837e49405bf6f80fuL)
    }
}

object BluetoothLEAdvertisementFlags {
    const val None: Int = 0
    const val LimitedDiscoverableMode: Int = 1
    const val GeneralDiscoverableMode: Int = 2
    const val ClassicNotSupported: Int = 4
    const val DualModeControllerCapable: Int = 8
    const val DualModeHostCapable: Int = 16
}

object BluetoothLEAdvertisementPhyType {
    const val Unspecified: Int = 0
    const val Uncoded1MPhy: Int = 1
    const val Uncoded2MPhy: Int = 2
    const val CodedPhy: Int = 3
}

private fun abiIBluetoothLEAdvertisementPublisher_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementPublisher_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementPublisher_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIBluetoothLEAdvertisementPublisher_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IReference_Int16: CValue<GUID> get() = guidOf(0x6ec9e41bu, 0x6709u, 0x5647u, 0x9918a1270110fc4euL)

class IReference_Int16(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Short get() = memScoped {
        val out = alloc<ShortVar>()
        checkHresult(abiIReference_1_6_5055(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6ec9e41bu, 0x6709u, 0x5647u, 0x9918a1270110fc4euL)
    }
}

private fun abiIBluetoothLEAdvertisementPublisher2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementPublisher2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementPublisher2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementPublisher2_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBluetoothLEAdvertisementPublisher2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementPublisher2_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBluetoothLEAdvertisementPublisher2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementPublisher2_13(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBluetoothLEAdvertisementPublisher3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementPublisher3_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIBluetoothLEAdvertisementPublisher3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementPublisher3_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIBluetoothLEAdvertisementPublisherFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class BluetoothLEAdvertisementPublisher(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.Bluetooth.Advertisement.BluetoothLEAdvertisementPublisher"))
    constructor(advertisement: windows.devices.bluetooth.advertisement.BluetoothLEAdvertisement?) : this(newBluetoothLEAdvertisementPublisher0(advertisement))
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBluetoothLEAdvertisementPublisher_6(ptr, out.ptr))
        out.value
    }
    val advertisement: windows.devices.bluetooth.advertisement.BluetoothLEAdvertisement? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothLEAdvertisementPublisher_7(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.advertisement.BluetoothLEAdvertisement(it) }
    }
    fun start(): Unit = memScoped {
        checkHresult(abiIBluetoothLEAdvertisementPublisher_8(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIBluetoothLEAdvertisementPublisher_9(ptr))
        Unit
    }
    fun onStatusChanged(handler: (windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementPublisher?, windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementPublisherStatusChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0xc2ffa4f1u, 0x5893u, 0x54a8u, 0xbd94aa1198b05d07uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementPublisher(it) }
            val p1 = lent(a1) { windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementPublisherStatusChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    var preferredTransmitPowerLevelInDBm: windows.devices.bluetooth.advertisement.IReference_Int16?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothLEAdvertisementPublisher2_6(query(this@BluetoothLEAdvertisementPublisher.ptr, guidOf(0xfbdb545eu, 0x56f1u, 0x510fu, 0xa434217fbd9e7bd2uL)), out.ptr))
        out.value?.let { windows.devices.bluetooth.advertisement.IReference_Int16(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x6ec9e41bu, 0x6709u, 0x5647u, 0x9918a1270110fc4euL)) }
            checkHresult(abiIBluetoothLEAdvertisementPublisher2_7(query(this@BluetoothLEAdvertisementPublisher.ptr, guidOf(0xfbdb545eu, 0x56f1u, 0x510fu, 0xa434217fbd9e7bd2uL)), q0))
        }
    var useExtendedAdvertisement: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBluetoothLEAdvertisementPublisher2_8(query(this@BluetoothLEAdvertisementPublisher.ptr, guidOf(0xfbdb545eu, 0x56f1u, 0x510fu, 0xa434217fbd9e7bd2uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIBluetoothLEAdvertisementPublisher2_9(query(this@BluetoothLEAdvertisementPublisher.ptr, guidOf(0xfbdb545eu, 0x56f1u, 0x510fu, 0xa434217fbd9e7bd2uL)), (if (value) 1 else 0).toUByte()))
        }
    var isAnonymous: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBluetoothLEAdvertisementPublisher2_10(query(this@BluetoothLEAdvertisementPublisher.ptr, guidOf(0xfbdb545eu, 0x56f1u, 0x510fu, 0xa434217fbd9e7bd2uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIBluetoothLEAdvertisementPublisher2_11(query(this@BluetoothLEAdvertisementPublisher.ptr, guidOf(0xfbdb545eu, 0x56f1u, 0x510fu, 0xa434217fbd9e7bd2uL)), (if (value) 1 else 0).toUByte()))
        }
    var includeTransmitPowerLevel: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBluetoothLEAdvertisementPublisher2_12(query(this@BluetoothLEAdvertisementPublisher.ptr, guidOf(0xfbdb545eu, 0x56f1u, 0x510fu, 0xa434217fbd9e7bd2uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIBluetoothLEAdvertisementPublisher2_13(query(this@BluetoothLEAdvertisementPublisher.ptr, guidOf(0xfbdb545eu, 0x56f1u, 0x510fu, 0xa434217fbd9e7bd2uL)), (if (value) 1 else 0).toUByte()))
        }
    var primaryPhy: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBluetoothLEAdvertisementPublisher3_6(query(this@BluetoothLEAdvertisementPublisher.ptr, guidOf(0x1cff3902u, 0x61ecu, 0x5776u, 0xab869b41f94b1e66uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBluetoothLEAdvertisementPublisher3_7(query(this@BluetoothLEAdvertisementPublisher.ptr, guidOf(0x1cff3902u, 0x61ecu, 0x5776u, 0xab869b41f94b1e66uL)), value))
        }
    var secondaryPhy: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBluetoothLEAdvertisementPublisher3_8(query(this@BluetoothLEAdvertisementPublisher.ptr, guidOf(0x1cff3902u, 0x61ecu, 0x5776u, 0xab869b41f94b1e66uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBluetoothLEAdvertisementPublisher3_9(query(this@BluetoothLEAdvertisementPublisher.ptr, guidOf(0x1cff3902u, 0x61ecu, 0x5776u, 0xab869b41f94b1e66uL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcde820f9u, 0xd9fau, 0x43d6u, 0xa264ddd8b7da8b78uL)
    }
}

private fun newBluetoothLEAdvertisementPublisher0(advertisement: windows.devices.bluetooth.advertisement.BluetoothLEAdvertisement?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIBluetoothLEAdvertisementPublisherFactory_6(factory("Windows.Devices.Bluetooth.Advertisement.BluetoothLEAdvertisementPublisher", guidOf(0x5c5f065eu, 0xb863u, 0x4981u, 0xa1af1c544d8b0c0duL)), advertisement?.ptr, out.ptr))
    out.value!!
}

object BluetoothLEAdvertisementPublisherStatus {
    const val Created: Int = 0
    const val Waiting: Int = 1
    const val Started: Int = 2
    const val Stopping: Int = 3
    const val Stopped: Int = 4
    const val Aborted: Int = 5
}

private fun abiIBluetoothLEAdvertisementPublisherStatusChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementPublisherStatusChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementPublisherStatusChangedEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BluetoothLEAdvertisementPublisherStatusChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBluetoothLEAdvertisementPublisherStatusChangedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val error: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBluetoothLEAdvertisementPublisherStatusChangedEventArgs_7(ptr, out.ptr))
        out.value
    }
    val selectedTransmitPowerLevelInDBm: windows.devices.bluetooth.advertisement.IReference_Int16? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothLEAdvertisementPublisherStatusChangedEventArgs2_6(query(this@BluetoothLEAdvertisementPublisherStatusChangedEventArgs.ptr, guidOf(0x8f62790eu, 0xdc88u, 0x5c8bu, 0xb34e10b321850f88uL)), out.ptr))
        out.value?.let { windows.devices.bluetooth.advertisement.IReference_Int16(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9c2bd9fu, 0x2dffu, 0x4b23u, 0x86ee0d14fb94aeaeuL)
    }
}

private fun abiIBluetoothLEAdvertisementReceivedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementReceivedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementReceivedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementReceivedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementReceivedEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementReceivedEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementReceivedEventArgs2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementReceivedEventArgs2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementReceivedEventArgs2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementReceivedEventArgs2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementReceivedEventArgs2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementReceivedEventArgs2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementReceivedEventArgs3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementReceivedEventArgs3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BluetoothLEAdvertisementReceivedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val rawSignalStrengthInDBm: Short get() = memScoped {
        val out = alloc<ShortVar>()
        checkHresult(abiIBluetoothLEAdvertisementReceivedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val bluetoothAddress: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIBluetoothLEAdvertisementReceivedEventArgs_7(ptr, out.ptr))
        out.value
    }
    val advertisementType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBluetoothLEAdvertisementReceivedEventArgs_8(ptr, out.ptr))
        out.value
    }
    val timestamp: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIBluetoothLEAdvertisementReceivedEventArgs_9(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val advertisement: windows.devices.bluetooth.advertisement.BluetoothLEAdvertisement? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothLEAdvertisementReceivedEventArgs_10(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.advertisement.BluetoothLEAdvertisement(it) }
    }
    val bluetoothAddressType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBluetoothLEAdvertisementReceivedEventArgs2_6(query(this@BluetoothLEAdvertisementReceivedEventArgs.ptr, guidOf(0x12d9c87bu, 0x399u, 0x5f0eu, 0xa34853b02b6b162euL)), out.ptr))
        out.value
    }
    val transmitPowerLevelInDBm: windows.devices.bluetooth.advertisement.IReference_Int16? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothLEAdvertisementReceivedEventArgs2_7(query(this@BluetoothLEAdvertisementReceivedEventArgs.ptr, guidOf(0x12d9c87bu, 0x399u, 0x5f0eu, 0xa34853b02b6b162euL)), out.ptr))
        out.value?.let { windows.devices.bluetooth.advertisement.IReference_Int16(it) }
    }
    val isAnonymous: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBluetoothLEAdvertisementReceivedEventArgs2_8(query(this@BluetoothLEAdvertisementReceivedEventArgs.ptr, guidOf(0x12d9c87bu, 0x399u, 0x5f0eu, 0xa34853b02b6b162euL)), out.ptr))
        out.value.toInt() != 0
    }
    val isConnectable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBluetoothLEAdvertisementReceivedEventArgs2_9(query(this@BluetoothLEAdvertisementReceivedEventArgs.ptr, guidOf(0x12d9c87bu, 0x399u, 0x5f0eu, 0xa34853b02b6b162euL)), out.ptr))
        out.value.toInt() != 0
    }
    val isScannable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBluetoothLEAdvertisementReceivedEventArgs2_10(query(this@BluetoothLEAdvertisementReceivedEventArgs.ptr, guidOf(0x12d9c87bu, 0x399u, 0x5f0eu, 0xa34853b02b6b162euL)), out.ptr))
        out.value.toInt() != 0
    }
    val isDirected: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBluetoothLEAdvertisementReceivedEventArgs2_11(query(this@BluetoothLEAdvertisementReceivedEventArgs.ptr, guidOf(0x12d9c87bu, 0x399u, 0x5f0eu, 0xa34853b02b6b162euL)), out.ptr))
        out.value.toInt() != 0
    }
    val isScanResponse: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBluetoothLEAdvertisementReceivedEventArgs2_12(query(this@BluetoothLEAdvertisementReceivedEventArgs.ptr, guidOf(0x12d9c87bu, 0x399u, 0x5f0eu, 0xa34853b02b6b162euL)), out.ptr))
        out.value.toInt() != 0
    }
    val primaryPhy: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBluetoothLEAdvertisementReceivedEventArgs3_6(query(this@BluetoothLEAdvertisementReceivedEventArgs.ptr, guidOf(0x8d204b54u, 0xff86u, 0x5d84u, 0xa25a137dccd96f7auL)), out.ptr))
        out.value
    }
    val secondaryPhy: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBluetoothLEAdvertisementReceivedEventArgs3_7(query(this@BluetoothLEAdvertisementReceivedEventArgs.ptr, guidOf(0x8d204b54u, 0xff86u, 0x5d84u, 0xa25a137dccd96f7auL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27987ddfu, 0xe596u, 0x41beu, 0x8d439e6731d4a913uL)
    }
}

private fun abiIBluetoothLEAdvertisementScanParameters_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementScanParameters_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementScanParametersStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementScanParametersStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BluetoothLEAdvertisementScanParameters(ptr: COpaquePointer) : Inspectable(ptr) {
    val scanWindow: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIBluetoothLEAdvertisementScanParameters_6(ptr, out.ptr))
        out.value
    }
    val scanInterval: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIBluetoothLEAdvertisementScanParameters_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x94f91413u, 0x63d9u, 0x53bdu, 0xaf4ce6b1a6514595uL)
        fun coexistenceOptimized(): windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementScanParameters? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBluetoothLEAdvertisementScanParametersStatics_6(factory("Windows.Devices.Bluetooth.Advertisement.BluetoothLEAdvertisementScanParameters", guidOf(0x548e39cdu, 0x3c9eu, 0x5f8du, 0xb5e1adebed5c357cuL)), out.ptr))
            out.value?.let { windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementScanParameters(it) }
        }
    
        fun lowLatency(): windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementScanParameters? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBluetoothLEAdvertisementScanParametersStatics_7(factory("Windows.Devices.Bluetooth.Advertisement.BluetoothLEAdvertisementScanParameters", guidOf(0x548e39cdu, 0x3c9eu, 0x5f8du, 0xb5e1adebed5c357cuL)), out.ptr))
            out.value?.let { windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementScanParameters(it) }
        }
    
    }
}

object BluetoothLEAdvertisementType {
    const val ConnectableUndirected: Int = 0
    const val ConnectableDirected: Int = 1
    const val ScannableUndirected: Int = 2
    const val NonConnectableUndirected: Int = 3
    const val ScanResponse: Int = 4
    const val Extended: Int = 5
}

private fun abiIBluetoothLEAdvertisementWatcher_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementWatcher_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementWatcher_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementWatcher_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementWatcher_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementWatcher_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementWatcher_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIBluetoothLEAdvertisementWatcher_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementWatcher_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementWatcher_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementWatcher_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementWatcher_17(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIBluetoothLEAdvertisementWatcher_18(self: COpaquePointer?): Int = method(self, 18).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIBluetoothLEAdvertisementWatcher2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementWatcher2_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBluetoothLEAdvertisementWatcher3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementWatcher3_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBluetoothLEAdvertisementWatcher3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementWatcher3_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBluetoothLEAdvertisementWatcher3_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementWatcher3_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementWatcher3_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEAdvertisementWatcher3_13(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBluetoothLEAdvertisementWatcherFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class BluetoothLEAdvertisementWatcher(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.Bluetooth.Advertisement.BluetoothLEAdvertisementWatcher"))
    constructor(advertisementFilter: windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementFilter?) : this(newBluetoothLEAdvertisementWatcher0(advertisementFilter))
    val minSamplingInterval: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIBluetoothLEAdvertisementWatcher_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val maxSamplingInterval: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIBluetoothLEAdvertisementWatcher_7(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val minOutOfRangeTimeout: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIBluetoothLEAdvertisementWatcher_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val maxOutOfRangeTimeout: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIBluetoothLEAdvertisementWatcher_9(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBluetoothLEAdvertisementWatcher_10(ptr, out.ptr))
        out.value
    }
    var scanningMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBluetoothLEAdvertisementWatcher_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBluetoothLEAdvertisementWatcher_12(ptr, value))
        }
    var signalStrengthFilter: windows.devices.bluetooth.BluetoothSignalStrengthFilter?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothLEAdvertisementWatcher_13(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.BluetoothSignalStrengthFilter(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIBluetoothLEAdvertisementWatcher_14(ptr, value?.ptr))
        }
    var advertisementFilter: windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementFilter?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothLEAdvertisementWatcher_15(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementFilter(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIBluetoothLEAdvertisementWatcher_16(ptr, value?.ptr))
        }
    fun start(): Unit = memScoped {
        checkHresult(abiIBluetoothLEAdvertisementWatcher_17(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIBluetoothLEAdvertisementWatcher_18(ptr))
        Unit
    }
    fun onReceived(handler: (windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementWatcher?, windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementReceivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 19, 20, delegate2(guidOf(0x90eb4ecau, 0xd465u, 0x5ea0u, 0xa61c033c8c5ecef2uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementWatcher(it) }
            val p1 = lent(a1) { windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementReceivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onStopped(handler: (windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementWatcher?, windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementWatcherStoppedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 21, 22, delegate2(guidOf(0x9936a4dbu, 0xdc99u, 0x55c3u, 0x9e9bbf4854bd9eabuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementWatcher(it) }
            val p1 = lent(a1) { windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementWatcherStoppedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    var allowExtendedAdvertisements: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBluetoothLEAdvertisementWatcher2_6(query(this@BluetoothLEAdvertisementWatcher.ptr, guidOf(0x1bf26bcu, 0xb164u, 0x5805u, 0x90a3e8a7997ff225uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIBluetoothLEAdvertisementWatcher2_7(query(this@BluetoothLEAdvertisementWatcher.ptr, guidOf(0x1bf26bcu, 0xb164u, 0x5805u, 0x90a3e8a7997ff225uL)), (if (value) 1 else 0).toUByte()))
        }
    var useUncoded1MPhy: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBluetoothLEAdvertisementWatcher3_6(query(this@BluetoothLEAdvertisementWatcher.ptr, guidOf(0x14d980beu, 0x4002u, 0x5dbeu, 0x8519ffca6ca389f0uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIBluetoothLEAdvertisementWatcher3_7(query(this@BluetoothLEAdvertisementWatcher.ptr, guidOf(0x14d980beu, 0x4002u, 0x5dbeu, 0x8519ffca6ca389f0uL)), (if (value) 1 else 0).toUByte()))
        }
    var useCodedPhy: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBluetoothLEAdvertisementWatcher3_8(query(this@BluetoothLEAdvertisementWatcher.ptr, guidOf(0x14d980beu, 0x4002u, 0x5dbeu, 0x8519ffca6ca389f0uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIBluetoothLEAdvertisementWatcher3_9(query(this@BluetoothLEAdvertisementWatcher.ptr, guidOf(0x14d980beu, 0x4002u, 0x5dbeu, 0x8519ffca6ca389f0uL)), (if (value) 1 else 0).toUByte()))
        }
    var scanParameters: windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementScanParameters?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothLEAdvertisementWatcher3_10(query(this@BluetoothLEAdvertisementWatcher.ptr, guidOf(0x14d980beu, 0x4002u, 0x5dbeu, 0x8519ffca6ca389f0uL)), out.ptr))
        out.value?.let { windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementScanParameters(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIBluetoothLEAdvertisementWatcher3_11(query(this@BluetoothLEAdvertisementWatcher.ptr, guidOf(0x14d980beu, 0x4002u, 0x5dbeu, 0x8519ffca6ca389f0uL)), value?.ptr))
        }
    var useHardwareFilter: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBluetoothLEAdvertisementWatcher3_12(query(this@BluetoothLEAdvertisementWatcher.ptr, guidOf(0x14d980beu, 0x4002u, 0x5dbeu, 0x8519ffca6ca389f0uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIBluetoothLEAdvertisementWatcher3_13(query(this@BluetoothLEAdvertisementWatcher.ptr, guidOf(0x14d980beu, 0x4002u, 0x5dbeu, 0x8519ffca6ca389f0uL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa6ac336fu, 0xf3d3u, 0x4297u, 0x8d6cc81ea6623f40uL)
    }
}

private fun newBluetoothLEAdvertisementWatcher0(advertisementFilter: windows.devices.bluetooth.advertisement.BluetoothLEAdvertisementFilter?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIBluetoothLEAdvertisementWatcherFactory_6(factory("Windows.Devices.Bluetooth.Advertisement.BluetoothLEAdvertisementWatcher", guidOf(0x9aaf2d56u, 0x39acu, 0x453eu, 0xb32a85c657e017f1uL)), advertisementFilter?.ptr, out.ptr))
    out.value!!
}

object BluetoothLEAdvertisementWatcherStatus {
    const val Created: Int = 0
    const val Started: Int = 1
    const val Stopping: Int = 2
    const val Stopped: Int = 3
    const val Aborted: Int = 4
}

private fun abiIBluetoothLEAdvertisementWatcherStoppedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BluetoothLEAdvertisementWatcherStoppedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val error: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBluetoothLEAdvertisementWatcherStoppedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdd40f84du, 0xe7b9u, 0x43e3u, 0x9c040685d085fd8cuL)
    }
}

private fun abiIBluetoothLEManufacturerData_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEManufacturerData_7(self: COpaquePointer?, a0: UShort): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBluetoothLEManufacturerData_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEManufacturerData_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBluetoothLEManufacturerDataFactory_6(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

class BluetoothLEManufacturerData(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(companyId: UShort, data: Inspectable?) : this(newBluetoothLEManufacturerData0(companyId, data))
    constructor() : this(activate("Windows.Devices.Bluetooth.Advertisement.BluetoothLEManufacturerData"))
    var companyId: UShort
        get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIBluetoothLEManufacturerData_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBluetoothLEManufacturerData_7(ptr, value))
        }
    var data: windows.storage.streams.IBuffer?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBluetoothLEManufacturerData_8(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            checkHresult(abiIBluetoothLEManufacturerData_9(ptr, q0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x912dba18u, 0x6963u, 0x4533u, 0xb0614694dafb34e5uL)
    }
}

private fun newBluetoothLEManufacturerData0(companyId: UShort, data: Inspectable?): COpaquePointer = memScoped {
    val q1 = data?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIBluetoothLEManufacturerDataFactory_6(factory("Windows.Devices.Bluetooth.Advertisement.BluetoothLEManufacturerData", guidOf(0xc09b39f8u, 0x319au, 0x441eu, 0x8de566a81e877a6cuL)), companyId, q1, out.ptr))
    out.value!!
}

object BluetoothLEScanningMode {
    const val Passive: Int = 0
    const val Active: Int = 1
    const val None: Int = 2
}

