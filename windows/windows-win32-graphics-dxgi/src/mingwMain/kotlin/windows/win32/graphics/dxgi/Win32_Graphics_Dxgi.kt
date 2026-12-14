@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.graphics.dxgi

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(6)

const val DXGI_MAX_SWAP_CHAIN_BUFFERS: UInt = 0x10u

const val DXGI_DEBUG_BINARY_VERSION: UInt = 0x1u

val DXGI_DEBUG_ALL: CValue<GUID> get() = guidOf(0xe48ae283u, 0xda80u, 0x490bu, 0x87e643e9a9cfda08uL)

val DXGI_DEBUG_DX: CValue<GUID> get() = guidOf(0x35cdd7fcu, 0x13b2u, 0x421du, 0xa5d77e4451287d64uL)

val DXGI_DEBUG_DXGI: CValue<GUID> get() = guidOf(0x25cddaa4u, 0xb1c6u, 0x47e1u, 0xac3e98875b5a2e2auL)

val DXGI_DEBUG_APP: CValue<GUID> get() = guidOf(0x6cd6e01u, 0x4219u, 0x4ebdu, 0x870927ed23360c62uL)

const val DXGI_INFO_QUEUE_MESSAGE_ID_STRING_FROM_APPLICATION: UInt = 0x0u

const val DXGI_INFO_QUEUE_DEFAULT_MESSAGE_COUNT_LIMIT: UInt = 0x400u

const val DXGI_ERROR_INVALID_CALL: Int = -2005270527

const val DXGI_ERROR_NOT_FOUND: Int = -2005270526

const val DXGI_ERROR_MORE_DATA: Int = -2005270525

const val DXGI_ERROR_UNSUPPORTED: Int = -2005270524

const val DXGI_ERROR_DEVICE_REMOVED: Int = -2005270523

const val DXGI_ERROR_DEVICE_HUNG: Int = -2005270522

const val DXGI_ERROR_DEVICE_RESET: Int = -2005270521

const val DXGI_ERROR_WAS_STILL_DRAWING: Int = -2005270518

const val DXGI_ERROR_FRAME_STATISTICS_DISJOINT: Int = -2005270517

const val DXGI_ERROR_GRAPHICS_VIDPN_SOURCE_IN_USE: Int = -2005270516

const val DXGI_ERROR_DRIVER_INTERNAL_ERROR: Int = -2005270496

const val DXGI_ERROR_NONEXCLUSIVE: Int = -2005270495

const val DXGI_ERROR_NOT_CURRENTLY_AVAILABLE: Int = -2005270494

const val DXGI_ERROR_REMOTE_CLIENT_DISCONNECTED: Int = -2005270493

const val DXGI_ERROR_REMOTE_OUTOFMEMORY: Int = -2005270492

const val DXGI_ERROR_ACCESS_LOST: Int = -2005270490

const val DXGI_ERROR_WAIT_TIMEOUT: Int = -2005270489

const val DXGI_ERROR_SESSION_DISCONNECTED: Int = -2005270488

const val DXGI_ERROR_RESTRICT_TO_OUTPUT_STALE: Int = -2005270487

const val DXGI_ERROR_CANNOT_PROTECT_CONTENT: Int = -2005270486

const val DXGI_ERROR_ACCESS_DENIED: Int = -2005270485

const val DXGI_ERROR_NAME_ALREADY_EXISTS: Int = -2005270484

const val DXGI_ERROR_SDK_COMPONENT_MISSING: Int = -2005270483

const val DXGI_ERROR_NOT_CURRENT: Int = -2005270482

const val DXGI_ERROR_HW_PROTECTION_OUTOFMEMORY: Int = -2005270480

const val DXGI_ERROR_DYNAMIC_CODE_POLICY_VIOLATION: Int = -2005270479

const val DXGI_ERROR_NON_COMPOSITED_UI: Int = -2005270478

const val DXGI_ERROR_MODE_CHANGE_IN_PROGRESS: Int = -2005270491

const val DXGI_ERROR_CACHE_CORRUPT: Int = -2005270477

const val DXGI_ERROR_CACHE_FULL: Int = -2005270476

const val DXGI_ERROR_CACHE_HASH_COLLISION: Int = -2005270475

const val DXGI_ERROR_ALREADY_EXISTS: Int = -2005270474

const val DXGI_ERROR_MPO_UNPINNED: Int = -2005270428

const val DXGI_ERROR_SETDISPLAYMODE_REQUIRED: Int = -2005270427

fun CreateDXGIFactory(riid: CPointer<*>?, ppFactory: CPointer<*>?): Int = proc(procs, 0, "dxgi.dll", "CreateDXGIFactory").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(riid), address(ppFactory))

fun CreateDXGIFactory(riid: CValuesRef<*>?, ppFactory: CValuesRef<*>?): Int = memScoped { CreateDXGIFactory(riid?.getPointer(this), ppFactory?.getPointer(this)) }

fun CreateDXGIFactory1(riid: CPointer<*>?, ppFactory: CPointer<*>?): Int = proc(procs, 1, "dxgi.dll", "CreateDXGIFactory1").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(riid), address(ppFactory))

fun CreateDXGIFactory1(riid: CValuesRef<*>?, ppFactory: CValuesRef<*>?): Int = memScoped { CreateDXGIFactory1(riid?.getPointer(this), ppFactory?.getPointer(this)) }

fun CreateDXGIFactory2(Flags: UInt, riid: CPointer<*>?, ppFactory: CPointer<*>?): Int = proc(procs, 2, "dxgi.dll", "CreateDXGIFactory2").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(Flags.toInt(), address(riid), address(ppFactory))

fun CreateDXGIFactory2(Flags: UInt, riid: CValuesRef<*>?, ppFactory: CValuesRef<*>?): Int = memScoped { CreateDXGIFactory2(Flags, riid?.getPointer(this), ppFactory?.getPointer(this)) }

fun DXGIGetDebugInterface1(Flags: UInt, riid: CPointer<*>?, pDebug: CPointer<*>?): Int = proc(procs, 3, "dxgi.dll", "DXGIGetDebugInterface1").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(Flags.toInt(), address(riid), address(pDebug))

fun DXGIGetDebugInterface1(Flags: UInt, riid: CValuesRef<*>?, pDebug: CValuesRef<*>?): Int = memScoped { DXGIGetDebugInterface1(Flags, riid?.getPointer(this), pDebug?.getPointer(this)) }

fun DXGIDeclareAdapterRemovalSupport(): Int = proc(procs, 4, "dxgi.dll", "DXGIDeclareAdapterRemovalSupport").toCPointer<CFunction<() -> Int>>()!!()

fun DXGIDisableVBlankVirtualization(): Int = proc(procs, 5, "dxgi.dll", "DXGIDisableVBlankVirtualization").toCPointer<CFunction<() -> Int>>()!!()

class DXGI_ADAPTER_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(304, 8)

    val Description: CPointer<UShortVar> get() = arrayMemberAt(0L)
    var VendorId: UInt
        get() = memberAt<UIntVar>(256L).value
        set(value) {
            memberAt<UIntVar>(256L).value = value
        }
    var DeviceId: UInt
        get() = memberAt<UIntVar>(260L).value
        set(value) {
            memberAt<UIntVar>(260L).value = value
        }
    var SubSysId: UInt
        get() = memberAt<UIntVar>(264L).value
        set(value) {
            memberAt<UIntVar>(264L).value = value
        }
    var Revision: UInt
        get() = memberAt<UIntVar>(268L).value
        set(value) {
            memberAt<UIntVar>(268L).value = value
        }
    var DedicatedVideoMemory: ULong
        get() = memberAt<ULongVar>(272L).value
        set(value) {
            memberAt<ULongVar>(272L).value = value
        }
    var DedicatedSystemMemory: ULong
        get() = memberAt<ULongVar>(280L).value
        set(value) {
            memberAt<ULongVar>(280L).value = value
        }
    var SharedSystemMemory: ULong
        get() = memberAt<ULongVar>(288L).value
        set(value) {
            memberAt<ULongVar>(288L).value = value
        }
    val AdapterLuid: platform.windows.LUID get() = memberAt(296L)
}

class DXGI_ADAPTER_DESC1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(312, 8)

    val Description: CPointer<UShortVar> get() = arrayMemberAt(0L)
    var VendorId: UInt
        get() = memberAt<UIntVar>(256L).value
        set(value) {
            memberAt<UIntVar>(256L).value = value
        }
    var DeviceId: UInt
        get() = memberAt<UIntVar>(260L).value
        set(value) {
            memberAt<UIntVar>(260L).value = value
        }
    var SubSysId: UInt
        get() = memberAt<UIntVar>(264L).value
        set(value) {
            memberAt<UIntVar>(264L).value = value
        }
    var Revision: UInt
        get() = memberAt<UIntVar>(268L).value
        set(value) {
            memberAt<UIntVar>(268L).value = value
        }
    var DedicatedVideoMemory: ULong
        get() = memberAt<ULongVar>(272L).value
        set(value) {
            memberAt<ULongVar>(272L).value = value
        }
    var DedicatedSystemMemory: ULong
        get() = memberAt<ULongVar>(280L).value
        set(value) {
            memberAt<ULongVar>(280L).value = value
        }
    var SharedSystemMemory: ULong
        get() = memberAt<ULongVar>(288L).value
        set(value) {
            memberAt<ULongVar>(288L).value = value
        }
    val AdapterLuid: platform.windows.LUID get() = memberAt(296L)
    var Flags: UInt
        get() = memberAt<UIntVar>(304L).value
        set(value) {
            memberAt<UIntVar>(304L).value = value
        }
}

class DXGI_ADAPTER_DESC2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(320, 8)

    val Description: CPointer<UShortVar> get() = arrayMemberAt(0L)
    var VendorId: UInt
        get() = memberAt<UIntVar>(256L).value
        set(value) {
            memberAt<UIntVar>(256L).value = value
        }
    var DeviceId: UInt
        get() = memberAt<UIntVar>(260L).value
        set(value) {
            memberAt<UIntVar>(260L).value = value
        }
    var SubSysId: UInt
        get() = memberAt<UIntVar>(264L).value
        set(value) {
            memberAt<UIntVar>(264L).value = value
        }
    var Revision: UInt
        get() = memberAt<UIntVar>(268L).value
        set(value) {
            memberAt<UIntVar>(268L).value = value
        }
    var DedicatedVideoMemory: ULong
        get() = memberAt<ULongVar>(272L).value
        set(value) {
            memberAt<ULongVar>(272L).value = value
        }
    var DedicatedSystemMemory: ULong
        get() = memberAt<ULongVar>(280L).value
        set(value) {
            memberAt<ULongVar>(280L).value = value
        }
    var SharedSystemMemory: ULong
        get() = memberAt<ULongVar>(288L).value
        set(value) {
            memberAt<ULongVar>(288L).value = value
        }
    val AdapterLuid: platform.windows.LUID get() = memberAt(296L)
    var Flags: UInt
        get() = memberAt<UIntVar>(304L).value
        set(value) {
            memberAt<UIntVar>(304L).value = value
        }
    var GraphicsPreemptionGranularity: Int
        get() = memberAt<IntVar>(308L).value
        set(value) {
            memberAt<IntVar>(308L).value = value
        }
    var ComputePreemptionGranularity: Int
        get() = memberAt<IntVar>(312L).value
        set(value) {
            memberAt<IntVar>(312L).value = value
        }
}

class DXGI_ADAPTER_DESC3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(320, 8)

    val Description: CPointer<UShortVar> get() = arrayMemberAt(0L)
    var VendorId: UInt
        get() = memberAt<UIntVar>(256L).value
        set(value) {
            memberAt<UIntVar>(256L).value = value
        }
    var DeviceId: UInt
        get() = memberAt<UIntVar>(260L).value
        set(value) {
            memberAt<UIntVar>(260L).value = value
        }
    var SubSysId: UInt
        get() = memberAt<UIntVar>(264L).value
        set(value) {
            memberAt<UIntVar>(264L).value = value
        }
    var Revision: UInt
        get() = memberAt<UIntVar>(268L).value
        set(value) {
            memberAt<UIntVar>(268L).value = value
        }
    var DedicatedVideoMemory: ULong
        get() = memberAt<ULongVar>(272L).value
        set(value) {
            memberAt<ULongVar>(272L).value = value
        }
    var DedicatedSystemMemory: ULong
        get() = memberAt<ULongVar>(280L).value
        set(value) {
            memberAt<ULongVar>(280L).value = value
        }
    var SharedSystemMemory: ULong
        get() = memberAt<ULongVar>(288L).value
        set(value) {
            memberAt<ULongVar>(288L).value = value
        }
    val AdapterLuid: platform.windows.LUID get() = memberAt(296L)
    var Flags: Int
        get() = memberAt<IntVar>(304L).value
        set(value) {
            memberAt<IntVar>(304L).value = value
        }
    var GraphicsPreemptionGranularity: Int
        get() = memberAt<IntVar>(308L).value
        set(value) {
            memberAt<IntVar>(308L).value = value
        }
    var ComputePreemptionGranularity: Int
        get() = memberAt<IntVar>(312L).value
        set(value) {
            memberAt<IntVar>(312L).value = value
        }
}

class DXGI_ADAPTER_DESC4(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(320, 8)

    val Description: CPointer<UShortVar> get() = arrayMemberAt(0L)
    var VendorId: UInt
        get() = memberAt<UIntVar>(256L).value
        set(value) {
            memberAt<UIntVar>(256L).value = value
        }
    var DeviceId: UInt
        get() = memberAt<UIntVar>(260L).value
        set(value) {
            memberAt<UIntVar>(260L).value = value
        }
    var SubSysId: UInt
        get() = memberAt<UIntVar>(264L).value
        set(value) {
            memberAt<UIntVar>(264L).value = value
        }
    var Revision: UInt
        get() = memberAt<UIntVar>(268L).value
        set(value) {
            memberAt<UIntVar>(268L).value = value
        }
    var DedicatedVideoMemory: ULong
        get() = memberAt<ULongVar>(272L).value
        set(value) {
            memberAt<ULongVar>(272L).value = value
        }
    var DedicatedSystemMemory: ULong
        get() = memberAt<ULongVar>(280L).value
        set(value) {
            memberAt<ULongVar>(280L).value = value
        }
    var SharedSystemMemory: ULong
        get() = memberAt<ULongVar>(288L).value
        set(value) {
            memberAt<ULongVar>(288L).value = value
        }
    val AdapterLuid: platform.windows.LUID get() = memberAt(296L)
    var Flags: Int
        get() = memberAt<IntVar>(304L).value
        set(value) {
            memberAt<IntVar>(304L).value = value
        }
    var GraphicsPreemptionGranularity: Int
        get() = memberAt<IntVar>(308L).value
        set(value) {
            memberAt<IntVar>(308L).value = value
        }
    var ComputePreemptionGranularity: Int
        get() = memberAt<IntVar>(312L).value
        set(value) {
            memberAt<IntVar>(312L).value = value
        }
}

typealias DXGI_ADAPTER_FLAG = Int

const val DXGI_ADAPTER_FLAG_NONE: Int = 0

const val DXGI_ADAPTER_FLAG_REMOTE: Int = 1

const val DXGI_ADAPTER_FLAG_SOFTWARE: Int = 2

typealias DXGI_ADAPTER_FLAG3 = Int

const val DXGI_ADAPTER_FLAG3_NONE: Int = 0

const val DXGI_ADAPTER_FLAG3_REMOTE: Int = 1

const val DXGI_ADAPTER_FLAG3_SOFTWARE: Int = 2

const val DXGI_ADAPTER_FLAG3_ACG_COMPATIBLE: Int = 4

const val DXGI_ADAPTER_FLAG3_SUPPORT_MONITORED_FENCES: Int = 8

const val DXGI_ADAPTER_FLAG3_SUPPORT_NON_MONITORED_FENCES: Int = 16

const val DXGI_ADAPTER_FLAG3_KEYED_MUTEX_CONFORMANCE: Int = 32

typealias DXGI_ADAPTER_FLAG4 = Int

const val DXGI_ADAPTER_FLAG4_NONE: Int = 0

const val DXGI_ADAPTER_FLAG4_REMOTE: Int = 1

const val DXGI_ADAPTER_FLAG4_SOFTWARE: Int = 2

const val DXGI_ADAPTER_FLAG4_ACG_COMPATIBLE: Int = 4

const val DXGI_ADAPTER_FLAG4_SUPPORT_MONITORED_FENCES: Int = 8

const val DXGI_ADAPTER_FLAG4_SUPPORT_NON_MONITORED_FENCES: Int = 16

const val DXGI_ADAPTER_FLAG4_KEYED_MUTEX_CONFORMANCE: Int = 32

const val DXGI_ADAPTER_FLAG4_SUPPORT_SINGLE_ADAPTER_HYBRID_MODE: Int = 64

typealias DXGI_COMPUTE_PREEMPTION_GRANULARITY = Int

const val DXGI_COMPUTE_PREEMPTION_DMA_BUFFER_BOUNDARY: Int = 0

const val DXGI_COMPUTE_PREEMPTION_DISPATCH_BOUNDARY: Int = 1

const val DXGI_COMPUTE_PREEMPTION_THREAD_GROUP_BOUNDARY: Int = 2

const val DXGI_COMPUTE_PREEMPTION_THREAD_BOUNDARY: Int = 3

const val DXGI_COMPUTE_PREEMPTION_INSTRUCTION_BOUNDARY: Int = 4

typealias DXGI_CREATE_FACTORY_FLAGS = UInt

const val DXGI_CREATE_FACTORY_DEBUG: UInt = 0x1u

typealias DXGI_DEBUG_RLO_FLAGS = Int

const val DXGI_DEBUG_RLO_SUMMARY: Int = 1

const val DXGI_DEBUG_RLO_DETAIL: Int = 2

const val DXGI_DEBUG_RLO_IGNORE_INTERNAL: Int = 4

const val DXGI_DEBUG_RLO_ALL: Int = 7

class DXGI_DECODE_SWAP_CHAIN_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class DXGI_DISPLAY_COLOR_SPACE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(192, 4)

    val PrimaryCoordinates: CPointer<FloatVar> get() = arrayMemberAt(0L)
    val WhitePoints: CPointer<FloatVar> get() = arrayMemberAt(64L)
}

typealias DXGI_ENUM_MODES = UInt

const val DXGI_ENUM_MODES_INTERLACED: UInt = 0x1u

const val DXGI_ENUM_MODES_SCALING: UInt = 0x2u

const val DXGI_ENUM_MODES_STEREO: UInt = 0x4u

const val DXGI_ENUM_MODES_DISABLED_STEREO: UInt = 0x8u

typealias DXGI_FEATURE = Int

const val DXGI_FEATURE_PRESENT_ALLOW_TEARING: Int = 0

typealias DXGI_FRAME_PRESENTATION_MODE = Int

const val DXGI_FRAME_PRESENTATION_MODE_COMPOSED: Int = 0

const val DXGI_FRAME_PRESENTATION_MODE_OVERLAY: Int = 1

const val DXGI_FRAME_PRESENTATION_MODE_NONE: Int = 2

const val DXGI_FRAME_PRESENTATION_MODE_COMPOSITION_FAILURE: Int = 3

class DXGI_FRAME_STATISTICS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var PresentCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var PresentRefreshCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var SyncRefreshCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var SyncQPCTime: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var SyncGPUTime: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
}

class DXGI_FRAME_STATISTICS_MEDIA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var PresentCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var PresentRefreshCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var SyncRefreshCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var SyncQPCTime: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var SyncGPUTime: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var CompositionMode: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var ApprovedPresentDuration: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

typealias DXGI_GPU_PREFERENCE = Int

const val DXGI_GPU_PREFERENCE_UNSPECIFIED: Int = 0

const val DXGI_GPU_PREFERENCE_MINIMUM_POWER: Int = 1

const val DXGI_GPU_PREFERENCE_HIGH_PERFORMANCE: Int = 2

typealias DXGI_GRAPHICS_PREEMPTION_GRANULARITY = Int

const val DXGI_GRAPHICS_PREEMPTION_DMA_BUFFER_BOUNDARY: Int = 0

const val DXGI_GRAPHICS_PREEMPTION_PRIMITIVE_BOUNDARY: Int = 1

const val DXGI_GRAPHICS_PREEMPTION_TRIANGLE_BOUNDARY: Int = 2

const val DXGI_GRAPHICS_PREEMPTION_PIXEL_BOUNDARY: Int = 3

const val DXGI_GRAPHICS_PREEMPTION_INSTRUCTION_BOUNDARY: Int = 4

typealias DXGI_HARDWARE_COMPOSITION_SUPPORT_FLAGS = Int

const val DXGI_HARDWARE_COMPOSITION_SUPPORT_FLAG_FULLSCREEN: Int = 1

const val DXGI_HARDWARE_COMPOSITION_SUPPORT_FLAG_WINDOWED: Int = 2

const val DXGI_HARDWARE_COMPOSITION_SUPPORT_FLAG_CURSOR_STRETCHED: Int = 4

class DXGI_HDR_METADATA_HDR10(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    val RedPrimary: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val GreenPrimary: CPointer<UShortVar> get() = arrayMemberAt(4L)
    val BluePrimary: CPointer<UShortVar> get() = arrayMemberAt(8L)
    val WhitePoint: CPointer<UShortVar> get() = arrayMemberAt(12L)
    var MaxMasteringLuminance: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var MinMasteringLuminance: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var MaxContentLightLevel: UShort
        get() = memberAt<UShortVar>(24L).value
        set(value) {
            memberAt<UShortVar>(24L).value = value
        }
    var MaxFrameAverageLightLevel: UShort
        get() = memberAt<UShortVar>(26L).value
        set(value) {
            memberAt<UShortVar>(26L).value = value
        }
}

class DXGI_HDR_METADATA_HDR10PLUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 1)

    val Data: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

typealias DXGI_HDR_METADATA_TYPE = Int

const val DXGI_HDR_METADATA_TYPE_NONE: Int = 0

const val DXGI_HDR_METADATA_TYPE_HDR10: Int = 1

const val DXGI_HDR_METADATA_TYPE_HDR10PLUS: Int = 2

class DXGI_INFO_QUEUE_FILTER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    val AllowList: DXGI_INFO_QUEUE_FILTER_DESC get() = memberAt(0L)
    val DenyList: DXGI_INFO_QUEUE_FILTER_DESC get() = memberAt(48L)
}

class DXGI_INFO_QUEUE_FILTER_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var NumCategories: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pCategoryList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var NumSeverities: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pSeverityList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var NumIDs: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pIDList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class DXGI_INFO_QUEUE_MESSAGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val Producer: GUID get() = memberAt(0L)
    var Category: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var Severity: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var ID: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var pDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var DescriptionByteLength: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
}

typealias DXGI_INFO_QUEUE_MESSAGE_CATEGORY = Int

const val DXGI_INFO_QUEUE_MESSAGE_CATEGORY_UNKNOWN: Int = 0

const val DXGI_INFO_QUEUE_MESSAGE_CATEGORY_MISCELLANEOUS: Int = 1

const val DXGI_INFO_QUEUE_MESSAGE_CATEGORY_INITIALIZATION: Int = 2

const val DXGI_INFO_QUEUE_MESSAGE_CATEGORY_CLEANUP: Int = 3

const val DXGI_INFO_QUEUE_MESSAGE_CATEGORY_COMPILATION: Int = 4

const val DXGI_INFO_QUEUE_MESSAGE_CATEGORY_STATE_CREATION: Int = 5

const val DXGI_INFO_QUEUE_MESSAGE_CATEGORY_STATE_SETTING: Int = 6

const val DXGI_INFO_QUEUE_MESSAGE_CATEGORY_STATE_GETTING: Int = 7

const val DXGI_INFO_QUEUE_MESSAGE_CATEGORY_RESOURCE_MANIPULATION: Int = 8

const val DXGI_INFO_QUEUE_MESSAGE_CATEGORY_EXECUTION: Int = 9

const val DXGI_INFO_QUEUE_MESSAGE_CATEGORY_SHADER: Int = 10

typealias DXGI_INFO_QUEUE_MESSAGE_SEVERITY = Int

const val DXGI_INFO_QUEUE_MESSAGE_SEVERITY_CORRUPTION: Int = 0

const val DXGI_INFO_QUEUE_MESSAGE_SEVERITY_ERROR: Int = 1

const val DXGI_INFO_QUEUE_MESSAGE_SEVERITY_WARNING: Int = 2

const val DXGI_INFO_QUEUE_MESSAGE_SEVERITY_INFO: Int = 3

const val DXGI_INFO_QUEUE_MESSAGE_SEVERITY_MESSAGE: Int = 4

class DXGI_MAPPED_RECT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Pitch: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var pBits: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias DXGI_MAP_FLAGS = UInt

const val DXGI_MAP_READ: UInt = 0x1u

const val DXGI_MAP_WRITE: UInt = 0x2u

const val DXGI_MAP_DISCARD: UInt = 0x4u

class DXGI_MATRIX_3X2_F(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var _11: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var _12: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var _21: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var _22: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
    var _31: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
    var _32: Float
        get() = memberAt<FloatVar>(20L).value
        set(value) {
            memberAt<FloatVar>(20L).value = value
        }
}

typealias DXGI_MEMORY_SEGMENT_GROUP = Int

const val DXGI_MEMORY_SEGMENT_GROUP_LOCAL: Int = 0

const val DXGI_MEMORY_SEGMENT_GROUP_NON_LOCAL: Int = 1

class DXGI_MODE_DESC1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var Width: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Height: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val RefreshRate: windows.win32.graphics.dxgi.common.DXGI_RATIONAL get() = memberAt(8L)
    var Format: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var ScanlineOrdering: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var Scaling: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var Stereo: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
}

typealias DXGI_MULTIPLANE_OVERLAY_YCbCr_FLAGS = Int

const val DXGI_MULTIPLANE_OVERLAY_YCbCr_FLAG_NOMINAL_RANGE: Int = 1

const val DXGI_MULTIPLANE_OVERLAY_YCbCr_FLAG_BT709: Int = 2

const val DXGI_MULTIPLANE_OVERLAY_YCbCr_FLAG_xvYCC: Int = 4

typealias DXGI_MWA_FLAGS = UInt

const val DXGI_MWA_NO_WINDOW_CHANGES: UInt = 0x1u

const val DXGI_MWA_NO_ALT_ENTER: UInt = 0x2u

const val DXGI_MWA_NO_PRINT_SCREEN: UInt = 0x4u

const val DXGI_MWA_VALID: UInt = 0x7u

typealias DXGI_Message_Id = Int

const val DXGI_MSG_IDXGISwapChain_CreationOrResizeBuffers_InvalidOutputWindow: Int = 0

const val DXGI_MSG_IDXGISwapChain_CreationOrResizeBuffers_BufferWidthInferred: Int = 1

const val DXGI_MSG_IDXGISwapChain_CreationOrResizeBuffers_BufferHeightInferred: Int = 2

const val DXGI_MSG_IDXGISwapChain_CreationOrResizeBuffers_NoScanoutFlagChanged: Int = 3

const val DXGI_MSG_IDXGISwapChain_Creation_MaxBufferCountExceeded: Int = 4

const val DXGI_MSG_IDXGISwapChain_Creation_TooFewBuffers: Int = 5

const val DXGI_MSG_IDXGISwapChain_Creation_NoOutputWindow: Int = 6

const val DXGI_MSG_IDXGISwapChain_Destruction_OtherMethodsCalled: Int = 7

const val DXGI_MSG_IDXGISwapChain_GetDesc_pDescIsNULL: Int = 8

const val DXGI_MSG_IDXGISwapChain_GetBuffer_ppSurfaceIsNULL: Int = 9

const val DXGI_MSG_IDXGISwapChain_GetBuffer_NoAllocatedBuffers: Int = 10

const val DXGI_MSG_IDXGISwapChain_GetBuffer_iBufferMustBeZero: Int = 11

const val DXGI_MSG_IDXGISwapChain_GetBuffer_iBufferOOB: Int = 12

const val DXGI_MSG_IDXGISwapChain_GetContainingOutput_ppOutputIsNULL: Int = 13

const val DXGI_MSG_IDXGISwapChain_Present_SyncIntervalOOB: Int = 14

const val DXGI_MSG_IDXGISwapChain_Present_InvalidNonPreRotatedFlag: Int = 15

const val DXGI_MSG_IDXGISwapChain_Present_NoAllocatedBuffers: Int = 16

const val DXGI_MSG_IDXGISwapChain_Present_GetDXGIAdapterFailed: Int = 17

const val DXGI_MSG_IDXGISwapChain_ResizeBuffers_BufferCountOOB: Int = 18

const val DXGI_MSG_IDXGISwapChain_ResizeBuffers_UnreleasedReferences: Int = 19

const val DXGI_MSG_IDXGISwapChain_ResizeBuffers_InvalidSwapChainFlag: Int = 20

const val DXGI_MSG_IDXGISwapChain_ResizeBuffers_InvalidNonPreRotatedFlag: Int = 21

const val DXGI_MSG_IDXGISwapChain_ResizeTarget_RefreshRateDivideByZero: Int = 22

const val DXGI_MSG_IDXGISwapChain_SetFullscreenState_InvalidTarget: Int = 23

const val DXGI_MSG_IDXGISwapChain_GetFrameStatistics_pStatsIsNULL: Int = 24

const val DXGI_MSG_IDXGISwapChain_GetLastPresentCount_pLastPresentCountIsNULL: Int = 25

const val DXGI_MSG_IDXGISwapChain_SetFullscreenState_RemoteNotSupported: Int = 26

const val DXGI_MSG_IDXGIOutput_TakeOwnership_FailedToAcquireFullscreenMutex: Int = 27

const val DXGI_MSG_IDXGIFactory_CreateSoftwareAdapter_ppAdapterInterfaceIsNULL: Int = 28

const val DXGI_MSG_IDXGIFactory_EnumAdapters_ppAdapterInterfaceIsNULL: Int = 29

const val DXGI_MSG_IDXGIFactory_CreateSwapChain_ppSwapChainIsNULL: Int = 30

const val DXGI_MSG_IDXGIFactory_CreateSwapChain_pDescIsNULL: Int = 31

const val DXGI_MSG_IDXGIFactory_CreateSwapChain_UnknownSwapEffect: Int = 32

const val DXGI_MSG_IDXGIFactory_CreateSwapChain_InvalidFlags: Int = 33

const val DXGI_MSG_IDXGIFactory_CreateSwapChain_NonPreRotatedFlagAndWindowed: Int = 34

const val DXGI_MSG_IDXGIFactory_CreateSwapChain_NullDeviceInterface: Int = 35

const val DXGI_MSG_IDXGIFactory_GetWindowAssociation_phWndIsNULL: Int = 36

const val DXGI_MSG_IDXGIFactory_MakeWindowAssociation_InvalidFlags: Int = 37

const val DXGI_MSG_IDXGISurface_Map_InvalidSurface: Int = 38

const val DXGI_MSG_IDXGISurface_Map_FlagsSetToZero: Int = 39

const val DXGI_MSG_IDXGISurface_Map_DiscardAndReadFlagSet: Int = 40

const val DXGI_MSG_IDXGISurface_Map_DiscardButNotWriteFlagSet: Int = 41

const val DXGI_MSG_IDXGISurface_Map_NoCPUAccess: Int = 42

const val DXGI_MSG_IDXGISurface_Map_ReadFlagSetButCPUAccessIsDynamic: Int = 43

const val DXGI_MSG_IDXGISurface_Map_DiscardFlagSetButCPUAccessIsNotDynamic: Int = 44

const val DXGI_MSG_IDXGIOutput_GetDisplayModeList_pNumModesIsNULL: Int = 45

const val DXGI_MSG_IDXGIOutput_FindClosestMatchingMode_ModeHasInvalidWidthOrHeight: Int = 46

const val DXGI_MSG_IDXGIOutput_GetCammaControlCapabilities_NoOwnerDevice: Int = 47

const val DXGI_MSG_IDXGIOutput_TakeOwnership_pDeviceIsNULL: Int = 48

const val DXGI_MSG_IDXGIOutput_GetDisplaySurfaceData_NoOwnerDevice: Int = 49

const val DXGI_MSG_IDXGIOutput_GetDisplaySurfaceData_pDestinationIsNULL: Int = 50

const val DXGI_MSG_IDXGIOutput_GetDisplaySurfaceData_MapOfDestinationFailed: Int = 51

const val DXGI_MSG_IDXGIOutput_GetFrameStatistics_NoOwnerDevice: Int = 52

const val DXGI_MSG_IDXGIOutput_GetFrameStatistics_pStatsIsNULL: Int = 53

const val DXGI_MSG_IDXGIOutput_SetGammaControl_NoOwnerDevice: Int = 54

const val DXGI_MSG_IDXGIOutput_GetGammaControl_NoOwnerDevice: Int = 55

const val DXGI_MSG_IDXGIOutput_GetGammaControl_NoGammaControls: Int = 56

const val DXGI_MSG_IDXGIOutput_SetDisplaySurface_IDXGIResourceNotSupportedBypPrimary: Int = 57

const val DXGI_MSG_IDXGIOutput_SetDisplaySurface_pPrimaryIsInvalid: Int = 58

const val DXGI_MSG_IDXGIOutput_SetDisplaySurface_NoOwnerDevice: Int = 59

const val DXGI_MSG_IDXGIOutput_TakeOwnership_RemoteDeviceNotSupported: Int = 60

const val DXGI_MSG_IDXGIOutput_GetDisplayModeList_RemoteDeviceNotSupported: Int = 61

const val DXGI_MSG_IDXGIOutput_FindClosestMatchingMode_RemoteDeviceNotSupported: Int = 62

const val DXGI_MSG_IDXGIDevice_CreateSurface_InvalidParametersWithpSharedResource: Int = 63

const val DXGI_MSG_IDXGIObject_GetPrivateData_puiDataSizeIsNULL: Int = 64

const val DXGI_MSG_IDXGISwapChain_Creation_InvalidOutputWindow: Int = 65

const val DXGI_MSG_IDXGISwapChain_Release_SwapChainIsFullscreen: Int = 66

const val DXGI_MSG_IDXGIOutput_GetDisplaySurfaceData_InvalidTargetSurfaceFormat: Int = 67

const val DXGI_MSG_IDXGIFactory_CreateSoftwareAdapter_ModuleIsNULL: Int = 68

const val DXGI_MSG_IDXGIOutput_FindClosestMatchingMode_IDXGIDeviceNotSupportedBypConcernedDevice: Int = 69

const val DXGI_MSG_IDXGIOutput_FindClosestMatchingMode_pModeToMatchOrpClosestMatchIsNULL: Int = 70

const val DXGI_MSG_IDXGIOutput_FindClosestMatchingMode_ModeHasRefreshRateDenominatorZero: Int = 71

const val DXGI_MSG_IDXGIOutput_FindClosestMatchingMode_UnknownFormatIsInvalidForConfiguration: Int = 72

const val DXGI_MSG_IDXGIOutput_FindClosestMatchingMode_InvalidDisplayModeScanlineOrdering: Int = 73

const val DXGI_MSG_IDXGIOutput_FindClosestMatchingMode_InvalidDisplayModeScaling: Int = 74

const val DXGI_MSG_IDXGIOutput_FindClosestMatchingMode_InvalidDisplayModeFormatAndDeviceCombination: Int = 75

const val DXGI_MSG_IDXGIFactory_Creation_CalledFromDllMain: Int = 76

const val DXGI_MSG_IDXGISwapChain_SetFullscreenState_OutputNotOwnedBySwapChainDevice: Int = 77

const val DXGI_MSG_IDXGISwapChain_Creation_InvalidWindowStyle: Int = 78

const val DXGI_MSG_IDXGISwapChain_GetFrameStatistics_UnsupportedStatistics: Int = 79

const val DXGI_MSG_IDXGISwapChain_GetContainingOutput_SwapchainAdapterDoesNotControlOutput: Int = 80

const val DXGI_MSG_IDXGIOutput_SetOrGetGammaControl_pArrayIsNULL: Int = 81

const val DXGI_MSG_IDXGISwapChain_SetFullscreenState_FullscreenInvalidForChildWindows: Int = 82

const val DXGI_MSG_IDXGIFactory_Release_CalledFromDllMain: Int = 83

const val DXGI_MSG_IDXGISwapChain_Present_UnreleasedHDC: Int = 84

const val DXGI_MSG_IDXGISwapChain_ResizeBuffers_NonPreRotatedAndGDICompatibleFlags: Int = 85

const val DXGI_MSG_IDXGIFactory_CreateSwapChain_NonPreRotatedAndGDICompatibleFlags: Int = 86

const val DXGI_MSG_IDXGISurface1_GetDC_pHdcIsNULL: Int = 87

const val DXGI_MSG_IDXGISurface1_GetDC_SurfaceNotTexture2D: Int = 88

const val DXGI_MSG_IDXGISurface1_GetDC_GDICompatibleFlagNotSet: Int = 89

const val DXGI_MSG_IDXGISurface1_GetDC_UnreleasedHDC: Int = 90

const val DXGI_MSG_IDXGISurface_Map_NoCPUAccess2: Int = 91

const val DXGI_MSG_IDXGISurface1_ReleaseDC_GetDCNotCalled: Int = 92

const val DXGI_MSG_IDXGISurface1_ReleaseDC_InvalidRectangleDimensions: Int = 93

const val DXGI_MSG_IDXGIOutput_TakeOwnership_RemoteOutputNotSupported: Int = 94

const val DXGI_MSG_IDXGIOutput_FindClosestMatchingMode_RemoteOutputNotSupported: Int = 95

const val DXGI_MSG_IDXGIOutput_GetDisplayModeList_RemoteOutputNotSupported: Int = 96

const val DXGI_MSG_IDXGIFactory_CreateSwapChain_pDeviceHasMismatchedDXGIFactory: Int = 97

const val DXGI_MSG_IDXGISwapChain_Present_NonOptimalFSConfiguration: Int = 98

const val DXGI_MSG_IDXGIFactory_CreateSwapChain_FlipSequentialNotSupportedOnD3D10: Int = 99

const val DXGI_MSG_IDXGIFactory_CreateSwapChain_BufferCountOOBForFlipSequential: Int = 100

const val DXGI_MSG_IDXGIFactory_CreateSwapChain_InvalidFormatForFlipSequential: Int = 101

const val DXGI_MSG_IDXGIFactory_CreateSwapChain_MultiSamplingNotSupportedForFlipSequential: Int = 102

const val DXGI_MSG_IDXGISwapChain_ResizeBuffers_BufferCountOOBForFlipSequential: Int = 103

const val DXGI_MSG_IDXGISwapChain_ResizeBuffers_InvalidFormatForFlipSequential: Int = 104

const val DXGI_MSG_IDXGISwapChain_Present_PartialPresentationBeforeStandardPresentation: Int = 105

const val DXGI_MSG_IDXGISwapChain_Present_FullscreenPartialPresentIsInvalid: Int = 106

const val DXGI_MSG_IDXGISwapChain_Present_InvalidPresentTestOrDoNotSequenceFlag: Int = 107

const val DXGI_MSG_IDXGISwapChain_Present_ScrollInfoWithNoDirtyRectsSpecified: Int = 108

const val DXGI_MSG_IDXGISwapChain_Present_EmptyScrollRect: Int = 109

const val DXGI_MSG_IDXGISwapChain_Present_ScrollRectOutOfBackbufferBounds: Int = 110

const val DXGI_MSG_IDXGISwapChain_Present_ScrollRectOutOfBackbufferBoundsWithOffset: Int = 111

const val DXGI_MSG_IDXGISwapChain_Present_EmptyDirtyRect: Int = 112

const val DXGI_MSG_IDXGISwapChain_Present_DirtyRectOutOfBackbufferBounds: Int = 113

const val DXGI_MSG_IDXGIFactory_CreateSwapChain_UnsupportedBufferUsageFlags: Int = 114

const val DXGI_MSG_IDXGISwapChain_Present_DoNotSequenceFlagSetButPreviousBufferIsUndefined: Int = 115

const val DXGI_MSG_IDXGISwapChain_Present_UnsupportedFlags: Int = 116

const val DXGI_MSG_IDXGISwapChain_Present_FlipModelChainMustResizeOrCreateOnFSTransition: Int = 117

const val DXGI_MSG_IDXGIFactory_CreateSwapChain_pRestrictToOutputFromOtherIDXGIFactory: Int = 118

const val DXGI_MSG_IDXGIFactory_CreateSwapChain_RestrictOutputNotSupportedOnAdapter: Int = 119

const val DXGI_MSG_IDXGISwapChain_Present_RestrictToOutputFlagSetButInvalidpRestrictToOutput: Int = 120

const val DXGI_MSG_IDXGISwapChain_Present_RestrictToOutputFlagdWithFullscreen: Int = 121

const val DXGI_MSG_IDXGISwapChain_Present_RestrictOutputFlagWithStaleSwapChain: Int = 122

const val DXGI_MSG_IDXGISwapChain_Present_OtherFlagsCausingInvalidPresentTestFlag: Int = 123

const val DXGI_MSG_IDXGIFactory_CreateSwapChain_UnavailableInSession0: Int = 124

const val DXGI_MSG_IDXGIFactory_MakeWindowAssociation_UnavailableInSession0: Int = 125

const val DXGI_MSG_IDXGIFactory_GetWindowAssociation_UnavailableInSession0: Int = 126

const val DXGI_MSG_IDXGIAdapter_EnumOutputs_UnavailableInSession0: Int = 127

const val DXGI_MSG_IDXGISwapChain_CreationOrSetFullscreenState_StereoDisabled: Int = 128

const val DXGI_MSG_IDXGIFactory2_UnregisterStatus_CookieNotFound: Int = 129

const val DXGI_MSG_IDXGISwapChain_Present_ProtectedContentInWindowedModeWithoutFSOrOverlay: Int = 130

const val DXGI_MSG_IDXGISwapChain_Present_ProtectedContentInWindowedModeWithoutFlipSequential: Int = 131

const val DXGI_MSG_IDXGISwapChain_Present_ProtectedContentWithRDPDriver: Int = 132

const val DXGI_MSG_IDXGISwapChain_Present_ProtectedContentInWindowedModeWithDWMOffOrInvalidDisplayAffinity: Int = 133

const val DXGI_MSG_IDXGIFactory_CreateSwapChainForComposition_WidthOrHeightIsZero: Int = 134

const val DXGI_MSG_IDXGIFactory_CreateSwapChainForComposition_OnlyFlipSequentialSupported: Int = 135

const val DXGI_MSG_IDXGIFactory_CreateSwapChainForComposition_UnsupportedOnAdapter: Int = 136

const val DXGI_MSG_IDXGIFactory_CreateSwapChainForComposition_UnsupportedOnWindows7: Int = 137

const val DXGI_MSG_IDXGISwapChain_SetFullscreenState_FSTransitionWithCompositionSwapChain: Int = 138

const val DXGI_MSG_IDXGISwapChain_ResizeTarget_InvalidWithCompositionSwapChain: Int = 139

const val DXGI_MSG_IDXGISwapChain_ResizeBuffers_WidthOrHeightIsZero: Int = 140

const val DXGI_MSG_IDXGIFactory_CreateSwapChain_ScalingNoneIsFlipModelOnly: Int = 141

const val DXGI_MSG_IDXGIFactory_CreateSwapChain_ScalingUnrecognized: Int = 142

const val DXGI_MSG_IDXGIFactory_CreateSwapChain_DisplayOnlyFullscreenUnsupported: Int = 143

const val DXGI_MSG_IDXGIFactory_CreateSwapChain_DisplayOnlyUnsupported: Int = 144

const val DXGI_MSG_IDXGISwapChain_Present_RestartIsFullscreenOnly: Int = 145

const val DXGI_MSG_IDXGISwapChain_Present_ProtectedWindowlessPresentationRequiresDisplayOnly: Int = 146

const val DXGI_MSG_IDXGISwapChain_SetFullscreenState_DisplayOnlyUnsupported: Int = 147

const val DXGI_MSG_IDXGISwapChain1_SetBackgroundColor_OutOfRange: Int = 148

const val DXGI_MSG_IDXGISwapChain_ResizeBuffers_DisplayOnlyFullscreenUnsupported: Int = 149

const val DXGI_MSG_IDXGISwapChain_ResizeBuffers_DisplayOnlyUnsupported: Int = 150

const val DXGI_MSG_IDXGISwapchain_Present_ScrollUnsupported: Int = 151

const val DXGI_MSG_IDXGISwapChain1_SetRotation_UnsupportedOS: Int = 152

const val DXGI_MSG_IDXGISwapChain1_GetRotation_UnsupportedOS: Int = 153

const val DXGI_MSG_IDXGISwapchain_Present_FullscreenRotation: Int = 154

const val DXGI_MSG_IDXGISwapChain_Present_PartialPresentationWithMSAABuffers: Int = 155

const val DXGI_MSG_IDXGISwapChain1_SetRotation_FlipSequentialRequired: Int = 156

const val DXGI_MSG_IDXGISwapChain1_SetRotation_InvalidRotation: Int = 157

const val DXGI_MSG_IDXGISwapChain1_GetRotation_FlipSequentialRequired: Int = 158

const val DXGI_MSG_IDXGISwapChain_GetHwnd_WrongType: Int = 159

const val DXGI_MSG_IDXGISwapChain_GetCompositionSurface_WrongType: Int = 160

const val DXGI_MSG_IDXGISwapChain_GetCoreWindow_WrongType: Int = 161

const val DXGI_MSG_IDXGISwapChain_GetFullscreenDesc_NonHwnd: Int = 162

const val DXGI_MSG_IDXGISwapChain_SetFullscreenState_CoreWindow: Int = 163

const val DXGI_MSG_IDXGIFactory2_CreateSwapChainForCoreWindow_UnsupportedOnWindows7: Int = 164

const val DXGI_MSG_IDXGIFactory2_CreateSwapChainForCoreWindow_pWindowIsNULL: Int = 165

const val DXGI_MSG_IDXGIFactory_CreateSwapChain_FSUnsupportedForModernApps: Int = 166

const val DXGI_MSG_IDXGIFactory_MakeWindowAssociation_ModernApp: Int = 167

const val DXGI_MSG_IDXGISwapChain_ResizeTarget_ModernApp: Int = 168

const val DXGI_MSG_IDXGISwapChain_ResizeTarget_pNewTargetParametersIsNULL: Int = 169

const val DXGI_MSG_IDXGIOutput_SetDisplaySurface_ModernApp: Int = 170

const val DXGI_MSG_IDXGIOutput_TakeOwnership_ModernApp: Int = 171

const val DXGI_MSG_IDXGIFactory2_CreateSwapChainForCoreWindow_pWindowIsInvalid: Int = 172

const val DXGI_MSG_IDXGIFactory2_CreateSwapChainForCompositionSurface_InvalidHandle: Int = 173

const val DXGI_MSG_IDXGISurface1_GetDC_ModernApp: Int = 174

const val DXGI_MSG_IDXGIFactory_CreateSwapChain_ScalingNoneRequiresWindows8OrNewer: Int = 175

const val DXGI_MSG_IDXGISwapChain_Present_TemporaryMonoAndPreferRight: Int = 176

const val DXGI_MSG_IDXGISwapChain_Present_TemporaryMonoOrPreferRightWithDoNotSequence: Int = 177

const val DXGI_MSG_IDXGISwapChain_Present_TemporaryMonoOrPreferRightWithoutStereo: Int = 178

const val DXGI_MSG_IDXGISwapChain_Present_TemporaryMonoUnsupported: Int = 179

const val DXGI_MSG_IDXGIOutput_GetDisplaySurfaceData_ArraySizeMismatch: Int = 180

const val DXGI_MSG_IDXGISwapChain_Present_PartialPresentationWithSwapEffectDiscard: Int = 181

const val DXGI_MSG_IDXGIFactory_CreateSwapChain_AlphaUnrecognized: Int = 182

const val DXGI_MSG_IDXGIFactory_CreateSwapChain_AlphaIsWindowlessOnly: Int = 183

const val DXGI_MSG_IDXGIFactory_CreateSwapChain_AlphaIsFlipModelOnly: Int = 184

const val DXGI_MSG_IDXGIFactory_CreateSwapChain_RestrictToOutputAdapterMismatch: Int = 185

const val DXGI_MSG_IDXGIFactory_CreateSwapChain_DisplayOnlyOnLegacy: Int = 186

const val DXGI_MSG_IDXGISwapChain_ResizeBuffers_DisplayOnlyOnLegacy: Int = 187

const val DXGI_MSG_IDXGIResource1_CreateSubresourceSurface_InvalidIndex: Int = 188

const val DXGI_MSG_IDXGIFactory_CreateSwapChainForComposition_InvalidScaling: Int = 189

const val DXGI_MSG_IDXGIFactory_CreateSwapChainForCoreWindow_InvalidSwapEffect: Int = 190

const val DXGI_MSG_IDXGIResource1_CreateSharedHandle_UnsupportedOS: Int = 191

const val DXGI_MSG_IDXGIFactory2_RegisterOcclusionStatusWindow_UnsupportedOS: Int = 192

const val DXGI_MSG_IDXGIFactory2_RegisterOcclusionStatusEvent_UnsupportedOS: Int = 193

const val DXGI_MSG_IDXGIOutput1_DuplicateOutput_UnsupportedOS: Int = 194

const val DXGI_MSG_IDXGIDisplayControl_IsStereoEnabled_UnsupportedOS: Int = 195

const val DXGI_MSG_IDXGIFactory_CreateSwapChainForComposition_InvalidAlphaMode: Int = 196

const val DXGI_MSG_IDXGIFactory_GetSharedResourceAdapterLuid_InvalidResource: Int = 197

const val DXGI_MSG_IDXGIFactory_GetSharedResourceAdapterLuid_InvalidLUID: Int = 198

const val DXGI_MSG_IDXGIFactory_GetSharedResourceAdapterLuid_UnsupportedOS: Int = 199

const val DXGI_MSG_IDXGIOutput1_GetDisplaySurfaceData1_2DOnly: Int = 200

const val DXGI_MSG_IDXGIOutput1_GetDisplaySurfaceData1_StagingOnly: Int = 201

const val DXGI_MSG_IDXGIOutput1_GetDisplaySurfaceData1_NeedCPUAccessWrite: Int = 202

const val DXGI_MSG_IDXGIOutput1_GetDisplaySurfaceData1_NoShared: Int = 203

const val DXGI_MSG_IDXGIOutput1_GetDisplaySurfaceData1_OnlyMipLevels1: Int = 204

const val DXGI_MSG_IDXGIOutput1_GetDisplaySurfaceData1_MappedOrOfferedResource: Int = 205

const val DXGI_MSG_IDXGISwapChain_SetFullscreenState_FSUnsupportedForModernApps: Int = 206

const val DXGI_MSG_IDXGIFactory_CreateSwapChain_FailedToGoFSButNonPreRotated: Int = 207

const val DXGI_MSG_IDXGIFactory_CreateSwapChainOrRegisterOcclusionStatus_BlitModelUsedWhileRegisteredForOcclusionStatusEvents: Int = 208

const val DXGI_MSG_IDXGISwapChain_Present_BlitModelUsedWhileRegisteredForOcclusionStatusEvents: Int = 209

const val DXGI_MSG_IDXGIFactory_CreateSwapChain_WaitableSwapChainsAreFlipModelOnly: Int = 210

const val DXGI_MSG_IDXGIFactory_CreateSwapChain_WaitableSwapChainsAreNotFullscreen: Int = 211

const val DXGI_MSG_IDXGISwapChain_SetFullscreenState_Waitable: Int = 212

const val DXGI_MSG_IDXGISwapChain_ResizeBuffers_CannotAddOrRemoveWaitableFlag: Int = 213

const val DXGI_MSG_IDXGISwapChain_GetFrameLatencyWaitableObject_OnlyWaitable: Int = 214

const val DXGI_MSG_IDXGISwapChain_GetMaximumFrameLatency_OnlyWaitable: Int = 215

const val DXGI_MSG_IDXGISwapChain_GetMaximumFrameLatency_pMaxLatencyIsNULL: Int = 216

const val DXGI_MSG_IDXGISwapChain_SetMaximumFrameLatency_OnlyWaitable: Int = 217

const val DXGI_MSG_IDXGISwapChain_SetMaximumFrameLatency_MaxLatencyIsOutOfBounds: Int = 218

const val DXGI_MSG_IDXGIFactory_CreateSwapChain_ForegroundIsCoreWindowOnly: Int = 219

const val DXGI_MSG_IDXGIFactory2_CreateSwapChainForCoreWindow_ForegroundUnsupportedOnAdapter: Int = 220

const val DXGI_MSG_IDXGIFactory2_CreateSwapChainForCoreWindow_InvalidScaling: Int = 221

const val DXGI_MSG_IDXGIFactory2_CreateSwapChainForCoreWindow_InvalidAlphaMode: Int = 222

const val DXGI_MSG_IDXGISwapChain_ResizeBuffers_CannotAddOrRemoveForegroundFlag: Int = 223

const val DXGI_MSG_IDXGISwapChain_SetMatrixTransform_MatrixPointerCannotBeNull: Int = 224

const val DXGI_MSG_IDXGISwapChain_SetMatrixTransform_RequiresCompositionSwapChain: Int = 225

const val DXGI_MSG_IDXGISwapChain_SetMatrixTransform_MatrixMustBeFinite: Int = 226

const val DXGI_MSG_IDXGISwapChain_SetMatrixTransform_MatrixMustBeTranslateAndOrScale: Int = 227

const val DXGI_MSG_IDXGISwapChain_GetMatrixTransform_MatrixPointerCannotBeNull: Int = 228

const val DXGI_MSG_IDXGISwapChain_GetMatrixTransform_RequiresCompositionSwapChain: Int = 229

const val DXGI_MSG_DXGIGetDebugInterface1_NULL_ppDebug: Int = 230

const val DXGI_MSG_DXGIGetDebugInterface1_InvalidFlags: Int = 231

const val DXGI_MSG_IDXGISwapChain_Present_Decode: Int = 232

const val DXGI_MSG_IDXGISwapChain_ResizeBuffers_Decode: Int = 233

const val DXGI_MSG_IDXGISwapChain_SetSourceSize_FlipModel: Int = 234

const val DXGI_MSG_IDXGISwapChain_SetSourceSize_Decode: Int = 235

const val DXGI_MSG_IDXGISwapChain_SetSourceSize_WidthHeight: Int = 236

const val DXGI_MSG_IDXGISwapChain_GetSourceSize_NullPointers: Int = 237

const val DXGI_MSG_IDXGISwapChain_GetSourceSize_Decode: Int = 238

const val DXGI_MSG_IDXGIDecodeSwapChain_SetColorSpace_InvalidFlags: Int = 239

const val DXGI_MSG_IDXGIDecodeSwapChain_SetSourceRect_InvalidRect: Int = 240

const val DXGI_MSG_IDXGIDecodeSwapChain_SetTargetRect_InvalidRect: Int = 241

const val DXGI_MSG_IDXGIDecodeSwapChain_SetDestSize_InvalidSize: Int = 242

const val DXGI_MSG_IDXGIDecodeSwapChain_GetSourceRect_InvalidPointer: Int = 243

const val DXGI_MSG_IDXGIDecodeSwapChain_GetTargetRect_InvalidPointer: Int = 244

const val DXGI_MSG_IDXGIDecodeSwapChain_GetDestSize_InvalidPointer: Int = 245

const val DXGI_MSG_IDXGISwapChain_PresentBuffer_YUV: Int = 246

const val DXGI_MSG_IDXGISwapChain_SetSourceSize_YUV: Int = 247

const val DXGI_MSG_IDXGISwapChain_GetSourceSize_YUV: Int = 248

const val DXGI_MSG_IDXGISwapChain_SetMatrixTransform_YUV: Int = 249

const val DXGI_MSG_IDXGISwapChain_GetMatrixTransform_YUV: Int = 250

const val DXGI_MSG_IDXGISwapChain_Present_PartialPresentation_YUV: Int = 251

const val DXGI_MSG_IDXGISwapChain_ResizeBuffers_CannotAddOrRemoveFlag_YUV: Int = 252

const val DXGI_MSG_IDXGISwapChain_ResizeBuffers_Alignment_YUV: Int = 253

const val DXGI_MSG_IDXGIFactory_CreateSwapChain_ShaderInputUnsupported_YUV: Int = 254

const val DXGI_MSG_IDXGIOutput3_CheckOverlaySupport_NullPointers: Int = 255

const val DXGI_MSG_IDXGIOutput3_CheckOverlaySupport_IDXGIDeviceNotSupportedBypConcernedDevice: Int = 256

const val DXGI_MSG_IDXGIAdapter_EnumOutputs2_InvalidEnumOutputs2Flag: Int = 257

const val DXGI_MSG_IDXGISwapChain_CreationOrSetFullscreenState_FSUnsupportedForFlipDiscard: Int = 258

const val DXGI_MSG_IDXGIOutput4_CheckOverlayColorSpaceSupport_NullPointers: Int = 259

const val DXGI_MSG_IDXGIOutput4_CheckOverlayColorSpaceSupport_IDXGIDeviceNotSupportedBypConcernedDevice: Int = 260

const val DXGI_MSG_IDXGISwapChain3_CheckColorSpaceSupport_NullPointers: Int = 261

const val DXGI_MSG_IDXGISwapChain3_SetColorSpace1_InvalidColorSpace: Int = 262

const val DXGI_MSG_IDXGIFactory_CreateSwapChain_InvalidHwProtect: Int = 263

const val DXGI_MSG_IDXGIFactory_CreateSwapChain_HwProtectUnsupported: Int = 264

const val DXGI_MSG_IDXGISwapChain_ResizeBuffers_InvalidHwProtect: Int = 265

const val DXGI_MSG_IDXGISwapChain_ResizeBuffers_HwProtectUnsupported: Int = 266

const val DXGI_MSG_IDXGISwapChain_ResizeBuffers1_D3D12Only: Int = 267

const val DXGI_MSG_IDXGISwapChain_ResizeBuffers1_FlipModel: Int = 268

const val DXGI_MSG_IDXGISwapChain_ResizeBuffers1_NodeMaskAndQueueRequired: Int = 269

const val DXGI_MSG_IDXGISwapChain_CreateSwapChain_InvalidHwProtectGdiFlag: Int = 270

const val DXGI_MSG_IDXGISwapChain_ResizeBuffers_InvalidHwProtectGdiFlag: Int = 271

const val DXGI_MSG_IDXGIFactory_CreateSwapChain_10BitFormatNotSupported: Int = 272

const val DXGI_MSG_IDXGIFactory_CreateSwapChain_FlipSwapEffectRequired: Int = 273

const val DXGI_MSG_IDXGIFactory_CreateSwapChain_InvalidDevice: Int = 274

const val DXGI_MSG_IDXGIOutput_TakeOwnership_Unsupported: Int = 275

const val DXGI_MSG_IDXGIFactory_CreateSwapChain_InvalidQueue: Int = 276

const val DXGI_MSG_IDXGISwapChain3_ResizeBuffers1_InvalidQueue: Int = 277

const val DXGI_MSG_IDXGIFactory_CreateSwapChainForHwnd_InvalidScaling: Int = 278

const val DXGI_MSG_IDXGISwapChain3_SetHDRMetaData_InvalidSize: Int = 279

const val DXGI_MSG_IDXGISwapChain3_SetHDRMetaData_InvalidPointer: Int = 280

const val DXGI_MSG_IDXGISwapChain3_SetHDRMetaData_InvalidType: Int = 281

const val DXGI_MSG_IDXGISwapChain_Present_FullscreenAllowTearingIsInvalid: Int = 282

const val DXGI_MSG_IDXGISwapChain_Present_AllowTearingRequiresPresentIntervalZero: Int = 283

const val DXGI_MSG_IDXGISwapChain_Present_AllowTearingRequiresCreationFlag: Int = 284

const val DXGI_MSG_IDXGISwapChain_ResizeBuffers_CannotAddOrRemoveAllowTearingFlag: Int = 285

const val DXGI_MSG_IDXGIFactory_CreateSwapChain_AllowTearingFlagIsFlipModelOnly: Int = 286

const val DXGI_MSG_IDXGIFactory_CheckFeatureSupport_InvalidFeature: Int = 287

const val DXGI_MSG_IDXGIFactory_CheckFeatureSupport_InvalidSize: Int = 288

const val DXGI_MSG_IDXGIOutput6_CheckHardwareCompositionSupport_NullPointer: Int = 289

const val DXGI_MSG_IDXGISwapChain_SetFullscreenState_PerMonitorDpiShimApplied: Int = 290

const val DXGI_MSG_IDXGIOutput_DuplicateOutput_PerMonitorDpiShimApplied: Int = 291

const val DXGI_MSG_IDXGIOutput_DuplicateOutput1_PerMonitorDpiRequired: Int = 292

const val DXGI_MSG_IDXGIFactory7_UnregisterAdaptersChangedEvent_CookieNotFound: Int = 293

const val DXGI_MSG_IDXGIFactory_CreateSwapChain_LegacyBltModelSwapEffect: Int = 294

const val DXGI_MSG_IDXGISwapChain4_SetHDRMetaData_MetadataUnchanged: Int = 295

const val DXGI_MSG_IDXGISwapChain_Present_11On12_Released_Resource: Int = 296

const val DXGI_MSG_IDXGIFactory_CreateSwapChain_MultipleSwapchainRefToSurface_DeferredDtr: Int = 297

const val DXGI_MSG_IDXGIFactory_MakeWindowAssociation_NoOpBehavior: Int = 298

const val DXGI_MSG_IDXGIFactory8_CreateSwapChain_InvalidColorSpaceFlag: Int = 299

const val DXGI_MSG_IDXGIFactory8_CreateSwapChain_InvalidColorSpace: Int = 300

const val DXGI_MSG_IDXGISwapChain5_ResizeBuffers2_InvalidColorSpace: Int = 301

const val DXGI_MSG_IDXGISwapChain5_SetColorSpace1_Unsupported: Int = 302

const val DXGI_MSG_IDXGIAdapter5_GetSingleAdapterHybridMode_Unsupported: Int = 303

const val DXGI_MSG_IDXGIAdapter5_SetSingleAdapterHybridMode_Unsupported: Int = 304

const val DXGI_MSG_Phone_IDXGIFactory_CreateSwapChain_NotForegroundWindow: Int = 1000

const val DXGI_MSG_Phone_IDXGIFactory_CreateSwapChain_DISCARD_BufferCount: Int = 1001

const val DXGI_MSG_Phone_IDXGISwapChain_SetFullscreenState_NotAvailable: Int = 1002

const val DXGI_MSG_Phone_IDXGISwapChain_ResizeBuffers_NotAvailable: Int = 1003

const val DXGI_MSG_Phone_IDXGISwapChain_ResizeTarget_NotAvailable: Int = 1004

const val DXGI_MSG_Phone_IDXGISwapChain_Present_InvalidLayerIndex: Int = 1005

const val DXGI_MSG_Phone_IDXGISwapChain_Present_MultipleLayerIndex: Int = 1006

const val DXGI_MSG_Phone_IDXGISwapChain_Present_InvalidLayerFlag: Int = 1007

const val DXGI_MSG_Phone_IDXGISwapChain_Present_InvalidRotation: Int = 1008

const val DXGI_MSG_Phone_IDXGISwapChain_Present_InvalidBlend: Int = 1009

const val DXGI_MSG_Phone_IDXGISwapChain_Present_InvalidResource: Int = 1010

const val DXGI_MSG_Phone_IDXGISwapChain_Present_InvalidMultiPlaneOverlayResource: Int = 1011

const val DXGI_MSG_Phone_IDXGISwapChain_Present_InvalidIndexForPrimary: Int = 1012

const val DXGI_MSG_Phone_IDXGISwapChain_Present_InvalidIndexForOverlay: Int = 1013

const val DXGI_MSG_Phone_IDXGISwapChain_Present_InvalidSubResourceIndex: Int = 1014

const val DXGI_MSG_Phone_IDXGISwapChain_Present_InvalidSourceRect: Int = 1015

const val DXGI_MSG_Phone_IDXGISwapChain_Present_InvalidDestinationRect: Int = 1016

const val DXGI_MSG_Phone_IDXGISwapChain_Present_MultipleResource: Int = 1017

const val DXGI_MSG_Phone_IDXGISwapChain_Present_NotSharedResource: Int = 1018

const val DXGI_MSG_Phone_IDXGISwapChain_Present_InvalidFlag: Int = 1019

const val DXGI_MSG_Phone_IDXGISwapChain_Present_InvalidInterval: Int = 1020

const val DXGI_MSG_Phone_IDXGIFactory_CreateSwapChain_MSAA_NotSupported: Int = 1021

const val DXGI_MSG_Phone_IDXGIFactory_CreateSwapChain_ScalingAspectRatioStretch_Supported_ModernApp: Int = 1022

const val DXGI_MSG_Phone_IDXGISwapChain_GetFrameStatistics_NotAvailable_ModernApp: Int = 1023

const val DXGI_MSG_Phone_IDXGISwapChain_Present_ReplaceInterval0With1: Int = 1024

const val DXGI_MSG_Phone_IDXGIFactory_CreateSwapChain_FailedRegisterWithCompositor: Int = 1025

const val DXGI_MSG_Phone_IDXGIFactory_CreateSwapChain_NotForegroundWindow_AtRendering: Int = 1026

const val DXGI_MSG_Phone_IDXGIFactory_CreateSwapChain_FLIP_SEQUENTIAL_BufferCount: Int = 1027

const val DXGI_MSG_Phone_IDXGIFactory_CreateSwapChain_FLIP_Modern_CoreWindow_Only: Int = 1028

const val DXGI_MSG_Phone_IDXGISwapChain_Present1_RequiresOverlays: Int = 1029

const val DXGI_MSG_Phone_IDXGISwapChain_SetBackgroundColor_FlipSequentialRequired: Int = 1030

const val DXGI_MSG_Phone_IDXGISwapChain_GetBackgroundColor_FlipSequentialRequired: Int = 1031

typealias DXGI_OFFER_RESOURCE_FLAGS = Int

const val DXGI_OFFER_RESOURCE_FLAG_ALLOW_DECOMMIT: Int = 1

typealias DXGI_OFFER_RESOURCE_PRIORITY = Int

const val DXGI_OFFER_RESOURCE_PRIORITY_LOW: Int = 1

const val DXGI_OFFER_RESOURCE_PRIORITY_NORMAL: Int = 2

const val DXGI_OFFER_RESOURCE_PRIORITY_HIGH: Int = 3

class DXGI_OUTDUPL_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    val ModeDesc: windows.win32.graphics.dxgi.common.DXGI_MODE_DESC get() = memberAt(0L)
    var Rotation: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var DesktopImageInSystemMemory: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
}

typealias DXGI_OUTDUPL_FLAG = Int

const val DXGI_OUTDUPL_COMPOSITED_UI_CAPTURE_ONLY: Int = 1

class DXGI_OUTDUPL_FRAME_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var LastPresentTime: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var LastMouseUpdateTime: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var AccumulatedFrames: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var RectsCoalesced: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var ProtectedContentMaskedOut: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    val PointerPosition: DXGI_OUTDUPL_POINTER_POSITION get() = memberAt(28L)
    var TotalMetadataBufferSize: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var PointerShapeBufferSize: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
}

class DXGI_OUTDUPL_MOVE_RECT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val SourcePoint: platform.windows.POINT get() = memberAt(0L)
    val DestinationRect: platform.windows.RECT get() = memberAt(8L)
}

class DXGI_OUTDUPL_POINTER_POSITION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val Position: platform.windows.POINT get() = memberAt(0L)
    var Visible: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class DXGI_OUTDUPL_POINTER_SHAPE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var Type: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Width: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Height: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Pitch: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val HotSpot: platform.windows.POINT get() = memberAt(16L)
}

typealias DXGI_OUTDUPL_POINTER_SHAPE_TYPE = Int

const val DXGI_OUTDUPL_POINTER_SHAPE_TYPE_MONOCHROME: Int = 1

const val DXGI_OUTDUPL_POINTER_SHAPE_TYPE_COLOR: Int = 2

const val DXGI_OUTDUPL_POINTER_SHAPE_TYPE_MASKED_COLOR: Int = 4

class DXGI_OUTPUT_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    val DeviceName: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val DesktopCoordinates: platform.windows.RECT get() = memberAt(64L)
    var AttachedToDesktop: Int
        get() = memberAt<IntVar>(80L).value
        set(value) {
            memberAt<IntVar>(80L).value = value
        }
    var Rotation: Int
        get() = memberAt<IntVar>(84L).value
        set(value) {
            memberAt<IntVar>(84L).value = value
        }
    var Monitor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
}

class DXGI_OUTPUT_DESC1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(152, 8)

    val DeviceName: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val DesktopCoordinates: platform.windows.RECT get() = memberAt(64L)
    var AttachedToDesktop: Int
        get() = memberAt<IntVar>(80L).value
        set(value) {
            memberAt<IntVar>(80L).value = value
        }
    var Rotation: Int
        get() = memberAt<IntVar>(84L).value
        set(value) {
            memberAt<IntVar>(84L).value = value
        }
    var Monitor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var BitsPerColor: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var ColorSpace: Int
        get() = memberAt<IntVar>(100L).value
        set(value) {
            memberAt<IntVar>(100L).value = value
        }
    val RedPrimary: CPointer<FloatVar> get() = arrayMemberAt(104L)
    val GreenPrimary: CPointer<FloatVar> get() = arrayMemberAt(112L)
    val BluePrimary: CPointer<FloatVar> get() = arrayMemberAt(120L)
    val WhitePoint: CPointer<FloatVar> get() = arrayMemberAt(128L)
    var MinLuminance: Float
        get() = memberAt<FloatVar>(136L).value
        set(value) {
            memberAt<FloatVar>(136L).value = value
        }
    var MaxLuminance: Float
        get() = memberAt<FloatVar>(140L).value
        set(value) {
            memberAt<FloatVar>(140L).value = value
        }
    var MaxFullFrameLuminance: Float
        get() = memberAt<FloatVar>(144L).value
        set(value) {
            memberAt<FloatVar>(144L).value = value
        }
}

typealias DXGI_OVERLAY_COLOR_SPACE_SUPPORT_FLAG = Int

const val DXGI_OVERLAY_COLOR_SPACE_SUPPORT_FLAG_PRESENT: Int = 1

typealias DXGI_OVERLAY_SUPPORT_FLAG = Int

const val DXGI_OVERLAY_SUPPORT_FLAG_DIRECT: Int = 1

const val DXGI_OVERLAY_SUPPORT_FLAG_SCALING: Int = 2

typealias DXGI_PRESENT = UInt

const val DXGI_PRESENT_TEST: UInt = 0x1u

const val DXGI_PRESENT_DO_NOT_SEQUENCE: UInt = 0x2u

const val DXGI_PRESENT_RESTART: UInt = 0x4u

const val DXGI_PRESENT_DO_NOT_WAIT: UInt = 0x8u

const val DXGI_PRESENT_STEREO_PREFER_RIGHT: UInt = 0x10u

const val DXGI_PRESENT_STEREO_TEMPORARY_MONO: UInt = 0x20u

const val DXGI_PRESENT_RESTRICT_TO_OUTPUT: UInt = 0x40u

const val DXGI_PRESENT_USE_DURATION: UInt = 0x100u

const val DXGI_PRESENT_ALLOW_TEARING: UInt = 0x200u

class DXGI_PRESENT_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var DirtyRectsCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pDirtyRects: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pScrollRect: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pScrollOffset: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class DXGI_QUERY_VIDEO_MEMORY_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var Budget: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var CurrentUsage: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var AvailableForReservation: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var CurrentReservation: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
}

typealias DXGI_RECLAIM_RESOURCE_RESULTS = Int

const val DXGI_RECLAIM_RESOURCE_RESULT_OK: Int = 0

const val DXGI_RECLAIM_RESOURCE_RESULT_DISCARDED: Int = 1

const val DXGI_RECLAIM_RESOURCE_RESULT_NOT_COMMITTED: Int = 2

typealias DXGI_RESIDENCY = Int

const val DXGI_RESIDENCY_FULLY_RESIDENT: Int = 1

const val DXGI_RESIDENCY_RESIDENT_IN_SHARED_MEMORY: Int = 2

const val DXGI_RESIDENCY_EVICTED_TO_DISK: Int = 3

typealias DXGI_RESOURCE_PRIORITY = UInt

const val DXGI_RESOURCE_PRIORITY_MINIMUM: UInt = 0x28000000u

const val DXGI_RESOURCE_PRIORITY_LOW: UInt = 0x50000000u

const val DXGI_RESOURCE_PRIORITY_NORMAL: UInt = 0x78000000u

const val DXGI_RESOURCE_PRIORITY_HIGH: UInt = 0xa0000000u

const val DXGI_RESOURCE_PRIORITY_MAXIMUM: UInt = 0xc8000000u

class DXGI_RGBA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var r: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var g: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var b: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var a: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
}

typealias DXGI_SCALING = Int

const val DXGI_SCALING_STRETCH: Int = 0

const val DXGI_SCALING_NONE: Int = 1

const val DXGI_SCALING_ASPECT_RATIO_STRETCH: Int = 2

class DXGI_SHARED_RESOURCE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var Handle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

typealias DXGI_SHARED_RESOURCE_RW = UInt

const val DXGI_SHARED_RESOURCE_READ: UInt = 0x80000000u

const val DXGI_SHARED_RESOURCE_WRITE: UInt = 0x1u

typealias DXGI_SINGLE_ADAPTER_HYBRID_MODE = Int

const val DXGI_SINGLE_ADAPTER_HYBRID_MODE_UNSPECIFIED: Int = 0

const val DXGI_SINGLE_ADAPTER_HYBRID_MODE_MINIMUM_POWER: Int = 1

const val DXGI_SINGLE_ADAPTER_HYBRID_MODE_HIGH_PERFORMANCE: Int = 2

class DXGI_SURFACE_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var Width: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Height: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Format: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    val SampleDesc: windows.win32.graphics.dxgi.common.DXGI_SAMPLE_DESC get() = memberAt(12L)
}

typealias DXGI_SWAP_CHAIN_COLOR_SPACE_SUPPORT_FLAG = Int

const val DXGI_SWAP_CHAIN_COLOR_SPACE_SUPPORT_FLAG_PRESENT: Int = 1

const val DXGI_SWAP_CHAIN_COLOR_SPACE_SUPPORT_FLAG_OVERLAY_PRESENT: Int = 2

class DXGI_SWAP_CHAIN_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    val BufferDesc: windows.win32.graphics.dxgi.common.DXGI_MODE_DESC get() = memberAt(0L)
    val SampleDesc: windows.win32.graphics.dxgi.common.DXGI_SAMPLE_DESC get() = memberAt(28L)
    var BufferUsage: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var BufferCount: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var OutputWindow: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var Windowed: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var SwapEffect: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
}

class DXGI_SWAP_CHAIN_DESC1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

    var Width: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Height: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Format: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var Stereo: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    val SampleDesc: windows.win32.graphics.dxgi.common.DXGI_SAMPLE_DESC get() = memberAt(16L)
    var BufferUsage: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var BufferCount: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var Scaling: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var SwapEffect: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var AlphaMode: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
}

class DXGI_SWAP_CHAIN_DESC2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(52, 4)

    var Width: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Height: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Format: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var Stereo: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    val SampleDesc: windows.win32.graphics.dxgi.common.DXGI_SAMPLE_DESC get() = memberAt(16L)
    var BufferUsage: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var BufferCount: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var Scaling: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var SwapEffect: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var AlphaMode: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var ColorSpace: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
}

typealias DXGI_SWAP_CHAIN_FLAG = Int

const val DXGI_SWAP_CHAIN_FLAG_NONPREROTATED: Int = 1

const val DXGI_SWAP_CHAIN_FLAG_ALLOW_MODE_SWITCH: Int = 2

const val DXGI_SWAP_CHAIN_FLAG_GDI_COMPATIBLE: Int = 4

const val DXGI_SWAP_CHAIN_FLAG_RESTRICTED_CONTENT: Int = 8

const val DXGI_SWAP_CHAIN_FLAG_RESTRICT_SHARED_RESOURCE_DRIVER: Int = 16

const val DXGI_SWAP_CHAIN_FLAG_DISPLAY_ONLY: Int = 32

const val DXGI_SWAP_CHAIN_FLAG_FRAME_LATENCY_WAITABLE_OBJECT: Int = 64

const val DXGI_SWAP_CHAIN_FLAG_FOREGROUND_LAYER: Int = 128

const val DXGI_SWAP_CHAIN_FLAG_FULLSCREEN_VIDEO: Int = 256

const val DXGI_SWAP_CHAIN_FLAG_YUV_VIDEO: Int = 512

const val DXGI_SWAP_CHAIN_FLAG_HW_PROTECTED: Int = 1024

const val DXGI_SWAP_CHAIN_FLAG_ALLOW_TEARING: Int = 2048

const val DXGI_SWAP_CHAIN_FLAG_RESTRICTED_TO_ALL_HOLOGRAPHIC_DISPLAYS: Int = 4096

const val DXGI_SWAP_CHAIN_FLAG_USE_DEFAULT_COLOR_SPACE: Int = 32768

class DXGI_SWAP_CHAIN_FULLSCREEN_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val RefreshRate: windows.win32.graphics.dxgi.common.DXGI_RATIONAL get() = memberAt(0L)
    var ScanlineOrdering: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var Scaling: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var Windowed: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

typealias DXGI_SWAP_EFFECT = Int

const val DXGI_SWAP_EFFECT_DISCARD: Int = 0

const val DXGI_SWAP_EFFECT_SEQUENTIAL: Int = 1

const val DXGI_SWAP_EFFECT_FLIP_SEQUENTIAL: Int = 3

const val DXGI_SWAP_EFFECT_FLIP_DISCARD: Int = 4

typealias DXGI_USAGE = UInt

const val DXGI_USAGE_SHADER_INPUT: UInt = 0x10u

const val DXGI_USAGE_RENDER_TARGET_OUTPUT: UInt = 0x20u

const val DXGI_USAGE_BACK_BUFFER: UInt = 0x40u

const val DXGI_USAGE_SHARED: UInt = 0x80u

const val DXGI_USAGE_READ_ONLY: UInt = 0x100u

const val DXGI_USAGE_DISCARD_ON_PRESENT: UInt = 0x200u

const val DXGI_USAGE_UNORDERED_ACCESS: UInt = 0x400u

private fun abiIDXGIAdapter_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDXGIAdapter_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDXGIAdapter_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDXGIAdapter(ptr: COpaquePointer) : IDXGIObject(ptr) {
    fun EnumOutputs(Output: UInt, ppOutput: CPointer<*>?): Int = checkHresult(abiIDXGIAdapter_7(ptr, Output, ppOutput))
    fun EnumOutputs(Output: UInt, ppOutput: CValuesRef<*>?): Int = memScoped { EnumOutputs(Output, ppOutput?.getPointer(this)) }
    fun GetDesc(pDesc: CPointer<*>?): Int = checkHresult(abiIDXGIAdapter_8(ptr, pDesc))
    fun GetDesc(pDesc: CValuesRef<*>?): Int = memScoped { GetDesc(pDesc?.getPointer(this)) }
    fun CheckInterfaceSupport(InterfaceName: CPointer<*>?, pUMDVersion: CPointer<*>?): Int = checkHresult(abiIDXGIAdapter_9(ptr, InterfaceName, pUMDVersion))
    fun CheckInterfaceSupport(InterfaceName: CValuesRef<*>?, pUMDVersion: CValuesRef<*>?): Int = memScoped { CheckInterfaceSupport(InterfaceName?.getPointer(this), pUMDVersion?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2411e7e1u, 0x12acu, 0x4ccfu, 0xbd149798e8534dc0uL)
    }
}

interface IDXGIAdapterImpl : IDXGIObjectImpl {
    fun EnumOutputs(Output: UInt, ppOutput: COpaquePointer?): Int
    fun GetDesc(pDesc: COpaquePointer?): Int
    fun CheckInterfaceSupport(InterfaceName: COpaquePointer?, pUMDVersion: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2411e7e1u, 0x12acu, 0x4ccfu, 0xbd149798e8534dc0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2411e7e1u, 0x12acu, 0x4ccfu, 0xbd149798e8534dc0uL), guidOf(0xaec22fb8u, 0x76f3u, 0x4639u, 0x9be028eb43a67a2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIAdapterImpl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIAdapterImpl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIAdapterImpl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIAdapterImpl).GetParent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDXGIAdapterImpl).EnumOutputs(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIAdapterImpl).GetDesc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIAdapterImpl).CheckInterfaceSupport(a0, a1) } },
            ))
        }
    }
}

private fun abiIDXGIAdapter1_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDXGIAdapter1(ptr: COpaquePointer) : IDXGIAdapter(ptr) {
    fun GetDesc1(pDesc: CPointer<*>?): Int = checkHresult(abiIDXGIAdapter1_10(ptr, pDesc))
    fun GetDesc1(pDesc: CValuesRef<*>?): Int = memScoped { GetDesc1(pDesc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x29038f61u, 0x3839u, 0x4626u, 0x91fd086879011a05uL)
    }
}

interface IDXGIAdapter1Impl : IDXGIAdapterImpl {
    fun GetDesc1(pDesc: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x29038f61u, 0x3839u, 0x4626u, 0x91fd086879011a05uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x29038f61u, 0x3839u, 0x4626u, 0x91fd086879011a05uL), guidOf(0x2411e7e1u, 0x12acu, 0x4ccfu, 0xbd149798e8534dc0uL), guidOf(0xaec22fb8u, 0x76f3u, 0x4639u, 0x9be028eb43a67a2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter1Impl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter1Impl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter1Impl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter1Impl).GetParent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter1Impl).EnumOutputs(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter1Impl).GetDesc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter1Impl).CheckInterfaceSupport(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter1Impl).GetDesc1(a0) } },
            ))
        }
    }
}

private fun abiIDXGIAdapter2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDXGIAdapter2(ptr: COpaquePointer) : IDXGIAdapter1(ptr) {
    fun GetDesc2(pDesc: CPointer<*>?): Int = checkHresult(abiIDXGIAdapter2_11(ptr, pDesc))
    fun GetDesc2(pDesc: CValuesRef<*>?): Int = memScoped { GetDesc2(pDesc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa1ae0au, 0xfa0eu, 0x4b84u, 0x8644e05ff8e5acb5uL)
    }
}

interface IDXGIAdapter2Impl : IDXGIAdapter1Impl {
    fun GetDesc2(pDesc: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa1ae0au, 0xfa0eu, 0x4b84u, 0x8644e05ff8e5acb5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaa1ae0au, 0xfa0eu, 0x4b84u, 0x8644e05ff8e5acb5uL), guidOf(0x29038f61u, 0x3839u, 0x4626u, 0x91fd086879011a05uL), guidOf(0x2411e7e1u, 0x12acu, 0x4ccfu, 0xbd149798e8534dc0uL), guidOf(0xaec22fb8u, 0x76f3u, 0x4639u, 0x9be028eb43a67a2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter2Impl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter2Impl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter2Impl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter2Impl).GetParent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter2Impl).EnumOutputs(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter2Impl).GetDesc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter2Impl).CheckInterfaceSupport(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter2Impl).GetDesc1(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter2Impl).GetDesc2(a0) } },
            ))
        }
    }
}

private fun abiIDXGIAdapter3_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDXGIAdapter3_13(self: COpaquePointer?, a0: UInt): Unit = method(self, 13).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0.toInt())

private fun abiIDXGIAdapter3_14(self: COpaquePointer?, a0: UInt, a1: Int, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2))

private fun abiIDXGIAdapter3_15(self: COpaquePointer?, a0: UInt, a1: Int, a2: ULong): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1, a2.toLong())

private fun abiIDXGIAdapter3_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDXGIAdapter3_17(self: COpaquePointer?, a0: UInt): Unit = method(self, 17).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0.toInt())

open class IDXGIAdapter3(ptr: COpaquePointer) : IDXGIAdapter2(ptr) {
    fun RegisterHardwareContentProtectionTeardownStatusEvent(hEvent: CPointer<*>?, pdwCookie: CPointer<*>?): Int = checkHresult(abiIDXGIAdapter3_12(ptr, hEvent, pdwCookie))
    fun RegisterHardwareContentProtectionTeardownStatusEvent(hEvent: CValuesRef<*>?, pdwCookie: CValuesRef<*>?): Int = memScoped { RegisterHardwareContentProtectionTeardownStatusEvent(hEvent?.getPointer(this), pdwCookie?.getPointer(this)) }
    fun UnregisterHardwareContentProtectionTeardownStatus(dwCookie: UInt): Unit = abiIDXGIAdapter3_13(ptr, dwCookie)
    fun QueryVideoMemoryInfo(NodeIndex: UInt, MemorySegmentGroup: Int, pVideoMemoryInfo: CPointer<*>?): Int = checkHresult(abiIDXGIAdapter3_14(ptr, NodeIndex, MemorySegmentGroup, pVideoMemoryInfo))
    fun QueryVideoMemoryInfo(NodeIndex: UInt, MemorySegmentGroup: Int, pVideoMemoryInfo: CValuesRef<*>?): Int = memScoped { QueryVideoMemoryInfo(NodeIndex, MemorySegmentGroup, pVideoMemoryInfo?.getPointer(this)) }
    fun SetVideoMemoryReservation(NodeIndex: UInt, MemorySegmentGroup: Int, Reservation: ULong): Int = checkHresult(abiIDXGIAdapter3_15(ptr, NodeIndex, MemorySegmentGroup, Reservation))
    fun RegisterVideoMemoryBudgetChangeNotificationEvent(hEvent: CPointer<*>?, pdwCookie: CPointer<*>?): Int = checkHresult(abiIDXGIAdapter3_16(ptr, hEvent, pdwCookie))
    fun RegisterVideoMemoryBudgetChangeNotificationEvent(hEvent: CValuesRef<*>?, pdwCookie: CValuesRef<*>?): Int = memScoped { RegisterVideoMemoryBudgetChangeNotificationEvent(hEvent?.getPointer(this), pdwCookie?.getPointer(this)) }
    fun UnregisterVideoMemoryBudgetChangeNotification(dwCookie: UInt): Unit = abiIDXGIAdapter3_17(ptr, dwCookie)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x645967a4u, 0x1392u, 0x4310u, 0xa7988053ce3e93fduL)
    }
}

interface IDXGIAdapter3Impl : IDXGIAdapter2Impl {
    fun RegisterHardwareContentProtectionTeardownStatusEvent(hEvent: COpaquePointer?, pdwCookie: COpaquePointer?): Int
    fun QueryVideoMemoryInfo(NodeIndex: UInt, MemorySegmentGroup: Int, pVideoMemoryInfo: COpaquePointer?): Int
    fun SetVideoMemoryReservation(NodeIndex: UInt, MemorySegmentGroup: Int, Reservation: ULong): Int
    fun RegisterVideoMemoryBudgetChangeNotificationEvent(hEvent: COpaquePointer?, pdwCookie: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x645967a4u, 0x1392u, 0x4310u, 0xa7988053ce3e93fduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x645967a4u, 0x1392u, 0x4310u, 0xa7988053ce3e93fduL), guidOf(0xaa1ae0au, 0xfa0eu, 0x4b84u, 0x8644e05ff8e5acb5uL), guidOf(0x29038f61u, 0x3839u, 0x4626u, 0x91fd086879011a05uL), guidOf(0x2411e7e1u, 0x12acu, 0x4ccfu, 0xbd149798e8534dc0uL), guidOf(0xaec22fb8u, 0x76f3u, 0x4639u, 0x9be028eb43a67a2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter3Impl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter3Impl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter3Impl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter3Impl).GetParent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter3Impl).EnumOutputs(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter3Impl).GetDesc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter3Impl).CheckInterfaceSupport(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter3Impl).GetDesc1(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter3Impl).GetDesc2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter3Impl).RegisterHardwareContentProtectionTeardownStatusEvent(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter3Impl).QueryVideoMemoryInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: ULong -> implemented(self) { (it as IDXGIAdapter3Impl).SetVideoMemoryReservation(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter3Impl).RegisterVideoMemoryBudgetChangeNotificationEvent(a0, a1) } },
                null,
            ))
        }
    }
}

private fun abiIDXGIAdapter4_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDXGIAdapter4(ptr: COpaquePointer) : IDXGIAdapter3(ptr) {
    fun GetDesc3(pDesc: CPointer<*>?): Int = checkHresult(abiIDXGIAdapter4_18(ptr, pDesc))
    fun GetDesc3(pDesc: CValuesRef<*>?): Int = memScoped { GetDesc3(pDesc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c8d99d1u, 0x4fbfu, 0x4181u, 0xa82caf66bf7bd24euL)
    }
}

interface IDXGIAdapter4Impl : IDXGIAdapter3Impl {
    fun GetDesc3(pDesc: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c8d99d1u, 0x4fbfu, 0x4181u, 0xa82caf66bf7bd24euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3c8d99d1u, 0x4fbfu, 0x4181u, 0xa82caf66bf7bd24euL), guidOf(0x645967a4u, 0x1392u, 0x4310u, 0xa7988053ce3e93fduL), guidOf(0xaa1ae0au, 0xfa0eu, 0x4b84u, 0x8644e05ff8e5acb5uL), guidOf(0x29038f61u, 0x3839u, 0x4626u, 0x91fd086879011a05uL), guidOf(0x2411e7e1u, 0x12acu, 0x4ccfu, 0xbd149798e8534dc0uL), guidOf(0xaec22fb8u, 0x76f3u, 0x4639u, 0x9be028eb43a67a2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter4Impl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter4Impl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter4Impl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter4Impl).GetParent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter4Impl).EnumOutputs(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter4Impl).GetDesc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter4Impl).CheckInterfaceSupport(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter4Impl).GetDesc1(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter4Impl).GetDesc2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter4Impl).RegisterHardwareContentProtectionTeardownStatusEvent(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter4Impl).QueryVideoMemoryInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: ULong -> implemented(self) { (it as IDXGIAdapter4Impl).SetVideoMemoryReservation(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter4Impl).RegisterVideoMemoryBudgetChangeNotificationEvent(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter4Impl).GetDesc3(a0) } },
            ))
        }
    }
}

private fun abiIDXGIAdapter5_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDXGIAdapter5_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDXGIAdapter5_21(self: COpaquePointer?, a0: Int): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IDXGIAdapter5(ptr: COpaquePointer) : IDXGIAdapter4(ptr) {
    fun GetDesc4(pDesc: CPointer<*>?): Int = checkHresult(abiIDXGIAdapter5_19(ptr, pDesc))
    fun GetDesc4(pDesc: CValuesRef<*>?): Int = memScoped { GetDesc4(pDesc?.getPointer(this)) }
    fun GetSingleAdapterHybridMode(pSingleAdapterHybridMode: CPointer<*>?): Int = checkHresult(abiIDXGIAdapter5_20(ptr, pSingleAdapterHybridMode))
    fun GetSingleAdapterHybridMode(pSingleAdapterHybridMode: CValuesRef<*>?): Int = memScoped { GetSingleAdapterHybridMode(pSingleAdapterHybridMode?.getPointer(this)) }
    fun SetSingleAdapterHybridMode(SingleAdapterHybridMode: Int): Int = checkHresult(abiIDXGIAdapter5_21(ptr, SingleAdapterHybridMode))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9464643cu, 0xc95bu, 0x4674u, 0x8a7dee0548e8c022uL)
    }
}

interface IDXGIAdapter5Impl : IDXGIAdapter4Impl {
    fun GetDesc4(pDesc: COpaquePointer?): Int
    fun GetSingleAdapterHybridMode(pSingleAdapterHybridMode: COpaquePointer?): Int
    fun SetSingleAdapterHybridMode(SingleAdapterHybridMode: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9464643cu, 0xc95bu, 0x4674u, 0x8a7dee0548e8c022uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9464643cu, 0xc95bu, 0x4674u, 0x8a7dee0548e8c022uL), guidOf(0x3c8d99d1u, 0x4fbfu, 0x4181u, 0xa82caf66bf7bd24euL), guidOf(0x645967a4u, 0x1392u, 0x4310u, 0xa7988053ce3e93fduL), guidOf(0xaa1ae0au, 0xfa0eu, 0x4b84u, 0x8644e05ff8e5acb5uL), guidOf(0x29038f61u, 0x3839u, 0x4626u, 0x91fd086879011a05uL), guidOf(0x2411e7e1u, 0x12acu, 0x4ccfu, 0xbd149798e8534dc0uL), guidOf(0xaec22fb8u, 0x76f3u, 0x4639u, 0x9be028eb43a67a2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter5Impl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter5Impl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter5Impl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter5Impl).GetParent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter5Impl).EnumOutputs(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter5Impl).GetDesc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter5Impl).CheckInterfaceSupport(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter5Impl).GetDesc1(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter5Impl).GetDesc2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter5Impl).RegisterHardwareContentProtectionTeardownStatusEvent(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter5Impl).QueryVideoMemoryInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: ULong -> implemented(self) { (it as IDXGIAdapter5Impl).SetVideoMemoryReservation(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter5Impl).RegisterVideoMemoryBudgetChangeNotificationEvent(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter5Impl).GetDesc3(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter5Impl).GetDesc4(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIAdapter5Impl).GetSingleAdapterHybridMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDXGIAdapter5Impl).SetSingleAdapterHybridMode(a0) } },
            ))
        }
    }
}

private fun abiIDXGIDebug_3(self: COpaquePointer?, a0: CValue<GUID>, a1: Int): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1) }

open class IDXGIDebug(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ReportLiveObjects(apiid: CValue<GUID>, flags: Int): Int = checkHresult(abiIDXGIDebug_3(ptr, apiid, flags))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x119e7452u, 0xde9eu, 0x40feu, 0x880688f90c12b441uL)
    }
}

interface IDXGIDebugImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x119e7452u, 0xde9eu, 0x40feu, 0x880688f90c12b441uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x119e7452u, 0xde9eu, 0x40feu, 0x880688f90c12b441uL)), listOf(
                null,
            ))
        }
    }
}

private fun abiIDXGIDebug1_4(self: COpaquePointer?): Unit = method(self, 4).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiIDXGIDebug1_5(self: COpaquePointer?): Unit = method(self, 5).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiIDXGIDebug1_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDXGIDebug1(ptr: COpaquePointer) : IDXGIDebug(ptr) {
    fun EnableLeakTrackingForThread(): Unit = abiIDXGIDebug1_4(ptr)
    fun DisableLeakTrackingForThread(): Unit = abiIDXGIDebug1_5(ptr)
    fun IsLeakTrackingEnabledForThread(): Int = abiIDXGIDebug1_6(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc5a05f0cu, 0x16f2u, 0x4adfu, 0x9f4da8c4d58ac550uL)
    }
}

interface IDXGIDebug1Impl : IDXGIDebugImpl {
    fun IsLeakTrackingEnabledForThread(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc5a05f0cu, 0x16f2u, 0x4adfu, 0x9f4da8c4d58ac550uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc5a05f0cu, 0x16f2u, 0x4adfu, 0x9f4da8c4d58ac550uL), guidOf(0x119e7452u, 0xde9eu, 0x40feu, 0x880688f90c12b441uL)), listOf(
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDXGIDebug1Impl).IsLeakTrackingEnabledForThread() } },
            ))
        }
    }
}

private fun abiIDXGIDecodeSwapChain_3(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt())

private fun abiIDXGIDecodeSwapChain_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDXGIDecodeSwapChain_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDXGIDecodeSwapChain_6(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIDXGIDecodeSwapChain_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDXGIDecodeSwapChain_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDXGIDecodeSwapChain_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDXGIDecodeSwapChain_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDXGIDecodeSwapChain_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDXGIDecodeSwapChain(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun PresentBuffer(BufferToPresent: UInt, SyncInterval: UInt, Flags: UInt): Int = checkHresult(abiIDXGIDecodeSwapChain_3(ptr, BufferToPresent, SyncInterval, Flags))
    fun SetSourceRect(pRect: CPointer<*>?): Int = checkHresult(abiIDXGIDecodeSwapChain_4(ptr, pRect))
    fun SetSourceRect(pRect: CValuesRef<*>?): Int = memScoped { SetSourceRect(pRect?.getPointer(this)) }
    fun SetTargetRect(pRect: CPointer<*>?): Int = checkHresult(abiIDXGIDecodeSwapChain_5(ptr, pRect))
    fun SetTargetRect(pRect: CValuesRef<*>?): Int = memScoped { SetTargetRect(pRect?.getPointer(this)) }
    fun SetDestSize(Width: UInt, Height: UInt): Int = checkHresult(abiIDXGIDecodeSwapChain_6(ptr, Width, Height))
    fun GetSourceRect(pRect: CPointer<*>?): Int = checkHresult(abiIDXGIDecodeSwapChain_7(ptr, pRect))
    fun GetSourceRect(pRect: CValuesRef<*>?): Int = memScoped { GetSourceRect(pRect?.getPointer(this)) }
    fun GetTargetRect(pRect: CPointer<*>?): Int = checkHresult(abiIDXGIDecodeSwapChain_8(ptr, pRect))
    fun GetTargetRect(pRect: CValuesRef<*>?): Int = memScoped { GetTargetRect(pRect?.getPointer(this)) }
    fun GetDestSize(pWidth: CPointer<*>?, pHeight: CPointer<*>?): Int = checkHresult(abiIDXGIDecodeSwapChain_9(ptr, pWidth, pHeight))
    fun GetDestSize(pWidth: CValuesRef<*>?, pHeight: CValuesRef<*>?): Int = memScoped { GetDestSize(pWidth?.getPointer(this), pHeight?.getPointer(this)) }
    fun SetColorSpace(ColorSpace: Int): Int = checkHresult(abiIDXGIDecodeSwapChain_10(ptr, ColorSpace))
    fun GetColorSpace(): Int = abiIDXGIDecodeSwapChain_11(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2633066bu, 0x4514u, 0x4c7au, 0x8fd812ea98059d18uL)
    }
}

interface IDXGIDecodeSwapChainImpl {
    fun PresentBuffer(BufferToPresent: UInt, SyncInterval: UInt, Flags: UInt): Int
    fun SetSourceRect(pRect: COpaquePointer?): Int
    fun SetTargetRect(pRect: COpaquePointer?): Int
    fun SetDestSize(Width: UInt, Height: UInt): Int
    fun GetSourceRect(pRect: COpaquePointer?): Int
    fun GetTargetRect(pRect: COpaquePointer?): Int
    fun GetDestSize(pWidth: COpaquePointer?, pHeight: COpaquePointer?): Int
    fun SetColorSpace(ColorSpace: Int): Int
    fun GetColorSpace(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2633066bu, 0x4514u, 0x4c7au, 0x8fd812ea98059d18uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2633066bu, 0x4514u, 0x4c7au, 0x8fd812ea98059d18uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt -> implemented(self) { (it as IDXGIDecodeSwapChainImpl).PresentBuffer(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIDecodeSwapChainImpl).SetSourceRect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIDecodeSwapChainImpl).SetTargetRect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IDXGIDecodeSwapChainImpl).SetDestSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIDecodeSwapChainImpl).GetSourceRect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIDecodeSwapChainImpl).GetTargetRect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIDecodeSwapChainImpl).GetDestSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDXGIDecodeSwapChainImpl).SetColorSpace(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDXGIDecodeSwapChainImpl).GetColorSpace() } },
            ))
        }
    }
}

private fun abiIDXGIDevice_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDXGIDevice_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), address(a4))

private fun abiIDXGIDevice_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiIDXGIDevice_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDXGIDevice_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDXGIDevice(ptr: COpaquePointer) : IDXGIObject(ptr) {
    fun GetAdapter(pAdapter: CPointer<*>?): Int = checkHresult(abiIDXGIDevice_7(ptr, pAdapter))
    fun GetAdapter(pAdapter: CValuesRef<*>?): Int = memScoped { GetAdapter(pAdapter?.getPointer(this)) }
    fun CreateSurface(pDesc: CPointer<*>?, NumSurfaces: UInt, Usage: UInt, pSharedResource: CPointer<*>?, ppSurface: CPointer<*>?): Int = checkHresult(abiIDXGIDevice_8(ptr, pDesc, NumSurfaces, Usage, pSharedResource, ppSurface))
    fun CreateSurface(pDesc: CValuesRef<*>?, NumSurfaces: UInt, Usage: UInt, pSharedResource: CValuesRef<*>?, ppSurface: CValuesRef<*>?): Int = memScoped { CreateSurface(pDesc?.getPointer(this), NumSurfaces, Usage, pSharedResource?.getPointer(this), ppSurface?.getPointer(this)) }
    fun QueryResourceResidency(ppResources: CPointer<*>?, pResidencyStatus: CPointer<*>?, NumResources: UInt): Int = checkHresult(abiIDXGIDevice_9(ptr, ppResources, pResidencyStatus, NumResources))
    fun QueryResourceResidency(ppResources: CValuesRef<*>?, pResidencyStatus: CValuesRef<*>?, NumResources: UInt): Int = memScoped { QueryResourceResidency(ppResources?.getPointer(this), pResidencyStatus?.getPointer(this), NumResources) }
    fun SetGPUThreadPriority(Priority: Int): Int = checkHresult(abiIDXGIDevice_10(ptr, Priority))
    fun GetGPUThreadPriority(pPriority: CPointer<*>?): Int = checkHresult(abiIDXGIDevice_11(ptr, pPriority))
    fun GetGPUThreadPriority(pPriority: CValuesRef<*>?): Int = memScoped { GetGPUThreadPriority(pPriority?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x54ec77fau, 0x1377u, 0x44e6u, 0x8c3288fd5f44c84cuL)
    }
}

interface IDXGIDeviceImpl : IDXGIObjectImpl {
    fun GetAdapter(pAdapter: COpaquePointer?): Int
    fun CreateSurface(pDesc: COpaquePointer?, NumSurfaces: UInt, Usage: UInt, pSharedResource: COpaquePointer?, ppSurface: COpaquePointer?): Int
    fun QueryResourceResidency(ppResources: COpaquePointer?, pResidencyStatus: COpaquePointer?, NumResources: UInt): Int
    fun SetGPUThreadPriority(Priority: Int): Int
    fun GetGPUThreadPriority(pPriority: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x54ec77fau, 0x1377u, 0x44e6u, 0x8c3288fd5f44c84cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x54ec77fau, 0x1377u, 0x44e6u, 0x8c3288fd5f44c84cuL), guidOf(0xaec22fb8u, 0x76f3u, 0x4639u, 0x9be028eb43a67a2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIDeviceImpl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIDeviceImpl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIDeviceImpl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIDeviceImpl).GetParent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIDeviceImpl).GetAdapter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDXGIDeviceImpl).CreateSurface(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IDXGIDeviceImpl).QueryResourceResidency(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDXGIDeviceImpl).SetGPUThreadPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIDeviceImpl).GetGPUThreadPriority(a0) } },
            ))
        }
    }
}

private fun abiIDXGIDevice1_12(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDXGIDevice1_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDXGIDevice1(ptr: COpaquePointer) : IDXGIDevice(ptr) {
    fun SetMaximumFrameLatency(MaxLatency: UInt): Int = checkHresult(abiIDXGIDevice1_12(ptr, MaxLatency))
    fun GetMaximumFrameLatency(pMaxLatency: CPointer<*>?): Int = checkHresult(abiIDXGIDevice1_13(ptr, pMaxLatency))
    fun GetMaximumFrameLatency(pMaxLatency: CValuesRef<*>?): Int = memScoped { GetMaximumFrameLatency(pMaxLatency?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x77db970fu, 0x6276u, 0x48bau, 0xba28070143b4392cuL)
    }
}

interface IDXGIDevice1Impl : IDXGIDeviceImpl {
    fun SetMaximumFrameLatency(MaxLatency: UInt): Int
    fun GetMaximumFrameLatency(pMaxLatency: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x77db970fu, 0x6276u, 0x48bau, 0xba28070143b4392cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x77db970fu, 0x6276u, 0x48bau, 0xba28070143b4392cuL), guidOf(0x54ec77fau, 0x1377u, 0x44e6u, 0x8c3288fd5f44c84cuL), guidOf(0xaec22fb8u, 0x76f3u, 0x4639u, 0x9be028eb43a67a2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIDevice1Impl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIDevice1Impl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIDevice1Impl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIDevice1Impl).GetParent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIDevice1Impl).GetAdapter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDXGIDevice1Impl).CreateSurface(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IDXGIDevice1Impl).QueryResourceResidency(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDXGIDevice1Impl).SetGPUThreadPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIDevice1Impl).GetGPUThreadPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDXGIDevice1Impl).SetMaximumFrameLatency(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIDevice1Impl).GetMaximumFrameLatency(a0) } },
            ))
        }
    }
}

private fun abiIDXGIDevice2_14(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2)

private fun abiIDXGIDevice2_15(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIDXGIDevice2_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDXGIDevice2(ptr: COpaquePointer) : IDXGIDevice1(ptr) {
    fun OfferResources(NumResources: UInt, ppResources: CPointer<*>?, Priority: Int): Int = checkHresult(abiIDXGIDevice2_14(ptr, NumResources, ppResources, Priority))
    fun OfferResources(NumResources: UInt, ppResources: CValuesRef<*>?, Priority: Int): Int = memScoped { OfferResources(NumResources, ppResources?.getPointer(this), Priority) }
    fun ReclaimResources(NumResources: UInt, ppResources: CPointer<*>?, pDiscarded: CPointer<*>?): Int = checkHresult(abiIDXGIDevice2_15(ptr, NumResources, ppResources, pDiscarded))
    fun ReclaimResources(NumResources: UInt, ppResources: CValuesRef<*>?, pDiscarded: CValuesRef<*>?): Int = memScoped { ReclaimResources(NumResources, ppResources?.getPointer(this), pDiscarded?.getPointer(this)) }
    fun EnqueueSetEvent(hEvent: CPointer<*>?): Int = checkHresult(abiIDXGIDevice2_16(ptr, hEvent))
    fun EnqueueSetEvent(hEvent: CValuesRef<*>?): Int = memScoped { EnqueueSetEvent(hEvent?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5008617u, 0xfbfdu, 0x4051u, 0xa790144884b4f6a9uL)
    }
}

interface IDXGIDevice2Impl : IDXGIDevice1Impl {
    fun OfferResources(NumResources: UInt, ppResources: COpaquePointer?, Priority: Int): Int
    fun ReclaimResources(NumResources: UInt, ppResources: COpaquePointer?, pDiscarded: COpaquePointer?): Int
    fun EnqueueSetEvent(hEvent: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5008617u, 0xfbfdu, 0x4051u, 0xa790144884b4f6a9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5008617u, 0xfbfdu, 0x4051u, 0xa790144884b4f6a9uL), guidOf(0x77db970fu, 0x6276u, 0x48bau, 0xba28070143b4392cuL), guidOf(0x54ec77fau, 0x1377u, 0x44e6u, 0x8c3288fd5f44c84cuL), guidOf(0xaec22fb8u, 0x76f3u, 0x4639u, 0x9be028eb43a67a2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIDevice2Impl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIDevice2Impl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIDevice2Impl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIDevice2Impl).GetParent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIDevice2Impl).GetAdapter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDXGIDevice2Impl).CreateSurface(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IDXGIDevice2Impl).QueryResourceResidency(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDXGIDevice2Impl).SetGPUThreadPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIDevice2Impl).GetGPUThreadPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDXGIDevice2Impl).SetMaximumFrameLatency(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIDevice2Impl).GetMaximumFrameLatency(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IDXGIDevice2Impl).OfferResources(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIDevice2Impl).ReclaimResources(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIDevice2Impl).EnqueueSetEvent(a0) } },
            ))
        }
    }
}

private fun abiIDXGIDevice3_17(self: COpaquePointer?): Unit = method(self, 17).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

open class IDXGIDevice3(ptr: COpaquePointer) : IDXGIDevice2(ptr) {
    fun Trim(): Unit = abiIDXGIDevice3_17(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6007896cu, 0x3244u, 0x4afdu, 0xbf18a6d3beda5023uL)
    }
}

interface IDXGIDevice3Impl : IDXGIDevice2Impl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6007896cu, 0x3244u, 0x4afdu, 0xbf18a6d3beda5023uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6007896cu, 0x3244u, 0x4afdu, 0xbf18a6d3beda5023uL), guidOf(0x5008617u, 0xfbfdu, 0x4051u, 0xa790144884b4f6a9uL), guidOf(0x77db970fu, 0x6276u, 0x48bau, 0xba28070143b4392cuL), guidOf(0x54ec77fau, 0x1377u, 0x44e6u, 0x8c3288fd5f44c84cuL), guidOf(0xaec22fb8u, 0x76f3u, 0x4639u, 0x9be028eb43a67a2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIDevice3Impl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIDevice3Impl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIDevice3Impl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIDevice3Impl).GetParent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIDevice3Impl).GetAdapter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDXGIDevice3Impl).CreateSurface(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IDXGIDevice3Impl).QueryResourceResidency(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDXGIDevice3Impl).SetGPUThreadPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIDevice3Impl).GetGPUThreadPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDXGIDevice3Impl).SetMaximumFrameLatency(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIDevice3Impl).GetMaximumFrameLatency(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IDXGIDevice3Impl).OfferResources(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIDevice3Impl).ReclaimResources(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIDevice3Impl).EnqueueSetEvent(a0) } },
                null,
            ))
        }
    }
}

private fun abiIDXGIDevice4_18(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: Int, a3: UInt): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2, a3.toInt())

private fun abiIDXGIDevice4_19(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class IDXGIDevice4(ptr: COpaquePointer) : IDXGIDevice3(ptr) {
    fun OfferResources1(NumResources: UInt, ppResources: CPointer<*>?, Priority: Int, Flags: UInt): Int = checkHresult(abiIDXGIDevice4_18(ptr, NumResources, ppResources, Priority, Flags))
    fun OfferResources1(NumResources: UInt, ppResources: CValuesRef<*>?, Priority: Int, Flags: UInt): Int = memScoped { OfferResources1(NumResources, ppResources?.getPointer(this), Priority, Flags) }
    fun ReclaimResources1(NumResources: UInt, ppResources: CPointer<*>?, pResults: CPointer<*>?): Int = checkHresult(abiIDXGIDevice4_19(ptr, NumResources, ppResources, pResults))
    fun ReclaimResources1(NumResources: UInt, ppResources: CValuesRef<*>?, pResults: CValuesRef<*>?): Int = memScoped { ReclaimResources1(NumResources, ppResources?.getPointer(this), pResults?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x95b4f95fu, 0xd8dau, 0x4ca4u, 0x9ee63b76d5968a10uL)
    }
}

interface IDXGIDevice4Impl : IDXGIDevice3Impl {
    fun OfferResources1(NumResources: UInt, ppResources: COpaquePointer?, Priority: Int, Flags: UInt): Int
    fun ReclaimResources1(NumResources: UInt, ppResources: COpaquePointer?, pResults: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x95b4f95fu, 0xd8dau, 0x4ca4u, 0x9ee63b76d5968a10uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x95b4f95fu, 0xd8dau, 0x4ca4u, 0x9ee63b76d5968a10uL), guidOf(0x6007896cu, 0x3244u, 0x4afdu, 0xbf18a6d3beda5023uL), guidOf(0x5008617u, 0xfbfdu, 0x4051u, 0xa790144884b4f6a9uL), guidOf(0x77db970fu, 0x6276u, 0x48bau, 0xba28070143b4392cuL), guidOf(0x54ec77fau, 0x1377u, 0x44e6u, 0x8c3288fd5f44c84cuL), guidOf(0xaec22fb8u, 0x76f3u, 0x4639u, 0x9be028eb43a67a2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIDevice4Impl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIDevice4Impl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIDevice4Impl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIDevice4Impl).GetParent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIDevice4Impl).GetAdapter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDXGIDevice4Impl).CreateSurface(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IDXGIDevice4Impl).QueryResourceResidency(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDXGIDevice4Impl).SetGPUThreadPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIDevice4Impl).GetGPUThreadPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDXGIDevice4Impl).SetMaximumFrameLatency(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIDevice4Impl).GetMaximumFrameLatency(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IDXGIDevice4Impl).OfferResources(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIDevice4Impl).ReclaimResources(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIDevice4Impl).EnqueueSetEvent(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int, a3: UInt -> implemented(self) { (it as IDXGIDevice4Impl).OfferResources1(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIDevice4Impl).ReclaimResources1(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIDXGIDeviceSubObject_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDXGIDeviceSubObject(ptr: COpaquePointer) : IDXGIObject(ptr) {
    fun GetDevice(riid: CPointer<*>?, ppDevice: CPointer<*>?): Int = checkHresult(abiIDXGIDeviceSubObject_7(ptr, riid, ppDevice))
    fun GetDevice(riid: CValuesRef<*>?, ppDevice: CValuesRef<*>?): Int = memScoped { GetDevice(riid?.getPointer(this), ppDevice?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d3e0379u, 0xf9deu, 0x4d58u, 0xbb6c18d62992f1a6uL)
    }
}

interface IDXGIDeviceSubObjectImpl : IDXGIObjectImpl {
    fun GetDevice(riid: COpaquePointer?, ppDevice: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d3e0379u, 0xf9deu, 0x4d58u, 0xbb6c18d62992f1a6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3d3e0379u, 0xf9deu, 0x4d58u, 0xbb6c18d62992f1a6uL), guidOf(0xaec22fb8u, 0x76f3u, 0x4639u, 0x9be028eb43a67a2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIDeviceSubObjectImpl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIDeviceSubObjectImpl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIDeviceSubObjectImpl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIDeviceSubObjectImpl).GetParent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIDeviceSubObjectImpl).GetDevice(a0, a1) } },
            ))
        }
    }
}

private fun abiIDXGIDisplayControl_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDXGIDisplayControl_4(self: COpaquePointer?, a0: Int): Unit = method(self, 4).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0)

open class IDXGIDisplayControl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun IsStereoEnabled(): Int = abiIDXGIDisplayControl_3(ptr)
    fun SetStereoEnabled(enabled: Int): Unit = abiIDXGIDisplayControl_4(ptr, enabled)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xea9dbf1au, 0xc88eu, 0x4486u, 0x854a98aa0138f30cuL)
    }
}

interface IDXGIDisplayControlImpl {
    fun IsStereoEnabled(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xea9dbf1au, 0xc88eu, 0x4486u, 0x854a98aa0138f30cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xea9dbf1au, 0xc88eu, 0x4486u, 0x854a98aa0138f30cuL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDXGIDisplayControlImpl).IsStereoEnabled() } },
                null,
            ))
        }
    }
}

private fun abiIDXGIFactory_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDXGIFactory_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDXGIFactory_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDXGIFactory_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDXGIFactory_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDXGIFactory(ptr: COpaquePointer) : IDXGIObject(ptr) {
    fun EnumAdapters(Adapter: UInt, ppAdapter: CPointer<*>?): Int = checkHresult(abiIDXGIFactory_7(ptr, Adapter, ppAdapter))
    fun EnumAdapters(Adapter: UInt, ppAdapter: CValuesRef<*>?): Int = memScoped { EnumAdapters(Adapter, ppAdapter?.getPointer(this)) }
    fun MakeWindowAssociation(WindowHandle: CPointer<*>?, Flags: UInt): Int = checkHresult(abiIDXGIFactory_8(ptr, WindowHandle, Flags))
    fun MakeWindowAssociation(WindowHandle: CValuesRef<*>?, Flags: UInt): Int = memScoped { MakeWindowAssociation(WindowHandle?.getPointer(this), Flags) }
    fun GetWindowAssociation(pWindowHandle: CPointer<*>?): Int = checkHresult(abiIDXGIFactory_9(ptr, pWindowHandle))
    fun GetWindowAssociation(pWindowHandle: CValuesRef<*>?): Int = memScoped { GetWindowAssociation(pWindowHandle?.getPointer(this)) }
    fun CreateSwapChain(pDevice: CPointer<*>?, pDesc: CPointer<*>?, ppSwapChain: CPointer<*>?): Int = checkHresult(abiIDXGIFactory_10(ptr, pDevice, pDesc, ppSwapChain))
    fun CreateSwapChain(pDevice: CValuesRef<*>?, pDesc: CValuesRef<*>?, ppSwapChain: CValuesRef<*>?): Int = memScoped { CreateSwapChain(pDevice?.getPointer(this), pDesc?.getPointer(this), ppSwapChain?.getPointer(this)) }
    fun CreateSoftwareAdapter(Module: CPointer<*>?, ppAdapter: CPointer<*>?): Int = checkHresult(abiIDXGIFactory_11(ptr, Module, ppAdapter))
    fun CreateSoftwareAdapter(Module: CValuesRef<*>?, ppAdapter: CValuesRef<*>?): Int = memScoped { CreateSoftwareAdapter(Module?.getPointer(this), ppAdapter?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7b7166ecu, 0x21c7u, 0x44aeu, 0xb21ac9ae321ae369uL)
    }
}

interface IDXGIFactoryImpl : IDXGIObjectImpl {
    fun EnumAdapters(Adapter: UInt, ppAdapter: COpaquePointer?): Int
    fun MakeWindowAssociation(WindowHandle: COpaquePointer?, Flags: UInt): Int
    fun GetWindowAssociation(pWindowHandle: COpaquePointer?): Int
    fun CreateSwapChain(pDevice: COpaquePointer?, pDesc: COpaquePointer?, ppSwapChain: COpaquePointer?): Int
    fun CreateSoftwareAdapter(Module: COpaquePointer?, ppAdapter: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7b7166ecu, 0x21c7u, 0x44aeu, 0xb21ac9ae321ae369uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7b7166ecu, 0x21c7u, 0x44aeu, 0xb21ac9ae321ae369uL), guidOf(0xaec22fb8u, 0x76f3u, 0x4639u, 0x9be028eb43a67a2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIFactoryImpl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactoryImpl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIFactoryImpl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactoryImpl).GetParent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactoryImpl).EnumAdapters(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDXGIFactoryImpl).MakeWindowAssociation(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIFactoryImpl).GetWindowAssociation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIFactoryImpl).CreateSwapChain(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactoryImpl).CreateSoftwareAdapter(a0, a1) } },
            ))
        }
    }
}

private fun abiIDXGIFactory1_12(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDXGIFactory1_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDXGIFactory1(ptr: COpaquePointer) : IDXGIFactory(ptr) {
    fun EnumAdapters1(Adapter: UInt, ppAdapter: CPointer<*>?): Int = checkHresult(abiIDXGIFactory1_12(ptr, Adapter, ppAdapter))
    fun EnumAdapters1(Adapter: UInt, ppAdapter: CValuesRef<*>?): Int = memScoped { EnumAdapters1(Adapter, ppAdapter?.getPointer(this)) }
    fun IsCurrent(): Int = abiIDXGIFactory1_13(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x770aae78u, 0xf26fu, 0x4dbau, 0xa829253c83d1b387uL)
    }
}

interface IDXGIFactory1Impl : IDXGIFactoryImpl {
    fun EnumAdapters1(Adapter: UInt, ppAdapter: COpaquePointer?): Int
    fun IsCurrent(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x770aae78u, 0xf26fu, 0x4dbau, 0xa829253c83d1b387uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x770aae78u, 0xf26fu, 0x4dbau, 0xa829253c83d1b387uL), guidOf(0x7b7166ecu, 0x21c7u, 0x44aeu, 0xb21ac9ae321ae369uL), guidOf(0xaec22fb8u, 0x76f3u, 0x4639u, 0x9be028eb43a67a2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIFactory1Impl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory1Impl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIFactory1Impl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory1Impl).GetParent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory1Impl).EnumAdapters(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDXGIFactory1Impl).MakeWindowAssociation(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIFactory1Impl).GetWindowAssociation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIFactory1Impl).CreateSwapChain(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory1Impl).CreateSoftwareAdapter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory1Impl).EnumAdapters1(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDXGIFactory1Impl).IsCurrent() } },
            ))
        }
    }
}

private fun abiIDXGIFactory2_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDXGIFactory2_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiIDXGIFactory2_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIDXGIFactory2_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDXGIFactory2_18(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIDXGIFactory2_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDXGIFactory2_20(self: COpaquePointer?, a0: UInt): Unit = method(self, 20).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0.toInt())

private fun abiIDXGIFactory2_21(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIDXGIFactory2_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDXGIFactory2_23(self: COpaquePointer?, a0: UInt): Unit = method(self, 23).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0.toInt())

private fun abiIDXGIFactory2_24(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IDXGIFactory2(ptr: COpaquePointer) : IDXGIFactory1(ptr) {
    fun IsWindowedStereoEnabled(): Int = abiIDXGIFactory2_14(ptr)
    fun CreateSwapChainForHwnd(pDevice: CPointer<*>?, hWnd: CPointer<*>?, pDesc: CPointer<*>?, pFullscreenDesc: CPointer<*>?, pRestrictToOutput: CPointer<*>?, ppSwapChain: CPointer<*>?): Int = checkHresult(abiIDXGIFactory2_15(ptr, pDevice, hWnd, pDesc, pFullscreenDesc, pRestrictToOutput, ppSwapChain))
    fun CreateSwapChainForHwnd(pDevice: CValuesRef<*>?, hWnd: CValuesRef<*>?, pDesc: CValuesRef<*>?, pFullscreenDesc: CValuesRef<*>?, pRestrictToOutput: CValuesRef<*>?, ppSwapChain: CValuesRef<*>?): Int = memScoped { CreateSwapChainForHwnd(pDevice?.getPointer(this), hWnd?.getPointer(this), pDesc?.getPointer(this), pFullscreenDesc?.getPointer(this), pRestrictToOutput?.getPointer(this), ppSwapChain?.getPointer(this)) }
    fun CreateSwapChainForCoreWindow(pDevice: CPointer<*>?, pWindow: CPointer<*>?, pDesc: CPointer<*>?, pRestrictToOutput: CPointer<*>?, ppSwapChain: CPointer<*>?): Int = checkHresult(abiIDXGIFactory2_16(ptr, pDevice, pWindow, pDesc, pRestrictToOutput, ppSwapChain))
    fun CreateSwapChainForCoreWindow(pDevice: CValuesRef<*>?, pWindow: CValuesRef<*>?, pDesc: CValuesRef<*>?, pRestrictToOutput: CValuesRef<*>?, ppSwapChain: CValuesRef<*>?): Int = memScoped { CreateSwapChainForCoreWindow(pDevice?.getPointer(this), pWindow?.getPointer(this), pDesc?.getPointer(this), pRestrictToOutput?.getPointer(this), ppSwapChain?.getPointer(this)) }
    fun GetSharedResourceAdapterLuid(hResource: CPointer<*>?, pLuid: CPointer<*>?): Int = checkHresult(abiIDXGIFactory2_17(ptr, hResource, pLuid))
    fun GetSharedResourceAdapterLuid(hResource: CValuesRef<*>?, pLuid: CValuesRef<*>?): Int = memScoped { GetSharedResourceAdapterLuid(hResource?.getPointer(this), pLuid?.getPointer(this)) }
    fun RegisterStereoStatusWindow(WindowHandle: CPointer<*>?, wMsg: UInt, pdwCookie: CPointer<*>?): Int = checkHresult(abiIDXGIFactory2_18(ptr, WindowHandle, wMsg, pdwCookie))
    fun RegisterStereoStatusWindow(WindowHandle: CValuesRef<*>?, wMsg: UInt, pdwCookie: CValuesRef<*>?): Int = memScoped { RegisterStereoStatusWindow(WindowHandle?.getPointer(this), wMsg, pdwCookie?.getPointer(this)) }
    fun RegisterStereoStatusEvent(hEvent: CPointer<*>?, pdwCookie: CPointer<*>?): Int = checkHresult(abiIDXGIFactory2_19(ptr, hEvent, pdwCookie))
    fun RegisterStereoStatusEvent(hEvent: CValuesRef<*>?, pdwCookie: CValuesRef<*>?): Int = memScoped { RegisterStereoStatusEvent(hEvent?.getPointer(this), pdwCookie?.getPointer(this)) }
    fun UnregisterStereoStatus(dwCookie: UInt): Unit = abiIDXGIFactory2_20(ptr, dwCookie)
    fun RegisterOcclusionStatusWindow(WindowHandle: CPointer<*>?, wMsg: UInt, pdwCookie: CPointer<*>?): Int = checkHresult(abiIDXGIFactory2_21(ptr, WindowHandle, wMsg, pdwCookie))
    fun RegisterOcclusionStatusWindow(WindowHandle: CValuesRef<*>?, wMsg: UInt, pdwCookie: CValuesRef<*>?): Int = memScoped { RegisterOcclusionStatusWindow(WindowHandle?.getPointer(this), wMsg, pdwCookie?.getPointer(this)) }
    fun RegisterOcclusionStatusEvent(hEvent: CPointer<*>?, pdwCookie: CPointer<*>?): Int = checkHresult(abiIDXGIFactory2_22(ptr, hEvent, pdwCookie))
    fun RegisterOcclusionStatusEvent(hEvent: CValuesRef<*>?, pdwCookie: CValuesRef<*>?): Int = memScoped { RegisterOcclusionStatusEvent(hEvent?.getPointer(this), pdwCookie?.getPointer(this)) }
    fun UnregisterOcclusionStatus(dwCookie: UInt): Unit = abiIDXGIFactory2_23(ptr, dwCookie)
    fun CreateSwapChainForComposition(pDevice: CPointer<*>?, pDesc: CPointer<*>?, pRestrictToOutput: CPointer<*>?, ppSwapChain: CPointer<*>?): Int = checkHresult(abiIDXGIFactory2_24(ptr, pDevice, pDesc, pRestrictToOutput, ppSwapChain))
    fun CreateSwapChainForComposition(pDevice: CValuesRef<*>?, pDesc: CValuesRef<*>?, pRestrictToOutput: CValuesRef<*>?, ppSwapChain: CValuesRef<*>?): Int = memScoped { CreateSwapChainForComposition(pDevice?.getPointer(this), pDesc?.getPointer(this), pRestrictToOutput?.getPointer(this), ppSwapChain?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50c83a1cu, 0xe072u, 0x4c48u, 0x87b03630fa36a6d0uL)
    }
}

interface IDXGIFactory2Impl : IDXGIFactory1Impl {
    fun IsWindowedStereoEnabled(): Int
    fun CreateSwapChainForHwnd(pDevice: COpaquePointer?, hWnd: COpaquePointer?, pDesc: COpaquePointer?, pFullscreenDesc: COpaquePointer?, pRestrictToOutput: COpaquePointer?, ppSwapChain: COpaquePointer?): Int
    fun CreateSwapChainForCoreWindow(pDevice: COpaquePointer?, pWindow: COpaquePointer?, pDesc: COpaquePointer?, pRestrictToOutput: COpaquePointer?, ppSwapChain: COpaquePointer?): Int
    fun GetSharedResourceAdapterLuid(hResource: COpaquePointer?, pLuid: COpaquePointer?): Int
    fun RegisterStereoStatusWindow(WindowHandle: COpaquePointer?, wMsg: UInt, pdwCookie: COpaquePointer?): Int
    fun RegisterStereoStatusEvent(hEvent: COpaquePointer?, pdwCookie: COpaquePointer?): Int
    fun RegisterOcclusionStatusWindow(WindowHandle: COpaquePointer?, wMsg: UInt, pdwCookie: COpaquePointer?): Int
    fun RegisterOcclusionStatusEvent(hEvent: COpaquePointer?, pdwCookie: COpaquePointer?): Int
    fun CreateSwapChainForComposition(pDevice: COpaquePointer?, pDesc: COpaquePointer?, pRestrictToOutput: COpaquePointer?, ppSwapChain: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50c83a1cu, 0xe072u, 0x4c48u, 0x87b03630fa36a6d0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x50c83a1cu, 0xe072u, 0x4c48u, 0x87b03630fa36a6d0uL), guidOf(0x770aae78u, 0xf26fu, 0x4dbau, 0xa829253c83d1b387uL), guidOf(0x7b7166ecu, 0x21c7u, 0x44aeu, 0xb21ac9ae321ae369uL), guidOf(0xaec22fb8u, 0x76f3u, 0x4639u, 0x9be028eb43a67a2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIFactory2Impl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory2Impl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIFactory2Impl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory2Impl).GetParent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory2Impl).EnumAdapters(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDXGIFactory2Impl).MakeWindowAssociation(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIFactory2Impl).GetWindowAssociation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIFactory2Impl).CreateSwapChain(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory2Impl).CreateSoftwareAdapter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory2Impl).EnumAdapters1(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDXGIFactory2Impl).IsCurrent() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDXGIFactory2Impl).IsWindowedStereoEnabled() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IDXGIFactory2Impl).CreateSwapChainForHwnd(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDXGIFactory2Impl).CreateSwapChainForCoreWindow(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory2Impl).GetSharedResourceAdapterLuid(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIFactory2Impl).RegisterStereoStatusWindow(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory2Impl).RegisterStereoStatusEvent(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIFactory2Impl).RegisterOcclusionStatusWindow(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory2Impl).RegisterOcclusionStatusEvent(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDXGIFactory2Impl).CreateSwapChainForComposition(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIDXGIFactory3_25(self: COpaquePointer?): UInt = method(self, 25).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

open class IDXGIFactory3(ptr: COpaquePointer) : IDXGIFactory2(ptr) {
    fun GetCreationFlags(): UInt = abiIDXGIFactory3_25(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x25483823u, 0xcd46u, 0x4c7du, 0x86ca47aa95b837bduL)
    }
}

interface IDXGIFactory3Impl : IDXGIFactory2Impl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x25483823u, 0xcd46u, 0x4c7du, 0x86ca47aa95b837bduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x25483823u, 0xcd46u, 0x4c7du, 0x86ca47aa95b837bduL), guidOf(0x50c83a1cu, 0xe072u, 0x4c48u, 0x87b03630fa36a6d0uL), guidOf(0x770aae78u, 0xf26fu, 0x4dbau, 0xa829253c83d1b387uL), guidOf(0x7b7166ecu, 0x21c7u, 0x44aeu, 0xb21ac9ae321ae369uL), guidOf(0xaec22fb8u, 0x76f3u, 0x4639u, 0x9be028eb43a67a2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIFactory3Impl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory3Impl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIFactory3Impl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory3Impl).GetParent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory3Impl).EnumAdapters(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDXGIFactory3Impl).MakeWindowAssociation(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIFactory3Impl).GetWindowAssociation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIFactory3Impl).CreateSwapChain(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory3Impl).CreateSoftwareAdapter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory3Impl).EnumAdapters1(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDXGIFactory3Impl).IsCurrent() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDXGIFactory3Impl).IsWindowedStereoEnabled() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IDXGIFactory3Impl).CreateSwapChainForHwnd(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDXGIFactory3Impl).CreateSwapChainForCoreWindow(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory3Impl).GetSharedResourceAdapterLuid(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIFactory3Impl).RegisterStereoStatusWindow(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory3Impl).RegisterStereoStatusEvent(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIFactory3Impl).RegisterOcclusionStatusWindow(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory3Impl).RegisterOcclusionStatusEvent(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDXGIFactory3Impl).CreateSwapChainForComposition(a0, a1, a2, a3) } },
                null,
            ))
        }
    }
}

private fun abiIDXGIFactory4_26(self: COpaquePointer?, a0: CValue<platform.windows.LUID>, a1: CPointer<*>?, a2: CPointer<*>?): Int = memScoped { method(self, 26).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<platform.windows.LUID>()), address(a1), address(a2)) }

private fun abiIDXGIFactory4_27(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDXGIFactory4(ptr: COpaquePointer) : IDXGIFactory3(ptr) {
    fun EnumAdapterByLuid(AdapterLuid: CValue<platform.windows.LUID>, riid: CPointer<*>?, ppvAdapter: CPointer<*>?): Int = checkHresult(abiIDXGIFactory4_26(ptr, AdapterLuid, riid, ppvAdapter))
    fun EnumAdapterByLuid(AdapterLuid: CValue<platform.windows.LUID>, riid: CValuesRef<*>?, ppvAdapter: CValuesRef<*>?): Int = memScoped { EnumAdapterByLuid(AdapterLuid, riid?.getPointer(this), ppvAdapter?.getPointer(this)) }
    fun EnumWarpAdapter(riid: CPointer<*>?, ppvAdapter: CPointer<*>?): Int = checkHresult(abiIDXGIFactory4_27(ptr, riid, ppvAdapter))
    fun EnumWarpAdapter(riid: CValuesRef<*>?, ppvAdapter: CValuesRef<*>?): Int = memScoped { EnumWarpAdapter(riid?.getPointer(this), ppvAdapter?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1bc6ea02u, 0xef36u, 0x464fu, 0xbf0c21ca39e5168auL)
    }
}

interface IDXGIFactory4Impl : IDXGIFactory3Impl {
    fun EnumWarpAdapter(riid: COpaquePointer?, ppvAdapter: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1bc6ea02u, 0xef36u, 0x464fu, 0xbf0c21ca39e5168auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1bc6ea02u, 0xef36u, 0x464fu, 0xbf0c21ca39e5168auL), guidOf(0x25483823u, 0xcd46u, 0x4c7du, 0x86ca47aa95b837bduL), guidOf(0x50c83a1cu, 0xe072u, 0x4c48u, 0x87b03630fa36a6d0uL), guidOf(0x770aae78u, 0xf26fu, 0x4dbau, 0xa829253c83d1b387uL), guidOf(0x7b7166ecu, 0x21c7u, 0x44aeu, 0xb21ac9ae321ae369uL), guidOf(0xaec22fb8u, 0x76f3u, 0x4639u, 0x9be028eb43a67a2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIFactory4Impl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory4Impl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIFactory4Impl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory4Impl).GetParent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory4Impl).EnumAdapters(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDXGIFactory4Impl).MakeWindowAssociation(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIFactory4Impl).GetWindowAssociation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIFactory4Impl).CreateSwapChain(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory4Impl).CreateSoftwareAdapter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory4Impl).EnumAdapters1(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDXGIFactory4Impl).IsCurrent() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDXGIFactory4Impl).IsWindowedStereoEnabled() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IDXGIFactory4Impl).CreateSwapChainForHwnd(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDXGIFactory4Impl).CreateSwapChainForCoreWindow(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory4Impl).GetSharedResourceAdapterLuid(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIFactory4Impl).RegisterStereoStatusWindow(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory4Impl).RegisterStereoStatusEvent(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIFactory4Impl).RegisterOcclusionStatusWindow(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory4Impl).RegisterOcclusionStatusEvent(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDXGIFactory4Impl).CreateSwapChainForComposition(a0, a1, a2, a3) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory4Impl).EnumWarpAdapter(a0, a1) } },
            ))
        }
    }
}

private fun abiIDXGIFactory5_28(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: UInt): Int = method(self, 28).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0, address(a1), a2.toInt())

open class IDXGIFactory5(ptr: COpaquePointer) : IDXGIFactory4(ptr) {
    fun CheckFeatureSupport(Feature: Int, pFeatureSupportData: CPointer<*>?, FeatureSupportDataSize: UInt): Int = checkHresult(abiIDXGIFactory5_28(ptr, Feature, pFeatureSupportData, FeatureSupportDataSize))
    fun CheckFeatureSupport(Feature: Int, pFeatureSupportData: CValuesRef<*>?, FeatureSupportDataSize: UInt): Int = memScoped { CheckFeatureSupport(Feature, pFeatureSupportData?.getPointer(this), FeatureSupportDataSize) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7632e1f5u, 0xee65u, 0x4dcau, 0x87fd84cd75f8838duL)
    }
}

interface IDXGIFactory5Impl : IDXGIFactory4Impl {
    fun CheckFeatureSupport(Feature: Int, pFeatureSupportData: COpaquePointer?, FeatureSupportDataSize: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7632e1f5u, 0xee65u, 0x4dcau, 0x87fd84cd75f8838duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7632e1f5u, 0xee65u, 0x4dcau, 0x87fd84cd75f8838duL), guidOf(0x1bc6ea02u, 0xef36u, 0x464fu, 0xbf0c21ca39e5168auL), guidOf(0x25483823u, 0xcd46u, 0x4c7du, 0x86ca47aa95b837bduL), guidOf(0x50c83a1cu, 0xe072u, 0x4c48u, 0x87b03630fa36a6d0uL), guidOf(0x770aae78u, 0xf26fu, 0x4dbau, 0xa829253c83d1b387uL), guidOf(0x7b7166ecu, 0x21c7u, 0x44aeu, 0xb21ac9ae321ae369uL), guidOf(0xaec22fb8u, 0x76f3u, 0x4639u, 0x9be028eb43a67a2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIFactory5Impl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory5Impl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIFactory5Impl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory5Impl).GetParent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory5Impl).EnumAdapters(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDXGIFactory5Impl).MakeWindowAssociation(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIFactory5Impl).GetWindowAssociation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIFactory5Impl).CreateSwapChain(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory5Impl).CreateSoftwareAdapter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory5Impl).EnumAdapters1(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDXGIFactory5Impl).IsCurrent() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDXGIFactory5Impl).IsWindowedStereoEnabled() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IDXGIFactory5Impl).CreateSwapChainForHwnd(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDXGIFactory5Impl).CreateSwapChainForCoreWindow(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory5Impl).GetSharedResourceAdapterLuid(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIFactory5Impl).RegisterStereoStatusWindow(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory5Impl).RegisterStereoStatusEvent(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIFactory5Impl).RegisterOcclusionStatusWindow(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory5Impl).RegisterOcclusionStatusEvent(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDXGIFactory5Impl).CreateSwapChainForComposition(a0, a1, a2, a3) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory5Impl).EnumWarpAdapter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IDXGIFactory5Impl).CheckFeatureSupport(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIDXGIFactory6_29(self: COpaquePointer?, a0: UInt, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2), address(a3))

open class IDXGIFactory6(ptr: COpaquePointer) : IDXGIFactory5(ptr) {
    fun EnumAdapterByGpuPreference(Adapter: UInt, GpuPreference: Int, riid: CPointer<*>?, ppvAdapter: CPointer<*>?): Int = checkHresult(abiIDXGIFactory6_29(ptr, Adapter, GpuPreference, riid, ppvAdapter))
    fun EnumAdapterByGpuPreference(Adapter: UInt, GpuPreference: Int, riid: CValuesRef<*>?, ppvAdapter: CValuesRef<*>?): Int = memScoped { EnumAdapterByGpuPreference(Adapter, GpuPreference, riid?.getPointer(this), ppvAdapter?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc1b6694fu, 0xff09u, 0x44a9u, 0xb03c77900a0a1d17uL)
    }
}

interface IDXGIFactory6Impl : IDXGIFactory5Impl {
    fun EnumAdapterByGpuPreference(Adapter: UInt, GpuPreference: Int, riid: COpaquePointer?, ppvAdapter: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc1b6694fu, 0xff09u, 0x44a9u, 0xb03c77900a0a1d17uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc1b6694fu, 0xff09u, 0x44a9u, 0xb03c77900a0a1d17uL), guidOf(0x7632e1f5u, 0xee65u, 0x4dcau, 0x87fd84cd75f8838duL), guidOf(0x1bc6ea02u, 0xef36u, 0x464fu, 0xbf0c21ca39e5168auL), guidOf(0x25483823u, 0xcd46u, 0x4c7du, 0x86ca47aa95b837bduL), guidOf(0x50c83a1cu, 0xe072u, 0x4c48u, 0x87b03630fa36a6d0uL), guidOf(0x770aae78u, 0xf26fu, 0x4dbau, 0xa829253c83d1b387uL), guidOf(0x7b7166ecu, 0x21c7u, 0x44aeu, 0xb21ac9ae321ae369uL), guidOf(0xaec22fb8u, 0x76f3u, 0x4639u, 0x9be028eb43a67a2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIFactory6Impl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory6Impl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIFactory6Impl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory6Impl).GetParent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory6Impl).EnumAdapters(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDXGIFactory6Impl).MakeWindowAssociation(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIFactory6Impl).GetWindowAssociation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIFactory6Impl).CreateSwapChain(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory6Impl).CreateSoftwareAdapter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory6Impl).EnumAdapters1(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDXGIFactory6Impl).IsCurrent() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDXGIFactory6Impl).IsWindowedStereoEnabled() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IDXGIFactory6Impl).CreateSwapChainForHwnd(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDXGIFactory6Impl).CreateSwapChainForCoreWindow(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory6Impl).GetSharedResourceAdapterLuid(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIFactory6Impl).RegisterStereoStatusWindow(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory6Impl).RegisterStereoStatusEvent(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIFactory6Impl).RegisterOcclusionStatusWindow(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory6Impl).RegisterOcclusionStatusEvent(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDXGIFactory6Impl).CreateSwapChainForComposition(a0, a1, a2, a3) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory6Impl).EnumWarpAdapter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IDXGIFactory6Impl).CheckFeatureSupport(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDXGIFactory6Impl).EnumAdapterByGpuPreference(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIDXGIFactory7_30(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDXGIFactory7_31(self: COpaquePointer?, a0: UInt): Int = method(self, 31).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IDXGIFactory7(ptr: COpaquePointer) : IDXGIFactory6(ptr) {
    fun RegisterAdaptersChangedEvent(hEvent: CPointer<*>?, pdwCookie: CPointer<*>?): Int = checkHresult(abiIDXGIFactory7_30(ptr, hEvent, pdwCookie))
    fun RegisterAdaptersChangedEvent(hEvent: CValuesRef<*>?, pdwCookie: CValuesRef<*>?): Int = memScoped { RegisterAdaptersChangedEvent(hEvent?.getPointer(this), pdwCookie?.getPointer(this)) }
    fun UnregisterAdaptersChangedEvent(dwCookie: UInt): Int = checkHresult(abiIDXGIFactory7_31(ptr, dwCookie))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa4966eedu, 0x76dbu, 0x44dau, 0x84c1ee9a7afb20a8uL)
    }
}

interface IDXGIFactory7Impl : IDXGIFactory6Impl {
    fun RegisterAdaptersChangedEvent(hEvent: COpaquePointer?, pdwCookie: COpaquePointer?): Int
    fun UnregisterAdaptersChangedEvent(dwCookie: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa4966eedu, 0x76dbu, 0x44dau, 0x84c1ee9a7afb20a8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa4966eedu, 0x76dbu, 0x44dau, 0x84c1ee9a7afb20a8uL), guidOf(0xc1b6694fu, 0xff09u, 0x44a9u, 0xb03c77900a0a1d17uL), guidOf(0x7632e1f5u, 0xee65u, 0x4dcau, 0x87fd84cd75f8838duL), guidOf(0x1bc6ea02u, 0xef36u, 0x464fu, 0xbf0c21ca39e5168auL), guidOf(0x25483823u, 0xcd46u, 0x4c7du, 0x86ca47aa95b837bduL), guidOf(0x50c83a1cu, 0xe072u, 0x4c48u, 0x87b03630fa36a6d0uL), guidOf(0x770aae78u, 0xf26fu, 0x4dbau, 0xa829253c83d1b387uL), guidOf(0x7b7166ecu, 0x21c7u, 0x44aeu, 0xb21ac9ae321ae369uL), guidOf(0xaec22fb8u, 0x76f3u, 0x4639u, 0x9be028eb43a67a2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIFactory7Impl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory7Impl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIFactory7Impl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory7Impl).GetParent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory7Impl).EnumAdapters(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDXGIFactory7Impl).MakeWindowAssociation(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIFactory7Impl).GetWindowAssociation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIFactory7Impl).CreateSwapChain(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory7Impl).CreateSoftwareAdapter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory7Impl).EnumAdapters1(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDXGIFactory7Impl).IsCurrent() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDXGIFactory7Impl).IsWindowedStereoEnabled() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IDXGIFactory7Impl).CreateSwapChainForHwnd(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDXGIFactory7Impl).CreateSwapChainForCoreWindow(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory7Impl).GetSharedResourceAdapterLuid(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIFactory7Impl).RegisterStereoStatusWindow(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory7Impl).RegisterStereoStatusEvent(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIFactory7Impl).RegisterOcclusionStatusWindow(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory7Impl).RegisterOcclusionStatusEvent(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDXGIFactory7Impl).CreateSwapChainForComposition(a0, a1, a2, a3) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory7Impl).EnumWarpAdapter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IDXGIFactory7Impl).CheckFeatureSupport(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDXGIFactory7Impl).EnumAdapterByGpuPreference(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory7Impl).RegisterAdaptersChangedEvent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDXGIFactory7Impl).UnregisterAdaptersChangedEvent(a0) } },
            ))
        }
    }
}

private fun abiIDXGIFactory8_32(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiIDXGIFactory8_33(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIDXGIFactory8_34(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IDXGIFactory8(ptr: COpaquePointer) : IDXGIFactory7(ptr) {
    fun CreateSwapChainForHwnd1(pDevice: CPointer<*>?, hWnd: CPointer<*>?, pDesc: CPointer<*>?, pFullscreenDesc: CPointer<*>?, pRestrictToOutput: CPointer<*>?, ppSwapChain: CPointer<*>?): Int = checkHresult(abiIDXGIFactory8_32(ptr, pDevice, hWnd, pDesc, pFullscreenDesc, pRestrictToOutput, ppSwapChain))
    fun CreateSwapChainForHwnd1(pDevice: CValuesRef<*>?, hWnd: CValuesRef<*>?, pDesc: CValuesRef<*>?, pFullscreenDesc: CValuesRef<*>?, pRestrictToOutput: CValuesRef<*>?, ppSwapChain: CValuesRef<*>?): Int = memScoped { CreateSwapChainForHwnd1(pDevice?.getPointer(this), hWnd?.getPointer(this), pDesc?.getPointer(this), pFullscreenDesc?.getPointer(this), pRestrictToOutput?.getPointer(this), ppSwapChain?.getPointer(this)) }
    fun CreateSwapChainForCoreWindow1(pDevice: CPointer<*>?, pWindow: CPointer<*>?, pDesc: CPointer<*>?, pRestrictToOutput: CPointer<*>?, ppSwapChain: CPointer<*>?): Int = checkHresult(abiIDXGIFactory8_33(ptr, pDevice, pWindow, pDesc, pRestrictToOutput, ppSwapChain))
    fun CreateSwapChainForCoreWindow1(pDevice: CValuesRef<*>?, pWindow: CValuesRef<*>?, pDesc: CValuesRef<*>?, pRestrictToOutput: CValuesRef<*>?, ppSwapChain: CValuesRef<*>?): Int = memScoped { CreateSwapChainForCoreWindow1(pDevice?.getPointer(this), pWindow?.getPointer(this), pDesc?.getPointer(this), pRestrictToOutput?.getPointer(this), ppSwapChain?.getPointer(this)) }
    fun CreateSwapChainForComposition1(pDevice: CPointer<*>?, pDesc: CPointer<*>?, pRestrictToOutput: CPointer<*>?, ppSwapChain: CPointer<*>?): Int = checkHresult(abiIDXGIFactory8_34(ptr, pDevice, pDesc, pRestrictToOutput, ppSwapChain))
    fun CreateSwapChainForComposition1(pDevice: CValuesRef<*>?, pDesc: CValuesRef<*>?, pRestrictToOutput: CValuesRef<*>?, ppSwapChain: CValuesRef<*>?): Int = memScoped { CreateSwapChainForComposition1(pDevice?.getPointer(this), pDesc?.getPointer(this), pRestrictToOutput?.getPointer(this), ppSwapChain?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x693c45c1u, 0x39a7u, 0x4c1fu, 0xbdd3d9a3229b8321uL)
    }
}

interface IDXGIFactory8Impl : IDXGIFactory7Impl {
    fun CreateSwapChainForHwnd1(pDevice: COpaquePointer?, hWnd: COpaquePointer?, pDesc: COpaquePointer?, pFullscreenDesc: COpaquePointer?, pRestrictToOutput: COpaquePointer?, ppSwapChain: COpaquePointer?): Int
    fun CreateSwapChainForCoreWindow1(pDevice: COpaquePointer?, pWindow: COpaquePointer?, pDesc: COpaquePointer?, pRestrictToOutput: COpaquePointer?, ppSwapChain: COpaquePointer?): Int
    fun CreateSwapChainForComposition1(pDevice: COpaquePointer?, pDesc: COpaquePointer?, pRestrictToOutput: COpaquePointer?, ppSwapChain: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x693c45c1u, 0x39a7u, 0x4c1fu, 0xbdd3d9a3229b8321uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x693c45c1u, 0x39a7u, 0x4c1fu, 0xbdd3d9a3229b8321uL), guidOf(0xa4966eedu, 0x76dbu, 0x44dau, 0x84c1ee9a7afb20a8uL), guidOf(0xc1b6694fu, 0xff09u, 0x44a9u, 0xb03c77900a0a1d17uL), guidOf(0x7632e1f5u, 0xee65u, 0x4dcau, 0x87fd84cd75f8838duL), guidOf(0x1bc6ea02u, 0xef36u, 0x464fu, 0xbf0c21ca39e5168auL), guidOf(0x25483823u, 0xcd46u, 0x4c7du, 0x86ca47aa95b837bduL), guidOf(0x50c83a1cu, 0xe072u, 0x4c48u, 0x87b03630fa36a6d0uL), guidOf(0x770aae78u, 0xf26fu, 0x4dbau, 0xa829253c83d1b387uL), guidOf(0x7b7166ecu, 0x21c7u, 0x44aeu, 0xb21ac9ae321ae369uL), guidOf(0xaec22fb8u, 0x76f3u, 0x4639u, 0x9be028eb43a67a2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIFactory8Impl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory8Impl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIFactory8Impl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory8Impl).GetParent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory8Impl).EnumAdapters(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDXGIFactory8Impl).MakeWindowAssociation(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIFactory8Impl).GetWindowAssociation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIFactory8Impl).CreateSwapChain(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory8Impl).CreateSoftwareAdapter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory8Impl).EnumAdapters1(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDXGIFactory8Impl).IsCurrent() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDXGIFactory8Impl).IsWindowedStereoEnabled() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IDXGIFactory8Impl).CreateSwapChainForHwnd(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDXGIFactory8Impl).CreateSwapChainForCoreWindow(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory8Impl).GetSharedResourceAdapterLuid(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIFactory8Impl).RegisterStereoStatusWindow(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory8Impl).RegisterStereoStatusEvent(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIFactory8Impl).RegisterOcclusionStatusWindow(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory8Impl).RegisterOcclusionStatusEvent(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDXGIFactory8Impl).CreateSwapChainForComposition(a0, a1, a2, a3) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory8Impl).EnumWarpAdapter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IDXGIFactory8Impl).CheckFeatureSupport(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDXGIFactory8Impl).EnumAdapterByGpuPreference(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIFactory8Impl).RegisterAdaptersChangedEvent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDXGIFactory8Impl).UnregisterAdaptersChangedEvent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IDXGIFactory8Impl).CreateSwapChainForHwnd1(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDXGIFactory8Impl).CreateSwapChainForCoreWindow1(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDXGIFactory8Impl).CreateSwapChainForComposition1(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIDXGIFactoryMedia_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIDXGIFactoryMedia_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5))

open class IDXGIFactoryMedia(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateSwapChainForCompositionSurfaceHandle(pDevice: CPointer<*>?, hSurface: CPointer<*>?, pDesc: CPointer<*>?, pRestrictToOutput: CPointer<*>?, ppSwapChain: CPointer<*>?): Int = checkHresult(abiIDXGIFactoryMedia_3(ptr, pDevice, hSurface, pDesc, pRestrictToOutput, ppSwapChain))
    fun CreateSwapChainForCompositionSurfaceHandle(pDevice: CValuesRef<*>?, hSurface: CValuesRef<*>?, pDesc: CValuesRef<*>?, pRestrictToOutput: CValuesRef<*>?, ppSwapChain: CValuesRef<*>?): Int = memScoped { CreateSwapChainForCompositionSurfaceHandle(pDevice?.getPointer(this), hSurface?.getPointer(this), pDesc?.getPointer(this), pRestrictToOutput?.getPointer(this), ppSwapChain?.getPointer(this)) }
    fun CreateDecodeSwapChainForCompositionSurfaceHandle(pDevice: CPointer<*>?, hSurface: CPointer<*>?, pDesc: CPointer<*>?, pYuvDecodeBuffers: CPointer<*>?, pRestrictToOutput: CPointer<*>?, ppSwapChain: CPointer<*>?): Int = checkHresult(abiIDXGIFactoryMedia_4(ptr, pDevice, hSurface, pDesc, pYuvDecodeBuffers, pRestrictToOutput, ppSwapChain))
    fun CreateDecodeSwapChainForCompositionSurfaceHandle(pDevice: CValuesRef<*>?, hSurface: CValuesRef<*>?, pDesc: CValuesRef<*>?, pYuvDecodeBuffers: CValuesRef<*>?, pRestrictToOutput: CValuesRef<*>?, ppSwapChain: CValuesRef<*>?): Int = memScoped { CreateDecodeSwapChainForCompositionSurfaceHandle(pDevice?.getPointer(this), hSurface?.getPointer(this), pDesc?.getPointer(this), pYuvDecodeBuffers?.getPointer(this), pRestrictToOutput?.getPointer(this), ppSwapChain?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x41e7d1f2u, 0xa591u, 0x4f7bu, 0xa2e5fa9c843e1c12uL)
    }
}

interface IDXGIFactoryMediaImpl {
    fun CreateSwapChainForCompositionSurfaceHandle(pDevice: COpaquePointer?, hSurface: COpaquePointer?, pDesc: COpaquePointer?, pRestrictToOutput: COpaquePointer?, ppSwapChain: COpaquePointer?): Int
    fun CreateDecodeSwapChainForCompositionSurfaceHandle(pDevice: COpaquePointer?, hSurface: COpaquePointer?, pDesc: COpaquePointer?, pYuvDecodeBuffers: COpaquePointer?, pRestrictToOutput: COpaquePointer?, ppSwapChain: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x41e7d1f2u, 0xa591u, 0x4f7bu, 0xa2e5fa9c843e1c12uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x41e7d1f2u, 0xa591u, 0x4f7bu, 0xa2e5fa9c843e1c12uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDXGIFactoryMediaImpl).CreateSwapChainForCompositionSurfaceHandle(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IDXGIFactoryMediaImpl).CreateDecodeSwapChainForCompositionSurfaceHandle(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiIDXGIFactoryMedia2_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

open class IDXGIFactoryMedia2(ptr: COpaquePointer) : IDXGIFactoryMedia(ptr) {
    fun CreateSwapChainForCompositionSurfaceHandle1(pDevice: CPointer<*>?, hSurface: CPointer<*>?, pDesc: CPointer<*>?, pRestrictToOutput: CPointer<*>?, ppSwapChain: CPointer<*>?): Int = checkHresult(abiIDXGIFactoryMedia2_5(ptr, pDevice, hSurface, pDesc, pRestrictToOutput, ppSwapChain))
    fun CreateSwapChainForCompositionSurfaceHandle1(pDevice: CValuesRef<*>?, hSurface: CValuesRef<*>?, pDesc: CValuesRef<*>?, pRestrictToOutput: CValuesRef<*>?, ppSwapChain: CValuesRef<*>?): Int = memScoped { CreateSwapChainForCompositionSurfaceHandle1(pDevice?.getPointer(this), hSurface?.getPointer(this), pDesc?.getPointer(this), pRestrictToOutput?.getPointer(this), ppSwapChain?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98ec0b90u, 0x2b18u, 0x42a6u, 0x9fcf43b46f654022uL)
    }
}

interface IDXGIFactoryMedia2Impl : IDXGIFactoryMediaImpl {
    fun CreateSwapChainForCompositionSurfaceHandle1(pDevice: COpaquePointer?, hSurface: COpaquePointer?, pDesc: COpaquePointer?, pRestrictToOutput: COpaquePointer?, ppSwapChain: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98ec0b90u, 0x2b18u, 0x42a6u, 0x9fcf43b46f654022uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x98ec0b90u, 0x2b18u, 0x42a6u, 0x9fcf43b46f654022uL), guidOf(0x41e7d1f2u, 0xa591u, 0x4f7bu, 0xa2e5fa9c843e1c12uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDXGIFactoryMedia2Impl).CreateSwapChainForCompositionSurfaceHandle(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IDXGIFactoryMedia2Impl).CreateDecodeSwapChainForCompositionSurfaceHandle(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDXGIFactoryMedia2Impl).CreateSwapChainForCompositionSurfaceHandle1(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIDXGIInfoQueue_3(self: COpaquePointer?, a0: CValue<GUID>, a1: ULong): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1.toLong()) }

private fun abiIDXGIInfoQueue_4(self: COpaquePointer?, a0: CValue<GUID>): Unit = memScoped { method(self, 4).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

private fun abiIDXGIInfoQueue_5(self: COpaquePointer?, a0: CValue<GUID>, a1: ULong, a2: CPointer<*>?, a3: CPointer<*>?): Int = memScoped { method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1.toLong(), address(a2), address(a3)) }

private fun abiIDXGIInfoQueue_6(self: COpaquePointer?, a0: CValue<GUID>): ULong = memScoped { method(self, 6).toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())).toULong() }

private fun abiIDXGIInfoQueue_7(self: COpaquePointer?, a0: CValue<GUID>): ULong = memScoped { method(self, 7).toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())).toULong() }

private fun abiIDXGIInfoQueue_8(self: COpaquePointer?, a0: CValue<GUID>): ULong = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())).toULong() }

private fun abiIDXGIInfoQueue_9(self: COpaquePointer?, a0: CValue<GUID>): ULong = memScoped { method(self, 9).toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())).toULong() }

private fun abiIDXGIInfoQueue_10(self: COpaquePointer?, a0: CValue<GUID>): ULong = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())).toULong() }

private fun abiIDXGIInfoQueue_11(self: COpaquePointer?, a0: CValue<GUID>): ULong = memScoped { method(self, 11).toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())).toULong() }

private fun abiIDXGIInfoQueue_12(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?): Int = memScoped { method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1)) }

private fun abiIDXGIInfoQueue_13(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?, a2: CPointer<*>?): Int = memScoped { method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1), address(a2)) }

private fun abiIDXGIInfoQueue_14(self: COpaquePointer?, a0: CValue<GUID>): Unit = memScoped { method(self, 14).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

private fun abiIDXGIInfoQueue_15(self: COpaquePointer?, a0: CValue<GUID>): Int = memScoped { method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

private fun abiIDXGIInfoQueue_16(self: COpaquePointer?, a0: CValue<GUID>): Int = memScoped { method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

private fun abiIDXGIInfoQueue_17(self: COpaquePointer?, a0: CValue<GUID>): Int = memScoped { method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

private fun abiIDXGIInfoQueue_18(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?): Int = memScoped { method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1)) }

private fun abiIDXGIInfoQueue_19(self: COpaquePointer?, a0: CValue<GUID>): Unit = memScoped { method(self, 19).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

private fun abiIDXGIInfoQueue_20(self: COpaquePointer?, a0: CValue<GUID>): UInt = memScoped { method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())).toUInt() }

private fun abiIDXGIInfoQueue_21(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?): Int = memScoped { method(self, 21).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1)) }

private fun abiIDXGIInfoQueue_22(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?, a2: CPointer<*>?): Int = memScoped { method(self, 22).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1), address(a2)) }

private fun abiIDXGIInfoQueue_23(self: COpaquePointer?, a0: CValue<GUID>): Unit = memScoped { method(self, 23).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

private fun abiIDXGIInfoQueue_24(self: COpaquePointer?, a0: CValue<GUID>): Int = memScoped { method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

private fun abiIDXGIInfoQueue_25(self: COpaquePointer?, a0: CValue<GUID>): Int = memScoped { method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

private fun abiIDXGIInfoQueue_26(self: COpaquePointer?, a0: CValue<GUID>): Int = memScoped { method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

private fun abiIDXGIInfoQueue_27(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?): Int = memScoped { method(self, 27).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1)) }

private fun abiIDXGIInfoQueue_28(self: COpaquePointer?, a0: CValue<GUID>): Unit = memScoped { method(self, 28).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

private fun abiIDXGIInfoQueue_29(self: COpaquePointer?, a0: CValue<GUID>): UInt = memScoped { method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())).toUInt() }

private fun abiIDXGIInfoQueue_30(self: COpaquePointer?, a0: CValue<GUID>, a1: Int, a2: Int, a3: Int, a4: CPointer<*>?): Int = memScoped { method(self, 30).toCPointer<CFunction<(Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1, a2, a3, address(a4)) }

private fun abiIDXGIInfoQueue_31(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIDXGIInfoQueue_32(self: COpaquePointer?, a0: CValue<GUID>, a1: Int, a2: Int): Int = memScoped { method(self, 32).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1, a2) }

private fun abiIDXGIInfoQueue_33(self: COpaquePointer?, a0: CValue<GUID>, a1: Int, a2: Int): Int = memScoped { method(self, 33).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1, a2) }

private fun abiIDXGIInfoQueue_34(self: COpaquePointer?, a0: CValue<GUID>, a1: Int, a2: Int): Int = memScoped { method(self, 34).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1, a2) }

private fun abiIDXGIInfoQueue_35(self: COpaquePointer?, a0: CValue<GUID>, a1: Int): Int = memScoped { method(self, 35).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1) }

private fun abiIDXGIInfoQueue_36(self: COpaquePointer?, a0: CValue<GUID>, a1: Int): Int = memScoped { method(self, 36).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1) }

private fun abiIDXGIInfoQueue_37(self: COpaquePointer?, a0: CValue<GUID>, a1: Int): Int = memScoped { method(self, 37).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1) }

private fun abiIDXGIInfoQueue_38(self: COpaquePointer?, a0: CValue<GUID>, a1: Int): Unit = memScoped { method(self, 38).toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1) }

private fun abiIDXGIInfoQueue_39(self: COpaquePointer?, a0: CValue<GUID>): Int = memScoped { method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

open class IDXGIInfoQueue(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetMessageCountLimit(Producer: CValue<GUID>, MessageCountLimit: ULong): Int = checkHresult(abiIDXGIInfoQueue_3(ptr, Producer, MessageCountLimit))
    fun ClearStoredMessages(Producer: CValue<GUID>): Unit = abiIDXGIInfoQueue_4(ptr, Producer)
    fun GetMessage(Producer: CValue<GUID>, MessageIndex: ULong, pMessage: CPointer<*>?, pMessageByteLength: CPointer<*>?): Int = checkHresult(abiIDXGIInfoQueue_5(ptr, Producer, MessageIndex, pMessage, pMessageByteLength))
    fun GetMessage(Producer: CValue<GUID>, MessageIndex: ULong, pMessage: CValuesRef<*>?, pMessageByteLength: CValuesRef<*>?): Int = memScoped { GetMessage(Producer, MessageIndex, pMessage?.getPointer(this), pMessageByteLength?.getPointer(this)) }
    fun GetNumStoredMessagesAllowedByRetrievalFilters(Producer: CValue<GUID>): ULong = abiIDXGIInfoQueue_6(ptr, Producer)
    fun GetNumStoredMessages(Producer: CValue<GUID>): ULong = abiIDXGIInfoQueue_7(ptr, Producer)
    fun GetNumMessagesDiscardedByMessageCountLimit(Producer: CValue<GUID>): ULong = abiIDXGIInfoQueue_8(ptr, Producer)
    fun GetMessageCountLimit(Producer: CValue<GUID>): ULong = abiIDXGIInfoQueue_9(ptr, Producer)
    fun GetNumMessagesAllowedByStorageFilter(Producer: CValue<GUID>): ULong = abiIDXGIInfoQueue_10(ptr, Producer)
    fun GetNumMessagesDeniedByStorageFilter(Producer: CValue<GUID>): ULong = abiIDXGIInfoQueue_11(ptr, Producer)
    fun AddStorageFilterEntries(Producer: CValue<GUID>, pFilter: CPointer<*>?): Int = checkHresult(abiIDXGIInfoQueue_12(ptr, Producer, pFilter))
    fun AddStorageFilterEntries(Producer: CValue<GUID>, pFilter: CValuesRef<*>?): Int = memScoped { AddStorageFilterEntries(Producer, pFilter?.getPointer(this)) }
    fun GetStorageFilter(Producer: CValue<GUID>, pFilter: CPointer<*>?, pFilterByteLength: CPointer<*>?): Int = checkHresult(abiIDXGIInfoQueue_13(ptr, Producer, pFilter, pFilterByteLength))
    fun GetStorageFilter(Producer: CValue<GUID>, pFilter: CValuesRef<*>?, pFilterByteLength: CValuesRef<*>?): Int = memScoped { GetStorageFilter(Producer, pFilter?.getPointer(this), pFilterByteLength?.getPointer(this)) }
    fun ClearStorageFilter(Producer: CValue<GUID>): Unit = abiIDXGIInfoQueue_14(ptr, Producer)
    fun PushEmptyStorageFilter(Producer: CValue<GUID>): Int = checkHresult(abiIDXGIInfoQueue_15(ptr, Producer))
    fun PushDenyAllStorageFilter(Producer: CValue<GUID>): Int = checkHresult(abiIDXGIInfoQueue_16(ptr, Producer))
    fun PushCopyOfStorageFilter(Producer: CValue<GUID>): Int = checkHresult(abiIDXGIInfoQueue_17(ptr, Producer))
    fun PushStorageFilter(Producer: CValue<GUID>, pFilter: CPointer<*>?): Int = checkHresult(abiIDXGIInfoQueue_18(ptr, Producer, pFilter))
    fun PushStorageFilter(Producer: CValue<GUID>, pFilter: CValuesRef<*>?): Int = memScoped { PushStorageFilter(Producer, pFilter?.getPointer(this)) }
    fun PopStorageFilter(Producer: CValue<GUID>): Unit = abiIDXGIInfoQueue_19(ptr, Producer)
    fun GetStorageFilterStackSize(Producer: CValue<GUID>): UInt = abiIDXGIInfoQueue_20(ptr, Producer)
    fun AddRetrievalFilterEntries(Producer: CValue<GUID>, pFilter: CPointer<*>?): Int = checkHresult(abiIDXGIInfoQueue_21(ptr, Producer, pFilter))
    fun AddRetrievalFilterEntries(Producer: CValue<GUID>, pFilter: CValuesRef<*>?): Int = memScoped { AddRetrievalFilterEntries(Producer, pFilter?.getPointer(this)) }
    fun GetRetrievalFilter(Producer: CValue<GUID>, pFilter: CPointer<*>?, pFilterByteLength: CPointer<*>?): Int = checkHresult(abiIDXGIInfoQueue_22(ptr, Producer, pFilter, pFilterByteLength))
    fun GetRetrievalFilter(Producer: CValue<GUID>, pFilter: CValuesRef<*>?, pFilterByteLength: CValuesRef<*>?): Int = memScoped { GetRetrievalFilter(Producer, pFilter?.getPointer(this), pFilterByteLength?.getPointer(this)) }
    fun ClearRetrievalFilter(Producer: CValue<GUID>): Unit = abiIDXGIInfoQueue_23(ptr, Producer)
    fun PushEmptyRetrievalFilter(Producer: CValue<GUID>): Int = checkHresult(abiIDXGIInfoQueue_24(ptr, Producer))
    fun PushDenyAllRetrievalFilter(Producer: CValue<GUID>): Int = checkHresult(abiIDXGIInfoQueue_25(ptr, Producer))
    fun PushCopyOfRetrievalFilter(Producer: CValue<GUID>): Int = checkHresult(abiIDXGIInfoQueue_26(ptr, Producer))
    fun PushRetrievalFilter(Producer: CValue<GUID>, pFilter: CPointer<*>?): Int = checkHresult(abiIDXGIInfoQueue_27(ptr, Producer, pFilter))
    fun PushRetrievalFilter(Producer: CValue<GUID>, pFilter: CValuesRef<*>?): Int = memScoped { PushRetrievalFilter(Producer, pFilter?.getPointer(this)) }
    fun PopRetrievalFilter(Producer: CValue<GUID>): Unit = abiIDXGIInfoQueue_28(ptr, Producer)
    fun GetRetrievalFilterStackSize(Producer: CValue<GUID>): UInt = abiIDXGIInfoQueue_29(ptr, Producer)
    fun AddMessage(Producer: CValue<GUID>, Category: Int, Severity: Int, ID: Int, pDescription: CPointer<*>?): Int = checkHresult(abiIDXGIInfoQueue_30(ptr, Producer, Category, Severity, ID, pDescription))
    fun AddMessage(Producer: CValue<GUID>, Category: Int, Severity: Int, ID: Int, pDescription: CValuesRef<*>?): Int = memScoped { AddMessage(Producer, Category, Severity, ID, pDescription?.getPointer(this)) }
    fun AddApplicationMessage(Severity: Int, pDescription: CPointer<*>?): Int = checkHresult(abiIDXGIInfoQueue_31(ptr, Severity, pDescription))
    fun AddApplicationMessage(Severity: Int, pDescription: CValuesRef<*>?): Int = memScoped { AddApplicationMessage(Severity, pDescription?.getPointer(this)) }
    fun SetBreakOnCategory(Producer: CValue<GUID>, Category: Int, bEnable: Int): Int = checkHresult(abiIDXGIInfoQueue_32(ptr, Producer, Category, bEnable))
    fun SetBreakOnSeverity(Producer: CValue<GUID>, Severity: Int, bEnable: Int): Int = checkHresult(abiIDXGIInfoQueue_33(ptr, Producer, Severity, bEnable))
    fun SetBreakOnID(Producer: CValue<GUID>, ID: Int, bEnable: Int): Int = checkHresult(abiIDXGIInfoQueue_34(ptr, Producer, ID, bEnable))
    fun GetBreakOnCategory(Producer: CValue<GUID>, Category: Int): Int = abiIDXGIInfoQueue_35(ptr, Producer, Category)
    fun GetBreakOnSeverity(Producer: CValue<GUID>, Severity: Int): Int = abiIDXGIInfoQueue_36(ptr, Producer, Severity)
    fun GetBreakOnID(Producer: CValue<GUID>, ID: Int): Int = abiIDXGIInfoQueue_37(ptr, Producer, ID)
    fun SetMuteDebugOutput(Producer: CValue<GUID>, bMute: Int): Unit = abiIDXGIInfoQueue_38(ptr, Producer, bMute)
    fun GetMuteDebugOutput(Producer: CValue<GUID>): Int = abiIDXGIInfoQueue_39(ptr, Producer)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd67441c7u, 0x672au, 0x476fu, 0x9e82cd55b44949ceuL)
    }
}

interface IDXGIInfoQueueImpl {
    fun AddApplicationMessage(Severity: Int, pDescription: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd67441c7u, 0x672au, 0x476fu, 0x9e82cd55b44949ceuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd67441c7u, 0x672au, 0x476fu, 0x9e82cd55b44949ceuL)), listOf(
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDXGIInfoQueueImpl).AddApplicationMessage(a0, a1) } },
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiIDXGIKeyedMutex_8(self: COpaquePointer?, a0: ULong, a1: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), a0.toLong(), a1.toInt())

private fun abiIDXGIKeyedMutex_9(self: COpaquePointer?, a0: ULong): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

open class IDXGIKeyedMutex(ptr: COpaquePointer) : IDXGIDeviceSubObject(ptr) {
    fun AcquireSync(Key: ULong, dwMilliseconds: UInt): Int = checkHresult(abiIDXGIKeyedMutex_8(ptr, Key, dwMilliseconds))
    fun ReleaseSync(Key: ULong): Int = checkHresult(abiIDXGIKeyedMutex_9(ptr, Key))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9d8e1289u, 0xd7b3u, 0x465fu, 0x8126250e349af85duL)
    }
}

interface IDXGIKeyedMutexImpl : IDXGIDeviceSubObjectImpl {
    fun AcquireSync(Key: ULong, dwMilliseconds: UInt): Int
    fun ReleaseSync(Key: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9d8e1289u, 0xd7b3u, 0x465fu, 0x8126250e349af85duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9d8e1289u, 0xd7b3u, 0x465fu, 0x8126250e349af85duL), guidOf(0x3d3e0379u, 0xf9deu, 0x4d58u, 0xbb6c18d62992f1a6uL), guidOf(0xaec22fb8u, 0x76f3u, 0x4639u, 0x9be028eb43a67a2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIKeyedMutexImpl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIKeyedMutexImpl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIKeyedMutexImpl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIKeyedMutexImpl).GetParent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIKeyedMutexImpl).GetDevice(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt -> implemented(self) { (it as IDXGIKeyedMutexImpl).AcquireSync(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IDXGIKeyedMutexImpl).ReleaseSync(a0) } },
            ))
        }
    }
}

private fun abiIDXGIObject_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIDXGIObject_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDXGIObject_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDXGIObject_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDXGIObject(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetPrivateData(Name: CPointer<*>?, DataSize: UInt, pData: CPointer<*>?): Int = checkHresult(abiIDXGIObject_3(ptr, Name, DataSize, pData))
    fun SetPrivateData(Name: CValuesRef<*>?, DataSize: UInt, pData: CValuesRef<*>?): Int = memScoped { SetPrivateData(Name?.getPointer(this), DataSize, pData?.getPointer(this)) }
    fun SetPrivateDataInterface(Name: CPointer<*>?, pUnknown: CPointer<*>?): Int = checkHresult(abiIDXGIObject_4(ptr, Name, pUnknown))
    fun SetPrivateDataInterface(Name: CValuesRef<*>?, pUnknown: CValuesRef<*>?): Int = memScoped { SetPrivateDataInterface(Name?.getPointer(this), pUnknown?.getPointer(this)) }
    fun GetPrivateData(Name: CPointer<*>?, pDataSize: CPointer<*>?, pData: CPointer<*>?): Int = checkHresult(abiIDXGIObject_5(ptr, Name, pDataSize, pData))
    fun GetPrivateData(Name: CValuesRef<*>?, pDataSize: CValuesRef<*>?, pData: CValuesRef<*>?): Int = memScoped { GetPrivateData(Name?.getPointer(this), pDataSize?.getPointer(this), pData?.getPointer(this)) }
    fun GetParent(riid: CPointer<*>?, ppParent: CPointer<*>?): Int = checkHresult(abiIDXGIObject_6(ptr, riid, ppParent))
    fun GetParent(riid: CValuesRef<*>?, ppParent: CValuesRef<*>?): Int = memScoped { GetParent(riid?.getPointer(this), ppParent?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaec22fb8u, 0x76f3u, 0x4639u, 0x9be028eb43a67a2euL)
    }
}

interface IDXGIObjectImpl {
    fun SetPrivateData(Name: COpaquePointer?, DataSize: UInt, pData: COpaquePointer?): Int
    fun SetPrivateDataInterface(Name: COpaquePointer?, pUnknown: COpaquePointer?): Int
    fun GetPrivateData(Name: COpaquePointer?, pDataSize: COpaquePointer?, pData: COpaquePointer?): Int
    fun GetParent(riid: COpaquePointer?, ppParent: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaec22fb8u, 0x76f3u, 0x4639u, 0x9be028eb43a67a2euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaec22fb8u, 0x76f3u, 0x4639u, 0x9be028eb43a67a2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIObjectImpl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIObjectImpl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIObjectImpl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIObjectImpl).GetParent(a0, a1) } },
            ))
        }
    }
}

private fun abiIDXGIOutput_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDXGIOutput_8(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2), address(a3))

private fun abiIDXGIOutput_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDXGIOutput_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDXGIOutput_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIDXGIOutput_12(self: COpaquePointer?): Unit = method(self, 12).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiIDXGIOutput_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDXGIOutput_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDXGIOutput_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDXGIOutput_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDXGIOutput_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDXGIOutput_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDXGIOutput(ptr: COpaquePointer) : IDXGIObject(ptr) {
    fun GetDesc(pDesc: CPointer<*>?): Int = checkHresult(abiIDXGIOutput_7(ptr, pDesc))
    fun GetDesc(pDesc: CValuesRef<*>?): Int = memScoped { GetDesc(pDesc?.getPointer(this)) }
    fun GetDisplayModeList(EnumFormat: Int, Flags: UInt, pNumModes: CPointer<*>?, pDesc: CPointer<*>?): Int = checkHresult(abiIDXGIOutput_8(ptr, EnumFormat, Flags, pNumModes, pDesc))
    fun GetDisplayModeList(EnumFormat: Int, Flags: UInt, pNumModes: CValuesRef<*>?, pDesc: CValuesRef<*>?): Int = memScoped { GetDisplayModeList(EnumFormat, Flags, pNumModes?.getPointer(this), pDesc?.getPointer(this)) }
    fun FindClosestMatchingMode(pModeToMatch: CPointer<*>?, pClosestMatch: CPointer<*>?, pConcernedDevice: CPointer<*>?): Int = checkHresult(abiIDXGIOutput_9(ptr, pModeToMatch, pClosestMatch, pConcernedDevice))
    fun FindClosestMatchingMode(pModeToMatch: CValuesRef<*>?, pClosestMatch: CValuesRef<*>?, pConcernedDevice: CValuesRef<*>?): Int = memScoped { FindClosestMatchingMode(pModeToMatch?.getPointer(this), pClosestMatch?.getPointer(this), pConcernedDevice?.getPointer(this)) }
    fun WaitForVBlank(): Int = checkHresult(abiIDXGIOutput_10(ptr))
    fun TakeOwnership(pDevice: CPointer<*>?, Exclusive: Int): Int = checkHresult(abiIDXGIOutput_11(ptr, pDevice, Exclusive))
    fun TakeOwnership(pDevice: CValuesRef<*>?, Exclusive: Int): Int = memScoped { TakeOwnership(pDevice?.getPointer(this), Exclusive) }
    fun ReleaseOwnership(): Unit = abiIDXGIOutput_12(ptr)
    fun GetGammaControlCapabilities(pGammaCaps: CPointer<*>?): Int = checkHresult(abiIDXGIOutput_13(ptr, pGammaCaps))
    fun GetGammaControlCapabilities(pGammaCaps: CValuesRef<*>?): Int = memScoped { GetGammaControlCapabilities(pGammaCaps?.getPointer(this)) }
    fun SetGammaControl(pArray: CPointer<*>?): Int = checkHresult(abiIDXGIOutput_14(ptr, pArray))
    fun SetGammaControl(pArray: CValuesRef<*>?): Int = memScoped { SetGammaControl(pArray?.getPointer(this)) }
    fun GetGammaControl(pArray: CPointer<*>?): Int = checkHresult(abiIDXGIOutput_15(ptr, pArray))
    fun GetGammaControl(pArray: CValuesRef<*>?): Int = memScoped { GetGammaControl(pArray?.getPointer(this)) }
    fun SetDisplaySurface(pScanoutSurface: CPointer<*>?): Int = checkHresult(abiIDXGIOutput_16(ptr, pScanoutSurface))
    fun SetDisplaySurface(pScanoutSurface: CValuesRef<*>?): Int = memScoped { SetDisplaySurface(pScanoutSurface?.getPointer(this)) }
    fun GetDisplaySurfaceData(pDestination: CPointer<*>?): Int = checkHresult(abiIDXGIOutput_17(ptr, pDestination))
    fun GetDisplaySurfaceData(pDestination: CValuesRef<*>?): Int = memScoped { GetDisplaySurfaceData(pDestination?.getPointer(this)) }
    fun GetFrameStatistics(pStats: CPointer<*>?): Int = checkHresult(abiIDXGIOutput_18(ptr, pStats))
    fun GetFrameStatistics(pStats: CValuesRef<*>?): Int = memScoped { GetFrameStatistics(pStats?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae02eedbu, 0xc735u, 0x4690u, 0x8d525a8dc20213aauL)
    }
}

interface IDXGIOutputImpl : IDXGIObjectImpl {
    fun GetDesc(pDesc: COpaquePointer?): Int
    fun GetDisplayModeList(EnumFormat: Int, Flags: UInt, pNumModes: COpaquePointer?, pDesc: COpaquePointer?): Int
    fun FindClosestMatchingMode(pModeToMatch: COpaquePointer?, pClosestMatch: COpaquePointer?, pConcernedDevice: COpaquePointer?): Int
    fun WaitForVBlank(): Int
    fun TakeOwnership(pDevice: COpaquePointer?, Exclusive: Int): Int
    fun GetGammaControlCapabilities(pGammaCaps: COpaquePointer?): Int
    fun SetGammaControl(pArray: COpaquePointer?): Int
    fun GetGammaControl(pArray: COpaquePointer?): Int
    fun SetDisplaySurface(pScanoutSurface: COpaquePointer?): Int
    fun GetDisplaySurfaceData(pDestination: COpaquePointer?): Int
    fun GetFrameStatistics(pStats: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae02eedbu, 0xc735u, 0x4690u, 0x8d525a8dc20213aauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xae02eedbu, 0xc735u, 0x4690u, 0x8d525a8dc20213aauL), guidOf(0xaec22fb8u, 0x76f3u, 0x4639u, 0x9be028eb43a67a2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIOutputImpl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIOutputImpl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIOutputImpl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIOutputImpl).GetParent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutputImpl).GetDesc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDXGIOutputImpl).GetDisplayModeList(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIOutputImpl).FindClosestMatchingMode(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDXGIOutputImpl).WaitForVBlank() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IDXGIOutputImpl).TakeOwnership(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutputImpl).GetGammaControlCapabilities(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutputImpl).SetGammaControl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutputImpl).GetGammaControl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutputImpl).SetDisplaySurface(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutputImpl).GetDisplaySurfaceData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutputImpl).GetFrameStatistics(a0) } },
            ))
        }
    }
}

private fun abiIDXGIOutput1_19(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2), address(a3))

private fun abiIDXGIOutput1_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDXGIOutput1_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDXGIOutput1_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDXGIOutput1(ptr: COpaquePointer) : IDXGIOutput(ptr) {
    fun GetDisplayModeList1(EnumFormat: Int, Flags: UInt, pNumModes: CPointer<*>?, pDesc: CPointer<*>?): Int = checkHresult(abiIDXGIOutput1_19(ptr, EnumFormat, Flags, pNumModes, pDesc))
    fun GetDisplayModeList1(EnumFormat: Int, Flags: UInt, pNumModes: CValuesRef<*>?, pDesc: CValuesRef<*>?): Int = memScoped { GetDisplayModeList1(EnumFormat, Flags, pNumModes?.getPointer(this), pDesc?.getPointer(this)) }
    fun FindClosestMatchingMode1(pModeToMatch: CPointer<*>?, pClosestMatch: CPointer<*>?, pConcernedDevice: CPointer<*>?): Int = checkHresult(abiIDXGIOutput1_20(ptr, pModeToMatch, pClosestMatch, pConcernedDevice))
    fun FindClosestMatchingMode1(pModeToMatch: CValuesRef<*>?, pClosestMatch: CValuesRef<*>?, pConcernedDevice: CValuesRef<*>?): Int = memScoped { FindClosestMatchingMode1(pModeToMatch?.getPointer(this), pClosestMatch?.getPointer(this), pConcernedDevice?.getPointer(this)) }
    fun GetDisplaySurfaceData1(pDestination: CPointer<*>?): Int = checkHresult(abiIDXGIOutput1_21(ptr, pDestination))
    fun GetDisplaySurfaceData1(pDestination: CValuesRef<*>?): Int = memScoped { GetDisplaySurfaceData1(pDestination?.getPointer(this)) }
    fun DuplicateOutput(pDevice: CPointer<*>?, ppOutputDuplication: CPointer<*>?): Int = checkHresult(abiIDXGIOutput1_22(ptr, pDevice, ppOutputDuplication))
    fun DuplicateOutput(pDevice: CValuesRef<*>?, ppOutputDuplication: CValuesRef<*>?): Int = memScoped { DuplicateOutput(pDevice?.getPointer(this), ppOutputDuplication?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcddea8u, 0x939bu, 0x4b83u, 0xa340a685226666ccuL)
    }
}

interface IDXGIOutput1Impl : IDXGIOutputImpl {
    fun GetDisplayModeList1(EnumFormat: Int, Flags: UInt, pNumModes: COpaquePointer?, pDesc: COpaquePointer?): Int
    fun FindClosestMatchingMode1(pModeToMatch: COpaquePointer?, pClosestMatch: COpaquePointer?, pConcernedDevice: COpaquePointer?): Int
    fun GetDisplaySurfaceData1(pDestination: COpaquePointer?): Int
    fun DuplicateOutput(pDevice: COpaquePointer?, ppOutputDuplication: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcddea8u, 0x939bu, 0x4b83u, 0xa340a685226666ccuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcddea8u, 0x939bu, 0x4b83u, 0xa340a685226666ccuL), guidOf(0xae02eedbu, 0xc735u, 0x4690u, 0x8d525a8dc20213aauL), guidOf(0xaec22fb8u, 0x76f3u, 0x4639u, 0x9be028eb43a67a2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIOutput1Impl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIOutput1Impl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIOutput1Impl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIOutput1Impl).GetParent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput1Impl).GetDesc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDXGIOutput1Impl).GetDisplayModeList(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIOutput1Impl).FindClosestMatchingMode(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDXGIOutput1Impl).WaitForVBlank() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IDXGIOutput1Impl).TakeOwnership(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput1Impl).GetGammaControlCapabilities(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput1Impl).SetGammaControl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput1Impl).GetGammaControl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput1Impl).SetDisplaySurface(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput1Impl).GetDisplaySurfaceData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput1Impl).GetFrameStatistics(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDXGIOutput1Impl).GetDisplayModeList1(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIOutput1Impl).FindClosestMatchingMode1(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput1Impl).GetDisplaySurfaceData1(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIOutput1Impl).DuplicateOutput(a0, a1) } },
            ))
        }
    }
}

private fun abiIDXGIOutput2_23(self: COpaquePointer?): Int = method(self, 23).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDXGIOutput2(ptr: COpaquePointer) : IDXGIOutput1(ptr) {
    fun SupportsOverlays(): Int = abiIDXGIOutput2_23(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x595e39d1u, 0x2724u, 0x4663u, 0x99b1da969de28364uL)
    }
}

interface IDXGIOutput2Impl : IDXGIOutput1Impl {
    fun SupportsOverlays(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x595e39d1u, 0x2724u, 0x4663u, 0x99b1da969de28364uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x595e39d1u, 0x2724u, 0x4663u, 0x99b1da969de28364uL), guidOf(0xcddea8u, 0x939bu, 0x4b83u, 0xa340a685226666ccuL), guidOf(0xae02eedbu, 0xc735u, 0x4690u, 0x8d525a8dc20213aauL), guidOf(0xaec22fb8u, 0x76f3u, 0x4639u, 0x9be028eb43a67a2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIOutput2Impl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIOutput2Impl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIOutput2Impl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIOutput2Impl).GetParent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput2Impl).GetDesc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDXGIOutput2Impl).GetDisplayModeList(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIOutput2Impl).FindClosestMatchingMode(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDXGIOutput2Impl).WaitForVBlank() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IDXGIOutput2Impl).TakeOwnership(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput2Impl).GetGammaControlCapabilities(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput2Impl).SetGammaControl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput2Impl).GetGammaControl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput2Impl).SetDisplaySurface(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput2Impl).GetDisplaySurfaceData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput2Impl).GetFrameStatistics(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDXGIOutput2Impl).GetDisplayModeList1(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIOutput2Impl).FindClosestMatchingMode1(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput2Impl).GetDisplaySurfaceData1(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIOutput2Impl).DuplicateOutput(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDXGIOutput2Impl).SupportsOverlays() } },
            ))
        }
    }
}

private fun abiIDXGIOutput3_24(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

open class IDXGIOutput3(ptr: COpaquePointer) : IDXGIOutput2(ptr) {
    fun CheckOverlaySupport(EnumFormat: Int, pConcernedDevice: CPointer<*>?, pFlags: CPointer<*>?): Int = checkHresult(abiIDXGIOutput3_24(ptr, EnumFormat, pConcernedDevice, pFlags))
    fun CheckOverlaySupport(EnumFormat: Int, pConcernedDevice: CValuesRef<*>?, pFlags: CValuesRef<*>?): Int = memScoped { CheckOverlaySupport(EnumFormat, pConcernedDevice?.getPointer(this), pFlags?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8a6bb301u, 0x7e7eu, 0x41f4u, 0xa8e05b32f7f99b18uL)
    }
}

interface IDXGIOutput3Impl : IDXGIOutput2Impl {
    fun CheckOverlaySupport(EnumFormat: Int, pConcernedDevice: COpaquePointer?, pFlags: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8a6bb301u, 0x7e7eu, 0x41f4u, 0xa8e05b32f7f99b18uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8a6bb301u, 0x7e7eu, 0x41f4u, 0xa8e05b32f7f99b18uL), guidOf(0x595e39d1u, 0x2724u, 0x4663u, 0x99b1da969de28364uL), guidOf(0xcddea8u, 0x939bu, 0x4b83u, 0xa340a685226666ccuL), guidOf(0xae02eedbu, 0xc735u, 0x4690u, 0x8d525a8dc20213aauL), guidOf(0xaec22fb8u, 0x76f3u, 0x4639u, 0x9be028eb43a67a2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIOutput3Impl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIOutput3Impl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIOutput3Impl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIOutput3Impl).GetParent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput3Impl).GetDesc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDXGIOutput3Impl).GetDisplayModeList(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIOutput3Impl).FindClosestMatchingMode(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDXGIOutput3Impl).WaitForVBlank() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IDXGIOutput3Impl).TakeOwnership(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput3Impl).GetGammaControlCapabilities(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput3Impl).SetGammaControl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput3Impl).GetGammaControl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput3Impl).SetDisplaySurface(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput3Impl).GetDisplaySurfaceData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput3Impl).GetFrameStatistics(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDXGIOutput3Impl).GetDisplayModeList1(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIOutput3Impl).FindClosestMatchingMode1(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput3Impl).GetDisplaySurfaceData1(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIOutput3Impl).DuplicateOutput(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDXGIOutput3Impl).SupportsOverlays() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIOutput3Impl).CheckOverlaySupport(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIDXGIOutput4_25(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3))

open class IDXGIOutput4(ptr: COpaquePointer) : IDXGIOutput3(ptr) {
    fun CheckOverlayColorSpaceSupport(Format: Int, ColorSpace: Int, pConcernedDevice: CPointer<*>?, pFlags: CPointer<*>?): Int = checkHresult(abiIDXGIOutput4_25(ptr, Format, ColorSpace, pConcernedDevice, pFlags))
    fun CheckOverlayColorSpaceSupport(Format: Int, ColorSpace: Int, pConcernedDevice: CValuesRef<*>?, pFlags: CValuesRef<*>?): Int = memScoped { CheckOverlayColorSpaceSupport(Format, ColorSpace, pConcernedDevice?.getPointer(this), pFlags?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdc7dca35u, 0x2196u, 0x414du, 0x9f53617884032a60uL)
    }
}

interface IDXGIOutput4Impl : IDXGIOutput3Impl {
    fun CheckOverlayColorSpaceSupport(Format: Int, ColorSpace: Int, pConcernedDevice: COpaquePointer?, pFlags: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdc7dca35u, 0x2196u, 0x414du, 0x9f53617884032a60uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdc7dca35u, 0x2196u, 0x414du, 0x9f53617884032a60uL), guidOf(0x8a6bb301u, 0x7e7eu, 0x41f4u, 0xa8e05b32f7f99b18uL), guidOf(0x595e39d1u, 0x2724u, 0x4663u, 0x99b1da969de28364uL), guidOf(0xcddea8u, 0x939bu, 0x4b83u, 0xa340a685226666ccuL), guidOf(0xae02eedbu, 0xc735u, 0x4690u, 0x8d525a8dc20213aauL), guidOf(0xaec22fb8u, 0x76f3u, 0x4639u, 0x9be028eb43a67a2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIOutput4Impl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIOutput4Impl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIOutput4Impl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIOutput4Impl).GetParent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput4Impl).GetDesc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDXGIOutput4Impl).GetDisplayModeList(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIOutput4Impl).FindClosestMatchingMode(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDXGIOutput4Impl).WaitForVBlank() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IDXGIOutput4Impl).TakeOwnership(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput4Impl).GetGammaControlCapabilities(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput4Impl).SetGammaControl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput4Impl).GetGammaControl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput4Impl).SetDisplaySurface(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput4Impl).GetDisplaySurfaceData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput4Impl).GetFrameStatistics(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDXGIOutput4Impl).GetDisplayModeList1(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIOutput4Impl).FindClosestMatchingMode1(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput4Impl).GetDisplaySurfaceData1(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIOutput4Impl).DuplicateOutput(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDXGIOutput4Impl).SupportsOverlays() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIOutput4Impl).CheckOverlaySupport(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDXGIOutput4Impl).CheckOverlayColorSpaceSupport(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIDXGIOutput5_26(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), address(a4))

open class IDXGIOutput5(ptr: COpaquePointer) : IDXGIOutput4(ptr) {
    fun DuplicateOutput1(pDevice: CPointer<*>?, Flags: UInt, SupportedFormatsCount: UInt, pSupportedFormats: CPointer<*>?, ppOutputDuplication: CPointer<*>?): Int = checkHresult(abiIDXGIOutput5_26(ptr, pDevice, Flags, SupportedFormatsCount, pSupportedFormats, ppOutputDuplication))
    fun DuplicateOutput1(pDevice: CValuesRef<*>?, Flags: UInt, SupportedFormatsCount: UInt, pSupportedFormats: CValuesRef<*>?, ppOutputDuplication: CValuesRef<*>?): Int = memScoped { DuplicateOutput1(pDevice?.getPointer(this), Flags, SupportedFormatsCount, pSupportedFormats?.getPointer(this), ppOutputDuplication?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80a07424u, 0xab52u, 0x42ebu, 0x833c0c42fd282d98uL)
    }
}

interface IDXGIOutput5Impl : IDXGIOutput4Impl {
    fun DuplicateOutput1(pDevice: COpaquePointer?, Flags: UInt, SupportedFormatsCount: UInt, pSupportedFormats: COpaquePointer?, ppOutputDuplication: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80a07424u, 0xab52u, 0x42ebu, 0x833c0c42fd282d98uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x80a07424u, 0xab52u, 0x42ebu, 0x833c0c42fd282d98uL), guidOf(0xdc7dca35u, 0x2196u, 0x414du, 0x9f53617884032a60uL), guidOf(0x8a6bb301u, 0x7e7eu, 0x41f4u, 0xa8e05b32f7f99b18uL), guidOf(0x595e39d1u, 0x2724u, 0x4663u, 0x99b1da969de28364uL), guidOf(0xcddea8u, 0x939bu, 0x4b83u, 0xa340a685226666ccuL), guidOf(0xae02eedbu, 0xc735u, 0x4690u, 0x8d525a8dc20213aauL), guidOf(0xaec22fb8u, 0x76f3u, 0x4639u, 0x9be028eb43a67a2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIOutput5Impl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIOutput5Impl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIOutput5Impl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIOutput5Impl).GetParent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput5Impl).GetDesc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDXGIOutput5Impl).GetDisplayModeList(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIOutput5Impl).FindClosestMatchingMode(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDXGIOutput5Impl).WaitForVBlank() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IDXGIOutput5Impl).TakeOwnership(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput5Impl).GetGammaControlCapabilities(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput5Impl).SetGammaControl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput5Impl).GetGammaControl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput5Impl).SetDisplaySurface(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput5Impl).GetDisplaySurfaceData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput5Impl).GetFrameStatistics(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDXGIOutput5Impl).GetDisplayModeList1(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIOutput5Impl).FindClosestMatchingMode1(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput5Impl).GetDisplaySurfaceData1(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIOutput5Impl).DuplicateOutput(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDXGIOutput5Impl).SupportsOverlays() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIOutput5Impl).CheckOverlaySupport(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDXGIOutput5Impl).CheckOverlayColorSpaceSupport(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDXGIOutput5Impl).DuplicateOutput1(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIDXGIOutput6_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDXGIOutput6_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDXGIOutput6(ptr: COpaquePointer) : IDXGIOutput5(ptr) {
    fun GetDesc1(pDesc: CPointer<*>?): Int = checkHresult(abiIDXGIOutput6_27(ptr, pDesc))
    fun GetDesc1(pDesc: CValuesRef<*>?): Int = memScoped { GetDesc1(pDesc?.getPointer(this)) }
    fun CheckHardwareCompositionSupport(pFlags: CPointer<*>?): Int = checkHresult(abiIDXGIOutput6_28(ptr, pFlags))
    fun CheckHardwareCompositionSupport(pFlags: CValuesRef<*>?): Int = memScoped { CheckHardwareCompositionSupport(pFlags?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x68346e8u, 0xaaecu, 0x4b84u, 0xadd7137f513f77a1uL)
    }
}

interface IDXGIOutput6Impl : IDXGIOutput5Impl {
    fun GetDesc1(pDesc: COpaquePointer?): Int
    fun CheckHardwareCompositionSupport(pFlags: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x68346e8u, 0xaaecu, 0x4b84u, 0xadd7137f513f77a1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x68346e8u, 0xaaecu, 0x4b84u, 0xadd7137f513f77a1uL), guidOf(0x80a07424u, 0xab52u, 0x42ebu, 0x833c0c42fd282d98uL), guidOf(0xdc7dca35u, 0x2196u, 0x414du, 0x9f53617884032a60uL), guidOf(0x8a6bb301u, 0x7e7eu, 0x41f4u, 0xa8e05b32f7f99b18uL), guidOf(0x595e39d1u, 0x2724u, 0x4663u, 0x99b1da969de28364uL), guidOf(0xcddea8u, 0x939bu, 0x4b83u, 0xa340a685226666ccuL), guidOf(0xae02eedbu, 0xc735u, 0x4690u, 0x8d525a8dc20213aauL), guidOf(0xaec22fb8u, 0x76f3u, 0x4639u, 0x9be028eb43a67a2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIOutput6Impl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIOutput6Impl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIOutput6Impl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIOutput6Impl).GetParent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput6Impl).GetDesc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDXGIOutput6Impl).GetDisplayModeList(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIOutput6Impl).FindClosestMatchingMode(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDXGIOutput6Impl).WaitForVBlank() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IDXGIOutput6Impl).TakeOwnership(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput6Impl).GetGammaControlCapabilities(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput6Impl).SetGammaControl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput6Impl).GetGammaControl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput6Impl).SetDisplaySurface(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput6Impl).GetDisplaySurfaceData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput6Impl).GetFrameStatistics(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDXGIOutput6Impl).GetDisplayModeList1(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIOutput6Impl).FindClosestMatchingMode1(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput6Impl).GetDisplaySurfaceData1(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIOutput6Impl).DuplicateOutput(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDXGIOutput6Impl).SupportsOverlays() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIOutput6Impl).CheckOverlaySupport(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDXGIOutput6Impl).CheckOverlayColorSpaceSupport(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDXGIOutput6Impl).DuplicateOutput1(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput6Impl).GetDesc1(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutput6Impl).CheckHardwareCompositionSupport(a0) } },
            ))
        }
    }
}

private fun abiIDXGIOutputDuplication_7(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 7).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIDXGIOutputDuplication_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIDXGIOutputDuplication_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIDXGIOutputDuplication_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIDXGIOutputDuplication_11(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIDXGIOutputDuplication_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDXGIOutputDuplication_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDXGIOutputDuplication_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDXGIOutputDuplication(ptr: COpaquePointer) : IDXGIObject(ptr) {
    fun GetDesc(pDesc: CPointer<*>?): Unit = abiIDXGIOutputDuplication_7(ptr, pDesc)
    fun GetDesc(pDesc: CValuesRef<*>?): Unit = memScoped { GetDesc(pDesc?.getPointer(this)) }
    fun AcquireNextFrame(TimeoutInMilliseconds: UInt, pFrameInfo: CPointer<*>?, ppDesktopResource: CPointer<*>?): Int = checkHresult(abiIDXGIOutputDuplication_8(ptr, TimeoutInMilliseconds, pFrameInfo, ppDesktopResource))
    fun AcquireNextFrame(TimeoutInMilliseconds: UInt, pFrameInfo: CValuesRef<*>?, ppDesktopResource: CValuesRef<*>?): Int = memScoped { AcquireNextFrame(TimeoutInMilliseconds, pFrameInfo?.getPointer(this), ppDesktopResource?.getPointer(this)) }
    fun GetFrameDirtyRects(DirtyRectsBufferSize: UInt, pDirtyRectsBuffer: CPointer<*>?, pDirtyRectsBufferSizeRequired: CPointer<*>?): Int = checkHresult(abiIDXGIOutputDuplication_9(ptr, DirtyRectsBufferSize, pDirtyRectsBuffer, pDirtyRectsBufferSizeRequired))
    fun GetFrameDirtyRects(DirtyRectsBufferSize: UInt, pDirtyRectsBuffer: CValuesRef<*>?, pDirtyRectsBufferSizeRequired: CValuesRef<*>?): Int = memScoped { GetFrameDirtyRects(DirtyRectsBufferSize, pDirtyRectsBuffer?.getPointer(this), pDirtyRectsBufferSizeRequired?.getPointer(this)) }
    fun GetFrameMoveRects(MoveRectsBufferSize: UInt, pMoveRectBuffer: CPointer<*>?, pMoveRectsBufferSizeRequired: CPointer<*>?): Int = checkHresult(abiIDXGIOutputDuplication_10(ptr, MoveRectsBufferSize, pMoveRectBuffer, pMoveRectsBufferSizeRequired))
    fun GetFrameMoveRects(MoveRectsBufferSize: UInt, pMoveRectBuffer: CValuesRef<*>?, pMoveRectsBufferSizeRequired: CValuesRef<*>?): Int = memScoped { GetFrameMoveRects(MoveRectsBufferSize, pMoveRectBuffer?.getPointer(this), pMoveRectsBufferSizeRequired?.getPointer(this)) }
    fun GetFramePointerShape(PointerShapeBufferSize: UInt, pPointerShapeBuffer: CPointer<*>?, pPointerShapeBufferSizeRequired: CPointer<*>?, pPointerShapeInfo: CPointer<*>?): Int = checkHresult(abiIDXGIOutputDuplication_11(ptr, PointerShapeBufferSize, pPointerShapeBuffer, pPointerShapeBufferSizeRequired, pPointerShapeInfo))
    fun GetFramePointerShape(PointerShapeBufferSize: UInt, pPointerShapeBuffer: CValuesRef<*>?, pPointerShapeBufferSizeRequired: CValuesRef<*>?, pPointerShapeInfo: CValuesRef<*>?): Int = memScoped { GetFramePointerShape(PointerShapeBufferSize, pPointerShapeBuffer?.getPointer(this), pPointerShapeBufferSizeRequired?.getPointer(this), pPointerShapeInfo?.getPointer(this)) }
    fun MapDesktopSurface(pLockedRect: CPointer<*>?): Int = checkHresult(abiIDXGIOutputDuplication_12(ptr, pLockedRect))
    fun MapDesktopSurface(pLockedRect: CValuesRef<*>?): Int = memScoped { MapDesktopSurface(pLockedRect?.getPointer(this)) }
    fun UnMapDesktopSurface(): Int = checkHresult(abiIDXGIOutputDuplication_13(ptr))
    fun ReleaseFrame(): Int = checkHresult(abiIDXGIOutputDuplication_14(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x191cfac3u, 0xa341u, 0x470du, 0xb26ea864f428319cuL)
    }
}

interface IDXGIOutputDuplicationImpl : IDXGIObjectImpl {
    fun AcquireNextFrame(TimeoutInMilliseconds: UInt, pFrameInfo: COpaquePointer?, ppDesktopResource: COpaquePointer?): Int
    fun GetFrameDirtyRects(DirtyRectsBufferSize: UInt, pDirtyRectsBuffer: COpaquePointer?, pDirtyRectsBufferSizeRequired: COpaquePointer?): Int
    fun GetFrameMoveRects(MoveRectsBufferSize: UInt, pMoveRectBuffer: COpaquePointer?, pMoveRectsBufferSizeRequired: COpaquePointer?): Int
    fun GetFramePointerShape(PointerShapeBufferSize: UInt, pPointerShapeBuffer: COpaquePointer?, pPointerShapeBufferSizeRequired: COpaquePointer?, pPointerShapeInfo: COpaquePointer?): Int
    fun MapDesktopSurface(pLockedRect: COpaquePointer?): Int
    fun UnMapDesktopSurface(): Int
    fun ReleaseFrame(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x191cfac3u, 0xa341u, 0x470du, 0xb26ea864f428319cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x191cfac3u, 0xa341u, 0x470du, 0xb26ea864f428319cuL), guidOf(0xaec22fb8u, 0x76f3u, 0x4639u, 0x9be028eb43a67a2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIOutputDuplicationImpl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIOutputDuplicationImpl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIOutputDuplicationImpl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIOutputDuplicationImpl).GetParent(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIOutputDuplicationImpl).AcquireNextFrame(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIOutputDuplicationImpl).GetFrameDirtyRects(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIOutputDuplicationImpl).GetFrameMoveRects(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDXGIOutputDuplicationImpl).GetFramePointerShape(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIOutputDuplicationImpl).MapDesktopSurface(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDXGIOutputDuplicationImpl).UnMapDesktopSurface() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDXGIOutputDuplicationImpl).ReleaseFrame() } },
            ))
        }
    }
}

private fun abiIDXGIResource_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDXGIResource_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDXGIResource_10(self: COpaquePointer?, a0: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDXGIResource_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDXGIResource(ptr: COpaquePointer) : IDXGIDeviceSubObject(ptr) {
    fun GetSharedHandle(pSharedHandle: CPointer<*>?): Int = checkHresult(abiIDXGIResource_8(ptr, pSharedHandle))
    fun GetSharedHandle(pSharedHandle: CValuesRef<*>?): Int = memScoped { GetSharedHandle(pSharedHandle?.getPointer(this)) }
    fun GetUsage(pUsage: CPointer<*>?): Int = checkHresult(abiIDXGIResource_9(ptr, pUsage))
    fun GetUsage(pUsage: CValuesRef<*>?): Int = memScoped { GetUsage(pUsage?.getPointer(this)) }
    fun SetEvictionPriority(EvictionPriority: UInt): Int = checkHresult(abiIDXGIResource_10(ptr, EvictionPriority))
    fun GetEvictionPriority(pEvictionPriority: CPointer<*>?): Int = checkHresult(abiIDXGIResource_11(ptr, pEvictionPriority))
    fun GetEvictionPriority(pEvictionPriority: CValuesRef<*>?): Int = memScoped { GetEvictionPriority(pEvictionPriority?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x35f3ab4u, 0x482eu, 0x4e50u, 0xb41f8a7f8bd8960buL)
    }
}

interface IDXGIResourceImpl : IDXGIDeviceSubObjectImpl {
    fun GetSharedHandle(pSharedHandle: COpaquePointer?): Int
    fun GetUsage(pUsage: COpaquePointer?): Int
    fun SetEvictionPriority(EvictionPriority: UInt): Int
    fun GetEvictionPriority(pEvictionPriority: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x35f3ab4u, 0x482eu, 0x4e50u, 0xb41f8a7f8bd8960buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x35f3ab4u, 0x482eu, 0x4e50u, 0xb41f8a7f8bd8960buL), guidOf(0x3d3e0379u, 0xf9deu, 0x4d58u, 0xbb6c18d62992f1a6uL), guidOf(0xaec22fb8u, 0x76f3u, 0x4639u, 0x9be028eb43a67a2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIResourceImpl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIResourceImpl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIResourceImpl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIResourceImpl).GetParent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIResourceImpl).GetDevice(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIResourceImpl).GetSharedHandle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIResourceImpl).GetUsage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDXGIResourceImpl).SetEvictionPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIResourceImpl).GetEvictionPriority(a0) } },
            ))
        }
    }
}

private fun abiIDXGIResource1_12(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDXGIResource1_13(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

open class IDXGIResource1(ptr: COpaquePointer) : IDXGIResource(ptr) {
    fun CreateSubresourceSurface(index: UInt, ppSurface: CPointer<*>?): Int = checkHresult(abiIDXGIResource1_12(ptr, index, ppSurface))
    fun CreateSubresourceSurface(index: UInt, ppSurface: CValuesRef<*>?): Int = memScoped { CreateSubresourceSurface(index, ppSurface?.getPointer(this)) }
    fun CreateSharedHandle(pAttributes: CPointer<*>?, dwAccess: UInt, lpName: CPointer<*>?, pHandle: CPointer<*>?): Int = checkHresult(abiIDXGIResource1_13(ptr, pAttributes, dwAccess, lpName, pHandle))
    fun CreateSharedHandle(pAttributes: CValuesRef<*>?, dwAccess: UInt, lpName: CValuesRef<*>?, pHandle: CValuesRef<*>?): Int = memScoped { CreateSharedHandle(pAttributes?.getPointer(this), dwAccess, lpName?.getPointer(this), pHandle?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30961379u, 0x4609u, 0x4a41u, 0x998e54fe567ee0c1uL)
    }
}

interface IDXGIResource1Impl : IDXGIResourceImpl {
    fun CreateSubresourceSurface(index: UInt, ppSurface: COpaquePointer?): Int
    fun CreateSharedHandle(pAttributes: COpaquePointer?, dwAccess: UInt, lpName: COpaquePointer?, pHandle: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30961379u, 0x4609u, 0x4a41u, 0x998e54fe567ee0c1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x30961379u, 0x4609u, 0x4a41u, 0x998e54fe567ee0c1uL), guidOf(0x35f3ab4u, 0x482eu, 0x4e50u, 0xb41f8a7f8bd8960buL), guidOf(0x3d3e0379u, 0xf9deu, 0x4d58u, 0xbb6c18d62992f1a6uL), guidOf(0xaec22fb8u, 0x76f3u, 0x4639u, 0x9be028eb43a67a2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGIResource1Impl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIResource1Impl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGIResource1Impl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIResource1Impl).GetParent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGIResource1Impl).GetDevice(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIResource1Impl).GetSharedHandle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIResource1Impl).GetUsage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDXGIResource1Impl).SetEvictionPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGIResource1Impl).GetEvictionPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDXGIResource1Impl).CreateSubresourceSurface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDXGIResource1Impl).CreateSharedHandle(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIDXGISurface_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDXGISurface_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDXGISurface_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDXGISurface(ptr: COpaquePointer) : IDXGIDeviceSubObject(ptr) {
    fun GetDesc(pDesc: CPointer<*>?): Int = checkHresult(abiIDXGISurface_8(ptr, pDesc))
    fun GetDesc(pDesc: CValuesRef<*>?): Int = memScoped { GetDesc(pDesc?.getPointer(this)) }
    fun Map(pLockedRect: CPointer<*>?, MapFlags: UInt): Int = checkHresult(abiIDXGISurface_9(ptr, pLockedRect, MapFlags))
    fun Map(pLockedRect: CValuesRef<*>?, MapFlags: UInt): Int = memScoped { Map(pLockedRect?.getPointer(this), MapFlags) }
    fun Unmap(): Int = checkHresult(abiIDXGISurface_10(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcafcb56cu, 0x6ac3u, 0x4889u, 0xbf479e23bbd260ecuL)
    }
}

interface IDXGISurfaceImpl : IDXGIDeviceSubObjectImpl {
    fun GetDesc(pDesc: COpaquePointer?): Int
    fun Map(pLockedRect: COpaquePointer?, MapFlags: UInt): Int
    fun Unmap(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcafcb56cu, 0x6ac3u, 0x4889u, 0xbf479e23bbd260ecuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcafcb56cu, 0x6ac3u, 0x4889u, 0xbf479e23bbd260ecuL), guidOf(0x3d3e0379u, 0xf9deu, 0x4d58u, 0xbb6c18d62992f1a6uL), guidOf(0xaec22fb8u, 0x76f3u, 0x4639u, 0x9be028eb43a67a2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGISurfaceImpl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGISurfaceImpl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGISurfaceImpl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGISurfaceImpl).GetParent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGISurfaceImpl).GetDevice(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISurfaceImpl).GetDesc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDXGISurfaceImpl).Map(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDXGISurfaceImpl).Unmap() } },
            ))
        }
    }
}

private fun abiIDXGISurface1_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIDXGISurface1_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDXGISurface1(ptr: COpaquePointer) : IDXGISurface(ptr) {
    fun GetDC(Discard: Int, phdc: CPointer<*>?): Int = checkHresult(abiIDXGISurface1_11(ptr, Discard, phdc))
    fun GetDC(Discard: Int, phdc: CValuesRef<*>?): Int = memScoped { GetDC(Discard, phdc?.getPointer(this)) }
    fun ReleaseDC(pDirtyRect: CPointer<*>?): Int = checkHresult(abiIDXGISurface1_12(ptr, pDirtyRect))
    fun ReleaseDC(pDirtyRect: CValuesRef<*>?): Int = memScoped { ReleaseDC(pDirtyRect?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4ae63092u, 0x6327u, 0x4c1bu, 0x80aebfe12ea32b86uL)
    }
}

interface IDXGISurface1Impl : IDXGISurfaceImpl {
    fun GetDC(Discard: Int, phdc: COpaquePointer?): Int
    fun ReleaseDC(pDirtyRect: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4ae63092u, 0x6327u, 0x4c1bu, 0x80aebfe12ea32b86uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4ae63092u, 0x6327u, 0x4c1bu, 0x80aebfe12ea32b86uL), guidOf(0xcafcb56cu, 0x6ac3u, 0x4889u, 0xbf479e23bbd260ecuL), guidOf(0x3d3e0379u, 0xf9deu, 0x4d58u, 0xbb6c18d62992f1a6uL), guidOf(0xaec22fb8u, 0x76f3u, 0x4639u, 0x9be028eb43a67a2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGISurface1Impl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGISurface1Impl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGISurface1Impl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGISurface1Impl).GetParent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGISurface1Impl).GetDevice(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISurface1Impl).GetDesc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDXGISurface1Impl).Map(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDXGISurface1Impl).Unmap() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDXGISurface1Impl).GetDC(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISurface1Impl).ReleaseDC(a0) } },
            ))
        }
    }
}

private fun abiIDXGISurface2_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IDXGISurface2(ptr: COpaquePointer) : IDXGISurface1(ptr) {
    fun GetResource(riid: CPointer<*>?, ppParentResource: CPointer<*>?, pSubresourceIndex: CPointer<*>?): Int = checkHresult(abiIDXGISurface2_13(ptr, riid, ppParentResource, pSubresourceIndex))
    fun GetResource(riid: CValuesRef<*>?, ppParentResource: CValuesRef<*>?, pSubresourceIndex: CValuesRef<*>?): Int = memScoped { GetResource(riid?.getPointer(this), ppParentResource?.getPointer(this), pSubresourceIndex?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaba496ddu, 0xb617u, 0x4cb8u, 0xa866bc44d7eb1fa2uL)
    }
}

interface IDXGISurface2Impl : IDXGISurface1Impl {
    fun GetResource(riid: COpaquePointer?, ppParentResource: COpaquePointer?, pSubresourceIndex: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaba496ddu, 0xb617u, 0x4cb8u, 0xa866bc44d7eb1fa2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaba496ddu, 0xb617u, 0x4cb8u, 0xa866bc44d7eb1fa2uL), guidOf(0x4ae63092u, 0x6327u, 0x4c1bu, 0x80aebfe12ea32b86uL), guidOf(0xcafcb56cu, 0x6ac3u, 0x4889u, 0xbf479e23bbd260ecuL), guidOf(0x3d3e0379u, 0xf9deu, 0x4d58u, 0xbb6c18d62992f1a6uL), guidOf(0xaec22fb8u, 0x76f3u, 0x4639u, 0x9be028eb43a67a2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGISurface2Impl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGISurface2Impl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGISurface2Impl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGISurface2Impl).GetParent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGISurface2Impl).GetDevice(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISurface2Impl).GetDesc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDXGISurface2Impl).Map(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDXGISurface2Impl).Unmap() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDXGISurface2Impl).GetDC(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISurface2Impl).ReleaseDC(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGISurface2Impl).GetResource(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIDXGISwapChain_8(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIDXGISwapChain_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIDXGISwapChain_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIDXGISwapChain_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDXGISwapChain_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDXGISwapChain_13(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: Int, a4: UInt): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Int, Int, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), a3, a4.toInt())

private fun abiIDXGISwapChain_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDXGISwapChain_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDXGISwapChain_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDXGISwapChain_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDXGISwapChain(ptr: COpaquePointer) : IDXGIDeviceSubObject(ptr) {
    fun Present(SyncInterval: UInt, Flags: UInt): Int = checkHresult(abiIDXGISwapChain_8(ptr, SyncInterval, Flags))
    fun GetBuffer(Buffer: UInt, riid: CPointer<*>?, ppSurface: CPointer<*>?): Int = checkHresult(abiIDXGISwapChain_9(ptr, Buffer, riid, ppSurface))
    fun GetBuffer(Buffer: UInt, riid: CValuesRef<*>?, ppSurface: CValuesRef<*>?): Int = memScoped { GetBuffer(Buffer, riid?.getPointer(this), ppSurface?.getPointer(this)) }
    fun SetFullscreenState(Fullscreen: Int, pTarget: CPointer<*>?): Int = checkHresult(abiIDXGISwapChain_10(ptr, Fullscreen, pTarget))
    fun SetFullscreenState(Fullscreen: Int, pTarget: CValuesRef<*>?): Int = memScoped { SetFullscreenState(Fullscreen, pTarget?.getPointer(this)) }
    fun GetFullscreenState(pFullscreen: CPointer<*>?, ppTarget: CPointer<*>?): Int = checkHresult(abiIDXGISwapChain_11(ptr, pFullscreen, ppTarget))
    fun GetFullscreenState(pFullscreen: CValuesRef<*>?, ppTarget: CValuesRef<*>?): Int = memScoped { GetFullscreenState(pFullscreen?.getPointer(this), ppTarget?.getPointer(this)) }
    fun GetDesc(pDesc: CPointer<*>?): Int = checkHresult(abiIDXGISwapChain_12(ptr, pDesc))
    fun GetDesc(pDesc: CValuesRef<*>?): Int = memScoped { GetDesc(pDesc?.getPointer(this)) }
    fun ResizeBuffers(BufferCount: UInt, Width: UInt, Height: UInt, NewFormat: Int, SwapChainFlags: UInt): Int = checkHresult(abiIDXGISwapChain_13(ptr, BufferCount, Width, Height, NewFormat, SwapChainFlags))
    fun ResizeTarget(pNewTargetParameters: CPointer<*>?): Int = checkHresult(abiIDXGISwapChain_14(ptr, pNewTargetParameters))
    fun ResizeTarget(pNewTargetParameters: CValuesRef<*>?): Int = memScoped { ResizeTarget(pNewTargetParameters?.getPointer(this)) }
    fun GetContainingOutput(ppOutput: CPointer<*>?): Int = checkHresult(abiIDXGISwapChain_15(ptr, ppOutput))
    fun GetContainingOutput(ppOutput: CValuesRef<*>?): Int = memScoped { GetContainingOutput(ppOutput?.getPointer(this)) }
    fun GetFrameStatistics(pStats: CPointer<*>?): Int = checkHresult(abiIDXGISwapChain_16(ptr, pStats))
    fun GetFrameStatistics(pStats: CValuesRef<*>?): Int = memScoped { GetFrameStatistics(pStats?.getPointer(this)) }
    fun GetLastPresentCount(pLastPresentCount: CPointer<*>?): Int = checkHresult(abiIDXGISwapChain_17(ptr, pLastPresentCount))
    fun GetLastPresentCount(pLastPresentCount: CValuesRef<*>?): Int = memScoped { GetLastPresentCount(pLastPresentCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x310d36a0u, 0xd2e7u, 0x4c0au, 0xaa046a9d23b8886auL)
    }
}

interface IDXGISwapChainImpl : IDXGIDeviceSubObjectImpl {
    fun Present(SyncInterval: UInt, Flags: UInt): Int
    fun GetBuffer(Buffer: UInt, riid: COpaquePointer?, ppSurface: COpaquePointer?): Int
    fun SetFullscreenState(Fullscreen: Int, pTarget: COpaquePointer?): Int
    fun GetFullscreenState(pFullscreen: COpaquePointer?, ppTarget: COpaquePointer?): Int
    fun GetDesc(pDesc: COpaquePointer?): Int
    fun ResizeBuffers(BufferCount: UInt, Width: UInt, Height: UInt, NewFormat: Int, SwapChainFlags: UInt): Int
    fun ResizeTarget(pNewTargetParameters: COpaquePointer?): Int
    fun GetContainingOutput(ppOutput: COpaquePointer?): Int
    fun GetFrameStatistics(pStats: COpaquePointer?): Int
    fun GetLastPresentCount(pLastPresentCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x310d36a0u, 0xd2e7u, 0x4c0au, 0xaa046a9d23b8886auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x310d36a0u, 0xd2e7u, 0x4c0au, 0xaa046a9d23b8886auL), guidOf(0x3d3e0379u, 0xf9deu, 0x4d58u, 0xbb6c18d62992f1a6uL), guidOf(0xaec22fb8u, 0x76f3u, 0x4639u, 0x9be028eb43a67a2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGISwapChainImpl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGISwapChainImpl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGISwapChainImpl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGISwapChainImpl).GetParent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGISwapChainImpl).GetDevice(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IDXGISwapChainImpl).Present(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGISwapChainImpl).GetBuffer(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDXGISwapChainImpl).SetFullscreenState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGISwapChainImpl).GetFullscreenState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChainImpl).GetDesc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: Int, a4: UInt -> implemented(self) { (it as IDXGISwapChainImpl).ResizeBuffers(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChainImpl).ResizeTarget(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChainImpl).GetContainingOutput(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChainImpl).GetFrameStatistics(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChainImpl).GetLastPresentCount(a0) } },
            ))
        }
    }
}

private fun abiIDXGISwapChain1_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDXGISwapChain1_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDXGISwapChain1_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDXGISwapChain1_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDXGISwapChain1_22(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIDXGISwapChain1_23(self: COpaquePointer?): Int = method(self, 23).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDXGISwapChain1_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDXGISwapChain1_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDXGISwapChain1_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDXGISwapChain1_27(self: COpaquePointer?, a0: Int): Int = method(self, 27).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDXGISwapChain1_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDXGISwapChain1(ptr: COpaquePointer) : IDXGISwapChain(ptr) {
    fun GetDesc1(pDesc: CPointer<*>?): Int = checkHresult(abiIDXGISwapChain1_18(ptr, pDesc))
    fun GetDesc1(pDesc: CValuesRef<*>?): Int = memScoped { GetDesc1(pDesc?.getPointer(this)) }
    fun GetFullscreenDesc(pDesc: CPointer<*>?): Int = checkHresult(abiIDXGISwapChain1_19(ptr, pDesc))
    fun GetFullscreenDesc(pDesc: CValuesRef<*>?): Int = memScoped { GetFullscreenDesc(pDesc?.getPointer(this)) }
    fun GetHwnd(pHwnd: CPointer<*>?): Int = checkHresult(abiIDXGISwapChain1_20(ptr, pHwnd))
    fun GetHwnd(pHwnd: CValuesRef<*>?): Int = memScoped { GetHwnd(pHwnd?.getPointer(this)) }
    fun GetCoreWindow(refiid: CPointer<*>?, ppUnk: CPointer<*>?): Int = checkHresult(abiIDXGISwapChain1_21(ptr, refiid, ppUnk))
    fun GetCoreWindow(refiid: CValuesRef<*>?, ppUnk: CValuesRef<*>?): Int = memScoped { GetCoreWindow(refiid?.getPointer(this), ppUnk?.getPointer(this)) }
    fun Present1(SyncInterval: UInt, PresentFlags: UInt, pPresentParameters: CPointer<*>?): Int = checkHresult(abiIDXGISwapChain1_22(ptr, SyncInterval, PresentFlags, pPresentParameters))
    fun Present1(SyncInterval: UInt, PresentFlags: UInt, pPresentParameters: CValuesRef<*>?): Int = memScoped { Present1(SyncInterval, PresentFlags, pPresentParameters?.getPointer(this)) }
    fun IsTemporaryMonoSupported(): Int = abiIDXGISwapChain1_23(ptr)
    fun GetRestrictToOutput(ppRestrictToOutput: CPointer<*>?): Int = checkHresult(abiIDXGISwapChain1_24(ptr, ppRestrictToOutput))
    fun GetRestrictToOutput(ppRestrictToOutput: CValuesRef<*>?): Int = memScoped { GetRestrictToOutput(ppRestrictToOutput?.getPointer(this)) }
    fun SetBackgroundColor(pColor: CPointer<*>?): Int = checkHresult(abiIDXGISwapChain1_25(ptr, pColor))
    fun SetBackgroundColor(pColor: CValuesRef<*>?): Int = memScoped { SetBackgroundColor(pColor?.getPointer(this)) }
    fun GetBackgroundColor(pColor: CPointer<*>?): Int = checkHresult(abiIDXGISwapChain1_26(ptr, pColor))
    fun GetBackgroundColor(pColor: CValuesRef<*>?): Int = memScoped { GetBackgroundColor(pColor?.getPointer(this)) }
    fun SetRotation(Rotation: Int): Int = checkHresult(abiIDXGISwapChain1_27(ptr, Rotation))
    fun GetRotation(pRotation: CPointer<*>?): Int = checkHresult(abiIDXGISwapChain1_28(ptr, pRotation))
    fun GetRotation(pRotation: CValuesRef<*>?): Int = memScoped { GetRotation(pRotation?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x790a45f7u, 0xd42u, 0x4876u, 0x983a0a55cfe6f4aauL)
    }
}

interface IDXGISwapChain1Impl : IDXGISwapChainImpl {
    fun GetDesc1(pDesc: COpaquePointer?): Int
    fun GetFullscreenDesc(pDesc: COpaquePointer?): Int
    fun GetHwnd(pHwnd: COpaquePointer?): Int
    fun GetCoreWindow(refiid: COpaquePointer?, ppUnk: COpaquePointer?): Int
    fun Present1(SyncInterval: UInt, PresentFlags: UInt, pPresentParameters: COpaquePointer?): Int
    fun IsTemporaryMonoSupported(): Int
    fun GetRestrictToOutput(ppRestrictToOutput: COpaquePointer?): Int
    fun SetBackgroundColor(pColor: COpaquePointer?): Int
    fun GetBackgroundColor(pColor: COpaquePointer?): Int
    fun SetRotation(Rotation: Int): Int
    fun GetRotation(pRotation: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x790a45f7u, 0xd42u, 0x4876u, 0x983a0a55cfe6f4aauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x790a45f7u, 0xd42u, 0x4876u, 0x983a0a55cfe6f4aauL), guidOf(0x310d36a0u, 0xd2e7u, 0x4c0au, 0xaa046a9d23b8886auL), guidOf(0x3d3e0379u, 0xf9deu, 0x4d58u, 0xbb6c18d62992f1a6uL), guidOf(0xaec22fb8u, 0x76f3u, 0x4639u, 0x9be028eb43a67a2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain1Impl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain1Impl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain1Impl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain1Impl).GetParent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain1Impl).GetDevice(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IDXGISwapChain1Impl).Present(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain1Impl).GetBuffer(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain1Impl).SetFullscreenState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain1Impl).GetFullscreenState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain1Impl).GetDesc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: Int, a4: UInt -> implemented(self) { (it as IDXGISwapChain1Impl).ResizeBuffers(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain1Impl).ResizeTarget(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain1Impl).GetContainingOutput(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain1Impl).GetFrameStatistics(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain1Impl).GetLastPresentCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain1Impl).GetDesc1(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain1Impl).GetFullscreenDesc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain1Impl).GetHwnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain1Impl).GetCoreWindow(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain1Impl).Present1(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain1Impl).IsTemporaryMonoSupported() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain1Impl).GetRestrictToOutput(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain1Impl).SetBackgroundColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain1Impl).GetBackgroundColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDXGISwapChain1Impl).SetRotation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain1Impl).GetRotation(a0) } },
            ))
        }
    }
}

private fun abiIDXGISwapChain2_29(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 29).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIDXGISwapChain2_30(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDXGISwapChain2_31(self: COpaquePointer?, a0: UInt): Int = method(self, 31).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDXGISwapChain2_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDXGISwapChain2_33(self: COpaquePointer?): COpaquePointer? = method(self, 33).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

private fun abiIDXGISwapChain2_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDXGISwapChain2_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDXGISwapChain2(ptr: COpaquePointer) : IDXGISwapChain1(ptr) {
    fun SetSourceSize(Width: UInt, Height: UInt): Int = checkHresult(abiIDXGISwapChain2_29(ptr, Width, Height))
    fun GetSourceSize(pWidth: CPointer<*>?, pHeight: CPointer<*>?): Int = checkHresult(abiIDXGISwapChain2_30(ptr, pWidth, pHeight))
    fun GetSourceSize(pWidth: CValuesRef<*>?, pHeight: CValuesRef<*>?): Int = memScoped { GetSourceSize(pWidth?.getPointer(this), pHeight?.getPointer(this)) }
    fun SetMaximumFrameLatency(MaxLatency: UInt): Int = checkHresult(abiIDXGISwapChain2_31(ptr, MaxLatency))
    fun GetMaximumFrameLatency(pMaxLatency: CPointer<*>?): Int = checkHresult(abiIDXGISwapChain2_32(ptr, pMaxLatency))
    fun GetMaximumFrameLatency(pMaxLatency: CValuesRef<*>?): Int = memScoped { GetMaximumFrameLatency(pMaxLatency?.getPointer(this)) }
    fun GetFrameLatencyWaitableObject(): COpaquePointer? = abiIDXGISwapChain2_33(ptr)
    fun SetMatrixTransform(pMatrix: CPointer<*>?): Int = checkHresult(abiIDXGISwapChain2_34(ptr, pMatrix))
    fun SetMatrixTransform(pMatrix: CValuesRef<*>?): Int = memScoped { SetMatrixTransform(pMatrix?.getPointer(this)) }
    fun GetMatrixTransform(pMatrix: CPointer<*>?): Int = checkHresult(abiIDXGISwapChain2_35(ptr, pMatrix))
    fun GetMatrixTransform(pMatrix: CValuesRef<*>?): Int = memScoped { GetMatrixTransform(pMatrix?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa8be2ac4u, 0x199fu, 0x4946u, 0xb33179599fb98de7uL)
    }
}

interface IDXGISwapChain2Impl : IDXGISwapChain1Impl {
    fun SetSourceSize(Width: UInt, Height: UInt): Int
    fun GetSourceSize(pWidth: COpaquePointer?, pHeight: COpaquePointer?): Int
    fun SetMaximumFrameLatency(MaxLatency: UInt): Int
    fun GetMaximumFrameLatency(pMaxLatency: COpaquePointer?): Int
    fun SetMatrixTransform(pMatrix: COpaquePointer?): Int
    fun GetMatrixTransform(pMatrix: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa8be2ac4u, 0x199fu, 0x4946u, 0xb33179599fb98de7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa8be2ac4u, 0x199fu, 0x4946u, 0xb33179599fb98de7uL), guidOf(0x790a45f7u, 0xd42u, 0x4876u, 0x983a0a55cfe6f4aauL), guidOf(0x310d36a0u, 0xd2e7u, 0x4c0au, 0xaa046a9d23b8886auL), guidOf(0x3d3e0379u, 0xf9deu, 0x4d58u, 0xbb6c18d62992f1a6uL), guidOf(0xaec22fb8u, 0x76f3u, 0x4639u, 0x9be028eb43a67a2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain2Impl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain2Impl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain2Impl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain2Impl).GetParent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain2Impl).GetDevice(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IDXGISwapChain2Impl).Present(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain2Impl).GetBuffer(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain2Impl).SetFullscreenState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain2Impl).GetFullscreenState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain2Impl).GetDesc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: Int, a4: UInt -> implemented(self) { (it as IDXGISwapChain2Impl).ResizeBuffers(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain2Impl).ResizeTarget(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain2Impl).GetContainingOutput(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain2Impl).GetFrameStatistics(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain2Impl).GetLastPresentCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain2Impl).GetDesc1(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain2Impl).GetFullscreenDesc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain2Impl).GetHwnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain2Impl).GetCoreWindow(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain2Impl).Present1(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain2Impl).IsTemporaryMonoSupported() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain2Impl).GetRestrictToOutput(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain2Impl).SetBackgroundColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain2Impl).GetBackgroundColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDXGISwapChain2Impl).SetRotation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain2Impl).GetRotation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IDXGISwapChain2Impl).SetSourceSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain2Impl).GetSourceSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDXGISwapChain2Impl).SetMaximumFrameLatency(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain2Impl).GetMaximumFrameLatency(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain2Impl).SetMatrixTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain2Impl).GetMatrixTransform(a0) } },
            ))
        }
    }
}

private fun abiIDXGISwapChain3_36(self: COpaquePointer?): UInt = method(self, 36).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiIDXGISwapChain3_37(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIDXGISwapChain3_38(self: COpaquePointer?, a0: Int): Int = method(self, 38).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDXGISwapChain3_39(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: Int, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Int, Int, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), a3, a4.toInt(), address(a5), address(a6))

open class IDXGISwapChain3(ptr: COpaquePointer) : IDXGISwapChain2(ptr) {
    fun GetCurrentBackBufferIndex(): UInt = abiIDXGISwapChain3_36(ptr)
    fun CheckColorSpaceSupport(ColorSpace: Int, pColorSpaceSupport: CPointer<*>?): Int = checkHresult(abiIDXGISwapChain3_37(ptr, ColorSpace, pColorSpaceSupport))
    fun CheckColorSpaceSupport(ColorSpace: Int, pColorSpaceSupport: CValuesRef<*>?): Int = memScoped { CheckColorSpaceSupport(ColorSpace, pColorSpaceSupport?.getPointer(this)) }
    fun SetColorSpace1(ColorSpace: Int): Int = checkHresult(abiIDXGISwapChain3_38(ptr, ColorSpace))
    fun ResizeBuffers1(BufferCount: UInt, Width: UInt, Height: UInt, Format: Int, SwapChainFlags: UInt, pCreationNodeMask: CPointer<*>?, ppPresentQueue: CPointer<*>?): Int = checkHresult(abiIDXGISwapChain3_39(ptr, BufferCount, Width, Height, Format, SwapChainFlags, pCreationNodeMask, ppPresentQueue))
    fun ResizeBuffers1(BufferCount: UInt, Width: UInt, Height: UInt, Format: Int, SwapChainFlags: UInt, pCreationNodeMask: CValuesRef<*>?, ppPresentQueue: CValuesRef<*>?): Int = memScoped { ResizeBuffers1(BufferCount, Width, Height, Format, SwapChainFlags, pCreationNodeMask?.getPointer(this), ppPresentQueue?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x94d99bdbu, 0xf1f8u, 0x4ab0u, 0xb2367da0170edab1uL)
    }
}

interface IDXGISwapChain3Impl : IDXGISwapChain2Impl {
    fun CheckColorSpaceSupport(ColorSpace: Int, pColorSpaceSupport: COpaquePointer?): Int
    fun SetColorSpace1(ColorSpace: Int): Int
    fun ResizeBuffers1(BufferCount: UInt, Width: UInt, Height: UInt, Format: Int, SwapChainFlags: UInt, pCreationNodeMask: COpaquePointer?, ppPresentQueue: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x94d99bdbu, 0xf1f8u, 0x4ab0u, 0xb2367da0170edab1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x94d99bdbu, 0xf1f8u, 0x4ab0u, 0xb2367da0170edab1uL), guidOf(0xa8be2ac4u, 0x199fu, 0x4946u, 0xb33179599fb98de7uL), guidOf(0x790a45f7u, 0xd42u, 0x4876u, 0x983a0a55cfe6f4aauL), guidOf(0x310d36a0u, 0xd2e7u, 0x4c0au, 0xaa046a9d23b8886auL), guidOf(0x3d3e0379u, 0xf9deu, 0x4d58u, 0xbb6c18d62992f1a6uL), guidOf(0xaec22fb8u, 0x76f3u, 0x4639u, 0x9be028eb43a67a2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain3Impl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain3Impl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain3Impl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain3Impl).GetParent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain3Impl).GetDevice(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IDXGISwapChain3Impl).Present(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain3Impl).GetBuffer(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain3Impl).SetFullscreenState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain3Impl).GetFullscreenState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain3Impl).GetDesc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: Int, a4: UInt -> implemented(self) { (it as IDXGISwapChain3Impl).ResizeBuffers(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain3Impl).ResizeTarget(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain3Impl).GetContainingOutput(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain3Impl).GetFrameStatistics(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain3Impl).GetLastPresentCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain3Impl).GetDesc1(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain3Impl).GetFullscreenDesc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain3Impl).GetHwnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain3Impl).GetCoreWindow(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain3Impl).Present1(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain3Impl).IsTemporaryMonoSupported() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain3Impl).GetRestrictToOutput(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain3Impl).SetBackgroundColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain3Impl).GetBackgroundColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDXGISwapChain3Impl).SetRotation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain3Impl).GetRotation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IDXGISwapChain3Impl).SetSourceSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain3Impl).GetSourceSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDXGISwapChain3Impl).SetMaximumFrameLatency(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain3Impl).GetMaximumFrameLatency(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain3Impl).SetMatrixTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain3Impl).GetMatrixTransform(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain3Impl).CheckColorSpaceSupport(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDXGISwapChain3Impl).SetColorSpace1(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: Int, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain3Impl).ResizeBuffers1(a0, a1, a2, a3, a4, a5, a6) } },
            ))
        }
    }
}

private fun abiIDXGISwapChain4_40(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

open class IDXGISwapChain4(ptr: COpaquePointer) : IDXGISwapChain3(ptr) {
    fun SetHDRMetaData(Type: Int, Size: UInt, pMetaData: CPointer<*>?): Int = checkHresult(abiIDXGISwapChain4_40(ptr, Type, Size, pMetaData))
    fun SetHDRMetaData(Type: Int, Size: UInt, pMetaData: CValuesRef<*>?): Int = memScoped { SetHDRMetaData(Type, Size, pMetaData?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d585d5au, 0xbd4au, 0x489eu, 0xb1f43dbcb6452ffbuL)
    }
}

interface IDXGISwapChain4Impl : IDXGISwapChain3Impl {
    fun SetHDRMetaData(Type: Int, Size: UInt, pMetaData: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d585d5au, 0xbd4au, 0x489eu, 0xb1f43dbcb6452ffbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3d585d5au, 0xbd4au, 0x489eu, 0xb1f43dbcb6452ffbuL), guidOf(0x94d99bdbu, 0xf1f8u, 0x4ab0u, 0xb2367da0170edab1uL), guidOf(0xa8be2ac4u, 0x199fu, 0x4946u, 0xb33179599fb98de7uL), guidOf(0x790a45f7u, 0xd42u, 0x4876u, 0x983a0a55cfe6f4aauL), guidOf(0x310d36a0u, 0xd2e7u, 0x4c0au, 0xaa046a9d23b8886auL), guidOf(0x3d3e0379u, 0xf9deu, 0x4d58u, 0xbb6c18d62992f1a6uL), guidOf(0xaec22fb8u, 0x76f3u, 0x4639u, 0x9be028eb43a67a2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain4Impl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain4Impl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain4Impl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain4Impl).GetParent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain4Impl).GetDevice(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IDXGISwapChain4Impl).Present(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain4Impl).GetBuffer(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain4Impl).SetFullscreenState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain4Impl).GetFullscreenState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain4Impl).GetDesc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: Int, a4: UInt -> implemented(self) { (it as IDXGISwapChain4Impl).ResizeBuffers(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain4Impl).ResizeTarget(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain4Impl).GetContainingOutput(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain4Impl).GetFrameStatistics(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain4Impl).GetLastPresentCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain4Impl).GetDesc1(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain4Impl).GetFullscreenDesc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain4Impl).GetHwnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain4Impl).GetCoreWindow(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain4Impl).Present1(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain4Impl).IsTemporaryMonoSupported() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain4Impl).GetRestrictToOutput(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain4Impl).SetBackgroundColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain4Impl).GetBackgroundColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDXGISwapChain4Impl).SetRotation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain4Impl).GetRotation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IDXGISwapChain4Impl).SetSourceSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain4Impl).GetSourceSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDXGISwapChain4Impl).SetMaximumFrameLatency(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain4Impl).GetMaximumFrameLatency(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain4Impl).SetMatrixTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain4Impl).GetMatrixTransform(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain4Impl).CheckColorSpaceSupport(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDXGISwapChain4Impl).SetColorSpace1(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: Int, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain4Impl).ResizeBuffers1(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain4Impl).SetHDRMetaData(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIDXGISwapChain5_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDXGISwapChain5_42(self: COpaquePointer?): Int = method(self, 42).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDXGISwapChain5_43(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: Int, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?, a7: Int): Int = method(self, 43).toCPointer<CFunction<(Long, Int, Int, Int, Int, Int, Long, Long, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), a3, a4.toInt(), address(a5), address(a6), a7)

open class IDXGISwapChain5(ptr: COpaquePointer) : IDXGISwapChain4(ptr) {
    fun GetDesc2(pDesc: CPointer<*>?): Int = checkHresult(abiIDXGISwapChain5_41(ptr, pDesc))
    fun GetDesc2(pDesc: CValuesRef<*>?): Int = memScoped { GetDesc2(pDesc?.getPointer(this)) }
    fun GetColorSpace1(): Int = abiIDXGISwapChain5_42(ptr)
    fun ResizeBuffers2(BufferCount: UInt, Width: UInt, Height: UInt, Format: Int, SwapChainFlags: UInt, pCreationNodeMask: CPointer<*>?, ppPresentQueue: CPointer<*>?, ColorSpace: Int): Int = checkHresult(abiIDXGISwapChain5_43(ptr, BufferCount, Width, Height, Format, SwapChainFlags, pCreationNodeMask, ppPresentQueue, ColorSpace))
    fun ResizeBuffers2(BufferCount: UInt, Width: UInt, Height: UInt, Format: Int, SwapChainFlags: UInt, pCreationNodeMask: CValuesRef<*>?, ppPresentQueue: CValuesRef<*>?, ColorSpace: Int): Int = memScoped { ResizeBuffers2(BufferCount, Width, Height, Format, SwapChainFlags, pCreationNodeMask?.getPointer(this), ppPresentQueue?.getPointer(this), ColorSpace) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9086bf22u, 0x9338u, 0x43bbu, 0x87ce7790b6438a7fuL)
    }
}

interface IDXGISwapChain5Impl : IDXGISwapChain4Impl {
    fun GetDesc2(pDesc: COpaquePointer?): Int
    fun GetColorSpace1(): Int
    fun ResizeBuffers2(BufferCount: UInt, Width: UInt, Height: UInt, Format: Int, SwapChainFlags: UInt, pCreationNodeMask: COpaquePointer?, ppPresentQueue: COpaquePointer?, ColorSpace: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9086bf22u, 0x9338u, 0x43bbu, 0x87ce7790b6438a7fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9086bf22u, 0x9338u, 0x43bbu, 0x87ce7790b6438a7fuL), guidOf(0x3d585d5au, 0xbd4au, 0x489eu, 0xb1f43dbcb6452ffbuL), guidOf(0x94d99bdbu, 0xf1f8u, 0x4ab0u, 0xb2367da0170edab1uL), guidOf(0xa8be2ac4u, 0x199fu, 0x4946u, 0xb33179599fb98de7uL), guidOf(0x790a45f7u, 0xd42u, 0x4876u, 0x983a0a55cfe6f4aauL), guidOf(0x310d36a0u, 0xd2e7u, 0x4c0au, 0xaa046a9d23b8886auL), guidOf(0x3d3e0379u, 0xf9deu, 0x4d58u, 0xbb6c18d62992f1a6uL), guidOf(0xaec22fb8u, 0x76f3u, 0x4639u, 0x9be028eb43a67a2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain5Impl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain5Impl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain5Impl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain5Impl).GetParent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain5Impl).GetDevice(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IDXGISwapChain5Impl).Present(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain5Impl).GetBuffer(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain5Impl).SetFullscreenState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain5Impl).GetFullscreenState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain5Impl).GetDesc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: Int, a4: UInt -> implemented(self) { (it as IDXGISwapChain5Impl).ResizeBuffers(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain5Impl).ResizeTarget(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain5Impl).GetContainingOutput(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain5Impl).GetFrameStatistics(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain5Impl).GetLastPresentCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain5Impl).GetDesc1(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain5Impl).GetFullscreenDesc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain5Impl).GetHwnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain5Impl).GetCoreWindow(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain5Impl).Present1(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain5Impl).IsTemporaryMonoSupported() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain5Impl).GetRestrictToOutput(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain5Impl).SetBackgroundColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain5Impl).GetBackgroundColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDXGISwapChain5Impl).SetRotation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain5Impl).GetRotation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IDXGISwapChain5Impl).SetSourceSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain5Impl).GetSourceSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDXGISwapChain5Impl).SetMaximumFrameLatency(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain5Impl).GetMaximumFrameLatency(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain5Impl).SetMatrixTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain5Impl).GetMatrixTransform(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain5Impl).CheckColorSpaceSupport(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDXGISwapChain5Impl).SetColorSpace1(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: Int, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain5Impl).ResizeBuffers1(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain5Impl).SetHDRMetaData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain5Impl).GetDesc2(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDXGISwapChain5Impl).GetColorSpace1() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: Int, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer?, a7: Int -> implemented(self) { (it as IDXGISwapChain5Impl).ResizeBuffers2(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiIDXGISwapChainMedia_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDXGISwapChainMedia_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDXGISwapChainMedia_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class IDXGISwapChainMedia(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetFrameStatisticsMedia(pStats: CPointer<*>?): Int = checkHresult(abiIDXGISwapChainMedia_3(ptr, pStats))
    fun GetFrameStatisticsMedia(pStats: CValuesRef<*>?): Int = memScoped { GetFrameStatisticsMedia(pStats?.getPointer(this)) }
    fun SetPresentDuration(Duration: UInt): Int = checkHresult(abiIDXGISwapChainMedia_4(ptr, Duration))
    fun CheckPresentDurationSupport(DesiredPresentDuration: UInt, pClosestSmallerPresentDuration: CPointer<*>?, pClosestLargerPresentDuration: CPointer<*>?): Int = checkHresult(abiIDXGISwapChainMedia_5(ptr, DesiredPresentDuration, pClosestSmallerPresentDuration, pClosestLargerPresentDuration))
    fun CheckPresentDurationSupport(DesiredPresentDuration: UInt, pClosestSmallerPresentDuration: CValuesRef<*>?, pClosestLargerPresentDuration: CValuesRef<*>?): Int = memScoped { CheckPresentDurationSupport(DesiredPresentDuration, pClosestSmallerPresentDuration?.getPointer(this), pClosestLargerPresentDuration?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdd95b90bu, 0xf05fu, 0x4f6au, 0xbd6525bfb264bd84uL)
    }
}

interface IDXGISwapChainMediaImpl {
    fun GetFrameStatisticsMedia(pStats: COpaquePointer?): Int
    fun SetPresentDuration(Duration: UInt): Int
    fun CheckPresentDurationSupport(DesiredPresentDuration: UInt, pClosestSmallerPresentDuration: COpaquePointer?, pClosestLargerPresentDuration: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdd95b90bu, 0xf05fu, 0x4f6au, 0xbd6525bfb264bd84uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdd95b90bu, 0xf05fu, 0x4f6au, 0xbd6525bfb264bd84uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDXGISwapChainMediaImpl).GetFrameStatisticsMedia(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDXGISwapChainMediaImpl).SetPresentDuration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDXGISwapChainMediaImpl).CheckPresentDurationSupport(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIDXGraphicsAnalysis_3(self: COpaquePointer?): Unit = method(self, 3).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiIDXGraphicsAnalysis_4(self: COpaquePointer?): Unit = method(self, 4).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

open class IDXGraphicsAnalysis(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun BeginCapture(): Unit = abiIDXGraphicsAnalysis_3(ptr)
    fun EndCapture(): Unit = abiIDXGraphicsAnalysis_4(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f251514u, 0x9d4du, 0x4902u, 0x9d6018988ab7d4b5uL)
    }
}

interface IDXGraphicsAnalysisImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f251514u, 0x9d4du, 0x4902u, 0x9d6018988ab7d4b5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9f251514u, 0x9d4du, 0x4902u, 0x9d6018988ab7d4b5uL)), listOf(
                null,
                null,
            ))
        }
    }
}

