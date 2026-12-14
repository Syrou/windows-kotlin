@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.usb

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIUsbBulkInEndpointDescriptor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbBulkInEndpointDescriptor_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbBulkInEndpointDescriptor_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UsbBulkInEndpointDescriptor(ptr: COpaquePointer) : Inspectable(ptr) {
    val maxPacketSize: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIUsbBulkInEndpointDescriptor_6(ptr, out.ptr))
        out.value
    }
    val endpointNumber: UByte get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUsbBulkInEndpointDescriptor_7(ptr, out.ptr))
        out.value
    }
    val pipe: windows.devices.usb.UsbBulkInPipe? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUsbBulkInEndpointDescriptor_8(ptr, out.ptr))
        out.value?.let { windows.devices.usb.UsbBulkInPipe(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c6e4846u, 0x6cfu, 0x42a9u, 0x9dc2971c1b14b6e3uL)
    }
}

private fun abiIUsbBulkInPipe_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbBulkInPipe_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbBulkInPipe_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbBulkInPipe_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbBulkInPipe_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIUsbBulkInPipe_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUsbBulkInPipe_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UsbBulkInPipe(ptr: COpaquePointer) : Inspectable(ptr) {
    val maxTransferSizeBytes: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIUsbBulkInPipe_6(ptr, out.ptr))
        out.value
    }
    val endpointDescriptor: windows.devices.usb.UsbBulkInEndpointDescriptor? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUsbBulkInPipe_7(ptr, out.ptr))
        out.value?.let { windows.devices.usb.UsbBulkInEndpointDescriptor(it) }
    }
    suspend fun clearStallAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUsbBulkInPipe_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    var readOptions: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIUsbBulkInPipe_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIUsbBulkInPipe_9(ptr, value))
        }
    fun flushBuffer(): Unit = memScoped {
        checkHresult(abiIUsbBulkInPipe_11(ptr))
        Unit
    }
    val inputStream: windows.storage.streams.IInputStream? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUsbBulkInPipe_12(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IInputStream(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf01d2d3bu, 0x4548u, 0x4d50u, 0xb326d82cdabe1220uL)
    }
}

private fun abiIUsbBulkOutEndpointDescriptor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbBulkOutEndpointDescriptor_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbBulkOutEndpointDescriptor_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UsbBulkOutEndpointDescriptor(ptr: COpaquePointer) : Inspectable(ptr) {
    val maxPacketSize: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIUsbBulkOutEndpointDescriptor_6(ptr, out.ptr))
        out.value
    }
    val endpointNumber: UByte get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUsbBulkOutEndpointDescriptor_7(ptr, out.ptr))
        out.value
    }
    val pipe: windows.devices.usb.UsbBulkOutPipe? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUsbBulkOutEndpointDescriptor_8(ptr, out.ptr))
        out.value?.let { windows.devices.usb.UsbBulkOutPipe(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2820847au, 0xffeeu, 0x4f60u, 0x9be1956cac3ecb65uL)
    }
}

private fun abiIUsbBulkOutPipe_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbBulkOutPipe_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbBulkOutPipe_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbBulkOutPipe_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIUsbBulkOutPipe_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UsbBulkOutPipe(ptr: COpaquePointer) : Inspectable(ptr) {
    val endpointDescriptor: windows.devices.usb.UsbBulkOutEndpointDescriptor? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUsbBulkOutPipe_6(ptr, out.ptr))
        out.value?.let { windows.devices.usb.UsbBulkOutEndpointDescriptor(it) }
    }
    suspend fun clearStallAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUsbBulkOutPipe_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    var writeOptions: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIUsbBulkOutPipe_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIUsbBulkOutPipe_8(ptr, value))
        }
    val outputStream: windows.storage.streams.IOutputStream? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUsbBulkOutPipe_10(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IOutputStream(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa8e9ee6eu, 0x115u, 0x45aau, 0x8b2137b225bccee7uL)
    }
}

val IID_IVectorView_UsbInterface: CValue<GUID> get() = guidOf(0x9c69ec7fu, 0x2e42u, 0x58cdu, 0xa74af4974811134duL)

private fun abiIVectorView_1_6_8692(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_8693(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_UsbInterface(ptr: COpaquePointer) : ComVector<windows.devices.usb.UsbInterface?>(ptr) {
    override operator fun get(index: UInt): windows.devices.usb.UsbInterface? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_8692(ptr, index, out.ptr))
        out.value?.let { windows.devices.usb.UsbInterface(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_8693(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9c69ec7fu, 0x2e42u, 0x58cdu, 0xa74af4974811134duL)
    }
}

private fun abiIUsbConfiguration_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbConfiguration_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_UsbDescriptor: CValue<GUID> get() = guidOf(0x5408baa2u, 0x291eu, 0x537au, 0xb61f137062f7ff7duL)

class IVectorView_UsbDescriptor(ptr: COpaquePointer) : ComVector<windows.devices.usb.UsbDescriptor?>(ptr) {
    override operator fun get(index: UInt): windows.devices.usb.UsbDescriptor? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_8692(ptr, index, out.ptr))
        out.value?.let { windows.devices.usb.UsbDescriptor(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_8693(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5408baa2u, 0x291eu, 0x537au, 0xb61f137062f7ff7duL)
    }
}

private fun abiIUsbConfiguration_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UsbConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {
    val usbInterfaces: windows.devices.usb.IVectorView_UsbInterface? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUsbConfiguration_6(ptr, out.ptr))
        out.value?.let { windows.devices.usb.IVectorView_UsbInterface(it) }
    }
    val configurationDescriptor: windows.devices.usb.UsbConfigurationDescriptor? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUsbConfiguration_7(ptr, out.ptr))
        out.value?.let { windows.devices.usb.UsbConfigurationDescriptor(it) }
    }
    val descriptors: windows.devices.usb.IVectorView_UsbDescriptor? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUsbConfiguration_8(ptr, out.ptr))
        out.value?.let { windows.devices.usb.IVectorView_UsbDescriptor(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x68177429u, 0x36a9u, 0x46d7u, 0xb873fc689251ec30uL)
    }
}

private fun abiIUsbConfigurationDescriptor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbConfigurationDescriptor_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbConfigurationDescriptor_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbConfigurationDescriptor_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbConfigurationDescriptorStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class UsbConfigurationDescriptor(ptr: COpaquePointer) : Inspectable(ptr) {
    val configurationValue: UByte get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUsbConfigurationDescriptor_6(ptr, out.ptr))
        out.value
    }
    val maxPowerMilliamps: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIUsbConfigurationDescriptor_7(ptr, out.ptr))
        out.value
    }
    val selfPowered: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUsbConfigurationDescriptor_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val remoteWakeup: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUsbConfigurationDescriptor_9(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2176d92u, 0xb442u, 0x407au, 0x82077d646c0385f3uL)
        fun parse(descriptor: windows.devices.usb.UsbDescriptor?): windows.devices.usb.UsbConfigurationDescriptor? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUsbConfigurationDescriptorStatics_7(factory("Windows.Devices.Usb.UsbConfigurationDescriptor", guidOf(0x424ced93u, 0xe740u, 0x40a1u, 0x92bdda120ea04914uL)), descriptor?.ptr, out.ptr))
            out.value?.let { windows.devices.usb.UsbConfigurationDescriptor(it) }
        }
    
    }
}

object UsbControlRecipient {
    const val Device: Int = 0
    const val SpecifiedInterface: Int = 1
    const val Endpoint: Int = 2
    const val Other: Int = 3
    const val DefaultInterface: Int = 4
}

private fun abiIUsbControlRequestType_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbControlRequestType_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUsbControlRequestType_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbControlRequestType_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUsbControlRequestType_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbControlRequestType_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUsbControlRequestType_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbControlRequestType_13(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class UsbControlRequestType(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.Usb.UsbControlRequestType"))
    var direction: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUsbControlRequestType_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIUsbControlRequestType_7(ptr, value))
        }
    var controlTransferType: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUsbControlRequestType_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIUsbControlRequestType_9(ptr, value))
        }
    var recipient: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUsbControlRequestType_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIUsbControlRequestType_11(ptr, value))
        }
    var asByte: UByte
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUsbControlRequestType_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIUsbControlRequestType_13(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8e9465a6u, 0xd73du, 0x46deu, 0x94beaae7f07c0f5cuL)
    }
}

object UsbControlTransferType {
    const val Standard: Int = 0
    const val Class: Int = 1
    const val Vendor: Int = 2
}

private fun abiIUsbDescriptor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbDescriptor_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbDescriptor_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UsbDescriptor(ptr: COpaquePointer) : Inspectable(ptr) {
    val length: UByte get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUsbDescriptor_6(ptr, out.ptr))
        out.value
    }
    val descriptorType: UByte get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUsbDescriptor_7(ptr, out.ptr))
        out.value
    }
    fun readDescriptorBuffer(buffer: Inspectable?): Unit = memScoped {
        val q0 = buffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        checkHresult(abiIUsbDescriptor_8(ptr, q0))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa89f216u, 0x5f9du, 0x4874u, 0x8904da9ad3f5528fuL)
    }
}

val IID_IAsyncOperation_UInt32: CValue<GUID> get() = guidOf(0xef60385fu, 0xbe78u, 0x584bu, 0xaaef7829ada2b0deuL)

private fun abiIUsbDevice_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIUsbDevice_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_IBuffer: CValue<GUID> get() = guidOf(0x3bee8834u, 0xb9a7u, 0x5a80u, 0xa7465ef097227878uL)

private fun abiIUsbDevice_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIUsbDevice_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUsbDevice_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbDevice_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbDevice_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosable_6_8720(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUsbDeviceStatics_8(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIUsbDeviceStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_UsbDevice: CValue<GUID> get() = guidOf(0x2138c5edu, 0xb71au, 0x5166u, 0x9948d55792748f5cuL)

private fun abiIUsbDeviceStatics_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class UsbDevice(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun sendControlOutTransferAsync(setupPacket: windows.devices.usb.UsbSetupPacket?, buffer: Inspectable?): UInt {
        val operation = memScoped {
            val q1 = buffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUsbDevice_6(ptr, setupPacket?.ptr, q1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x9343b6e7u, 0xe3d2u, 0x5e4au, 0xab2d2bce4919a6a4uL)) { op ->
            memScoped {
                val out = alloc<UIntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun sendControlOutTransferAsync(setupPacket: windows.devices.usb.UsbSetupPacket?): UInt {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUsbDevice_7(ptr, setupPacket?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x9343b6e7u, 0xe3d2u, 0x5e4au, 0xab2d2bce4919a6a4uL)) { op ->
            memScoped {
                val out = alloc<UIntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun sendControlInTransferAsync(setupPacket: windows.devices.usb.UsbSetupPacket?, buffer: Inspectable?): windows.storage.streams.IBuffer? {
        val operation = memScoped {
            val q1 = buffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUsbDevice_8(ptr, setupPacket?.ptr, q1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x51c3d2fdu, 0xb8a1u, 0x5620u, 0xb7467ee6d533aca3uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.streams.IBuffer(it) }
            }
        }
    }
    suspend fun sendControlInTransferAsync(setupPacket: windows.devices.usb.UsbSetupPacket?): windows.storage.streams.IBuffer? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUsbDevice_9(ptr, setupPacket?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x51c3d2fdu, 0xb8a1u, 0x5620u, 0xb7467ee6d533aca3uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.streams.IBuffer(it) }
            }
        }
    }
    val defaultInterface: windows.devices.usb.UsbInterface? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUsbDevice_10(ptr, out.ptr))
        out.value?.let { windows.devices.usb.UsbInterface(it) }
    }
    val deviceDescriptor: windows.devices.usb.UsbDeviceDescriptor? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUsbDevice_11(ptr, out.ptr))
        out.value?.let { windows.devices.usb.UsbDeviceDescriptor(it) }
    }
    val configuration: windows.devices.usb.UsbConfiguration? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUsbDevice_12(ptr, out.ptr))
        out.value?.let { windows.devices.usb.UsbConfiguration(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_8720(query(this@UsbDevice.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5249b992u, 0xc456u, 0x44d5u, 0xad5e24f5a089f63buL)
        fun getDeviceSelector(vendorId: UInt, productId: UInt): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUsbDeviceStatics_8(factory("Windows.Devices.Usb.UsbDevice", guidOf(0x66b85a2u, 0x9b7u, 0x4446u, 0x85026fe6dcaa7309uL)), vendorId, productId, out.ptr))
            takeHstring(out.value)
        }
    
        fun getDeviceClassSelector(usbClass: windows.devices.usb.UsbDeviceClass?): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUsbDeviceStatics_9(factory("Windows.Devices.Usb.UsbDevice", guidOf(0x66b85a2u, 0x9b7u, 0x4446u, 0x85026fe6dcaa7309uL)), usbClass?.ptr, out.ptr))
            takeHstring(out.value)
        }
    
        suspend fun fromIdAsync(deviceId: String): windows.devices.usb.UsbDevice? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIUsbDeviceStatics_10(factory("Windows.Devices.Usb.UsbDevice", guidOf(0x66b85a2u, 0x9b7u, 0x4446u, 0x85026fe6dcaa7309uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x7331254fu, 0x6cafu, 0x587du, 0x9c2a018c66d312dbuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.usb.UsbDevice(it) }
                }
            }
        }
    
    }
}

private fun abiIUsbDeviceClass_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbDeviceClass_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

val IID_IReference_UInt8: CValue<GUID> get() = guidOf(0xe5198cc8u, 0x2873u, 0x55f5u, 0xb0a184ff9e4aad62uL)

private fun abiIReference_1_6_8726(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_UInt8(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: UByte get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIReference_1_6_8726(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe5198cc8u, 0x2873u, 0x55f5u, 0xb0a184ff9e4aad62uL)
    }
}

private fun abiIUsbDeviceClass_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbDeviceClass_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbDeviceClass_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbDeviceClass_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UsbDeviceClass(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.Usb.UsbDeviceClass"))
    var classCode: UByte
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUsbDeviceClass_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIUsbDeviceClass_7(ptr, value))
        }
    var subclassCode: windows.devices.usb.IReference_UInt8?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUsbDeviceClass_8(ptr, out.ptr))
        out.value?.let { windows.devices.usb.IReference_UInt8(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xe5198cc8u, 0x2873u, 0x55f5u, 0xb0a184ff9e4aad62uL)) }
            checkHresult(abiIUsbDeviceClass_9(ptr, q0))
        }
    var protocolCode: windows.devices.usb.IReference_UInt8?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUsbDeviceClass_10(ptr, out.ptr))
        out.value?.let { windows.devices.usb.IReference_UInt8(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xe5198cc8u, 0x2873u, 0x55f5u, 0xb0a184ff9e4aad62uL)) }
            checkHresult(abiIUsbDeviceClass_11(ptr, q0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51942f9u, 0x845eu, 0x47ebu, 0xb12a38f2f617afe7uL)
    }
}

private fun abiIUsbDeviceClassesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbDeviceClassesStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbDeviceClassesStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbDeviceClassesStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbDeviceClassesStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbDeviceClassesStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbDeviceClassesStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbDeviceClassesStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbDeviceClassesStatics_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UsbDeviceClasses(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x686f955du, 0x9b92u, 0x4b30u, 0x9781c22c55ac35cbuL)
        val cdcControl: windows.devices.usb.UsbDeviceClass? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUsbDeviceClassesStatics_6(factory("Windows.Devices.Usb.UsbDeviceClasses", guidOf(0xb20b0527u, 0xc580u, 0x4599u, 0xa165981b4fd03230uL)), out.ptr))
            out.value?.let { windows.devices.usb.UsbDeviceClass(it) }
        }
    
        val physical: windows.devices.usb.UsbDeviceClass? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUsbDeviceClassesStatics_7(factory("Windows.Devices.Usb.UsbDeviceClasses", guidOf(0xb20b0527u, 0xc580u, 0x4599u, 0xa165981b4fd03230uL)), out.ptr))
            out.value?.let { windows.devices.usb.UsbDeviceClass(it) }
        }
    
        val personalHealthcare: windows.devices.usb.UsbDeviceClass? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUsbDeviceClassesStatics_8(factory("Windows.Devices.Usb.UsbDeviceClasses", guidOf(0xb20b0527u, 0xc580u, 0x4599u, 0xa165981b4fd03230uL)), out.ptr))
            out.value?.let { windows.devices.usb.UsbDeviceClass(it) }
        }
    
        val activeSync: windows.devices.usb.UsbDeviceClass? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUsbDeviceClassesStatics_9(factory("Windows.Devices.Usb.UsbDeviceClasses", guidOf(0xb20b0527u, 0xc580u, 0x4599u, 0xa165981b4fd03230uL)), out.ptr))
            out.value?.let { windows.devices.usb.UsbDeviceClass(it) }
        }
    
        val palmSync: windows.devices.usb.UsbDeviceClass? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUsbDeviceClassesStatics_10(factory("Windows.Devices.Usb.UsbDeviceClasses", guidOf(0xb20b0527u, 0xc580u, 0x4599u, 0xa165981b4fd03230uL)), out.ptr))
            out.value?.let { windows.devices.usb.UsbDeviceClass(it) }
        }
    
        val deviceFirmwareUpdate: windows.devices.usb.UsbDeviceClass? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUsbDeviceClassesStatics_11(factory("Windows.Devices.Usb.UsbDeviceClasses", guidOf(0xb20b0527u, 0xc580u, 0x4599u, 0xa165981b4fd03230uL)), out.ptr))
            out.value?.let { windows.devices.usb.UsbDeviceClass(it) }
        }
    
        val irda: windows.devices.usb.UsbDeviceClass? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUsbDeviceClassesStatics_12(factory("Windows.Devices.Usb.UsbDeviceClasses", guidOf(0xb20b0527u, 0xc580u, 0x4599u, 0xa165981b4fd03230uL)), out.ptr))
            out.value?.let { windows.devices.usb.UsbDeviceClass(it) }
        }
    
        val measurement: windows.devices.usb.UsbDeviceClass? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUsbDeviceClassesStatics_13(factory("Windows.Devices.Usb.UsbDeviceClasses", guidOf(0xb20b0527u, 0xc580u, 0x4599u, 0xa165981b4fd03230uL)), out.ptr))
            out.value?.let { windows.devices.usb.UsbDeviceClass(it) }
        }
    
        val vendorSpecific: windows.devices.usb.UsbDeviceClass? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUsbDeviceClassesStatics_14(factory("Windows.Devices.Usb.UsbDeviceClasses", guidOf(0xb20b0527u, 0xc580u, 0x4599u, 0xa165981b4fd03230uL)), out.ptr))
            out.value?.let { windows.devices.usb.UsbDeviceClass(it) }
        }
    
    }
}

private fun abiIUsbDeviceDescriptor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbDeviceDescriptor_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbDeviceDescriptor_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbDeviceDescriptor_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbDeviceDescriptor_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbDeviceDescriptor_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UsbDeviceDescriptor(ptr: COpaquePointer) : Inspectable(ptr) {
    val bcdUsb: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIUsbDeviceDescriptor_6(ptr, out.ptr))
        out.value
    }
    val maxPacketSize0: UByte get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUsbDeviceDescriptor_7(ptr, out.ptr))
        out.value
    }
    val vendorId: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIUsbDeviceDescriptor_8(ptr, out.ptr))
        out.value
    }
    val productId: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIUsbDeviceDescriptor_9(ptr, out.ptr))
        out.value
    }
    val bcdDeviceRevision: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIUsbDeviceDescriptor_10(ptr, out.ptr))
        out.value
    }
    val numberOfConfigurations: UByte get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUsbDeviceDescriptor_11(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1f48d1f6u, 0xba97u, 0x4322u, 0xb92cb5b189216588uL)
    }
}

private fun abiIUsbEndpointDescriptor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbEndpointDescriptor_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbEndpointDescriptor_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbEndpointDescriptor_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbEndpointDescriptor_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbEndpointDescriptor_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbEndpointDescriptor_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbEndpointDescriptorStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class UsbEndpointDescriptor(ptr: COpaquePointer) : Inspectable(ptr) {
    val endpointNumber: UByte get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUsbEndpointDescriptor_6(ptr, out.ptr))
        out.value
    }
    val direction: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUsbEndpointDescriptor_7(ptr, out.ptr))
        out.value
    }
    val endpointType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUsbEndpointDescriptor_8(ptr, out.ptr))
        out.value
    }
    val asBulkInEndpointDescriptor: windows.devices.usb.UsbBulkInEndpointDescriptor? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUsbEndpointDescriptor_9(ptr, out.ptr))
        out.value?.let { windows.devices.usb.UsbBulkInEndpointDescriptor(it) }
    }
    val asInterruptInEndpointDescriptor: windows.devices.usb.UsbInterruptInEndpointDescriptor? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUsbEndpointDescriptor_10(ptr, out.ptr))
        out.value?.let { windows.devices.usb.UsbInterruptInEndpointDescriptor(it) }
    }
    val asBulkOutEndpointDescriptor: windows.devices.usb.UsbBulkOutEndpointDescriptor? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUsbEndpointDescriptor_11(ptr, out.ptr))
        out.value?.let { windows.devices.usb.UsbBulkOutEndpointDescriptor(it) }
    }
    val asInterruptOutEndpointDescriptor: windows.devices.usb.UsbInterruptOutEndpointDescriptor? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUsbEndpointDescriptor_12(ptr, out.ptr))
        out.value?.let { windows.devices.usb.UsbInterruptOutEndpointDescriptor(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b4862d9u, 0x8df7u, 0x4b40u, 0xac83578f139f0575uL)
        fun parse(descriptor: windows.devices.usb.UsbDescriptor?): windows.devices.usb.UsbEndpointDescriptor? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUsbEndpointDescriptorStatics_7(factory("Windows.Devices.Usb.UsbEndpointDescriptor", guidOf(0xc890b201u, 0x9a6au, 0x495eu, 0xa82c295b9e708106uL)), descriptor?.ptr, out.ptr))
            out.value?.let { windows.devices.usb.UsbEndpointDescriptor(it) }
        }
    
    }
}

object UsbEndpointType {
    const val Control: Int = 0
    const val Isochronous: Int = 1
    const val Bulk: Int = 2
    const val Interrupt: Int = 3
}

val IID_IVectorView_UsbBulkInPipe: CValue<GUID> get() = guidOf(0xa93c84bcu, 0x6484u, 0x5959u, 0xb61a703cc7115f6fuL)

class IVectorView_UsbBulkInPipe(ptr: COpaquePointer) : ComVector<windows.devices.usb.UsbBulkInPipe?>(ptr) {
    override operator fun get(index: UInt): windows.devices.usb.UsbBulkInPipe? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_8692(ptr, index, out.ptr))
        out.value?.let { windows.devices.usb.UsbBulkInPipe(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_8693(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa93c84bcu, 0x6484u, 0x5959u, 0xb61a703cc7115f6fuL)
    }
}

private fun abiIUsbInterface_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_UsbInterruptInPipe: CValue<GUID> get() = guidOf(0x37469574u, 0xb4c5u, 0x5ba0u, 0x9616894dd822ff5buL)

class IVectorView_UsbInterruptInPipe(ptr: COpaquePointer) : ComVector<windows.devices.usb.UsbInterruptInPipe?>(ptr) {
    override operator fun get(index: UInt): windows.devices.usb.UsbInterruptInPipe? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_8692(ptr, index, out.ptr))
        out.value?.let { windows.devices.usb.UsbInterruptInPipe(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_8693(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x37469574u, 0xb4c5u, 0x5ba0u, 0x9616894dd822ff5buL)
    }
}

private fun abiIUsbInterface_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_UsbBulkOutPipe: CValue<GUID> get() = guidOf(0xa873512u, 0x15f1u, 0x5e8eu, 0xa72a045cfd7a5e83uL)

class IVectorView_UsbBulkOutPipe(ptr: COpaquePointer) : ComVector<windows.devices.usb.UsbBulkOutPipe?>(ptr) {
    override operator fun get(index: UInt): windows.devices.usb.UsbBulkOutPipe? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_8692(ptr, index, out.ptr))
        out.value?.let { windows.devices.usb.UsbBulkOutPipe(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_8693(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa873512u, 0x15f1u, 0x5e8eu, 0xa72a045cfd7a5e83uL)
    }
}

private fun abiIUsbInterface_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_UsbInterruptOutPipe: CValue<GUID> get() = guidOf(0x748196c8u, 0x83bfu, 0x5ec3u, 0x8d28a3112b3ee3ccuL)

class IVectorView_UsbInterruptOutPipe(ptr: COpaquePointer) : ComVector<windows.devices.usb.UsbInterruptOutPipe?>(ptr) {
    override operator fun get(index: UInt): windows.devices.usb.UsbInterruptOutPipe? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_8692(ptr, index, out.ptr))
        out.value?.let { windows.devices.usb.UsbInterruptOutPipe(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_8693(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x748196c8u, 0x83bfu, 0x5ec3u, 0x8d28a3112b3ee3ccuL)
    }
}

private fun abiIUsbInterface_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_UsbInterfaceSetting: CValue<GUID> get() = guidOf(0x71194af7u, 0x77c2u, 0x54d5u, 0xa116287f0b7fd53fuL)

class IVectorView_UsbInterfaceSetting(ptr: COpaquePointer) : ComVector<windows.devices.usb.UsbInterfaceSetting?>(ptr) {
    override operator fun get(index: UInt): windows.devices.usb.UsbInterfaceSetting? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_8692(ptr, index, out.ptr))
        out.value?.let { windows.devices.usb.UsbInterfaceSetting(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_8693(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x71194af7u, 0x77c2u, 0x54d5u, 0xa116287f0b7fd53fuL)
    }
}

private fun abiIUsbInterface_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbInterface_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbInterface_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UsbInterface(ptr: COpaquePointer) : Inspectable(ptr) {
    val bulkInPipes: windows.devices.usb.IVectorView_UsbBulkInPipe? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUsbInterface_6(ptr, out.ptr))
        out.value?.let { windows.devices.usb.IVectorView_UsbBulkInPipe(it) }
    }
    val interruptInPipes: windows.devices.usb.IVectorView_UsbInterruptInPipe? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUsbInterface_7(ptr, out.ptr))
        out.value?.let { windows.devices.usb.IVectorView_UsbInterruptInPipe(it) }
    }
    val bulkOutPipes: windows.devices.usb.IVectorView_UsbBulkOutPipe? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUsbInterface_8(ptr, out.ptr))
        out.value?.let { windows.devices.usb.IVectorView_UsbBulkOutPipe(it) }
    }
    val interruptOutPipes: windows.devices.usb.IVectorView_UsbInterruptOutPipe? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUsbInterface_9(ptr, out.ptr))
        out.value?.let { windows.devices.usb.IVectorView_UsbInterruptOutPipe(it) }
    }
    val interfaceSettings: windows.devices.usb.IVectorView_UsbInterfaceSetting? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUsbInterface_10(ptr, out.ptr))
        out.value?.let { windows.devices.usb.IVectorView_UsbInterfaceSetting(it) }
    }
    val interfaceNumber: UByte get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUsbInterface_11(ptr, out.ptr))
        out.value
    }
    val descriptors: windows.devices.usb.IVectorView_UsbDescriptor? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUsbInterface_12(ptr, out.ptr))
        out.value?.let { windows.devices.usb.IVectorView_UsbDescriptor(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa0322b95u, 0x7f47u, 0x48abu, 0xa727678c25be2112uL)
    }
}

private fun abiIUsbInterfaceDescriptor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbInterfaceDescriptor_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbInterfaceDescriptor_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbInterfaceDescriptor_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbInterfaceDescriptor_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbInterfaceDescriptorStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class UsbInterfaceDescriptor(ptr: COpaquePointer) : Inspectable(ptr) {
    val classCode: UByte get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUsbInterfaceDescriptor_6(ptr, out.ptr))
        out.value
    }
    val subclassCode: UByte get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUsbInterfaceDescriptor_7(ptr, out.ptr))
        out.value
    }
    val protocolCode: UByte get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUsbInterfaceDescriptor_8(ptr, out.ptr))
        out.value
    }
    val alternateSettingNumber: UByte get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUsbInterfaceDescriptor_9(ptr, out.ptr))
        out.value
    }
    val interfaceNumber: UByte get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUsbInterfaceDescriptor_10(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x199670c7u, 0xb7eeu, 0x4f90u, 0x8cd594a2e257598auL)
        fun parse(descriptor: windows.devices.usb.UsbDescriptor?): windows.devices.usb.UsbInterfaceDescriptor? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUsbInterfaceDescriptorStatics_7(factory("Windows.Devices.Usb.UsbInterfaceDescriptor", guidOf(0xe34a9ff5u, 0x77d6u, 0x48b6u, 0xb0be16c6422316feuL)), descriptor?.ptr, out.ptr))
            out.value?.let { windows.devices.usb.UsbInterfaceDescriptor(it) }
        }
    
    }
}

val IID_IVectorView_UsbBulkInEndpointDescriptor: CValue<GUID> get() = guidOf(0x9c69ac78u, 0x309eu, 0x5763u, 0xaf269706ffa47ec0uL)

class IVectorView_UsbBulkInEndpointDescriptor(ptr: COpaquePointer) : ComVector<windows.devices.usb.UsbBulkInEndpointDescriptor?>(ptr) {
    override operator fun get(index: UInt): windows.devices.usb.UsbBulkInEndpointDescriptor? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_8692(ptr, index, out.ptr))
        out.value?.let { windows.devices.usb.UsbBulkInEndpointDescriptor(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_8693(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9c69ac78u, 0x309eu, 0x5763u, 0xaf269706ffa47ec0uL)
    }
}

private fun abiIUsbInterfaceSetting_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_UsbInterruptInEndpointDescriptor: CValue<GUID> get() = guidOf(0x3fc7f890u, 0x218eu, 0x5057u, 0x904d6387c591cc93uL)

class IVectorView_UsbInterruptInEndpointDescriptor(ptr: COpaquePointer) : ComVector<windows.devices.usb.UsbInterruptInEndpointDescriptor?>(ptr) {
    override operator fun get(index: UInt): windows.devices.usb.UsbInterruptInEndpointDescriptor? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_8692(ptr, index, out.ptr))
        out.value?.let { windows.devices.usb.UsbInterruptInEndpointDescriptor(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_8693(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3fc7f890u, 0x218eu, 0x5057u, 0x904d6387c591cc93uL)
    }
}

private fun abiIUsbInterfaceSetting_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_UsbBulkOutEndpointDescriptor: CValue<GUID> get() = guidOf(0x22a53676u, 0xa3eau, 0x5dcdu, 0xbb39b28a5327c4a3uL)

class IVectorView_UsbBulkOutEndpointDescriptor(ptr: COpaquePointer) : ComVector<windows.devices.usb.UsbBulkOutEndpointDescriptor?>(ptr) {
    override operator fun get(index: UInt): windows.devices.usb.UsbBulkOutEndpointDescriptor? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_8692(ptr, index, out.ptr))
        out.value?.let { windows.devices.usb.UsbBulkOutEndpointDescriptor(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_8693(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x22a53676u, 0xa3eau, 0x5dcdu, 0xbb39b28a5327c4a3uL)
    }
}

private fun abiIUsbInterfaceSetting_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_UsbInterruptOutEndpointDescriptor: CValue<GUID> get() = guidOf(0x984e7e15u, 0xc5acu, 0x5140u, 0xa3c0b583190085d7uL)

class IVectorView_UsbInterruptOutEndpointDescriptor(ptr: COpaquePointer) : ComVector<windows.devices.usb.UsbInterruptOutEndpointDescriptor?>(ptr) {
    override operator fun get(index: UInt): windows.devices.usb.UsbInterruptOutEndpointDescriptor? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_8692(ptr, index, out.ptr))
        out.value?.let { windows.devices.usb.UsbInterruptOutEndpointDescriptor(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_8693(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x984e7e15u, 0xc5acu, 0x5140u, 0xa3c0b583190085d7uL)
    }
}

private fun abiIUsbInterfaceSetting_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbInterfaceSetting_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbInterfaceSetting_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbInterfaceSetting_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbInterfaceSetting_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UsbInterfaceSetting(ptr: COpaquePointer) : Inspectable(ptr) {
    val bulkInEndpoints: windows.devices.usb.IVectorView_UsbBulkInEndpointDescriptor? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUsbInterfaceSetting_6(ptr, out.ptr))
        out.value?.let { windows.devices.usb.IVectorView_UsbBulkInEndpointDescriptor(it) }
    }
    val interruptInEndpoints: windows.devices.usb.IVectorView_UsbInterruptInEndpointDescriptor? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUsbInterfaceSetting_7(ptr, out.ptr))
        out.value?.let { windows.devices.usb.IVectorView_UsbInterruptInEndpointDescriptor(it) }
    }
    val bulkOutEndpoints: windows.devices.usb.IVectorView_UsbBulkOutEndpointDescriptor? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUsbInterfaceSetting_8(ptr, out.ptr))
        out.value?.let { windows.devices.usb.IVectorView_UsbBulkOutEndpointDescriptor(it) }
    }
    val interruptOutEndpoints: windows.devices.usb.IVectorView_UsbInterruptOutEndpointDescriptor? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUsbInterfaceSetting_9(ptr, out.ptr))
        out.value?.let { windows.devices.usb.IVectorView_UsbInterruptOutEndpointDescriptor(it) }
    }
    val selected: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUsbInterfaceSetting_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun selectSettingAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUsbInterfaceSetting_11(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    val interfaceDescriptor: windows.devices.usb.UsbInterfaceDescriptor? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUsbInterfaceSetting_12(ptr, out.ptr))
        out.value?.let { windows.devices.usb.UsbInterfaceDescriptor(it) }
    }
    val descriptors: windows.devices.usb.IVectorView_UsbDescriptor? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUsbInterfaceSetting_13(ptr, out.ptr))
        out.value?.let { windows.devices.usb.IVectorView_UsbDescriptor(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1827bba7u, 0x8da7u, 0x4af7u, 0x8f4c7f3032e781f5uL)
    }
}

private fun abiIUsbInterruptInEndpointDescriptor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbInterruptInEndpointDescriptor_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbInterruptInEndpointDescriptor_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbInterruptInEndpointDescriptor_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UsbInterruptInEndpointDescriptor(ptr: COpaquePointer) : Inspectable(ptr) {
    val maxPacketSize: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIUsbInterruptInEndpointDescriptor_6(ptr, out.ptr))
        out.value
    }
    val endpointNumber: UByte get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUsbInterruptInEndpointDescriptor_7(ptr, out.ptr))
        out.value
    }
    val interval: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIUsbInterruptInEndpointDescriptor_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val pipe: windows.devices.usb.UsbInterruptInPipe? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUsbInterruptInEndpointDescriptor_9(ptr, out.ptr))
        out.value?.let { windows.devices.usb.UsbInterruptInPipe(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0528967u, 0xc911u, 0x4c3au, 0x86b2419c2da89039uL)
    }
}

private fun abiIUsbInterruptInEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UsbInterruptInEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val interruptData: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUsbInterruptInEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb7b04092u, 0x1418u, 0x4936u, 0x8209299cf5605583uL)
    }
}

private fun abiIUsbInterruptInPipe_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbInterruptInPipe_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UsbInterruptInPipe(ptr: COpaquePointer) : Inspectable(ptr) {
    val endpointDescriptor: windows.devices.usb.UsbInterruptInEndpointDescriptor? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUsbInterruptInPipe_6(ptr, out.ptr))
        out.value?.let { windows.devices.usb.UsbInterruptInEndpointDescriptor(it) }
    }
    suspend fun clearStallAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUsbInterruptInPipe_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun onDataReceived(handler: (windows.devices.usb.UsbInterruptInPipe?, windows.devices.usb.UsbInterruptInEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0xe6db9449u, 0xf36au, 0x50f2u, 0x926c2afd85c49f01uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.usb.UsbInterruptInPipe(it) }
            val p1 = lent(a1) { windows.devices.usb.UsbInterruptInEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfa007116u, 0x84d7u, 0x48c7u, 0x8a3f4c0b235f2ea6uL)
    }
}

private fun abiIUsbInterruptOutEndpointDescriptor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbInterruptOutEndpointDescriptor_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbInterruptOutEndpointDescriptor_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbInterruptOutEndpointDescriptor_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UsbInterruptOutEndpointDescriptor(ptr: COpaquePointer) : Inspectable(ptr) {
    val maxPacketSize: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIUsbInterruptOutEndpointDescriptor_6(ptr, out.ptr))
        out.value
    }
    val endpointNumber: UByte get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUsbInterruptOutEndpointDescriptor_7(ptr, out.ptr))
        out.value
    }
    val interval: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIUsbInterruptOutEndpointDescriptor_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val pipe: windows.devices.usb.UsbInterruptOutPipe? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUsbInterruptOutEndpointDescriptor_9(ptr, out.ptr))
        out.value?.let { windows.devices.usb.UsbInterruptOutPipe(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcc9fed81u, 0x10cau, 0x4533u, 0x952d9e278341e80fuL)
    }
}

private fun abiIUsbInterruptOutPipe_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbInterruptOutPipe_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbInterruptOutPipe_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbInterruptOutPipe_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIUsbInterruptOutPipe_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UsbInterruptOutPipe(ptr: COpaquePointer) : Inspectable(ptr) {
    val endpointDescriptor: windows.devices.usb.UsbInterruptOutEndpointDescriptor? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUsbInterruptOutPipe_6(ptr, out.ptr))
        out.value?.let { windows.devices.usb.UsbInterruptOutEndpointDescriptor(it) }
    }
    suspend fun clearStallAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUsbInterruptOutPipe_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    var writeOptions: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIUsbInterruptOutPipe_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIUsbInterruptOutPipe_8(ptr, value))
        }
    val outputStream: windows.storage.streams.IOutputStream? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUsbInterruptOutPipe_10(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IOutputStream(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe984c8a9u, 0xaaf9u, 0x49d0u, 0xb96cf661ab4a7f95uL)
    }
}

object UsbReadOptions {
    const val None: Int = 0
    const val AutoClearStall: Int = 1
    const val OverrideAutomaticBufferManagement: Int = 2
    const val IgnoreShortPacket: Int = 4
    const val AllowPartialReads: Int = 8
}

private fun abiIUsbSetupPacket_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbSetupPacket_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbSetupPacket_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbSetupPacket_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIUsbSetupPacket_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbSetupPacket_11(self: COpaquePointer?, a0: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIUsbSetupPacket_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbSetupPacket_13(self: COpaquePointer?, a0: UInt): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIUsbSetupPacket_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUsbSetupPacket_15(self: COpaquePointer?, a0: UInt): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIUsbSetupPacketFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class UsbSetupPacket(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(eightByteBuffer: Inspectable?) : this(newUsbSetupPacket0(eightByteBuffer))
    constructor() : this(activate("Windows.Devices.Usb.UsbSetupPacket"))
    var requestType: windows.devices.usb.UsbControlRequestType?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUsbSetupPacket_6(ptr, out.ptr))
        out.value?.let { windows.devices.usb.UsbControlRequestType(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIUsbSetupPacket_7(ptr, value?.ptr))
        }
    var request: UByte
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUsbSetupPacket_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIUsbSetupPacket_9(ptr, value))
        }
    var value: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIUsbSetupPacket_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIUsbSetupPacket_11(ptr, value))
        }
    var index: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIUsbSetupPacket_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIUsbSetupPacket_13(ptr, value))
        }
    var length: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIUsbSetupPacket_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIUsbSetupPacket_15(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x104ba132u, 0xc78fu, 0x4c51u, 0xb654e49d02f2cb03uL)
    }
}

private fun newUsbSetupPacket0(eightByteBuffer: Inspectable?): COpaquePointer = memScoped {
    val q0 = eightByteBuffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIUsbSetupPacketFactory_6(factory("Windows.Devices.Usb.UsbSetupPacket", guidOf(0xc9257d50u, 0x1b2eu, 0x4a41u, 0xa2a7338f0cef3c14uL)), q0, out.ptr))
    out.value!!
}

object UsbTransferDirection {
    const val Out: Int = 0
    const val In: Int = 1
}

object UsbWriteOptions {
    const val None: Int = 0
    const val AutoClearStall: Int = 1
    const val ShortPacketTerminate: Int = 2
}

