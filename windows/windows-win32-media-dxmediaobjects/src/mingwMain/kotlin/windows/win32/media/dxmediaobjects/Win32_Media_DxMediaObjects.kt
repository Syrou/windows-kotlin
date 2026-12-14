@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.media.dxmediaobjects

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(11)

const val DMO_E_INVALIDSTREAMINDEX: Int = -2147220991

const val DMO_E_INVALIDTYPE: Int = -2147220990

const val DMO_E_TYPE_NOT_SET: Int = -2147220989

const val DMO_E_NOTACCEPTING: Int = -2147220988

const val DMO_E_TYPE_NOT_ACCEPTED: Int = -2147220987

const val DMO_E_NO_MORE_ITEMS: Int = -2147220986

val DMOCATEGORY_AUDIO_DECODER: CValue<GUID> get() = guidOf(0x57f2db8bu, 0xe6bbu, 0x4513u, 0x9d43dcd2a6593125uL)

val DMOCATEGORY_AUDIO_ENCODER: CValue<GUID> get() = guidOf(0x33d9a761u, 0x90c8u, 0x11d0u, 0xbd4300a0c911ce86uL)

val DMOCATEGORY_VIDEO_DECODER: CValue<GUID> get() = guidOf(0x4a69b442u, 0x28beu, 0x4991u, 0x969cb500adf5d8a8uL)

val DMOCATEGORY_VIDEO_ENCODER: CValue<GUID> get() = guidOf(0x33d9a760u, 0x90c8u, 0x11d0u, 0xbd4300a0c911ce86uL)

val DMOCATEGORY_AUDIO_EFFECT: CValue<GUID> get() = guidOf(0xf3602b3fu, 0x592u, 0x48dfu, 0xa4cd674721e7ebebuL)

val DMOCATEGORY_VIDEO_EFFECT: CValue<GUID> get() = guidOf(0xd990ee14u, 0x776cu, 0x4723u, 0xbe463da2f56f10b9uL)

val DMOCATEGORY_AUDIO_CAPTURE_EFFECT: CValue<GUID> get() = guidOf(0xf665aabau, 0x3e09u, 0x4920u, 0xaa5f219811148f09uL)

val DMOCATEGORY_ACOUSTIC_ECHO_CANCEL: CValue<GUID> get() = guidOf(0xbf963d80u, 0xc559u, 0x11d0u, 0x8a2b00a0c9255ac1uL)

val DMOCATEGORY_AUDIO_NOISE_SUPPRESS: CValue<GUID> get() = guidOf(0xe07f903fu, 0x62fdu, 0x4e60u, 0x8cdddea7236665b5uL)

val DMOCATEGORY_AGC: CValue<GUID> get() = guidOf(0xe88c9ba0u, 0xc557u, 0x11d0u, 0x8a2b00a0c9255ac1uL)

fun DMORegister(szName: CPointer<*>?, clsidDMO: CPointer<*>?, guidCategory: CPointer<*>?, dwFlags: UInt, cInTypes: UInt, pInTypes: CPointer<*>?, cOutTypes: UInt, pOutTypes: CPointer<*>?): Int = proc(procs, 0, "msdmo.dll", "DMORegister").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(szName), address(clsidDMO), address(guidCategory), dwFlags.toInt(), cInTypes.toInt(), address(pInTypes), cOutTypes.toInt(), address(pOutTypes))

fun DMORegister(szName: CValuesRef<*>?, clsidDMO: CValuesRef<*>?, guidCategory: CValuesRef<*>?, dwFlags: UInt, cInTypes: UInt, pInTypes: CValuesRef<*>?, cOutTypes: UInt, pOutTypes: CValuesRef<*>?): Int = memScoped { DMORegister(szName?.getPointer(this), clsidDMO?.getPointer(this), guidCategory?.getPointer(this), dwFlags, cInTypes, pInTypes?.getPointer(this), cOutTypes, pOutTypes?.getPointer(this)) }

fun DMOUnregister(clsidDMO: CPointer<*>?, guidCategory: CPointer<*>?): Int = proc(procs, 1, "msdmo.dll", "DMOUnregister").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(clsidDMO), address(guidCategory))

fun DMOUnregister(clsidDMO: CValuesRef<*>?, guidCategory: CValuesRef<*>?): Int = memScoped { DMOUnregister(clsidDMO?.getPointer(this), guidCategory?.getPointer(this)) }

fun DMOEnum(guidCategory: CPointer<*>?, dwFlags: UInt, cInTypes: UInt, pInTypes: CPointer<*>?, cOutTypes: UInt, pOutTypes: CPointer<*>?, ppEnum: CPointer<*>?): Int = proc(procs, 2, "msdmo.dll", "DMOEnum").toCPointer<CFunction<(Long, Int, Int, Long, Int, Long, Long) -> Int>>()!!(address(guidCategory), dwFlags.toInt(), cInTypes.toInt(), address(pInTypes), cOutTypes.toInt(), address(pOutTypes), address(ppEnum))

fun DMOEnum(guidCategory: CValuesRef<*>?, dwFlags: UInt, cInTypes: UInt, pInTypes: CValuesRef<*>?, cOutTypes: UInt, pOutTypes: CValuesRef<*>?, ppEnum: CValuesRef<*>?): Int = memScoped { DMOEnum(guidCategory?.getPointer(this), dwFlags, cInTypes, pInTypes?.getPointer(this), cOutTypes, pOutTypes?.getPointer(this), ppEnum?.getPointer(this)) }

fun DMOGetTypes(clsidDMO: CPointer<*>?, ulInputTypesRequested: UInt, pulInputTypesSupplied: CPointer<*>?, pInputTypes: CPointer<*>?, ulOutputTypesRequested: UInt, pulOutputTypesSupplied: CPointer<*>?, pOutputTypes: CPointer<*>?): Int = proc(procs, 3, "msdmo.dll", "DMOGetTypes").toCPointer<CFunction<(Long, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(clsidDMO), ulInputTypesRequested.toInt(), address(pulInputTypesSupplied), address(pInputTypes), ulOutputTypesRequested.toInt(), address(pulOutputTypesSupplied), address(pOutputTypes))

fun DMOGetTypes(clsidDMO: CValuesRef<*>?, ulInputTypesRequested: UInt, pulInputTypesSupplied: CValuesRef<*>?, pInputTypes: CValuesRef<*>?, ulOutputTypesRequested: UInt, pulOutputTypesSupplied: CValuesRef<*>?, pOutputTypes: CValuesRef<*>?): Int = memScoped { DMOGetTypes(clsidDMO?.getPointer(this), ulInputTypesRequested, pulInputTypesSupplied?.getPointer(this), pInputTypes?.getPointer(this), ulOutputTypesRequested, pulOutputTypesSupplied?.getPointer(this), pOutputTypes?.getPointer(this)) }

fun DMOGetName(clsidDMO: CPointer<*>?, szName: CPointer<*>?): Int = proc(procs, 4, "msdmo.dll", "DMOGetName").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(clsidDMO), address(szName))

fun DMOGetName(clsidDMO: CValuesRef<*>?, szName: CValuesRef<*>?): Int = memScoped { DMOGetName(clsidDMO?.getPointer(this), szName?.getPointer(this)) }

fun MoInitMediaType(pmt: CPointer<*>?, cbFormat: UInt): Int = proc(procs, 5, "msdmo.dll", "MoInitMediaType").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pmt), cbFormat.toInt())

fun MoInitMediaType(pmt: CValuesRef<*>?, cbFormat: UInt): Int = memScoped { MoInitMediaType(pmt?.getPointer(this), cbFormat) }

fun MoFreeMediaType(pmt: CPointer<*>?): Int = proc(procs, 6, "msdmo.dll", "MoFreeMediaType").toCPointer<CFunction<(Long) -> Int>>()!!(address(pmt))

fun MoFreeMediaType(pmt: CValuesRef<*>?): Int = memScoped { MoFreeMediaType(pmt?.getPointer(this)) }

fun MoCopyMediaType(pmtDest: CPointer<*>?, pmtSrc: CPointer<*>?): Int = proc(procs, 7, "msdmo.dll", "MoCopyMediaType").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pmtDest), address(pmtSrc))

fun MoCopyMediaType(pmtDest: CValuesRef<*>?, pmtSrc: CValuesRef<*>?): Int = memScoped { MoCopyMediaType(pmtDest?.getPointer(this), pmtSrc?.getPointer(this)) }

fun MoCreateMediaType(ppmt: CPointer<*>?, cbFormat: UInt): Int = proc(procs, 8, "msdmo.dll", "MoCreateMediaType").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(ppmt), cbFormat.toInt())

fun MoCreateMediaType(ppmt: CValuesRef<*>?, cbFormat: UInt): Int = memScoped { MoCreateMediaType(ppmt?.getPointer(this), cbFormat) }

fun MoDeleteMediaType(pmt: CPointer<*>?): Int = proc(procs, 9, "msdmo.dll", "MoDeleteMediaType").toCPointer<CFunction<(Long) -> Int>>()!!(address(pmt))

fun MoDeleteMediaType(pmt: CValuesRef<*>?): Int = memScoped { MoDeleteMediaType(pmt?.getPointer(this)) }

fun MoDuplicateMediaType(ppmtDest: CPointer<*>?, pmtSrc: CPointer<*>?): Int = proc(procs, 10, "msdmo.dll", "MoDuplicateMediaType").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ppmtDest), address(pmtSrc))

fun MoDuplicateMediaType(ppmtDest: CValuesRef<*>?, pmtSrc: CValuesRef<*>?): Int = memScoped { MoDuplicateMediaType(ppmtDest?.getPointer(this), pmtSrc?.getPointer(this)) }

typealias DMO_ENUM_FLAGS = Int

const val DMO_ENUMF_INCLUDE_KEYED: Int = 1

class DMO_MEDIA_TYPE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    val majortype: GUID get() = memberAt(0L)
    val subtype: GUID get() = memberAt(16L)
    var bFixedSizeSamples: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var bTemporalCompression: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var lSampleSize: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    val formattype: GUID get() = memberAt(44L)
    var pUnk: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var cbFormat: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var pbFormat: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

class DMO_OUTPUT_DATA_BUFFER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var pBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwStatus: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var rtTimestamp: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var rtTimelength: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
}

class DMO_PARTIAL_MEDIATYPE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    val type: GUID get() = memberAt(0L)
    val subtype: GUID get() = memberAt(16L)
}

typealias DMO_REGISTER_FLAGS = Int

const val DMO_REGISTERF_IS_KEYED: Int = 1

private fun abiIDMOQualityControl_3(self: COpaquePointer?, a0: Long): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIDMOQualityControl_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDMOQualityControl_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDMOQualityControl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetNow(rtNow: Long): Int = checkHresult(abiIDMOQualityControl_3(ptr, rtNow))
    fun SetStatus(dwFlags: UInt): Int = checkHresult(abiIDMOQualityControl_4(ptr, dwFlags))
    fun GetStatus(pdwFlags: CPointer<*>?): Int = checkHresult(abiIDMOQualityControl_5(ptr, pdwFlags))
    fun GetStatus(pdwFlags: CValuesRef<*>?): Int = memScoped { GetStatus(pdwFlags?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x65abea96u, 0xcf36u, 0x453fu, 0xaf8a705e98f16260uL)
    }
}

interface IDMOQualityControlImpl {
    fun SetNow(rtNow: Long): Int
    fun SetStatus(dwFlags: UInt): Int
    fun GetStatus(pdwFlags: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x65abea96u, 0xcf36u, 0x453fu, 0xaf8a705e98f16260uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x65abea96u, 0xcf36u, 0x453fu, 0xaf8a705e98f16260uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Long -> implemented(self) { (it as IDMOQualityControlImpl).SetNow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDMOQualityControlImpl).SetStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDMOQualityControlImpl).GetStatus(a0) } },
            ))
        }
    }
}

private fun abiIDMOVideoOutputOptimizations_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDMOVideoOutputOptimizations_4(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIDMOVideoOutputOptimizations_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDMOVideoOutputOptimizations_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IDMOVideoOutputOptimizations(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun QueryOperationModePreferences(ulOutputStreamIndex: UInt, pdwRequestedCapabilities: CPointer<*>?): Int = checkHresult(abiIDMOVideoOutputOptimizations_3(ptr, ulOutputStreamIndex, pdwRequestedCapabilities))
    fun QueryOperationModePreferences(ulOutputStreamIndex: UInt, pdwRequestedCapabilities: CValuesRef<*>?): Int = memScoped { QueryOperationModePreferences(ulOutputStreamIndex, pdwRequestedCapabilities?.getPointer(this)) }
    fun SetOperationMode(ulOutputStreamIndex: UInt, dwEnabledFeatures: UInt): Int = checkHresult(abiIDMOVideoOutputOptimizations_4(ptr, ulOutputStreamIndex, dwEnabledFeatures))
    fun GetCurrentOperationMode(ulOutputStreamIndex: UInt, pdwEnabledFeatures: CPointer<*>?): Int = checkHresult(abiIDMOVideoOutputOptimizations_5(ptr, ulOutputStreamIndex, pdwEnabledFeatures))
    fun GetCurrentOperationMode(ulOutputStreamIndex: UInt, pdwEnabledFeatures: CValuesRef<*>?): Int = memScoped { GetCurrentOperationMode(ulOutputStreamIndex, pdwEnabledFeatures?.getPointer(this)) }
    fun GetCurrentSampleRequirements(ulOutputStreamIndex: UInt, pdwRequestedFeatures: CPointer<*>?): Int = checkHresult(abiIDMOVideoOutputOptimizations_6(ptr, ulOutputStreamIndex, pdwRequestedFeatures))
    fun GetCurrentSampleRequirements(ulOutputStreamIndex: UInt, pdwRequestedFeatures: CValuesRef<*>?): Int = memScoped { GetCurrentSampleRequirements(ulOutputStreamIndex, pdwRequestedFeatures?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbe8f4f4eu, 0x5b16u, 0x4d29u, 0xb3507f6b5d9298acuL)
    }
}

interface IDMOVideoOutputOptimizationsImpl {
    fun QueryOperationModePreferences(ulOutputStreamIndex: UInt, pdwRequestedCapabilities: COpaquePointer?): Int
    fun SetOperationMode(ulOutputStreamIndex: UInt, dwEnabledFeatures: UInt): Int
    fun GetCurrentOperationMode(ulOutputStreamIndex: UInt, pdwEnabledFeatures: COpaquePointer?): Int
    fun GetCurrentSampleRequirements(ulOutputStreamIndex: UInt, pdwRequestedFeatures: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbe8f4f4eu, 0x5b16u, 0x4d29u, 0xb3507f6b5d9298acuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbe8f4f4eu, 0x5b16u, 0x4d29u, 0xb3507f6b5d9298acuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDMOVideoOutputOptimizationsImpl).QueryOperationModePreferences(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IDMOVideoOutputOptimizationsImpl).SetOperationMode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDMOVideoOutputOptimizationsImpl).GetCurrentOperationMode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDMOVideoOutputOptimizationsImpl).GetCurrentSampleRequirements(a0, a1) } },
            ))
        }
    }
}

private fun abiIEnumDMO_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIEnumDMO_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumDMO_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumDMO_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumDMO(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(cItemsToFetch: UInt, pCLSID: CPointer<*>?, Names: CPointer<*>?, pcItemsFetched: CPointer<*>?): Int = checkHresult(abiIEnumDMO_3(ptr, cItemsToFetch, pCLSID, Names, pcItemsFetched))
    fun Next(cItemsToFetch: UInt, pCLSID: CValuesRef<*>?, Names: CValuesRef<*>?, pcItemsFetched: CValuesRef<*>?): Int = memScoped { Next(cItemsToFetch, pCLSID?.getPointer(this), Names?.getPointer(this), pcItemsFetched?.getPointer(this)) }
    fun Skip(cItemsToSkip: UInt): Int = checkHresult(abiIEnumDMO_4(ptr, cItemsToSkip))
    fun Reset(): Int = checkHresult(abiIEnumDMO_5(ptr))
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumDMO_6(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c3cd98au, 0x2bfau, 0x4a53u, 0x9c275249ba64ba0fuL)
    }
}

interface IEnumDMOImpl {
    fun Next(cItemsToFetch: UInt, pCLSID: COpaquePointer?, Names: COpaquePointer?, pcItemsFetched: COpaquePointer?): Int
    fun Skip(cItemsToSkip: UInt): Int
    fun Reset(): Int
    fun Clone(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c3cd98au, 0x2bfau, 0x4a53u, 0x9c275249ba64ba0fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2c3cd98au, 0x2bfau, 0x4a53u, 0x9c275249ba64ba0fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IEnumDMOImpl).Next(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumDMOImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumDMOImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumDMOImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIMediaBuffer_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMediaBuffer_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaBuffer_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IMediaBuffer(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetLength(cbLength: UInt): Int = checkHresult(abiIMediaBuffer_3(ptr, cbLength))
    fun GetMaxLength(pcbMaxLength: CPointer<*>?): Int = checkHresult(abiIMediaBuffer_4(ptr, pcbMaxLength))
    fun GetMaxLength(pcbMaxLength: CValuesRef<*>?): Int = memScoped { GetMaxLength(pcbMaxLength?.getPointer(this)) }
    fun GetBufferAndLength(ppBuffer: CPointer<*>?, pcbLength: CPointer<*>?): Int = checkHresult(abiIMediaBuffer_5(ptr, ppBuffer, pcbLength))
    fun GetBufferAndLength(ppBuffer: CValuesRef<*>?, pcbLength: CValuesRef<*>?): Int = memScoped { GetBufferAndLength(ppBuffer?.getPointer(this), pcbLength?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x59eff8b9u, 0x938cu, 0x4a26u, 0x82f295cb84cdc837uL)
    }
}

interface IMediaBufferImpl {
    fun SetLength(cbLength: UInt): Int
    fun GetMaxLength(pcbMaxLength: COpaquePointer?): Int
    fun GetBufferAndLength(ppBuffer: COpaquePointer?, pcbLength: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x59eff8b9u, 0x938cu, 0x4a26u, 0x82f295cb84cdc837uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x59eff8b9u, 0x938cu, 0x4a26u, 0x82f295cb84cdc837uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IMediaBufferImpl).SetLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMediaBufferImpl).GetMaxLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMediaBufferImpl).GetBufferAndLength(a0, a1) } },
            ))
        }
    }
}

private fun abiIMediaObject_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMediaObject_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMediaObject_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMediaObject_6(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIMediaObject_7(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIMediaObject_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt())

private fun abiIMediaObject_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt())

private fun abiIMediaObject_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMediaObject_11(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMediaObject_12(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIMediaObject_13(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIMediaObject_14(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMediaObject_15(self: COpaquePointer?, a0: UInt, a1: Long): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIMediaObject_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMediaObject_17(self: COpaquePointer?, a0: UInt): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMediaObject_18(self: COpaquePointer?): Int = method(self, 18).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMediaObject_19(self: COpaquePointer?): Int = method(self, 19).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMediaObject_20(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMediaObject_21(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: Long, a4: Long): Int = method(self, 21).toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), a3, a4)

private fun abiIMediaObject_22(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3))

private fun abiIMediaObject_23(self: COpaquePointer?, a0: Int): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IMediaObject(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetStreamCount(pcInputStreams: CPointer<*>?, pcOutputStreams: CPointer<*>?): Int = checkHresult(abiIMediaObject_3(ptr, pcInputStreams, pcOutputStreams))
    fun GetStreamCount(pcInputStreams: CValuesRef<*>?, pcOutputStreams: CValuesRef<*>?): Int = memScoped { GetStreamCount(pcInputStreams?.getPointer(this), pcOutputStreams?.getPointer(this)) }
    fun GetInputStreamInfo(dwInputStreamIndex: UInt, pdwFlags: CPointer<*>?): Int = checkHresult(abiIMediaObject_4(ptr, dwInputStreamIndex, pdwFlags))
    fun GetInputStreamInfo(dwInputStreamIndex: UInt, pdwFlags: CValuesRef<*>?): Int = memScoped { GetInputStreamInfo(dwInputStreamIndex, pdwFlags?.getPointer(this)) }
    fun GetOutputStreamInfo(dwOutputStreamIndex: UInt, pdwFlags: CPointer<*>?): Int = checkHresult(abiIMediaObject_5(ptr, dwOutputStreamIndex, pdwFlags))
    fun GetOutputStreamInfo(dwOutputStreamIndex: UInt, pdwFlags: CValuesRef<*>?): Int = memScoped { GetOutputStreamInfo(dwOutputStreamIndex, pdwFlags?.getPointer(this)) }
    fun GetInputType(dwInputStreamIndex: UInt, dwTypeIndex: UInt, pmt: CPointer<*>?): Int = checkHresult(abiIMediaObject_6(ptr, dwInputStreamIndex, dwTypeIndex, pmt))
    fun GetInputType(dwInputStreamIndex: UInt, dwTypeIndex: UInt, pmt: CValuesRef<*>?): Int = memScoped { GetInputType(dwInputStreamIndex, dwTypeIndex, pmt?.getPointer(this)) }
    fun GetOutputType(dwOutputStreamIndex: UInt, dwTypeIndex: UInt, pmt: CPointer<*>?): Int = checkHresult(abiIMediaObject_7(ptr, dwOutputStreamIndex, dwTypeIndex, pmt))
    fun GetOutputType(dwOutputStreamIndex: UInt, dwTypeIndex: UInt, pmt: CValuesRef<*>?): Int = memScoped { GetOutputType(dwOutputStreamIndex, dwTypeIndex, pmt?.getPointer(this)) }
    fun SetInputType(dwInputStreamIndex: UInt, pmt: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiIMediaObject_8(ptr, dwInputStreamIndex, pmt, dwFlags))
    fun SetInputType(dwInputStreamIndex: UInt, pmt: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { SetInputType(dwInputStreamIndex, pmt?.getPointer(this), dwFlags) }
    fun SetOutputType(dwOutputStreamIndex: UInt, pmt: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiIMediaObject_9(ptr, dwOutputStreamIndex, pmt, dwFlags))
    fun SetOutputType(dwOutputStreamIndex: UInt, pmt: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { SetOutputType(dwOutputStreamIndex, pmt?.getPointer(this), dwFlags) }
    fun GetInputCurrentType(dwInputStreamIndex: UInt, pmt: CPointer<*>?): Int = checkHresult(abiIMediaObject_10(ptr, dwInputStreamIndex, pmt))
    fun GetInputCurrentType(dwInputStreamIndex: UInt, pmt: CValuesRef<*>?): Int = memScoped { GetInputCurrentType(dwInputStreamIndex, pmt?.getPointer(this)) }
    fun GetOutputCurrentType(dwOutputStreamIndex: UInt, pmt: CPointer<*>?): Int = checkHresult(abiIMediaObject_11(ptr, dwOutputStreamIndex, pmt))
    fun GetOutputCurrentType(dwOutputStreamIndex: UInt, pmt: CValuesRef<*>?): Int = memScoped { GetOutputCurrentType(dwOutputStreamIndex, pmt?.getPointer(this)) }
    fun GetInputSizeInfo(dwInputStreamIndex: UInt, pcbSize: CPointer<*>?, pcbMaxLookahead: CPointer<*>?, pcbAlignment: CPointer<*>?): Int = checkHresult(abiIMediaObject_12(ptr, dwInputStreamIndex, pcbSize, pcbMaxLookahead, pcbAlignment))
    fun GetInputSizeInfo(dwInputStreamIndex: UInt, pcbSize: CValuesRef<*>?, pcbMaxLookahead: CValuesRef<*>?, pcbAlignment: CValuesRef<*>?): Int = memScoped { GetInputSizeInfo(dwInputStreamIndex, pcbSize?.getPointer(this), pcbMaxLookahead?.getPointer(this), pcbAlignment?.getPointer(this)) }
    fun GetOutputSizeInfo(dwOutputStreamIndex: UInt, pcbSize: CPointer<*>?, pcbAlignment: CPointer<*>?): Int = checkHresult(abiIMediaObject_13(ptr, dwOutputStreamIndex, pcbSize, pcbAlignment))
    fun GetOutputSizeInfo(dwOutputStreamIndex: UInt, pcbSize: CValuesRef<*>?, pcbAlignment: CValuesRef<*>?): Int = memScoped { GetOutputSizeInfo(dwOutputStreamIndex, pcbSize?.getPointer(this), pcbAlignment?.getPointer(this)) }
    fun GetInputMaxLatency(dwInputStreamIndex: UInt, prtMaxLatency: CPointer<*>?): Int = checkHresult(abiIMediaObject_14(ptr, dwInputStreamIndex, prtMaxLatency))
    fun GetInputMaxLatency(dwInputStreamIndex: UInt, prtMaxLatency: CValuesRef<*>?): Int = memScoped { GetInputMaxLatency(dwInputStreamIndex, prtMaxLatency?.getPointer(this)) }
    fun SetInputMaxLatency(dwInputStreamIndex: UInt, rtMaxLatency: Long): Int = checkHresult(abiIMediaObject_15(ptr, dwInputStreamIndex, rtMaxLatency))
    fun Flush(): Int = checkHresult(abiIMediaObject_16(ptr))
    fun Discontinuity(dwInputStreamIndex: UInt): Int = checkHresult(abiIMediaObject_17(ptr, dwInputStreamIndex))
    fun AllocateStreamingResources(): Int = checkHresult(abiIMediaObject_18(ptr))
    fun FreeStreamingResources(): Int = checkHresult(abiIMediaObject_19(ptr))
    fun GetInputStatus(dwInputStreamIndex: UInt, dwFlags: CPointer<*>?): Int = checkHresult(abiIMediaObject_20(ptr, dwInputStreamIndex, dwFlags))
    fun GetInputStatus(dwInputStreamIndex: UInt, dwFlags: CValuesRef<*>?): Int = memScoped { GetInputStatus(dwInputStreamIndex, dwFlags?.getPointer(this)) }
    fun ProcessInput(dwInputStreamIndex: UInt, pBuffer: CPointer<*>?, dwFlags: UInt, rtTimestamp: Long, rtTimelength: Long): Int = checkHresult(abiIMediaObject_21(ptr, dwInputStreamIndex, pBuffer, dwFlags, rtTimestamp, rtTimelength))
    fun ProcessInput(dwInputStreamIndex: UInt, pBuffer: CValuesRef<*>?, dwFlags: UInt, rtTimestamp: Long, rtTimelength: Long): Int = memScoped { ProcessInput(dwInputStreamIndex, pBuffer?.getPointer(this), dwFlags, rtTimestamp, rtTimelength) }
    fun ProcessOutput(dwFlags: UInt, cOutputBufferCount: UInt, pOutputBuffers: CPointer<*>?, pdwStatus: CPointer<*>?): Int = checkHresult(abiIMediaObject_22(ptr, dwFlags, cOutputBufferCount, pOutputBuffers, pdwStatus))
    fun ProcessOutput(dwFlags: UInt, cOutputBufferCount: UInt, pOutputBuffers: CValuesRef<*>?, pdwStatus: CValuesRef<*>?): Int = memScoped { ProcessOutput(dwFlags, cOutputBufferCount, pOutputBuffers?.getPointer(this), pdwStatus?.getPointer(this)) }
    fun Lock(bLock: Int): Int = checkHresult(abiIMediaObject_23(ptr, bLock))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd8ad0f58u, 0x5494u, 0x4102u, 0x97c5ec798e59bcf4uL)
    }
}

interface IMediaObjectImpl {
    fun GetStreamCount(pcInputStreams: COpaquePointer?, pcOutputStreams: COpaquePointer?): Int
    fun GetInputStreamInfo(dwInputStreamIndex: UInt, pdwFlags: COpaquePointer?): Int
    fun GetOutputStreamInfo(dwOutputStreamIndex: UInt, pdwFlags: COpaquePointer?): Int
    fun GetInputType(dwInputStreamIndex: UInt, dwTypeIndex: UInt, pmt: COpaquePointer?): Int
    fun GetOutputType(dwOutputStreamIndex: UInt, dwTypeIndex: UInt, pmt: COpaquePointer?): Int
    fun SetInputType(dwInputStreamIndex: UInt, pmt: COpaquePointer?, dwFlags: UInt): Int
    fun SetOutputType(dwOutputStreamIndex: UInt, pmt: COpaquePointer?, dwFlags: UInt): Int
    fun GetInputCurrentType(dwInputStreamIndex: UInt, pmt: COpaquePointer?): Int
    fun GetOutputCurrentType(dwOutputStreamIndex: UInt, pmt: COpaquePointer?): Int
    fun GetInputSizeInfo(dwInputStreamIndex: UInt, pcbSize: COpaquePointer?, pcbMaxLookahead: COpaquePointer?, pcbAlignment: COpaquePointer?): Int
    fun GetOutputSizeInfo(dwOutputStreamIndex: UInt, pcbSize: COpaquePointer?, pcbAlignment: COpaquePointer?): Int
    fun GetInputMaxLatency(dwInputStreamIndex: UInt, prtMaxLatency: COpaquePointer?): Int
    fun SetInputMaxLatency(dwInputStreamIndex: UInt, rtMaxLatency: Long): Int
    fun Flush(): Int
    fun Discontinuity(dwInputStreamIndex: UInt): Int
    fun AllocateStreamingResources(): Int
    fun FreeStreamingResources(): Int
    fun GetInputStatus(dwInputStreamIndex: UInt, dwFlags: COpaquePointer?): Int
    fun ProcessInput(dwInputStreamIndex: UInt, pBuffer: COpaquePointer?, dwFlags: UInt, rtTimestamp: Long, rtTimelength: Long): Int
    fun ProcessOutput(dwFlags: UInt, cOutputBufferCount: UInt, pOutputBuffers: COpaquePointer?, pdwStatus: COpaquePointer?): Int
    fun Lock(bLock: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd8ad0f58u, 0x5494u, 0x4102u, 0x97c5ec798e59bcf4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd8ad0f58u, 0x5494u, 0x4102u, 0x97c5ec798e59bcf4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMediaObjectImpl).GetStreamCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMediaObjectImpl).GetInputStreamInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMediaObjectImpl).GetOutputStreamInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMediaObjectImpl).GetInputType(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMediaObjectImpl).GetOutputType(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IMediaObjectImpl).SetInputType(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IMediaObjectImpl).SetOutputType(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMediaObjectImpl).GetInputCurrentType(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMediaObjectImpl).GetOutputCurrentType(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMediaObjectImpl).GetInputSizeInfo(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMediaObjectImpl).GetOutputSizeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMediaObjectImpl).GetInputMaxLatency(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Long -> implemented(self) { (it as IMediaObjectImpl).SetInputMaxLatency(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMediaObjectImpl).Flush() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IMediaObjectImpl).Discontinuity(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMediaObjectImpl).AllocateStreamingResources() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMediaObjectImpl).FreeStreamingResources() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMediaObjectImpl).GetInputStatus(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: Long, a4: Long -> implemented(self) { (it as IMediaObjectImpl).ProcessInput(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMediaObjectImpl).ProcessOutput(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMediaObjectImpl).Lock(a0) } },
            ))
        }
    }
}

private fun abiIMediaObjectInPlace_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: Long, a3: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2, a3.toInt())

private fun abiIMediaObjectInPlace_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaObjectInPlace_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMediaObjectInPlace(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Process(ulSize: UInt, pData: CPointer<*>?, refTimeStart: Long, dwFlags: UInt): Int = checkHresult(abiIMediaObjectInPlace_3(ptr, ulSize, pData, refTimeStart, dwFlags))
    fun Process(ulSize: UInt, pData: CValuesRef<*>?, refTimeStart: Long, dwFlags: UInt): Int = memScoped { Process(ulSize, pData?.getPointer(this), refTimeStart, dwFlags) }
    fun Clone(ppMediaObject: CPointer<*>?): Int = checkHresult(abiIMediaObjectInPlace_4(ptr, ppMediaObject))
    fun Clone(ppMediaObject: CValuesRef<*>?): Int = memScoped { Clone(ppMediaObject?.getPointer(this)) }
    fun GetLatency(pLatencyTime: CPointer<*>?): Int = checkHresult(abiIMediaObjectInPlace_5(ptr, pLatencyTime))
    fun GetLatency(pLatencyTime: CValuesRef<*>?): Int = memScoped { GetLatency(pLatencyTime?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x651b9ad0u, 0xfc7u, 0x4aa9u, 0x9538d89931010741uL)
    }
}

interface IMediaObjectInPlaceImpl {
    fun Process(ulSize: UInt, pData: COpaquePointer?, refTimeStart: Long, dwFlags: UInt): Int
    fun Clone(ppMediaObject: COpaquePointer?): Int
    fun GetLatency(pLatencyTime: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x651b9ad0u, 0xfc7u, 0x4aa9u, 0x9538d89931010741uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x651b9ad0u, 0xfc7u, 0x4aa9u, 0x9538d89931010741uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Long, a3: UInt -> implemented(self) { (it as IMediaObjectInPlaceImpl).Process(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMediaObjectInPlaceImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMediaObjectInPlaceImpl).GetLatency(a0) } },
            ))
        }
    }
}

typealias _DMO_INPLACE_PROCESS_FLAGS = Int

const val DMO_INPLACE_NORMAL: Int = 0

const val DMO_INPLACE_ZERO: Int = 1

typealias _DMO_INPUT_DATA_BUFFER_FLAGS = Int

const val DMO_INPUT_DATA_BUFFERF_SYNCPOINT: Int = 1

const val DMO_INPUT_DATA_BUFFERF_TIME: Int = 2

const val DMO_INPUT_DATA_BUFFERF_TIMELENGTH: Int = 4

const val DMO_INPUT_DATA_BUFFERF_DISCONTINUITY: Int = 8

typealias _DMO_INPUT_STATUS_FLAGS = Int

const val DMO_INPUT_STATUSF_ACCEPT_DATA: Int = 1

typealias _DMO_INPUT_STREAM_INFO_FLAGS = Int

const val DMO_INPUT_STREAMF_WHOLE_SAMPLES: Int = 1

const val DMO_INPUT_STREAMF_SINGLE_SAMPLE_PER_BUFFER: Int = 2

const val DMO_INPUT_STREAMF_FIXED_SAMPLE_SIZE: Int = 4

const val DMO_INPUT_STREAMF_HOLDS_BUFFERS: Int = 8

typealias _DMO_OUTPUT_DATA_BUFFER_FLAGS = Int

const val DMO_OUTPUT_DATA_BUFFERF_SYNCPOINT: Int = 1

const val DMO_OUTPUT_DATA_BUFFERF_TIME: Int = 2

const val DMO_OUTPUT_DATA_BUFFERF_TIMELENGTH: Int = 4

const val DMO_OUTPUT_DATA_BUFFERF_DISCONTINUITY: Int = 8

const val DMO_OUTPUT_DATA_BUFFERF_INCOMPLETE: Int = 16777216

typealias _DMO_OUTPUT_STREAM_INFO_FLAGS = Int

const val DMO_OUTPUT_STREAMF_WHOLE_SAMPLES: Int = 1

const val DMO_OUTPUT_STREAMF_SINGLE_SAMPLE_PER_BUFFER: Int = 2

const val DMO_OUTPUT_STREAMF_FIXED_SAMPLE_SIZE: Int = 4

const val DMO_OUTPUT_STREAMF_DISCARDABLE: Int = 8

const val DMO_OUTPUT_STREAMF_OPTIONAL: Int = 16

typealias _DMO_PROCESS_OUTPUT_FLAGS = Int

const val DMO_PROCESS_OUTPUT_DISCARD_WHEN_NO_BUFFER: Int = 1

typealias _DMO_QUALITY_STATUS_FLAGS = Int

const val DMO_QUALITY_STATUS_ENABLED: Int = 1

typealias _DMO_SET_TYPE_FLAGS = Int

const val DMO_SET_TYPEF_TEST_ONLY: Int = 1

const val DMO_SET_TYPEF_CLEAR: Int = 2

typealias _DMO_VIDEO_OUTPUT_STREAM_FLAGS = Int

const val DMO_VOSF_NEEDS_PREVIOUS_SAMPLE: Int = 1

