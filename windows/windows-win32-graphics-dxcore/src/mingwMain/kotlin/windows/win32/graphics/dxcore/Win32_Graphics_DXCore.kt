@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.graphics.dxcore

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(1)

const val _FACDXCORE: UInt = 0x880u

val DXCORE_ADAPTER_ATTRIBUTE_D3D11_GRAPHICS: CValue<GUID> get() = guidOf(0x8c47866bu, 0x7583u, 0x450du, 0xf0f06bada895af4buL)

val DXCORE_ADAPTER_ATTRIBUTE_D3D12_GRAPHICS: CValue<GUID> get() = guidOf(0xc9ece4du, 0x2f6eu, 0x4f01u, 0x8c96e89e331b47b1uL)

val DXCORE_ADAPTER_ATTRIBUTE_D3D12_CORE_COMPUTE: CValue<GUID> get() = guidOf(0x248e2800u, 0xa793u, 0x4724u, 0xabaa23a6de1be090uL)

val DXCORE_ADAPTER_ATTRIBUTE_D3D12_GENERIC_ML: CValue<GUID> get() = guidOf(0xb71b0d41u, 0x1088u, 0x422fu, 0xa27c0250b7d3a988uL)

val DXCORE_ADAPTER_ATTRIBUTE_D3D12_GENERIC_MEDIA: CValue<GUID> get() = guidOf(0x8eb2c848u, 0x82f6u, 0x4b49u, 0xaa87aecfcf0174c6uL)

val DXCORE_HARDWARE_TYPE_ATTRIBUTE_GPU: CValue<GUID> get() = guidOf(0xb69eb219u, 0x3dedu, 0x4464u, 0x979fa00bd4687006uL)

val DXCORE_HARDWARE_TYPE_ATTRIBUTE_COMPUTE_ACCELERATOR: CValue<GUID> get() = guidOf(0xe0b195dau, 0x58efu, 0x4a22u, 0x90f11f28169cab8duL)

val DXCORE_HARDWARE_TYPE_ATTRIBUTE_NPU: CValue<GUID> get() = guidOf(0xd46140c4u, 0xadd7u, 0x451bu, 0x9e5606fe8c3b58eduL)

val DXCORE_HARDWARE_TYPE_ATTRIBUTE_MEDIA_ACCELERATOR: CValue<GUID> get() = guidOf(0x66bdb96au, 0x50bu, 0x44c7u, 0xa4fdd144ce0ab443uL)

fun DXCoreCreateAdapterFactory(riid: CPointer<*>?, ppvFactory: CPointer<*>?): Int = proc(procs, 0, "DXCORE.dll", "DXCoreCreateAdapterFactory").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(riid), address(ppvFactory))

fun DXCoreCreateAdapterFactory(riid: CValuesRef<*>?, ppvFactory: CValuesRef<*>?): Int = memScoped { DXCoreCreateAdapterFactory(riid?.getPointer(this), ppvFactory?.getPointer(this)) }

class DXCoreAdapterEngineIndex(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var physicalAdapterIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var engineIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class DXCoreAdapterMemoryBudget(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var budget: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var currentUsage: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var availableForReservation: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var currentReservation: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
}

class DXCoreAdapterMemoryBudgetNodeSegmentGroup(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var nodeIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var segmentGroup: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias DXCoreAdapterPreference = UInt

const val Hardware: UInt = 0x0u

const val MinimumPower: UInt = 0x1u

const val HighPerformance: UInt = 0x2u

class DXCoreAdapterProcessSetQueryInput(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var arraySize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var processIds: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DXCoreAdapterProcessSetQueryOutput(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var processesWritten: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var processesTotal: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias DXCoreAdapterProperty = UInt

const val InstanceLuid: UInt = 0x0u

const val DriverVersion: UInt = 0x1u

const val DriverDescription: UInt = 0x2u

const val HardwareID: UInt = 0x3u

const val KmdModelVersion: UInt = 0x4u

const val ComputePreemptionGranularity: UInt = 0x5u

const val GraphicsPreemptionGranularity: UInt = 0x6u

const val DedicatedAdapterMemory: UInt = 0x7u

const val DedicatedSystemMemory: UInt = 0x8u

const val SharedSystemMemory: UInt = 0x9u

const val AcgCompatible: UInt = 0xau

const val IsHardware: UInt = 0xbu

const val IsIntegrated: UInt = 0xcu

const val IsDetachable: UInt = 0xdu

const val HardwareIDParts: UInt = 0xeu

const val PhysicalAdapterCount: UInt = 0xfu

const val AdapterEngineCount: UInt = 0x10u

const val AdapterEngineName: UInt = 0x11u

typealias DXCoreAdapterState = UInt

const val IsDriverUpdateInProgress: UInt = 0x0u

const val AdapterMemoryBudget: UInt = 0x1u

const val AdapterMemoryUsageBytes: UInt = 0x2u

const val AdapterMemoryUsageByProcessBytes: UInt = 0x3u

const val AdapterEngineRunningTimeMicroseconds: UInt = 0x4u

const val AdapterEngineRunningTimeByProcessMicroseconds: UInt = 0x5u

const val AdapterTemperatureCelsius: UInt = 0x6u

const val AdapterInUseProcessCount: UInt = 0x7u

const val AdapterInUseProcessSet: UInt = 0x8u

const val AdapterEngineFrequencyHertz: UInt = 0x9u

const val AdapterMemoryFrequencyHertz: UInt = 0xau

const val SingleAdapterHybridMode: UInt = 0xbu

class DXCoreEngineNamePropertyInput(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val adapterEngineIndex: DXCoreAdapterEngineIndex get() = memberAt(0L)
    var engineNameLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var engineName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DXCoreEngineNamePropertyOutput(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var engineNameLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class DXCoreEngineQueryInput(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val adapterEngineIndex: DXCoreAdapterEngineIndex get() = memberAt(0L)
    var processId: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class DXCoreEngineQueryOutput(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var runningTime: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var processQuerySucceeded: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
}

class DXCoreFrequencyQueryOutput(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var frequency: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var maxFrequency: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var maxOverclockedFrequency: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
}

class DXCoreHardwareID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var vendorID: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var deviceID: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var subSysID: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var revision: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class DXCoreHardwareIDParts(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var vendorID: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var deviceID: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var subSystemID: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var subVendorID: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var revisionID: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias DXCoreHardwareTypeFilterFlags = UInt

const val None: UInt = 0x0u

const val GPU: UInt = 0x1u

const val ComputeAccelerator: UInt = 0x2u

const val NPU: UInt = 0x4u

const val MediaAccelerator: UInt = 0x8u

class DXCoreMemoryQueryInput(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var physicalAdapterIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var memoryType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias DXCoreMemoryType = UInt

const val Dedicated: UInt = 0x0u

const val Shared: UInt = 0x1u

class DXCoreMemoryUsage(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var committed: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var resident: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

typealias DXCoreNotificationType = UInt

const val AdapterListStale: UInt = 0x0u

const val AdapterNoLongerValid: UInt = 0x1u

const val AdapterBudgetChange: UInt = 0x2u

const val AdapterHardwareContentProtectionTeardown: UInt = 0x3u

class DXCoreProcessMemoryQueryInput(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var physicalAdapterIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var memoryType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var processId: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class DXCoreProcessMemoryQueryOutput(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val memoryUsage: DXCoreMemoryUsage get() = memberAt(0L)
    var processQuerySucceeded: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
}

typealias DXCoreRuntimeFilterFlags = UInt

const val D3D11: UInt = 0x1u

const val D3D12: UInt = 0x2u

typealias DXCoreSegmentGroup = UInt

const val Local: UInt = 0x0u

const val NonLocal: UInt = 0x1u

typealias DXCoreSingleAdapterHybridMode = UInt

const val Unspecified: UInt = 0x0u

typealias DXCoreWorkload = UInt

const val Graphics: UInt = 0x0u

const val Compute: UInt = 0x1u

const val Media: UInt = 0x2u

const val MachineLearning: UInt = 0x3u

private fun abiIDXCoreAdapter_3(self: COpaquePointer?): UByte = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUByte()

private fun abiIDXCoreAdapter_4(self: COpaquePointer?, a0: CPointer<*>?): UByte = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0)).toUByte()

private fun abiIDXCoreAdapter_5(self: COpaquePointer?, a0: UInt): UByte = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt()).toUByte()

private fun abiIDXCoreAdapter_6(self: COpaquePointer?, a0: UInt, a1: ULong, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toLong(), address(a2))

private fun abiIDXCoreAdapter_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDXCoreAdapter_8(self: COpaquePointer?, a0: UInt): UByte = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt()).toUByte()

private fun abiIDXCoreAdapter_9(self: COpaquePointer?, a0: UInt, a1: ULong, a2: CPointer<*>?, a3: ULong, a4: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toLong(), address(a2), a3.toLong(), address(a4))

private fun abiIDXCoreAdapter_10(self: COpaquePointer?, a0: UInt): UByte = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt()).toUByte()

private fun abiIDXCoreAdapter_11(self: COpaquePointer?, a0: UInt, a1: ULong, a2: CPointer<*>?, a3: ULong, a4: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toLong(), address(a2), a3.toLong(), address(a4))

private fun abiIDXCoreAdapter_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDXCoreAdapter(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun IsValid(): UByte = abiIDXCoreAdapter_3(ptr)
    fun IsAttributeSupported(attributeGUID: CPointer<*>?): UByte = abiIDXCoreAdapter_4(ptr, attributeGUID)
    fun IsAttributeSupported(attributeGUID: CValuesRef<*>?): UByte = memScoped { IsAttributeSupported(attributeGUID?.getPointer(this)) }
    fun IsPropertySupported(property: UInt): UByte = abiIDXCoreAdapter_5(ptr, property)
    fun GetProperty(property: UInt, bufferSize: ULong, propertyData: CPointer<*>?): Int = checkHresult(abiIDXCoreAdapter_6(ptr, property, bufferSize, propertyData))
    fun GetProperty(property: UInt, bufferSize: ULong, propertyData: CValuesRef<*>?): Int = memScoped { GetProperty(property, bufferSize, propertyData?.getPointer(this)) }
    fun GetPropertySize(property: UInt, bufferSize: CPointer<*>?): Int = checkHresult(abiIDXCoreAdapter_7(ptr, property, bufferSize))
    fun GetPropertySize(property: UInt, bufferSize: CValuesRef<*>?): Int = memScoped { GetPropertySize(property, bufferSize?.getPointer(this)) }
    fun IsQueryStateSupported(property: UInt): UByte = abiIDXCoreAdapter_8(ptr, property)
    fun QueryState(state: UInt, inputStateDetailsSize: ULong, inputStateDetails: CPointer<*>?, outputBufferSize: ULong, outputBuffer: CPointer<*>?): Int = checkHresult(abiIDXCoreAdapter_9(ptr, state, inputStateDetailsSize, inputStateDetails, outputBufferSize, outputBuffer))
    fun QueryState(state: UInt, inputStateDetailsSize: ULong, inputStateDetails: CValuesRef<*>?, outputBufferSize: ULong, outputBuffer: CValuesRef<*>?): Int = memScoped { QueryState(state, inputStateDetailsSize, inputStateDetails?.getPointer(this), outputBufferSize, outputBuffer?.getPointer(this)) }
    fun IsSetStateSupported(property: UInt): UByte = abiIDXCoreAdapter_10(ptr, property)
    fun SetState(state: UInt, inputStateDetailsSize: ULong, inputStateDetails: CPointer<*>?, inputDataSize: ULong, inputData: CPointer<*>?): Int = checkHresult(abiIDXCoreAdapter_11(ptr, state, inputStateDetailsSize, inputStateDetails, inputDataSize, inputData))
    fun SetState(state: UInt, inputStateDetailsSize: ULong, inputStateDetails: CValuesRef<*>?, inputDataSize: ULong, inputData: CValuesRef<*>?): Int = memScoped { SetState(state, inputStateDetailsSize, inputStateDetails?.getPointer(this), inputDataSize, inputData?.getPointer(this)) }
    fun GetFactory(riid: CPointer<*>?, ppvFactory: CPointer<*>?): Int = checkHresult(abiIDXCoreAdapter_12(ptr, riid, ppvFactory))
    fun GetFactory(riid: CValuesRef<*>?, ppvFactory: CValuesRef<*>?): Int = memScoped { GetFactory(riid?.getPointer(this), ppvFactory?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf0db4c7fu, 0xfe5au, 0x42a2u, 0xbd62f2a6cf6fc83euL)
    }
}

interface IDXCoreAdapterImpl {
    fun GetProperty(property: UInt, bufferSize: ULong, propertyData: COpaquePointer?): Int
    fun GetPropertySize(property: UInt, bufferSize: COpaquePointer?): Int
    fun QueryState(state: UInt, inputStateDetailsSize: ULong, inputStateDetails: COpaquePointer?, outputBufferSize: ULong, outputBuffer: COpaquePointer?): Int
    fun SetState(state: UInt, inputStateDetailsSize: ULong, inputStateDetails: COpaquePointer?, inputDataSize: ULong, inputData: COpaquePointer?): Int
    fun GetFactory(riid: COpaquePointer?, ppvFactory: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf0db4c7fu, 0xfe5au, 0x42a2u, 0xbd62f2a6cf6fc83euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf0db4c7fu, 0xfe5au, 0x42a2u, 0xbd62f2a6cf6fc83euL)), listOf(
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong, a2: COpaquePointer? -> implemented(self) { (it as IDXCoreAdapterImpl).GetProperty(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDXCoreAdapterImpl).GetPropertySize(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong, a2: COpaquePointer?, a3: ULong, a4: COpaquePointer? -> implemented(self) { (it as IDXCoreAdapterImpl).QueryState(a0, a1, a2, a3, a4) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong, a2: COpaquePointer?, a3: ULong, a4: COpaquePointer? -> implemented(self) { (it as IDXCoreAdapterImpl).SetState(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXCoreAdapterImpl).GetFactory(a0, a1) } },
            ))
        }
    }
}

private fun abiIDXCoreAdapter1_13(self: COpaquePointer?, a0: UInt, a1: ULong, a2: CPointer<*>?, a3: ULong, a4: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toLong(), address(a2), a3.toLong(), address(a4))

open class IDXCoreAdapter1(ptr: COpaquePointer) : IDXCoreAdapter(ptr) {
    fun GetPropertyWithInput(property: UInt, inputPropertyDetailsSize: ULong, inputPropertyDetails: CPointer<*>?, outputBufferSize: ULong, outputBuffer: CPointer<*>?): Int = checkHresult(abiIDXCoreAdapter1_13(ptr, property, inputPropertyDetailsSize, inputPropertyDetails, outputBufferSize, outputBuffer))
    fun GetPropertyWithInput(property: UInt, inputPropertyDetailsSize: ULong, inputPropertyDetails: CValuesRef<*>?, outputBufferSize: ULong, outputBuffer: CValuesRef<*>?): Int = memScoped { GetPropertyWithInput(property, inputPropertyDetailsSize, inputPropertyDetails?.getPointer(this), outputBufferSize, outputBuffer?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa0783366u, 0xcfa3u, 0x43beu, 0x9d7955b2da97c63cuL)
    }
}

interface IDXCoreAdapter1Impl : IDXCoreAdapterImpl {
    fun GetPropertyWithInput(property: UInt, inputPropertyDetailsSize: ULong, inputPropertyDetails: COpaquePointer?, outputBufferSize: ULong, outputBuffer: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa0783366u, 0xcfa3u, 0x43beu, 0x9d7955b2da97c63cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa0783366u, 0xcfa3u, 0x43beu, 0x9d7955b2da97c63cuL), guidOf(0xf0db4c7fu, 0xfe5au, 0x42a2u, 0xbd62f2a6cf6fc83euL)), listOf(
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong, a2: COpaquePointer? -> implemented(self) { (it as IDXCoreAdapter1Impl).GetProperty(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDXCoreAdapter1Impl).GetPropertySize(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong, a2: COpaquePointer?, a3: ULong, a4: COpaquePointer? -> implemented(self) { (it as IDXCoreAdapter1Impl).QueryState(a0, a1, a2, a3, a4) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong, a2: COpaquePointer?, a3: ULong, a4: COpaquePointer? -> implemented(self) { (it as IDXCoreAdapter1Impl).SetState(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXCoreAdapter1Impl).GetFactory(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong, a2: COpaquePointer?, a3: ULong, a4: COpaquePointer? -> implemented(self) { (it as IDXCoreAdapter1Impl).GetPropertyWithInput(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIDXCoreAdapterFactory_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIDXCoreAdapterFactory_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDXCoreAdapterFactory_5(self: COpaquePointer?, a0: UInt): UByte = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt()).toUByte()

private fun abiIDXCoreAdapterFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4))

private fun abiIDXCoreAdapterFactory_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IDXCoreAdapterFactory(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateAdapterList(numAttributes: UInt, filterAttributes: CPointer<*>?, riid: CPointer<*>?, ppvAdapterList: CPointer<*>?): Int = checkHresult(abiIDXCoreAdapterFactory_3(ptr, numAttributes, filterAttributes, riid, ppvAdapterList))
    fun CreateAdapterList(numAttributes: UInt, filterAttributes: CValuesRef<*>?, riid: CValuesRef<*>?, ppvAdapterList: CValuesRef<*>?): Int = memScoped { CreateAdapterList(numAttributes, filterAttributes?.getPointer(this), riid?.getPointer(this), ppvAdapterList?.getPointer(this)) }
    fun GetAdapterByLuid(adapterLUID: CPointer<*>?, riid: CPointer<*>?, ppvAdapter: CPointer<*>?): Int = checkHresult(abiIDXCoreAdapterFactory_4(ptr, adapterLUID, riid, ppvAdapter))
    fun GetAdapterByLuid(adapterLUID: CValuesRef<*>?, riid: CValuesRef<*>?, ppvAdapter: CValuesRef<*>?): Int = memScoped { GetAdapterByLuid(adapterLUID?.getPointer(this), riid?.getPointer(this), ppvAdapter?.getPointer(this)) }
    fun IsNotificationTypeSupported(notificationType: UInt): UByte = abiIDXCoreAdapterFactory_5(ptr, notificationType)
    fun RegisterEventNotification(dxCoreObject: CPointer<*>?, notificationType: UInt, callbackFunction: CPointer<*>?, callbackContext: CPointer<*>?, eventCookie: CPointer<*>?): Int = checkHresult(abiIDXCoreAdapterFactory_6(ptr, dxCoreObject, notificationType, callbackFunction, callbackContext, eventCookie))
    fun RegisterEventNotification(dxCoreObject: CValuesRef<*>?, notificationType: UInt, callbackFunction: CValuesRef<*>?, callbackContext: CValuesRef<*>?, eventCookie: CValuesRef<*>?): Int = memScoped { RegisterEventNotification(dxCoreObject?.getPointer(this), notificationType, callbackFunction?.getPointer(this), callbackContext?.getPointer(this), eventCookie?.getPointer(this)) }
    fun UnregisterEventNotification(eventCookie: UInt): Int = checkHresult(abiIDXCoreAdapterFactory_7(ptr, eventCookie))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x78ee5945u, 0xc36eu, 0x4b13u, 0xa669005dd11c0f06uL)
    }
}

interface IDXCoreAdapterFactoryImpl {
    fun CreateAdapterList(numAttributes: UInt, filterAttributes: COpaquePointer?, riid: COpaquePointer?, ppvAdapterList: COpaquePointer?): Int
    fun GetAdapterByLuid(adapterLUID: COpaquePointer?, riid: COpaquePointer?, ppvAdapter: COpaquePointer?): Int
    fun RegisterEventNotification(dxCoreObject: COpaquePointer?, notificationType: UInt, callbackFunction: COpaquePointer?, callbackContext: COpaquePointer?, eventCookie: COpaquePointer?): Int
    fun UnregisterEventNotification(eventCookie: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x78ee5945u, 0xc36eu, 0x4b13u, 0xa669005dd11c0f06uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x78ee5945u, 0xc36eu, 0x4b13u, 0xa669005dd11c0f06uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDXCoreAdapterFactoryImpl).CreateAdapterList(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXCoreAdapterFactoryImpl).GetAdapterByLuid(a0, a1, a2) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDXCoreAdapterFactoryImpl).RegisterEventNotification(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDXCoreAdapterFactoryImpl).UnregisterEventNotification(a0) } },
            ))
        }
    }
}

private fun abiIDXCoreAdapterFactory1_8(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), address(a3), address(a4))

open class IDXCoreAdapterFactory1(ptr: COpaquePointer) : IDXCoreAdapterFactory(ptr) {
    fun CreateAdapterListByWorkload(workload: UInt, runtimeFilter: UInt, hardwareTypeFilter: UInt, riid: CPointer<*>?, ppvAdapterList: CPointer<*>?): Int = checkHresult(abiIDXCoreAdapterFactory1_8(ptr, workload, runtimeFilter, hardwareTypeFilter, riid, ppvAdapterList))
    fun CreateAdapterListByWorkload(workload: UInt, runtimeFilter: UInt, hardwareTypeFilter: UInt, riid: CValuesRef<*>?, ppvAdapterList: CValuesRef<*>?): Int = memScoped { CreateAdapterListByWorkload(workload, runtimeFilter, hardwareTypeFilter, riid?.getPointer(this), ppvAdapterList?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd5682e19u, 0x6d21u, 0x401cu, 0x827a9a51a4ea35d7uL)
    }
}

interface IDXCoreAdapterFactory1Impl : IDXCoreAdapterFactoryImpl {
    fun CreateAdapterListByWorkload(workload: UInt, runtimeFilter: UInt, hardwareTypeFilter: UInt, riid: COpaquePointer?, ppvAdapterList: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd5682e19u, 0x6d21u, 0x401cu, 0x827a9a51a4ea35d7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd5682e19u, 0x6d21u, 0x401cu, 0x827a9a51a4ea35d7uL), guidOf(0x78ee5945u, 0xc36eu, 0x4b13u, 0xa669005dd11c0f06uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDXCoreAdapterFactory1Impl).CreateAdapterList(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXCoreAdapterFactory1Impl).GetAdapterByLuid(a0, a1, a2) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDXCoreAdapterFactory1Impl).RegisterEventNotification(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDXCoreAdapterFactory1Impl).UnregisterEventNotification(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDXCoreAdapterFactory1Impl).CreateAdapterListByWorkload(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIDXCoreAdapterList_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIDXCoreAdapterList_4(self: COpaquePointer?): UInt = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiIDXCoreAdapterList_5(self: COpaquePointer?): UByte = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUByte()

private fun abiIDXCoreAdapterList_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDXCoreAdapterList_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDXCoreAdapterList_8(self: COpaquePointer?, a0: UInt): UByte = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt()).toUByte()

open class IDXCoreAdapterList(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetAdapter(index: UInt, riid: CPointer<*>?, ppvAdapter: CPointer<*>?): Int = checkHresult(abiIDXCoreAdapterList_3(ptr, index, riid, ppvAdapter))
    fun GetAdapter(index: UInt, riid: CValuesRef<*>?, ppvAdapter: CValuesRef<*>?): Int = memScoped { GetAdapter(index, riid?.getPointer(this), ppvAdapter?.getPointer(this)) }
    fun GetAdapterCount(): UInt = abiIDXCoreAdapterList_4(ptr)
    fun IsStale(): UByte = abiIDXCoreAdapterList_5(ptr)
    fun GetFactory(riid: CPointer<*>?, ppvFactory: CPointer<*>?): Int = checkHresult(abiIDXCoreAdapterList_6(ptr, riid, ppvFactory))
    fun GetFactory(riid: CValuesRef<*>?, ppvFactory: CValuesRef<*>?): Int = memScoped { GetFactory(riid?.getPointer(this), ppvFactory?.getPointer(this)) }
    fun Sort(numPreferences: UInt, preferences: CPointer<*>?): Int = checkHresult(abiIDXCoreAdapterList_7(ptr, numPreferences, preferences))
    fun Sort(numPreferences: UInt, preferences: CValuesRef<*>?): Int = memScoped { Sort(numPreferences, preferences?.getPointer(this)) }
    fun IsAdapterPreferenceSupported(preference: UInt): UByte = abiIDXCoreAdapterList_8(ptr, preference)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x526c7776u, 0x40e9u, 0x459bu, 0xb711f32ad76dfc28uL)
    }
}

interface IDXCoreAdapterListImpl {
    fun GetAdapter(index: UInt, riid: COpaquePointer?, ppvAdapter: COpaquePointer?): Int
    fun GetFactory(riid: COpaquePointer?, ppvFactory: COpaquePointer?): Int
    fun Sort(numPreferences: UInt, preferences: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x526c7776u, 0x40e9u, 0x459bu, 0xb711f32ad76dfc28uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x526c7776u, 0x40e9u, 0x459bu, 0xb711f32ad76dfc28uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXCoreAdapterListImpl).GetAdapter(a0, a1, a2) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXCoreAdapterListImpl).GetFactory(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDXCoreAdapterListImpl).Sort(a0, a1) } },
                null,
            ))
        }
    }
}

