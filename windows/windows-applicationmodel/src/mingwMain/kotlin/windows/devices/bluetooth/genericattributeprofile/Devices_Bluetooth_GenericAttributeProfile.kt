@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.bluetooth.genericattributeprofile

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIGattCharacteristic_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattCharacteristic_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattCharacteristic_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIGattCharacteristic_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattCharacteristic_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_GattPresentationFormat: CValue<GUID> get() = guidOf(0xea2c154u, 0x22b8u, 0x5c8eu, 0x925dd47e1aad31bbuL)

private fun abiIVectorView_1_6_5220(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_5221(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_GattPresentationFormat(ptr: COpaquePointer) : ComVector<windows.devices.bluetooth.genericattributeprofile.GattPresentationFormat?>(ptr) {
    override operator fun get(index: UInt): windows.devices.bluetooth.genericattributeprofile.GattPresentationFormat? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_5220(ptr, index, out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattPresentationFormat(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_5221(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xea2c154u, 0x22b8u, 0x5c8eu, 0x925dd47e1aad31bbuL)
    }
}

private fun abiIGattCharacteristic_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_GattReadResult: CValue<GUID> get() = guidOf(0xd40432a8u, 0x1e14u, 0x51d0u, 0xb49bae2ce1aa05e5uL)

private fun abiIGattCharacteristic_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattCharacteristic_15(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IAsyncOperation_GattCommunicationStatus: CValue<GUID> get() = guidOf(0x3ff69516u, 0x1bfbu, 0x52e9u, 0x9ee6e5cdb78e1683uL)

private fun abiIGattCharacteristic_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIGattCharacteristic_17(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

val IID_IAsyncOperation_GattReadClientCharacteristicConfigurationDescriptorResult: CValue<GUID> get() = guidOf(0xcf4444ccu, 0x4077u, 0x5719u, 0x836646e86b983685uL)

private fun abiIGattCharacteristic_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattCharacteristic_19(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIGattCharacteristic2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_GattDescriptor: CValue<GUID> get() = guidOf(0x19605ea8u, 0x73d6u, 0x5760u, 0x849bfe5f8a2bd05cuL)

class IVectorView_GattDescriptor(ptr: COpaquePointer) : ComVector<windows.devices.bluetooth.genericattributeprofile.GattDescriptor?>(ptr) {
    override operator fun get(index: UInt): windows.devices.bluetooth.genericattributeprofile.GattDescriptor? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_5220(ptr, index, out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattDescriptor(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_5221(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x19605ea8u, 0x73d6u, 0x5760u, 0x849bfe5f8a2bd05cuL)
    }
}

private fun abiIGattCharacteristic2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_GattDescriptorsResult: CValue<GUID> get() = guidOf(0xceaf40c7u, 0xbe37u, 0x52a5u, 0x9a1b63398513e597uL)

private fun abiIGattCharacteristic3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattCharacteristic3_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IAsyncOperation_GattWriteResult: CValue<GUID> get() = guidOf(0xe83b4534u, 0xbd14u, 0x5a9bu, 0xa53b17cc02a2a8a8uL)

private fun abiIGattCharacteristic3_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIGattCharacteristic3_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIGattCharacteristic3_12(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class GattCharacteristic(ptr: COpaquePointer) : Inspectable(ptr) {
    val characteristicProperties: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIGattCharacteristic_7(ptr, out.ptr))
        out.value
    }
    var protectionLevel: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGattCharacteristic_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGattCharacteristic_9(ptr, value))
        }
    val userDescription: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattCharacteristic_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val attributeHandle: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIGattCharacteristic_12(ptr, out.ptr))
        out.value
    }
    val presentationFormats: windows.devices.bluetooth.genericattributeprofile.IVectorView_GattPresentationFormat? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattCharacteristic_13(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.IVectorView_GattPresentationFormat(it) }
    }
    suspend fun readValueAsync(): windows.devices.bluetooth.genericattributeprofile.GattReadResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGattCharacteristic_14(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xd8992aa0u, 0xeac2u, 0x55b7u, 0x92c5894886beb0cauL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattReadResult(it) }
            }
        }
    }
    suspend fun readValueAsync(cacheMode: Int): windows.devices.bluetooth.genericattributeprofile.GattReadResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGattCharacteristic_15(ptr, cacheMode, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xd8992aa0u, 0xeac2u, 0x55b7u, 0x92c5894886beb0cauL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattReadResult(it) }
            }
        }
    }
    suspend fun writeValueAsync(value0: Inspectable?): Int {
        val operation = memScoped {
            val q0 = value0?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGattCharacteristic_16(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x2154117au, 0x978du, 0x59dbu, 0x99cf6b690cb3389buL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun writeValueAsync(value0: Inspectable?, writeOption: Int): Int {
        val operation = memScoped {
            val q0 = value0?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGattCharacteristic_17(ptr, q0, writeOption, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x2154117au, 0x978du, 0x59dbu, 0x99cf6b690cb3389buL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun readClientCharacteristicConfigurationDescriptorAsync(): windows.devices.bluetooth.genericattributeprofile.GattReadClientCharacteristicConfigurationDescriptorResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGattCharacteristic_18(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x98f9a6f3u, 0x4d29u, 0x5351u, 0x8b12751dc977a331uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattReadClientCharacteristicConfigurationDescriptorResult(it) }
            }
        }
    }
    suspend fun writeClientCharacteristicConfigurationDescriptorAsync(clientCharacteristicConfigurationDescriptorValue: Int): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGattCharacteristic_19(ptr, clientCharacteristicConfigurationDescriptorValue, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x2154117au, 0x978du, 0x59dbu, 0x99cf6b690cb3389buL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    fun onValueChanged(handler: (windows.devices.bluetooth.genericattributeprofile.GattCharacteristic?, windows.devices.bluetooth.genericattributeprofile.GattValueChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 20, 21, delegate2(guidOf(0xc1f420f6u, 0x6292u, 0x5760u, 0xa2c99ddf98683cfcuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.bluetooth.genericattributeprofile.GattCharacteristic(it) }
            val p1 = lent(a1) { windows.devices.bluetooth.genericattributeprofile.GattValueChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val service: windows.devices.bluetooth.genericattributeprofile.GattDeviceService? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattCharacteristic2_6(query(this@GattCharacteristic.ptr, guidOf(0xae1ab578u, 0xec06u, 0x4764u, 0xb7809835a1d35d6euL)), out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattDeviceService(it) }
    }
    fun getAllDescriptors(): windows.devices.bluetooth.genericattributeprofile.IVectorView_GattDescriptor? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattCharacteristic2_7(query(this@GattCharacteristic.ptr, guidOf(0xae1ab578u, 0xec06u, 0x4764u, 0xb7809835a1d35d6euL)), out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.IVectorView_GattDescriptor(it) }
    }
    suspend fun getDescriptorsAsync(): windows.devices.bluetooth.genericattributeprofile.GattDescriptorsResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGattCharacteristic3_6(query(this@GattCharacteristic.ptr, guidOf(0x3f3c663eu, 0x93d4u, 0x406bu, 0xb817db81f8ed53b3uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xdf09ae77u, 0xf606u, 0x53e4u, 0x8ba6799f5992c85euL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattDescriptorsResult(it) }
            }
        }
    }
    suspend fun getDescriptorsAsync(cacheMode: Int): windows.devices.bluetooth.genericattributeprofile.GattDescriptorsResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGattCharacteristic3_7(query(this@GattCharacteristic.ptr, guidOf(0x3f3c663eu, 0x93d4u, 0x406bu, 0xb817db81f8ed53b3uL)), cacheMode, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xdf09ae77u, 0xf606u, 0x53e4u, 0x8ba6799f5992c85euL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattDescriptorsResult(it) }
            }
        }
    }
    suspend fun writeValueWithResultAsync(value0: Inspectable?): windows.devices.bluetooth.genericattributeprofile.GattWriteResult? {
        val operation = memScoped {
            val q0 = value0?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGattCharacteristic3_10(query(this@GattCharacteristic.ptr, guidOf(0x3f3c663eu, 0x93d4u, 0x406bu, 0xb817db81f8ed53b3uL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x6fa8c9c3u, 0xff7eu, 0x5fa1u, 0xa2f32714cf04b899uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattWriteResult(it) }
            }
        }
    }
    suspend fun writeValueWithResultAsync(value0: Inspectable?, writeOption: Int): windows.devices.bluetooth.genericattributeprofile.GattWriteResult? {
        val operation = memScoped {
            val q0 = value0?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGattCharacteristic3_11(query(this@GattCharacteristic.ptr, guidOf(0x3f3c663eu, 0x93d4u, 0x406bu, 0xb817db81f8ed53b3uL)), q0, writeOption, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x6fa8c9c3u, 0xff7eu, 0x5fa1u, 0xa2f32714cf04b899uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattWriteResult(it) }
            }
        }
    }
    suspend fun writeClientCharacteristicConfigurationDescriptorWithResultAsync(clientCharacteristicConfigurationDescriptorValue: Int): windows.devices.bluetooth.genericattributeprofile.GattWriteResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGattCharacteristic3_12(query(this@GattCharacteristic.ptr, guidOf(0x3f3c663eu, 0x93d4u, 0x406bu, 0xb817db81f8ed53b3uL)), clientCharacteristicConfigurationDescriptorValue, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x6fa8c9c3u, 0xff7eu, 0x5fa1u, 0xa2f32714cf04b899uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattWriteResult(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x59cb50c1u, 0x5934u, 0x4f68u, 0xa198eb864fa44e6buL)
    }
}

object GattCharacteristicProperties {
    const val None: Int = 0
    const val Broadcast: Int = 1
    const val Read: Int = 2
    const val WriteWithoutResponse: Int = 4
    const val Write: Int = 8
    const val Notify: Int = 16
    const val Indicate: Int = 32
    const val AuthenticatedSignedWrites: Int = 64
    const val ExtendedProperties: Int = 128
    const val ReliableWrites: Int = 256
    const val WritableAuxiliaries: Int = 512
}

class GattCharacteristicUuids(ptr: COpaquePointer) : Inspectable(ptr) {
}

private fun abiIGattCharacteristicsResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_UInt8: CValue<GUID> get() = guidOf(0xe5198cc8u, 0x2873u, 0x55f5u, 0xb0a184ff9e4aad62uL)

private fun abiIReference_1_6_5237(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_UInt8(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: UByte get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIReference_1_6_5237(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe5198cc8u, 0x2873u, 0x55f5u, 0xb0a184ff9e4aad62uL)
    }
}

private fun abiIGattCharacteristicsResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_GattCharacteristic: CValue<GUID> get() = guidOf(0xcb3ab3aeu, 0xb561u, 0x504fu, 0xa808599deceb2df4uL)

class IVectorView_GattCharacteristic(ptr: COpaquePointer) : ComVector<windows.devices.bluetooth.genericattributeprofile.GattCharacteristic?>(ptr) {
    override operator fun get(index: UInt): windows.devices.bluetooth.genericattributeprofile.GattCharacteristic? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_5220(ptr, index, out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattCharacteristic(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_5221(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcb3ab3aeu, 0xb561u, 0x504fu, 0xa808599deceb2df4uL)
    }
}

private fun abiIGattCharacteristicsResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GattCharacteristicsResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGattCharacteristicsResult_6(ptr, out.ptr))
        out.value
    }
    val protocolError: windows.devices.bluetooth.genericattributeprofile.IReference_UInt8? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattCharacteristicsResult_7(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.IReference_UInt8(it) }
    }
    val characteristics: windows.devices.bluetooth.genericattributeprofile.IVectorView_GattCharacteristic? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattCharacteristicsResult_8(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.IVectorView_GattCharacteristic(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1194945cu, 0xb257u, 0x4f3eu, 0x9db7f68bc9a9aef2uL)
    }
}

object GattClientCharacteristicConfigurationDescriptorValue {
    const val None: Int = 0
    const val Notify: Int = 1
    const val Indicate: Int = 2
}

private fun abiIGattClientNotificationResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattClientNotificationResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattClientNotificationResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattClientNotificationResult2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GattClientNotificationResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val subscribedClient: windows.devices.bluetooth.genericattributeprofile.GattSubscribedClient? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattClientNotificationResult_6(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattSubscribedClient(it) }
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGattClientNotificationResult_7(ptr, out.ptr))
        out.value
    }
    val protocolError: windows.devices.bluetooth.genericattributeprofile.IReference_UInt8? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattClientNotificationResult_8(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.IReference_UInt8(it) }
    }
    val bytesSent: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIGattClientNotificationResult2_6(query(this@GattClientNotificationResult.ptr, guidOf(0x8faec497u, 0x45e0u, 0x497eu, 0x958229a1fe281ad5uL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x506d5599u, 0x112u, 0x419au, 0x8e3bae21afabd2c2uL)
    }
}

object GattCommunicationStatus {
    const val Success: Int = 0
    const val Unreachable: Int = 1
    const val ProtocolError: Int = 2
    const val AccessDenied: Int = 3
}

private fun abiIGattDescriptor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattDescriptor_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIGattDescriptor_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattDescriptor_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattDescriptor_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIGattDescriptor_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIGattDescriptor2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class GattDescriptor(ptr: COpaquePointer) : Inspectable(ptr) {
    var protectionLevel: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGattDescriptor_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGattDescriptor_7(ptr, value))
        }
    val attributeHandle: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIGattDescriptor_9(ptr, out.ptr))
        out.value
    }
    suspend fun readValueAsync(): windows.devices.bluetooth.genericattributeprofile.GattReadResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGattDescriptor_10(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xd8992aa0u, 0xeac2u, 0x55b7u, 0x92c5894886beb0cauL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattReadResult(it) }
            }
        }
    }
    suspend fun readValueAsync(cacheMode: Int): windows.devices.bluetooth.genericattributeprofile.GattReadResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGattDescriptor_11(ptr, cacheMode, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xd8992aa0u, 0xeac2u, 0x55b7u, 0x92c5894886beb0cauL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattReadResult(it) }
            }
        }
    }
    suspend fun writeValueAsync(value0: Inspectable?): Int {
        val operation = memScoped {
            val q0 = value0?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGattDescriptor_12(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x2154117au, 0x978du, 0x59dbu, 0x99cf6b690cb3389buL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun writeValueWithResultAsync(value0: Inspectable?): windows.devices.bluetooth.genericattributeprofile.GattWriteResult? {
        val operation = memScoped {
            val q0 = value0?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGattDescriptor2_6(query(this@GattDescriptor.ptr, guidOf(0x8f563d39u, 0xd630u, 0x406cu, 0xba1110cdd16b0e5euL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x6fa8c9c3u, 0xff7eu, 0x5fa1u, 0xa2f32714cf04b899uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattWriteResult(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x92055f2bu, 0x8084u, 0x4344u, 0xb4c2284de19a8506uL)
    }
}

class GattDescriptorUuids(ptr: COpaquePointer) : Inspectable(ptr) {
}

private fun abiIGattDescriptorsResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattDescriptorsResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattDescriptorsResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GattDescriptorsResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGattDescriptorsResult_6(ptr, out.ptr))
        out.value
    }
    val protocolError: windows.devices.bluetooth.genericattributeprofile.IReference_UInt8? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattDescriptorsResult_7(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.IReference_UInt8(it) }
    }
    val descriptors: windows.devices.bluetooth.genericattributeprofile.IVectorView_GattDescriptor? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattDescriptorsResult_8(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.IVectorView_GattDescriptor(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9bc091f3u, 0x95e7u, 0x4489u, 0x8d25ff81955a57b9uL)
    }
}

private fun abiIGattDeviceService_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattDeviceService_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosable_6_5256(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIGattDeviceService2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_GattDeviceService: CValue<GUID> get() = guidOf(0x7c8e7fddu, 0xa1a1u, 0x528au, 0x81d1296769227a08uL)

class IVectorView_GattDeviceService(ptr: COpaquePointer) : ComVector<windows.devices.bluetooth.genericattributeprofile.GattDeviceService?>(ptr) {
    override operator fun get(index: UInt): windows.devices.bluetooth.genericattributeprofile.GattDeviceService? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_5220(ptr, index, out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattDeviceService(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_5221(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7c8e7fddu, 0xa1a1u, 0x528au, 0x81d1296769227a08uL)
    }
}

private fun abiIGattDeviceService2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattDeviceService2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattDeviceService2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattDeviceService3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattDeviceService3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattDeviceService3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_DeviceAccessStatus: CValue<GUID> get() = guidOf(0xc00bc2f2u, 0xa7f8u, 0x5f3fu, 0x80d12808ef6bca10uL)

private fun abiIGattDeviceService3_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_GattOpenStatus: CValue<GUID> get() = guidOf(0x983201acu, 0x8777u, 0x53e8u, 0x86e063fa684be1bduL)

private fun abiIGattDeviceService3_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IAsyncOperation_GattCharacteristicsResult: CValue<GUID> get() = guidOf(0x972194au, 0xac1cu, 0x5536u, 0x988627e58a18f273uL)

private fun abiIGattDeviceService3_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattDeviceService3_12(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IAsyncOperation_GattDeviceServicesResult: CValue<GUID> get() = guidOf(0xe7c667f6u, 0xe874u, 0x500fu, 0x86ff760ca6f07a58uL)

private fun abiIGattDeviceService3_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattDeviceService3_16(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IAsyncOperation_GattDeviceService: CValue<GUID> get() = guidOf(0xe5e90272u, 0x408fu, 0x5055u, 0x9bd388408982d301uL)

private fun abiIGattDeviceServiceStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIGattDeviceServiceStatics2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIGattDeviceServiceStatics2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIGattDeviceServiceStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIGattDeviceServiceStatics_8(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class GattDeviceService(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattDeviceService_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val attributeHandle: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIGattDeviceService_10(ptr, out.ptr))
        out.value
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_5256(query(this@GattDeviceService.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    val device: windows.devices.bluetooth.BluetoothLEDevice? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattDeviceService2_6(query(this@GattDeviceService.ptr, guidOf(0xfc54520bu, 0xb0du, 0x4708u, 0xbae09ffd9489bc59uL)), out.ptr))
        out.value?.let { windows.devices.bluetooth.BluetoothLEDevice(it) }
    }
    val parentServices: windows.devices.bluetooth.genericattributeprofile.IVectorView_GattDeviceService? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattDeviceService2_7(query(this@GattDeviceService.ptr, guidOf(0xfc54520bu, 0xb0du, 0x4708u, 0xbae09ffd9489bc59uL)), out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.IVectorView_GattDeviceService(it) }
    }
    fun getAllCharacteristics(): windows.devices.bluetooth.genericattributeprofile.IVectorView_GattCharacteristic? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattDeviceService2_8(query(this@GattDeviceService.ptr, guidOf(0xfc54520bu, 0xb0du, 0x4708u, 0xbae09ffd9489bc59uL)), out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.IVectorView_GattCharacteristic(it) }
    }
    fun getAllIncludedServices(): windows.devices.bluetooth.genericattributeprofile.IVectorView_GattDeviceService? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattDeviceService2_9(query(this@GattDeviceService.ptr, guidOf(0xfc54520bu, 0xb0du, 0x4708u, 0xbae09ffd9489bc59uL)), out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.IVectorView_GattDeviceService(it) }
    }
    val deviceAccessInformation: windows.devices.enumeration.DeviceAccessInformation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattDeviceService3_6(query(this@GattDeviceService.ptr, guidOf(0xb293a950u, 0xc53u, 0x437cu, 0xa9b35c3210c6e569uL)), out.ptr))
        out.value?.let { windows.devices.enumeration.DeviceAccessInformation(it) }
    }
    val session: windows.devices.bluetooth.genericattributeprofile.GattSession? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattDeviceService3_7(query(this@GattDeviceService.ptr, guidOf(0xb293a950u, 0xc53u, 0x437cu, 0xa9b35c3210c6e569uL)), out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattSession(it) }
    }
    val sharingMode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGattDeviceService3_8(query(this@GattDeviceService.ptr, guidOf(0xb293a950u, 0xc53u, 0x437cu, 0xa9b35c3210c6e569uL)), out.ptr))
        out.value
    }
    suspend fun requestAccessAsync(): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGattDeviceService3_9(query(this@GattDeviceService.ptr, guidOf(0xb293a950u, 0xc53u, 0x437cu, 0xa9b35c3210c6e569uL)), out.ptr))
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
    suspend fun openAsync(sharingMode: Int): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGattDeviceService3_10(query(this@GattDeviceService.ptr, guidOf(0xb293a950u, 0xc53u, 0x437cu, 0xa9b35c3210c6e569uL)), sharingMode, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x548b3cd0u, 0xdce8u, 0x5d3du, 0x98ab6948dd7f90b8uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun getCharacteristicsAsync(): windows.devices.bluetooth.genericattributeprofile.GattCharacteristicsResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGattDeviceService3_11(query(this@GattDeviceService.ptr, guidOf(0xb293a950u, 0xc53u, 0x437cu, 0xa9b35c3210c6e569uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xd6a15475u, 0x1e72u, 0x5c56u, 0x98e888f4bc3e0313uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattCharacteristicsResult(it) }
            }
        }
    }
    suspend fun getCharacteristicsAsync(cacheMode: Int): windows.devices.bluetooth.genericattributeprofile.GattCharacteristicsResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGattDeviceService3_12(query(this@GattDeviceService.ptr, guidOf(0xb293a950u, 0xc53u, 0x437cu, 0xa9b35c3210c6e569uL)), cacheMode, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xd6a15475u, 0x1e72u, 0x5c56u, 0x98e888f4bc3e0313uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattCharacteristicsResult(it) }
            }
        }
    }
    suspend fun getIncludedServicesAsync(): windows.devices.bluetooth.genericattributeprofile.GattDeviceServicesResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGattDeviceService3_15(query(this@GattDeviceService.ptr, guidOf(0xb293a950u, 0xc53u, 0x437cu, 0xa9b35c3210c6e569uL)), out.ptr))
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
    suspend fun getIncludedServicesAsync(cacheMode: Int): windows.devices.bluetooth.genericattributeprofile.GattDeviceServicesResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGattDeviceService3_16(query(this@GattDeviceService.ptr, guidOf(0xb293a950u, 0xc53u, 0x437cu, 0xa9b35c3210c6e569uL)), cacheMode, out.ptr))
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

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac7b7c05u, 0xb33cu, 0x47cfu, 0x990f6b8f5577df71uL)
        suspend fun fromIdAsync(deviceId: String, sharingMode: Int): windows.devices.bluetooth.genericattributeprofile.GattDeviceService? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIGattDeviceServiceStatics2_6(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattDeviceService", guidOf(0x604186eu, 0x24a6u, 0x4b0du, 0xa2f230cc01545d25uL)), h0, sharingMode, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x2dbcf64au, 0x262bu, 0x5708u, 0xadb1c3b8750bd680uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattDeviceService(it) }
                }
            }
        }
    
        fun getDeviceSelectorForBluetoothDeviceId(bluetoothDeviceId: windows.devices.bluetooth.BluetoothDeviceId?): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGattDeviceServiceStatics2_7(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattDeviceService", guidOf(0x604186eu, 0x24a6u, 0x4b0du, 0xa2f230cc01545d25uL)), bluetoothDeviceId?.ptr, out.ptr))
            takeHstring(out.value)
        }
    
        fun getDeviceSelectorForBluetoothDeviceId(bluetoothDeviceId: windows.devices.bluetooth.BluetoothDeviceId?, cacheMode: Int): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGattDeviceServiceStatics2_8(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattDeviceService", guidOf(0x604186eu, 0x24a6u, 0x4b0du, 0xa2f230cc01545d25uL)), bluetoothDeviceId?.ptr, cacheMode, out.ptr))
            takeHstring(out.value)
        }
    
        suspend fun fromIdAsync(deviceId: String): windows.devices.bluetooth.genericattributeprofile.GattDeviceService? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIGattDeviceServiceStatics_6(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattDeviceService", guidOf(0x196d0022u, 0xfaadu, 0x45dcu, 0xae5b2ac3184e84dbuL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x2dbcf64au, 0x262bu, 0x5708u, 0xadb1c3b8750bd680uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattDeviceService(it) }
                }
            }
        }
    
        fun getDeviceSelectorFromShortId(serviceShortId: UShort): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGattDeviceServiceStatics_8(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattDeviceService", guidOf(0x196d0022u, 0xfaadu, 0x45dcu, 0xae5b2ac3184e84dbuL)), serviceShortId, out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiIGattDeviceServicesResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattDeviceServicesResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattDeviceServicesResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GattDeviceServicesResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGattDeviceServicesResult_6(ptr, out.ptr))
        out.value
    }
    val protocolError: windows.devices.bluetooth.genericattributeprofile.IReference_UInt8? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattDeviceServicesResult_7(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.IReference_UInt8(it) }
    }
    val services: windows.devices.bluetooth.genericattributeprofile.IVectorView_GattDeviceService? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattDeviceServicesResult_8(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.IVectorView_GattDeviceService(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x171dd3eeu, 0x16du, 0x419du, 0x838a576cf475a3d8uL)
    }
}

private fun abiIGattLocalCharacteristic_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattLocalCharacteristic_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattLocalCharacteristic_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattLocalCharacteristic_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_GattLocalDescriptor: CValue<GUID> get() = guidOf(0x7f4688ccu, 0xbbcu, 0x5070u, 0x897419fcb1acbf6cuL)

class IVectorView_GattLocalDescriptor(ptr: COpaquePointer) : ComVector<windows.devices.bluetooth.genericattributeprofile.GattLocalDescriptor?>(ptr) {
    override operator fun get(index: UInt): windows.devices.bluetooth.genericattributeprofile.GattLocalDescriptor? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_5220(ptr, index, out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattLocalDescriptor(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_5221(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7f4688ccu, 0xbbcu, 0x5070u, 0x897419fcb1acbf6cuL)
    }
}

private fun abiIGattLocalCharacteristic_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattLocalCharacteristic_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattLocalCharacteristic_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_GattSubscribedClient: CValue<GUID> get() = guidOf(0x63391d79u, 0x4ba7u, 0x5f45u, 0x96813a683089353buL)

class IVectorView_GattSubscribedClient(ptr: COpaquePointer) : ComVector<windows.devices.bluetooth.genericattributeprofile.GattSubscribedClient?>(ptr) {
    override operator fun get(index: UInt): windows.devices.bluetooth.genericattributeprofile.GattSubscribedClient? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_5220(ptr, index, out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattSubscribedClient(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_5221(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x63391d79u, 0x4ba7u, 0x5f45u, 0x96813a683089353buL)
    }
}

private fun abiIGattLocalCharacteristic_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVectorView_GattClientNotificationResult: CValue<GUID> get() = guidOf(0xb6fa5848u, 0xaccdu, 0x536bu, 0xa37e2444d86f2c1fuL)

private fun abiIGattLocalCharacteristic_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IVectorView_GattClientNotificationResult(ptr: COpaquePointer) : ComVector<windows.devices.bluetooth.genericattributeprofile.GattClientNotificationResult?>(ptr) {
    override operator fun get(index: UInt): windows.devices.bluetooth.genericattributeprofile.GattClientNotificationResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_5220(ptr, index, out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattClientNotificationResult(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_5221(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc886eb62u, 0xec71u, 0x586bu, 0xa15866dc62a378b7uL)
    }
}

val IID_IAsyncOperation_GattClientNotificationResult: CValue<GUID> get() = guidOf(0xde27c5cfu, 0x6227u, 0x5829u, 0xb99788e575ad0680uL)

private fun abiIGattLocalCharacteristic_23(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class GattLocalCharacteristic(ptr: COpaquePointer) : Inspectable(ptr) {
    val staticValue: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattLocalCharacteristic_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val characteristicProperties: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIGattLocalCharacteristic_8(ptr, out.ptr))
        out.value
    }
    val readProtectionLevel: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGattLocalCharacteristic_9(ptr, out.ptr))
        out.value
    }
    val writeProtectionLevel: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGattLocalCharacteristic_10(ptr, out.ptr))
        out.value
    }
    val descriptors: windows.devices.bluetooth.genericattributeprofile.IVectorView_GattLocalDescriptor? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattLocalCharacteristic_12(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.IVectorView_GattLocalDescriptor(it) }
    }
    val userDescription: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattLocalCharacteristic_13(ptr, out.ptr))
        takeHstring(out.value)
    }
    val presentationFormats: windows.devices.bluetooth.genericattributeprofile.IVectorView_GattPresentationFormat? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattLocalCharacteristic_14(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.IVectorView_GattPresentationFormat(it) }
    }
    val subscribedClients: windows.devices.bluetooth.genericattributeprofile.IVectorView_GattSubscribedClient? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattLocalCharacteristic_15(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.IVectorView_GattSubscribedClient(it) }
    }
    fun onSubscribedClientsChanged(handler: (windows.devices.bluetooth.genericattributeprofile.GattLocalCharacteristic?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 16, 17, delegate2(guidOf(0x8087acd6u, 0xaed7u, 0x53ebu, 0x9b234808bb910c17uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.bluetooth.genericattributeprofile.GattLocalCharacteristic(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onReadRequested(handler: (windows.devices.bluetooth.genericattributeprofile.GattLocalCharacteristic?, windows.devices.bluetooth.genericattributeprofile.GattReadRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 18, 19, delegate2(guidOf(0x218a3e4au, 0xaa9du, 0x500eu, 0xbca7047751bb10a3uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.bluetooth.genericattributeprofile.GattLocalCharacteristic(it) }
            val p1 = lent(a1) { windows.devices.bluetooth.genericattributeprofile.GattReadRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onWriteRequested(handler: (windows.devices.bluetooth.genericattributeprofile.GattLocalCharacteristic?, windows.devices.bluetooth.genericattributeprofile.GattWriteRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 20, 21, delegate2(guidOf(0xed61a2fbu, 0x7d2au, 0x5ba3u, 0x8ebf8ad878e539a9uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.bluetooth.genericattributeprofile.GattLocalCharacteristic(it) }
            val p1 = lent(a1) { windows.devices.bluetooth.genericattributeprofile.GattWriteRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    suspend fun notifyValueAsync(value0: Inspectable?): windows.devices.bluetooth.genericattributeprofile.IVectorView_GattClientNotificationResult? {
        val operation = memScoped {
            val q0 = value0?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGattLocalCharacteristic_22(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x2f6c4343u, 0x667fu, 0x5d74u, 0x8ee7b39de335a960uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.bluetooth.genericattributeprofile.IVectorView_GattClientNotificationResult(it) }
            }
        }
    }
    suspend fun notifyValueAsync(value0: Inspectable?, subscribedClient: windows.devices.bluetooth.genericattributeprofile.GattSubscribedClient?): windows.devices.bluetooth.genericattributeprofile.GattClientNotificationResult? {
        val operation = memScoped {
            val q0 = value0?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGattLocalCharacteristic_23(ptr, q0, subscribedClient?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x9783fef1u, 0x1b62u, 0x5418u, 0x9898933138c2bd14uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattClientNotificationResult(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaede376du, 0x5412u, 0x4d74u, 0x92a88deb8526829cuL)
    }
}

private fun abiIGattLocalCharacteristicParameters_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattLocalCharacteristicParameters_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattLocalCharacteristicParameters_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattLocalCharacteristicParameters_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIGattLocalCharacteristicParameters_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattLocalCharacteristicParameters_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIGattLocalCharacteristicParameters_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattLocalCharacteristicParameters_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIGattLocalCharacteristicParameters_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattLocalCharacteristicParameters_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_GattPresentationFormat: CValue<GUID> get() = guidOf(0xcba635efu, 0x1c70u, 0x5412u, 0x8ede7316276b9ee4uL)

private fun abiIVector_1_6_5298(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_5299(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_8_5300(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_5301(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_5302(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_5303(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_5304(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_5305(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_5306(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_GattPresentationFormat(ptr: COpaquePointer) : ComVector<windows.devices.bluetooth.genericattributeprofile.GattPresentationFormat?>(ptr) {
    override operator fun get(index: UInt): windows.devices.bluetooth.genericattributeprofile.GattPresentationFormat? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_5298(ptr, index, out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattPresentationFormat(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_5299(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.devices.bluetooth.genericattributeprofile.IVectorView_GattPresentationFormat? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_5300(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.IVectorView_GattPresentationFormat(it) }
    }
    operator fun set(index: UInt, value0: windows.devices.bluetooth.genericattributeprofile.GattPresentationFormat?): Unit = memScoped {
        checkHresult(abiIVector_1_10_5301(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.devices.bluetooth.genericattributeprofile.GattPresentationFormat?): Unit = memScoped {
        checkHresult(abiIVector_1_11_5302(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_5303(ptr, index))
        Unit
    }
    fun append(value0: windows.devices.bluetooth.genericattributeprofile.GattPresentationFormat?): Unit = memScoped {
        checkHresult(abiIVector_1_13_5304(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_5305(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_5306(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcba635efu, 0x1c70u, 0x5412u, 0x8ede7316276b9ee4uL)
    }
}

private fun abiIGattLocalCharacteristicParameters_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GattLocalCharacteristicParameters(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.Bluetooth.GenericAttributeProfile.GattLocalCharacteristicParameters"))
    var staticValue: windows.storage.streams.IBuffer?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattLocalCharacteristicParameters_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            checkHresult(abiIGattLocalCharacteristicParameters_6(ptr, q0))
        }
    var characteristicProperties: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIGattLocalCharacteristicParameters_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGattLocalCharacteristicParameters_8(ptr, value))
        }
    var readProtectionLevel: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGattLocalCharacteristicParameters_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGattLocalCharacteristicParameters_10(ptr, value))
        }
    var writeProtectionLevel: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGattLocalCharacteristicParameters_13(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGattLocalCharacteristicParameters_12(ptr, value))
        }
    var userDescription: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattLocalCharacteristicParameters_15(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIGattLocalCharacteristicParameters_14(ptr, h0))
        }
    val presentationFormats: windows.devices.bluetooth.genericattributeprofile.IVector_GattPresentationFormat? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattLocalCharacteristicParameters_16(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.IVector_GattPresentationFormat(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfaf73db4u, 0x4cffu, 0x44c7u, 0x8445040e6ead0063uL)
    }
}

private fun abiIGattLocalCharacteristicResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattLocalCharacteristicResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GattLocalCharacteristicResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val characteristic: windows.devices.bluetooth.genericattributeprofile.GattLocalCharacteristic? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattLocalCharacteristicResult_6(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattLocalCharacteristic(it) }
    }
    val error: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGattLocalCharacteristicResult_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7975de9bu, 0x170u, 0x4397u, 0x966692f863f12ee6uL)
    }
}

private fun abiIGattLocalDescriptor_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattLocalDescriptor_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattLocalDescriptor_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GattLocalDescriptor(ptr: COpaquePointer) : Inspectable(ptr) {
    val staticValue: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattLocalDescriptor_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val readProtectionLevel: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGattLocalDescriptor_8(ptr, out.ptr))
        out.value
    }
    val writeProtectionLevel: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGattLocalDescriptor_9(ptr, out.ptr))
        out.value
    }
    fun onReadRequested(handler: (windows.devices.bluetooth.genericattributeprofile.GattLocalDescriptor?, windows.devices.bluetooth.genericattributeprofile.GattReadRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x252dca5cu, 0x86e7u, 0x5be1u, 0xaeedf78c6ed466abuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.bluetooth.genericattributeprofile.GattLocalDescriptor(it) }
            val p1 = lent(a1) { windows.devices.bluetooth.genericattributeprofile.GattReadRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onWriteRequested(handler: (windows.devices.bluetooth.genericattributeprofile.GattLocalDescriptor?, windows.devices.bluetooth.genericattributeprofile.GattWriteRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0x6cf5b169u, 0x3731u, 0x591bu, 0xae7cd939faaa8a71uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.bluetooth.genericattributeprofile.GattLocalDescriptor(it) }
            val p1 = lent(a1) { windows.devices.bluetooth.genericattributeprofile.GattWriteRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf48ebe06u, 0x789du, 0x4a4bu, 0x8652bd017b5d2fc6uL)
    }
}

private fun abiIGattLocalDescriptorParameters_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattLocalDescriptorParameters_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattLocalDescriptorParameters_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattLocalDescriptorParameters_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIGattLocalDescriptorParameters_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattLocalDescriptorParameters_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class GattLocalDescriptorParameters(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.Bluetooth.GenericAttributeProfile.GattLocalDescriptorParameters"))
    var staticValue: windows.storage.streams.IBuffer?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattLocalDescriptorParameters_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            checkHresult(abiIGattLocalDescriptorParameters_6(ptr, q0))
        }
    var readProtectionLevel: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGattLocalDescriptorParameters_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGattLocalDescriptorParameters_8(ptr, value))
        }
    var writeProtectionLevel: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGattLocalDescriptorParameters_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGattLocalDescriptorParameters_10(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5fdede6au, 0xf3c1u, 0x4b66u, 0x8c4be3d2293b40e9uL)
    }
}

private fun abiIGattLocalDescriptorResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattLocalDescriptorResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GattLocalDescriptorResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val descriptor: windows.devices.bluetooth.genericattributeprofile.GattLocalDescriptor? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattLocalDescriptorResult_6(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattLocalDescriptor(it) }
    }
    val error: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGattLocalDescriptorResult_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x375791beu, 0x321fu, 0x4366u, 0xbfc13bc6b82c79f8uL)
    }
}

val IID_IVectorView_GattLocalCharacteristic: CValue<GUID> get() = guidOf(0xe4865ebau, 0x6de3u, 0x5a99u, 0x9a757efd8e3cb096uL)

class IVectorView_GattLocalCharacteristic(ptr: COpaquePointer) : ComVector<windows.devices.bluetooth.genericattributeprofile.GattLocalCharacteristic?>(ptr) {
    override operator fun get(index: UInt): windows.devices.bluetooth.genericattributeprofile.GattLocalCharacteristic? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_5220(ptr, index, out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattLocalCharacteristic(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_5221(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe4865ebau, 0x6de3u, 0x5a99u, 0x9a757efd8e3cb096uL)
    }
}

private fun abiIGattLocalService_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GattLocalService(ptr: COpaquePointer) : Inspectable(ptr) {
    val characteristics: windows.devices.bluetooth.genericattributeprofile.IVectorView_GattLocalCharacteristic? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattLocalService_8(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.IVectorView_GattLocalCharacteristic(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf513e258u, 0xf7f7u, 0x4902u, 0xb80357fcc7d6fe83uL)
    }
}

object GattOpenStatus {
    const val Unspecified: Int = 0
    const val Success: Int = 1
    const val AlreadyOpened: Int = 2
    const val NotFound: Int = 3
    const val SharingViolation: Int = 4
    const val AccessDenied: Int = 5
}

private fun abiIGattPresentationFormat_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattPresentationFormat_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattPresentationFormat_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattPresentationFormat_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattPresentationFormat_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattPresentationFormatStatics2_6(self: COpaquePointer?, a0: UByte, a1: Int, a2: UShort, a3: UByte, a4: UShort, a5: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1, a2.toInt(), a3.toInt(), a4.toInt(), address(a5))

private fun abiIGattPresentationFormatStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GattPresentationFormat(ptr: COpaquePointer) : Inspectable(ptr) {
    val formatType: UByte get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGattPresentationFormat_6(ptr, out.ptr))
        out.value
    }
    val exponent: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGattPresentationFormat_7(ptr, out.ptr))
        out.value
    }
    val unit: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIGattPresentationFormat_8(ptr, out.ptr))
        out.value
    }
    val namespace: UByte get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGattPresentationFormat_9(ptr, out.ptr))
        out.value
    }
    val description: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIGattPresentationFormat_10(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x196d0021u, 0xfaadu, 0x45dcu, 0xae5b2ac3184e84dbuL)
        fun fromParts(formatType: UByte, exponent: Int, unit: UShort, namespaceId: UByte, description: UShort): windows.devices.bluetooth.genericattributeprofile.GattPresentationFormat? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGattPresentationFormatStatics2_6(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattPresentationFormat", guidOf(0xa9c21713u, 0xb82fu, 0x435eu, 0xb63421fd85a43c07uL)), formatType, exponent, unit, namespaceId, description, out.ptr))
            out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattPresentationFormat(it) }
        }
    
        val bluetoothSigAssignedNumbers: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGattPresentationFormatStatics_6(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattPresentationFormat", guidOf(0x196d0020u, 0xfaadu, 0x45dcu, 0xae5b2ac3184e84dbuL)), out.ptr))
            out.value
        }
    
    }
}

private fun abiIGattPresentationFormatTypesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattPresentationFormatTypesStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattPresentationFormatTypesStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattPresentationFormatTypesStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattPresentationFormatTypesStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattPresentationFormatTypesStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattPresentationFormatTypesStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattPresentationFormatTypesStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattPresentationFormatTypesStatics_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattPresentationFormatTypesStatics_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattPresentationFormatTypesStatics_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattPresentationFormatTypesStatics_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattPresentationFormatTypesStatics_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattPresentationFormatTypesStatics_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattPresentationFormatTypesStatics_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattPresentationFormatTypesStatics_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattPresentationFormatTypesStatics_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattPresentationFormatTypesStatics_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattPresentationFormatTypesStatics_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattPresentationFormatTypesStatics_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattPresentationFormatTypesStatics_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattPresentationFormatTypesStatics_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattPresentationFormatTypesStatics_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattPresentationFormatTypesStatics_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattPresentationFormatTypesStatics_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattPresentationFormatTypesStatics_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattPresentationFormatTypesStatics_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GattPresentationFormatTypes(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val boolean: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGattPresentationFormatTypesStatics_6(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattPresentationFormatTypes", guidOf(0xfaf1ba0au, 0x30bau, 0x409cu, 0xbef7cffb6d03b8fbuL)), out.ptr))
            out.value
        }
    
        val bit2: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGattPresentationFormatTypesStatics_7(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattPresentationFormatTypes", guidOf(0xfaf1ba0au, 0x30bau, 0x409cu, 0xbef7cffb6d03b8fbuL)), out.ptr))
            out.value
        }
    
        val nibble: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGattPresentationFormatTypesStatics_8(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattPresentationFormatTypes", guidOf(0xfaf1ba0au, 0x30bau, 0x409cu, 0xbef7cffb6d03b8fbuL)), out.ptr))
            out.value
        }
    
        val uInt8: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGattPresentationFormatTypesStatics_9(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattPresentationFormatTypes", guidOf(0xfaf1ba0au, 0x30bau, 0x409cu, 0xbef7cffb6d03b8fbuL)), out.ptr))
            out.value
        }
    
        val uInt12: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGattPresentationFormatTypesStatics_10(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattPresentationFormatTypes", guidOf(0xfaf1ba0au, 0x30bau, 0x409cu, 0xbef7cffb6d03b8fbuL)), out.ptr))
            out.value
        }
    
        val uInt16: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGattPresentationFormatTypesStatics_11(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattPresentationFormatTypes", guidOf(0xfaf1ba0au, 0x30bau, 0x409cu, 0xbef7cffb6d03b8fbuL)), out.ptr))
            out.value
        }
    
        val uInt24: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGattPresentationFormatTypesStatics_12(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattPresentationFormatTypes", guidOf(0xfaf1ba0au, 0x30bau, 0x409cu, 0xbef7cffb6d03b8fbuL)), out.ptr))
            out.value
        }
    
        val uInt32: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGattPresentationFormatTypesStatics_13(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattPresentationFormatTypes", guidOf(0xfaf1ba0au, 0x30bau, 0x409cu, 0xbef7cffb6d03b8fbuL)), out.ptr))
            out.value
        }
    
        val uInt48: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGattPresentationFormatTypesStatics_14(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattPresentationFormatTypes", guidOf(0xfaf1ba0au, 0x30bau, 0x409cu, 0xbef7cffb6d03b8fbuL)), out.ptr))
            out.value
        }
    
        val uInt64: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGattPresentationFormatTypesStatics_15(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattPresentationFormatTypes", guidOf(0xfaf1ba0au, 0x30bau, 0x409cu, 0xbef7cffb6d03b8fbuL)), out.ptr))
            out.value
        }
    
        val uInt128: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGattPresentationFormatTypesStatics_16(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattPresentationFormatTypes", guidOf(0xfaf1ba0au, 0x30bau, 0x409cu, 0xbef7cffb6d03b8fbuL)), out.ptr))
            out.value
        }
    
        val sInt8: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGattPresentationFormatTypesStatics_17(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattPresentationFormatTypes", guidOf(0xfaf1ba0au, 0x30bau, 0x409cu, 0xbef7cffb6d03b8fbuL)), out.ptr))
            out.value
        }
    
        val sInt12: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGattPresentationFormatTypesStatics_18(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattPresentationFormatTypes", guidOf(0xfaf1ba0au, 0x30bau, 0x409cu, 0xbef7cffb6d03b8fbuL)), out.ptr))
            out.value
        }
    
        val sInt16: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGattPresentationFormatTypesStatics_19(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattPresentationFormatTypes", guidOf(0xfaf1ba0au, 0x30bau, 0x409cu, 0xbef7cffb6d03b8fbuL)), out.ptr))
            out.value
        }
    
        val sInt24: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGattPresentationFormatTypesStatics_20(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattPresentationFormatTypes", guidOf(0xfaf1ba0au, 0x30bau, 0x409cu, 0xbef7cffb6d03b8fbuL)), out.ptr))
            out.value
        }
    
        val sInt32: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGattPresentationFormatTypesStatics_21(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattPresentationFormatTypes", guidOf(0xfaf1ba0au, 0x30bau, 0x409cu, 0xbef7cffb6d03b8fbuL)), out.ptr))
            out.value
        }
    
        val sInt48: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGattPresentationFormatTypesStatics_22(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattPresentationFormatTypes", guidOf(0xfaf1ba0au, 0x30bau, 0x409cu, 0xbef7cffb6d03b8fbuL)), out.ptr))
            out.value
        }
    
        val sInt64: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGattPresentationFormatTypesStatics_23(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattPresentationFormatTypes", guidOf(0xfaf1ba0au, 0x30bau, 0x409cu, 0xbef7cffb6d03b8fbuL)), out.ptr))
            out.value
        }
    
        val sInt128: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGattPresentationFormatTypesStatics_24(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattPresentationFormatTypes", guidOf(0xfaf1ba0au, 0x30bau, 0x409cu, 0xbef7cffb6d03b8fbuL)), out.ptr))
            out.value
        }
    
        val float32: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGattPresentationFormatTypesStatics_25(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattPresentationFormatTypes", guidOf(0xfaf1ba0au, 0x30bau, 0x409cu, 0xbef7cffb6d03b8fbuL)), out.ptr))
            out.value
        }
    
        val float64: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGattPresentationFormatTypesStatics_26(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattPresentationFormatTypes", guidOf(0xfaf1ba0au, 0x30bau, 0x409cu, 0xbef7cffb6d03b8fbuL)), out.ptr))
            out.value
        }
    
        val sFloat: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGattPresentationFormatTypesStatics_27(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattPresentationFormatTypes", guidOf(0xfaf1ba0au, 0x30bau, 0x409cu, 0xbef7cffb6d03b8fbuL)), out.ptr))
            out.value
        }
    
        val float: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGattPresentationFormatTypesStatics_28(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattPresentationFormatTypes", guidOf(0xfaf1ba0au, 0x30bau, 0x409cu, 0xbef7cffb6d03b8fbuL)), out.ptr))
            out.value
        }
    
        val dUInt16: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGattPresentationFormatTypesStatics_29(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattPresentationFormatTypes", guidOf(0xfaf1ba0au, 0x30bau, 0x409cu, 0xbef7cffb6d03b8fbuL)), out.ptr))
            out.value
        }
    
        val utf8: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGattPresentationFormatTypesStatics_30(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattPresentationFormatTypes", guidOf(0xfaf1ba0au, 0x30bau, 0x409cu, 0xbef7cffb6d03b8fbuL)), out.ptr))
            out.value
        }
    
        val utf16: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGattPresentationFormatTypesStatics_31(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattPresentationFormatTypes", guidOf(0xfaf1ba0au, 0x30bau, 0x409cu, 0xbef7cffb6d03b8fbuL)), out.ptr))
            out.value
        }
    
        val struct: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGattPresentationFormatTypesStatics_32(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattPresentationFormatTypes", guidOf(0xfaf1ba0au, 0x30bau, 0x409cu, 0xbef7cffb6d03b8fbuL)), out.ptr))
            out.value
        }
    
    }
}

object GattProtectionLevel {
    const val Plain: Int = 0
    const val AuthenticationRequired: Int = 1
    const val EncryptionRequired: Int = 2
    const val EncryptionAndAuthenticationRequired: Int = 3
}

private fun abiIGattProtocolErrorStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattProtocolErrorStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattProtocolErrorStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattProtocolErrorStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattProtocolErrorStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattProtocolErrorStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattProtocolErrorStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattProtocolErrorStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattProtocolErrorStatics_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattProtocolErrorStatics_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattProtocolErrorStatics_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattProtocolErrorStatics_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattProtocolErrorStatics_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattProtocolErrorStatics_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattProtocolErrorStatics_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattProtocolErrorStatics_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattProtocolErrorStatics_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GattProtocolError(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val invalidHandle: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGattProtocolErrorStatics_6(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattProtocolError", guidOf(0xca46c5c5u, 0xeccu, 0x4809u, 0xbea3cf79bc991e37uL)), out.ptr))
            out.value
        }
    
        val readNotPermitted: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGattProtocolErrorStatics_7(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattProtocolError", guidOf(0xca46c5c5u, 0xeccu, 0x4809u, 0xbea3cf79bc991e37uL)), out.ptr))
            out.value
        }
    
        val writeNotPermitted: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGattProtocolErrorStatics_8(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattProtocolError", guidOf(0xca46c5c5u, 0xeccu, 0x4809u, 0xbea3cf79bc991e37uL)), out.ptr))
            out.value
        }
    
        val invalidPdu: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGattProtocolErrorStatics_9(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattProtocolError", guidOf(0xca46c5c5u, 0xeccu, 0x4809u, 0xbea3cf79bc991e37uL)), out.ptr))
            out.value
        }
    
        val insufficientAuthentication: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGattProtocolErrorStatics_10(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattProtocolError", guidOf(0xca46c5c5u, 0xeccu, 0x4809u, 0xbea3cf79bc991e37uL)), out.ptr))
            out.value
        }
    
        val requestNotSupported: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGattProtocolErrorStatics_11(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattProtocolError", guidOf(0xca46c5c5u, 0xeccu, 0x4809u, 0xbea3cf79bc991e37uL)), out.ptr))
            out.value
        }
    
        val invalidOffset: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGattProtocolErrorStatics_12(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattProtocolError", guidOf(0xca46c5c5u, 0xeccu, 0x4809u, 0xbea3cf79bc991e37uL)), out.ptr))
            out.value
        }
    
        val insufficientAuthorization: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGattProtocolErrorStatics_13(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattProtocolError", guidOf(0xca46c5c5u, 0xeccu, 0x4809u, 0xbea3cf79bc991e37uL)), out.ptr))
            out.value
        }
    
        val prepareQueueFull: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGattProtocolErrorStatics_14(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattProtocolError", guidOf(0xca46c5c5u, 0xeccu, 0x4809u, 0xbea3cf79bc991e37uL)), out.ptr))
            out.value
        }
    
        val attributeNotFound: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGattProtocolErrorStatics_15(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattProtocolError", guidOf(0xca46c5c5u, 0xeccu, 0x4809u, 0xbea3cf79bc991e37uL)), out.ptr))
            out.value
        }
    
        val attributeNotLong: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGattProtocolErrorStatics_16(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattProtocolError", guidOf(0xca46c5c5u, 0xeccu, 0x4809u, 0xbea3cf79bc991e37uL)), out.ptr))
            out.value
        }
    
        val insufficientEncryptionKeySize: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGattProtocolErrorStatics_17(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattProtocolError", guidOf(0xca46c5c5u, 0xeccu, 0x4809u, 0xbea3cf79bc991e37uL)), out.ptr))
            out.value
        }
    
        val invalidAttributeValueLength: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGattProtocolErrorStatics_18(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattProtocolError", guidOf(0xca46c5c5u, 0xeccu, 0x4809u, 0xbea3cf79bc991e37uL)), out.ptr))
            out.value
        }
    
        val unlikelyError: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGattProtocolErrorStatics_19(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattProtocolError", guidOf(0xca46c5c5u, 0xeccu, 0x4809u, 0xbea3cf79bc991e37uL)), out.ptr))
            out.value
        }
    
        val insufficientEncryption: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGattProtocolErrorStatics_20(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattProtocolError", guidOf(0xca46c5c5u, 0xeccu, 0x4809u, 0xbea3cf79bc991e37uL)), out.ptr))
            out.value
        }
    
        val unsupportedGroupType: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGattProtocolErrorStatics_21(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattProtocolError", guidOf(0xca46c5c5u, 0xeccu, 0x4809u, 0xbea3cf79bc991e37uL)), out.ptr))
            out.value
        }
    
        val insufficientResources: UByte get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGattProtocolErrorStatics_22(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattProtocolError", guidOf(0xca46c5c5u, 0xeccu, 0x4809u, 0xbea3cf79bc991e37uL)), out.ptr))
            out.value
        }
    
    }
}

private fun abiIGattReadClientCharacteristicConfigurationDescriptorResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattReadClientCharacteristicConfigurationDescriptorResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattReadClientCharacteristicConfigurationDescriptorResult2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GattReadClientCharacteristicConfigurationDescriptorResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGattReadClientCharacteristicConfigurationDescriptorResult_6(ptr, out.ptr))
        out.value
    }
    val clientCharacteristicConfigurationDescriptor: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGattReadClientCharacteristicConfigurationDescriptorResult_7(ptr, out.ptr))
        out.value
    }
    val protocolError: windows.devices.bluetooth.genericattributeprofile.IReference_UInt8? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattReadClientCharacteristicConfigurationDescriptorResult2_6(query(this@GattReadClientCharacteristicConfigurationDescriptorResult.ptr, guidOf(0x1bf1a59du, 0xba4du, 0x4622u, 0x8651f4ee150d0a5duL)), out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.IReference_UInt8(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x63a66f09u, 0x1aeau, 0x4c4cu, 0xa50f97bae474b348uL)
    }
}

private fun abiIGattReadRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattReadRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattReadRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattReadRequest_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattReadRequest_12(self: COpaquePointer?, a0: UByte): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class GattReadRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val offset: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIGattReadRequest_6(ptr, out.ptr))
        out.value
    }
    val length: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIGattReadRequest_7(ptr, out.ptr))
        out.value
    }
    val state: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGattReadRequest_8(ptr, out.ptr))
        out.value
    }
    fun onStateChanged(handler: (windows.devices.bluetooth.genericattributeprofile.GattReadRequest?, windows.devices.bluetooth.genericattributeprofile.GattRequestStateChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0x246e199u, 0x5199u, 0x5bdbu, 0x919d8544ce30fd71uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.bluetooth.genericattributeprofile.GattReadRequest(it) }
            val p1 = lent(a1) { windows.devices.bluetooth.genericattributeprofile.GattRequestStateChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun respondWithValue(value0: Inspectable?): Unit = memScoped {
        val q0 = value0?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        checkHresult(abiIGattReadRequest_11(ptr, q0))
        Unit
    }
    fun respondWithProtocolError(protocolError: UByte): Unit = memScoped {
        checkHresult(abiIGattReadRequest_12(ptr, protocolError))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf1dd6535u, 0x6acdu, 0x42a6u, 0xa4bbd789dae0043euL)
    }
}

private fun abiIGattReadRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattReadRequestedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_GattReadRequest: CValue<GUID> get() = guidOf(0x4732cec2u, 0xd943u, 0x5cebu, 0x82818d54a21b9a45uL)

private fun abiIGattReadRequestedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GattReadRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val session: windows.devices.bluetooth.genericattributeprofile.GattSession? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattReadRequestedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattSession(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattReadRequestedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }
    suspend fun getRequestAsync(): windows.devices.bluetooth.genericattributeprofile.GattReadRequest? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGattReadRequestedEventArgs_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x31823848u, 0x3ab2u, 0x547au, 0x8303964dcc377c9cuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattReadRequest(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x93497243u, 0xf39cu, 0x484bu, 0x8ab6996ba486cfa3uL)
    }
}

private fun abiIGattReadResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattReadResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattReadResult2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GattReadResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGattReadResult_6(ptr, out.ptr))
        out.value
    }
    val value: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattReadResult_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val protocolError: windows.devices.bluetooth.genericattributeprofile.IReference_UInt8? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattReadResult2_6(query(this@GattReadResult.ptr, guidOf(0xa10f50a0u, 0xfb43u, 0x48afu, 0xbaaa638a5c6329feuL)), out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.IReference_UInt8(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x63a66f08u, 0x1aeau, 0x4c4cu, 0xa50f97bae474b348uL)
    }
}

private fun abiIGattReliableWriteTransaction_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIGattReliableWriteTransaction_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattReliableWriteTransaction2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GattReliableWriteTransaction(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.Bluetooth.GenericAttributeProfile.GattReliableWriteTransaction"))
    fun writeValue(characteristic: windows.devices.bluetooth.genericattributeprofile.GattCharacteristic?, value0: Inspectable?): Unit = memScoped {
        val q1 = value0?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        checkHresult(abiIGattReliableWriteTransaction_6(ptr, characteristic?.ptr, q1))
        Unit
    }
    suspend fun commitAsync(): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGattReliableWriteTransaction_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x2154117au, 0x978du, 0x59dbu, 0x99cf6b690cb3389buL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun commitWithResultAsync(): windows.devices.bluetooth.genericattributeprofile.GattWriteResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGattReliableWriteTransaction2_6(query(this@GattReliableWriteTransaction.ptr, guidOf(0x51113987u, 0xef12u, 0x462fu, 0x9fb2a1a43a679416uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x6fa8c9c3u, 0xff7eu, 0x5fa1u, 0xa2f32714cf04b899uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattWriteResult(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x63a66f07u, 0x1aeau, 0x4c4cu, 0xa50f97bae474b348uL)
    }
}

object GattRequestState {
    const val Pending: Int = 0
    const val Completed: Int = 1
    const val Canceled: Int = 2
}

private fun abiIGattRequestStateChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattRequestStateChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GattRequestStateChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val state: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGattRequestStateChangedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val error: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGattRequestStateChangedEventArgs_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe834d92cu, 0x27beu, 0x44b3u, 0x9d0d4fc6e808dd3fuL)
    }
}

private fun abiIGattServiceProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattServiceProvider_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattServiceProvider_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIGattServiceProvider_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattServiceProvider_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIGattServiceProvider2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GattServiceProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    val service: windows.devices.bluetooth.genericattributeprofile.GattLocalService? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattServiceProvider_6(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattLocalService(it) }
    }
    val advertisementStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGattServiceProvider_7(ptr, out.ptr))
        out.value
    }
    fun onAdvertisementStatusChanged(handler: (windows.devices.bluetooth.genericattributeprofile.GattServiceProvider?, windows.devices.bluetooth.genericattributeprofile.GattServiceProviderAdvertisementStatusChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x56ce41b0u, 0x2570u, 0x50d3u, 0xa1b17e4167e1fde7uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.bluetooth.genericattributeprofile.GattServiceProvider(it) }
            val p1 = lent(a1) { windows.devices.bluetooth.genericattributeprofile.GattServiceProviderAdvertisementStatusChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun startAdvertising(): Unit = memScoped {
        checkHresult(abiIGattServiceProvider_10(ptr))
        Unit
    }
    fun startAdvertising(parameters: windows.devices.bluetooth.genericattributeprofile.GattServiceProviderAdvertisingParameters?): Unit = memScoped {
        checkHresult(abiIGattServiceProvider_11(ptr, parameters?.ptr))
        Unit
    }
    fun stopAdvertising(): Unit = memScoped {
        checkHresult(abiIGattServiceProvider_12(ptr))
        Unit
    }
    fun updateAdvertisingParameters(parameters: windows.devices.bluetooth.genericattributeprofile.GattServiceProviderAdvertisingParameters?): Unit = memScoped {
        checkHresult(abiIGattServiceProvider2_6(query(this@GattServiceProvider.ptr, guidOf(0x9ef531a9u, 0xcf12u, 0x59a3u, 0xa81c362f4aabaacfuL)), parameters?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7822b3cdu, 0x2889u, 0x4f86u, 0xa0513f0aed1c2760uL)
    }
}

object GattServiceProviderAdvertisementStatus {
    const val Created: Int = 0
    const val Stopped: Int = 1
    const val Started: Int = 2
    const val Aborted: Int = 3
    const val StartedWithoutAllAdvertisementData: Int = 4
}

private fun abiIGattServiceProviderAdvertisementStatusChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattServiceProviderAdvertisementStatusChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GattServiceProviderAdvertisementStatusChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val error: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGattServiceProviderAdvertisementStatusChangedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGattServiceProviderAdvertisementStatusChangedEventArgs_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x59a5aa65u, 0xfa21u, 0x4ffcu, 0xb15504d928012686uL)
    }
}

private fun abiIGattServiceProviderAdvertisingParameters_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattServiceProviderAdvertisingParameters_6(self: COpaquePointer?, a0: UByte): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIGattServiceProviderAdvertisingParameters_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattServiceProviderAdvertisingParameters_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIGattServiceProviderAdvertisingParameters2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattServiceProviderAdvertisingParameters2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattServiceProviderAdvertisingParameters3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattServiceProviderAdvertisingParameters3_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIGattServiceProviderAdvertisingParameters3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattServiceProviderAdvertisingParameters3_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class GattServiceProviderAdvertisingParameters(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.Bluetooth.GenericAttributeProfile.GattServiceProviderAdvertisingParameters"))
    var isConnectable: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGattServiceProviderAdvertisingParameters_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIGattServiceProviderAdvertisingParameters_6(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isDiscoverable: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGattServiceProviderAdvertisingParameters_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIGattServiceProviderAdvertisingParameters_8(ptr, (if (value) 1 else 0).toUByte()))
        }
    var serviceData: windows.storage.streams.IBuffer?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattServiceProviderAdvertisingParameters2_7(query(this@GattServiceProviderAdvertisingParameters.ptr, guidOf(0xff68468du, 0xca92u, 0x4434u, 0x97430e90988ad879uL)), out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            checkHresult(abiIGattServiceProviderAdvertisingParameters2_6(query(this@GattServiceProviderAdvertisingParameters.ptr, guidOf(0xff68468du, 0xca92u, 0x4434u, 0x97430e90988ad879uL)), q0))
        }
    var useLowEnergyUncoded1MPhyAsSecondaryPhy: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGattServiceProviderAdvertisingParameters3_6(query(this@GattServiceProviderAdvertisingParameters.ptr, guidOf(0xa23546b2u, 0xb216u, 0x5929u, 0x9055f1313dd53e2auL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIGattServiceProviderAdvertisingParameters3_7(query(this@GattServiceProviderAdvertisingParameters.ptr, guidOf(0xa23546b2u, 0xb216u, 0x5929u, 0x9055f1313dd53e2auL)), (if (value) 1 else 0).toUByte()))
        }
    var useLowEnergyUncoded2MPhyAsSecondaryPhy: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGattServiceProviderAdvertisingParameters3_8(query(this@GattServiceProviderAdvertisingParameters.ptr, guidOf(0xa23546b2u, 0xb216u, 0x5929u, 0x9055f1313dd53e2auL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIGattServiceProviderAdvertisingParameters3_9(query(this@GattServiceProviderAdvertisingParameters.ptr, guidOf(0xa23546b2u, 0xb216u, 0x5929u, 0x9055f1313dd53e2auL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2ce31abu, 0x6315u, 0x4c22u, 0x9bd7781dbc3d8d82uL)
    }
}

private fun abiIGattServiceProviderResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattServiceProviderResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GattServiceProviderResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val error: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGattServiceProviderResult_6(ptr, out.ptr))
        out.value
    }
    val serviceProvider: windows.devices.bluetooth.genericattributeprofile.GattServiceProvider? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattServiceProviderResult_7(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattServiceProvider(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x764696d8u, 0xc53eu, 0x428cu, 0x8a4867afe02c3ae6uL)
    }
}

class GattServiceUuids(ptr: COpaquePointer) : Inspectable(ptr) {
}

private fun abiIGattSession_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattSession_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattSession_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattSession_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIGattSession_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattSession_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_GattSession: CValue<GUID> get() = guidOf(0x6d40b467u, 0x46b9u, 0x516fu, 0x8208db23b786ea48uL)

private fun abiIGattSessionStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class GattSession(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceId: windows.devices.bluetooth.BluetoothDeviceId? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattSession_6(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.BluetoothDeviceId(it) }
    }
    val canMaintainConnection: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGattSession_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var maintainConnection: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGattSession_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIGattSession_8(ptr, (if (value) 1 else 0).toUByte()))
        }
    val maxPduSize: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIGattSession_10(ptr, out.ptr))
        out.value
    }
    val sessionStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGattSession_11(ptr, out.ptr))
        out.value
    }
    fun onMaxPduSizeChanged(handler: (windows.devices.bluetooth.genericattributeprofile.GattSession?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0x6c7ec2ecu, 0x9f00u, 0x5ea0u, 0x9a0860e5070bcf03uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.bluetooth.genericattributeprofile.GattSession(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onSessionStatusChanged(handler: (windows.devices.bluetooth.genericattributeprofile.GattSession?, windows.devices.bluetooth.genericattributeprofile.GattSessionStatusChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0xe1210f2u, 0x7b6fu, 0x543eu, 0x8adba61d34ab535duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.bluetooth.genericattributeprofile.GattSession(it) }
            val p1 = lent(a1) { windows.devices.bluetooth.genericattributeprofile.GattSessionStatusChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_5256(query(this@GattSession.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd23b5143u, 0xe04eu, 0x4c24u, 0x999c9c256f9856b1uL)
        suspend fun fromDeviceIdAsync(deviceId: windows.devices.bluetooth.BluetoothDeviceId?): windows.devices.bluetooth.genericattributeprofile.GattSession? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIGattSessionStatics_6(factory("Windows.Devices.Bluetooth.GenericAttributeProfile.GattSession", guidOf(0x2e65b95cu, 0x539fu, 0x4db7u, 0x82a873bdbbf73ebfuL)), deviceId?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xcae01a28u, 0xfd33u, 0x542eu, 0xa5ad3d878f73db90uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattSession(it) }
                }
            }
        }
    
    }
}

object GattSessionStatus {
    const val Closed: Int = 0
    const val Active: Int = 1
}

private fun abiIGattSessionStatusChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattSessionStatusChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GattSessionStatusChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val error: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGattSessionStatusChangedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGattSessionStatusChangedEventArgs_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7605b72eu, 0x837fu, 0x404cu, 0xab343163f39ddf32uL)
    }
}

object GattSharingMode {
    const val Unspecified: Int = 0
    const val Exclusive: Int = 1
    const val SharedReadOnly: Int = 2
    const val SharedReadAndWrite: Int = 3
}

private fun abiIGattSubscribedClient_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattSubscribedClient_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GattSubscribedClient(ptr: COpaquePointer) : Inspectable(ptr) {
    val session: windows.devices.bluetooth.genericattributeprofile.GattSession? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattSubscribedClient_6(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattSession(it) }
    }
    val maxNotificationSize: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIGattSubscribedClient_7(ptr, out.ptr))
        out.value
    }
    fun onMaxNotificationSizeChanged(handler: (windows.devices.bluetooth.genericattributeprofile.GattSubscribedClient?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x9c17a110u, 0x806du, 0x594bu, 0xb33ded280bbf27e5uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.bluetooth.genericattributeprofile.GattSubscribedClient(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x736e9001u, 0x15a4u, 0x4ec2u, 0x9248e3f20d463be9uL)
    }
}

private fun abiIGattValueChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattValueChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GattValueChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val characteristicValue: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattValueChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val timestamp: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIGattValueChangedEventArgs_7(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd21bdb54u, 0x6e3u, 0x4ed8u, 0xa263acfac8ba7313uL)
    }
}

object GattWriteOption {
    const val WriteWithResponse: Int = 0
    const val WriteWithoutResponse: Int = 1
}

private fun abiIGattWriteRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattWriteRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattWriteRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattWriteRequest_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattWriteRequest_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIGattWriteRequest_13(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class GattWriteRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattWriteRequest_6(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val offset: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIGattWriteRequest_7(ptr, out.ptr))
        out.value
    }
    val option: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGattWriteRequest_8(ptr, out.ptr))
        out.value
    }
    val state: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGattWriteRequest_9(ptr, out.ptr))
        out.value
    }
    fun onStateChanged(handler: (windows.devices.bluetooth.genericattributeprofile.GattWriteRequest?, windows.devices.bluetooth.genericattributeprofile.GattRequestStateChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x7744c6bcu, 0xcdcdu, 0x5283u, 0x9e4f2e21b49a2ef2uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.bluetooth.genericattributeprofile.GattWriteRequest(it) }
            val p1 = lent(a1) { windows.devices.bluetooth.genericattributeprofile.GattRequestStateChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun respond(): Unit = memScoped {
        checkHresult(abiIGattWriteRequest_12(ptr))
        Unit
    }
    fun respondWithProtocolError(protocolError: UByte): Unit = memScoped {
        checkHresult(abiIGattWriteRequest_13(ptr, protocolError))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaeb6a9edu, 0xde2fu, 0x4fc2u, 0xa9a894ea7844f13duL)
    }
}

private fun abiIGattWriteRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattWriteRequestedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_GattWriteRequest: CValue<GUID> get() = guidOf(0xfb8b3c18u, 0x2f60u, 0x5b43u, 0xb773146045816e03uL)

private fun abiIGattWriteRequestedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GattWriteRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val session: windows.devices.bluetooth.genericattributeprofile.GattSession? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattWriteRequestedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattSession(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattWriteRequestedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }
    suspend fun getRequestAsync(): windows.devices.bluetooth.genericattributeprofile.GattWriteRequest? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGattWriteRequestedEventArgs_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x25b737f6u, 0x30ffu, 0x558eu, 0xba16b564c45fdc06uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.bluetooth.genericattributeprofile.GattWriteRequest(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2dec8bbeu, 0xa73au, 0x471au, 0x94d5037deadd0806uL)
    }
}

private fun abiIGattWriteResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGattWriteResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GattWriteResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGattWriteResult_6(ptr, out.ptr))
        out.value
    }
    val protocolError: windows.devices.bluetooth.genericattributeprofile.IReference_UInt8? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGattWriteResult_7(ptr, out.ptr))
        out.value?.let { windows.devices.bluetooth.genericattributeprofile.IReference_UInt8(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4991ddb1u, 0xcb2bu, 0x44f7u, 0x99fcd29a2871dc9buL)
    }
}

