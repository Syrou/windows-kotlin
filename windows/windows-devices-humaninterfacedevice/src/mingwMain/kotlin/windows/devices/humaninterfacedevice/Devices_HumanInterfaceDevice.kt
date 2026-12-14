@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.humaninterfacedevice

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIHidBooleanControl_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidBooleanControl_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidBooleanControl_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidBooleanControl_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidBooleanControl_10(self: COpaquePointer?, a0: UByte): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIHidBooleanControl_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HidBooleanControl(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIHidBooleanControl_6(ptr, out.ptr))
        out.value
    }
    val usagePage: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIHidBooleanControl_7(ptr, out.ptr))
        out.value
    }
    val usageId: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIHidBooleanControl_8(ptr, out.ptr))
        out.value
    }
    var isActive: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHidBooleanControl_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIHidBooleanControl_10(ptr, (if (value) 1 else 0).toUByte()))
        }
    val controlDescription: windows.devices.humaninterfacedevice.HidBooleanControlDescription? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHidBooleanControl_11(ptr, out.ptr))
        out.value?.let { windows.devices.humaninterfacedevice.HidBooleanControlDescription(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x524df48au, 0x3695u, 0x408cu, 0xbba2e2eb5abfbc20uL)
    }
}

private fun abiIHidBooleanControlDescription_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidBooleanControlDescription_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidBooleanControlDescription_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidBooleanControlDescription_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidBooleanControlDescription_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_HidCollection: CValue<GUID> get() = guidOf(0x96f1faacu, 0x348fu, 0x5b8fu, 0xa71d2d650e0b11f2uL)

private fun abiIVectorView_1_6_6114(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_6115(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_HidCollection(ptr: COpaquePointer) : ComVector<windows.devices.humaninterfacedevice.HidCollection?>(ptr) {
    override operator fun get(index: UInt): windows.devices.humaninterfacedevice.HidCollection? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_6114(ptr, index, out.ptr))
        out.value?.let { windows.devices.humaninterfacedevice.HidCollection(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_6115(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96f1faacu, 0x348fu, 0x5b8fu, 0xa71d2d650e0b11f2uL)
    }
}

private fun abiIHidBooleanControlDescription_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidBooleanControlDescription2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HidBooleanControlDescription(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIHidBooleanControlDescription_6(ptr, out.ptr))
        out.value
    }
    val reportId: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIHidBooleanControlDescription_7(ptr, out.ptr))
        out.value
    }
    val reportType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHidBooleanControlDescription_8(ptr, out.ptr))
        out.value
    }
    val usagePage: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIHidBooleanControlDescription_9(ptr, out.ptr))
        out.value
    }
    val usageId: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIHidBooleanControlDescription_10(ptr, out.ptr))
        out.value
    }
    val parentCollections: windows.devices.humaninterfacedevice.IVectorView_HidCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHidBooleanControlDescription_11(ptr, out.ptr))
        out.value?.let { windows.devices.humaninterfacedevice.IVectorView_HidCollection(it) }
    }
    val isAbsolute: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHidBooleanControlDescription2_6(query(this@HidBooleanControlDescription.ptr, guidOf(0xc8eed2eau, 0x8a77u, 0x4c36u, 0xaa005ff0449d3e73uL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6196e543u, 0x29d8u, 0x4a2au, 0x8683849e207bbe31uL)
    }
}

private fun abiIHidCollection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidCollection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HidCollection(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIHidCollection_6(ptr, out.ptr))
        out.value
    }
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHidCollection_7(ptr, out.ptr))
        out.value
    }
    val usagePage: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIHidCollection_8(ptr, out.ptr))
        out.value
    }
    val usageId: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIHidCollection_9(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7189f5a3u, 0x32f1u, 0x46e3u, 0xbefd44d2663b7e6auL)
    }
}

object HidCollectionType {
    const val Physical: Int = 0
    const val Application: Int = 1
    const val Logical: Int = 2
    const val Report: Int = 3
    const val NamedArray: Int = 4
    const val UsageSwitch: Int = 5
    const val UsageModifier: Int = 6
    const val Other: Int = 7
}

private fun abiIHidDevice_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidDevice_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidDevice_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidDevice_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidDevice_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_HidInputReport: CValue<GUID> get() = guidOf(0xb3e28917u, 0xcd48u, 0x57b3u, 0xa0b1321432e85bd6uL)

private fun abiIHidDevice_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidDevice_12(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

val IID_IAsyncOperation_HidFeatureReport: CValue<GUID> get() = guidOf(0xd72fb6f9u, 0x42f6u, 0x5f45u, 0xbfe329af247c2e85uL)

private fun abiIHidDevice_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidDevice_14(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIHidDevice_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidDevice_16(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIHidDevice_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidDevice_18(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

val IID_IAsyncOperation_UInt32: CValue<GUID> get() = guidOf(0xef60385fu, 0xbe78u, 0x584bu, 0xaaef7829ada2b0deuL)

private fun abiIHidDevice_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHidDevice_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IVectorView_HidBooleanControlDescription: CValue<GUID> get() = guidOf(0xaab72786u, 0xec34u, 0x536fu, 0xa7c527394753df2cuL)

class IVectorView_HidBooleanControlDescription(ptr: COpaquePointer) : ComVector<windows.devices.humaninterfacedevice.HidBooleanControlDescription?>(ptr) {
    override operator fun get(index: UInt): windows.devices.humaninterfacedevice.HidBooleanControlDescription? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_6114(ptr, index, out.ptr))
        out.value?.let { windows.devices.humaninterfacedevice.HidBooleanControlDescription(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_6115(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaab72786u, 0xec34u, 0x536fu, 0xa7c527394753df2cuL)
    }
}

private fun abiIHidDevice_21(self: COpaquePointer?, a0: Int, a1: UShort, a2: UShort, a3: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), a2.toInt(), address(a3))

val IID_IVectorView_HidNumericControlDescription: CValue<GUID> get() = guidOf(0xe02ca66cu, 0x610au, 0x51b4u, 0xaef93707b697b985uL)

class IVectorView_HidNumericControlDescription(ptr: COpaquePointer) : ComVector<windows.devices.humaninterfacedevice.HidNumericControlDescription?>(ptr) {
    override operator fun get(index: UInt): windows.devices.humaninterfacedevice.HidNumericControlDescription? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_6114(ptr, index, out.ptr))
        out.value?.let { windows.devices.humaninterfacedevice.HidNumericControlDescription(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_6115(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe02ca66cu, 0x610au, 0x51b4u, 0xaef93707b697b985uL)
    }
}

private fun abiIHidDevice_22(self: COpaquePointer?, a0: Int, a1: UShort, a2: UShort, a3: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), a2.toInt(), address(a3))

private fun abiIClosable_6_6139(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIHidDeviceStatics_6(self: COpaquePointer?, a0: UShort, a1: UShort, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIHidDeviceStatics_7(self: COpaquePointer?, a0: UShort, a1: UShort, a2: UShort, a3: UShort, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), a3.toInt(), address(a4))

val IID_IAsyncOperation_HidDevice: CValue<GUID> get() = guidOf(0xa76a4fbfu, 0x5177u, 0x5256u, 0x84a8b31a8dcf1048uL)

private fun abiIHidDeviceStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

class HidDevice(ptr: COpaquePointer) : Inspectable(ptr) {
    val vendorId: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIHidDevice_6(ptr, out.ptr))
        out.value
    }
    val productId: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIHidDevice_7(ptr, out.ptr))
        out.value
    }
    val version: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIHidDevice_8(ptr, out.ptr))
        out.value
    }
    val usagePage: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIHidDevice_9(ptr, out.ptr))
        out.value
    }
    val usageId: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIHidDevice_10(ptr, out.ptr))
        out.value
    }
    suspend fun getInputReportAsync(): windows.devices.humaninterfacedevice.HidInputReport? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHidDevice_11(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x1c83770u, 0x3abu, 0x5576u, 0x98b48d75ce1a9885uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.humaninterfacedevice.HidInputReport(it) }
            }
        }
    }
    suspend fun getInputReportAsync(reportId: UShort): windows.devices.humaninterfacedevice.HidInputReport? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHidDevice_12(ptr, reportId, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x1c83770u, 0x3abu, 0x5576u, 0x98b48d75ce1a9885uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.humaninterfacedevice.HidInputReport(it) }
            }
        }
    }
    suspend fun getFeatureReportAsync(): windows.devices.humaninterfacedevice.HidFeatureReport? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHidDevice_13(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xdb643555u, 0x3d16u, 0x57feu, 0xb7ef2bdbd719fdbfuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.humaninterfacedevice.HidFeatureReport(it) }
            }
        }
    }
    suspend fun getFeatureReportAsync(reportId: UShort): windows.devices.humaninterfacedevice.HidFeatureReport? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHidDevice_14(ptr, reportId, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xdb643555u, 0x3d16u, 0x57feu, 0xb7ef2bdbd719fdbfuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.humaninterfacedevice.HidFeatureReport(it) }
            }
        }
    }
    fun createOutputReport(): windows.devices.humaninterfacedevice.HidOutputReport? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHidDevice_15(ptr, out.ptr))
        out.value?.let { windows.devices.humaninterfacedevice.HidOutputReport(it) }
    }
    fun createOutputReport(reportId: UShort): windows.devices.humaninterfacedevice.HidOutputReport? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHidDevice_16(ptr, reportId, out.ptr))
        out.value?.let { windows.devices.humaninterfacedevice.HidOutputReport(it) }
    }
    fun createFeatureReport(): windows.devices.humaninterfacedevice.HidFeatureReport? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHidDevice_17(ptr, out.ptr))
        out.value?.let { windows.devices.humaninterfacedevice.HidFeatureReport(it) }
    }
    fun createFeatureReport(reportId: UShort): windows.devices.humaninterfacedevice.HidFeatureReport? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHidDevice_18(ptr, reportId, out.ptr))
        out.value?.let { windows.devices.humaninterfacedevice.HidFeatureReport(it) }
    }
    suspend fun sendOutputReportAsync(outputReport: windows.devices.humaninterfacedevice.HidOutputReport?): UInt {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHidDevice_19(ptr, outputReport?.ptr, out.ptr))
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
    suspend fun sendFeatureReportAsync(featureReport: windows.devices.humaninterfacedevice.HidFeatureReport?): UInt {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHidDevice_20(ptr, featureReport?.ptr, out.ptr))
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
    fun getBooleanControlDescriptions(reportType: Int, usagePage: UShort, usageId: UShort): windows.devices.humaninterfacedevice.IVectorView_HidBooleanControlDescription? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHidDevice_21(ptr, reportType, usagePage, usageId, out.ptr))
        out.value?.let { windows.devices.humaninterfacedevice.IVectorView_HidBooleanControlDescription(it) }
    }
    fun getNumericControlDescriptions(reportType: Int, usagePage: UShort, usageId: UShort): windows.devices.humaninterfacedevice.IVectorView_HidNumericControlDescription? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHidDevice_22(ptr, reportType, usagePage, usageId, out.ptr))
        out.value?.let { windows.devices.humaninterfacedevice.IVectorView_HidNumericControlDescription(it) }
    }
    fun onInputReportReceived(handler: (windows.devices.humaninterfacedevice.HidDevice?, windows.devices.humaninterfacedevice.HidInputReportReceivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 23, 24, delegate2(guidOf(0x31e757c8u, 0x8f6au, 0x540bu, 0x938baba79b6f03ecuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.humaninterfacedevice.HidDevice(it) }
            val p1 = lent(a1) { windows.devices.humaninterfacedevice.HidInputReportReceivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_6139(query(this@HidDevice.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5f8a14e7u, 0x2200u, 0x432eu, 0x95dad09b87d574a8uL)
        fun getDeviceSelector(usagePage: UShort, usageId: UShort): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHidDeviceStatics_6(factory("Windows.Devices.HumanInterfaceDevice.HidDevice", guidOf(0x9e5981e4u, 0x9856u, 0x418cu, 0x9f7377de0cd85754uL)), usagePage, usageId, out.ptr))
            takeHstring(out.value)
        }
    
        fun getDeviceSelector(usagePage: UShort, usageId: UShort, vendorId: UShort, productId: UShort): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHidDeviceStatics_7(factory("Windows.Devices.HumanInterfaceDevice.HidDevice", guidOf(0x9e5981e4u, 0x9856u, 0x418cu, 0x9f7377de0cd85754uL)), usagePage, usageId, vendorId, productId, out.ptr))
            takeHstring(out.value)
        }
    
        suspend fun fromIdAsync(deviceId: String, accessMode: Int): windows.devices.humaninterfacedevice.HidDevice? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIHidDeviceStatics_8(factory("Windows.Devices.HumanInterfaceDevice.HidDevice", guidOf(0x9e5981e4u, 0x9856u, 0x418cu, 0x9f7377de0cd85754uL)), h0, accessMode, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xb0e8e149u, 0xcb6u, 0x55a7u, 0xbcc1d996324d65c4uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.humaninterfacedevice.HidDevice(it) }
                }
            }
        }
    
    }
}

private fun abiIHidFeatureReport_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidFeatureReport_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidFeatureReport_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidFeatureReport_9(self: COpaquePointer?, a0: UShort, a1: UShort, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIHidFeatureReport_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHidFeatureReport_11(self: COpaquePointer?, a0: UShort, a1: UShort, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIHidFeatureReport_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class HidFeatureReport(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIHidFeatureReport_6(ptr, out.ptr))
        out.value
    }
    var data: windows.storage.streams.IBuffer?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHidFeatureReport_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            checkHresult(abiIHidFeatureReport_8(ptr, q0))
        }
    fun getBooleanControl(usagePage: UShort, usageId: UShort): windows.devices.humaninterfacedevice.HidBooleanControl? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHidFeatureReport_9(ptr, usagePage, usageId, out.ptr))
        out.value?.let { windows.devices.humaninterfacedevice.HidBooleanControl(it) }
    }
    fun getBooleanControlByDescription(controlDescription: windows.devices.humaninterfacedevice.HidBooleanControlDescription?): windows.devices.humaninterfacedevice.HidBooleanControl? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHidFeatureReport_10(ptr, controlDescription?.ptr, out.ptr))
        out.value?.let { windows.devices.humaninterfacedevice.HidBooleanControl(it) }
    }
    fun getNumericControl(usagePage: UShort, usageId: UShort): windows.devices.humaninterfacedevice.HidNumericControl? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHidFeatureReport_11(ptr, usagePage, usageId, out.ptr))
        out.value?.let { windows.devices.humaninterfacedevice.HidNumericControl(it) }
    }
    fun getNumericControlByDescription(controlDescription: windows.devices.humaninterfacedevice.HidNumericControlDescription?): windows.devices.humaninterfacedevice.HidNumericControl? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHidFeatureReport_12(ptr, controlDescription?.ptr, out.ptr))
        out.value?.let { windows.devices.humaninterfacedevice.HidNumericControl(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x841d9b79u, 0x5ae5u, 0x46e3u, 0x82ef1fec5c8942f4uL)
    }
}

private fun abiIHidInputReport_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidInputReport_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_HidBooleanControl: CValue<GUID> get() = guidOf(0xe417dacu, 0x591au, 0x5de0u, 0xafd60b2c04c304e7uL)

class IVectorView_HidBooleanControl(ptr: COpaquePointer) : ComVector<windows.devices.humaninterfacedevice.HidBooleanControl?>(ptr) {
    override operator fun get(index: UInt): windows.devices.humaninterfacedevice.HidBooleanControl? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_6114(ptr, index, out.ptr))
        out.value?.let { windows.devices.humaninterfacedevice.HidBooleanControl(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_6115(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe417dacu, 0x591au, 0x5de0u, 0xafd60b2c04c304e7uL)
    }
}

private fun abiIHidInputReport_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidInputReport_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidInputReport_10(self: COpaquePointer?, a0: UShort, a1: UShort, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIHidInputReport_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHidInputReport_12(self: COpaquePointer?, a0: UShort, a1: UShort, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIHidInputReport_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class HidInputReport(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIHidInputReport_6(ptr, out.ptr))
        out.value
    }
    val data: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHidInputReport_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val activatedBooleanControls: windows.devices.humaninterfacedevice.IVectorView_HidBooleanControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHidInputReport_8(ptr, out.ptr))
        out.value?.let { windows.devices.humaninterfacedevice.IVectorView_HidBooleanControl(it) }
    }
    val transitionedBooleanControls: windows.devices.humaninterfacedevice.IVectorView_HidBooleanControl? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHidInputReport_9(ptr, out.ptr))
        out.value?.let { windows.devices.humaninterfacedevice.IVectorView_HidBooleanControl(it) }
    }
    fun getBooleanControl(usagePage: UShort, usageId: UShort): windows.devices.humaninterfacedevice.HidBooleanControl? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHidInputReport_10(ptr, usagePage, usageId, out.ptr))
        out.value?.let { windows.devices.humaninterfacedevice.HidBooleanControl(it) }
    }
    fun getBooleanControlByDescription(controlDescription: windows.devices.humaninterfacedevice.HidBooleanControlDescription?): windows.devices.humaninterfacedevice.HidBooleanControl? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHidInputReport_11(ptr, controlDescription?.ptr, out.ptr))
        out.value?.let { windows.devices.humaninterfacedevice.HidBooleanControl(it) }
    }
    fun getNumericControl(usagePage: UShort, usageId: UShort): windows.devices.humaninterfacedevice.HidNumericControl? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHidInputReport_12(ptr, usagePage, usageId, out.ptr))
        out.value?.let { windows.devices.humaninterfacedevice.HidNumericControl(it) }
    }
    fun getNumericControlByDescription(controlDescription: windows.devices.humaninterfacedevice.HidNumericControlDescription?): windows.devices.humaninterfacedevice.HidNumericControl? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHidInputReport_13(ptr, controlDescription?.ptr, out.ptr))
        out.value?.let { windows.devices.humaninterfacedevice.HidNumericControl(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc35d0e50u, 0xf7e7u, 0x4e8du, 0xb23ecabbe56b90e9uL)
    }
}

private fun abiIHidInputReportReceivedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HidInputReportReceivedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val report: windows.devices.humaninterfacedevice.HidInputReport? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHidInputReportReceivedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.humaninterfacedevice.HidInputReport(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7059c5cbu, 0x59b2u, 0x4dc2u, 0x985c0adc6136fa2duL)
    }
}

private fun abiIHidNumericControl_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidNumericControl_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidNumericControl_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidNumericControl_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidNumericControl_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidNumericControl_11(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIHidNumericControl_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidNumericControl_13(self: COpaquePointer?, a0: Long): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIHidNumericControl_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HidNumericControl(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIHidNumericControl_6(ptr, out.ptr))
        out.value
    }
    val isGrouped: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHidNumericControl_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val usagePage: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIHidNumericControl_8(ptr, out.ptr))
        out.value
    }
    val usageId: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIHidNumericControl_9(ptr, out.ptr))
        out.value
    }
    var value: Long
        get() = memScoped {
        val out = alloc<LongVar>()
        checkHresult(abiIHidNumericControl_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIHidNumericControl_11(ptr, value))
        }
    var scaledValue: Long
        get() = memScoped {
        val out = alloc<LongVar>()
        checkHresult(abiIHidNumericControl_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIHidNumericControl_13(ptr, value))
        }
    val controlDescription: windows.devices.humaninterfacedevice.HidNumericControlDescription? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHidNumericControl_14(ptr, out.ptr))
        out.value?.let { windows.devices.humaninterfacedevice.HidNumericControlDescription(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe38a12a5u, 0x35a7u, 0x4b75u, 0x89c8fb1f28b10823uL)
    }
}

private fun abiIHidNumericControlDescription_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidNumericControlDescription_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidNumericControlDescription_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidNumericControlDescription_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidNumericControlDescription_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidNumericControlDescription_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidNumericControlDescription_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidNumericControlDescription_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidNumericControlDescription_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidNumericControlDescription_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidNumericControlDescription_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidNumericControlDescription_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidNumericControlDescription_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidNumericControlDescription_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidNumericControlDescription_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidNumericControlDescription_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HidNumericControlDescription(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIHidNumericControlDescription_6(ptr, out.ptr))
        out.value
    }
    val reportId: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIHidNumericControlDescription_7(ptr, out.ptr))
        out.value
    }
    val reportType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHidNumericControlDescription_8(ptr, out.ptr))
        out.value
    }
    val reportSize: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIHidNumericControlDescription_9(ptr, out.ptr))
        out.value
    }
    val reportCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIHidNumericControlDescription_10(ptr, out.ptr))
        out.value
    }
    val usagePage: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIHidNumericControlDescription_11(ptr, out.ptr))
        out.value
    }
    val usageId: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIHidNumericControlDescription_12(ptr, out.ptr))
        out.value
    }
    val logicalMinimum: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHidNumericControlDescription_13(ptr, out.ptr))
        out.value
    }
    val logicalMaximum: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHidNumericControlDescription_14(ptr, out.ptr))
        out.value
    }
    val physicalMinimum: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHidNumericControlDescription_15(ptr, out.ptr))
        out.value
    }
    val physicalMaximum: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHidNumericControlDescription_16(ptr, out.ptr))
        out.value
    }
    val unitExponent: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIHidNumericControlDescription_17(ptr, out.ptr))
        out.value
    }
    val unit: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIHidNumericControlDescription_18(ptr, out.ptr))
        out.value
    }
    val isAbsolute: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHidNumericControlDescription_19(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val hasNull: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHidNumericControlDescription_20(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val parentCollections: windows.devices.humaninterfacedevice.IVectorView_HidCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHidNumericControlDescription_21(ptr, out.ptr))
        out.value?.let { windows.devices.humaninterfacedevice.IVectorView_HidCollection(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x638d5e86u, 0x1d97u, 0x4c75u, 0x927f5ff58ba05e32uL)
    }
}

private fun abiIHidOutputReport_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidOutputReport_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidOutputReport_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidOutputReport_9(self: COpaquePointer?, a0: UShort, a1: UShort, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIHidOutputReport_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHidOutputReport_11(self: COpaquePointer?, a0: UShort, a1: UShort, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIHidOutputReport_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class HidOutputReport(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIHidOutputReport_6(ptr, out.ptr))
        out.value
    }
    var data: windows.storage.streams.IBuffer?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHidOutputReport_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            checkHresult(abiIHidOutputReport_8(ptr, q0))
        }
    fun getBooleanControl(usagePage: UShort, usageId: UShort): windows.devices.humaninterfacedevice.HidBooleanControl? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHidOutputReport_9(ptr, usagePage, usageId, out.ptr))
        out.value?.let { windows.devices.humaninterfacedevice.HidBooleanControl(it) }
    }
    fun getBooleanControlByDescription(controlDescription: windows.devices.humaninterfacedevice.HidBooleanControlDescription?): windows.devices.humaninterfacedevice.HidBooleanControl? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHidOutputReport_10(ptr, controlDescription?.ptr, out.ptr))
        out.value?.let { windows.devices.humaninterfacedevice.HidBooleanControl(it) }
    }
    fun getNumericControl(usagePage: UShort, usageId: UShort): windows.devices.humaninterfacedevice.HidNumericControl? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHidOutputReport_11(ptr, usagePage, usageId, out.ptr))
        out.value?.let { windows.devices.humaninterfacedevice.HidNumericControl(it) }
    }
    fun getNumericControlByDescription(controlDescription: windows.devices.humaninterfacedevice.HidNumericControlDescription?): windows.devices.humaninterfacedevice.HidNumericControl? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHidOutputReport_12(ptr, controlDescription?.ptr, out.ptr))
        out.value?.let { windows.devices.humaninterfacedevice.HidNumericControl(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x62cb2544u, 0xc896u, 0x4463u, 0x93c1df9db053c450uL)
    }
}

object HidReportType {
    const val Input: Int = 0
    const val Output: Int = 1
    const val Feature: Int = 2
}

