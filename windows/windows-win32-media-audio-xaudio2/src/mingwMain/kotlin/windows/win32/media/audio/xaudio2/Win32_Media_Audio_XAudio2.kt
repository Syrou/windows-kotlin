@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.media.audio.xaudio2

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(5)

const val FXEQ_MIN_FRAMERATE: UInt = 0x55f0u

const val FXEQ_MAX_FRAMERATE: UInt = 0xbb80u

const val FXEQ_MIN_FREQUENCY_CENTER: Float = 20.0f

const val FXEQ_MAX_FREQUENCY_CENTER: Float = 20000.0f

const val FXEQ_DEFAULT_FREQUENCY_CENTER_0: Float = 100.0f

const val FXEQ_DEFAULT_FREQUENCY_CENTER_1: Float = 800.0f

const val FXEQ_DEFAULT_FREQUENCY_CENTER_2: Float = 2000.0f

const val FXEQ_DEFAULT_FREQUENCY_CENTER_3: Float = 10000.0f

const val FXEQ_MIN_GAIN: Float = 0.126f

const val FXEQ_MAX_GAIN: Float = 7.94f

const val FXEQ_DEFAULT_GAIN: Float = 1.0f

const val FXEQ_MIN_BANDWIDTH: Float = 0.1f

const val FXEQ_MAX_BANDWIDTH: Float = 2.0f

const val FXEQ_DEFAULT_BANDWIDTH: Float = 1.0f

const val FXMASTERINGLIMITER_MIN_RELEASE: UInt = 0x1u

const val FXMASTERINGLIMITER_MAX_RELEASE: UInt = 0x14u

const val FXMASTERINGLIMITER_DEFAULT_RELEASE: UInt = 0x6u

const val FXMASTERINGLIMITER_MIN_LOUDNESS: UInt = 0x1u

const val FXMASTERINGLIMITER_MAX_LOUDNESS: UInt = 0x708u

const val FXMASTERINGLIMITER_DEFAULT_LOUDNESS: UInt = 0x3e8u

const val FXREVERB_MIN_DIFFUSION: Float = 0.0f

const val FXREVERB_MAX_DIFFUSION: Float = 1.0f

const val FXREVERB_DEFAULT_DIFFUSION: Float = 0.9f

const val FXREVERB_MIN_ROOMSIZE: Float = 1.0E-4f

const val FXREVERB_MAX_ROOMSIZE: Float = 1.0f

const val FXREVERB_DEFAULT_ROOMSIZE: Float = 0.6f

const val FXLOUDNESS_DEFAULT_MOMENTARY_MS: UInt = 0x190u

const val FXLOUDNESS_DEFAULT_SHORTTERM_MS: UInt = 0xbb8u

const val FXECHO_MIN_WETDRYMIX: Float = 0.0f

const val FXECHO_MAX_WETDRYMIX: Float = 1.0f

const val FXECHO_DEFAULT_WETDRYMIX: Float = 0.5f

const val FXECHO_MIN_FEEDBACK: Float = 0.0f

const val FXECHO_MAX_FEEDBACK: Float = 1.0f

const val FXECHO_DEFAULT_FEEDBACK: Float = 0.5f

const val FXECHO_MIN_DELAY: Float = 1.0f

const val FXECHO_MAX_DELAY: Float = 2000.0f

const val FXECHO_DEFAULT_DELAY: Float = 500.0f

const val XAUDIO2_DLL_A: String = "xaudio2_9.dll"

const val XAUDIO2_DLL_W: String = "xaudio2_9.dll"

const val XAUDIO2D_DLL_A: String = "xaudio2_9d.dll"

const val XAUDIO2D_DLL_W: String = "xaudio2_9d.dll"

const val XAUDIO2_DLL: String = "xaudio2_9.dll"

const val XAUDIO2D_DLL: String = "xaudio2_9d.dll"

const val XAUDIO2_MAX_BUFFER_BYTES: UInt = 0x80000000u

const val XAUDIO2_MAX_QUEUED_BUFFERS: UInt = 0x40u

const val XAUDIO2_MAX_BUFFERS_SYSTEM: UInt = 0x2u

const val XAUDIO2_MAX_AUDIO_CHANNELS: UInt = 0x40u

const val XAUDIO2_MIN_SAMPLE_RATE: UInt = 0x3e8u

const val XAUDIO2_MAX_SAMPLE_RATE: UInt = 0x5dc00u

const val XAUDIO2_MAX_VOLUME_LEVEL: Float = 1.6777216E7f

const val XAUDIO2_MAX_FREQ_RATIO: Float = 1024.0f

const val XAUDIO2_DEFAULT_FREQ_RATIO: Float = 2.0f

const val XAUDIO2_MAX_FILTER_ONEOVERQ: Float = 1.5f

const val XAUDIO2_MAX_FILTER_FREQUENCY: Float = 1.0f

const val XAUDIO2_MAX_LOOP_COUNT: UInt = 0xfeu

const val XAUDIO2_MAX_INSTANCES: UInt = 0x8u

const val XAUDIO2_MAX_RATIO_TIMES_RATE_XMA_MONO: UInt = 0x927c0u

const val XAUDIO2_MAX_RATIO_TIMES_RATE_XMA_MULTICHANNEL: UInt = 0x493e0u

const val XAUDIO2_COMMIT_NOW: UInt = 0x0u

const val XAUDIO2_COMMIT_ALL: UInt = 0x0u

const val XAUDIO2_NO_LOOP_REGION: UInt = 0x0u

const val XAUDIO2_LOOP_INFINITE: UInt = 0xffu

const val XAUDIO2_DEFAULT_CHANNELS: UInt = 0x0u

const val XAUDIO2_DEFAULT_SAMPLERATE: UInt = 0x0u

const val XAUDIO2_DEBUG_ENGINE: UInt = 0x1u

const val XAUDIO2_VOICE_NOPITCH: UInt = 0x2u

const val XAUDIO2_VOICE_NOSRC: UInt = 0x4u

const val XAUDIO2_VOICE_USEFILTER: UInt = 0x8u

const val XAUDIO2_PLAY_TAILS: UInt = 0x20u

const val XAUDIO2_END_OF_STREAM: UInt = 0x40u

const val XAUDIO2_SEND_USEFILTER: UInt = 0x80u

const val XAUDIO2_VOICE_NOSAMPLESPLAYED: UInt = 0x100u

const val XAUDIO2_STOP_ENGINE_WHEN_IDLE: UInt = 0x2000u

const val XAUDIO2_1024_QUANTUM: UInt = 0x8000u

const val XAUDIO2_NO_VIRTUAL_AUDIO_CLIENT: UInt = 0x10000u

const val XAUDIO2_DEFAULT_FILTER_FREQUENCY: Float = 1.0f

const val XAUDIO2_DEFAULT_FILTER_ONEOVERQ: Float = 1.0f

const val XAUDIO2_QUANTUM_NUMERATOR: UInt = 0x1u

const val XAUDIO2_QUANTUM_DENOMINATOR: UInt = 0x64u

const val FACILITY_XAUDIO2: UInt = 0x896u

const val XAUDIO2_E_INVALID_CALL: Int = -2003435519

const val XAUDIO2_E_XMA_DECODER_ERROR: Int = -2003435518

const val XAUDIO2_E_XAPO_CREATION_FAILED: Int = -2003435517

const val XAUDIO2_E_DEVICE_INVALIDATED: Int = -2003435516

const val Processor1: UInt = 0x1u

const val Processor2: UInt = 0x2u

const val Processor3: UInt = 0x4u

const val Processor4: UInt = 0x8u

const val Processor5: UInt = 0x10u

const val Processor6: UInt = 0x20u

const val Processor7: UInt = 0x40u

const val Processor8: UInt = 0x80u

const val Processor9: UInt = 0x100u

const val Processor10: UInt = 0x200u

const val Processor11: UInt = 0x400u

const val Processor12: UInt = 0x800u

const val Processor13: UInt = 0x1000u

const val Processor14: UInt = 0x2000u

const val Processor15: UInt = 0x4000u

const val Processor16: UInt = 0x8000u

const val Processor17: UInt = 0x10000u

const val Processor18: UInt = 0x20000u

const val Processor19: UInt = 0x40000u

const val Processor20: UInt = 0x80000u

const val Processor21: UInt = 0x100000u

const val Processor22: UInt = 0x200000u

const val Processor23: UInt = 0x400000u

const val Processor24: UInt = 0x800000u

const val Processor25: UInt = 0x1000000u

const val Processor26: UInt = 0x2000000u

const val Processor27: UInt = 0x4000000u

const val Processor28: UInt = 0x8000000u

const val Processor29: UInt = 0x10000000u

const val Processor30: UInt = 0x20000000u

const val Processor31: UInt = 0x40000000u

const val Processor32: UInt = 0x80000000u

const val XAUDIO2_ANY_PROCESSOR: UInt = 0xffffffffu

const val XAUDIO2_USE_DEFAULT_PROCESSOR: UInt = 0x0u

const val XAUDIO2_DEFAULT_PROCESSOR: UInt = 0x1u

const val XAUDIO2_LOG_ERRORS: UInt = 0x1u

const val XAUDIO2_LOG_WARNINGS: UInt = 0x2u

const val XAUDIO2_LOG_INFO: UInt = 0x4u

const val XAUDIO2_LOG_DETAIL: UInt = 0x8u

const val XAUDIO2_LOG_API_CALLS: UInt = 0x10u

const val XAUDIO2_LOG_FUNC_CALLS: UInt = 0x20u

const val XAUDIO2_LOG_TIMING: UInt = 0x40u

const val XAUDIO2_LOG_LOCKS: UInt = 0x80u

const val XAUDIO2_LOG_MEMORY: UInt = 0x100u

const val XAUDIO2_LOG_STREAMING: UInt = 0x1000u

const val XAUDIO2FX_REVERB_MIN_FRAMERATE: UInt = 0x4e20u

const val XAUDIO2FX_REVERB_MAX_FRAMERATE: UInt = 0xbb80u

const val XAUDIO2FX_REVERB_MIN_WET_DRY_MIX: Float = 0.0f

const val XAUDIO2FX_REVERB_MIN_REFLECTIONS_DELAY: UInt = 0x0u

const val XAUDIO2FX_REVERB_MIN_REVERB_DELAY: UInt = 0x0u

const val XAUDIO2FX_REVERB_MIN_REAR_DELAY: UInt = 0x0u

const val XAUDIO2FX_REVERB_MIN_7POINT1_SIDE_DELAY: UInt = 0x0u

const val XAUDIO2FX_REVERB_MIN_7POINT1_REAR_DELAY: UInt = 0x0u

const val XAUDIO2FX_REVERB_MIN_POSITION: UInt = 0x0u

const val XAUDIO2FX_REVERB_MIN_DIFFUSION: UInt = 0x0u

const val XAUDIO2FX_REVERB_MIN_LOW_EQ_GAIN: UInt = 0x0u

const val XAUDIO2FX_REVERB_MIN_LOW_EQ_CUTOFF: UInt = 0x0u

const val XAUDIO2FX_REVERB_MIN_HIGH_EQ_GAIN: UInt = 0x0u

const val XAUDIO2FX_REVERB_MIN_HIGH_EQ_CUTOFF: UInt = 0x0u

const val XAUDIO2FX_REVERB_MIN_ROOM_FILTER_FREQ: Float = 20.0f

const val XAUDIO2FX_REVERB_MIN_ROOM_FILTER_MAIN: Float = -100.0f

const val XAUDIO2FX_REVERB_MIN_ROOM_FILTER_HF: Float = -100.0f

const val XAUDIO2FX_REVERB_MIN_REFLECTIONS_GAIN: Float = -100.0f

const val XAUDIO2FX_REVERB_MIN_REVERB_GAIN: Float = -100.0f

const val XAUDIO2FX_REVERB_MIN_DECAY_TIME: Float = 0.1f

const val XAUDIO2FX_REVERB_MIN_DENSITY: Float = 0.0f

const val XAUDIO2FX_REVERB_MIN_ROOM_SIZE: Float = 0.0f

const val XAUDIO2FX_REVERB_MAX_WET_DRY_MIX: Float = 100.0f

const val XAUDIO2FX_REVERB_MAX_REFLECTIONS_DELAY: UInt = 0x12cu

const val XAUDIO2FX_REVERB_MAX_REVERB_DELAY: UInt = 0x55u

const val XAUDIO2FX_REVERB_MAX_REAR_DELAY: UInt = 0x5u

const val XAUDIO2FX_REVERB_MAX_7POINT1_SIDE_DELAY: UInt = 0x5u

const val XAUDIO2FX_REVERB_MAX_7POINT1_REAR_DELAY: UInt = 0x14u

const val XAUDIO2FX_REVERB_MAX_POSITION: UInt = 0x1eu

const val XAUDIO2FX_REVERB_MAX_DIFFUSION: UInt = 0xfu

const val XAUDIO2FX_REVERB_MAX_LOW_EQ_GAIN: UInt = 0xcu

const val XAUDIO2FX_REVERB_MAX_LOW_EQ_CUTOFF: UInt = 0x9u

const val XAUDIO2FX_REVERB_MAX_HIGH_EQ_GAIN: UInt = 0x8u

const val XAUDIO2FX_REVERB_MAX_HIGH_EQ_CUTOFF: UInt = 0xeu

const val XAUDIO2FX_REVERB_MAX_ROOM_FILTER_FREQ: Float = 20000.0f

const val XAUDIO2FX_REVERB_MAX_ROOM_FILTER_MAIN: Float = 0.0f

const val XAUDIO2FX_REVERB_MAX_ROOM_FILTER_HF: Float = 0.0f

const val XAUDIO2FX_REVERB_MAX_REFLECTIONS_GAIN: Float = 20.0f

const val XAUDIO2FX_REVERB_MAX_REVERB_GAIN: Float = 20.0f

const val XAUDIO2FX_REVERB_MAX_DENSITY: Float = 100.0f

const val XAUDIO2FX_REVERB_MAX_ROOM_SIZE: Float = 100.0f

const val XAUDIO2FX_REVERB_DEFAULT_WET_DRY_MIX: Float = 100.0f

const val XAUDIO2FX_REVERB_DEFAULT_REFLECTIONS_DELAY: UInt = 0x5u

const val XAUDIO2FX_REVERB_DEFAULT_REVERB_DELAY: UInt = 0x5u

const val XAUDIO2FX_REVERB_DEFAULT_REAR_DELAY: UInt = 0x5u

const val XAUDIO2FX_REVERB_DEFAULT_7POINT1_SIDE_DELAY: UInt = 0x5u

const val XAUDIO2FX_REVERB_DEFAULT_7POINT1_REAR_DELAY: UInt = 0x14u

const val XAUDIO2FX_REVERB_DEFAULT_POSITION: UInt = 0x6u

const val XAUDIO2FX_REVERB_DEFAULT_POSITION_MATRIX: UInt = 0x1bu

const val XAUDIO2FX_REVERB_DEFAULT_EARLY_DIFFUSION: UInt = 0x8u

const val XAUDIO2FX_REVERB_DEFAULT_LATE_DIFFUSION: UInt = 0x8u

const val XAUDIO2FX_REVERB_DEFAULT_LOW_EQ_GAIN: UInt = 0x8u

const val XAUDIO2FX_REVERB_DEFAULT_LOW_EQ_CUTOFF: UInt = 0x4u

const val XAUDIO2FX_REVERB_DEFAULT_HIGH_EQ_GAIN: UInt = 0x8u

const val XAUDIO2FX_REVERB_DEFAULT_HIGH_EQ_CUTOFF: UInt = 0x4u

const val XAUDIO2FX_REVERB_DEFAULT_ROOM_FILTER_FREQ: Float = 5000.0f

const val XAUDIO2FX_REVERB_DEFAULT_ROOM_FILTER_MAIN: Float = 0.0f

const val XAUDIO2FX_REVERB_DEFAULT_ROOM_FILTER_HF: Float = 0.0f

const val XAUDIO2FX_REVERB_DEFAULT_REFLECTIONS_GAIN: Float = 0.0f

const val XAUDIO2FX_REVERB_DEFAULT_REVERB_GAIN: Float = 0.0f

const val XAUDIO2FX_REVERB_DEFAULT_DECAY_TIME: Float = 1.0f

const val XAUDIO2FX_REVERB_DEFAULT_DENSITY: Float = 100.0f

const val XAUDIO2FX_REVERB_DEFAULT_ROOM_SIZE: Float = 100.0f

const val XAUDIO2FX_REVERB_DEFAULT_DISABLE_LATE_FIELD: UInt = 0x0u

const val HRTF_MAX_GAIN_LIMIT: Float = 12.0f

const val HRTF_MIN_GAIN_LIMIT: Float = -96.0f

const val HRTF_MIN_UNITY_GAIN_DISTANCE: Float = 0.05f

const val HRTF_DEFAULT_UNITY_GAIN_DISTANCE: Float = 1.0f

const val FACILITY_XAPO: UInt = 0x897u

const val XAPO_E_FORMAT_UNSUPPORTED: Int = -2003369983

const val XAPO_MIN_CHANNELS: UInt = 0x1u

const val XAPO_MAX_CHANNELS: UInt = 0x40u

const val XAPO_MIN_FRAMERATE: UInt = 0x3e8u

const val XAPO_MAX_FRAMERATE: UInt = 0x5dc00u

const val XAPO_REGISTRATION_STRING_LENGTH: UInt = 0x100u

const val XAPO_FLAG_CHANNELS_MUST_MATCH: UInt = 0x1u

const val XAPO_FLAG_FRAMERATE_MUST_MATCH: UInt = 0x2u

const val XAPO_FLAG_BITSPERSAMPLE_MUST_MATCH: UInt = 0x4u

const val XAPO_FLAG_BUFFERCOUNT_MUST_MATCH: UInt = 0x8u

const val XAPO_FLAG_INPLACE_REQUIRED: UInt = 0x20u

const val XAPO_FLAG_INPLACE_SUPPORTED: UInt = 0x10u

const val SPEAKER_MONO: UInt = 0x4u

const val X3DAUDIO_HANDLE_BYTESIZE: UInt = 0x14u

const val X3DAUDIO_PI: Float = 3.1415927f

const val X3DAUDIO_2PI: Float = 6.2831855f

const val X3DAUDIO_SPEED_OF_SOUND: Float = 343.5f

const val X3DAUDIO_CALCULATE_MATRIX: UInt = 0x1u

const val X3DAUDIO_CALCULATE_DELAY: UInt = 0x2u

const val X3DAUDIO_CALCULATE_LPF_DIRECT: UInt = 0x4u

const val X3DAUDIO_CALCULATE_LPF_REVERB: UInt = 0x8u

const val X3DAUDIO_CALCULATE_REVERB: UInt = 0x10u

const val X3DAUDIO_CALCULATE_DOPPLER: UInt = 0x20u

const val X3DAUDIO_CALCULATE_EMITTER_ANGLE: UInt = 0x40u

const val X3DAUDIO_CALCULATE_ZEROCENTER: UInt = 0x10000u

const val X3DAUDIO_CALCULATE_REDIRECT_TO_LFE: UInt = 0x20000u

fun CreateFX(clsid: CPointer<*>?, pEffect: CPointer<*>?, pInitDat: CPointer<*>?, InitDataByteSize: UInt): Int = proc(procs, 0, "XAudio2_8.dll", "CreateFX").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(clsid), address(pEffect), address(pInitDat), InitDataByteSize.toInt())

fun CreateFX(clsid: CValuesRef<*>?, pEffect: CValuesRef<*>?, pInitDat: CValuesRef<*>?, InitDataByteSize: UInt): Int = memScoped { CreateFX(clsid?.getPointer(this), pEffect?.getPointer(this), pInitDat?.getPointer(this), InitDataByteSize) }

fun XAudio2CreateWithVersionInfo(ppXAudio2: CPointer<*>?, Flags: UInt, XAudio2Processor: UInt, ntddiVersion: UInt): Int = proc(procs, 1, "XAudio2_8.dll", "XAudio2CreateWithVersionInfo").toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(ppXAudio2), Flags.toInt(), XAudio2Processor.toInt(), ntddiVersion.toInt())

fun XAudio2CreateWithVersionInfo(ppXAudio2: CValuesRef<*>?, Flags: UInt, XAudio2Processor: UInt, ntddiVersion: UInt): Int = memScoped { XAudio2CreateWithVersionInfo(ppXAudio2?.getPointer(this), Flags, XAudio2Processor, ntddiVersion) }

fun CreateAudioVolumeMeter(ppApo: CPointer<*>?): Int = proc(procs, 2, "XAudio2_8.dll", "CreateAudioVolumeMeter").toCPointer<CFunction<(Long) -> Int>>()!!(address(ppApo))

fun CreateAudioVolumeMeter(ppApo: CValuesRef<*>?): Int = memScoped { CreateAudioVolumeMeter(ppApo?.getPointer(this)) }

fun CreateAudioReverb(ppApo: CPointer<*>?): Int = proc(procs, 3, "XAudio2_8.dll", "CreateAudioReverb").toCPointer<CFunction<(Long) -> Int>>()!!(address(ppApo))

fun CreateAudioReverb(ppApo: CValuesRef<*>?): Int = memScoped { CreateAudioReverb(ppApo?.getPointer(this)) }

fun CreateHrtfApo(init: CPointer<*>?, xApo: CPointer<*>?): Int = proc(procs, 4, "HrtfApo.dll", "CreateHrtfApo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(init), address(xApo))

fun CreateHrtfApo(init: CValuesRef<*>?, xApo: CValuesRef<*>?): Int = memScoped { CreateHrtfApo(init?.getPointer(this), xApo?.getPointer(this)) }

val AudioReverb: CValue<GUID> get() = guidOf(0xc2633b16u, 0x471bu, 0x4498u, 0xb8c54f0959e2ec09uL)

val AudioVolumeMeter: CValue<GUID> get() = guidOf(0x4fc3b166u, 0x972au, 0x40cfu, 0xbc377db03db2fba3uL)

class FXECHO_INITDATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var MaxDelay: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
}

class FXECHO_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 1)

    var WetDryMix: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var Feedback: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var Delay: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
}

val FXEQ: CValue<GUID> get() = guidOf(0xf5e01117u, 0xd6c4u, 0x485au, 0xa3f5695196f3dbfauL)

class FXEQ_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 1)

    var FrequencyCenter0: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var Gain0: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var Bandwidth0: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var FrequencyCenter1: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
    var Gain1: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
    var Bandwidth1: Float
        get() = memberAt<FloatVar>(20L).value
        set(value) {
            memberAt<FloatVar>(20L).value = value
        }
    var FrequencyCenter2: Float
        get() = memberAt<FloatVar>(24L).value
        set(value) {
            memberAt<FloatVar>(24L).value = value
        }
    var Gain2: Float
        get() = memberAt<FloatVar>(28L).value
        set(value) {
            memberAt<FloatVar>(28L).value = value
        }
    var Bandwidth2: Float
        get() = memberAt<FloatVar>(32L).value
        set(value) {
            memberAt<FloatVar>(32L).value = value
        }
    var FrequencyCenter3: Float
        get() = memberAt<FloatVar>(36L).value
        set(value) {
            memberAt<FloatVar>(36L).value = value
        }
    var Gain3: Float
        get() = memberAt<FloatVar>(40L).value
        set(value) {
            memberAt<FloatVar>(40L).value = value
        }
    var Bandwidth3: Float
        get() = memberAt<FloatVar>(44L).value
        set(value) {
            memberAt<FloatVar>(44L).value = value
        }
}

val FXEcho: CValue<GUID> get() = guidOf(0x5039d740u, 0xf736u, 0x449au, 0x84d3a56202557b87uL)

class FXMASTERINGLIMITER_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 1)

    var Release: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Loudness: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

val FXMasteringLimiter: CValue<GUID> get() = guidOf(0xc4137916u, 0x2be1u, 0x46fdu, 0x8599441536f49856uL)

class FXREVERB_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 1)

    var Diffusion: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var RoomSize: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
}

val FXReverb: CValue<GUID> get() = guidOf(0x7d9aca56u, 0xcb68u, 0x4807u, 0xb632b137352e8596uL)

class HrtfApoInit(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var distanceDecay: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var directivity: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class HrtfDirectivity(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var scaling: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
}

class HrtfDirectivityCardioid(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val directivity: HrtfDirectivity get() = memberAt(0L)
    var order: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
}

class HrtfDirectivityCone(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val directivity: HrtfDirectivity get() = memberAt(0L)
    var innerAngle: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var outerAngle: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
}

typealias HrtfDirectivityType = Int

const val OmniDirectional: Int = 0

const val Cardioid: Int = 1

const val Cone: Int = 2

class HrtfDistanceDecay(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var maxGain: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var minGain: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var unityGainDistance: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
    var cutoffDistance: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
}

typealias HrtfDistanceDecayType = Int

const val NaturalDecay: Int = 0

const val CustomDecay: Int = 1

typealias HrtfEnvironment = Int

const val Small: Int = 0

const val Medium: Int = 1

const val Large: Int = 2

const val Outdoors: Int = 3

class HrtfOrientation(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    val element: CPointer<FloatVar> get() = arrayMemberAt(0L)
}

class HrtfPosition(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var x: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var y: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var z: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
}

private fun abiIXAPO_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXAPO_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIXAPO_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIXAPO_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIXAPO_7(self: COpaquePointer?): Unit = method(self, 7).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiIXAPO_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3))

private fun abiIXAPO_9(self: COpaquePointer?): Unit = method(self, 9).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiIXAPO_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: Int): Unit = method(self, 10).toCPointer<CFunction<(Long, Int, Long, Int, Long, Int) -> Unit>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3), a4)

private fun abiIXAPO_11(self: COpaquePointer?, a0: UInt): UInt = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt()).toUInt()

private fun abiIXAPO_12(self: COpaquePointer?, a0: UInt): UInt = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt()).toUInt()

open class IXAPO(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetRegistrationProperties(ppRegistrationProperties: CPointer<*>?): Int = checkHresult(abiIXAPO_3(ptr, ppRegistrationProperties))
    fun GetRegistrationProperties(ppRegistrationProperties: CValuesRef<*>?): Int = memScoped { GetRegistrationProperties(ppRegistrationProperties?.getPointer(this)) }
    fun IsInputFormatSupported(pOutputFormat: CPointer<*>?, pRequestedInputFormat: CPointer<*>?, ppSupportedInputFormat: CPointer<*>?): Int = checkHresult(abiIXAPO_4(ptr, pOutputFormat, pRequestedInputFormat, ppSupportedInputFormat))
    fun IsInputFormatSupported(pOutputFormat: CValuesRef<*>?, pRequestedInputFormat: CValuesRef<*>?, ppSupportedInputFormat: CValuesRef<*>?): Int = memScoped { IsInputFormatSupported(pOutputFormat?.getPointer(this), pRequestedInputFormat?.getPointer(this), ppSupportedInputFormat?.getPointer(this)) }
    fun IsOutputFormatSupported(pInputFormat: CPointer<*>?, pRequestedOutputFormat: CPointer<*>?, ppSupportedOutputFormat: CPointer<*>?): Int = checkHresult(abiIXAPO_5(ptr, pInputFormat, pRequestedOutputFormat, ppSupportedOutputFormat))
    fun IsOutputFormatSupported(pInputFormat: CValuesRef<*>?, pRequestedOutputFormat: CValuesRef<*>?, ppSupportedOutputFormat: CValuesRef<*>?): Int = memScoped { IsOutputFormatSupported(pInputFormat?.getPointer(this), pRequestedOutputFormat?.getPointer(this), ppSupportedOutputFormat?.getPointer(this)) }
    fun Initialize(pData: CPointer<*>?, DataByteSize: UInt): Int = checkHresult(abiIXAPO_6(ptr, pData, DataByteSize))
    fun Initialize(pData: CValuesRef<*>?, DataByteSize: UInt): Int = memScoped { Initialize(pData?.getPointer(this), DataByteSize) }
    fun Reset(): Unit = abiIXAPO_7(ptr)
    fun LockForProcess(InputLockedParameterCount: UInt, pInputLockedParameters: CPointer<*>?, OutputLockedParameterCount: UInt, pOutputLockedParameters: CPointer<*>?): Int = checkHresult(abiIXAPO_8(ptr, InputLockedParameterCount, pInputLockedParameters, OutputLockedParameterCount, pOutputLockedParameters))
    fun LockForProcess(InputLockedParameterCount: UInt, pInputLockedParameters: CValuesRef<*>?, OutputLockedParameterCount: UInt, pOutputLockedParameters: CValuesRef<*>?): Int = memScoped { LockForProcess(InputLockedParameterCount, pInputLockedParameters?.getPointer(this), OutputLockedParameterCount, pOutputLockedParameters?.getPointer(this)) }
    fun UnlockForProcess(): Unit = abiIXAPO_9(ptr)
    fun Process(InputProcessParameterCount: UInt, pInputProcessParameters: CPointer<*>?, OutputProcessParameterCount: UInt, pOutputProcessParameters: CPointer<*>?, IsEnabled: Int): Unit = abiIXAPO_10(ptr, InputProcessParameterCount, pInputProcessParameters, OutputProcessParameterCount, pOutputProcessParameters, IsEnabled)
    fun Process(InputProcessParameterCount: UInt, pInputProcessParameters: CValuesRef<*>?, OutputProcessParameterCount: UInt, pOutputProcessParameters: CValuesRef<*>?, IsEnabled: Int): Unit = memScoped { Process(InputProcessParameterCount, pInputProcessParameters?.getPointer(this), OutputProcessParameterCount, pOutputProcessParameters?.getPointer(this), IsEnabled) }
    fun CalcInputFrames(OutputFrameCount: UInt): UInt = abiIXAPO_11(ptr, OutputFrameCount)
    fun CalcOutputFrames(InputFrameCount: UInt): UInt = abiIXAPO_12(ptr, InputFrameCount)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa410b984u, 0x9839u, 0x4819u, 0xa0be2856ae6b3adbuL)
    }
}

interface IXAPOImpl {
    fun GetRegistrationProperties(ppRegistrationProperties: COpaquePointer?): Int
    fun IsInputFormatSupported(pOutputFormat: COpaquePointer?, pRequestedInputFormat: COpaquePointer?, ppSupportedInputFormat: COpaquePointer?): Int
    fun IsOutputFormatSupported(pInputFormat: COpaquePointer?, pRequestedOutputFormat: COpaquePointer?, ppSupportedOutputFormat: COpaquePointer?): Int
    fun Initialize(pData: COpaquePointer?, DataByteSize: UInt): Int
    fun LockForProcess(InputLockedParameterCount: UInt, pInputLockedParameters: COpaquePointer?, OutputLockedParameterCount: UInt, pOutputLockedParameters: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa410b984u, 0x9839u, 0x4819u, 0xa0be2856ae6b3adbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa410b984u, 0x9839u, 0x4819u, 0xa0be2856ae6b3adbuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXAPOImpl).GetRegistrationProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXAPOImpl).IsInputFormatSupported(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXAPOImpl).IsOutputFormatSupported(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IXAPOImpl).Initialize(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IXAPOImpl).LockForProcess(a0, a1, a2, a3) } },
                null,
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiIXAPOHrtfParameters_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXAPOHrtfParameters_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXAPOHrtfParameters_5(self: COpaquePointer?, a0: Float): Int = method(self, 5).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIXAPOHrtfParameters_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IXAPOHrtfParameters(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetSourcePosition(position: CPointer<*>?): Int = checkHresult(abiIXAPOHrtfParameters_3(ptr, position))
    fun SetSourcePosition(position: CValuesRef<*>?): Int = memScoped { SetSourcePosition(position?.getPointer(this)) }
    fun SetSourceOrientation(orientation: CPointer<*>?): Int = checkHresult(abiIXAPOHrtfParameters_4(ptr, orientation))
    fun SetSourceOrientation(orientation: CValuesRef<*>?): Int = memScoped { SetSourceOrientation(orientation?.getPointer(this)) }
    fun SetSourceGain(gain: Float): Int = checkHresult(abiIXAPOHrtfParameters_5(ptr, gain))
    fun SetEnvironment(environment: Int): Int = checkHresult(abiIXAPOHrtfParameters_6(ptr, environment))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x15b3cd66u, 0xe9deu, 0x4464u, 0xb6e62bc3cf63d455uL)
    }
}

interface IXAPOHrtfParametersImpl {
    fun SetSourcePosition(position: COpaquePointer?): Int
    fun SetSourceOrientation(orientation: COpaquePointer?): Int
    fun SetSourceGain(gain: Float): Int
    fun SetEnvironment(environment: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x15b3cd66u, 0xe9deu, 0x4464u, 0xb6e62bc3cf63d455uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x15b3cd66u, 0xe9deu, 0x4464u, 0xb6e62bc3cf63d455uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXAPOHrtfParametersImpl).SetSourcePosition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXAPOHrtfParametersImpl).SetSourceOrientation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IXAPOHrtfParametersImpl).SetSourceGain(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IXAPOHrtfParametersImpl).SetEnvironment(a0) } },
            ))
        }
    }
}

private fun abiIXAPOParameters_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Unit = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(self), address(a0), a1.toInt())

private fun abiIXAPOParameters_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Unit = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(self), address(a0), a1.toInt())

open class IXAPOParameters(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetParameters(pParameters: CPointer<*>?, ParameterByteSize: UInt): Unit = abiIXAPOParameters_3(ptr, pParameters, ParameterByteSize)
    fun SetParameters(pParameters: CValuesRef<*>?, ParameterByteSize: UInt): Unit = memScoped { SetParameters(pParameters?.getPointer(this), ParameterByteSize) }
    fun GetParameters(pParameters: CPointer<*>?, ParameterByteSize: UInt): Unit = abiIXAPOParameters_4(ptr, pParameters, ParameterByteSize)
    fun GetParameters(pParameters: CValuesRef<*>?, ParameterByteSize: UInt): Unit = memScoped { GetParameters(pParameters?.getPointer(this), ParameterByteSize) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x26d95c66u, 0x80f2u, 0x499au, 0xad545ae7f01c6d98uL)
    }
}

interface IXAPOParametersImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x26d95c66u, 0x80f2u, 0x499au, 0xad545ae7f01c6d98uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x26d95c66u, 0x80f2u, 0x499au, 0xad545ae7f01c6d98uL)), listOf(
                null,
                null,
            ))
        }
    }
}

private fun abiIXAudio2_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXAudio2_4(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 4).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIXAudio2_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: Float, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Int, Float, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3, address(a4), address(a5), address(a6))

private fun abiIXAudio2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: UInt, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), a3.toInt(), a4.toInt(), address(a5), address(a6))

private fun abiIXAudio2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?, a6: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Int, Int, Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), a3.toInt(), address(a4), address(a5), a6)

private fun abiIXAudio2_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIXAudio2_9(self: COpaquePointer?): Unit = method(self, 9).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiIXAudio2_10(self: COpaquePointer?, a0: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIXAudio2_11(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 11).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIXAudio2_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Unit = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1))

open class IXAudio2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun RegisterForCallbacks(pCallback: CPointer<*>?): Int = checkHresult(abiIXAudio2_3(ptr, pCallback))
    fun RegisterForCallbacks(pCallback: CValuesRef<*>?): Int = memScoped { RegisterForCallbacks(pCallback?.getPointer(this)) }
    fun UnregisterForCallbacks(pCallback: CPointer<*>?): Unit = abiIXAudio2_4(ptr, pCallback)
    fun UnregisterForCallbacks(pCallback: CValuesRef<*>?): Unit = memScoped { UnregisterForCallbacks(pCallback?.getPointer(this)) }
    fun CreateSourceVoice(ppSourceVoice: CPointer<*>?, pSourceFormat: CPointer<*>?, Flags: UInt, MaxFrequencyRatio: Float, pCallback: CPointer<*>?, pSendList: CPointer<*>?, pEffectChain: CPointer<*>?): Int = checkHresult(abiIXAudio2_5(ptr, ppSourceVoice, pSourceFormat, Flags, MaxFrequencyRatio, pCallback, pSendList, pEffectChain))
    fun CreateSourceVoice(ppSourceVoice: CValuesRef<*>?, pSourceFormat: CValuesRef<*>?, Flags: UInt, MaxFrequencyRatio: Float, pCallback: CValuesRef<*>?, pSendList: CValuesRef<*>?, pEffectChain: CValuesRef<*>?): Int = memScoped { CreateSourceVoice(ppSourceVoice?.getPointer(this), pSourceFormat?.getPointer(this), Flags, MaxFrequencyRatio, pCallback?.getPointer(this), pSendList?.getPointer(this), pEffectChain?.getPointer(this)) }
    fun CreateSubmixVoice(ppSubmixVoice: CPointer<*>?, InputChannels: UInt, InputSampleRate: UInt, Flags: UInt, ProcessingStage: UInt, pSendList: CPointer<*>?, pEffectChain: CPointer<*>?): Int = checkHresult(abiIXAudio2_6(ptr, ppSubmixVoice, InputChannels, InputSampleRate, Flags, ProcessingStage, pSendList, pEffectChain))
    fun CreateSubmixVoice(ppSubmixVoice: CValuesRef<*>?, InputChannels: UInt, InputSampleRate: UInt, Flags: UInt, ProcessingStage: UInt, pSendList: CValuesRef<*>?, pEffectChain: CValuesRef<*>?): Int = memScoped { CreateSubmixVoice(ppSubmixVoice?.getPointer(this), InputChannels, InputSampleRate, Flags, ProcessingStage, pSendList?.getPointer(this), pEffectChain?.getPointer(this)) }
    fun CreateMasteringVoice(ppMasteringVoice: CPointer<*>?, InputChannels: UInt, InputSampleRate: UInt, Flags: UInt, szDeviceId: CPointer<*>?, pEffectChain: CPointer<*>?, StreamCategory: Int): Int = checkHresult(abiIXAudio2_7(ptr, ppMasteringVoice, InputChannels, InputSampleRate, Flags, szDeviceId, pEffectChain, StreamCategory))
    fun CreateMasteringVoice(ppMasteringVoice: CValuesRef<*>?, InputChannels: UInt, InputSampleRate: UInt, Flags: UInt, szDeviceId: CValuesRef<*>?, pEffectChain: CValuesRef<*>?, StreamCategory: Int): Int = memScoped { CreateMasteringVoice(ppMasteringVoice?.getPointer(this), InputChannels, InputSampleRate, Flags, szDeviceId?.getPointer(this), pEffectChain?.getPointer(this), StreamCategory) }
    fun StartEngine(): Int = checkHresult(abiIXAudio2_8(ptr))
    fun StopEngine(): Unit = abiIXAudio2_9(ptr)
    fun CommitChanges(OperationSet: UInt): Int = checkHresult(abiIXAudio2_10(ptr, OperationSet))
    fun GetPerformanceData(pPerfData: CPointer<*>?): Unit = abiIXAudio2_11(ptr, pPerfData)
    fun GetPerformanceData(pPerfData: CValuesRef<*>?): Unit = memScoped { GetPerformanceData(pPerfData?.getPointer(this)) }
    fun SetDebugConfiguration(pDebugConfiguration: CPointer<*>?, pReserved: CPointer<*>?): Unit = abiIXAudio2_12(ptr, pDebugConfiguration, pReserved)
    fun SetDebugConfiguration(pDebugConfiguration: CValuesRef<*>?, pReserved: CValuesRef<*>?): Unit = memScoped { SetDebugConfiguration(pDebugConfiguration?.getPointer(this), pReserved?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2b02e3cfu, 0x2e0bu, 0x4ec3u, 0xbe451b2a3fe7210duL)
    }
}

interface IXAudio2Impl {
    fun RegisterForCallbacks(pCallback: COpaquePointer?): Int
    fun CreateSourceVoice(ppSourceVoice: COpaquePointer?, pSourceFormat: COpaquePointer?, Flags: UInt, MaxFrequencyRatio: Float, pCallback: COpaquePointer?, pSendList: COpaquePointer?, pEffectChain: COpaquePointer?): Int
    fun CreateSubmixVoice(ppSubmixVoice: COpaquePointer?, InputChannels: UInt, InputSampleRate: UInt, Flags: UInt, ProcessingStage: UInt, pSendList: COpaquePointer?, pEffectChain: COpaquePointer?): Int
    fun CreateMasteringVoice(ppMasteringVoice: COpaquePointer?, InputChannels: UInt, InputSampleRate: UInt, Flags: UInt, szDeviceId: COpaquePointer?, pEffectChain: COpaquePointer?, StreamCategory: Int): Int
    fun StartEngine(): Int
    fun CommitChanges(OperationSet: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2b02e3cfu, 0x2e0bu, 0x4ec3u, 0xbe451b2a3fe7210duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2b02e3cfu, 0x2e0bu, 0x4ec3u, 0xbe451b2a3fe7210duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXAudio2Impl).RegisterForCallbacks(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: Float, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IXAudio2Impl).CreateSourceVoice(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: UInt, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IXAudio2Impl).CreateSubmixVoice(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: Int -> implemented(self) { (it as IXAudio2Impl).CreateMasteringVoice(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXAudio2Impl).StartEngine() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IXAudio2Impl).CommitChanges(a0) } },
                null,
                null,
            ))
        }
    }
}

private fun abiIXAudio2EngineCallback_0(self: COpaquePointer?): Unit = method(self, 0).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiIXAudio2EngineCallback_1(self: COpaquePointer?): Unit = method(self, 1).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiIXAudio2EngineCallback_2(self: COpaquePointer?, a0: Int): Unit = method(self, 2).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0)

open class IXAudio2EngineCallback(ptr: COpaquePointer) : ComObject(ptr) {
    fun OnProcessingPassStart(): Unit = abiIXAudio2EngineCallback_0(ptr)
    fun OnProcessingPassEnd(): Unit = abiIXAudio2EngineCallback_1(ptr)
    fun OnCriticalError(Error: Int): Unit = abiIXAudio2EngineCallback_2(ptr, Error)
}

private fun abiIXAudio2Extension_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Unit = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1))

private fun abiIXAudio2Extension_4(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 4).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class IXAudio2Extension(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetProcessingQuantum(quantumNumerator: CPointer<*>?, quantumDenominator: CPointer<*>?): Unit = abiIXAudio2Extension_3(ptr, quantumNumerator, quantumDenominator)
    fun GetProcessingQuantum(quantumNumerator: CValuesRef<*>?, quantumDenominator: CValuesRef<*>?): Unit = memScoped { GetProcessingQuantum(quantumNumerator?.getPointer(this), quantumDenominator?.getPointer(this)) }
    fun GetProcessor(processor: CPointer<*>?): Unit = abiIXAudio2Extension_4(ptr, processor)
    fun GetProcessor(processor: CValuesRef<*>?): Unit = memScoped { GetProcessor(processor?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84ac29bbu, 0xd619u, 0x44d2u, 0xb197e4acf7df3ed6uL)
    }
}

interface IXAudio2ExtensionImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84ac29bbu, 0xd619u, 0x44d2u, 0xb197e4acf7df3ed6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x84ac29bbu, 0xd619u, 0x44d2u, 0xb197e4acf7df3ed6uL)), listOf(
                null,
                null,
            ))
        }
    }
}

private fun abiIXAudio2MasteringVoice_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXAudio2MasteringVoice(ptr: COpaquePointer) : IXAudio2Voice(ptr) {
    fun GetChannelMask(pChannelmask: CPointer<*>?): Int = checkHresult(abiIXAudio2MasteringVoice_19(ptr, pChannelmask))
    fun GetChannelMask(pChannelmask: CValuesRef<*>?): Int = memScoped { GetChannelMask(pChannelmask?.getPointer(this)) }
}

private fun abiIXAudio2SourceVoice_19(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIXAudio2SourceVoice_20(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 20).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIXAudio2SourceVoice_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXAudio2SourceVoice_22(self: COpaquePointer?): Int = method(self, 22).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIXAudio2SourceVoice_23(self: COpaquePointer?): Int = method(self, 23).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIXAudio2SourceVoice_24(self: COpaquePointer?, a0: UInt): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIXAudio2SourceVoice_25(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Unit = method(self, 25).toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(self), address(a0), a1.toInt())

private fun abiIXAudio2SourceVoice_26(self: COpaquePointer?, a0: Float, a1: UInt): Int = method(self, 26).toCPointer<CFunction<(Long, Float, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiIXAudio2SourceVoice_27(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 27).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIXAudio2SourceVoice_28(self: COpaquePointer?, a0: UInt): Int = method(self, 28).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IXAudio2SourceVoice(ptr: COpaquePointer) : IXAudio2Voice(ptr) {
    fun Start(Flags: UInt, OperationSet: UInt): Int = checkHresult(abiIXAudio2SourceVoice_19(ptr, Flags, OperationSet))
    fun Stop(Flags: UInt, OperationSet: UInt): Int = checkHresult(abiIXAudio2SourceVoice_20(ptr, Flags, OperationSet))
    fun SubmitSourceBuffer(pBuffer: CPointer<*>?, pBufferWMA: CPointer<*>?): Int = checkHresult(abiIXAudio2SourceVoice_21(ptr, pBuffer, pBufferWMA))
    fun SubmitSourceBuffer(pBuffer: CValuesRef<*>?, pBufferWMA: CValuesRef<*>?): Int = memScoped { SubmitSourceBuffer(pBuffer?.getPointer(this), pBufferWMA?.getPointer(this)) }
    fun FlushSourceBuffers(): Int = checkHresult(abiIXAudio2SourceVoice_22(ptr))
    fun Discontinuity(): Int = checkHresult(abiIXAudio2SourceVoice_23(ptr))
    fun ExitLoop(OperationSet: UInt): Int = checkHresult(abiIXAudio2SourceVoice_24(ptr, OperationSet))
    fun GetState(pVoiceState: CPointer<*>?, Flags: UInt): Unit = abiIXAudio2SourceVoice_25(ptr, pVoiceState, Flags)
    fun GetState(pVoiceState: CValuesRef<*>?, Flags: UInt): Unit = memScoped { GetState(pVoiceState?.getPointer(this), Flags) }
    fun SetFrequencyRatio(Ratio: Float, OperationSet: UInt): Int = checkHresult(abiIXAudio2SourceVoice_26(ptr, Ratio, OperationSet))
    fun GetFrequencyRatio(pRatio: CPointer<*>?): Unit = abiIXAudio2SourceVoice_27(ptr, pRatio)
    fun GetFrequencyRatio(pRatio: CValuesRef<*>?): Unit = memScoped { GetFrequencyRatio(pRatio?.getPointer(this)) }
    fun SetSourceSampleRate(NewSourceSampleRate: UInt): Int = checkHresult(abiIXAudio2SourceVoice_28(ptr, NewSourceSampleRate))
}

open class IXAudio2SubmixVoice(ptr: COpaquePointer) : IXAudio2Voice(ptr) {
}

private fun abiIXAudio2Voice_0(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 0).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIXAudio2Voice_1(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 1).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXAudio2Voice_2(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 2).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXAudio2Voice_3(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIXAudio2Voice_4(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIXAudio2Voice_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Unit = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Unit>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXAudio2Voice_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), a3.toInt())

private fun abiIXAudio2Voice_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt())

private fun abiIXAudio2Voice_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIXAudio2Voice_9(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 9).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIXAudio2Voice_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiIXAudio2Voice_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Unit = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1))

private fun abiIXAudio2Voice_12(self: COpaquePointer?, a0: Float, a1: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Float, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiIXAudio2Voice_13(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 13).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIXAudio2Voice_14(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt())

private fun abiIXAudio2Voice_15(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Unit = method(self, 15).toCPointer<CFunction<(Long, Int, Long) -> Unit>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXAudio2Voice_16(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: UInt): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Int, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), a4.toInt())

private fun abiIXAudio2Voice_17(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Unit = method(self, 17).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Unit>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

private fun abiIXAudio2Voice_18(self: COpaquePointer?): Unit = method(self, 18).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

open class IXAudio2Voice(ptr: COpaquePointer) : ComObject(ptr) {
    fun GetVoiceDetails(pVoiceDetails: CPointer<*>?): Unit = abiIXAudio2Voice_0(ptr, pVoiceDetails)
    fun GetVoiceDetails(pVoiceDetails: CValuesRef<*>?): Unit = memScoped { GetVoiceDetails(pVoiceDetails?.getPointer(this)) }
    fun SetOutputVoices(pSendList: CPointer<*>?): Int = checkHresult(abiIXAudio2Voice_1(ptr, pSendList))
    fun SetOutputVoices(pSendList: CValuesRef<*>?): Int = memScoped { SetOutputVoices(pSendList?.getPointer(this)) }
    fun SetEffectChain(pEffectChain: CPointer<*>?): Int = checkHresult(abiIXAudio2Voice_2(ptr, pEffectChain))
    fun SetEffectChain(pEffectChain: CValuesRef<*>?): Int = memScoped { SetEffectChain(pEffectChain?.getPointer(this)) }
    fun EnableEffect(EffectIndex: UInt, OperationSet: UInt): Int = checkHresult(abiIXAudio2Voice_3(ptr, EffectIndex, OperationSet))
    fun DisableEffect(EffectIndex: UInt, OperationSet: UInt): Int = checkHresult(abiIXAudio2Voice_4(ptr, EffectIndex, OperationSet))
    fun GetEffectState(EffectIndex: UInt, pEnabled: CPointer<*>?): Unit = abiIXAudio2Voice_5(ptr, EffectIndex, pEnabled)
    fun GetEffectState(EffectIndex: UInt, pEnabled: CValuesRef<*>?): Unit = memScoped { GetEffectState(EffectIndex, pEnabled?.getPointer(this)) }
    fun SetEffectParameters(EffectIndex: UInt, pParameters: CPointer<*>?, ParametersByteSize: UInt, OperationSet: UInt): Int = checkHresult(abiIXAudio2Voice_6(ptr, EffectIndex, pParameters, ParametersByteSize, OperationSet))
    fun SetEffectParameters(EffectIndex: UInt, pParameters: CValuesRef<*>?, ParametersByteSize: UInt, OperationSet: UInt): Int = memScoped { SetEffectParameters(EffectIndex, pParameters?.getPointer(this), ParametersByteSize, OperationSet) }
    fun GetEffectParameters(EffectIndex: UInt, pParameters: CPointer<*>?, ParametersByteSize: UInt): Int = checkHresult(abiIXAudio2Voice_7(ptr, EffectIndex, pParameters, ParametersByteSize))
    fun GetEffectParameters(EffectIndex: UInt, pParameters: CValuesRef<*>?, ParametersByteSize: UInt): Int = memScoped { GetEffectParameters(EffectIndex, pParameters?.getPointer(this), ParametersByteSize) }
    fun SetFilterParameters(pParameters: CPointer<*>?, OperationSet: UInt): Int = checkHresult(abiIXAudio2Voice_8(ptr, pParameters, OperationSet))
    fun SetFilterParameters(pParameters: CValuesRef<*>?, OperationSet: UInt): Int = memScoped { SetFilterParameters(pParameters?.getPointer(this), OperationSet) }
    fun GetFilterParameters(pParameters: CPointer<*>?): Unit = abiIXAudio2Voice_9(ptr, pParameters)
    fun GetFilterParameters(pParameters: CValuesRef<*>?): Unit = memScoped { GetFilterParameters(pParameters?.getPointer(this)) }
    fun SetOutputFilterParameters(pDestinationVoice: CPointer<*>?, pParameters: CPointer<*>?, OperationSet: UInt): Int = checkHresult(abiIXAudio2Voice_10(ptr, pDestinationVoice, pParameters, OperationSet))
    fun SetOutputFilterParameters(pDestinationVoice: CValuesRef<*>?, pParameters: CValuesRef<*>?, OperationSet: UInt): Int = memScoped { SetOutputFilterParameters(pDestinationVoice?.getPointer(this), pParameters?.getPointer(this), OperationSet) }
    fun GetOutputFilterParameters(pDestinationVoice: CPointer<*>?, pParameters: CPointer<*>?): Unit = abiIXAudio2Voice_11(ptr, pDestinationVoice, pParameters)
    fun GetOutputFilterParameters(pDestinationVoice: CValuesRef<*>?, pParameters: CValuesRef<*>?): Unit = memScoped { GetOutputFilterParameters(pDestinationVoice?.getPointer(this), pParameters?.getPointer(this)) }
    fun SetVolume(Volume: Float, OperationSet: UInt): Int = checkHresult(abiIXAudio2Voice_12(ptr, Volume, OperationSet))
    fun GetVolume(pVolume: CPointer<*>?): Unit = abiIXAudio2Voice_13(ptr, pVolume)
    fun GetVolume(pVolume: CValuesRef<*>?): Unit = memScoped { GetVolume(pVolume?.getPointer(this)) }
    fun SetChannelVolumes(Channels: UInt, pVolumes: CPointer<*>?, OperationSet: UInt): Int = checkHresult(abiIXAudio2Voice_14(ptr, Channels, pVolumes, OperationSet))
    fun SetChannelVolumes(Channels: UInt, pVolumes: CValuesRef<*>?, OperationSet: UInt): Int = memScoped { SetChannelVolumes(Channels, pVolumes?.getPointer(this), OperationSet) }
    fun GetChannelVolumes(Channels: UInt, pVolumes: CPointer<*>?): Unit = abiIXAudio2Voice_15(ptr, Channels, pVolumes)
    fun GetChannelVolumes(Channels: UInt, pVolumes: CValuesRef<*>?): Unit = memScoped { GetChannelVolumes(Channels, pVolumes?.getPointer(this)) }
    fun SetOutputMatrix(pDestinationVoice: CPointer<*>?, SourceChannels: UInt, DestinationChannels: UInt, pLevelMatrix: CPointer<*>?, OperationSet: UInt): Int = checkHresult(abiIXAudio2Voice_16(ptr, pDestinationVoice, SourceChannels, DestinationChannels, pLevelMatrix, OperationSet))
    fun SetOutputMatrix(pDestinationVoice: CValuesRef<*>?, SourceChannels: UInt, DestinationChannels: UInt, pLevelMatrix: CValuesRef<*>?, OperationSet: UInt): Int = memScoped { SetOutputMatrix(pDestinationVoice?.getPointer(this), SourceChannels, DestinationChannels, pLevelMatrix?.getPointer(this), OperationSet) }
    fun GetOutputMatrix(pDestinationVoice: CPointer<*>?, SourceChannels: UInt, DestinationChannels: UInt, pLevelMatrix: CPointer<*>?): Unit = abiIXAudio2Voice_17(ptr, pDestinationVoice, SourceChannels, DestinationChannels, pLevelMatrix)
    fun GetOutputMatrix(pDestinationVoice: CValuesRef<*>?, SourceChannels: UInt, DestinationChannels: UInt, pLevelMatrix: CValuesRef<*>?): Unit = memScoped { GetOutputMatrix(pDestinationVoice?.getPointer(this), SourceChannels, DestinationChannels, pLevelMatrix?.getPointer(this)) }
    fun DestroyVoice(): Unit = abiIXAudio2Voice_18(ptr)
}

private fun abiIXAudio2VoiceCallback_0(self: COpaquePointer?, a0: UInt): Unit = method(self, 0).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0.toInt())

private fun abiIXAudio2VoiceCallback_1(self: COpaquePointer?): Unit = method(self, 1).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiIXAudio2VoiceCallback_2(self: COpaquePointer?): Unit = method(self, 2).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiIXAudio2VoiceCallback_3(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 3).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIXAudio2VoiceCallback_4(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 4).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIXAudio2VoiceCallback_5(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 5).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIXAudio2VoiceCallback_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Unit = method(self, 6).toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(self), address(a0), a1)

open class IXAudio2VoiceCallback(ptr: COpaquePointer) : ComObject(ptr) {
    fun OnVoiceProcessingPassStart(BytesRequired: UInt): Unit = abiIXAudio2VoiceCallback_0(ptr, BytesRequired)
    fun OnVoiceProcessingPassEnd(): Unit = abiIXAudio2VoiceCallback_1(ptr)
    fun OnStreamEnd(): Unit = abiIXAudio2VoiceCallback_2(ptr)
    fun OnBufferStart(pBufferContext: CPointer<*>?): Unit = abiIXAudio2VoiceCallback_3(ptr, pBufferContext)
    fun OnBufferStart(pBufferContext: CValuesRef<*>?): Unit = memScoped { OnBufferStart(pBufferContext?.getPointer(this)) }
    fun OnBufferEnd(pBufferContext: CPointer<*>?): Unit = abiIXAudio2VoiceCallback_4(ptr, pBufferContext)
    fun OnBufferEnd(pBufferContext: CValuesRef<*>?): Unit = memScoped { OnBufferEnd(pBufferContext?.getPointer(this)) }
    fun OnLoopEnd(pBufferContext: CPointer<*>?): Unit = abiIXAudio2VoiceCallback_5(ptr, pBufferContext)
    fun OnLoopEnd(pBufferContext: CValuesRef<*>?): Unit = memScoped { OnLoopEnd(pBufferContext?.getPointer(this)) }
    fun OnVoiceError(pBufferContext: CPointer<*>?, Error: Int): Unit = abiIXAudio2VoiceCallback_6(ptr, pBufferContext, Error)
    fun OnVoiceError(pBufferContext: CValuesRef<*>?, Error: Int): Unit = memScoped { OnVoiceError(pBufferContext?.getPointer(this), Error) }
}

typealias XAPO_BUFFER_FLAGS = Int

const val XAPO_BUFFER_SILENT: Int = 0

const val XAPO_BUFFER_VALID: Int = 1

class XAPO_LOCKFORPROCESS_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 1)

    var pFormat: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var MaxFrameCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class XAPO_PROCESS_BUFFER_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    var pBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var BufferFlags: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var ValidFrameCount: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class XAPO_REGISTRATION_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1068, 1)

    val clsid: GUID get() = memberAt(0L)
    val FriendlyName: CPointer<UShortVar> get() = arrayMemberAt(16L)
    val CopyrightInfo: CPointer<UShortVar> get() = arrayMemberAt(528L)
    var MajorVersion: UInt
        get() = memberAt<UIntVar>(1040L).value
        set(value) {
            memberAt<UIntVar>(1040L).value = value
        }
    var MinorVersion: UInt
        get() = memberAt<UIntVar>(1044L).value
        set(value) {
            memberAt<UIntVar>(1044L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(1048L).value
        set(value) {
            memberAt<UIntVar>(1048L).value = value
        }
    var MinInputBufferCount: UInt
        get() = memberAt<UIntVar>(1052L).value
        set(value) {
            memberAt<UIntVar>(1052L).value = value
        }
    var MaxInputBufferCount: UInt
        get() = memberAt<UIntVar>(1056L).value
        set(value) {
            memberAt<UIntVar>(1056L).value = value
        }
    var MinOutputBufferCount: UInt
        get() = memberAt<UIntVar>(1060L).value
        set(value) {
            memberAt<UIntVar>(1060L).value = value
        }
    var MaxOutputBufferCount: UInt
        get() = memberAt<UIntVar>(1064L).value
        set(value) {
            memberAt<UIntVar>(1064L).value = value
        }
}

class XAUDIO2FX_REVERB_I3DL2_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(52, 1)

    var WetDryMix: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var Room: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var RoomHF: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var RoomRolloffFactor: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
    var DecayTime: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
    var DecayHFRatio: Float
        get() = memberAt<FloatVar>(20L).value
        set(value) {
            memberAt<FloatVar>(20L).value = value
        }
    var Reflections: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var ReflectionsDelay: Float
        get() = memberAt<FloatVar>(28L).value
        set(value) {
            memberAt<FloatVar>(28L).value = value
        }
    var Reverb: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var ReverbDelay: Float
        get() = memberAt<FloatVar>(36L).value
        set(value) {
            memberAt<FloatVar>(36L).value = value
        }
    var Diffusion: Float
        get() = memberAt<FloatVar>(40L).value
        set(value) {
            memberAt<FloatVar>(40L).value = value
        }
    var Density: Float
        get() = memberAt<FloatVar>(44L).value
        set(value) {
            memberAt<FloatVar>(44L).value = value
        }
    var HFReference: Float
        get() = memberAt<FloatVar>(48L).value
        set(value) {
            memberAt<FloatVar>(48L).value = value
        }
}

class XAUDIO2FX_REVERB_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(57, 1)

    var WetDryMix: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var ReflectionsDelay: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ReverbDelay: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var RearDelay: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
    var SideDelay: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    var PositionLeft: UByte
        get() = memberAt<UByteVar>(11L).value
        set(value) {
            memberAt<UByteVar>(11L).value = value
        }
    var PositionRight: UByte
        get() = memberAt<UByteVar>(12L).value
        set(value) {
            memberAt<UByteVar>(12L).value = value
        }
    var PositionMatrixLeft: UByte
        get() = memberAt<UByteVar>(13L).value
        set(value) {
            memberAt<UByteVar>(13L).value = value
        }
    var PositionMatrixRight: UByte
        get() = memberAt<UByteVar>(14L).value
        set(value) {
            memberAt<UByteVar>(14L).value = value
        }
    var EarlyDiffusion: UByte
        get() = memberAt<UByteVar>(15L).value
        set(value) {
            memberAt<UByteVar>(15L).value = value
        }
    var LateDiffusion: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var LowEQGain: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
    var LowEQCutoff: UByte
        get() = memberAt<UByteVar>(18L).value
        set(value) {
            memberAt<UByteVar>(18L).value = value
        }
    var HighEQGain: UByte
        get() = memberAt<UByteVar>(19L).value
        set(value) {
            memberAt<UByteVar>(19L).value = value
        }
    var HighEQCutoff: UByte
        get() = memberAt<UByteVar>(20L).value
        set(value) {
            memberAt<UByteVar>(20L).value = value
        }
    var RoomFilterFreq: Float
        get() = memberAt<FloatVar>(21L).value
        set(value) {
            memberAt<FloatVar>(21L).value = value
        }
    var RoomFilterMain: Float
        get() = memberAt<FloatVar>(25L).value
        set(value) {
            memberAt<FloatVar>(25L).value = value
        }
    var RoomFilterHF: Float
        get() = memberAt<FloatVar>(29L).value
        set(value) {
            memberAt<FloatVar>(29L).value = value
        }
    var ReflectionsGain: Float
        get() = memberAt<FloatVar>(33L).value
        set(value) {
            memberAt<FloatVar>(33L).value = value
        }
    var ReverbGain: Float
        get() = memberAt<FloatVar>(37L).value
        set(value) {
            memberAt<FloatVar>(37L).value = value
        }
    var DecayTime: Float
        get() = memberAt<FloatVar>(41L).value
        set(value) {
            memberAt<FloatVar>(41L).value = value
        }
    var Density: Float
        get() = memberAt<FloatVar>(45L).value
        set(value) {
            memberAt<FloatVar>(45L).value = value
        }
    var RoomSize: Float
        get() = memberAt<FloatVar>(49L).value
        set(value) {
            memberAt<FloatVar>(49L).value = value
        }
    var DisableLateField: Int
        get() = memberAt<IntVar>(53L).value
        set(value) {
            memberAt<IntVar>(53L).value = value
        }
}

class XAUDIO2FX_VOLUMEMETER_LEVELS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    var pPeakLevels: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pRMSLevels: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ChannelCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class XAUDIO2_BUFFER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 1)

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var AudioBytes: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pAudioData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var PlayBegin: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var PlayLength: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var LoopBegin: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var LoopLength: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var LoopCount: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(36L).value
        set(value) {
            memberAt<COpaquePointerVar>(36L).value = value
        }
}

class XAUDIO2_BUFFER_WMA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 1)

    var pDecodedPacketCumulativeBytes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var PacketCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class XAUDIO2_DEBUG_CONFIGURATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 1)

    var TraceMask: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var BreakMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var LogThreadID: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var LogFileline: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var LogFunctionName: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var LogTiming: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
}

class XAUDIO2_EFFECT_CHAIN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 1)

    var EffectCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pEffectDescriptors: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(4L).value
        set(value) {
            memberAt<COpaquePointerVar>(4L).value = value
        }
}

class XAUDIO2_EFFECT_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    var pEffect: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var InitialState: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var OutputChannels: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class XAUDIO2_FILTER_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 1)

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Frequency: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var OneOverQ: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
}

typealias XAUDIO2_FILTER_TYPE = Int

const val LowPassFilter: Int = 0

const val BandPassFilter: Int = 1

const val HighPassFilter: Int = 2

const val NotchFilter: Int = 3

const val LowPassOnePoleFilter: Int = 4

const val HighPassOnePoleFilter: Int = 5

class XAUDIO2_PERFORMANCE_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 1)

    var AudioCyclesSinceLastQuery: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var TotalCyclesSinceLastQuery: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var MinimumCyclesPerQuantum: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var MaximumCyclesPerQuantum: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var MemoryUsageInBytes: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var CurrentLatencyInSamples: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var GlitchesSinceEngineStarted: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var ActiveSourceVoiceCount: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var TotalSourceVoiceCount: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var ActiveSubmixVoiceCount: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var ActiveResamplerCount: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var ActiveMatrixMixCount: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var ActiveXmaSourceVoices: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var ActiveXmaStreams: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
}

class XAUDIO2_SEND_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 1)

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pOutputVoice: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(4L).value
        set(value) {
            memberAt<COpaquePointerVar>(4L).value = value
        }
}

class XAUDIO2_VOICE_DETAILS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    var CreationFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ActiveFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var InputChannels: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var InputSampleRate: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class XAUDIO2_VOICE_SENDS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 1)

    var SendCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pSends: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(4L).value
        set(value) {
            memberAt<COpaquePointerVar>(4L).value = value
        }
}

class XAUDIO2_VOICE_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    var pCurrentBufferContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var BuffersQueued: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var SamplesPlayed: ULong
        get() = memberAt<ULongVar>(12L).value
        set(value) {
            memberAt<ULongVar>(12L).value = value
        }
}

