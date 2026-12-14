@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.media.streaming

import kotlinx.cinterop.*
import windows.runtime.*

val DEVPKEY_Device_PacketWakeSupported: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x88ad39dbu, 0xd0cu, 0x4a38u, 0x84354043826b5c91uL).place(fmtid.ptr)
    pid = 0x0u
}

val DEVPKEY_Device_SendPacketWakeSupported: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x88ad39dbu, 0xd0cu, 0x4a38u, 0x84354043826b5c91uL).place(fmtid.ptr)
    pid = 0x1u
}

val DEVPKEY_Device_UDN: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x88ad39dbu, 0xd0cu, 0x4a38u, 0x84354043826b5c91uL).place(fmtid.ptr)
    pid = 0x6u
}

val DEVPKEY_Device_SupportsAudio: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x88ad39dbu, 0xd0cu, 0x4a38u, 0x84354043826b5c91uL).place(fmtid.ptr)
    pid = 0x8u
}

val DEVPKEY_Device_SupportsVideo: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x88ad39dbu, 0xd0cu, 0x4a38u, 0x84354043826b5c91uL).place(fmtid.ptr)
    pid = 0x9u
}

val DEVPKEY_Device_SupportsImages: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x88ad39dbu, 0xd0cu, 0x4a38u, 0x84354043826b5c91uL).place(fmtid.ptr)
    pid = 0xau
}

val DEVPKEY_Device_SinkProtocolInfo: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x88ad39dbu, 0xd0cu, 0x4a38u, 0x84354043826b5c91uL).place(fmtid.ptr)
    pid = 0xeu
}

val DEVPKEY_Device_DLNADOC: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x88ad39dbu, 0xd0cu, 0x4a38u, 0x84354043826b5c91uL).place(fmtid.ptr)
    pid = 0xfu
}

val DEVPKEY_Device_DLNACAP: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x88ad39dbu, 0xd0cu, 0x4a38u, 0x84354043826b5c91uL).place(fmtid.ptr)
    pid = 0x10u
}

val DEVPKEY_Device_SupportsSearch: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x88ad39dbu, 0xd0cu, 0x4a38u, 0x84354043826b5c91uL).place(fmtid.ptr)
    pid = 0x11u
}

val DEVPKEY_Device_SupportsMute: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x88ad39dbu, 0xd0cu, 0x4a38u, 0x84354043826b5c91uL).place(fmtid.ptr)
    pid = 0x12u
}

val DEVPKEY_Device_MaxVolume: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x88ad39dbu, 0xd0cu, 0x4a38u, 0x84354043826b5c91uL).place(fmtid.ptr)
    pid = 0x13u
}

val DEVPKEY_Device_SupportsSetNextAVT: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x88ad39dbu, 0xd0cu, 0x4a38u, 0x84354043826b5c91uL).place(fmtid.ptr)
    pid = 0x14u
}

val GUID_DEVINTERFACE_DMR: CValue<GUID> get() = guidOf(0xd0875fb4u, 0x2196u, 0x4c7au, 0xa63de416addd60a1uL)

val GUID_DEVINTERFACE_DMP: CValue<GUID> get() = guidOf(0x25b4e268u, 0x2a05u, 0x496eu, 0x803b266837fbda4buL)

val GUID_DEVINTERFACE_DMS: CValue<GUID> get() = guidOf(0xc96037aeu, 0xa558u, 0x4470u, 0xb432115a31b85553uL)

class CapturedMetadataExposureCompensation(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Flags: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Value: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class CapturedMetadataISOGains(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var AnalogGain: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var DigitalGain: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
}

class CapturedMetadataWhiteBalanceGains(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var R: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var G: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var B: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
}

class FaceCharacterization(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var BlinkScoreLeft: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var BlinkScoreRight: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var FacialExpression: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var FacialExpressionScore: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class FaceCharacterizationBlobHeader(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Count: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class FaceRectInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val Region: platform.windows.RECT get() = memberAt(0L)
    var confidenceLevel: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

class FaceRectInfoBlobHeader(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Count: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class HistogramBlobHeader(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Histograms: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class HistogramDataHeader(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ChannelMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Linear: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class HistogramGrid(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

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
    val Region: platform.windows.RECT get() = memberAt(8L)
}

class HistogramHeader(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Bins: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var FourCC: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ChannelMasks: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val Grid: HistogramGrid get() = memberAt(16L)
}

typealias MF_MEDIASOURCE_STATUS_INFO = Int

const val MF_MEDIASOURCE_STATUS_INFO_FULLYSUPPORTED: Int = 0

const val MF_MEDIASOURCE_STATUS_INFO_UNKNOWN: Int = 1

typealias MF_TRANSFER_VIDEO_FRAME_FLAGS = Int

const val MF_TRANSFER_VIDEO_FRAME_DEFAULT: Int = 0

const val MF_TRANSFER_VIDEO_FRAME_STRETCH: Int = 1

const val MF_TRANSFER_VIDEO_FRAME_IGNORE_PAR: Int = 2

class MetadataTimeStamps(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Device: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var Presentation: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
}

