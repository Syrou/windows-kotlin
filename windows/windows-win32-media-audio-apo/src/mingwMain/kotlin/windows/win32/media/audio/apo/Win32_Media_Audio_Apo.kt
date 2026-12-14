@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.media.audio.apo

import kotlinx.cinterop.*
import windows.runtime.*

class APOInitBaseStruct(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val clsid: GUID get() = memberAt(4L)
}

class APOInitSystemEffects(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val APOInit: APOInitBaseStruct get() = memberAt(0L)
    var pAPOEndpointProperties: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pAPOSystemEffectsProperties: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pReserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pDeviceCollection: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class APOInitSystemEffects2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    val APOInit: APOInitBaseStruct get() = memberAt(0L)
    var pAPOEndpointProperties: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pAPOSystemEffectsProperties: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pReserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pDeviceCollection: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var nSoftwareIoDeviceInCollection: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var nSoftwareIoConnectorIndex: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    val AudioProcessingMode: GUID get() = memberAt(64L)
    var InitializeForDiscoveryOnly: Int
        get() = memberAt<IntVar>(80L).value
        set(value) {
            memberAt<IntVar>(80L).value = value
        }
}

class APOInitSystemEffects3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    val APOInit: APOInitBaseStruct get() = memberAt(0L)
    var pAPOEndpointProperties: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pServiceProvider: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pDeviceCollection: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var nSoftwareIoDeviceInCollection: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var nSoftwareIoConnectorIndex: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    val AudioProcessingMode: GUID get() = memberAt(56L)
    var InitializeForDiscoveryOnly: Int
        get() = memberAt<IntVar>(72L).value
        set(value) {
            memberAt<IntVar>(72L).value = value
        }
}

typealias APO_BUFFER_FLAGS = Int

const val BUFFER_INVALID: Int = 0

const val BUFFER_VALID: Int = 1

const val BUFFER_SILENT: Int = 2

typealias APO_CONNECTION_BUFFER_TYPE = Int

const val APO_CONNECTION_BUFFER_TYPE_ALLOCATED: Int = 0

const val APO_CONNECTION_BUFFER_TYPE_EXTERNAL: Int = 1

const val APO_CONNECTION_BUFFER_TYPE_DEPENDANT: Int = 2

class APO_CONNECTION_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var pBuffer: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var u32MaxFrameCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pFormat: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var u32Signature: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class APO_CONNECTION_PROPERTY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pBuffer: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var u32ValidFrameCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var u32BufferFlags: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var u32Signature: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class APO_CONNECTION_PROPERTY_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val property: APO_CONNECTION_PROPERTY get() = memberAt(0L)
    var u64QPCTime: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
}

typealias APO_FLAG = Int

const val APO_FLAG_NONE: Int = 0

const val APO_FLAG_INPLACE: Int = 1

const val APO_FLAG_SAMPLESPERFRAME_MUST_MATCH: Int = 2

const val APO_FLAG_FRAMESPERSECOND_MUST_MATCH: Int = 4

const val APO_FLAG_BITSPERSAMPLE_MUST_MATCH: Int = 8

const val APO_FLAG_MIXER: Int = 16

const val APO_FLAG_DEFAULT: Int = 14

typealias APO_LOG_LEVEL = Int

const val APO_LOG_LEVEL_ALWAYS: Int = 0

const val APO_LOG_LEVEL_CRITICAL: Int = 1

const val APO_LOG_LEVEL_ERROR: Int = 2

const val APO_LOG_LEVEL_WARNING: Int = 3

const val APO_LOG_LEVEL_INFO: Int = 4

const val APO_LOG_LEVEL_VERBOSE: Int = 5

class APO_NOTIFICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(64, 8)

        val audioEndpointVolumeChange: AUDIO_ENDPOINT_VOLUME_CHANGE_NOTIFICATION get() = memberAt(0L)
        val audioEndpointPropertyChange: AUDIO_ENDPOINT_PROPERTY_CHANGE_NOTIFICATION get() = memberAt(0L)
        val audioSystemEffectsPropertyChange: AUDIO_SYSTEMEFFECTS_PROPERTY_CHANGE_NOTIFICATION get() = memberAt(0L)
        val audioEndpointVolumeChange2: AUDIO_ENDPOINT_VOLUME_CHANGE_NOTIFICATION2 get() = memberAt(0L)
        var deviceOrientation: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        val audioMicrophoneBoostChange: AUDIO_MICROPHONE_BOOST_NOTIFICATION get() = memberAt(0L)
        val audioEnvironmentChange: AUDIO_ENVIRONMENT_STATE_CHANGE_NOTIFICATION get() = memberAt(0L)
    }

    var type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

class APO_NOTIFICATION_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(24, 8)

        val audioEndpointVolume: AUDIO_ENDPOINT_VOLUME_APO_NOTIFICATION_DESCRIPTOR get() = memberAt(0L)
        val audioEndpointPropertyChange: AUDIO_ENDPOINT_PROPERTY_CHANGE_APO_NOTIFICATION_DESCRIPTOR get() = memberAt(0L)
        val audioSystemEffectsPropertyChange: AUDIO_SYSTEMEFFECTS_PROPERTY_CHANGE_APO_NOTIFICATION_DESCRIPTOR get() = memberAt(0L)
        val audioMicrophoneBoost: AUDIO_MICROPHONE_BOOST_APO_NOTIFICATION_DESCRIPTOR get() = memberAt(0L)
    }

    var type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

typealias APO_NOTIFICATION_TYPE = Int

const val APO_NOTIFICATION_TYPE_NONE: Int = 0

const val APO_NOTIFICATION_TYPE_ENDPOINT_VOLUME: Int = 1

const val APO_NOTIFICATION_TYPE_ENDPOINT_PROPERTY_CHANGE: Int = 2

const val APO_NOTIFICATION_TYPE_SYSTEM_EFFECTS_PROPERTY_CHANGE: Int = 3

const val APO_NOTIFICATION_TYPE_ENDPOINT_VOLUME2: Int = 4

const val APO_NOTIFICATION_TYPE_DEVICE_ORIENTATION: Int = 5

const val APO_NOTIFICATION_TYPE_MICROPHONE_BOOST: Int = 6

const val APO_NOTIFICATION_TYPE_AUDIO_ENVIRONMENT_STATE_CHANGE: Int = 7

typealias APO_REFERENCE_STREAM_PROPERTIES = Int

const val APO_REFERENCE_STREAM_PROPERTIES_NONE: Int = 0

const val APO_REFERENCE_STREAM_PROPERTIES_POST_VOLUME_LOOPBACK: Int = 1

class APO_REG_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1092, 4)

    val clsid: GUID get() = memberAt(0L)
    var Flags: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    val szFriendlyName: CPointer<UShortVar> get() = arrayMemberAt(20L)
    val szCopyrightInfo: CPointer<UShortVar> get() = arrayMemberAt(532L)
    var u32MajorVersion: UInt
        get() = memberAt<UIntVar>(1044L).value
        set(value) {
            memberAt<UIntVar>(1044L).value = value
        }
    var u32MinorVersion: UInt
        get() = memberAt<UIntVar>(1048L).value
        set(value) {
            memberAt<UIntVar>(1048L).value = value
        }
    var u32MinInputConnections: UInt
        get() = memberAt<UIntVar>(1052L).value
        set(value) {
            memberAt<UIntVar>(1052L).value = value
        }
    var u32MaxInputConnections: UInt
        get() = memberAt<UIntVar>(1056L).value
        set(value) {
            memberAt<UIntVar>(1056L).value = value
        }
    var u32MinOutputConnections: UInt
        get() = memberAt<UIntVar>(1060L).value
        set(value) {
            memberAt<UIntVar>(1060L).value = value
        }
    var u32MaxOutputConnections: UInt
        get() = memberAt<UIntVar>(1064L).value
        set(value) {
            memberAt<UIntVar>(1064L).value = value
        }
    var u32MaxInstances: UInt
        get() = memberAt<UIntVar>(1068L).value
        set(value) {
            memberAt<UIntVar>(1068L).value = value
        }
    var u32NumAPOInterfaces: UInt
        get() = memberAt<UIntVar>(1072L).value
        set(value) {
            memberAt<UIntVar>(1072L).value = value
        }
    val iidAPOInterfaceList: CPointer<GUID> get() = arrayMemberAt(1076L)
}

class AUDIO_ENDPOINT_PROPERTY_CHANGE_APO_NOTIFICATION_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var device: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class AUDIO_ENDPOINT_PROPERTY_CHANGE_NOTIFICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var endpoint: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var propertyStore: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val propertyKey: platform.windows.PROPERTYKEY get() = memberAt(16L)
}

class AUDIO_ENDPOINT_VOLUME_APO_NOTIFICATION_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var device: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class AUDIO_ENDPOINT_VOLUME_CHANGE_NOTIFICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var endpoint: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var volume: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class AUDIO_ENDPOINT_VOLUME_CHANGE_NOTIFICATION2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var endpoint: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var volume: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class AUDIO_ENVIRONMENT_STATE_CHANGE_NOTIFICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var propertyStore: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val propertyKey: platform.windows.PROPERTYKEY get() = memberAt(8L)
}

typealias AUDIO_FLOW_TYPE = Int

const val AUDIO_FLOW_PULL: Int = 0

const val AUDIO_FLOW_PUSH: Int = 1

class AUDIO_MICROPHONE_BOOST_APO_NOTIFICATION_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var device: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class AUDIO_MICROPHONE_BOOST_NOTIFICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var endpoint: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val eventContext: GUID get() = memberAt(8L)
    var microphoneBoostEnabled: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var levelInDb: Float
        get() = memberAt<FloatVar>(28L).value
        set(value) {
            memberAt<FloatVar>(28L).value = value
        }
    var levelMinInDb: Float
        get() = memberAt<FloatVar>(32L).value
        set(value) {
            memberAt<FloatVar>(32L).value = value
        }
    var levelMaxInDb: Float
        get() = memberAt<FloatVar>(36L).value
        set(value) {
            memberAt<FloatVar>(36L).value = value
        }
    var levelStepInDb: Float
        get() = memberAt<FloatVar>(40L).value
        set(value) {
            memberAt<FloatVar>(40L).value = value
        }
    var muteSupported: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var mute: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
}

class AUDIO_SYSTEMEFFECT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val id: GUID get() = memberAt(0L)
    var canSetState: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var state: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
}

class AUDIO_SYSTEMEFFECTS_PROPERTY_CHANGE_APO_NOTIFICATION_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var device: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val propertyStoreContext: GUID get() = memberAt(8L)
}

class AUDIO_SYSTEMEFFECTS_PROPERTY_CHANGE_NOTIFICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var endpoint: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val propertyStoreContext: GUID get() = memberAt(8L)
    var propertyStoreType: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var propertyStore: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    val propertyKey: platform.windows.PROPERTYKEY get() = memberAt(40L)
}

typealias AUDIO_SYSTEMEFFECT_STATE = Int

const val AUDIO_SYSTEMEFFECT_STATE_OFF: Int = 0

const val AUDIO_SYSTEMEFFECT_STATE_ON: Int = 1

class AUDIO_VOLUME_NOTIFICATION_DATA2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var notificationData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var masterVolumeInDb: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var volumeMinInDb: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
    var volumeMaxInDb: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
    var volumeIncrementInDb: Float
        get() = memberAt<FloatVar>(20L).value
        set(value) {
            memberAt<FloatVar>(20L).value = value
        }
    var step: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var stepCount: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    val channelVolumesInDb: CPointer<FloatVar> get() = arrayMemberAt(32L)
}

class AcousticEchoCanceller_Reference_Input(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    val apoInitSystemEffects: APOInitSystemEffects3 get() = memberAt(0L)
    var streamProperties: Int
        get() = memberAt<IntVar>(80L).value
        set(value) {
            memberAt<IntVar>(80L).value = value
        }
}

const val APOERR_ALREADY_INITIALIZED: Int = -2005073919

const val APOERR_NOT_INITIALIZED: Int = -2005073918

const val APOERR_FORMAT_NOT_SUPPORTED: Int = -2005073917

const val APOERR_INVALID_APO_CLSID: Int = -2005073916

const val APOERR_BUFFERS_OVERLAP: Int = -2005073915

const val APOERR_ALREADY_UNLOCKED: Int = -2005073914

const val APOERR_NUM_CONNECTIONS_INVALID: Int = -2005073913

const val APOERR_INVALID_OUTPUT_MAXFRAMECOUNT: Int = -2005073912

const val APOERR_INVALID_CONNECTION_FORMAT: Int = -2005073911

const val APOERR_APO_LOCKED: Int = -2005073910

const val APOERR_INVALID_COEFFCOUNT: Int = -2005073909

const val APOERR_INVALID_COEFFICIENT: Int = -2005073908

const val APOERR_INVALID_CURVE_PARAM: Int = -2005073907

const val APOERR_INVALID_INPUTID: Int = -2005073906

const val AUDIO_MIN_FRAMERATE: Double = 10.0

const val AUDIO_MAX_FRAMERATE: Double = 384000.0

const val AUDIO_MIN_CHANNELS: UInt = 0x1u

const val AUDIO_MAX_CHANNELS: UInt = 0x1000u

val PKEY_FX_Association: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd04e05a6u, 0x594bu, 0x4fb6u, 0xa80d01af5eed7d1duL).place(fmtid.ptr.reinterpret())
    pid = 0x0u
}

val PKEY_FX_PreMixEffectClsid: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd04e05a6u, 0x594bu, 0x4fb6u, 0xa80d01af5eed7d1duL).place(fmtid.ptr.reinterpret())
    pid = 0x1u
}

val PKEY_FX_PostMixEffectClsid: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd04e05a6u, 0x594bu, 0x4fb6u, 0xa80d01af5eed7d1duL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_FX_UserInterfaceClsid: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd04e05a6u, 0x594bu, 0x4fb6u, 0xa80d01af5eed7d1duL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_FX_FriendlyName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd04e05a6u, 0x594bu, 0x4fb6u, 0xa80d01af5eed7d1duL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_FX_StreamEffectClsid: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd04e05a6u, 0x594bu, 0x4fb6u, 0xa80d01af5eed7d1duL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_FX_ModeEffectClsid: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd04e05a6u, 0x594bu, 0x4fb6u, 0xa80d01af5eed7d1duL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_FX_EndpointEffectClsid: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd04e05a6u, 0x594bu, 0x4fb6u, 0xa80d01af5eed7d1duL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val PKEY_FX_KeywordDetector_StreamEffectClsid: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd04e05a6u, 0x594bu, 0x4fb6u, 0xa80d01af5eed7d1duL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val PKEY_FX_KeywordDetector_ModeEffectClsid: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd04e05a6u, 0x594bu, 0x4fb6u, 0xa80d01af5eed7d1duL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val PKEY_FX_KeywordDetector_EndpointEffectClsid: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd04e05a6u, 0x594bu, 0x4fb6u, 0xa80d01af5eed7d1duL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val PKEY_FX_Offload_StreamEffectClsid: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd04e05a6u, 0x594bu, 0x4fb6u, 0xa80d01af5eed7d1duL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val PKEY_FX_Offload_ModeEffectClsid: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd04e05a6u, 0x594bu, 0x4fb6u, 0xa80d01af5eed7d1duL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

val PKEY_CompositeFX_StreamEffectClsid: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd04e05a6u, 0x594bu, 0x4fb6u, 0xa80d01af5eed7d1duL).place(fmtid.ptr.reinterpret())
    pid = 0xdu
}

val PKEY_CompositeFX_ModeEffectClsid: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd04e05a6u, 0x594bu, 0x4fb6u, 0xa80d01af5eed7d1duL).place(fmtid.ptr.reinterpret())
    pid = 0xeu
}

val PKEY_CompositeFX_EndpointEffectClsid: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd04e05a6u, 0x594bu, 0x4fb6u, 0xa80d01af5eed7d1duL).place(fmtid.ptr.reinterpret())
    pid = 0xfu
}

val PKEY_CompositeFX_KeywordDetector_StreamEffectClsid: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd04e05a6u, 0x594bu, 0x4fb6u, 0xa80d01af5eed7d1duL).place(fmtid.ptr.reinterpret())
    pid = 0x10u
}

val PKEY_CompositeFX_KeywordDetector_ModeEffectClsid: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd04e05a6u, 0x594bu, 0x4fb6u, 0xa80d01af5eed7d1duL).place(fmtid.ptr.reinterpret())
    pid = 0x11u
}

val PKEY_CompositeFX_KeywordDetector_EndpointEffectClsid: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd04e05a6u, 0x594bu, 0x4fb6u, 0xa80d01af5eed7d1duL).place(fmtid.ptr.reinterpret())
    pid = 0x12u
}

val PKEY_CompositeFX_Offload_StreamEffectClsid: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd04e05a6u, 0x594bu, 0x4fb6u, 0xa80d01af5eed7d1duL).place(fmtid.ptr.reinterpret())
    pid = 0x13u
}

val PKEY_CompositeFX_Offload_ModeEffectClsid: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd04e05a6u, 0x594bu, 0x4fb6u, 0xa80d01af5eed7d1duL).place(fmtid.ptr.reinterpret())
    pid = 0x14u
}

val PKEY_FX_SupportAppLauncher: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd04e05a6u, 0x594bu, 0x4fb6u, 0xa80d01af5eed7d1duL).place(fmtid.ptr.reinterpret())
    pid = 0x15u
}

val PKEY_FX_SupportedFormats: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd04e05a6u, 0x594bu, 0x4fb6u, 0xa80d01af5eed7d1duL).place(fmtid.ptr.reinterpret())
    pid = 0x16u
}

val PKEY_FX_Enumerator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd04e05a6u, 0x594bu, 0x4fb6u, 0xa80d01af5eed7d1duL).place(fmtid.ptr.reinterpret())
    pid = 0x17u
}

val PKEY_FX_VersionMajor: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd04e05a6u, 0x594bu, 0x4fb6u, 0xa80d01af5eed7d1duL).place(fmtid.ptr.reinterpret())
    pid = 0x18u
}

val PKEY_FX_VersionMinor: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd04e05a6u, 0x594bu, 0x4fb6u, 0xa80d01af5eed7d1duL).place(fmtid.ptr.reinterpret())
    pid = 0x19u
}

val PKEY_FX_Author: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd04e05a6u, 0x594bu, 0x4fb6u, 0xa80d01af5eed7d1duL).place(fmtid.ptr.reinterpret())
    pid = 0x1au
}

val PKEY_FX_ObjectId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd04e05a6u, 0x594bu, 0x4fb6u, 0xa80d01af5eed7d1duL).place(fmtid.ptr.reinterpret())
    pid = 0x1bu
}

val PKEY_FX_State: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd04e05a6u, 0x594bu, 0x4fb6u, 0xa80d01af5eed7d1duL).place(fmtid.ptr.reinterpret())
    pid = 0x1cu
}

val PKEY_FX_EffectPackSchema_Version: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd04e05a6u, 0x594bu, 0x4fb6u, 0xa80d01af5eed7d1duL).place(fmtid.ptr.reinterpret())
    pid = 0x1du
}

val PKEY_FX_ApplyToBluetooth: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd04e05a6u, 0x594bu, 0x4fb6u, 0xa80d01af5eed7d1duL).place(fmtid.ptr.reinterpret())
    pid = 0x1eu
}

val PKEY_FX_ApplyToUsb: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd04e05a6u, 0x594bu, 0x4fb6u, 0xa80d01af5eed7d1duL).place(fmtid.ptr.reinterpret())
    pid = 0x1fu
}

val PKEY_FX_ApplyToRender: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd04e05a6u, 0x594bu, 0x4fb6u, 0xa80d01af5eed7d1duL).place(fmtid.ptr.reinterpret())
    pid = 0x20u
}

val PKEY_FX_ApplyToCapture: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd04e05a6u, 0x594bu, 0x4fb6u, 0xa80d01af5eed7d1duL).place(fmtid.ptr.reinterpret())
    pid = 0x21u
}

val PKEY_FX_RequestSetAsDefault: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd04e05a6u, 0x594bu, 0x4fb6u, 0xa80d01af5eed7d1duL).place(fmtid.ptr.reinterpret())
    pid = 0x22u
}

val PKEY_FX_RequestSetAsDefaultPriority: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd04e05a6u, 0x594bu, 0x4fb6u, 0xa80d01af5eed7d1duL).place(fmtid.ptr.reinterpret())
    pid = 0x23u
}

val PKEY_FX_OEM_Preferred_EffectPack_Id: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd04e05a6u, 0x594bu, 0x4fb6u, 0xa80d01af5eed7d1duL).place(fmtid.ptr.reinterpret())
    pid = 0x24u
}

val PKEY_SFX_ProcessingModes_Supported_For_Streaming: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd3993a3fu, 0x99c2u, 0x4402u, 0xb5eca92a0367664buL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_MFX_ProcessingModes_Supported_For_Streaming: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd3993a3fu, 0x99c2u, 0x4402u, 0xb5eca92a0367664buL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_EFX_ProcessingModes_Supported_For_Streaming: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd3993a3fu, 0x99c2u, 0x4402u, 0xb5eca92a0367664buL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val PKEY_SFX_KeywordDetector_ProcessingModes_Supported_For_Streaming: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd3993a3fu, 0x99c2u, 0x4402u, 0xb5eca92a0367664buL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val PKEY_MFX_KeywordDetector_ProcessingModes_Supported_For_Streaming: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd3993a3fu, 0x99c2u, 0x4402u, 0xb5eca92a0367664buL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val PKEY_EFX_KeywordDetector_ProcessingModes_Supported_For_Streaming: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd3993a3fu, 0x99c2u, 0x4402u, 0xb5eca92a0367664buL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val PKEY_SFX_Offload_ProcessingModes_Supported_For_Streaming: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd3993a3fu, 0x99c2u, 0x4402u, 0xb5eca92a0367664buL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val PKEY_MFX_Offload_ProcessingModes_Supported_For_Streaming: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd3993a3fu, 0x99c2u, 0x4402u, 0xb5eca92a0367664buL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

val PKEY_APO_SWFallback_ProcessingModes: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd3993a3fu, 0x99c2u, 0x4402u, 0xb5eca92a0367664buL).place(fmtid.ptr.reinterpret())
    pid = 0xdu
}

val PKEY_FX_EffectPack_Schema_V1: CValue<GUID> get() = guidOf(0x7abf23d9u, 0x727eu, 0x4d0bu, 0x86a3dd501d260001uL)

val SID_AudioProcessingObjectRTQueue: CValue<GUID> get() = guidOf(0x458c1a1fu, 0x6899u, 0x4c12u, 0x99ace2e6ac253104uL)

val SID_AudioProcessingObjectLoggingService: CValue<GUID> get() = guidOf(0x8b8008afu, 0x9f9u, 0x456eu, 0xa173bdb58499bce7uL)

val PKEY_AudioEnvironment_SpatialAudioActive: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4afb7b88u, 0xa653u, 0x44a5u, 0x99db687fd74af0bbuL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

const val AUDIOMEDIATYPE_EQUAL_FORMAT_TYPES: UInt = 0x2u

const val AUDIOMEDIATYPE_EQUAL_FORMAT_DATA: UInt = 0x4u

const val AUDIOMEDIATYPE_EQUAL_FORMAT_USER_DATA: UInt = 0x8u

class AudioFXExtensionParams(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var AddPageParam: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var pwstrEndpointID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pFxProperties: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias DEVICE_ORIENTATION_TYPE = Int

const val DEVICE_NOT_ROTATED: Int = 0

const val DEVICE_ROTATED_90_DEGREES_CLOCKWISE: Int = 1

const val DEVICE_ROTATED_180_DEGREES_CLOCKWISE: Int = 2

const val DEVICE_ROTATED_270_DEGREES_CLOCKWISE: Int = 3

typealias EAudioConstriction = Int

const val eAudioConstrictionOff: Int = 0

const val eAudioConstriction48_16: Int = 1

const val eAudioConstriction44_16: Int = 2

const val eAudioConstriction14_14: Int = 3

const val eAudioConstrictionMute: Int = 4

open class IApoAcousticEchoCancellation(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x25385759u, 0x3236u, 0x4101u, 0xa94325693dfb5d2duL)
    }
}

interface IApoAcousticEchoCancellationImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x25385759u, 0x3236u, 0x4101u, 0xa94325693dfb5d2duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x25385759u, 0x3236u, 0x4101u, 0xa94325693dfb5d2duL)), listOf(
            ))
        }
    }
}

private fun abiIApoAcousticEchoCancellation2_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IApoAcousticEchoCancellation2(ptr: COpaquePointer) : IApoAcousticEchoCancellation(ptr) {
    fun GetDesiredReferenceStreamProperties(pProperties: CPointer<*>?): Int = checkHresult(abiIApoAcousticEchoCancellation2_3(ptr, pProperties))
    fun GetDesiredReferenceStreamProperties(pProperties: CValuesRef<*>?): Int = memScoped { GetDesiredReferenceStreamProperties(pProperties?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf235855fu, 0xf06du, 0x45b3u, 0xa63fee4b71509dc2uL)
    }
}

interface IApoAcousticEchoCancellation2Impl : IApoAcousticEchoCancellationImpl {
    fun GetDesiredReferenceStreamProperties(pProperties: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf235855fu, 0xf06du, 0x45b3u, 0xa63fee4b71509dc2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf235855fu, 0xf06du, 0x45b3u, 0xa63fee4b71509dc2uL), guidOf(0x25385759u, 0x3236u, 0x4101u, 0xa94325693dfb5d2duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IApoAcousticEchoCancellation2Impl).GetDesiredReferenceStreamProperties(a0) } },
            ))
        }
    }
}

private fun abiIApoAuxiliaryInputConfiguration_3(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3))

private fun abiIApoAuxiliaryInputConfiguration_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIApoAuxiliaryInputConfiguration_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IApoAuxiliaryInputConfiguration(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddAuxiliaryInput(dwInputId: UInt, cbDataSize: UInt, pbyData: CPointer<*>?, pInputConnection: CPointer<*>?): Int = checkHresult(abiIApoAuxiliaryInputConfiguration_3(ptr, dwInputId, cbDataSize, pbyData, pInputConnection))
    fun AddAuxiliaryInput(dwInputId: UInt, cbDataSize: UInt, pbyData: CValuesRef<*>?, pInputConnection: CValuesRef<*>?): Int = memScoped { AddAuxiliaryInput(dwInputId, cbDataSize, pbyData?.getPointer(this), pInputConnection?.getPointer(this)) }
    fun RemoveAuxiliaryInput(dwInputId: UInt): Int = checkHresult(abiIApoAuxiliaryInputConfiguration_4(ptr, dwInputId))
    fun IsInputFormatSupported(pRequestedInputFormat: CPointer<*>?, ppSupportedInputFormat: CPointer<*>?): Int = checkHresult(abiIApoAuxiliaryInputConfiguration_5(ptr, pRequestedInputFormat, ppSupportedInputFormat))
    fun IsInputFormatSupported(pRequestedInputFormat: CValuesRef<*>?, ppSupportedInputFormat: CValuesRef<*>?): Int = memScoped { IsInputFormatSupported(pRequestedInputFormat?.getPointer(this), ppSupportedInputFormat?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4ceb0aabu, 0xfa19u, 0x48edu, 0xa85787771ae1b768uL)
    }
}

interface IApoAuxiliaryInputConfigurationImpl {
    fun AddAuxiliaryInput(dwInputId: UInt, cbDataSize: UInt, pbyData: COpaquePointer?, pInputConnection: COpaquePointer?): Int
    fun RemoveAuxiliaryInput(dwInputId: UInt): Int
    fun IsInputFormatSupported(pRequestedInputFormat: COpaquePointer?, ppSupportedInputFormat: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4ceb0aabu, 0xfa19u, 0x48edu, 0xa85787771ae1b768uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4ceb0aabu, 0xfa19u, 0x48edu, 0xa85787771ae1b768uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IApoAuxiliaryInputConfigurationImpl).AddAuxiliaryInput(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IApoAuxiliaryInputConfigurationImpl).RemoveAuxiliaryInput(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IApoAuxiliaryInputConfigurationImpl).IsInputFormatSupported(a0, a1) } },
            ))
        }
    }
}

private fun abiIApoAuxiliaryInputRT_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Unit = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Unit>>()!!(address(self), a0.toInt(), address(a1))

open class IApoAuxiliaryInputRT(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AcceptInput(dwInputId: UInt, pInputConnection: CPointer<*>?): Unit = abiIApoAuxiliaryInputRT_3(ptr, dwInputId, pInputConnection)
    fun AcceptInput(dwInputId: UInt, pInputConnection: CValuesRef<*>?): Unit = memScoped { AcceptInput(dwInputId, pInputConnection?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf851809cu, 0xc177u, 0x49a0u, 0xb1b2b66f017943abuL)
    }
}

interface IApoAuxiliaryInputRTImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf851809cu, 0xc177u, 0x49a0u, 0xb1b2b66f017943abuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf851809cu, 0xc177u, 0x49a0u, 0xb1b2b66f017943abuL)), listOf(
                null,
            ))
        }
    }
}

private fun abiIAudioDeviceModulesClient_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAudioDeviceModulesClient(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetAudioDeviceModulesManager(pAudioDeviceModulesManager: CPointer<*>?): Int = checkHresult(abiIAudioDeviceModulesClient_3(ptr, pAudioDeviceModulesManager))
    fun SetAudioDeviceModulesManager(pAudioDeviceModulesManager: CValuesRef<*>?): Int = memScoped { SetAudioDeviceModulesManager(pAudioDeviceModulesManager?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98f37dacu, 0xd0b6u, 0x49f5u, 0x896aaa4d169a4c48uL)
    }
}

interface IAudioDeviceModulesClientImpl {
    fun SetAudioDeviceModulesManager(pAudioDeviceModulesManager: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98f37dacu, 0xd0b6u, 0x49f5u, 0x896aaa4d169a4c48uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x98f37dacu, 0xd0b6u, 0x49f5u, 0x896aaa4d169a4c48uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioDeviceModulesClientImpl).SetAudioDeviceModulesManager(a0) } },
            ))
        }
    }
}

private fun abiIAudioMediaType_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioMediaType_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAudioMediaType_5(self: COpaquePointer?): COpaquePointer? = method(self, 5).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

private fun abiIAudioMediaType_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAudioMediaType(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun IsCompressedFormat(pfCompressed: CPointer<*>?): Int = checkHresult(abiIAudioMediaType_3(ptr, pfCompressed))
    fun IsCompressedFormat(pfCompressed: CValuesRef<*>?): Int = memScoped { IsCompressedFormat(pfCompressed?.getPointer(this)) }
    fun IsEqual(pIAudioType: CPointer<*>?, pdwFlags: CPointer<*>?): Int = checkHresult(abiIAudioMediaType_4(ptr, pIAudioType, pdwFlags))
    fun IsEqual(pIAudioType: CValuesRef<*>?, pdwFlags: CValuesRef<*>?): Int = memScoped { IsEqual(pIAudioType?.getPointer(this), pdwFlags?.getPointer(this)) }
    fun GetAudioFormat(): COpaquePointer? = abiIAudioMediaType_5(ptr)
    fun GetUncompressedAudioFormat(pUncompressedAudioFormat: CPointer<*>?): Int = checkHresult(abiIAudioMediaType_6(ptr, pUncompressedAudioFormat))
    fun GetUncompressedAudioFormat(pUncompressedAudioFormat: CValuesRef<*>?): Int = memScoped { GetUncompressedAudioFormat(pUncompressedAudioFormat?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4e997f73u, 0xb71fu, 0x4798u, 0x873bed7dfcf15b4duL)
    }
}

interface IAudioMediaTypeImpl {
    fun IsCompressedFormat(pfCompressed: COpaquePointer?): Int
    fun IsEqual(pIAudioType: COpaquePointer?, pdwFlags: COpaquePointer?): Int
    fun GetUncompressedAudioFormat(pUncompressedAudioFormat: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4e997f73u, 0xb71fu, 0x4798u, 0x873bed7dfcf15b4duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4e997f73u, 0xb71fu, 0x4798u, 0x873bed7dfcf15b4duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioMediaTypeImpl).IsCompressedFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAudioMediaTypeImpl).IsEqual(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioMediaTypeImpl).GetUncompressedAudioFormat(a0) } },
            ))
        }
    }
}

private fun abiIAudioProcessingObject_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAudioProcessingObject_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioProcessingObject_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioProcessingObject_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIAudioProcessingObject_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIAudioProcessingObject_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIAudioProcessingObject_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAudioProcessingObject(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Reset(): Int = checkHresult(abiIAudioProcessingObject_3(ptr))
    fun GetLatency(pTime: CPointer<*>?): Int = checkHresult(abiIAudioProcessingObject_4(ptr, pTime))
    fun GetLatency(pTime: CValuesRef<*>?): Int = memScoped { GetLatency(pTime?.getPointer(this)) }
    fun GetRegistrationProperties(ppRegProps: CPointer<*>?): Int = checkHresult(abiIAudioProcessingObject_5(ptr, ppRegProps))
    fun GetRegistrationProperties(ppRegProps: CValuesRef<*>?): Int = memScoped { GetRegistrationProperties(ppRegProps?.getPointer(this)) }
    fun Initialize(cbDataSize: UInt, pbyData: CPointer<*>?): Int = checkHresult(abiIAudioProcessingObject_6(ptr, cbDataSize, pbyData))
    fun Initialize(cbDataSize: UInt, pbyData: CValuesRef<*>?): Int = memScoped { Initialize(cbDataSize, pbyData?.getPointer(this)) }
    fun IsInputFormatSupported(pOppositeFormat: CPointer<*>?, pRequestedInputFormat: CPointer<*>?, ppSupportedInputFormat: CPointer<*>?): Int = checkHresult(abiIAudioProcessingObject_7(ptr, pOppositeFormat, pRequestedInputFormat, ppSupportedInputFormat))
    fun IsInputFormatSupported(pOppositeFormat: CValuesRef<*>?, pRequestedInputFormat: CValuesRef<*>?, ppSupportedInputFormat: CValuesRef<*>?): Int = memScoped { IsInputFormatSupported(pOppositeFormat?.getPointer(this), pRequestedInputFormat?.getPointer(this), ppSupportedInputFormat?.getPointer(this)) }
    fun IsOutputFormatSupported(pOppositeFormat: CPointer<*>?, pRequestedOutputFormat: CPointer<*>?, ppSupportedOutputFormat: CPointer<*>?): Int = checkHresult(abiIAudioProcessingObject_8(ptr, pOppositeFormat, pRequestedOutputFormat, ppSupportedOutputFormat))
    fun IsOutputFormatSupported(pOppositeFormat: CValuesRef<*>?, pRequestedOutputFormat: CValuesRef<*>?, ppSupportedOutputFormat: CValuesRef<*>?): Int = memScoped { IsOutputFormatSupported(pOppositeFormat?.getPointer(this), pRequestedOutputFormat?.getPointer(this), ppSupportedOutputFormat?.getPointer(this)) }
    fun GetInputChannelCount(pu32ChannelCount: CPointer<*>?): Int = checkHresult(abiIAudioProcessingObject_9(ptr, pu32ChannelCount))
    fun GetInputChannelCount(pu32ChannelCount: CValuesRef<*>?): Int = memScoped { GetInputChannelCount(pu32ChannelCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd7f2b29u, 0x24d0u, 0x4b5cu, 0xb177592c39f9ca10uL)
    }
}

interface IAudioProcessingObjectImpl {
    fun Reset(): Int
    fun GetLatency(pTime: COpaquePointer?): Int
    fun GetRegistrationProperties(ppRegProps: COpaquePointer?): Int
    fun Initialize(cbDataSize: UInt, pbyData: COpaquePointer?): Int
    fun IsInputFormatSupported(pOppositeFormat: COpaquePointer?, pRequestedInputFormat: COpaquePointer?, ppSupportedInputFormat: COpaquePointer?): Int
    fun IsOutputFormatSupported(pOppositeFormat: COpaquePointer?, pRequestedOutputFormat: COpaquePointer?, ppSupportedOutputFormat: COpaquePointer?): Int
    fun GetInputChannelCount(pu32ChannelCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd7f2b29u, 0x24d0u, 0x4b5cu, 0xb177592c39f9ca10uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfd7f2b29u, 0x24d0u, 0x4b5cu, 0xb177592c39f9ca10uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAudioProcessingObjectImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioProcessingObjectImpl).GetLatency(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioProcessingObjectImpl).GetRegistrationProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IAudioProcessingObjectImpl).Initialize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAudioProcessingObjectImpl).IsInputFormatSupported(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAudioProcessingObjectImpl).IsOutputFormatSupported(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioProcessingObjectImpl).GetInputChannelCount(a0) } },
            ))
        }
    }
}

private fun abiIAudioProcessingObjectConfiguration_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3))

private fun abiIAudioProcessingObjectConfiguration_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IAudioProcessingObjectConfiguration(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun LockForProcess(u32NumInputConnections: UInt, ppInputConnections: CPointer<*>?, u32NumOutputConnections: UInt, ppOutputConnections: CPointer<*>?): Int = checkHresult(abiIAudioProcessingObjectConfiguration_3(ptr, u32NumInputConnections, ppInputConnections, u32NumOutputConnections, ppOutputConnections))
    fun LockForProcess(u32NumInputConnections: UInt, ppInputConnections: CValuesRef<*>?, u32NumOutputConnections: UInt, ppOutputConnections: CValuesRef<*>?): Int = memScoped { LockForProcess(u32NumInputConnections, ppInputConnections?.getPointer(this), u32NumOutputConnections, ppOutputConnections?.getPointer(this)) }
    fun UnlockForProcess(): Int = checkHresult(abiIAudioProcessingObjectConfiguration_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe5ed805u, 0xaba6u, 0x49c3u, 0x8f9a2b8c889c4fa8uL)
    }
}

interface IAudioProcessingObjectConfigurationImpl {
    fun LockForProcess(u32NumInputConnections: UInt, ppInputConnections: COpaquePointer?, u32NumOutputConnections: UInt, ppOutputConnections: COpaquePointer?): Int
    fun UnlockForProcess(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe5ed805u, 0xaba6u, 0x49c3u, 0x8f9a2b8c889c4fa8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe5ed805u, 0xaba6u, 0x49c3u, 0x8f9a2b8c889c4fa8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IAudioProcessingObjectConfigurationImpl).LockForProcess(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAudioProcessingObjectConfigurationImpl).UnlockForProcess() } },
            ))
        }
    }
}

private fun abiIAudioProcessingObjectLoggingService_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Unit = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Unit>>()!!(address(self), a0, address(a1))

open class IAudioProcessingObjectLoggingService(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ApoLog(level: Int, format: CPointer<*>?): Unit = abiIAudioProcessingObjectLoggingService_3(ptr, level, format)
    fun ApoLog(level: Int, format: CValuesRef<*>?): Unit = memScoped { ApoLog(level, format?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x698f0107u, 0x1745u, 0x4708u, 0x95a5d84478a62a65uL)
    }
}

interface IAudioProcessingObjectLoggingServiceImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x698f0107u, 0x1745u, 0x4708u, 0x95a5d84478a62a65uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x698f0107u, 0x1745u, 0x4708u, 0x95a5d84478a62a65uL)), listOf(
                null,
            ))
        }
    }
}

private fun abiIAudioProcessingObjectNotifications_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAudioProcessingObjectNotifications_4(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 4).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class IAudioProcessingObjectNotifications(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetApoNotificationRegistrationInfo(apoNotifications: CPointer<*>?, count: CPointer<*>?): Int = checkHresult(abiIAudioProcessingObjectNotifications_3(ptr, apoNotifications, count))
    fun GetApoNotificationRegistrationInfo(apoNotifications: CValuesRef<*>?, count: CValuesRef<*>?): Int = memScoped { GetApoNotificationRegistrationInfo(apoNotifications?.getPointer(this), count?.getPointer(this)) }
    fun HandleNotification(apoNotification: CPointer<*>?): Unit = abiIAudioProcessingObjectNotifications_4(ptr, apoNotification)
    fun HandleNotification(apoNotification: CValuesRef<*>?): Unit = memScoped { HandleNotification(apoNotification?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x56b0c76fu, 0x2fdu, 0x4b21u, 0xa52e9f8219fc86e4uL)
    }
}

interface IAudioProcessingObjectNotificationsImpl {
    fun GetApoNotificationRegistrationInfo(apoNotifications: COpaquePointer?, count: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x56b0c76fu, 0x2fdu, 0x4b21u, 0xa52e9f8219fc86e4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x56b0c76fu, 0x2fdu, 0x4b21u, 0xa52e9f8219fc86e4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAudioProcessingObjectNotificationsImpl).GetApoNotificationRegistrationInfo(a0, a1) } },
                null,
            ))
        }
    }
}

private fun abiIAudioProcessingObjectNotifications2_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

open class IAudioProcessingObjectNotifications2(ptr: COpaquePointer) : IAudioProcessingObjectNotifications(ptr) {
    fun GetApoNotificationRegistrationInfo2(maxApoNotificationTypeSupported: Int, apoNotifications: CPointer<*>?, count: CPointer<*>?): Int = checkHresult(abiIAudioProcessingObjectNotifications2_5(ptr, maxApoNotificationTypeSupported, apoNotifications, count))
    fun GetApoNotificationRegistrationInfo2(maxApoNotificationTypeSupported: Int, apoNotifications: CValuesRef<*>?, count: CValuesRef<*>?): Int = memScoped { GetApoNotificationRegistrationInfo2(maxApoNotificationTypeSupported, apoNotifications?.getPointer(this), count?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xca2cfbdeu, 0xa9d6u, 0x4eb0u, 0xbc95c4d026b380f0uL)
    }
}

interface IAudioProcessingObjectNotifications2Impl : IAudioProcessingObjectNotificationsImpl {
    fun GetApoNotificationRegistrationInfo2(maxApoNotificationTypeSupported: Int, apoNotifications: COpaquePointer?, count: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xca2cfbdeu, 0xa9d6u, 0x4eb0u, 0xbc95c4d026b380f0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xca2cfbdeu, 0xa9d6u, 0x4eb0u, 0xbc95c4d026b380f0uL), guidOf(0x56b0c76fu, 0x2fdu, 0x4b21u, 0xa52e9f8219fc86e4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAudioProcessingObjectNotifications2Impl).GetApoNotificationRegistrationInfo(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAudioProcessingObjectNotifications2Impl).GetApoNotificationRegistrationInfo2(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIAudioProcessingObjectPreferredFormatSupport_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAudioProcessingObjectPreferredFormatSupport_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IAudioProcessingObjectPreferredFormatSupport(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPreferredInputFormat(outputFormat: CPointer<*>?, preferredFormat: CPointer<*>?): Int = checkHresult(abiIAudioProcessingObjectPreferredFormatSupport_3(ptr, outputFormat, preferredFormat))
    fun GetPreferredInputFormat(outputFormat: CValuesRef<*>?, preferredFormat: CValuesRef<*>?): Int = memScoped { GetPreferredInputFormat(outputFormat?.getPointer(this), preferredFormat?.getPointer(this)) }
    fun GetPreferredOutputFormat(inputFormat: CPointer<*>?, preferredFormat: CPointer<*>?): Int = checkHresult(abiIAudioProcessingObjectPreferredFormatSupport_4(ptr, inputFormat, preferredFormat))
    fun GetPreferredOutputFormat(inputFormat: CValuesRef<*>?, preferredFormat: CValuesRef<*>?): Int = memScoped { GetPreferredOutputFormat(inputFormat?.getPointer(this), preferredFormat?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51cbd3c4u, 0xf1f3u, 0x4d2fu, 0xa0e17e9c4dd0feb3uL)
    }
}

interface IAudioProcessingObjectPreferredFormatSupportImpl {
    fun GetPreferredInputFormat(outputFormat: COpaquePointer?, preferredFormat: COpaquePointer?): Int
    fun GetPreferredOutputFormat(inputFormat: COpaquePointer?, preferredFormat: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51cbd3c4u, 0xf1f3u, 0x4d2fu, 0xa0e17e9c4dd0feb3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51cbd3c4u, 0xf1f3u, 0x4d2fu, 0xa0e17e9c4dd0feb3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAudioProcessingObjectPreferredFormatSupportImpl).GetPreferredInputFormat(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAudioProcessingObjectPreferredFormatSupportImpl).GetPreferredOutputFormat(a0, a1) } },
            ))
        }
    }
}

private fun abiIAudioProcessingObjectRT_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Unit = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Unit>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3))

private fun abiIAudioProcessingObjectRT_4(self: COpaquePointer?, a0: UInt): UInt = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt()).toUInt()

private fun abiIAudioProcessingObjectRT_5(self: COpaquePointer?, a0: UInt): UInt = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt()).toUInt()

open class IAudioProcessingObjectRT(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun APOProcess(u32NumInputConnections: UInt, ppInputConnections: CPointer<*>?, u32NumOutputConnections: UInt, ppOutputConnections: CPointer<*>?): Unit = abiIAudioProcessingObjectRT_3(ptr, u32NumInputConnections, ppInputConnections, u32NumOutputConnections, ppOutputConnections)
    fun APOProcess(u32NumInputConnections: UInt, ppInputConnections: CValuesRef<*>?, u32NumOutputConnections: UInt, ppOutputConnections: CValuesRef<*>?): Unit = memScoped { APOProcess(u32NumInputConnections, ppInputConnections?.getPointer(this), u32NumOutputConnections, ppOutputConnections?.getPointer(this)) }
    fun CalcInputFrames(u32OutputFrameCount: UInt): UInt = abiIAudioProcessingObjectRT_4(ptr, u32OutputFrameCount)
    fun CalcOutputFrames(u32InputFrameCount: UInt): UInt = abiIAudioProcessingObjectRT_5(ptr, u32InputFrameCount)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9e1d6a6du, 0xddbcu, 0x4e95u, 0xa4c7ad64ba37846cuL)
    }
}

interface IAudioProcessingObjectRTImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9e1d6a6du, 0xddbcu, 0x4e95u, 0xa4c7ad64ba37846cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9e1d6a6du, 0xddbcu, 0x4e95u, 0xa4c7ad64ba37846cuL)), listOf(
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiIAudioProcessingObjectRTQueueService_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAudioProcessingObjectRTQueueService(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetRealTimeWorkQueue(workQueueId: CPointer<*>?): Int = checkHresult(abiIAudioProcessingObjectRTQueueService_3(ptr, workQueueId))
    fun GetRealTimeWorkQueue(workQueueId: CValuesRef<*>?): Int = memScoped { GetRealTimeWorkQueue(workQueueId?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xacd65e2fu, 0x955bu, 0x4b57u, 0xb9bfac297bb752c9uL)
    }
}

interface IAudioProcessingObjectRTQueueServiceImpl {
    fun GetRealTimeWorkQueue(workQueueId: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xacd65e2fu, 0x955bu, 0x4b57u, 0xb9bfac297bb752c9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xacd65e2fu, 0x955bu, 0x4b57u, 0xb9bfac297bb752c9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioProcessingObjectRTQueueServiceImpl).GetRealTimeWorkQueue(a0) } },
            ))
        }
    }
}

private fun abiIAudioProcessingObjectVBR_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIAudioProcessingObjectVBR_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IAudioProcessingObjectVBR(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CalcMaxInputFrames(u32MaxOutputFrameCount: UInt, pu32InputFrameCount: CPointer<*>?): Int = checkHresult(abiIAudioProcessingObjectVBR_3(ptr, u32MaxOutputFrameCount, pu32InputFrameCount))
    fun CalcMaxInputFrames(u32MaxOutputFrameCount: UInt, pu32InputFrameCount: CValuesRef<*>?): Int = memScoped { CalcMaxInputFrames(u32MaxOutputFrameCount, pu32InputFrameCount?.getPointer(this)) }
    fun CalcMaxOutputFrames(u32MaxInputFrameCount: UInt, pu32OutputFrameCount: CPointer<*>?): Int = checkHresult(abiIAudioProcessingObjectVBR_4(ptr, u32MaxInputFrameCount, pu32OutputFrameCount))
    fun CalcMaxOutputFrames(u32MaxInputFrameCount: UInt, pu32OutputFrameCount: CValuesRef<*>?): Int = memScoped { CalcMaxOutputFrames(u32MaxInputFrameCount, pu32OutputFrameCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7ba1db8fu, 0x78adu, 0x49cdu, 0x9591f79d80a17c81uL)
    }
}

interface IAudioProcessingObjectVBRImpl {
    fun CalcMaxInputFrames(u32MaxOutputFrameCount: UInt, pu32InputFrameCount: COpaquePointer?): Int
    fun CalcMaxOutputFrames(u32MaxInputFrameCount: UInt, pu32OutputFrameCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7ba1db8fu, 0x78adu, 0x49cdu, 0x9591f79d80a17c81uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7ba1db8fu, 0x78adu, 0x49cdu, 0x9591f79d80a17c81uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IAudioProcessingObjectVBRImpl).CalcMaxInputFrames(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IAudioProcessingObjectVBRImpl).CalcMaxOutputFrames(a0, a1) } },
            ))
        }
    }
}

open class IAudioSystemEffects(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5fa00f27u, 0xadd6u, 0x499au, 0x8a9d6b98521fa75buL)
    }
}

interface IAudioSystemEffectsImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5fa00f27u, 0xadd6u, 0x499au, 0x8a9d6b98521fa75buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5fa00f27u, 0xadd6u, 0x499au, 0x8a9d6b98521fa75buL)), listOf(
            ))
        }
    }
}

private fun abiIAudioSystemEffects2_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IAudioSystemEffects2(ptr: COpaquePointer) : IAudioSystemEffects(ptr) {
    fun GetEffectsList(ppEffectsIds: CPointer<*>?, pcEffects: CPointer<*>?, Event: CPointer<*>?): Int = checkHresult(abiIAudioSystemEffects2_3(ptr, ppEffectsIds, pcEffects, Event))
    fun GetEffectsList(ppEffectsIds: CValuesRef<*>?, pcEffects: CValuesRef<*>?, Event: CValuesRef<*>?): Int = memScoped { GetEffectsList(ppEffectsIds?.getPointer(this), pcEffects?.getPointer(this), Event?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbafe99d2u, 0x7436u, 0x44ceu, 0x9e0e4d89afbfff56uL)
    }
}

interface IAudioSystemEffects2Impl : IAudioSystemEffectsImpl {
    fun GetEffectsList(ppEffectsIds: COpaquePointer?, pcEffects: COpaquePointer?, Event: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbafe99d2u, 0x7436u, 0x44ceu, 0x9e0e4d89afbfff56uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbafe99d2u, 0x7436u, 0x44ceu, 0x9e0e4d89afbfff56uL), guidOf(0x5fa00f27u, 0xadd6u, 0x499au, 0x8a9d6b98521fa75buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAudioSystemEffects2Impl).GetEffectsList(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIAudioSystemEffects3_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIAudioSystemEffects3_5(self: COpaquePointer?, a0: CValue<GUID>, a1: Int): Int = memScoped { method(self, 5).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1) }

open class IAudioSystemEffects3(ptr: COpaquePointer) : IAudioSystemEffects2(ptr) {
    fun GetControllableSystemEffectsList(effects: CPointer<*>?, numEffects: CPointer<*>?, event: CPointer<*>?): Int = checkHresult(abiIAudioSystemEffects3_4(ptr, effects, numEffects, event))
    fun GetControllableSystemEffectsList(effects: CValuesRef<*>?, numEffects: CValuesRef<*>?, event: CValuesRef<*>?): Int = memScoped { GetControllableSystemEffectsList(effects?.getPointer(this), numEffects?.getPointer(this), event?.getPointer(this)) }
    fun SetAudioSystemEffectState(effectId: CValue<GUID>, state: Int): Int = checkHresult(abiIAudioSystemEffects3_5(ptr, effectId, state))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc58b31cdu, 0xfc6au, 0x4255u, 0xbc1fad29bb0a4a17uL)
    }
}

interface IAudioSystemEffects3Impl : IAudioSystemEffects2Impl {
    fun GetControllableSystemEffectsList(effects: COpaquePointer?, numEffects: COpaquePointer?, event: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc58b31cdu, 0xfc6au, 0x4255u, 0xbc1fad29bb0a4a17uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc58b31cdu, 0xfc6au, 0x4255u, 0xbc1fad29bb0a4a17uL), guidOf(0xbafe99d2u, 0x7436u, 0x44ceu, 0x9e0e4d89afbfff56uL), guidOf(0x5fa00f27u, 0xadd6u, 0x499au, 0x8a9d6b98521fa75buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAudioSystemEffects3Impl).GetEffectsList(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAudioSystemEffects3Impl).GetControllableSystemEffectsList(a0, a1, a2) } },
                null,
            ))
        }
    }
}

private fun abiIAudioSystemEffectsCustomFormats_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioSystemEffectsCustomFormats_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIAudioSystemEffectsCustomFormats_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IAudioSystemEffectsCustomFormats(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetFormatCount(pcFormats: CPointer<*>?): Int = checkHresult(abiIAudioSystemEffectsCustomFormats_3(ptr, pcFormats))
    fun GetFormatCount(pcFormats: CValuesRef<*>?): Int = memScoped { GetFormatCount(pcFormats?.getPointer(this)) }
    fun GetFormat(nFormat: UInt, ppFormat: CPointer<*>?): Int = checkHresult(abiIAudioSystemEffectsCustomFormats_4(ptr, nFormat, ppFormat))
    fun GetFormat(nFormat: UInt, ppFormat: CValuesRef<*>?): Int = memScoped { GetFormat(nFormat, ppFormat?.getPointer(this)) }
    fun GetFormatRepresentation(nFormat: UInt, ppwstrFormatRep: CPointer<*>?): Int = checkHresult(abiIAudioSystemEffectsCustomFormats_5(ptr, nFormat, ppwstrFormatRep))
    fun GetFormatRepresentation(nFormat: UInt, ppwstrFormatRep: CValuesRef<*>?): Int = memScoped { GetFormatRepresentation(nFormat, ppwstrFormatRep?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb1176e34u, 0xbb7fu, 0x4f05u, 0xbebd1b18a534e097uL)
    }
}

interface IAudioSystemEffectsCustomFormatsImpl {
    fun GetFormatCount(pcFormats: COpaquePointer?): Int
    fun GetFormat(nFormat: UInt, ppFormat: COpaquePointer?): Int
    fun GetFormatRepresentation(nFormat: UInt, ppwstrFormatRep: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb1176e34u, 0xbb7fu, 0x4f05u, 0xbebd1b18a534e097uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb1176e34u, 0xbb7fu, 0x4f05u, 0xbebd1b18a534e097uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioSystemEffectsCustomFormatsImpl).GetFormatCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IAudioSystemEffectsCustomFormatsImpl).GetFormat(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IAudioSystemEffectsCustomFormatsImpl).GetFormatRepresentation(a0, a1) } },
            ))
        }
    }
}

class UNCOMPRESSEDAUDIOFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    val guidFormatType: GUID get() = memberAt(0L)
    var dwSamplesPerFrame: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwBytesPerSampleContainer: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwValidBitsPerSample: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var fFramesPerSecond: Float
        get() = memberAt<FloatVar>(28L).value
        set(value) {
            memberAt<FloatVar>(28L).value = value
        }
    var dwChannelMask: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

