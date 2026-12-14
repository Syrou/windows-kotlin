@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.media.multimedia

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(170)

class ADPCMCOEFSET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var iCoef1: Short
        get() = memberAt<ShortVar>(0L).value
        set(value) {
            memberAt<ShortVar>(0L).value = value
        }
    var iCoef2: Short
        get() = memberAt<ShortVar>(2L).value
        set(value) {
            memberAt<ShortVar>(2L).value = value
        }
}

class ADPCMEWAVEFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    val wfx: windows.win32.media.audio.WAVEFORMATEX get() = memberAt(0L)
    var wSamplesPerBlock: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
}

class ADPCMWAVEFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(26, 1)

    val wfx: windows.win32.media.audio.WAVEFORMATEX get() = memberAt(0L)
    var wSamplesPerBlock: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    var wNumCoef: UShort
        get() = memberAt<UShortVar>(20L).value
        set(value) {
            memberAt<UShortVar>(20L).value = value
        }
    val aCoef: CPointer<ADPCMCOEFSET> get() = arrayMemberAt(22L)
}

class APTXWAVEFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(18, 1)

    val wfx: windows.win32.media.audio.WAVEFORMATEX get() = memberAt(0L)
}

class AUDIOFILE_AF10WAVEFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(18, 1)

    val wfx: windows.win32.media.audio.WAVEFORMATEX get() = memberAt(0L)
}

class AUDIOFILE_AF36WAVEFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(18, 1)

    val wfx: windows.win32.media.audio.WAVEFORMATEX get() = memberAt(0L)
}

class AVICOMPRESSOPTIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var fccType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fccHandler: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwKeyFrameEvery: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwQuality: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwBytesPerSecond: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var lpFormat: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cbFormat: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var lpParms: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var cbParms: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwInterleaveEvery: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
}

class AVIFILEINFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(108, 4)

    var dwMaxBytesPerSec: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwCaps: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwStreams: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwSuggestedBufferSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwWidth: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwHeight: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwScale: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwRate: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwLength: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var dwEditCount: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    val szFileType: CPointer<ByteVar> get() = arrayMemberAt(44L)
}

class AVIFILEINFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(172, 4)

    var dwMaxBytesPerSec: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwCaps: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwStreams: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwSuggestedBufferSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwWidth: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwHeight: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwScale: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwRate: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwLength: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var dwEditCount: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    val szFileType: CPointer<UShortVar> get() = arrayMemberAt(44L)
}

class AVISTREAMINFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(140, 4)

    var fccType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fccHandler: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwCaps: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var wPriority: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var wLanguage: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    var dwScale: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwRate: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwStart: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwLength: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwInitialFrames: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var dwSuggestedBufferSize: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwQuality: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var dwSampleSize: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    val rcFrame: platform.windows.RECT get() = memberAt(52L)
    var dwEditCount: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var dwFormatChangeCount: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    val szName: CPointer<ByteVar> get() = arrayMemberAt(76L)
}

class AVISTREAMINFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(204, 4)

    var fccType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fccHandler: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwCaps: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var wPriority: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var wLanguage: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    var dwScale: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwRate: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwStart: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwLength: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwInitialFrames: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var dwSuggestedBufferSize: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwQuality: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var dwSampleSize: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    val rcFrame: platform.windows.RECT get() = memberAt(52L)
    var dwEditCount: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var dwFormatChangeCount: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    val szName: CPointer<UShortVar> get() = arrayMemberAt(76L)
}

const val WM_CAP_START: UInt = 0x400u

const val MODM_USER: UInt = 0x4000u

const val MIDM_USER: UInt = 0x4000u

const val MODM_MAPPER: UInt = 0x2000u

const val MIDM_MAPPER: UInt = 0x2000u

const val MODM_INIT: UInt = 0x64u

const val MIDM_INIT: UInt = 0x64u

const val MODM_INIT_EX: UInt = 0x68u

const val MIDM_INIT_EX: UInt = 0x68u

const val DRV_MCI_FIRST: UInt = 0x800u

const val ACMDM_BASE: UInt = 0x6000u

const val ICM_RESERVED: UInt = 0x5000u

const val MCI_TEST: Int = 32

const val MCI_CAPTURE: UInt = 0x870u

const val MCI_MONITOR: UInt = 0x871u

const val MCI_RESERVE: UInt = 0x872u

const val MCI_SETAUDIO: UInt = 0x873u

const val MCI_SIGNAL: UInt = 0x875u

const val MCI_SETVIDEO: UInt = 0x876u

const val MCI_QUALITY: UInt = 0x877u

const val MCI_LIST: UInt = 0x878u

const val MCI_UNDO: UInt = 0x879u

const val MCI_CONFIGURE: UInt = 0x87au

const val MCI_RESTORE: UInt = 0x87bu

const val MCI_ON: UInt = 0x1u

const val MCI_OFF: UInt = 0x0u

const val MCI_DGV_FILE_MODE_SAVING: UInt = 0x1u

const val MCI_DGV_FILE_MODE_LOADING: UInt = 0x2u

const val MCI_DGV_FILE_MODE_EDITING: UInt = 0x3u

const val MCI_DGV_FILE_MODE_IDLE: UInt = 0x4u

const val MCI_ON_S: Int = 32768

const val MCI_OFF_S: Int = 32769

const val MCI_DGV_FILE_S: Int = 32770

const val MCI_DGV_INPUT_S: Int = 32771

const val MCI_DGV_FILE_MODE_SAVING_S: Int = 32772

const val MCI_DGV_FILE_MODE_LOADING_S: Int = 32773

const val MCI_DGV_FILE_MODE_EDITING_S: Int = 32774

const val MCI_DGV_FILE_MODE_IDLE_S: Int = 32775

const val MCI_DGV_SETVIDEO_SRC_NTSC_S: Int = 32784

const val MCI_DGV_SETVIDEO_SRC_RGB_S: Int = 32785

const val MCI_DGV_SETVIDEO_SRC_SVIDEO_S: Int = 32786

const val MCI_DGV_SETVIDEO_SRC_PAL_S: Int = 32787

const val MCI_DGV_SETVIDEO_SRC_SECAM_S: Int = 32788

const val MCI_DGV_SETVIDEO_SRC_GENERIC_S: Int = 32789

const val MCI_DGV_SETAUDIO_SRC_LEFT_S: Int = 32800

const val MCI_DGV_SETAUDIO_SRC_RIGHT_S: Int = 32801

const val MCI_DGV_SETAUDIO_SRC_AVERAGE_S: Int = 32802

const val MCI_DGV_SETAUDIO_SRC_STEREO_S: Int = 32803

const val MCIERR_DGV_DEVICE_LIMIT: UInt = 0x200u

const val MCIERR_DGV_IOERR: UInt = 0x201u

const val MCIERR_DGV_WORKSPACE_EMPTY: UInt = 0x202u

const val MCIERR_DGV_DISK_FULL: UInt = 0x203u

const val MCIERR_DGV_DEVICE_MEMORY_FULL: UInt = 0x204u

const val MCIERR_DGV_BAD_CLIPBOARD_RANGE: UInt = 0x205u

const val MCI_DGV_METHOD_PRE: Int = 40960

const val MCI_DGV_METHOD_POST: Int = 40961

const val MCI_DGV_METHOD_DIRECT: Int = 40962

const val MCI_DGV_FF_AVSS: Int = 16384

const val MCI_DGV_FF_AVI: Int = 16385

const val MCI_DGV_FF_DIB: Int = 16386

const val MCI_DGV_FF_RDIB: Int = 16387

const val MCI_DGV_FF_JPEG: Int = 16388

const val MCI_DGV_FF_RJPEG: Int = 16389

const val MCI_DGV_FF_JFIF: Int = 16390

const val MCI_DGV_FF_MPEG: Int = 16391

const val MCI_DGV_GETDEVCAPS_CAN_LOCK: Int = 16384

const val MCI_DGV_GETDEVCAPS_CAN_STRETCH: Int = 16385

const val MCI_DGV_GETDEVCAPS_CAN_FREEZE: Int = 16386

const val MCI_DGV_GETDEVCAPS_MAX_WINDOWS: Int = 16387

const val MCI_DGV_GETDEVCAPS_CAN_REVERSE: Int = 16388

const val MCI_DGV_GETDEVCAPS_HAS_STILL: Int = 16389

const val MCI_DGV_GETDEVCAPS_PALETTES: Int = 16390

const val MCI_DGV_GETDEVCAPS_CAN_STR_IN: Int = 16392

const val MCI_DGV_GETDEVCAPS_CAN_TEST: Int = 16393

const val MCI_DGV_GETDEVCAPS_MAXIMUM_RATE: Int = 16394

const val MCI_DGV_GETDEVCAPS_MINIMUM_RATE: Int = 16395

const val MCI_DGV_CAPTURE_AS: Int = 65536

const val MCI_DGV_CAPTURE_AT: Int = 131072

const val MCI_DGV_COPY_AT: Int = 65536

const val MCI_DGV_COPY_AUDIO_STREAM: Int = 131072

const val MCI_DGV_COPY_VIDEO_STREAM: Int = 262144

const val MCI_DGV_CUE_INPUT: Int = 65536

const val MCI_DGV_CUE_OUTPUT: Int = 131072

const val MCI_DGV_CUE_NOSHOW: Int = 262144

const val MCI_DGV_CUT_AT: Int = 65536

const val MCI_DGV_CUT_AUDIO_STREAM: Int = 131072

const val MCI_DGV_CUT_VIDEO_STREAM: Int = 262144

const val MCI_DGV_DELETE_AT: Int = 65536

const val MCI_DGV_DELETE_AUDIO_STREAM: Int = 131072

const val MCI_DGV_DELETE_VIDEO_STREAM: Int = 262144

const val MCI_DGV_FREEZE_AT: Int = 65536

const val MCI_DGV_FREEZE_OUTSIDE: Int = 131072

const val MCI_DGV_INFO_TEXT: Int = 65536

const val MCI_DGV_INFO_ITEM: Int = 131072

const val MCI_INFO_VERSION: Int = 1024

const val MCI_DGV_INFO_USAGE: Int = 16384

const val MCI_DGV_INFO_AUDIO_QUALITY: Int = 16385

const val MCI_DGV_INFO_STILL_QUALITY: Int = 16386

const val MCI_DGV_INFO_VIDEO_QUALITY: Int = 16387

const val MCI_DGV_INFO_AUDIO_ALG: Int = 16388

const val MCI_DGV_INFO_STILL_ALG: Int = 16389

const val MCI_DGV_INFO_VIDEO_ALG: Int = 16390

const val MCI_DGV_LIST_ITEM: Int = 65536

const val MCI_DGV_LIST_COUNT: Int = 131072

const val MCI_DGV_LIST_NUMBER: Int = 262144

const val MCI_DGV_LIST_ALG: Int = 524288

const val MCI_DGV_LIST_AUDIO_ALG: Int = 16384

const val MCI_DGV_LIST_AUDIO_QUALITY: Int = 16385

const val MCI_DGV_LIST_AUDIO_STREAM: Int = 16386

const val MCI_DGV_LIST_STILL_ALG: Int = 16387

const val MCI_DGV_LIST_STILL_QUALITY: Int = 16388

const val MCI_DGV_LIST_VIDEO_ALG: Int = 16389

const val MCI_DGV_LIST_VIDEO_QUALITY: Int = 16390

const val MCI_DGV_LIST_VIDEO_STREAM: Int = 16391

const val MCI_DGV_LIST_VIDEO_SOURCE: Int = 16392

const val MCI_DGV_MONITOR_METHOD: Int = 65536

const val MCI_DGV_MONITOR_SOURCE: Int = 131072

const val MCI_DGV_MONITOR_INPUT: Int = 16384

const val MCI_DGV_MONITOR_FILE: Int = 16385

const val MCI_DGV_OPEN_WS: Int = 65536

const val MCI_DGV_OPEN_PARENT: Int = 131072

const val MCI_DGV_OPEN_NOSTATIC: Int = 262144

const val MCI_DGV_OPEN_16BIT: Int = 524288

const val MCI_DGV_OPEN_32BIT: Int = 1048576

const val MCI_DGV_PASTE_AT: Int = 65536

const val MCI_DGV_PASTE_AUDIO_STREAM: Int = 131072

const val MCI_DGV_PASTE_VIDEO_STREAM: Int = 262144

const val MCI_DGV_PASTE_INSERT: Int = 524288

const val MCI_DGV_PASTE_OVERWRITE: Int = 1048576

const val MCI_DGV_PLAY_REPEAT: Int = 65536

const val MCI_DGV_PLAY_REVERSE: Int = 131072

const val MCI_DGV_RECT: Int = 65536

const val MCI_DGV_PUT_SOURCE: Int = 131072

const val MCI_DGV_PUT_DESTINATION: Int = 262144

const val MCI_DGV_PUT_FRAME: Int = 524288

const val MCI_DGV_PUT_VIDEO: Int = 1048576

const val MCI_DGV_PUT_WINDOW: Int = 2097152

const val MCI_DGV_PUT_CLIENT: Int = 4194304

const val MCI_QUALITY_ITEM: Int = 65536

const val MCI_QUALITY_NAME: Int = 131072

const val MCI_QUALITY_ALG: Int = 262144

const val MCI_QUALITY_DIALOG: Int = 524288

const val MCI_QUALITY_HANDLE: Int = 1048576

const val MCI_QUALITY_ITEM_AUDIO: Int = 16384

const val MCI_QUALITY_ITEM_STILL: Int = 16385

const val MCI_QUALITY_ITEM_VIDEO: Int = 16386

const val MCI_DGV_REALIZE_NORM: Int = 65536

const val MCI_DGV_REALIZE_BKGD: Int = 131072

const val MCI_DGV_RECORD_HOLD: Int = 131072

const val MCI_DGV_RECORD_AUDIO_STREAM: Int = 262144

const val MCI_DGV_RECORD_VIDEO_STREAM: Int = 524288

const val MCI_DGV_RESERVE_IN: Int = 65536

const val MCI_DGV_RESERVE_SIZE: Int = 131072

const val MCI_DGV_RESTORE_FROM: Int = 65536

const val MCI_DGV_RESTORE_AT: Int = 131072

const val MCI_DGV_SAVE_ABORT: Int = 131072

const val MCI_DGV_SAVE_KEEPRESERVE: Int = 262144

const val MCI_DGV_SET_SEEK_EXACTLY: Int = 65536

const val MCI_DGV_SET_SPEED: Int = 131072

const val MCI_DGV_SET_STILL: Int = 262144

const val MCI_DGV_SET_FILEFORMAT: Int = 524288

const val MCI_DGV_SETAUDIO_OVER: Int = 65536

const val MCI_DGV_SETAUDIO_CLOCKTIME: Int = 131072

const val MCI_DGV_SETAUDIO_ALG: Int = 262144

const val MCI_DGV_SETAUDIO_QUALITY: Int = 524288

const val MCI_DGV_SETAUDIO_RECORD: Int = 1048576

const val MCI_DGV_SETAUDIO_LEFT: Int = 2097152

const val MCI_DGV_SETAUDIO_RIGHT: Int = 4194304

const val MCI_DGV_SETAUDIO_ITEM: Int = 8388608

const val MCI_DGV_SETAUDIO_VALUE: Int = 16777216

const val MCI_DGV_SETAUDIO_INPUT: Int = 33554432

const val MCI_DGV_SETAUDIO_OUTPUT: Int = 67108864

const val MCI_DGV_SETAUDIO_TREBLE: Int = 16384

const val MCI_DGV_SETAUDIO_BASS: Int = 16385

const val MCI_DGV_SETAUDIO_VOLUME: Int = 16386

const val MCI_DGV_SETAUDIO_STREAM: Int = 16387

const val MCI_DGV_SETAUDIO_SOURCE: Int = 16388

const val MCI_DGV_SETAUDIO_SAMPLESPERSEC: Int = 16389

const val MCI_DGV_SETAUDIO_AVGBYTESPERSEC: Int = 16390

const val MCI_DGV_SETAUDIO_BLOCKALIGN: Int = 16391

const val MCI_DGV_SETAUDIO_BITSPERSAMPLE: Int = 16392

const val MCI_DGV_SETAUDIO_SOURCE_STEREO: Int = 0

const val MCI_DGV_SETAUDIO_SOURCE_LEFT: Int = 1

const val MCI_DGV_SETAUDIO_SOURCE_RIGHT: Int = 2

const val MCI_DGV_SETAUDIO_SOURCE_AVERAGE: Int = 16384

const val MCI_DGV_SETVIDEO_QUALITY: Int = 65536

const val MCI_DGV_SETVIDEO_ALG: Int = 131072

const val MCI_DGV_SETVIDEO_CLOCKTIME: Int = 262144

const val MCI_DGV_SETVIDEO_SRC_NUMBER: Int = 524288

const val MCI_DGV_SETVIDEO_ITEM: Int = 1048576

const val MCI_DGV_SETVIDEO_OVER: Int = 2097152

const val MCI_DGV_SETVIDEO_RECORD: Int = 4194304

const val MCI_DGV_SETVIDEO_STILL: Int = 8388608

const val MCI_DGV_SETVIDEO_VALUE: Int = 16777216

const val MCI_DGV_SETVIDEO_INPUT: Int = 33554432

const val MCI_DGV_SETVIDEO_OUTPUT: Int = 67108864

const val MCI_DGV_SETVIDEO_SRC_NTSC: Int = 16384

const val MCI_DGV_SETVIDEO_SRC_RGB: Int = 16385

const val MCI_DGV_SETVIDEO_SRC_SVIDEO: Int = 16386

const val MCI_DGV_SETVIDEO_SRC_PAL: Int = 16387

const val MCI_DGV_SETVIDEO_SRC_SECAM: Int = 16388

const val MCI_DGV_SETVIDEO_SRC_GENERIC: Int = 16389

const val MCI_DGV_SETVIDEO_BRIGHTNESS: Int = 16384

const val MCI_DGV_SETVIDEO_COLOR: Int = 16385

const val MCI_DGV_SETVIDEO_CONTRAST: Int = 16386

const val MCI_DGV_SETVIDEO_TINT: Int = 16387

const val MCI_DGV_SETVIDEO_SHARPNESS: Int = 16388

const val MCI_DGV_SETVIDEO_GAMMA: Int = 16389

const val MCI_DGV_SETVIDEO_STREAM: Int = 16390

const val MCI_DGV_SETVIDEO_PALHANDLE: Int = 16391

const val MCI_DGV_SETVIDEO_FRAME_RATE: Int = 16392

const val MCI_DGV_SETVIDEO_SOURCE: Int = 16393

const val MCI_DGV_SETVIDEO_KEY_INDEX: Int = 16394

const val MCI_DGV_SETVIDEO_KEY_COLOR: Int = 16395

const val MCI_DGV_SETVIDEO_BITSPERPEL: Int = 16396

const val MCI_DGV_SIGNAL_AT: Int = 65536

const val MCI_DGV_SIGNAL_EVERY: Int = 131072

const val MCI_DGV_SIGNAL_USERVAL: Int = 262144

const val MCI_DGV_SIGNAL_CANCEL: Int = 524288

const val MCI_DGV_SIGNAL_POSITION: Int = 1048576

const val MCI_DGV_STATUS_NOMINAL: Int = 131072

const val MCI_DGV_STATUS_REFERENCE: Int = 262144

const val MCI_DGV_STATUS_LEFT: Int = 524288

const val MCI_DGV_STATUS_RIGHT: Int = 1048576

const val MCI_DGV_STATUS_DISKSPACE: Int = 2097152

const val MCI_DGV_STATUS_INPUT: Int = 4194304

const val MCI_DGV_STATUS_OUTPUT: Int = 8388608

const val MCI_DGV_STATUS_RECORD: Int = 16777216

const val MCI_DGV_STATUS_AUDIO_INPUT: Int = 16384

const val MCI_DGV_STATUS_HWND: Int = 16385

const val MCI_DGV_STATUS_SPEED: Int = 16387

const val MCI_DGV_STATUS_HPAL: Int = 16388

const val MCI_DGV_STATUS_BRIGHTNESS: Int = 16389

const val MCI_DGV_STATUS_COLOR: Int = 16390

const val MCI_DGV_STATUS_CONTRAST: Int = 16391

const val MCI_DGV_STATUS_FILEFORMAT: Int = 16392

const val MCI_DGV_STATUS_AUDIO_SOURCE: Int = 16393

const val MCI_DGV_STATUS_GAMMA: Int = 16394

const val MCI_DGV_STATUS_MONITOR: Int = 16395

const val MCI_DGV_STATUS_MONITOR_METHOD: Int = 16396

const val MCI_DGV_STATUS_FRAME_RATE: Int = 16398

const val MCI_DGV_STATUS_BASS: Int = 16399

const val MCI_DGV_STATUS_SIZE: Int = 16400

const val MCI_DGV_STATUS_SEEK_EXACTLY: Int = 16401

const val MCI_DGV_STATUS_SHARPNESS: Int = 16402

const val MCI_DGV_STATUS_SMPTE: Int = 16403

const val MCI_DGV_STATUS_AUDIO: Int = 16404

const val MCI_DGV_STATUS_TINT: Int = 16405

const val MCI_DGV_STATUS_TREBLE: Int = 16406

const val MCI_DGV_STATUS_UNSAVED: Int = 16407

const val MCI_DGV_STATUS_VIDEO: Int = 16408

const val MCI_DGV_STATUS_VOLUME: Int = 16409

const val MCI_DGV_STATUS_AUDIO_RECORD: Int = 16410

const val MCI_DGV_STATUS_VIDEO_SOURCE: Int = 16411

const val MCI_DGV_STATUS_VIDEO_RECORD: Int = 16412

const val MCI_DGV_STATUS_STILL_FILEFORMAT: Int = 16413

const val MCI_DGV_STATUS_VIDEO_SRC_NUM: Int = 16414

const val MCI_DGV_STATUS_FILE_MODE: Int = 16415

const val MCI_DGV_STATUS_FILE_COMPLETION: Int = 16416

const val MCI_DGV_STATUS_WINDOW_VISIBLE: Int = 16417

const val MCI_DGV_STATUS_WINDOW_MINIMIZED: Int = 16418

const val MCI_DGV_STATUS_WINDOW_MAXIMIZED: Int = 16419

const val MCI_DGV_STATUS_KEY_INDEX: Int = 16420

const val MCI_DGV_STATUS_KEY_COLOR: Int = 16421

const val MCI_DGV_STATUS_PAUSE_MODE: Int = 16422

const val MCI_DGV_STATUS_SAMPLESPERSEC: Int = 16423

const val MCI_DGV_STATUS_AVGBYTESPERSEC: Int = 16424

const val MCI_DGV_STATUS_BLOCKALIGN: Int = 16425

const val MCI_DGV_STATUS_BITSPERSAMPLE: Int = 16426

const val MCI_DGV_STATUS_BITSPERPEL: Int = 16427

const val MCI_DGV_STATUS_FORWARD: Int = 16428

const val MCI_DGV_STATUS_AUDIO_STREAM: Int = 16429

const val MCI_DGV_STATUS_VIDEO_STREAM: Int = 16430

const val MCI_DGV_STEP_REVERSE: Int = 65536

const val MCI_DGV_STEP_FRAMES: Int = 131072

const val MCI_DGV_STOP_HOLD: Int = 65536

const val MCI_DGV_UPDATE_HDC: Int = 131072

const val MCI_DGV_UPDATE_PAINT: Int = 262144

const val MCI_DGV_WHERE_SOURCE: Int = 131072

const val MCI_DGV_WHERE_DESTINATION: Int = 262144

const val MCI_DGV_WHERE_FRAME: Int = 524288

const val MCI_DGV_WHERE_VIDEO: Int = 1048576

const val MCI_DGV_WHERE_WINDOW: Int = 2097152

const val MCI_DGV_WHERE_MAX: Int = 4194304

const val MCI_DGV_WINDOW_HWND: Int = 65536

const val MCI_DGV_WINDOW_STATE: Int = 262144

const val MCI_DGV_WINDOW_TEXT: Int = 524288

const val MCI_DGV_WINDOW_DEFAULT: Int = 0

const val MM_CREATIVE: UInt = 0x2u

const val MM_MEDIAVISION: UInt = 0x3u

const val MM_FUJITSU: UInt = 0x4u

const val MM_PRAGMATRAX: UInt = 0x5u

const val MM_CYRIX: UInt = 0x6u

const val MM_PHILIPS_SPEECH_PROCESSING: UInt = 0x7u

const val MM_NETXL: UInt = 0x8u

const val MM_ZYXEL: UInt = 0x9u

const val MM_BECUBED: UInt = 0xau

const val MM_AARDVARK: UInt = 0xbu

const val MM_BINTEC: UInt = 0xcu

const val MM_HEWLETT_PACKARD: UInt = 0xdu

const val MM_ACULAB: UInt = 0xeu

const val MM_FAITH: UInt = 0xfu

const val MM_MITEL: UInt = 0x10u

const val MM_QUANTUM3D: UInt = 0x11u

const val MM_SNI: UInt = 0x12u

const val MM_EMU: UInt = 0x13u

const val MM_ARTISOFT: UInt = 0x14u

const val MM_TURTLE_BEACH: UInt = 0x15u

const val MM_IBM: UInt = 0x16u

const val MM_VOCALTEC: UInt = 0x17u

const val MM_ROLAND: UInt = 0x18u

const val MM_DSP_SOLUTIONS: UInt = 0x19u

const val MM_NEC: UInt = 0x1au

const val MM_ATI: UInt = 0x1bu

const val MM_WANGLABS: UInt = 0x1cu

const val MM_TANDY: UInt = 0x1du

const val MM_VOYETRA: UInt = 0x1eu

const val MM_ANTEX: UInt = 0x1fu

const val MM_ICL_PS: UInt = 0x20u

const val MM_INTEL: UInt = 0x21u

const val MM_GRAVIS: UInt = 0x22u

const val MM_VAL: UInt = 0x23u

const val MM_INTERACTIVE: UInt = 0x24u

const val MM_YAMAHA: UInt = 0x25u

const val MM_EVEREX: UInt = 0x26u

const val MM_ECHO: UInt = 0x27u

const val MM_SIERRA: UInt = 0x28u

const val MM_CAT: UInt = 0x29u

const val MM_APPS: UInt = 0x2au

const val MM_DSP_GROUP: UInt = 0x2bu

const val MM_MELABS: UInt = 0x2cu

const val MM_COMPUTER_FRIENDS: UInt = 0x2du

const val MM_ESS: UInt = 0x2eu

const val MM_AUDIOFILE: UInt = 0x2fu

const val MM_MOTOROLA: UInt = 0x30u

const val MM_CANOPUS: UInt = 0x31u

const val MM_EPSON: UInt = 0x32u

const val MM_TRUEVISION: UInt = 0x33u

const val MM_AZTECH: UInt = 0x34u

const val MM_VIDEOLOGIC: UInt = 0x35u

const val MM_SCALACS: UInt = 0x36u

const val MM_KORG: UInt = 0x37u

const val MM_APT: UInt = 0x38u

const val MM_ICS: UInt = 0x39u

const val MM_ITERATEDSYS: UInt = 0x3au

const val MM_METHEUS: UInt = 0x3bu

const val MM_LOGITECH: UInt = 0x3cu

const val MM_WINNOV: UInt = 0x3du

const val MM_NCR: UInt = 0x3eu

const val MM_EXAN: UInt = 0x3fu

const val MM_AST: UInt = 0x40u

const val MM_WILLOWPOND: UInt = 0x41u

const val MM_SONICFOUNDRY: UInt = 0x42u

const val MM_VITEC: UInt = 0x43u

const val MM_MOSCOM: UInt = 0x44u

const val MM_SILICONSOFT: UInt = 0x45u

const val MM_TERRATEC: UInt = 0x46u

const val MM_MEDIASONIC: UInt = 0x47u

const val MM_SANYO: UInt = 0x48u

const val MM_SUPERMAC: UInt = 0x49u

const val MM_AUDIOPT: UInt = 0x4au

const val MM_NOGATECH: UInt = 0x4bu

const val MM_SPEECHCOMP: UInt = 0x4cu

const val MM_AHEAD: UInt = 0x4du

const val MM_DOLBY: UInt = 0x4eu

const val MM_OKI: UInt = 0x4fu

const val MM_AURAVISION: UInt = 0x50u

const val MM_OLIVETTI: UInt = 0x51u

const val MM_IOMAGIC: UInt = 0x52u

const val MM_MATSUSHITA: UInt = 0x53u

const val MM_CONTROLRES: UInt = 0x54u

const val MM_XEBEC: UInt = 0x55u

const val MM_NEWMEDIA: UInt = 0x56u

const val MM_NMS: UInt = 0x57u

const val MM_LYRRUS: UInt = 0x58u

const val MM_COMPUSIC: UInt = 0x59u

const val MM_OPTI: UInt = 0x5au

const val MM_ADLACC: UInt = 0x5bu

const val MM_COMPAQ: UInt = 0x5cu

const val MM_DIALOGIC: UInt = 0x5du

const val MM_INSOFT: UInt = 0x5eu

const val MM_MPTUS: UInt = 0x5fu

const val MM_WEITEK: UInt = 0x60u

const val MM_LERNOUT_AND_HAUSPIE: UInt = 0x61u

const val MM_QCIAR: UInt = 0x62u

const val MM_APPLE: UInt = 0x63u

const val MM_DIGITAL: UInt = 0x64u

const val MM_MOTU: UInt = 0x65u

const val MM_WORKBIT: UInt = 0x66u

const val MM_OSITECH: UInt = 0x67u

const val MM_MIRO: UInt = 0x68u

const val MM_CIRRUSLOGIC: UInt = 0x69u

const val MM_ISOLUTION: UInt = 0x6au

const val MM_HORIZONS: UInt = 0x6bu

const val MM_CONCEPTS: UInt = 0x6cu

const val MM_VTG: UInt = 0x6du

const val MM_RADIUS: UInt = 0x6eu

const val MM_ROCKWELL: UInt = 0x6fu

const val MM_XYZ: UInt = 0x70u

const val MM_OPCODE: UInt = 0x71u

const val MM_VOXWARE: UInt = 0x72u

const val MM_NORTHERN_TELECOM: UInt = 0x73u

const val MM_APICOM: UInt = 0x74u

const val MM_GRANDE: UInt = 0x75u

const val MM_ADDX: UInt = 0x76u

const val MM_WILDCAT: UInt = 0x77u

const val MM_RHETOREX: UInt = 0x78u

const val MM_BROOKTREE: UInt = 0x79u

const val MM_ENSONIQ: UInt = 0x7du

const val MM_FAST: UInt = 0x7eu

const val MM_NVIDIA: UInt = 0x7fu

const val MM_OKSORI: UInt = 0x80u

const val MM_DIACOUSTICS: UInt = 0x81u

const val MM_GULBRANSEN: UInt = 0x82u

const val MM_KAY_ELEMETRICS: UInt = 0x83u

const val MM_CRYSTAL: UInt = 0x84u

const val MM_SPLASH_STUDIOS: UInt = 0x85u

const val MM_QUARTERDECK: UInt = 0x86u

const val MM_TDK: UInt = 0x87u

const val MM_DIGITAL_AUDIO_LABS: UInt = 0x88u

const val MM_SEERSYS: UInt = 0x89u

const val MM_PICTURETEL: UInt = 0x8au

const val MM_ATT_MICROELECTRONICS: UInt = 0x8bu

const val MM_OSPREY: UInt = 0x8cu

const val MM_MEDIATRIX: UInt = 0x8du

const val MM_SOUNDESIGNS: UInt = 0x8eu

const val MM_ALDIGITAL: UInt = 0x8fu

const val MM_SPECTRUM_SIGNAL_PROCESSING: UInt = 0x90u

const val MM_ECS: UInt = 0x91u

const val MM_AMD: UInt = 0x92u

const val MM_COREDYNAMICS: UInt = 0x93u

const val MM_CANAM: UInt = 0x94u

const val MM_SOFTSOUND: UInt = 0x95u

const val MM_NORRIS: UInt = 0x96u

const val MM_DDD: UInt = 0x97u

const val MM_EUPHONICS: UInt = 0x98u

const val MM_PRECEPT: UInt = 0x99u

const val MM_CRYSTAL_NET: UInt = 0x9au

const val MM_CHROMATIC: UInt = 0x9bu

const val MM_VOICEINFO: UInt = 0x9cu

const val MM_VIENNASYS: UInt = 0x9du

const val MM_CONNECTIX: UInt = 0x9eu

const val MM_GADGETLABS: UInt = 0x9fu

const val MM_FRONTIER: UInt = 0xa0u

const val MM_VIONA: UInt = 0xa1u

const val MM_CASIO: UInt = 0xa2u

const val MM_DIAMONDMM: UInt = 0xa3u

const val MM_S3: UInt = 0xa4u

const val MM_DVISION: UInt = 0xa5u

const val MM_NETSCAPE: UInt = 0xa6u

const val MM_SOUNDSPACE: UInt = 0xa7u

const val MM_VANKOEVERING: UInt = 0xa8u

const val MM_QTEAM: UInt = 0xa9u

const val MM_ZEFIRO: UInt = 0xaau

const val MM_STUDER: UInt = 0xabu

const val MM_FRAUNHOFER_IIS: UInt = 0xacu

const val MM_QUICKNET: UInt = 0xadu

const val MM_ALARIS: UInt = 0xaeu

const val MM_SICRESOURCE: UInt = 0xafu

const val MM_NEOMAGIC: UInt = 0xb0u

const val MM_MERGING_TECHNOLOGIES: UInt = 0xb1u

const val MM_XIRLINK: UInt = 0xb2u

const val MM_COLORGRAPH: UInt = 0xb3u

const val MM_OTI: UInt = 0xb4u

const val MM_AUREAL: UInt = 0xb5u

const val MM_VIVO: UInt = 0xb6u

const val MM_SHARP: UInt = 0xb7u

const val MM_LUCENT: UInt = 0xb8u

const val MM_ATT: UInt = 0xb9u

const val MM_SUNCOM: UInt = 0xbau

const val MM_SORVIS: UInt = 0xbbu

const val MM_INVISION: UInt = 0xbcu

const val MM_BERKOM: UInt = 0xbdu

const val MM_MARIAN: UInt = 0xbeu

const val MM_DPSINC: UInt = 0xbfu

const val MM_BCB: UInt = 0xc0u

const val MM_MOTIONPIXELS: UInt = 0xc1u

const val MM_QDESIGN: UInt = 0xc2u

const val MM_NMP: UInt = 0xc3u

const val MM_DATAFUSION: UInt = 0xc4u

const val MM_DUCK: UInt = 0xc5u

const val MM_FTR: UInt = 0xc6u

const val MM_BERCOS: UInt = 0xc7u

const val MM_ONLIVE: UInt = 0xc8u

const val MM_SIEMENS_SBC: UInt = 0xc9u

const val MM_TERALOGIC: UInt = 0xcau

const val MM_PHONET: UInt = 0xcbu

const val MM_WINBOND: UInt = 0xccu

const val MM_VIRTUALMUSIC: UInt = 0xcdu

const val MM_ENET: UInt = 0xceu

const val MM_GUILLEMOT: UInt = 0xcfu

const val MM_EMAGIC: UInt = 0xd0u

const val MM_MWM: UInt = 0xd1u

const val MM_PACIFICRESEARCH: UInt = 0xd2u

const val MM_SIPROLAB: UInt = 0xd3u

const val MM_LYNX: UInt = 0xd4u

const val MM_SPECTRUM_PRODUCTIONS: UInt = 0xd5u

const val MM_DICTAPHONE: UInt = 0xd6u

const val MM_QUALCOMM: UInt = 0xd7u

const val MM_RZS: UInt = 0xd8u

const val MM_AUDIOSCIENCE: UInt = 0xd9u

const val MM_PINNACLE: UInt = 0xdau

const val MM_EES: UInt = 0xdbu

const val MM_HAFTMANN: UInt = 0xdcu

const val MM_LUCID: UInt = 0xddu

const val MM_HEADSPACE: UInt = 0xdeu

const val MM_UNISYS: UInt = 0xdfu

const val MM_LUMINOSITI: UInt = 0xe0u

const val MM_ACTIVEVOICE: UInt = 0xe1u

const val MM_DTS: UInt = 0xe2u

const val MM_DIGIGRAM: UInt = 0xe3u

const val MM_SOFTLAB_NSK: UInt = 0xe4u

const val MM_FORTEMEDIA: UInt = 0xe5u

const val MM_SONORUS: UInt = 0xe6u

const val MM_ARRAY: UInt = 0xe7u

const val MM_DATARAN: UInt = 0xe8u

const val MM_I_LINK: UInt = 0xe9u

const val MM_SELSIUS_SYSTEMS: UInt = 0xeau

const val MM_ADMOS: UInt = 0xebu

const val MM_LEXICON: UInt = 0xecu

const val MM_SGI: UInt = 0xedu

const val MM_IPI: UInt = 0xeeu

const val MM_ICE: UInt = 0xefu

const val MM_VQST: UInt = 0xf0u

const val MM_ETEK: UInt = 0xf1u

const val MM_CS: UInt = 0xf2u

const val MM_ALESIS: UInt = 0xf3u

const val MM_INTERNET: UInt = 0xf4u

const val MM_SONY: UInt = 0xf5u

const val MM_HYPERACTIVE: UInt = 0xf6u

const val MM_UHER_INFORMATIC: UInt = 0xf7u

const val MM_SYDEC_NV: UInt = 0xf8u

const val MM_FLEXION: UInt = 0xf9u

const val MM_VIA: UInt = 0xfau

const val MM_MICRONAS: UInt = 0xfbu

const val MM_ANALOGDEVICES: UInt = 0xfcu

const val MM_HP: UInt = 0xfdu

const val MM_MATROX_DIV: UInt = 0xfeu

const val MM_QUICKAUDIO: UInt = 0xffu

const val MM_YOUCOM: UInt = 0x100u

const val MM_RICHMOND: UInt = 0x101u

const val MM_IODD: UInt = 0x102u

const val MM_ICCC: UInt = 0x103u

const val MM_3COM: UInt = 0x104u

const val MM_MALDEN: UInt = 0x105u

const val MM_3DFX: UInt = 0x106u

const val MM_MINDMAKER: UInt = 0x107u

const val MM_TELEKOL: UInt = 0x108u

const val MM_ST_MICROELECTRONICS: UInt = 0x109u

const val MM_ALGOVISION: UInt = 0x10au

const val MM_UNMAPPED: UInt = 0xffffu

const val MM_PID_UNMAPPED: UInt = 0xffffu

const val MM_PCSPEAKER_WAVEOUT: UInt = 0xdu

const val MM_MSFT_WSS_WAVEIN: UInt = 0xeu

const val MM_MSFT_WSS_WAVEOUT: UInt = 0xfu

const val MM_MSFT_WSS_FMSYNTH_STEREO: UInt = 0x10u

const val MM_MSFT_WSS_MIXER: UInt = 0x11u

const val MM_MSFT_WSS_OEM_WAVEIN: UInt = 0x12u

const val MM_MSFT_WSS_OEM_WAVEOUT: UInt = 0x13u

const val MM_MSFT_WSS_OEM_FMSYNTH_STEREO: UInt = 0x14u

const val MM_MSFT_WSS_AUX: UInt = 0x15u

const val MM_MSFT_WSS_OEM_AUX: UInt = 0x16u

const val MM_MSFT_GENERIC_WAVEIN: UInt = 0x17u

const val MM_MSFT_GENERIC_WAVEOUT: UInt = 0x18u

const val MM_MSFT_GENERIC_MIDIIN: UInt = 0x19u

const val MM_MSFT_GENERIC_MIDIOUT: UInt = 0x1au

const val MM_MSFT_GENERIC_MIDISYNTH: UInt = 0x1bu

const val MM_MSFT_GENERIC_AUX_LINE: UInt = 0x1cu

const val MM_MSFT_GENERIC_AUX_MIC: UInt = 0x1du

const val MM_MSFT_GENERIC_AUX_CD: UInt = 0x1eu

const val MM_MSFT_WSS_OEM_MIXER: UInt = 0x1fu

const val MM_MSFT_MSACM: UInt = 0x20u

const val MM_MSFT_ACM_MSADPCM: UInt = 0x21u

const val MM_MSFT_ACM_IMAADPCM: UInt = 0x22u

const val MM_MSFT_ACM_MSFILTER: UInt = 0x23u

const val MM_MSFT_ACM_GSM610: UInt = 0x24u

const val MM_MSFT_ACM_G711: UInt = 0x25u

const val MM_MSFT_ACM_PCM: UInt = 0x26u

const val MM_WSS_SB16_WAVEIN: UInt = 0x27u

const val MM_WSS_SB16_WAVEOUT: UInt = 0x28u

const val MM_WSS_SB16_MIDIIN: UInt = 0x29u

const val MM_WSS_SB16_MIDIOUT: UInt = 0x2au

const val MM_WSS_SB16_SYNTH: UInt = 0x2bu

const val MM_WSS_SB16_AUX_LINE: UInt = 0x2cu

const val MM_WSS_SB16_AUX_CD: UInt = 0x2du

const val MM_WSS_SB16_MIXER: UInt = 0x2eu

const val MM_WSS_SBPRO_WAVEIN: UInt = 0x2fu

const val MM_WSS_SBPRO_WAVEOUT: UInt = 0x30u

const val MM_WSS_SBPRO_MIDIIN: UInt = 0x31u

const val MM_WSS_SBPRO_MIDIOUT: UInt = 0x32u

const val MM_WSS_SBPRO_SYNTH: UInt = 0x33u

const val MM_WSS_SBPRO_AUX_LINE: UInt = 0x34u

const val MM_WSS_SBPRO_AUX_CD: UInt = 0x35u

const val MM_WSS_SBPRO_MIXER: UInt = 0x36u

const val MM_MSFT_WSS_NT_WAVEIN: UInt = 0x37u

const val MM_MSFT_WSS_NT_WAVEOUT: UInt = 0x38u

const val MM_MSFT_WSS_NT_FMSYNTH_STEREO: UInt = 0x39u

const val MM_MSFT_WSS_NT_MIXER: UInt = 0x3au

const val MM_MSFT_WSS_NT_AUX: UInt = 0x3bu

const val MM_MSFT_SB16_WAVEIN: UInt = 0x3cu

const val MM_MSFT_SB16_WAVEOUT: UInt = 0x3du

const val MM_MSFT_SB16_MIDIIN: UInt = 0x3eu

const val MM_MSFT_SB16_MIDIOUT: UInt = 0x3fu

const val MM_MSFT_SB16_SYNTH: UInt = 0x40u

const val MM_MSFT_SB16_AUX_LINE: UInt = 0x41u

const val MM_MSFT_SB16_AUX_CD: UInt = 0x42u

const val MM_MSFT_SB16_MIXER: UInt = 0x43u

const val MM_MSFT_SBPRO_WAVEIN: UInt = 0x44u

const val MM_MSFT_SBPRO_WAVEOUT: UInt = 0x45u

const val MM_MSFT_SBPRO_MIDIIN: UInt = 0x46u

const val MM_MSFT_SBPRO_MIDIOUT: UInt = 0x47u

const val MM_MSFT_SBPRO_SYNTH: UInt = 0x48u

const val MM_MSFT_SBPRO_AUX_LINE: UInt = 0x49u

const val MM_MSFT_SBPRO_AUX_CD: UInt = 0x4au

const val MM_MSFT_SBPRO_MIXER: UInt = 0x4bu

const val MM_MSFT_MSOPL_SYNTH: UInt = 0x4cu

const val MM_MSFT_VMDMS_LINE_WAVEIN: UInt = 0x50u

const val MM_MSFT_VMDMS_LINE_WAVEOUT: UInt = 0x51u

const val MM_MSFT_VMDMS_HANDSET_WAVEIN: UInt = 0x52u

const val MM_MSFT_VMDMS_HANDSET_WAVEOUT: UInt = 0x53u

const val MM_MSFT_VMDMW_LINE_WAVEIN: UInt = 0x54u

const val MM_MSFT_VMDMW_LINE_WAVEOUT: UInt = 0x55u

const val MM_MSFT_VMDMW_HANDSET_WAVEIN: UInt = 0x56u

const val MM_MSFT_VMDMW_HANDSET_WAVEOUT: UInt = 0x57u

const val MM_MSFT_VMDMW_MIXER: UInt = 0x58u

const val MM_MSFT_VMDM_GAME_WAVEOUT: UInt = 0x59u

const val MM_MSFT_VMDM_GAME_WAVEIN: UInt = 0x5au

const val MM_MSFT_ACM_MSNAUDIO: UInt = 0x5bu

const val MM_MSFT_ACM_MSG723: UInt = 0x5cu

const val MM_MSFT_ACM_MSRT24: UInt = 0x5du

const val MM_MSFT_WDMAUDIO_WAVEOUT: UInt = 0x64u

const val MM_MSFT_WDMAUDIO_WAVEIN: UInt = 0x65u

const val MM_MSFT_WDMAUDIO_MIDIOUT: UInt = 0x66u

const val MM_MSFT_WDMAUDIO_MIDIIN: UInt = 0x67u

const val MM_MSFT_WDMAUDIO_MIXER: UInt = 0x68u

const val MM_MSFT_WDMAUDIO_AUX: UInt = 0x69u

const val MM_CREATIVE_SB15_WAVEIN: UInt = 0x1u

const val MM_CREATIVE_SB20_WAVEIN: UInt = 0x2u

const val MM_CREATIVE_SBPRO_WAVEIN: UInt = 0x3u

const val MM_CREATIVE_SBP16_WAVEIN: UInt = 0x4u

const val MM_CREATIVE_PHNBLST_WAVEIN: UInt = 0x5u

const val MM_CREATIVE_SB15_WAVEOUT: UInt = 0x65u

const val MM_CREATIVE_SB20_WAVEOUT: UInt = 0x66u

const val MM_CREATIVE_SBPRO_WAVEOUT: UInt = 0x67u

const val MM_CREATIVE_SBP16_WAVEOUT: UInt = 0x68u

const val MM_CREATIVE_PHNBLST_WAVEOUT: UInt = 0x69u

const val MM_CREATIVE_MIDIOUT: UInt = 0xc9u

const val MM_CREATIVE_MIDIIN: UInt = 0xcau

const val MM_CREATIVE_FMSYNTH_MONO: UInt = 0x12du

const val MM_CREATIVE_FMSYNTH_STEREO: UInt = 0x12eu

const val MM_CREATIVE_MIDI_AWE32: UInt = 0x12fu

const val MM_CREATIVE_AUX_CD: UInt = 0x191u

const val MM_CREATIVE_AUX_LINE: UInt = 0x192u

const val MM_CREATIVE_AUX_MIC: UInt = 0x193u

const val MM_CREATIVE_AUX_MASTER: UInt = 0x194u

const val MM_CREATIVE_AUX_PCSPK: UInt = 0x195u

const val MM_CREATIVE_AUX_WAVE: UInt = 0x196u

const val MM_CREATIVE_AUX_MIDI: UInt = 0x197u

const val MM_CREATIVE_SBPRO_MIXER: UInt = 0x198u

const val MM_CREATIVE_SB16_MIXER: UInt = 0x199u

const val MM_MEDIAVISION_PROAUDIO: UInt = 0x10u

const val MM_PROAUD_MIDIOUT: UInt = 0x11u

const val MM_PROAUD_MIDIIN: UInt = 0x12u

const val MM_PROAUD_SYNTH: UInt = 0x13u

const val MM_PROAUD_WAVEOUT: UInt = 0x14u

const val MM_PROAUD_WAVEIN: UInt = 0x15u

const val MM_PROAUD_MIXER: UInt = 0x16u

const val MM_PROAUD_AUX: UInt = 0x17u

const val MM_MEDIAVISION_THUNDER: UInt = 0x20u

const val MM_THUNDER_SYNTH: UInt = 0x23u

const val MM_THUNDER_WAVEOUT: UInt = 0x24u

const val MM_THUNDER_WAVEIN: UInt = 0x25u

const val MM_THUNDER_AUX: UInt = 0x27u

const val MM_MEDIAVISION_TPORT: UInt = 0x40u

const val MM_TPORT_WAVEOUT: UInt = 0x41u

const val MM_TPORT_WAVEIN: UInt = 0x42u

const val MM_TPORT_SYNTH: UInt = 0x43u

const val MM_MEDIAVISION_PROAUDIO_PLUS: UInt = 0x50u

const val MM_PROAUD_PLUS_MIDIOUT: UInt = 0x51u

const val MM_PROAUD_PLUS_MIDIIN: UInt = 0x52u

const val MM_PROAUD_PLUS_SYNTH: UInt = 0x53u

const val MM_PROAUD_PLUS_WAVEOUT: UInt = 0x54u

const val MM_PROAUD_PLUS_WAVEIN: UInt = 0x55u

const val MM_PROAUD_PLUS_MIXER: UInt = 0x56u

const val MM_PROAUD_PLUS_AUX: UInt = 0x57u

const val MM_MEDIAVISION_PROAUDIO_16: UInt = 0x60u

const val MM_PROAUD_16_MIDIOUT: UInt = 0x61u

const val MM_PROAUD_16_MIDIIN: UInt = 0x62u

const val MM_PROAUD_16_SYNTH: UInt = 0x63u

const val MM_PROAUD_16_WAVEOUT: UInt = 0x64u

const val MM_PROAUD_16_WAVEIN: UInt = 0x65u

const val MM_PROAUD_16_MIXER: UInt = 0x66u

const val MM_PROAUD_16_AUX: UInt = 0x67u

const val MM_MEDIAVISION_PROSTUDIO_16: UInt = 0x60u

const val MM_STUDIO_16_MIDIOUT: UInt = 0x61u

const val MM_STUDIO_16_MIDIIN: UInt = 0x62u

const val MM_STUDIO_16_SYNTH: UInt = 0x63u

const val MM_STUDIO_16_WAVEOUT: UInt = 0x64u

const val MM_STUDIO_16_WAVEIN: UInt = 0x65u

const val MM_STUDIO_16_MIXER: UInt = 0x66u

const val MM_STUDIO_16_AUX: UInt = 0x67u

const val MM_MEDIAVISION_CDPC: UInt = 0x70u

const val MM_CDPC_MIDIOUT: UInt = 0x71u

const val MM_CDPC_MIDIIN: UInt = 0x72u

const val MM_CDPC_SYNTH: UInt = 0x73u

const val MM_CDPC_WAVEOUT: UInt = 0x74u

const val MM_CDPC_WAVEIN: UInt = 0x75u

const val MM_CDPC_MIXER: UInt = 0x76u

const val MM_CDPC_AUX: UInt = 0x77u

const val MM_MEDIAVISION_OPUS1208: UInt = 0x80u

const val MM_OPUS401_MIDIOUT: UInt = 0x81u

const val MM_OPUS401_MIDIIN: UInt = 0x82u

const val MM_OPUS1208_SYNTH: UInt = 0x83u

const val MM_OPUS1208_WAVEOUT: UInt = 0x84u

const val MM_OPUS1208_WAVEIN: UInt = 0x85u

const val MM_OPUS1208_MIXER: UInt = 0x86u

const val MM_OPUS1208_AUX: UInt = 0x87u

const val MM_MEDIAVISION_OPUS1216: UInt = 0x90u

const val MM_OPUS1216_MIDIOUT: UInt = 0x91u

const val MM_OPUS1216_MIDIIN: UInt = 0x92u

const val MM_OPUS1216_SYNTH: UInt = 0x93u

const val MM_OPUS1216_WAVEOUT: UInt = 0x94u

const val MM_OPUS1216_WAVEIN: UInt = 0x95u

const val MM_OPUS1216_MIXER: UInt = 0x96u

const val MM_OPUS1216_AUX: UInt = 0x97u

const val MM_CYRIX_XASYNTH: UInt = 0x1u

const val MM_CYRIX_XAMIDIIN: UInt = 0x2u

const val MM_CYRIX_XAMIDIOUT: UInt = 0x3u

const val MM_CYRIX_XAWAVEIN: UInt = 0x4u

const val MM_CYRIX_XAWAVEOUT: UInt = 0x5u

const val MM_CYRIX_XAAUX: UInt = 0x6u

const val MM_CYRIX_XAMIXER: UInt = 0x7u

const val MM_PHILIPS_ACM_LPCBB: UInt = 0x1u

const val MM_NETXL_XLVIDEO: UInt = 0x1u

const val MM_ZYXEL_ACM_ADPCM: UInt = 0x1u

const val MM_AARDVARK_STUDIO12_WAVEOUT: UInt = 0x1u

const val MM_AARDVARK_STUDIO12_WAVEIN: UInt = 0x2u

const val MM_AARDVARK_STUDIO88_WAVEOUT: UInt = 0x3u

const val MM_AARDVARK_STUDIO88_WAVEIN: UInt = 0x4u

const val MM_BINTEC_TAPI_WAVE: UInt = 0x1u

const val MM_HEWLETT_PACKARD_CU_CODEC: UInt = 0x1u

const val MM_MITEL_TALKTO_LINE_WAVEOUT: UInt = 0x64u

const val MM_MITEL_TALKTO_LINE_WAVEIN: UInt = 0x65u

const val MM_MITEL_TALKTO_HANDSET_WAVEOUT: UInt = 0x66u

const val MM_MITEL_TALKTO_HANDSET_WAVEIN: UInt = 0x67u

const val MM_MITEL_TALKTO_BRIDGED_WAVEOUT: UInt = 0x68u

const val MM_MITEL_TALKTO_BRIDGED_WAVEIN: UInt = 0x69u

const val MM_MITEL_MPA_HANDSET_WAVEOUT: UInt = 0xc8u

const val MM_MITEL_MPA_HANDSET_WAVEIN: UInt = 0xc9u

const val MM_MITEL_MPA_HANDSFREE_WAVEOUT: UInt = 0xcau

const val MM_MITEL_MPA_HANDSFREE_WAVEIN: UInt = 0xcbu

const val MM_MITEL_MPA_LINE1_WAVEOUT: UInt = 0xccu

const val MM_MITEL_MPA_LINE1_WAVEIN: UInt = 0xcdu

const val MM_MITEL_MPA_LINE2_WAVEOUT: UInt = 0xceu

const val MM_MITEL_MPA_LINE2_WAVEIN: UInt = 0xcfu

const val MM_MITEL_MEDIAPATH_WAVEOUT: UInt = 0x12cu

const val MM_MITEL_MEDIAPATH_WAVEIN: UInt = 0x12du

const val MM_SNI_ACM_G721: UInt = 0x1u

const val MM_EMU_APSSYNTH: UInt = 0x1u

const val MM_EMU_APSMIDIIN: UInt = 0x2u

const val MM_EMU_APSMIDIOUT: UInt = 0x3u

const val MM_EMU_APSWAVEIN: UInt = 0x4u

const val MM_EMU_APSWAVEOUT: UInt = 0x5u

const val MM_ARTISOFT_SBWAVEIN: UInt = 0x1u

const val MM_ARTISOFT_SBWAVEOUT: UInt = 0x2u

const val MM_TBS_TROPEZ_WAVEIN: UInt = 0x25u

const val MM_TBS_TROPEZ_WAVEOUT: UInt = 0x26u

const val MM_TBS_TROPEZ_AUX1: UInt = 0x27u

const val MM_TBS_TROPEZ_AUX2: UInt = 0x28u

const val MM_TBS_TROPEZ_LINE: UInt = 0x29u

const val MM_MMOTION_WAVEAUX: UInt = 0x1u

const val MM_MMOTION_WAVEOUT: UInt = 0x2u

const val MM_MMOTION_WAVEIN: UInt = 0x3u

const val MM_IBM_PCMCIA_WAVEIN: UInt = 0xbu

const val MM_IBM_PCMCIA_WAVEOUT: UInt = 0xcu

const val MM_IBM_PCMCIA_SYNTH: UInt = 0xdu

const val MM_IBM_PCMCIA_MIDIIN: UInt = 0xeu

const val MM_IBM_PCMCIA_MIDIOUT: UInt = 0xfu

const val MM_IBM_PCMCIA_AUX: UInt = 0x10u

const val MM_IBM_THINKPAD200: UInt = 0x11u

const val MM_IBM_MWAVE_WAVEIN: UInt = 0x12u

const val MM_IBM_MWAVE_WAVEOUT: UInt = 0x13u

const val MM_IBM_MWAVE_MIXER: UInt = 0x14u

const val MM_IBM_MWAVE_MIDIIN: UInt = 0x15u

const val MM_IBM_MWAVE_MIDIOUT: UInt = 0x16u

const val MM_IBM_MWAVE_AUX: UInt = 0x17u

const val MM_IBM_WC_MIDIOUT: UInt = 0x1eu

const val MM_IBM_WC_WAVEOUT: UInt = 0x1fu

const val MM_IBM_WC_MIXEROUT: UInt = 0x21u

const val MM_VOCALTEC_WAVEOUT: UInt = 0x1u

const val MM_VOCALTEC_WAVEIN: UInt = 0x2u

const val MM_ROLAND_RAP10_MIDIOUT: UInt = 0xau

const val MM_ROLAND_RAP10_MIDIIN: UInt = 0xbu

const val MM_ROLAND_RAP10_SYNTH: UInt = 0xcu

const val MM_ROLAND_RAP10_WAVEOUT: UInt = 0xdu

const val MM_ROLAND_RAP10_WAVEIN: UInt = 0xeu

const val MM_ROLAND_MPU401_MIDIOUT: UInt = 0xfu

const val MM_ROLAND_MPU401_MIDIIN: UInt = 0x10u

const val MM_ROLAND_SMPU_MIDIOUTA: UInt = 0x11u

const val MM_ROLAND_SMPU_MIDIOUTB: UInt = 0x12u

const val MM_ROLAND_SMPU_MIDIINA: UInt = 0x13u

const val MM_ROLAND_SMPU_MIDIINB: UInt = 0x14u

const val MM_ROLAND_SC7_MIDIOUT: UInt = 0x15u

const val MM_ROLAND_SC7_MIDIIN: UInt = 0x16u

const val MM_ROLAND_SERIAL_MIDIOUT: UInt = 0x17u

const val MM_ROLAND_SERIAL_MIDIIN: UInt = 0x18u

const val MM_ROLAND_SCP_MIDIOUT: UInt = 0x26u

const val MM_ROLAND_SCP_MIDIIN: UInt = 0x27u

const val MM_ROLAND_SCP_WAVEOUT: UInt = 0x28u

const val MM_ROLAND_SCP_WAVEIN: UInt = 0x29u

const val MM_ROLAND_SCP_MIXER: UInt = 0x2au

const val MM_ROLAND_SCP_AUX: UInt = 0x30u

const val MM_DSP_SOLUTIONS_WAVEOUT: UInt = 0x1u

const val MM_DSP_SOLUTIONS_WAVEIN: UInt = 0x2u

const val MM_DSP_SOLUTIONS_SYNTH: UInt = 0x3u

const val MM_DSP_SOLUTIONS_AUX: UInt = 0x4u

const val MM_NEC_73_86_SYNTH: UInt = 0x5u

const val MM_NEC_73_86_WAVEOUT: UInt = 0x6u

const val MM_NEC_73_86_WAVEIN: UInt = 0x7u

const val MM_NEC_26_SYNTH: UInt = 0x9u

const val MM_NEC_MPU401_MIDIOUT: UInt = 0xau

const val MM_NEC_MPU401_MIDIIN: UInt = 0xbu

const val MM_NEC_JOYSTICK: UInt = 0xcu

const val MM_WANGLABS_WAVEIN1: UInt = 0x1u

const val MM_WANGLABS_WAVEOUT1: UInt = 0x2u

const val MM_TANDY_VISWAVEIN: UInt = 0x1u

const val MM_TANDY_VISWAVEOUT: UInt = 0x2u

const val MM_TANDY_VISBIOSSYNTH: UInt = 0x3u

const val MM_TANDY_SENS_MMAWAVEIN: UInt = 0x4u

const val MM_TANDY_SENS_MMAWAVEOUT: UInt = 0x5u

const val MM_TANDY_SENS_MMAMIDIIN: UInt = 0x6u

const val MM_TANDY_SENS_MMAMIDIOUT: UInt = 0x7u

const val MM_TANDY_SENS_VISWAVEOUT: UInt = 0x8u

const val MM_TANDY_PSSJWAVEIN: UInt = 0x9u

const val MM_TANDY_PSSJWAVEOUT: UInt = 0xau

const val MM_ANTEX_SX12_WAVEIN: UInt = 0x1u

const val MM_ANTEX_SX12_WAVEOUT: UInt = 0x2u

const val MM_ANTEX_SX15_WAVEIN: UInt = 0x3u

const val MM_ANTEX_SX15_WAVEOUT: UInt = 0x4u

const val MM_ANTEX_VP625_WAVEIN: UInt = 0x5u

const val MM_ANTEX_VP625_WAVEOUT: UInt = 0x6u

const val MM_ANTEX_AUDIOPORT22_WAVEIN: UInt = 0x7u

const val MM_ANTEX_AUDIOPORT22_WAVEOUT: UInt = 0x8u

const val MM_ANTEX_AUDIOPORT22_FEEDTHRU: UInt = 0x9u

const val MM_INTELOPD_WAVEIN: UInt = 0x1u

const val MM_INTELOPD_WAVEOUT: UInt = 0x65u

const val MM_INTELOPD_AUX: UInt = 0x191u

const val MM_INTEL_NSPMODEMLINEIN: UInt = 0x1f5u

const val MM_INTEL_NSPMODEMLINEOUT: UInt = 0x1f6u

const val MM_VAL_MICROKEY_AP_WAVEIN: UInt = 0x1u

const val MM_VAL_MICROKEY_AP_WAVEOUT: UInt = 0x2u

const val MM_INTERACTIVE_WAVEIN: UInt = 0x45u

const val MM_INTERACTIVE_WAVEOUT: UInt = 0x45u

const val MM_YAMAHA_GSS_SYNTH: UInt = 0x1u

const val MM_YAMAHA_GSS_WAVEOUT: UInt = 0x2u

const val MM_YAMAHA_GSS_WAVEIN: UInt = 0x3u

const val MM_YAMAHA_GSS_MIDIOUT: UInt = 0x4u

const val MM_YAMAHA_GSS_MIDIIN: UInt = 0x5u

const val MM_YAMAHA_GSS_AUX: UInt = 0x6u

const val MM_YAMAHA_SERIAL_MIDIOUT: UInt = 0x7u

const val MM_YAMAHA_SERIAL_MIDIIN: UInt = 0x8u

const val MM_YAMAHA_OPL3SA_WAVEOUT: UInt = 0x10u

const val MM_YAMAHA_OPL3SA_WAVEIN: UInt = 0x11u

const val MM_YAMAHA_OPL3SA_FMSYNTH: UInt = 0x12u

const val MM_YAMAHA_OPL3SA_YSYNTH: UInt = 0x13u

const val MM_YAMAHA_OPL3SA_MIDIOUT: UInt = 0x14u

const val MM_YAMAHA_OPL3SA_MIDIIN: UInt = 0x15u

const val MM_YAMAHA_OPL3SA_MIXER: UInt = 0x17u

const val MM_YAMAHA_OPL3SA_JOYSTICK: UInt = 0x18u

const val MM_YAMAHA_YMF724LEG_MIDIOUT: UInt = 0x19u

const val MM_YAMAHA_YMF724LEG_MIDIIN: UInt = 0x1au

const val MM_YAMAHA_YMF724_WAVEOUT: UInt = 0x1bu

const val MM_YAMAHA_YMF724_WAVEIN: UInt = 0x1cu

const val MM_YAMAHA_YMF724_MIDIOUT: UInt = 0x1du

const val MM_YAMAHA_YMF724_AUX: UInt = 0x1eu

const val MM_YAMAHA_YMF724_MIXER: UInt = 0x1fu

const val MM_YAMAHA_YMF724LEG_FMSYNTH: UInt = 0x20u

const val MM_YAMAHA_YMF724LEG_MIXER: UInt = 0x21u

const val MM_YAMAHA_SXG_MIDIOUT: UInt = 0x22u

const val MM_YAMAHA_SXG_WAVEOUT: UInt = 0x23u

const val MM_YAMAHA_SXG_MIXER: UInt = 0x24u

const val MM_YAMAHA_ACXG_WAVEIN: UInt = 0x25u

const val MM_YAMAHA_ACXG_WAVEOUT: UInt = 0x26u

const val MM_YAMAHA_ACXG_MIDIOUT: UInt = 0x27u

const val MM_YAMAHA_ACXG_MIXER: UInt = 0x28u

const val MM_YAMAHA_ACXG_AUX: UInt = 0x29u

const val MM_EVEREX_CARRIER: UInt = 0x1u

const val MM_ECHO_SYNTH: UInt = 0x1u

const val MM_ECHO_WAVEOUT: UInt = 0x2u

const val MM_ECHO_WAVEIN: UInt = 0x3u

const val MM_ECHO_MIDIOUT: UInt = 0x4u

const val MM_ECHO_MIDIIN: UInt = 0x5u

const val MM_ECHO_AUX: UInt = 0x6u

const val MM_SIERRA_ARIA_MIDIOUT: UInt = 0x14u

const val MM_SIERRA_ARIA_MIDIIN: UInt = 0x15u

const val MM_SIERRA_ARIA_SYNTH: UInt = 0x16u

const val MM_SIERRA_ARIA_WAVEOUT: UInt = 0x17u

const val MM_SIERRA_ARIA_WAVEIN: UInt = 0x18u

const val MM_SIERRA_ARIA_AUX: UInt = 0x19u

const val MM_SIERRA_ARIA_AUX2: UInt = 0x20u

const val MM_SIERRA_QUARTET_WAVEIN: UInt = 0x50u

const val MM_SIERRA_QUARTET_WAVEOUT: UInt = 0x51u

const val MM_SIERRA_QUARTET_MIDIIN: UInt = 0x52u

const val MM_SIERRA_QUARTET_MIDIOUT: UInt = 0x53u

const val MM_SIERRA_QUARTET_SYNTH: UInt = 0x54u

const val MM_SIERRA_QUARTET_AUX_CD: UInt = 0x55u

const val MM_SIERRA_QUARTET_AUX_LINE: UInt = 0x56u

const val MM_SIERRA_QUARTET_AUX_MODEM: UInt = 0x57u

const val MM_SIERRA_QUARTET_MIXER: UInt = 0x58u

const val MM_CAT_WAVEOUT: UInt = 0x1u

const val MM_DSP_GROUP_TRUESPEECH: UInt = 0x1u

const val MM_MELABS_MIDI2GO: UInt = 0x1u

const val MM_ESS_AMWAVEOUT: UInt = 0x1u

const val MM_ESS_AMWAVEIN: UInt = 0x2u

const val MM_ESS_AMAUX: UInt = 0x3u

const val MM_ESS_AMSYNTH: UInt = 0x4u

const val MM_ESS_AMMIDIOUT: UInt = 0x5u

const val MM_ESS_AMMIDIIN: UInt = 0x6u

const val MM_ESS_MIXER: UInt = 0x7u

const val MM_ESS_AUX_CD: UInt = 0x8u

const val MM_ESS_MPU401_MIDIOUT: UInt = 0x9u

const val MM_ESS_MPU401_MIDIIN: UInt = 0xau

const val MM_ESS_ES488_WAVEOUT: UInt = 0x10u

const val MM_ESS_ES488_WAVEIN: UInt = 0x11u

const val MM_ESS_ES488_MIXER: UInt = 0x12u

const val MM_ESS_ES688_WAVEOUT: UInt = 0x13u

const val MM_ESS_ES688_WAVEIN: UInt = 0x14u

const val MM_ESS_ES688_MIXER: UInt = 0x15u

const val MM_ESS_ES1488_WAVEOUT: UInt = 0x16u

const val MM_ESS_ES1488_WAVEIN: UInt = 0x17u

const val MM_ESS_ES1488_MIXER: UInt = 0x18u

const val MM_ESS_ES1688_WAVEOUT: UInt = 0x19u

const val MM_ESS_ES1688_WAVEIN: UInt = 0x1au

const val MM_ESS_ES1688_MIXER: UInt = 0x1bu

const val MM_ESS_ES1788_WAVEOUT: UInt = 0x1cu

const val MM_ESS_ES1788_WAVEIN: UInt = 0x1du

const val MM_ESS_ES1788_MIXER: UInt = 0x1eu

const val MM_ESS_ES1888_WAVEOUT: UInt = 0x1fu

const val MM_ESS_ES1888_WAVEIN: UInt = 0x20u

const val MM_ESS_ES1888_MIXER: UInt = 0x21u

const val MM_ESS_ES1868_WAVEOUT: UInt = 0x22u

const val MM_ESS_ES1868_WAVEIN: UInt = 0x23u

const val MM_ESS_ES1868_MIXER: UInt = 0x24u

const val MM_ESS_ES1878_WAVEOUT: UInt = 0x25u

const val MM_ESS_ES1878_WAVEIN: UInt = 0x26u

const val MM_ESS_ES1878_MIXER: UInt = 0x27u

const val MM_CANOPUS_ACM_DVREX: UInt = 0x1u

const val MM_EPS_FMSND: UInt = 0x1u

const val MM_TRUEVISION_WAVEIN1: UInt = 0x1u

const val MM_TRUEVISION_WAVEOUT1: UInt = 0x2u

const val MM_AZTECH_MIDIOUT: UInt = 0x3u

const val MM_AZTECH_MIDIIN: UInt = 0x4u

const val MM_AZTECH_WAVEIN: UInt = 0x11u

const val MM_AZTECH_WAVEOUT: UInt = 0x12u

const val MM_AZTECH_FMSYNTH: UInt = 0x14u

const val MM_AZTECH_MIXER: UInt = 0x15u

const val MM_AZTECH_PRO16_WAVEIN: UInt = 0x21u

const val MM_AZTECH_PRO16_WAVEOUT: UInt = 0x22u

const val MM_AZTECH_PRO16_FMSYNTH: UInt = 0x26u

const val MM_AZTECH_DSP16_WAVEIN: UInt = 0x41u

const val MM_AZTECH_DSP16_WAVEOUT: UInt = 0x42u

const val MM_AZTECH_DSP16_FMSYNTH: UInt = 0x44u

const val MM_AZTECH_DSP16_WAVESYNTH: UInt = 0x46u

const val MM_AZTECH_NOVA16_WAVEIN: UInt = 0x47u

const val MM_AZTECH_NOVA16_WAVEOUT: UInt = 0x48u

const val MM_AZTECH_NOVA16_MIXER: UInt = 0x49u

const val MM_AZTECH_WASH16_WAVEIN: UInt = 0x4au

const val MM_AZTECH_WASH16_WAVEOUT: UInt = 0x4bu

const val MM_AZTECH_WASH16_MIXER: UInt = 0x4cu

const val MM_AZTECH_AUX_CD: UInt = 0x191u

const val MM_AZTECH_AUX_LINE: UInt = 0x192u

const val MM_AZTECH_AUX_MIC: UInt = 0x193u

const val MM_AZTECH_AUX: UInt = 0x194u

const val MM_VIDEOLOGIC_MSWAVEIN: UInt = 0x1u

const val MM_VIDEOLOGIC_MSWAVEOUT: UInt = 0x2u

const val MM_KORG_PCIF_MIDIOUT: UInt = 0x1u

const val MM_KORG_PCIF_MIDIIN: UInt = 0x2u

const val MM_KORG_1212IO_MSWAVEIN: UInt = 0x3u

const val MM_KORG_1212IO_MSWAVEOUT: UInt = 0x4u

const val MM_APT_ACE100CD: UInt = 0x1u

const val MM_ICS_WAVEDECK_WAVEOUT: UInt = 0x1u

const val MM_ICS_WAVEDECK_WAVEIN: UInt = 0x2u

const val MM_ICS_WAVEDECK_MIXER: UInt = 0x3u

const val MM_ICS_WAVEDECK_AUX: UInt = 0x4u

const val MM_ICS_WAVEDECK_SYNTH: UInt = 0x5u

const val MM_ICS_WAVEDEC_SB_WAVEOUT: UInt = 0x6u

const val MM_ICS_WAVEDEC_SB_WAVEIN: UInt = 0x7u

const val MM_ICS_WAVEDEC_SB_FM_MIDIOUT: UInt = 0x8u

const val MM_ICS_WAVEDEC_SB_MPU401_MIDIOUT: UInt = 0x9u

const val MM_ICS_WAVEDEC_SB_MPU401_MIDIIN: UInt = 0xau

const val MM_ICS_WAVEDEC_SB_MIXER: UInt = 0xbu

const val MM_ICS_WAVEDEC_SB_AUX: UInt = 0xcu

const val MM_ICS_2115_LITE_MIDIOUT: UInt = 0xdu

const val MM_ICS_2120_LITE_MIDIOUT: UInt = 0xeu

const val MM_ITERATEDSYS_FUFCODEC: UInt = 0x1u

const val MM_METHEUS_ZIPPER: UInt = 0x1u

const val MM_WINNOV_CAVIAR_WAVEIN: UInt = 0x1u

const val MM_WINNOV_CAVIAR_WAVEOUT: UInt = 0x2u

const val MM_WINNOV_CAVIAR_VIDC: UInt = 0x3u

const val MM_WINNOV_CAVIAR_CHAMPAGNE: UInt = 0x4u

const val MM_WINNOV_CAVIAR_YUV8: UInt = 0x5u

const val MM_NCR_BA_WAVEIN: UInt = 0x1u

const val MM_NCR_BA_WAVEOUT: UInt = 0x2u

const val MM_NCR_BA_SYNTH: UInt = 0x3u

const val MM_NCR_BA_AUX: UInt = 0x4u

const val MM_NCR_BA_MIXER: UInt = 0x5u

const val MM_AST_MODEMWAVE_WAVEIN: UInt = 0xdu

const val MM_AST_MODEMWAVE_WAVEOUT: UInt = 0xeu

const val MM_WILLOWPOND_FMSYNTH_STEREO: UInt = 0x14u

const val MM_WILLOWPOND_MPU401: UInt = 0x15u

const val MM_WILLOWPOND_SNDPORT_WAVEIN: UInt = 0x64u

const val MM_WILLOWPOND_SNDPORT_WAVEOUT: UInt = 0x65u

const val MM_WILLOWPOND_SNDPORT_MIXER: UInt = 0x66u

const val MM_WILLOWPOND_SNDPORT_AUX: UInt = 0x67u

const val MM_WILLOWPOND_PH_WAVEIN: UInt = 0x68u

const val MM_WILLOWPOND_PH_WAVEOUT: UInt = 0x69u

const val MM_WILLOWPOND_PH_MIXER: UInt = 0x6au

const val MM_WILLOWPOND_PH_AUX: UInt = 0x6bu

const val MM_WILLOPOND_SNDCOMM_WAVEIN: UInt = 0x6cu

const val MM_WILLOWPOND_SNDCOMM_WAVEOUT: UInt = 0x6du

const val MM_WILLOWPOND_SNDCOMM_MIXER: UInt = 0x6eu

const val MM_WILLOWPOND_SNDCOMM_AUX: UInt = 0x6fu

const val MM_WILLOWPOND_GENERIC_WAVEIN: UInt = 0x70u

const val MM_WILLOWPOND_GENERIC_WAVEOUT: UInt = 0x71u

const val MM_WILLOWPOND_GENERIC_MIXER: UInt = 0x72u

const val MM_WILLOWPOND_GENERIC_AUX: UInt = 0x73u

const val MM_VITEC_VMAKER: UInt = 0x1u

const val MM_VITEC_VMPRO: UInt = 0x2u

const val MM_MOSCOM_VPC2400_IN: UInt = 0x1u

const val MM_MOSCOM_VPC2400_OUT: UInt = 0x2u

const val MM_SILICONSOFT_SC1_WAVEIN: UInt = 0x1u

const val MM_SILICONSOFT_SC1_WAVEOUT: UInt = 0x2u

const val MM_SILICONSOFT_SC2_WAVEIN: UInt = 0x3u

const val MM_SILICONSOFT_SC2_WAVEOUT: UInt = 0x4u

const val MM_SILICONSOFT_SOUNDJR2_WAVEOUT: UInt = 0x5u

const val MM_SILICONSOFT_SOUNDJR2PR_WAVEIN: UInt = 0x6u

const val MM_SILICONSOFT_SOUNDJR2PR_WAVEOUT: UInt = 0x7u

const val MM_SILICONSOFT_SOUNDJR3_WAVEOUT: UInt = 0x8u

const val MM_TTEWS_WAVEIN: UInt = 0x1u

const val MM_TTEWS_WAVEOUT: UInt = 0x2u

const val MM_TTEWS_MIDIIN: UInt = 0x3u

const val MM_TTEWS_MIDIOUT: UInt = 0x4u

const val MM_TTEWS_MIDISYNTH: UInt = 0x5u

const val MM_TTEWS_MIDIMONITOR: UInt = 0x6u

const val MM_TTEWS_VMIDIIN: UInt = 0x7u

const val MM_TTEWS_VMIDIOUT: UInt = 0x8u

const val MM_TTEWS_AUX: UInt = 0x9u

const val MM_TTEWS_MIXER: UInt = 0xau

const val MM_MEDIASONIC_ACM_G723: UInt = 0x1u

const val MM_MEDIASONIC_ICOM: UInt = 0x2u

const val MM_ICOM_WAVEIN: UInt = 0x3u

const val MM_ICOM_WAVEOUT: UInt = 0x4u

const val MM_ICOM_MIXER: UInt = 0x5u

const val MM_ICOM_AUX: UInt = 0x6u

const val MM_ICOM_LINE: UInt = 0x7u

const val MM_SANYO_ACM_LD_ADPCM: UInt = 0x1u

const val MM_AHEAD_MULTISOUND: UInt = 0x1u

const val MM_AHEAD_SOUNDBLASTER: UInt = 0x2u

const val MM_AHEAD_PROAUDIO: UInt = 0x3u

const val MM_AHEAD_GENERIC: UInt = 0x4u

const val MM_OLIVETTI_WAVEIN: UInt = 0x1u

const val MM_OLIVETTI_WAVEOUT: UInt = 0x2u

const val MM_OLIVETTI_MIXER: UInt = 0x3u

const val MM_OLIVETTI_AUX: UInt = 0x4u

const val MM_OLIVETTI_MIDIIN: UInt = 0x5u

const val MM_OLIVETTI_MIDIOUT: UInt = 0x6u

const val MM_OLIVETTI_SYNTH: UInt = 0x7u

const val MM_OLIVETTI_JOYSTICK: UInt = 0x8u

const val MM_OLIVETTI_ACM_GSM: UInt = 0x9u

const val MM_OLIVETTI_ACM_ADPCM: UInt = 0xau

const val MM_OLIVETTI_ACM_CELP: UInt = 0xbu

const val MM_OLIVETTI_ACM_SBC: UInt = 0xcu

const val MM_OLIVETTI_ACM_OPR: UInt = 0xdu

const val MM_IOMAGIC_TEMPO_WAVEOUT: UInt = 0x1u

const val MM_IOMAGIC_TEMPO_WAVEIN: UInt = 0x2u

const val MM_IOMAGIC_TEMPO_SYNTH: UInt = 0x3u

const val MM_IOMAGIC_TEMPO_MIDIOUT: UInt = 0x4u

const val MM_IOMAGIC_TEMPO_MXDOUT: UInt = 0x5u

const val MM_IOMAGIC_TEMPO_AUXOUT: UInt = 0x6u

const val MM_MATSUSHITA_WAVEIN: UInt = 0x1u

const val MM_MATSUSHITA_WAVEOUT: UInt = 0x2u

const val MM_MATSUSHITA_FMSYNTH_STEREO: UInt = 0x3u

const val MM_MATSUSHITA_MIXER: UInt = 0x4u

const val MM_MATSUSHITA_AUX: UInt = 0x5u

const val MM_NEWMEDIA_WAVJAMMER: UInt = 0x1u

const val MM_LYRRUS_BRIDGE_GUITAR: UInt = 0x1u

const val MM_OPTI_M16_FMSYNTH_STEREO: UInt = 0x1u

const val MM_OPTI_M16_MIDIIN: UInt = 0x2u

const val MM_OPTI_M16_MIDIOUT: UInt = 0x3u

const val MM_OPTI_M16_WAVEIN: UInt = 0x4u

const val MM_OPTI_M16_WAVEOUT: UInt = 0x5u

const val MM_OPTI_M16_MIXER: UInt = 0x6u

const val MM_OPTI_M16_AUX: UInt = 0x7u

const val MM_OPTI_P16_FMSYNTH_STEREO: UInt = 0x10u

const val MM_OPTI_P16_MIDIIN: UInt = 0x11u

const val MM_OPTI_P16_MIDIOUT: UInt = 0x12u

const val MM_OPTI_P16_WAVEIN: UInt = 0x13u

const val MM_OPTI_P16_WAVEOUT: UInt = 0x14u

const val MM_OPTI_P16_MIXER: UInt = 0x15u

const val MM_OPTI_P16_AUX: UInt = 0x16u

const val MM_OPTI_M32_WAVEIN: UInt = 0x20u

const val MM_OPTI_M32_WAVEOUT: UInt = 0x21u

const val MM_OPTI_M32_MIDIIN: UInt = 0x22u

const val MM_OPTI_M32_MIDIOUT: UInt = 0x23u

const val MM_OPTI_M32_SYNTH_STEREO: UInt = 0x24u

const val MM_OPTI_M32_MIXER: UInt = 0x25u

const val MM_OPTI_M32_AUX: UInt = 0x26u

const val MM_COMPAQ_BB_WAVEIN: UInt = 0x1u

const val MM_COMPAQ_BB_WAVEOUT: UInt = 0x2u

const val MM_COMPAQ_BB_WAVEAUX: UInt = 0x3u

const val MM_MPTUS_SPWAVEOUT: UInt = 0x1u

const val MM_LERNOUT_ANDHAUSPIE_LHCODECACM: UInt = 0x1u

const val MM_DIGITAL_AV320_WAVEIN: UInt = 0x1u

const val MM_DIGITAL_AV320_WAVEOUT: UInt = 0x2u

const val MM_DIGITAL_ACM_G723: UInt = 0x3u

const val MM_DIGITAL_ICM_H263: UInt = 0x4u

const val MM_DIGITAL_ICM_H261: UInt = 0x5u

const val MM_MOTU_MTP_MIDIOUT_ALL: UInt = 0x64u

const val MM_MOTU_MTP_MIDIIN_1: UInt = 0x65u

const val MM_MOTU_MTP_MIDIOUT_1: UInt = 0x65u

const val MM_MOTU_MTP_MIDIIN_2: UInt = 0x66u

const val MM_MOTU_MTP_MIDIOUT_2: UInt = 0x66u

const val MM_MOTU_MTP_MIDIIN_3: UInt = 0x67u

const val MM_MOTU_MTP_MIDIOUT_3: UInt = 0x67u

const val MM_MOTU_MTP_MIDIIN_4: UInt = 0x68u

const val MM_MOTU_MTP_MIDIOUT_4: UInt = 0x68u

const val MM_MOTU_MTP_MIDIIN_5: UInt = 0x69u

const val MM_MOTU_MTP_MIDIOUT_5: UInt = 0x69u

const val MM_MOTU_MTP_MIDIIN_6: UInt = 0x6au

const val MM_MOTU_MTP_MIDIOUT_6: UInt = 0x6au

const val MM_MOTU_MTP_MIDIIN_7: UInt = 0x6bu

const val MM_MOTU_MTP_MIDIOUT_7: UInt = 0x6bu

const val MM_MOTU_MTP_MIDIIN_8: UInt = 0x6cu

const val MM_MOTU_MTP_MIDIOUT_8: UInt = 0x6cu

const val MM_MOTU_MTPII_MIDIOUT_ALL: UInt = 0xc8u

const val MM_MOTU_MTPII_MIDIIN_SYNC: UInt = 0xc8u

const val MM_MOTU_MTPII_MIDIIN_1: UInt = 0xc9u

const val MM_MOTU_MTPII_MIDIOUT_1: UInt = 0xc9u

const val MM_MOTU_MTPII_MIDIIN_2: UInt = 0xcau

const val MM_MOTU_MTPII_MIDIOUT_2: UInt = 0xcau

const val MM_MOTU_MTPII_MIDIIN_3: UInt = 0xcbu

const val MM_MOTU_MTPII_MIDIOUT_3: UInt = 0xcbu

const val MM_MOTU_MTPII_MIDIIN_4: UInt = 0xccu

const val MM_MOTU_MTPII_MIDIOUT_4: UInt = 0xccu

const val MM_MOTU_MTPII_MIDIIN_5: UInt = 0xcdu

const val MM_MOTU_MTPII_MIDIOUT_5: UInt = 0xcdu

const val MM_MOTU_MTPII_MIDIIN_6: UInt = 0xceu

const val MM_MOTU_MTPII_MIDIOUT_6: UInt = 0xceu

const val MM_MOTU_MTPII_MIDIIN_7: UInt = 0xcfu

const val MM_MOTU_MTPII_MIDIOUT_7: UInt = 0xcfu

const val MM_MOTU_MTPII_MIDIIN_8: UInt = 0xd0u

const val MM_MOTU_MTPII_MIDIOUT_8: UInt = 0xd0u

const val MM_MOTU_MTPII_NET_MIDIIN_1: UInt = 0xd1u

const val MM_MOTU_MTPII_NET_MIDIOUT_1: UInt = 0xd1u

const val MM_MOTU_MTPII_NET_MIDIIN_2: UInt = 0xd2u

const val MM_MOTU_MTPII_NET_MIDIOUT_2: UInt = 0xd2u

const val MM_MOTU_MTPII_NET_MIDIIN_3: UInt = 0xd3u

const val MM_MOTU_MTPII_NET_MIDIOUT_3: UInt = 0xd3u

const val MM_MOTU_MTPII_NET_MIDIIN_4: UInt = 0xd4u

const val MM_MOTU_MTPII_NET_MIDIOUT_4: UInt = 0xd4u

const val MM_MOTU_MTPII_NET_MIDIIN_5: UInt = 0xd5u

const val MM_MOTU_MTPII_NET_MIDIOUT_5: UInt = 0xd5u

const val MM_MOTU_MTPII_NET_MIDIIN_6: UInt = 0xd6u

const val MM_MOTU_MTPII_NET_MIDIOUT_6: UInt = 0xd6u

const val MM_MOTU_MTPII_NET_MIDIIN_7: UInt = 0xd7u

const val MM_MOTU_MTPII_NET_MIDIOUT_7: UInt = 0xd7u

const val MM_MOTU_MTPII_NET_MIDIIN_8: UInt = 0xd8u

const val MM_MOTU_MTPII_NET_MIDIOUT_8: UInt = 0xd8u

const val MM_MOTU_MXP_MIDIIN_MIDIOUT_ALL: UInt = 0x12cu

const val MM_MOTU_MXP_MIDIIN_SYNC: UInt = 0x12cu

const val MM_MOTU_MXP_MIDIIN_MIDIIN_1: UInt = 0x12du

const val MM_MOTU_MXP_MIDIIN_MIDIOUT_1: UInt = 0x12du

const val MM_MOTU_MXP_MIDIIN_MIDIIN_2: UInt = 0x12eu

const val MM_MOTU_MXP_MIDIIN_MIDIOUT_2: UInt = 0x12eu

const val MM_MOTU_MXP_MIDIIN_MIDIIN_3: UInt = 0x12fu

const val MM_MOTU_MXP_MIDIIN_MIDIOUT_3: UInt = 0x12fu

const val MM_MOTU_MXP_MIDIIN_MIDIIN_4: UInt = 0x130u

const val MM_MOTU_MXP_MIDIIN_MIDIOUT_4: UInt = 0x130u

const val MM_MOTU_MXP_MIDIIN_MIDIIN_5: UInt = 0x131u

const val MM_MOTU_MXP_MIDIIN_MIDIOUT_5: UInt = 0x131u

const val MM_MOTU_MXP_MIDIIN_MIDIIN_6: UInt = 0x132u

const val MM_MOTU_MXP_MIDIIN_MIDIOUT_6: UInt = 0x132u

const val MM_MOTU_MXPMPU_MIDIOUT_ALL: UInt = 0x190u

const val MM_MOTU_MXPMPU_MIDIIN_SYNC: UInt = 0x190u

const val MM_MOTU_MXPMPU_MIDIIN_1: UInt = 0x191u

const val MM_MOTU_MXPMPU_MIDIOUT_1: UInt = 0x191u

const val MM_MOTU_MXPMPU_MIDIIN_2: UInt = 0x192u

const val MM_MOTU_MXPMPU_MIDIOUT_2: UInt = 0x192u

const val MM_MOTU_MXPMPU_MIDIIN_3: UInt = 0x193u

const val MM_MOTU_MXPMPU_MIDIOUT_3: UInt = 0x193u

const val MM_MOTU_MXPMPU_MIDIIN_4: UInt = 0x194u

const val MM_MOTU_MXPMPU_MIDIOUT_4: UInt = 0x194u

const val MM_MOTU_MXPMPU_MIDIIN_5: UInt = 0x195u

const val MM_MOTU_MXPMPU_MIDIOUT_5: UInt = 0x195u

const val MM_MOTU_MXPMPU_MIDIIN_6: UInt = 0x196u

const val MM_MOTU_MXPMPU_MIDIOUT_6: UInt = 0x196u

const val MM_MOTU_MXN_MIDIOUT_ALL: UInt = 0x1f4u

const val MM_MOTU_MXN_MIDIIN_SYNC: UInt = 0x1f4u

const val MM_MOTU_MXN_MIDIIN_1: UInt = 0x1f5u

const val MM_MOTU_MXN_MIDIOUT_1: UInt = 0x1f5u

const val MM_MOTU_MXN_MIDIIN_2: UInt = 0x1f6u

const val MM_MOTU_MXN_MIDIOUT_2: UInt = 0x1f6u

const val MM_MOTU_MXN_MIDIIN_3: UInt = 0x1f7u

const val MM_MOTU_MXN_MIDIOUT_3: UInt = 0x1f7u

const val MM_MOTU_MXN_MIDIIN_4: UInt = 0x1f8u

const val MM_MOTU_MXN_MIDIOUT_4: UInt = 0x1f8u

const val MM_MOTU_FLYER_MIDI_IN_SYNC: UInt = 0x258u

const val MM_MOTU_FLYER_MIDI_IN_A: UInt = 0x259u

const val MM_MOTU_FLYER_MIDI_OUT_A: UInt = 0x259u

const val MM_MOTU_FLYER_MIDI_IN_B: UInt = 0x25au

const val MM_MOTU_FLYER_MIDI_OUT_B: UInt = 0x25au

const val MM_MOTU_PKX_MIDI_IN_SYNC: UInt = 0x2bcu

const val MM_MOTU_PKX_MIDI_IN_A: UInt = 0x2bdu

const val MM_MOTU_PKX_MIDI_OUT_A: UInt = 0x2bdu

const val MM_MOTU_PKX_MIDI_IN_B: UInt = 0x2beu

const val MM_MOTU_PKX_MIDI_OUT_B: UInt = 0x2beu

const val MM_MOTU_DTX_MIDI_IN_SYNC: UInt = 0x320u

const val MM_MOTU_DTX_MIDI_IN_A: UInt = 0x321u

const val MM_MOTU_DTX_MIDI_OUT_A: UInt = 0x321u

const val MM_MOTU_DTX_MIDI_IN_B: UInt = 0x322u

const val MM_MOTU_DTX_MIDI_OUT_B: UInt = 0x322u

const val MM_MOTU_MTPAV_MIDIOUT_ALL: UInt = 0x384u

const val MM_MOTU_MTPAV_MIDIIN_SYNC: UInt = 0x384u

const val MM_MOTU_MTPAV_MIDIIN_1: UInt = 0x385u

const val MM_MOTU_MTPAV_MIDIOUT_1: UInt = 0x385u

const val MM_MOTU_MTPAV_MIDIIN_2: UInt = 0x386u

const val MM_MOTU_MTPAV_MIDIOUT_2: UInt = 0x386u

const val MM_MOTU_MTPAV_MIDIIN_3: UInt = 0x387u

const val MM_MOTU_MTPAV_MIDIOUT_3: UInt = 0x387u

const val MM_MOTU_MTPAV_MIDIIN_4: UInt = 0x388u

const val MM_MOTU_MTPAV_MIDIOUT_4: UInt = 0x388u

const val MM_MOTU_MTPAV_MIDIIN_5: UInt = 0x389u

const val MM_MOTU_MTPAV_MIDIOUT_5: UInt = 0x389u

const val MM_MOTU_MTPAV_MIDIIN_6: UInt = 0x38au

const val MM_MOTU_MTPAV_MIDIOUT_6: UInt = 0x38au

const val MM_MOTU_MTPAV_MIDIIN_7: UInt = 0x38bu

const val MM_MOTU_MTPAV_MIDIOUT_7: UInt = 0x38bu

const val MM_MOTU_MTPAV_MIDIIN_8: UInt = 0x38cu

const val MM_MOTU_MTPAV_MIDIOUT_8: UInt = 0x38cu

const val MM_MOTU_MTPAV_NET_MIDIIN_1: UInt = 0x38du

const val MM_MOTU_MTPAV_NET_MIDIOUT_1: UInt = 0x38du

const val MM_MOTU_MTPAV_NET_MIDIIN_2: UInt = 0x38eu

const val MM_MOTU_MTPAV_NET_MIDIOUT_2: UInt = 0x38eu

const val MM_MOTU_MTPAV_NET_MIDIIN_3: UInt = 0x38fu

const val MM_MOTU_MTPAV_NET_MIDIOUT_3: UInt = 0x38fu

const val MM_MOTU_MTPAV_NET_MIDIIN_4: UInt = 0x390u

const val MM_MOTU_MTPAV_NET_MIDIOUT_4: UInt = 0x390u

const val MM_MOTU_MTPAV_NET_MIDIIN_5: UInt = 0x391u

const val MM_MOTU_MTPAV_NET_MIDIOUT_5: UInt = 0x391u

const val MM_MOTU_MTPAV_NET_MIDIIN_6: UInt = 0x392u

const val MM_MOTU_MTPAV_NET_MIDIOUT_6: UInt = 0x392u

const val MM_MOTU_MTPAV_NET_MIDIIN_7: UInt = 0x393u

const val MM_MOTU_MTPAV_NET_MIDIOUT_7: UInt = 0x393u

const val MM_MOTU_MTPAV_NET_MIDIIN_8: UInt = 0x394u

const val MM_MOTU_MTPAV_NET_MIDIOUT_8: UInt = 0x394u

const val MM_MOTU_MTPAV_MIDIIN_ADAT: UInt = 0x395u

const val MM_MOTU_MTPAV_MIDIOUT_ADAT: UInt = 0x395u

const val MM_MOTU_MXPXT_MIDIIN_SYNC: UInt = 0x3e8u

const val MM_MOTU_MXPXT_MIDIOUT_ALL: UInt = 0x3e8u

const val MM_MOTU_MXPXT_MIDIIN_1: UInt = 0x3e9u

const val MM_MOTU_MXPXT_MIDIOUT_1: UInt = 0x3e9u

const val MM_MOTU_MXPXT_MIDIOUT_2: UInt = 0x3eau

const val MM_MOTU_MXPXT_MIDIIN_2: UInt = 0x3eau

const val MM_MOTU_MXPXT_MIDIIN_3: UInt = 0x3ebu

const val MM_MOTU_MXPXT_MIDIOUT_3: UInt = 0x3ebu

const val MM_MOTU_MXPXT_MIDIIN_4: UInt = 0x3ecu

const val MM_MOTU_MXPXT_MIDIOUT_4: UInt = 0x3ecu

const val MM_MOTU_MXPXT_MIDIIN_5: UInt = 0x3edu

const val MM_MOTU_MXPXT_MIDIOUT_5: UInt = 0x3edu

const val MM_MOTU_MXPXT_MIDIOUT_6: UInt = 0x3eeu

const val MM_MOTU_MXPXT_MIDIIN_6: UInt = 0x3eeu

const val MM_MOTU_MXPXT_MIDIOUT_7: UInt = 0x3efu

const val MM_MOTU_MXPXT_MIDIIN_7: UInt = 0x3efu

const val MM_MOTU_MXPXT_MIDIOUT_8: UInt = 0x3f0u

const val MM_MOTU_MXPXT_MIDIIN_8: UInt = 0x3f0u

const val MM_WORKBIT_MIXER: UInt = 0x1u

const val MM_WORKBIT_WAVEOUT: UInt = 0x2u

const val MM_WORKBIT_WAVEIN: UInt = 0x3u

const val MM_WORKBIT_MIDIIN: UInt = 0x4u

const val MM_WORKBIT_MIDIOUT: UInt = 0x5u

const val MM_WORKBIT_FMSYNTH: UInt = 0x6u

const val MM_WORKBIT_AUX: UInt = 0x7u

const val MM_WORKBIT_JOYSTICK: UInt = 0x8u

const val MM_OSITECH_TRUMPCARD: UInt = 0x1u

const val MM_MIRO_MOVIEPRO: UInt = 0x1u

const val MM_MIRO_VIDEOD1: UInt = 0x2u

const val MM_MIRO_VIDEODC1TV: UInt = 0x3u

const val MM_MIRO_VIDEOTD: UInt = 0x4u

const val MM_MIRO_DC30_WAVEOUT: UInt = 0x5u

const val MM_MIRO_DC30_WAVEIN: UInt = 0x6u

const val MM_MIRO_DC30_MIX: UInt = 0x7u

const val MM_ISOLUTION_PASCAL: UInt = 0x1u

const val MM_VOICEMIXER: UInt = 0x1u

const val ROCKWELL_WA1_WAVEIN: UInt = 0x64u

const val ROCKWELL_WA1_WAVEOUT: UInt = 0x65u

const val ROCKWELL_WA1_SYNTH: UInt = 0x66u

const val ROCKWELL_WA1_MIXER: UInt = 0x67u

const val ROCKWELL_WA1_MPU401_IN: UInt = 0x68u

const val ROCKWELL_WA1_MPU401_OUT: UInt = 0x69u

const val ROCKWELL_WA2_WAVEIN: UInt = 0xc8u

const val ROCKWELL_WA2_WAVEOUT: UInt = 0xc9u

const val ROCKWELL_WA2_SYNTH: UInt = 0xcau

const val ROCKWELL_WA2_MIXER: UInt = 0xcbu

const val ROCKWELL_WA2_MPU401_IN: UInt = 0xccu

const val ROCKWELL_WA2_MPU401_OUT: UInt = 0xcdu

const val MM_VOXWARE_CODEC: UInt = 0x1u

const val MM_NORTEL_MPXAC_WAVEIN: UInt = 0x1u

const val MM_NORTEL_MPXAC_WAVEOUT: UInt = 0x2u

const val MM_ADDX_PCTV_DIGITALMIX: UInt = 0x1u

const val MM_ADDX_PCTV_WAVEIN: UInt = 0x2u

const val MM_ADDX_PCTV_WAVEOUT: UInt = 0x3u

const val MM_ADDX_PCTV_MIXER: UInt = 0x4u

const val MM_ADDX_PCTV_AUX_CD: UInt = 0x5u

const val MM_ADDX_PCTV_AUX_LINE: UInt = 0x6u

const val MM_WILDCAT_AUTOSCOREMIDIIN: UInt = 0x1u

const val MM_RHETOREX_WAVEIN: UInt = 0x1u

const val MM_RHETOREX_WAVEOUT: UInt = 0x2u

const val MM_BTV_WAVEIN: UInt = 0x1u

const val MM_BTV_WAVEOUT: UInt = 0x2u

const val MM_BTV_MIDIIN: UInt = 0x3u

const val MM_BTV_MIDIOUT: UInt = 0x4u

const val MM_BTV_MIDISYNTH: UInt = 0x5u

const val MM_BTV_AUX_LINE: UInt = 0x6u

const val MM_BTV_AUX_MIC: UInt = 0x7u

const val MM_BTV_AUX_CD: UInt = 0x8u

const val MM_BTV_DIGITALIN: UInt = 0x9u

const val MM_BTV_DIGITALOUT: UInt = 0xau

const val MM_BTV_MIDIWAVESTREAM: UInt = 0xbu

const val MM_BTV_MIXER: UInt = 0xcu

const val MM_ENSONIQ_SOUNDSCAPE: UInt = 0x10u

const val MM_SOUNDSCAPE_WAVEOUT: UInt = 0x11u

const val MM_SOUNDSCAPE_WAVEOUT_AUX: UInt = 0x12u

const val MM_SOUNDSCAPE_WAVEIN: UInt = 0x13u

const val MM_SOUNDSCAPE_MIDIOUT: UInt = 0x14u

const val MM_SOUNDSCAPE_MIDIIN: UInt = 0x15u

const val MM_SOUNDSCAPE_SYNTH: UInt = 0x16u

const val MM_SOUNDSCAPE_MIXER: UInt = 0x17u

const val MM_SOUNDSCAPE_AUX: UInt = 0x18u

const val MM_NVIDIA_WAVEOUT: UInt = 0x1u

const val MM_NVIDIA_WAVEIN: UInt = 0x2u

const val MM_NVIDIA_MIDIOUT: UInt = 0x3u

const val MM_NVIDIA_MIDIIN: UInt = 0x4u

const val MM_NVIDIA_GAMEPORT: UInt = 0x5u

const val MM_NVIDIA_MIXER: UInt = 0x6u

const val MM_NVIDIA_AUX: UInt = 0x7u

const val MM_OKSORI_BASE: UInt = 0x0u

const val MM_OKSORI_OSR8_WAVEOUT: UInt = 0x1u

const val MM_OKSORI_OSR8_WAVEIN: UInt = 0x2u

const val MM_OKSORI_OSR16_WAVEOUT: UInt = 0x3u

const val MM_OKSORI_OSR16_WAVEIN: UInt = 0x4u

const val MM_OKSORI_FM_OPL4: UInt = 0x5u

const val MM_OKSORI_MIX_MASTER: UInt = 0x6u

const val MM_OKSORI_MIX_WAVE: UInt = 0x7u

const val MM_OKSORI_MIX_FM: UInt = 0x8u

const val MM_OKSORI_MIX_LINE: UInt = 0x9u

const val MM_OKSORI_MIX_CD: UInt = 0xau

const val MM_OKSORI_MIX_MIC: UInt = 0xbu

const val MM_OKSORI_MIX_ECHO: UInt = 0xcu

const val MM_OKSORI_MIX_AUX1: UInt = 0xdu

const val MM_OKSORI_MIX_LINE1: UInt = 0xeu

const val MM_OKSORI_EXT_MIC1: UInt = 0xfu

const val MM_OKSORI_EXT_MIC2: UInt = 0x10u

const val MM_OKSORI_MIDIOUT: UInt = 0x11u

const val MM_OKSORI_MIDIIN: UInt = 0x12u

const val MM_OKSORI_MPEG_CDVISION: UInt = 0x13u

const val MM_DIACOUSTICS_DRUM_ACTION: UInt = 0x1u

const val MM_KAY_ELEMETRICS_CSL: UInt = 0x4300u

const val MM_KAY_ELEMETRICS_CSL_DAT: UInt = 0x4308u

const val MM_KAY_ELEMETRICS_CSL_4CHANNEL: UInt = 0x4309u

const val MM_CRYSTAL_CS4232_WAVEIN: UInt = 0x1u

const val MM_CRYSTAL_CS4232_WAVEOUT: UInt = 0x2u

const val MM_CRYSTAL_CS4232_WAVEMIXER: UInt = 0x3u

const val MM_CRYSTAL_CS4232_WAVEAUX_AUX1: UInt = 0x4u

const val MM_CRYSTAL_CS4232_WAVEAUX_AUX2: UInt = 0x5u

const val MM_CRYSTAL_CS4232_WAVEAUX_LINE: UInt = 0x6u

const val MM_CRYSTAL_CS4232_WAVEAUX_MONO: UInt = 0x7u

const val MM_CRYSTAL_CS4232_WAVEAUX_MASTER: UInt = 0x8u

const val MM_CRYSTAL_CS4232_MIDIIN: UInt = 0x9u

const val MM_CRYSTAL_CS4232_MIDIOUT: UInt = 0xau

const val MM_CRYSTAL_CS4232_INPUTGAIN_AUX1: UInt = 0xdu

const val MM_CRYSTAL_CS4232_INPUTGAIN_LOOP: UInt = 0xeu

const val MM_CRYSTAL_SOUND_FUSION_WAVEIN: UInt = 0x15u

const val MM_CRYSTAL_SOUND_FUSION_WAVEOUT: UInt = 0x16u

const val MM_CRYSTAL_SOUND_FUSION_MIXER: UInt = 0x17u

const val MM_CRYSTAL_SOUND_FUSION_MIDIIN: UInt = 0x18u

const val MM_CRYSTAL_SOUND_FUSION_MIDIOUT: UInt = 0x19u

const val MM_CRYSTAL_SOUND_FUSION_JOYSTICK: UInt = 0x1au

const val MM_QUARTERDECK_LHWAVEIN: UInt = 0x0u

const val MM_QUARTERDECK_LHWAVEOUT: UInt = 0x1u

const val MM_TDK_MW_MIDI_SYNTH: UInt = 0x1u

const val MM_TDK_MW_MIDI_IN: UInt = 0x2u

const val MM_TDK_MW_MIDI_OUT: UInt = 0x3u

const val MM_TDK_MW_WAVE_IN: UInt = 0x4u

const val MM_TDK_MW_WAVE_OUT: UInt = 0x5u

const val MM_TDK_MW_AUX: UInt = 0x6u

const val MM_TDK_MW_MIXER: UInt = 0xau

const val MM_TDK_MW_AUX_MASTER: UInt = 0x64u

const val MM_TDK_MW_AUX_BASS: UInt = 0x65u

const val MM_TDK_MW_AUX_TREBLE: UInt = 0x66u

const val MM_TDK_MW_AUX_MIDI_VOL: UInt = 0x67u

const val MM_TDK_MW_AUX_WAVE_VOL: UInt = 0x68u

const val MM_TDK_MW_AUX_WAVE_RVB: UInt = 0x69u

const val MM_TDK_MW_AUX_WAVE_CHR: UInt = 0x6au

const val MM_TDK_MW_AUX_VOL: UInt = 0x6bu

const val MM_TDK_MW_AUX_RVB: UInt = 0x6cu

const val MM_TDK_MW_AUX_CHR: UInt = 0x6du

const val MM_DIGITAL_AUDIO_LABS_TC: UInt = 0x1u

const val MM_DIGITAL_AUDIO_LABS_DOC: UInt = 0x2u

const val MM_DIGITAL_AUDIO_LABS_V8: UInt = 0x10u

const val MM_DIGITAL_AUDIO_LABS_CPRO: UInt = 0x11u

const val MM_DIGITAL_AUDIO_LABS_VP: UInt = 0x12u

const val MM_DIGITAL_AUDIO_LABS_CDLX: UInt = 0x13u

const val MM_DIGITAL_AUDIO_LABS_CTDIF: UInt = 0x14u

const val MM_SEERSYS_SEERSYNTH: UInt = 0x1u

const val MM_SEERSYS_SEERWAVE: UInt = 0x2u

const val MM_SEERSYS_SEERMIX: UInt = 0x3u

const val MM_SEERSYS_WAVESYNTH: UInt = 0x4u

const val MM_SEERSYS_WAVESYNTH_WG: UInt = 0x5u

const val MM_SEERSYS_REALITY: UInt = 0x6u

const val MM_OSPREY_1000WAVEIN: UInt = 0x1u

const val MM_OSPREY_1000WAVEOUT: UInt = 0x2u

const val MM_SOUNDESIGNS_WAVEIN: UInt = 0x1u

const val MM_SOUNDESIGNS_WAVEOUT: UInt = 0x2u

const val MM_SSP_SNDFESWAVEIN: UInt = 0x1u

const val MM_SSP_SNDFESWAVEOUT: UInt = 0x2u

const val MM_SSP_SNDFESMIDIIN: UInt = 0x3u

const val MM_SSP_SNDFESMIDIOUT: UInt = 0x4u

const val MM_SSP_SNDFESSYNTH: UInt = 0x5u

const val MM_SSP_SNDFESMIX: UInt = 0x6u

const val MM_SSP_SNDFESAUX: UInt = 0x7u

const val MM_ECS_AADF_MIDI_IN: UInt = 0xau

const val MM_ECS_AADF_MIDI_OUT: UInt = 0xbu

const val MM_ECS_AADF_WAVE2MIDI_IN: UInt = 0xcu

const val MM_AMD_INTERWAVE_WAVEIN: UInt = 0x1u

const val MM_AMD_INTERWAVE_WAVEOUT: UInt = 0x2u

const val MM_AMD_INTERWAVE_SYNTH: UInt = 0x3u

const val MM_AMD_INTERWAVE_MIXER1: UInt = 0x4u

const val MM_AMD_INTERWAVE_MIXER2: UInt = 0x5u

const val MM_AMD_INTERWAVE_JOYSTICK: UInt = 0x6u

const val MM_AMD_INTERWAVE_EX_CD: UInt = 0x7u

const val MM_AMD_INTERWAVE_MIDIIN: UInt = 0x8u

const val MM_AMD_INTERWAVE_MIDIOUT: UInt = 0x9u

const val MM_AMD_INTERWAVE_AUX1: UInt = 0xau

const val MM_AMD_INTERWAVE_AUX2: UInt = 0xbu

const val MM_AMD_INTERWAVE_AUX_MIC: UInt = 0xcu

const val MM_AMD_INTERWAVE_AUX_CD: UInt = 0xdu

const val MM_AMD_INTERWAVE_MONO_IN: UInt = 0xeu

const val MM_AMD_INTERWAVE_MONO_OUT: UInt = 0xfu

const val MM_AMD_INTERWAVE_EX_TELEPHONY: UInt = 0x10u

const val MM_AMD_INTERWAVE_WAVEOUT_BASE: UInt = 0x11u

const val MM_AMD_INTERWAVE_WAVEOUT_TREBLE: UInt = 0x12u

const val MM_AMD_INTERWAVE_STEREO_ENHANCED: UInt = 0x13u

const val MM_COREDYNAMICS_DYNAMIXHR: UInt = 0x1u

const val MM_COREDYNAMICS_DYNASONIX_SYNTH: UInt = 0x2u

const val MM_COREDYNAMICS_DYNASONIX_MIDI_IN: UInt = 0x3u

const val MM_COREDYNAMICS_DYNASONIX_MIDI_OUT: UInt = 0x4u

const val MM_COREDYNAMICS_DYNASONIX_WAVE_IN: UInt = 0x5u

const val MM_COREDYNAMICS_DYNASONIX_WAVE_OUT: UInt = 0x6u

const val MM_COREDYNAMICS_DYNASONIX_AUDIO_IN: UInt = 0x7u

const val MM_COREDYNAMICS_DYNASONIX_AUDIO_OUT: UInt = 0x8u

const val MM_COREDYNAMICS_DYNAGRAFX_VGA: UInt = 0x9u

const val MM_COREDYNAMICS_DYNAGRAFX_WAVE_IN: UInt = 0xau

const val MM_COREDYNAMICS_DYNAGRAFX_WAVE_OUT: UInt = 0xbu

const val MM_CANAM_CBXWAVEOUT: UInt = 0x1u

const val MM_CANAM_CBXWAVEIN: UInt = 0x2u

const val MM_SOFTSOUND_CODEC: UInt = 0x1u

const val MM_NORRIS_VOICELINK: UInt = 0x1u

const val MM_DDD_MIDILINK_MIDIIN: UInt = 0x1u

const val MM_DDD_MIDILINK_MIDIOUT: UInt = 0x2u

const val MM_EUPHONICS_AUX_CD: UInt = 0x1u

const val MM_EUPHONICS_AUX_LINE: UInt = 0x2u

const val MM_EUPHONICS_AUX_MASTER: UInt = 0x3u

const val MM_EUPHONICS_AUX_MIC: UInt = 0x4u

const val MM_EUPHONICS_AUX_MIDI: UInt = 0x5u

const val MM_EUPHONICS_AUX_WAVE: UInt = 0x6u

const val MM_EUPHONICS_FMSYNTH_MONO: UInt = 0x7u

const val MM_EUPHONICS_FMSYNTH_STEREO: UInt = 0x8u

const val MM_EUPHONICS_MIDIIN: UInt = 0x9u

const val MM_EUPHONICS_MIDIOUT: UInt = 0xau

const val MM_EUPHONICS_MIXER: UInt = 0xbu

const val MM_EUPHONICS_WAVEIN: UInt = 0xcu

const val MM_EUPHONICS_WAVEOUT: UInt = 0xdu

const val MM_EUPHONICS_EUSYNTH: UInt = 0xeu

const val CRYSTAL_NET_SFM_CODEC: UInt = 0x1u

const val MM_CHROMATIC_M1: UInt = 0x1u

const val MM_CHROMATIC_M1_WAVEIN: UInt = 0x2u

const val MM_CHROMATIC_M1_WAVEOUT: UInt = 0x3u

const val MM_CHROMATIC_M1_FMSYNTH: UInt = 0x4u

const val MM_CHROMATIC_M1_MIXER: UInt = 0x5u

const val MM_CHROMATIC_M1_AUX: UInt = 0x6u

const val MM_CHROMATIC_M1_AUX_CD: UInt = 0x7u

const val MM_CHROMATIC_M1_MIDIIN: UInt = 0x8u

const val MM_CHROMATIC_M1_MIDIOUT: UInt = 0x9u

const val MM_CHROMATIC_M1_WTSYNTH: UInt = 0x10u

const val MM_CHROMATIC_M1_MPEGWAVEIN: UInt = 0x11u

const val MM_CHROMATIC_M1_MPEGWAVEOUT: UInt = 0x12u

const val MM_CHROMATIC_M2: UInt = 0x13u

const val MM_CHROMATIC_M2_WAVEIN: UInt = 0x14u

const val MM_CHROMATIC_M2_WAVEOUT: UInt = 0x15u

const val MM_CHROMATIC_M2_FMSYNTH: UInt = 0x16u

const val MM_CHROMATIC_M2_MIXER: UInt = 0x17u

const val MM_CHROMATIC_M2_AUX: UInt = 0x18u

const val MM_CHROMATIC_M2_AUX_CD: UInt = 0x19u

const val MM_CHROMATIC_M2_MIDIIN: UInt = 0x20u

const val MM_CHROMATIC_M2_MIDIOUT: UInt = 0x21u

const val MM_CHROMATIC_M2_WTSYNTH: UInt = 0x22u

const val MM_CHROMATIC_M2_MPEGWAVEIN: UInt = 0x23u

const val MM_CHROMATIC_M2_MPEGWAVEOUT: UInt = 0x24u

const val MM_VIENNASYS_TSP_WAVE_DRIVER: UInt = 0x1u

const val MM_CONNECTIX_VIDEC_CODEC: UInt = 0x1u

const val MM_GADGETLABS_WAVE44_WAVEIN: UInt = 0x1u

const val MM_GADGETLABS_WAVE44_WAVEOUT: UInt = 0x2u

const val MM_GADGETLABS_WAVE42_WAVEIN: UInt = 0x3u

const val MM_GADGETLABS_WAVE42_WAVEOUT: UInt = 0x4u

const val MM_GADGETLABS_WAVE4_MIDIIN: UInt = 0x5u

const val MM_GADGETLABS_WAVE4_MIDIOUT: UInt = 0x6u

const val MM_FRONTIER_WAVECENTER_MIDIIN: UInt = 0x1u

const val MM_FRONTIER_WAVECENTER_MIDIOUT: UInt = 0x2u

const val MM_FRONTIER_WAVECENTER_WAVEIN: UInt = 0x3u

const val MM_FRONTIER_WAVECENTER_WAVEOUT: UInt = 0x4u

const val MM_VIONA_QVINPCI_MIXER: UInt = 0x1u

const val MM_VIONA_QVINPCI_WAVEIN: UInt = 0x2u

const val MM_VIONAQVINPCI_WAVEOUT: UInt = 0x3u

const val MM_VIONA_BUSTER_MIXER: UInt = 0x4u

const val MM_VIONA_CINEMASTER_MIXER: UInt = 0x5u

const val MM_VIONA_CONCERTO_MIXER: UInt = 0x6u

const val MM_CASIO_WP150_MIDIOUT: UInt = 0x1u

const val MM_CASIO_WP150_MIDIIN: UInt = 0x2u

const val MM_CASIO_LSG_MIDIOUT: UInt = 0x3u

const val MM_DIMD_PLATFORM: UInt = 0x0u

const val MM_DIMD_DIRSOUND: UInt = 0x1u

const val MM_DIMD_VIRTMPU: UInt = 0x2u

const val MM_DIMD_VIRTSB: UInt = 0x3u

const val MM_DIMD_VIRTJOY: UInt = 0x4u

const val MM_DIMD_WAVEIN: UInt = 0x5u

const val MM_DIMD_WAVEOUT: UInt = 0x6u

const val MM_DIMD_MIDIIN: UInt = 0x7u

const val MM_DIMD_MIDIOUT: UInt = 0x8u

const val MM_DIMD_AUX_LINE: UInt = 0x9u

const val MM_DIMD_MIXER: UInt = 0xau

const val MM_DIMD_WSS_WAVEIN: UInt = 0xeu

const val MM_DIMD_WSS_WAVEOUT: UInt = 0xfu

const val MM_DIMD_WSS_MIXER: UInt = 0x11u

const val MM_DIMD_WSS_AUX: UInt = 0x15u

const val MM_DIMD_WSS_SYNTH: UInt = 0x4cu

const val MM_S3_WAVEOUT: UInt = 0x1u

const val MM_S3_WAVEIN: UInt = 0x2u

const val MM_S3_MIDIOUT: UInt = 0x3u

const val MM_S3_MIDIIN: UInt = 0x4u

const val MM_S3_FMSYNTH: UInt = 0x5u

const val MM_S3_MIXER: UInt = 0x6u

const val MM_S3_AUX: UInt = 0x7u

const val MM_VKC_MPU401_MIDIIN: UInt = 0x100u

const val MM_VKC_SERIAL_MIDIIN: UInt = 0x101u

const val MM_VKC_MPU401_MIDIOUT: UInt = 0x200u

const val MM_VKC_SERIAL_MIDIOUT: UInt = 0x201u

const val MM_ZEFIRO_ZA2: UInt = 0x2u

const val MM_FHGIIS_MPEGLAYER3_DECODE: UInt = 0x9u

const val MM_FHGIIS_MPEGLAYER3: UInt = 0xau

const val MM_FHGIIS_MPEGLAYER3_LITE: UInt = 0xau

const val MM_FHGIIS_MPEGLAYER3_BASIC: UInt = 0xbu

const val MM_FHGIIS_MPEGLAYER3_ADVANCED: UInt = 0xcu

const val MM_FHGIIS_MPEGLAYER3_PROFESSIONAL: UInt = 0xdu

const val MM_FHGIIS_MPEGLAYER3_ADVANCEDPLUS: UInt = 0xeu

const val MM_QUICKNET_PJWAVEIN: UInt = 0x1u

const val MM_QUICKNET_PJWAVEOUT: UInt = 0x2u

const val MM_SICRESOURCE_SSO3D: UInt = 0x2u

const val MM_SICRESOURCE_SSOW3DI: UInt = 0x3u

const val MM_NEOMAGIC_SYNTH: UInt = 0x1u

const val MM_NEOMAGIC_WAVEOUT: UInt = 0x2u

const val MM_NEOMAGIC_WAVEIN: UInt = 0x3u

const val MM_NEOMAGIC_MIDIOUT: UInt = 0x4u

const val MM_NEOMAGIC_MIDIIN: UInt = 0x5u

const val MM_NEOMAGIC_AUX: UInt = 0x6u

const val MM_NEOMAGIC_MW3DX_WAVEOUT: UInt = 0xau

const val MM_NEOMAGIC_MW3DX_WAVEIN: UInt = 0xbu

const val MM_NEOMAGIC_MW3DX_MIDIOUT: UInt = 0xcu

const val MM_NEOMAGIC_MW3DX_MIDIIN: UInt = 0xdu

const val MM_NEOMAGIC_MW3DX_FMSYNTH: UInt = 0xeu

const val MM_NEOMAGIC_MW3DX_GMSYNTH: UInt = 0xfu

const val MM_NEOMAGIC_MW3DX_MIXER: UInt = 0x10u

const val MM_NEOMAGIC_MW3DX_AUX: UInt = 0x11u

const val MM_NEOMAGIC_MWAVE_WAVEOUT: UInt = 0x14u

const val MM_NEOMAGIC_MWAVE_WAVEIN: UInt = 0x15u

const val MM_NEOMAGIC_MWAVE_MIDIOUT: UInt = 0x16u

const val MM_NEOMAGIC_MWAVE_MIDIIN: UInt = 0x17u

const val MM_NEOMAGIC_MWAVE_MIXER: UInt = 0x18u

const val MM_NEOMAGIC_MWAVE_AUX: UInt = 0x19u

const val MM_MERGING_MPEGL3: UInt = 0x1u

const val MM_XIRLINK_VISIONLINK: UInt = 0x1u

const val MM_OTI_611WAVEIN: UInt = 0x5u

const val MM_OTI_611WAVEOUT: UInt = 0x6u

const val MM_OTI_611MIXER: UInt = 0x7u

const val MM_OTI_611MIDIN: UInt = 0x12u

const val MM_OTI_611MIDIOUT: UInt = 0x13u

const val MM_AUREAL_AU8820: UInt = 0x10u

const val MM_AU8820_SYNTH: UInt = 0x11u

const val MM_AU8820_WAVEOUT: UInt = 0x12u

const val MM_AU8820_WAVEIN: UInt = 0x13u

const val MM_AU8820_MIXER: UInt = 0x14u

const val MM_AU8820_AUX: UInt = 0x15u

const val MM_AU8820_MIDIOUT: UInt = 0x16u

const val MM_AU8820_MIDIIN: UInt = 0x17u

const val MM_AUREAL_AU8830: UInt = 0x20u

const val MM_AU8830_SYNTH: UInt = 0x21u

const val MM_AU8830_WAVEOUT: UInt = 0x22u

const val MM_AU8830_WAVEIN: UInt = 0x23u

const val MM_AU8830_MIXER: UInt = 0x24u

const val MM_AU8830_AUX: UInt = 0x25u

const val MM_AU8830_MIDIOUT: UInt = 0x26u

const val MM_AU8830_MIDIIN: UInt = 0x27u

const val MM_VIVO_AUDIO_CODEC: UInt = 0x1u

const val MM_SHARP_MDC_MIDI_SYNTH: UInt = 0x1u

const val MM_SHARP_MDC_MIDI_IN: UInt = 0x2u

const val MM_SHARP_MDC_MIDI_OUT: UInt = 0x3u

const val MM_SHARP_MDC_WAVE_IN: UInt = 0x4u

const val MM_SHARP_MDC_WAVE_OUT: UInt = 0x5u

const val MM_SHARP_MDC_AUX: UInt = 0x6u

const val MM_SHARP_MDC_MIXER: UInt = 0xau

const val MM_SHARP_MDC_AUX_MASTER: UInt = 0x64u

const val MM_SHARP_MDC_AUX_BASS: UInt = 0x65u

const val MM_SHARP_MDC_AUX_TREBLE: UInt = 0x66u

const val MM_SHARP_MDC_AUX_MIDI_VOL: UInt = 0x67u

const val MM_SHARP_MDC_AUX_WAVE_VOL: UInt = 0x68u

const val MM_SHARP_MDC_AUX_WAVE_RVB: UInt = 0x69u

const val MM_SHARP_MDC_AUX_WAVE_CHR: UInt = 0x6au

const val MM_SHARP_MDC_AUX_VOL: UInt = 0x6bu

const val MM_SHARP_MDC_AUX_RVB: UInt = 0x6cu

const val MM_SHARP_MDC_AUX_CHR: UInt = 0x6du

const val MM_LUCENT_ACM_G723: UInt = 0x0u

const val MM_ATT_G729A: UInt = 0x1u

const val MM_MARIAN_ARC44WAVEIN: UInt = 0x1u

const val MM_MARIAN_ARC44WAVEOUT: UInt = 0x2u

const val MM_MARIAN_PRODIF24WAVEIN: UInt = 0x3u

const val MM_MARIAN_PRODIF24WAVEOUT: UInt = 0x4u

const val MM_MARIAN_ARC88WAVEIN: UInt = 0x5u

const val MM_MARIAN_ARC88WAVEOUT: UInt = 0x6u

const val MM_BCB_NETBOARD_10: UInt = 0x1u

const val MM_BCB_TT75_10: UInt = 0x2u

const val MM_MOTIONPIXELS_MVI2: UInt = 0x1u

const val MM_QDESIGN_ACM_MPEG: UInt = 0x1u

const val MM_QDESIGN_ACM_QDESIGN_MUSIC: UInt = 0x2u

const val MM_NMP_CCP_WAVEIN: UInt = 0x1u

const val MM_NMP_CCP_WAVEOUT: UInt = 0x2u

const val MM_NMP_ACM_AMR: UInt = 0xau

const val MM_DF_ACM_G726: UInt = 0x1u

const val MM_DF_ACM_GSM610: UInt = 0x2u

const val MM_BERCOS_WAVEIN: UInt = 0x1u

const val MM_BERCOS_MIXER: UInt = 0x2u

const val MM_BERCOS_WAVEOUT: UInt = 0x3u

const val MM_ONLIVE_MPCODEC: UInt = 0x1u

const val MM_PHONET_PP_WAVEOUT: UInt = 0x1u

const val MM_PHONET_PP_WAVEIN: UInt = 0x2u

const val MM_PHONET_PP_MIXER: UInt = 0x3u

const val MM_FTR_ENCODER_WAVEIN: UInt = 0x1u

const val MM_FTR_ACM: UInt = 0x2u

const val MM_ENET_T2000_LINEIN: UInt = 0x1u

const val MM_ENET_T2000_LINEOUT: UInt = 0x2u

const val MM_ENET_T2000_HANDSETIN: UInt = 0x3u

const val MM_ENET_T2000_HANDSETOUT: UInt = 0x4u

const val MM_EMAGIC_UNITOR8: UInt = 0x1u

const val MM_SIPROLAB_ACELPNET: UInt = 0x1u

const val MM_DICTAPHONE_G726: UInt = 0x1u

const val MM_RZS_ACM_TUBGSM: UInt = 0x1u

const val MM_EES_PCMIDI14: UInt = 0x1u

const val MM_EES_PCMIDI14_IN: UInt = 0x2u

const val MM_EES_PCMIDI14_OUT1: UInt = 0x3u

const val MM_EES_PCMIDI14_OUT2: UInt = 0x4u

const val MM_EES_PCMIDI14_OUT3: UInt = 0x5u

const val MM_EES_PCMIDI14_OUT4: UInt = 0x6u

const val MM_HAFTMANN_LPTDAC2: UInt = 0x1u

const val MM_LUCID_PCI24WAVEIN: UInt = 0x1u

const val MM_LUCID_PCI24WAVEOUT: UInt = 0x2u

const val MM_HEADSPACE_HAESYNTH: UInt = 0x1u

const val MM_HEADSPACE_HAEWAVEOUT: UInt = 0x2u

const val MM_HEADSPACE_HAEWAVEIN: UInt = 0x3u

const val MM_HEADSPACE_HAEMIXER: UInt = 0x4u

const val MM_UNISYS_ACM_NAP: UInt = 0x1u

const val MM_LUMINOSITI_SCWAVEIN: UInt = 0x1u

const val MM_LUMINOSITI_SCWAVEOUT: UInt = 0x2u

const val MM_LUMINOSITI_SCWAVEMIX: UInt = 0x3u

const val MM_ACTIVEVOICE_ACM_VOXADPCM: UInt = 0x1u

const val MM_DTS_DS: UInt = 0x1u

const val MM_SOFTLAB_NSK_FRW_WAVEIN: UInt = 0x1u

const val MM_SOFTLAB_NSK_FRW_WAVEOUT: UInt = 0x2u

const val MM_SOFTLAB_NSK_FRW_MIXER: UInt = 0x3u

const val MM_SOFTLAB_NSK_FRW_AUX: UInt = 0x4u

const val MM_FORTEMEDIA_WAVEIN: UInt = 0x1u

const val MM_FORTEMEDIA_WAVEOUT: UInt = 0x2u

const val MM_FORTEMEDIA_FMSYNC: UInt = 0x3u

const val MM_FORTEMEDIA_MIXER: UInt = 0x4u

const val MM_FORTEMEDIA_AUX: UInt = 0x5u

const val MM_SONORUS_STUDIO: UInt = 0x1u

const val MM_I_LINK_VOICE_CODER: UInt = 0x1u

const val MM_SELSIUS_SYSTEMS_RTPWAVEOUT: UInt = 0x1u

const val MM_SELSIUS_SYSTEMS_RTPWAVEIN: UInt = 0x2u

const val MM_ADMOS_FM_SYNTH: UInt = 0x1u

const val MM_ADMOS_QS3AMIDIOUT: UInt = 0x2u

const val MM_ADMOS_QS3AMIDIIN: UInt = 0x3u

const val MM_ADMOS_QS3AWAVEOUT: UInt = 0x4u

const val MM_ADMOS_QS3AWAVEIN: UInt = 0x5u

const val MM_LEXICON_STUDIO_WAVE_OUT: UInt = 0x1u

const val MM_LEXICON_STUDIO_WAVE_IN: UInt = 0x2u

const val MM_SGI_320_WAVEIN: UInt = 0x1u

const val MM_SGI_320_WAVEOUT: UInt = 0x2u

const val MM_SGI_320_MIXER: UInt = 0x3u

const val MM_SGI_540_WAVEIN: UInt = 0x4u

const val MM_SGI_540_WAVEOUT: UInt = 0x5u

const val MM_SGI_540_MIXER: UInt = 0x6u

const val MM_SGI_RAD_ADATMONO1_WAVEIN: UInt = 0x7u

const val MM_SGI_RAD_ADATMONO2_WAVEIN: UInt = 0x8u

const val MM_SGI_RAD_ADATMONO3_WAVEIN: UInt = 0x9u

const val MM_SGI_RAD_ADATMONO4_WAVEIN: UInt = 0xau

const val MM_SGI_RAD_ADATMONO5_WAVEIN: UInt = 0xbu

const val MM_SGI_RAD_ADATMONO6_WAVEIN: UInt = 0xcu

const val MM_SGI_RAD_ADATMONO7_WAVEIN: UInt = 0xdu

const val MM_SGI_RAD_ADATMONO8_WAVEIN: UInt = 0xeu

const val MM_SGI_RAD_ADATSTEREO12_WAVEIN: UInt = 0xfu

const val MM_SGI_RAD_ADATSTEREO34_WAVEIN: UInt = 0x10u

const val MM_SGI_RAD_ADATSTEREO56_WAVEIN: UInt = 0x11u

const val MM_SGI_RAD_ADATSTEREO78_WAVEIN: UInt = 0x12u

const val MM_SGI_RAD_ADAT8CHAN_WAVEIN: UInt = 0x13u

const val MM_SGI_RAD_ADATMONO1_WAVEOUT: UInt = 0x14u

const val MM_SGI_RAD_ADATMONO2_WAVEOUT: UInt = 0x15u

const val MM_SGI_RAD_ADATMONO3_WAVEOUT: UInt = 0x16u

const val MM_SGI_RAD_ADATMONO4_WAVEOUT: UInt = 0x17u

const val MM_SGI_RAD_ADATMONO5_WAVEOUT: UInt = 0x18u

const val MM_SGI_RAD_ADATMONO6_WAVEOUT: UInt = 0x19u

const val MM_SGI_RAD_ADATMONO7_WAVEOUT: UInt = 0x1au

const val MM_SGI_RAD_ADATMONO8_WAVEOUT: UInt = 0x1bu

const val MM_SGI_RAD_ADATSTEREO12_WAVEOUT: UInt = 0x1cu

const val MM_SGI_RAD_ADATSTEREO32_WAVEOUT: UInt = 0x1du

const val MM_SGI_RAD_ADATSTEREO56_WAVEOUT: UInt = 0x1eu

const val MM_SGI_RAD_ADATSTEREO78_WAVEOUT: UInt = 0x1fu

const val MM_SGI_RAD_ADAT8CHAN_WAVEOUT: UInt = 0x20u

const val MM_SGI_RAD_AESMONO1_WAVEIN: UInt = 0x21u

const val MM_SGI_RAD_AESMONO2_WAVEIN: UInt = 0x22u

const val MM_SGI_RAD_AESSTEREO_WAVEIN: UInt = 0x23u

const val MM_SGI_RAD_AESMONO1_WAVEOUT: UInt = 0x24u

const val MM_SGI_RAD_AESMONO2_WAVEOUT: UInt = 0x25u

const val MM_SGI_RAD_AESSTEREO_WAVEOUT: UInt = 0x26u

const val MM_IPI_ACM_HSX: UInt = 0x1u

const val MM_IPI_ACM_RPELP: UInt = 0x2u

const val MM_IPI_WF_ASSS: UInt = 0x3u

const val MM_IPI_AT_WAVEOUT: UInt = 0x4u

const val MM_IPI_AT_WAVEIN: UInt = 0x5u

const val MM_IPI_AT_MIXER: UInt = 0x6u

const val MM_ICE_WAVEOUT: UInt = 0x1u

const val MM_ICE_WAVEIN: UInt = 0x2u

const val MM_ICE_MTWAVEOUT: UInt = 0x3u

const val MM_ICE_MTWAVEIN: UInt = 0x4u

const val MM_ICE_MIDIOUT1: UInt = 0x5u

const val MM_ICE_MIDIIN1: UInt = 0x6u

const val MM_ICE_MIDIOUT2: UInt = 0x7u

const val MM_ICE_MIDIIN2: UInt = 0x8u

const val MM_ICE_SYNTH: UInt = 0x9u

const val MM_ICE_MIXER: UInt = 0xau

const val MM_ICE_AUX: UInt = 0xbu

const val MM_VQST_VQC1: UInt = 0x1u

const val MM_VQST_VQC2: UInt = 0x2u

const val MM_ETEK_KWIKMIDI_MIDIIN: UInt = 0x1u

const val MM_ETEK_KWIKMIDI_MIDIOUT: UInt = 0x2u

const val MM_INTERNET_SSW_MIDIOUT: UInt = 0xau

const val MM_INTERNET_SSW_MIDIIN: UInt = 0xbu

const val MM_INTERNET_SSW_WAVEOUT: UInt = 0xcu

const val MM_INTERNET_SSW_WAVEIN: UInt = 0xdu

const val MM_SONY_ACM_SCX: UInt = 0x1u

const val MM_UH_ACM_ADPCM: UInt = 0x1u

const val MM_SYDEC_NV_WAVEIN: UInt = 0x1u

const val MM_SYDEC_NV_WAVEOUT: UInt = 0x2u

const val MM_FLEXION_X300_WAVEIN: UInt = 0x1u

const val MM_FLEXION_X300_WAVEOUT: UInt = 0x2u

const val MM_VIA_WAVEOUT: UInt = 0x1u

const val MM_VIA_WAVEIN: UInt = 0x2u

const val MM_VIA_MIXER: UInt = 0x3u

const val MM_VIA_AUX: UInt = 0x4u

const val MM_VIA_MPU401_MIDIOUT: UInt = 0x5u

const val MM_VIA_MPU401_MIDIIN: UInt = 0x6u

const val MM_VIA_SWFM_SYNTH: UInt = 0x7u

const val MM_VIA_WDM_WAVEOUT: UInt = 0x8u

const val MM_VIA_WDM_WAVEIN: UInt = 0x9u

const val MM_VIA_WDM_MIXER: UInt = 0xau

const val MM_VIA_WDM_MPU401_MIDIOUT: UInt = 0xbu

const val MM_VIA_WDM_MPU401_MIDIIN: UInt = 0xcu

const val MM_MICRONAS_SC4: UInt = 0x1u

const val MM_MICRONAS_CLP833: UInt = 0x2u

const val MM_HP_WAVEOUT: UInt = 0x1u

const val MM_HP_WAVEIN: UInt = 0x2u

const val MM_QUICKAUDIO_MINIMIDI: UInt = 0x1u

const val MM_QUICKAUDIO_MAXIMIDI: UInt = 0x2u

const val MM_ICCC_UNA3_WAVEIN: UInt = 0x1u

const val MM_ICCC_UNA3_WAVEOUT: UInt = 0x2u

const val MM_ICCC_UNA3_AUX: UInt = 0x3u

const val MM_ICCC_UNA3_MIXER: UInt = 0x4u

const val MM_3COM_CB_MIXER: UInt = 0x1u

const val MM_3COM_CB_WAVEIN: UInt = 0x2u

const val MM_3COM_CB_WAVEOUT: UInt = 0x3u

const val MM_MINDMAKER_GC_WAVEIN: UInt = 0x1u

const val MM_MINDMAKER_GC_WAVEOUT: UInt = 0x2u

const val MM_MINDMAKER_GC_MIXER: UInt = 0x3u

const val MM_TELEKOL_WAVEOUT: UInt = 0x1u

const val MM_TELEKOL_WAVEIN: UInt = 0x2u

const val MM_ALGOVISION_VB80WAVEOUT: UInt = 0x1u

const val MM_ALGOVISION_VB80WAVEIN: UInt = 0x2u

const val MM_ALGOVISION_VB80MIXER: UInt = 0x3u

const val MM_ALGOVISION_VB80AUX: UInt = 0x4u

const val MM_ALGOVISION_VB80AUX2: UInt = 0x5u

const val WAVE_FORMAT_UNKNOWN: UInt = 0x0u

const val WAVE_FORMAT_ADPCM: UInt = 0x2u

const val WAVE_FORMAT_IEEE_FLOAT: UInt = 0x3u

const val WAVE_FORMAT_VSELP: UInt = 0x4u

const val WAVE_FORMAT_IBM_CVSD: UInt = 0x5u

const val WAVE_FORMAT_ALAW: UInt = 0x6u

const val WAVE_FORMAT_MULAW: UInt = 0x7u

const val WAVE_FORMAT_DTS: UInt = 0x8u

const val WAVE_FORMAT_DRM: UInt = 0x9u

const val WAVE_FORMAT_WMAVOICE9: UInt = 0xau

const val WAVE_FORMAT_WMAVOICE10: UInt = 0xbu

const val WAVE_FORMAT_OKI_ADPCM: UInt = 0x10u

const val WAVE_FORMAT_DVI_ADPCM: UInt = 0x11u

const val WAVE_FORMAT_IMA_ADPCM: UInt = 0x11u

const val WAVE_FORMAT_MEDIASPACE_ADPCM: UInt = 0x12u

const val WAVE_FORMAT_SIERRA_ADPCM: UInt = 0x13u

const val WAVE_FORMAT_G723_ADPCM: UInt = 0x14u

const val WAVE_FORMAT_DIGISTD: UInt = 0x15u

const val WAVE_FORMAT_DIGIFIX: UInt = 0x16u

const val WAVE_FORMAT_DIALOGIC_OKI_ADPCM: UInt = 0x17u

const val WAVE_FORMAT_MEDIAVISION_ADPCM: UInt = 0x18u

const val WAVE_FORMAT_CU_CODEC: UInt = 0x19u

const val WAVE_FORMAT_HP_DYN_VOICE: UInt = 0x1au

const val WAVE_FORMAT_YAMAHA_ADPCM: UInt = 0x20u

const val WAVE_FORMAT_SONARC: UInt = 0x21u

const val WAVE_FORMAT_DSPGROUP_TRUESPEECH: UInt = 0x22u

const val WAVE_FORMAT_ECHOSC1: UInt = 0x23u

const val WAVE_FORMAT_AUDIOFILE_AF36: UInt = 0x24u

const val WAVE_FORMAT_APTX: UInt = 0x25u

const val WAVE_FORMAT_AUDIOFILE_AF10: UInt = 0x26u

const val WAVE_FORMAT_PROSODY_1612: UInt = 0x27u

const val WAVE_FORMAT_LRC: UInt = 0x28u

const val WAVE_FORMAT_DOLBY_AC2: UInt = 0x30u

const val WAVE_FORMAT_GSM610: UInt = 0x31u

const val WAVE_FORMAT_MSNAUDIO: UInt = 0x32u

const val WAVE_FORMAT_ANTEX_ADPCME: UInt = 0x33u

const val WAVE_FORMAT_CONTROL_RES_VQLPC: UInt = 0x34u

const val WAVE_FORMAT_DIGIREAL: UInt = 0x35u

const val WAVE_FORMAT_DIGIADPCM: UInt = 0x36u

const val WAVE_FORMAT_CONTROL_RES_CR10: UInt = 0x37u

const val WAVE_FORMAT_NMS_VBXADPCM: UInt = 0x38u

const val WAVE_FORMAT_CS_IMAADPCM: UInt = 0x39u

const val WAVE_FORMAT_ECHOSC3: UInt = 0x3au

const val WAVE_FORMAT_ROCKWELL_ADPCM: UInt = 0x3bu

const val WAVE_FORMAT_ROCKWELL_DIGITALK: UInt = 0x3cu

const val WAVE_FORMAT_XEBEC: UInt = 0x3du

const val WAVE_FORMAT_G721_ADPCM: UInt = 0x40u

const val WAVE_FORMAT_G728_CELP: UInt = 0x41u

const val WAVE_FORMAT_MSG723: UInt = 0x42u

const val WAVE_FORMAT_INTEL_G723_1: UInt = 0x43u

const val WAVE_FORMAT_INTEL_G729: UInt = 0x44u

const val WAVE_FORMAT_SHARP_G726: UInt = 0x45u

const val WAVE_FORMAT_MPEG: UInt = 0x50u

const val WAVE_FORMAT_RT24: UInt = 0x52u

const val WAVE_FORMAT_PAC: UInt = 0x53u

const val WAVE_FORMAT_MPEGLAYER3: UInt = 0x55u

const val WAVE_FORMAT_LUCENT_G723: UInt = 0x59u

const val WAVE_FORMAT_CIRRUS: UInt = 0x60u

const val WAVE_FORMAT_ESPCM: UInt = 0x61u

const val WAVE_FORMAT_VOXWARE: UInt = 0x62u

const val WAVE_FORMAT_CANOPUS_ATRAC: UInt = 0x63u

const val WAVE_FORMAT_G726_ADPCM: UInt = 0x64u

const val WAVE_FORMAT_G722_ADPCM: UInt = 0x65u

const val WAVE_FORMAT_DSAT: UInt = 0x66u

const val WAVE_FORMAT_DSAT_DISPLAY: UInt = 0x67u

const val WAVE_FORMAT_VOXWARE_BYTE_ALIGNED: UInt = 0x69u

const val WAVE_FORMAT_VOXWARE_AC8: UInt = 0x70u

const val WAVE_FORMAT_VOXWARE_AC10: UInt = 0x71u

const val WAVE_FORMAT_VOXWARE_AC16: UInt = 0x72u

const val WAVE_FORMAT_VOXWARE_AC20: UInt = 0x73u

const val WAVE_FORMAT_VOXWARE_RT24: UInt = 0x74u

const val WAVE_FORMAT_VOXWARE_RT29: UInt = 0x75u

const val WAVE_FORMAT_VOXWARE_RT29HW: UInt = 0x76u

const val WAVE_FORMAT_VOXWARE_VR12: UInt = 0x77u

const val WAVE_FORMAT_VOXWARE_VR18: UInt = 0x78u

const val WAVE_FORMAT_VOXWARE_TQ40: UInt = 0x79u

const val WAVE_FORMAT_VOXWARE_SC3: UInt = 0x7au

const val WAVE_FORMAT_VOXWARE_SC3_1: UInt = 0x7bu

const val WAVE_FORMAT_SOFTSOUND: UInt = 0x80u

const val WAVE_FORMAT_VOXWARE_TQ60: UInt = 0x81u

const val WAVE_FORMAT_MSRT24: UInt = 0x82u

const val WAVE_FORMAT_G729A: UInt = 0x83u

const val WAVE_FORMAT_MVI_MVI2: UInt = 0x84u

const val WAVE_FORMAT_DF_G726: UInt = 0x85u

const val WAVE_FORMAT_DF_GSM610: UInt = 0x86u

const val WAVE_FORMAT_ISIAUDIO: UInt = 0x88u

const val WAVE_FORMAT_ONLIVE: UInt = 0x89u

const val WAVE_FORMAT_MULTITUDE_FT_SX20: UInt = 0x8au

const val WAVE_FORMAT_INFOCOM_ITS_G721_ADPCM: UInt = 0x8bu

const val WAVE_FORMAT_CONVEDIA_G729: UInt = 0x8cu

const val WAVE_FORMAT_CONGRUENCY: UInt = 0x8du

const val WAVE_FORMAT_SBC24: UInt = 0x91u

const val WAVE_FORMAT_DOLBY_AC3_SPDIF: UInt = 0x92u

const val WAVE_FORMAT_MEDIASONIC_G723: UInt = 0x93u

const val WAVE_FORMAT_PROSODY_8KBPS: UInt = 0x94u

const val WAVE_FORMAT_ZYXEL_ADPCM: UInt = 0x97u

const val WAVE_FORMAT_PHILIPS_LPCBB: UInt = 0x98u

const val WAVE_FORMAT_PACKED: UInt = 0x99u

const val WAVE_FORMAT_MALDEN_PHONYTALK: UInt = 0xa0u

const val WAVE_FORMAT_RACAL_RECORDER_GSM: UInt = 0xa1u

const val WAVE_FORMAT_RACAL_RECORDER_G720_A: UInt = 0xa2u

const val WAVE_FORMAT_RACAL_RECORDER_G723_1: UInt = 0xa3u

const val WAVE_FORMAT_RACAL_RECORDER_TETRA_ACELP: UInt = 0xa4u

const val WAVE_FORMAT_NEC_AAC: UInt = 0xb0u

const val WAVE_FORMAT_RAW_AAC1: UInt = 0xffu

const val WAVE_FORMAT_RHETOREX_ADPCM: UInt = 0x100u

const val WAVE_FORMAT_IRAT: UInt = 0x101u

const val WAVE_FORMAT_VIVO_G723: UInt = 0x111u

const val WAVE_FORMAT_VIVO_SIREN: UInt = 0x112u

const val WAVE_FORMAT_PHILIPS_CELP: UInt = 0x120u

const val WAVE_FORMAT_PHILIPS_GRUNDIG: UInt = 0x121u

const val WAVE_FORMAT_DIGITAL_G723: UInt = 0x123u

const val WAVE_FORMAT_SANYO_LD_ADPCM: UInt = 0x125u

const val WAVE_FORMAT_SIPROLAB_ACEPLNET: UInt = 0x130u

const val WAVE_FORMAT_SIPROLAB_ACELP4800: UInt = 0x131u

const val WAVE_FORMAT_SIPROLAB_ACELP8V3: UInt = 0x132u

const val WAVE_FORMAT_SIPROLAB_G729: UInt = 0x133u

const val WAVE_FORMAT_SIPROLAB_G729A: UInt = 0x134u

const val WAVE_FORMAT_SIPROLAB_KELVIN: UInt = 0x135u

const val WAVE_FORMAT_VOICEAGE_AMR: UInt = 0x136u

const val WAVE_FORMAT_G726ADPCM: UInt = 0x140u

const val WAVE_FORMAT_DICTAPHONE_CELP68: UInt = 0x141u

const val WAVE_FORMAT_DICTAPHONE_CELP54: UInt = 0x142u

const val WAVE_FORMAT_QUALCOMM_PUREVOICE: UInt = 0x150u

const val WAVE_FORMAT_QUALCOMM_HALFRATE: UInt = 0x151u

const val WAVE_FORMAT_TUBGSM: UInt = 0x155u

const val WAVE_FORMAT_MSAUDIO1: UInt = 0x160u

const val WAVE_FORMAT_WMAUDIO2: UInt = 0x161u

const val WAVE_FORMAT_WMAUDIO3: UInt = 0x162u

const val WAVE_FORMAT_WMAUDIO_LOSSLESS: UInt = 0x163u

const val WAVE_FORMAT_WMASPDIF: UInt = 0x164u

const val WAVE_FORMAT_UNISYS_NAP_ADPCM: UInt = 0x170u

const val WAVE_FORMAT_UNISYS_NAP_ULAW: UInt = 0x171u

const val WAVE_FORMAT_UNISYS_NAP_ALAW: UInt = 0x172u

const val WAVE_FORMAT_UNISYS_NAP_16K: UInt = 0x173u

const val WAVE_FORMAT_SYCOM_ACM_SYC008: UInt = 0x174u

const val WAVE_FORMAT_SYCOM_ACM_SYC701_G726L: UInt = 0x175u

const val WAVE_FORMAT_SYCOM_ACM_SYC701_CELP54: UInt = 0x176u

const val WAVE_FORMAT_SYCOM_ACM_SYC701_CELP68: UInt = 0x177u

const val WAVE_FORMAT_KNOWLEDGE_ADVENTURE_ADPCM: UInt = 0x178u

const val WAVE_FORMAT_FRAUNHOFER_IIS_MPEG2_AAC: UInt = 0x180u

const val WAVE_FORMAT_DTS_DS: UInt = 0x190u

const val WAVE_FORMAT_CREATIVE_ADPCM: UInt = 0x200u

const val WAVE_FORMAT_CREATIVE_FASTSPEECH8: UInt = 0x202u

const val WAVE_FORMAT_CREATIVE_FASTSPEECH10: UInt = 0x203u

const val WAVE_FORMAT_UHER_ADPCM: UInt = 0x210u

const val WAVE_FORMAT_ULEAD_DV_AUDIO: UInt = 0x215u

const val WAVE_FORMAT_ULEAD_DV_AUDIO_1: UInt = 0x216u

const val WAVE_FORMAT_QUARTERDECK: UInt = 0x220u

const val WAVE_FORMAT_ILINK_VC: UInt = 0x230u

const val WAVE_FORMAT_RAW_SPORT: UInt = 0x240u

const val WAVE_FORMAT_ESST_AC3: UInt = 0x241u

const val WAVE_FORMAT_GENERIC_PASSTHRU: UInt = 0x249u

const val WAVE_FORMAT_IPI_HSX: UInt = 0x250u

const val WAVE_FORMAT_IPI_RPELP: UInt = 0x251u

const val WAVE_FORMAT_CS2: UInt = 0x260u

const val WAVE_FORMAT_SONY_SCX: UInt = 0x270u

const val WAVE_FORMAT_SONY_SCY: UInt = 0x271u

const val WAVE_FORMAT_SONY_ATRAC3: UInt = 0x272u

const val WAVE_FORMAT_SONY_SPC: UInt = 0x273u

const val WAVE_FORMAT_TELUM_AUDIO: UInt = 0x280u

const val WAVE_FORMAT_TELUM_IA_AUDIO: UInt = 0x281u

const val WAVE_FORMAT_NORCOM_VOICE_SYSTEMS_ADPCM: UInt = 0x285u

const val WAVE_FORMAT_FM_TOWNS_SND: UInt = 0x300u

const val WAVE_FORMAT_MICRONAS: UInt = 0x350u

const val WAVE_FORMAT_MICRONAS_CELP833: UInt = 0x351u

const val WAVE_FORMAT_BTV_DIGITAL: UInt = 0x400u

const val WAVE_FORMAT_INTEL_MUSIC_CODER: UInt = 0x401u

const val WAVE_FORMAT_INDEO_AUDIO: UInt = 0x402u

const val WAVE_FORMAT_QDESIGN_MUSIC: UInt = 0x450u

const val WAVE_FORMAT_ON2_VP7_AUDIO: UInt = 0x500u

const val WAVE_FORMAT_ON2_VP6_AUDIO: UInt = 0x501u

const val WAVE_FORMAT_VME_VMPCM: UInt = 0x680u

const val WAVE_FORMAT_TPC: UInt = 0x681u

const val WAVE_FORMAT_LIGHTWAVE_LOSSLESS: UInt = 0x8aeu

const val WAVE_FORMAT_OLIGSM: UInt = 0x1000u

const val WAVE_FORMAT_OLIADPCM: UInt = 0x1001u

const val WAVE_FORMAT_OLICELP: UInt = 0x1002u

const val WAVE_FORMAT_OLISBC: UInt = 0x1003u

const val WAVE_FORMAT_OLIOPR: UInt = 0x1004u

const val WAVE_FORMAT_LH_CODEC: UInt = 0x1100u

const val WAVE_FORMAT_LH_CODEC_CELP: UInt = 0x1101u

const val WAVE_FORMAT_LH_CODEC_SBC8: UInt = 0x1102u

const val WAVE_FORMAT_LH_CODEC_SBC12: UInt = 0x1103u

const val WAVE_FORMAT_LH_CODEC_SBC16: UInt = 0x1104u

const val WAVE_FORMAT_NORRIS: UInt = 0x1400u

const val WAVE_FORMAT_ISIAUDIO_2: UInt = 0x1401u

const val WAVE_FORMAT_SOUNDSPACE_MUSICOMPRESS: UInt = 0x1500u

const val WAVE_FORMAT_MPEG_ADTS_AAC: UInt = 0x1600u

const val WAVE_FORMAT_MPEG_RAW_AAC: UInt = 0x1601u

const val WAVE_FORMAT_MPEG_LOAS: UInt = 0x1602u

const val WAVE_FORMAT_NOKIA_MPEG_ADTS_AAC: UInt = 0x1608u

const val WAVE_FORMAT_NOKIA_MPEG_RAW_AAC: UInt = 0x1609u

const val WAVE_FORMAT_VODAFONE_MPEG_ADTS_AAC: UInt = 0x160au

const val WAVE_FORMAT_VODAFONE_MPEG_RAW_AAC: UInt = 0x160bu

const val WAVE_FORMAT_MPEG_HEAAC: UInt = 0x1610u

const val WAVE_FORMAT_VOXWARE_RT24_SPEECH: UInt = 0x181cu

const val WAVE_FORMAT_SONICFOUNDRY_LOSSLESS: UInt = 0x1971u

const val WAVE_FORMAT_INNINGS_TELECOM_ADPCM: UInt = 0x1979u

const val WAVE_FORMAT_LUCENT_SX8300P: UInt = 0x1c07u

const val WAVE_FORMAT_LUCENT_SX5363S: UInt = 0x1c0cu

const val WAVE_FORMAT_CUSEEME: UInt = 0x1f03u

const val WAVE_FORMAT_NTCSOFT_ALF2CM_ACM: UInt = 0x1fc4u

const val WAVE_FORMAT_DVM: UInt = 0x2000u

const val WAVE_FORMAT_DTS2: UInt = 0x2001u

const val WAVE_FORMAT_MAKEAVIS: UInt = 0x3313u

const val WAVE_FORMAT_DIVIO_MPEG4_AAC: UInt = 0x4143u

const val WAVE_FORMAT_NOKIA_ADAPTIVE_MULTIRATE: UInt = 0x4201u

const val WAVE_FORMAT_DIVIO_G726: UInt = 0x4243u

const val WAVE_FORMAT_LEAD_SPEECH: UInt = 0x434cu

const val WAVE_FORMAT_LEAD_VORBIS: UInt = 0x564cu

const val WAVE_FORMAT_WAVPACK_AUDIO: UInt = 0x5756u

const val WAVE_FORMAT_ALAC: UInt = 0x6c61u

const val WAVE_FORMAT_OGG_VORBIS_MODE_1: UInt = 0x674fu

const val WAVE_FORMAT_OGG_VORBIS_MODE_2: UInt = 0x6750u

const val WAVE_FORMAT_OGG_VORBIS_MODE_3: UInt = 0x6751u

const val WAVE_FORMAT_OGG_VORBIS_MODE_1_PLUS: UInt = 0x676fu

const val WAVE_FORMAT_OGG_VORBIS_MODE_2_PLUS: UInt = 0x6770u

const val WAVE_FORMAT_OGG_VORBIS_MODE_3_PLUS: UInt = 0x6771u

const val WAVE_FORMAT_3COM_NBX: UInt = 0x7000u

const val WAVE_FORMAT_OPUS: UInt = 0x704fu

const val WAVE_FORMAT_FAAD_AAC: UInt = 0x706du

const val WAVE_FORMAT_AMR_NB: UInt = 0x7361u

const val WAVE_FORMAT_AMR_WB: UInt = 0x7362u

const val WAVE_FORMAT_AMR_WP: UInt = 0x7363u

const val WAVE_FORMAT_GSM_AMR_CBR: UInt = 0x7a21u

const val WAVE_FORMAT_GSM_AMR_VBR_SID: UInt = 0x7a22u

const val WAVE_FORMAT_COMVERSE_INFOSYS_G723_1: UInt = 0xa100u

const val WAVE_FORMAT_COMVERSE_INFOSYS_AVQSBC: UInt = 0xa101u

const val WAVE_FORMAT_COMVERSE_INFOSYS_SBC: UInt = 0xa102u

const val WAVE_FORMAT_SYMBOL_G729_A: UInt = 0xa103u

const val WAVE_FORMAT_VOICEAGE_AMR_WB: UInt = 0xa104u

const val WAVE_FORMAT_INGENIENT_G726: UInt = 0xa105u

const val WAVE_FORMAT_MPEG4_AAC: UInt = 0xa106u

const val WAVE_FORMAT_ENCORE_G726: UInt = 0xa107u

const val WAVE_FORMAT_ZOLL_ASAO: UInt = 0xa108u

const val WAVE_FORMAT_SPEEX_VOICE: UInt = 0xa109u

const val WAVE_FORMAT_VIANIX_MASC: UInt = 0xa10au

const val WAVE_FORMAT_WM9_SPECTRUM_ANALYZER: UInt = 0xa10bu

const val WAVE_FORMAT_WMF_SPECTRUM_ANAYZER: UInt = 0xa10cu

const val WAVE_FORMAT_GSM_610: UInt = 0xa10du

const val WAVE_FORMAT_GSM_620: UInt = 0xa10eu

const val WAVE_FORMAT_GSM_660: UInt = 0xa10fu

const val WAVE_FORMAT_GSM_690: UInt = 0xa110u

const val WAVE_FORMAT_GSM_ADAPTIVE_MULTIRATE_WB: UInt = 0xa111u

const val WAVE_FORMAT_POLYCOM_G722: UInt = 0xa112u

const val WAVE_FORMAT_POLYCOM_G728: UInt = 0xa113u

const val WAVE_FORMAT_POLYCOM_G729_A: UInt = 0xa114u

const val WAVE_FORMAT_POLYCOM_SIREN: UInt = 0xa115u

const val WAVE_FORMAT_GLOBAL_IP_ILBC: UInt = 0xa116u

const val WAVE_FORMAT_RADIOTIME_TIME_SHIFT_RADIO: UInt = 0xa117u

const val WAVE_FORMAT_NICE_ACA: UInt = 0xa118u

const val WAVE_FORMAT_NICE_ADPCM: UInt = 0xa119u

const val WAVE_FORMAT_VOCORD_G721: UInt = 0xa11au

const val WAVE_FORMAT_VOCORD_G726: UInt = 0xa11bu

const val WAVE_FORMAT_VOCORD_G722_1: UInt = 0xa11cu

const val WAVE_FORMAT_VOCORD_G728: UInt = 0xa11du

const val WAVE_FORMAT_VOCORD_G729: UInt = 0xa11eu

const val WAVE_FORMAT_VOCORD_G729_A: UInt = 0xa11fu

const val WAVE_FORMAT_VOCORD_G723_1: UInt = 0xa120u

const val WAVE_FORMAT_VOCORD_LBC: UInt = 0xa121u

const val WAVE_FORMAT_NICE_G728: UInt = 0xa122u

const val WAVE_FORMAT_FRACE_TELECOM_G729: UInt = 0xa123u

const val WAVE_FORMAT_CODIAN: UInt = 0xa124u

const val WAVE_FORMAT_DOLBY_AC4: UInt = 0xac40u

const val WAVE_FORMAT_FLAC: UInt = 0xf1acu

const val WAVE_FORMAT_DEVELOPMENT: UInt = 0xffffu

const val ACM_MPEG_LAYER1: UInt = 0x1u

const val ACM_MPEG_LAYER2: UInt = 0x2u

const val ACM_MPEG_LAYER3: UInt = 0x4u

const val ACM_MPEG_STEREO: UInt = 0x1u

const val ACM_MPEG_JOINTSTEREO: UInt = 0x2u

const val ACM_MPEG_DUALCHANNEL: UInt = 0x4u

const val ACM_MPEG_SINGLECHANNEL: UInt = 0x8u

const val ACM_MPEG_PRIVATEBIT: UInt = 0x1u

const val ACM_MPEG_COPYRIGHT: UInt = 0x2u

const val ACM_MPEG_ORIGINALHOME: UInt = 0x4u

const val ACM_MPEG_PROTECTIONBIT: UInt = 0x8u

const val ACM_MPEG_ID_MPEG1: UInt = 0x10u

const val MPEGLAYER3_WFX_EXTRA_BYTES: UInt = 0xcu

const val MPEGLAYER3_ID_UNKNOWN: UInt = 0x0u

const val MPEGLAYER3_ID_MPEG: UInt = 0x1u

const val MPEGLAYER3_ID_CONSTANTFRAMESIZE: UInt = 0x2u

const val MM_MSFT_ACM_WMAUDIO: UInt = 0x27u

const val WMAUDIO_BITS_PER_SAMPLE: UInt = 0x10u

const val WMAUDIO_MAX_CHANNELS: UInt = 0x2u

const val MM_MSFT_ACM_MSAUDIO1: UInt = 0x27u

const val MSAUDIO1_BITS_PER_SAMPLE: UInt = 0x10u

const val MSAUDIO1_MAX_CHANNELS: UInt = 0x2u

const val MM_MSFT_ACM_WMAUDIO2: UInt = 0x65u

const val WMAUDIO2_BITS_PER_SAMPLE: UInt = 0x10u

const val WMAUDIO2_MAX_CHANNELS: UInt = 0x2u

const val WAVE_FILTER_UNKNOWN: UInt = 0x0u

const val WAVE_FILTER_DEVELOPMENT: UInt = 0xffffu

const val WAVE_FILTER_VOLUME: UInt = 0x1u

const val WAVE_FILTER_ECHO: UInt = 0x2u

const val JPEG_PROCESS_BASELINE: UInt = 0x0u

const val AVIIF_CONTROLFRAME: Int = 512

const val JIFMK_SOF0: UInt = 0xffc0u

const val JIFMK_SOF1: UInt = 0xffc1u

const val JIFMK_SOF2: UInt = 0xffc2u

const val JIFMK_SOF3: UInt = 0xffc3u

const val JIFMK_SOF5: UInt = 0xffc5u

const val JIFMK_SOF6: UInt = 0xffc6u

const val JIFMK_SOF7: UInt = 0xffc7u

const val JIFMK_JPG: UInt = 0xffc8u

const val JIFMK_SOF9: UInt = 0xffc9u

const val JIFMK_SOF10: UInt = 0xffcau

const val JIFMK_SOF11: UInt = 0xffcbu

const val JIFMK_SOF13: UInt = 0xffcdu

const val JIFMK_SOF14: UInt = 0xffceu

const val JIFMK_SOF15: UInt = 0xffcfu

const val JIFMK_DHT: UInt = 0xffc4u

const val JIFMK_DAC: UInt = 0xffccu

const val JIFMK_RST0: UInt = 0xffd0u

const val JIFMK_RST1: UInt = 0xffd1u

const val JIFMK_RST2: UInt = 0xffd2u

const val JIFMK_RST3: UInt = 0xffd3u

const val JIFMK_RST4: UInt = 0xffd4u

const val JIFMK_RST5: UInt = 0xffd5u

const val JIFMK_RST6: UInt = 0xffd6u

const val JIFMK_RST7: UInt = 0xffd7u

const val JIFMK_SOI: UInt = 0xffd8u

const val JIFMK_EOI: UInt = 0xffd9u

const val JIFMK_SOS: UInt = 0xffdau

const val JIFMK_DQT: UInt = 0xffdbu

const val JIFMK_DNL: UInt = 0xffdcu

const val JIFMK_DRI: UInt = 0xffddu

const val JIFMK_DHP: UInt = 0xffdeu

const val JIFMK_EXP: UInt = 0xffdfu

const val JIFMK_APP0: UInt = 0xffe0u

const val JIFMK_APP1: UInt = 0xffe1u

const val JIFMK_APP2: UInt = 0xffe2u

const val JIFMK_APP3: UInt = 0xffe3u

const val JIFMK_APP4: UInt = 0xffe4u

const val JIFMK_APP5: UInt = 0xffe5u

const val JIFMK_APP6: UInt = 0xffe6u

const val JIFMK_APP7: UInt = 0xffe7u

const val JIFMK_JPG0: UInt = 0xfff0u

const val JIFMK_JPG1: UInt = 0xfff1u

const val JIFMK_JPG2: UInt = 0xfff2u

const val JIFMK_JPG3: UInt = 0xfff3u

const val JIFMK_JPG4: UInt = 0xfff4u

const val JIFMK_JPG5: UInt = 0xfff5u

const val JIFMK_JPG6: UInt = 0xfff6u

const val JIFMK_JPG7: UInt = 0xfff7u

const val JIFMK_JPG8: UInt = 0xfff8u

const val JIFMK_JPG9: UInt = 0xfff9u

const val JIFMK_JPG10: UInt = 0xfffau

const val JIFMK_JPG11: UInt = 0xfffbu

const val JIFMK_JPG12: UInt = 0xfffcu

const val JIFMK_JPG13: UInt = 0xfffdu

const val JIFMK_COM: UInt = 0xfffeu

const val JIFMK_TEM: UInt = 0xff01u

const val JIFMK_RES: UInt = 0xff02u

const val JIFMK_00: UInt = 0xff00u

const val JIFMK_FF: UInt = 0xffffu

const val JPEG_Y: UInt = 0x1u

const val JPEG_YCbCr: UInt = 0x2u

const val JPEG_RGB: UInt = 0x3u

const val MIXERCONTROL_CONTROLTYPE_SRS_MTS: UInt = 0x20010006u

const val MIXERCONTROL_CONTROLTYPE_SRS_ONOFF: UInt = 0x20010007u

const val MIXERCONTROL_CONTROLTYPE_SRS_SYNTHSELECT: UInt = 0x20010008u

const val VP_COMMAND_GET: UInt = 0x1u

const val VP_COMMAND_SET: UInt = 0x2u

const val VP_FLAGS_TV_MODE: UInt = 0x1u

const val VP_FLAGS_TV_STANDARD: UInt = 0x2u

const val VP_FLAGS_FLICKER: UInt = 0x4u

const val VP_FLAGS_OVERSCAN: UInt = 0x8u

const val VP_FLAGS_MAX_UNSCALED: UInt = 0x10u

const val VP_FLAGS_POSITION: UInt = 0x20u

const val VP_FLAGS_BRIGHTNESS: UInt = 0x40u

const val VP_FLAGS_CONTRAST: UInt = 0x80u

const val VP_FLAGS_COPYPROTECT: UInt = 0x100u

const val VP_MODE_WIN_GRAPHICS: UInt = 0x1u

const val VP_MODE_TV_PLAYBACK: UInt = 0x2u

const val VP_TV_STANDARD_NTSC_M: UInt = 0x1u

const val VP_TV_STANDARD_NTSC_M_J: UInt = 0x2u

const val VP_TV_STANDARD_PAL_B: UInt = 0x4u

const val VP_TV_STANDARD_PAL_D: UInt = 0x8u

const val VP_TV_STANDARD_PAL_H: UInt = 0x10u

const val VP_TV_STANDARD_PAL_I: UInt = 0x20u

const val VP_TV_STANDARD_PAL_M: UInt = 0x40u

const val VP_TV_STANDARD_PAL_N: UInt = 0x80u

const val VP_TV_STANDARD_SECAM_B: UInt = 0x100u

const val VP_TV_STANDARD_SECAM_D: UInt = 0x200u

const val VP_TV_STANDARD_SECAM_G: UInt = 0x400u

const val VP_TV_STANDARD_SECAM_H: UInt = 0x800u

const val VP_TV_STANDARD_SECAM_K: UInt = 0x1000u

const val VP_TV_STANDARD_SECAM_K1: UInt = 0x2000u

const val VP_TV_STANDARD_SECAM_L: UInt = 0x4000u

const val VP_TV_STANDARD_WIN_VGA: UInt = 0x8000u

const val VP_TV_STANDARD_NTSC_433: UInt = 0x10000u

const val VP_TV_STANDARD_PAL_G: UInt = 0x20000u

const val VP_TV_STANDARD_PAL_60: UInt = 0x40000u

const val VP_TV_STANDARD_SECAM_L1: UInt = 0x80000u

const val VP_CP_TYPE_APS_TRIGGER: UInt = 0x1u

const val VP_CP_TYPE_MACROVISION: UInt = 0x2u

const val VP_CP_CMD_ACTIVATE: UInt = 0x1u

const val VP_CP_CMD_DEACTIVATE: UInt = 0x2u

const val VP_CP_CMD_CHANGE: UInt = 0x4u

const val ICVERSION: UInt = 0x104u

const val BI_1632: UInt = 0x32333631u

const val ICERR_OK: Int = 0

const val ICERR_DONTDRAW: Int = 1

const val ICERR_NEWPALETTE: Int = 2

const val ICERR_GOTOKEYFRAME: Int = 3

const val ICERR_STOPDRAWING: Int = 4

const val ICERR_UNSUPPORTED: Int = -1

const val ICERR_BADFORMAT: Int = -2

const val ICERR_MEMORY: Int = -3

const val ICERR_INTERNAL: Int = -4

const val ICERR_BADFLAGS: Int = -5

const val ICERR_BADPARAM: Int = -6

const val ICERR_BADSIZE: Int = -7

const val ICERR_BADHANDLE: Int = -8

const val ICERR_CANTUPDATE: Int = -9

const val ICERR_ABORT: Int = -10

const val ICERR_ERROR: Int = -100

const val ICERR_BADBITDEPTH: Int = -200

const val ICERR_BADIMAGESIZE: Int = -201

const val ICERR_CUSTOM: Int = -400

const val ICMODE_COMPRESS: UInt = 0x1u

const val ICMODE_DECOMPRESS: UInt = 0x2u

const val ICMODE_FASTDECOMPRESS: UInt = 0x3u

const val ICMODE_QUERY: UInt = 0x4u

const val ICMODE_FASTCOMPRESS: UInt = 0x5u

const val ICMODE_DRAW: UInt = 0x8u

const val ICMODE_INTERNALF_FUNCTION32: UInt = 0x8000u

const val ICMODE_INTERNALF_MASK: UInt = 0x8000u

const val AVIIF_TWOCC: Int = 2

const val ICQUALITY_LOW: UInt = 0x0u

const val ICQUALITY_HIGH: UInt = 0x2710u

const val ICQUALITY_DEFAULT: Int = -1

const val ICM_USER: UInt = 0x4000u

const val ICM_RESERVED_LOW: UInt = 0x5000u

const val ICM_RESERVED_HIGH: UInt = 0x6000u

const val ICM_GETSTATE: UInt = 0x5000u

const val ICM_SETSTATE: UInt = 0x5001u

const val ICM_GETINFO: UInt = 0x5002u

const val ICM_CONFIGURE: UInt = 0x500au

const val ICM_ABOUT: UInt = 0x500bu

const val ICM_GETERRORTEXT: UInt = 0x500cu

const val ICM_GETFORMATNAME: UInt = 0x5014u

const val ICM_ENUMFORMATS: UInt = 0x5015u

const val ICM_GETDEFAULTQUALITY: UInt = 0x501eu

const val ICM_GETQUALITY: UInt = 0x501fu

const val ICM_SETQUALITY: UInt = 0x5020u

const val ICM_SET: UInt = 0x5028u

const val ICM_GET: UInt = 0x5029u

const val ICM_COMPRESS_GET_FORMAT: UInt = 0x4004u

const val ICM_COMPRESS_GET_SIZE: UInt = 0x4005u

const val ICM_COMPRESS_QUERY: UInt = 0x4006u

const val ICM_COMPRESS_BEGIN: UInt = 0x4007u

const val ICM_COMPRESS: UInt = 0x4008u

const val ICM_COMPRESS_END: UInt = 0x4009u

const val ICM_DECOMPRESS_GET_FORMAT: UInt = 0x400au

const val ICM_DECOMPRESS_QUERY: UInt = 0x400bu

const val ICM_DECOMPRESS_BEGIN: UInt = 0x400cu

const val ICM_DECOMPRESS: UInt = 0x400du

const val ICM_DECOMPRESS_END: UInt = 0x400eu

const val ICM_DECOMPRESS_SET_PALETTE: UInt = 0x401du

const val ICM_DECOMPRESS_GET_PALETTE: UInt = 0x401eu

const val ICM_DRAW_QUERY: UInt = 0x401fu

const val ICM_DRAW_BEGIN: UInt = 0x400fu

const val ICM_DRAW_GET_PALETTE: UInt = 0x4010u

const val ICM_DRAW_UPDATE: UInt = 0x4011u

const val ICM_DRAW_START: UInt = 0x4012u

const val ICM_DRAW_STOP: UInt = 0x4013u

const val ICM_DRAW_BITS: UInt = 0x4014u

const val ICM_DRAW_END: UInt = 0x4015u

const val ICM_DRAW_GETTIME: UInt = 0x4020u

const val ICM_DRAW: UInt = 0x4021u

const val ICM_DRAW_WINDOW: UInt = 0x4022u

const val ICM_DRAW_SETTIME: UInt = 0x4023u

const val ICM_DRAW_REALIZE: UInt = 0x4024u

const val ICM_DRAW_FLUSH: UInt = 0x4025u

const val ICM_DRAW_RENDERBUFFER: UInt = 0x4026u

const val ICM_DRAW_START_PLAY: UInt = 0x4027u

const val ICM_DRAW_STOP_PLAY: UInt = 0x4028u

const val ICM_DRAW_SUGGESTFORMAT: UInt = 0x4032u

const val ICM_DRAW_CHANGEPALETTE: UInt = 0x4033u

const val ICM_DRAW_IDLE: UInt = 0x4034u

const val ICM_GETBUFFERSWANTED: UInt = 0x4029u

const val ICM_GETDEFAULTKEYFRAMERATE: UInt = 0x402au

const val ICM_DECOMPRESSEX_BEGIN: UInt = 0x403cu

const val ICM_DECOMPRESSEX_QUERY: UInt = 0x403du

const val ICM_DECOMPRESSEX: UInt = 0x403eu

const val ICM_DECOMPRESSEX_END: UInt = 0x403fu

const val ICM_COMPRESS_FRAMES_INFO: UInt = 0x4046u

const val ICM_COMPRESS_FRAMES: UInt = 0x4047u

const val ICM_SET_STATUS_PROC: UInt = 0x4048u

const val VIDCF_QUALITY: UInt = 0x1u

const val VIDCF_CRUNCH: UInt = 0x2u

const val VIDCF_TEMPORAL: UInt = 0x4u

const val VIDCF_COMPRESSFRAMES: UInt = 0x8u

const val VIDCF_DRAW: UInt = 0x10u

const val VIDCF_FASTTEMPORALC: UInt = 0x20u

const val VIDCF_FASTTEMPORALD: UInt = 0x80u

const val ICCOMPRESS_KEYFRAME: Int = 1

const val ICCOMPRESSFRAMES_PADDING: UInt = 0x1u

const val ICSTATUS_START: UInt = 0x0u

const val ICSTATUS_STATUS: UInt = 0x1u

const val ICSTATUS_END: UInt = 0x2u

const val ICSTATUS_ERROR: UInt = 0x3u

const val ICSTATUS_YIELD: UInt = 0x4u

const val ICDECOMPRESS_HURRYUP: Int = -2147483648

const val ICDECOMPRESS_UPDATE: Int = 1073741824

const val ICDECOMPRESS_PREROLL: Int = 536870912

const val ICDECOMPRESS_NULLFRAME: Int = 268435456

const val ICDECOMPRESS_NOTKEYFRAME: Int = 134217728

const val ICDRAW_QUERY: Int = 1

const val ICDRAW_FULLSCREEN: Int = 2

const val ICDRAW_HDC: Int = 4

const val ICDRAW_ANIMATE: Int = 8

const val ICDRAW_CONTINUE: Int = 16

const val ICDRAW_MEMORYDC: Int = 32

const val ICDRAW_UPDATING: Int = 64

const val ICDRAW_RENDER: Int = 128

const val ICDRAW_BUFFER: Int = 256

const val ICDRAW_HURRYUP: Int = -2147483648

const val ICDRAW_UPDATE: Int = 1073741824

const val ICDRAW_PREROLL: Int = 536870912

const val ICDRAW_NULLFRAME: Int = 268435456

const val ICDRAW_NOTKEYFRAME: Int = 134217728

const val ICINSTALL_UNICODE: UInt = 0x8000u

const val ICINSTALL_FUNCTION: UInt = 0x1u

const val ICINSTALL_DRIVER: UInt = 0x2u

const val ICINSTALL_HDRV: UInt = 0x4u

const val ICINSTALL_DRIVERW: UInt = 0x8002u

const val ICMF_CONFIGURE_QUERY: UInt = 0x1u

const val ICMF_ABOUT_QUERY: UInt = 0x1u

const val ICMF_COMPVARS_VALID: UInt = 0x1u

const val ICMF_CHOOSE_KEYFRAME: UInt = 0x1u

const val ICMF_CHOOSE_DATARATE: UInt = 0x2u

const val ICMF_CHOOSE_PREVIEW: UInt = 0x4u

const val ICMF_CHOOSE_ALLCOMPRESSORS: UInt = 0x8u

const val DDF_0001: UInt = 0x1u

const val DDF_UPDATE: UInt = 0x2u

const val DDF_SAME_HDC: UInt = 0x4u

const val DDF_SAME_DRAW: UInt = 0x8u

const val DDF_DONTDRAW: UInt = 0x10u

const val DDF_ANIMATE: UInt = 0x20u

const val DDF_BUFFER: UInt = 0x40u

const val DDF_JUSTDRAWIT: UInt = 0x80u

const val DDF_FULLSCREEN: UInt = 0x100u

const val DDF_BACKGROUNDPAL: UInt = 0x200u

const val DDF_NOTKEYFRAME: UInt = 0x400u

const val DDF_HURRYUP: UInt = 0x800u

const val DDF_HALFTONE: UInt = 0x1000u

const val DDF_2000: UInt = 0x2000u

const val DDF_PREROLL: UInt = 0x10u

const val DDF_SAME_DIB: UInt = 0x8u

const val DDF_SAME_SIZE: UInt = 0x8u

const val PD_CAN_DRAW_DIB: UInt = 0x1u

const val PD_CAN_STRETCHDIB: UInt = 0x2u

const val PD_STRETCHDIB_1_1_OK: UInt = 0x4u

const val PD_STRETCHDIB_1_2_OK: UInt = 0x8u

const val PD_STRETCHDIB_1_N_OK: UInt = 0x10u

const val AVIGETFRAMEF_BESTDISPLAYFMT: UInt = 0x1u

const val AVISTREAMINFO_DISABLED: UInt = 0x1u

const val AVISTREAMINFO_FORMATCHANGES: UInt = 0x10000u

const val AVIFILEINFO_HASINDEX: UInt = 0x10u

const val AVIFILEINFO_MUSTUSEINDEX: UInt = 0x20u

const val AVIFILEINFO_ISINTERLEAVED: UInt = 0x100u

const val AVIFILEINFO_WASCAPTUREFILE: UInt = 0x10000u

const val AVIFILEINFO_COPYRIGHTED: UInt = 0x20000u

const val AVIFILECAPS_CANREAD: UInt = 0x1u

const val AVIFILECAPS_CANWRITE: UInt = 0x2u

const val AVIFILECAPS_ALLKEYFRAMES: UInt = 0x10u

const val AVIFILECAPS_NOCOMPRESSION: UInt = 0x20u

const val AVICOMPRESSF_INTERLEAVE: UInt = 0x1u

const val AVICOMPRESSF_DATARATE: UInt = 0x2u

const val AVICOMPRESSF_KEYFRAMES: UInt = 0x4u

const val AVICOMPRESSF_VALID: UInt = 0x8u

val CLSID_AVISimpleUnMarshal: CValue<GUID> get() = guidOf(0x20009u, 0x0u, 0x0u, 0xc000000000000046uL)

val CLSID_AVIFile: CValue<GUID> get() = guidOf(0x20000u, 0x0u, 0x0u, 0xc000000000000046uL)

const val AVIFILEHANDLER_CANREAD: UInt = 0x1u

const val AVIFILEHANDLER_CANWRITE: UInt = 0x2u

const val AVIFILEHANDLER_CANACCEPTNONRGB: UInt = 0x4u

const val AVISTREAMREAD_CONVENIENT: Int = -1

const val FIND_DIR: Int = 15

const val FIND_NEXT: Int = 1

const val FIND_PREV: Int = 4

const val FIND_FROM_START: Int = 8

const val FIND_TYPE: Int = 240

const val FIND_KEY: Int = 16

const val FIND_ANY: Int = 32

const val FIND_FORMAT: Int = 64

const val FIND_RET: Int = 61440

const val FIND_POS: Int = 0

const val FIND_LENGTH: Int = 4096

const val FIND_OFFSET: Int = 8192

const val FIND_SIZE: Int = 12288

const val FIND_INDEX: Int = 16384

const val SEARCH_NEAREST: Int = 4

const val SEARCH_BACKWARD: Int = 4

const val SEARCH_FORWARD: Int = 1

const val SEARCH_KEY: Int = 16

const val SEARCH_ANY: Int = 32

const val AVIERR_OK: Int = 0

const val MCIWND_WINDOW_CLASS: String = "MCIWndClass"

const val MCIWNDOPENF_NEW: UInt = 0x1u

const val MCIWNDF_NOAUTOSIZEWINDOW: UInt = 0x1u

const val MCIWNDF_NOPLAYBAR: UInt = 0x2u

const val MCIWNDF_NOAUTOSIZEMOVIE: UInt = 0x4u

const val MCIWNDF_NOMENU: UInt = 0x8u

const val MCIWNDF_SHOWNAME: UInt = 0x10u

const val MCIWNDF_SHOWPOS: UInt = 0x20u

const val MCIWNDF_SHOWMODE: UInt = 0x40u

const val MCIWNDF_SHOWALL: UInt = 0x70u

const val MCIWNDF_NOTIFYMODE: UInt = 0x100u

const val MCIWNDF_NOTIFYPOS: UInt = 0x200u

const val MCIWNDF_NOTIFYSIZE: UInt = 0x400u

const val MCIWNDF_NOTIFYERROR: UInt = 0x1000u

const val MCIWNDF_NOTIFYALL: UInt = 0x1f00u

const val MCIWNDF_NOTIFYANSI: UInt = 0x80u

const val MCIWNDF_NOTIFYMEDIAA: UInt = 0x880u

const val MCIWNDF_NOTIFYMEDIAW: UInt = 0x800u

const val MCIWNDF_NOTIFYMEDIA: UInt = 0x800u

const val MCIWNDF_RECORD: UInt = 0x2000u

const val MCIWNDF_NOERRORDLG: UInt = 0x4000u

const val MCIWNDF_NOOPEN: UInt = 0x8000u

const val MCIWNDM_GETDEVICEID: UInt = 0x464u

const val MCIWNDM_GETSTART: UInt = 0x467u

const val MCIWNDM_GETLENGTH: UInt = 0x468u

const val MCIWNDM_GETEND: UInt = 0x469u

const val MCIWNDM_EJECT: UInt = 0x46bu

const val MCIWNDM_SETZOOM: UInt = 0x46cu

const val MCIWNDM_GETZOOM: UInt = 0x46du

const val MCIWNDM_SETVOLUME: UInt = 0x46eu

const val MCIWNDM_GETVOLUME: UInt = 0x46fu

const val MCIWNDM_SETSPEED: UInt = 0x470u

const val MCIWNDM_GETSPEED: UInt = 0x471u

const val MCIWNDM_SETREPEAT: UInt = 0x472u

const val MCIWNDM_GETREPEAT: UInt = 0x473u

const val MCIWNDM_REALIZE: UInt = 0x476u

const val MCIWNDM_VALIDATEMEDIA: UInt = 0x479u

const val MCIWNDM_PLAYFROM: UInt = 0x47au

const val MCIWNDM_PLAYTO: UInt = 0x47bu

const val MCIWNDM_GETPALETTE: UInt = 0x47eu

const val MCIWNDM_SETPALETTE: UInt = 0x47fu

const val MCIWNDM_SETTIMERS: UInt = 0x481u

const val MCIWNDM_SETACTIVETIMER: UInt = 0x482u

const val MCIWNDM_SETINACTIVETIMER: UInt = 0x483u

const val MCIWNDM_GETACTIVETIMER: UInt = 0x484u

const val MCIWNDM_GETINACTIVETIMER: UInt = 0x485u

const val MCIWNDM_CHANGESTYLES: UInt = 0x487u

const val MCIWNDM_GETSTYLES: UInt = 0x488u

const val MCIWNDM_GETALIAS: UInt = 0x489u

const val MCIWNDM_PLAYREVERSE: UInt = 0x48bu

const val MCIWNDM_GET_SOURCE: UInt = 0x48cu

const val MCIWNDM_PUT_SOURCE: UInt = 0x48du

const val MCIWNDM_GET_DEST: UInt = 0x48eu

const val MCIWNDM_PUT_DEST: UInt = 0x48fu

const val MCIWNDM_CAN_PLAY: UInt = 0x490u

const val MCIWNDM_CAN_WINDOW: UInt = 0x491u

const val MCIWNDM_CAN_RECORD: UInt = 0x492u

const val MCIWNDM_CAN_SAVE: UInt = 0x493u

const val MCIWNDM_CAN_EJECT: UInt = 0x494u

const val MCIWNDM_CAN_CONFIG: UInt = 0x495u

const val MCIWNDM_PALETTEKICK: UInt = 0x496u

const val MCIWNDM_OPENINTERFACE: UInt = 0x497u

const val MCIWNDM_SETOWNER: UInt = 0x498u

const val MCIWNDM_SENDSTRINGA: UInt = 0x465u

const val MCIWNDM_GETPOSITIONA: UInt = 0x466u

const val MCIWNDM_GETMODEA: UInt = 0x46au

const val MCIWNDM_SETTIMEFORMATA: UInt = 0x477u

const val MCIWNDM_GETTIMEFORMATA: UInt = 0x478u

const val MCIWNDM_GETFILENAMEA: UInt = 0x47cu

const val MCIWNDM_GETDEVICEA: UInt = 0x47du

const val MCIWNDM_GETERRORA: UInt = 0x480u

const val MCIWNDM_NEWA: UInt = 0x486u

const val MCIWNDM_RETURNSTRINGA: UInt = 0x48au

const val MCIWNDM_OPENA: UInt = 0x499u

const val MCIWNDM_SENDSTRINGW: UInt = 0x4c9u

const val MCIWNDM_GETPOSITIONW: UInt = 0x4cau

const val MCIWNDM_GETMODEW: UInt = 0x4ceu

const val MCIWNDM_SETTIMEFORMATW: UInt = 0x4dbu

const val MCIWNDM_GETTIMEFORMATW: UInt = 0x4dcu

const val MCIWNDM_GETFILENAMEW: UInt = 0x4e0u

const val MCIWNDM_GETDEVICEW: UInt = 0x4e1u

const val MCIWNDM_GETERRORW: UInt = 0x4e4u

const val MCIWNDM_NEWW: UInt = 0x4eau

const val MCIWNDM_RETURNSTRINGW: UInt = 0x4eeu

const val MCIWNDM_OPENW: UInt = 0x4fcu

const val MCIWNDM_SENDSTRING: UInt = 0x4c9u

const val MCIWNDM_GETPOSITION: UInt = 0x4cau

const val MCIWNDM_GETMODE: UInt = 0x4ceu

const val MCIWNDM_SETTIMEFORMAT: UInt = 0x4dbu

const val MCIWNDM_GETTIMEFORMAT: UInt = 0x4dcu

const val MCIWNDM_GETFILENAME: UInt = 0x4e0u

const val MCIWNDM_GETDEVICE: UInt = 0x4e1u

const val MCIWNDM_GETERROR: UInt = 0x4e4u

const val MCIWNDM_NEW: UInt = 0x4eau

const val MCIWNDM_RETURNSTRING: UInt = 0x4eeu

const val MCIWNDM_OPEN: UInt = 0x4fcu

const val MCIWNDM_NOTIFYMODE: UInt = 0x4c8u

const val MCIWNDM_NOTIFYPOS: UInt = 0x4c9u

const val MCIWNDM_NOTIFYSIZE: UInt = 0x4cau

const val MCIWNDM_NOTIFYMEDIA: UInt = 0x4cbu

const val MCIWNDM_NOTIFYERROR: UInt = 0x4cdu

const val MCIWND_START: Int = -1

const val MCIWND_END: Int = -2

const val MCI_OPEN: UInt = 0x803u

const val MCI_CLOSE: UInt = 0x804u

const val MCI_PLAY: UInt = 0x806u

const val MCI_SEEK: UInt = 0x807u

const val MCI_STOP: UInt = 0x808u

const val MCI_PAUSE: UInt = 0x809u

const val MCI_STEP: UInt = 0x80eu

const val MCI_RECORD: UInt = 0x80fu

const val MCI_SAVE: UInt = 0x813u

const val MCI_CUT: UInt = 0x851u

const val MCI_COPY: UInt = 0x852u

const val MCI_PASTE: UInt = 0x853u

const val MCI_RESUME: UInt = 0x855u

const val MCI_DELETE: UInt = 0x856u

const val MCI_MODE_NOT_READY: UInt = 0x20cu

const val MCI_MODE_STOP: UInt = 0x20du

const val MCI_MODE_PLAY: UInt = 0x20eu

const val MCI_MODE_RECORD: UInt = 0x20fu

const val MCI_MODE_SEEK: UInt = 0x210u

const val MCI_MODE_PAUSE: UInt = 0x211u

const val MCI_MODE_OPEN: UInt = 0x212u

const val DV_ERR_OK: UInt = 0x0u

const val DV_ERR_BASE: UInt = 0x1u

const val DV_ERR_NONSPECIFIC: UInt = 0x1u

const val DV_ERR_BADFORMAT: UInt = 0x2u

const val DV_ERR_STILLPLAYING: UInt = 0x3u

const val DV_ERR_UNPREPARED: UInt = 0x4u

const val DV_ERR_SYNC: UInt = 0x5u

const val DV_ERR_TOOMANYCHANNELS: UInt = 0x6u

const val DV_ERR_NOTDETECTED: UInt = 0x7u

const val DV_ERR_BADINSTALL: UInt = 0x8u

const val DV_ERR_CREATEPALETTE: UInt = 0x9u

const val DV_ERR_SIZEFIELD: UInt = 0xau

const val DV_ERR_PARAM1: UInt = 0xbu

const val DV_ERR_PARAM2: UInt = 0xcu

const val DV_ERR_CONFIG1: UInt = 0xdu

const val DV_ERR_CONFIG2: UInt = 0xeu

const val DV_ERR_FLAGS: UInt = 0xfu

const val DV_ERR_13: UInt = 0x10u

const val DV_ERR_NOTSUPPORTED: UInt = 0x11u

const val DV_ERR_NOMEM: UInt = 0x12u

const val DV_ERR_ALLOCATED: UInt = 0x13u

const val DV_ERR_BADDEVICEID: UInt = 0x14u

const val DV_ERR_INVALHANDLE: UInt = 0x15u

const val DV_ERR_BADERRNUM: UInt = 0x16u

const val DV_ERR_NO_BUFFERS: UInt = 0x17u

const val DV_ERR_MEM_CONFLICT: UInt = 0x18u

const val DV_ERR_IO_CONFLICT: UInt = 0x19u

const val DV_ERR_DMA_CONFLICT: UInt = 0x1au

const val DV_ERR_INT_CONFLICT: UInt = 0x1bu

const val DV_ERR_PROTECT_ONLY: UInt = 0x1cu

const val DV_ERR_LASTERROR: UInt = 0x1cu

const val DV_ERR_USER_MSG: UInt = 0x3e9u

const val DV_VM_OPEN: UInt = 0x3d0u

const val DV_VM_CLOSE: UInt = 0x3d1u

const val DV_VM_DATA: UInt = 0x3d2u

const val DV_VM_ERROR: UInt = 0x3d3u

const val VHDR_DONE: UInt = 0x1u

const val VHDR_PREPARED: UInt = 0x2u

const val VHDR_INQUEUE: UInt = 0x4u

const val VHDR_KEYFRAME: UInt = 0x8u

const val VHDR_VALID: UInt = 0xfu

const val VCAPS_OVERLAY: UInt = 0x1u

const val VCAPS_SRC_CAN_CLIP: UInt = 0x2u

const val VCAPS_DST_CAN_CLIP: UInt = 0x4u

const val VCAPS_CAN_SCALE: UInt = 0x8u

const val VIDEO_EXTERNALIN: UInt = 0x1u

const val VIDEO_EXTERNALOUT: UInt = 0x2u

const val VIDEO_IN: UInt = 0x4u

const val VIDEO_OUT: UInt = 0x8u

const val VIDEO_DLG_QUERY: UInt = 0x10u

const val VIDEO_CONFIGURE_QUERY: UInt = 0x8000u

const val VIDEO_CONFIGURE_SET: UInt = 0x1000u

const val VIDEO_CONFIGURE_GET: UInt = 0x2000u

const val VIDEO_CONFIGURE_QUERYSIZE: UInt = 0x1u

const val VIDEO_CONFIGURE_CURRENT: UInt = 0x10u

const val VIDEO_CONFIGURE_NOMINAL: UInt = 0x20u

const val VIDEO_CONFIGURE_MIN: UInt = 0x40u

const val VIDEO_CONFIGURE_MAX: UInt = 0x80u

const val DVM_USER: UInt = 0x4000u

const val DVM_CONFIGURE_START: UInt = 0x1000u

const val DVM_CONFIGURE_END: UInt = 0x1fffu

const val DVM_PALETTE: UInt = 0x1001u

const val DVM_FORMAT: UInt = 0x1002u

const val DVM_PALETTERGB555: UInt = 0x1003u

const val DVM_SRC_RECT: UInt = 0x1004u

const val DVM_DST_RECT: UInt = 0x1005u

const val WM_CAP_UNICODE_START: UInt = 0x464u

const val WM_CAP_GET_CAPSTREAMPTR: UInt = 0x401u

const val WM_CAP_SET_CALLBACK_ERRORW: UInt = 0x466u

const val WM_CAP_SET_CALLBACK_STATUSW: UInt = 0x467u

const val WM_CAP_SET_CALLBACK_ERRORA: UInt = 0x402u

const val WM_CAP_SET_CALLBACK_STATUSA: UInt = 0x403u

const val WM_CAP_SET_CALLBACK_ERROR: UInt = 0x466u

const val WM_CAP_SET_CALLBACK_STATUS: UInt = 0x467u

const val WM_CAP_SET_CALLBACK_YIELD: UInt = 0x404u

const val WM_CAP_SET_CALLBACK_FRAME: UInt = 0x405u

const val WM_CAP_SET_CALLBACK_VIDEOSTREAM: UInt = 0x406u

const val WM_CAP_SET_CALLBACK_WAVESTREAM: UInt = 0x407u

const val WM_CAP_GET_USER_DATA: UInt = 0x408u

const val WM_CAP_SET_USER_DATA: UInt = 0x409u

const val WM_CAP_DRIVER_CONNECT: UInt = 0x40au

const val WM_CAP_DRIVER_DISCONNECT: UInt = 0x40bu

const val WM_CAP_DRIVER_GET_NAMEA: UInt = 0x40cu

const val WM_CAP_DRIVER_GET_VERSIONA: UInt = 0x40du

const val WM_CAP_DRIVER_GET_NAMEW: UInt = 0x470u

const val WM_CAP_DRIVER_GET_VERSIONW: UInt = 0x471u

const val WM_CAP_DRIVER_GET_NAME: UInt = 0x470u

const val WM_CAP_DRIVER_GET_VERSION: UInt = 0x471u

const val WM_CAP_DRIVER_GET_CAPS: UInt = 0x40eu

const val WM_CAP_FILE_SET_CAPTURE_FILEA: UInt = 0x414u

const val WM_CAP_FILE_GET_CAPTURE_FILEA: UInt = 0x415u

const val WM_CAP_FILE_SAVEASA: UInt = 0x417u

const val WM_CAP_FILE_SAVEDIBA: UInt = 0x419u

const val WM_CAP_FILE_SET_CAPTURE_FILEW: UInt = 0x478u

const val WM_CAP_FILE_GET_CAPTURE_FILEW: UInt = 0x479u

const val WM_CAP_FILE_SAVEASW: UInt = 0x47bu

const val WM_CAP_FILE_SAVEDIBW: UInt = 0x47du

const val WM_CAP_FILE_SET_CAPTURE_FILE: UInt = 0x478u

const val WM_CAP_FILE_GET_CAPTURE_FILE: UInt = 0x479u

const val WM_CAP_FILE_SAVEAS: UInt = 0x47bu

const val WM_CAP_FILE_SAVEDIB: UInt = 0x47du

const val WM_CAP_FILE_ALLOCATE: UInt = 0x416u

const val WM_CAP_FILE_SET_INFOCHUNK: UInt = 0x418u

const val WM_CAP_EDIT_COPY: UInt = 0x41eu

const val WM_CAP_SET_AUDIOFORMAT: UInt = 0x423u

const val WM_CAP_GET_AUDIOFORMAT: UInt = 0x424u

const val WM_CAP_DLG_VIDEOFORMAT: UInt = 0x429u

const val WM_CAP_DLG_VIDEOSOURCE: UInt = 0x42au

const val WM_CAP_DLG_VIDEODISPLAY: UInt = 0x42bu

const val WM_CAP_GET_VIDEOFORMAT: UInt = 0x42cu

const val WM_CAP_SET_VIDEOFORMAT: UInt = 0x42du

const val WM_CAP_DLG_VIDEOCOMPRESSION: UInt = 0x42eu

const val WM_CAP_SET_PREVIEW: UInt = 0x432u

const val WM_CAP_SET_OVERLAY: UInt = 0x433u

const val WM_CAP_SET_PREVIEWRATE: UInt = 0x434u

const val WM_CAP_SET_SCALE: UInt = 0x435u

const val WM_CAP_GET_STATUS: UInt = 0x436u

const val WM_CAP_SET_SCROLL: UInt = 0x437u

const val WM_CAP_GRAB_FRAME: UInt = 0x43cu

const val WM_CAP_GRAB_FRAME_NOSTOP: UInt = 0x43du

const val WM_CAP_SEQUENCE: UInt = 0x43eu

const val WM_CAP_SEQUENCE_NOFILE: UInt = 0x43fu

const val WM_CAP_SET_SEQUENCE_SETUP: UInt = 0x440u

const val WM_CAP_GET_SEQUENCE_SETUP: UInt = 0x441u

const val WM_CAP_SET_MCI_DEVICEA: UInt = 0x442u

const val WM_CAP_GET_MCI_DEVICEA: UInt = 0x443u

const val WM_CAP_SET_MCI_DEVICEW: UInt = 0x4a6u

const val WM_CAP_GET_MCI_DEVICEW: UInt = 0x4a7u

const val WM_CAP_SET_MCI_DEVICE: UInt = 0x4a6u

const val WM_CAP_GET_MCI_DEVICE: UInt = 0x4a7u

const val WM_CAP_STOP: UInt = 0x444u

const val WM_CAP_ABORT: UInt = 0x445u

const val WM_CAP_SINGLE_FRAME_OPEN: UInt = 0x446u

const val WM_CAP_SINGLE_FRAME_CLOSE: UInt = 0x447u

const val WM_CAP_SINGLE_FRAME: UInt = 0x448u

const val WM_CAP_PAL_OPENA: UInt = 0x450u

const val WM_CAP_PAL_SAVEA: UInt = 0x451u

const val WM_CAP_PAL_OPENW: UInt = 0x4b4u

const val WM_CAP_PAL_SAVEW: UInt = 0x4b5u

const val WM_CAP_PAL_OPEN: UInt = 0x4b4u

const val WM_CAP_PAL_SAVE: UInt = 0x4b5u

const val WM_CAP_PAL_PASTE: UInt = 0x452u

const val WM_CAP_PAL_AUTOCREATE: UInt = 0x453u

const val WM_CAP_PAL_MANUALCREATE: UInt = 0x454u

const val WM_CAP_SET_CALLBACK_CAPCONTROL: UInt = 0x455u

const val WM_CAP_UNICODE_END: UInt = 0x4b5u

const val WM_CAP_END: UInt = 0x4b5u

const val AVSTREAMMASTER_AUDIO: UInt = 0x0u

const val AVSTREAMMASTER_NONE: UInt = 0x1u

const val CONTROLCALLBACK_PREROLL: UInt = 0x1u

const val CONTROLCALLBACK_CAPTURING: UInt = 0x2u

const val IDS_CAP_BEGIN: UInt = 0x12cu

const val IDS_CAP_END: UInt = 0x12du

const val IDS_CAP_INFO: UInt = 0x191u

const val IDS_CAP_OUTOFMEM: UInt = 0x192u

const val IDS_CAP_FILEEXISTS: UInt = 0x193u

const val IDS_CAP_ERRORPALOPEN: UInt = 0x194u

const val IDS_CAP_ERRORPALSAVE: UInt = 0x195u

const val IDS_CAP_ERRORDIBSAVE: UInt = 0x196u

const val IDS_CAP_DEFAVIEXT: UInt = 0x197u

const val IDS_CAP_DEFPALEXT: UInt = 0x198u

const val IDS_CAP_CANTOPEN: UInt = 0x199u

const val IDS_CAP_SEQ_MSGSTART: UInt = 0x19au

const val IDS_CAP_SEQ_MSGSTOP: UInt = 0x19bu

const val IDS_CAP_VIDEDITERR: UInt = 0x19cu

const val IDS_CAP_READONLYFILE: UInt = 0x19du

const val IDS_CAP_WRITEERROR: UInt = 0x19eu

const val IDS_CAP_NODISKSPACE: UInt = 0x19fu

const val IDS_CAP_SETFILESIZE: UInt = 0x1a0u

const val IDS_CAP_SAVEASPERCENT: UInt = 0x1a1u

const val IDS_CAP_DRIVER_ERROR: UInt = 0x1a2u

const val IDS_CAP_WAVE_OPEN_ERROR: UInt = 0x1a3u

const val IDS_CAP_WAVE_ALLOC_ERROR: UInt = 0x1a4u

const val IDS_CAP_WAVE_PREPARE_ERROR: UInt = 0x1a5u

const val IDS_CAP_WAVE_ADD_ERROR: UInt = 0x1a6u

const val IDS_CAP_WAVE_SIZE_ERROR: UInt = 0x1a7u

const val IDS_CAP_VIDEO_OPEN_ERROR: UInt = 0x1a8u

const val IDS_CAP_VIDEO_ALLOC_ERROR: UInt = 0x1a9u

const val IDS_CAP_VIDEO_PREPARE_ERROR: UInt = 0x1aau

const val IDS_CAP_VIDEO_ADD_ERROR: UInt = 0x1abu

const val IDS_CAP_VIDEO_SIZE_ERROR: UInt = 0x1acu

const val IDS_CAP_FILE_OPEN_ERROR: UInt = 0x1adu

const val IDS_CAP_FILE_WRITE_ERROR: UInt = 0x1aeu

const val IDS_CAP_RECORDING_ERROR: UInt = 0x1afu

const val IDS_CAP_RECORDING_ERROR2: UInt = 0x1b0u

const val IDS_CAP_AVI_INIT_ERROR: UInt = 0x1b1u

const val IDS_CAP_NO_FRAME_CAP_ERROR: UInt = 0x1b2u

const val IDS_CAP_NO_PALETTE_WARN: UInt = 0x1b3u

const val IDS_CAP_MCI_CONTROL_ERROR: UInt = 0x1b4u

const val IDS_CAP_MCI_CANT_STEP_ERROR: UInt = 0x1b5u

const val IDS_CAP_NO_AUDIO_CAP_ERROR: UInt = 0x1b6u

const val IDS_CAP_AVI_DRAWDIB_ERROR: UInt = 0x1b7u

const val IDS_CAP_COMPRESSOR_ERROR: UInt = 0x1b8u

const val IDS_CAP_AUDIO_DROP_ERROR: UInt = 0x1b9u

const val IDS_CAP_AUDIO_DROP_COMPERROR: UInt = 0x1bau

const val IDS_CAP_STAT_LIVE_MODE: UInt = 0x1f4u

const val IDS_CAP_STAT_OVERLAY_MODE: UInt = 0x1f5u

const val IDS_CAP_STAT_CAP_INIT: UInt = 0x1f6u

const val IDS_CAP_STAT_CAP_FINI: UInt = 0x1f7u

const val IDS_CAP_STAT_PALETTE_BUILD: UInt = 0x1f8u

const val IDS_CAP_STAT_OPTPAL_BUILD: UInt = 0x1f9u

const val IDS_CAP_STAT_I_FRAMES: UInt = 0x1fau

const val IDS_CAP_STAT_L_FRAMES: UInt = 0x1fbu

const val IDS_CAP_STAT_CAP_L_FRAMES: UInt = 0x1fcu

const val IDS_CAP_STAT_CAP_AUDIO: UInt = 0x1fdu

const val IDS_CAP_STAT_VIDEOCURRENT: UInt = 0x1feu

const val IDS_CAP_STAT_VIDEOAUDIO: UInt = 0x1ffu

const val IDS_CAP_STAT_VIDEOONLY: UInt = 0x200u

const val IDS_CAP_STAT_FRAMESDROPPED: UInt = 0x201u

const val JOYERR_NOERROR: UInt = 0x0u

const val JOYERR_PARMS: UInt = 0xa5u

const val JOYERR_NOCANDO: UInt = 0xa6u

const val JOYERR_UNPLUGGED: UInt = 0xa7u

const val JOY_BUTTON1: UInt = 0x1u

const val JOY_BUTTON2: UInt = 0x2u

const val JOY_BUTTON3: UInt = 0x4u

const val JOY_BUTTON4: UInt = 0x8u

const val JOY_BUTTON1CHG: UInt = 0x100u

const val JOY_BUTTON2CHG: UInt = 0x200u

const val JOY_BUTTON3CHG: UInt = 0x400u

const val JOY_BUTTON4CHG: UInt = 0x800u

const val JOY_BUTTON5: Int = 16

const val JOY_BUTTON6: Int = 32

const val JOY_BUTTON7: Int = 64

const val JOY_BUTTON8: Int = 128

const val JOY_BUTTON9: Int = 256

const val JOY_BUTTON10: Int = 512

const val JOY_BUTTON11: Int = 1024

const val JOY_BUTTON12: Int = 2048

const val JOY_BUTTON13: Int = 4096

const val JOY_BUTTON14: Int = 8192

const val JOY_BUTTON15: Int = 16384

const val JOY_BUTTON16: Int = 32768

const val JOY_BUTTON17: Int = 65536

const val JOY_BUTTON18: Int = 131072

const val JOY_BUTTON19: Int = 262144

const val JOY_BUTTON20: Int = 524288

const val JOY_BUTTON21: Int = 1048576

const val JOY_BUTTON22: Int = 2097152

const val JOY_BUTTON23: Int = 4194304

const val JOY_BUTTON24: Int = 8388608

const val JOY_BUTTON25: Int = 16777216

const val JOY_BUTTON26: Int = 33554432

const val JOY_BUTTON27: Int = 67108864

const val JOY_BUTTON28: Int = 134217728

const val JOY_BUTTON29: Int = 268435456

const val JOY_BUTTON30: Int = 536870912

const val JOY_BUTTON31: Int = 1073741824

const val JOY_BUTTON32: Int = -2147483648

const val JOY_POVFORWARD: UInt = 0x0u

const val JOY_POVRIGHT: UInt = 0x2328u

const val JOY_POVBACKWARD: UInt = 0x4650u

const val JOY_POVLEFT: UInt = 0x6978u

const val JOY_RETURNX: Int = 1

const val JOY_RETURNY: Int = 2

const val JOY_RETURNZ: Int = 4

const val JOY_RETURNR: Int = 8

const val JOY_RETURNU: Int = 16

const val JOY_RETURNV: Int = 32

const val JOY_RETURNPOV: Int = 64

const val JOY_RETURNBUTTONS: Int = 128

const val JOY_RETURNRAWDATA: Int = 256

const val JOY_RETURNPOVCTS: Int = 512

const val JOY_RETURNCENTERED: Int = 1024

const val JOY_USEDEADZONE: Int = 2048

const val JOY_CAL_READALWAYS: Int = 65536

const val JOY_CAL_READXYONLY: Int = 131072

const val JOY_CAL_READ3: Int = 262144

const val JOY_CAL_READ4: Int = 524288

const val JOY_CAL_READXONLY: Int = 1048576

const val JOY_CAL_READYONLY: Int = 2097152

const val JOY_CAL_READ5: Int = 4194304

const val JOY_CAL_READ6: Int = 8388608

const val JOY_CAL_READZONLY: Int = 16777216

const val JOY_CAL_READRONLY: Int = 33554432

const val JOY_CAL_READUONLY: Int = 67108864

const val JOY_CAL_READVONLY: Int = 134217728

const val JOYSTICKID1: UInt = 0x0u

const val JOYSTICKID2: UInt = 0x1u

const val JOYCAPS_HASZ: UInt = 0x1u

const val JOYCAPS_HASR: UInt = 0x2u

const val JOYCAPS_HASU: UInt = 0x4u

const val JOYCAPS_HASV: UInt = 0x8u

const val JOYCAPS_HASPOV: UInt = 0x10u

const val JOYCAPS_POV4DIR: UInt = 0x20u

const val JOYCAPS_POVCTS: UInt = 0x40u

const val DRV_LOAD: UInt = 0x1u

const val DRV_ENABLE: UInt = 0x2u

const val DRV_OPEN: UInt = 0x3u

const val DRV_CLOSE: UInt = 0x4u

const val DRV_DISABLE: UInt = 0x5u

const val DRV_FREE: UInt = 0x6u

const val DRV_CONFIGURE: UInt = 0x7u

const val DRV_QUERYCONFIGURE: UInt = 0x8u

const val DRV_INSTALL: UInt = 0x9u

const val DRV_REMOVE: UInt = 0xau

const val DRV_RESERVED: UInt = 0x800u

const val DRV_USER: UInt = 0x4000u

const val DRIVERS_SECTION: String = "DRIVERS32"

const val MCI_SECTION: String = "MCI32"

const val DCB_NOSWITCH: UInt = 0x8u

const val DCB_TYPEMASK: UInt = 0x7u

const val DCB_NULL: UInt = 0x0u

const val DCB_WINDOW: UInt = 0x1u

const val DCB_TASK: UInt = 0x2u

const val DCB_FUNCTION: UInt = 0x3u

const val DCB_EVENT: UInt = 0x5u

const val DRVM_INIT: UInt = 0x64u

const val DRVM_EXIT: UInt = 0x65u

const val DRVM_DISABLE: UInt = 0x66u

const val DRVM_ENABLE: UInt = 0x67u

const val DRVM_INIT_EX: UInt = 0x68u

const val DRVM_USER: UInt = 0x4000u

const val DRVM_MAPPER_RECONFIGURE: UInt = 0x2001u

const val DRVM_MAPPER_PREFERRED_GET: UInt = 0x2015u

const val DRVM_MAPPER_CONSOLEVOICECOM_GET: UInt = 0x2017u

const val DRV_QUERYDEVNODE: UInt = 0x802u

const val DRV_QUERYMAPPABLE: UInt = 0x805u

const val DRV_QUERYMODULE: UInt = 0x809u

const val DRV_PNPINSTALL: UInt = 0x80bu

const val DRV_QUERYDEVICEINTERFACE: UInt = 0x80cu

const val DRV_QUERYDEVICEINTERFACESIZE: UInt = 0x80du

const val DRV_QUERYSTRINGID: UInt = 0x80eu

const val DRV_QUERYSTRINGIDSIZE: UInt = 0x80fu

const val DRV_QUERYIDFROMSTRINGID: UInt = 0x810u

const val DRV_QUERYFUNCTIONINSTANCEID: UInt = 0x811u

const val DRV_QUERYFUNCTIONINSTANCEIDSIZE: UInt = 0x812u

const val DRVM_MAPPER_PREFERRED_FLAGS_PREFERREDONLY: UInt = 0x1u

const val DRVM_IOCTL: UInt = 0x100u

const val DRVM_ADD_THRU: UInt = 0x101u

const val DRVM_REMOVE_THRU: UInt = 0x102u

const val DRVM_IOCTL_LAST: UInt = 0x105u

const val DRVM_IOCTL_CMD_USER: Int = 0

const val DRVM_IOCTL_CMD_SYSTEM: Int = -2147483648

const val VADMAD_Device_ID: UInt = 0x444u

const val WODM_INIT: UInt = 0x64u

const val WIDM_INIT: UInt = 0x64u

const val WODM_INIT_EX: UInt = 0x68u

const val WIDM_INIT_EX: UInt = 0x68u

const val WODM_GETNUMDEVS: UInt = 0x3u

const val WODM_GETDEVCAPS: UInt = 0x4u

const val WODM_OPEN: UInt = 0x5u

const val WODM_CLOSE: UInt = 0x6u

const val WODM_PREPARE: UInt = 0x7u

const val WODM_UNPREPARE: UInt = 0x8u

const val WODM_WRITE: UInt = 0x9u

const val WODM_PAUSE: UInt = 0xau

const val WODM_RESTART: UInt = 0xbu

const val WODM_RESET: UInt = 0xcu

const val WODM_GETPOS: UInt = 0xdu

const val WODM_GETPITCH: UInt = 0xeu

const val WODM_SETPITCH: UInt = 0xfu

const val WODM_GETVOLUME: UInt = 0x10u

const val WODM_SETVOLUME: UInt = 0x11u

const val WODM_GETPLAYBACKRATE: UInt = 0x12u

const val WODM_SETPLAYBACKRATE: UInt = 0x13u

const val WODM_BREAKLOOP: UInt = 0x14u

const val WODM_PREFERRED: UInt = 0x15u

const val WODM_BUSY: UInt = 0x15u

const val WIDM_GETNUMDEVS: UInt = 0x32u

const val WIDM_GETDEVCAPS: UInt = 0x33u

const val WIDM_OPEN: UInt = 0x34u

const val WIDM_CLOSE: UInt = 0x35u

const val WIDM_PREPARE: UInt = 0x36u

const val WIDM_UNPREPARE: UInt = 0x37u

const val WIDM_ADDBUFFER: UInt = 0x38u

const val WIDM_START: UInt = 0x39u

const val WIDM_STOP: UInt = 0x3au

const val WIDM_RESET: UInt = 0x3bu

const val WIDM_GETPOS: UInt = 0x3cu

const val WIDM_PREFERRED: UInt = 0x3du

const val MIDI_IO_PACKED: Int = 0

const val MIDI_IO_COOKED: Int = 2

const val MODM_GETNUMDEVS: UInt = 0x1u

const val MODM_GETDEVCAPS: UInt = 0x2u

const val MODM_OPEN: UInt = 0x3u

const val MODM_CLOSE: UInt = 0x4u

const val MODM_PREPARE: UInt = 0x5u

const val MODM_UNPREPARE: UInt = 0x6u

const val MODM_DATA: UInt = 0x7u

const val MODM_LONGDATA: UInt = 0x8u

const val MODM_RESET: UInt = 0x9u

const val MODM_GETVOLUME: UInt = 0xau

const val MODM_SETVOLUME: UInt = 0xbu

const val MODM_CACHEPATCHES: UInt = 0xcu

const val MODM_CACHEDRUMPATCHES: UInt = 0xdu

const val MODM_STRMDATA: UInt = 0xeu

const val MODM_GETPOS: UInt = 0x11u

const val MODM_PAUSE: UInt = 0x12u

const val MODM_RESTART: UInt = 0x13u

const val MODM_STOP: UInt = 0x14u

const val MODM_PROPERTIES: UInt = 0x15u

const val MODM_PREFERRED: UInt = 0x16u

const val MODM_RECONFIGURE: UInt = 0x4768u

const val MIDM_GETNUMDEVS: UInt = 0x35u

const val MIDM_GETDEVCAPS: UInt = 0x36u

const val MIDM_OPEN: UInt = 0x37u

const val MIDM_CLOSE: UInt = 0x38u

const val MIDM_PREPARE: UInt = 0x39u

const val MIDM_UNPREPARE: UInt = 0x3au

const val MIDM_ADDBUFFER: UInt = 0x3bu

const val MIDM_START: UInt = 0x3cu

const val MIDM_STOP: UInt = 0x3du

const val MIDM_RESET: UInt = 0x3eu

const val AUXM_INIT: UInt = 0x64u

const val AUXM_INIT_EX: UInt = 0x68u

const val AUXDM_GETNUMDEVS: UInt = 0x3u

const val AUXDM_GETDEVCAPS: UInt = 0x4u

const val AUXDM_GETVOLUME: UInt = 0x5u

const val AUXDM_SETVOLUME: UInt = 0x6u

const val MXDM_INIT: UInt = 0x64u

const val MXDM_INIT_EX: UInt = 0x68u

const val MXDM_USER: UInt = 0x4000u

const val MXDM_BASE: UInt = 0x1u

const val MXDM_GETNUMDEVS: UInt = 0x1u

const val MXDM_GETDEVCAPS: UInt = 0x2u

const val MXDM_OPEN: UInt = 0x3u

const val MXDM_CLOSE: UInt = 0x4u

const val MXDM_GETLINEINFO: UInt = 0x5u

const val MXDM_GETLINECONTROLS: UInt = 0x6u

const val MXDM_GETCONTROLDETAILS: UInt = 0x7u

const val MXDM_SETCONTROLDETAILS: UInt = 0x8u

const val TDD_KILLTIMEREVENT: UInt = 0x800u

const val TDD_SETTIMEREVENT: UInt = 0x804u

const val TDD_GETSYSTEMTIME: UInt = 0x808u

const val TDD_GETDEVCAPS: UInt = 0x80cu

const val TDD_BEGINMINPERIOD: UInt = 0x810u

const val TDD_ENDMINPERIOD: UInt = 0x814u

const val JOY_CONFIGCHANGED_MSGSTRING: String = "MSJSTICK_VJOYD_MSGSTR"

const val JDD_GETNUMDEVS: UInt = 0x801u

const val JDD_GETDEVCAPS: UInt = 0x802u

const val JDD_GETPOS: UInt = 0x901u

const val JDD_SETCALIBRATION: UInt = 0x902u

const val JDD_CONFIGCHANGED: UInt = 0x903u

const val JDD_GETPOSEX: UInt = 0x904u

const val MCI_OPEN_DRIVER: UInt = 0x801u

const val MCI_CLOSE_DRIVER: UInt = 0x802u

const val MCI_FALSE: UInt = 0x213u

const val MCI_TRUE: UInt = 0x214u

const val MCI_FORMAT_MILLISECONDS_S: UInt = 0x215u

const val MCI_FORMAT_HMS_S: UInt = 0x216u

const val MCI_FORMAT_MSF_S: UInt = 0x217u

const val MCI_FORMAT_FRAMES_S: UInt = 0x218u

const val MCI_FORMAT_SMPTE_24_S: UInt = 0x219u

const val MCI_FORMAT_SMPTE_25_S: UInt = 0x21au

const val MCI_FORMAT_SMPTE_30_S: UInt = 0x21bu

const val MCI_FORMAT_SMPTE_30DROP_S: UInt = 0x21cu

const val MCI_FORMAT_BYTES_S: UInt = 0x21du

const val MCI_FORMAT_SAMPLES_S: UInt = 0x21eu

const val MCI_FORMAT_TMSF_S: UInt = 0x21fu

const val MCI_VD_FORMAT_TRACK_S: UInt = 0x405u

const val WAVE_FORMAT_PCM_S: UInt = 0x480u

const val WAVE_MAPPER_S: UInt = 0x481u

const val MCI_SEQ_MAPPER_S: UInt = 0x4c5u

const val MCI_SEQ_FILE_S: UInt = 0x4c6u

const val MCI_SEQ_MIDI_S: UInt = 0x4c7u

const val MCI_SEQ_SMPTE_S: UInt = 0x4c8u

const val MCI_SEQ_FORMAT_SONGPTR_S: UInt = 0x4c9u

const val MCI_SEQ_NONE_S: UInt = 0x4cau

const val MIDIMAPPER_S: UInt = 0x4cbu

const val MCI_MAX_DEVICE_TYPE_LENGTH: UInt = 0x50u

const val MCI_RESOURCE_RETURNED: UInt = 0x10000u

const val MCI_COLONIZED3_RETURN: UInt = 0x20000u

const val MCI_COLONIZED4_RETURN: UInt = 0x40000u

const val MCI_INTEGER_RETURNED: UInt = 0x80000u

const val MCI_RESOURCE_DRIVER: UInt = 0x100000u

const val MCI_COMMAND_HEAD: UInt = 0x0u

const val MCI_STRING: UInt = 0x1u

const val MCI_INTEGER: UInt = 0x2u

const val MCI_END_COMMAND: UInt = 0x3u

const val MCI_RETURN: UInt = 0x4u

const val MCI_FLAG: UInt = 0x5u

const val MCI_END_COMMAND_LIST: UInt = 0x6u

const val MCI_RECT: UInt = 0x7u

const val MCI_CONSTANT: UInt = 0x8u

const val MCI_END_CONSTANT: UInt = 0x9u

const val MCI_HWND: UInt = 0xau

const val MCI_HPAL: UInt = 0xbu

const val MCI_HDC: UInt = 0xcu

const val MCI_INTEGER64: UInt = 0xdu

const val TASKERR_NOTASKSUPPORT: UInt = 0x1u

const val TASKERR_OUTOFMEMORY: UInt = 0x2u

const val DRV_EXITSESSION: UInt = 0xbu

const val DRV_POWER: UInt = 0xfu

const val DRVCNF_CANCEL: UInt = 0x0u

const val DRVCNF_OK: UInt = 0x1u

const val DRVCNF_RESTART: UInt = 0x2u

const val DRV_CANCEL: UInt = 0x0u

const val DRV_OK: UInt = 0x1u

const val DRV_RESTART: UInt = 0x2u

const val DRV_MCI_LAST: UInt = 0x17ffu

const val MMIOERR_BASE: UInt = 0x100u

const val MMIOERR_FILENOTFOUND: UInt = 0x101u

const val MMIOERR_OUTOFMEMORY: UInt = 0x102u

const val MMIOERR_CANNOTOPEN: UInt = 0x103u

const val MMIOERR_CANNOTCLOSE: UInt = 0x104u

const val MMIOERR_CANNOTREAD: UInt = 0x105u

const val MMIOERR_CANNOTWRITE: UInt = 0x106u

const val MMIOERR_CANNOTSEEK: UInt = 0x107u

const val MMIOERR_CANNOTEXPAND: UInt = 0x108u

const val MMIOERR_CHUNKNOTFOUND: UInt = 0x109u

const val MMIOERR_UNBUFFERED: UInt = 0x10au

const val MMIOERR_PATHNOTFOUND: UInt = 0x10bu

const val MMIOERR_ACCESSDENIED: UInt = 0x10cu

const val MMIOERR_SHARINGVIOLATION: UInt = 0x10du

const val MMIOERR_NETWORKERROR: UInt = 0x10eu

const val MMIOERR_TOOMANYOPENFILES: UInt = 0x10fu

const val MMIOERR_INVALIDFILE: UInt = 0x110u

const val MMIO_RWMODE: UInt = 0x3u

const val MMIO_SHAREMODE: UInt = 0x70u

const val MMIO_CREATE: UInt = 0x1000u

const val MMIO_PARSE: UInt = 0x100u

const val MMIO_DELETE: UInt = 0x200u

const val MMIO_EXIST: UInt = 0x4000u

const val MMIO_ALLOCBUF: UInt = 0x10000u

const val MMIO_GETTEMP: UInt = 0x20000u

const val MMIO_DIRTY: UInt = 0x10000000u

const val MMIO_READ: UInt = 0x0u

const val MMIO_WRITE: UInt = 0x1u

const val MMIO_READWRITE: UInt = 0x2u

const val MMIO_COMPAT: UInt = 0x0u

const val MMIO_EXCLUSIVE: UInt = 0x10u

const val MMIO_DENYWRITE: UInt = 0x20u

const val MMIO_DENYREAD: UInt = 0x30u

const val MMIO_DENYNONE: UInt = 0x40u

const val MMIO_FHOPEN: UInt = 0x10u

const val MMIO_EMPTYBUF: UInt = 0x10u

const val MMIO_TOUPPER: UInt = 0x10u

const val MMIO_INSTALLPROC: UInt = 0x10000u

const val MMIO_GLOBALPROC: UInt = 0x10000000u

const val MMIO_REMOVEPROC: UInt = 0x20000u

const val MMIO_UNICODEPROC: UInt = 0x1000000u

const val MMIO_FINDPROC: UInt = 0x40000u

const val MMIO_FINDCHUNK: UInt = 0x10u

const val MMIO_FINDRIFF: UInt = 0x20u

const val MMIO_FINDLIST: UInt = 0x40u

const val MMIO_CREATERIFF: UInt = 0x20u

const val MMIO_CREATELIST: UInt = 0x40u

const val MMIOM_READ: UInt = 0x0u

const val MMIOM_WRITE: UInt = 0x1u

const val MMIOM_SEEK: UInt = 0x2u

const val MMIOM_OPEN: UInt = 0x3u

const val MMIOM_CLOSE: UInt = 0x4u

const val MMIOM_WRITEFLUSH: UInt = 0x5u

const val MMIOM_RENAME: UInt = 0x6u

const val MMIOM_USER: UInt = 0x8000u

const val SEEK_SET: UInt = 0x0u

const val SEEK_CUR: UInt = 0x1u

const val SEEK_END: UInt = 0x2u

const val MMIO_DEFAULTBUFFER: UInt = 0x2000u

const val FACILITY_NS: UInt = 0xdu

const val MCI_MCIAVI_PLAY_WINDOW: Int = 16777216

const val MCI_MCIAVI_PLAY_FULLSCREEN: Int = 33554432

const val MCI_MCIAVI_PLAY_FULLBY2: Int = 67108864

const val MCI_AVI_STATUS_FRAMES_SKIPPED: Int = 32769

const val MCI_AVI_STATUS_LAST_PLAY_SPEED: Int = 32770

const val MCI_AVI_STATUS_AUDIO_BREAKS: Int = 32771

const val MCI_AVI_SETVIDEO_DRAW_PROCEDURE: Int = 32768

const val MCI_AVI_SETVIDEO_PALETTE_COLOR: Int = 33024

const val MCI_AVI_SETVIDEO_PALETTE_HALFTONE: Int = 65535

const val MCIERR_AVI_OLDAVIFORMAT: UInt = 0x264u

const val MCIERR_AVI_NOTINTERLEAVED: UInt = 0x265u

const val MCIERR_AVI_NODISPDIB: UInt = 0x266u

const val MCIERR_AVI_CANTPLAYFULLSCREEN: UInt = 0x267u

const val MCIERR_AVI_TOOBIGFORVGA: UInt = 0x268u

const val MCIERR_AVI_NOCOMPRESSOR: UInt = 0x269u

const val MCIERR_AVI_DISPLAYERROR: UInt = 0x26au

const val MCIERR_AVI_AUDIOERROR: UInt = 0x26bu

const val MCIERR_AVI_BADPALETTE: UInt = 0x26cu

const val DLG_ACMFORMATCHOOSE_ID: UInt = 0x46u

const val IDD_ACMFORMATCHOOSE_BTN_HELP: UInt = 0x9u

const val IDD_ACMFORMATCHOOSE_CMB_CUSTOM: UInt = 0x64u

const val IDD_ACMFORMATCHOOSE_CMB_FORMATTAG: UInt = 0x65u

const val IDD_ACMFORMATCHOOSE_CMB_FORMAT: UInt = 0x66u

const val IDD_ACMFORMATCHOOSE_BTN_SETNAME: UInt = 0x67u

const val IDD_ACMFORMATCHOOSE_BTN_DELNAME: UInt = 0x68u

const val DLG_ACMFILTERCHOOSE_ID: UInt = 0x47u

const val IDD_ACMFILTERCHOOSE_BTN_HELP: UInt = 0x9u

const val IDD_ACMFILTERCHOOSE_CMB_CUSTOM: UInt = 0x64u

const val IDD_ACMFILTERCHOOSE_CMB_FILTERTAG: UInt = 0x65u

const val IDD_ACMFILTERCHOOSE_CMB_FILTER: UInt = 0x66u

const val IDD_ACMFILTERCHOOSE_BTN_SETNAME: UInt = 0x67u

const val IDD_ACMFILTERCHOOSE_BTN_DELNAME: UInt = 0x68u

const val FACILITY_NS_WIN32: UInt = 0x7u

const val NS_S_CALLPENDING: Int = 851968

const val NS_S_CALLABORTED: Int = 851969

const val NS_S_STREAM_TRUNCATED: Int = 851970

const val NS_W_SERVER_BANDWIDTH_LIMIT: Int = -2146631677

const val NS_W_FILE_BANDWIDTH_LIMIT: Int = -2146631676

const val NS_E_NOCONNECTION: Int = -1072889851

const val NS_E_CANNOTCONNECT: Int = -1072889850

const val NS_E_CANNOTDESTROYTITLE: Int = -1072889849

const val NS_E_CANNOTRENAMETITLE: Int = -1072889848

const val NS_E_CANNOTOFFLINEDISK: Int = -1072889847

const val NS_E_CANNOTONLINEDISK: Int = -1072889846

const val NS_E_NOREGISTEREDWALKER: Int = -1072889845

const val NS_E_NOFUNNEL: Int = -1072889844

const val NS_E_NO_LOCALPLAY: Int = -1072889843

const val NS_E_NETWORK_BUSY: Int = -1072889842

const val NS_E_TOO_MANY_SESS: Int = -1072889841

const val NS_E_ALREADY_CONNECTED: Int = -1072889840

const val NS_E_INVALID_INDEX: Int = -1072889839

const val NS_E_PROTOCOL_MISMATCH: Int = -1072889838

const val NS_E_TIMEOUT: Int = -1072889837

const val NS_E_NET_WRITE: Int = -1072889836

const val NS_E_NET_READ: Int = -1072889835

const val NS_E_DISK_WRITE: Int = -1072889834

const val NS_E_DISK_READ: Int = -1072889833

const val NS_E_FILE_WRITE: Int = -1072889832

const val NS_E_FILE_READ: Int = -1072889831

const val NS_E_FILE_NOT_FOUND: Int = -1072889830

const val NS_E_FILE_EXISTS: Int = -1072889829

const val NS_E_INVALID_NAME: Int = -1072889828

const val NS_E_FILE_OPEN_FAILED: Int = -1072889827

const val NS_E_FILE_ALLOCATION_FAILED: Int = -1072889826

const val NS_E_FILE_INIT_FAILED: Int = -1072889825

const val NS_E_FILE_PLAY_FAILED: Int = -1072889824

const val NS_E_SET_DISK_UID_FAILED: Int = -1072889823

const val NS_E_INDUCED: Int = -1072889822

const val NS_E_CCLINK_DOWN: Int = -1072889821

const val NS_E_INTERNAL: Int = -1072889820

const val NS_E_BUSY: Int = -1072889819

const val NS_E_UNRECOGNIZED_STREAM_TYPE: Int = -1072889818

const val NS_E_NETWORK_SERVICE_FAILURE: Int = -1072889817

const val NS_E_NETWORK_RESOURCE_FAILURE: Int = -1072889816

const val NS_E_CONNECTION_FAILURE: Int = -1072889815

const val NS_E_SHUTDOWN: Int = -1072889814

const val NS_E_INVALID_REQUEST: Int = -1072889813

const val NS_E_INSUFFICIENT_BANDWIDTH: Int = -1072889812

const val NS_E_NOT_REBUILDING: Int = -1072889811

const val NS_E_LATE_OPERATION: Int = -1072889810

const val NS_E_INVALID_DATA: Int = -1072889809

const val NS_E_FILE_BANDWIDTH_LIMIT: Int = -1072889808

const val NS_E_OPEN_FILE_LIMIT: Int = -1072889807

const val NS_E_BAD_CONTROL_DATA: Int = -1072889806

const val NS_E_NO_STREAM: Int = -1072889805

const val NS_E_STREAM_END: Int = -1072889804

const val NS_E_SERVER_NOT_FOUND: Int = -1072889803

const val NS_E_DUPLICATE_NAME: Int = -1072889802

const val NS_E_DUPLICATE_ADDRESS: Int = -1072889801

const val NS_E_BAD_MULTICAST_ADDRESS: Int = -1072889800

const val NS_E_BAD_ADAPTER_ADDRESS: Int = -1072889799

const val NS_E_BAD_DELIVERY_MODE: Int = -1072889798

const val NS_E_INVALID_CHANNEL: Int = -1072889797

const val NS_E_INVALID_STREAM: Int = -1072889796

const val NS_E_INVALID_ARCHIVE: Int = -1072889795

const val NS_E_NOTITLES: Int = -1072889794

const val NS_E_INVALID_CLIENT: Int = -1072889793

const val NS_E_INVALID_BLACKHOLE_ADDRESS: Int = -1072889792

const val NS_E_INCOMPATIBLE_FORMAT: Int = -1072889791

const val NS_E_INVALID_KEY: Int = -1072889790

const val NS_E_INVALID_PORT: Int = -1072889789

const val NS_E_INVALID_TTL: Int = -1072889788

const val NS_E_STRIDE_REFUSED: Int = -1072889787

const val NS_E_MMSAUTOSERVER_CANTFINDWALKER: Int = -1072889786

const val NS_E_MAX_BITRATE: Int = -1072889785

const val NS_E_LOGFILEPERIOD: Int = -1072889784

const val NS_E_MAX_CLIENTS: Int = -1072889783

const val NS_E_LOG_FILE_SIZE: Int = -1072889782

const val NS_E_MAX_FILERATE: Int = -1072889781

const val NS_E_WALKER_UNKNOWN: Int = -1072889780

const val NS_E_WALKER_SERVER: Int = -1072889779

const val NS_E_WALKER_USAGE: Int = -1072889778

const val NS_I_TIGER_START: Int = 1074593871

const val NS_E_TIGER_FAIL: Int = -1072889776

const val NS_I_CUB_START: Int = 1074593873

const val NS_I_CUB_RUNNING: Int = 1074593874

const val NS_E_CUB_FAIL: Int = -1072889773

const val NS_I_DISK_START: Int = 1074593876

const val NS_E_DISK_FAIL: Int = -1072889771

const val NS_I_DISK_REBUILD_STARTED: Int = 1074593878

const val NS_I_DISK_REBUILD_FINISHED: Int = 1074593879

const val NS_I_DISK_REBUILD_ABORTED: Int = 1074593880

const val NS_I_LIMIT_FUNNELS: Int = 1074593881

const val NS_I_START_DISK: Int = 1074593882

const val NS_I_STOP_DISK: Int = 1074593883

const val NS_I_STOP_CUB: Int = 1074593884

const val NS_I_KILL_USERSESSION: Int = 1074593885

const val NS_I_KILL_CONNECTION: Int = 1074593886

const val NS_I_REBUILD_DISK: Int = 1074593887

const val NS_W_UNKNOWN_EVENT: Int = -2146631584

const val NS_E_MAX_FUNNELS_ALERT: Int = -1072889760

const val NS_E_ALLOCATE_FILE_FAIL: Int = -1072889759

const val NS_E_PAGING_ERROR: Int = -1072889758

const val NS_E_BAD_BLOCK0_VERSION: Int = -1072889757

const val NS_E_BAD_DISK_UID: Int = -1072889756

const val NS_E_BAD_FSMAJOR_VERSION: Int = -1072889755

const val NS_E_BAD_STAMPNUMBER: Int = -1072889754

const val NS_E_PARTIALLY_REBUILT_DISK: Int = -1072889753

const val NS_E_ENACTPLAN_GIVEUP: Int = -1072889752

const val MCMADM_I_NO_EVENTS: Int = 1074593897

const val MCMADM_E_REGKEY_NOT_FOUND: Int = -1072889750

const val NS_E_NO_FORMATS: Int = -1072889749

const val NS_E_NO_REFERENCES: Int = -1072889748

const val NS_E_WAVE_OPEN: Int = -1072889747

const val NS_I_LOGGING_FAILED: Int = 1074593902

const val NS_E_CANNOTCONNECTEVENTS: Int = -1072889745

const val NS_I_LIMIT_BANDWIDTH: Int = 1074593904

const val NS_E_NO_DEVICE: Int = -1072889743

const val NS_E_NO_SPECIFIED_DEVICE: Int = -1072889742

const val NS_E_NOTHING_TO_DO: Int = -1072887823

const val NS_E_NO_MULTICAST: Int = -1072887822

const val NS_E_MONITOR_GIVEUP: Int = -1072889656

const val NS_E_REMIRRORED_DISK: Int = -1072889655

const val NS_E_INSUFFICIENT_DATA: Int = -1072889654

const val NS_E_ASSERT: Int = -1072889653

const val NS_E_BAD_ADAPTER_NAME: Int = -1072889652

const val NS_E_NOT_LICENSED: Int = -1072889651

const val NS_E_NO_SERVER_CONTACT: Int = -1072889650

const val NS_E_TOO_MANY_TITLES: Int = -1072889649

const val NS_E_TITLE_SIZE_EXCEEDED: Int = -1072889648

const val NS_E_UDP_DISABLED: Int = -1072889647

const val NS_E_TCP_DISABLED: Int = -1072889646

const val NS_E_HTTP_DISABLED: Int = -1072889645

const val NS_E_LICENSE_EXPIRED: Int = -1072889644

const val NS_E_TITLE_BITRATE: Int = -1072889643

const val NS_E_EMPTY_PROGRAM_NAME: Int = -1072889642

const val NS_E_MISSING_CHANNEL: Int = -1072889641

const val NS_E_NO_CHANNELS: Int = -1072889640

const val NS_E_INVALID_INDEX2: Int = -1072889639

const val NS_E_CUB_FAIL_LINK: Int = -1072889456

const val NS_I_CUB_UNFAIL_LINK: Int = 1074594193

const val NS_E_BAD_CUB_UID: Int = -1072889454

const val NS_I_RESTRIPE_START: Int = 1074594195

const val NS_I_RESTRIPE_DONE: Int = 1074594196

const val NS_E_GLITCH_MODE: Int = -1072889451

const val NS_I_RESTRIPE_DISK_OUT: Int = 1074594198

const val NS_I_RESTRIPE_CUB_OUT: Int = 1074594199

const val NS_I_DISK_STOP: Int = 1074594200

const val NS_I_CATATONIC_FAILURE: Int = -2146631271

const val NS_I_CATATONIC_AUTO_UNFAIL: Int = -2146631270

const val NS_E_NO_MEDIA_PROTOCOL: Int = -1072889445

const val NS_E_INVALID_INPUT_FORMAT: Int = -1072886856

const val NS_E_MSAUDIO_NOT_INSTALLED: Int = -1072886855

const val NS_E_UNEXPECTED_MSAUDIO_ERROR: Int = -1072886854

const val NS_E_INVALID_OUTPUT_FORMAT: Int = -1072886853

const val NS_E_NOT_CONFIGURED: Int = -1072886852

const val NS_E_PROTECTED_CONTENT: Int = -1072886851

const val NS_E_LICENSE_REQUIRED: Int = -1072886850

const val NS_E_TAMPERED_CONTENT: Int = -1072886849

const val NS_E_LICENSE_OUTOFDATE: Int = -1072886848

const val NS_E_LICENSE_INCORRECT_RIGHTS: Int = -1072886847

const val NS_E_AUDIO_CODEC_NOT_INSTALLED: Int = -1072886846

const val NS_E_AUDIO_CODEC_ERROR: Int = -1072886845

const val NS_E_VIDEO_CODEC_NOT_INSTALLED: Int = -1072886844

const val NS_E_VIDEO_CODEC_ERROR: Int = -1072886843

const val NS_E_INVALIDPROFILE: Int = -1072886842

const val NS_E_INCOMPATIBLE_VERSION: Int = -1072886841

const val NS_S_REBUFFERING: Int = 854984

const val NS_S_DEGRADING_QUALITY: Int = 854985

const val NS_E_OFFLINE_MODE: Int = -1072886838

const val NS_E_NOT_CONNECTED: Int = -1072886837

const val NS_E_TOO_MUCH_DATA: Int = -1072886836

const val NS_E_UNSUPPORTED_PROPERTY: Int = -1072886835

const val NS_E_8BIT_WAVE_UNSUPPORTED: Int = -1072886834

const val NS_E_NO_MORE_SAMPLES: Int = -1072886833

const val NS_E_INVALID_SAMPLING_RATE: Int = -1072886832

const val NS_E_MAX_PACKET_SIZE_TOO_SMALL: Int = -1072886831

const val NS_E_LATE_PACKET: Int = -1072886830

const val NS_E_DUPLICATE_PACKET: Int = -1072886829

const val NS_E_SDK_BUFFERTOOSMALL: Int = -1072886828

const val NS_E_INVALID_NUM_PASSES: Int = -1072886827

const val NS_E_ATTRIBUTE_READ_ONLY: Int = -1072886826

const val NS_E_ATTRIBUTE_NOT_ALLOWED: Int = -1072886825

const val NS_E_INVALID_EDL: Int = -1072886824

const val NS_E_DATA_UNIT_EXTENSION_TOO_LARGE: Int = -1072886823

const val NS_E_CODEC_DMO_ERROR: Int = -1072886822

const val NS_S_TRANSCRYPTOR_EOF: Int = 855003

const val NS_E_FEATURE_DISABLED_BY_GROUP_POLICY: Int = -1072886820

const val NS_E_FEATURE_DISABLED_IN_SKU: Int = -1072886819

const val NS_E_WMDRM_DEPRECATED: Int = -1072886818

const val NS_E_NO_CD: Int = -1072885856

const val NS_E_CANT_READ_DIGITAL: Int = -1072885855

const val NS_E_DEVICE_DISCONNECTED: Int = -1072885854

const val NS_E_DEVICE_NOT_SUPPORT_FORMAT: Int = -1072885853

const val NS_E_SLOW_READ_DIGITAL: Int = -1072885852

const val NS_E_MIXER_INVALID_LINE: Int = -1072885851

const val NS_E_MIXER_INVALID_CONTROL: Int = -1072885850

const val NS_E_MIXER_INVALID_VALUE: Int = -1072885849

const val NS_E_MIXER_UNKNOWN_MMRESULT: Int = -1072885848

const val NS_E_USER_STOP: Int = -1072885847

const val NS_E_MP3_FORMAT_NOT_FOUND: Int = -1072885846

const val NS_E_CD_READ_ERROR_NO_CORRECTION: Int = -1072885845

const val NS_E_CD_READ_ERROR: Int = -1072885844

const val NS_E_CD_SLOW_COPY: Int = -1072885843

const val NS_E_CD_COPYTO_CD: Int = -1072885842

const val NS_E_MIXER_NODRIVER: Int = -1072885841

const val NS_E_REDBOOK_ENABLED_WHILE_COPYING: Int = -1072885840

const val NS_E_CD_REFRESH: Int = -1072885839

const val NS_E_CD_DRIVER_PROBLEM: Int = -1072885838

const val NS_E_WONT_DO_DIGITAL: Int = -1072885837

const val NS_E_WMPXML_NOERROR: Int = -1072885836

const val NS_E_WMPXML_ENDOFDATA: Int = -1072885835

const val NS_E_WMPXML_PARSEERROR: Int = -1072885834

const val NS_E_WMPXML_ATTRIBUTENOTFOUND: Int = -1072885833

const val NS_E_WMPXML_PINOTFOUND: Int = -1072885832

const val NS_E_WMPXML_EMPTYDOC: Int = -1072885831

const val NS_E_WMP_PATH_ALREADY_IN_LIBRARY: Int = -1072885830

const val NS_E_WMP_FILESCANALREADYSTARTED: Int = -1072885826

const val NS_E_WMP_HME_INVALIDOBJECTID: Int = -1072885825

const val NS_E_WMP_MF_CODE_EXPIRED: Int = -1072885824

const val NS_E_WMP_HME_NOTSEARCHABLEFORITEMS: Int = -1072885823

const val NS_E_WMP_HME_STALEREQUEST: Int = -1072885822

const val NS_E_WMP_ADDTOLIBRARY_FAILED: Int = -1072885817

const val NS_E_WMP_WINDOWSAPIFAILURE: Int = -1072885816

const val NS_E_WMP_RECORDING_NOT_ALLOWED: Int = -1072885815

const val NS_E_DEVICE_NOT_READY: Int = -1072885814

const val NS_E_DAMAGED_FILE: Int = -1072885813

const val NS_E_MPDB_GENERIC: Int = -1072885812

const val NS_E_FILE_FAILED_CHECKS: Int = -1072885811

const val NS_E_MEDIA_LIBRARY_FAILED: Int = -1072885810

const val NS_E_SHARING_VIOLATION: Int = -1072885809

const val NS_E_NO_ERROR_STRING_FOUND: Int = -1072885808

const val NS_E_WMPOCX_NO_REMOTE_CORE: Int = -1072885807

const val NS_E_WMPOCX_NO_ACTIVE_CORE: Int = -1072885806

const val NS_E_WMPOCX_NOT_RUNNING_REMOTELY: Int = -1072885805

const val NS_E_WMPOCX_NO_REMOTE_WINDOW: Int = -1072885804

const val NS_E_WMPOCX_ERRORMANAGERNOTAVAILABLE: Int = -1072885803

const val NS_E_PLUGIN_NOTSHUTDOWN: Int = -1072885802

const val NS_E_WMP_CANNOT_FIND_FOLDER: Int = -1072885801

const val NS_E_WMP_STREAMING_RECORDING_NOT_ALLOWED: Int = -1072885800

const val NS_E_WMP_PLUGINDLL_NOTFOUND: Int = -1072885799

const val NS_E_NEED_TO_ASK_USER: Int = -1072885798

const val NS_E_WMPOCX_PLAYER_NOT_DOCKED: Int = -1072885797

const val NS_E_WMP_EXTERNAL_NOTREADY: Int = -1072885796

const val NS_E_WMP_MLS_STALE_DATA: Int = -1072885795

const val NS_E_WMP_UI_SUBCONTROLSNOTSUPPORTED: Int = -1072885794

const val NS_E_WMP_UI_VERSIONMISMATCH: Int = -1072885793

const val NS_E_WMP_UI_NOTATHEMEFILE: Int = -1072885792

const val NS_E_WMP_UI_SUBELEMENTNOTFOUND: Int = -1072885791

const val NS_E_WMP_UI_VERSIONPARSE: Int = -1072885790

const val NS_E_WMP_UI_VIEWIDNOTFOUND: Int = -1072885789

const val NS_E_WMP_UI_PASSTHROUGH: Int = -1072885788

const val NS_E_WMP_UI_OBJECTNOTFOUND: Int = -1072885787

const val NS_E_WMP_UI_SECONDHANDLER: Int = -1072885786

const val NS_E_WMP_UI_NOSKININZIP: Int = -1072885785

const val NS_S_WMP_UI_VERSIONMISMATCH: Int = 856040

const val NS_S_WMP_EXCEPTION: Int = 856041

const val NS_E_WMP_URLDOWNLOADFAILED: Int = -1072885782

const val NS_E_WMPOCX_UNABLE_TO_LOAD_SKIN: Int = -1072885781

const val NS_E_WMP_INVALID_SKIN: Int = -1072885780

const val NS_E_WMP_SENDMAILFAILED: Int = -1072885779

const val NS_E_WMP_LOCKEDINSKINMODE: Int = -1072885778

const val NS_E_WMP_FAILED_TO_SAVE_FILE: Int = -1072885777

const val NS_E_WMP_SAVEAS_READONLY: Int = -1072885776

const val NS_E_WMP_FAILED_TO_SAVE_PLAYLIST: Int = -1072885775

const val NS_E_WMP_FAILED_TO_OPEN_WMD: Int = -1072885774

const val NS_E_WMP_CANT_PLAY_PROTECTED: Int = -1072885773

const val NS_E_SHARING_STATE_OUT_OF_SYNC: Int = -1072885772

const val NS_E_WMPOCX_REMOTE_PLAYER_ALREADY_RUNNING: Int = -1072885766

const val NS_E_WMP_RBC_JPGMAPPINGIMAGE: Int = -1072885756

const val NS_E_WMP_JPGTRANSPARENCY: Int = -1072885755

const val NS_E_WMP_INVALID_MAX_VAL: Int = -1072885751

const val NS_E_WMP_INVALID_MIN_VAL: Int = -1072885750

const val NS_E_WMP_CS_JPGPOSITIONIMAGE: Int = -1072885746

const val NS_E_WMP_CS_NOTEVENLYDIVISIBLE: Int = -1072885745

const val NS_E_WMPZIP_NOTAZIPFILE: Int = -1072885736

const val NS_E_WMPZIP_CORRUPT: Int = -1072885735

const val NS_E_WMPZIP_FILENOTFOUND: Int = -1072885734

const val NS_E_WMP_IMAGE_FILETYPE_UNSUPPORTED: Int = -1072885726

const val NS_E_WMP_IMAGE_INVALID_FORMAT: Int = -1072885725

const val NS_E_WMP_GIF_UNEXPECTED_ENDOFFILE: Int = -1072885724

const val NS_E_WMP_GIF_INVALID_FORMAT: Int = -1072885723

const val NS_E_WMP_GIF_BAD_VERSION_NUMBER: Int = -1072885722

const val NS_E_WMP_GIF_NO_IMAGE_IN_FILE: Int = -1072885721

const val NS_E_WMP_PNG_INVALIDFORMAT: Int = -1072885720

const val NS_E_WMP_PNG_UNSUPPORTED_BITDEPTH: Int = -1072885719

const val NS_E_WMP_PNG_UNSUPPORTED_COMPRESSION: Int = -1072885718

const val NS_E_WMP_PNG_UNSUPPORTED_FILTER: Int = -1072885717

const val NS_E_WMP_PNG_UNSUPPORTED_INTERLACE: Int = -1072885716

const val NS_E_WMP_PNG_UNSUPPORTED_BAD_CRC: Int = -1072885715

const val NS_E_WMP_BMP_INVALID_BITMASK: Int = -1072885714

const val NS_E_WMP_BMP_TOPDOWN_DIB_UNSUPPORTED: Int = -1072885713

const val NS_E_WMP_BMP_BITMAP_NOT_CREATED: Int = -1072885712

const val NS_E_WMP_BMP_COMPRESSION_UNSUPPORTED: Int = -1072885711

const val NS_E_WMP_BMP_INVALID_FORMAT: Int = -1072885710

const val NS_E_WMP_JPG_JERR_ARITHCODING_NOTIMPL: Int = -1072885709

const val NS_E_WMP_JPG_INVALID_FORMAT: Int = -1072885708

const val NS_E_WMP_JPG_BAD_DCTSIZE: Int = -1072885707

const val NS_E_WMP_JPG_BAD_VERSION_NUMBER: Int = -1072885706

const val NS_E_WMP_JPG_BAD_PRECISION: Int = -1072885705

const val NS_E_WMP_JPG_CCIR601_NOTIMPL: Int = -1072885704

const val NS_E_WMP_JPG_NO_IMAGE_IN_FILE: Int = -1072885703

const val NS_E_WMP_JPG_READ_ERROR: Int = -1072885702

const val NS_E_WMP_JPG_FRACT_SAMPLE_NOTIMPL: Int = -1072885701

const val NS_E_WMP_JPG_IMAGE_TOO_BIG: Int = -1072885700

const val NS_E_WMP_JPG_UNEXPECTED_ENDOFFILE: Int = -1072885699

const val NS_E_WMP_JPG_SOF_UNSUPPORTED: Int = -1072885698

const val NS_E_WMP_JPG_UNKNOWN_MARKER: Int = -1072885697

const val NS_S_WMP_LOADED_GIF_IMAGE: Int = 856128

const val NS_S_WMP_LOADED_PNG_IMAGE: Int = 856129

const val NS_S_WMP_LOADED_BMP_IMAGE: Int = 856130

const val NS_S_WMP_LOADED_JPG_IMAGE: Int = 856131

const val NS_E_WMP_FAILED_TO_OPEN_IMAGE: Int = -1072885692

const val NS_E_WMP_DAI_SONGTOOSHORT: Int = -1072885687

const val NS_E_WMG_RATEUNAVAILABLE: Int = -1072885686

const val NS_E_WMG_PLUGINUNAVAILABLE: Int = -1072885685

const val NS_E_WMG_CANNOTQUEUE: Int = -1072885684

const val NS_E_WMG_PREROLLLICENSEACQUISITIONNOTALLOWED: Int = -1072885683

const val NS_E_WMG_UNEXPECTEDPREROLLSTATUS: Int = -1072885682

const val NS_S_WMG_FORCE_DROP_FRAME: Int = 856143

const val NS_E_WMG_INVALID_COPP_CERTIFICATE: Int = -1072885679

const val NS_E_WMG_COPP_SECURITY_INVALID: Int = -1072885678

const val NS_E_WMG_COPP_UNSUPPORTED: Int = -1072885677

const val NS_E_WMG_INVALIDSTATE: Int = -1072885676

const val NS_E_WMG_SINKALREADYEXISTS: Int = -1072885675

const val NS_E_WMG_NOSDKINTERFACE: Int = -1072885674

const val NS_E_WMG_NOTALLOUTPUTSRENDERED: Int = -1072885673

const val NS_E_WMG_FILETRANSFERNOTALLOWED: Int = -1072885672

const val NS_E_WMR_UNSUPPORTEDSTREAM: Int = -1072885671

const val NS_E_WMR_PINNOTFOUND: Int = -1072885670

const val NS_E_WMR_WAITINGONFORMATSWITCH: Int = -1072885669

const val NS_E_WMR_NOSOURCEFILTER: Int = -1072885668

const val NS_E_WMR_PINTYPENOMATCH: Int = -1072885667

const val NS_E_WMR_NOCALLBACKAVAILABLE: Int = -1072885666

const val NS_S_WMR_ALREADYRENDERED: Int = 856159

const val NS_S_WMR_PINTYPEPARTIALMATCH: Int = 856160

const val NS_S_WMR_PINTYPEFULLMATCH: Int = 856161

const val NS_E_WMR_SAMPLEPROPERTYNOTSET: Int = -1072885662

const val NS_E_WMR_CANNOT_RENDER_BINARY_STREAM: Int = -1072885661

const val NS_E_WMG_LICENSE_TAMPERED: Int = -1072885660

const val NS_E_WMR_WILLNOT_RENDER_BINARY_STREAM: Int = -1072885659

const val NS_S_WMG_ADVISE_DROP_FRAME: Int = 856166

const val NS_S_WMG_ADVISE_DROP_TO_KEYFRAME: Int = 856167

const val NS_E_WMX_UNRECOGNIZED_PLAYLIST_FORMAT: Int = -1072885656

const val NS_E_ASX_INVALIDFORMAT: Int = -1072885655

const val NS_E_ASX_INVALIDVERSION: Int = -1072885654

const val NS_E_ASX_INVALID_REPEAT_BLOCK: Int = -1072885653

const val NS_E_ASX_NOTHING_TO_WRITE: Int = -1072885652

const val NS_E_URLLIST_INVALIDFORMAT: Int = -1072885651

const val NS_E_WMX_ATTRIBUTE_DOES_NOT_EXIST: Int = -1072885650

const val NS_E_WMX_ATTRIBUTE_ALREADY_EXISTS: Int = -1072885649

const val NS_E_WMX_ATTRIBUTE_UNRETRIEVABLE: Int = -1072885648

const val NS_E_WMX_ITEM_DOES_NOT_EXIST: Int = -1072885647

const val NS_E_WMX_ITEM_TYPE_ILLEGAL: Int = -1072885646

const val NS_E_WMX_ITEM_UNSETTABLE: Int = -1072885645

const val NS_E_WMX_PLAYLIST_EMPTY: Int = -1072885644

const val NS_E_MLS_SMARTPLAYLIST_FILTER_NOT_REGISTERED: Int = -1072885643

const val NS_E_WMX_INVALID_FORMAT_OVER_NESTING: Int = -1072885642

const val NS_E_WMPCORE_NOSOURCEURLSTRING: Int = -1072885636

const val NS_E_WMPCORE_COCREATEFAILEDFORGITOBJECT: Int = -1072885635

const val NS_E_WMPCORE_FAILEDTOGETMARSHALLEDEVENTHANDLERINTERFACE: Int = -1072885634

const val NS_E_WMPCORE_BUFFERTOOSMALL: Int = -1072885633

const val NS_E_WMPCORE_UNAVAILABLE: Int = -1072885632

const val NS_E_WMPCORE_INVALIDPLAYLISTMODE: Int = -1072885631

const val NS_E_WMPCORE_ITEMNOTINPLAYLIST: Int = -1072885626

const val NS_E_WMPCORE_PLAYLISTEMPTY: Int = -1072885625

const val NS_E_WMPCORE_NOBROWSER: Int = -1072885624

const val NS_E_WMPCORE_UNRECOGNIZED_MEDIA_URL: Int = -1072885623

const val NS_E_WMPCORE_GRAPH_NOT_IN_LIST: Int = -1072885622

const val NS_E_WMPCORE_PLAYLIST_EMPTY_OR_SINGLE_MEDIA: Int = -1072885621

const val NS_E_WMPCORE_ERRORSINKNOTREGISTERED: Int = -1072885620

const val NS_E_WMPCORE_ERRORMANAGERNOTAVAILABLE: Int = -1072885619

const val NS_E_WMPCORE_WEBHELPFAILED: Int = -1072885618

const val NS_E_WMPCORE_MEDIA_ERROR_RESUME_FAILED: Int = -1072885617

const val NS_E_WMPCORE_NO_REF_IN_ENTRY: Int = -1072885616

const val NS_E_WMPCORE_WMX_LIST_ATTRIBUTE_NAME_EMPTY: Int = -1072885615

const val NS_E_WMPCORE_WMX_LIST_ATTRIBUTE_NAME_ILLEGAL: Int = -1072885614

const val NS_E_WMPCORE_WMX_LIST_ATTRIBUTE_VALUE_EMPTY: Int = -1072885613

const val NS_E_WMPCORE_WMX_LIST_ATTRIBUTE_VALUE_ILLEGAL: Int = -1072885612

const val NS_E_WMPCORE_WMX_LIST_ITEM_ATTRIBUTE_NAME_EMPTY: Int = -1072885611

const val NS_E_WMPCORE_WMX_LIST_ITEM_ATTRIBUTE_NAME_ILLEGAL: Int = -1072885610

const val NS_E_WMPCORE_WMX_LIST_ITEM_ATTRIBUTE_VALUE_EMPTY: Int = -1072885609

const val NS_E_WMPCORE_LIST_ENTRY_NO_REF: Int = -1072885608

const val NS_E_WMPCORE_MISNAMED_FILE: Int = -1072885607

const val NS_E_WMPCORE_CODEC_NOT_TRUSTED: Int = -1072885606

const val NS_E_WMPCORE_CODEC_NOT_FOUND: Int = -1072885605

const val NS_E_WMPCORE_CODEC_DOWNLOAD_NOT_ALLOWED: Int = -1072885604

const val NS_E_WMPCORE_ERROR_DOWNLOADING_PLAYLIST: Int = -1072885603

const val NS_E_WMPCORE_FAILED_TO_BUILD_PLAYLIST: Int = -1072885602

const val NS_E_WMPCORE_PLAYLIST_ITEM_ALTERNATE_NONE: Int = -1072885601

const val NS_E_WMPCORE_PLAYLIST_ITEM_ALTERNATE_EXHAUSTED: Int = -1072885600

const val NS_E_WMPCORE_PLAYLIST_ITEM_ALTERNATE_NAME_NOT_FOUND: Int = -1072885599

const val NS_E_WMPCORE_PLAYLIST_ITEM_ALTERNATE_MORPH_FAILED: Int = -1072885598

const val NS_E_WMPCORE_PLAYLIST_ITEM_ALTERNATE_INIT_FAILED: Int = -1072885597

const val NS_E_WMPCORE_MEDIA_ALTERNATE_REF_EMPTY: Int = -1072885596

const val NS_E_WMPCORE_PLAYLIST_NO_EVENT_NAME: Int = -1072885595

const val NS_E_WMPCORE_PLAYLIST_EVENT_ATTRIBUTE_ABSENT: Int = -1072885594

const val NS_E_WMPCORE_PLAYLIST_EVENT_EMPTY: Int = -1072885593

const val NS_E_WMPCORE_PLAYLIST_STACK_EMPTY: Int = -1072885592

const val NS_E_WMPCORE_CURRENT_MEDIA_NOT_ACTIVE: Int = -1072885591

const val NS_E_WMPCORE_USER_CANCEL: Int = -1072885589

const val NS_E_WMPCORE_PLAYLIST_REPEAT_EMPTY: Int = -1072885588

const val NS_E_WMPCORE_PLAYLIST_REPEAT_START_MEDIA_NONE: Int = -1072885587

const val NS_E_WMPCORE_PLAYLIST_REPEAT_END_MEDIA_NONE: Int = -1072885586

const val NS_E_WMPCORE_INVALID_PLAYLIST_URL: Int = -1072885585

const val NS_E_WMPCORE_MISMATCHED_RUNTIME: Int = -1072885584

const val NS_E_WMPCORE_PLAYLIST_IMPORT_FAILED_NO_ITEMS: Int = -1072885583

const val NS_E_WMPCORE_VIDEO_TRANSFORM_FILTER_INSERTION: Int = -1072885582

const val NS_E_WMPCORE_MEDIA_UNAVAILABLE: Int = -1072885581

const val NS_E_WMPCORE_WMX_ENTRYREF_NO_REF: Int = -1072885580

const val NS_E_WMPCORE_NO_PLAYABLE_MEDIA_IN_PLAYLIST: Int = -1072885579

const val NS_E_WMPCORE_PLAYLIST_EMPTY_NESTED_PLAYLIST_SKIPPED_ITEMS: Int = -1072885578

const val NS_E_WMPCORE_BUSY: Int = -1072885577

const val NS_E_WMPCORE_MEDIA_CHILD_PLAYLIST_UNAVAILABLE: Int = -1072885576

const val NS_E_WMPCORE_MEDIA_NO_CHILD_PLAYLIST: Int = -1072885575

const val NS_E_WMPCORE_FILE_NOT_FOUND: Int = -1072885574

const val NS_E_WMPCORE_TEMP_FILE_NOT_FOUND: Int = -1072885573

const val NS_E_WMDM_REVOKED: Int = -1072885572

const val NS_E_DDRAW_GENERIC: Int = -1072885571

const val NS_E_DISPLAY_MODE_CHANGE_FAILED: Int = -1072885570

const val NS_E_PLAYLIST_CONTAINS_ERRORS: Int = -1072885569

const val NS_E_CHANGING_PROXY_NAME: Int = -1072885568

const val NS_E_CHANGING_PROXY_PORT: Int = -1072885567

const val NS_E_CHANGING_PROXY_EXCEPTIONLIST: Int = -1072885566

const val NS_E_CHANGING_PROXYBYPASS: Int = -1072885565

const val NS_E_CHANGING_PROXY_PROTOCOL_NOT_FOUND: Int = -1072885564

const val NS_E_GRAPH_NOAUDIOLANGUAGE: Int = -1072885563

const val NS_E_GRAPH_NOAUDIOLANGUAGESELECTED: Int = -1072885562

const val NS_E_CORECD_NOTAMEDIACD: Int = -1072885561

const val NS_E_WMPCORE_MEDIA_URL_TOO_LONG: Int = -1072885560

const val NS_E_WMPFLASH_CANT_FIND_COM_SERVER: Int = -1072885559

const val NS_E_WMPFLASH_INCOMPATIBLEVERSION: Int = -1072885558

const val NS_E_WMPOCXGRAPH_IE_DISALLOWS_ACTIVEX_CONTROLS: Int = -1072885557

const val NS_E_NEED_CORE_REFERENCE: Int = -1072885556

const val NS_E_MEDIACD_READ_ERROR: Int = -1072885555

const val NS_E_IE_DISALLOWS_ACTIVEX_CONTROLS: Int = -1072885554

const val NS_E_FLASH_PLAYBACK_NOT_ALLOWED: Int = -1072885553

const val NS_E_UNABLE_TO_CREATE_RIP_LOCATION: Int = -1072885552

const val NS_E_WMPCORE_SOME_CODECS_MISSING: Int = -1072885551

const val NS_E_WMP_RIP_FAILED: Int = -1072885550

const val NS_E_WMP_FAILED_TO_RIP_TRACK: Int = -1072885549

const val NS_E_WMP_ERASE_FAILED: Int = -1072885548

const val NS_E_WMP_FORMAT_FAILED: Int = -1072885547

const val NS_E_WMP_CANNOT_BURN_NON_LOCAL_FILE: Int = -1072885546

const val NS_E_WMP_FILE_TYPE_CANNOT_BURN_TO_AUDIO_CD: Int = -1072885545

const val NS_E_WMP_FILE_DOES_NOT_FIT_ON_CD: Int = -1072885544

const val NS_E_WMP_FILE_NO_DURATION: Int = -1072885543

const val NS_E_PDA_FAILED_TO_BURN: Int = -1072885542

const val NS_S_NEED_TO_BUY_BURN_RIGHTS: Int = 856283

const val NS_E_FAILED_DOWNLOAD_ABORT_BURN: Int = -1072885540

const val NS_E_WMPCORE_DEVICE_DRIVERS_MISSING: Int = -1072885539

const val NS_S_WMPCORE_PLAYLISTCLEARABORT: Int = 856318

const val NS_S_WMPCORE_PLAYLISTREMOVEITEMABORT: Int = 856319

const val NS_S_WMPCORE_PLAYLIST_CREATION_PENDING: Int = 856322

const val NS_S_WMPCORE_MEDIA_VALIDATION_PENDING: Int = 856323

const val NS_S_WMPCORE_PLAYLIST_REPEAT_SECONDARY_SEGMENTS_IGNORED: Int = 856324

const val NS_S_WMPCORE_COMMAND_NOT_AVAILABLE: Int = 856325

const val NS_S_WMPCORE_PLAYLIST_NAME_AUTO_GENERATED: Int = 856326

const val NS_S_WMPCORE_PLAYLIST_IMPORT_MISSING_ITEMS: Int = 856327

const val NS_S_WMPCORE_PLAYLIST_COLLAPSED_TO_SINGLE_MEDIA: Int = 856328

const val NS_S_WMPCORE_MEDIA_CHILD_PLAYLIST_OPEN_PENDING: Int = 856329

const val NS_S_WMPCORE_MORE_NODES_AVAIABLE: Int = 856330

const val NS_E_WMPIM_USEROFFLINE: Int = -1072885466

const val NS_E_WMPIM_USERCANCELED: Int = -1072885465

const val NS_E_WMPIM_DIALUPFAILED: Int = -1072885464

const val NS_E_WINSOCK_ERROR_STRING: Int = -1072885463

const val NS_E_WMPBR_NOLISTENER: Int = -1072885456

const val NS_E_WMPBR_BACKUPCANCEL: Int = -1072885455

const val NS_E_WMPBR_RESTORECANCEL: Int = -1072885454

const val NS_E_WMPBR_ERRORWITHURL: Int = -1072885453

const val NS_E_WMPBR_NAMECOLLISION: Int = -1072885452

const val NS_S_WMPBR_SUCCESS: Int = 856373

const val NS_S_WMPBR_PARTIALSUCCESS: Int = 856374

const val NS_E_WMPBR_DRIVE_INVALID: Int = -1072885449

const val NS_E_WMPBR_BACKUPRESTOREFAILED: Int = -1072885448

const val NS_S_WMPEFFECT_TRANSPARENT: Int = 856388

const val NS_S_WMPEFFECT_OPAQUE: Int = 856389

const val NS_S_OPERATION_PENDING: Int = 856398

const val NS_E_WMP_CONVERT_FILE_FAILED: Int = -1072885416

const val NS_E_WMP_CONVERT_NO_RIGHTS_ERRORURL: Int = -1072885415

const val NS_E_WMP_CONVERT_NO_RIGHTS_NOERRORURL: Int = -1072885414

const val NS_E_WMP_CONVERT_FILE_CORRUPT: Int = -1072885413

const val NS_E_WMP_CONVERT_PLUGIN_UNAVAILABLE_ERRORURL: Int = -1072885412

const val NS_E_WMP_CONVERT_PLUGIN_UNAVAILABLE_NOERRORURL: Int = -1072885411

const val NS_E_WMP_CONVERT_PLUGIN_UNKNOWN_FILE_OWNER: Int = -1072885410

const val NS_E_DVD_DISC_COPY_PROTECT_OUTPUT_NS: Int = -1072885408

const val NS_E_DVD_DISC_COPY_PROTECT_OUTPUT_FAILED: Int = -1072885407

const val NS_E_DVD_NO_SUBPICTURE_STREAM: Int = -1072885406

const val NS_E_DVD_COPY_PROTECT: Int = -1072885405

const val NS_E_DVD_AUTHORING_PROBLEM: Int = -1072885404

const val NS_E_DVD_INVALID_DISC_REGION: Int = -1072885403

const val NS_E_DVD_COMPATIBLE_VIDEO_CARD: Int = -1072885402

const val NS_E_DVD_MACROVISION: Int = -1072885401

const val NS_E_DVD_SYSTEM_DECODER_REGION: Int = -1072885400

const val NS_E_DVD_DISC_DECODER_REGION: Int = -1072885399

const val NS_E_DVD_NO_VIDEO_STREAM: Int = -1072885398

const val NS_E_DVD_NO_AUDIO_STREAM: Int = -1072885397

const val NS_E_DVD_GRAPH_BUILDING: Int = -1072885396

const val NS_E_DVD_NO_DECODER: Int = -1072885395

const val NS_E_DVD_PARENTAL: Int = -1072885394

const val NS_E_DVD_CANNOT_JUMP: Int = -1072885393

const val NS_E_DVD_DEVICE_CONTENTION: Int = -1072885392

const val NS_E_DVD_NO_VIDEO_MEMORY: Int = -1072885391

const val NS_E_DVD_CANNOT_COPY_PROTECTED: Int = -1072885390

const val NS_E_DVD_REQUIRED_PROPERTY_NOT_SET: Int = -1072885389

const val NS_E_DVD_INVALID_TITLE_CHAPTER: Int = -1072885388

const val NS_E_NO_CD_BURNER: Int = -1072885386

const val NS_E_DEVICE_IS_NOT_READY: Int = -1072885385

const val NS_E_PDA_UNSUPPORTED_FORMAT: Int = -1072885384

const val NS_E_NO_PDA: Int = -1072885383

const val NS_E_PDA_UNSPECIFIED_ERROR: Int = -1072885382

const val NS_E_MEMSTORAGE_BAD_DATA: Int = -1072885381

const val NS_E_PDA_FAIL_SELECT_DEVICE: Int = -1072885380

const val NS_E_PDA_FAIL_READ_WAVE_FILE: Int = -1072885379

const val NS_E_IMAPI_LOSSOFSTREAMING: Int = -1072885378

const val NS_E_PDA_DEVICE_FULL: Int = -1072885377

const val NS_E_FAIL_LAUNCH_ROXIO_PLUGIN: Int = -1072885376

const val NS_E_PDA_DEVICE_FULL_IN_SESSION: Int = -1072885375

const val NS_E_IMAPI_MEDIUM_INVALIDTYPE: Int = -1072885374

const val NS_E_PDA_MANUALDEVICE: Int = -1072885373

const val NS_E_PDA_PARTNERSHIPNOTEXIST: Int = -1072885372

const val NS_E_PDA_CANNOT_CREATE_ADDITIONAL_SYNC_RELATIONSHIP: Int = -1072885371

const val NS_E_PDA_NO_TRANSCODE_OF_DRM: Int = -1072885370

const val NS_E_PDA_TRANSCODECACHEFULL: Int = -1072885369

const val NS_E_PDA_TOO_MANY_FILE_COLLISIONS: Int = -1072885368

const val NS_E_PDA_CANNOT_TRANSCODE: Int = -1072885367

const val NS_E_PDA_TOO_MANY_FILES_IN_DIRECTORY: Int = -1072885366

const val NS_E_PROCESSINGSHOWSYNCWIZARD: Int = -1072885365

const val NS_E_PDA_TRANSCODE_NOT_PERMITTED: Int = -1072885364

const val NS_E_PDA_INITIALIZINGDEVICES: Int = -1072885363

const val NS_E_PDA_OBSOLETE_SP: Int = -1072885362

const val NS_E_PDA_TITLE_COLLISION: Int = -1072885361

const val NS_E_PDA_DEVICESUPPORTDISABLED: Int = -1072885360

const val NS_E_PDA_NO_LONGER_AVAILABLE: Int = -1072885359

const val NS_E_PDA_ENCODER_NOT_RESPONDING: Int = -1072885358

const val NS_E_PDA_CANNOT_SYNC_FROM_LOCATION: Int = -1072885357

const val NS_E_WMP_PROTOCOL_PROBLEM: Int = -1072885356

const val NS_E_WMP_NO_DISK_SPACE: Int = -1072885355

const val NS_E_WMP_LOGON_FAILURE: Int = -1072885354

const val NS_E_WMP_CANNOT_FIND_FILE: Int = -1072885353

const val NS_E_WMP_SERVER_INACCESSIBLE: Int = -1072885352

const val NS_E_WMP_UNSUPPORTED_FORMAT: Int = -1072885351

const val NS_E_WMP_DSHOW_UNSUPPORTED_FORMAT: Int = -1072885350

const val NS_E_WMP_PLAYLIST_EXISTS: Int = -1072885349

const val NS_E_WMP_NONMEDIA_FILES: Int = -1072885348

const val NS_E_WMP_INVALID_ASX: Int = -1072885347

const val NS_E_WMP_ALREADY_IN_USE: Int = -1072885346

const val NS_E_WMP_IMAPI_FAILURE: Int = -1072885345

const val NS_E_WMP_WMDM_FAILURE: Int = -1072885344

const val NS_E_WMP_CODEC_NEEDED_WITH_4CC: Int = -1072885343

const val NS_E_WMP_CODEC_NEEDED_WITH_FORMATTAG: Int = -1072885342

const val NS_E_WMP_MSSAP_NOT_AVAILABLE: Int = -1072885341

const val NS_E_WMP_WMDM_INTERFACEDEAD: Int = -1072885340

const val NS_E_WMP_WMDM_NOTCERTIFIED: Int = -1072885339

const val NS_E_WMP_WMDM_LICENSE_NOTEXIST: Int = -1072885338

const val NS_E_WMP_WMDM_LICENSE_EXPIRED: Int = -1072885337

const val NS_E_WMP_WMDM_BUSY: Int = -1072885336

const val NS_E_WMP_WMDM_NORIGHTS: Int = -1072885335

const val NS_E_WMP_WMDM_INCORRECT_RIGHTS: Int = -1072885334

const val NS_E_WMP_IMAPI_GENERIC: Int = -1072885333

const val NS_E_WMP_IMAPI_DEVICE_NOTPRESENT: Int = -1072885331

const val NS_E_WMP_IMAPI_DEVICE_BUSY: Int = -1072885330

const val NS_E_WMP_IMAPI_LOSS_OF_STREAMING: Int = -1072885329

const val NS_E_WMP_SERVER_UNAVAILABLE: Int = -1072885328

const val NS_E_WMP_FILE_OPEN_FAILED: Int = -1072885327

const val NS_E_WMP_VERIFY_ONLINE: Int = -1072885326

const val NS_E_WMP_SERVER_NOT_RESPONDING: Int = -1072885325

const val NS_E_WMP_DRM_CORRUPT_BACKUP: Int = -1072885324

const val NS_E_WMP_DRM_LICENSE_SERVER_UNAVAILABLE: Int = -1072885323

const val NS_E_WMP_NETWORK_FIREWALL: Int = -1072885322

const val NS_E_WMP_NO_REMOVABLE_MEDIA: Int = -1072885321

const val NS_E_WMP_PROXY_CONNECT_TIMEOUT: Int = -1072885320

const val NS_E_WMP_NEED_UPGRADE: Int = -1072885319

const val NS_E_WMP_AUDIO_HW_PROBLEM: Int = -1072885318

const val NS_E_WMP_INVALID_PROTOCOL: Int = -1072885317

const val NS_E_WMP_INVALID_LIBRARY_ADD: Int = -1072885316

const val NS_E_WMP_MMS_NOT_SUPPORTED: Int = -1072885315

const val NS_E_WMP_NO_PROTOCOLS_SELECTED: Int = -1072885314

const val NS_E_WMP_GOFULLSCREEN_FAILED: Int = -1072885313

const val NS_E_WMP_NETWORK_ERROR: Int = -1072885312

const val NS_E_WMP_CONNECT_TIMEOUT: Int = -1072885311

const val NS_E_WMP_MULTICAST_DISABLED: Int = -1072885310

const val NS_E_WMP_SERVER_DNS_TIMEOUT: Int = -1072885309

const val NS_E_WMP_PROXY_NOT_FOUND: Int = -1072885308

const val NS_E_WMP_TAMPERED_CONTENT: Int = -1072885307

const val NS_E_WMP_OUTOFMEMORY: Int = -1072885306

const val NS_E_WMP_AUDIO_CODEC_NOT_INSTALLED: Int = -1072885305

const val NS_E_WMP_VIDEO_CODEC_NOT_INSTALLED: Int = -1072885304

const val NS_E_WMP_IMAPI_DEVICE_INVALIDTYPE: Int = -1072885303

const val NS_E_WMP_DRM_DRIVER_AUTH_FAILURE: Int = -1072885302

const val NS_E_WMP_NETWORK_RESOURCE_FAILURE: Int = -1072885301

const val NS_E_WMP_UPGRADE_APPLICATION: Int = -1072885300

const val NS_E_WMP_UNKNOWN_ERROR: Int = -1072885299

const val NS_E_WMP_INVALID_KEY: Int = -1072885298

const val NS_E_WMP_CD_ANOTHER_USER: Int = -1072885297

const val NS_E_WMP_DRM_NEEDS_AUTHORIZATION: Int = -1072885296

const val NS_E_WMP_BAD_DRIVER: Int = -1072885295

const val NS_E_WMP_ACCESS_DENIED: Int = -1072885294

const val NS_E_WMP_LICENSE_RESTRICTS: Int = -1072885293

const val NS_E_WMP_INVALID_REQUEST: Int = -1072885292

const val NS_E_WMP_CD_STASH_NO_SPACE: Int = -1072885291

const val NS_E_WMP_DRM_NEW_HARDWARE: Int = -1072885290

const val NS_E_WMP_DRM_INVALID_SIG: Int = -1072885289

const val NS_E_WMP_DRM_CANNOT_RESTORE: Int = -1072885288

const val NS_E_WMP_BURN_DISC_OVERFLOW: Int = -1072885287

const val NS_E_WMP_DRM_GENERIC_LICENSE_FAILURE: Int = -1072885286

const val NS_E_WMP_DRM_NO_SECURE_CLOCK: Int = -1072885285

const val NS_E_WMP_DRM_NO_RIGHTS: Int = -1072885284

const val NS_E_WMP_DRM_INDIV_FAILED: Int = -1072885283

const val NS_E_WMP_SERVER_NONEWCONNECTIONS: Int = -1072885282

const val NS_E_WMP_MULTIPLE_ERROR_IN_PLAYLIST: Int = -1072885281

const val NS_E_WMP_IMAPI2_ERASE_FAIL: Int = -1072885280

const val NS_E_WMP_IMAPI2_ERASE_DEVICE_BUSY: Int = -1072885279

const val NS_E_WMP_DRM_COMPONENT_FAILURE: Int = -1072885278

const val NS_E_WMP_DRM_NO_DEVICE_CERT: Int = -1072885277

const val NS_E_WMP_SERVER_SECURITY_ERROR: Int = -1072885276

const val NS_E_WMP_AUDIO_DEVICE_LOST: Int = -1072885275

const val NS_E_WMP_IMAPI_MEDIA_INCOMPATIBLE: Int = -1072885274

const val NS_E_SYNCWIZ_DEVICE_FULL: Int = -1072885266

const val NS_E_SYNCWIZ_CANNOT_CHANGE_SETTINGS: Int = -1072885265

const val NS_E_TRANSCODE_DELETECACHEERROR: Int = -1072885264

const val NS_E_CD_NO_BUFFERS_READ: Int = -1072885256

const val NS_E_CD_EMPTY_TRACK_QUEUE: Int = -1072885255

const val NS_E_CD_NO_READER: Int = -1072885254

const val NS_E_CD_ISRC_INVALID: Int = -1072885253

const val NS_E_CD_MEDIA_CATALOG_NUMBER_INVALID: Int = -1072885252

const val NS_E_SLOW_READ_DIGITAL_WITH_ERRORCORRECTION: Int = -1072885251

const val NS_E_CD_SPEEDDETECT_NOT_ENOUGH_READS: Int = -1072885250

const val NS_E_CD_QUEUEING_DISABLED: Int = -1072885249

const val NS_E_WMP_DRM_ACQUIRING_LICENSE: Int = -1072885246

const val NS_E_WMP_DRM_LICENSE_EXPIRED: Int = -1072885245

const val NS_E_WMP_DRM_LICENSE_NOTACQUIRED: Int = -1072885244

const val NS_E_WMP_DRM_LICENSE_NOTENABLED: Int = -1072885243

const val NS_E_WMP_DRM_LICENSE_UNUSABLE: Int = -1072885242

const val NS_E_WMP_DRM_LICENSE_CONTENT_REVOKED: Int = -1072885241

const val NS_E_WMP_DRM_LICENSE_NOSAP: Int = -1072885240

const val NS_E_WMP_DRM_UNABLE_TO_ACQUIRE_LICENSE: Int = -1072885239

const val NS_E_WMP_LICENSE_REQUIRED: Int = -1072885238

const val NS_E_WMP_PROTECTED_CONTENT: Int = -1072885237

const val NS_E_WMP_POLICY_VALUE_NOT_CONFIGURED: Int = -1072885206

const val NS_E_PDA_CANNOT_SYNC_FROM_INTERNET: Int = -1072885196

const val NS_E_PDA_CANNOT_SYNC_INVALID_PLAYLIST: Int = -1072885195

const val NS_E_PDA_FAILED_TO_SYNCHRONIZE_FILE: Int = -1072885194

const val NS_E_PDA_SYNC_FAILED: Int = -1072885193

const val NS_E_PDA_DELETE_FAILED: Int = -1072885192

const val NS_E_PDA_FAILED_TO_RETRIEVE_FILE: Int = -1072885191

const val NS_E_PDA_DEVICE_NOT_RESPONDING: Int = -1072885190

const val NS_E_PDA_FAILED_TO_TRANSCODE_PHOTO: Int = -1072885189

const val NS_E_PDA_FAILED_TO_ENCRYPT_TRANSCODED_FILE: Int = -1072885188

const val NS_E_PDA_CANNOT_TRANSCODE_TO_AUDIO: Int = -1072885187

const val NS_E_PDA_CANNOT_TRANSCODE_TO_VIDEO: Int = -1072885186

const val NS_E_PDA_CANNOT_TRANSCODE_TO_IMAGE: Int = -1072885185

const val NS_E_PDA_RETRIEVED_FILE_FILENAME_TOO_LONG: Int = -1072885184

const val NS_E_PDA_CEWMDM_DRM_ERROR: Int = -1072885183

const val NS_E_INCOMPLETE_PLAYLIST: Int = -1072885182

const val NS_E_PDA_SYNC_RUNNING: Int = -1072885181

const val NS_E_PDA_SYNC_LOGIN_ERROR: Int = -1072885180

const val NS_E_PDA_TRANSCODE_CODEC_NOT_FOUND: Int = -1072885179

const val NS_E_CANNOT_SYNC_DRM_TO_NON_JANUS_DEVICE: Int = -1072885178

const val NS_E_CANNOT_SYNC_PREVIOUS_SYNC_RUNNING: Int = -1072885177

const val NS_E_WMP_HWND_NOTFOUND: Int = -1072885156

const val NS_E_BKGDOWNLOAD_WRONG_NO_FILES: Int = -1072885155

const val NS_E_BKGDOWNLOAD_COMPLETECANCELLEDJOB: Int = -1072885154

const val NS_E_BKGDOWNLOAD_CANCELCOMPLETEDJOB: Int = -1072885153

const val NS_E_BKGDOWNLOAD_NOJOBPOINTER: Int = -1072885152

const val NS_E_BKGDOWNLOAD_INVALIDJOBSIGNATURE: Int = -1072885151

const val NS_E_BKGDOWNLOAD_FAILED_TO_CREATE_TEMPFILE: Int = -1072885150

const val NS_E_BKGDOWNLOAD_PLUGIN_FAILEDINITIALIZE: Int = -1072885149

const val NS_E_BKGDOWNLOAD_PLUGIN_FAILEDTOMOVEFILE: Int = -1072885148

const val NS_E_BKGDOWNLOAD_CALLFUNCFAILED: Int = -1072885147

const val NS_E_BKGDOWNLOAD_CALLFUNCTIMEOUT: Int = -1072885146

const val NS_E_BKGDOWNLOAD_CALLFUNCENDED: Int = -1072885145

const val NS_E_BKGDOWNLOAD_WMDUNPACKFAILED: Int = -1072885144

const val NS_E_BKGDOWNLOAD_FAILEDINITIALIZE: Int = -1072885143

const val NS_E_INTERFACE_NOT_REGISTERED_IN_GIT: Int = -1072885142

const val NS_E_BKGDOWNLOAD_INVALID_FILE_NAME: Int = -1072885141

const val NS_E_IMAGE_DOWNLOAD_FAILED: Int = -1072885106

const val NS_E_WMP_UDRM_NOUSERLIST: Int = -1072885056

const val NS_E_WMP_DRM_NOT_ACQUIRING: Int = -1072885055

const val NS_E_WMP_BSTR_TOO_LONG: Int = -1072885006

const val NS_E_WMP_AUTOPLAY_INVALID_STATE: Int = -1072884996

const val NS_E_WMP_COMPONENT_REVOKED: Int = -1072884986

const val NS_E_CURL_NOTSAFE: Int = -1072884956

const val NS_E_CURL_INVALIDCHAR: Int = -1072884955

const val NS_E_CURL_INVALIDHOSTNAME: Int = -1072884954

const val NS_E_CURL_INVALIDPATH: Int = -1072884953

const val NS_E_CURL_INVALIDSCHEME: Int = -1072884952

const val NS_E_CURL_INVALIDURL: Int = -1072884951

const val NS_E_CURL_CANTWALK: Int = -1072884949

const val NS_E_CURL_INVALIDPORT: Int = -1072884948

const val NS_E_CURLHELPER_NOTADIRECTORY: Int = -1072884947

const val NS_E_CURLHELPER_NOTAFILE: Int = -1072884946

const val NS_E_CURL_CANTDECODE: Int = -1072884945

const val NS_E_CURLHELPER_NOTRELATIVE: Int = -1072884944

const val NS_E_CURL_INVALIDBUFFERSIZE: Int = -1072884943

const val NS_E_SUBSCRIPTIONSERVICE_PLAYBACK_DISALLOWED: Int = -1072884906

const val NS_E_CANNOT_BUY_OR_DOWNLOAD_FROM_MULTIPLE_SERVICES: Int = -1072884905

const val NS_E_CANNOT_BUY_OR_DOWNLOAD_CONTENT: Int = -1072884904

const val NS_S_TRACK_BUY_REQUIRES_ALBUM_PURCHASE: Int = 856921

const val NS_E_NOT_CONTENT_PARTNER_TRACK: Int = -1072884902

const val NS_E_TRACK_DOWNLOAD_REQUIRES_ALBUM_PURCHASE: Int = -1072884901

const val NS_E_TRACK_DOWNLOAD_REQUIRES_PURCHASE: Int = -1072884900

const val NS_E_TRACK_PURCHASE_MAXIMUM_EXCEEDED: Int = -1072884899

const val NS_S_NAVIGATION_COMPLETE_WITH_ERRORS: Int = 856926

const val NS_E_SUBSCRIPTIONSERVICE_LOGIN_FAILED: Int = -1072884897

const val NS_E_SUBSCRIPTIONSERVICE_DOWNLOAD_TIMEOUT: Int = -1072884896

const val NS_S_TRACK_ALREADY_DOWNLOADED: Int = 856929

const val NS_E_CONTENT_PARTNER_STILL_INITIALIZING: Int = -1072884894

const val NS_E_OPEN_CONTAINING_FOLDER_FAILED: Int = -1072884893

const val NS_E_ADVANCEDEDIT_TOO_MANY_PICTURES: Int = -1072884886

const val NS_E_REDIRECT: Int = -1072884856

const val NS_E_STALE_PRESENTATION: Int = -1072884855

const val NS_E_NAMESPACE_WRONG_PERSIST: Int = -1072884854

const val NS_E_NAMESPACE_WRONG_TYPE: Int = -1072884853

const val NS_E_NAMESPACE_NODE_CONFLICT: Int = -1072884852

const val NS_E_NAMESPACE_NODE_NOT_FOUND: Int = -1072884851

const val NS_E_NAMESPACE_BUFFER_TOO_SMALL: Int = -1072884850

const val NS_E_NAMESPACE_TOO_MANY_CALLBACKS: Int = -1072884849

const val NS_E_NAMESPACE_DUPLICATE_CALLBACK: Int = -1072884848

const val NS_E_NAMESPACE_CALLBACK_NOT_FOUND: Int = -1072884847

const val NS_E_NAMESPACE_NAME_TOO_LONG: Int = -1072884846

const val NS_E_NAMESPACE_DUPLICATE_NAME: Int = -1072884845

const val NS_E_NAMESPACE_EMPTY_NAME: Int = -1072884844

const val NS_E_NAMESPACE_INDEX_TOO_LARGE: Int = -1072884843

const val NS_E_NAMESPACE_BAD_NAME: Int = -1072884842

const val NS_E_NAMESPACE_WRONG_SECURITY: Int = -1072884841

const val NS_E_CACHE_ARCHIVE_CONFLICT: Int = -1072884756

const val NS_E_CACHE_ORIGIN_SERVER_NOT_FOUND: Int = -1072884755

const val NS_E_CACHE_ORIGIN_SERVER_TIMEOUT: Int = -1072884754

const val NS_E_CACHE_NOT_BROADCAST: Int = -1072884753

const val NS_E_CACHE_CANNOT_BE_CACHED: Int = -1072884752

const val NS_E_CACHE_NOT_MODIFIED: Int = -1072884751

const val NS_E_CANNOT_REMOVE_PUBLISHING_POINT: Int = -1072884656

const val NS_E_CANNOT_REMOVE_PLUGIN: Int = -1072884655

const val NS_E_WRONG_PUBLISHING_POINT_TYPE: Int = -1072884654

const val NS_E_UNSUPPORTED_LOAD_TYPE: Int = -1072884653

const val NS_E_INVALID_PLUGIN_LOAD_TYPE_CONFIGURATION: Int = -1072884652

const val NS_E_INVALID_PUBLISHING_POINT_NAME: Int = -1072884651

const val NS_E_TOO_MANY_MULTICAST_SINKS: Int = -1072884650

const val NS_E_PUBLISHING_POINT_INVALID_REQUEST_WHILE_STARTED: Int = -1072884649

const val NS_E_MULTICAST_PLUGIN_NOT_ENABLED: Int = -1072884648

const val NS_E_INVALID_OPERATING_SYSTEM_VERSION: Int = -1072884647

const val NS_E_PUBLISHING_POINT_REMOVED: Int = -1072884646

const val NS_E_INVALID_PUSH_PUBLISHING_POINT_START_REQUEST: Int = -1072884645

const val NS_E_UNSUPPORTED_LANGUAGE: Int = -1072884644

const val NS_E_WRONG_OS_VERSION: Int = -1072884643

const val NS_E_PUBLISHING_POINT_STOPPED: Int = -1072884642

const val NS_E_PLAYLIST_ENTRY_ALREADY_PLAYING: Int = -1072884556

const val NS_E_EMPTY_PLAYLIST: Int = -1072884555

const val NS_E_PLAYLIST_PARSE_FAILURE: Int = -1072884554

const val NS_E_PLAYLIST_UNSUPPORTED_ENTRY: Int = -1072884553

const val NS_E_PLAYLIST_ENTRY_NOT_IN_PLAYLIST: Int = -1072884552

const val NS_E_PLAYLIST_ENTRY_SEEK: Int = -1072884551

const val NS_E_PLAYLIST_RECURSIVE_PLAYLISTS: Int = -1072884550

const val NS_E_PLAYLIST_TOO_MANY_NESTED_PLAYLISTS: Int = -1072884549

const val NS_E_PLAYLIST_SHUTDOWN: Int = -1072884548

const val NS_E_PLAYLIST_END_RECEDING: Int = -1072884547

const val NS_I_PLAYLIST_CHANGE_RECEDING: Int = 1074599102

const val NS_E_DATAPATH_NO_SINK: Int = -1072884456

const val NS_S_PUBLISHING_POINT_STARTED_WITH_FAILED_SINKS: Int = 857369

const val NS_E_INVALID_PUSH_TEMPLATE: Int = -1072884454

const val NS_E_INVALID_PUSH_PUBLISHING_POINT: Int = -1072884453

const val NS_E_CRITICAL_ERROR: Int = -1072884452

const val NS_E_NO_NEW_CONNECTIONS: Int = -1072884451

const val NS_E_WSX_INVALID_VERSION: Int = -1072884450

const val NS_E_HEADER_MISMATCH: Int = -1072884449

const val NS_E_PUSH_DUPLICATE_PUBLISHING_POINT_NAME: Int = -1072884448

const val NS_E_NO_SCRIPT_ENGINE: Int = -1072884356

const val NS_E_PLUGIN_ERROR_REPORTED: Int = -1072884355

const val NS_E_SOURCE_PLUGIN_NOT_FOUND: Int = -1072884354

const val NS_E_PLAYLIST_PLUGIN_NOT_FOUND: Int = -1072884353

const val NS_E_DATA_SOURCE_ENUMERATION_NOT_SUPPORTED: Int = -1072884352

const val NS_E_MEDIA_PARSER_INVALID_FORMAT: Int = -1072884351

const val NS_E_SCRIPT_DEBUGGER_NOT_INSTALLED: Int = -1072884350

const val NS_E_FEATURE_REQUIRES_ENTERPRISE_SERVER: Int = -1072884349

const val NS_E_WIZARD_RUNNING: Int = -1072884348

const val NS_E_INVALID_LOG_URL: Int = -1072884347

const val NS_E_INVALID_MTU_RANGE: Int = -1072884346

const val NS_E_INVALID_PLAY_STATISTICS: Int = -1072884345

const val NS_E_LOG_NEED_TO_BE_SKIPPED: Int = -1072884344

const val NS_E_HTTP_TEXT_DATACONTAINER_SIZE_LIMIT_EXCEEDED: Int = -1072884343

const val NS_E_PORT_IN_USE: Int = -1072884342

const val NS_E_PORT_IN_USE_HTTP: Int = -1072884341

const val NS_E_HTTP_TEXT_DATACONTAINER_INVALID_SERVER_RESPONSE: Int = -1072884340

const val NS_E_ARCHIVE_REACH_QUOTA: Int = -1072884339

const val NS_E_ARCHIVE_ABORT_DUE_TO_BCAST: Int = -1072884338

const val NS_E_ARCHIVE_GAP_DETECTED: Int = -1072884337

const val NS_E_AUTHORIZATION_FILE_NOT_FOUND: Int = -1072884336

const val NS_E_BAD_MARKIN: Int = -1072882856

const val NS_E_BAD_MARKOUT: Int = -1072882855

const val NS_E_NOMATCHING_MEDIASOURCE: Int = -1072882854

const val NS_E_UNSUPPORTED_SOURCETYPE: Int = -1072882853

const val NS_E_TOO_MANY_AUDIO: Int = -1072882852

const val NS_E_TOO_MANY_VIDEO: Int = -1072882851

const val NS_E_NOMATCHING_ELEMENT: Int = -1072882850

const val NS_E_MISMATCHED_MEDIACONTENT: Int = -1072882849

const val NS_E_CANNOT_DELETE_ACTIVE_SOURCEGROUP: Int = -1072882848

const val NS_E_AUDIODEVICE_BUSY: Int = -1072882847

const val NS_E_AUDIODEVICE_UNEXPECTED: Int = -1072882846

const val NS_E_AUDIODEVICE_BADFORMAT: Int = -1072882845

const val NS_E_VIDEODEVICE_BUSY: Int = -1072882844

const val NS_E_VIDEODEVICE_UNEXPECTED: Int = -1072882843

const val NS_E_INVALIDCALL_WHILE_ENCODER_RUNNING: Int = -1072882842

const val NS_E_NO_PROFILE_IN_SOURCEGROUP: Int = -1072882841

const val NS_E_VIDEODRIVER_UNSTABLE: Int = -1072882840

const val NS_E_VIDCAPSTARTFAILED: Int = -1072882839

const val NS_E_VIDSOURCECOMPRESSION: Int = -1072882838

const val NS_E_VIDSOURCESIZE: Int = -1072882837

const val NS_E_ICMQUERYFORMAT: Int = -1072882836

const val NS_E_VIDCAPCREATEWINDOW: Int = -1072882835

const val NS_E_VIDCAPDRVINUSE: Int = -1072882834

const val NS_E_NO_MEDIAFORMAT_IN_SOURCE: Int = -1072882833

const val NS_E_NO_VALID_OUTPUT_STREAM: Int = -1072882832

const val NS_E_NO_VALID_SOURCE_PLUGIN: Int = -1072882831

const val NS_E_NO_ACTIVE_SOURCEGROUP: Int = -1072882830

const val NS_E_NO_SCRIPT_STREAM: Int = -1072882829

const val NS_E_INVALIDCALL_WHILE_ARCHIVAL_RUNNING: Int = -1072882828

const val NS_E_INVALIDPACKETSIZE: Int = -1072882827

const val NS_E_PLUGIN_CLSID_INVALID: Int = -1072882826

const val NS_E_UNSUPPORTED_ARCHIVETYPE: Int = -1072882825

const val NS_E_UNSUPPORTED_ARCHIVEOPERATION: Int = -1072882824

const val NS_E_ARCHIVE_FILENAME_NOTSET: Int = -1072882823

const val NS_E_SOURCEGROUP_NOTPREPARED: Int = -1072882822

const val NS_E_PROFILE_MISMATCH: Int = -1072882821

const val NS_E_INCORRECTCLIPSETTINGS: Int = -1072882820

const val NS_E_NOSTATSAVAILABLE: Int = -1072882819

const val NS_E_NOTARCHIVING: Int = -1072882818

const val NS_E_INVALIDCALL_WHILE_ENCODER_STOPPED: Int = -1072882817

const val NS_E_NOSOURCEGROUPS: Int = -1072882816

const val NS_E_INVALIDINPUTFPS: Int = -1072882815

const val NS_E_NO_DATAVIEW_SUPPORT: Int = -1072882814

const val NS_E_CODEC_UNAVAILABLE: Int = -1072882813

const val NS_E_ARCHIVE_SAME_AS_INPUT: Int = -1072882812

const val NS_E_SOURCE_NOTSPECIFIED: Int = -1072882811

const val NS_E_NO_REALTIME_TIMECOMPRESSION: Int = -1072882810

const val NS_E_UNSUPPORTED_ENCODER_DEVICE: Int = -1072882809

const val NS_E_UNEXPECTED_DISPLAY_SETTINGS: Int = -1072882808

const val NS_E_NO_AUDIODATA: Int = -1072882807

const val NS_E_INPUTSOURCE_PROBLEM: Int = -1072882806

const val NS_E_WME_VERSION_MISMATCH: Int = -1072882805

const val NS_E_NO_REALTIME_PREPROCESS: Int = -1072882804

const val NS_E_NO_REPEAT_PREPROCESS: Int = -1072882803

const val NS_E_CANNOT_PAUSE_LIVEBROADCAST: Int = -1072882802

const val NS_E_DRM_PROFILE_NOT_SET: Int = -1072882801

const val NS_E_DUPLICATE_DRMPROFILE: Int = -1072882800

const val NS_E_INVALID_DEVICE: Int = -1072882799

const val NS_E_SPEECHEDL_ON_NON_MIXEDMODE: Int = -1072882798

const val NS_E_DRM_PASSWORD_TOO_LONG: Int = -1072882797

const val NS_E_DEVCONTROL_FAILED_SEEK: Int = -1072882796

const val NS_E_INTERLACE_REQUIRE_SAMESIZE: Int = -1072882795

const val NS_E_TOO_MANY_DEVICECONTROL: Int = -1072882794

const val NS_E_NO_MULTIPASS_FOR_LIVEDEVICE: Int = -1072882793

const val NS_E_MISSING_AUDIENCE: Int = -1072882792

const val NS_E_AUDIENCE_CONTENTTYPE_MISMATCH: Int = -1072882791

const val NS_E_MISSING_SOURCE_INDEX: Int = -1072882790

const val NS_E_NUM_LANGUAGE_MISMATCH: Int = -1072882789

const val NS_E_LANGUAGE_MISMATCH: Int = -1072882788

const val NS_E_VBRMODE_MISMATCH: Int = -1072882787

const val NS_E_INVALID_INPUT_AUDIENCE_INDEX: Int = -1072882786

const val NS_E_INVALID_INPUT_LANGUAGE: Int = -1072882785

const val NS_E_INVALID_INPUT_STREAM: Int = -1072882784

const val NS_E_EXPECT_MONO_WAV_INPUT: Int = -1072882783

const val NS_E_INPUT_WAVFORMAT_MISMATCH: Int = -1072882782

const val NS_E_RECORDQ_DISK_FULL: Int = -1072882781

const val NS_E_NO_PAL_INVERSE_TELECINE: Int = -1072882780

const val NS_E_ACTIVE_SG_DEVICE_DISCONNECTED: Int = -1072882779

const val NS_E_ACTIVE_SG_DEVICE_CONTROL_DISCONNECTED: Int = -1072882778

const val NS_E_NO_FRAMES_SUBMITTED_TO_ANALYZER: Int = -1072882777

const val NS_E_INPUT_DOESNOT_SUPPORT_SMPTE: Int = -1072882776

const val NS_E_NO_SMPTE_WITH_MULTIPLE_SOURCEGROUPS: Int = -1072882775

const val NS_E_BAD_CONTENTEDL: Int = -1072882774

const val NS_E_INTERLACEMODE_MISMATCH: Int = -1072882773

const val NS_E_NONSQUAREPIXELMODE_MISMATCH: Int = -1072882772

const val NS_E_SMPTEMODE_MISMATCH: Int = -1072882771

const val NS_E_END_OF_TAPE: Int = -1072882770

const val NS_E_NO_MEDIA_IN_AUDIENCE: Int = -1072882769

const val NS_E_NO_AUDIENCES: Int = -1072882768

const val NS_E_NO_AUDIO_COMPAT: Int = -1072882767

const val NS_E_INVALID_VBR_COMPAT: Int = -1072882766

const val NS_E_NO_PROFILE_NAME: Int = -1072882765

const val NS_E_INVALID_VBR_WITH_UNCOMP: Int = -1072882764

const val NS_E_MULTIPLE_VBR_AUDIENCES: Int = -1072882763

const val NS_E_UNCOMP_COMP_COMBINATION: Int = -1072882762

const val NS_E_MULTIPLE_AUDIO_CODECS: Int = -1072882761

const val NS_E_MULTIPLE_AUDIO_FORMATS: Int = -1072882760

const val NS_E_AUDIO_BITRATE_STEPDOWN: Int = -1072882759

const val NS_E_INVALID_AUDIO_PEAKRATE: Int = -1072882758

const val NS_E_INVALID_AUDIO_PEAKRATE_2: Int = -1072882757

const val NS_E_INVALID_AUDIO_BUFFERMAX: Int = -1072882756

const val NS_E_MULTIPLE_VIDEO_CODECS: Int = -1072882755

const val NS_E_MULTIPLE_VIDEO_SIZES: Int = -1072882754

const val NS_E_INVALID_VIDEO_BITRATE: Int = -1072882753

const val NS_E_VIDEO_BITRATE_STEPDOWN: Int = -1072882752

const val NS_E_INVALID_VIDEO_PEAKRATE: Int = -1072882751

const val NS_E_INVALID_VIDEO_PEAKRATE_2: Int = -1072882750

const val NS_E_INVALID_VIDEO_WIDTH: Int = -1072882749

const val NS_E_INVALID_VIDEO_HEIGHT: Int = -1072882748

const val NS_E_INVALID_VIDEO_FPS: Int = -1072882747

const val NS_E_INVALID_VIDEO_KEYFRAME: Int = -1072882746

const val NS_E_INVALID_VIDEO_IQUALITY: Int = -1072882745

const val NS_E_INVALID_VIDEO_CQUALITY: Int = -1072882744

const val NS_E_INVALID_VIDEO_BUFFER: Int = -1072882743

const val NS_E_INVALID_VIDEO_BUFFERMAX: Int = -1072882742

const val NS_E_INVALID_VIDEO_BUFFERMAX_2: Int = -1072882741

const val NS_E_INVALID_VIDEO_WIDTH_ALIGN: Int = -1072882740

const val NS_E_INVALID_VIDEO_HEIGHT_ALIGN: Int = -1072882739

const val NS_E_MULTIPLE_SCRIPT_BITRATES: Int = -1072882738

const val NS_E_INVALID_SCRIPT_BITRATE: Int = -1072882737

const val NS_E_MULTIPLE_FILE_BITRATES: Int = -1072882736

const val NS_E_INVALID_FILE_BITRATE: Int = -1072882735

const val NS_E_SAME_AS_INPUT_COMBINATION: Int = -1072882734

const val NS_E_SOURCE_CANNOT_LOOP: Int = -1072882733

const val NS_E_INVALID_FOLDDOWN_COEFFICIENTS: Int = -1072882732

const val NS_E_DRMPROFILE_NOTFOUND: Int = -1072882731

const val NS_E_INVALID_TIMECODE: Int = -1072882730

const val NS_E_NO_AUDIO_TIMECOMPRESSION: Int = -1072882729

const val NS_E_NO_TWOPASS_TIMECOMPRESSION: Int = -1072882728

const val NS_E_TIMECODE_REQUIRES_VIDEOSTREAM: Int = -1072882727

const val NS_E_NO_MBR_WITH_TIMECODE: Int = -1072882726

const val NS_E_INVALID_INTERLACEMODE: Int = -1072882725

const val NS_E_INVALID_INTERLACE_COMPAT: Int = -1072882724

const val NS_E_INVALID_NONSQUAREPIXEL_COMPAT: Int = -1072882723

const val NS_E_INVALID_SOURCE_WITH_DEVICE_CONTROL: Int = -1072882722

const val NS_E_CANNOT_GENERATE_BROADCAST_INFO_FOR_QUALITYVBR: Int = -1072882721

const val NS_E_EXCEED_MAX_DRM_PROFILE_LIMIT: Int = -1072882720

const val NS_E_DEVICECONTROL_UNSTABLE: Int = -1072882719

const val NS_E_INVALID_PIXEL_ASPECT_RATIO: Int = -1072882718

const val NS_E_AUDIENCE__LANGUAGE_CONTENTTYPE_MISMATCH: Int = -1072882717

const val NS_E_INVALID_PROFILE_CONTENTTYPE: Int = -1072882716

const val NS_E_TRANSFORM_PLUGIN_NOT_FOUND: Int = -1072882715

const val NS_E_TRANSFORM_PLUGIN_INVALID: Int = -1072882714

const val NS_E_EDL_REQUIRED_FOR_DEVICE_MULTIPASS: Int = -1072882713

const val NS_E_INVALID_VIDEO_WIDTH_FOR_INTERLACED_ENCODING: Int = -1072882712

const val NS_E_MARKIN_UNSUPPORTED: Int = -1072882711

const val NS_E_DRM_INVALID_APPLICATION: Int = -1072879855

const val NS_E_DRM_LICENSE_STORE_ERROR: Int = -1072879854

const val NS_E_DRM_SECURE_STORE_ERROR: Int = -1072879853

const val NS_E_DRM_LICENSE_STORE_SAVE_ERROR: Int = -1072879852

const val NS_E_DRM_SECURE_STORE_UNLOCK_ERROR: Int = -1072879851

const val NS_E_DRM_INVALID_CONTENT: Int = -1072879850

const val NS_E_DRM_UNABLE_TO_OPEN_LICENSE: Int = -1072879849

const val NS_E_DRM_INVALID_LICENSE: Int = -1072879848

const val NS_E_DRM_INVALID_MACHINE: Int = -1072879847

const val NS_E_DRM_ENUM_LICENSE_FAILED: Int = -1072879845

const val NS_E_DRM_INVALID_LICENSE_REQUEST: Int = -1072879844

const val NS_E_DRM_UNABLE_TO_INITIALIZE: Int = -1072879843

const val NS_E_DRM_UNABLE_TO_ACQUIRE_LICENSE: Int = -1072879842

const val NS_E_DRM_INVALID_LICENSE_ACQUIRED: Int = -1072879841

const val NS_E_DRM_NO_RIGHTS: Int = -1072879840

const val NS_E_DRM_KEY_ERROR: Int = -1072879839

const val NS_E_DRM_ENCRYPT_ERROR: Int = -1072879838

const val NS_E_DRM_DECRYPT_ERROR: Int = -1072879837

const val NS_E_DRM_LICENSE_INVALID_XML: Int = -1072879835

const val NS_S_DRM_LICENSE_ACQUIRED: Int = 861990

const val NS_S_DRM_INDIVIDUALIZED: Int = 861991

const val NS_E_DRM_NEEDS_INDIVIDUALIZATION: Int = -1072879832

const val NS_E_DRM_ALREADY_INDIVIDUALIZED: Int = -1072879831

const val NS_E_DRM_ACTION_NOT_QUERIED: Int = -1072879830

const val NS_E_DRM_ACQUIRING_LICENSE: Int = -1072879829

const val NS_E_DRM_INDIVIDUALIZING: Int = -1072879828

const val NS_E_BACKUP_RESTORE_FAILURE: Int = -1072879827

const val NS_E_BACKUP_RESTORE_BAD_REQUEST_ID: Int = -1072879826

const val NS_E_DRM_PARAMETERS_MISMATCHED: Int = -1072879825

const val NS_E_DRM_UNABLE_TO_CREATE_LICENSE_OBJECT: Int = -1072879824

const val NS_E_DRM_UNABLE_TO_CREATE_INDI_OBJECT: Int = -1072879823

const val NS_E_DRM_UNABLE_TO_CREATE_ENCRYPT_OBJECT: Int = -1072879822

const val NS_E_DRM_UNABLE_TO_CREATE_DECRYPT_OBJECT: Int = -1072879821

const val NS_E_DRM_UNABLE_TO_CREATE_PROPERTIES_OBJECT: Int = -1072879820

const val NS_E_DRM_UNABLE_TO_CREATE_BACKUP_OBJECT: Int = -1072879819

const val NS_E_DRM_INDIVIDUALIZE_ERROR: Int = -1072879818

const val NS_E_DRM_LICENSE_OPEN_ERROR: Int = -1072879817

const val NS_E_DRM_LICENSE_CLOSE_ERROR: Int = -1072879816

const val NS_E_DRM_GET_LICENSE_ERROR: Int = -1072879815

const val NS_E_DRM_QUERY_ERROR: Int = -1072879814

const val NS_E_DRM_REPORT_ERROR: Int = -1072879813

const val NS_E_DRM_GET_LICENSESTRING_ERROR: Int = -1072879812

const val NS_E_DRM_GET_CONTENTSTRING_ERROR: Int = -1072879811

const val NS_E_DRM_MONITOR_ERROR: Int = -1072879810

const val NS_E_DRM_UNABLE_TO_SET_PARAMETER: Int = -1072879809

const val NS_E_DRM_INVALID_APPDATA: Int = -1072879808

const val NS_E_DRM_INVALID_APPDATA_VERSION: Int = -1072879807

const val NS_E_DRM_BACKUP_EXISTS: Int = -1072879806

const val NS_E_DRM_BACKUP_CORRUPT: Int = -1072879805

const val NS_E_DRM_BACKUPRESTORE_BUSY: Int = -1072879804

const val NS_E_BACKUP_RESTORE_BAD_DATA: Int = -1072879803

const val NS_S_DRM_MONITOR_CANCELLED: Int = 862022

const val NS_S_DRM_ACQUIRE_CANCELLED: Int = 862023

const val NS_E_DRM_LICENSE_UNUSABLE: Int = -1072879800

const val NS_E_DRM_INVALID_PROPERTY: Int = -1072879799

const val NS_E_DRM_SECURE_STORE_NOT_FOUND: Int = -1072879798

const val NS_E_DRM_CACHED_CONTENT_ERROR: Int = -1072879797

const val NS_E_DRM_INDIVIDUALIZATION_INCOMPLETE: Int = -1072879796

const val NS_E_DRM_DRIVER_AUTH_FAILURE: Int = -1072879795

const val NS_E_DRM_NEED_UPGRADE_MSSAP: Int = -1072879794

const val NS_E_DRM_REOPEN_CONTENT: Int = -1072879793

const val NS_E_DRM_DRIVER_DIGIOUT_FAILURE: Int = -1072879792

const val NS_E_DRM_INVALID_SECURESTORE_PASSWORD: Int = -1072879791

const val NS_E_DRM_APPCERT_REVOKED: Int = -1072879790

const val NS_E_DRM_RESTORE_FRAUD: Int = -1072879789

const val NS_E_DRM_HARDWARE_INCONSISTENT: Int = -1072879788

const val NS_E_DRM_SDMI_TRIGGER: Int = -1072879787

const val NS_E_DRM_SDMI_NOMORECOPIES: Int = -1072879786

const val NS_E_DRM_UNABLE_TO_CREATE_HEADER_OBJECT: Int = -1072879785

const val NS_E_DRM_UNABLE_TO_CREATE_KEYS_OBJECT: Int = -1072879784

const val NS_E_DRM_LICENSE_NOTACQUIRED: Int = -1072879783

const val NS_E_DRM_UNABLE_TO_CREATE_CODING_OBJECT: Int = -1072879782

const val NS_E_DRM_UNABLE_TO_CREATE_STATE_DATA_OBJECT: Int = -1072879781

const val NS_E_DRM_BUFFER_TOO_SMALL: Int = -1072879780

const val NS_E_DRM_UNSUPPORTED_PROPERTY: Int = -1072879779

const val NS_E_DRM_ERROR_BAD_NET_RESP: Int = -1072879778

const val NS_E_DRM_STORE_NOTALLSTORED: Int = -1072879777

const val NS_E_DRM_SECURITY_COMPONENT_SIGNATURE_INVALID: Int = -1072879776

const val NS_E_DRM_INVALID_DATA: Int = -1072879775

const val NS_E_DRM_POLICY_DISABLE_ONLINE: Int = -1072879774

const val NS_E_DRM_UNABLE_TO_CREATE_AUTHENTICATION_OBJECT: Int = -1072879773

const val NS_E_DRM_NOT_CONFIGURED: Int = -1072879772

const val NS_E_DRM_DEVICE_ACTIVATION_CANCELED: Int = -1072879771

const val NS_E_BACKUP_RESTORE_TOO_MANY_RESETS: Int = -1072879770

const val NS_E_DRM_DEBUGGING_NOT_ALLOWED: Int = -1072879769

const val NS_E_DRM_OPERATION_CANCELED: Int = -1072879768

const val NS_E_DRM_RESTRICTIONS_NOT_RETRIEVED: Int = -1072879767

const val NS_E_DRM_UNABLE_TO_CREATE_PLAYLIST_OBJECT: Int = -1072879766

const val NS_E_DRM_UNABLE_TO_CREATE_PLAYLIST_BURN_OBJECT: Int = -1072879765

const val NS_E_DRM_UNABLE_TO_CREATE_DEVICE_REGISTRATION_OBJECT: Int = -1072879764

const val NS_E_DRM_UNABLE_TO_CREATE_METERING_OBJECT: Int = -1072879763

const val NS_S_DRM_BURNABLE_TRACK: Int = 862062

const val NS_S_DRM_BURNABLE_TRACK_WITH_PLAYLIST_RESTRICTION: Int = 862063

const val NS_E_DRM_TRACK_EXCEEDED_PLAYLIST_RESTICTION: Int = -1072879760

const val NS_E_DRM_TRACK_EXCEEDED_TRACKBURN_RESTRICTION: Int = -1072879759

const val NS_E_DRM_UNABLE_TO_GET_DEVICE_CERT: Int = -1072879758

const val NS_E_DRM_UNABLE_TO_GET_SECURE_CLOCK: Int = -1072879757

const val NS_E_DRM_UNABLE_TO_SET_SECURE_CLOCK: Int = -1072879756

const val NS_E_DRM_UNABLE_TO_GET_SECURE_CLOCK_FROM_SERVER: Int = -1072879755

const val NS_E_DRM_POLICY_METERING_DISABLED: Int = -1072879754

const val NS_E_DRM_TRANSFER_CHAINED_LICENSES_UNSUPPORTED: Int = -1072879753

const val NS_E_DRM_SDK_VERSIONMISMATCH: Int = -1072879752

const val NS_E_DRM_LIC_NEEDS_DEVICE_CLOCK_SET: Int = -1072879751

const val NS_E_LICENSE_HEADER_MISSING_URL: Int = -1072879750

const val NS_E_DEVICE_NOT_WMDRM_DEVICE: Int = -1072879749

const val NS_E_DRM_INVALID_APPCERT: Int = -1072879748

const val NS_E_DRM_PROTOCOL_FORCEFUL_TERMINATION_ON_PETITION: Int = -1072879747

const val NS_E_DRM_PROTOCOL_FORCEFUL_TERMINATION_ON_CHALLENGE: Int = -1072879746

const val NS_E_DRM_CHECKPOINT_FAILED: Int = -1072879745

const val NS_E_DRM_BB_UNABLE_TO_INITIALIZE: Int = -1072879744

const val NS_E_DRM_UNABLE_TO_LOAD_HARDWARE_ID: Int = -1072879743

const val NS_E_DRM_UNABLE_TO_OPEN_DATA_STORE: Int = -1072879742

const val NS_E_DRM_DATASTORE_CORRUPT: Int = -1072879741

const val NS_E_DRM_UNABLE_TO_CREATE_INMEMORYSTORE_OBJECT: Int = -1072879740

const val NS_E_DRM_STUBLIB_REQUIRED: Int = -1072879739

const val NS_E_DRM_UNABLE_TO_CREATE_CERTIFICATE_OBJECT: Int = -1072879738

const val NS_E_DRM_MIGRATION_TARGET_NOT_ONLINE: Int = -1072879737

const val NS_E_DRM_INVALID_MIGRATION_IMAGE: Int = -1072879736

const val NS_E_DRM_MIGRATION_TARGET_STATES_CORRUPTED: Int = -1072879735

const val NS_E_DRM_MIGRATION_IMPORTER_NOT_AVAILABLE: Int = -1072879734

const val NS_DRM_E_MIGRATION_UPGRADE_WITH_DIFF_SID: Int = -1072879733

const val NS_DRM_E_MIGRATION_SOURCE_MACHINE_IN_USE: Int = -1072879732

const val NS_DRM_E_MIGRATION_TARGET_MACHINE_LESS_THAN_LH: Int = -1072879731

const val NS_DRM_E_MIGRATION_IMAGE_ALREADY_EXISTS: Int = -1072879730

const val NS_E_DRM_HARDWAREID_MISMATCH: Int = -1072879729

const val NS_E_INVALID_DRMV2CLT_STUBLIB: Int = -1072879728

const val NS_E_DRM_MIGRATION_INVALID_LEGACYV2_DATA: Int = -1072879727

const val NS_E_DRM_MIGRATION_LICENSE_ALREADY_EXISTS: Int = -1072879726

const val NS_E_DRM_MIGRATION_INVALID_LEGACYV2_SST_PASSWORD: Int = -1072879725

const val NS_E_DRM_MIGRATION_NOT_SUPPORTED: Int = -1072879724

const val NS_E_DRM_UNABLE_TO_CREATE_MIGRATION_IMPORTER_OBJECT: Int = -1072879723

const val NS_E_DRM_CHECKPOINT_MISMATCH: Int = -1072879722

const val NS_E_DRM_CHECKPOINT_CORRUPT: Int = -1072879721

const val NS_E_REG_FLUSH_FAILURE: Int = -1072879720

const val NS_E_HDS_KEY_MISMATCH: Int = -1072879719

const val NS_E_DRM_MIGRATION_OPERATION_CANCELLED: Int = -1072879718

const val NS_E_DRM_MIGRATION_OBJECT_IN_USE: Int = -1072879717

const val NS_E_DRM_MALFORMED_CONTENT_HEADER: Int = -1072879716

const val NS_E_DRM_LICENSE_EXPIRED: Int = -1072879656

const val NS_E_DRM_LICENSE_NOTENABLED: Int = -1072879655

const val NS_E_DRM_LICENSE_APPSECLOW: Int = -1072879654

const val NS_E_DRM_STORE_NEEDINDI: Int = -1072879653

const val NS_E_DRM_STORE_NOTALLOWED: Int = -1072879652

const val NS_E_DRM_LICENSE_APP_NOTALLOWED: Int = -1072879651

const val NS_S_DRM_NEEDS_INDIVIDUALIZATION: Int = 862174

const val NS_E_DRM_LICENSE_CERT_EXPIRED: Int = -1072879649

const val NS_E_DRM_LICENSE_SECLOW: Int = -1072879648

const val NS_E_DRM_LICENSE_CONTENT_REVOKED: Int = -1072879647

const val NS_E_DRM_DEVICE_NOT_REGISTERED: Int = -1072879646

const val NS_E_DRM_LICENSE_NOSAP: Int = -1072879606

const val NS_E_DRM_LICENSE_NOSVP: Int = -1072879605

const val NS_E_DRM_LICENSE_NOWDM: Int = -1072879604

const val NS_E_DRM_LICENSE_NOTRUSTEDCODEC: Int = -1072879603

const val NS_E_DRM_SOURCEID_NOT_SUPPORTED: Int = -1072879602

const val NS_E_DRM_NEEDS_UPGRADE_TEMPFILE: Int = -1072879555

const val NS_E_DRM_NEED_UPGRADE_PD: Int = -1072879554

const val NS_E_DRM_SIGNATURE_FAILURE: Int = -1072879553

const val NS_E_DRM_LICENSE_SERVER_INFO_MISSING: Int = -1072879552

const val NS_E_DRM_BUSY: Int = -1072879551

const val NS_E_DRM_PD_TOO_MANY_DEVICES: Int = -1072879550

const val NS_E_DRM_INDIV_FRAUD: Int = -1072879549

const val NS_E_DRM_INDIV_NO_CABS: Int = -1072879548

const val NS_E_DRM_INDIV_SERVICE_UNAVAILABLE: Int = -1072879547

const val NS_E_DRM_RESTORE_SERVICE_UNAVAILABLE: Int = -1072879546

const val NS_E_DRM_CLIENT_CODE_EXPIRED: Int = -1072879545

const val NS_E_DRM_NO_UPLINK_LICENSE: Int = -1072879544

const val NS_E_DRM_INVALID_KID: Int = -1072879543

const val NS_E_DRM_LICENSE_INITIALIZATION_ERROR: Int = -1072879542

const val NS_E_DRM_CHAIN_TOO_LONG: Int = -1072879540

const val NS_E_DRM_UNSUPPORTED_ALGORITHM: Int = -1072879539

const val NS_E_DRM_LICENSE_DELETION_ERROR: Int = -1072879538

const val NS_E_DRM_INVALID_CERTIFICATE: Int = -1072879456

const val NS_E_DRM_CERTIFICATE_REVOKED: Int = -1072879455

const val NS_E_DRM_LICENSE_UNAVAILABLE: Int = -1072879454

const val NS_E_DRM_DEVICE_LIMIT_REACHED: Int = -1072879453

const val NS_E_DRM_UNABLE_TO_VERIFY_PROXIMITY: Int = -1072879452

const val NS_E_DRM_MUST_REGISTER: Int = -1072879451

const val NS_E_DRM_MUST_APPROVE: Int = -1072879450

const val NS_E_DRM_MUST_REVALIDATE: Int = -1072879449

const val NS_E_DRM_INVALID_PROXIMITY_RESPONSE: Int = -1072879448

const val NS_E_DRM_INVALID_SESSION: Int = -1072879447

const val NS_E_DRM_DEVICE_NOT_OPEN: Int = -1072879446

const val NS_E_DRM_DEVICE_ALREADY_REGISTERED: Int = -1072879445

const val NS_E_DRM_UNSUPPORTED_PROTOCOL_VERSION: Int = -1072879444

const val NS_E_DRM_UNSUPPORTED_ACTION: Int = -1072879443

const val NS_E_DRM_CERTIFICATE_SECURITY_LEVEL_INADEQUATE: Int = -1072879442

const val NS_E_DRM_UNABLE_TO_OPEN_PORT: Int = -1072879441

const val NS_E_DRM_BAD_REQUEST: Int = -1072879440

const val NS_E_DRM_INVALID_CRL: Int = -1072879439

const val NS_E_DRM_ATTRIBUTE_TOO_LONG: Int = -1072879438

const val NS_E_DRM_EXPIRED_LICENSEBLOB: Int = -1072879437

const val NS_E_DRM_INVALID_LICENSEBLOB: Int = -1072879436

const val NS_E_DRM_INCLUSION_LIST_REQUIRED: Int = -1072879435

const val NS_E_DRM_DRMV2CLT_REVOKED: Int = -1072879434

const val NS_E_DRM_RIV_TOO_SMALL: Int = -1072879433

const val NS_E_OUTPUT_PROTECTION_LEVEL_UNSUPPORTED: Int = -1072879356

const val NS_E_COMPRESSED_DIGITAL_VIDEO_PROTECTION_LEVEL_UNSUPPORTED: Int = -1072879355

const val NS_E_UNCOMPRESSED_DIGITAL_VIDEO_PROTECTION_LEVEL_UNSUPPORTED: Int = -1072879354

const val NS_E_ANALOG_VIDEO_PROTECTION_LEVEL_UNSUPPORTED: Int = -1072879353

const val NS_E_COMPRESSED_DIGITAL_AUDIO_PROTECTION_LEVEL_UNSUPPORTED: Int = -1072879352

const val NS_E_UNCOMPRESSED_DIGITAL_AUDIO_PROTECTION_LEVEL_UNSUPPORTED: Int = -1072879351

const val NS_E_OUTPUT_PROTECTION_SCHEME_UNSUPPORTED: Int = -1072879350

const val NS_S_REBOOT_RECOMMENDED: Int = 862968

const val NS_S_REBOOT_REQUIRED: Int = 862969

const val NS_E_REBOOT_RECOMMENDED: Int = -1072878854

const val NS_E_REBOOT_REQUIRED: Int = -1072878853

const val NS_E_SETUP_INCOMPLETE: Int = -1072878852

const val NS_E_SETUP_DRM_MIGRATION_FAILED: Int = -1072878851

const val NS_E_SETUP_IGNORABLE_FAILURE: Int = -1072878850

const val NS_E_SETUP_DRM_MIGRATION_FAILED_AND_IGNORABLE_FAILURE: Int = -1072878849

const val NS_E_SETUP_BLOCKED: Int = -1072878848

const val NS_E_UNKNOWN_PROTOCOL: Int = -1072877856

const val NS_E_REDIRECT_TO_PROXY: Int = -1072877855

const val NS_E_INTERNAL_SERVER_ERROR: Int = -1072877854

const val NS_E_BAD_REQUEST: Int = -1072877853

const val NS_E_ERROR_FROM_PROXY: Int = -1072877852

const val NS_E_PROXY_TIMEOUT: Int = -1072877851

const val NS_E_SERVER_UNAVAILABLE: Int = -1072877850

const val NS_E_REFUSED_BY_SERVER: Int = -1072877849

const val NS_E_INCOMPATIBLE_SERVER: Int = -1072877848

const val NS_E_MULTICAST_DISABLED: Int = -1072877847

const val NS_E_INVALID_REDIRECT: Int = -1072877846

const val NS_E_ALL_PROTOCOLS_DISABLED: Int = -1072877845

const val NS_E_MSBD_NO_LONGER_SUPPORTED: Int = -1072877844

const val NS_E_PROXY_NOT_FOUND: Int = -1072877843

const val NS_E_CANNOT_CONNECT_TO_PROXY: Int = -1072877842

const val NS_E_SERVER_DNS_TIMEOUT: Int = -1072877841

const val NS_E_PROXY_DNS_TIMEOUT: Int = -1072877840

const val NS_E_CLOSED_ON_SUSPEND: Int = -1072877839

const val NS_E_CANNOT_READ_PLAYLIST_FROM_MEDIASERVER: Int = -1072877838

const val NS_E_SESSION_NOT_FOUND: Int = -1072877837

const val NS_E_REQUIRE_STREAMING_CLIENT: Int = -1072877836

const val NS_E_PLAYLIST_ENTRY_HAS_CHANGED: Int = -1072877835

const val NS_E_PROXY_ACCESSDENIED: Int = -1072877834

const val NS_E_PROXY_SOURCE_ACCESSDENIED: Int = -1072877833

const val NS_E_NETWORK_SINK_WRITE: Int = -1072877832

const val NS_E_FIREWALL: Int = -1072877831

const val NS_E_MMS_NOT_SUPPORTED: Int = -1072877830

const val NS_E_SERVER_ACCESSDENIED: Int = -1072877829

const val NS_E_RESOURCE_GONE: Int = -1072877828

const val NS_E_NO_EXISTING_PACKETIZER: Int = -1072877827

const val NS_E_BAD_SYNTAX_IN_SERVER_RESPONSE: Int = -1072877826

const val NS_I_RECONNECTED: Int = 1074605823

const val NS_E_RESET_SOCKET_CONNECTION: Int = -1072877824

const val NS_I_NOLOG_STOP: Int = 1074605825

const val NS_E_TOO_MANY_HOPS: Int = -1072877822

const val NS_I_EXISTING_PACKETIZER: Int = 1074605827

const val NS_I_MANUAL_PROXY: Int = 1074605828

const val NS_E_TOO_MUCH_DATA_FROM_SERVER: Int = -1072877819

const val NS_E_CONNECT_TIMEOUT: Int = -1072877818

const val NS_E_PROXY_CONNECT_TIMEOUT: Int = -1072877817

const val NS_E_SESSION_INVALID: Int = -1072877816

const val NS_S_EOSRECEDING: Int = 864009

const val NS_E_PACKETSINK_UNKNOWN_FEC_STREAM: Int = -1072877814

const val NS_E_PUSH_CANNOTCONNECT: Int = -1072877813

const val NS_E_INCOMPATIBLE_PUSH_SERVER: Int = -1072877812

const val NS_S_CHANGENOTICE: Int = 864013

const val NS_E_END_OF_PLAYLIST: Int = -1072876856

const val NS_E_USE_FILE_SOURCE: Int = -1072876855

const val NS_E_PROPERTY_NOT_FOUND: Int = -1072876854

const val NS_E_PROPERTY_READ_ONLY: Int = -1072876852

const val NS_E_TABLE_KEY_NOT_FOUND: Int = -1072876851

const val NS_E_INVALID_QUERY_OPERATOR: Int = -1072876849

const val NS_E_INVALID_QUERY_PROPERTY: Int = -1072876848

const val NS_E_PROPERTY_NOT_SUPPORTED: Int = -1072876846

const val NS_E_SCHEMA_CLASSIFY_FAILURE: Int = -1072876844

const val NS_E_METADATA_FORMAT_NOT_SUPPORTED: Int = -1072876843

const val NS_E_METADATA_NO_EDITING_CAPABILITY: Int = -1072876842

const val NS_E_METADATA_CANNOT_SET_LOCALE: Int = -1072876841

const val NS_E_METADATA_LANGUAGE_NOT_SUPORTED: Int = -1072876840

const val NS_E_METADATA_NO_RFC1766_NAME_FOR_LOCALE: Int = -1072876839

const val NS_E_METADATA_NOT_AVAILABLE: Int = -1072876838

const val NS_E_METADATA_CACHE_DATA_NOT_AVAILABLE: Int = -1072876837

const val NS_E_METADATA_INVALID_DOCUMENT_TYPE: Int = -1072876836

const val NS_E_METADATA_IDENTIFIER_NOT_AVAILABLE: Int = -1072876835

const val NS_E_METADATA_CANNOT_RETRIEVE_FROM_OFFLINE_CACHE: Int = -1072876834

const val VFW_HIDE_SETTINGS_PAGE: UInt = 0x1u

const val VFW_HIDE_VIDEOSRC_PAGE: UInt = 0x2u

const val VFW_HIDE_CAMERACONTROL_PAGE: UInt = 0x4u

const val VFW_OEM_ADD_PAGE: UInt = 0x80000000u

const val VFW_USE_DEVICE_HANDLE: UInt = 0x1u

const val VFW_USE_STREAM_HANDLE: UInt = 0x2u

const val VFW_QUERY_DEV_CHANGED: UInt = 0x100u

const val TARGET_DEVICE_FRIENDLY_NAME: String = "TargetDeviceFriendlyName"

const val TARGET_DEVICE_OPEN_EXCLUSIVELY: String = "TargetDeviceOpenExclusively"

const val MCIERR_INVALID_DEVICE_ID: UInt = 0x101u

const val MCIERR_UNRECOGNIZED_KEYWORD: UInt = 0x103u

const val MCIERR_UNRECOGNIZED_COMMAND: UInt = 0x105u

const val MCIERR_HARDWARE: UInt = 0x106u

const val MCIERR_INVALID_DEVICE_NAME: UInt = 0x107u

const val MCIERR_OUT_OF_MEMORY: UInt = 0x108u

const val MCIERR_DEVICE_OPEN: UInt = 0x109u

const val MCIERR_CANNOT_LOAD_DRIVER: UInt = 0x10au

const val MCIERR_MISSING_COMMAND_STRING: UInt = 0x10bu

const val MCIERR_PARAM_OVERFLOW: UInt = 0x10cu

const val MCIERR_MISSING_STRING_ARGUMENT: UInt = 0x10du

const val MCIERR_BAD_INTEGER: UInt = 0x10eu

const val MCIERR_PARSER_INTERNAL: UInt = 0x10fu

const val MCIERR_DRIVER_INTERNAL: UInt = 0x110u

const val MCIERR_MISSING_PARAMETER: UInt = 0x111u

const val MCIERR_UNSUPPORTED_FUNCTION: UInt = 0x112u

const val MCIERR_FILE_NOT_FOUND: UInt = 0x113u

const val MCIERR_DEVICE_NOT_READY: UInt = 0x114u

const val MCIERR_INTERNAL: UInt = 0x115u

const val MCIERR_DRIVER: UInt = 0x116u

const val MCIERR_CANNOT_USE_ALL: UInt = 0x117u

const val MCIERR_MULTIPLE: UInt = 0x118u

const val MCIERR_EXTENSION_NOT_FOUND: UInt = 0x119u

const val MCIERR_OUTOFRANGE: UInt = 0x11au

const val MCIERR_FLAGS_NOT_COMPATIBLE: UInt = 0x11cu

const val MCIERR_FILE_NOT_SAVED: UInt = 0x11eu

const val MCIERR_DEVICE_TYPE_REQUIRED: UInt = 0x11fu

const val MCIERR_DEVICE_LOCKED: UInt = 0x120u

const val MCIERR_DUPLICATE_ALIAS: UInt = 0x121u

const val MCIERR_BAD_CONSTANT: UInt = 0x122u

const val MCIERR_MUST_USE_SHAREABLE: UInt = 0x123u

const val MCIERR_MISSING_DEVICE_NAME: UInt = 0x124u

const val MCIERR_BAD_TIME_FORMAT: UInt = 0x125u

const val MCIERR_NO_CLOSING_QUOTE: UInt = 0x126u

const val MCIERR_DUPLICATE_FLAGS: UInt = 0x127u

const val MCIERR_INVALID_FILE: UInt = 0x128u

const val MCIERR_NULL_PARAMETER_BLOCK: UInt = 0x129u

const val MCIERR_UNNAMED_RESOURCE: UInt = 0x12au

const val MCIERR_NEW_REQUIRES_ALIAS: UInt = 0x12bu

const val MCIERR_NOTIFY_ON_AUTO_OPEN: UInt = 0x12cu

const val MCIERR_NO_ELEMENT_ALLOWED: UInt = 0x12du

const val MCIERR_NONAPPLICABLE_FUNCTION: UInt = 0x12eu

const val MCIERR_ILLEGAL_FOR_AUTO_OPEN: UInt = 0x12fu

const val MCIERR_FILENAME_REQUIRED: UInt = 0x130u

const val MCIERR_EXTRA_CHARACTERS: UInt = 0x131u

const val MCIERR_DEVICE_NOT_INSTALLED: UInt = 0x132u

const val MCIERR_GET_CD: UInt = 0x133u

const val MCIERR_SET_CD: UInt = 0x134u

const val MCIERR_SET_DRIVE: UInt = 0x135u

const val MCIERR_DEVICE_LENGTH: UInt = 0x136u

const val MCIERR_DEVICE_ORD_LENGTH: UInt = 0x137u

const val MCIERR_NO_INTEGER: UInt = 0x138u

const val MCIERR_WAVE_OUTPUTSINUSE: UInt = 0x140u

const val MCIERR_WAVE_SETOUTPUTINUSE: UInt = 0x141u

const val MCIERR_WAVE_INPUTSINUSE: UInt = 0x142u

const val MCIERR_WAVE_SETINPUTINUSE: UInt = 0x143u

const val MCIERR_WAVE_OUTPUTUNSPECIFIED: UInt = 0x144u

const val MCIERR_WAVE_INPUTUNSPECIFIED: UInt = 0x145u

const val MCIERR_WAVE_OUTPUTSUNSUITABLE: UInt = 0x146u

const val MCIERR_WAVE_SETOUTPUTUNSUITABLE: UInt = 0x147u

const val MCIERR_WAVE_INPUTSUNSUITABLE: UInt = 0x148u

const val MCIERR_WAVE_SETINPUTUNSUITABLE: UInt = 0x149u

const val MCIERR_SEQ_DIV_INCOMPATIBLE: UInt = 0x150u

const val MCIERR_SEQ_PORT_INUSE: UInt = 0x151u

const val MCIERR_SEQ_PORT_NONEXISTENT: UInt = 0x152u

const val MCIERR_SEQ_PORT_MAPNODEVICE: UInt = 0x153u

const val MCIERR_SEQ_PORT_MISCERROR: UInt = 0x154u

const val MCIERR_SEQ_TIMER: UInt = 0x155u

const val MCIERR_SEQ_PORTUNSPECIFIED: UInt = 0x156u

const val MCIERR_SEQ_NOMIDIPRESENT: UInt = 0x157u

const val MCIERR_NO_WINDOW: UInt = 0x15au

const val MCIERR_CREATEWINDOW: UInt = 0x15bu

const val MCIERR_FILE_READ: UInt = 0x15cu

const val MCIERR_FILE_WRITE: UInt = 0x15du

const val MCIERR_NO_IDENTITY: UInt = 0x15eu

const val MCIERR_CUSTOM_DRIVER_BASE: UInt = 0x200u

const val MCI_FIRST: UInt = 0x800u

const val MCI_ESCAPE: UInt = 0x805u

const val MCI_INFO: UInt = 0x80au

const val MCI_GETDEVCAPS: UInt = 0x80bu

const val MCI_SPIN: UInt = 0x80cu

const val MCI_SET: UInt = 0x80du

const val MCI_SYSINFO: UInt = 0x810u

const val MCI_BREAK: UInt = 0x811u

const val MCI_STATUS: UInt = 0x814u

const val MCI_CUE: UInt = 0x830u

const val MCI_REALIZE: UInt = 0x840u

const val MCI_WINDOW: UInt = 0x841u

const val MCI_PUT: UInt = 0x842u

const val MCI_WHERE: UInt = 0x843u

const val MCI_FREEZE: UInt = 0x844u

const val MCI_UNFREEZE: UInt = 0x845u

const val MCI_LOAD: UInt = 0x850u

const val MCI_UPDATE: UInt = 0x854u

const val MCI_USER_MESSAGES: UInt = 0xc00u

const val MCI_LAST: UInt = 0xfffu

const val MCI_DEVTYPE_VCR: UInt = 0x201u

const val MCI_DEVTYPE_VIDEODISC: UInt = 0x202u

const val MCI_DEVTYPE_OVERLAY: UInt = 0x203u

const val MCI_DEVTYPE_CD_AUDIO: UInt = 0x204u

const val MCI_DEVTYPE_DAT: UInt = 0x205u

const val MCI_DEVTYPE_SCANNER: UInt = 0x206u

const val MCI_DEVTYPE_ANIMATION: UInt = 0x207u

const val MCI_DEVTYPE_DIGITAL_VIDEO: UInt = 0x208u

const val MCI_DEVTYPE_OTHER: UInt = 0x209u

const val MCI_DEVTYPE_WAVEFORM_AUDIO: UInt = 0x20au

const val MCI_DEVTYPE_SEQUENCER: UInt = 0x20bu

const val MCI_DEVTYPE_FIRST: UInt = 0x201u

const val MCI_DEVTYPE_LAST: UInt = 0x20bu

const val MCI_DEVTYPE_FIRST_USER: UInt = 0x1000u

const val MCI_FORMAT_MILLISECONDS: UInt = 0x0u

const val MCI_FORMAT_HMS: UInt = 0x1u

const val MCI_FORMAT_MSF: UInt = 0x2u

const val MCI_FORMAT_FRAMES: UInt = 0x3u

const val MCI_FORMAT_SMPTE_24: UInt = 0x4u

const val MCI_FORMAT_SMPTE_25: UInt = 0x5u

const val MCI_FORMAT_SMPTE_30: UInt = 0x6u

const val MCI_FORMAT_SMPTE_30DROP: UInt = 0x7u

const val MCI_FORMAT_BYTES: UInt = 0x8u

const val MCI_FORMAT_SAMPLES: UInt = 0x9u

const val MCI_FORMAT_TMSF: UInt = 0xau

const val MCI_NOTIFY_SUCCESSFUL: UInt = 0x1u

const val MCI_NOTIFY_SUPERSEDED: UInt = 0x2u

const val MCI_NOTIFY_ABORTED: UInt = 0x4u

const val MCI_NOTIFY_FAILURE: UInt = 0x8u

const val MCI_NOTIFY: Int = 1

const val MCI_WAIT: Int = 2

const val MCI_FROM: Int = 4

const val MCI_TO: Int = 8

const val MCI_TRACK: Int = 16

const val MCI_OPEN_SHAREABLE: Int = 256

const val MCI_OPEN_ELEMENT: Int = 512

const val MCI_OPEN_ALIAS: Int = 1024

const val MCI_OPEN_ELEMENT_ID: Int = 2048

const val MCI_OPEN_TYPE_ID: Int = 4096

const val MCI_OPEN_TYPE: Int = 8192

const val MCI_SEEK_TO_START: Int = 256

const val MCI_SEEK_TO_END: Int = 512

const val MCI_STATUS_ITEM: Int = 256

const val MCI_STATUS_START: Int = 512

const val MCI_STATUS_LENGTH: Int = 1

const val MCI_STATUS_POSITION: Int = 2

const val MCI_STATUS_NUMBER_OF_TRACKS: Int = 3

const val MCI_STATUS_MODE: Int = 4

const val MCI_STATUS_MEDIA_PRESENT: Int = 5

const val MCI_STATUS_TIME_FORMAT: Int = 6

const val MCI_STATUS_READY: Int = 7

const val MCI_STATUS_CURRENT_TRACK: Int = 8

const val MCI_INFO_PRODUCT: Int = 256

const val MCI_INFO_FILE: Int = 512

const val MCI_INFO_MEDIA_UPC: Int = 1024

const val MCI_INFO_MEDIA_IDENTITY: Int = 2048

const val MCI_INFO_NAME: Int = 4096

const val MCI_INFO_COPYRIGHT: Int = 8192

const val MCI_GETDEVCAPS_ITEM: Int = 256

const val MCI_GETDEVCAPS_CAN_RECORD: Int = 1

const val MCI_GETDEVCAPS_HAS_AUDIO: Int = 2

const val MCI_GETDEVCAPS_HAS_VIDEO: Int = 3

const val MCI_GETDEVCAPS_DEVICE_TYPE: Int = 4

const val MCI_GETDEVCAPS_USES_FILES: Int = 5

const val MCI_GETDEVCAPS_COMPOUND_DEVICE: Int = 6

const val MCI_GETDEVCAPS_CAN_EJECT: Int = 7

const val MCI_GETDEVCAPS_CAN_PLAY: Int = 8

const val MCI_GETDEVCAPS_CAN_SAVE: Int = 9

const val MCI_SYSINFO_QUANTITY: Int = 256

const val MCI_SYSINFO_OPEN: Int = 512

const val MCI_SYSINFO_NAME: Int = 1024

const val MCI_SYSINFO_INSTALLNAME: Int = 2048

const val MCI_SET_DOOR_OPEN: Int = 256

const val MCI_SET_DOOR_CLOSED: Int = 512

const val MCI_SET_TIME_FORMAT: Int = 1024

const val MCI_SET_AUDIO: Int = 2048

const val MCI_SET_VIDEO: Int = 4096

const val MCI_SET_ON: Int = 8192

const val MCI_SET_OFF: Int = 16384

const val MCI_SET_AUDIO_ALL: Int = 0

const val MCI_SET_AUDIO_LEFT: Int = 1

const val MCI_SET_AUDIO_RIGHT: Int = 2

const val MCI_BREAK_KEY: Int = 256

const val MCI_BREAK_HWND: Int = 512

const val MCI_BREAK_OFF: Int = 1024

const val MCI_RECORD_INSERT: Int = 256

const val MCI_RECORD_OVERWRITE: Int = 512

const val MCI_SAVE_FILE: Int = 256

const val MCI_LOAD_FILE: Int = 256

const val MCI_VD_MODE_PARK: UInt = 0x401u

const val MCI_VD_MEDIA_CLV: UInt = 0x402u

const val MCI_VD_MEDIA_CAV: UInt = 0x403u

const val MCI_VD_MEDIA_OTHER: UInt = 0x404u

const val MCI_VD_FORMAT_TRACK: UInt = 0x4001u

const val MCI_VD_PLAY_REVERSE: Int = 65536

const val MCI_VD_PLAY_FAST: Int = 131072

const val MCI_VD_PLAY_SPEED: Int = 262144

const val MCI_VD_PLAY_SCAN: Int = 524288

const val MCI_VD_PLAY_SLOW: Int = 1048576

const val MCI_VD_SEEK_REVERSE: Int = 65536

const val MCI_VD_STATUS_SPEED: Int = 16386

const val MCI_VD_STATUS_FORWARD: Int = 16387

const val MCI_VD_STATUS_MEDIA_TYPE: Int = 16388

const val MCI_VD_STATUS_SIDE: Int = 16389

const val MCI_VD_STATUS_DISC_SIZE: Int = 16390

const val MCI_VD_GETDEVCAPS_CLV: Int = 65536

const val MCI_VD_GETDEVCAPS_CAV: Int = 131072

const val MCI_VD_SPIN_UP: Int = 65536

const val MCI_VD_SPIN_DOWN: Int = 131072

const val MCI_VD_GETDEVCAPS_CAN_REVERSE: Int = 16386

const val MCI_VD_GETDEVCAPS_FAST_RATE: Int = 16387

const val MCI_VD_GETDEVCAPS_SLOW_RATE: Int = 16388

const val MCI_VD_GETDEVCAPS_NORMAL_RATE: Int = 16389

const val MCI_VD_STEP_FRAMES: Int = 65536

const val MCI_VD_STEP_REVERSE: Int = 131072

const val MCI_VD_ESCAPE_STRING: Int = 256

const val MCI_CDA_STATUS_TYPE_TRACK: Int = 16385

const val MCI_CDA_TRACK_AUDIO: UInt = 0x440u

const val MCI_CDA_TRACK_OTHER: UInt = 0x441u

const val MCI_WAVE_PCM: UInt = 0x480u

const val MCI_WAVE_MAPPER: UInt = 0x481u

const val MCI_WAVE_OPEN_BUFFER: Int = 65536

const val MCI_WAVE_SET_FORMATTAG: Int = 65536

const val MCI_WAVE_SET_CHANNELS: Int = 131072

const val MCI_WAVE_SET_SAMPLESPERSEC: Int = 262144

const val MCI_WAVE_SET_AVGBYTESPERSEC: Int = 524288

const val MCI_WAVE_SET_BLOCKALIGN: Int = 1048576

const val MCI_WAVE_SET_BITSPERSAMPLE: Int = 2097152

const val MCI_WAVE_INPUT: Int = 4194304

const val MCI_WAVE_OUTPUT: Int = 8388608

const val MCI_WAVE_STATUS_FORMATTAG: Int = 16385

const val MCI_WAVE_STATUS_CHANNELS: Int = 16386

const val MCI_WAVE_STATUS_SAMPLESPERSEC: Int = 16387

const val MCI_WAVE_STATUS_AVGBYTESPERSEC: Int = 16388

const val MCI_WAVE_STATUS_BLOCKALIGN: Int = 16389

const val MCI_WAVE_STATUS_BITSPERSAMPLE: Int = 16390

const val MCI_WAVE_STATUS_LEVEL: Int = 16391

const val MCI_WAVE_SET_ANYINPUT: Int = 67108864

const val MCI_WAVE_SET_ANYOUTPUT: Int = 134217728

const val MCI_WAVE_GETDEVCAPS_INPUTS: Int = 16385

const val MCI_WAVE_GETDEVCAPS_OUTPUTS: Int = 16386

const val MCI_SEQ_FORMAT_SONGPTR: UInt = 0x4001u

const val MCI_SEQ_FILE: UInt = 0x4002u

const val MCI_SEQ_MIDI: UInt = 0x4003u

const val MCI_SEQ_SMPTE: UInt = 0x4004u

const val MCI_SEQ_NONE: UInt = 0xfffdu

const val MCI_SEQ_MAPPER: UInt = 0xffffu

const val MCI_SEQ_STATUS_TEMPO: Int = 16386

const val MCI_SEQ_STATUS_PORT: Int = 16387

const val MCI_SEQ_STATUS_SLAVE: Int = 16391

const val MCI_SEQ_STATUS_MASTER: Int = 16392

const val MCI_SEQ_STATUS_OFFSET: Int = 16393

const val MCI_SEQ_STATUS_DIVTYPE: Int = 16394

const val MCI_SEQ_STATUS_NAME: Int = 16395

const val MCI_SEQ_STATUS_COPYRIGHT: Int = 16396

const val MCI_SEQ_SET_TEMPO: Int = 65536

const val MCI_SEQ_SET_PORT: Int = 131072

const val MCI_SEQ_SET_SLAVE: Int = 262144

const val MCI_SEQ_SET_MASTER: Int = 524288

const val MCI_SEQ_SET_OFFSET: Int = 16777216

const val MCI_ANIM_OPEN_WS: Int = 65536

const val MCI_ANIM_OPEN_PARENT: Int = 131072

const val MCI_ANIM_OPEN_NOSTATIC: Int = 262144

const val MCI_ANIM_PLAY_SPEED: Int = 65536

const val MCI_ANIM_PLAY_REVERSE: Int = 131072

const val MCI_ANIM_PLAY_FAST: Int = 262144

const val MCI_ANIM_PLAY_SLOW: Int = 524288

const val MCI_ANIM_PLAY_SCAN: Int = 1048576

const val MCI_ANIM_STEP_REVERSE: Int = 65536

const val MCI_ANIM_STEP_FRAMES: Int = 131072

const val MCI_ANIM_STATUS_SPEED: Int = 16385

const val MCI_ANIM_STATUS_FORWARD: Int = 16386

const val MCI_ANIM_STATUS_HWND: Int = 16387

const val MCI_ANIM_STATUS_HPAL: Int = 16388

const val MCI_ANIM_STATUS_STRETCH: Int = 16389

const val MCI_ANIM_INFO_TEXT: Int = 65536

const val MCI_ANIM_GETDEVCAPS_CAN_REVERSE: Int = 16385

const val MCI_ANIM_GETDEVCAPS_FAST_RATE: Int = 16386

const val MCI_ANIM_GETDEVCAPS_SLOW_RATE: Int = 16387

const val MCI_ANIM_GETDEVCAPS_NORMAL_RATE: Int = 16388

const val MCI_ANIM_GETDEVCAPS_PALETTES: Int = 16390

const val MCI_ANIM_GETDEVCAPS_CAN_STRETCH: Int = 16391

const val MCI_ANIM_GETDEVCAPS_MAX_WINDOWS: Int = 16392

const val MCI_ANIM_REALIZE_NORM: Int = 65536

const val MCI_ANIM_REALIZE_BKGD: Int = 131072

const val MCI_ANIM_WINDOW_HWND: Int = 65536

const val MCI_ANIM_WINDOW_STATE: Int = 262144

const val MCI_ANIM_WINDOW_TEXT: Int = 524288

const val MCI_ANIM_WINDOW_ENABLE_STRETCH: Int = 1048576

const val MCI_ANIM_WINDOW_DISABLE_STRETCH: Int = 2097152

const val MCI_ANIM_WINDOW_DEFAULT: Int = 0

const val MCI_ANIM_RECT: Int = 65536

const val MCI_ANIM_PUT_SOURCE: Int = 131072

const val MCI_ANIM_PUT_DESTINATION: Int = 262144

const val MCI_ANIM_WHERE_SOURCE: Int = 131072

const val MCI_ANIM_WHERE_DESTINATION: Int = 262144

const val MCI_ANIM_UPDATE_HDC: Int = 131072

const val MCI_OVLY_OPEN_WS: Int = 65536

const val MCI_OVLY_OPEN_PARENT: Int = 131072

const val MCI_OVLY_STATUS_HWND: Int = 16385

const val MCI_OVLY_STATUS_STRETCH: Int = 16386

const val MCI_OVLY_INFO_TEXT: Int = 65536

const val MCI_OVLY_GETDEVCAPS_CAN_STRETCH: Int = 16385

const val MCI_OVLY_GETDEVCAPS_CAN_FREEZE: Int = 16386

const val MCI_OVLY_GETDEVCAPS_MAX_WINDOWS: Int = 16387

const val MCI_OVLY_WINDOW_HWND: Int = 65536

const val MCI_OVLY_WINDOW_STATE: Int = 262144

const val MCI_OVLY_WINDOW_TEXT: Int = 524288

const val MCI_OVLY_WINDOW_ENABLE_STRETCH: Int = 1048576

const val MCI_OVLY_WINDOW_DISABLE_STRETCH: Int = 2097152

const val MCI_OVLY_WINDOW_DEFAULT: Int = 0

const val MCI_OVLY_RECT: Int = 65536

const val MCI_OVLY_PUT_SOURCE: Int = 131072

const val MCI_OVLY_PUT_DESTINATION: Int = 262144

const val MCI_OVLY_PUT_FRAME: Int = 524288

const val MCI_OVLY_PUT_VIDEO: Int = 1048576

const val MCI_OVLY_WHERE_SOURCE: Int = 131072

const val MCI_OVLY_WHERE_DESTINATION: Int = 262144

const val MCI_OVLY_WHERE_FRAME: Int = 524288

const val MCI_OVLY_WHERE_VIDEO: Int = 1048576

fun mciSendCommandA(mciId: UInt, uMsg: UInt, dwParam1: ULong, dwParam2: ULong): UInt = proc(procs, 0, "WINMM.dll", "mciSendCommandA").toCPointer<CFunction<(Int, Int, Long, Long) -> Int>>()!!(mciId.toInt(), uMsg.toInt(), dwParam1.toLong(), dwParam2.toLong()).toUInt()

fun mciSendCommandW(mciId: UInt, uMsg: UInt, dwParam1: ULong, dwParam2: ULong): UInt = proc(procs, 1, "WINMM.dll", "mciSendCommandW").toCPointer<CFunction<(Int, Int, Long, Long) -> Int>>()!!(mciId.toInt(), uMsg.toInt(), dwParam1.toLong(), dwParam2.toLong()).toUInt()

fun mciSendStringA(lpstrCommand: CPointer<*>?, lpstrReturnString: CPointer<*>?, uReturnLength: UInt, hwndCallback: CPointer<*>?): UInt = proc(procs, 2, "WINMM.dll", "mciSendStringA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(lpstrCommand), address(lpstrReturnString), uReturnLength.toInt(), address(hwndCallback)).toUInt()

fun mciSendStringA(lpstrCommand: CValuesRef<*>?, lpstrReturnString: CValuesRef<*>?, uReturnLength: UInt, hwndCallback: CValuesRef<*>?): UInt = memScoped { mciSendStringA(lpstrCommand?.getPointer(this), lpstrReturnString?.getPointer(this), uReturnLength, hwndCallback?.getPointer(this)) }

fun mciSendStringW(lpstrCommand: CPointer<*>?, lpstrReturnString: CPointer<*>?, uReturnLength: UInt, hwndCallback: CPointer<*>?): UInt = proc(procs, 3, "WINMM.dll", "mciSendStringW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(lpstrCommand), address(lpstrReturnString), uReturnLength.toInt(), address(hwndCallback)).toUInt()

fun mciSendStringW(lpstrCommand: CValuesRef<*>?, lpstrReturnString: CValuesRef<*>?, uReturnLength: UInt, hwndCallback: CValuesRef<*>?): UInt = memScoped { mciSendStringW(lpstrCommand?.getPointer(this), lpstrReturnString?.getPointer(this), uReturnLength, hwndCallback?.getPointer(this)) }

fun mciGetDeviceIDA(pszDevice: CPointer<*>?): UInt = proc(procs, 4, "WINMM.dll", "mciGetDeviceIDA").toCPointer<CFunction<(Long) -> Int>>()!!(address(pszDevice)).toUInt()

fun mciGetDeviceIDA(pszDevice: CValuesRef<*>?): UInt = memScoped { mciGetDeviceIDA(pszDevice?.getPointer(this)) }

fun mciGetDeviceIDW(pszDevice: CPointer<*>?): UInt = proc(procs, 5, "WINMM.dll", "mciGetDeviceIDW").toCPointer<CFunction<(Long) -> Int>>()!!(address(pszDevice)).toUInt()

fun mciGetDeviceIDW(pszDevice: CValuesRef<*>?): UInt = memScoped { mciGetDeviceIDW(pszDevice?.getPointer(this)) }

fun mciGetDeviceIDFromElementIDA(dwElementID: UInt, lpstrType: CPointer<*>?): UInt = proc(procs, 6, "WINMM.dll", "mciGetDeviceIDFromElementIDA").toCPointer<CFunction<(Int, Long) -> Int>>()!!(dwElementID.toInt(), address(lpstrType)).toUInt()

fun mciGetDeviceIDFromElementIDA(dwElementID: UInt, lpstrType: CValuesRef<*>?): UInt = memScoped { mciGetDeviceIDFromElementIDA(dwElementID, lpstrType?.getPointer(this)) }

fun mciGetDeviceIDFromElementIDW(dwElementID: UInt, lpstrType: CPointer<*>?): UInt = proc(procs, 7, "WINMM.dll", "mciGetDeviceIDFromElementIDW").toCPointer<CFunction<(Int, Long) -> Int>>()!!(dwElementID.toInt(), address(lpstrType)).toUInt()

fun mciGetDeviceIDFromElementIDW(dwElementID: UInt, lpstrType: CValuesRef<*>?): UInt = memScoped { mciGetDeviceIDFromElementIDW(dwElementID, lpstrType?.getPointer(this)) }

fun mciGetErrorStringA(mcierr: UInt, pszText: CPointer<*>?, cchText: UInt): Int = proc(procs, 8, "WINMM.dll", "mciGetErrorStringA").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(mcierr.toInt(), address(pszText), cchText.toInt())

fun mciGetErrorStringA(mcierr: UInt, pszText: CValuesRef<*>?, cchText: UInt): Int = memScoped { mciGetErrorStringA(mcierr, pszText?.getPointer(this), cchText) }

fun mciGetErrorStringW(mcierr: UInt, pszText: CPointer<*>?, cchText: UInt): Int = proc(procs, 9, "WINMM.dll", "mciGetErrorStringW").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(mcierr.toInt(), address(pszText), cchText.toInt())

fun mciGetErrorStringW(mcierr: UInt, pszText: CValuesRef<*>?, cchText: UInt): Int = memScoped { mciGetErrorStringW(mcierr, pszText?.getPointer(this), cchText) }

fun mciSetYieldProc(mciId: UInt, fpYieldProc: CPointer<*>?, dwYieldData: UInt): Int = proc(procs, 10, "WINMM.dll", "mciSetYieldProc").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(mciId.toInt(), address(fpYieldProc), dwYieldData.toInt())

fun mciSetYieldProc(mciId: UInt, fpYieldProc: CValuesRef<*>?, dwYieldData: UInt): Int = memScoped { mciSetYieldProc(mciId, fpYieldProc?.getPointer(this), dwYieldData) }

fun mciGetCreatorTask(mciId: UInt): COpaquePointer? = proc(procs, 11, "WINMM.dll", "mciGetCreatorTask").toCPointer<CFunction<(Int) -> Long>>()!!(mciId.toInt()).toCPointer<COpaque>()

fun mciGetYieldProc(mciId: UInt, pdwYieldData: CPointer<*>?): COpaquePointer? = proc(procs, 12, "WINMM.dll", "mciGetYieldProc").toCPointer<CFunction<(Int, Long) -> Long>>()!!(mciId.toInt(), address(pdwYieldData)).toCPointer<COpaque>()

fun mciGetYieldProc(mciId: UInt, pdwYieldData: CValuesRef<*>?): COpaquePointer? = memScoped { mciGetYieldProc(mciId, pdwYieldData?.getPointer(this)) }

fun mciGetDriverData(wDeviceID: UInt): ULong = proc(procs, 13, "WINMM.dll", "mciGetDriverData").toCPointer<CFunction<(Int) -> Long>>()!!(wDeviceID.toInt()).toULong()

fun mciLoadCommandResource(hInstance: CPointer<*>?, lpResName: CPointer<*>?, wType: UInt): UInt = proc(procs, 14, "WINMM.dll", "mciLoadCommandResource").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hInstance), address(lpResName), wType.toInt()).toUInt()

fun mciLoadCommandResource(hInstance: CValuesRef<*>?, lpResName: CValuesRef<*>?, wType: UInt): UInt = memScoped { mciLoadCommandResource(hInstance?.getPointer(this), lpResName?.getPointer(this), wType) }

fun mciSetDriverData(wDeviceID: UInt, dwData: ULong): Int = proc(procs, 15, "WINMM.dll", "mciSetDriverData").toCPointer<CFunction<(Int, Long) -> Int>>()!!(wDeviceID.toInt(), dwData.toLong())

fun mciDriverYield(wDeviceID: UInt): UInt = proc(procs, 16, "WINMM.dll", "mciDriverYield").toCPointer<CFunction<(Int) -> Int>>()!!(wDeviceID.toInt()).toUInt()

fun mciDriverNotify(hwndCallback: CPointer<*>?, wDeviceID: UInt, uStatus: UInt): Int = proc(procs, 17, "WINMM.dll", "mciDriverNotify").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hwndCallback), wDeviceID.toInt(), uStatus.toInt())

fun mciDriverNotify(hwndCallback: CValuesRef<*>?, wDeviceID: UInt, uStatus: UInt): Int = memScoped { mciDriverNotify(hwndCallback?.getPointer(this), wDeviceID, uStatus) }

fun mciFreeCommandResource(wTable: UInt): Int = proc(procs, 18, "WINMM.dll", "mciFreeCommandResource").toCPointer<CFunction<(Int) -> Int>>()!!(wTable.toInt())

fun CloseDriver(hDriver: CPointer<*>?, lParam1: Long, lParam2: Long): Long = proc(procs, 19, "WINMM.dll", "CloseDriver").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(hDriver), lParam1, lParam2)

fun CloseDriver(hDriver: CValuesRef<*>?, lParam1: Long, lParam2: Long): Long = memScoped { CloseDriver(hDriver?.getPointer(this), lParam1, lParam2) }

fun OpenDriver(szDriverName: CPointer<*>?, szSectionName: CPointer<*>?, lParam2: Long): COpaquePointer? = proc(procs, 20, "WINMM.dll", "OpenDriver").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(szDriverName), address(szSectionName), lParam2).toCPointer<COpaque>()

fun OpenDriver(szDriverName: CValuesRef<*>?, szSectionName: CValuesRef<*>?, lParam2: Long): COpaquePointer? = memScoped { OpenDriver(szDriverName?.getPointer(this), szSectionName?.getPointer(this), lParam2) }

fun SendDriverMessage(hDriver: CPointer<*>?, message: UInt, lParam1: Long, lParam2: Long): Long = proc(procs, 21, "WINMM.dll", "SendDriverMessage").toCPointer<CFunction<(Long, Int, Long, Long) -> Long>>()!!(address(hDriver), message.toInt(), lParam1, lParam2)

fun SendDriverMessage(hDriver: CValuesRef<*>?, message: UInt, lParam1: Long, lParam2: Long): Long = memScoped { SendDriverMessage(hDriver?.getPointer(this), message, lParam1, lParam2) }

fun DrvGetModuleHandle(hDriver: CPointer<*>?): COpaquePointer? = proc(procs, 22, "WINMM.dll", "DrvGetModuleHandle").toCPointer<CFunction<(Long) -> Long>>()!!(address(hDriver)).toCPointer<COpaque>()

fun DrvGetModuleHandle(hDriver: CValuesRef<*>?): COpaquePointer? = memScoped { DrvGetModuleHandle(hDriver?.getPointer(this)) }

fun GetDriverModuleHandle(hDriver: CPointer<*>?): COpaquePointer? = proc(procs, 23, "WINMM.dll", "GetDriverModuleHandle").toCPointer<CFunction<(Long) -> Long>>()!!(address(hDriver)).toCPointer<COpaque>()

fun GetDriverModuleHandle(hDriver: CValuesRef<*>?): COpaquePointer? = memScoped { GetDriverModuleHandle(hDriver?.getPointer(this)) }

fun DefDriverProc(dwDriverIdentifier: ULong, hdrvr: CPointer<*>?, uMsg: UInt, lParam1: Long, lParam2: Long): Long = proc(procs, 24, "WINMM.dll", "DefDriverProc").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Long>>()!!(dwDriverIdentifier.toLong(), address(hdrvr), uMsg.toInt(), lParam1, lParam2)

fun DefDriverProc(dwDriverIdentifier: ULong, hdrvr: CValuesRef<*>?, uMsg: UInt, lParam1: Long, lParam2: Long): Long = memScoped { DefDriverProc(dwDriverIdentifier, hdrvr?.getPointer(this), uMsg, lParam1, lParam2) }

fun DriverCallback(dwCallback: ULong, dwFlags: UInt, hDevice: CPointer<*>?, dwMsg: UInt, dwUser: ULong, dwParam1: ULong, dwParam2: ULong): Int = proc(procs, 25, "WINMM.dll", "DriverCallback").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(dwCallback.toLong(), dwFlags.toInt(), address(hDevice), dwMsg.toInt(), dwUser.toLong(), dwParam1.toLong(), dwParam2.toLong())

fun DriverCallback(dwCallback: ULong, dwFlags: UInt, hDevice: CValuesRef<*>?, dwMsg: UInt, dwUser: ULong, dwParam1: ULong, dwParam2: ULong): Int = memScoped { DriverCallback(dwCallback, dwFlags, hDevice?.getPointer(this), dwMsg, dwUser, dwParam1, dwParam2) }

fun sndOpenSound(EventName: CPointer<*>?, AppName: CPointer<*>?, Flags: Int, FileHandle: CPointer<*>?): Int = proc(procs, 26, "api-ms-win-mm-misc-l1-1-1.dll", "sndOpenSound").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(EventName), address(AppName), Flags, address(FileHandle))

fun sndOpenSound(EventName: CValuesRef<*>?, AppName: CValuesRef<*>?, Flags: Int, FileHandle: CValuesRef<*>?): Int = memScoped { sndOpenSound(EventName?.getPointer(this), AppName?.getPointer(this), Flags, FileHandle?.getPointer(this)) }

fun mmDrvInstall(hDriver: CPointer<*>?, wszDrvEntry: CPointer<*>?, drvMessage: CPointer<*>?, wFlags: UInt): UInt = proc(procs, 27, "WINMM.dll", "mmDrvInstall").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hDriver), address(wszDrvEntry), address(drvMessage), wFlags.toInt()).toUInt()

fun mmDrvInstall(hDriver: CValuesRef<*>?, wszDrvEntry: CValuesRef<*>?, drvMessage: CValuesRef<*>?, wFlags: UInt): UInt = memScoped { mmDrvInstall(hDriver?.getPointer(this), wszDrvEntry?.getPointer(this), drvMessage?.getPointer(this), wFlags) }

fun mmioStringToFOURCCA(sz: CPointer<*>?, uFlags: UInt): UInt = proc(procs, 28, "WINMM.dll", "mmioStringToFOURCCA").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(sz), uFlags.toInt()).toUInt()

fun mmioStringToFOURCCA(sz: CValuesRef<*>?, uFlags: UInt): UInt = memScoped { mmioStringToFOURCCA(sz?.getPointer(this), uFlags) }

fun mmioStringToFOURCCW(sz: CPointer<*>?, uFlags: UInt): UInt = proc(procs, 29, "WINMM.dll", "mmioStringToFOURCCW").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(sz), uFlags.toInt()).toUInt()

fun mmioStringToFOURCCW(sz: CValuesRef<*>?, uFlags: UInt): UInt = memScoped { mmioStringToFOURCCW(sz?.getPointer(this), uFlags) }

fun mmioInstallIOProcA(fccIOProc: UInt, pIOProc: CPointer<*>?, dwFlags: UInt): COpaquePointer? = proc(procs, 30, "WINMM.dll", "mmioInstallIOProcA").toCPointer<CFunction<(Int, Long, Int) -> Long>>()!!(fccIOProc.toInt(), address(pIOProc), dwFlags.toInt()).toCPointer<COpaque>()

fun mmioInstallIOProcA(fccIOProc: UInt, pIOProc: CValuesRef<*>?, dwFlags: UInt): COpaquePointer? = memScoped { mmioInstallIOProcA(fccIOProc, pIOProc?.getPointer(this), dwFlags) }

fun mmioInstallIOProcW(fccIOProc: UInt, pIOProc: CPointer<*>?, dwFlags: UInt): COpaquePointer? = proc(procs, 31, "WINMM.dll", "mmioInstallIOProcW").toCPointer<CFunction<(Int, Long, Int) -> Long>>()!!(fccIOProc.toInt(), address(pIOProc), dwFlags.toInt()).toCPointer<COpaque>()

fun mmioInstallIOProcW(fccIOProc: UInt, pIOProc: CValuesRef<*>?, dwFlags: UInt): COpaquePointer? = memScoped { mmioInstallIOProcW(fccIOProc, pIOProc?.getPointer(this), dwFlags) }

fun mmioOpenA(pszFileName: CPointer<*>?, pmmioinfo: CPointer<*>?, fdwOpen: UInt): COpaquePointer? = proc(procs, 32, "WINMM.dll", "mmioOpenA").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(pszFileName), address(pmmioinfo), fdwOpen.toInt()).toCPointer<COpaque>()

fun mmioOpenA(pszFileName: CValuesRef<*>?, pmmioinfo: CValuesRef<*>?, fdwOpen: UInt): COpaquePointer? = memScoped { mmioOpenA(pszFileName?.getPointer(this), pmmioinfo?.getPointer(this), fdwOpen) }

fun mmioOpenW(pszFileName: CPointer<*>?, pmmioinfo: CPointer<*>?, fdwOpen: UInt): COpaquePointer? = proc(procs, 33, "WINMM.dll", "mmioOpenW").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(pszFileName), address(pmmioinfo), fdwOpen.toInt()).toCPointer<COpaque>()

fun mmioOpenW(pszFileName: CValuesRef<*>?, pmmioinfo: CValuesRef<*>?, fdwOpen: UInt): COpaquePointer? = memScoped { mmioOpenW(pszFileName?.getPointer(this), pmmioinfo?.getPointer(this), fdwOpen) }

fun mmioRenameA(pszFileName: CPointer<*>?, pszNewFileName: CPointer<*>?, pmmioinfo: CPointer<*>?, fdwRename: UInt): UInt = proc(procs, 34, "WINMM.dll", "mmioRenameA").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(pszFileName), address(pszNewFileName), address(pmmioinfo), fdwRename.toInt()).toUInt()

fun mmioRenameA(pszFileName: CValuesRef<*>?, pszNewFileName: CValuesRef<*>?, pmmioinfo: CValuesRef<*>?, fdwRename: UInt): UInt = memScoped { mmioRenameA(pszFileName?.getPointer(this), pszNewFileName?.getPointer(this), pmmioinfo?.getPointer(this), fdwRename) }

fun mmioRenameW(pszFileName: CPointer<*>?, pszNewFileName: CPointer<*>?, pmmioinfo: CPointer<*>?, fdwRename: UInt): UInt = proc(procs, 35, "WINMM.dll", "mmioRenameW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(pszFileName), address(pszNewFileName), address(pmmioinfo), fdwRename.toInt()).toUInt()

fun mmioRenameW(pszFileName: CValuesRef<*>?, pszNewFileName: CValuesRef<*>?, pmmioinfo: CValuesRef<*>?, fdwRename: UInt): UInt = memScoped { mmioRenameW(pszFileName?.getPointer(this), pszNewFileName?.getPointer(this), pmmioinfo?.getPointer(this), fdwRename) }

fun mmioClose(hmmio: CPointer<*>?, fuClose: UInt): UInt = proc(procs, 36, "WINMM.dll", "mmioClose").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hmmio), fuClose.toInt()).toUInt()

fun mmioClose(hmmio: CValuesRef<*>?, fuClose: UInt): UInt = memScoped { mmioClose(hmmio?.getPointer(this), fuClose) }

fun mmioRead(hmmio: CPointer<*>?, pch: CPointer<*>?, cch: Int): Int = proc(procs, 37, "WINMM.dll", "mmioRead").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hmmio), address(pch), cch)

fun mmioRead(hmmio: CValuesRef<*>?, pch: CValuesRef<*>?, cch: Int): Int = memScoped { mmioRead(hmmio?.getPointer(this), pch?.getPointer(this), cch) }

fun mmioWrite(hmmio: CPointer<*>?, pch: CPointer<*>?, cch: Int): Int = proc(procs, 38, "WINMM.dll", "mmioWrite").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hmmio), address(pch), cch)

fun mmioWrite(hmmio: CValuesRef<*>?, pch: CValuesRef<*>?, cch: Int): Int = memScoped { mmioWrite(hmmio?.getPointer(this), pch?.getPointer(this), cch) }

fun mmioSeek(hmmio: CPointer<*>?, lOffset: Int, iOrigin: Int): Int = proc(procs, 39, "WINMM.dll", "mmioSeek").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hmmio), lOffset, iOrigin)

fun mmioSeek(hmmio: CValuesRef<*>?, lOffset: Int, iOrigin: Int): Int = memScoped { mmioSeek(hmmio?.getPointer(this), lOffset, iOrigin) }

fun mmioGetInfo(hmmio: CPointer<*>?, pmmioinfo: CPointer<*>?, fuInfo: UInt): UInt = proc(procs, 40, "WINMM.dll", "mmioGetInfo").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hmmio), address(pmmioinfo), fuInfo.toInt()).toUInt()

fun mmioGetInfo(hmmio: CValuesRef<*>?, pmmioinfo: CValuesRef<*>?, fuInfo: UInt): UInt = memScoped { mmioGetInfo(hmmio?.getPointer(this), pmmioinfo?.getPointer(this), fuInfo) }

fun mmioSetInfo(hmmio: CPointer<*>?, pmmioinfo: CPointer<*>?, fuInfo: UInt): UInt = proc(procs, 41, "WINMM.dll", "mmioSetInfo").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hmmio), address(pmmioinfo), fuInfo.toInt()).toUInt()

fun mmioSetInfo(hmmio: CValuesRef<*>?, pmmioinfo: CValuesRef<*>?, fuInfo: UInt): UInt = memScoped { mmioSetInfo(hmmio?.getPointer(this), pmmioinfo?.getPointer(this), fuInfo) }

fun mmioSetBuffer(hmmio: CPointer<*>?, pchBuffer: CPointer<*>?, cchBuffer: Int, fuBuffer: UInt): UInt = proc(procs, 42, "WINMM.dll", "mmioSetBuffer").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(hmmio), address(pchBuffer), cchBuffer, fuBuffer.toInt()).toUInt()

fun mmioSetBuffer(hmmio: CValuesRef<*>?, pchBuffer: CValuesRef<*>?, cchBuffer: Int, fuBuffer: UInt): UInt = memScoped { mmioSetBuffer(hmmio?.getPointer(this), pchBuffer?.getPointer(this), cchBuffer, fuBuffer) }

fun mmioFlush(hmmio: CPointer<*>?, fuFlush: UInt): UInt = proc(procs, 43, "WINMM.dll", "mmioFlush").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hmmio), fuFlush.toInt()).toUInt()

fun mmioFlush(hmmio: CValuesRef<*>?, fuFlush: UInt): UInt = memScoped { mmioFlush(hmmio?.getPointer(this), fuFlush) }

fun mmioAdvance(hmmio: CPointer<*>?, pmmioinfo: CPointer<*>?, fuAdvance: UInt): UInt = proc(procs, 44, "WINMM.dll", "mmioAdvance").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hmmio), address(pmmioinfo), fuAdvance.toInt()).toUInt()

fun mmioAdvance(hmmio: CValuesRef<*>?, pmmioinfo: CValuesRef<*>?, fuAdvance: UInt): UInt = memScoped { mmioAdvance(hmmio?.getPointer(this), pmmioinfo?.getPointer(this), fuAdvance) }

fun mmioSendMessage(hmmio: CPointer<*>?, uMsg: UInt, lParam1: Long, lParam2: Long): Long = proc(procs, 45, "WINMM.dll", "mmioSendMessage").toCPointer<CFunction<(Long, Int, Long, Long) -> Long>>()!!(address(hmmio), uMsg.toInt(), lParam1, lParam2)

fun mmioSendMessage(hmmio: CValuesRef<*>?, uMsg: UInt, lParam1: Long, lParam2: Long): Long = memScoped { mmioSendMessage(hmmio?.getPointer(this), uMsg, lParam1, lParam2) }

fun mmioDescend(hmmio: CPointer<*>?, pmmcki: CPointer<*>?, pmmckiParent: CPointer<*>?, fuDescend: UInt): UInt = proc(procs, 46, "WINMM.dll", "mmioDescend").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hmmio), address(pmmcki), address(pmmckiParent), fuDescend.toInt()).toUInt()

fun mmioDescend(hmmio: CValuesRef<*>?, pmmcki: CValuesRef<*>?, pmmckiParent: CValuesRef<*>?, fuDescend: UInt): UInt = memScoped { mmioDescend(hmmio?.getPointer(this), pmmcki?.getPointer(this), pmmckiParent?.getPointer(this), fuDescend) }

fun mmioAscend(hmmio: CPointer<*>?, pmmcki: CPointer<*>?, fuAscend: UInt): UInt = proc(procs, 47, "WINMM.dll", "mmioAscend").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hmmio), address(pmmcki), fuAscend.toInt()).toUInt()

fun mmioAscend(hmmio: CValuesRef<*>?, pmmcki: CValuesRef<*>?, fuAscend: UInt): UInt = memScoped { mmioAscend(hmmio?.getPointer(this), pmmcki?.getPointer(this), fuAscend) }

fun mmioCreateChunk(hmmio: CPointer<*>?, pmmcki: CPointer<*>?, fuCreate: UInt): UInt = proc(procs, 48, "WINMM.dll", "mmioCreateChunk").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hmmio), address(pmmcki), fuCreate.toInt()).toUInt()

fun mmioCreateChunk(hmmio: CValuesRef<*>?, pmmcki: CValuesRef<*>?, fuCreate: UInt): UInt = memScoped { mmioCreateChunk(hmmio?.getPointer(this), pmmcki?.getPointer(this), fuCreate) }

fun joyGetPosEx(uJoyID: UInt, pji: CPointer<*>?): UInt = proc(procs, 49, "WINMM.dll", "joyGetPosEx").toCPointer<CFunction<(Int, Long) -> Int>>()!!(uJoyID.toInt(), address(pji)).toUInt()

fun joyGetPosEx(uJoyID: UInt, pji: CValuesRef<*>?): UInt = memScoped { joyGetPosEx(uJoyID, pji?.getPointer(this)) }

fun joyGetNumDevs(): UInt = proc(procs, 50, "WINMM.dll", "joyGetNumDevs").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun joyGetDevCapsA(uJoyID: ULong, pjc: CPointer<*>?, cbjc: UInt): UInt = proc(procs, 51, "WINMM.dll", "joyGetDevCapsA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(uJoyID.toLong(), address(pjc), cbjc.toInt()).toUInt()

fun joyGetDevCapsA(uJoyID: ULong, pjc: CValuesRef<*>?, cbjc: UInt): UInt = memScoped { joyGetDevCapsA(uJoyID, pjc?.getPointer(this), cbjc) }

fun joyGetDevCapsW(uJoyID: ULong, pjc: CPointer<*>?, cbjc: UInt): UInt = proc(procs, 52, "WINMM.dll", "joyGetDevCapsW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(uJoyID.toLong(), address(pjc), cbjc.toInt()).toUInt()

fun joyGetDevCapsW(uJoyID: ULong, pjc: CValuesRef<*>?, cbjc: UInt): UInt = memScoped { joyGetDevCapsW(uJoyID, pjc?.getPointer(this), cbjc) }

fun joyGetPos(uJoyID: UInt, pji: CPointer<*>?): UInt = proc(procs, 53, "WINMM.dll", "joyGetPos").toCPointer<CFunction<(Int, Long) -> Int>>()!!(uJoyID.toInt(), address(pji)).toUInt()

fun joyGetPos(uJoyID: UInt, pji: CValuesRef<*>?): UInt = memScoped { joyGetPos(uJoyID, pji?.getPointer(this)) }

fun joyGetThreshold(uJoyID: UInt, puThreshold: CPointer<*>?): UInt = proc(procs, 54, "WINMM.dll", "joyGetThreshold").toCPointer<CFunction<(Int, Long) -> Int>>()!!(uJoyID.toInt(), address(puThreshold)).toUInt()

fun joyGetThreshold(uJoyID: UInt, puThreshold: CValuesRef<*>?): UInt = memScoped { joyGetThreshold(uJoyID, puThreshold?.getPointer(this)) }

fun joyReleaseCapture(uJoyID: UInt): UInt = proc(procs, 55, "WINMM.dll", "joyReleaseCapture").toCPointer<CFunction<(Int) -> Int>>()!!(uJoyID.toInt()).toUInt()

fun joySetCapture(hwnd: CPointer<*>?, uJoyID: UInt, uPeriod: UInt, fChanged: Int): UInt = proc(procs, 56, "WINMM.dll", "joySetCapture").toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(hwnd), uJoyID.toInt(), uPeriod.toInt(), fChanged).toUInt()

fun joySetCapture(hwnd: CValuesRef<*>?, uJoyID: UInt, uPeriod: UInt, fChanged: Int): UInt = memScoped { joySetCapture(hwnd?.getPointer(this), uJoyID, uPeriod, fChanged) }

fun joySetThreshold(uJoyID: UInt, uThreshold: UInt): UInt = proc(procs, 57, "WINMM.dll", "joySetThreshold").toCPointer<CFunction<(Int, Int) -> Int>>()!!(uJoyID.toInt(), uThreshold.toInt()).toUInt()

fun VideoForWindowsVersion(): UInt = proc(procs, 58, "MSVFW32.dll", "VideoForWindowsVersion").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun ICInfo(fccType: UInt, fccHandler: UInt, lpicinfo: CPointer<*>?): Int = proc(procs, 59, "MSVFW32.dll", "ICInfo").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(fccType.toInt(), fccHandler.toInt(), address(lpicinfo))

fun ICInfo(fccType: UInt, fccHandler: UInt, lpicinfo: CValuesRef<*>?): Int = memScoped { ICInfo(fccType, fccHandler, lpicinfo?.getPointer(this)) }

fun ICInstall(fccType: UInt, fccHandler: UInt, lParam: Long, szDesc: CPointer<*>?, wFlags: UInt): Int = proc(procs, 60, "MSVFW32.dll", "ICInstall").toCPointer<CFunction<(Int, Int, Long, Long, Int) -> Int>>()!!(fccType.toInt(), fccHandler.toInt(), lParam, address(szDesc), wFlags.toInt())

fun ICInstall(fccType: UInt, fccHandler: UInt, lParam: Long, szDesc: CValuesRef<*>?, wFlags: UInt): Int = memScoped { ICInstall(fccType, fccHandler, lParam, szDesc?.getPointer(this), wFlags) }

fun ICRemove(fccType: UInt, fccHandler: UInt, wFlags: UInt): Int = proc(procs, 61, "MSVFW32.dll", "ICRemove").toCPointer<CFunction<(Int, Int, Int) -> Int>>()!!(fccType.toInt(), fccHandler.toInt(), wFlags.toInt())

fun ICGetInfo(hic: CPointer<*>?, picinfo: CPointer<*>?, cb: UInt): Long = proc(procs, 62, "MSVFW32.dll", "ICGetInfo").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(hic), address(picinfo), cb.toInt())

fun ICGetInfo(hic: CValuesRef<*>?, picinfo: CValuesRef<*>?, cb: UInt): Long = memScoped { ICGetInfo(hic?.getPointer(this), picinfo?.getPointer(this), cb) }

fun ICOpen(fccType: UInt, fccHandler: UInt, wMode: UInt): COpaquePointer? = proc(procs, 63, "MSVFW32.dll", "ICOpen").toCPointer<CFunction<(Int, Int, Int) -> Long>>()!!(fccType.toInt(), fccHandler.toInt(), wMode.toInt()).toCPointer<COpaque>()

fun ICOpenFunction(fccType: UInt, fccHandler: UInt, wMode: UInt, lpfnHandler: CPointer<*>?): COpaquePointer? = proc(procs, 64, "MSVFW32.dll", "ICOpenFunction").toCPointer<CFunction<(Int, Int, Int, Long) -> Long>>()!!(fccType.toInt(), fccHandler.toInt(), wMode.toInt(), address(lpfnHandler)).toCPointer<COpaque>()

fun ICOpenFunction(fccType: UInt, fccHandler: UInt, wMode: UInt, lpfnHandler: CValuesRef<*>?): COpaquePointer? = memScoped { ICOpenFunction(fccType, fccHandler, wMode, lpfnHandler?.getPointer(this)) }

fun ICClose(hic: CPointer<*>?): Long = proc(procs, 65, "MSVFW32.dll", "ICClose").toCPointer<CFunction<(Long) -> Long>>()!!(address(hic))

fun ICClose(hic: CValuesRef<*>?): Long = memScoped { ICClose(hic?.getPointer(this)) }

fun ICSendMessage(hic: CPointer<*>?, msg: UInt, dw1: ULong, dw2: ULong): Long = proc(procs, 66, "MSVFW32.dll", "ICSendMessage").toCPointer<CFunction<(Long, Int, Long, Long) -> Long>>()!!(address(hic), msg.toInt(), dw1.toLong(), dw2.toLong())

fun ICSendMessage(hic: CValuesRef<*>?, msg: UInt, dw1: ULong, dw2: ULong): Long = memScoped { ICSendMessage(hic?.getPointer(this), msg, dw1, dw2) }

fun ICCompress(hic: CPointer<*>?, dwFlags: UInt, lpbiOutput: CPointer<*>?, lpData: CPointer<*>?, lpbiInput: CPointer<*>?, lpBits: CPointer<*>?, lpckid: CPointer<*>?, lpdwFlags: CPointer<*>?, lFrameNum: Int, dwFrameSize: UInt, dwQuality: UInt, lpbiPrev: CPointer<*>?, lpPrev: CPointer<*>?): UInt = proc(procs, 67, "MSVFW32.dll", "ICCompress").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long, Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(hic), dwFlags.toInt(), address(lpbiOutput), address(lpData), address(lpbiInput), address(lpBits), address(lpckid), address(lpdwFlags), lFrameNum, dwFrameSize.toInt(), dwQuality.toInt(), address(lpbiPrev), address(lpPrev)).toUInt()

fun ICCompress(hic: CValuesRef<*>?, dwFlags: UInt, lpbiOutput: CValuesRef<*>?, lpData: CValuesRef<*>?, lpbiInput: CValuesRef<*>?, lpBits: CValuesRef<*>?, lpckid: CValuesRef<*>?, lpdwFlags: CValuesRef<*>?, lFrameNum: Int, dwFrameSize: UInt, dwQuality: UInt, lpbiPrev: CValuesRef<*>?, lpPrev: CValuesRef<*>?): UInt = memScoped { ICCompress(hic?.getPointer(this), dwFlags, lpbiOutput?.getPointer(this), lpData?.getPointer(this), lpbiInput?.getPointer(this), lpBits?.getPointer(this), lpckid?.getPointer(this), lpdwFlags?.getPointer(this), lFrameNum, dwFrameSize, dwQuality, lpbiPrev?.getPointer(this), lpPrev?.getPointer(this)) }

fun ICDecompress(hic: CPointer<*>?, dwFlags: UInt, lpbiFormat: CPointer<*>?, lpData: CPointer<*>?, lpbi: CPointer<*>?, lpBits: CPointer<*>?): UInt = proc(procs, 68, "MSVFW32.dll", "ICDecompress").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(hic), dwFlags.toInt(), address(lpbiFormat), address(lpData), address(lpbi), address(lpBits)).toUInt()

fun ICDecompress(hic: CValuesRef<*>?, dwFlags: UInt, lpbiFormat: CValuesRef<*>?, lpData: CValuesRef<*>?, lpbi: CValuesRef<*>?, lpBits: CValuesRef<*>?): UInt = memScoped { ICDecompress(hic?.getPointer(this), dwFlags, lpbiFormat?.getPointer(this), lpData?.getPointer(this), lpbi?.getPointer(this), lpBits?.getPointer(this)) }

fun ICDrawBegin(hic: CPointer<*>?, dwFlags: UInt, hpal: CPointer<*>?, hwnd: CPointer<*>?, hdc: CPointer<*>?, xDst: Int, yDst: Int, dxDst: Int, dyDst: Int, lpbi: CPointer<*>?, xSrc: Int, ySrc: Int, dxSrc: Int, dySrc: Int, dwRate: UInt, dwScale: UInt): UInt = proc(procs, 69, "MSVFW32.dll", "ICDrawBegin").toCPointer<CFunction<(Long, Int, Long, Long, Long, Int, Int, Int, Int, Long, Int, Int, Int, Int, Int, Int) -> Int>>()!!(address(hic), dwFlags.toInt(), address(hpal), address(hwnd), address(hdc), xDst, yDst, dxDst, dyDst, address(lpbi), xSrc, ySrc, dxSrc, dySrc, dwRate.toInt(), dwScale.toInt()).toUInt()

fun ICDrawBegin(hic: CValuesRef<*>?, dwFlags: UInt, hpal: CValuesRef<*>?, hwnd: CValuesRef<*>?, hdc: CValuesRef<*>?, xDst: Int, yDst: Int, dxDst: Int, dyDst: Int, lpbi: CValuesRef<*>?, xSrc: Int, ySrc: Int, dxSrc: Int, dySrc: Int, dwRate: UInt, dwScale: UInt): UInt = memScoped { ICDrawBegin(hic?.getPointer(this), dwFlags, hpal?.getPointer(this), hwnd?.getPointer(this), hdc?.getPointer(this), xDst, yDst, dxDst, dyDst, lpbi?.getPointer(this), xSrc, ySrc, dxSrc, dySrc, dwRate, dwScale) }

fun ICDraw(hic: CPointer<*>?, dwFlags: UInt, lpFormat: CPointer<*>?, lpData: CPointer<*>?, cbData: UInt, lTime: Int): UInt = proc(procs, 70, "MSVFW32.dll", "ICDraw").toCPointer<CFunction<(Long, Int, Long, Long, Int, Int) -> Int>>()!!(address(hic), dwFlags.toInt(), address(lpFormat), address(lpData), cbData.toInt(), lTime).toUInt()

fun ICDraw(hic: CValuesRef<*>?, dwFlags: UInt, lpFormat: CValuesRef<*>?, lpData: CValuesRef<*>?, cbData: UInt, lTime: Int): UInt = memScoped { ICDraw(hic?.getPointer(this), dwFlags, lpFormat?.getPointer(this), lpData?.getPointer(this), cbData, lTime) }

fun ICLocate(fccType: UInt, fccHandler: UInt, lpbiIn: CPointer<*>?, lpbiOut: CPointer<*>?, wFlags: UShort): COpaquePointer? = proc(procs, 71, "MSVFW32.dll", "ICLocate").toCPointer<CFunction<(Int, Int, Long, Long, Int) -> Long>>()!!(fccType.toInt(), fccHandler.toInt(), address(lpbiIn), address(lpbiOut), wFlags.toInt()).toCPointer<COpaque>()

fun ICLocate(fccType: UInt, fccHandler: UInt, lpbiIn: CValuesRef<*>?, lpbiOut: CValuesRef<*>?, wFlags: UShort): COpaquePointer? = memScoped { ICLocate(fccType, fccHandler, lpbiIn?.getPointer(this), lpbiOut?.getPointer(this), wFlags) }

fun ICGetDisplayFormat(hic: CPointer<*>?, lpbiIn: CPointer<*>?, lpbiOut: CPointer<*>?, BitDepth: Int, dx: Int, dy: Int): COpaquePointer? = proc(procs, 72, "MSVFW32.dll", "ICGetDisplayFormat").toCPointer<CFunction<(Long, Long, Long, Int, Int, Int) -> Long>>()!!(address(hic), address(lpbiIn), address(lpbiOut), BitDepth, dx, dy).toCPointer<COpaque>()

fun ICGetDisplayFormat(hic: CValuesRef<*>?, lpbiIn: CValuesRef<*>?, lpbiOut: CValuesRef<*>?, BitDepth: Int, dx: Int, dy: Int): COpaquePointer? = memScoped { ICGetDisplayFormat(hic?.getPointer(this), lpbiIn?.getPointer(this), lpbiOut?.getPointer(this), BitDepth, dx, dy) }

fun ICImageCompress(hic: CPointer<*>?, uiFlags: UInt, lpbiIn: CPointer<*>?, lpBits: CPointer<*>?, lpbiOut: CPointer<*>?, lQuality: Int, plSize: CPointer<*>?): COpaquePointer? = proc(procs, 73, "MSVFW32.dll", "ICImageCompress").toCPointer<CFunction<(Long, Int, Long, Long, Long, Int, Long) -> Long>>()!!(address(hic), uiFlags.toInt(), address(lpbiIn), address(lpBits), address(lpbiOut), lQuality, address(plSize)).toCPointer<COpaque>()

fun ICImageCompress(hic: CValuesRef<*>?, uiFlags: UInt, lpbiIn: CValuesRef<*>?, lpBits: CValuesRef<*>?, lpbiOut: CValuesRef<*>?, lQuality: Int, plSize: CValuesRef<*>?): COpaquePointer? = memScoped { ICImageCompress(hic?.getPointer(this), uiFlags, lpbiIn?.getPointer(this), lpBits?.getPointer(this), lpbiOut?.getPointer(this), lQuality, plSize?.getPointer(this)) }

fun ICImageDecompress(hic: CPointer<*>?, uiFlags: UInt, lpbiIn: CPointer<*>?, lpBits: CPointer<*>?, lpbiOut: CPointer<*>?): COpaquePointer? = proc(procs, 74, "MSVFW32.dll", "ICImageDecompress").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Long>>()!!(address(hic), uiFlags.toInt(), address(lpbiIn), address(lpBits), address(lpbiOut)).toCPointer<COpaque>()

fun ICImageDecompress(hic: CValuesRef<*>?, uiFlags: UInt, lpbiIn: CValuesRef<*>?, lpBits: CValuesRef<*>?, lpbiOut: CValuesRef<*>?): COpaquePointer? = memScoped { ICImageDecompress(hic?.getPointer(this), uiFlags, lpbiIn?.getPointer(this), lpBits?.getPointer(this), lpbiOut?.getPointer(this)) }

fun ICCompressorChoose(hwnd: CPointer<*>?, uiFlags: UInt, pvIn: CPointer<*>?, lpData: CPointer<*>?, pc: CPointer<*>?, lpszTitle: CPointer<*>?): Int = proc(procs, 75, "MSVFW32.dll", "ICCompressorChoose").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(hwnd), uiFlags.toInt(), address(pvIn), address(lpData), address(pc), address(lpszTitle))

fun ICCompressorChoose(hwnd: CValuesRef<*>?, uiFlags: UInt, pvIn: CValuesRef<*>?, lpData: CValuesRef<*>?, pc: CValuesRef<*>?, lpszTitle: CValuesRef<*>?): Int = memScoped { ICCompressorChoose(hwnd?.getPointer(this), uiFlags, pvIn?.getPointer(this), lpData?.getPointer(this), pc?.getPointer(this), lpszTitle?.getPointer(this)) }

fun ICSeqCompressFrameStart(pc: CPointer<*>?, lpbiIn: CPointer<*>?): Int = proc(procs, 76, "MSVFW32.dll", "ICSeqCompressFrameStart").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pc), address(lpbiIn))

fun ICSeqCompressFrameStart(pc: CValuesRef<*>?, lpbiIn: CValuesRef<*>?): Int = memScoped { ICSeqCompressFrameStart(pc?.getPointer(this), lpbiIn?.getPointer(this)) }

fun ICSeqCompressFrameEnd(pc: CPointer<*>?): Unit = proc(procs, 77, "MSVFW32.dll", "ICSeqCompressFrameEnd").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pc))

fun ICSeqCompressFrameEnd(pc: CValuesRef<*>?): Unit = memScoped { ICSeqCompressFrameEnd(pc?.getPointer(this)) }

fun ICSeqCompressFrame(pc: CPointer<*>?, uiFlags: UInt, lpBits: CPointer<*>?, pfKey: CPointer<*>?, plSize: CPointer<*>?): COpaquePointer? = proc(procs, 78, "MSVFW32.dll", "ICSeqCompressFrame").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Long>>()!!(address(pc), uiFlags.toInt(), address(lpBits), address(pfKey), address(plSize)).toCPointer<COpaque>()

fun ICSeqCompressFrame(pc: CValuesRef<*>?, uiFlags: UInt, lpBits: CValuesRef<*>?, pfKey: CValuesRef<*>?, plSize: CValuesRef<*>?): COpaquePointer? = memScoped { ICSeqCompressFrame(pc?.getPointer(this), uiFlags, lpBits?.getPointer(this), pfKey?.getPointer(this), plSize?.getPointer(this)) }

fun ICCompressorFree(pc: CPointer<*>?): Unit = proc(procs, 79, "MSVFW32.dll", "ICCompressorFree").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pc))

fun ICCompressorFree(pc: CValuesRef<*>?): Unit = memScoped { ICCompressorFree(pc?.getPointer(this)) }

fun DrawDibOpen(): Long = proc(procs, 80, "MSVFW32.dll", "DrawDibOpen").toCPointer<CFunction<() -> Long>>()!!()

fun DrawDibClose(hdd: Long): Int = proc(procs, 81, "MSVFW32.dll", "DrawDibClose").toCPointer<CFunction<(Long) -> Int>>()!!(hdd)

fun DrawDibGetBuffer(hdd: Long, lpbi: CPointer<*>?, dwSize: UInt, dwFlags: UInt): COpaquePointer? = proc(procs, 82, "MSVFW32.dll", "DrawDibGetBuffer").toCPointer<CFunction<(Long, Long, Int, Int) -> Long>>()!!(hdd, address(lpbi), dwSize.toInt(), dwFlags.toInt()).toCPointer<COpaque>()

fun DrawDibGetBuffer(hdd: Long, lpbi: CValuesRef<*>?, dwSize: UInt, dwFlags: UInt): COpaquePointer? = memScoped { DrawDibGetBuffer(hdd, lpbi?.getPointer(this), dwSize, dwFlags) }

fun DrawDibGetPalette(hdd: Long): COpaquePointer? = proc(procs, 83, "MSVFW32.dll", "DrawDibGetPalette").toCPointer<CFunction<(Long) -> Long>>()!!(hdd).toCPointer<COpaque>()

fun DrawDibSetPalette(hdd: Long, hpal: CPointer<*>?): Int = proc(procs, 84, "MSVFW32.dll", "DrawDibSetPalette").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hdd, address(hpal))

fun DrawDibSetPalette(hdd: Long, hpal: CValuesRef<*>?): Int = memScoped { DrawDibSetPalette(hdd, hpal?.getPointer(this)) }

fun DrawDibChangePalette(hdd: Long, iStart: Int, iLen: Int, lppe: CPointer<*>?): Int = proc(procs, 85, "MSVFW32.dll", "DrawDibChangePalette").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(hdd, iStart, iLen, address(lppe))

fun DrawDibChangePalette(hdd: Long, iStart: Int, iLen: Int, lppe: CValuesRef<*>?): Int = memScoped { DrawDibChangePalette(hdd, iStart, iLen, lppe?.getPointer(this)) }

fun DrawDibRealize(hdd: Long, hdc: CPointer<*>?, fBackground: Int): UInt = proc(procs, 86, "MSVFW32.dll", "DrawDibRealize").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(hdd, address(hdc), fBackground).toUInt()

fun DrawDibRealize(hdd: Long, hdc: CValuesRef<*>?, fBackground: Int): UInt = memScoped { DrawDibRealize(hdd, hdc?.getPointer(this), fBackground) }

fun DrawDibStart(hdd: Long, rate: UInt): Int = proc(procs, 87, "MSVFW32.dll", "DrawDibStart").toCPointer<CFunction<(Long, Int) -> Int>>()!!(hdd, rate.toInt())

fun DrawDibStop(hdd: Long): Int = proc(procs, 88, "MSVFW32.dll", "DrawDibStop").toCPointer<CFunction<(Long) -> Int>>()!!(hdd)

fun DrawDibBegin(hdd: Long, hdc: CPointer<*>?, dxDst: Int, dyDst: Int, lpbi: CPointer<*>?, dxSrc: Int, dySrc: Int, wFlags: UInt): Int = proc(procs, 89, "MSVFW32.dll", "DrawDibBegin").toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Int, Int) -> Int>>()!!(hdd, address(hdc), dxDst, dyDst, address(lpbi), dxSrc, dySrc, wFlags.toInt())

fun DrawDibBegin(hdd: Long, hdc: CValuesRef<*>?, dxDst: Int, dyDst: Int, lpbi: CValuesRef<*>?, dxSrc: Int, dySrc: Int, wFlags: UInt): Int = memScoped { DrawDibBegin(hdd, hdc?.getPointer(this), dxDst, dyDst, lpbi?.getPointer(this), dxSrc, dySrc, wFlags) }

fun DrawDibDraw(hdd: Long, hdc: CPointer<*>?, xDst: Int, yDst: Int, dxDst: Int, dyDst: Int, lpbi: CPointer<*>?, lpBits: CPointer<*>?, xSrc: Int, ySrc: Int, dxSrc: Int, dySrc: Int, wFlags: UInt): Int = proc(procs, 90, "MSVFW32.dll", "DrawDibDraw").toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Long, Long, Int, Int, Int, Int, Int) -> Int>>()!!(hdd, address(hdc), xDst, yDst, dxDst, dyDst, address(lpbi), address(lpBits), xSrc, ySrc, dxSrc, dySrc, wFlags.toInt())

fun DrawDibDraw(hdd: Long, hdc: CValuesRef<*>?, xDst: Int, yDst: Int, dxDst: Int, dyDst: Int, lpbi: CValuesRef<*>?, lpBits: CValuesRef<*>?, xSrc: Int, ySrc: Int, dxSrc: Int, dySrc: Int, wFlags: UInt): Int = memScoped { DrawDibDraw(hdd, hdc?.getPointer(this), xDst, yDst, dxDst, dyDst, lpbi?.getPointer(this), lpBits?.getPointer(this), xSrc, ySrc, dxSrc, dySrc, wFlags) }

fun DrawDibEnd(hdd: Long): Int = proc(procs, 91, "MSVFW32.dll", "DrawDibEnd").toCPointer<CFunction<(Long) -> Int>>()!!(hdd)

fun DrawDibTime(hdd: Long, lpddtime: CPointer<*>?): Int = proc(procs, 92, "MSVFW32.dll", "DrawDibTime").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hdd, address(lpddtime))

fun DrawDibTime(hdd: Long, lpddtime: CValuesRef<*>?): Int = memScoped { DrawDibTime(hdd, lpddtime?.getPointer(this)) }

fun DrawDibProfileDisplay(lpbi: CPointer<*>?): Long = proc(procs, 93, "MSVFW32.dll", "DrawDibProfileDisplay").toCPointer<CFunction<(Long) -> Long>>()!!(address(lpbi))

fun DrawDibProfileDisplay(lpbi: CValuesRef<*>?): Long = memScoped { DrawDibProfileDisplay(lpbi?.getPointer(this)) }

fun AVIFileInit(): Unit = proc(procs, 94, "AVIFIL32.dll", "AVIFileInit").toCPointer<CFunction<() -> Unit>>()!!()

fun AVIFileExit(): Unit = proc(procs, 95, "AVIFIL32.dll", "AVIFileExit").toCPointer<CFunction<() -> Unit>>()!!()

fun AVIFileAddRef(pfile: CPointer<*>?): UInt = proc(procs, 96, "AVIFIL32.dll", "AVIFileAddRef").toCPointer<CFunction<(Long) -> Int>>()!!(address(pfile)).toUInt()

fun AVIFileAddRef(pfile: CValuesRef<*>?): UInt = memScoped { AVIFileAddRef(pfile?.getPointer(this)) }

fun AVIFileRelease(pfile: CPointer<*>?): UInt = proc(procs, 97, "AVIFIL32.dll", "AVIFileRelease").toCPointer<CFunction<(Long) -> Int>>()!!(address(pfile)).toUInt()

fun AVIFileRelease(pfile: CValuesRef<*>?): UInt = memScoped { AVIFileRelease(pfile?.getPointer(this)) }

fun AVIFileOpenA(ppfile: CPointer<*>?, szFile: CPointer<*>?, uMode: UInt, lpHandler: CPointer<*>?): Int = proc(procs, 98, "AVIFIL32.dll", "AVIFileOpenA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(ppfile), address(szFile), uMode.toInt(), address(lpHandler))

fun AVIFileOpenA(ppfile: CValuesRef<*>?, szFile: CValuesRef<*>?, uMode: UInt, lpHandler: CValuesRef<*>?): Int = memScoped { AVIFileOpenA(ppfile?.getPointer(this), szFile?.getPointer(this), uMode, lpHandler?.getPointer(this)) }

fun AVIFileOpenW(ppfile: CPointer<*>?, szFile: CPointer<*>?, uMode: UInt, lpHandler: CPointer<*>?): Int = proc(procs, 99, "AVIFIL32.dll", "AVIFileOpenW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(ppfile), address(szFile), uMode.toInt(), address(lpHandler))

fun AVIFileOpenW(ppfile: CValuesRef<*>?, szFile: CValuesRef<*>?, uMode: UInt, lpHandler: CValuesRef<*>?): Int = memScoped { AVIFileOpenW(ppfile?.getPointer(this), szFile?.getPointer(this), uMode, lpHandler?.getPointer(this)) }

fun AVIFileInfoW(pfile: CPointer<*>?, pfi: CPointer<*>?, lSize: Int): Int = proc(procs, 100, "AVIFIL32.dll", "AVIFileInfoW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pfile), address(pfi), lSize)

fun AVIFileInfoW(pfile: CValuesRef<*>?, pfi: CValuesRef<*>?, lSize: Int): Int = memScoped { AVIFileInfoW(pfile?.getPointer(this), pfi?.getPointer(this), lSize) }

fun AVIFileInfoA(pfile: CPointer<*>?, pfi: CPointer<*>?, lSize: Int): Int = proc(procs, 101, "AVIFIL32.dll", "AVIFileInfoA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pfile), address(pfi), lSize)

fun AVIFileInfoA(pfile: CValuesRef<*>?, pfi: CValuesRef<*>?, lSize: Int): Int = memScoped { AVIFileInfoA(pfile?.getPointer(this), pfi?.getPointer(this), lSize) }

fun AVIFileGetStream(pfile: CPointer<*>?, ppavi: CPointer<*>?, fccType: UInt, lParam: Int): Int = proc(procs, 102, "AVIFIL32.dll", "AVIFileGetStream").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(pfile), address(ppavi), fccType.toInt(), lParam)

fun AVIFileGetStream(pfile: CValuesRef<*>?, ppavi: CValuesRef<*>?, fccType: UInt, lParam: Int): Int = memScoped { AVIFileGetStream(pfile?.getPointer(this), ppavi?.getPointer(this), fccType, lParam) }

fun AVIFileCreateStreamW(pfile: CPointer<*>?, ppavi: CPointer<*>?, psi: CPointer<*>?): Int = proc(procs, 103, "AVIFIL32.dll", "AVIFileCreateStreamW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pfile), address(ppavi), address(psi))

fun AVIFileCreateStreamW(pfile: CValuesRef<*>?, ppavi: CValuesRef<*>?, psi: CValuesRef<*>?): Int = memScoped { AVIFileCreateStreamW(pfile?.getPointer(this), ppavi?.getPointer(this), psi?.getPointer(this)) }

fun AVIFileCreateStreamA(pfile: CPointer<*>?, ppavi: CPointer<*>?, psi: CPointer<*>?): Int = proc(procs, 104, "AVIFIL32.dll", "AVIFileCreateStreamA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pfile), address(ppavi), address(psi))

fun AVIFileCreateStreamA(pfile: CValuesRef<*>?, ppavi: CValuesRef<*>?, psi: CValuesRef<*>?): Int = memScoped { AVIFileCreateStreamA(pfile?.getPointer(this), ppavi?.getPointer(this), psi?.getPointer(this)) }

fun AVIFileWriteData(pfile: CPointer<*>?, ckid: UInt, lpData: CPointer<*>?, cbData: Int): Int = proc(procs, 105, "AVIFIL32.dll", "AVIFileWriteData").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(pfile), ckid.toInt(), address(lpData), cbData)

fun AVIFileWriteData(pfile: CValuesRef<*>?, ckid: UInt, lpData: CValuesRef<*>?, cbData: Int): Int = memScoped { AVIFileWriteData(pfile?.getPointer(this), ckid, lpData?.getPointer(this), cbData) }

fun AVIFileReadData(pfile: CPointer<*>?, ckid: UInt, lpData: CPointer<*>?, lpcbData: CPointer<*>?): Int = proc(procs, 106, "AVIFIL32.dll", "AVIFileReadData").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pfile), ckid.toInt(), address(lpData), address(lpcbData))

fun AVIFileReadData(pfile: CValuesRef<*>?, ckid: UInt, lpData: CValuesRef<*>?, lpcbData: CValuesRef<*>?): Int = memScoped { AVIFileReadData(pfile?.getPointer(this), ckid, lpData?.getPointer(this), lpcbData?.getPointer(this)) }

fun AVIFileEndRecord(pfile: CPointer<*>?): Int = proc(procs, 107, "AVIFIL32.dll", "AVIFileEndRecord").toCPointer<CFunction<(Long) -> Int>>()!!(address(pfile))

fun AVIFileEndRecord(pfile: CValuesRef<*>?): Int = memScoped { AVIFileEndRecord(pfile?.getPointer(this)) }

fun AVIStreamAddRef(pavi: CPointer<*>?): UInt = proc(procs, 108, "AVIFIL32.dll", "AVIStreamAddRef").toCPointer<CFunction<(Long) -> Int>>()!!(address(pavi)).toUInt()

fun AVIStreamAddRef(pavi: CValuesRef<*>?): UInt = memScoped { AVIStreamAddRef(pavi?.getPointer(this)) }

fun AVIStreamRelease(pavi: CPointer<*>?): UInt = proc(procs, 109, "AVIFIL32.dll", "AVIStreamRelease").toCPointer<CFunction<(Long) -> Int>>()!!(address(pavi)).toUInt()

fun AVIStreamRelease(pavi: CValuesRef<*>?): UInt = memScoped { AVIStreamRelease(pavi?.getPointer(this)) }

fun AVIStreamInfoW(pavi: CPointer<*>?, psi: CPointer<*>?, lSize: Int): Int = proc(procs, 110, "AVIFIL32.dll", "AVIStreamInfoW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pavi), address(psi), lSize)

fun AVIStreamInfoW(pavi: CValuesRef<*>?, psi: CValuesRef<*>?, lSize: Int): Int = memScoped { AVIStreamInfoW(pavi?.getPointer(this), psi?.getPointer(this), lSize) }

fun AVIStreamInfoA(pavi: CPointer<*>?, psi: CPointer<*>?, lSize: Int): Int = proc(procs, 111, "AVIFIL32.dll", "AVIStreamInfoA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pavi), address(psi), lSize)

fun AVIStreamInfoA(pavi: CValuesRef<*>?, psi: CValuesRef<*>?, lSize: Int): Int = memScoped { AVIStreamInfoA(pavi?.getPointer(this), psi?.getPointer(this), lSize) }

fun AVIStreamFindSample(pavi: CPointer<*>?, lPos: Int, lFlags: Int): Int = proc(procs, 112, "AVIFIL32.dll", "AVIStreamFindSample").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(pavi), lPos, lFlags)

fun AVIStreamFindSample(pavi: CValuesRef<*>?, lPos: Int, lFlags: Int): Int = memScoped { AVIStreamFindSample(pavi?.getPointer(this), lPos, lFlags) }

fun AVIStreamReadFormat(pavi: CPointer<*>?, lPos: Int, lpFormat: CPointer<*>?, lpcbFormat: CPointer<*>?): Int = proc(procs, 113, "AVIFIL32.dll", "AVIStreamReadFormat").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pavi), lPos, address(lpFormat), address(lpcbFormat))

fun AVIStreamReadFormat(pavi: CValuesRef<*>?, lPos: Int, lpFormat: CValuesRef<*>?, lpcbFormat: CValuesRef<*>?): Int = memScoped { AVIStreamReadFormat(pavi?.getPointer(this), lPos, lpFormat?.getPointer(this), lpcbFormat?.getPointer(this)) }

fun AVIStreamSetFormat(pavi: CPointer<*>?, lPos: Int, lpFormat: CPointer<*>?, cbFormat: Int): Int = proc(procs, 114, "AVIFIL32.dll", "AVIStreamSetFormat").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(pavi), lPos, address(lpFormat), cbFormat)

fun AVIStreamSetFormat(pavi: CValuesRef<*>?, lPos: Int, lpFormat: CValuesRef<*>?, cbFormat: Int): Int = memScoped { AVIStreamSetFormat(pavi?.getPointer(this), lPos, lpFormat?.getPointer(this), cbFormat) }

fun AVIStreamReadData(pavi: CPointer<*>?, fcc: UInt, lp: CPointer<*>?, lpcb: CPointer<*>?): Int = proc(procs, 115, "AVIFIL32.dll", "AVIStreamReadData").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pavi), fcc.toInt(), address(lp), address(lpcb))

fun AVIStreamReadData(pavi: CValuesRef<*>?, fcc: UInt, lp: CValuesRef<*>?, lpcb: CValuesRef<*>?): Int = memScoped { AVIStreamReadData(pavi?.getPointer(this), fcc, lp?.getPointer(this), lpcb?.getPointer(this)) }

fun AVIStreamWriteData(pavi: CPointer<*>?, fcc: UInt, lp: CPointer<*>?, cb: Int): Int = proc(procs, 116, "AVIFIL32.dll", "AVIStreamWriteData").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(pavi), fcc.toInt(), address(lp), cb)

fun AVIStreamWriteData(pavi: CValuesRef<*>?, fcc: UInt, lp: CValuesRef<*>?, cb: Int): Int = memScoped { AVIStreamWriteData(pavi?.getPointer(this), fcc, lp?.getPointer(this), cb) }

fun AVIStreamRead(pavi: CPointer<*>?, lStart: Int, lSamples: Int, lpBuffer: CPointer<*>?, cbBuffer: Int, plBytes: CPointer<*>?, plSamples: CPointer<*>?): Int = proc(procs, 117, "AVIFIL32.dll", "AVIStreamRead").toCPointer<CFunction<(Long, Int, Int, Long, Int, Long, Long) -> Int>>()!!(address(pavi), lStart, lSamples, address(lpBuffer), cbBuffer, address(plBytes), address(plSamples))

fun AVIStreamRead(pavi: CValuesRef<*>?, lStart: Int, lSamples: Int, lpBuffer: CValuesRef<*>?, cbBuffer: Int, plBytes: CValuesRef<*>?, plSamples: CValuesRef<*>?): Int = memScoped { AVIStreamRead(pavi?.getPointer(this), lStart, lSamples, lpBuffer?.getPointer(this), cbBuffer, plBytes?.getPointer(this), plSamples?.getPointer(this)) }

fun AVIStreamWrite(pavi: CPointer<*>?, lStart: Int, lSamples: Int, lpBuffer: CPointer<*>?, cbBuffer: Int, dwFlags: UInt, plSampWritten: CPointer<*>?, plBytesWritten: CPointer<*>?): Int = proc(procs, 118, "AVIFIL32.dll", "AVIStreamWrite").toCPointer<CFunction<(Long, Int, Int, Long, Int, Int, Long, Long) -> Int>>()!!(address(pavi), lStart, lSamples, address(lpBuffer), cbBuffer, dwFlags.toInt(), address(plSampWritten), address(plBytesWritten))

fun AVIStreamWrite(pavi: CValuesRef<*>?, lStart: Int, lSamples: Int, lpBuffer: CValuesRef<*>?, cbBuffer: Int, dwFlags: UInt, plSampWritten: CValuesRef<*>?, plBytesWritten: CValuesRef<*>?): Int = memScoped { AVIStreamWrite(pavi?.getPointer(this), lStart, lSamples, lpBuffer?.getPointer(this), cbBuffer, dwFlags, plSampWritten?.getPointer(this), plBytesWritten?.getPointer(this)) }

fun AVIStreamStart(pavi: CPointer<*>?): Int = proc(procs, 119, "AVIFIL32.dll", "AVIStreamStart").toCPointer<CFunction<(Long) -> Int>>()!!(address(pavi))

fun AVIStreamStart(pavi: CValuesRef<*>?): Int = memScoped { AVIStreamStart(pavi?.getPointer(this)) }

fun AVIStreamLength(pavi: CPointer<*>?): Int = proc(procs, 120, "AVIFIL32.dll", "AVIStreamLength").toCPointer<CFunction<(Long) -> Int>>()!!(address(pavi))

fun AVIStreamLength(pavi: CValuesRef<*>?): Int = memScoped { AVIStreamLength(pavi?.getPointer(this)) }

fun AVIStreamTimeToSample(pavi: CPointer<*>?, lTime: Int): Int = proc(procs, 121, "AVIFIL32.dll", "AVIStreamTimeToSample").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pavi), lTime)

fun AVIStreamTimeToSample(pavi: CValuesRef<*>?, lTime: Int): Int = memScoped { AVIStreamTimeToSample(pavi?.getPointer(this), lTime) }

fun AVIStreamSampleToTime(pavi: CPointer<*>?, lSample: Int): Int = proc(procs, 122, "AVIFIL32.dll", "AVIStreamSampleToTime").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pavi), lSample)

fun AVIStreamSampleToTime(pavi: CValuesRef<*>?, lSample: Int): Int = memScoped { AVIStreamSampleToTime(pavi?.getPointer(this), lSample) }

fun AVIStreamBeginStreaming(pavi: CPointer<*>?, lStart: Int, lEnd: Int, lRate: Int): Int = proc(procs, 123, "AVIFIL32.dll", "AVIStreamBeginStreaming").toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(pavi), lStart, lEnd, lRate)

fun AVIStreamBeginStreaming(pavi: CValuesRef<*>?, lStart: Int, lEnd: Int, lRate: Int): Int = memScoped { AVIStreamBeginStreaming(pavi?.getPointer(this), lStart, lEnd, lRate) }

fun AVIStreamEndStreaming(pavi: CPointer<*>?): Int = proc(procs, 124, "AVIFIL32.dll", "AVIStreamEndStreaming").toCPointer<CFunction<(Long) -> Int>>()!!(address(pavi))

fun AVIStreamEndStreaming(pavi: CValuesRef<*>?): Int = memScoped { AVIStreamEndStreaming(pavi?.getPointer(this)) }

fun AVIStreamGetFrameOpen(pavi: CPointer<*>?, lpbiWanted: CPointer<*>?): COpaquePointer? = proc(procs, 125, "AVIFIL32.dll", "AVIStreamGetFrameOpen").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(pavi), address(lpbiWanted)).toCPointer<COpaque>()

fun AVIStreamGetFrameOpen(pavi: CValuesRef<*>?, lpbiWanted: CValuesRef<*>?): COpaquePointer? = memScoped { AVIStreamGetFrameOpen(pavi?.getPointer(this), lpbiWanted?.getPointer(this)) }

fun AVIStreamGetFrame(pg: CPointer<*>?, lPos: Int): COpaquePointer? = proc(procs, 126, "AVIFIL32.dll", "AVIStreamGetFrame").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(pg), lPos).toCPointer<COpaque>()

fun AVIStreamGetFrame(pg: CValuesRef<*>?, lPos: Int): COpaquePointer? = memScoped { AVIStreamGetFrame(pg?.getPointer(this), lPos) }

fun AVIStreamGetFrameClose(pg: CPointer<*>?): Int = proc(procs, 127, "AVIFIL32.dll", "AVIStreamGetFrameClose").toCPointer<CFunction<(Long) -> Int>>()!!(address(pg))

fun AVIStreamGetFrameClose(pg: CValuesRef<*>?): Int = memScoped { AVIStreamGetFrameClose(pg?.getPointer(this)) }

fun AVIStreamOpenFromFileA(ppavi: CPointer<*>?, szFile: CPointer<*>?, fccType: UInt, lParam: Int, mode: UInt, pclsidHandler: CPointer<*>?): Int = proc(procs, 128, "AVIFIL32.dll", "AVIStreamOpenFromFileA").toCPointer<CFunction<(Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(ppavi), address(szFile), fccType.toInt(), lParam, mode.toInt(), address(pclsidHandler))

fun AVIStreamOpenFromFileA(ppavi: CValuesRef<*>?, szFile: CValuesRef<*>?, fccType: UInt, lParam: Int, mode: UInt, pclsidHandler: CValuesRef<*>?): Int = memScoped { AVIStreamOpenFromFileA(ppavi?.getPointer(this), szFile?.getPointer(this), fccType, lParam, mode, pclsidHandler?.getPointer(this)) }

fun AVIStreamOpenFromFileW(ppavi: CPointer<*>?, szFile: CPointer<*>?, fccType: UInt, lParam: Int, mode: UInt, pclsidHandler: CPointer<*>?): Int = proc(procs, 129, "AVIFIL32.dll", "AVIStreamOpenFromFileW").toCPointer<CFunction<(Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(ppavi), address(szFile), fccType.toInt(), lParam, mode.toInt(), address(pclsidHandler))

fun AVIStreamOpenFromFileW(ppavi: CValuesRef<*>?, szFile: CValuesRef<*>?, fccType: UInt, lParam: Int, mode: UInt, pclsidHandler: CValuesRef<*>?): Int = memScoped { AVIStreamOpenFromFileW(ppavi?.getPointer(this), szFile?.getPointer(this), fccType, lParam, mode, pclsidHandler?.getPointer(this)) }

fun AVIStreamCreate(ppavi: CPointer<*>?, lParam1: Int, lParam2: Int, pclsidHandler: CPointer<*>?): Int = proc(procs, 130, "AVIFIL32.dll", "AVIStreamCreate").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(ppavi), lParam1, lParam2, address(pclsidHandler))

fun AVIStreamCreate(ppavi: CValuesRef<*>?, lParam1: Int, lParam2: Int, pclsidHandler: CValuesRef<*>?): Int = memScoped { AVIStreamCreate(ppavi?.getPointer(this), lParam1, lParam2, pclsidHandler?.getPointer(this)) }

fun AVIMakeCompressedStream(ppsCompressed: CPointer<*>?, ppsSource: CPointer<*>?, lpOptions: CPointer<*>?, pclsidHandler: CPointer<*>?): Int = proc(procs, 131, "AVIFIL32.dll", "AVIMakeCompressedStream").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(ppsCompressed), address(ppsSource), address(lpOptions), address(pclsidHandler))

fun AVIMakeCompressedStream(ppsCompressed: CValuesRef<*>?, ppsSource: CValuesRef<*>?, lpOptions: CValuesRef<*>?, pclsidHandler: CValuesRef<*>?): Int = memScoped { AVIMakeCompressedStream(ppsCompressed?.getPointer(this), ppsSource?.getPointer(this), lpOptions?.getPointer(this), pclsidHandler?.getPointer(this)) }

fun AVISaveA(szFile: CPointer<*>?, pclsidHandler: CPointer<*>?, lpfnCallback: CPointer<*>?, nStreams: Int, pfile: CPointer<*>?, lpOptions: CPointer<*>?): Int = proc(procs, 132, "AVIFIL32.dll", "AVISaveA").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(szFile), address(pclsidHandler), address(lpfnCallback), nStreams, address(pfile), address(lpOptions))

fun AVISaveA(szFile: CValuesRef<*>?, pclsidHandler: CValuesRef<*>?, lpfnCallback: CValuesRef<*>?, nStreams: Int, pfile: CValuesRef<*>?, lpOptions: CValuesRef<*>?): Int = memScoped { AVISaveA(szFile?.getPointer(this), pclsidHandler?.getPointer(this), lpfnCallback?.getPointer(this), nStreams, pfile?.getPointer(this), lpOptions?.getPointer(this)) }

fun AVISaveVA(szFile: CPointer<*>?, pclsidHandler: CPointer<*>?, lpfnCallback: CPointer<*>?, nStreams: Int, ppavi: CPointer<*>?, plpOptions: CPointer<*>?): Int = proc(procs, 133, "AVIFIL32.dll", "AVISaveVA").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(szFile), address(pclsidHandler), address(lpfnCallback), nStreams, address(ppavi), address(plpOptions))

fun AVISaveVA(szFile: CValuesRef<*>?, pclsidHandler: CValuesRef<*>?, lpfnCallback: CValuesRef<*>?, nStreams: Int, ppavi: CValuesRef<*>?, plpOptions: CValuesRef<*>?): Int = memScoped { AVISaveVA(szFile?.getPointer(this), pclsidHandler?.getPointer(this), lpfnCallback?.getPointer(this), nStreams, ppavi?.getPointer(this), plpOptions?.getPointer(this)) }

fun AVISaveW(szFile: CPointer<*>?, pclsidHandler: CPointer<*>?, lpfnCallback: CPointer<*>?, nStreams: Int, pfile: CPointer<*>?, lpOptions: CPointer<*>?): Int = proc(procs, 134, "AVIFIL32.dll", "AVISaveW").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(szFile), address(pclsidHandler), address(lpfnCallback), nStreams, address(pfile), address(lpOptions))

fun AVISaveW(szFile: CValuesRef<*>?, pclsidHandler: CValuesRef<*>?, lpfnCallback: CValuesRef<*>?, nStreams: Int, pfile: CValuesRef<*>?, lpOptions: CValuesRef<*>?): Int = memScoped { AVISaveW(szFile?.getPointer(this), pclsidHandler?.getPointer(this), lpfnCallback?.getPointer(this), nStreams, pfile?.getPointer(this), lpOptions?.getPointer(this)) }

fun AVISaveVW(szFile: CPointer<*>?, pclsidHandler: CPointer<*>?, lpfnCallback: CPointer<*>?, nStreams: Int, ppavi: CPointer<*>?, plpOptions: CPointer<*>?): Int = proc(procs, 135, "AVIFIL32.dll", "AVISaveVW").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(szFile), address(pclsidHandler), address(lpfnCallback), nStreams, address(ppavi), address(plpOptions))

fun AVISaveVW(szFile: CValuesRef<*>?, pclsidHandler: CValuesRef<*>?, lpfnCallback: CValuesRef<*>?, nStreams: Int, ppavi: CValuesRef<*>?, plpOptions: CValuesRef<*>?): Int = memScoped { AVISaveVW(szFile?.getPointer(this), pclsidHandler?.getPointer(this), lpfnCallback?.getPointer(this), nStreams, ppavi?.getPointer(this), plpOptions?.getPointer(this)) }

fun AVISaveOptions(hwnd: CPointer<*>?, uiFlags: UInt, nStreams: Int, ppavi: CPointer<*>?, plpOptions: CPointer<*>?): Long = proc(procs, 136, "AVIFIL32.dll", "AVISaveOptions").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Long>>()!!(address(hwnd), uiFlags.toInt(), nStreams, address(ppavi), address(plpOptions))

fun AVISaveOptions(hwnd: CValuesRef<*>?, uiFlags: UInt, nStreams: Int, ppavi: CValuesRef<*>?, plpOptions: CValuesRef<*>?): Long = memScoped { AVISaveOptions(hwnd?.getPointer(this), uiFlags, nStreams, ppavi?.getPointer(this), plpOptions?.getPointer(this)) }

fun AVISaveOptionsFree(nStreams: Int, plpOptions: CPointer<*>?): Int = proc(procs, 137, "AVIFIL32.dll", "AVISaveOptionsFree").toCPointer<CFunction<(Int, Long) -> Int>>()!!(nStreams, address(plpOptions))

fun AVISaveOptionsFree(nStreams: Int, plpOptions: CValuesRef<*>?): Int = memScoped { AVISaveOptionsFree(nStreams, plpOptions?.getPointer(this)) }

fun AVIBuildFilterW(lpszFilter: CPointer<*>?, cbFilter: Int, fSaving: Int): Int = proc(procs, 138, "AVIFIL32.dll", "AVIBuildFilterW").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(lpszFilter), cbFilter, fSaving)

fun AVIBuildFilterW(lpszFilter: CValuesRef<*>?, cbFilter: Int, fSaving: Int): Int = memScoped { AVIBuildFilterW(lpszFilter?.getPointer(this), cbFilter, fSaving) }

fun AVIBuildFilterA(lpszFilter: CPointer<*>?, cbFilter: Int, fSaving: Int): Int = proc(procs, 139, "AVIFIL32.dll", "AVIBuildFilterA").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(lpszFilter), cbFilter, fSaving)

fun AVIBuildFilterA(lpszFilter: CValuesRef<*>?, cbFilter: Int, fSaving: Int): Int = memScoped { AVIBuildFilterA(lpszFilter?.getPointer(this), cbFilter, fSaving) }

fun AVIMakeFileFromStreams(ppfile: CPointer<*>?, nStreams: Int, papStreams: CPointer<*>?): Int = proc(procs, 140, "AVIFIL32.dll", "AVIMakeFileFromStreams").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(ppfile), nStreams, address(papStreams))

fun AVIMakeFileFromStreams(ppfile: CValuesRef<*>?, nStreams: Int, papStreams: CValuesRef<*>?): Int = memScoped { AVIMakeFileFromStreams(ppfile?.getPointer(this), nStreams, papStreams?.getPointer(this)) }

fun AVIMakeStreamFromClipboard(cfFormat: UInt, hGlobal: CPointer<*>?, ppstream: CPointer<*>?): Int = proc(procs, 141, "AVIFIL32.dll", "AVIMakeStreamFromClipboard").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(cfFormat.toInt(), address(hGlobal), address(ppstream))

fun AVIMakeStreamFromClipboard(cfFormat: UInt, hGlobal: CValuesRef<*>?, ppstream: CValuesRef<*>?): Int = memScoped { AVIMakeStreamFromClipboard(cfFormat, hGlobal?.getPointer(this), ppstream?.getPointer(this)) }

fun AVIPutFileOnClipboard(pf: CPointer<*>?): Int = proc(procs, 142, "AVIFIL32.dll", "AVIPutFileOnClipboard").toCPointer<CFunction<(Long) -> Int>>()!!(address(pf))

fun AVIPutFileOnClipboard(pf: CValuesRef<*>?): Int = memScoped { AVIPutFileOnClipboard(pf?.getPointer(this)) }

fun AVIGetFromClipboard(lppf: CPointer<*>?): Int = proc(procs, 143, "AVIFIL32.dll", "AVIGetFromClipboard").toCPointer<CFunction<(Long) -> Int>>()!!(address(lppf))

fun AVIGetFromClipboard(lppf: CValuesRef<*>?): Int = memScoped { AVIGetFromClipboard(lppf?.getPointer(this)) }

fun AVIClearClipboard(): Int = proc(procs, 144, "AVIFIL32.dll", "AVIClearClipboard").toCPointer<CFunction<() -> Int>>()!!()

fun CreateEditableStream(ppsEditable: CPointer<*>?, psSource: CPointer<*>?): Int = proc(procs, 145, "AVIFIL32.dll", "CreateEditableStream").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ppsEditable), address(psSource))

fun CreateEditableStream(ppsEditable: CValuesRef<*>?, psSource: CValuesRef<*>?): Int = memScoped { CreateEditableStream(ppsEditable?.getPointer(this), psSource?.getPointer(this)) }

fun EditStreamCut(pavi: CPointer<*>?, plStart: CPointer<*>?, plLength: CPointer<*>?, ppResult: CPointer<*>?): Int = proc(procs, 146, "AVIFIL32.dll", "EditStreamCut").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pavi), address(plStart), address(plLength), address(ppResult))

fun EditStreamCut(pavi: CValuesRef<*>?, plStart: CValuesRef<*>?, plLength: CValuesRef<*>?, ppResult: CValuesRef<*>?): Int = memScoped { EditStreamCut(pavi?.getPointer(this), plStart?.getPointer(this), plLength?.getPointer(this), ppResult?.getPointer(this)) }

fun EditStreamCopy(pavi: CPointer<*>?, plStart: CPointer<*>?, plLength: CPointer<*>?, ppResult: CPointer<*>?): Int = proc(procs, 147, "AVIFIL32.dll", "EditStreamCopy").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pavi), address(plStart), address(plLength), address(ppResult))

fun EditStreamCopy(pavi: CValuesRef<*>?, plStart: CValuesRef<*>?, plLength: CValuesRef<*>?, ppResult: CValuesRef<*>?): Int = memScoped { EditStreamCopy(pavi?.getPointer(this), plStart?.getPointer(this), plLength?.getPointer(this), ppResult?.getPointer(this)) }

fun EditStreamPaste(pavi: CPointer<*>?, plPos: CPointer<*>?, plLength: CPointer<*>?, pstream: CPointer<*>?, lStart: Int, lEnd: Int): Int = proc(procs, 148, "AVIFIL32.dll", "EditStreamPaste").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(pavi), address(plPos), address(plLength), address(pstream), lStart, lEnd)

fun EditStreamPaste(pavi: CValuesRef<*>?, plPos: CValuesRef<*>?, plLength: CValuesRef<*>?, pstream: CValuesRef<*>?, lStart: Int, lEnd: Int): Int = memScoped { EditStreamPaste(pavi?.getPointer(this), plPos?.getPointer(this), plLength?.getPointer(this), pstream?.getPointer(this), lStart, lEnd) }

fun EditStreamClone(pavi: CPointer<*>?, ppResult: CPointer<*>?): Int = proc(procs, 149, "AVIFIL32.dll", "EditStreamClone").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pavi), address(ppResult))

fun EditStreamClone(pavi: CValuesRef<*>?, ppResult: CValuesRef<*>?): Int = memScoped { EditStreamClone(pavi?.getPointer(this), ppResult?.getPointer(this)) }

fun EditStreamSetNameA(pavi: CPointer<*>?, lpszName: CPointer<*>?): Int = proc(procs, 150, "AVIFIL32.dll", "EditStreamSetNameA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pavi), address(lpszName))

fun EditStreamSetNameA(pavi: CValuesRef<*>?, lpszName: CValuesRef<*>?): Int = memScoped { EditStreamSetNameA(pavi?.getPointer(this), lpszName?.getPointer(this)) }

fun EditStreamSetNameW(pavi: CPointer<*>?, lpszName: CPointer<*>?): Int = proc(procs, 151, "AVIFIL32.dll", "EditStreamSetNameW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pavi), address(lpszName))

fun EditStreamSetNameW(pavi: CValuesRef<*>?, lpszName: CValuesRef<*>?): Int = memScoped { EditStreamSetNameW(pavi?.getPointer(this), lpszName?.getPointer(this)) }

fun EditStreamSetInfoW(pavi: CPointer<*>?, lpInfo: CPointer<*>?, cbInfo: Int): Int = proc(procs, 152, "AVIFIL32.dll", "EditStreamSetInfoW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pavi), address(lpInfo), cbInfo)

fun EditStreamSetInfoW(pavi: CValuesRef<*>?, lpInfo: CValuesRef<*>?, cbInfo: Int): Int = memScoped { EditStreamSetInfoW(pavi?.getPointer(this), lpInfo?.getPointer(this), cbInfo) }

fun EditStreamSetInfoA(pavi: CPointer<*>?, lpInfo: CPointer<*>?, cbInfo: Int): Int = proc(procs, 153, "AVIFIL32.dll", "EditStreamSetInfoA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pavi), address(lpInfo), cbInfo)

fun EditStreamSetInfoA(pavi: CValuesRef<*>?, lpInfo: CValuesRef<*>?, cbInfo: Int): Int = memScoped { EditStreamSetInfoA(pavi?.getPointer(this), lpInfo?.getPointer(this), cbInfo) }

fun MCIWndCreateA(hwndParent: CPointer<*>?, hInstance: CPointer<*>?, dwStyle: UInt, szFile: CPointer<*>?): COpaquePointer? = proc(procs, 154, "MSVFW32.dll", "MCIWndCreateA").toCPointer<CFunction<(Long, Long, Int, Long) -> Long>>()!!(address(hwndParent), address(hInstance), dwStyle.toInt(), address(szFile)).toCPointer<COpaque>()

fun MCIWndCreateA(hwndParent: CValuesRef<*>?, hInstance: CValuesRef<*>?, dwStyle: UInt, szFile: CValuesRef<*>?): COpaquePointer? = memScoped { MCIWndCreateA(hwndParent?.getPointer(this), hInstance?.getPointer(this), dwStyle, szFile?.getPointer(this)) }

fun MCIWndCreateW(hwndParent: CPointer<*>?, hInstance: CPointer<*>?, dwStyle: UInt, szFile: CPointer<*>?): COpaquePointer? = proc(procs, 155, "MSVFW32.dll", "MCIWndCreateW").toCPointer<CFunction<(Long, Long, Int, Long) -> Long>>()!!(address(hwndParent), address(hInstance), dwStyle.toInt(), address(szFile)).toCPointer<COpaque>()

fun MCIWndCreateW(hwndParent: CValuesRef<*>?, hInstance: CValuesRef<*>?, dwStyle: UInt, szFile: CValuesRef<*>?): COpaquePointer? = memScoped { MCIWndCreateW(hwndParent?.getPointer(this), hInstance?.getPointer(this), dwStyle, szFile?.getPointer(this)) }

fun MCIWndRegisterClass(): Int = proc(procs, 156, "MSVFW32.dll", "MCIWndRegisterClass").toCPointer<CFunction<() -> Int>>()!!()

fun capCreateCaptureWindowA(lpszWindowName: CPointer<*>?, dwStyle: UInt, x: Int, y: Int, nWidth: Int, nHeight: Int, hwndParent: CPointer<*>?, nID: Int): COpaquePointer? = proc(procs, 157, "AVICAP32.dll", "capCreateCaptureWindowA").toCPointer<CFunction<(Long, Int, Int, Int, Int, Int, Long, Int) -> Long>>()!!(address(lpszWindowName), dwStyle.toInt(), x, y, nWidth, nHeight, address(hwndParent), nID).toCPointer<COpaque>()

fun capCreateCaptureWindowA(lpszWindowName: CValuesRef<*>?, dwStyle: UInt, x: Int, y: Int, nWidth: Int, nHeight: Int, hwndParent: CValuesRef<*>?, nID: Int): COpaquePointer? = memScoped { capCreateCaptureWindowA(lpszWindowName?.getPointer(this), dwStyle, x, y, nWidth, nHeight, hwndParent?.getPointer(this), nID) }

fun capGetDriverDescriptionA(wDriverIndex: UInt, lpszName: CPointer<*>?, cbName: Int, lpszVer: CPointer<*>?, cbVer: Int): Int = proc(procs, 158, "AVICAP32.dll", "capGetDriverDescriptionA").toCPointer<CFunction<(Int, Long, Int, Long, Int) -> Int>>()!!(wDriverIndex.toInt(), address(lpszName), cbName, address(lpszVer), cbVer)

fun capGetDriverDescriptionA(wDriverIndex: UInt, lpszName: CValuesRef<*>?, cbName: Int, lpszVer: CValuesRef<*>?, cbVer: Int): Int = memScoped { capGetDriverDescriptionA(wDriverIndex, lpszName?.getPointer(this), cbName, lpszVer?.getPointer(this), cbVer) }

fun capCreateCaptureWindowW(lpszWindowName: CPointer<*>?, dwStyle: UInt, x: Int, y: Int, nWidth: Int, nHeight: Int, hwndParent: CPointer<*>?, nID: Int): COpaquePointer? = proc(procs, 159, "AVICAP32.dll", "capCreateCaptureWindowW").toCPointer<CFunction<(Long, Int, Int, Int, Int, Int, Long, Int) -> Long>>()!!(address(lpszWindowName), dwStyle.toInt(), x, y, nWidth, nHeight, address(hwndParent), nID).toCPointer<COpaque>()

fun capCreateCaptureWindowW(lpszWindowName: CValuesRef<*>?, dwStyle: UInt, x: Int, y: Int, nWidth: Int, nHeight: Int, hwndParent: CValuesRef<*>?, nID: Int): COpaquePointer? = memScoped { capCreateCaptureWindowW(lpszWindowName?.getPointer(this), dwStyle, x, y, nWidth, nHeight, hwndParent?.getPointer(this), nID) }

fun capGetDriverDescriptionW(wDriverIndex: UInt, lpszName: CPointer<*>?, cbName: Int, lpszVer: CPointer<*>?, cbVer: Int): Int = proc(procs, 160, "AVICAP32.dll", "capGetDriverDescriptionW").toCPointer<CFunction<(Int, Long, Int, Long, Int) -> Int>>()!!(wDriverIndex.toInt(), address(lpszName), cbName, address(lpszVer), cbVer)

fun capGetDriverDescriptionW(wDriverIndex: UInt, lpszName: CValuesRef<*>?, cbName: Int, lpszVer: CValuesRef<*>?, cbVer: Int): Int = memScoped { capGetDriverDescriptionW(wDriverIndex, lpszName?.getPointer(this), cbName, lpszVer?.getPointer(this), cbVer) }

fun GetOpenFileNamePreviewA(lpofn: CPointer<*>?): Int = proc(procs, 161, "MSVFW32.dll", "GetOpenFileNamePreviewA").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpofn))

fun GetOpenFileNamePreviewA(lpofn: CValuesRef<*>?): Int = memScoped { GetOpenFileNamePreviewA(lpofn?.getPointer(this)) }

fun GetSaveFileNamePreviewA(lpofn: CPointer<*>?): Int = proc(procs, 162, "MSVFW32.dll", "GetSaveFileNamePreviewA").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpofn))

fun GetSaveFileNamePreviewA(lpofn: CValuesRef<*>?): Int = memScoped { GetSaveFileNamePreviewA(lpofn?.getPointer(this)) }

fun GetOpenFileNamePreviewW(lpofn: CPointer<*>?): Int = proc(procs, 163, "MSVFW32.dll", "GetOpenFileNamePreviewW").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpofn))

fun GetOpenFileNamePreviewW(lpofn: CValuesRef<*>?): Int = memScoped { GetOpenFileNamePreviewW(lpofn?.getPointer(this)) }

fun GetSaveFileNamePreviewW(lpofn: CPointer<*>?): Int = proc(procs, 164, "MSVFW32.dll", "GetSaveFileNamePreviewW").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpofn))

fun GetSaveFileNamePreviewW(lpofn: CValuesRef<*>?): Int = memScoped { GetSaveFileNamePreviewW(lpofn?.getPointer(this)) }

fun mmTaskCreate(lpfn: CPointer<*>?, lph: CPointer<*>?, dwInst: ULong): UInt = proc(procs, 165, "WINMM.dll", "mmTaskCreate").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpfn), address(lph), dwInst.toLong()).toUInt()

fun mmTaskCreate(lpfn: CValuesRef<*>?, lph: CValuesRef<*>?, dwInst: ULong): UInt = memScoped { mmTaskCreate(lpfn?.getPointer(this), lph?.getPointer(this), dwInst) }

fun mmTaskBlock(h: UInt): Unit = proc(procs, 166, "WINMM.dll", "mmTaskBlock").toCPointer<CFunction<(Int) -> Unit>>()!!(h.toInt())

fun mmTaskSignal(h: UInt): Int = proc(procs, 167, "WINMM.dll", "mmTaskSignal").toCPointer<CFunction<(Int) -> Int>>()!!(h.toInt())

fun mmTaskYield(): Unit = proc(procs, 168, "WINMM.dll", "mmTaskYield").toCPointer<CFunction<() -> Unit>>()!!()

fun mmGetCurrentTask(): UInt = proc(procs, 169, "WINMM.dll", "mmGetCurrentTask").toCPointer<CFunction<() -> Int>>()!!().toUInt()

class CAPDRIVERCAPS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var wDeviceIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fHasOverlay: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var fHasDlgVideoSource: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var fHasDlgVideoFormat: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var fHasDlgVideoDisplay: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var fCaptureInitialized: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var fDriverSuppliesPalettes: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var hVideoIn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var hVideoOut: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var hVideoExtIn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var hVideoExtOut: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class CAPINFOCHUNK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var fccInfoID: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbData: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

class CAPSTATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var uiImageWidth: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var uiImageHeight: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var fLiveWindow: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var fOverlayWindow: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var fScale: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    val ptScroll: platform.windows.POINT get() = memberAt(20L)
    var fUsingDefaultPalette: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var fAudioHardware: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var fCapFileExists: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var dwCurrentVideoFrame: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwCurrentVideoFramesDropped: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var dwCurrentWaveSamples: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwCurrentTimeElapsedMS: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var hPalCurrent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var fCapturingNow: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
    var dwReturn: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var wNumVideoAllocated: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var wNumAudioAllocated: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
}

class CAPTUREPARMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 4)

    var dwRequestMicroSecPerFrame: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fMakeUserHitOKToCapture: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var wPercentDropForError: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var fYield: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var dwIndexSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var wChunkGranularity: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var fUsingDOSMemory: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var wNumVideoRequested: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var fCaptureAudio: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var wNumAudioRequested: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var vKeyAbort: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var fAbortLeftMouse: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var fAbortRightMouse: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var fLimitEnabled: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
    var wTimeLimit: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var fMCIControl: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
    var fStepMCIDevice: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
    var dwMCIStartTime: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var dwMCIStopTime: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var fStepCaptureAt2x: Int
        get() = memberAt<IntVar>(76L).value
        set(value) {
            memberAt<IntVar>(76L).value = value
        }
    var wStepCaptureAverageFrames: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var dwAudioBufferSize: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var fDisableWriteCache: Int
        get() = memberAt<IntVar>(88L).value
        set(value) {
            memberAt<IntVar>(88L).value = value
        }
    var AVStreamMaster: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
}

class CHANNEL_CAPS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    var dwFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwSrcRectXMod: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwSrcRectYMod: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwSrcRectWidthMod: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwSrcRectHeightMod: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwDstRectXMod: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwDstRectYMod: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwDstRectWidthMod: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwDstRectHeightMod: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class COMPVARS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var cbSize: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hic: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var fccType: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var fccHandler: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var lpbiIn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lpbiOut: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var lpBitsOut: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var lpBitsPrev: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var lFrame: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var lKey: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
    var lDataRate: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
    var lQ: Int
        get() = memberAt<IntVar>(68L).value
        set(value) {
            memberAt<IntVar>(68L).value = value
        }
    var lKeyCount: Int
        get() = memberAt<IntVar>(72L).value
        set(value) {
            memberAt<IntVar>(72L).value = value
        }
    var lpState: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var cbState: Int
        get() = memberAt<IntVar>(88L).value
        set(value) {
            memberAt<IntVar>(88L).value = value
        }
}

class CONTRESCR10WAVEFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    val wfx: windows.win32.media.audio.WAVEFORMATEX get() = memberAt(0L)
    var wSamplesPerBlock: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
}

class CONTRESVQLPCWAVEFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    val wfx: windows.win32.media.audio.WAVEFORMATEX get() = memberAt(0L)
    var wSamplesPerBlock: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
}

class CREATIVEADPCMWAVEFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    val wfx: windows.win32.media.audio.WAVEFORMATEX get() = memberAt(0L)
    var wRevision: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
}

class CREATIVEFASTSPEECH10WAVEFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    val wfx: windows.win32.media.audio.WAVEFORMATEX get() = memberAt(0L)
    var wRevision: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
}

class CREATIVEFASTSPEECH8WAVEFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    val wfx: windows.win32.media.audio.WAVEFORMATEX get() = memberAt(0L)
    var wRevision: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
}

class CSIMAADPCMWAVEFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(18, 1)

    val wfx: windows.win32.media.audio.WAVEFORMATEX get() = memberAt(0L)
}

class DIALOGICOKIADPCMWAVEFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(18, 1)

    val ewf: windows.win32.media.audio.WAVEFORMATEX get() = memberAt(0L)
}

class DIGIADPCMWAVEFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    val wfx: windows.win32.media.audio.WAVEFORMATEX get() = memberAt(0L)
    var wSamplesPerBlock: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
}

class DIGIFIXWAVEFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(18, 1)

    val wfx: windows.win32.media.audio.WAVEFORMATEX get() = memberAt(0L)
}

class DIGIREALWAVEFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    val wfx: windows.win32.media.audio.WAVEFORMATEX get() = memberAt(0L)
    var wSamplesPerBlock: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
}

class DIGISTDWAVEFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(18, 1)

    val wfx: windows.win32.media.audio.WAVEFORMATEX get() = memberAt(0L)
}

class DOLBYAC2WAVEFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    val wfx: windows.win32.media.audio.WAVEFORMATEX get() = memberAt(0L)
    var nAuxBitsCode: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
}

class DRAWDIBTIME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var timeCount: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var timeDraw: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var timeDecompress: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var timeDither: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var timeStretch: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var timeBlt: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var timeSetDIBits: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
}

class DRMWAVEFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(42, 1)

    val wfx: windows.win32.media.audio.WAVEFORMATEX get() = memberAt(0L)
    var wReserved: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    var ulContentId: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val wfxSecure: windows.win32.media.audio.WAVEFORMATEX get() = memberAt(24L)
}

class DRVCONFIGINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    var dwDCISize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpszDCISectionName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(4L).value
        set(value) {
            memberAt<COpaquePointerVar>(4L).value = value
        }
    var lpszDCIAliasName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(12L).value
        set(value) {
            memberAt<COpaquePointerVar>(12L).value = value
        }
}

class DRVCONFIGINFOEX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 1)

    var dwDCISize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpszDCISectionName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(4L).value
        set(value) {
            memberAt<COpaquePointerVar>(4L).value = value
        }
    var lpszDCIAliasName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(12L).value
        set(value) {
            memberAt<COpaquePointerVar>(12L).value = value
        }
    var dnDevNode: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class DRVM_IOCTL_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 1)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwCmd: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class DVIADPCMWAVEFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    val wfx: windows.win32.media.audio.WAVEFORMATEX get() = memberAt(0L)
    var wSamplesPerBlock: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
}

class ECHOSC1WAVEFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(18, 1)

    val wfx: windows.win32.media.audio.WAVEFORMATEX get() = memberAt(0L)
}

class EXBMINFOHEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 1)

    val bmi: windows.win32.graphics.gdi.BITMAPINFOHEADER get() = memberAt(0L)
    var biExtDataOffset: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

class FMTOWNS_SND_WAVEFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    val wfx: windows.win32.media.audio.WAVEFORMATEX get() = memberAt(0L)
    var wRevision: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
}

class G721_ADPCMWAVEFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    val wfx: windows.win32.media.audio.WAVEFORMATEX get() = memberAt(0L)
    var nAuxBlockSize: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
}

class G723_ADPCMWAVEFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(22, 1)

    val wfx: windows.win32.media.audio.WAVEFORMATEX get() = memberAt(0L)
    var cbExtraSize: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    var nAuxBlockSize: UShort
        get() = memberAt<UShortVar>(20L).value
        set(value) {
            memberAt<UShortVar>(20L).value = value
        }
}

class GSM610WAVEFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    val wfx: windows.win32.media.audio.WAVEFORMATEX get() = memberAt(0L)
    var wSamplesPerBlock: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
}

typealias HDRVR = COpaquePointer?

typealias HIC = COpaquePointer?

typealias HMMIO = COpaquePointer?

typealias HVIDEO = COpaquePointer?

private fun abiIAVIEditStream_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIAVIEditStream_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIAVIEditStream_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3, a4)

private fun abiIAVIEditStream_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAVIEditStream_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class IAVIEditStream(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Cut(plStart: CPointer<*>?, plLength: CPointer<*>?, ppResult: CPointer<*>?): Int = checkHresult(abiIAVIEditStream_3(ptr, plStart, plLength, ppResult))
    fun Cut(plStart: CValuesRef<*>?, plLength: CValuesRef<*>?, ppResult: CValuesRef<*>?): Int = memScoped { Cut(plStart?.getPointer(this), plLength?.getPointer(this), ppResult?.getPointer(this)) }
    fun Copy(plStart: CPointer<*>?, plLength: CPointer<*>?, ppResult: CPointer<*>?): Int = checkHresult(abiIAVIEditStream_4(ptr, plStart, plLength, ppResult))
    fun Copy(plStart: CValuesRef<*>?, plLength: CValuesRef<*>?, ppResult: CValuesRef<*>?): Int = memScoped { Copy(plStart?.getPointer(this), plLength?.getPointer(this), ppResult?.getPointer(this)) }
    fun Paste(plPos: CPointer<*>?, plLength: CPointer<*>?, pstream: CPointer<*>?, lStart: Int, lEnd: Int): Int = checkHresult(abiIAVIEditStream_5(ptr, plPos, plLength, pstream, lStart, lEnd))
    fun Paste(plPos: CValuesRef<*>?, plLength: CValuesRef<*>?, pstream: CValuesRef<*>?, lStart: Int, lEnd: Int): Int = memScoped { Paste(plPos?.getPointer(this), plLength?.getPointer(this), pstream?.getPointer(this), lStart, lEnd) }
    fun Clone(ppResult: CPointer<*>?): Int = checkHresult(abiIAVIEditStream_6(ptr, ppResult))
    fun Clone(ppResult: CValuesRef<*>?): Int = memScoped { Clone(ppResult?.getPointer(this)) }
    fun SetInfo(lpInfo: CPointer<*>?, cbInfo: Int): Int = checkHresult(abiIAVIEditStream_7(ptr, lpInfo, cbInfo))
    fun SetInfo(lpInfo: CValuesRef<*>?, cbInfo: Int): Int = memScoped { SetInfo(lpInfo?.getPointer(this), cbInfo) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20024u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IAVIEditStreamImpl {
    fun Cut(plStart: COpaquePointer?, plLength: COpaquePointer?, ppResult: COpaquePointer?): Int
    fun Copy(plStart: COpaquePointer?, plLength: COpaquePointer?, ppResult: COpaquePointer?): Int
    fun Paste(plPos: COpaquePointer?, plLength: COpaquePointer?, pstream: COpaquePointer?, lStart: Int, lEnd: Int): Int
    fun Clone(ppResult: COpaquePointer?): Int
    fun SetInfo(lpInfo: COpaquePointer?, cbInfo: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20024u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x20024u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAVIEditStreamImpl).Cut(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAVIEditStreamImpl).Copy(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: Int -> implemented(self) { (it as IAVIEditStreamImpl).Paste(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAVIEditStreamImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IAVIEditStreamImpl).SetInfo(a0, a1) } },
            ))
        }
    }
}

private fun abiIAVIFile_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIAVIFile_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2)

private fun abiIAVIFile_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAVIFile_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2)

private fun abiIAVIFile_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIAVIFile_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAVIFile_9(self: COpaquePointer?, a0: UInt, a1: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

open class IAVIFile(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Info(pfi: CPointer<*>?, lSize: Int): Int = checkHresult(abiIAVIFile_3(ptr, pfi, lSize))
    fun Info(pfi: CValuesRef<*>?, lSize: Int): Int = memScoped { Info(pfi?.getPointer(this), lSize) }
    fun GetStream(ppStream: CPointer<*>?, fccType: UInt, lParam: Int): Int = checkHresult(abiIAVIFile_4(ptr, ppStream, fccType, lParam))
    fun GetStream(ppStream: CValuesRef<*>?, fccType: UInt, lParam: Int): Int = memScoped { GetStream(ppStream?.getPointer(this), fccType, lParam) }
    fun CreateStream(ppStream: CPointer<*>?, psi: CPointer<*>?): Int = checkHresult(abiIAVIFile_5(ptr, ppStream, psi))
    fun CreateStream(ppStream: CValuesRef<*>?, psi: CValuesRef<*>?): Int = memScoped { CreateStream(ppStream?.getPointer(this), psi?.getPointer(this)) }
    fun WriteData(ckid: UInt, lpData: CPointer<*>?, cbData: Int): Int = checkHresult(abiIAVIFile_6(ptr, ckid, lpData, cbData))
    fun WriteData(ckid: UInt, lpData: CValuesRef<*>?, cbData: Int): Int = memScoped { WriteData(ckid, lpData?.getPointer(this), cbData) }
    fun ReadData(ckid: UInt, lpData: CPointer<*>?, lpcbData: CPointer<*>?): Int = checkHresult(abiIAVIFile_7(ptr, ckid, lpData, lpcbData))
    fun ReadData(ckid: UInt, lpData: CValuesRef<*>?, lpcbData: CValuesRef<*>?): Int = memScoped { ReadData(ckid, lpData?.getPointer(this), lpcbData?.getPointer(this)) }
    fun EndRecord(): Int = checkHresult(abiIAVIFile_8(ptr))
    fun DeleteStream(fccType: UInt, lParam: Int): Int = checkHresult(abiIAVIFile_9(ptr, fccType, lParam))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20020u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IAVIFileImpl {
    fun Info(pfi: COpaquePointer?, lSize: Int): Int
    fun GetStream(ppStream: COpaquePointer?, fccType: UInt, lParam: Int): Int
    fun CreateStream(ppStream: COpaquePointer?, psi: COpaquePointer?): Int
    fun WriteData(ckid: UInt, lpData: COpaquePointer?, cbData: Int): Int
    fun ReadData(ckid: UInt, lpData: COpaquePointer?, lpcbData: COpaquePointer?): Int
    fun EndRecord(): Int
    fun DeleteStream(fccType: UInt, lParam: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20020u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x20020u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IAVIFileImpl).Info(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int -> implemented(self) { (it as IAVIFileImpl).GetStream(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAVIFileImpl).CreateStream(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IAVIFileImpl).WriteData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAVIFileImpl).ReadData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAVIFileImpl).EndRecord() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int -> implemented(self) { (it as IAVIFileImpl).DeleteStream(a0, a1) } },
            ))
        }
    }
}

private fun abiIAVIPersistFile_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IAVIPersistFile(ptr: COpaquePointer) : windows.win32.system.com.IPersistFile(ptr) {
    fun Reserved1(): Int = checkHresult(abiIAVIPersistFile_9(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20025u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IAVIPersistFileImpl : windows.win32.system.com.IPersistFileImpl {
    fun Reserved1(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20025u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x20025u, 0x0u, 0x0u, 0xc000000000000046uL), guidOf(0x10bu, 0x0u, 0x0u, 0xc000000000000046uL), guidOf(0x10cu, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAVIPersistFileImpl).GetClassID(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAVIPersistFileImpl).IsDirty() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IAVIPersistFileImpl).Load(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IAVIPersistFileImpl).Save(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAVIPersistFileImpl).SaveCompleted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAVIPersistFileImpl).GetCurFile(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAVIPersistFileImpl).Reserved1() } },
            ))
        }
    }
}

private fun abiIAVIStream_3(self: COpaquePointer?, a0: Long, a1: Long): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, a1)

private fun abiIAVIStream_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIAVIStream_5(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIAVIStream_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIAVIStream_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0, address(a1), a2)

private fun abiIAVIStream_8(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), a3, address(a4), address(a5))

private fun abiIAVIStream_9(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: Int, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), a3, a4.toInt(), address(a5), address(a6))

private fun abiIAVIStream_10(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIAVIStream_11(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIAVIStream_12(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2)

private fun abiIAVIStream_13(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class IAVIStream(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Create(lParam1: Long, lParam2: Long): Int = checkHresult(abiIAVIStream_3(ptr, lParam1, lParam2))
    fun Info(psi: CPointer<*>?, lSize: Int): Int = checkHresult(abiIAVIStream_4(ptr, psi, lSize))
    fun Info(psi: CValuesRef<*>?, lSize: Int): Int = memScoped { Info(psi?.getPointer(this), lSize) }
    fun FindSample(lPos: Int, lFlags: Int): Int = abiIAVIStream_5(ptr, lPos, lFlags)
    fun ReadFormat(lPos: Int, lpFormat: CPointer<*>?, lpcbFormat: CPointer<*>?): Int = checkHresult(abiIAVIStream_6(ptr, lPos, lpFormat, lpcbFormat))
    fun ReadFormat(lPos: Int, lpFormat: CValuesRef<*>?, lpcbFormat: CValuesRef<*>?): Int = memScoped { ReadFormat(lPos, lpFormat?.getPointer(this), lpcbFormat?.getPointer(this)) }
    fun SetFormat(lPos: Int, lpFormat: CPointer<*>?, cbFormat: Int): Int = checkHresult(abiIAVIStream_7(ptr, lPos, lpFormat, cbFormat))
    fun SetFormat(lPos: Int, lpFormat: CValuesRef<*>?, cbFormat: Int): Int = memScoped { SetFormat(lPos, lpFormat?.getPointer(this), cbFormat) }
    fun Read(lStart: Int, lSamples: Int, lpBuffer: CPointer<*>?, cbBuffer: Int, plBytes: CPointer<*>?, plSamples: CPointer<*>?): Int = checkHresult(abiIAVIStream_8(ptr, lStart, lSamples, lpBuffer, cbBuffer, plBytes, plSamples))
    fun Read(lStart: Int, lSamples: Int, lpBuffer: CValuesRef<*>?, cbBuffer: Int, plBytes: CValuesRef<*>?, plSamples: CValuesRef<*>?): Int = memScoped { Read(lStart, lSamples, lpBuffer?.getPointer(this), cbBuffer, plBytes?.getPointer(this), plSamples?.getPointer(this)) }
    fun Write(lStart: Int, lSamples: Int, lpBuffer: CPointer<*>?, cbBuffer: Int, dwFlags: UInt, plSampWritten: CPointer<*>?, plBytesWritten: CPointer<*>?): Int = checkHresult(abiIAVIStream_9(ptr, lStart, lSamples, lpBuffer, cbBuffer, dwFlags, plSampWritten, plBytesWritten))
    fun Write(lStart: Int, lSamples: Int, lpBuffer: CValuesRef<*>?, cbBuffer: Int, dwFlags: UInt, plSampWritten: CValuesRef<*>?, plBytesWritten: CValuesRef<*>?): Int = memScoped { Write(lStart, lSamples, lpBuffer?.getPointer(this), cbBuffer, dwFlags, plSampWritten?.getPointer(this), plBytesWritten?.getPointer(this)) }
    fun Delete(lStart: Int, lSamples: Int): Int = checkHresult(abiIAVIStream_10(ptr, lStart, lSamples))
    fun ReadData(fcc: UInt, lp: CPointer<*>?, lpcb: CPointer<*>?): Int = checkHresult(abiIAVIStream_11(ptr, fcc, lp, lpcb))
    fun ReadData(fcc: UInt, lp: CValuesRef<*>?, lpcb: CValuesRef<*>?): Int = memScoped { ReadData(fcc, lp?.getPointer(this), lpcb?.getPointer(this)) }
    fun WriteData(fcc: UInt, lp: CPointer<*>?, cb: Int): Int = checkHresult(abiIAVIStream_12(ptr, fcc, lp, cb))
    fun WriteData(fcc: UInt, lp: CValuesRef<*>?, cb: Int): Int = memScoped { WriteData(fcc, lp?.getPointer(this), cb) }
    fun SetInfo(lpInfo: CPointer<*>?, cbInfo: Int): Int = checkHresult(abiIAVIStream_13(ptr, lpInfo, cbInfo))
    fun SetInfo(lpInfo: CValuesRef<*>?, cbInfo: Int): Int = memScoped { SetInfo(lpInfo?.getPointer(this), cbInfo) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20021u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IAVIStreamImpl {
    fun Create(lParam1: Long, lParam2: Long): Int
    fun Info(psi: COpaquePointer?, lSize: Int): Int
    fun FindSample(lPos: Int, lFlags: Int): Int
    fun ReadFormat(lPos: Int, lpFormat: COpaquePointer?, lpcbFormat: COpaquePointer?): Int
    fun SetFormat(lPos: Int, lpFormat: COpaquePointer?, cbFormat: Int): Int
    fun Read(lStart: Int, lSamples: Int, lpBuffer: COpaquePointer?, cbBuffer: Int, plBytes: COpaquePointer?, plSamples: COpaquePointer?): Int
    fun Write(lStart: Int, lSamples: Int, lpBuffer: COpaquePointer?, cbBuffer: Int, dwFlags: UInt, plSampWritten: COpaquePointer?, plBytesWritten: COpaquePointer?): Int
    fun Delete(lStart: Int, lSamples: Int): Int
    fun ReadData(fcc: UInt, lp: COpaquePointer?, lpcb: COpaquePointer?): Int
    fun WriteData(fcc: UInt, lp: COpaquePointer?, cb: Int): Int
    fun SetInfo(lpInfo: COpaquePointer?, cbInfo: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20021u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x20021u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Long, a1: Long -> implemented(self) { (it as IAVIStreamImpl).Create(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IAVIStreamImpl).Info(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IAVIStreamImpl).FindSample(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAVIStreamImpl).ReadFormat(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IAVIStreamImpl).SetFormat(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IAVIStreamImpl).Read(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: Int, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IAVIStreamImpl).Write(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IAVIStreamImpl).Delete(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAVIStreamImpl).ReadData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IAVIStreamImpl).WriteData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IAVIStreamImpl).SetInfo(a0, a1) } },
            ))
        }
    }
}

private fun abiIAVIStreaming_3(self: COpaquePointer?, a0: Int, a1: Int, a2: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(self), a0, a1, a2)

private fun abiIAVIStreaming_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IAVIStreaming(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Begin(lStart: Int, lEnd: Int, lRate: Int): Int = checkHresult(abiIAVIStreaming_3(ptr, lStart, lEnd, lRate))
    fun End(): Int = checkHresult(abiIAVIStreaming_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20022u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IAVIStreamingImpl {
    fun Begin(lStart: Int, lEnd: Int, lRate: Int): Int
    fun End(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20022u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x20022u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int -> implemented(self) { (it as IAVIStreamingImpl).Begin(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAVIStreamingImpl).End() } },
            ))
        }
    }
}

class ICCOMPRESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var dwFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpbiOutput: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpOutput: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpbiInput: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lpInput: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var lpckid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var lpdwFlags: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var lFrameNum: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var dwFrameSize: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var dwQuality: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var lpbiPrev: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var lpPrev: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

class ICCOMPRESSFRAMES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var dwFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpbiOutput: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lOutput: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var lpbiInput: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lInput: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var lStartFrame: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var lFrameCount: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var lQuality: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var lDataRate: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
    var lKeyRate: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var dwRate: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var dwScale: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var dwOverheadPerFrame: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var dwReserved2: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var GetData: Long
        get() = memberAt<LongVar>(80L).value
        set(value) {
            memberAt<LongVar>(80L).value = value
        }
    var PutData: Long
        get() = memberAt<LongVar>(88L).value
        set(value) {
            memberAt<LongVar>(88L).value = value
        }
}

class ICDECOMPRESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var dwFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpbiInput: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpInput: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpbiOutput: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lpOutput: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var ckid: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

class ICDECOMPRESSEX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var dwFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpbiSrc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpSrc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpbiDst: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lpDst: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var xDst: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var yDst: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var dxDst: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var dyDst: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
    var xSrc: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var ySrc: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
    var dxSrc: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
    var dySrc: Int
        get() = memberAt<IntVar>(68L).value
        set(value) {
            memberAt<IntVar>(68L).value = value
        }
}

class ICDRAW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var dwFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpFormat: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cbData: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var lTime: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
}

class ICDRAWBEGIN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var dwFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hpal: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hwnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var hdc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var xDst: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var yDst: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var dxDst: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var dyDst: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var lpbi: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var xSrc: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var ySrc: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
    var dxSrc: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
    var dySrc: Int
        get() = memberAt<IntVar>(68L).value
        set(value) {
            memberAt<IntVar>(68L).value = value
        }
    var dwRate: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var dwScale: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
}

class ICDRAWSUGGEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var lpbiIn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var lpbiSuggest: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dxSrc: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var dySrc: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var dxDst: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var dyDst: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var hicDecompressor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class ICINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(568, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fccType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var fccHandler: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwVersion: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwVersionICM: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val szName: CPointer<UShortVar> get() = arrayMemberAt(24L)
    val szDescription: CPointer<UShortVar> get() = arrayMemberAt(56L)
    val szDriver: CPointer<UShortVar> get() = arrayMemberAt(312L)
}

class ICOPEN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fccType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var fccHandler: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwVersion: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwError: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var pV1Reserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pV2Reserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var dnDevNode: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
}

class ICPALETTE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var dwFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var iStart: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var iLen: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var lppe: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class ICSETSTATUSPROC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var dwFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var Status: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
}

private fun abiIGetFrame_3(self: COpaquePointer?, a0: Int): COpaquePointer? = method(self, 3).toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(self), a0).toCPointer<COpaque>()

private fun abiIGetFrame_4(self: COpaquePointer?, a0: Int, a1: Int, a2: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(self), a0, a1, a2)

private fun abiIGetFrame_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIGetFrame_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: Int, a4: Int, a5: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3, a4, a5)

open class IGetFrame(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetFrame(lPos: Int): COpaquePointer? = abiIGetFrame_3(ptr, lPos)
    fun Begin(lStart: Int, lEnd: Int, lRate: Int): Int = checkHresult(abiIGetFrame_4(ptr, lStart, lEnd, lRate))
    fun End(): Int = checkHresult(abiIGetFrame_5(ptr))
    fun SetFormat(lpbi: CPointer<*>?, lpBits: CPointer<*>?, x: Int, y: Int, dx: Int, dy: Int): Int = checkHresult(abiIGetFrame_6(ptr, lpbi, lpBits, x, y, dx, dy))
    fun SetFormat(lpbi: CValuesRef<*>?, lpBits: CValuesRef<*>?, x: Int, y: Int, dx: Int, dy: Int): Int = memScoped { SetFormat(lpbi?.getPointer(this), lpBits?.getPointer(this), x, y, dx, dy) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20023u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IGetFrameImpl {
    fun Begin(lStart: Int, lEnd: Int, lRate: Int): Int
    fun End(): Int
    fun SetFormat(lpbi: COpaquePointer?, lpBits: COpaquePointer?, x: Int, y: Int, dx: Int, dy: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20023u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x20023u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int -> implemented(self) { (it as IGetFrameImpl).Begin(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IGetFrameImpl).End() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: Int, a4: Int, a5: Int -> implemented(self) { (it as IGetFrameImpl).SetFormat(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

class IMAADPCMWAVEFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    val wfx: windows.win32.media.audio.WAVEFORMATEX get() = memberAt(0L)
    var wSamplesPerBlock: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
}

class JOYCAPS2A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(452, 1)

    var wMid: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wPid: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val szPname: CPointer<ByteVar> get() = arrayMemberAt(4L)
    var wXmin: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var wXmax: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var wYmin: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var wYmax: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var wZmin: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var wZmax: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var wNumButtons: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var wPeriodMin: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var wPeriodMax: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var wRmin: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var wRmax: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var wUmin: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var wUmax: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var wVmin: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var wVmax: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var wCaps: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var wMaxAxes: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    var wNumAxes: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var wMaxButtons: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    val szRegKey: CPointer<ByteVar> get() = arrayMemberAt(112L)
    val szOEMVxD: CPointer<ByteVar> get() = arrayMemberAt(144L)
    val ManufacturerGuid: GUID get() = memberAt(404L)
    val ProductGuid: GUID get() = memberAt(420L)
    val NameGuid: GUID get() = memberAt(436L)
}

class JOYCAPS2W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(776, 1)

    var wMid: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wPid: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val szPname: CPointer<UShortVar> get() = arrayMemberAt(4L)
    var wXmin: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var wXmax: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var wYmin: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var wYmax: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var wZmin: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var wZmax: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var wNumButtons: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var wPeriodMin: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var wPeriodMax: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    var wRmin: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var wRmax: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var wUmin: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var wUmax: UInt
        get() = memberAt<UIntVar>(116L).value
        set(value) {
            memberAt<UIntVar>(116L).value = value
        }
    var wVmin: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var wVmax: UInt
        get() = memberAt<UIntVar>(124L).value
        set(value) {
            memberAt<UIntVar>(124L).value = value
        }
    var wCaps: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    var wMaxAxes: UInt
        get() = memberAt<UIntVar>(132L).value
        set(value) {
            memberAt<UIntVar>(132L).value = value
        }
    var wNumAxes: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    var wMaxButtons: UInt
        get() = memberAt<UIntVar>(140L).value
        set(value) {
            memberAt<UIntVar>(140L).value = value
        }
    val szRegKey: CPointer<UShortVar> get() = arrayMemberAt(144L)
    val szOEMVxD: CPointer<UShortVar> get() = arrayMemberAt(208L)
    val ManufacturerGuid: GUID get() = memberAt(728L)
    val ProductGuid: GUID get() = memberAt(744L)
    val NameGuid: GUID get() = memberAt(760L)
}

class JOYCAPSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(404, 1)

    var wMid: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wPid: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val szPname: CPointer<ByteVar> get() = arrayMemberAt(4L)
    var wXmin: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var wXmax: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var wYmin: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var wYmax: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var wZmin: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var wZmax: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var wNumButtons: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var wPeriodMin: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var wPeriodMax: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var wRmin: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var wRmax: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var wUmin: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var wUmax: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var wVmin: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var wVmax: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var wCaps: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var wMaxAxes: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    var wNumAxes: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var wMaxButtons: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    val szRegKey: CPointer<ByteVar> get() = arrayMemberAt(112L)
    val szOEMVxD: CPointer<ByteVar> get() = arrayMemberAt(144L)
}

class JOYCAPSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(728, 1)

    var wMid: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wPid: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val szPname: CPointer<UShortVar> get() = arrayMemberAt(4L)
    var wXmin: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var wXmax: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var wYmin: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var wYmax: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var wZmin: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var wZmax: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var wNumButtons: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var wPeriodMin: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var wPeriodMax: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    var wRmin: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var wRmax: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var wUmin: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var wUmax: UInt
        get() = memberAt<UIntVar>(116L).value
        set(value) {
            memberAt<UIntVar>(116L).value = value
        }
    var wVmin: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var wVmax: UInt
        get() = memberAt<UIntVar>(124L).value
        set(value) {
            memberAt<UIntVar>(124L).value = value
        }
    var wCaps: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    var wMaxAxes: UInt
        get() = memberAt<UIntVar>(132L).value
        set(value) {
            memberAt<UIntVar>(132L).value = value
        }
    var wNumAxes: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    var wMaxButtons: UInt
        get() = memberAt<UIntVar>(140L).value
        set(value) {
            memberAt<UIntVar>(140L).value = value
        }
    val szRegKey: CPointer<UShortVar> get() = arrayMemberAt(144L)
    val szOEMVxD: CPointer<UShortVar> get() = arrayMemberAt(208L)
}

class JOYINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    var wXpos: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var wYpos: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var wZpos: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var wButtons: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class JOYINFOEX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(52, 1)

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
    var dwXpos: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwYpos: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwZpos: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwRpos: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwUpos: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwVpos: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwButtons: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwButtonNumber: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var dwPOV: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwReserved1: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var dwReserved2: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
}

class JPEGINFOHEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 1)

    var JPEGSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var JPEGProcess: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var JPEGColorSpaceID: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var JPEGBitsPerSample: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var JPEGHSubSampling: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var JPEGVSubSampling: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

val KSDATAFORMAT_SUBTYPE_IEEE_FLOAT: CValue<GUID> get() = guidOf(0x3u, 0x0u, 0x10u, 0x800000aa00389b71uL)

class MCI_ANIM_OPEN_PARMSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var wDeviceID: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var lpstrDeviceType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(12L).value
        set(value) {
            memberAt<COpaquePointerVar>(12L).value = value
        }
    var lpstrElementName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(20L).value
        set(value) {
            memberAt<COpaquePointerVar>(20L).value = value
        }
    var lpstrAlias: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(28L).value
        set(value) {
            memberAt<COpaquePointerVar>(28L).value = value
        }
    var dwStyle: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var hWndParent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class MCI_ANIM_OPEN_PARMSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var wDeviceID: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var lpstrDeviceType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(12L).value
        set(value) {
            memberAt<COpaquePointerVar>(12L).value = value
        }
    var lpstrElementName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(20L).value
        set(value) {
            memberAt<COpaquePointerVar>(20L).value = value
        }
    var lpstrAlias: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(28L).value
        set(value) {
            memberAt<COpaquePointerVar>(28L).value = value
        }
    var dwStyle: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var hWndParent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class MCI_ANIM_PLAY_PARMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var dwFrom: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwTo: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwSpeed: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class MCI_ANIM_RECT_PARMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    val rc: platform.windows.RECT get() = memberAt(8L)
}

class MCI_ANIM_STEP_PARMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var dwFrames: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MCI_ANIM_UPDATE_PARMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    val rc: platform.windows.RECT get() = memberAt(8L)
    var hDC: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class MCI_ANIM_WINDOW_PARMSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var hWnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var nCmdShow: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var lpstrText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(20L).value
        set(value) {
            memberAt<COpaquePointerVar>(20L).value = value
        }
}

class MCI_ANIM_WINDOW_PARMSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var hWnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var nCmdShow: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var lpstrText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(20L).value
        set(value) {
            memberAt<COpaquePointerVar>(20L).value = value
        }
}

class MCI_BREAK_PARMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var nVirtKey: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var hwndBreak: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(12L).value
        set(value) {
            memberAt<COpaquePointerVar>(12L).value = value
        }
}

class MCI_DGV_CAPTURE_PARMSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var lpstrFileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val rc: platform.windows.RECT get() = memberAt(16L)
}

class MCI_DGV_CAPTURE_PARMSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var lpstrFileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val rc: platform.windows.RECT get() = memberAt(16L)
}

class MCI_DGV_COPY_PARMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var dwFrom: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwTo: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val rc: platform.windows.RECT get() = memberAt(16L)
    var dwAudioStream: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwVideoStream: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

class MCI_DGV_CUE_PARMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var dwTo: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MCI_DGV_CUT_PARMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var dwFrom: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwTo: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val rc: platform.windows.RECT get() = memberAt(16L)
    var dwAudioStream: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwVideoStream: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

class MCI_DGV_DELETE_PARMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var dwFrom: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwTo: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val rc: platform.windows.RECT get() = memberAt(16L)
    var dwAudioStream: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwVideoStream: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

class MCI_DGV_INFO_PARMSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var lpstrReturn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwRetSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwItem: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class MCI_DGV_INFO_PARMSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var lpstrReturn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwRetSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwItem: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class MCI_DGV_LIST_PARMSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var lpstrReturn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwLength: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwNumber: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwItem: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var lpstrAlgorithm: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(28L).value
        set(value) {
            memberAt<COpaquePointerVar>(28L).value = value
        }
}

class MCI_DGV_LIST_PARMSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var lpstrReturn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwLength: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwNumber: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwItem: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var lpstrAlgorithm: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(28L).value
        set(value) {
            memberAt<COpaquePointerVar>(28L).value = value
        }
}

class MCI_DGV_MONITOR_PARMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var dwSource: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwMethod: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class MCI_DGV_OPEN_PARMSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var wDeviceID: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var lpstrDeviceType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(12L).value
        set(value) {
            memberAt<COpaquePointerVar>(12L).value = value
        }
    var lpstrElementName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(20L).value
        set(value) {
            memberAt<COpaquePointerVar>(20L).value = value
        }
    var lpstrAlias: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(28L).value
        set(value) {
            memberAt<COpaquePointerVar>(28L).value = value
        }
    var dwStyle: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var hWndParent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class MCI_DGV_OPEN_PARMSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var wDeviceID: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var lpstrDeviceType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(12L).value
        set(value) {
            memberAt<COpaquePointerVar>(12L).value = value
        }
    var lpstrElementName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(20L).value
        set(value) {
            memberAt<COpaquePointerVar>(20L).value = value
        }
    var lpstrAlias: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(28L).value
        set(value) {
            memberAt<COpaquePointerVar>(28L).value = value
        }
    var dwStyle: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var hWndParent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class MCI_DGV_PASTE_PARMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var dwTo: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val rc: platform.windows.RECT get() = memberAt(12L)
    var dwAudioStream: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwVideoStream: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class MCI_DGV_QUALITY_PARMSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var dwItem: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var lpstrName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(12L).value
        set(value) {
            memberAt<COpaquePointerVar>(12L).value = value
        }
    var lpstrAlgorithm: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwHandle: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class MCI_DGV_QUALITY_PARMSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var dwItem: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var lpstrName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(12L).value
        set(value) {
            memberAt<COpaquePointerVar>(12L).value = value
        }
    var lpstrAlgorithm: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwHandle: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class MCI_DGV_RECORD_PARMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var dwFrom: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwTo: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val rc: platform.windows.RECT get() = memberAt(16L)
    var dwAudioStream: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwVideoStream: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

class MCI_DGV_RECT_PARMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    val rc: platform.windows.RECT get() = memberAt(8L)
}

class MCI_DGV_RESERVE_PARMSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var lpstrPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class MCI_DGV_RESERVE_PARMSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var lpstrPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class MCI_DGV_RESTORE_PARMSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var lpstrFileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val rc: platform.windows.RECT get() = memberAt(16L)
}

class MCI_DGV_RESTORE_PARMSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var lpstrFileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val rc: platform.windows.RECT get() = memberAt(16L)
}

class MCI_DGV_SAVE_PARMSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var lpstrFileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val rc: platform.windows.RECT get() = memberAt(16L)
}

class MCI_DGV_SAVE_PARMSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var lpstrFileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val rc: platform.windows.RECT get() = memberAt(16L)
}

class MCI_DGV_SETAUDIO_PARMSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var dwItem: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwValue: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwOver: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var lpstrAlgorithm: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(20L).value
        set(value) {
            memberAt<COpaquePointerVar>(20L).value = value
        }
    var lpstrQuality: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(28L).value
        set(value) {
            memberAt<COpaquePointerVar>(28L).value = value
        }
}

class MCI_DGV_SETAUDIO_PARMSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var dwItem: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwValue: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwOver: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var lpstrAlgorithm: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(20L).value
        set(value) {
            memberAt<COpaquePointerVar>(20L).value = value
        }
    var lpstrQuality: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(28L).value
        set(value) {
            memberAt<COpaquePointerVar>(28L).value = value
        }
}

class MCI_DGV_SETVIDEO_PARMSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var dwItem: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwValue: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwOver: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var lpstrAlgorithm: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(20L).value
        set(value) {
            memberAt<COpaquePointerVar>(20L).value = value
        }
    var lpstrQuality: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(28L).value
        set(value) {
            memberAt<COpaquePointerVar>(28L).value = value
        }
    var dwSourceNumber: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

class MCI_DGV_SETVIDEO_PARMSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var dwItem: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwValue: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwOver: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var lpstrAlgorithm: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(20L).value
        set(value) {
            memberAt<COpaquePointerVar>(20L).value = value
        }
    var lpstrQuality: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(28L).value
        set(value) {
            memberAt<COpaquePointerVar>(28L).value = value
        }
    var dwSourceNumber: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

class MCI_DGV_SET_PARMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var dwTimeFormat: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwAudio: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwFileFormat: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwSpeed: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class MCI_DGV_SIGNAL_PARMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var dwPosition: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwPeriod: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwUserParm: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class MCI_DGV_STATUS_PARMSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var dwReturn: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var dwItem: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwTrack: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var lpstrDrive: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwReference: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class MCI_DGV_STATUS_PARMSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var dwReturn: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var dwItem: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwTrack: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var lpstrDrive: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwReference: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class MCI_DGV_STEP_PARMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var dwFrames: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MCI_DGV_UPDATE_PARMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    val rc: platform.windows.RECT get() = memberAt(8L)
    var hDC: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class MCI_DGV_WINDOW_PARMSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var hWnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var nCmdShow: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var lpstrText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(20L).value
        set(value) {
            memberAt<COpaquePointerVar>(20L).value = value
        }
}

class MCI_DGV_WINDOW_PARMSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var hWnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var nCmdShow: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var lpstrText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(20L).value
        set(value) {
            memberAt<COpaquePointerVar>(20L).value = value
        }
}

class MCI_GENERIC_PARMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class MCI_GETDEVCAPS_PARMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var dwReturn: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwItem: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class MCI_INFO_PARMSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var lpstrReturn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwRetSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class MCI_INFO_PARMSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var lpstrReturn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwRetSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class MCI_LOAD_PARMSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var lpfilename: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class MCI_LOAD_PARMSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var lpfilename: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class MCI_OPEN_DRIVER_PARMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    var wDeviceID: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpstrParams: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(4L).value
        set(value) {
            memberAt<COpaquePointerVar>(4L).value = value
        }
    var wCustomCommandTable: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var wType: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class MCI_OPEN_PARMSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var wDeviceID: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var lpstrDeviceType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(12L).value
        set(value) {
            memberAt<COpaquePointerVar>(12L).value = value
        }
    var lpstrElementName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(20L).value
        set(value) {
            memberAt<COpaquePointerVar>(20L).value = value
        }
    var lpstrAlias: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(28L).value
        set(value) {
            memberAt<COpaquePointerVar>(28L).value = value
        }
}

class MCI_OPEN_PARMSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var wDeviceID: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var lpstrDeviceType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(12L).value
        set(value) {
            memberAt<COpaquePointerVar>(12L).value = value
        }
    var lpstrElementName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(20L).value
        set(value) {
            memberAt<COpaquePointerVar>(20L).value = value
        }
    var lpstrAlias: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(28L).value
        set(value) {
            memberAt<COpaquePointerVar>(28L).value = value
        }
}

class MCI_OVLY_LOAD_PARMSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var lpfilename: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val rc: platform.windows.RECT get() = memberAt(16L)
}

class MCI_OVLY_LOAD_PARMSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var lpfilename: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val rc: platform.windows.RECT get() = memberAt(16L)
}

class MCI_OVLY_OPEN_PARMSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var wDeviceID: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var lpstrDeviceType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(12L).value
        set(value) {
            memberAt<COpaquePointerVar>(12L).value = value
        }
    var lpstrElementName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(20L).value
        set(value) {
            memberAt<COpaquePointerVar>(20L).value = value
        }
    var lpstrAlias: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(28L).value
        set(value) {
            memberAt<COpaquePointerVar>(28L).value = value
        }
    var dwStyle: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var hWndParent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class MCI_OVLY_OPEN_PARMSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var wDeviceID: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var lpstrDeviceType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(12L).value
        set(value) {
            memberAt<COpaquePointerVar>(12L).value = value
        }
    var lpstrElementName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(20L).value
        set(value) {
            memberAt<COpaquePointerVar>(20L).value = value
        }
    var lpstrAlias: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(28L).value
        set(value) {
            memberAt<COpaquePointerVar>(28L).value = value
        }
    var dwStyle: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var hWndParent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class MCI_OVLY_RECT_PARMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    val rc: platform.windows.RECT get() = memberAt(8L)
}

class MCI_OVLY_SAVE_PARMSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var lpfilename: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val rc: platform.windows.RECT get() = memberAt(16L)
}

class MCI_OVLY_SAVE_PARMSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var lpfilename: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val rc: platform.windows.RECT get() = memberAt(16L)
}

class MCI_OVLY_WINDOW_PARMSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var hWnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var nCmdShow: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var lpstrText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(20L).value
        set(value) {
            memberAt<COpaquePointerVar>(20L).value = value
        }
}

class MCI_OVLY_WINDOW_PARMSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var hWnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var nCmdShow: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var lpstrText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(20L).value
        set(value) {
            memberAt<COpaquePointerVar>(20L).value = value
        }
}

class MCI_PLAY_PARMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var dwFrom: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwTo: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class MCI_RECORD_PARMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var dwFrom: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwTo: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class MCI_SAVE_PARMSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var lpfilename: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class MCI_SAVE_PARMSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var lpfilename: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class MCI_SEEK_PARMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var dwTo: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MCI_SEQ_SET_PARMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var dwTimeFormat: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwAudio: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwTempo: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwPort: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwSlave: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwMaster: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwOffset: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class MCI_SET_PARMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var dwTimeFormat: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwAudio: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class MCI_STATUS_PARMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var dwReturn: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var dwItem: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwTrack: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class MCI_SYSINFO_PARMSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var lpstrReturn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwRetSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwNumber: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var wDeviceType: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class MCI_SYSINFO_PARMSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var lpstrReturn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwRetSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwNumber: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var wDeviceType: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class MCI_VD_ESCAPE_PARMSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var lpstrCommand: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class MCI_VD_ESCAPE_PARMSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var lpstrCommand: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class MCI_VD_PLAY_PARMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var dwFrom: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwTo: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwSpeed: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class MCI_VD_STEP_PARMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var dwFrames: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MCI_WAVE_DELETE_PARMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var dwFrom: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwTo: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class MCI_WAVE_OPEN_PARMSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var wDeviceID: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var lpstrDeviceType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(12L).value
        set(value) {
            memberAt<COpaquePointerVar>(12L).value = value
        }
    var lpstrElementName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(20L).value
        set(value) {
            memberAt<COpaquePointerVar>(20L).value = value
        }
    var lpstrAlias: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(28L).value
        set(value) {
            memberAt<COpaquePointerVar>(28L).value = value
        }
    var dwBufferSeconds: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

class MCI_WAVE_OPEN_PARMSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var wDeviceID: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var lpstrDeviceType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(12L).value
        set(value) {
            memberAt<COpaquePointerVar>(12L).value = value
        }
    var lpstrElementName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(20L).value
        set(value) {
            memberAt<COpaquePointerVar>(20L).value = value
        }
    var lpstrAlias: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(28L).value
        set(value) {
            memberAt<COpaquePointerVar>(28L).value = value
        }
    var dwBufferSeconds: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

class MCI_WAVE_SET_PARMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 1)

    var dwCallback: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var dwTimeFormat: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwAudio: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var wInput: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var wOutput: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var wFormatTag: UShort
        get() = memberAt<UShortVar>(24L).value
        set(value) {
            memberAt<UShortVar>(24L).value = value
        }
    var wReserved2: UShort
        get() = memberAt<UShortVar>(26L).value
        set(value) {
            memberAt<UShortVar>(26L).value = value
        }
    var nChannels: UShort
        get() = memberAt<UShortVar>(28L).value
        set(value) {
            memberAt<UShortVar>(28L).value = value
        }
    var wReserved3: UShort
        get() = memberAt<UShortVar>(30L).value
        set(value) {
            memberAt<UShortVar>(30L).value = value
        }
    var nSamplesPerSec: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var nAvgBytesPerSec: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var nBlockAlign: UShort
        get() = memberAt<UShortVar>(40L).value
        set(value) {
            memberAt<UShortVar>(40L).value = value
        }
    var wReserved4: UShort
        get() = memberAt<UShortVar>(42L).value
        set(value) {
            memberAt<UShortVar>(42L).value = value
        }
    var wBitsPerSample: UShort
        get() = memberAt<UShortVar>(44L).value
        set(value) {
            memberAt<UShortVar>(44L).value = value
        }
    var wReserved5: UShort
        get() = memberAt<UShortVar>(46L).value
        set(value) {
            memberAt<UShortVar>(46L).value = value
        }
}

class MEDIASPACEADPCMWAVEFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    val wfx: windows.win32.media.audio.WAVEFORMATEX get() = memberAt(0L)
    var wRevision: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
}

class MIDIOPENSTRMID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 1)

    var dwStreamID: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var uDeviceID: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class MIXEROPENDESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 1)

    var hmx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pReserved0: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwCallback: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var dwInstance: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var dnDevNode: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
}

class MMCKINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    var ckid: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cksize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var fccType: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwDataOffset: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class MMIOINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(100, 1)

    var dwFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fccIOProc: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pIOProc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var wErrorRet: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var htask: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(20L).value
        set(value) {
            memberAt<COpaquePointerVar>(20L).value = value
        }
    var cchBuffer: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var pchBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pchNext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pchEndRead: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pchEndWrite: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var lBufOffset: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
    var lDiskOffset: Int
        get() = memberAt<IntVar>(68L).value
        set(value) {
            memberAt<IntVar>(68L).value = value
        }
    val adwInfo: CPointer<UIntVar> get() = arrayMemberAt(72L)
    var dwReserved1: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var dwReserved2: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var hmmio: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(92L).value
        set(value) {
            memberAt<COpaquePointerVar>(92L).value = value
        }
}

class MSAUDIO1WAVEFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(22, 1)

    val wfx: windows.win32.media.audio.WAVEFORMATEX get() = memberAt(0L)
    var wSamplesPerBlock: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    var wEncodeOptions: UShort
        get() = memberAt<UShortVar>(20L).value
        set(value) {
            memberAt<UShortVar>(20L).value = value
        }
}

class NMS_VBXADPCMWAVEFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    val wfx: windows.win32.media.audio.WAVEFORMATEX get() = memberAt(0L)
    var wSamplesPerBlock: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
}

class OLIADPCMWAVEFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(18, 1)

    val wfx: windows.win32.media.audio.WAVEFORMATEX get() = memberAt(0L)
}

class OLICELPWAVEFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(18, 1)

    val wfx: windows.win32.media.audio.WAVEFORMATEX get() = memberAt(0L)
}

class OLIGSMWAVEFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(18, 1)

    val wfx: windows.win32.media.audio.WAVEFORMATEX get() = memberAt(0L)
}

class OLIOPRWAVEFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(18, 1)

    val wfx: windows.win32.media.audio.WAVEFORMATEX get() = memberAt(0L)
}

class OLISBCWAVEFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(18, 1)

    val wfx: windows.win32.media.audio.WAVEFORMATEX get() = memberAt(0L)
}

class SIERRAADPCMWAVEFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    val wfx: windows.win32.media.audio.WAVEFORMATEX get() = memberAt(0L)
    var wRevision: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
}

class SONARCWAVEFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    val wfx: windows.win32.media.audio.WAVEFORMATEX get() = memberAt(0L)
    var wCompType: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
}

class TIMEREVENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    var wDelay: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wResolution: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var lpFunction: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(4L).value
        set(value) {
            memberAt<COpaquePointerVar>(4L).value = value
        }
    var dwUser: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var wFlags: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var wReserved1: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
}

class TRUESPEECHWAVEFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(50, 1)

    val wfx: windows.win32.media.audio.WAVEFORMATEX get() = memberAt(0L)
    var wRevision: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    var nSamplesPerBlock: UShort
        get() = memberAt<UShortVar>(20L).value
        set(value) {
            memberAt<UShortVar>(20L).value = value
        }
    val abReserved: CPointer<UByteVar> get() = arrayMemberAt(22L)
}

class VIDEOHDR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var lpData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwBufferLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwBytesUsed: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwTimeCaptured: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwUser: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    val dwReserved: CPointer<ULongVar> get() = arrayMemberAt(40L)
}

class WAVEOPENDESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 1)

    var hWave: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var lpFormat: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwCallback: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var dwInstance: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var uMappedDeviceID: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dnDevNode: ULong
        get() = memberAt<ULongVar>(36L).value
        set(value) {
            memberAt<ULongVar>(36L).value = value
        }
}

class WMAUDIO2WAVEFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 1)

    val wfx: windows.win32.media.audio.WAVEFORMATEX get() = memberAt(0L)
    var dwSamplesPerBlock: UInt
        get() = memberAt<UIntVar>(18L).value
        set(value) {
            memberAt<UIntVar>(18L).value = value
        }
    var wEncodeOptions: UShort
        get() = memberAt<UShortVar>(22L).value
        set(value) {
            memberAt<UShortVar>(22L).value = value
        }
    var dwSuperBlockAlign: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class WMAUDIO3WAVEFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 1)

    val wfx: windows.win32.media.audio.WAVEFORMATEX get() = memberAt(0L)
    var wValidBitsPerSample: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    var dwChannelMask: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwReserved1: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwReserved2: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var wEncodeOptions: UShort
        get() = memberAt<UShortVar>(32L).value
        set(value) {
            memberAt<UShortVar>(32L).value = value
        }
    var wReserved3: UShort
        get() = memberAt<UShortVar>(34L).value
        set(value) {
            memberAt<UShortVar>(34L).value = value
        }
}

class YAMAHA_ADPCMWAVEFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(18, 1)

    val wfx: windows.win32.media.audio.WAVEFORMATEX get() = memberAt(0L)
}

class s_RIFFWAVE_inst(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(7, 1)

    var bUnshiftedNote: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var chFineTune: Byte
        get() = memberAt<ByteVar>(1L).value
        set(value) {
            memberAt<ByteVar>(1L).value = value
        }
    var chGain: Byte
        get() = memberAt<ByteVar>(2L).value
        set(value) {
            memberAt<ByteVar>(2L).value = value
        }
    var bLowNote: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var bHighNote: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var bLowVelocity: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var bHighVelocity: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
}

