@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.media.audio.directsound

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(10)

const val DIRECTSOUND_VERSION: UInt = 0x700u

const val _FACDS: UInt = 0x878u

val CLSID_DirectSound: CValue<GUID> get() = guidOf(0x47d4d946u, 0x62e8u, 0x11cfu, 0x93bc444553540000uL)

val CLSID_DirectSound8: CValue<GUID> get() = guidOf(0x3901cc3fu, 0x84b5u, 0x4fa4u, 0xba35aa8172b8a09buL)

val CLSID_DirectSoundCapture: CValue<GUID> get() = guidOf(0xb0210780u, 0x89cdu, 0x11d0u, 0xaf0800a0c925cd16uL)

val CLSID_DirectSoundCapture8: CValue<GUID> get() = guidOf(0xe4bcac13u, 0x7f99u, 0x4908u, 0x9a8e74e3bf24b6e1uL)

val CLSID_DirectSoundFullDuplex: CValue<GUID> get() = guidOf(0xfea4300cu, 0x7959u, 0x4147u, 0xb26a2377b9e7a91duL)

val DSDEVID_DefaultPlayback: CValue<GUID> get() = guidOf(0xdef00000u, 0x9c6du, 0x47edu, 0xaaf14dda8f2b5c03uL)

val DSDEVID_DefaultCapture: CValue<GUID> get() = guidOf(0xdef00001u, 0x9c6du, 0x47edu, 0xaaf14dda8f2b5c03uL)

val DSDEVID_DefaultVoicePlayback: CValue<GUID> get() = guidOf(0xdef00002u, 0x9c6du, 0x47edu, 0xaaf14dda8f2b5c03uL)

val DSDEVID_DefaultVoiceCapture: CValue<GUID> get() = guidOf(0xdef00003u, 0x9c6du, 0x47edu, 0xaaf14dda8f2b5c03uL)

const val DSFX_LOCHARDWARE: UInt = 0x1u

const val DSFX_LOCSOFTWARE: UInt = 0x2u

const val DSCFX_LOCHARDWARE: UInt = 0x1u

const val DSCFX_LOCSOFTWARE: UInt = 0x2u

const val DSCFXR_LOCHARDWARE: UInt = 0x10u

const val DSCFXR_LOCSOFTWARE: UInt = 0x20u

val GUID_All_Objects: CValue<GUID> get() = guidOf(0xaa114de5u, 0xc262u, 0x4169u, 0xa1c823d698cc73b5uL)

const val KSPROPERTY_SUPPORT_GET: UInt = 0x1u

const val KSPROPERTY_SUPPORT_SET: UInt = 0x2u

const val DSFXGARGLE_WAVE_TRIANGLE: UInt = 0x0u

const val DSFXGARGLE_WAVE_SQUARE: UInt = 0x1u

const val DSFXGARGLE_RATEHZ_MIN: UInt = 0x1u

const val DSFXGARGLE_RATEHZ_MAX: UInt = 0x3e8u

const val DSFXCHORUS_WAVE_TRIANGLE: UInt = 0x0u

const val DSFXCHORUS_WAVE_SIN: UInt = 0x1u

const val DSFXCHORUS_WETDRYMIX_MIN: Float = 0.0f

const val DSFXCHORUS_WETDRYMIX_MAX: Float = 100.0f

const val DSFXCHORUS_DEPTH_MIN: Float = 0.0f

const val DSFXCHORUS_DEPTH_MAX: Float = 100.0f

const val DSFXCHORUS_FEEDBACK_MIN: Float = -99.0f

const val DSFXCHORUS_FEEDBACK_MAX: Float = 99.0f

const val DSFXCHORUS_FREQUENCY_MIN: Float = 0.0f

const val DSFXCHORUS_FREQUENCY_MAX: Float = 10.0f

const val DSFXCHORUS_DELAY_MIN: Float = 0.0f

const val DSFXCHORUS_DELAY_MAX: Float = 20.0f

const val DSFXCHORUS_PHASE_MIN: UInt = 0x0u

const val DSFXCHORUS_PHASE_MAX: UInt = 0x4u

const val DSFXCHORUS_PHASE_NEG_180: UInt = 0x0u

const val DSFXCHORUS_PHASE_NEG_90: UInt = 0x1u

const val DSFXCHORUS_PHASE_ZERO: UInt = 0x2u

const val DSFXCHORUS_PHASE_90: UInt = 0x3u

const val DSFXCHORUS_PHASE_180: UInt = 0x4u

const val DSFXFLANGER_WAVE_TRIANGLE: UInt = 0x0u

const val DSFXFLANGER_WAVE_SIN: UInt = 0x1u

const val DSFXFLANGER_WETDRYMIX_MIN: Float = 0.0f

const val DSFXFLANGER_WETDRYMIX_MAX: Float = 100.0f

const val DSFXFLANGER_FREQUENCY_MIN: Float = 0.0f

const val DSFXFLANGER_FREQUENCY_MAX: Float = 10.0f

const val DSFXFLANGER_DEPTH_MIN: Float = 0.0f

const val DSFXFLANGER_DEPTH_MAX: Float = 100.0f

const val DSFXFLANGER_PHASE_MIN: UInt = 0x0u

const val DSFXFLANGER_PHASE_MAX: UInt = 0x4u

const val DSFXFLANGER_FEEDBACK_MIN: Float = -99.0f

const val DSFXFLANGER_FEEDBACK_MAX: Float = 99.0f

const val DSFXFLANGER_DELAY_MIN: Float = 0.0f

const val DSFXFLANGER_DELAY_MAX: Float = 4.0f

const val DSFXFLANGER_PHASE_NEG_180: UInt = 0x0u

const val DSFXFLANGER_PHASE_NEG_90: UInt = 0x1u

const val DSFXFLANGER_PHASE_ZERO: UInt = 0x2u

const val DSFXFLANGER_PHASE_90: UInt = 0x3u

const val DSFXFLANGER_PHASE_180: UInt = 0x4u

const val DSFXECHO_WETDRYMIX_MIN: Float = 0.0f

const val DSFXECHO_WETDRYMIX_MAX: Float = 100.0f

const val DSFXECHO_FEEDBACK_MIN: Float = 0.0f

const val DSFXECHO_FEEDBACK_MAX: Float = 100.0f

const val DSFXECHO_LEFTDELAY_MIN: Float = 1.0f

const val DSFXECHO_LEFTDELAY_MAX: Float = 2000.0f

const val DSFXECHO_RIGHTDELAY_MIN: Float = 1.0f

const val DSFXECHO_RIGHTDELAY_MAX: Float = 2000.0f

const val DSFXECHO_PANDELAY_MIN: UInt = 0x0u

const val DSFXECHO_PANDELAY_MAX: UInt = 0x1u

const val DSFXDISTORTION_GAIN_MIN: Float = -60.0f

const val DSFXDISTORTION_GAIN_MAX: Float = 0.0f

const val DSFXDISTORTION_EDGE_MIN: Float = 0.0f

const val DSFXDISTORTION_EDGE_MAX: Float = 100.0f

const val DSFXDISTORTION_POSTEQCENTERFREQUENCY_MIN: Float = 100.0f

const val DSFXDISTORTION_POSTEQCENTERFREQUENCY_MAX: Float = 8000.0f

const val DSFXDISTORTION_POSTEQBANDWIDTH_MIN: Float = 100.0f

const val DSFXDISTORTION_POSTEQBANDWIDTH_MAX: Float = 8000.0f

const val DSFXDISTORTION_PRELOWPASSCUTOFF_MIN: Float = 100.0f

const val DSFXDISTORTION_PRELOWPASSCUTOFF_MAX: Float = 8000.0f

const val DSFXCOMPRESSOR_GAIN_MIN: Float = -60.0f

const val DSFXCOMPRESSOR_GAIN_MAX: Float = 60.0f

const val DSFXCOMPRESSOR_ATTACK_MIN: Float = 0.01f

const val DSFXCOMPRESSOR_ATTACK_MAX: Float = 500.0f

const val DSFXCOMPRESSOR_RELEASE_MIN: Float = 50.0f

const val DSFXCOMPRESSOR_RELEASE_MAX: Float = 3000.0f

const val DSFXCOMPRESSOR_THRESHOLD_MIN: Float = -60.0f

const val DSFXCOMPRESSOR_THRESHOLD_MAX: Float = 0.0f

const val DSFXCOMPRESSOR_RATIO_MIN: Float = 1.0f

const val DSFXCOMPRESSOR_RATIO_MAX: Float = 100.0f

const val DSFXCOMPRESSOR_PREDELAY_MIN: Float = 0.0f

const val DSFXCOMPRESSOR_PREDELAY_MAX: Float = 4.0f

const val DSFXPARAMEQ_CENTER_MIN: Float = 80.0f

const val DSFXPARAMEQ_CENTER_MAX: Float = 16000.0f

const val DSFXPARAMEQ_BANDWIDTH_MIN: Float = 1.0f

const val DSFXPARAMEQ_BANDWIDTH_MAX: Float = 36.0f

const val DSFXPARAMEQ_GAIN_MIN: Float = -15.0f

const val DSFXPARAMEQ_GAIN_MAX: Float = 15.0f

const val DSFX_I3DL2REVERB_ROOM_MIN: Int = -10000

const val DSFX_I3DL2REVERB_ROOM_MAX: UInt = 0x0u

const val DSFX_I3DL2REVERB_ROOM_DEFAULT: Int = -1000

const val DSFX_I3DL2REVERB_ROOMHF_MIN: Int = -10000

const val DSFX_I3DL2REVERB_ROOMHF_MAX: UInt = 0x0u

const val DSFX_I3DL2REVERB_ROOMHF_DEFAULT: Int = -100

const val DSFX_I3DL2REVERB_ROOMROLLOFFFACTOR_MIN: Float = 0.0f

const val DSFX_I3DL2REVERB_ROOMROLLOFFFACTOR_MAX: Float = 10.0f

const val DSFX_I3DL2REVERB_ROOMROLLOFFFACTOR_DEFAULT: Float = 0.0f

const val DSFX_I3DL2REVERB_DECAYTIME_MIN: Float = 0.1f

const val DSFX_I3DL2REVERB_DECAYTIME_MAX: Float = 20.0f

const val DSFX_I3DL2REVERB_DECAYTIME_DEFAULT: Float = 1.49f

const val DSFX_I3DL2REVERB_DECAYHFRATIO_MIN: Float = 0.1f

const val DSFX_I3DL2REVERB_DECAYHFRATIO_MAX: Float = 2.0f

const val DSFX_I3DL2REVERB_DECAYHFRATIO_DEFAULT: Float = 0.83f

const val DSFX_I3DL2REVERB_REFLECTIONS_MIN: Int = -10000

const val DSFX_I3DL2REVERB_REFLECTIONS_MAX: UInt = 0x3e8u

const val DSFX_I3DL2REVERB_REFLECTIONS_DEFAULT: Int = -2602

const val DSFX_I3DL2REVERB_REFLECTIONSDELAY_MIN: Float = 0.0f

const val DSFX_I3DL2REVERB_REFLECTIONSDELAY_MAX: Float = 0.3f

const val DSFX_I3DL2REVERB_REFLECTIONSDELAY_DEFAULT: Float = 0.007f

const val DSFX_I3DL2REVERB_REVERB_MIN: Int = -10000

const val DSFX_I3DL2REVERB_REVERB_MAX: UInt = 0x7d0u

const val DSFX_I3DL2REVERB_REVERB_DEFAULT: UInt = 0xc8u

const val DSFX_I3DL2REVERB_REVERBDELAY_MIN: Float = 0.0f

const val DSFX_I3DL2REVERB_REVERBDELAY_MAX: Float = 0.1f

const val DSFX_I3DL2REVERB_REVERBDELAY_DEFAULT: Float = 0.011f

const val DSFX_I3DL2REVERB_DIFFUSION_MIN: Float = 0.0f

const val DSFX_I3DL2REVERB_DIFFUSION_MAX: Float = 100.0f

const val DSFX_I3DL2REVERB_DIFFUSION_DEFAULT: Float = 100.0f

const val DSFX_I3DL2REVERB_DENSITY_MIN: Float = 0.0f

const val DSFX_I3DL2REVERB_DENSITY_MAX: Float = 100.0f

const val DSFX_I3DL2REVERB_DENSITY_DEFAULT: Float = 100.0f

const val DSFX_I3DL2REVERB_HFREFERENCE_MIN: Float = 20.0f

const val DSFX_I3DL2REVERB_HFREFERENCE_MAX: Float = 20000.0f

const val DSFX_I3DL2REVERB_HFREFERENCE_DEFAULT: Float = 5000.0f

const val DSFX_I3DL2REVERB_QUALITY_MIN: UInt = 0x0u

const val DSFX_I3DL2REVERB_QUALITY_MAX: UInt = 0x3u

const val DSFX_I3DL2REVERB_QUALITY_DEFAULT: UInt = 0x2u

const val DSFX_WAVESREVERB_INGAIN_MIN: Float = -96.0f

const val DSFX_WAVESREVERB_INGAIN_MAX: Float = 0.0f

const val DSFX_WAVESREVERB_INGAIN_DEFAULT: Float = 0.0f

const val DSFX_WAVESREVERB_REVERBMIX_MIN: Float = -96.0f

const val DSFX_WAVESREVERB_REVERBMIX_MAX: Float = 0.0f

const val DSFX_WAVESREVERB_REVERBMIX_DEFAULT: Float = 0.0f

const val DSFX_WAVESREVERB_REVERBTIME_MIN: Float = 0.001f

const val DSFX_WAVESREVERB_REVERBTIME_MAX: Float = 3000.0f

const val DSFX_WAVESREVERB_REVERBTIME_DEFAULT: Float = 1000.0f

const val DSFX_WAVESREVERB_HIGHFREQRTRATIO_MIN: Float = 0.001f

const val DSFX_WAVESREVERB_HIGHFREQRTRATIO_MAX: Float = 0.999f

const val DSFX_WAVESREVERB_HIGHFREQRTRATIO_DEFAULT: Float = 0.001f

const val DSCFX_AEC_MODE_PASS_THROUGH: UInt = 0x0u

const val DSCFX_AEC_MODE_HALF_DUPLEX: UInt = 0x1u

const val DSCFX_AEC_MODE_FULL_DUPLEX: UInt = 0x2u

const val DSCFX_AEC_STATUS_HISTORY_UNINITIALIZED: UInt = 0x0u

const val DSCFX_AEC_STATUS_HISTORY_CONTINUOUSLY_CONVERGED: UInt = 0x1u

const val DSCFX_AEC_STATUS_HISTORY_PREVIOUSLY_DIVERGED: UInt = 0x2u

const val DSCFX_AEC_STATUS_CURRENTLY_CONVERGED: UInt = 0x8u

const val DS_NO_VIRTUALIZATION: Int = 142082058

const val DSCAPS_PRIMARYMONO: UInt = 0x1u

const val DSCAPS_PRIMARYSTEREO: UInt = 0x2u

const val DSCAPS_PRIMARY8BIT: UInt = 0x4u

const val DSCAPS_PRIMARY16BIT: UInt = 0x8u

const val DSCAPS_CONTINUOUSRATE: UInt = 0x10u

const val DSCAPS_EMULDRIVER: UInt = 0x20u

const val DSCAPS_CERTIFIED: UInt = 0x40u

const val DSCAPS_SECONDARYMONO: UInt = 0x100u

const val DSCAPS_SECONDARYSTEREO: UInt = 0x200u

const val DSCAPS_SECONDARY8BIT: UInt = 0x400u

const val DSCAPS_SECONDARY16BIT: UInt = 0x800u

const val DSSCL_NORMAL: UInt = 0x1u

const val DSSCL_PRIORITY: UInt = 0x2u

const val DSSCL_EXCLUSIVE: UInt = 0x3u

const val DSSCL_WRITEPRIMARY: UInt = 0x4u

const val DSSPEAKER_DIRECTOUT: UInt = 0x0u

const val DSSPEAKER_HEADPHONE: UInt = 0x1u

const val DSSPEAKER_MONO: UInt = 0x2u

const val DSSPEAKER_QUAD: UInt = 0x3u

const val DSSPEAKER_STEREO: UInt = 0x4u

const val DSSPEAKER_SURROUND: UInt = 0x5u

const val DSSPEAKER_5POINT1: UInt = 0x6u

const val DSSPEAKER_7POINT1: UInt = 0x7u

const val DSSPEAKER_7POINT1_SURROUND: UInt = 0x8u

const val DSSPEAKER_5POINT1_SURROUND: UInt = 0x9u

const val DSSPEAKER_7POINT1_WIDE: UInt = 0x7u

const val DSSPEAKER_5POINT1_BACK: UInt = 0x6u

const val DSSPEAKER_GEOMETRY_MIN: UInt = 0x5u

const val DSSPEAKER_GEOMETRY_NARROW: UInt = 0xau

const val DSSPEAKER_GEOMETRY_WIDE: UInt = 0x14u

const val DSSPEAKER_GEOMETRY_MAX: UInt = 0xb4u

const val DSBCAPS_PRIMARYBUFFER: UInt = 0x1u

const val DSBCAPS_STATIC: UInt = 0x2u

const val DSBCAPS_LOCHARDWARE: UInt = 0x4u

const val DSBCAPS_LOCSOFTWARE: UInt = 0x8u

const val DSBCAPS_CTRL3D: UInt = 0x10u

const val DSBCAPS_CTRLFREQUENCY: UInt = 0x20u

const val DSBCAPS_CTRLPAN: UInt = 0x40u

const val DSBCAPS_CTRLVOLUME: UInt = 0x80u

const val DSBCAPS_CTRLPOSITIONNOTIFY: UInt = 0x100u

const val DSBCAPS_CTRLFX: UInt = 0x200u

const val DSBCAPS_STICKYFOCUS: UInt = 0x4000u

const val DSBCAPS_GLOBALFOCUS: UInt = 0x8000u

const val DSBCAPS_GETCURRENTPOSITION2: UInt = 0x10000u

const val DSBCAPS_MUTE3DATMAXDISTANCE: UInt = 0x20000u

const val DSBCAPS_LOCDEFER: UInt = 0x40000u

const val DSBCAPS_TRUEPLAYPOSITION: UInt = 0x80000u

const val DSBPLAY_LOOPING: UInt = 0x1u

const val DSBPLAY_LOCHARDWARE: UInt = 0x2u

const val DSBPLAY_LOCSOFTWARE: UInt = 0x4u

const val DSBPLAY_TERMINATEBY_TIME: UInt = 0x8u

const val DSBPLAY_TERMINATEBY_DISTANCE: ULong = 0x10uL

const val DSBPLAY_TERMINATEBY_PRIORITY: ULong = 0x20uL

const val DSBSTATUS_PLAYING: UInt = 0x1u

const val DSBSTATUS_BUFFERLOST: UInt = 0x2u

const val DSBSTATUS_LOOPING: UInt = 0x4u

const val DSBSTATUS_LOCHARDWARE: UInt = 0x8u

const val DSBSTATUS_LOCSOFTWARE: UInt = 0x10u

const val DSBSTATUS_TERMINATED: UInt = 0x20u

const val DSBLOCK_FROMWRITECURSOR: UInt = 0x1u

const val DSBLOCK_ENTIREBUFFER: UInt = 0x2u

const val DSBFREQUENCY_ORIGINAL: UInt = 0x0u

const val DSBFREQUENCY_MIN: UInt = 0x64u

const val DSBFREQUENCY_MAX: UInt = 0x30d40u

const val DSBPAN_LEFT: Int = -10000

const val DSBPAN_CENTER: UInt = 0x0u

const val DSBPAN_RIGHT: UInt = 0x2710u

const val DSBVOLUME_MIN: Int = -10000

const val DSBVOLUME_MAX: UInt = 0x0u

const val DSBSIZE_MIN: UInt = 0x4u

const val DSBSIZE_MAX: UInt = 0xfffffffu

const val DSBSIZE_FX_MIN: UInt = 0x96u

const val DSBNOTIFICATIONS_MAX: UInt = 0x186a0u

const val DS3DMODE_NORMAL: UInt = 0x0u

const val DS3DMODE_HEADRELATIVE: UInt = 0x1u

const val DS3DMODE_DISABLE: UInt = 0x2u

const val DS3D_IMMEDIATE: UInt = 0x0u

const val DS3D_DEFERRED: UInt = 0x1u

const val DS3D_DEFAULTDISTANCEFACTOR: Float = 1.0f

const val DS3D_MINROLLOFFFACTOR: Float = 0.0f

const val DS3D_MAXROLLOFFFACTOR: Float = 10.0f

const val DS3D_DEFAULTROLLOFFFACTOR: Float = 1.0f

const val DS3D_MINDOPPLERFACTOR: Float = 0.0f

const val DS3D_MAXDOPPLERFACTOR: Float = 10.0f

const val DS3D_DEFAULTDOPPLERFACTOR: Float = 1.0f

const val DS3D_DEFAULTMINDISTANCE: Float = 1.0f

const val DS3D_DEFAULTMAXDISTANCE: Float = 1.0E9f

const val DS3D_MINCONEANGLE: UInt = 0x0u

const val DS3D_MAXCONEANGLE: UInt = 0x168u

const val DS3D_DEFAULTCONEANGLE: UInt = 0x168u

const val DS3D_DEFAULTCONEOUTSIDEVOLUME: UInt = 0x0u

const val DSCCAPS_EMULDRIVER: UInt = 0x20u

const val DSCCAPS_CERTIFIED: UInt = 0x40u

const val DSCCAPS_MULTIPLECAPTURE: UInt = 0x1u

const val DSCBCAPS_WAVEMAPPED: UInt = 0x80000000u

const val DSCBCAPS_CTRLFX: UInt = 0x200u

const val DSCBLOCK_ENTIREBUFFER: UInt = 0x1u

const val DSCBSTATUS_CAPTURING: UInt = 0x1u

const val DSCBSTATUS_LOOPING: UInt = 0x2u

const val DSCBSTART_LOOPING: UInt = 0x1u

const val DSBPN_OFFSETSTOP: UInt = 0xffffffffu

const val DS_CERTIFIED: UInt = 0x0u

const val DS_UNCERTIFIED: UInt = 0x1u

val DS3DALG_NO_VIRTUALIZATION: CValue<GUID> get() = guidOf(0xc241333fu, 0x1c1bu, 0x11d2u, 0x94f500c04fc28acauL)

val DS3DALG_HRTF_FULL: CValue<GUID> get() = guidOf(0xc2413340u, 0x1c1bu, 0x11d2u, 0x94f500c04fc28acauL)

val DS3DALG_HRTF_LIGHT: CValue<GUID> get() = guidOf(0xc2413342u, 0x1c1bu, 0x11d2u, 0x94f500c04fc28acauL)

val GUID_DSFX_STANDARD_GARGLE: CValue<GUID> get() = guidOf(0xdafd8210u, 0x5711u, 0x4b91u, 0x9fe3f75b7ae279bfuL)

val GUID_DSFX_STANDARD_CHORUS: CValue<GUID> get() = guidOf(0xefe6629cu, 0x81f7u, 0x4281u, 0xbd91c9d604a95af6uL)

val GUID_DSFX_STANDARD_FLANGER: CValue<GUID> get() = guidOf(0xefca3d92u, 0xdfd8u, 0x4672u, 0xa6037420894bad98uL)

val GUID_DSFX_STANDARD_ECHO: CValue<GUID> get() = guidOf(0xef3e932cu, 0xd40bu, 0x4f51u, 0x8ccf3f98f1b29d5duL)

val GUID_DSFX_STANDARD_DISTORTION: CValue<GUID> get() = guidOf(0xef114c90u, 0xcd1du, 0x484eu, 0x96e509cfaf912a21uL)

val GUID_DSFX_STANDARD_COMPRESSOR: CValue<GUID> get() = guidOf(0xef011f79u, 0x4000u, 0x406du, 0x87afbffb3fc39d57uL)

val GUID_DSFX_STANDARD_PARAMEQ: CValue<GUID> get() = guidOf(0x120ced89u, 0x3bf4u, 0x4173u, 0xa1323cb406cf3231uL)

val GUID_DSFX_STANDARD_I3DL2REVERB: CValue<GUID> get() = guidOf(0xef985e71u, 0xd5c7u, 0x42d4u, 0xba4d2d073e2e96f4uL)

val GUID_DSFX_WAVES_REVERB: CValue<GUID> get() = guidOf(0x87fc0268u, 0x9a55u, 0x4360u, 0x95aa004a1d9de26cuL)

val GUID_DSCFX_CLASS_AEC: CValue<GUID> get() = guidOf(0xbf963d80u, 0xc559u, 0x11d0u, 0x8a2b00a0c9255ac1uL)

val GUID_DSCFX_MS_AEC: CValue<GUID> get() = guidOf(0xcdebb919u, 0x379au, 0x488au, 0x8765f53cfd36de40uL)

val GUID_DSCFX_SYSTEM_AEC: CValue<GUID> get() = guidOf(0x1c22c56du, 0x9879u, 0x4f5bu, 0xa38927996ddc2810uL)

val GUID_DSCFX_CLASS_NS: CValue<GUID> get() = guidOf(0xe07f903fu, 0x62fdu, 0x4e60u, 0x8cdddea7236665b5uL)

val GUID_DSCFX_MS_NS: CValue<GUID> get() = guidOf(0x11c5c73bu, 0x66e9u, 0x4ba1u, 0xa0bae814c6eed92duL)

val GUID_DSCFX_SYSTEM_NS: CValue<GUID> get() = guidOf(0x5ab0882eu, 0x7274u, 0x4516u, 0x877d4eee99ba4fd0uL)

const val DSFXR_PRESENT: Int = 0

const val DSFXR_LOCHARDWARE: Int = 1

const val DSFXR_LOCSOFTWARE: Int = 2

const val DSFXR_UNALLOCATED: Int = 3

const val DSFXR_FAILED: Int = 4

const val DSFXR_UNKNOWN: Int = 5

const val DSFXR_SENDLOOP: Int = 6

const val DSFX_I3DL2_MATERIAL_PRESET_SINGLEWINDOW: Int = 0

const val DSFX_I3DL2_MATERIAL_PRESET_DOUBLEWINDOW: Int = 1

const val DSFX_I3DL2_MATERIAL_PRESET_THINDOOR: Int = 2

const val DSFX_I3DL2_MATERIAL_PRESET_THICKDOOR: Int = 3

const val DSFX_I3DL2_MATERIAL_PRESET_WOODWALL: Int = 4

const val DSFX_I3DL2_MATERIAL_PRESET_BRICKWALL: Int = 5

const val DSFX_I3DL2_MATERIAL_PRESET_STONEWALL: Int = 6

const val DSFX_I3DL2_MATERIAL_PRESET_CURTAIN: Int = 7

const val DSFX_I3DL2_ENVIRONMENT_PRESET_DEFAULT: Int = 0

const val DSFX_I3DL2_ENVIRONMENT_PRESET_GENERIC: Int = 1

const val DSFX_I3DL2_ENVIRONMENT_PRESET_PADDEDCELL: Int = 2

const val DSFX_I3DL2_ENVIRONMENT_PRESET_ROOM: Int = 3

const val DSFX_I3DL2_ENVIRONMENT_PRESET_BATHROOM: Int = 4

const val DSFX_I3DL2_ENVIRONMENT_PRESET_LIVINGROOM: Int = 5

const val DSFX_I3DL2_ENVIRONMENT_PRESET_STONEROOM: Int = 6

const val DSFX_I3DL2_ENVIRONMENT_PRESET_AUDITORIUM: Int = 7

const val DSFX_I3DL2_ENVIRONMENT_PRESET_CONCERTHALL: Int = 8

const val DSFX_I3DL2_ENVIRONMENT_PRESET_CAVE: Int = 9

const val DSFX_I3DL2_ENVIRONMENT_PRESET_ARENA: Int = 10

const val DSFX_I3DL2_ENVIRONMENT_PRESET_HANGAR: Int = 11

const val DSFX_I3DL2_ENVIRONMENT_PRESET_CARPETEDHALLWAY: Int = 12

const val DSFX_I3DL2_ENVIRONMENT_PRESET_HALLWAY: Int = 13

const val DSFX_I3DL2_ENVIRONMENT_PRESET_STONECORRIDOR: Int = 14

const val DSFX_I3DL2_ENVIRONMENT_PRESET_ALLEY: Int = 15

const val DSFX_I3DL2_ENVIRONMENT_PRESET_FOREST: Int = 16

const val DSFX_I3DL2_ENVIRONMENT_PRESET_CITY: Int = 17

const val DSFX_I3DL2_ENVIRONMENT_PRESET_MOUNTAINS: Int = 18

const val DSFX_I3DL2_ENVIRONMENT_PRESET_QUARRY: Int = 19

const val DSFX_I3DL2_ENVIRONMENT_PRESET_PLAIN: Int = 20

const val DSFX_I3DL2_ENVIRONMENT_PRESET_PARKINGLOT: Int = 21

const val DSFX_I3DL2_ENVIRONMENT_PRESET_SEWERPIPE: Int = 22

const val DSFX_I3DL2_ENVIRONMENT_PRESET_UNDERWATER: Int = 23

const val DSFX_I3DL2_ENVIRONMENT_PRESET_SMALLROOM: Int = 24

const val DSFX_I3DL2_ENVIRONMENT_PRESET_MEDIUMROOM: Int = 25

const val DSFX_I3DL2_ENVIRONMENT_PRESET_LARGEROOM: Int = 26

const val DSFX_I3DL2_ENVIRONMENT_PRESET_MEDIUMHALL: Int = 27

const val DSFX_I3DL2_ENVIRONMENT_PRESET_LARGEHALL: Int = 28

const val DSFX_I3DL2_ENVIRONMENT_PRESET_PLATE: Int = 29

fun DirectSoundCreate(pcGuidDevice: CPointer<*>?, ppDS: CPointer<*>?, pUnkOuter: CPointer<*>?): Int = proc(procs, 0, "DSOUND.dll", "DirectSoundCreate").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pcGuidDevice), address(ppDS), address(pUnkOuter))

fun DirectSoundCreate(pcGuidDevice: CValuesRef<*>?, ppDS: CValuesRef<*>?, pUnkOuter: CValuesRef<*>?): Int = memScoped { DirectSoundCreate(pcGuidDevice?.getPointer(this), ppDS?.getPointer(this), pUnkOuter?.getPointer(this)) }

fun DirectSoundEnumerateA(pDSEnumCallback: CPointer<*>?, pContext: CPointer<*>?): Int = proc(procs, 1, "DSOUND.dll", "DirectSoundEnumerateA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pDSEnumCallback), address(pContext))

fun DirectSoundEnumerateA(pDSEnumCallback: CValuesRef<*>?, pContext: CValuesRef<*>?): Int = memScoped { DirectSoundEnumerateA(pDSEnumCallback?.getPointer(this), pContext?.getPointer(this)) }

fun DirectSoundEnumerateW(pDSEnumCallback: CPointer<*>?, pContext: CPointer<*>?): Int = proc(procs, 2, "DSOUND.dll", "DirectSoundEnumerateW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pDSEnumCallback), address(pContext))

fun DirectSoundEnumerateW(pDSEnumCallback: CValuesRef<*>?, pContext: CValuesRef<*>?): Int = memScoped { DirectSoundEnumerateW(pDSEnumCallback?.getPointer(this), pContext?.getPointer(this)) }

fun DirectSoundCaptureCreate(pcGuidDevice: CPointer<*>?, ppDSC: CPointer<*>?, pUnkOuter: CPointer<*>?): Int = proc(procs, 3, "DSOUND.dll", "DirectSoundCaptureCreate").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pcGuidDevice), address(ppDSC), address(pUnkOuter))

fun DirectSoundCaptureCreate(pcGuidDevice: CValuesRef<*>?, ppDSC: CValuesRef<*>?, pUnkOuter: CValuesRef<*>?): Int = memScoped { DirectSoundCaptureCreate(pcGuidDevice?.getPointer(this), ppDSC?.getPointer(this), pUnkOuter?.getPointer(this)) }

fun DirectSoundCaptureEnumerateA(pDSEnumCallback: CPointer<*>?, pContext: CPointer<*>?): Int = proc(procs, 4, "DSOUND.dll", "DirectSoundCaptureEnumerateA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pDSEnumCallback), address(pContext))

fun DirectSoundCaptureEnumerateA(pDSEnumCallback: CValuesRef<*>?, pContext: CValuesRef<*>?): Int = memScoped { DirectSoundCaptureEnumerateA(pDSEnumCallback?.getPointer(this), pContext?.getPointer(this)) }

fun DirectSoundCaptureEnumerateW(pDSEnumCallback: CPointer<*>?, pContext: CPointer<*>?): Int = proc(procs, 5, "DSOUND.dll", "DirectSoundCaptureEnumerateW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pDSEnumCallback), address(pContext))

fun DirectSoundCaptureEnumerateW(pDSEnumCallback: CValuesRef<*>?, pContext: CValuesRef<*>?): Int = memScoped { DirectSoundCaptureEnumerateW(pDSEnumCallback?.getPointer(this), pContext?.getPointer(this)) }

fun DirectSoundCreate8(pcGuidDevice: CPointer<*>?, ppDS8: CPointer<*>?, pUnkOuter: CPointer<*>?): Int = proc(procs, 6, "DSOUND.dll", "DirectSoundCreate8").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pcGuidDevice), address(ppDS8), address(pUnkOuter))

fun DirectSoundCreate8(pcGuidDevice: CValuesRef<*>?, ppDS8: CValuesRef<*>?, pUnkOuter: CValuesRef<*>?): Int = memScoped { DirectSoundCreate8(pcGuidDevice?.getPointer(this), ppDS8?.getPointer(this), pUnkOuter?.getPointer(this)) }

fun DirectSoundCaptureCreate8(pcGuidDevice: CPointer<*>?, ppDSC8: CPointer<*>?, pUnkOuter: CPointer<*>?): Int = proc(procs, 7, "DSOUND.dll", "DirectSoundCaptureCreate8").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pcGuidDevice), address(ppDSC8), address(pUnkOuter))

fun DirectSoundCaptureCreate8(pcGuidDevice: CValuesRef<*>?, ppDSC8: CValuesRef<*>?, pUnkOuter: CValuesRef<*>?): Int = memScoped { DirectSoundCaptureCreate8(pcGuidDevice?.getPointer(this), ppDSC8?.getPointer(this), pUnkOuter?.getPointer(this)) }

fun DirectSoundFullDuplexCreate(pcGuidCaptureDevice: CPointer<*>?, pcGuidRenderDevice: CPointer<*>?, pcDSCBufferDesc: CPointer<*>?, pcDSBufferDesc: CPointer<*>?, hWnd: CPointer<*>?, dwLevel: UInt, ppDSFD: CPointer<*>?, ppDSCBuffer8: CPointer<*>?, ppDSBuffer8: CPointer<*>?, pUnkOuter: CPointer<*>?): Int = proc(procs, 8, "DSOUND.dll", "DirectSoundFullDuplexCreate").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(pcGuidCaptureDevice), address(pcGuidRenderDevice), address(pcDSCBufferDesc), address(pcDSBufferDesc), address(hWnd), dwLevel.toInt(), address(ppDSFD), address(ppDSCBuffer8), address(ppDSBuffer8), address(pUnkOuter))

fun DirectSoundFullDuplexCreate(pcGuidCaptureDevice: CValuesRef<*>?, pcGuidRenderDevice: CValuesRef<*>?, pcDSCBufferDesc: CValuesRef<*>?, pcDSBufferDesc: CValuesRef<*>?, hWnd: CValuesRef<*>?, dwLevel: UInt, ppDSFD: CValuesRef<*>?, ppDSCBuffer8: CValuesRef<*>?, ppDSBuffer8: CValuesRef<*>?, pUnkOuter: CValuesRef<*>?): Int = memScoped { DirectSoundFullDuplexCreate(pcGuidCaptureDevice?.getPointer(this), pcGuidRenderDevice?.getPointer(this), pcDSCBufferDesc?.getPointer(this), pcDSBufferDesc?.getPointer(this), hWnd?.getPointer(this), dwLevel, ppDSFD?.getPointer(this), ppDSCBuffer8?.getPointer(this), ppDSBuffer8?.getPointer(this), pUnkOuter?.getPointer(this)) }

fun GetDeviceID(pGuidSrc: CPointer<*>?, pGuidDest: CPointer<*>?): Int = proc(procs, 9, "DSOUND.dll", "GetDeviceID").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pGuidSrc), address(pGuidDest))

fun GetDeviceID(pGuidSrc: CValuesRef<*>?, pGuidDest: CValuesRef<*>?): Int = memScoped { GetDeviceID(pGuidSrc?.getPointer(this), pGuidDest?.getPointer(this)) }

class DS3DBUFFER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val vPosition: windows.win32.graphics.direct3d.D3DVECTOR get() = memberAt(4L)
    val vVelocity: windows.win32.graphics.direct3d.D3DVECTOR get() = memberAt(16L)
    var dwInsideConeAngle: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwOutsideConeAngle: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    val vConeOrientation: windows.win32.graphics.direct3d.D3DVECTOR get() = memberAt(36L)
    var lConeOutsideVolume: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var flMinDistance: Float
        get() = memberAt<FloatVar>(52L).value
        set(value) {
            memberAt<FloatVar>(52L).value = value
        }
    var flMaxDistance: Float
        get() = memberAt<FloatVar>(56L).value
        set(value) {
            memberAt<FloatVar>(56L).value = value
        }
    var dwMode: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
}

class DS3DLISTENER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val vPosition: windows.win32.graphics.direct3d.D3DVECTOR get() = memberAt(4L)
    val vVelocity: windows.win32.graphics.direct3d.D3DVECTOR get() = memberAt(16L)
    val vOrientFront: windows.win32.graphics.direct3d.D3DVECTOR get() = memberAt(28L)
    val vOrientTop: windows.win32.graphics.direct3d.D3DVECTOR get() = memberAt(40L)
    var flDistanceFactor: Float
        get() = memberAt<FloatVar>(52L).value
        set(value) {
            memberAt<FloatVar>(52L).value = value
        }
    var flRolloffFactor: Float
        get() = memberAt<FloatVar>(56L).value
        set(value) {
            memberAt<FloatVar>(56L).value = value
        }
    var flDopplerFactor: Float
        get() = memberAt<FloatVar>(60L).value
        set(value) {
            memberAt<FloatVar>(60L).value = value
        }
}

class DSBCAPS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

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
    var dwBufferBytes: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwUnlockTransferRate: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwPlayCpuOverhead: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class DSBPOSITIONNOTIFY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwOffset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hEventNotify: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DSBUFFERDESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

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
    var dwBufferBytes: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var lpwfxFormat: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    val guid3DAlgorithm: GUID get() = memberAt(24L)
}

class DSBUFFERDESC1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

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
    var dwBufferBytes: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var lpwfxFormat: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DSCAPS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 4)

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
    var dwMinSecondarySampleRate: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwMaxSecondarySampleRate: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwPrimaryBuffers: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwMaxHwMixingAllBuffers: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwMaxHwMixingStaticBuffers: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwMaxHwMixingStreamingBuffers: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwFreeHwMixingAllBuffers: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwFreeHwMixingStaticBuffers: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var dwFreeHwMixingStreamingBuffers: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwMaxHw3DAllBuffers: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var dwMaxHw3DStaticBuffers: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwMaxHw3DStreamingBuffers: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var dwFreeHw3DAllBuffers: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var dwFreeHw3DStaticBuffers: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var dwFreeHw3DStreamingBuffers: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var dwTotalHwMemBytes: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var dwFreeHwMemBytes: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var dwMaxContigFreeHwMemBytes: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var dwUnlockTransferRateHwBuffers: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var dwPlayCpuOverheadSwBuffers: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var dwReserved1: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var dwReserved2: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
}

class DSCBCAPS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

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
    var dwBufferBytes: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class DSCBUFFERDESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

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
    var dwBufferBytes: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var lpwfxFormat: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwFXCount: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var lpDSCFXDesc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class DSCBUFFERDESC1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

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
    var dwBufferBytes: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var lpwfxFormat: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DSCCAPS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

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
    var dwFormats: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwChannels: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class DSCEFFECTDESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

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
    val guidDSCFXClass: GUID get() = memberAt(8L)
    val guidDSCFXInstance: GUID get() = memberAt(24L)
    var dwReserved1: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwReserved2: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
}

class DSCFXAec(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var fEnable: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var fNoiseFill: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var dwMode: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class DSCFXNoiseSuppress(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var fEnable: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class DSEFFECTDESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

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
    val guidDSFXClass: GUID get() = memberAt(8L)
    var dwReserved1: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var dwReserved2: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
}

class DSFXChorus(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var fWetDryMix: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var fDepth: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var fFeedback: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var fFrequency: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
    var lWaveform: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var fDelay: Float
        get() = memberAt<FloatVar>(20L).value
        set(value) {
            memberAt<FloatVar>(20L).value = value
        }
    var lPhase: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
}

class DSFXCompressor(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var fGain: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var fAttack: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var fRelease: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var fThreshold: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
    var fRatio: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
    var fPredelay: Float
        get() = memberAt<FloatVar>(20L).value
        set(value) {
            memberAt<FloatVar>(20L).value = value
        }
}

class DSFXDistortion(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var fGain: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var fEdge: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var fPostEQCenterFrequency: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var fPostEQBandwidth: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
    var fPreLowpassCutoff: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
}

class DSFXEcho(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var fWetDryMix: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var fFeedback: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var fLeftDelay: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var fRightDelay: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
    var lPanDelay: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

class DSFXFlanger(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var fWetDryMix: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var fDepth: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var fFeedback: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var fFrequency: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
    var lWaveform: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var fDelay: Float
        get() = memberAt<FloatVar>(20L).value
        set(value) {
            memberAt<FloatVar>(20L).value = value
        }
    var lPhase: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
}

class DSFXGargle(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwRateHz: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwWaveShape: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class DSFXI3DL2Reverb(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

    var lRoom: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var lRoomHF: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var flRoomRolloffFactor: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var flDecayTime: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
    var flDecayHFRatio: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
    var lReflections: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var flReflectionsDelay: Float
        get() = memberAt<FloatVar>(24L).value
        set(value) {
            memberAt<FloatVar>(24L).value = value
        }
    var lReverb: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var flReverbDelay: Float
        get() = memberAt<FloatVar>(32L).value
        set(value) {
            memberAt<FloatVar>(32L).value = value
        }
    var flDiffusion: Float
        get() = memberAt<FloatVar>(36L).value
        set(value) {
            memberAt<FloatVar>(36L).value = value
        }
    var flDensity: Float
        get() = memberAt<FloatVar>(40L).value
        set(value) {
            memberAt<FloatVar>(40L).value = value
        }
    var flHFReference: Float
        get() = memberAt<FloatVar>(44L).value
        set(value) {
            memberAt<FloatVar>(44L).value = value
        }
}

class DSFXParamEq(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var fCenter: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var fBandwidth: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var fGain: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
}

class DSFXWavesReverb(rawPtr: NativePtr) : CStructVar(rawPtr) {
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

private fun abiIDirectSound_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDirectSound_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectSound_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDirectSound_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDirectSound_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDirectSound_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectSound_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDirectSound_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDirectSound(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateSoundBuffer(pcDSBufferDesc: CPointer<*>?, ppDSBuffer: CPointer<*>?, pUnkOuter: CPointer<*>?): Int = checkHresult(abiIDirectSound_3(ptr, pcDSBufferDesc, ppDSBuffer, pUnkOuter))
    fun CreateSoundBuffer(pcDSBufferDesc: CValuesRef<*>?, ppDSBuffer: CValuesRef<*>?, pUnkOuter: CValuesRef<*>?): Int = memScoped { CreateSoundBuffer(pcDSBufferDesc?.getPointer(this), ppDSBuffer?.getPointer(this), pUnkOuter?.getPointer(this)) }
    fun GetCaps(pDSCaps: CPointer<*>?): Int = checkHresult(abiIDirectSound_4(ptr, pDSCaps))
    fun GetCaps(pDSCaps: CValuesRef<*>?): Int = memScoped { GetCaps(pDSCaps?.getPointer(this)) }
    fun DuplicateSoundBuffer(pDSBufferOriginal: CPointer<*>?, ppDSBufferDuplicate: CPointer<*>?): Int = checkHresult(abiIDirectSound_5(ptr, pDSBufferOriginal, ppDSBufferDuplicate))
    fun DuplicateSoundBuffer(pDSBufferOriginal: CValuesRef<*>?, ppDSBufferDuplicate: CValuesRef<*>?): Int = memScoped { DuplicateSoundBuffer(pDSBufferOriginal?.getPointer(this), ppDSBufferDuplicate?.getPointer(this)) }
    fun SetCooperativeLevel(hwnd: CPointer<*>?, dwLevel: UInt): Int = checkHresult(abiIDirectSound_6(ptr, hwnd, dwLevel))
    fun SetCooperativeLevel(hwnd: CValuesRef<*>?, dwLevel: UInt): Int = memScoped { SetCooperativeLevel(hwnd?.getPointer(this), dwLevel) }
    fun Compact(): Int = checkHresult(abiIDirectSound_7(ptr))
    fun GetSpeakerConfig(pdwSpeakerConfig: CPointer<*>?): Int = checkHresult(abiIDirectSound_8(ptr, pdwSpeakerConfig))
    fun GetSpeakerConfig(pdwSpeakerConfig: CValuesRef<*>?): Int = memScoped { GetSpeakerConfig(pdwSpeakerConfig?.getPointer(this)) }
    fun SetSpeakerConfig(dwSpeakerConfig: UInt): Int = checkHresult(abiIDirectSound_9(ptr, dwSpeakerConfig))
    fun Initialize(pcGuidDevice: CPointer<*>?): Int = checkHresult(abiIDirectSound_10(ptr, pcGuidDevice))
    fun Initialize(pcGuidDevice: CValuesRef<*>?): Int = memScoped { Initialize(pcGuidDevice?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x279afa83u, 0x4981u, 0x11ceu, 0xa5210020af0be560uL)
    }
}

interface IDirectSoundImpl {
    fun CreateSoundBuffer(pcDSBufferDesc: COpaquePointer?, ppDSBuffer: COpaquePointer?, pUnkOuter: COpaquePointer?): Int
    fun GetCaps(pDSCaps: COpaquePointer?): Int
    fun DuplicateSoundBuffer(pDSBufferOriginal: COpaquePointer?, ppDSBufferDuplicate: COpaquePointer?): Int
    fun SetCooperativeLevel(hwnd: COpaquePointer?, dwLevel: UInt): Int
    fun Compact(): Int
    fun GetSpeakerConfig(pdwSpeakerConfig: COpaquePointer?): Int
    fun SetSpeakerConfig(dwSpeakerConfig: UInt): Int
    fun Initialize(pcGuidDevice: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x279afa83u, 0x4981u, 0x11ceu, 0xa5210020af0be560uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x279afa83u, 0x4981u, 0x11ceu, 0xa5210020af0be560uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDirectSoundImpl).CreateSoundBuffer(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSoundImpl).GetCaps(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDirectSoundImpl).DuplicateSoundBuffer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDirectSoundImpl).SetCooperativeLevel(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDirectSoundImpl).Compact() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSoundImpl).GetSpeakerConfig(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDirectSoundImpl).SetSpeakerConfig(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSoundImpl).Initialize(a0) } },
            ))
        }
    }
}

private fun abiIDirectSound3DBuffer_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectSound3DBuffer_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDirectSound3DBuffer_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectSound3DBuffer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectSound3DBuffer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectSound3DBuffer_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectSound3DBuffer_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectSound3DBuffer_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectSound3DBuffer_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectSound3DBuffer_12(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDirectSound3DBuffer_13(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt())

private fun abiIDirectSound3DBuffer_14(self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: UInt): Int = method(self, 14).toCPointer<CFunction<(Long, Float, Float, Float, Int) -> Int>>()!!(address(self), a0, a1, a2, a3.toInt())

private fun abiIDirectSound3DBuffer_15(self: COpaquePointer?, a0: Int, a1: UInt): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiIDirectSound3DBuffer_16(self: COpaquePointer?, a0: Float, a1: UInt): Int = method(self, 16).toCPointer<CFunction<(Long, Float, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiIDirectSound3DBuffer_17(self: COpaquePointer?, a0: Float, a1: UInt): Int = method(self, 17).toCPointer<CFunction<(Long, Float, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiIDirectSound3DBuffer_18(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIDirectSound3DBuffer_19(self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: UInt): Int = method(self, 19).toCPointer<CFunction<(Long, Float, Float, Float, Int) -> Int>>()!!(address(self), a0, a1, a2, a3.toInt())

private fun abiIDirectSound3DBuffer_20(self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: UInt): Int = method(self, 20).toCPointer<CFunction<(Long, Float, Float, Float, Int) -> Int>>()!!(address(self), a0, a1, a2, a3.toInt())

open class IDirectSound3DBuffer(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetAllParameters(pDs3dBuffer: CPointer<*>?): Int = checkHresult(abiIDirectSound3DBuffer_3(ptr, pDs3dBuffer))
    fun GetAllParameters(pDs3dBuffer: CValuesRef<*>?): Int = memScoped { GetAllParameters(pDs3dBuffer?.getPointer(this)) }
    fun GetConeAngles(pdwInsideConeAngle: CPointer<*>?, pdwOutsideConeAngle: CPointer<*>?): Int = checkHresult(abiIDirectSound3DBuffer_4(ptr, pdwInsideConeAngle, pdwOutsideConeAngle))
    fun GetConeAngles(pdwInsideConeAngle: CValuesRef<*>?, pdwOutsideConeAngle: CValuesRef<*>?): Int = memScoped { GetConeAngles(pdwInsideConeAngle?.getPointer(this), pdwOutsideConeAngle?.getPointer(this)) }
    fun GetConeOrientation(pvOrientation: CPointer<*>?): Int = checkHresult(abiIDirectSound3DBuffer_5(ptr, pvOrientation))
    fun GetConeOrientation(pvOrientation: CValuesRef<*>?): Int = memScoped { GetConeOrientation(pvOrientation?.getPointer(this)) }
    fun GetConeOutsideVolume(plConeOutsideVolume: CPointer<*>?): Int = checkHresult(abiIDirectSound3DBuffer_6(ptr, plConeOutsideVolume))
    fun GetConeOutsideVolume(plConeOutsideVolume: CValuesRef<*>?): Int = memScoped { GetConeOutsideVolume(plConeOutsideVolume?.getPointer(this)) }
    fun GetMaxDistance(pflMaxDistance: CPointer<*>?): Int = checkHresult(abiIDirectSound3DBuffer_7(ptr, pflMaxDistance))
    fun GetMaxDistance(pflMaxDistance: CValuesRef<*>?): Int = memScoped { GetMaxDistance(pflMaxDistance?.getPointer(this)) }
    fun GetMinDistance(pflMinDistance: CPointer<*>?): Int = checkHresult(abiIDirectSound3DBuffer_8(ptr, pflMinDistance))
    fun GetMinDistance(pflMinDistance: CValuesRef<*>?): Int = memScoped { GetMinDistance(pflMinDistance?.getPointer(this)) }
    fun GetMode(pdwMode: CPointer<*>?): Int = checkHresult(abiIDirectSound3DBuffer_9(ptr, pdwMode))
    fun GetMode(pdwMode: CValuesRef<*>?): Int = memScoped { GetMode(pdwMode?.getPointer(this)) }
    fun GetPosition(pvPosition: CPointer<*>?): Int = checkHresult(abiIDirectSound3DBuffer_10(ptr, pvPosition))
    fun GetPosition(pvPosition: CValuesRef<*>?): Int = memScoped { GetPosition(pvPosition?.getPointer(this)) }
    fun GetVelocity(pvVelocity: CPointer<*>?): Int = checkHresult(abiIDirectSound3DBuffer_11(ptr, pvVelocity))
    fun GetVelocity(pvVelocity: CValuesRef<*>?): Int = memScoped { GetVelocity(pvVelocity?.getPointer(this)) }
    fun SetAllParameters(pcDs3dBuffer: CPointer<*>?, dwApply: UInt): Int = checkHresult(abiIDirectSound3DBuffer_12(ptr, pcDs3dBuffer, dwApply))
    fun SetAllParameters(pcDs3dBuffer: CValuesRef<*>?, dwApply: UInt): Int = memScoped { SetAllParameters(pcDs3dBuffer?.getPointer(this), dwApply) }
    fun SetConeAngles(dwInsideConeAngle: UInt, dwOutsideConeAngle: UInt, dwApply: UInt): Int = checkHresult(abiIDirectSound3DBuffer_13(ptr, dwInsideConeAngle, dwOutsideConeAngle, dwApply))
    fun SetConeOrientation(x: Float, y: Float, z: Float, dwApply: UInt): Int = checkHresult(abiIDirectSound3DBuffer_14(ptr, x, y, z, dwApply))
    fun SetConeOutsideVolume(lConeOutsideVolume: Int, dwApply: UInt): Int = checkHresult(abiIDirectSound3DBuffer_15(ptr, lConeOutsideVolume, dwApply))
    fun SetMaxDistance(flMaxDistance: Float, dwApply: UInt): Int = checkHresult(abiIDirectSound3DBuffer_16(ptr, flMaxDistance, dwApply))
    fun SetMinDistance(flMinDistance: Float, dwApply: UInt): Int = checkHresult(abiIDirectSound3DBuffer_17(ptr, flMinDistance, dwApply))
    fun SetMode(dwMode: UInt, dwApply: UInt): Int = checkHresult(abiIDirectSound3DBuffer_18(ptr, dwMode, dwApply))
    fun SetPosition(x: Float, y: Float, z: Float, dwApply: UInt): Int = checkHresult(abiIDirectSound3DBuffer_19(ptr, x, y, z, dwApply))
    fun SetVelocity(x: Float, y: Float, z: Float, dwApply: UInt): Int = checkHresult(abiIDirectSound3DBuffer_20(ptr, x, y, z, dwApply))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x279afa86u, 0x4981u, 0x11ceu, 0xa5210020af0be560uL)
    }
}

interface IDirectSound3DBufferImpl {
    fun GetAllParameters(pDs3dBuffer: COpaquePointer?): Int
    fun GetConeAngles(pdwInsideConeAngle: COpaquePointer?, pdwOutsideConeAngle: COpaquePointer?): Int
    fun GetConeOrientation(pvOrientation: COpaquePointer?): Int
    fun GetConeOutsideVolume(plConeOutsideVolume: COpaquePointer?): Int
    fun GetMaxDistance(pflMaxDistance: COpaquePointer?): Int
    fun GetMinDistance(pflMinDistance: COpaquePointer?): Int
    fun GetMode(pdwMode: COpaquePointer?): Int
    fun GetPosition(pvPosition: COpaquePointer?): Int
    fun GetVelocity(pvVelocity: COpaquePointer?): Int
    fun SetAllParameters(pcDs3dBuffer: COpaquePointer?, dwApply: UInt): Int
    fun SetConeAngles(dwInsideConeAngle: UInt, dwOutsideConeAngle: UInt, dwApply: UInt): Int
    fun SetConeOrientation(x: Float, y: Float, z: Float, dwApply: UInt): Int
    fun SetConeOutsideVolume(lConeOutsideVolume: Int, dwApply: UInt): Int
    fun SetMaxDistance(flMaxDistance: Float, dwApply: UInt): Int
    fun SetMinDistance(flMinDistance: Float, dwApply: UInt): Int
    fun SetMode(dwMode: UInt, dwApply: UInt): Int
    fun SetPosition(x: Float, y: Float, z: Float, dwApply: UInt): Int
    fun SetVelocity(x: Float, y: Float, z: Float, dwApply: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x279afa86u, 0x4981u, 0x11ceu, 0xa5210020af0be560uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x279afa86u, 0x4981u, 0x11ceu, 0xa5210020af0be560uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSound3DBufferImpl).GetAllParameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDirectSound3DBufferImpl).GetConeAngles(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSound3DBufferImpl).GetConeOrientation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSound3DBufferImpl).GetConeOutsideVolume(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSound3DBufferImpl).GetMaxDistance(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSound3DBufferImpl).GetMinDistance(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSound3DBufferImpl).GetMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSound3DBufferImpl).GetPosition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSound3DBufferImpl).GetVelocity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDirectSound3DBufferImpl).SetAllParameters(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt -> implemented(self) { (it as IDirectSound3DBufferImpl).SetConeAngles(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: UInt -> implemented(self) { (it as IDirectSound3DBufferImpl).SetConeOrientation(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt -> implemented(self) { (it as IDirectSound3DBufferImpl).SetConeOutsideVolume(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: UInt -> implemented(self) { (it as IDirectSound3DBufferImpl).SetMaxDistance(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: UInt -> implemented(self) { (it as IDirectSound3DBufferImpl).SetMinDistance(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IDirectSound3DBufferImpl).SetMode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: UInt -> implemented(self) { (it as IDirectSound3DBufferImpl).SetPosition(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: UInt -> implemented(self) { (it as IDirectSound3DBufferImpl).SetVelocity(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIDirectSound3DListener_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectSound3DListener_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectSound3DListener_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectSound3DListener_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDirectSound3DListener_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectSound3DListener_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectSound3DListener_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectSound3DListener_10(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDirectSound3DListener_11(self: COpaquePointer?, a0: Float, a1: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Float, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiIDirectSound3DListener_12(self: COpaquePointer?, a0: Float, a1: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Float, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiIDirectSound3DListener_13(self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Float, a4: Float, a5: Float, a6: UInt): Int = method(self, 13).toCPointer<CFunction<(Long, Float, Float, Float, Float, Float, Float, Int) -> Int>>()!!(address(self), a0, a1, a2, a3, a4, a5, a6.toInt())

private fun abiIDirectSound3DListener_14(self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: UInt): Int = method(self, 14).toCPointer<CFunction<(Long, Float, Float, Float, Int) -> Int>>()!!(address(self), a0, a1, a2, a3.toInt())

private fun abiIDirectSound3DListener_15(self: COpaquePointer?, a0: Float, a1: UInt): Int = method(self, 15).toCPointer<CFunction<(Long, Float, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiIDirectSound3DListener_16(self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: UInt): Int = method(self, 16).toCPointer<CFunction<(Long, Float, Float, Float, Int) -> Int>>()!!(address(self), a0, a1, a2, a3.toInt())

private fun abiIDirectSound3DListener_17(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDirectSound3DListener(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetAllParameters(pListener: CPointer<*>?): Int = checkHresult(abiIDirectSound3DListener_3(ptr, pListener))
    fun GetAllParameters(pListener: CValuesRef<*>?): Int = memScoped { GetAllParameters(pListener?.getPointer(this)) }
    fun GetDistanceFactor(pflDistanceFactor: CPointer<*>?): Int = checkHresult(abiIDirectSound3DListener_4(ptr, pflDistanceFactor))
    fun GetDistanceFactor(pflDistanceFactor: CValuesRef<*>?): Int = memScoped { GetDistanceFactor(pflDistanceFactor?.getPointer(this)) }
    fun GetDopplerFactor(pflDopplerFactor: CPointer<*>?): Int = checkHresult(abiIDirectSound3DListener_5(ptr, pflDopplerFactor))
    fun GetDopplerFactor(pflDopplerFactor: CValuesRef<*>?): Int = memScoped { GetDopplerFactor(pflDopplerFactor?.getPointer(this)) }
    fun GetOrientation(pvOrientFront: CPointer<*>?, pvOrientTop: CPointer<*>?): Int = checkHresult(abiIDirectSound3DListener_6(ptr, pvOrientFront, pvOrientTop))
    fun GetOrientation(pvOrientFront: CValuesRef<*>?, pvOrientTop: CValuesRef<*>?): Int = memScoped { GetOrientation(pvOrientFront?.getPointer(this), pvOrientTop?.getPointer(this)) }
    fun GetPosition(pvPosition: CPointer<*>?): Int = checkHresult(abiIDirectSound3DListener_7(ptr, pvPosition))
    fun GetPosition(pvPosition: CValuesRef<*>?): Int = memScoped { GetPosition(pvPosition?.getPointer(this)) }
    fun GetRolloffFactor(pflRolloffFactor: CPointer<*>?): Int = checkHresult(abiIDirectSound3DListener_8(ptr, pflRolloffFactor))
    fun GetRolloffFactor(pflRolloffFactor: CValuesRef<*>?): Int = memScoped { GetRolloffFactor(pflRolloffFactor?.getPointer(this)) }
    fun GetVelocity(pvVelocity: CPointer<*>?): Int = checkHresult(abiIDirectSound3DListener_9(ptr, pvVelocity))
    fun GetVelocity(pvVelocity: CValuesRef<*>?): Int = memScoped { GetVelocity(pvVelocity?.getPointer(this)) }
    fun SetAllParameters(pcListener: CPointer<*>?, dwApply: UInt): Int = checkHresult(abiIDirectSound3DListener_10(ptr, pcListener, dwApply))
    fun SetAllParameters(pcListener: CValuesRef<*>?, dwApply: UInt): Int = memScoped { SetAllParameters(pcListener?.getPointer(this), dwApply) }
    fun SetDistanceFactor(flDistanceFactor: Float, dwApply: UInt): Int = checkHresult(abiIDirectSound3DListener_11(ptr, flDistanceFactor, dwApply))
    fun SetDopplerFactor(flDopplerFactor: Float, dwApply: UInt): Int = checkHresult(abiIDirectSound3DListener_12(ptr, flDopplerFactor, dwApply))
    fun SetOrientation(xFront: Float, yFront: Float, zFront: Float, xTop: Float, yTop: Float, zTop: Float, dwApply: UInt): Int = checkHresult(abiIDirectSound3DListener_13(ptr, xFront, yFront, zFront, xTop, yTop, zTop, dwApply))
    fun SetPosition(x: Float, y: Float, z: Float, dwApply: UInt): Int = checkHresult(abiIDirectSound3DListener_14(ptr, x, y, z, dwApply))
    fun SetRolloffFactor(flRolloffFactor: Float, dwApply: UInt): Int = checkHresult(abiIDirectSound3DListener_15(ptr, flRolloffFactor, dwApply))
    fun SetVelocity(x: Float, y: Float, z: Float, dwApply: UInt): Int = checkHresult(abiIDirectSound3DListener_16(ptr, x, y, z, dwApply))
    fun CommitDeferredSettings(): Int = checkHresult(abiIDirectSound3DListener_17(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x279afa84u, 0x4981u, 0x11ceu, 0xa5210020af0be560uL)
    }
}

interface IDirectSound3DListenerImpl {
    fun GetAllParameters(pListener: COpaquePointer?): Int
    fun GetDistanceFactor(pflDistanceFactor: COpaquePointer?): Int
    fun GetDopplerFactor(pflDopplerFactor: COpaquePointer?): Int
    fun GetOrientation(pvOrientFront: COpaquePointer?, pvOrientTop: COpaquePointer?): Int
    fun GetPosition(pvPosition: COpaquePointer?): Int
    fun GetRolloffFactor(pflRolloffFactor: COpaquePointer?): Int
    fun GetVelocity(pvVelocity: COpaquePointer?): Int
    fun SetAllParameters(pcListener: COpaquePointer?, dwApply: UInt): Int
    fun SetDistanceFactor(flDistanceFactor: Float, dwApply: UInt): Int
    fun SetDopplerFactor(flDopplerFactor: Float, dwApply: UInt): Int
    fun SetOrientation(xFront: Float, yFront: Float, zFront: Float, xTop: Float, yTop: Float, zTop: Float, dwApply: UInt): Int
    fun SetPosition(x: Float, y: Float, z: Float, dwApply: UInt): Int
    fun SetRolloffFactor(flRolloffFactor: Float, dwApply: UInt): Int
    fun SetVelocity(x: Float, y: Float, z: Float, dwApply: UInt): Int
    fun CommitDeferredSettings(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x279afa84u, 0x4981u, 0x11ceu, 0xa5210020af0be560uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x279afa84u, 0x4981u, 0x11ceu, 0xa5210020af0be560uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSound3DListenerImpl).GetAllParameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSound3DListenerImpl).GetDistanceFactor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSound3DListenerImpl).GetDopplerFactor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDirectSound3DListenerImpl).GetOrientation(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSound3DListenerImpl).GetPosition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSound3DListenerImpl).GetRolloffFactor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSound3DListenerImpl).GetVelocity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDirectSound3DListenerImpl).SetAllParameters(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: UInt -> implemented(self) { (it as IDirectSound3DListenerImpl).SetDistanceFactor(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: UInt -> implemented(self) { (it as IDirectSound3DListenerImpl).SetDopplerFactor(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Float, a4: Float, a5: Float, a6: UInt -> implemented(self) { (it as IDirectSound3DListenerImpl).SetOrientation(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: UInt -> implemented(self) { (it as IDirectSound3DListenerImpl).SetPosition(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: UInt -> implemented(self) { (it as IDirectSound3DListenerImpl).SetRolloffFactor(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: UInt -> implemented(self) { (it as IDirectSound3DListenerImpl).SetVelocity(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDirectSound3DListenerImpl).CommitDeferredSettings() } },
            ))
        }
    }
}

private fun abiIDirectSound8_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDirectSound8(ptr: COpaquePointer) : IDirectSound(ptr) {
    fun VerifyCertification(pdwCertified: CPointer<*>?): Int = checkHresult(abiIDirectSound8_11(ptr, pdwCertified))
    fun VerifyCertification(pdwCertified: CValuesRef<*>?): Int = memScoped { VerifyCertification(pdwCertified?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc50a7e93u, 0xf395u, 0x4834u, 0x9ef67fa99de50966uL)
    }
}

interface IDirectSound8Impl : IDirectSoundImpl {
    fun VerifyCertification(pdwCertified: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc50a7e93u, 0xf395u, 0x4834u, 0x9ef67fa99de50966uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc50a7e93u, 0xf395u, 0x4834u, 0x9ef67fa99de50966uL), guidOf(0x279afa83u, 0x4981u, 0x11ceu, 0xa5210020af0be560uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDirectSound8Impl).CreateSoundBuffer(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSound8Impl).GetCaps(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDirectSound8Impl).DuplicateSoundBuffer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDirectSound8Impl).SetCooperativeLevel(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDirectSound8Impl).Compact() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSound8Impl).GetSpeakerConfig(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDirectSound8Impl).SetSpeakerConfig(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSound8Impl).Initialize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSound8Impl).VerifyCertification(a0) } },
            ))
        }
    }
}

private fun abiIDirectSoundBuffer_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectSoundBuffer_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDirectSoundBuffer_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIDirectSoundBuffer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectSoundBuffer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectSoundBuffer_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectSoundBuffer_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectSoundBuffer_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDirectSoundBuffer_11(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3), address(a4), address(a5), a6.toInt())

private fun abiIDirectSoundBuffer_12(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt())

private fun abiIDirectSoundBuffer_13(self: COpaquePointer?, a0: UInt): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDirectSoundBuffer_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectSoundBuffer_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDirectSoundBuffer_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDirectSoundBuffer_17(self: COpaquePointer?, a0: UInt): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDirectSoundBuffer_18(self: COpaquePointer?): Int = method(self, 18).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDirectSoundBuffer_19(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt())

private fun abiIDirectSoundBuffer_20(self: COpaquePointer?): Int = method(self, 20).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDirectSoundBuffer(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCaps(pDSBufferCaps: CPointer<*>?): Int = checkHresult(abiIDirectSoundBuffer_3(ptr, pDSBufferCaps))
    fun GetCaps(pDSBufferCaps: CValuesRef<*>?): Int = memScoped { GetCaps(pDSBufferCaps?.getPointer(this)) }
    fun GetCurrentPosition(pdwCurrentPlayCursor: CPointer<*>?, pdwCurrentWriteCursor: CPointer<*>?): Int = checkHresult(abiIDirectSoundBuffer_4(ptr, pdwCurrentPlayCursor, pdwCurrentWriteCursor))
    fun GetCurrentPosition(pdwCurrentPlayCursor: CValuesRef<*>?, pdwCurrentWriteCursor: CValuesRef<*>?): Int = memScoped { GetCurrentPosition(pdwCurrentPlayCursor?.getPointer(this), pdwCurrentWriteCursor?.getPointer(this)) }
    fun GetFormat(pwfxFormat: CPointer<*>?, dwSizeAllocated: UInt, pdwSizeWritten: CPointer<*>?): Int = checkHresult(abiIDirectSoundBuffer_5(ptr, pwfxFormat, dwSizeAllocated, pdwSizeWritten))
    fun GetFormat(pwfxFormat: CValuesRef<*>?, dwSizeAllocated: UInt, pdwSizeWritten: CValuesRef<*>?): Int = memScoped { GetFormat(pwfxFormat?.getPointer(this), dwSizeAllocated, pdwSizeWritten?.getPointer(this)) }
    fun GetVolume(plVolume: CPointer<*>?): Int = checkHresult(abiIDirectSoundBuffer_6(ptr, plVolume))
    fun GetVolume(plVolume: CValuesRef<*>?): Int = memScoped { GetVolume(plVolume?.getPointer(this)) }
    fun GetPan(plPan: CPointer<*>?): Int = checkHresult(abiIDirectSoundBuffer_7(ptr, plPan))
    fun GetPan(plPan: CValuesRef<*>?): Int = memScoped { GetPan(plPan?.getPointer(this)) }
    fun GetFrequency(pdwFrequency: CPointer<*>?): Int = checkHresult(abiIDirectSoundBuffer_8(ptr, pdwFrequency))
    fun GetFrequency(pdwFrequency: CValuesRef<*>?): Int = memScoped { GetFrequency(pdwFrequency?.getPointer(this)) }
    fun GetStatus(pdwStatus: CPointer<*>?): Int = checkHresult(abiIDirectSoundBuffer_9(ptr, pdwStatus))
    fun GetStatus(pdwStatus: CValuesRef<*>?): Int = memScoped { GetStatus(pdwStatus?.getPointer(this)) }
    fun Initialize(pDirectSound: CPointer<*>?, pcDSBufferDesc: CPointer<*>?): Int = checkHresult(abiIDirectSoundBuffer_10(ptr, pDirectSound, pcDSBufferDesc))
    fun Initialize(pDirectSound: CValuesRef<*>?, pcDSBufferDesc: CValuesRef<*>?): Int = memScoped { Initialize(pDirectSound?.getPointer(this), pcDSBufferDesc?.getPointer(this)) }
    fun Lock(dwOffset: UInt, dwBytes: UInt, ppvAudioPtr1: CPointer<*>?, pdwAudioBytes1: CPointer<*>?, ppvAudioPtr2: CPointer<*>?, pdwAudioBytes2: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiIDirectSoundBuffer_11(ptr, dwOffset, dwBytes, ppvAudioPtr1, pdwAudioBytes1, ppvAudioPtr2, pdwAudioBytes2, dwFlags))
    fun Lock(dwOffset: UInt, dwBytes: UInt, ppvAudioPtr1: CValuesRef<*>?, pdwAudioBytes1: CValuesRef<*>?, ppvAudioPtr2: CValuesRef<*>?, pdwAudioBytes2: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { Lock(dwOffset, dwBytes, ppvAudioPtr1?.getPointer(this), pdwAudioBytes1?.getPointer(this), ppvAudioPtr2?.getPointer(this), pdwAudioBytes2?.getPointer(this), dwFlags) }
    fun Play(dwReserved1: UInt, dwPriority: UInt, dwFlags: UInt): Int = checkHresult(abiIDirectSoundBuffer_12(ptr, dwReserved1, dwPriority, dwFlags))
    fun SetCurrentPosition(dwNewPosition: UInt): Int = checkHresult(abiIDirectSoundBuffer_13(ptr, dwNewPosition))
    fun SetFormat(pcfxFormat: CPointer<*>?): Int = checkHresult(abiIDirectSoundBuffer_14(ptr, pcfxFormat))
    fun SetFormat(pcfxFormat: CValuesRef<*>?): Int = memScoped { SetFormat(pcfxFormat?.getPointer(this)) }
    fun SetVolume(lVolume: Int): Int = checkHresult(abiIDirectSoundBuffer_15(ptr, lVolume))
    fun SetPan(lPan: Int): Int = checkHresult(abiIDirectSoundBuffer_16(ptr, lPan))
    fun SetFrequency(dwFrequency: UInt): Int = checkHresult(abiIDirectSoundBuffer_17(ptr, dwFrequency))
    fun Stop(): Int = checkHresult(abiIDirectSoundBuffer_18(ptr))
    fun Unlock(pvAudioPtr1: CPointer<*>?, dwAudioBytes1: UInt, pvAudioPtr2: CPointer<*>?, dwAudioBytes2: UInt): Int = checkHresult(abiIDirectSoundBuffer_19(ptr, pvAudioPtr1, dwAudioBytes1, pvAudioPtr2, dwAudioBytes2))
    fun Unlock(pvAudioPtr1: CValuesRef<*>?, dwAudioBytes1: UInt, pvAudioPtr2: CValuesRef<*>?, dwAudioBytes2: UInt): Int = memScoped { Unlock(pvAudioPtr1?.getPointer(this), dwAudioBytes1, pvAudioPtr2?.getPointer(this), dwAudioBytes2) }
    fun Restore(): Int = checkHresult(abiIDirectSoundBuffer_20(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x279afa85u, 0x4981u, 0x11ceu, 0xa5210020af0be560uL)
    }
}

interface IDirectSoundBufferImpl {
    fun GetCaps(pDSBufferCaps: COpaquePointer?): Int
    fun GetCurrentPosition(pdwCurrentPlayCursor: COpaquePointer?, pdwCurrentWriteCursor: COpaquePointer?): Int
    fun GetFormat(pwfxFormat: COpaquePointer?, dwSizeAllocated: UInt, pdwSizeWritten: COpaquePointer?): Int
    fun GetVolume(plVolume: COpaquePointer?): Int
    fun GetPan(plPan: COpaquePointer?): Int
    fun GetFrequency(pdwFrequency: COpaquePointer?): Int
    fun GetStatus(pdwStatus: COpaquePointer?): Int
    fun Initialize(pDirectSound: COpaquePointer?, pcDSBufferDesc: COpaquePointer?): Int
    fun Lock(dwOffset: UInt, dwBytes: UInt, ppvAudioPtr1: COpaquePointer?, pdwAudioBytes1: COpaquePointer?, ppvAudioPtr2: COpaquePointer?, pdwAudioBytes2: COpaquePointer?, dwFlags: UInt): Int
    fun Play(dwReserved1: UInt, dwPriority: UInt, dwFlags: UInt): Int
    fun SetCurrentPosition(dwNewPosition: UInt): Int
    fun SetFormat(pcfxFormat: COpaquePointer?): Int
    fun SetVolume(lVolume: Int): Int
    fun SetPan(lPan: Int): Int
    fun SetFrequency(dwFrequency: UInt): Int
    fun Stop(): Int
    fun Unlock(pvAudioPtr1: COpaquePointer?, dwAudioBytes1: UInt, pvAudioPtr2: COpaquePointer?, dwAudioBytes2: UInt): Int
    fun Restore(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x279afa85u, 0x4981u, 0x11ceu, 0xa5210020af0be560uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x279afa85u, 0x4981u, 0x11ceu, 0xa5210020af0be560uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSoundBufferImpl).GetCaps(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDirectSoundBufferImpl).GetCurrentPosition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDirectSoundBufferImpl).GetFormat(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSoundBufferImpl).GetVolume(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSoundBufferImpl).GetPan(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSoundBufferImpl).GetFrequency(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSoundBufferImpl).GetStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDirectSoundBufferImpl).Initialize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: UInt -> implemented(self) { (it as IDirectSoundBufferImpl).Lock(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt -> implemented(self) { (it as IDirectSoundBufferImpl).Play(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDirectSoundBufferImpl).SetCurrentPosition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSoundBufferImpl).SetFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDirectSoundBufferImpl).SetVolume(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDirectSoundBufferImpl).SetPan(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDirectSoundBufferImpl).SetFrequency(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDirectSoundBufferImpl).Stop() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IDirectSoundBufferImpl).Unlock(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDirectSoundBufferImpl).Restore() } },
            ))
        }
    }
}

private fun abiIDirectSoundBuffer8_21(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIDirectSoundBuffer8_22(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIDirectSoundBuffer8_23(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

open class IDirectSoundBuffer8(ptr: COpaquePointer) : IDirectSoundBuffer(ptr) {
    fun SetFX(dwEffectsCount: UInt, pDSFXDesc: CPointer<*>?, pdwResultCodes: CPointer<*>?): Int = checkHresult(abiIDirectSoundBuffer8_21(ptr, dwEffectsCount, pDSFXDesc, pdwResultCodes))
    fun SetFX(dwEffectsCount: UInt, pDSFXDesc: CValuesRef<*>?, pdwResultCodes: CValuesRef<*>?): Int = memScoped { SetFX(dwEffectsCount, pDSFXDesc?.getPointer(this), pdwResultCodes?.getPointer(this)) }
    fun AcquireResources(dwFlags: UInt, dwEffectsCount: UInt, pdwResultCodes: CPointer<*>?): Int = checkHresult(abiIDirectSoundBuffer8_22(ptr, dwFlags, dwEffectsCount, pdwResultCodes))
    fun AcquireResources(dwFlags: UInt, dwEffectsCount: UInt, pdwResultCodes: CValuesRef<*>?): Int = memScoped { AcquireResources(dwFlags, dwEffectsCount, pdwResultCodes?.getPointer(this)) }
    fun GetObjectInPath(rguidObject: CPointer<*>?, dwIndex: UInt, rguidInterface: CPointer<*>?, ppObject: CPointer<*>?): Int = checkHresult(abiIDirectSoundBuffer8_23(ptr, rguidObject, dwIndex, rguidInterface, ppObject))
    fun GetObjectInPath(rguidObject: CValuesRef<*>?, dwIndex: UInt, rguidInterface: CValuesRef<*>?, ppObject: CValuesRef<*>?): Int = memScoped { GetObjectInPath(rguidObject?.getPointer(this), dwIndex, rguidInterface?.getPointer(this), ppObject?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6825a449u, 0x7524u, 0x4d82u, 0x920f50e36ab3ab1euL)
    }
}

interface IDirectSoundBuffer8Impl : IDirectSoundBufferImpl {
    fun SetFX(dwEffectsCount: UInt, pDSFXDesc: COpaquePointer?, pdwResultCodes: COpaquePointer?): Int
    fun AcquireResources(dwFlags: UInt, dwEffectsCount: UInt, pdwResultCodes: COpaquePointer?): Int
    fun GetObjectInPath(rguidObject: COpaquePointer?, dwIndex: UInt, rguidInterface: COpaquePointer?, ppObject: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6825a449u, 0x7524u, 0x4d82u, 0x920f50e36ab3ab1euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6825a449u, 0x7524u, 0x4d82u, 0x920f50e36ab3ab1euL), guidOf(0x279afa85u, 0x4981u, 0x11ceu, 0xa5210020af0be560uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSoundBuffer8Impl).GetCaps(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDirectSoundBuffer8Impl).GetCurrentPosition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDirectSoundBuffer8Impl).GetFormat(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSoundBuffer8Impl).GetVolume(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSoundBuffer8Impl).GetPan(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSoundBuffer8Impl).GetFrequency(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSoundBuffer8Impl).GetStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDirectSoundBuffer8Impl).Initialize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: UInt -> implemented(self) { (it as IDirectSoundBuffer8Impl).Lock(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt -> implemented(self) { (it as IDirectSoundBuffer8Impl).Play(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDirectSoundBuffer8Impl).SetCurrentPosition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSoundBuffer8Impl).SetFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDirectSoundBuffer8Impl).SetVolume(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDirectSoundBuffer8Impl).SetPan(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDirectSoundBuffer8Impl).SetFrequency(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDirectSoundBuffer8Impl).Stop() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IDirectSoundBuffer8Impl).Unlock(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDirectSoundBuffer8Impl).Restore() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDirectSoundBuffer8Impl).SetFX(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDirectSoundBuffer8Impl).AcquireResources(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDirectSoundBuffer8Impl).GetObjectInPath(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIDirectSoundCapture_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDirectSoundCapture_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectSoundCapture_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDirectSoundCapture(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateCaptureBuffer(pcDSCBufferDesc: CPointer<*>?, ppDSCBuffer: CPointer<*>?, pUnkOuter: CPointer<*>?): Int = checkHresult(abiIDirectSoundCapture_3(ptr, pcDSCBufferDesc, ppDSCBuffer, pUnkOuter))
    fun CreateCaptureBuffer(pcDSCBufferDesc: CValuesRef<*>?, ppDSCBuffer: CValuesRef<*>?, pUnkOuter: CValuesRef<*>?): Int = memScoped { CreateCaptureBuffer(pcDSCBufferDesc?.getPointer(this), ppDSCBuffer?.getPointer(this), pUnkOuter?.getPointer(this)) }
    fun GetCaps(pDSCCaps: CPointer<*>?): Int = checkHresult(abiIDirectSoundCapture_4(ptr, pDSCCaps))
    fun GetCaps(pDSCCaps: CValuesRef<*>?): Int = memScoped { GetCaps(pDSCCaps?.getPointer(this)) }
    fun Initialize(pcGuidDevice: CPointer<*>?): Int = checkHresult(abiIDirectSoundCapture_5(ptr, pcGuidDevice))
    fun Initialize(pcGuidDevice: CValuesRef<*>?): Int = memScoped { Initialize(pcGuidDevice?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb0210781u, 0x89cdu, 0x11d0u, 0xaf0800a0c925cd16uL)
    }
}

interface IDirectSoundCaptureImpl {
    fun CreateCaptureBuffer(pcDSCBufferDesc: COpaquePointer?, ppDSCBuffer: COpaquePointer?, pUnkOuter: COpaquePointer?): Int
    fun GetCaps(pDSCCaps: COpaquePointer?): Int
    fun Initialize(pcGuidDevice: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb0210781u, 0x89cdu, 0x11d0u, 0xaf0800a0c925cd16uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb0210781u, 0x89cdu, 0x11d0u, 0xaf0800a0c925cd16uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDirectSoundCaptureImpl).CreateCaptureBuffer(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSoundCaptureImpl).GetCaps(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSoundCaptureImpl).Initialize(a0) } },
            ))
        }
    }
}

private fun abiIDirectSoundCaptureBuffer_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectSoundCaptureBuffer_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDirectSoundCaptureBuffer_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIDirectSoundCaptureBuffer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectSoundCaptureBuffer_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDirectSoundCaptureBuffer_8(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3), address(a4), address(a5), a6.toInt())

private fun abiIDirectSoundCaptureBuffer_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDirectSoundCaptureBuffer_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDirectSoundCaptureBuffer_11(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt())

open class IDirectSoundCaptureBuffer(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCaps(pDSCBCaps: CPointer<*>?): Int = checkHresult(abiIDirectSoundCaptureBuffer_3(ptr, pDSCBCaps))
    fun GetCaps(pDSCBCaps: CValuesRef<*>?): Int = memScoped { GetCaps(pDSCBCaps?.getPointer(this)) }
    fun GetCurrentPosition(pdwCapturePosition: CPointer<*>?, pdwReadPosition: CPointer<*>?): Int = checkHresult(abiIDirectSoundCaptureBuffer_4(ptr, pdwCapturePosition, pdwReadPosition))
    fun GetCurrentPosition(pdwCapturePosition: CValuesRef<*>?, pdwReadPosition: CValuesRef<*>?): Int = memScoped { GetCurrentPosition(pdwCapturePosition?.getPointer(this), pdwReadPosition?.getPointer(this)) }
    fun GetFormat(pwfxFormat: CPointer<*>?, dwSizeAllocated: UInt, pdwSizeWritten: CPointer<*>?): Int = checkHresult(abiIDirectSoundCaptureBuffer_5(ptr, pwfxFormat, dwSizeAllocated, pdwSizeWritten))
    fun GetFormat(pwfxFormat: CValuesRef<*>?, dwSizeAllocated: UInt, pdwSizeWritten: CValuesRef<*>?): Int = memScoped { GetFormat(pwfxFormat?.getPointer(this), dwSizeAllocated, pdwSizeWritten?.getPointer(this)) }
    fun GetStatus(pdwStatus: CPointer<*>?): Int = checkHresult(abiIDirectSoundCaptureBuffer_6(ptr, pdwStatus))
    fun GetStatus(pdwStatus: CValuesRef<*>?): Int = memScoped { GetStatus(pdwStatus?.getPointer(this)) }
    fun Initialize(pDirectSoundCapture: CPointer<*>?, pcDSCBufferDesc: CPointer<*>?): Int = checkHresult(abiIDirectSoundCaptureBuffer_7(ptr, pDirectSoundCapture, pcDSCBufferDesc))
    fun Initialize(pDirectSoundCapture: CValuesRef<*>?, pcDSCBufferDesc: CValuesRef<*>?): Int = memScoped { Initialize(pDirectSoundCapture?.getPointer(this), pcDSCBufferDesc?.getPointer(this)) }
    fun Lock(dwOffset: UInt, dwBytes: UInt, ppvAudioPtr1: CPointer<*>?, pdwAudioBytes1: CPointer<*>?, ppvAudioPtr2: CPointer<*>?, pdwAudioBytes2: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiIDirectSoundCaptureBuffer_8(ptr, dwOffset, dwBytes, ppvAudioPtr1, pdwAudioBytes1, ppvAudioPtr2, pdwAudioBytes2, dwFlags))
    fun Lock(dwOffset: UInt, dwBytes: UInt, ppvAudioPtr1: CValuesRef<*>?, pdwAudioBytes1: CValuesRef<*>?, ppvAudioPtr2: CValuesRef<*>?, pdwAudioBytes2: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { Lock(dwOffset, dwBytes, ppvAudioPtr1?.getPointer(this), pdwAudioBytes1?.getPointer(this), ppvAudioPtr2?.getPointer(this), pdwAudioBytes2?.getPointer(this), dwFlags) }
    fun Start(dwFlags: UInt): Int = checkHresult(abiIDirectSoundCaptureBuffer_9(ptr, dwFlags))
    fun Stop(): Int = checkHresult(abiIDirectSoundCaptureBuffer_10(ptr))
    fun Unlock(pvAudioPtr1: CPointer<*>?, dwAudioBytes1: UInt, pvAudioPtr2: CPointer<*>?, dwAudioBytes2: UInt): Int = checkHresult(abiIDirectSoundCaptureBuffer_11(ptr, pvAudioPtr1, dwAudioBytes1, pvAudioPtr2, dwAudioBytes2))
    fun Unlock(pvAudioPtr1: CValuesRef<*>?, dwAudioBytes1: UInt, pvAudioPtr2: CValuesRef<*>?, dwAudioBytes2: UInt): Int = memScoped { Unlock(pvAudioPtr1?.getPointer(this), dwAudioBytes1, pvAudioPtr2?.getPointer(this), dwAudioBytes2) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb0210782u, 0x89cdu, 0x11d0u, 0xaf0800a0c925cd16uL)
    }
}

interface IDirectSoundCaptureBufferImpl {
    fun GetCaps(pDSCBCaps: COpaquePointer?): Int
    fun GetCurrentPosition(pdwCapturePosition: COpaquePointer?, pdwReadPosition: COpaquePointer?): Int
    fun GetFormat(pwfxFormat: COpaquePointer?, dwSizeAllocated: UInt, pdwSizeWritten: COpaquePointer?): Int
    fun GetStatus(pdwStatus: COpaquePointer?): Int
    fun Initialize(pDirectSoundCapture: COpaquePointer?, pcDSCBufferDesc: COpaquePointer?): Int
    fun Lock(dwOffset: UInt, dwBytes: UInt, ppvAudioPtr1: COpaquePointer?, pdwAudioBytes1: COpaquePointer?, ppvAudioPtr2: COpaquePointer?, pdwAudioBytes2: COpaquePointer?, dwFlags: UInt): Int
    fun Start(dwFlags: UInt): Int
    fun Stop(): Int
    fun Unlock(pvAudioPtr1: COpaquePointer?, dwAudioBytes1: UInt, pvAudioPtr2: COpaquePointer?, dwAudioBytes2: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb0210782u, 0x89cdu, 0x11d0u, 0xaf0800a0c925cd16uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb0210782u, 0x89cdu, 0x11d0u, 0xaf0800a0c925cd16uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSoundCaptureBufferImpl).GetCaps(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDirectSoundCaptureBufferImpl).GetCurrentPosition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDirectSoundCaptureBufferImpl).GetFormat(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSoundCaptureBufferImpl).GetStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDirectSoundCaptureBufferImpl).Initialize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: UInt -> implemented(self) { (it as IDirectSoundCaptureBufferImpl).Lock(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDirectSoundCaptureBufferImpl).Start(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDirectSoundCaptureBufferImpl).Stop() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IDirectSoundCaptureBufferImpl).Unlock(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIDirectSoundCaptureBuffer8_12(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIDirectSoundCaptureBuffer8_13(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IDirectSoundCaptureBuffer8(ptr: COpaquePointer) : IDirectSoundCaptureBuffer(ptr) {
    fun GetObjectInPath(rguidObject: CPointer<*>?, dwIndex: UInt, rguidInterface: CPointer<*>?, ppObject: CPointer<*>?): Int = checkHresult(abiIDirectSoundCaptureBuffer8_12(ptr, rguidObject, dwIndex, rguidInterface, ppObject))
    fun GetObjectInPath(rguidObject: CValuesRef<*>?, dwIndex: UInt, rguidInterface: CValuesRef<*>?, ppObject: CValuesRef<*>?): Int = memScoped { GetObjectInPath(rguidObject?.getPointer(this), dwIndex, rguidInterface?.getPointer(this), ppObject?.getPointer(this)) }
    fun GetFXStatus(dwEffectsCount: UInt, pdwFXStatus: CPointer<*>?): Int = checkHresult(abiIDirectSoundCaptureBuffer8_13(ptr, dwEffectsCount, pdwFXStatus))
    fun GetFXStatus(dwEffectsCount: UInt, pdwFXStatus: CValuesRef<*>?): Int = memScoped { GetFXStatus(dwEffectsCount, pdwFXStatus?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x990df4u, 0xdbbu, 0x4872u, 0x833e6d303e80aeb6uL)
    }
}

interface IDirectSoundCaptureBuffer8Impl : IDirectSoundCaptureBufferImpl {
    fun GetObjectInPath(rguidObject: COpaquePointer?, dwIndex: UInt, rguidInterface: COpaquePointer?, ppObject: COpaquePointer?): Int
    fun GetFXStatus(dwEffectsCount: UInt, pdwFXStatus: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x990df4u, 0xdbbu, 0x4872u, 0x833e6d303e80aeb6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x990df4u, 0xdbbu, 0x4872u, 0x833e6d303e80aeb6uL), guidOf(0xb0210782u, 0x89cdu, 0x11d0u, 0xaf0800a0c925cd16uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSoundCaptureBuffer8Impl).GetCaps(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDirectSoundCaptureBuffer8Impl).GetCurrentPosition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDirectSoundCaptureBuffer8Impl).GetFormat(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSoundCaptureBuffer8Impl).GetStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDirectSoundCaptureBuffer8Impl).Initialize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: UInt -> implemented(self) { (it as IDirectSoundCaptureBuffer8Impl).Lock(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDirectSoundCaptureBuffer8Impl).Start(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDirectSoundCaptureBuffer8Impl).Stop() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IDirectSoundCaptureBuffer8Impl).Unlock(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDirectSoundCaptureBuffer8Impl).GetObjectInPath(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDirectSoundCaptureBuffer8Impl).GetFXStatus(a0, a1) } },
            ))
        }
    }
}

private fun abiIDirectSoundCaptureFXAec_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectSoundCaptureFXAec_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectSoundCaptureFXAec_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectSoundCaptureFXAec_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDirectSoundCaptureFXAec(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetAllParameters(pDscFxAec: CPointer<*>?): Int = checkHresult(abiIDirectSoundCaptureFXAec_3(ptr, pDscFxAec))
    fun SetAllParameters(pDscFxAec: CValuesRef<*>?): Int = memScoped { SetAllParameters(pDscFxAec?.getPointer(this)) }
    fun GetAllParameters(pDscFxAec: CPointer<*>?): Int = checkHresult(abiIDirectSoundCaptureFXAec_4(ptr, pDscFxAec))
    fun GetAllParameters(pDscFxAec: CValuesRef<*>?): Int = memScoped { GetAllParameters(pDscFxAec?.getPointer(this)) }
    fun GetStatus(pdwStatus: CPointer<*>?): Int = checkHresult(abiIDirectSoundCaptureFXAec_5(ptr, pdwStatus))
    fun GetStatus(pdwStatus: CValuesRef<*>?): Int = memScoped { GetStatus(pdwStatus?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiIDirectSoundCaptureFXAec_6(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xad74143du, 0x903du, 0x4ab7u, 0x806628d363036d65uL)
    }
}

interface IDirectSoundCaptureFXAecImpl {
    fun SetAllParameters(pDscFxAec: COpaquePointer?): Int
    fun GetAllParameters(pDscFxAec: COpaquePointer?): Int
    fun GetStatus(pdwStatus: COpaquePointer?): Int
    fun Reset(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xad74143du, 0x903du, 0x4ab7u, 0x806628d363036d65uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xad74143du, 0x903du, 0x4ab7u, 0x806628d363036d65uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSoundCaptureFXAecImpl).SetAllParameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSoundCaptureFXAecImpl).GetAllParameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSoundCaptureFXAecImpl).GetStatus(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDirectSoundCaptureFXAecImpl).Reset() } },
            ))
        }
    }
}

private fun abiIDirectSoundCaptureFXNoiseSuppress_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectSoundCaptureFXNoiseSuppress_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectSoundCaptureFXNoiseSuppress_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDirectSoundCaptureFXNoiseSuppress(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetAllParameters(pcDscFxNoiseSuppress: CPointer<*>?): Int = checkHresult(abiIDirectSoundCaptureFXNoiseSuppress_3(ptr, pcDscFxNoiseSuppress))
    fun SetAllParameters(pcDscFxNoiseSuppress: CValuesRef<*>?): Int = memScoped { SetAllParameters(pcDscFxNoiseSuppress?.getPointer(this)) }
    fun GetAllParameters(pDscFxNoiseSuppress: CPointer<*>?): Int = checkHresult(abiIDirectSoundCaptureFXNoiseSuppress_4(ptr, pDscFxNoiseSuppress))
    fun GetAllParameters(pDscFxNoiseSuppress: CValuesRef<*>?): Int = memScoped { GetAllParameters(pDscFxNoiseSuppress?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiIDirectSoundCaptureFXNoiseSuppress_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xed311e41u, 0xfbaeu, 0x4175u, 0x9625cd0854f693cauL)
    }
}

interface IDirectSoundCaptureFXNoiseSuppressImpl {
    fun SetAllParameters(pcDscFxNoiseSuppress: COpaquePointer?): Int
    fun GetAllParameters(pDscFxNoiseSuppress: COpaquePointer?): Int
    fun Reset(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xed311e41u, 0xfbaeu, 0x4175u, 0x9625cd0854f693cauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xed311e41u, 0xfbaeu, 0x4175u, 0x9625cd0854f693cauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSoundCaptureFXNoiseSuppressImpl).SetAllParameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSoundCaptureFXNoiseSuppressImpl).GetAllParameters(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDirectSoundCaptureFXNoiseSuppressImpl).Reset() } },
            ))
        }
    }
}

private fun abiIDirectSoundFXChorus_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectSoundFXChorus_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDirectSoundFXChorus(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetAllParameters(pcDsFxChorus: CPointer<*>?): Int = checkHresult(abiIDirectSoundFXChorus_3(ptr, pcDsFxChorus))
    fun SetAllParameters(pcDsFxChorus: CValuesRef<*>?): Int = memScoped { SetAllParameters(pcDsFxChorus?.getPointer(this)) }
    fun GetAllParameters(pDsFxChorus: CPointer<*>?): Int = checkHresult(abiIDirectSoundFXChorus_4(ptr, pDsFxChorus))
    fun GetAllParameters(pDsFxChorus: CValuesRef<*>?): Int = memScoped { GetAllParameters(pDsFxChorus?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x880842e3u, 0x145fu, 0x43e6u, 0xa934a71806e50547uL)
    }
}

interface IDirectSoundFXChorusImpl {
    fun SetAllParameters(pcDsFxChorus: COpaquePointer?): Int
    fun GetAllParameters(pDsFxChorus: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x880842e3u, 0x145fu, 0x43e6u, 0xa934a71806e50547uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x880842e3u, 0x145fu, 0x43e6u, 0xa934a71806e50547uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSoundFXChorusImpl).SetAllParameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSoundFXChorusImpl).GetAllParameters(a0) } },
            ))
        }
    }
}

private fun abiIDirectSoundFXCompressor_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectSoundFXCompressor_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDirectSoundFXCompressor(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetAllParameters(pcDsFxCompressor: CPointer<*>?): Int = checkHresult(abiIDirectSoundFXCompressor_3(ptr, pcDsFxCompressor))
    fun SetAllParameters(pcDsFxCompressor: CValuesRef<*>?): Int = memScoped { SetAllParameters(pcDsFxCompressor?.getPointer(this)) }
    fun GetAllParameters(pDsFxCompressor: CPointer<*>?): Int = checkHresult(abiIDirectSoundFXCompressor_4(ptr, pDsFxCompressor))
    fun GetAllParameters(pDsFxCompressor: CValuesRef<*>?): Int = memScoped { GetAllParameters(pDsFxCompressor?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4bbd1154u, 0x62f6u, 0x4e2cu, 0xa15cd3b6c417f7a0uL)
    }
}

interface IDirectSoundFXCompressorImpl {
    fun SetAllParameters(pcDsFxCompressor: COpaquePointer?): Int
    fun GetAllParameters(pDsFxCompressor: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4bbd1154u, 0x62f6u, 0x4e2cu, 0xa15cd3b6c417f7a0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4bbd1154u, 0x62f6u, 0x4e2cu, 0xa15cd3b6c417f7a0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSoundFXCompressorImpl).SetAllParameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSoundFXCompressorImpl).GetAllParameters(a0) } },
            ))
        }
    }
}

private fun abiIDirectSoundFXDistortion_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectSoundFXDistortion_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDirectSoundFXDistortion(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetAllParameters(pcDsFxDistortion: CPointer<*>?): Int = checkHresult(abiIDirectSoundFXDistortion_3(ptr, pcDsFxDistortion))
    fun SetAllParameters(pcDsFxDistortion: CValuesRef<*>?): Int = memScoped { SetAllParameters(pcDsFxDistortion?.getPointer(this)) }
    fun GetAllParameters(pDsFxDistortion: CPointer<*>?): Int = checkHresult(abiIDirectSoundFXDistortion_4(ptr, pDsFxDistortion))
    fun GetAllParameters(pDsFxDistortion: CValuesRef<*>?): Int = memScoped { GetAllParameters(pDsFxDistortion?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8ecf4326u, 0x455fu, 0x4d8bu, 0xbda98d5d3e9e3e0buL)
    }
}

interface IDirectSoundFXDistortionImpl {
    fun SetAllParameters(pcDsFxDistortion: COpaquePointer?): Int
    fun GetAllParameters(pDsFxDistortion: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8ecf4326u, 0x455fu, 0x4d8bu, 0xbda98d5d3e9e3e0buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8ecf4326u, 0x455fu, 0x4d8bu, 0xbda98d5d3e9e3e0buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSoundFXDistortionImpl).SetAllParameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSoundFXDistortionImpl).GetAllParameters(a0) } },
            ))
        }
    }
}

private fun abiIDirectSoundFXEcho_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectSoundFXEcho_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDirectSoundFXEcho(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetAllParameters(pcDsFxEcho: CPointer<*>?): Int = checkHresult(abiIDirectSoundFXEcho_3(ptr, pcDsFxEcho))
    fun SetAllParameters(pcDsFxEcho: CValuesRef<*>?): Int = memScoped { SetAllParameters(pcDsFxEcho?.getPointer(this)) }
    fun GetAllParameters(pDsFxEcho: CPointer<*>?): Int = checkHresult(abiIDirectSoundFXEcho_4(ptr, pDsFxEcho))
    fun GetAllParameters(pDsFxEcho: CValuesRef<*>?): Int = memScoped { GetAllParameters(pDsFxEcho?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8bd28edfu, 0x50dbu, 0x4e92u, 0xa2bd445488d1ed42uL)
    }
}

interface IDirectSoundFXEchoImpl {
    fun SetAllParameters(pcDsFxEcho: COpaquePointer?): Int
    fun GetAllParameters(pDsFxEcho: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8bd28edfu, 0x50dbu, 0x4e92u, 0xa2bd445488d1ed42uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8bd28edfu, 0x50dbu, 0x4e92u, 0xa2bd445488d1ed42uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSoundFXEchoImpl).SetAllParameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSoundFXEchoImpl).GetAllParameters(a0) } },
            ))
        }
    }
}

private fun abiIDirectSoundFXFlanger_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectSoundFXFlanger_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDirectSoundFXFlanger(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetAllParameters(pcDsFxFlanger: CPointer<*>?): Int = checkHresult(abiIDirectSoundFXFlanger_3(ptr, pcDsFxFlanger))
    fun SetAllParameters(pcDsFxFlanger: CValuesRef<*>?): Int = memScoped { SetAllParameters(pcDsFxFlanger?.getPointer(this)) }
    fun GetAllParameters(pDsFxFlanger: CPointer<*>?): Int = checkHresult(abiIDirectSoundFXFlanger_4(ptr, pDsFxFlanger))
    fun GetAllParameters(pDsFxFlanger: CValuesRef<*>?): Int = memScoped { GetAllParameters(pDsFxFlanger?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x903e9878u, 0x2c92u, 0x4072u, 0x9b2cea68f5396783uL)
    }
}

interface IDirectSoundFXFlangerImpl {
    fun SetAllParameters(pcDsFxFlanger: COpaquePointer?): Int
    fun GetAllParameters(pDsFxFlanger: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x903e9878u, 0x2c92u, 0x4072u, 0x9b2cea68f5396783uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x903e9878u, 0x2c92u, 0x4072u, 0x9b2cea68f5396783uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSoundFXFlangerImpl).SetAllParameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSoundFXFlangerImpl).GetAllParameters(a0) } },
            ))
        }
    }
}

private fun abiIDirectSoundFXGargle_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectSoundFXGargle_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDirectSoundFXGargle(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetAllParameters(pcDsFxGargle: CPointer<*>?): Int = checkHresult(abiIDirectSoundFXGargle_3(ptr, pcDsFxGargle))
    fun SetAllParameters(pcDsFxGargle: CValuesRef<*>?): Int = memScoped { SetAllParameters(pcDsFxGargle?.getPointer(this)) }
    fun GetAllParameters(pDsFxGargle: CPointer<*>?): Int = checkHresult(abiIDirectSoundFXGargle_4(ptr, pDsFxGargle))
    fun GetAllParameters(pDsFxGargle: CValuesRef<*>?): Int = memScoped { GetAllParameters(pDsFxGargle?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd616f352u, 0xd622u, 0x11ceu, 0xaac50020af0b99a3uL)
    }
}

interface IDirectSoundFXGargleImpl {
    fun SetAllParameters(pcDsFxGargle: COpaquePointer?): Int
    fun GetAllParameters(pDsFxGargle: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd616f352u, 0xd622u, 0x11ceu, 0xaac50020af0b99a3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd616f352u, 0xd622u, 0x11ceu, 0xaac50020af0b99a3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSoundFXGargleImpl).SetAllParameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSoundFXGargleImpl).GetAllParameters(a0) } },
            ))
        }
    }
}

private fun abiIDirectSoundFXI3DL2Reverb_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectSoundFXI3DL2Reverb_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectSoundFXI3DL2Reverb_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDirectSoundFXI3DL2Reverb_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectSoundFXI3DL2Reverb_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDirectSoundFXI3DL2Reverb_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDirectSoundFXI3DL2Reverb(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetAllParameters(pcDsFxI3DL2Reverb: CPointer<*>?): Int = checkHresult(abiIDirectSoundFXI3DL2Reverb_3(ptr, pcDsFxI3DL2Reverb))
    fun SetAllParameters(pcDsFxI3DL2Reverb: CValuesRef<*>?): Int = memScoped { SetAllParameters(pcDsFxI3DL2Reverb?.getPointer(this)) }
    fun GetAllParameters(pDsFxI3DL2Reverb: CPointer<*>?): Int = checkHresult(abiIDirectSoundFXI3DL2Reverb_4(ptr, pDsFxI3DL2Reverb))
    fun GetAllParameters(pDsFxI3DL2Reverb: CValuesRef<*>?): Int = memScoped { GetAllParameters(pDsFxI3DL2Reverb?.getPointer(this)) }
    fun SetPreset(dwPreset: UInt): Int = checkHresult(abiIDirectSoundFXI3DL2Reverb_5(ptr, dwPreset))
    fun GetPreset(pdwPreset: CPointer<*>?): Int = checkHresult(abiIDirectSoundFXI3DL2Reverb_6(ptr, pdwPreset))
    fun GetPreset(pdwPreset: CValuesRef<*>?): Int = memScoped { GetPreset(pdwPreset?.getPointer(this)) }
    fun SetQuality(lQuality: Int): Int = checkHresult(abiIDirectSoundFXI3DL2Reverb_7(ptr, lQuality))
    fun GetQuality(plQuality: CPointer<*>?): Int = checkHresult(abiIDirectSoundFXI3DL2Reverb_8(ptr, plQuality))
    fun GetQuality(plQuality: CValuesRef<*>?): Int = memScoped { GetQuality(plQuality?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4b166a6au, 0xd66u, 0x43f3u, 0x80e3ee6280dee1a4uL)
    }
}

interface IDirectSoundFXI3DL2ReverbImpl {
    fun SetAllParameters(pcDsFxI3DL2Reverb: COpaquePointer?): Int
    fun GetAllParameters(pDsFxI3DL2Reverb: COpaquePointer?): Int
    fun SetPreset(dwPreset: UInt): Int
    fun GetPreset(pdwPreset: COpaquePointer?): Int
    fun SetQuality(lQuality: Int): Int
    fun GetQuality(plQuality: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4b166a6au, 0xd66u, 0x43f3u, 0x80e3ee6280dee1a4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4b166a6au, 0xd66u, 0x43f3u, 0x80e3ee6280dee1a4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSoundFXI3DL2ReverbImpl).SetAllParameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSoundFXI3DL2ReverbImpl).GetAllParameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDirectSoundFXI3DL2ReverbImpl).SetPreset(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSoundFXI3DL2ReverbImpl).GetPreset(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDirectSoundFXI3DL2ReverbImpl).SetQuality(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSoundFXI3DL2ReverbImpl).GetQuality(a0) } },
            ))
        }
    }
}

private fun abiIDirectSoundFXParamEq_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectSoundFXParamEq_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDirectSoundFXParamEq(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetAllParameters(pcDsFxParamEq: CPointer<*>?): Int = checkHresult(abiIDirectSoundFXParamEq_3(ptr, pcDsFxParamEq))
    fun SetAllParameters(pcDsFxParamEq: CValuesRef<*>?): Int = memScoped { SetAllParameters(pcDsFxParamEq?.getPointer(this)) }
    fun GetAllParameters(pDsFxParamEq: CPointer<*>?): Int = checkHresult(abiIDirectSoundFXParamEq_4(ptr, pDsFxParamEq))
    fun GetAllParameters(pDsFxParamEq: CValuesRef<*>?): Int = memScoped { GetAllParameters(pDsFxParamEq?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc03ca9feu, 0xfe90u, 0x4204u, 0x807882334cd177dauL)
    }
}

interface IDirectSoundFXParamEqImpl {
    fun SetAllParameters(pcDsFxParamEq: COpaquePointer?): Int
    fun GetAllParameters(pDsFxParamEq: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc03ca9feu, 0xfe90u, 0x4204u, 0x807882334cd177dauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc03ca9feu, 0xfe90u, 0x4204u, 0x807882334cd177dauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSoundFXParamEqImpl).SetAllParameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSoundFXParamEqImpl).GetAllParameters(a0) } },
            ))
        }
    }
}

private fun abiIDirectSoundFXWavesReverb_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectSoundFXWavesReverb_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDirectSoundFXWavesReverb(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetAllParameters(pcDsFxWavesReverb: CPointer<*>?): Int = checkHresult(abiIDirectSoundFXWavesReverb_3(ptr, pcDsFxWavesReverb))
    fun SetAllParameters(pcDsFxWavesReverb: CValuesRef<*>?): Int = memScoped { SetAllParameters(pcDsFxWavesReverb?.getPointer(this)) }
    fun GetAllParameters(pDsFxWavesReverb: CPointer<*>?): Int = checkHresult(abiIDirectSoundFXWavesReverb_4(ptr, pDsFxWavesReverb))
    fun GetAllParameters(pDsFxWavesReverb: CValuesRef<*>?): Int = memScoped { GetAllParameters(pDsFxWavesReverb?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x46858c3au, 0xdc6u, 0x45e3u, 0xb760d4eef16cb325uL)
    }
}

interface IDirectSoundFXWavesReverbImpl {
    fun SetAllParameters(pcDsFxWavesReverb: COpaquePointer?): Int
    fun GetAllParameters(pDsFxWavesReverb: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x46858c3au, 0xdc6u, 0x45e3u, 0xb760d4eef16cb325uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x46858c3au, 0xdc6u, 0x45e3u, 0xb760d4eef16cb325uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSoundFXWavesReverbImpl).SetAllParameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectSoundFXWavesReverbImpl).GetAllParameters(a0) } },
            ))
        }
    }
}

private fun abiIDirectSoundFullDuplex_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), a5.toInt(), address(a6), address(a7))

open class IDirectSoundFullDuplex(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(pCaptureGuid: CPointer<*>?, pRenderGuid: CPointer<*>?, lpDscBufferDesc: CPointer<*>?, lpDsBufferDesc: CPointer<*>?, hWnd: CPointer<*>?, dwLevel: UInt, lplpDirectSoundCaptureBuffer8: CPointer<*>?, lplpDirectSoundBuffer8: CPointer<*>?): Int = checkHresult(abiIDirectSoundFullDuplex_3(ptr, pCaptureGuid, pRenderGuid, lpDscBufferDesc, lpDsBufferDesc, hWnd, dwLevel, lplpDirectSoundCaptureBuffer8, lplpDirectSoundBuffer8))
    fun Initialize(pCaptureGuid: CValuesRef<*>?, pRenderGuid: CValuesRef<*>?, lpDscBufferDesc: CValuesRef<*>?, lpDsBufferDesc: CValuesRef<*>?, hWnd: CValuesRef<*>?, dwLevel: UInt, lplpDirectSoundCaptureBuffer8: CValuesRef<*>?, lplpDirectSoundBuffer8: CValuesRef<*>?): Int = memScoped { Initialize(pCaptureGuid?.getPointer(this), pRenderGuid?.getPointer(this), lpDscBufferDesc?.getPointer(this), lpDsBufferDesc?.getPointer(this), hWnd?.getPointer(this), dwLevel, lplpDirectSoundCaptureBuffer8?.getPointer(this), lplpDirectSoundBuffer8?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xedcb4c7au, 0xdaabu, 0x4216u, 0xa42e6c50596ddc1duL)
    }
}

interface IDirectSoundFullDuplexImpl {
    fun Initialize(pCaptureGuid: COpaquePointer?, pRenderGuid: COpaquePointer?, lpDscBufferDesc: COpaquePointer?, lpDsBufferDesc: COpaquePointer?, hWnd: COpaquePointer?, dwLevel: UInt, lplpDirectSoundCaptureBuffer8: COpaquePointer?, lplpDirectSoundBuffer8: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xedcb4c7au, 0xdaabu, 0x4216u, 0xa42e6c50596ddc1duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xedcb4c7au, 0xdaabu, 0x4216u, 0xa42e6c50596ddc1duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDirectSoundFullDuplexImpl).Initialize(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiIDirectSoundNotify_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IDirectSoundNotify(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetNotificationPositions(dwPositionNotifies: UInt, pcPositionNotifies: CPointer<*>?): Int = checkHresult(abiIDirectSoundNotify_3(ptr, dwPositionNotifies, pcPositionNotifies))
    fun SetNotificationPositions(dwPositionNotifies: UInt, pcPositionNotifies: CValuesRef<*>?): Int = memScoped { SetNotificationPositions(dwPositionNotifies, pcPositionNotifies?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb0210783u, 0x89cdu, 0x11d0u, 0xaf0800a0c925cd16uL)
    }
}

interface IDirectSoundNotifyImpl {
    fun SetNotificationPositions(dwPositionNotifies: UInt, pcPositionNotifies: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb0210783u, 0x89cdu, 0x11d0u, 0xaf0800a0c925cd16uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb0210783u, 0x89cdu, 0x11d0u, 0xaf0800a0c925cd16uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDirectSoundNotifyImpl).SetNotificationPositions(a0, a1) } },
            ))
        }
    }
}

