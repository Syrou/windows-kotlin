@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.enumeration

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIDeviceAccessChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccessChangedEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccessChangedEventArgs3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DeviceAccessChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDeviceAccessChangedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeviceAccessChangedEventArgs2_6(query(this@DeviceAccessChangedEventArgs.ptr, guidOf(0x82523262u, 0x934bu, 0x4b30u, 0xa178adc39f2f2be3uL)), out.ptr))
        takeHstring(out.value)
    }
    val userPromptRequired: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDeviceAccessChangedEventArgs3_6(query(this@DeviceAccessChangedEventArgs.ptr, guidOf(0x7580a878u, 0x7fd9u, 0x5cd7u, 0x85603c644b9b10dbuL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdeda0bccu, 0x4f9du, 0x4f58u, 0x9dbaa9bc800408d5uL)
    }
}

private fun abiIDeviceAccessInformation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccessInformation2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceAccessInformationStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDeviceAccessInformationStatics_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class DeviceAccessInformation(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onAccessChanged(handler: (windows.devices.enumeration.DeviceAccessInformation?, windows.devices.enumeration.DeviceAccessChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x4c71d028u, 0xb793u, 0x5bceu, 0xae59fa77f45a40d8uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.enumeration.DeviceAccessInformation(it) }
            val p1 = lent(a1) { windows.devices.enumeration.DeviceAccessChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val currentStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDeviceAccessInformation_8(ptr, out.ptr))
        out.value
    }
    val userPromptRequired: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDeviceAccessInformation2_6(query(this@DeviceAccessInformation.ptr, guidOf(0xe2b9dff6u, 0xe88fu, 0x5d0au, 0x9c1ed788808df47buL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbaa9a73u, 0x6de5u, 0x4915u, 0x8ddd9a0554a6f545uL)
        fun createFromId(deviceId: String): windows.devices.enumeration.DeviceAccessInformation? = memScoped {
            val h0 = hstringOf(deviceId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDeviceAccessInformationStatics_6(factory("Windows.Devices.Enumeration.DeviceAccessInformation", guidOf(0x574bd3d3u, 0x5f30u, 0x45cdu, 0x8a94724fe5973084uL)), h0, out.ptr))
            out.value?.let { windows.devices.enumeration.DeviceAccessInformation(it) }
        }
    
        fun createFromDeviceClass(deviceClass: Int): windows.devices.enumeration.DeviceAccessInformation? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDeviceAccessInformationStatics_8(factory("Windows.Devices.Enumeration.DeviceAccessInformation", guidOf(0x574bd3d3u, 0x5f30u, 0x45cdu, 0x8a94724fe5973084uL)), deviceClass, out.ptr))
            out.value?.let { windows.devices.enumeration.DeviceAccessInformation(it) }
        }
    
    }
}

object DeviceAccessStatus {
    const val Unspecified: Int = 0
    const val Allowed: Int = 1
    const val DeniedByUser: Int = 2
    const val DeniedBySystem: Int = 3
}

object DeviceClass {
    const val All: Int = 0
    const val AudioCapture: Int = 1
    const val AudioRender: Int = 2
    const val PortableStorageDevice: Int = 3
    const val VideoCapture: Int = 4
    const val ImageScanner: Int = 5
    const val Location: Int = 6
}

private fun abiIDeviceConnectionChangeTriggerDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DeviceConnectionChangeTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeviceConnectionChangeTriggerDetails_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb8578c0cu, 0xbbc1u, 0x484bu, 0xbffa7b31dcc200b2uL)
    }
}

private fun abiIDeviceDisconnectButtonClickedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DeviceDisconnectButtonClickedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val device: windows.devices.enumeration.DeviceInformation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeviceDisconnectButtonClickedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.enumeration.DeviceInformation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8e44b56du, 0xf902u, 0x4a00u, 0xb536f37992e6a2a7uL)
    }
}

private fun abiIDeviceInformation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceInformation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceInformation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceInformation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceInformation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMapView_String_Object: CValue<GUID> get() = guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)

private fun abiIMapView_2_6_5704(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_5705(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_5706(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): Inspectable? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_5704(ptr, h0, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_5705(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_5706(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)
    }
}

private fun abiIDeviceInformation_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceInformation_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_DeviceThumbnail: CValue<GUID> get() = guidOf(0xbac083a3u, 0x3a19u, 0x5072u, 0x9d90133323a049bauL)

private fun abiIDeviceInformation_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceInformation_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceInformation2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceInformation2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_DeviceInformation: CValue<GUID> get() = guidOf(0x7faa053u, 0xeb2fu, 0x5cbau, 0xb25bd9d57be6715fuL)

private fun abiIDeviceInformationStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterable_String: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)

val IID_IIterator_String: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)

private fun abiIIterator_1_6_5714(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_5715(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_5716(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_String(ptr: COpaquePointer) : ComIterator<String>(ptr) {
    override val current: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_5714(ptr, out.ptr))
        takeHstring(out.value)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_5715(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_5716(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)
    }
}

private fun abiIIterable_1_6_5717(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_String(ptr: COpaquePointer) : ComIterable<String>(ptr) {
    override fun first(): windows.devices.enumeration.IIterator_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_5717(ptr, out.ptr))
        out.value?.let { windows.devices.enumeration.IIterator_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)
    }
}

private fun abiIDeviceInformationStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

val IID_IAsyncOperation_DeviceInformationCollection: CValue<GUID> get() = guidOf(0x45180254u, 0x82eu, 0x5274u, 0xb2e7ac0517f44d07uL)

private fun abiIDeviceInformationStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceInformationStatics_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIDeviceInformationStatics_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDeviceInformationStatics_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDeviceInformationStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceInformationStatics_13(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIDeviceInformationStatics_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDeviceInformationStatics_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDeviceInformationStatics3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), address(a4))

private fun abiIDeviceInformationStatics3_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), address(a4))

private fun abiIDeviceInformationStatics3_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), address(a4))

private fun abiIDeviceInformationStatics2_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIDeviceInformationStatics2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiIDeviceInformationStatics2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiIDeviceInformationStatics2_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

class DeviceInformation(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeviceInformation_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeviceInformation_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val isEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDeviceInformation_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isDefault: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDeviceInformation_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val enclosureLocation: windows.devices.enumeration.EnclosureLocation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeviceInformation_10(ptr, out.ptr))
        out.value?.let { windows.devices.enumeration.EnclosureLocation(it) }
    }
    val properties: windows.devices.enumeration.IMapView_String_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeviceInformation_11(ptr, out.ptr))
        out.value?.let { windows.devices.enumeration.IMapView_String_Object(it) }
    }
    fun update(updateInfo: windows.devices.enumeration.DeviceInformationUpdate?): Unit = memScoped {
        checkHresult(abiIDeviceInformation_12(ptr, updateInfo?.ptr))
        Unit
    }
    suspend fun getThumbnailAsync(): windows.devices.enumeration.DeviceThumbnail? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDeviceInformation_13(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x86d455b2u, 0xd795u, 0x554cu, 0x9c31bf6539349c19uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.enumeration.DeviceThumbnail(it) }
            }
        }
    }
    suspend fun getGlyphThumbnailAsync(): windows.devices.enumeration.DeviceThumbnail? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDeviceInformation_14(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x86d455b2u, 0xd795u, 0x554cu, 0x9c31bf6539349c19uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.enumeration.DeviceThumbnail(it) }
            }
        }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDeviceInformation2_6(query(this@DeviceInformation.ptr, guidOf(0xf156a638u, 0x7997u, 0x48d9u, 0xa10c269d46533f48uL)), out.ptr))
        out.value
    }
    val pairing: windows.devices.enumeration.DeviceInformationPairing? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeviceInformation2_7(query(this@DeviceInformation.ptr, guidOf(0xf156a638u, 0x7997u, 0x48d9u, 0xa10c269d46533f48uL)), out.ptr))
        out.value?.let { windows.devices.enumeration.DeviceInformationPairing(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaba0fb95u, 0x4398u, 0x489du, 0x8e44e6130927011fuL)
        suspend fun createFromIdAsync(deviceId: String): windows.devices.enumeration.DeviceInformation? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIDeviceInformationStatics_6(factory("Windows.Devices.Enumeration.DeviceInformation", guidOf(0xc17f100eu, 0x3a46u, 0x4a78u, 0x8013769dc9b97390uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xbb483df2u, 0x7bb6u, 0x5923u, 0xa28d8342ec30046buL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.enumeration.DeviceInformation(it) }
                }
            }
        }
    
        suspend fun createFromIdAsync(deviceId: String, additionalProperties: Inspectable?): windows.devices.enumeration.DeviceInformation? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val q1 = additionalProperties?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIDeviceInformationStatics_7(factory("Windows.Devices.Enumeration.DeviceInformation", guidOf(0xc17f100eu, 0x3a46u, 0x4a78u, 0x8013769dc9b97390uL)), h0, q1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xbb483df2u, 0x7bb6u, 0x5923u, 0xa28d8342ec30046buL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.enumeration.DeviceInformation(it) }
                }
            }
        }
    
        suspend fun findAllAsync(): windows.devices.enumeration.DeviceInformationCollection? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIDeviceInformationStatics_8(factory("Windows.Devices.Enumeration.DeviceInformation", guidOf(0xc17f100eu, 0x3a46u, 0x4a78u, 0x8013769dc9b97390uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x4a458732u, 0x527eu, 0x5c73u, 0x9a68a73da370f782uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.enumeration.DeviceInformationCollection(it) }
                }
            }
        }
    
        suspend fun findAllAsync(deviceClass: Int): windows.devices.enumeration.DeviceInformationCollection? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIDeviceInformationStatics_9(factory("Windows.Devices.Enumeration.DeviceInformation", guidOf(0xc17f100eu, 0x3a46u, 0x4a78u, 0x8013769dc9b97390uL)), deviceClass, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x4a458732u, 0x527eu, 0x5c73u, 0x9a68a73da370f782uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.enumeration.DeviceInformationCollection(it) }
                }
            }
        }
    
        suspend fun findAllAsync(aqsFilter: String): windows.devices.enumeration.DeviceInformationCollection? {
            val operation = memScoped {
                val h0 = hstringOf(aqsFilter)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIDeviceInformationStatics_10(factory("Windows.Devices.Enumeration.DeviceInformation", guidOf(0xc17f100eu, 0x3a46u, 0x4a78u, 0x8013769dc9b97390uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x4a458732u, 0x527eu, 0x5c73u, 0x9a68a73da370f782uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.enumeration.DeviceInformationCollection(it) }
                }
            }
        }
    
        suspend fun findAllAsync(aqsFilter: String, additionalProperties: Inspectable?): windows.devices.enumeration.DeviceInformationCollection? {
            val operation = memScoped {
                val h0 = hstringOf(aqsFilter)
                val q1 = additionalProperties?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIDeviceInformationStatics_11(factory("Windows.Devices.Enumeration.DeviceInformation", guidOf(0xc17f100eu, 0x3a46u, 0x4a78u, 0x8013769dc9b97390uL)), h0, q1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x4a458732u, 0x527eu, 0x5c73u, 0x9a68a73da370f782uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.enumeration.DeviceInformationCollection(it) }
                }
            }
        }
    
        fun createWatcher(): windows.devices.enumeration.DeviceWatcher? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDeviceInformationStatics_12(factory("Windows.Devices.Enumeration.DeviceInformation", guidOf(0xc17f100eu, 0x3a46u, 0x4a78u, 0x8013769dc9b97390uL)), out.ptr))
            out.value?.let { windows.devices.enumeration.DeviceWatcher(it) }
        }
    
        fun createWatcher(deviceClass: Int): windows.devices.enumeration.DeviceWatcher? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDeviceInformationStatics_13(factory("Windows.Devices.Enumeration.DeviceInformation", guidOf(0xc17f100eu, 0x3a46u, 0x4a78u, 0x8013769dc9b97390uL)), deviceClass, out.ptr))
            out.value?.let { windows.devices.enumeration.DeviceWatcher(it) }
        }
    
        fun createWatcher(aqsFilter: String): windows.devices.enumeration.DeviceWatcher? = memScoped {
            val h0 = hstringOf(aqsFilter)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDeviceInformationStatics_14(factory("Windows.Devices.Enumeration.DeviceInformation", guidOf(0xc17f100eu, 0x3a46u, 0x4a78u, 0x8013769dc9b97390uL)), h0, out.ptr))
            out.value?.let { windows.devices.enumeration.DeviceWatcher(it) }
        }
    
        fun createWatcher(aqsFilter: String, additionalProperties: Inspectable?): windows.devices.enumeration.DeviceWatcher? = memScoped {
            val h0 = hstringOf(aqsFilter)
            val q1 = additionalProperties?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDeviceInformationStatics_15(factory("Windows.Devices.Enumeration.DeviceInformation", guidOf(0xc17f100eu, 0x3a46u, 0x4a78u, 0x8013769dc9b97390uL)), h0, q1, out.ptr))
            out.value?.let { windows.devices.enumeration.DeviceWatcher(it) }
        }
    
        suspend fun createFromIdAsync(deviceId: String, additionalProperties: Inspectable?, kind: Int, settings: Inspectable?): windows.devices.enumeration.DeviceInformation? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val q1 = additionalProperties?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
                val q3 = settings?.let { query(it.ptr, guidOf(0xf7710f66u, 0x9ff3u, 0x41c8u, 0x85eb87f81148a30fuL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIDeviceInformationStatics3_6(factory("Windows.Devices.Enumeration.DeviceInformation", guidOf(0x25f06279u, 0x9364u, 0x5a6cu, 0x8a545d4a6d3d922auL)), h0, q1, kind, q3, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xbb483df2u, 0x7bb6u, 0x5923u, 0xa28d8342ec30046buL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.enumeration.DeviceInformation(it) }
                }
            }
        }
    
        suspend fun findAllAsync(aqsFilter: String, additionalProperties: Inspectable?, kind: Int, settings: Inspectable?): windows.devices.enumeration.DeviceInformationCollection? {
            val operation = memScoped {
                val h0 = hstringOf(aqsFilter)
                val q1 = additionalProperties?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
                val q3 = settings?.let { query(it.ptr, guidOf(0xf7710f66u, 0x9ff3u, 0x41c8u, 0x85eb87f81148a30fuL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIDeviceInformationStatics3_7(factory("Windows.Devices.Enumeration.DeviceInformation", guidOf(0x25f06279u, 0x9364u, 0x5a6cu, 0x8a545d4a6d3d922auL)), h0, q1, kind, q3, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x4a458732u, 0x527eu, 0x5c73u, 0x9a68a73da370f782uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.enumeration.DeviceInformationCollection(it) }
                }
            }
        }
    
        fun createWatcher(aqsFilter: String, additionalProperties: Inspectable?, kind: Int, settings: Inspectable?): windows.devices.enumeration.DeviceWatcher? = memScoped {
            val h0 = hstringOf(aqsFilter)
            val q1 = additionalProperties?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val q3 = settings?.let { query(it.ptr, guidOf(0xf7710f66u, 0x9ff3u, 0x41c8u, 0x85eb87f81148a30fuL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDeviceInformationStatics3_8(factory("Windows.Devices.Enumeration.DeviceInformation", guidOf(0x25f06279u, 0x9364u, 0x5a6cu, 0x8a545d4a6d3d922auL)), h0, q1, kind, q3, out.ptr))
            out.value?.let { windows.devices.enumeration.DeviceWatcher(it) }
        }
    
        fun getAqsFilterFromDeviceClass(deviceClass: Int): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDeviceInformationStatics2_6(factory("Windows.Devices.Enumeration.DeviceInformation", guidOf(0x493b4f34u, 0xa84fu, 0x45fdu, 0x916715d1cb1bd1f9uL)), deviceClass, out.ptr))
            takeHstring(out.value)
        }
    
        suspend fun createFromIdAsync(deviceId: String, additionalProperties: Inspectable?, kind: Int): windows.devices.enumeration.DeviceInformation? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val q1 = additionalProperties?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIDeviceInformationStatics2_7(factory("Windows.Devices.Enumeration.DeviceInformation", guidOf(0x493b4f34u, 0xa84fu, 0x45fdu, 0x916715d1cb1bd1f9uL)), h0, q1, kind, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xbb483df2u, 0x7bb6u, 0x5923u, 0xa28d8342ec30046buL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.enumeration.DeviceInformation(it) }
                }
            }
        }
    
        suspend fun findAllAsync(aqsFilter: String, additionalProperties: Inspectable?, kind: Int): windows.devices.enumeration.DeviceInformationCollection? {
            val operation = memScoped {
                val h0 = hstringOf(aqsFilter)
                val q1 = additionalProperties?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIDeviceInformationStatics2_8(factory("Windows.Devices.Enumeration.DeviceInformation", guidOf(0x493b4f34u, 0xa84fu, 0x45fdu, 0x916715d1cb1bd1f9uL)), h0, q1, kind, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x4a458732u, 0x527eu, 0x5c73u, 0x9a68a73da370f782uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.enumeration.DeviceInformationCollection(it) }
                }
            }
        }
    
        fun createWatcher(aqsFilter: String, additionalProperties: Inspectable?, kind: Int): windows.devices.enumeration.DeviceWatcher? = memScoped {
            val h0 = hstringOf(aqsFilter)
            val q1 = additionalProperties?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDeviceInformationStatics2_9(factory("Windows.Devices.Enumeration.DeviceInformation", guidOf(0x493b4f34u, 0xa84fu, 0x45fdu, 0x916715d1cb1bd1f9uL)), h0, q1, kind, out.ptr))
            out.value?.let { windows.devices.enumeration.DeviceWatcher(it) }
        }
    
    }
}

private fun abiIVectorView_1_6_5734(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_5735(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterator_DeviceInformation: CValue<GUID> get() = guidOf(0x6f85d843u, 0xe8abu, 0x5b46u, 0x85d7327c58d18712uL)

class IIterator_DeviceInformation(ptr: COpaquePointer) : ComIterator<windows.devices.enumeration.DeviceInformation?>(ptr) {
    override val current: windows.devices.enumeration.DeviceInformation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_5714(ptr, out.ptr))
        out.value?.let { windows.devices.enumeration.DeviceInformation(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_5715(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_5716(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6f85d843u, 0xe8abu, 0x5b46u, 0x85d7327c58d18712uL)
    }
}

class DeviceInformationCollection(ptr: COpaquePointer) : ComVector<windows.devices.enumeration.DeviceInformation?>(ptr) {
    override operator fun get(index: UInt): windows.devices.enumeration.DeviceInformation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_5734(ptr, index, out.ptr))
        out.value?.let { windows.devices.enumeration.DeviceInformation(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_5735(ptr, out.ptr))
        out.value
    }
    fun first(): windows.devices.enumeration.IIterator_DeviceInformation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_5717(query(this@DeviceInformationCollection.ptr, guidOf(0xdd9f8a5du, 0xec98u, 0x5f4bu, 0xa3ea9c8b5ad53c4buL)), out.ptr))
        out.value?.let { windows.devices.enumeration.IIterator_DeviceInformation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe170688fu, 0x3495u, 0x5bf6u, 0xaab59cac17e0f10fuL)
    }
}

val IID_IAsyncOperation_DevicePairingResult: CValue<GUID> get() = guidOf(0x1002db74u, 0x8948u, 0x591eu, 0x815de40b667599a3uL)

private fun abiIDeviceInformationCustomPairing_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDeviceInformationCustomPairing_7(self: COpaquePointer?, a0: UInt, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2))

private fun abiIDeviceInformationCustomPairing_8(self: COpaquePointer?, a0: UInt, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2), address(a3))

private fun abiIDeviceInformationCustomPairing2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DeviceInformationCustomPairing(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun pairAsync(pairingKindsSupported: UInt): windows.devices.enumeration.DevicePairingResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDeviceInformationCustomPairing_6(ptr, pairingKindsSupported, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x7ee0247fu, 0x5f57u, 0x5cb2u, 0xb40e18b5a211d6c3uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.enumeration.DevicePairingResult(it) }
            }
        }
    }
    suspend fun pairAsync(pairingKindsSupported: UInt, minProtectionLevel: Int): windows.devices.enumeration.DevicePairingResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDeviceInformationCustomPairing_7(ptr, pairingKindsSupported, minProtectionLevel, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x7ee0247fu, 0x5f57u, 0x5cb2u, 0xb40e18b5a211d6c3uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.enumeration.DevicePairingResult(it) }
            }
        }
    }
    suspend fun pairAsync(pairingKindsSupported: UInt, minProtectionLevel: Int, devicePairingSettings: Inspectable?): windows.devices.enumeration.DevicePairingResult? {
        val operation = memScoped {
            val q2 = devicePairingSettings?.let { query(it.ptr, guidOf(0x482cb27cu, 0x83bbu, 0x420eu, 0xbe516602b222de54uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDeviceInformationCustomPairing_8(ptr, pairingKindsSupported, minProtectionLevel, q2, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x7ee0247fu, 0x5f57u, 0x5cb2u, 0xb40e18b5a211d6c3uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.enumeration.DevicePairingResult(it) }
            }
        }
    }
    fun onPairingRequested(handler: (windows.devices.enumeration.DeviceInformationCustomPairing?, windows.devices.enumeration.DevicePairingRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0xfa65231fu, 0x4178u, 0x5de1u, 0xb2cc03e22d7702b4uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.enumeration.DeviceInformationCustomPairing(it) }
            val p1 = lent(a1) { windows.devices.enumeration.DevicePairingRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun addPairingSetMember(device: windows.devices.enumeration.DeviceInformation?): Unit = memScoped {
        checkHresult(abiIDeviceInformationCustomPairing2_6(query(this@DeviceInformationCustomPairing.ptr, guidOf(0xebda662u, 0xe696u, 0x5fa9u, 0x8f7280cfebcd851duL)), device?.ptr))
        Unit
    }
    fun onPairingSetMembersRequested(handler: (windows.devices.enumeration.DeviceInformationCustomPairing?, windows.devices.enumeration.DevicePairingSetMembersRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@DeviceInformationCustomPairing.ptr, guidOf(0xebda662u, 0xe696u, 0x5fa9u, 0x8f7280cfebcd851duL)), 7, 8, delegate2(guidOf(0x5cc01096u, 0xb025u, 0x5d93u, 0x8cb25c4dfa992e07uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.enumeration.DeviceInformationCustomPairing(it) }
            val p1 = lent(a1) { windows.devices.enumeration.DevicePairingSetMembersRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85138c02u, 0x4ee6u, 0x4914u, 0x8370107a39144c0euL)
    }
}

object DeviceInformationKind {
    const val Unknown: Int = 0
    const val DeviceInterface: Int = 1
    const val DeviceContainer: Int = 2
    const val Device: Int = 3
    const val DeviceInterfaceClass: Int = 4
    const val AssociationEndpoint: Int = 5
    const val AssociationEndpointContainer: Int = 6
    const val AssociationEndpointService: Int = 7
    const val DevicePanel: Int = 8
    const val AssociationEndpointProtocol: Int = 9
}

private fun abiIDeviceInformationPairing_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceInformationPairing_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceInformationPairing_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceInformationPairing_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIDeviceInformationPairing2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceInformationPairing2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceInformationPairing2_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

val IID_IAsyncOperation_DeviceUnpairingResult: CValue<GUID> get() = guidOf(0x2bb4df3du, 0xbd7eu, 0x5fe0u, 0x902056dc0d30b935uL)

private fun abiIDeviceInformationPairing2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceInformationPairingStatics2_6(self: COpaquePointer?, a0: UInt, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2))

private fun abiIDeviceInformationPairingStatics_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class DeviceInformationPairing(ptr: COpaquePointer) : Inspectable(ptr) {
    val isPaired: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDeviceInformationPairing_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val canPair: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDeviceInformationPairing_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun pairAsync(): windows.devices.enumeration.DevicePairingResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDeviceInformationPairing_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x7ee0247fu, 0x5f57u, 0x5cb2u, 0xb40e18b5a211d6c3uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.enumeration.DevicePairingResult(it) }
            }
        }
    }
    suspend fun pairAsync(minProtectionLevel: Int): windows.devices.enumeration.DevicePairingResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDeviceInformationPairing_9(ptr, minProtectionLevel, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x7ee0247fu, 0x5f57u, 0x5cb2u, 0xb40e18b5a211d6c3uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.enumeration.DevicePairingResult(it) }
            }
        }
    }
    val protectionLevel: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDeviceInformationPairing2_6(query(this@DeviceInformationPairing.ptr, guidOf(0xf68612fdu, 0xaeeu, 0x4328u, 0x85cc1c742bb1790duL)), out.ptr))
        out.value
    }
    val custom: windows.devices.enumeration.DeviceInformationCustomPairing? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeviceInformationPairing2_7(query(this@DeviceInformationPairing.ptr, guidOf(0xf68612fdu, 0xaeeu, 0x4328u, 0x85cc1c742bb1790duL)), out.ptr))
        out.value?.let { windows.devices.enumeration.DeviceInformationCustomPairing(it) }
    }
    suspend fun pairAsync(minProtectionLevel: Int, devicePairingSettings: Inspectable?): windows.devices.enumeration.DevicePairingResult? {
        val operation = memScoped {
            val q1 = devicePairingSettings?.let { query(it.ptr, guidOf(0x482cb27cu, 0x83bbu, 0x420eu, 0xbe516602b222de54uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDeviceInformationPairing2_8(query(this@DeviceInformationPairing.ptr, guidOf(0xf68612fdu, 0xaeeu, 0x4328u, 0x85cc1c742bb1790duL)), minProtectionLevel, q1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x7ee0247fu, 0x5f57u, 0x5cb2u, 0xb40e18b5a211d6c3uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.enumeration.DevicePairingResult(it) }
            }
        }
    }
    suspend fun unpairAsync(): windows.devices.enumeration.DeviceUnpairingResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDeviceInformationPairing2_9(query(this@DeviceInformationPairing.ptr, guidOf(0xf68612fdu, 0xaeeu, 0x4328u, 0x85cc1c742bb1790duL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x9bbe6eb9u, 0xdb2du, 0x5160u, 0xa20cf0c265f20d8euL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.enumeration.DeviceUnpairingResult(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c4769f5u, 0xf684u, 0x40d5u, 0x8469e8dbaab70485uL)
        fun tryRegisterForAllInboundPairingRequestsWithProtectionLevel(pairingKindsSupported: UInt, minProtectionLevel: Int): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIDeviceInformationPairingStatics2_6(factory("Windows.Devices.Enumeration.DeviceInformationPairing", guidOf(0x4de5372u, 0xb7b7u, 0x476bu, 0xa74fc5836a704d98uL)), pairingKindsSupported, minProtectionLevel, out.ptr))
            out.value.toInt() != 0
        }
    
        fun tryRegisterForAllInboundPairingRequests(pairingKindsSupported: UInt): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIDeviceInformationPairingStatics_6(factory("Windows.Devices.Enumeration.DeviceInformationPairing", guidOf(0xe915c408u, 0x36d4u, 0x49a1u, 0xbf13514173799b6buL)), pairingKindsSupported, out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

private fun abiIDeviceInformationUpdate_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceInformationUpdate_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceInformationUpdate2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DeviceInformationUpdate(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeviceInformationUpdate_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val properties: windows.devices.enumeration.IMapView_String_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeviceInformationUpdate_7(ptr, out.ptr))
        out.value?.let { windows.devices.enumeration.IMapView_String_Object(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDeviceInformationUpdate2_6(query(this@DeviceInformationUpdate.ptr, guidOf(0x5d9d148cu, 0xa873u, 0x485eu, 0xbaa6aa620788e3ccuL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f315305u, 0xd972u, 0x44b7u, 0xa37e9e822c78213buL)
    }
}

object DevicePairingAddPairingSetMemberStatus {
    const val AddedToSet: Int = 0
    const val CouldNotBeAddedToSet: Int = 1
    const val SetDiscoveryNotAttemptedByProtocol: Int = 2
    const val SetDiscoveryCompletedByProtocol: Int = 3
    const val SetDiscoveryPartiallyCompletedByProtocol: Int = 4
    const val Failed: Int = 5
}

object DevicePairingKinds {
    const val None: Int = 0
    const val ConfirmOnly: Int = 1
    const val DisplayPin: Int = 2
    const val ProvidePin: Int = 4
    const val ConfirmPinMatch: Int = 8
    const val ProvidePasswordCredential: Int = 16
    const val ProvideAddress: Int = 32
}

object DevicePairingProtectionLevel {
    const val Default: Int = 0
    const val None: Int = 1
    const val Encryption: Int = 2
    const val EncryptionAndAuthentication: Int = 3
}

private fun abiIDevicePairingRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDevicePairingRequestedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDevicePairingRequestedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDevicePairingRequestedEventArgs_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDevicePairingRequestedEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDevicePairingRequestedEventArgs_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDevicePairingRequestedEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDevicePairingRequestedEventArgs3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DevicePairingRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceInformation: windows.devices.enumeration.DeviceInformation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDevicePairingRequestedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.enumeration.DeviceInformation(it) }
    }
    val pairingKind: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIDevicePairingRequestedEventArgs_7(ptr, out.ptr))
        out.value
    }
    val pin: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDevicePairingRequestedEventArgs_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun accept(): Unit = memScoped {
        checkHresult(abiIDevicePairingRequestedEventArgs_9(ptr))
        Unit
    }
    fun accept(pin: String): Unit = memScoped {
        val h0 = hstringOf(pin)
        checkHresult(abiIDevicePairingRequestedEventArgs_10(ptr, h0))
        Unit
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDevicePairingRequestedEventArgs_11(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }
    fun acceptWithPasswordCredential(passwordCredential: windows.security.credentials.PasswordCredential?): Unit = memScoped {
        checkHresult(abiIDevicePairingRequestedEventArgs2_6(query(this@DevicePairingRequestedEventArgs.ptr, guidOf(0xc83752d9u, 0xe4d3u, 0x4db0u, 0xa360a105e437dbdcuL)), passwordCredential?.ptr))
        Unit
    }
    fun acceptWithAddress(address0: String): Unit = memScoped {
        val h0 = hstringOf(address0)
        checkHresult(abiIDevicePairingRequestedEventArgs3_6(query(this@DevicePairingRequestedEventArgs.ptr, guidOf(0x195e5a38u, 0x43dcu, 0x562fu, 0xbabeefc8b110088buL)), h0))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf717fc56u, 0xde6bu, 0x487fu, 0x83760180aca69963uL)
    }
}

private fun abiIDevicePairingResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDevicePairingResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DevicePairingResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDevicePairingResult_6(ptr, out.ptr))
        out.value
    }
    val protectionLevelUsed: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDevicePairingResult_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x72b02bfu, 0xdd95u, 0x4025u, 0x9b37de51adba37b7uL)
    }
}

object DevicePairingResultStatus {
    const val Paired: Int = 0
    const val NotReadyToPair: Int = 1
    const val NotPaired: Int = 2
    const val AlreadyPaired: Int = 3
    const val ConnectionRejected: Int = 4
    const val TooManyConnections: Int = 5
    const val HardwareFailure: Int = 6
    const val AuthenticationTimeout: Int = 7
    const val AuthenticationNotAllowed: Int = 8
    const val AuthenticationFailure: Int = 9
    const val NoSupportedProfiles: Int = 10
    const val ProtectionLevelCouldNotBeMet: Int = 11
    const val AccessDenied: Int = 12
    const val InvalidCeremonyData: Int = 13
    const val PairingCanceled: Int = 14
    const val OperationAlreadyInProgress: Int = 15
    const val RequiredHandlerNotRegistered: Int = 16
    const val RejectedByHandler: Int = 17
    const val RemoteDeviceHasAssociation: Int = 18
    const val Failed: Int = 19
}

private fun abiIDevicePairingSetMembersRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDevicePairingSetMembersRequestedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_DeviceInformation: CValue<GUID> get() = guidOf(0xe170688fu, 0x3495u, 0x5bf6u, 0xaab59cac17e0f10fuL)

class IVectorView_DeviceInformation(ptr: COpaquePointer) : ComVector<windows.devices.enumeration.DeviceInformation?>(ptr) {
    override operator fun get(index: UInt): windows.devices.enumeration.DeviceInformation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_5734(ptr, index, out.ptr))
        out.value?.let { windows.devices.enumeration.DeviceInformation(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_5735(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe170688fu, 0x3495u, 0x5bf6u, 0xaab59cac17e0f10fuL)
    }
}

private fun abiIDevicePairingSetMembersRequestedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DevicePairingSetMembersRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDevicePairingSetMembersRequestedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val parentDeviceInformation: windows.devices.enumeration.DeviceInformation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDevicePairingSetMembersRequestedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.devices.enumeration.DeviceInformation(it) }
    }
    val pairingSetMembers: windows.devices.enumeration.IVectorView_DeviceInformation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDevicePairingSetMembersRequestedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.devices.enumeration.IVectorView_DeviceInformation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7fb42cffu, 0xecacu, 0x5012u, 0x8d7da1894680a349uL)
    }
}

private fun abiIDevicePicker_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDevicePicker_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_String: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)

private fun abiIVector_1_6_5768(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_5769(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_5734(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_5735(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIVector_1_8_5770(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_5771(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_5772(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_5773(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_5774(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_5775(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_5776(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_5768(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_5769(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.devices.enumeration.IVectorView_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_5770(ptr, out.ptr))
        out.value?.let { windows.devices.enumeration.IVectorView_String(it) }
    }
    operator fun set(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_10_5771(ptr, index, h1))
        Unit
    }
    fun insertAt(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_11_5772(ptr, index, h1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_5773(ptr, index))
        Unit
    }
    fun append(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIVector_1_13_5774(ptr, h0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_5775(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_5776(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)
    }
}

private fun abiIDevicePicker_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDevicePicker_15(self: COpaquePointer?, a0: Long): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIDevicePicker_16(self: COpaquePointer?, a0: Long, a1: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIDevicePicker_17(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIDevicePicker_18(self: COpaquePointer?, a0: Long, a1: Int, a2: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIDevicePicker_19(self: COpaquePointer?): Int = method(self, 19).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDevicePicker_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

class DevicePicker(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.Enumeration.DevicePicker"))
    val filter: windows.devices.enumeration.DevicePickerFilter? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDevicePicker_6(ptr, out.ptr))
        out.value?.let { windows.devices.enumeration.DevicePickerFilter(it) }
    }
    val appearance: windows.devices.enumeration.DevicePickerAppearance? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDevicePicker_7(ptr, out.ptr))
        out.value?.let { windows.devices.enumeration.DevicePickerAppearance(it) }
    }
    val requestedProperties: windows.devices.enumeration.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDevicePicker_8(ptr, out.ptr))
        out.value?.let { windows.devices.enumeration.IVector_String(it) }
    }
    fun onDeviceSelected(handler: (windows.devices.enumeration.DevicePicker?, windows.devices.enumeration.DeviceSelectedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0x47e48c88u, 0x1c56u, 0x5b58u, 0x96a28e813d25077auL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.enumeration.DevicePicker(it) }
            val p1 = lent(a1) { windows.devices.enumeration.DeviceSelectedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onDisconnectButtonClicked(handler: (windows.devices.enumeration.DevicePicker?, windows.devices.enumeration.DeviceDisconnectButtonClickedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0x35dd0319u, 0x5723u, 0x506cu, 0x88961a28b82be798uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.enumeration.DevicePicker(it) }
            val p1 = lent(a1) { windows.devices.enumeration.DeviceDisconnectButtonClickedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onDevicePickerDismissed(handler: (windows.devices.enumeration.DevicePicker?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 13, 14, delegate2(guidOf(0x62c6d98cu, 0x57eeu, 0x5bb8u, 0xa41c958d20c3f3e8uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.enumeration.DevicePicker(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun show(selection: windows.foundation.Rect): Unit = memScoped {
        val s0 = allocArray<LongVar>(2)
        selection.write(s0)
        checkHresult(abiIDevicePicker_15(ptr, byValue(s0, 16L)))
        Unit
    }
    fun show(selection: windows.foundation.Rect, placement: Int): Unit = memScoped {
        val s0 = allocArray<LongVar>(2)
        selection.write(s0)
        checkHresult(abiIDevicePicker_16(ptr, byValue(s0, 16L), placement))
        Unit
    }
    suspend fun pickSingleDeviceAsync(selection: windows.foundation.Rect): windows.devices.enumeration.DeviceInformation? {
        val operation = memScoped {
            val s0 = allocArray<LongVar>(2)
            selection.write(s0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDevicePicker_17(ptr, byValue(s0, 16L), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xbb483df2u, 0x7bb6u, 0x5923u, 0xa28d8342ec30046buL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.enumeration.DeviceInformation(it) }
            }
        }
    }
    suspend fun pickSingleDeviceAsync(selection: windows.foundation.Rect, placement: Int): windows.devices.enumeration.DeviceInformation? {
        val operation = memScoped {
            val s0 = allocArray<LongVar>(2)
            selection.write(s0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDevicePicker_18(ptr, byValue(s0, 16L), placement, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xbb483df2u, 0x7bb6u, 0x5923u, 0xa28d8342ec30046buL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.enumeration.DeviceInformation(it) }
            }
        }
    }
    fun hide(): Unit = memScoped {
        checkHresult(abiIDevicePicker_19(ptr))
        Unit
    }
    fun setDisplayStatus(device: windows.devices.enumeration.DeviceInformation?, status: String, options: UInt): Unit = memScoped {
        val h1 = hstringOf(status)
        checkHresult(abiIDevicePicker_20(ptr, device?.ptr, h1, options))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84997aa2u, 0x34au, 0x4440u, 0x88137d0bd479bf5auL)
    }
}

private fun abiIDevicePickerAppearance_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDevicePickerAppearance_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDevicePickerAppearance_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDevicePickerAppearance_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIDevicePickerAppearance_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDevicePickerAppearance_11(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIDevicePickerAppearance_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDevicePickerAppearance_13(self: COpaquePointer?, a0: Long): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIDevicePickerAppearance_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDevicePickerAppearance_15(self: COpaquePointer?, a0: Long): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIDevicePickerAppearance_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDevicePickerAppearance_17(self: COpaquePointer?, a0: Long): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIDevicePickerAppearance_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDevicePickerAppearance_19(self: COpaquePointer?, a0: Long): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class DevicePickerAppearance(ptr: COpaquePointer) : Inspectable(ptr) {
    var title: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDevicePickerAppearance_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIDevicePickerAppearance_7(ptr, h0))
        }
    var foregroundColor: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDevicePickerAppearance_8(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIDevicePickerAppearance_9(ptr, byValue(s0, 4L)))
        }
    var backgroundColor: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDevicePickerAppearance_10(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIDevicePickerAppearance_11(ptr, byValue(s0, 4L)))
        }
    var accentColor: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDevicePickerAppearance_12(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIDevicePickerAppearance_13(ptr, byValue(s0, 4L)))
        }
    var selectedForegroundColor: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDevicePickerAppearance_14(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIDevicePickerAppearance_15(ptr, byValue(s0, 4L)))
        }
    var selectedBackgroundColor: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDevicePickerAppearance_16(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIDevicePickerAppearance_17(ptr, byValue(s0, 4L)))
        }
    var selectedAccentColor: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDevicePickerAppearance_18(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIDevicePickerAppearance_19(ptr, byValue(s0, 4L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe69a12c6u, 0xe627u, 0x4ed8u, 0x9b6c460af445e56duL)
    }
}

object DevicePickerDisplayStatusOptions {
    const val None: Int = 0
    const val ShowProgress: Int = 1
    const val ShowDisconnectButton: Int = 2
    const val ShowRetryButton: Int = 4
}

val IID_IVector_DeviceClass: CValue<GUID> get() = guidOf(0xee662d37u, 0xb0ebu, 0x5729u, 0x9832156fd2889d48uL)

val IID_IVectorView_DeviceClass: CValue<GUID> get() = guidOf(0x1a80a97u, 0xbd87u, 0x5c8au, 0x97fdd449c98bdac6uL)

class IVectorView_DeviceClass(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_5734(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_5735(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1a80a97u, 0xbd87u, 0x5c8au, 0x97fdd449c98bdac6uL)
    }
}

private fun abiIVector_1_10_5798(self: COpaquePointer?, a0: UInt, a1: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIVector_1_11_5799(self: COpaquePointer?, a0: UInt, a1: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIVector_1_13_5800(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class IVector_DeviceClass(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVector_1_6_5768(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_5769(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.devices.enumeration.IVectorView_DeviceClass? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_5770(ptr, out.ptr))
        out.value?.let { windows.devices.enumeration.IVectorView_DeviceClass(it) }
    }
    operator fun set(index: UInt, value0: Int): Unit = memScoped {
        checkHresult(abiIVector_1_10_5798(ptr, index, value0))
        Unit
    }
    fun insertAt(index: UInt, value0: Int): Unit = memScoped {
        checkHresult(abiIVector_1_11_5799(ptr, index, value0))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_5773(ptr, index))
        Unit
    }
    fun append(value0: Int): Unit = memScoped {
        checkHresult(abiIVector_1_13_5800(ptr, value0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_5775(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_5776(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xee662d37u, 0xb0ebu, 0x5729u, 0x9832156fd2889d48uL)
    }
}

private fun abiIDevicePickerFilter_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDevicePickerFilter_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DevicePickerFilter(ptr: COpaquePointer) : Inspectable(ptr) {
    val supportedDeviceClasses: windows.devices.enumeration.IVector_DeviceClass? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDevicePickerFilter_6(ptr, out.ptr))
        out.value?.let { windows.devices.enumeration.IVector_DeviceClass(it) }
    }
    val supportedDeviceSelectors: windows.devices.enumeration.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDevicePickerFilter_7(ptr, out.ptr))
        out.value?.let { windows.devices.enumeration.IVector_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x91db92a2u, 0x57cbu, 0x48f1u, 0x9b59a59b7a1f02a2uL)
    }
}

private fun abiIDeviceSelectedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DeviceSelectedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val selectedDevice: windows.devices.enumeration.DeviceInformation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeviceSelectedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.enumeration.DeviceInformation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x269edadeu, 0x1d2fu, 0x4940u, 0x84024156b81d3c77uL)
    }
}

private fun abiIContentTypeProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRandomAccessStream_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRandomAccessStream_7(self: COpaquePointer?, a0: ULong): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIRandomAccessStream_8(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiIRandomAccessStream_9(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiIRandomAccessStream_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRandomAccessStream_11(self: COpaquePointer?, a0: ULong): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIRandomAccessStream_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRandomAccessStream_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRandomAccessStream_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperationWithProgress_UInt32_UInt32: CValue<GUID> get() = guidOf(0xeccb574au, 0xc684u, 0x5572u, 0xa6796b0842cfb57fuL)

private fun abiIOutputStream_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIOutputStream_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosable_6_5816(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IAsyncOperationWithProgress_IBuffer_UInt32: CValue<GUID> get() = guidOf(0xd26b2819u, 0x897fu, 0x5c7du, 0x84d656d796561431uL)

private fun abiIInputStream_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

class DeviceThumbnail(ptr: COpaquePointer) : Inspectable(ptr) {
    val contentType: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContentTypeProvider_6(query(this@DeviceThumbnail.ptr, guidOf(0x97d098a5u, 0x3b99u, 0x4de9u, 0x88a5e11d2f50c795uL)), out.ptr))
        takeHstring(out.value)
    }
    var size: ULong
        get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIRandomAccessStream_6(query(this@DeviceThumbnail.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIRandomAccessStream_7(query(this@DeviceThumbnail.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), value))
        }
    fun getInputStreamAt(position: ULong): windows.storage.streams.IInputStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRandomAccessStream_8(query(this@DeviceThumbnail.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), position, out.ptr))
        out.value?.let { windows.storage.streams.IInputStream(it) }
    }
    fun getOutputStreamAt(position: ULong): windows.storage.streams.IOutputStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRandomAccessStream_9(query(this@DeviceThumbnail.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), position, out.ptr))
        out.value?.let { windows.storage.streams.IOutputStream(it) }
    }
    val position: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIRandomAccessStream_10(query(this@DeviceThumbnail.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), out.ptr))
        out.value
    }
    fun seek(position: ULong): Unit = memScoped {
        checkHresult(abiIRandomAccessStream_11(query(this@DeviceThumbnail.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), position))
        Unit
    }
    fun cloneStream(): windows.storage.streams.IRandomAccessStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRandomAccessStream_12(query(this@DeviceThumbnail.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStream(it) }
    }
    val canRead: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRandomAccessStream_13(query(this@DeviceThumbnail.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), out.ptr))
        out.value.toInt() != 0
    }
    val canWrite: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRandomAccessStream_14(query(this@DeviceThumbnail.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), out.ptr))
        out.value.toInt() != 0
    }
    suspend fun writeAsync(buffer: Inspectable?): UInt {
        val operation = memScoped {
            val q0 = buffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIOutputStream_6(query(this@DeviceThumbnail.ptr, guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x1e466dc5u, 0x840fu, 0x54f9u, 0xb8775e3a9f4b6c74uL)) { op ->
            memScoped {
                val out = alloc<UIntVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun flushAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIOutputStream_7(query(this@DeviceThumbnail.ptr, guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_5816(query(this@DeviceThumbnail.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    suspend fun readAsync(buffer: Inspectable?, count: UInt, options: UInt): windows.storage.streams.IBuffer? {
        val operation = memScoped {
            val q0 = buffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInputStream_6(query(this@DeviceThumbnail.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)), q0, count, options, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x6386a7au, 0xe009u, 0x5b0bu, 0xab68a8e48b516647uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.storage.streams.IBuffer(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcc254827u, 0x4b3du, 0x438fu, 0x923210c76bc7e038uL)
    }
}

private fun abiIDeviceUnpairingResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DeviceUnpairingResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDeviceUnpairingResult_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x66f44ad3u, 0x79d9u, 0x444bu, 0x92cfa92ef72571c7uL)
    }
}

object DeviceUnpairingResultStatus {
    const val Unpaired: Int = 0
    const val AlreadyUnpaired: Int = 1
    const val OperationAlreadyInProgress: Int = 2
    const val AccessDenied: Int = 3
    const val Failed: Int = 4
}

private fun abiIDeviceWatcher_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceWatcher_17(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDeviceWatcher_18(self: COpaquePointer?): Int = method(self, 18).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IIterable_DeviceWatcherEventKind: CValue<GUID> get() = guidOf(0xf04365abu, 0xd3f3u, 0x5f85u, 0xa7dadc19cff73d86uL)

val IID_IIterator_DeviceWatcherEventKind: CValue<GUID> get() = guidOf(0xcb5ca9dbu, 0xccd6u, 0x5103u, 0xa93dc925c908838duL)

class IIterator_DeviceWatcherEventKind(ptr: COpaquePointer) : ComIterator<Int>(ptr) {
    override val current: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIIterator_1_6_5714(ptr, out.ptr))
        out.value
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_5715(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_5716(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcb5ca9dbu, 0xccd6u, 0x5103u, 0xa93dc925c908838duL)
    }
}

class IIterable_DeviceWatcherEventKind(ptr: COpaquePointer) : ComIterable<Int>(ptr) {
    override fun first(): windows.devices.enumeration.IIterator_DeviceWatcherEventKind? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_5717(ptr, out.ptr))
        out.value?.let { windows.devices.enumeration.IIterator_DeviceWatcherEventKind(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf04365abu, 0xd3f3u, 0x5f85u, 0xa7dadc19cff73d86uL)
    }
}

private fun abiIDeviceWatcher2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class DeviceWatcher(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onAdded(handler: (windows.devices.enumeration.DeviceWatcher?, windows.devices.enumeration.DeviceInformation?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x3c5a07bu, 0x990cu, 0x5d09u, 0xb0b85734eaa38222uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.enumeration.DeviceWatcher(it) }
            val p1 = lent(a1) { windows.devices.enumeration.DeviceInformation(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onUpdated(handler: (windows.devices.enumeration.DeviceWatcher?, windows.devices.enumeration.DeviceInformationUpdate?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x906f1254u, 0x79adu, 0x54fcu, 0x93c4cdb99b437899uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.enumeration.DeviceWatcher(it) }
            val p1 = lent(a1) { windows.devices.enumeration.DeviceInformationUpdate(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onRemoved(handler: (windows.devices.enumeration.DeviceWatcher?, windows.devices.enumeration.DeviceInformationUpdate?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x906f1254u, 0x79adu, 0x54fcu, 0x93c4cdb99b437899uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.enumeration.DeviceWatcher(it) }
            val p1 = lent(a1) { windows.devices.enumeration.DeviceInformationUpdate(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onEnumerationCompleted(handler: (windows.devices.enumeration.DeviceWatcher?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0x9234630fu, 0x1ff4u, 0x54f6u, 0x9e3fac20369b7725uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.enumeration.DeviceWatcher(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onStopped(handler: (windows.devices.enumeration.DeviceWatcher?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0x9234630fu, 0x1ff4u, 0x54f6u, 0x9e3fac20369b7725uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.enumeration.DeviceWatcher(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDeviceWatcher_16(ptr, out.ptr))
        out.value
    }
    fun start(): Unit = memScoped {
        checkHresult(abiIDeviceWatcher_17(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIDeviceWatcher_18(ptr))
        Unit
    }
    fun getBackgroundTrigger(requestedEventKinds: Inspectable?): windows.applicationmodel.background.DeviceWatcherTrigger? = memScoped {
        val q0 = requestedEventKinds?.let { query(it.ptr, guidOf(0xf04365abu, 0xd3f3u, 0x5f85u, 0xa7dadc19cff73d86uL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeviceWatcher2_6(query(this@DeviceWatcher.ptr, guidOf(0xff08456eu, 0xed14u, 0x49e9u, 0x9a698117c54ae971uL)), q0, out.ptr))
        out.value?.let { windows.applicationmodel.background.DeviceWatcherTrigger(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc9eab97du, 0x8f6bu, 0x4f96u, 0xa9f4abc814e22271uL)
    }
}

private fun abiIDeviceWatcherEvent_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceWatcherEvent_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceWatcherEvent_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DeviceWatcherEvent(ptr: COpaquePointer) : Inspectable(ptr) {
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDeviceWatcherEvent_6(ptr, out.ptr))
        out.value
    }
    val deviceInformation: windows.devices.enumeration.DeviceInformation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeviceWatcherEvent_7(ptr, out.ptr))
        out.value?.let { windows.devices.enumeration.DeviceInformation(it) }
    }
    val deviceInformationUpdate: windows.devices.enumeration.DeviceInformationUpdate? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeviceWatcherEvent_8(ptr, out.ptr))
        out.value?.let { windows.devices.enumeration.DeviceInformationUpdate(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x74aa9c0bu, 0x1dbdu, 0x47fdu, 0xb6353cc556d0ff8buL)
    }
}

object DeviceWatcherEventKind {
    const val Add: Int = 0
    const val Update: Int = 1
    const val Remove: Int = 2
}

object DeviceWatcherStatus {
    const val Created: Int = 0
    const val Started: Int = 1
    const val EnumerationCompleted: Int = 2
    const val Stopping: Int = 3
    const val Stopped: Int = 4
    const val Aborted: Int = 5
}

val IID_IVectorView_DeviceWatcherEvent: CValue<GUID> get() = guidOf(0x8f994d37u, 0x8fabu, 0x51c6u, 0xa1e0c93f68a20ef0uL)

class IVectorView_DeviceWatcherEvent(ptr: COpaquePointer) : ComVector<windows.devices.enumeration.DeviceWatcherEvent?>(ptr) {
    override operator fun get(index: UInt): windows.devices.enumeration.DeviceWatcherEvent? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_5734(ptr, index, out.ptr))
        out.value?.let { windows.devices.enumeration.DeviceWatcherEvent(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_5735(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f994d37u, 0x8fabu, 0x51c6u, 0xa1e0c93f68a20ef0uL)
    }
}

private fun abiIDeviceWatcherTriggerDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DeviceWatcherTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceWatcherEvents: windows.devices.enumeration.IVectorView_DeviceWatcherEvent? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDeviceWatcherTriggerDetails_6(ptr, out.ptr))
        out.value?.let { windows.devices.enumeration.IVectorView_DeviceWatcherEvent(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x38808119u, 0x4cb7u, 0x4e57u, 0xa56d776d07cbfef9uL)
    }
}

private fun abiIEnclosureLocation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnclosureLocation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnclosureLocation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnclosureLocation2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EnclosureLocation(ptr: COpaquePointer) : Inspectable(ptr) {
    val inDock: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEnclosureLocation_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val inLid: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEnclosureLocation_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val panel: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIEnclosureLocation_8(ptr, out.ptr))
        out.value
    }
    val rotationAngleInDegreesClockwise: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIEnclosureLocation2_6(query(this@EnclosureLocation.ptr, guidOf(0x2885995bu, 0xe07du, 0x485du, 0x8a9ebdf29aef4f66uL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x42340a27u, 0x5810u, 0x459cu, 0xaabbc65e1f813ecfuL)
    }
}

class IDeviceEnumerationSettings(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf7710f66u, 0x9ff3u, 0x41c8u, 0x85eb87f81148a30fuL)
    }
}

class IDevicePairingSettings(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x482cb27cu, 0x83bbu, 0x420eu, 0xbe516602b222de54uL)
    }
}

object Panel {
    const val Unknown: Int = 0
    const val Front: Int = 1
    const val Back: Int = 2
    const val Top: Int = 3
    const val Bottom: Int = 4
    const val Left: Int = 5
    const val Right: Int = 6
}

