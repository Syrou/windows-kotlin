@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.media.audio.directmusic

import kotlinx.cinterop.*
import windows.runtime.*

const val DMUS_MAX_DESCRIPTION: UInt = 0x80u

const val DMUS_MAX_DRIVER: UInt = 0x80u

const val DMUS_EFFECT_NONE: UInt = 0x0u

const val DMUS_EFFECT_REVERB: UInt = 0x1u

const val DMUS_EFFECT_CHORUS: UInt = 0x2u

const val DMUS_EFFECT_DELAY: UInt = 0x4u

const val DMUS_PC_INPUTCLASS: UInt = 0x0u

const val DMUS_PC_OUTPUTCLASS: UInt = 0x1u

const val DMUS_PC_DLS: UInt = 0x1u

const val DMUS_PC_EXTERNAL: UInt = 0x2u

const val DMUS_PC_SOFTWARESYNTH: UInt = 0x4u

const val DMUS_PC_MEMORYSIZEFIXED: UInt = 0x8u

const val DMUS_PC_GMINHARDWARE: UInt = 0x10u

const val DMUS_PC_GSINHARDWARE: UInt = 0x20u

const val DMUS_PC_XGINHARDWARE: UInt = 0x40u

const val DMUS_PC_DIRECTSOUND: UInt = 0x80u

const val DMUS_PC_SHAREABLE: UInt = 0x100u

const val DMUS_PC_DLS2: UInt = 0x200u

const val DMUS_PC_AUDIOPATH: UInt = 0x400u

const val DMUS_PC_WAVE: UInt = 0x800u

const val DMUS_PC_SYSTEMMEMORY: UInt = 0x7fffffffu

const val DMUS_PORT_WINMM_DRIVER: UInt = 0x0u

const val DMUS_PORT_USER_MODE_SYNTH: UInt = 0x1u

const val DMUS_PORT_KERNEL_MODE: UInt = 0x2u

const val DMUS_PORTPARAMS_VOICES: UInt = 0x1u

const val DMUS_PORTPARAMS_CHANNELGROUPS: UInt = 0x2u

const val DMUS_PORTPARAMS_AUDIOCHANNELS: UInt = 0x4u

const val DMUS_PORTPARAMS_SAMPLERATE: UInt = 0x8u

const val DMUS_PORTPARAMS_EFFECTS: UInt = 0x20u

const val DMUS_PORTPARAMS_SHARE: UInt = 0x40u

const val DMUS_PORTPARAMS_FEATURES: UInt = 0x80u

const val DMUS_PORT_FEATURE_AUDIOPATH: UInt = 0x1u

const val DMUS_PORT_FEATURE_STREAMING: UInt = 0x2u

const val DMUS_SYNTHSTATS_VOICES: UInt = 0x1u

const val DMUS_SYNTHSTATS_TOTAL_CPU: UInt = 0x2u

const val DMUS_SYNTHSTATS_CPU_PER_VOICE: UInt = 0x4u

const val DMUS_SYNTHSTATS_LOST_NOTES: UInt = 0x8u

const val DMUS_SYNTHSTATS_PEAK_VOLUME: UInt = 0x10u

const val DMUS_SYNTHSTATS_FREE_MEMORY: UInt = 0x20u

const val DMUS_SYNTHSTATS_SYSTEMMEMORY: UInt = 0x7fffffffu

const val DMUS_CLOCKF_GLOBAL: UInt = 0x1u

const val DSBUSID_FIRST_SPKR_LOC: UInt = 0x0u

const val DSBUSID_FRONT_LEFT: UInt = 0x0u

const val DSBUSID_LEFT: UInt = 0x0u

const val DSBUSID_FRONT_RIGHT: UInt = 0x1u

const val DSBUSID_RIGHT: UInt = 0x1u

const val DSBUSID_FRONT_CENTER: UInt = 0x2u

const val DSBUSID_LOW_FREQUENCY: UInt = 0x3u

const val DSBUSID_BACK_LEFT: UInt = 0x4u

const val DSBUSID_BACK_RIGHT: UInt = 0x5u

const val DSBUSID_FRONT_LEFT_OF_CENTER: UInt = 0x6u

const val DSBUSID_FRONT_RIGHT_OF_CENTER: UInt = 0x7u

const val DSBUSID_BACK_CENTER: UInt = 0x8u

const val DSBUSID_SIDE_LEFT: UInt = 0x9u

const val DSBUSID_SIDE_RIGHT: UInt = 0xau

const val DSBUSID_TOP_CENTER: UInt = 0xbu

const val DSBUSID_TOP_FRONT_LEFT: UInt = 0xcu

const val DSBUSID_TOP_FRONT_CENTER: UInt = 0xdu

const val DSBUSID_TOP_FRONT_RIGHT: UInt = 0xeu

const val DSBUSID_TOP_BACK_LEFT: UInt = 0xfu

const val DSBUSID_TOP_BACK_CENTER: UInt = 0x10u

const val DSBUSID_TOP_BACK_RIGHT: UInt = 0x11u

const val DSBUSID_LAST_SPKR_LOC: UInt = 0x11u

const val DSBUSID_REVERB_SEND: UInt = 0x40u

const val DSBUSID_CHORUS_SEND: UInt = 0x41u

const val DSBUSID_DYNAMIC_0: UInt = 0x200u

const val DSBUSID_NULL: UInt = 0xffffffffu

const val DAUD_CRITICAL_VOICE_PRIORITY: UInt = 0xf0000000u

const val DAUD_HIGH_VOICE_PRIORITY: UInt = 0xc0000000u

const val DAUD_STANDARD_VOICE_PRIORITY: UInt = 0x80000000u

const val DAUD_LOW_VOICE_PRIORITY: UInt = 0x40000000u

const val DAUD_PERSIST_VOICE_PRIORITY: UInt = 0x10000000u

const val DAUD_CHAN1_VOICE_PRIORITY_OFFSET: UInt = 0xeu

const val DAUD_CHAN2_VOICE_PRIORITY_OFFSET: UInt = 0xdu

const val DAUD_CHAN3_VOICE_PRIORITY_OFFSET: UInt = 0xcu

const val DAUD_CHAN4_VOICE_PRIORITY_OFFSET: UInt = 0xbu

const val DAUD_CHAN5_VOICE_PRIORITY_OFFSET: UInt = 0xau

const val DAUD_CHAN6_VOICE_PRIORITY_OFFSET: UInt = 0x9u

const val DAUD_CHAN7_VOICE_PRIORITY_OFFSET: UInt = 0x8u

const val DAUD_CHAN8_VOICE_PRIORITY_OFFSET: UInt = 0x7u

const val DAUD_CHAN9_VOICE_PRIORITY_OFFSET: UInt = 0x6u

const val DAUD_CHAN10_VOICE_PRIORITY_OFFSET: UInt = 0xfu

const val DAUD_CHAN11_VOICE_PRIORITY_OFFSET: UInt = 0x5u

const val DAUD_CHAN12_VOICE_PRIORITY_OFFSET: UInt = 0x4u

const val DAUD_CHAN13_VOICE_PRIORITY_OFFSET: UInt = 0x3u

const val DAUD_CHAN14_VOICE_PRIORITY_OFFSET: UInt = 0x2u

const val DAUD_CHAN15_VOICE_PRIORITY_OFFSET: UInt = 0x1u

const val DAUD_CHAN16_VOICE_PRIORITY_OFFSET: UInt = 0x0u

val CLSID_DirectMusic: CValue<GUID> get() = guidOf(0x636b9f10u, 0xc7du, 0x11d1u, 0x95b20020afdc7421uL)

val CLSID_DirectMusicCollection: CValue<GUID> get() = guidOf(0x480ff4b0u, 0x28b2u, 0x11d1u, 0xbef700c04fbf8fefuL)

val CLSID_DirectMusicSynth: CValue<GUID> get() = guidOf(0x58c2b4d0u, 0x46e7u, 0x11d1u, 0x89ac00a0c9054129uL)

val GUID_DMUS_PROP_GM_Hardware: CValue<GUID> get() = guidOf(0x178f2f24u, 0xc364u, 0x11d1u, 0xa7600000f875ac12uL)

val GUID_DMUS_PROP_GS_Hardware: CValue<GUID> get() = guidOf(0x178f2f25u, 0xc364u, 0x11d1u, 0xa7600000f875ac12uL)

val GUID_DMUS_PROP_XG_Hardware: CValue<GUID> get() = guidOf(0x178f2f26u, 0xc364u, 0x11d1u, 0xa7600000f875ac12uL)

val GUID_DMUS_PROP_XG_Capable: CValue<GUID> get() = guidOf(0x6496aba1u, 0x61b0u, 0x11d2u, 0xafa600aa0024d8b6uL)

val GUID_DMUS_PROP_GS_Capable: CValue<GUID> get() = guidOf(0x6496aba2u, 0x61b0u, 0x11d2u, 0xafa600aa0024d8b6uL)

val GUID_DMUS_PROP_DLS1: CValue<GUID> get() = guidOf(0x178f2f27u, 0xc364u, 0x11d1u, 0xa7600000f875ac12uL)

val GUID_DMUS_PROP_DLS2: CValue<GUID> get() = guidOf(0xf14599e5u, 0x4689u, 0x11d2u, 0xafa600aa0024d8b6uL)

val GUID_DMUS_PROP_INSTRUMENT2: CValue<GUID> get() = guidOf(0x865fd372u, 0x9f67u, 0x11d2u, 0x872a00600893b1bduL)

val GUID_DMUS_PROP_SynthSink_DSOUND: CValue<GUID> get() = guidOf(0xaa97844u, 0xc877u, 0x11d1u, 0x870c00600893b1bduL)

val GUID_DMUS_PROP_SynthSink_WAVE: CValue<GUID> get() = guidOf(0xaa97845u, 0xc877u, 0x11d1u, 0x870c00600893b1bduL)

val GUID_DMUS_PROP_SampleMemorySize: CValue<GUID> get() = guidOf(0x178f2f28u, 0xc364u, 0x11d1u, 0xa7600000f875ac12uL)

val GUID_DMUS_PROP_SamplePlaybackRate: CValue<GUID> get() = guidOf(0x2a91f713u, 0xa4bfu, 0x11d2u, 0xbbdf00600833dbd8uL)

val GUID_DMUS_PROP_WriteLatency: CValue<GUID> get() = guidOf(0x268a0fa0u, 0x60f2u, 0x11d2u, 0xafa600aa0024d8b6uL)

val GUID_DMUS_PROP_WritePeriod: CValue<GUID> get() = guidOf(0x268a0fa1u, 0x60f2u, 0x11d2u, 0xafa600aa0024d8b6uL)

val GUID_DMUS_PROP_MemorySize: CValue<GUID> get() = guidOf(0x178f2f28u, 0xc364u, 0x11d1u, 0xa7600000f875ac12uL)

val GUID_DMUS_PROP_WavesReverb: CValue<GUID> get() = guidOf(0x4cb5622u, 0x32e5u, 0x11d2u, 0xafa600aa0024d8b6uL)

val GUID_DMUS_PROP_Effects: CValue<GUID> get() = guidOf(0xcda8d611u, 0x684au, 0x11d2u, 0x871e00600893b1bduL)

val GUID_DMUS_PROP_LegacyCaps: CValue<GUID> get() = guidOf(0xcfa7cdc2u, 0xa1u, 0x11d2u, 0xaad50000f875ac12uL)

val GUID_DMUS_PROP_Volume: CValue<GUID> get() = guidOf(0xfedfae25u, 0xe46eu, 0x11d1u, 0xaace0000f875ac12uL)

const val DMUS_VOLUME_MAX: UInt = 0x7d0u

const val DMUS_VOLUME_MIN: Int = -20000

const val DMUS_EVENT_STRUCTURED: UInt = 0x1u

const val DMUS_DOWNLOADINFO_INSTRUMENT: UInt = 0x1u

const val DMUS_DOWNLOADINFO_WAVE: UInt = 0x2u

const val DMUS_DOWNLOADINFO_INSTRUMENT2: UInt = 0x3u

const val DMUS_DOWNLOADINFO_WAVEARTICULATION: UInt = 0x4u

const val DMUS_DOWNLOADINFO_STREAMINGWAVE: UInt = 0x5u

const val DMUS_DOWNLOADINFO_ONESHOTWAVE: UInt = 0x6u

const val DMUS_DEFAULT_SIZE_OFFSETTABLE: UInt = 0x1u

const val DMUS_INSTRUMENT_GM_INSTRUMENT: UInt = 0x1u

const val DMUS_MIN_DATA_SIZE: UInt = 0x4u

const val CONN_SRC_NONE: UInt = 0x0u

const val CONN_SRC_LFO: UInt = 0x1u

const val CONN_SRC_KEYONVELOCITY: UInt = 0x2u

const val CONN_SRC_KEYNUMBER: UInt = 0x3u

const val CONN_SRC_EG1: UInt = 0x4u

const val CONN_SRC_EG2: UInt = 0x5u

const val CONN_SRC_PITCHWHEEL: UInt = 0x6u

const val CONN_SRC_CC1: UInt = 0x81u

const val CONN_SRC_CC7: UInt = 0x87u

const val CONN_SRC_CC10: UInt = 0x8au

const val CONN_SRC_CC11: UInt = 0x8bu

const val CONN_DST_NONE: UInt = 0x0u

const val CONN_DST_ATTENUATION: UInt = 0x1u

const val CONN_DST_PITCH: UInt = 0x3u

const val CONN_DST_PAN: UInt = 0x4u

const val CONN_DST_LFO_FREQUENCY: UInt = 0x104u

const val CONN_DST_LFO_STARTDELAY: UInt = 0x105u

const val CONN_DST_EG1_ATTACKTIME: UInt = 0x206u

const val CONN_DST_EG1_DECAYTIME: UInt = 0x207u

const val CONN_DST_EG1_RELEASETIME: UInt = 0x209u

const val CONN_DST_EG1_SUSTAINLEVEL: UInt = 0x20au

const val CONN_DST_EG2_ATTACKTIME: UInt = 0x30au

const val CONN_DST_EG2_DECAYTIME: UInt = 0x30bu

const val CONN_DST_EG2_RELEASETIME: UInt = 0x30du

const val CONN_DST_EG2_SUSTAINLEVEL: UInt = 0x30eu

const val CONN_TRN_NONE: UInt = 0x0u

const val CONN_TRN_CONCAVE: UInt = 0x1u

const val F_INSTRUMENT_DRUMS: UInt = 0x80000000u

const val F_RGN_OPTION_SELFNONEXCLUSIVE: UInt = 0x1u

const val WAVELINK_CHANNEL_LEFT: Int = 1

const val WAVELINK_CHANNEL_RIGHT: Int = 2

const val F_WAVELINK_PHASE_MASTER: UInt = 0x1u

const val POOL_CUE_NULL: Int = -1

const val F_WSMP_NO_TRUNCATION: Int = 1

const val F_WSMP_NO_COMPRESSION: Int = 2

const val WLOOP_TYPE_FORWARD: UInt = 0x0u

const val CONN_SRC_POLYPRESSURE: UInt = 0x7u

const val CONN_SRC_CHANNELPRESSURE: UInt = 0x8u

const val CONN_SRC_VIBRATO: UInt = 0x9u

const val CONN_SRC_MONOPRESSURE: UInt = 0xau

const val CONN_SRC_CC91: UInt = 0xdbu

const val CONN_SRC_CC93: UInt = 0xddu

const val CONN_DST_GAIN: UInt = 0x1u

const val CONN_DST_KEYNUMBER: UInt = 0x5u

const val CONN_DST_LEFT: UInt = 0x10u

const val CONN_DST_RIGHT: UInt = 0x11u

const val CONN_DST_CENTER: UInt = 0x12u

const val CONN_DST_LEFTREAR: UInt = 0x13u

const val CONN_DST_RIGHTREAR: UInt = 0x14u

const val CONN_DST_LFE_CHANNEL: UInt = 0x15u

const val CONN_DST_CHORUS: UInt = 0x80u

const val CONN_DST_REVERB: UInt = 0x81u

const val CONN_DST_VIB_FREQUENCY: UInt = 0x114u

const val CONN_DST_VIB_STARTDELAY: UInt = 0x115u

const val CONN_DST_EG1_DELAYTIME: UInt = 0x20bu

const val CONN_DST_EG1_HOLDTIME: UInt = 0x20cu

const val CONN_DST_EG1_SHUTDOWNTIME: UInt = 0x20du

const val CONN_DST_EG2_DELAYTIME: UInt = 0x30fu

const val CONN_DST_EG2_HOLDTIME: UInt = 0x310u

const val CONN_DST_FILTER_CUTOFF: UInt = 0x500u

const val CONN_DST_FILTER_Q: UInt = 0x501u

const val CONN_TRN_CONVEX: UInt = 0x2u

const val CONN_TRN_SWITCH: UInt = 0x3u

const val DLS_CDL_AND: UInt = 0x1u

const val DLS_CDL_OR: UInt = 0x2u

const val DLS_CDL_XOR: UInt = 0x3u

const val DLS_CDL_ADD: UInt = 0x4u

const val DLS_CDL_SUBTRACT: UInt = 0x5u

const val DLS_CDL_MULTIPLY: UInt = 0x6u

const val DLS_CDL_DIVIDE: UInt = 0x7u

const val DLS_CDL_LOGICAL_AND: UInt = 0x8u

const val DLS_CDL_LOGICAL_OR: UInt = 0x9u

const val DLS_CDL_LT: UInt = 0xau

const val DLS_CDL_LE: UInt = 0xbu

const val DLS_CDL_GT: UInt = 0xcu

const val DLS_CDL_GE: UInt = 0xdu

const val DLS_CDL_EQ: UInt = 0xeu

const val DLS_CDL_NOT: UInt = 0xfu

const val DLS_CDL_CONST: UInt = 0x10u

const val DLS_CDL_QUERY: UInt = 0x11u

const val DLS_CDL_QUERYSUPPORTED: UInt = 0x12u

const val WLOOP_TYPE_RELEASE: UInt = 0x2u

const val F_WAVELINK_MULTICHANNEL: UInt = 0x2u

val DLSID_GMInHardware: CValue<GUID> get() = guidOf(0x178f2f24u, 0xc364u, 0x11d1u, 0xa7600000f875ac12uL)

val DLSID_GSInHardware: CValue<GUID> get() = guidOf(0x178f2f25u, 0xc364u, 0x11d1u, 0xa7600000f875ac12uL)

val DLSID_XGInHardware: CValue<GUID> get() = guidOf(0x178f2f26u, 0xc364u, 0x11d1u, 0xa7600000f875ac12uL)

val DLSID_SupportsDLS1: CValue<GUID> get() = guidOf(0x178f2f27u, 0xc364u, 0x11d1u, 0xa7600000f875ac12uL)

val DLSID_SupportsDLS2: CValue<GUID> get() = guidOf(0xf14599e5u, 0x4689u, 0x11d2u, 0xafa600aa0024d8b6uL)

val DLSID_SampleMemorySize: CValue<GUID> get() = guidOf(0x178f2f28u, 0xc364u, 0x11d1u, 0xa7600000f875ac12uL)

val DLSID_ManufacturersID: CValue<GUID> get() = guidOf(0xb03e1181u, 0x8095u, 0x11d2u, 0xa1ef00600833dbd8uL)

val DLSID_ProductID: CValue<GUID> get() = guidOf(0xb03e1182u, 0x8095u, 0x11d2u, 0xa1ef00600833dbd8uL)

val DLSID_SamplePlaybackRate: CValue<GUID> get() = guidOf(0x2a91f713u, 0xa4bfu, 0x11d2u, 0xbbdf00600833dbd8uL)

const val REGSTR_PATH_SOFTWARESYNTHS: String = "Software\\Microsoft\\DirectMusic\\SoftwareSynths"

const val REFRESH_F_LASTBUFFER: UInt = 0x1u

val CLSID_DirectMusicSynthSink: CValue<GUID> get() = guidOf(0xaec17ce3u, 0xa514u, 0x11d1u, 0xafa600aa0024d8b6uL)

val GUID_DMUS_PROP_SetSynthSink: CValue<GUID> get() = guidOf(0xa3a5ba5u, 0x37b6u, 0x11d2u, 0xb9f90000f875ac12uL)

val GUID_DMUS_PROP_SinkUsesDSound: CValue<GUID> get() = guidOf(0xbe208857u, 0x8952u, 0x11d2u, 0xba1c0000f875ac12uL)

val CLSID_DirectSoundPrivate: CValue<GUID> get() = guidOf(0x11ab3ec0u, 0x25ecu, 0x11d1u, 0xa4d800c04fc28acauL)

val DSPROPSETID_DirectSoundDevice: CValue<GUID> get() = guidOf(0x84624f82u, 0x25ecu, 0x11d1u, 0xa4d800c04fc28acauL)

const val DV_DVSD_NTSC_FRAMESIZE: Int = 120000

const val DV_DVSD_PAL_FRAMESIZE: Int = 144000

const val DV_SMCHN: UInt = 0xe000u

const val DV_AUDIOMODE: UInt = 0xf00u

const val DV_AUDIOSMP: UInt = 0x38000000u

const val DV_AUDIOQU: UInt = 0x7000000u

const val DV_NTSCPAL: UInt = 0x200000u

const val DV_STYPE: UInt = 0x1f0000u

const val DV_NTSC: UInt = 0x0u

const val DV_PAL: UInt = 0x1u

const val DV_SD: UInt = 0x0u

const val DV_HD: UInt = 0x1u

const val DV_SL: UInt = 0x2u

const val DV_CAP_AUD16Bits: UInt = 0x0u

const val DV_CAP_AUD12Bits: UInt = 0x1u

const val SIZE_DVINFO: UInt = 0x20u

class CONNECTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var usSource: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var usControl: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var usDestination: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var usTransform: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var lScale: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class CONNECTIONLIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cConnections: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias DIRECTSOUNDDEVICE_DATAFLOW = Int

const val DIRECTSOUNDDEVICE_DATAFLOW_RENDER: Int = 0

const val DIRECTSOUNDDEVICE_DATAFLOW_CAPTURE: Int = 1

typealias DIRECTSOUNDDEVICE_TYPE = Int

const val DIRECTSOUNDDEVICE_TYPE_EMULATED: Int = 0

const val DIRECTSOUNDDEVICE_TYPE_VXD: Int = 1

const val DIRECTSOUNDDEVICE_TYPE_WDM: Int = 2

class DLSHEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var cInstruments: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class DLSID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var ulData1: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var usData2: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var usData3: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    val abData4: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

class DLSVERSION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwVersionMS: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwVersionLS: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class DMUS_ARTICPARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 4)

    val LFO: DMUS_LFOPARAMS get() = memberAt(0L)
    val VolEG: DMUS_VEGPARAMS get() = memberAt(24L)
    val PitchEG: DMUS_PEGPARAMS get() = memberAt(48L)
    val Misc: DMUS_MSCPARAMS get() = memberAt(76L)
}

class DMUS_ARTICULATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var ulArt1Idx: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulFirstExtCkIdx: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class DMUS_ARTICULATION2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var ulArtIdx: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulFirstExtCkIdx: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ulNextArtIdx: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class DMUS_BUFFERDESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val guidBufferFormat: GUID get() = memberAt(8L)
    var cbBuffer: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class DMUS_CLOCKINFO7(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(280, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ctType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val guidClock: GUID get() = memberAt(8L)
    val wszDescription: CPointer<UShortVar> get() = arrayMemberAt(24L)
}

class DMUS_CLOCKINFO8(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(284, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ctType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val guidClock: GUID get() = memberAt(8L)
    val wszDescription: CPointer<UShortVar> get() = arrayMemberAt(24L)
    var dwFlags: UInt
        get() = memberAt<UIntVar>(280L).value
        set(value) {
            memberAt<UIntVar>(280L).value = value
        }
}

typealias DMUS_CLOCKTYPE = Int

const val DMUS_CLOCK_SYSTEM: Int = 0

const val DMUS_CLOCK_WAVE: Int = 1

class DMUS_COPYRIGHT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val byCopyright: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class DMUS_DOWNLOADINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var dwDLType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwDLId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwNumOffsetTableEntries: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cbSize: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class DMUS_EVENTHEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var cbEvent: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwChannelGroup: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var rtDelta: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class DMUS_EXTENSIONCHUNK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulNextExtCkIdx: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ExtCkID: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val byExtCk: CPointer<UByteVar> get() = arrayMemberAt(12L)
}

class DMUS_INSTRUMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var ulPatch: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulFirstRegionIdx: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ulGlobalArtIdx: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ulFirstExtCkIdx: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ulCopyrightIdx: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ulFlags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class DMUS_LFOPARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var pcFrequency: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var tcDelay: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var gcVolumeScale: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var pcPitchScale: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var gcMWToVolume: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var pcMWToPitch: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
}

class DMUS_MSCPARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var ptDefaultPan: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class DMUS_NOTERANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwLowNote: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwHighNote: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class DMUS_OFFSETTABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    val ulOffsetTable: CPointer<UIntVar> get() = arrayMemberAt(0L)
}

class DMUS_PEGPARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var tcAttack: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var tcDecay: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var ptSustain: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var tcRelease: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var tcVel2Attack: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var tcKey2Decay: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var pcRange: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
}

class DMUS_PORTCAPS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(308, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val guidPort: GUID get() = memberAt(8L)
    var dwClass: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwType: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwMemorySize: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwMaxChannelGroups: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var dwMaxVoices: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwMaxAudioChannels: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var dwEffectFlags: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    val wszDescription: CPointer<UShortVar> get() = arrayMemberAt(52L)
}

class DMUS_PORTPARAMS7(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwValidParams: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwVoices: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwChannelGroups: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwAudioChannels: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwSampleRate: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwEffectFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var fShare: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
}

class DMUS_PORTPARAMS8(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwValidParams: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwVoices: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwChannelGroups: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwAudioChannels: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwSampleRate: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwEffectFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var fShare: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var dwFeatures: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class DMUS_REGION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 4)

    val RangeKey: RGNRANGE get() = memberAt(0L)
    val RangeVelocity: RGNRANGE get() = memberAt(4L)
    var fusOptions: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var usKeyGroup: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var ulRegionArtIdx: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ulNextRegionIdx: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ulFirstExtCkIdx: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val WaveLink: WAVELINK get() = memberAt(24L)
    val WSMP: WSMPL get() = memberAt(36L)
    val WLOOP: CPointer<WLOOP> get() = arrayMemberAt(56L)
}

class DMUS_SYNTHSTATS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwValidStats: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwVoices: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwTotalCPU: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwCPUPerVoice: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwLostNotes: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwFreeMemory: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var lPeakVolume: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
}

class DMUS_SYNTHSTATS8(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwValidStats: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwVoices: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwTotalCPU: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwCPUPerVoice: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwLostNotes: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwFreeMemory: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var lPeakVolume: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var dwSynthMemUse: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class DMUS_VEGPARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var tcAttack: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var tcDecay: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var ptSustain: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var tcRelease: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var tcVel2Attack: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var tcKey2Decay: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
}

class DMUS_VOICE_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var bExists: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var spPosition: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class DMUS_WAVE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var ulFirstExtCkIdx: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulCopyrightIdx: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ulWaveDataIdx: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val WaveformatEx: windows.win32.media.audio.WAVEFORMATEX get() = memberAt(12L)
}

class DMUS_WAVEARTDL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var ulDownloadIdIdx: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulBus: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ulBuffers: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ulMasterDLId: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var usOptions: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
}

class DMUS_WAVEDATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val byData: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class DMUS_WAVEDL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var cbWaveData: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class DMUS_WAVES_REVERB_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var fInGain: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var fReverbMix: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var fReverbTime: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var fHighFreqRTRatio: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
}

typealias DSPROPERTY_DIRECTSOUNDDEVICE = Int

const val DSPROPERTY_DIRECTSOUNDDEVICE_WAVEDEVICEMAPPING_A: Int = 1

const val DSPROPERTY_DIRECTSOUNDDEVICE_DESCRIPTION_1: Int = 2

const val DSPROPERTY_DIRECTSOUNDDEVICE_ENUMERATE_1: Int = 3

const val DSPROPERTY_DIRECTSOUNDDEVICE_WAVEDEVICEMAPPING_W: Int = 4

const val DSPROPERTY_DIRECTSOUNDDEVICE_DESCRIPTION_A: Int = 5

const val DSPROPERTY_DIRECTSOUNDDEVICE_DESCRIPTION_W: Int = 6

const val DSPROPERTY_DIRECTSOUNDDEVICE_ENUMERATE_A: Int = 7

const val DSPROPERTY_DIRECTSOUNDDEVICE_ENUMERATE_W: Int = 8

class DSPROPERTY_DIRECTSOUNDDEVICE_DESCRIPTION_1_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1580, 4)

    val DeviceId: GUID get() = memberAt(0L)
    val DescriptionA: CPointer<ByteVar> get() = arrayMemberAt(16L)
    val DescriptionW: CPointer<UShortVar> get() = arrayMemberAt(272L)
    val ModuleA: CPointer<ByteVar> get() = arrayMemberAt(784L)
    val ModuleW: CPointer<UShortVar> get() = arrayMemberAt(1044L)
    var Type: Int
        get() = memberAt<IntVar>(1564L).value
        set(value) {
            memberAt<IntVar>(1564L).value = value
        }
    var DataFlow: Int
        get() = memberAt<IntVar>(1568L).value
        set(value) {
            memberAt<IntVar>(1568L).value = value
        }
    var WaveDeviceId: UInt
        get() = memberAt<UIntVar>(1572L).value
        set(value) {
            memberAt<UIntVar>(1572L).value = value
        }
    var Devnode: UInt
        get() = memberAt<UIntVar>(1576L).value
        set(value) {
            memberAt<UIntVar>(1576L).value = value
        }
}

class DSPROPERTY_DIRECTSOUNDDEVICE_DESCRIPTION_A_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var DataFlow: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val DeviceId: GUID get() = memberAt(8L)
    var Description: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Module: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var Interface: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var WaveDeviceId: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
}

class DSPROPERTY_DIRECTSOUNDDEVICE_DESCRIPTION_W_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var DataFlow: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val DeviceId: GUID get() = memberAt(8L)
    var Description: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Module: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var Interface: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var WaveDeviceId: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
}

class DSPROPERTY_DIRECTSOUNDDEVICE_ENUMERATE_1_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Callback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Context: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DSPROPERTY_DIRECTSOUNDDEVICE_ENUMERATE_A_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Callback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Context: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DSPROPERTY_DIRECTSOUNDDEVICE_ENUMERATE_W_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Callback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Context: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DSPROPERTY_DIRECTSOUNDDEVICE_WAVEDEVICEMAPPING_A_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var DeviceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var DataFlow: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    val DeviceId: GUID get() = memberAt(12L)
}

class DSPROPERTY_DIRECTSOUNDDEVICE_WAVEDEVICEMAPPING_W_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var DeviceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var DataFlow: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    val DeviceId: GUID get() = memberAt(12L)
}

class DVAudInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 2)

    val bAudStyle: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val bAudQu: CPointer<UByteVar> get() = arrayMemberAt(2L)
    var bNumAudPin: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    val wAvgSamplesPerPinPerFrm: CPointer<UShortVar> get() = arrayMemberAt(6L)
    var wBlkMode: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var wDIFMode: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var wBlkDiv: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
}

private fun abiIDirectMusic_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDirectMusic_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDirectMusic_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIDirectMusic_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDirectMusic_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDirectMusic_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectMusic_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDirectMusic_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectMusic_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDirectMusic(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun EnumPort(dwIndex: UInt, pPortCaps: CPointer<*>?): Int = checkHresult(abiIDirectMusic_3(ptr, dwIndex, pPortCaps))
    fun EnumPort(dwIndex: UInt, pPortCaps: CValuesRef<*>?): Int = memScoped { EnumPort(dwIndex, pPortCaps?.getPointer(this)) }
    fun CreateMusicBuffer(pBufferDesc: CPointer<*>?, ppBuffer: CPointer<*>?, pUnkOuter: CPointer<*>?): Int = checkHresult(abiIDirectMusic_4(ptr, pBufferDesc, ppBuffer, pUnkOuter))
    fun CreateMusicBuffer(pBufferDesc: CValuesRef<*>?, ppBuffer: CValuesRef<*>?, pUnkOuter: CValuesRef<*>?): Int = memScoped { CreateMusicBuffer(pBufferDesc?.getPointer(this), ppBuffer?.getPointer(this), pUnkOuter?.getPointer(this)) }
    fun CreatePort(rclsidPort: CPointer<*>?, pPortParams: CPointer<*>?, ppPort: CPointer<*>?, pUnkOuter: CPointer<*>?): Int = checkHresult(abiIDirectMusic_5(ptr, rclsidPort, pPortParams, ppPort, pUnkOuter))
    fun CreatePort(rclsidPort: CValuesRef<*>?, pPortParams: CValuesRef<*>?, ppPort: CValuesRef<*>?, pUnkOuter: CValuesRef<*>?): Int = memScoped { CreatePort(rclsidPort?.getPointer(this), pPortParams?.getPointer(this), ppPort?.getPointer(this), pUnkOuter?.getPointer(this)) }
    fun EnumMasterClock(dwIndex: UInt, lpClockInfo: CPointer<*>?): Int = checkHresult(abiIDirectMusic_6(ptr, dwIndex, lpClockInfo))
    fun EnumMasterClock(dwIndex: UInt, lpClockInfo: CValuesRef<*>?): Int = memScoped { EnumMasterClock(dwIndex, lpClockInfo?.getPointer(this)) }
    fun GetMasterClock(pguidClock: CPointer<*>?, ppReferenceClock: CPointer<*>?): Int = checkHresult(abiIDirectMusic_7(ptr, pguidClock, ppReferenceClock))
    fun GetMasterClock(pguidClock: CValuesRef<*>?, ppReferenceClock: CValuesRef<*>?): Int = memScoped { GetMasterClock(pguidClock?.getPointer(this), ppReferenceClock?.getPointer(this)) }
    fun SetMasterClock(rguidClock: CPointer<*>?): Int = checkHresult(abiIDirectMusic_8(ptr, rguidClock))
    fun SetMasterClock(rguidClock: CValuesRef<*>?): Int = memScoped { SetMasterClock(rguidClock?.getPointer(this)) }
    fun Activate(fEnable: Int): Int = checkHresult(abiIDirectMusic_9(ptr, fEnable))
    fun GetDefaultPort(pguidPort: CPointer<*>?): Int = checkHresult(abiIDirectMusic_10(ptr, pguidPort))
    fun GetDefaultPort(pguidPort: CValuesRef<*>?): Int = memScoped { GetDefaultPort(pguidPort?.getPointer(this)) }
    fun SetDirectSound(pDirectSound: CPointer<*>?, hWnd: CPointer<*>?): Int = checkHresult(abiIDirectMusic_11(ptr, pDirectSound, hWnd))
    fun SetDirectSound(pDirectSound: CValuesRef<*>?, hWnd: CValuesRef<*>?): Int = memScoped { SetDirectSound(pDirectSound?.getPointer(this), hWnd?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6536115au, 0x7b2du, 0x11d2u, 0xba180000f875ac12uL)
    }
}

interface IDirectMusicImpl {
    fun EnumPort(dwIndex: UInt, pPortCaps: COpaquePointer?): Int
    fun CreateMusicBuffer(pBufferDesc: COpaquePointer?, ppBuffer: COpaquePointer?, pUnkOuter: COpaquePointer?): Int
    fun CreatePort(rclsidPort: COpaquePointer?, pPortParams: COpaquePointer?, ppPort: COpaquePointer?, pUnkOuter: COpaquePointer?): Int
    fun EnumMasterClock(dwIndex: UInt, lpClockInfo: COpaquePointer?): Int
    fun GetMasterClock(pguidClock: COpaquePointer?, ppReferenceClock: COpaquePointer?): Int
    fun SetMasterClock(rguidClock: COpaquePointer?): Int
    fun Activate(fEnable: Int): Int
    fun GetDefaultPort(pguidPort: COpaquePointer?): Int
    fun SetDirectSound(pDirectSound: COpaquePointer?, hWnd: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6536115au, 0x7b2du, 0x11d2u, 0xba180000f875ac12uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6536115au, 0x7b2du, 0x11d2u, 0xba180000f875ac12uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDirectMusicImpl).EnumPort(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDirectMusicImpl).CreateMusicBuffer(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDirectMusicImpl).CreatePort(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDirectMusicImpl).EnumMasterClock(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDirectMusicImpl).GetMasterClock(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectMusicImpl).SetMasterClock(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDirectMusicImpl).Activate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectMusicImpl).GetDefaultPort(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDirectMusicImpl).SetDirectSound(a0, a1) } },
            ))
        }
    }
}

private fun abiIDirectMusic8_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDirectMusic8(ptr: COpaquePointer) : IDirectMusic(ptr) {
    fun SetExternalMasterClock(pClock: CPointer<*>?): Int = checkHresult(abiIDirectMusic8_12(ptr, pClock))
    fun SetExternalMasterClock(pClock: CValuesRef<*>?): Int = memScoped { SetExternalMasterClock(pClock?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2d3629f7u, 0x813du, 0x4939u, 0x8508f05c6b75fd97uL)
    }
}

interface IDirectMusic8Impl : IDirectMusicImpl {
    fun SetExternalMasterClock(pClock: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2d3629f7u, 0x813du, 0x4939u, 0x8508f05c6b75fd97uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2d3629f7u, 0x813du, 0x4939u, 0x8508f05c6b75fd97uL), guidOf(0x6536115au, 0x7b2du, 0x11d2u, 0xba180000f875ac12uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDirectMusic8Impl).EnumPort(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDirectMusic8Impl).CreateMusicBuffer(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDirectMusic8Impl).CreatePort(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDirectMusic8Impl).EnumMasterClock(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDirectMusic8Impl).GetMasterClock(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectMusic8Impl).SetMasterClock(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDirectMusic8Impl).Activate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectMusic8Impl).GetDefaultPort(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDirectMusic8Impl).SetDirectSound(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectMusic8Impl).SetExternalMasterClock(a0) } },
            ))
        }
    }
}

private fun abiIDirectMusicBuffer_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDirectMusicBuffer_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectMusicBuffer_5(self: COpaquePointer?, a0: Long, a1: UInt, a2: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt(), a2.toInt())

private fun abiIDirectMusicBuffer_6(self: COpaquePointer?, a0: Long, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), a2.toInt(), address(a3))

private fun abiIDirectMusicBuffer_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDirectMusicBuffer_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIDirectMusicBuffer_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectMusicBuffer_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectMusicBuffer_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectMusicBuffer_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectMusicBuffer_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectMusicBuffer_14(self: COpaquePointer?, a0: Long): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIDirectMusicBuffer_15(self: COpaquePointer?, a0: UInt): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IDirectMusicBuffer(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Flush(): Int = checkHresult(abiIDirectMusicBuffer_3(ptr))
    fun TotalTime(prtTime: CPointer<*>?): Int = checkHresult(abiIDirectMusicBuffer_4(ptr, prtTime))
    fun TotalTime(prtTime: CValuesRef<*>?): Int = memScoped { TotalTime(prtTime?.getPointer(this)) }
    fun PackStructured(rt: Long, dwChannelGroup: UInt, dwChannelMessage: UInt): Int = checkHresult(abiIDirectMusicBuffer_5(ptr, rt, dwChannelGroup, dwChannelMessage))
    fun PackUnstructured(rt: Long, dwChannelGroup: UInt, cb: UInt, lpb: CPointer<*>?): Int = checkHresult(abiIDirectMusicBuffer_6(ptr, rt, dwChannelGroup, cb, lpb))
    fun PackUnstructured(rt: Long, dwChannelGroup: UInt, cb: UInt, lpb: CValuesRef<*>?): Int = memScoped { PackUnstructured(rt, dwChannelGroup, cb, lpb?.getPointer(this)) }
    fun ResetReadPtr(): Int = checkHresult(abiIDirectMusicBuffer_7(ptr))
    fun GetNextEvent(prt: CPointer<*>?, pdwChannelGroup: CPointer<*>?, pdwLength: CPointer<*>?, ppData: CPointer<*>?): Int = checkHresult(abiIDirectMusicBuffer_8(ptr, prt, pdwChannelGroup, pdwLength, ppData))
    fun GetNextEvent(prt: CValuesRef<*>?, pdwChannelGroup: CValuesRef<*>?, pdwLength: CValuesRef<*>?, ppData: CValuesRef<*>?): Int = memScoped { GetNextEvent(prt?.getPointer(this), pdwChannelGroup?.getPointer(this), pdwLength?.getPointer(this), ppData?.getPointer(this)) }
    fun GetRawBufferPtr(ppData: CPointer<*>?): Int = checkHresult(abiIDirectMusicBuffer_9(ptr, ppData))
    fun GetRawBufferPtr(ppData: CValuesRef<*>?): Int = memScoped { GetRawBufferPtr(ppData?.getPointer(this)) }
    fun GetStartTime(prt: CPointer<*>?): Int = checkHresult(abiIDirectMusicBuffer_10(ptr, prt))
    fun GetStartTime(prt: CValuesRef<*>?): Int = memScoped { GetStartTime(prt?.getPointer(this)) }
    fun GetUsedBytes(pcb: CPointer<*>?): Int = checkHresult(abiIDirectMusicBuffer_11(ptr, pcb))
    fun GetUsedBytes(pcb: CValuesRef<*>?): Int = memScoped { GetUsedBytes(pcb?.getPointer(this)) }
    fun GetMaxBytes(pcb: CPointer<*>?): Int = checkHresult(abiIDirectMusicBuffer_12(ptr, pcb))
    fun GetMaxBytes(pcb: CValuesRef<*>?): Int = memScoped { GetMaxBytes(pcb?.getPointer(this)) }
    fun GetBufferFormat(pGuidFormat: CPointer<*>?): Int = checkHresult(abiIDirectMusicBuffer_13(ptr, pGuidFormat))
    fun GetBufferFormat(pGuidFormat: CValuesRef<*>?): Int = memScoped { GetBufferFormat(pGuidFormat?.getPointer(this)) }
    fun SetStartTime(rt: Long): Int = checkHresult(abiIDirectMusicBuffer_14(ptr, rt))
    fun SetUsedBytes(cb: UInt): Int = checkHresult(abiIDirectMusicBuffer_15(ptr, cb))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd2ac2878u, 0xb39bu, 0x11d1u, 0x870400600893b1bduL)
    }
}

interface IDirectMusicBufferImpl {
    fun Flush(): Int
    fun TotalTime(prtTime: COpaquePointer?): Int
    fun PackStructured(rt: Long, dwChannelGroup: UInt, dwChannelMessage: UInt): Int
    fun PackUnstructured(rt: Long, dwChannelGroup: UInt, cb: UInt, lpb: COpaquePointer?): Int
    fun ResetReadPtr(): Int
    fun GetNextEvent(prt: COpaquePointer?, pdwChannelGroup: COpaquePointer?, pdwLength: COpaquePointer?, ppData: COpaquePointer?): Int
    fun GetRawBufferPtr(ppData: COpaquePointer?): Int
    fun GetStartTime(prt: COpaquePointer?): Int
    fun GetUsedBytes(pcb: COpaquePointer?): Int
    fun GetMaxBytes(pcb: COpaquePointer?): Int
    fun GetBufferFormat(pGuidFormat: COpaquePointer?): Int
    fun SetStartTime(rt: Long): Int
    fun SetUsedBytes(cb: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd2ac2878u, 0xb39bu, 0x11d1u, 0x870400600893b1bduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd2ac2878u, 0xb39bu, 0x11d1u, 0x870400600893b1bduL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDirectMusicBufferImpl).Flush() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectMusicBufferImpl).TotalTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: UInt, a2: UInt -> implemented(self) { (it as IDirectMusicBufferImpl).PackStructured(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDirectMusicBufferImpl).PackUnstructured(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDirectMusicBufferImpl).ResetReadPtr() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDirectMusicBufferImpl).GetNextEvent(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectMusicBufferImpl).GetRawBufferPtr(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectMusicBufferImpl).GetStartTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectMusicBufferImpl).GetUsedBytes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectMusicBufferImpl).GetMaxBytes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectMusicBufferImpl).GetBufferFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Long -> implemented(self) { (it as IDirectMusicBufferImpl).SetStartTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDirectMusicBufferImpl).SetUsedBytes(a0) } },
            ))
        }
    }
}

private fun abiIDirectMusicCollection_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDirectMusicCollection_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), a3.toInt())

open class IDirectMusicCollection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetInstrument(dwPatch: UInt, ppInstrument: CPointer<*>?): Int = checkHresult(abiIDirectMusicCollection_3(ptr, dwPatch, ppInstrument))
    fun GetInstrument(dwPatch: UInt, ppInstrument: CValuesRef<*>?): Int = memScoped { GetInstrument(dwPatch, ppInstrument?.getPointer(this)) }
    fun EnumInstrument(dwIndex: UInt, pdwPatch: CPointer<*>?, pwszName: CPointer<*>?, dwNameLen: UInt): Int = checkHresult(abiIDirectMusicCollection_4(ptr, dwIndex, pdwPatch, pwszName, dwNameLen))
    fun EnumInstrument(dwIndex: UInt, pdwPatch: CValuesRef<*>?, pwszName: CValuesRef<*>?, dwNameLen: UInt): Int = memScoped { EnumInstrument(dwIndex, pdwPatch?.getPointer(this), pwszName?.getPointer(this), dwNameLen) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd2ac287cu, 0xb39bu, 0x11d1u, 0x870400600893b1bduL)
    }
}

interface IDirectMusicCollectionImpl {
    fun GetInstrument(dwPatch: UInt, ppInstrument: COpaquePointer?): Int
    fun EnumInstrument(dwIndex: UInt, pdwPatch: COpaquePointer?, pwszName: COpaquePointer?, dwNameLen: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd2ac287cu, 0xb39bu, 0x11d1u, 0x870400600893b1bduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd2ac287cu, 0xb39bu, 0x11d1u, 0x870400600893b1bduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDirectMusicCollectionImpl).GetInstrument(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IDirectMusicCollectionImpl).EnumInstrument(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIDirectMusicDownload_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDirectMusicDownload(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetBuffer(ppvBuffer: CPointer<*>?, pdwSize: CPointer<*>?): Int = checkHresult(abiIDirectMusicDownload_3(ptr, ppvBuffer, pdwSize))
    fun GetBuffer(ppvBuffer: CValuesRef<*>?, pdwSize: CValuesRef<*>?): Int = memScoped { GetBuffer(ppvBuffer?.getPointer(this), pdwSize?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd2ac287bu, 0xb39bu, 0x11d1u, 0x870400600893b1bduL)
    }
}

interface IDirectMusicDownloadImpl {
    fun GetBuffer(ppvBuffer: COpaquePointer?, pdwSize: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd2ac287bu, 0xb39bu, 0x11d1u, 0x870400600893b1bduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd2ac287bu, 0xb39bu, 0x11d1u, 0x870400600893b1bduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDirectMusicDownloadImpl).GetBuffer(a0, a1) } },
            ))
        }
    }
}

open class IDirectMusicDownloadedInstrument(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd2ac287eu, 0xb39bu, 0x11d1u, 0x870400600893b1bduL)
    }
}

interface IDirectMusicDownloadedInstrumentImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd2ac287eu, 0xb39bu, 0x11d1u, 0x870400600893b1bduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd2ac287eu, 0xb39bu, 0x11d1u, 0x870400600893b1bduL)), listOf(
            ))
        }
    }
}

private fun abiIDirectMusicInstrument_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectMusicInstrument_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IDirectMusicInstrument(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPatch(pdwPatch: CPointer<*>?): Int = checkHresult(abiIDirectMusicInstrument_3(ptr, pdwPatch))
    fun GetPatch(pdwPatch: CValuesRef<*>?): Int = memScoped { GetPatch(pdwPatch?.getPointer(this)) }
    fun SetPatch(dwPatch: UInt): Int = checkHresult(abiIDirectMusicInstrument_4(ptr, dwPatch))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd2ac287du, 0xb39bu, 0x11d1u, 0x870400600893b1bduL)
    }
}

interface IDirectMusicInstrumentImpl {
    fun GetPatch(pdwPatch: COpaquePointer?): Int
    fun SetPatch(dwPatch: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd2ac287du, 0xb39bu, 0x11d1u, 0x870400600893b1bduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd2ac287du, 0xb39bu, 0x11d1u, 0x870400600893b1bduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectMusicInstrumentImpl).GetPatch(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDirectMusicInstrumentImpl).SetPatch(a0) } },
            ))
        }
    }
}

private fun abiIDirectMusicPort_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectMusicPort_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectMusicPort_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectMusicPort_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt())

private fun abiIDirectMusicPort_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectMusicPort_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectMusicPort_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectMusicPort_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDirectMusicPort_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectMusicPort_12(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3), a4.toInt(), address(a5), address(a6))

private fun abiIDirectMusicPort_13(self: COpaquePointer?, a0: UInt): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDirectMusicPort_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectMusicPort_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDirectMusicPort_16(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt())

private fun abiIDirectMusicPort_17(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIDirectMusicPort_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDirectMusicPort_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IDirectMusicPort(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun PlayBuffer(pBuffer: CPointer<*>?): Int = checkHresult(abiIDirectMusicPort_3(ptr, pBuffer))
    fun PlayBuffer(pBuffer: CValuesRef<*>?): Int = memScoped { PlayBuffer(pBuffer?.getPointer(this)) }
    fun SetReadNotificationHandle(hEvent: CPointer<*>?): Int = checkHresult(abiIDirectMusicPort_4(ptr, hEvent))
    fun SetReadNotificationHandle(hEvent: CValuesRef<*>?): Int = memScoped { SetReadNotificationHandle(hEvent?.getPointer(this)) }
    fun Read(pBuffer: CPointer<*>?): Int = checkHresult(abiIDirectMusicPort_5(ptr, pBuffer))
    fun Read(pBuffer: CValuesRef<*>?): Int = memScoped { Read(pBuffer?.getPointer(this)) }
    fun DownloadInstrument(pInstrument: CPointer<*>?, ppDownloadedInstrument: CPointer<*>?, pNoteRanges: CPointer<*>?, dwNumNoteRanges: UInt): Int = checkHresult(abiIDirectMusicPort_6(ptr, pInstrument, ppDownloadedInstrument, pNoteRanges, dwNumNoteRanges))
    fun DownloadInstrument(pInstrument: CValuesRef<*>?, ppDownloadedInstrument: CValuesRef<*>?, pNoteRanges: CValuesRef<*>?, dwNumNoteRanges: UInt): Int = memScoped { DownloadInstrument(pInstrument?.getPointer(this), ppDownloadedInstrument?.getPointer(this), pNoteRanges?.getPointer(this), dwNumNoteRanges) }
    fun UnloadInstrument(pDownloadedInstrument: CPointer<*>?): Int = checkHresult(abiIDirectMusicPort_7(ptr, pDownloadedInstrument))
    fun UnloadInstrument(pDownloadedInstrument: CValuesRef<*>?): Int = memScoped { UnloadInstrument(pDownloadedInstrument?.getPointer(this)) }
    fun GetLatencyClock(ppClock: CPointer<*>?): Int = checkHresult(abiIDirectMusicPort_8(ptr, ppClock))
    fun GetLatencyClock(ppClock: CValuesRef<*>?): Int = memScoped { GetLatencyClock(ppClock?.getPointer(this)) }
    fun GetRunningStats(pStats: CPointer<*>?): Int = checkHresult(abiIDirectMusicPort_9(ptr, pStats))
    fun GetRunningStats(pStats: CValuesRef<*>?): Int = memScoped { GetRunningStats(pStats?.getPointer(this)) }
    fun Compact(): Int = checkHresult(abiIDirectMusicPort_10(ptr))
    fun GetCaps(pPortCaps: CPointer<*>?): Int = checkHresult(abiIDirectMusicPort_11(ptr, pPortCaps))
    fun GetCaps(pPortCaps: CValuesRef<*>?): Int = memScoped { GetCaps(pPortCaps?.getPointer(this)) }
    fun DeviceIoControl(dwIoControlCode: UInt, lpInBuffer: CPointer<*>?, nInBufferSize: UInt, lpOutBuffer: CPointer<*>?, nOutBufferSize: UInt, lpBytesReturned: CPointer<*>?, lpOverlapped: CPointer<*>?): Int = checkHresult(abiIDirectMusicPort_12(ptr, dwIoControlCode, lpInBuffer, nInBufferSize, lpOutBuffer, nOutBufferSize, lpBytesReturned, lpOverlapped))
    fun DeviceIoControl(dwIoControlCode: UInt, lpInBuffer: CValuesRef<*>?, nInBufferSize: UInt, lpOutBuffer: CValuesRef<*>?, nOutBufferSize: UInt, lpBytesReturned: CValuesRef<*>?, lpOverlapped: CValuesRef<*>?): Int = memScoped { DeviceIoControl(dwIoControlCode, lpInBuffer?.getPointer(this), nInBufferSize, lpOutBuffer?.getPointer(this), nOutBufferSize, lpBytesReturned?.getPointer(this), lpOverlapped?.getPointer(this)) }
    fun SetNumChannelGroups(dwChannelGroups: UInt): Int = checkHresult(abiIDirectMusicPort_13(ptr, dwChannelGroups))
    fun GetNumChannelGroups(pdwChannelGroups: CPointer<*>?): Int = checkHresult(abiIDirectMusicPort_14(ptr, pdwChannelGroups))
    fun GetNumChannelGroups(pdwChannelGroups: CValuesRef<*>?): Int = memScoped { GetNumChannelGroups(pdwChannelGroups?.getPointer(this)) }
    fun Activate(fActive: Int): Int = checkHresult(abiIDirectMusicPort_15(ptr, fActive))
    fun SetChannelPriority(dwChannelGroup: UInt, dwChannel: UInt, dwPriority: UInt): Int = checkHresult(abiIDirectMusicPort_16(ptr, dwChannelGroup, dwChannel, dwPriority))
    fun GetChannelPriority(dwChannelGroup: UInt, dwChannel: UInt, pdwPriority: CPointer<*>?): Int = checkHresult(abiIDirectMusicPort_17(ptr, dwChannelGroup, dwChannel, pdwPriority))
    fun GetChannelPriority(dwChannelGroup: UInt, dwChannel: UInt, pdwPriority: CValuesRef<*>?): Int = memScoped { GetChannelPriority(dwChannelGroup, dwChannel, pdwPriority?.getPointer(this)) }
    fun SetDirectSound(pDirectSound: CPointer<*>?, pDirectSoundBuffer: CPointer<*>?): Int = checkHresult(abiIDirectMusicPort_18(ptr, pDirectSound, pDirectSoundBuffer))
    fun SetDirectSound(pDirectSound: CValuesRef<*>?, pDirectSoundBuffer: CValuesRef<*>?): Int = memScoped { SetDirectSound(pDirectSound?.getPointer(this), pDirectSoundBuffer?.getPointer(this)) }
    fun GetFormat(pWaveFormatEx: CPointer<*>?, pdwWaveFormatExSize: CPointer<*>?, pdwBufferSize: CPointer<*>?): Int = checkHresult(abiIDirectMusicPort_19(ptr, pWaveFormatEx, pdwWaveFormatExSize, pdwBufferSize))
    fun GetFormat(pWaveFormatEx: CValuesRef<*>?, pdwWaveFormatExSize: CValuesRef<*>?, pdwBufferSize: CValuesRef<*>?): Int = memScoped { GetFormat(pWaveFormatEx?.getPointer(this), pdwWaveFormatExSize?.getPointer(this), pdwBufferSize?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f2d8c9u, 0x37c2u, 0x11d2u, 0xb9f90000f875ac12uL)
    }
}

interface IDirectMusicPortImpl {
    fun PlayBuffer(pBuffer: COpaquePointer?): Int
    fun SetReadNotificationHandle(hEvent: COpaquePointer?): Int
    fun Read(pBuffer: COpaquePointer?): Int
    fun DownloadInstrument(pInstrument: COpaquePointer?, ppDownloadedInstrument: COpaquePointer?, pNoteRanges: COpaquePointer?, dwNumNoteRanges: UInt): Int
    fun UnloadInstrument(pDownloadedInstrument: COpaquePointer?): Int
    fun GetLatencyClock(ppClock: COpaquePointer?): Int
    fun GetRunningStats(pStats: COpaquePointer?): Int
    fun Compact(): Int
    fun GetCaps(pPortCaps: COpaquePointer?): Int
    fun DeviceIoControl(dwIoControlCode: UInt, lpInBuffer: COpaquePointer?, nInBufferSize: UInt, lpOutBuffer: COpaquePointer?, nOutBufferSize: UInt, lpBytesReturned: COpaquePointer?, lpOverlapped: COpaquePointer?): Int
    fun SetNumChannelGroups(dwChannelGroups: UInt): Int
    fun GetNumChannelGroups(pdwChannelGroups: COpaquePointer?): Int
    fun Activate(fActive: Int): Int
    fun SetChannelPriority(dwChannelGroup: UInt, dwChannel: UInt, dwPriority: UInt): Int
    fun GetChannelPriority(dwChannelGroup: UInt, dwChannel: UInt, pdwPriority: COpaquePointer?): Int
    fun SetDirectSound(pDirectSound: COpaquePointer?, pDirectSoundBuffer: COpaquePointer?): Int
    fun GetFormat(pWaveFormatEx: COpaquePointer?, pdwWaveFormatExSize: COpaquePointer?, pdwBufferSize: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f2d8c9u, 0x37c2u, 0x11d2u, 0xb9f90000f875ac12uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8f2d8c9u, 0x37c2u, 0x11d2u, 0xb9f90000f875ac12uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectMusicPortImpl).PlayBuffer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectMusicPortImpl).SetReadNotificationHandle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectMusicPortImpl).Read(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IDirectMusicPortImpl).DownloadInstrument(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectMusicPortImpl).UnloadInstrument(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectMusicPortImpl).GetLatencyClock(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectMusicPortImpl).GetRunningStats(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDirectMusicPortImpl).Compact() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectMusicPortImpl).GetCaps(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IDirectMusicPortImpl).DeviceIoControl(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDirectMusicPortImpl).SetNumChannelGroups(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectMusicPortImpl).GetNumChannelGroups(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDirectMusicPortImpl).Activate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt -> implemented(self) { (it as IDirectMusicPortImpl).SetChannelPriority(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDirectMusicPortImpl).GetChannelPriority(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDirectMusicPortImpl).SetDirectSound(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDirectMusicPortImpl).GetFormat(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIDirectMusicPortDownload_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDirectMusicPortDownload_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDirectMusicPortDownload_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDirectMusicPortDownload_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectMusicPortDownload_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectMusicPortDownload_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDirectMusicPortDownload(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetBuffer(dwDLId: UInt, ppIDMDownload: CPointer<*>?): Int = checkHresult(abiIDirectMusicPortDownload_3(ptr, dwDLId, ppIDMDownload))
    fun GetBuffer(dwDLId: UInt, ppIDMDownload: CValuesRef<*>?): Int = memScoped { GetBuffer(dwDLId, ppIDMDownload?.getPointer(this)) }
    fun AllocateBuffer(dwSize: UInt, ppIDMDownload: CPointer<*>?): Int = checkHresult(abiIDirectMusicPortDownload_4(ptr, dwSize, ppIDMDownload))
    fun AllocateBuffer(dwSize: UInt, ppIDMDownload: CValuesRef<*>?): Int = memScoped { AllocateBuffer(dwSize, ppIDMDownload?.getPointer(this)) }
    fun GetDLId(pdwStartDLId: CPointer<*>?, dwCount: UInt): Int = checkHresult(abiIDirectMusicPortDownload_5(ptr, pdwStartDLId, dwCount))
    fun GetDLId(pdwStartDLId: CValuesRef<*>?, dwCount: UInt): Int = memScoped { GetDLId(pdwStartDLId?.getPointer(this), dwCount) }
    fun GetAppend(pdwAppend: CPointer<*>?): Int = checkHresult(abiIDirectMusicPortDownload_6(ptr, pdwAppend))
    fun GetAppend(pdwAppend: CValuesRef<*>?): Int = memScoped { GetAppend(pdwAppend?.getPointer(this)) }
    fun Download(pIDMDownload: CPointer<*>?): Int = checkHresult(abiIDirectMusicPortDownload_7(ptr, pIDMDownload))
    fun Download(pIDMDownload: CValuesRef<*>?): Int = memScoped { Download(pIDMDownload?.getPointer(this)) }
    fun Unload(pIDMDownload: CPointer<*>?): Int = checkHresult(abiIDirectMusicPortDownload_8(ptr, pIDMDownload))
    fun Unload(pIDMDownload: CValuesRef<*>?): Int = memScoped { Unload(pIDMDownload?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd2ac287au, 0xb39bu, 0x11d1u, 0x870400600893b1bduL)
    }
}

interface IDirectMusicPortDownloadImpl {
    fun GetBuffer(dwDLId: UInt, ppIDMDownload: COpaquePointer?): Int
    fun AllocateBuffer(dwSize: UInt, ppIDMDownload: COpaquePointer?): Int
    fun GetDLId(pdwStartDLId: COpaquePointer?, dwCount: UInt): Int
    fun GetAppend(pdwAppend: COpaquePointer?): Int
    fun Download(pIDMDownload: COpaquePointer?): Int
    fun Unload(pIDMDownload: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd2ac287au, 0xb39bu, 0x11d1u, 0x870400600893b1bduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd2ac287au, 0xb39bu, 0x11d1u, 0x870400600893b1bduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDirectMusicPortDownloadImpl).GetBuffer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDirectMusicPortDownloadImpl).AllocateBuffer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDirectMusicPortDownloadImpl).GetDLId(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectMusicPortDownloadImpl).GetAppend(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectMusicPortDownloadImpl).Download(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectMusicPortDownloadImpl).Unload(a0) } },
            ))
        }
    }
}

private fun abiIDirectMusicSynth_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectMusicSynth_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDirectMusicSynth_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDirectMusicSynth_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDirectMusicSynth_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIDirectMusicSynth_8(self: COpaquePointer?, a0: Long, a1: CPointer<*>?, a2: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), a0, address(a1), a2.toInt())

private fun abiIDirectMusicSynth_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectMusicSynth_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectMusicSynth_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectMusicSynth_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectMusicSynth_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDirectMusicSynth_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectMusicSynth_15(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Long): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2)

private fun abiIDirectMusicSynth_16(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt())

private fun abiIDirectMusicSynth_17(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIDirectMusicSynth_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDirectMusicSynth_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDirectMusicSynth(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Open(pPortParams: CPointer<*>?): Int = checkHresult(abiIDirectMusicSynth_3(ptr, pPortParams))
    fun Open(pPortParams: CValuesRef<*>?): Int = memScoped { Open(pPortParams?.getPointer(this)) }
    fun Close(): Int = checkHresult(abiIDirectMusicSynth_4(ptr))
    fun SetNumChannelGroups(dwGroups: UInt): Int = checkHresult(abiIDirectMusicSynth_5(ptr, dwGroups))
    fun Download(phDownload: CPointer<*>?, pvData: CPointer<*>?, pbFree: CPointer<*>?): Int = checkHresult(abiIDirectMusicSynth_6(ptr, phDownload, pvData, pbFree))
    fun Download(phDownload: CValuesRef<*>?, pvData: CValuesRef<*>?, pbFree: CValuesRef<*>?): Int = memScoped { Download(phDownload?.getPointer(this), pvData?.getPointer(this), pbFree?.getPointer(this)) }
    fun Unload(hDownload: CPointer<*>?, lpFreeHandle: Long, hUserData: CPointer<*>?): Int = checkHresult(abiIDirectMusicSynth_7(ptr, hDownload, lpFreeHandle, hUserData))
    fun Unload(hDownload: CValuesRef<*>?, lpFreeHandle: Long, hUserData: CValuesRef<*>?): Int = memScoped { Unload(hDownload?.getPointer(this), lpFreeHandle, hUserData?.getPointer(this)) }
    fun PlayBuffer(rt: Long, pbBuffer: CPointer<*>?, cbBuffer: UInt): Int = checkHresult(abiIDirectMusicSynth_8(ptr, rt, pbBuffer, cbBuffer))
    fun PlayBuffer(rt: Long, pbBuffer: CValuesRef<*>?, cbBuffer: UInt): Int = memScoped { PlayBuffer(rt, pbBuffer?.getPointer(this), cbBuffer) }
    fun GetRunningStats(pStats: CPointer<*>?): Int = checkHresult(abiIDirectMusicSynth_9(ptr, pStats))
    fun GetRunningStats(pStats: CValuesRef<*>?): Int = memScoped { GetRunningStats(pStats?.getPointer(this)) }
    fun GetPortCaps(pCaps: CPointer<*>?): Int = checkHresult(abiIDirectMusicSynth_10(ptr, pCaps))
    fun GetPortCaps(pCaps: CValuesRef<*>?): Int = memScoped { GetPortCaps(pCaps?.getPointer(this)) }
    fun SetMasterClock(pClock: CPointer<*>?): Int = checkHresult(abiIDirectMusicSynth_11(ptr, pClock))
    fun SetMasterClock(pClock: CValuesRef<*>?): Int = memScoped { SetMasterClock(pClock?.getPointer(this)) }
    fun GetLatencyClock(ppClock: CPointer<*>?): Int = checkHresult(abiIDirectMusicSynth_12(ptr, ppClock))
    fun GetLatencyClock(ppClock: CValuesRef<*>?): Int = memScoped { GetLatencyClock(ppClock?.getPointer(this)) }
    fun Activate(fEnable: Int): Int = checkHresult(abiIDirectMusicSynth_13(ptr, fEnable))
    fun SetSynthSink(pSynthSink: CPointer<*>?): Int = checkHresult(abiIDirectMusicSynth_14(ptr, pSynthSink))
    fun SetSynthSink(pSynthSink: CValuesRef<*>?): Int = memScoped { SetSynthSink(pSynthSink?.getPointer(this)) }
    fun Render(pBuffer: CPointer<*>?, dwLength: UInt, llPosition: Long): Int = checkHresult(abiIDirectMusicSynth_15(ptr, pBuffer, dwLength, llPosition))
    fun Render(pBuffer: CValuesRef<*>?, dwLength: UInt, llPosition: Long): Int = memScoped { Render(pBuffer?.getPointer(this), dwLength, llPosition) }
    fun SetChannelPriority(dwChannelGroup: UInt, dwChannel: UInt, dwPriority: UInt): Int = checkHresult(abiIDirectMusicSynth_16(ptr, dwChannelGroup, dwChannel, dwPriority))
    fun GetChannelPriority(dwChannelGroup: UInt, dwChannel: UInt, pdwPriority: CPointer<*>?): Int = checkHresult(abiIDirectMusicSynth_17(ptr, dwChannelGroup, dwChannel, pdwPriority))
    fun GetChannelPriority(dwChannelGroup: UInt, dwChannel: UInt, pdwPriority: CValuesRef<*>?): Int = memScoped { GetChannelPriority(dwChannelGroup, dwChannel, pdwPriority?.getPointer(this)) }
    fun GetFormat(pWaveFormatEx: CPointer<*>?, pdwWaveFormatExSize: CPointer<*>?): Int = checkHresult(abiIDirectMusicSynth_18(ptr, pWaveFormatEx, pdwWaveFormatExSize))
    fun GetFormat(pWaveFormatEx: CValuesRef<*>?, pdwWaveFormatExSize: CValuesRef<*>?): Int = memScoped { GetFormat(pWaveFormatEx?.getPointer(this), pdwWaveFormatExSize?.getPointer(this)) }
    fun GetAppend(pdwAppend: CPointer<*>?): Int = checkHresult(abiIDirectMusicSynth_19(ptr, pdwAppend))
    fun GetAppend(pdwAppend: CValuesRef<*>?): Int = memScoped { GetAppend(pdwAppend?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9823661u, 0x5c85u, 0x11d2u, 0xafa600aa0024d8b6uL)
    }
}

interface IDirectMusicSynthImpl {
    fun Open(pPortParams: COpaquePointer?): Int
    fun Close(): Int
    fun SetNumChannelGroups(dwGroups: UInt): Int
    fun Download(phDownload: COpaquePointer?, pvData: COpaquePointer?, pbFree: COpaquePointer?): Int
    fun Unload(hDownload: COpaquePointer?, lpFreeHandle: Long, hUserData: COpaquePointer?): Int
    fun PlayBuffer(rt: Long, pbBuffer: COpaquePointer?, cbBuffer: UInt): Int
    fun GetRunningStats(pStats: COpaquePointer?): Int
    fun GetPortCaps(pCaps: COpaquePointer?): Int
    fun SetMasterClock(pClock: COpaquePointer?): Int
    fun GetLatencyClock(ppClock: COpaquePointer?): Int
    fun Activate(fEnable: Int): Int
    fun SetSynthSink(pSynthSink: COpaquePointer?): Int
    fun Render(pBuffer: COpaquePointer?, dwLength: UInt, llPosition: Long): Int
    fun SetChannelPriority(dwChannelGroup: UInt, dwChannel: UInt, dwPriority: UInt): Int
    fun GetChannelPriority(dwChannelGroup: UInt, dwChannel: UInt, pdwPriority: COpaquePointer?): Int
    fun GetFormat(pWaveFormatEx: COpaquePointer?, pdwWaveFormatExSize: COpaquePointer?): Int
    fun GetAppend(pdwAppend: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9823661u, 0x5c85u, 0x11d2u, 0xafa600aa0024d8b6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9823661u, 0x5c85u, 0x11d2u, 0xafa600aa0024d8b6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectMusicSynthImpl).Open(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDirectMusicSynthImpl).Close() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDirectMusicSynthImpl).SetNumChannelGroups(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDirectMusicSynthImpl).Download(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Long, a2: COpaquePointer? -> implemented(self) { (it as IDirectMusicSynthImpl).Unload(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IDirectMusicSynthImpl).PlayBuffer(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectMusicSynthImpl).GetRunningStats(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectMusicSynthImpl).GetPortCaps(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectMusicSynthImpl).SetMasterClock(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectMusicSynthImpl).GetLatencyClock(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDirectMusicSynthImpl).Activate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectMusicSynthImpl).SetSynthSink(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Long -> implemented(self) { (it as IDirectMusicSynthImpl).Render(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt -> implemented(self) { (it as IDirectMusicSynthImpl).SetChannelPriority(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDirectMusicSynthImpl).GetChannelPriority(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDirectMusicSynthImpl).GetFormat(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectMusicSynthImpl).GetAppend(a0) } },
            ))
        }
    }
}

private fun abiIDirectMusicSynth8_20(self: COpaquePointer?, a0: Long, a1: UInt, a2: UInt, a3: UInt, a4: UInt, a5: Int, a6: Int, a7: ULong, a8: ULong, a9: ULong): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, a1.toInt(), a2.toInt(), a3.toInt(), a4.toInt(), a5, a6, a7.toLong(), a8.toLong(), a9.toLong())

private fun abiIDirectMusicSynth8_21(self: COpaquePointer?, a0: Long, a1: UInt): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiIDirectMusicSynth8_22(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIDirectMusicSynth8_23(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 23).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIDirectMusicSynth8_24(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: UInt): Int = method(self, 24).toCPointer<CFunction<(Long, Int, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), a3.toInt())

open class IDirectMusicSynth8(ptr: COpaquePointer) : IDirectMusicSynth(ptr) {
    fun PlayVoice(rt: Long, dwVoiceId: UInt, dwChannelGroup: UInt, dwChannel: UInt, dwDLId: UInt, prPitch: Int, vrVolume: Int, stVoiceStart: ULong, stLoopStart: ULong, stLoopEnd: ULong): Int = checkHresult(abiIDirectMusicSynth8_20(ptr, rt, dwVoiceId, dwChannelGroup, dwChannel, dwDLId, prPitch, vrVolume, stVoiceStart, stLoopStart, stLoopEnd))
    fun StopVoice(rt: Long, dwVoiceId: UInt): Int = checkHresult(abiIDirectMusicSynth8_21(ptr, rt, dwVoiceId))
    fun GetVoiceState(dwVoice: CPointer<*>?, cbVoice: UInt, dwVoiceState: CPointer<*>?): Int = checkHresult(abiIDirectMusicSynth8_22(ptr, dwVoice, cbVoice, dwVoiceState))
    fun GetVoiceState(dwVoice: CValuesRef<*>?, cbVoice: UInt, dwVoiceState: CValuesRef<*>?): Int = memScoped { GetVoiceState(dwVoice?.getPointer(this), cbVoice, dwVoiceState?.getPointer(this)) }
    fun Refresh(dwDownloadID: UInt, dwFlags: UInt): Int = checkHresult(abiIDirectMusicSynth8_23(ptr, dwDownloadID, dwFlags))
    fun AssignChannelToBuses(dwChannelGroup: UInt, dwChannel: UInt, pdwBuses: CPointer<*>?, cBuses: UInt): Int = checkHresult(abiIDirectMusicSynth8_24(ptr, dwChannelGroup, dwChannel, pdwBuses, cBuses))
    fun AssignChannelToBuses(dwChannelGroup: UInt, dwChannel: UInt, pdwBuses: CValuesRef<*>?, cBuses: UInt): Int = memScoped { AssignChannelToBuses(dwChannelGroup, dwChannel, pdwBuses?.getPointer(this), cBuses) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x53cab625u, 0x2711u, 0x4c9fu, 0x9de71b7f925f6fc8uL)
    }
}

interface IDirectMusicSynth8Impl : IDirectMusicSynthImpl {
    fun PlayVoice(rt: Long, dwVoiceId: UInt, dwChannelGroup: UInt, dwChannel: UInt, dwDLId: UInt, prPitch: Int, vrVolume: Int, stVoiceStart: ULong, stLoopStart: ULong, stLoopEnd: ULong): Int
    fun StopVoice(rt: Long, dwVoiceId: UInt): Int
    fun GetVoiceState(dwVoice: COpaquePointer?, cbVoice: UInt, dwVoiceState: COpaquePointer?): Int
    fun Refresh(dwDownloadID: UInt, dwFlags: UInt): Int
    fun AssignChannelToBuses(dwChannelGroup: UInt, dwChannel: UInt, pdwBuses: COpaquePointer?, cBuses: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x53cab625u, 0x2711u, 0x4c9fu, 0x9de71b7f925f6fc8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x53cab625u, 0x2711u, 0x4c9fu, 0x9de71b7f925f6fc8uL), guidOf(0x9823661u, 0x5c85u, 0x11d2u, 0xafa600aa0024d8b6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectMusicSynth8Impl).Open(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDirectMusicSynth8Impl).Close() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDirectMusicSynth8Impl).SetNumChannelGroups(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDirectMusicSynth8Impl).Download(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Long, a2: COpaquePointer? -> implemented(self) { (it as IDirectMusicSynth8Impl).Unload(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IDirectMusicSynth8Impl).PlayBuffer(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectMusicSynth8Impl).GetRunningStats(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectMusicSynth8Impl).GetPortCaps(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectMusicSynth8Impl).SetMasterClock(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectMusicSynth8Impl).GetLatencyClock(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDirectMusicSynth8Impl).Activate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectMusicSynth8Impl).SetSynthSink(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Long -> implemented(self) { (it as IDirectMusicSynth8Impl).Render(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt -> implemented(self) { (it as IDirectMusicSynth8Impl).SetChannelPriority(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDirectMusicSynth8Impl).GetChannelPriority(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDirectMusicSynth8Impl).GetFormat(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectMusicSynth8Impl).GetAppend(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: UInt, a2: UInt, a3: UInt, a4: UInt, a5: Int, a6: Int, a7: ULong, a8: ULong, a9: ULong -> implemented(self) { (it as IDirectMusicSynth8Impl).PlayVoice(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: UInt -> implemented(self) { (it as IDirectMusicSynth8Impl).StopVoice(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDirectMusicSynth8Impl).GetVoiceState(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IDirectMusicSynth8Impl).Refresh(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IDirectMusicSynth8Impl).AssignChannelToBuses(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIDirectMusicSynthSink_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectMusicSynthSink_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectMusicSynthSink_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectMusicSynthSink_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDirectMusicSynthSink_7(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIDirectMusicSynthSink_8(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIDirectMusicSynthSink_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDirectMusicSynthSink_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDirectMusicSynthSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Init(pSynth: CPointer<*>?): Int = checkHresult(abiIDirectMusicSynthSink_3(ptr, pSynth))
    fun Init(pSynth: CValuesRef<*>?): Int = memScoped { Init(pSynth?.getPointer(this)) }
    fun SetMasterClock(pClock: CPointer<*>?): Int = checkHresult(abiIDirectMusicSynthSink_4(ptr, pClock))
    fun SetMasterClock(pClock: CValuesRef<*>?): Int = memScoped { SetMasterClock(pClock?.getPointer(this)) }
    fun GetLatencyClock(ppClock: CPointer<*>?): Int = checkHresult(abiIDirectMusicSynthSink_5(ptr, ppClock))
    fun GetLatencyClock(ppClock: CValuesRef<*>?): Int = memScoped { GetLatencyClock(ppClock?.getPointer(this)) }
    fun Activate(fEnable: Int): Int = checkHresult(abiIDirectMusicSynthSink_6(ptr, fEnable))
    fun SampleToRefTime(llSampleTime: Long, prfTime: CPointer<*>?): Int = checkHresult(abiIDirectMusicSynthSink_7(ptr, llSampleTime, prfTime))
    fun SampleToRefTime(llSampleTime: Long, prfTime: CValuesRef<*>?): Int = memScoped { SampleToRefTime(llSampleTime, prfTime?.getPointer(this)) }
    fun RefTimeToSample(rfTime: Long, pllSampleTime: CPointer<*>?): Int = checkHresult(abiIDirectMusicSynthSink_8(ptr, rfTime, pllSampleTime))
    fun RefTimeToSample(rfTime: Long, pllSampleTime: CValuesRef<*>?): Int = memScoped { RefTimeToSample(rfTime, pllSampleTime?.getPointer(this)) }
    fun SetDirectSound(pDirectSound: CPointer<*>?, pDirectSoundBuffer: CPointer<*>?): Int = checkHresult(abiIDirectMusicSynthSink_9(ptr, pDirectSound, pDirectSoundBuffer))
    fun SetDirectSound(pDirectSound: CValuesRef<*>?, pDirectSoundBuffer: CValuesRef<*>?): Int = memScoped { SetDirectSound(pDirectSound?.getPointer(this), pDirectSoundBuffer?.getPointer(this)) }
    fun GetDesiredBufferSize(pdwBufferSizeInSamples: CPointer<*>?): Int = checkHresult(abiIDirectMusicSynthSink_10(ptr, pdwBufferSizeInSamples))
    fun GetDesiredBufferSize(pdwBufferSizeInSamples: CValuesRef<*>?): Int = memScoped { GetDesiredBufferSize(pdwBufferSizeInSamples?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9823663u, 0x5c85u, 0x11d2u, 0xafa600aa0024d8b6uL)
    }
}

interface IDirectMusicSynthSinkImpl {
    fun Init(pSynth: COpaquePointer?): Int
    fun SetMasterClock(pClock: COpaquePointer?): Int
    fun GetLatencyClock(ppClock: COpaquePointer?): Int
    fun Activate(fEnable: Int): Int
    fun SampleToRefTime(llSampleTime: Long, prfTime: COpaquePointer?): Int
    fun RefTimeToSample(rfTime: Long, pllSampleTime: COpaquePointer?): Int
    fun SetDirectSound(pDirectSound: COpaquePointer?, pDirectSoundBuffer: COpaquePointer?): Int
    fun GetDesiredBufferSize(pdwBufferSizeInSamples: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9823663u, 0x5c85u, 0x11d2u, 0xafa600aa0024d8b6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9823663u, 0x5c85u, 0x11d2u, 0xafa600aa0024d8b6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectMusicSynthSinkImpl).Init(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectMusicSynthSinkImpl).SetMasterClock(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectMusicSynthSinkImpl).GetLatencyClock(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDirectMusicSynthSinkImpl).Activate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: COpaquePointer? -> implemented(self) { (it as IDirectMusicSynthSinkImpl).SampleToRefTime(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: COpaquePointer? -> implemented(self) { (it as IDirectMusicSynthSinkImpl).RefTimeToSample(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDirectMusicSynthSinkImpl).SetDirectSound(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectMusicSynthSinkImpl).GetDesiredBufferSize(a0) } },
            ))
        }
    }
}

private fun abiIDirectMusicThru_3(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: UInt, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), a3.toInt(), address(a4))

open class IDirectMusicThru(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ThruChannel(dwSourceChannelGroup: UInt, dwSourceChannel: UInt, dwDestinationChannelGroup: UInt, dwDestinationChannel: UInt, pDestinationPort: CPointer<*>?): Int = checkHresult(abiIDirectMusicThru_3(ptr, dwSourceChannelGroup, dwSourceChannel, dwDestinationChannelGroup, dwDestinationChannel, pDestinationPort))
    fun ThruChannel(dwSourceChannelGroup: UInt, dwSourceChannel: UInt, dwDestinationChannelGroup: UInt, dwDestinationChannel: UInt, pDestinationPort: CValuesRef<*>?): Int = memScoped { ThruChannel(dwSourceChannelGroup, dwSourceChannel, dwDestinationChannelGroup, dwDestinationChannel, pDestinationPort?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xced153e7u, 0x3606u, 0x11d2u, 0xb9f90000f875ac12uL)
    }
}

interface IDirectMusicThruImpl {
    fun ThruChannel(dwSourceChannelGroup: UInt, dwSourceChannel: UInt, dwDestinationChannelGroup: UInt, dwDestinationChannel: UInt, pDestinationPort: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xced153e7u, 0x3606u, 0x11d2u, 0xb9f90000f875ac12uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xced153e7u, 0x3606u, 0x11d2u, 0xb9f90000f875ac12uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IDirectMusicThruImpl).ThruChannel(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

class INSTHEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var cRegions: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Locale: MIDILOCALE get() = memberAt(4L)
}

class MDEVICECAPSEX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 1)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pCaps: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(4L).value
        set(value) {
            memberAt<COpaquePointerVar>(4L).value = value
        }
}

class MIDILOCALE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var ulBank: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulInstrument: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class MIDIOPENDESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 1)

    var hMidi: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwCallback: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var dwInstance: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var dnDevNode: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var cIds: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    val rgIds: CPointer<windows.win32.media.multimedia.MIDIOPENSTRMID> get() = arrayMemberAt(36L)
}

class POOLCUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var ulOffset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class POOLTABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cCues: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class RGNHEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 2)

    val RangeKey: RGNRANGE get() = memberAt(0L)
    val RangeVelocity: RGNRANGE get() = memberAt(4L)
    var fusOptions: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var usKeyGroup: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
}

class RGNRANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var usLow: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var usHigh: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

class WAVELINK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var fusOptions: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var usPhaseGroup: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var ulChannel: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ulTableIndex: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class WLOOP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ulStart: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ulLength: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class WSMPL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var usUnityNote: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var sFineTune: Short
        get() = memberAt<ShortVar>(6L).value
        set(value) {
            memberAt<ShortVar>(6L).value = value
        }
    var lAttenuation: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var fulOptions: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var cSampleLoops: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

