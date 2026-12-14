@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.devices.cdrom

import kotlinx.cinterop.*
import windows.runtime.*

const val IOCTL_CDROM_BASE: Int = 2

const val IOCTL_CDROM_UNLOAD_DRIVER: UInt = 0x25008u

const val IOCTL_CDROM_READ_TOC: UInt = 0x24000u

const val IOCTL_CDROM_SEEK_AUDIO_MSF: UInt = 0x24004u

const val IOCTL_CDROM_STOP_AUDIO: UInt = 0x24008u

const val IOCTL_CDROM_PAUSE_AUDIO: UInt = 0x2400cu

const val IOCTL_CDROM_RESUME_AUDIO: UInt = 0x24010u

const val IOCTL_CDROM_GET_VOLUME: UInt = 0x24014u

const val IOCTL_CDROM_PLAY_AUDIO_MSF: UInt = 0x24018u

const val IOCTL_CDROM_SET_VOLUME: UInt = 0x24028u

const val IOCTL_CDROM_READ_Q_CHANNEL: UInt = 0x2402cu

const val IOCTL_CDROM_GET_CONTROL: UInt = 0x24034u

const val OBSOLETE_IOCTL_CDROM_GET_CONTROL: UInt = 0x24034u

const val IOCTL_CDROM_GET_LAST_SESSION: UInt = 0x24038u

const val IOCTL_CDROM_RAW_READ: UInt = 0x2403eu

const val IOCTL_CDROM_DISK_TYPE: UInt = 0x20040u

const val IOCTL_CDROM_GET_DRIVE_GEOMETRY: UInt = 0x2404cu

const val IOCTL_CDROM_GET_DRIVE_GEOMETRY_EX: UInt = 0x24050u

const val IOCTL_CDROM_READ_TOC_EX: UInt = 0x24054u

const val IOCTL_CDROM_GET_CONFIGURATION: UInt = 0x24058u

const val IOCTL_CDROM_EXCLUSIVE_ACCESS: UInt = 0x2c05cu

const val IOCTL_CDROM_SET_SPEED: UInt = 0x24060u

const val IOCTL_CDROM_GET_INQUIRY_DATA: UInt = 0x24064u

const val IOCTL_CDROM_ENABLE_STREAMING: UInt = 0x24068u

const val IOCTL_CDROM_SEND_OPC_INFORMATION: UInt = 0x2c06cu

const val IOCTL_CDROM_GET_PERFORMANCE: UInt = 0x24070u

const val IOCTL_CDROM_CHECK_VERIFY: UInt = 0x24800u

const val IOCTL_CDROM_MEDIA_REMOVAL: UInt = 0x24804u

const val IOCTL_CDROM_EJECT_MEDIA: UInt = 0x24808u

const val IOCTL_CDROM_LOAD_MEDIA: UInt = 0x2480cu

const val IOCTL_CDROM_RESERVE: UInt = 0x24810u

const val IOCTL_CDROM_RELEASE: UInt = 0x24814u

const val IOCTL_CDROM_FIND_NEW_DEVICES: UInt = 0x24818u

const val MINIMUM_CDROM_INQUIRY_SIZE: UInt = 0x24u

const val MAXIMUM_CDROM_INQUIRY_SIZE: UInt = 0x104u

const val IOCTL_CDROM_SIMBAD: UInt = 0x2400cu

const val MAXIMUM_NUMBER_TRACKS: UInt = 0x64u

const val MAXIMUM_CDROM_SIZE: UInt = 0x324u

const val MINIMUM_CDROM_READ_TOC_EX_SIZE: UInt = 0x2u

const val CDROM_READ_TOC_EX_FORMAT_TOC: UInt = 0x0u

const val CDROM_READ_TOC_EX_FORMAT_SESSION: UInt = 0x1u

const val CDROM_READ_TOC_EX_FORMAT_FULL_TOC: UInt = 0x2u

const val CDROM_READ_TOC_EX_FORMAT_PMA: UInt = 0x3u

const val CDROM_READ_TOC_EX_FORMAT_ATIP: UInt = 0x4u

const val CDROM_READ_TOC_EX_FORMAT_CDTEXT: UInt = 0x5u

const val CDROM_CD_TEXT_PACK_ALBUM_NAME: UInt = 0x80u

const val CDROM_CD_TEXT_PACK_PERFORMER: UInt = 0x81u

const val CDROM_CD_TEXT_PACK_SONGWRITER: UInt = 0x82u

const val CDROM_CD_TEXT_PACK_COMPOSER: UInt = 0x83u

const val CDROM_CD_TEXT_PACK_ARRANGER: UInt = 0x84u

const val CDROM_CD_TEXT_PACK_MESSAGES: UInt = 0x85u

const val CDROM_CD_TEXT_PACK_DISC_ID: UInt = 0x86u

const val CDROM_CD_TEXT_PACK_GENRE: UInt = 0x87u

const val CDROM_CD_TEXT_PACK_TOC_INFO: UInt = 0x88u

const val CDROM_CD_TEXT_PACK_TOC_INFO2: UInt = 0x89u

const val CDROM_CD_TEXT_PACK_UPC_EAN: UInt = 0x8eu

const val CDROM_CD_TEXT_PACK_SIZE_INFO: UInt = 0x8fu

const val CDROM_DISK_AUDIO_TRACK: UInt = 0x1u

const val CDROM_DISK_DATA_TRACK: UInt = 0x2u

const val IOCTL_CDROM_SUB_Q_CHANNEL: UInt = 0x0u

const val IOCTL_CDROM_CURRENT_POSITION: UInt = 0x1u

const val IOCTL_CDROM_MEDIA_CATALOG: UInt = 0x2u

const val IOCTL_CDROM_TRACK_ISRC: UInt = 0x3u

const val AUDIO_STATUS_NOT_SUPPORTED: UInt = 0x0u

const val AUDIO_STATUS_IN_PROGRESS: UInt = 0x11u

const val AUDIO_STATUS_PAUSED: UInt = 0x12u

const val AUDIO_STATUS_PLAY_COMPLETE: UInt = 0x13u

const val AUDIO_STATUS_PLAY_ERROR: UInt = 0x14u

const val AUDIO_STATUS_NO_STATUS: UInt = 0x15u

const val ADR_NO_MODE_INFORMATION: UInt = 0x0u

const val ADR_ENCODES_CURRENT_POSITION: UInt = 0x1u

const val ADR_ENCODES_MEDIA_CATALOG: UInt = 0x2u

const val ADR_ENCODES_ISRC: UInt = 0x3u

const val AUDIO_WITH_PREEMPHASIS: UInt = 0x1u

const val DIGITAL_COPY_PERMITTED: UInt = 0x2u

const val AUDIO_DATA_TRACK: UInt = 0x4u

const val TWO_FOUR_CHANNEL_AUDIO: UInt = 0x8u

const val CD_RAW_READ_C2_SIZE: UInt = 0x128u

const val CD_RAW_READ_SUBCODE_SIZE: UInt = 0x60u

const val CD_RAW_SECTOR_WITH_C2_SIZE: UInt = 0xa58u

const val CD_RAW_SECTOR_WITH_SUBCODE_SIZE: UInt = 0x990u

const val CDROM_EXCLUSIVE_CALLER_LENGTH: UInt = 0x40u

const val CDROM_LOCK_IGNORE_VOLUME: UInt = 0x1u

const val CDROM_NO_MEDIA_NOTIFICATIONS: UInt = 0x2u

const val CDROM_NOT_IN_EXCLUSIVE_MODE: UInt = 0x0u

const val CDROM_IN_EXCLUSIVE_MODE: UInt = 0x1u

class CDROM_DISK_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var DiskData: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class CDROM_EXCEPTION_PERFORMANCE_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 1)

    val Lba: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val Time: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class CDROM_EXCLUSIVE_ACCESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var RequestType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class CDROM_EXCLUSIVE_LOCK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 4)

    val Access: CDROM_EXCLUSIVE_ACCESS get() = memberAt(0L)
    val CallerName: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

class CDROM_EXCLUSIVE_LOCK_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(65, 1)

    var LockState: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val CallerName: CPointer<UByteVar> get() = arrayMemberAt(1L)
}

class CDROM_NOMINAL_PERFORMANCE_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    val StartLba: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val StartPerformance: CPointer<UByteVar> get() = arrayMemberAt(4L)
    val EndLba: CPointer<UByteVar> get() = arrayMemberAt(8L)
    val EndPerformance: CPointer<UByteVar> get() = arrayMemberAt(12L)
}

typealias CDROM_OPC_INFO_TYPE = Int

const val SimpleOpcInfo: Int = 1

typealias CDROM_PERFORMANCE_EXCEPTION_TYPE = Int

const val CdromNominalPerformance: Int = 1

const val CdromEntirePerformanceList: Int = 2

const val CdromPerformanceExceptionsOnly: Int = 3

class CDROM_PERFORMANCE_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(9, 1)

    val DataLength: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var _bitfield: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    val Reserved2: CPointer<UByteVar> get() = arrayMemberAt(5L)
    val Data: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

class CDROM_PERFORMANCE_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var RequestType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var PerformanceType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var Exceptions: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var Tolerance: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var StaringLba: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias CDROM_PERFORMANCE_REQUEST_TYPE = Int

const val CdromPerformanceRequest: Int = 1

const val CdromWriteSpeedRequest: Int = 2

typealias CDROM_PERFORMANCE_TOLERANCE_TYPE = Int

const val Cdrom10Nominal20Exceptions: Int = 1

typealias CDROM_PERFORMANCE_TYPE = Int

const val CdromReadPerformance: Int = 1

const val CdromWritePerformance: Int = 2

class CDROM_PLAY_AUDIO_MSF(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 1)

    var StartingM: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var StartingS: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var StartingF: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var EndingM: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var EndingS: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var EndingF: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
}

class CDROM_READ_TOC_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var _bitfield: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var SessionTrack: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Reserved2: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var Reserved3: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
}

class CDROM_SEEK_AUDIO_MSF(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(3, 1)

    var M: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var S: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var F: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
}

class CDROM_SET_SPEED(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var RequestType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ReadSpeed: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var WriteSpeed: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var RotationControl: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class CDROM_SET_STREAMING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    var RequestType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ReadSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ReadTime: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var WriteSize: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var WriteTime: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var StartLba: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var EndLba: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var RotationControl: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var RestoreDefaults: UByte
        get() = memberAt<UByteVar>(32L).value
        set(value) {
            memberAt<UByteVar>(32L).value = value
        }
    var SetExact: UByte
        get() = memberAt<UByteVar>(33L).value
        set(value) {
            memberAt<UByteVar>(33L).value = value
        }
    var RandomAccess: UByte
        get() = memberAt<UByteVar>(34L).value
        set(value) {
            memberAt<UByteVar>(34L).value = value
        }
    var Persistent: UByte
        get() = memberAt<UByteVar>(35L).value
        set(value) {
            memberAt<UByteVar>(35L).value = value
        }
}

class CDROM_SIMPLE_OPC_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var RequestType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Exclude0: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var Exclude1: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
}

typealias CDROM_SPEED_REQUEST = Int

const val CdromSetSpeed: Int = 0

const val CdromSetStreaming: Int = 1

class CDROM_STREAMING_CONTROL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var RequestType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class CDROM_SUB_Q_DATA_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    var Format: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Track: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
}

class CDROM_TOC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(804, 1)

    val Length: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var FirstTrack: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var LastTrack: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    val TrackData: CPointer<TRACK_DATA> get() = arrayMemberAt(4L)
}

class CDROM_TOC_ATIP_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 1)

    val Length: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var Reserved1: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var Reserved2: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    val Descriptors: CPointer<CDROM_TOC_ATIP_DATA_BLOCK> get() = arrayMemberAt(4L)
}

class CDROM_TOC_ATIP_DATA_BLOCK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 1)

    var _bitfield1: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var _bitfield2: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var _bitfield3: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var Reserved7: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    val LeadInMsf: CPointer<UByteVar> get() = arrayMemberAt(4L)
    var Reserved8: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    val LeadOutMsf: CPointer<UByteVar> get() = arrayMemberAt(8L)
    var Reserved9: UByte
        get() = memberAt<UByteVar>(11L).value
        set(value) {
            memberAt<UByteVar>(11L).value = value
        }
    val A1Values: CPointer<UByteVar> get() = arrayMemberAt(12L)
    var Reserved10: UByte
        get() = memberAt<UByteVar>(15L).value
        set(value) {
            memberAt<UByteVar>(15L).value = value
        }
    val A2Values: CPointer<UByteVar> get() = arrayMemberAt(16L)
    var Reserved11: UByte
        get() = memberAt<UByteVar>(19L).value
        set(value) {
            memberAt<UByteVar>(19L).value = value
        }
    val A3Values: CPointer<UByteVar> get() = arrayMemberAt(20L)
    var Reserved12: UByte
        get() = memberAt<UByteVar>(23L).value
        set(value) {
            memberAt<UByteVar>(23L).value = value
        }
}

class CDROM_TOC_CD_TEXT_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(22, 2)

    val Length: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var Reserved1: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var Reserved2: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    val Descriptors: CPointer<CDROM_TOC_CD_TEXT_DATA_BLOCK> get() = arrayMemberAt(4L)
}

class CDROM_TOC_CD_TEXT_DATA_BLOCK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(18, 2)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(12, 2)

        val Text: CPointer<UByteVar> get() = arrayMemberAt(0L)
        val WText: CPointer<UShortVar> get() = arrayMemberAt(0L)
    }

    var PackType: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var _bitfield1: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var SequenceNumber: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var _bitfield2: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(4L)
    val CRC: CPointer<UByteVar> get() = arrayMemberAt(16L)
}

class CDROM_TOC_FULL_TOC_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(15, 1)

    val Length: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var FirstCompleteSession: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var LastCompleteSession: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    val Descriptors: CPointer<CDROM_TOC_FULL_TOC_DATA_BLOCK> get() = arrayMemberAt(4L)
}

class CDROM_TOC_FULL_TOC_DATA_BLOCK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(11, 1)

    var SessionNumber: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var _bitfield: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Reserved1: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var Point: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    val MsfExtra: CPointer<UByteVar> get() = arrayMemberAt(4L)
    var Zero: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    val Msf: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

class CDROM_TOC_PMA_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(15, 1)

    val Length: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var Reserved1: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var Reserved2: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    val Descriptors: CPointer<CDROM_TOC_FULL_TOC_DATA_BLOCK> get() = arrayMemberAt(4L)
}

class CDROM_TOC_SESSION_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 1)

    val Length: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var FirstCompleteSession: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var LastCompleteSession: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    val TrackData: CPointer<TRACK_DATA> get() = arrayMemberAt(4L)
}

class CDROM_WRITE_SPEED_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    var _bitfield: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val Reserved3: CPointer<UByteVar> get() = arrayMemberAt(1L)
    val EndLba: CPointer<UByteVar> get() = arrayMemberAt(4L)
    val ReadSpeed: CPointer<UByteVar> get() = arrayMemberAt(8L)
    val WriteSpeed: CPointer<UByteVar> get() = arrayMemberAt(12L)
}

class CDROM_WRITE_SPEED_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var RequestType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

typealias EXCLUSIVE_ACCESS_REQUEST_TYPE = Int

const val ExclusiveAccessQueryState: Int = 0

const val ExclusiveAccessLockDevice: Int = 1

const val ExclusiveAccessUnlockDevice: Int = 2

typealias MEDIA_BLANK_TYPE = Int

const val MediaBlankTypeFull: Int = 0

const val MediaBlankTypeMinimal: Int = 1

const val MediaBlankTypeIncompleteTrack: Int = 2

const val MediaBlankTypeUnreserveLastTrack: Int = 3

const val MediaBlankTypeTrackTail: Int = 4

const val MediaBlankTypeUncloseLastSession: Int = 5

const val MediaBlankTypeEraseLastSession: Int = 6

class RAW_READ_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var DiskOffset: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var SectorCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var TrackMode: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
}

typealias STREAMING_CONTROL_REQUEST_TYPE = Int

const val CdromStreamingDisable: Int = 1

const val CdromStreamingEnableForReadOnly: Int = 2

const val CdromStreamingEnableForWriteOnly: Int = 3

const val CdromStreamingEnableForReadWrite: Int = 4

class SUB_Q_CHANNEL_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 1)

    val CurrentPosition: SUB_Q_CURRENT_POSITION get() = memberAt(0L)
    val MediaCatalog: SUB_Q_MEDIA_CATALOG_NUMBER get() = memberAt(0L)
    val TrackIsrc: SUB_Q_TRACK_ISRC get() = memberAt(0L)
}

class SUB_Q_CURRENT_POSITION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    val Header: SUB_Q_HEADER get() = memberAt(0L)
    var FormatCode: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var _bitfield: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var TrackNumber: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var IndexNumber: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    val AbsoluteAddress: CPointer<UByteVar> get() = arrayMemberAt(8L)
    val TrackRelativeAddress: CPointer<UByteVar> get() = arrayMemberAt(12L)
}

class SUB_Q_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var Reserved: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var AudioStatus: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val DataLength: CPointer<UByteVar> get() = arrayMemberAt(2L)
}

class SUB_Q_MEDIA_CATALOG_NUMBER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 1)

    val Header: SUB_Q_HEADER get() = memberAt(0L)
    var FormatCode: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(5L)
    var _bitfield: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    val MediaCatalog: CPointer<UByteVar> get() = arrayMemberAt(9L)
}

class SUB_Q_TRACK_ISRC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 1)

    val Header: SUB_Q_HEADER get() = memberAt(0L)
    var FormatCode: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var Reserved0: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var Track: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var Reserved1: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    var _bitfield: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    val TrackIsrc: CPointer<UByteVar> get() = arrayMemberAt(9L)
}

class TRACK_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 1)

    var Reserved: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var _bitfield: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var TrackNumber: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var Reserved1: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    val Address: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

typealias TRACK_MODE_TYPE = Int

const val YellowMode2: Int = 0

const val XAForm2: Int = 1

const val CDDA: Int = 2

const val RawWithC2AndSubCode: Int = 3

const val RawWithC2: Int = 4

const val RawWithSubCode: Int = 5

class VOLUME_CONTROL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    val PortVolume: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

typealias WRITE_ROTATION = Int

const val CdromDefaultRotation: Int = 0

const val CdromCAVRotation: Int = 1

