@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.storage.iscsidisc

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(79)

class ATA_PASS_THROUGH_DIRECT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var Length: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var AtaFlags: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var PathId: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var TargetId: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var Lun: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var ReservedAsUchar: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    var DataTransferLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var TimeOutValue: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ReservedAsUlong: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var DataBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val PreviousTaskFile: CPointer<UByteVar> get() = arrayMemberAt(32L)
    val CurrentTaskFile: CPointer<UByteVar> get() = arrayMemberAt(40L)
}

class ATA_PASS_THROUGH_DIRECT32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var Length: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var AtaFlags: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var PathId: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var TargetId: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var Lun: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var ReservedAsUchar: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    var DataTransferLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var TimeOutValue: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ReservedAsUlong: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var DataBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val PreviousTaskFile: CPointer<UByteVar> get() = arrayMemberAt(32L)
    val CurrentTaskFile: CPointer<UByteVar> get() = arrayMemberAt(40L)
}

class ATA_PASS_THROUGH_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var Length: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var AtaFlags: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var PathId: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var TargetId: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var Lun: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var ReservedAsUchar: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    var DataTransferLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var TimeOutValue: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ReservedAsUlong: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var DataBufferOffset: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    val PreviousTaskFile: CPointer<UByteVar> get() = arrayMemberAt(32L)
    val CurrentTaskFile: CPointer<UByteVar> get() = arrayMemberAt(40L)
}

class ATA_PASS_THROUGH_EX32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    var Length: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var AtaFlags: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var PathId: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var TargetId: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var Lun: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var ReservedAsUchar: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    var DataTransferLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var TimeOutValue: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ReservedAsUlong: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var DataBufferOffset: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val PreviousTaskFile: CPointer<UByteVar> get() = arrayMemberAt(24L)
    val CurrentTaskFile: CPointer<UByteVar> get() = arrayMemberAt(32L)
}

const val IOCTL_SCSI_BASE: UInt = 0x4u

val ScsiRawInterfaceGuid: CValue<GUID> get() = guidOf(0x53f56309u, 0xb6bfu, 0x11d0u, 0x94f200a0c91efb8buL)

val WmiScsiAddressGuid: CValue<GUID> get() = guidOf(0x53f5630fu, 0xb6bfu, 0x11d0u, 0x94f200a0c91efb8buL)

const val FILE_DEVICE_SCSI: UInt = 0x1bu

const val DD_SCSI_DEVICE_NAME: String = "\\Device\\ScsiPort"

const val IOCTL_SCSI_PASS_THROUGH: UInt = 0x4d004u

const val IOCTL_SCSI_MINIPORT: UInt = 0x4d008u

const val IOCTL_SCSI_GET_INQUIRY_DATA: UInt = 0x4100cu

const val IOCTL_SCSI_GET_CAPABILITIES: UInt = 0x41010u

const val IOCTL_SCSI_PASS_THROUGH_DIRECT: UInt = 0x4d014u

const val IOCTL_SCSI_GET_ADDRESS: UInt = 0x41018u

const val IOCTL_SCSI_RESCAN_BUS: UInt = 0x4101cu

const val IOCTL_SCSI_GET_DUMP_POINTERS: UInt = 0x41020u

const val IOCTL_SCSI_FREE_DUMP_POINTERS: UInt = 0x41024u

const val IOCTL_IDE_PASS_THROUGH: UInt = 0x4d028u

const val IOCTL_ATA_PASS_THROUGH: UInt = 0x4d02cu

const val IOCTL_ATA_PASS_THROUGH_DIRECT: UInt = 0x4d030u

const val IOCTL_ATA_MINIPORT: UInt = 0x4d034u

const val IOCTL_MINIPORT_PROCESS_SERVICE_IRP: UInt = 0x4d038u

const val IOCTL_MPIO_PASS_THROUGH_PATH: UInt = 0x4d03cu

const val IOCTL_MPIO_PASS_THROUGH_PATH_DIRECT: UInt = 0x4d040u

const val IOCTL_SCSI_PASS_THROUGH_EX: UInt = 0x4d044u

const val IOCTL_SCSI_PASS_THROUGH_DIRECT_EX: UInt = 0x4d048u

const val IOCTL_MPIO_PASS_THROUGH_PATH_EX: UInt = 0x4d04cu

const val IOCTL_MPIO_PASS_THROUGH_PATH_DIRECT_EX: UInt = 0x4d050u

const val ATA_FLAGS_DRDY_REQUIRED: UInt = 0x1u

const val ATA_FLAGS_DATA_IN: UInt = 0x2u

const val ATA_FLAGS_DATA_OUT: UInt = 0x4u

const val ATA_FLAGS_48BIT_COMMAND: UInt = 0x8u

const val ATA_FLAGS_USE_DMA: UInt = 0x10u

const val ATA_FLAGS_NO_MULTIPLE: UInt = 0x20u

const val IOCTL_MINIPORT_SIGNATURE_SCSIDISK: String = "SCSIDISK"

const val IOCTL_MINIPORT_SIGNATURE_HYBRDISK: String = "HYBRDISK"

const val IOCTL_MINIPORT_SIGNATURE_DSM_NOTIFICATION: String = "MPDSM   "

const val IOCTL_MINIPORT_SIGNATURE_DSM_GENERAL: String = "MPDSMGEN"

const val IOCTL_MINIPORT_SIGNATURE_FIRMWARE: String = "FIRMWARE"

const val IOCTL_MINIPORT_SIGNATURE_QUERY_PROTOCOL: String = "PROTOCOL"

const val IOCTL_MINIPORT_SIGNATURE_SET_PROTOCOL: String = "SETPROTO"

const val IOCTL_MINIPORT_SIGNATURE_QUERY_TEMPERATURE: String = "TEMPERAT"

const val IOCTL_MINIPORT_SIGNATURE_SET_TEMPERATURE_THRESHOLD: String = "SETTEMPT"

const val IOCTL_MINIPORT_SIGNATURE_QUERY_PHYSICAL_TOPOLOGY: String = "TOPOLOGY"

const val IOCTL_MINIPORT_SIGNATURE_ENDURANCE_INFO: String = "ENDURINF"

const val IOCTL_MINIPORT_SIGNATURE_BOOT_PARTITION: String = "BOOTPINF"

const val NRB_FUNCTION_NVCACHE_INFO: UInt = 0xecu

const val NRB_FUNCTION_SPINDLE_STATUS: UInt = 0xe5u

const val NRB_FUNCTION_NVCACHE_POWER_MODE_SET: UInt = 0x0u

const val NRB_FUNCTION_NVCACHE_POWER_MODE_RETURN: UInt = 0x1u

const val NRB_FUNCTION_FLUSH_NVCACHE: UInt = 0x14u

const val NRB_FUNCTION_QUERY_PINNED_SET: UInt = 0x12u

const val NRB_FUNCTION_QUERY_CACHE_MISS: UInt = 0x13u

const val NRB_FUNCTION_ADD_LBAS_PINNED_SET: UInt = 0x10u

const val NRB_FUNCTION_REMOVE_LBAS_PINNED_SET: UInt = 0x11u

const val NRB_FUNCTION_QUERY_ASCENDER_STATUS: UInt = 0xd0u

const val NRB_FUNCTION_QUERY_HYBRID_DISK_STATUS: UInt = 0xd1u

const val NRB_FUNCTION_PASS_HINT_PAYLOAD: UInt = 0xe0u

const val NRB_FUNCTION_NVSEPARATED_INFO: UInt = 0xc0u

const val NRB_FUNCTION_NVSEPARATED_FLUSH: UInt = 0xc1u

const val NRB_FUNCTION_NVSEPARATED_WB_DISABLE: UInt = 0xc2u

const val NRB_FUNCTION_NVSEPARATED_WB_REVERT_DEFAULT: UInt = 0xc3u

const val NRB_SUCCESS: UInt = 0x0u

const val NRB_ILLEGAL_REQUEST: UInt = 0x1u

const val NRB_INVALID_PARAMETER: UInt = 0x2u

const val NRB_INPUT_DATA_OVERRUN: UInt = 0x3u

const val NRB_INPUT_DATA_UNDERRUN: UInt = 0x4u

const val NRB_OUTPUT_DATA_OVERRUN: UInt = 0x5u

const val NRB_OUTPUT_DATA_UNDERRUN: UInt = 0x6u

const val NV_SEP_CACHE_PARAMETER_VERSION_1: UInt = 0x1u

const val NV_SEP_CACHE_PARAMETER_VERSION: UInt = 0x1u

const val STORAGE_DIAGNOSTIC_STATUS_SUCCESS: UInt = 0x0u

const val STORAGE_DIAGNOSTIC_STATUS_BUFFER_TOO_SMALL: UInt = 0x1u

const val STORAGE_DIAGNOSTIC_STATUS_UNSUPPORTED_VERSION: UInt = 0x2u

const val STORAGE_DIAGNOSTIC_STATUS_INVALID_PARAMETER: UInt = 0x3u

const val STORAGE_DIAGNOSTIC_STATUS_INVALID_SIGNATURE: UInt = 0x4u

const val STORAGE_DIAGNOSTIC_STATUS_INVALID_TARGET_TYPE: UInt = 0x5u

const val STORAGE_DIAGNOSTIC_STATUS_MORE_DATA: UInt = 0x6u

const val MINIPORT_DSM_NOTIFICATION_VERSION_1: UInt = 0x1u

const val MINIPORT_DSM_NOTIFICATION_VERSION: UInt = 0x1u

const val MINIPORT_DSM_PROFILE_UNKNOWN: UInt = 0x0u

const val MINIPORT_DSM_PROFILE_PAGE_FILE: UInt = 0x1u

const val MINIPORT_DSM_PROFILE_HIBERNATION_FILE: UInt = 0x2u

const val MINIPORT_DSM_PROFILE_CRASHDUMP_FILE: UInt = 0x3u

const val MINIPORT_DSM_NOTIFY_FLAG_BEGIN: UInt = 0x1u

const val MINIPORT_DSM_NOTIFY_FLAG_END: UInt = 0x2u

const val HYBRID_FUNCTION_GET_INFO: UInt = 0x1u

const val HYBRID_FUNCTION_DISABLE_CACHING_MEDIUM: UInt = 0x10u

const val HYBRID_FUNCTION_ENABLE_CACHING_MEDIUM: UInt = 0x11u

const val HYBRID_FUNCTION_SET_DIRTY_THRESHOLD: UInt = 0x12u

const val HYBRID_FUNCTION_DEMOTE_BY_SIZE: UInt = 0x13u

const val HYBRID_STATUS_SUCCESS: UInt = 0x0u

const val HYBRID_STATUS_ILLEGAL_REQUEST: UInt = 0x1u

const val HYBRID_STATUS_INVALID_PARAMETER: UInt = 0x2u

const val HYBRID_STATUS_OUTPUT_BUFFER_TOO_SMALL: UInt = 0x3u

const val HYBRID_STATUS_ENABLE_REFCOUNT_HOLD: UInt = 0x10u

const val HYBRID_REQUEST_BLOCK_STRUCTURE_VERSION: UInt = 0x1u

const val HYBRID_REQUEST_INFO_STRUCTURE_VERSION: UInt = 0x1u

const val FIRMWARE_FUNCTION_GET_INFO: UInt = 0x1u

const val FIRMWARE_FUNCTION_DOWNLOAD: UInt = 0x2u

const val FIRMWARE_FUNCTION_ACTIVATE: UInt = 0x3u

const val FIRMWARE_STATUS_SUCCESS: UInt = 0x0u

const val FIRMWARE_STATUS_ERROR: UInt = 0x1u

const val FIRMWARE_STATUS_ILLEGAL_REQUEST: UInt = 0x2u

const val FIRMWARE_STATUS_INVALID_PARAMETER: UInt = 0x3u

const val FIRMWARE_STATUS_INPUT_BUFFER_TOO_BIG: UInt = 0x4u

const val FIRMWARE_STATUS_OUTPUT_BUFFER_TOO_SMALL: UInt = 0x5u

const val FIRMWARE_STATUS_INVALID_SLOT: UInt = 0x6u

const val FIRMWARE_STATUS_INVALID_IMAGE: UInt = 0x7u

const val FIRMWARE_STATUS_CONTROLLER_ERROR: UInt = 0x10u

const val FIRMWARE_STATUS_POWER_CYCLE_REQUIRED: UInt = 0x20u

const val FIRMWARE_STATUS_DEVICE_ERROR: UInt = 0x40u

const val FIRMWARE_STATUS_INTERFACE_CRC_ERROR: UInt = 0x80u

const val FIRMWARE_STATUS_UNCORRECTABLE_DATA_ERROR: UInt = 0x81u

const val FIRMWARE_STATUS_MEDIA_CHANGE: UInt = 0x82u

const val FIRMWARE_STATUS_ID_NOT_FOUND: UInt = 0x83u

const val FIRMWARE_STATUS_MEDIA_CHANGE_REQUEST: UInt = 0x84u

const val FIRMWARE_STATUS_COMMAND_ABORT: UInt = 0x85u

const val FIRMWARE_STATUS_END_OF_MEDIA: UInt = 0x86u

const val FIRMWARE_STATUS_ILLEGAL_LENGTH: UInt = 0x87u

const val FIRMWARE_REQUEST_BLOCK_STRUCTURE_VERSION: UInt = 0x1u

const val FIRMWARE_REQUEST_FLAG_CONTROLLER: UInt = 0x1u

const val FIRMWARE_REQUEST_FLAG_LAST_SEGMENT: UInt = 0x2u

const val FIRMWARE_REQUEST_FLAG_FIRST_SEGMENT: UInt = 0x4u

const val FIRMWARE_REQUEST_FLAG_SWITCH_TO_FIRMWARE_WITHOUT_RESET: UInt = 0x10000000u

const val FIRMWARE_REQUEST_FLAG_REPLACE_AND_SWITCH_UPON_RESET: UInt = 0x20000000u

const val FIRMWARE_REQUEST_FLAG_REPLACE_EXISTING_IMAGE: UInt = 0x40000000u

const val FIRMWARE_REQUEST_FLAG_SWITCH_TO_EXISTING_FIRMWARE: UInt = 0x80000000u

const val STORAGE_FIRMWARE_INFO_STRUCTURE_VERSION: UInt = 0x1u

const val STORAGE_FIRMWARE_INFO_STRUCTURE_VERSION_V2: UInt = 0x2u

const val STORAGE_FIRMWARE_INFO_INVALID_SLOT: UInt = 0xffu

const val STORAGE_FIRMWARE_SLOT_INFO_V2_REVISION_LENGTH: UInt = 0x10u

const val STORAGE_FIRMWARE_DOWNLOAD_STRUCTURE_VERSION: UInt = 0x1u

const val STORAGE_FIRMWARE_DOWNLOAD_STRUCTURE_VERSION_V2: UInt = 0x2u

const val STORAGE_FIRMWARE_ACTIVATE_STRUCTURE_VERSION: UInt = 0x1u

const val BOOT_PARTITION_STATUS_SUCCESS: UInt = 0x0u

const val BOOT_PARTITION_STATUS_ERROR: UInt = 0x1u

const val BOOT_PARTITION_STATUS_ILLEGAL_REQUEST: UInt = 0x2u

const val BOOT_PARTITION_STATUS_INVALID_PARAMETER: UInt = 0x3u

const val BOOT_PARTITION_STATUS_INPUT_BUFFER_TOO_BIG: UInt = 0x4u

const val BOOT_PARTITION_STATUS_OUTPUT_BUFFER_TOO_SMALL: UInt = 0x5u

const val BOOT_PARTITION_STATUS_INVALID_SLOT: UInt = 0x6u

const val BOOT_PARTITION_STATUS_INVALID_IMAGE: UInt = 0x7u

const val BOOT_PARTITION_STATUS_INVALID_ALIGNMENT: UInt = 0x8u

const val BOOT_PARTITION_STATUS_WRITE_PROHIBITED: UInt = 0x9u

const val BOOT_PARTITION_FUNCTION_DOWNLOAD: UInt = 0x1u

const val BOOT_PARTITION_FUNCTION_ACTIVATE: UInt = 0x2u

const val BOOT_PARTITION_FUNCTION_GET_INFO: UInt = 0x3u

const val STORAGE_BOOT_PARTITION_GET_INFO_STRUCTURE_VERSION_V1: UInt = 0x1u

const val STORAGE_BOOT_PARTITION_DOWNLOAD_STRUCTURE_VERSION: UInt = 0x1u

const val STORAGE_BOOT_PARTITION_ACTIVATE_STRUCTURE_VERSION: UInt = 0x1u

const val BOOT_PARTITION_REQUEST_BLOCK_STRUCTURE_VERSION: UInt = 0x1u

const val DUMP_POINTERS_VERSION_1: UInt = 0x1u

const val DUMP_POINTERS_VERSION_2: UInt = 0x2u

const val DUMP_POINTERS_VERSION_3: UInt = 0x3u

const val DUMP_POINTERS_VERSION_4: UInt = 0x4u

const val DUMP_DRIVER_NAME_LENGTH: UInt = 0xfu

const val DUMP_EX_FLAG_SUPPORT_64BITMEMORY: UInt = 0x1u

const val DUMP_EX_FLAG_SUPPORT_DD_TELEMETRY: UInt = 0x2u

const val DUMP_EX_FLAG_RESUME_SUPPORT: UInt = 0x4u

const val DUMP_EX_FLAG_DRIVER_FULL_PATH_SUPPORT: UInt = 0x8u

const val SCSI_IOCTL_DATA_OUT: UInt = 0x0u

const val SCSI_IOCTL_DATA_IN: UInt = 0x1u

const val SCSI_IOCTL_DATA_UNSPECIFIED: UInt = 0x2u

const val SCSI_IOCTL_DATA_BIDIRECTIONAL: UInt = 0x3u

const val MPIO_IOCTL_FLAG_USE_PATHID: UInt = 0x1u

const val MPIO_IOCTL_FLAG_USE_SCSIADDRESS: UInt = 0x2u

const val MPIO_IOCTL_FLAG_INVOLVE_DSM: UInt = 0x4u

const val MAX_ISCSI_HBANAME_LEN: UInt = 0x100u

const val MAX_ISCSI_NAME_LEN: UInt = 0xdfu

const val MAX_ISCSI_ALIAS_LEN: UInt = 0xffu

const val MAX_ISCSI_PORTAL_NAME_LEN: UInt = 0x100u

const val MAX_ISCSI_PORTAL_ALIAS_LEN: UInt = 0x100u

const val MAX_ISCSI_TEXT_ADDRESS_LEN: UInt = 0x100u

const val MAX_ISCSI_PORTAL_ADDRESS_LEN: UInt = 0x100u

const val MAX_ISCSI_DISCOVERY_DOMAIN_LEN: UInt = 0x100u

const val MAX_RADIUS_ADDRESS_LEN: UInt = 0x29u

const val ISCSI_SECURITY_FLAG_TUNNEL_MODE_PREFERRED: String = "0x00000040"

const val ISCSI_SECURITY_FLAG_TRANSPORT_MODE_PREFERRED: String = "0x00000020"

const val ISCSI_SECURITY_FLAG_PFS_ENABLED: String = "0x00000010"

const val ISCSI_SECURITY_FLAG_AGGRESSIVE_MODE_ENABLED: String = "0x00000008"

const val ISCSI_SECURITY_FLAG_MAIN_MODE_ENABLED: String = "0x00000004"

const val ISCSI_SECURITY_FLAG_IKE_IPSEC_ENABLED: String = "0x00000002"

const val ISCSI_SECURITY_FLAG_VALID: String = "0x00000001"

const val ISCSI_LOGIN_OPTIONS_HEADER_DIGEST: String = "0x00000001"

const val ISCSI_LOGIN_OPTIONS_DATA_DIGEST: String = "0x00000002"

const val ISCSI_LOGIN_OPTIONS_MAXIMUM_CONNECTIONS: String = "0x00000004"

const val ISCSI_LOGIN_OPTIONS_DEFAULT_TIME_2_WAIT: String = "0x00000008"

const val ISCSI_LOGIN_OPTIONS_DEFAULT_TIME_2_RETAIN: String = "0x00000010"

const val ISCSI_LOGIN_OPTIONS_USERNAME: String = "0x00000020"

const val ISCSI_LOGIN_OPTIONS_PASSWORD: String = "0x00000040"

const val ISCSI_LOGIN_OPTIONS_AUTH_TYPE: String = "0x00000080"

const val ID_IPV4_ADDR: String = "1"

const val ID_FQDN: String = "2"

const val ID_USER_FQDN: String = "3"

const val ID_IPV6_ADDR: String = "5"

const val ISCSI_LOGIN_FLAG_REQUIRE_IPSEC: UInt = 0x1u

const val ISCSI_LOGIN_FLAG_MULTIPATH_ENABLED: UInt = 0x2u

const val ISCSI_LOGIN_FLAG_RESERVED1: UInt = 0x4u

const val ISCSI_LOGIN_FLAG_ALLOW_PORTAL_HOPPING: UInt = 0x8u

const val ISCSI_LOGIN_FLAG_USE_RADIUS_RESPONSE: UInt = 0x10u

const val ISCSI_LOGIN_FLAG_USE_RADIUS_VERIFICATION: UInt = 0x20u

const val ISCSI_LOGIN_OPTIONS_VERSION: UInt = 0x0u

const val ISCSI_TARGET_FLAG_HIDE_STATIC_TARGET: UInt = 0x2u

const val ISCSI_TARGET_FLAG_MERGE_TARGET_INFORMATION: UInt = 0x4u

fun GetIScsiVersionInformation(VersionInfo: CPointer<*>?): UInt = proc(procs, 0, "ISCSIDSC.dll", "GetIScsiVersionInformation").toCPointer<CFunction<(Long) -> Int>>()!!(address(VersionInfo)).toUInt()

fun GetIScsiVersionInformation(VersionInfo: CValuesRef<*>?): UInt = memScoped { GetIScsiVersionInformation(VersionInfo?.getPointer(this)) }

fun GetIScsiTargetInformationW(TargetName: CPointer<*>?, DiscoveryMechanism: CPointer<*>?, InfoClass: Int, BufferSize: CPointer<*>?, Buffer: CPointer<*>?): UInt = proc(procs, 1, "ISCSIDSC.dll", "GetIScsiTargetInformationW").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(TargetName), address(DiscoveryMechanism), InfoClass, address(BufferSize), address(Buffer)).toUInt()

fun GetIScsiTargetInformationW(TargetName: CValuesRef<*>?, DiscoveryMechanism: CValuesRef<*>?, InfoClass: Int, BufferSize: CValuesRef<*>?, Buffer: CValuesRef<*>?): UInt = memScoped { GetIScsiTargetInformationW(TargetName?.getPointer(this), DiscoveryMechanism?.getPointer(this), InfoClass, BufferSize?.getPointer(this), Buffer?.getPointer(this)) }

fun GetIScsiTargetInformationA(TargetName: CPointer<*>?, DiscoveryMechanism: CPointer<*>?, InfoClass: Int, BufferSize: CPointer<*>?, Buffer: CPointer<*>?): UInt = proc(procs, 2, "ISCSIDSC.dll", "GetIScsiTargetInformationA").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(TargetName), address(DiscoveryMechanism), InfoClass, address(BufferSize), address(Buffer)).toUInt()

fun GetIScsiTargetInformationA(TargetName: CValuesRef<*>?, DiscoveryMechanism: CValuesRef<*>?, InfoClass: Int, BufferSize: CValuesRef<*>?, Buffer: CValuesRef<*>?): UInt = memScoped { GetIScsiTargetInformationA(TargetName?.getPointer(this), DiscoveryMechanism?.getPointer(this), InfoClass, BufferSize?.getPointer(this), Buffer?.getPointer(this)) }

fun AddIScsiConnectionW(UniqueSessionId: CPointer<*>?, Reserved: CPointer<*>?, InitiatorPortNumber: UInt, TargetPortal: CPointer<*>?, SecurityFlags: ULong, LoginOptions: CPointer<*>?, KeySize: UInt, Key: CPointer<*>?, ConnectionId: CPointer<*>?): UInt = proc(procs, 3, "ISCSIDSC.dll", "AddIScsiConnectionW").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(UniqueSessionId), address(Reserved), InitiatorPortNumber.toInt(), address(TargetPortal), SecurityFlags.toLong(), address(LoginOptions), KeySize.toInt(), address(Key), address(ConnectionId)).toUInt()

fun AddIScsiConnectionW(UniqueSessionId: CValuesRef<*>?, Reserved: CValuesRef<*>?, InitiatorPortNumber: UInt, TargetPortal: CValuesRef<*>?, SecurityFlags: ULong, LoginOptions: CValuesRef<*>?, KeySize: UInt, Key: CValuesRef<*>?, ConnectionId: CValuesRef<*>?): UInt = memScoped { AddIScsiConnectionW(UniqueSessionId?.getPointer(this), Reserved?.getPointer(this), InitiatorPortNumber, TargetPortal?.getPointer(this), SecurityFlags, LoginOptions?.getPointer(this), KeySize, Key?.getPointer(this), ConnectionId?.getPointer(this)) }

fun AddIScsiConnectionA(UniqueSessionId: CPointer<*>?, Reserved: CPointer<*>?, InitiatorPortNumber: UInt, TargetPortal: CPointer<*>?, SecurityFlags: ULong, LoginOptions: CPointer<*>?, KeySize: UInt, Key: CPointer<*>?, ConnectionId: CPointer<*>?): UInt = proc(procs, 4, "ISCSIDSC.dll", "AddIScsiConnectionA").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(UniqueSessionId), address(Reserved), InitiatorPortNumber.toInt(), address(TargetPortal), SecurityFlags.toLong(), address(LoginOptions), KeySize.toInt(), address(Key), address(ConnectionId)).toUInt()

fun AddIScsiConnectionA(UniqueSessionId: CValuesRef<*>?, Reserved: CValuesRef<*>?, InitiatorPortNumber: UInt, TargetPortal: CValuesRef<*>?, SecurityFlags: ULong, LoginOptions: CValuesRef<*>?, KeySize: UInt, Key: CValuesRef<*>?, ConnectionId: CValuesRef<*>?): UInt = memScoped { AddIScsiConnectionA(UniqueSessionId?.getPointer(this), Reserved?.getPointer(this), InitiatorPortNumber, TargetPortal?.getPointer(this), SecurityFlags, LoginOptions?.getPointer(this), KeySize, Key?.getPointer(this), ConnectionId?.getPointer(this)) }

fun RemoveIScsiConnection(UniqueSessionId: CPointer<*>?, ConnectionId: CPointer<*>?): UInt = proc(procs, 5, "ISCSIDSC.dll", "RemoveIScsiConnection").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(UniqueSessionId), address(ConnectionId)).toUInt()

fun RemoveIScsiConnection(UniqueSessionId: CValuesRef<*>?, ConnectionId: CValuesRef<*>?): UInt = memScoped { RemoveIScsiConnection(UniqueSessionId?.getPointer(this), ConnectionId?.getPointer(this)) }

fun ReportIScsiTargetsW(ForceUpdate: UByte, BufferSize: CPointer<*>?, Buffer: CPointer<*>?): UInt = proc(procs, 6, "ISCSIDSC.dll", "ReportIScsiTargetsW").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(ForceUpdate.toInt(), address(BufferSize), address(Buffer)).toUInt()

fun ReportIScsiTargetsW(ForceUpdate: UByte, BufferSize: CValuesRef<*>?, Buffer: CValuesRef<*>?): UInt = memScoped { ReportIScsiTargetsW(ForceUpdate, BufferSize?.getPointer(this), Buffer?.getPointer(this)) }

fun ReportIScsiTargetsA(ForceUpdate: UByte, BufferSize: CPointer<*>?, Buffer: CPointer<*>?): UInt = proc(procs, 7, "ISCSIDSC.dll", "ReportIScsiTargetsA").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(ForceUpdate.toInt(), address(BufferSize), address(Buffer)).toUInt()

fun ReportIScsiTargetsA(ForceUpdate: UByte, BufferSize: CValuesRef<*>?, Buffer: CValuesRef<*>?): UInt = memScoped { ReportIScsiTargetsA(ForceUpdate, BufferSize?.getPointer(this), Buffer?.getPointer(this)) }

fun AddIScsiStaticTargetW(TargetName: CPointer<*>?, TargetAlias: CPointer<*>?, TargetFlags: UInt, Persist: UByte, Mappings: CPointer<*>?, LoginOptions: CPointer<*>?, PortalGroup: CPointer<*>?): UInt = proc(procs, 8, "ISCSIDSC.dll", "AddIScsiStaticTargetW").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(TargetName), address(TargetAlias), TargetFlags.toInt(), Persist.toInt(), address(Mappings), address(LoginOptions), address(PortalGroup)).toUInt()

fun AddIScsiStaticTargetW(TargetName: CValuesRef<*>?, TargetAlias: CValuesRef<*>?, TargetFlags: UInt, Persist: UByte, Mappings: CValuesRef<*>?, LoginOptions: CValuesRef<*>?, PortalGroup: CValuesRef<*>?): UInt = memScoped { AddIScsiStaticTargetW(TargetName?.getPointer(this), TargetAlias?.getPointer(this), TargetFlags, Persist, Mappings?.getPointer(this), LoginOptions?.getPointer(this), PortalGroup?.getPointer(this)) }

fun AddIScsiStaticTargetA(TargetName: CPointer<*>?, TargetAlias: CPointer<*>?, TargetFlags: UInt, Persist: UByte, Mappings: CPointer<*>?, LoginOptions: CPointer<*>?, PortalGroup: CPointer<*>?): UInt = proc(procs, 9, "ISCSIDSC.dll", "AddIScsiStaticTargetA").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(TargetName), address(TargetAlias), TargetFlags.toInt(), Persist.toInt(), address(Mappings), address(LoginOptions), address(PortalGroup)).toUInt()

fun AddIScsiStaticTargetA(TargetName: CValuesRef<*>?, TargetAlias: CValuesRef<*>?, TargetFlags: UInt, Persist: UByte, Mappings: CValuesRef<*>?, LoginOptions: CValuesRef<*>?, PortalGroup: CValuesRef<*>?): UInt = memScoped { AddIScsiStaticTargetA(TargetName?.getPointer(this), TargetAlias?.getPointer(this), TargetFlags, Persist, Mappings?.getPointer(this), LoginOptions?.getPointer(this), PortalGroup?.getPointer(this)) }

fun RemoveIScsiStaticTargetW(TargetName: CPointer<*>?): UInt = proc(procs, 10, "ISCSIDSC.dll", "RemoveIScsiStaticTargetW").toCPointer<CFunction<(Long) -> Int>>()!!(address(TargetName)).toUInt()

fun RemoveIScsiStaticTargetW(TargetName: CValuesRef<*>?): UInt = memScoped { RemoveIScsiStaticTargetW(TargetName?.getPointer(this)) }

fun RemoveIScsiStaticTargetA(TargetName: CPointer<*>?): UInt = proc(procs, 11, "ISCSIDSC.dll", "RemoveIScsiStaticTargetA").toCPointer<CFunction<(Long) -> Int>>()!!(address(TargetName)).toUInt()

fun RemoveIScsiStaticTargetA(TargetName: CValuesRef<*>?): UInt = memScoped { RemoveIScsiStaticTargetA(TargetName?.getPointer(this)) }

fun AddIScsiSendTargetPortalW(InitiatorInstance: CPointer<*>?, InitiatorPortNumber: UInt, LoginOptions: CPointer<*>?, SecurityFlags: ULong, Portal: CPointer<*>?): UInt = proc(procs, 12, "ISCSIDSC.dll", "AddIScsiSendTargetPortalW").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(InitiatorInstance), InitiatorPortNumber.toInt(), address(LoginOptions), SecurityFlags.toLong(), address(Portal)).toUInt()

fun AddIScsiSendTargetPortalW(InitiatorInstance: CValuesRef<*>?, InitiatorPortNumber: UInt, LoginOptions: CValuesRef<*>?, SecurityFlags: ULong, Portal: CValuesRef<*>?): UInt = memScoped { AddIScsiSendTargetPortalW(InitiatorInstance?.getPointer(this), InitiatorPortNumber, LoginOptions?.getPointer(this), SecurityFlags, Portal?.getPointer(this)) }

fun AddIScsiSendTargetPortalA(InitiatorInstance: CPointer<*>?, InitiatorPortNumber: UInt, LoginOptions: CPointer<*>?, SecurityFlags: ULong, Portal: CPointer<*>?): UInt = proc(procs, 13, "ISCSIDSC.dll", "AddIScsiSendTargetPortalA").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(InitiatorInstance), InitiatorPortNumber.toInt(), address(LoginOptions), SecurityFlags.toLong(), address(Portal)).toUInt()

fun AddIScsiSendTargetPortalA(InitiatorInstance: CValuesRef<*>?, InitiatorPortNumber: UInt, LoginOptions: CValuesRef<*>?, SecurityFlags: ULong, Portal: CValuesRef<*>?): UInt = memScoped { AddIScsiSendTargetPortalA(InitiatorInstance?.getPointer(this), InitiatorPortNumber, LoginOptions?.getPointer(this), SecurityFlags, Portal?.getPointer(this)) }

fun RemoveIScsiSendTargetPortalW(InitiatorInstance: CPointer<*>?, InitiatorPortNumber: UInt, Portal: CPointer<*>?): UInt = proc(procs, 14, "ISCSIDSC.dll", "RemoveIScsiSendTargetPortalW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(InitiatorInstance), InitiatorPortNumber.toInt(), address(Portal)).toUInt()

fun RemoveIScsiSendTargetPortalW(InitiatorInstance: CValuesRef<*>?, InitiatorPortNumber: UInt, Portal: CValuesRef<*>?): UInt = memScoped { RemoveIScsiSendTargetPortalW(InitiatorInstance?.getPointer(this), InitiatorPortNumber, Portal?.getPointer(this)) }

fun RemoveIScsiSendTargetPortalA(InitiatorInstance: CPointer<*>?, InitiatorPortNumber: UInt, Portal: CPointer<*>?): UInt = proc(procs, 15, "ISCSIDSC.dll", "RemoveIScsiSendTargetPortalA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(InitiatorInstance), InitiatorPortNumber.toInt(), address(Portal)).toUInt()

fun RemoveIScsiSendTargetPortalA(InitiatorInstance: CValuesRef<*>?, InitiatorPortNumber: UInt, Portal: CValuesRef<*>?): UInt = memScoped { RemoveIScsiSendTargetPortalA(InitiatorInstance?.getPointer(this), InitiatorPortNumber, Portal?.getPointer(this)) }

fun RefreshIScsiSendTargetPortalW(InitiatorInstance: CPointer<*>?, InitiatorPortNumber: UInt, Portal: CPointer<*>?): UInt = proc(procs, 16, "ISCSIDSC.dll", "RefreshIScsiSendTargetPortalW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(InitiatorInstance), InitiatorPortNumber.toInt(), address(Portal)).toUInt()

fun RefreshIScsiSendTargetPortalW(InitiatorInstance: CValuesRef<*>?, InitiatorPortNumber: UInt, Portal: CValuesRef<*>?): UInt = memScoped { RefreshIScsiSendTargetPortalW(InitiatorInstance?.getPointer(this), InitiatorPortNumber, Portal?.getPointer(this)) }

fun RefreshIScsiSendTargetPortalA(InitiatorInstance: CPointer<*>?, InitiatorPortNumber: UInt, Portal: CPointer<*>?): UInt = proc(procs, 17, "ISCSIDSC.dll", "RefreshIScsiSendTargetPortalA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(InitiatorInstance), InitiatorPortNumber.toInt(), address(Portal)).toUInt()

fun RefreshIScsiSendTargetPortalA(InitiatorInstance: CValuesRef<*>?, InitiatorPortNumber: UInt, Portal: CValuesRef<*>?): UInt = memScoped { RefreshIScsiSendTargetPortalA(InitiatorInstance?.getPointer(this), InitiatorPortNumber, Portal?.getPointer(this)) }

fun ReportIScsiSendTargetPortalsW(PortalCount: CPointer<*>?, PortalInfo: CPointer<*>?): UInt = proc(procs, 18, "ISCSIDSC.dll", "ReportIScsiSendTargetPortalsW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(PortalCount), address(PortalInfo)).toUInt()

fun ReportIScsiSendTargetPortalsW(PortalCount: CValuesRef<*>?, PortalInfo: CValuesRef<*>?): UInt = memScoped { ReportIScsiSendTargetPortalsW(PortalCount?.getPointer(this), PortalInfo?.getPointer(this)) }

fun ReportIScsiSendTargetPortalsA(PortalCount: CPointer<*>?, PortalInfo: CPointer<*>?): UInt = proc(procs, 19, "ISCSIDSC.dll", "ReportIScsiSendTargetPortalsA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(PortalCount), address(PortalInfo)).toUInt()

fun ReportIScsiSendTargetPortalsA(PortalCount: CValuesRef<*>?, PortalInfo: CValuesRef<*>?): UInt = memScoped { ReportIScsiSendTargetPortalsA(PortalCount?.getPointer(this), PortalInfo?.getPointer(this)) }

fun ReportIScsiSendTargetPortalsExW(PortalCount: CPointer<*>?, PortalInfoSize: CPointer<*>?, PortalInfo: CPointer<*>?): UInt = proc(procs, 20, "ISCSIDSC.dll", "ReportIScsiSendTargetPortalsExW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(PortalCount), address(PortalInfoSize), address(PortalInfo)).toUInt()

fun ReportIScsiSendTargetPortalsExW(PortalCount: CValuesRef<*>?, PortalInfoSize: CValuesRef<*>?, PortalInfo: CValuesRef<*>?): UInt = memScoped { ReportIScsiSendTargetPortalsExW(PortalCount?.getPointer(this), PortalInfoSize?.getPointer(this), PortalInfo?.getPointer(this)) }

fun ReportIScsiSendTargetPortalsExA(PortalCount: CPointer<*>?, PortalInfoSize: CPointer<*>?, PortalInfo: CPointer<*>?): UInt = proc(procs, 21, "ISCSIDSC.dll", "ReportIScsiSendTargetPortalsExA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(PortalCount), address(PortalInfoSize), address(PortalInfo)).toUInt()

fun ReportIScsiSendTargetPortalsExA(PortalCount: CValuesRef<*>?, PortalInfoSize: CValuesRef<*>?, PortalInfo: CValuesRef<*>?): UInt = memScoped { ReportIScsiSendTargetPortalsExA(PortalCount?.getPointer(this), PortalInfoSize?.getPointer(this), PortalInfo?.getPointer(this)) }

fun LoginIScsiTargetW(TargetName: CPointer<*>?, IsInformationalSession: UByte, InitiatorInstance: CPointer<*>?, InitiatorPortNumber: UInt, TargetPortal: CPointer<*>?, SecurityFlags: ULong, Mappings: CPointer<*>?, LoginOptions: CPointer<*>?, KeySize: UInt, Key: CPointer<*>?, IsPersistent: UByte, UniqueSessionId: CPointer<*>?, UniqueConnectionId: CPointer<*>?): UInt = proc(procs, 22, "ISCSIDSC.dll", "LoginIScsiTargetW").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(TargetName), IsInformationalSession.toInt(), address(InitiatorInstance), InitiatorPortNumber.toInt(), address(TargetPortal), SecurityFlags.toLong(), address(Mappings), address(LoginOptions), KeySize.toInt(), address(Key), IsPersistent.toInt(), address(UniqueSessionId), address(UniqueConnectionId)).toUInt()

fun LoginIScsiTargetW(TargetName: CValuesRef<*>?, IsInformationalSession: UByte, InitiatorInstance: CValuesRef<*>?, InitiatorPortNumber: UInt, TargetPortal: CValuesRef<*>?, SecurityFlags: ULong, Mappings: CValuesRef<*>?, LoginOptions: CValuesRef<*>?, KeySize: UInt, Key: CValuesRef<*>?, IsPersistent: UByte, UniqueSessionId: CValuesRef<*>?, UniqueConnectionId: CValuesRef<*>?): UInt = memScoped { LoginIScsiTargetW(TargetName?.getPointer(this), IsInformationalSession, InitiatorInstance?.getPointer(this), InitiatorPortNumber, TargetPortal?.getPointer(this), SecurityFlags, Mappings?.getPointer(this), LoginOptions?.getPointer(this), KeySize, Key?.getPointer(this), IsPersistent, UniqueSessionId?.getPointer(this), UniqueConnectionId?.getPointer(this)) }

fun LoginIScsiTargetA(TargetName: CPointer<*>?, IsInformationalSession: UByte, InitiatorInstance: CPointer<*>?, InitiatorPortNumber: UInt, TargetPortal: CPointer<*>?, SecurityFlags: ULong, Mappings: CPointer<*>?, LoginOptions: CPointer<*>?, KeySize: UInt, Key: CPointer<*>?, IsPersistent: UByte, UniqueSessionId: CPointer<*>?, UniqueConnectionId: CPointer<*>?): UInt = proc(procs, 23, "ISCSIDSC.dll", "LoginIScsiTargetA").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(TargetName), IsInformationalSession.toInt(), address(InitiatorInstance), InitiatorPortNumber.toInt(), address(TargetPortal), SecurityFlags.toLong(), address(Mappings), address(LoginOptions), KeySize.toInt(), address(Key), IsPersistent.toInt(), address(UniqueSessionId), address(UniqueConnectionId)).toUInt()

fun LoginIScsiTargetA(TargetName: CValuesRef<*>?, IsInformationalSession: UByte, InitiatorInstance: CValuesRef<*>?, InitiatorPortNumber: UInt, TargetPortal: CValuesRef<*>?, SecurityFlags: ULong, Mappings: CValuesRef<*>?, LoginOptions: CValuesRef<*>?, KeySize: UInt, Key: CValuesRef<*>?, IsPersistent: UByte, UniqueSessionId: CValuesRef<*>?, UniqueConnectionId: CValuesRef<*>?): UInt = memScoped { LoginIScsiTargetA(TargetName?.getPointer(this), IsInformationalSession, InitiatorInstance?.getPointer(this), InitiatorPortNumber, TargetPortal?.getPointer(this), SecurityFlags, Mappings?.getPointer(this), LoginOptions?.getPointer(this), KeySize, Key?.getPointer(this), IsPersistent, UniqueSessionId?.getPointer(this), UniqueConnectionId?.getPointer(this)) }

fun ReportIScsiPersistentLoginsW(Count: CPointer<*>?, PersistentLoginInfo: CPointer<*>?, BufferSizeInBytes: CPointer<*>?): UInt = proc(procs, 24, "ISCSIDSC.dll", "ReportIScsiPersistentLoginsW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(Count), address(PersistentLoginInfo), address(BufferSizeInBytes)).toUInt()

fun ReportIScsiPersistentLoginsW(Count: CValuesRef<*>?, PersistentLoginInfo: CValuesRef<*>?, BufferSizeInBytes: CValuesRef<*>?): UInt = memScoped { ReportIScsiPersistentLoginsW(Count?.getPointer(this), PersistentLoginInfo?.getPointer(this), BufferSizeInBytes?.getPointer(this)) }

fun ReportIScsiPersistentLoginsA(Count: CPointer<*>?, PersistentLoginInfo: CPointer<*>?, BufferSizeInBytes: CPointer<*>?): UInt = proc(procs, 25, "ISCSIDSC.dll", "ReportIScsiPersistentLoginsA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(Count), address(PersistentLoginInfo), address(BufferSizeInBytes)).toUInt()

fun ReportIScsiPersistentLoginsA(Count: CValuesRef<*>?, PersistentLoginInfo: CValuesRef<*>?, BufferSizeInBytes: CValuesRef<*>?): UInt = memScoped { ReportIScsiPersistentLoginsA(Count?.getPointer(this), PersistentLoginInfo?.getPointer(this), BufferSizeInBytes?.getPointer(this)) }

fun LogoutIScsiTarget(UniqueSessionId: CPointer<*>?): UInt = proc(procs, 26, "ISCSIDSC.dll", "LogoutIScsiTarget").toCPointer<CFunction<(Long) -> Int>>()!!(address(UniqueSessionId)).toUInt()

fun LogoutIScsiTarget(UniqueSessionId: CValuesRef<*>?): UInt = memScoped { LogoutIScsiTarget(UniqueSessionId?.getPointer(this)) }

fun RemoveIScsiPersistentTargetW(InitiatorInstance: CPointer<*>?, InitiatorPortNumber: UInt, TargetName: CPointer<*>?, Portal: CPointer<*>?): UInt = proc(procs, 27, "ISCSIDSC.dll", "RemoveIScsiPersistentTargetW").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(InitiatorInstance), InitiatorPortNumber.toInt(), address(TargetName), address(Portal)).toUInt()

fun RemoveIScsiPersistentTargetW(InitiatorInstance: CValuesRef<*>?, InitiatorPortNumber: UInt, TargetName: CValuesRef<*>?, Portal: CValuesRef<*>?): UInt = memScoped { RemoveIScsiPersistentTargetW(InitiatorInstance?.getPointer(this), InitiatorPortNumber, TargetName?.getPointer(this), Portal?.getPointer(this)) }

fun RemoveIScsiPersistentTargetA(InitiatorInstance: CPointer<*>?, InitiatorPortNumber: UInt, TargetName: CPointer<*>?, Portal: CPointer<*>?): UInt = proc(procs, 28, "ISCSIDSC.dll", "RemoveIScsiPersistentTargetA").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(InitiatorInstance), InitiatorPortNumber.toInt(), address(TargetName), address(Portal)).toUInt()

fun RemoveIScsiPersistentTargetA(InitiatorInstance: CValuesRef<*>?, InitiatorPortNumber: UInt, TargetName: CValuesRef<*>?, Portal: CValuesRef<*>?): UInt = memScoped { RemoveIScsiPersistentTargetA(InitiatorInstance?.getPointer(this), InitiatorPortNumber, TargetName?.getPointer(this), Portal?.getPointer(this)) }

fun SendScsiInquiry(UniqueSessionId: CPointer<*>?, Lun: ULong, EvpdCmddt: UByte, PageCode: UByte, ScsiStatus: CPointer<*>?, ResponseSize: CPointer<*>?, ResponseBuffer: CPointer<*>?, SenseSize: CPointer<*>?, SenseBuffer: CPointer<*>?): UInt = proc(procs, 29, "ISCSIDSC.dll", "SendScsiInquiry").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(UniqueSessionId), Lun.toLong(), EvpdCmddt.toInt(), PageCode.toInt(), address(ScsiStatus), address(ResponseSize), address(ResponseBuffer), address(SenseSize), address(SenseBuffer)).toUInt()

fun SendScsiInquiry(UniqueSessionId: CValuesRef<*>?, Lun: ULong, EvpdCmddt: UByte, PageCode: UByte, ScsiStatus: CValuesRef<*>?, ResponseSize: CValuesRef<*>?, ResponseBuffer: CValuesRef<*>?, SenseSize: CValuesRef<*>?, SenseBuffer: CValuesRef<*>?): UInt = memScoped { SendScsiInquiry(UniqueSessionId?.getPointer(this), Lun, EvpdCmddt, PageCode, ScsiStatus?.getPointer(this), ResponseSize?.getPointer(this), ResponseBuffer?.getPointer(this), SenseSize?.getPointer(this), SenseBuffer?.getPointer(this)) }

fun SendScsiReadCapacity(UniqueSessionId: CPointer<*>?, Lun: ULong, ScsiStatus: CPointer<*>?, ResponseSize: CPointer<*>?, ResponseBuffer: CPointer<*>?, SenseSize: CPointer<*>?, SenseBuffer: CPointer<*>?): UInt = proc(procs, 30, "ISCSIDSC.dll", "SendScsiReadCapacity").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(UniqueSessionId), Lun.toLong(), address(ScsiStatus), address(ResponseSize), address(ResponseBuffer), address(SenseSize), address(SenseBuffer)).toUInt()

fun SendScsiReadCapacity(UniqueSessionId: CValuesRef<*>?, Lun: ULong, ScsiStatus: CValuesRef<*>?, ResponseSize: CValuesRef<*>?, ResponseBuffer: CValuesRef<*>?, SenseSize: CValuesRef<*>?, SenseBuffer: CValuesRef<*>?): UInt = memScoped { SendScsiReadCapacity(UniqueSessionId?.getPointer(this), Lun, ScsiStatus?.getPointer(this), ResponseSize?.getPointer(this), ResponseBuffer?.getPointer(this), SenseSize?.getPointer(this), SenseBuffer?.getPointer(this)) }

fun SendScsiReportLuns(UniqueSessionId: CPointer<*>?, ScsiStatus: CPointer<*>?, ResponseSize: CPointer<*>?, ResponseBuffer: CPointer<*>?, SenseSize: CPointer<*>?, SenseBuffer: CPointer<*>?): UInt = proc(procs, 31, "ISCSIDSC.dll", "SendScsiReportLuns").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(UniqueSessionId), address(ScsiStatus), address(ResponseSize), address(ResponseBuffer), address(SenseSize), address(SenseBuffer)).toUInt()

fun SendScsiReportLuns(UniqueSessionId: CValuesRef<*>?, ScsiStatus: CValuesRef<*>?, ResponseSize: CValuesRef<*>?, ResponseBuffer: CValuesRef<*>?, SenseSize: CValuesRef<*>?, SenseBuffer: CValuesRef<*>?): UInt = memScoped { SendScsiReportLuns(UniqueSessionId?.getPointer(this), ScsiStatus?.getPointer(this), ResponseSize?.getPointer(this), ResponseBuffer?.getPointer(this), SenseSize?.getPointer(this), SenseBuffer?.getPointer(this)) }

fun ReportIScsiInitiatorListW(BufferSize: CPointer<*>?, Buffer: CPointer<*>?): UInt = proc(procs, 32, "ISCSIDSC.dll", "ReportIScsiInitiatorListW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(BufferSize), address(Buffer)).toUInt()

fun ReportIScsiInitiatorListW(BufferSize: CValuesRef<*>?, Buffer: CValuesRef<*>?): UInt = memScoped { ReportIScsiInitiatorListW(BufferSize?.getPointer(this), Buffer?.getPointer(this)) }

fun ReportIScsiInitiatorListA(BufferSize: CPointer<*>?, Buffer: CPointer<*>?): UInt = proc(procs, 33, "ISCSIDSC.dll", "ReportIScsiInitiatorListA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(BufferSize), address(Buffer)).toUInt()

fun ReportIScsiInitiatorListA(BufferSize: CValuesRef<*>?, Buffer: CValuesRef<*>?): UInt = memScoped { ReportIScsiInitiatorListA(BufferSize?.getPointer(this), Buffer?.getPointer(this)) }

fun ReportActiveIScsiTargetMappingsW(BufferSize: CPointer<*>?, MappingCount: CPointer<*>?, Mappings: CPointer<*>?): UInt = proc(procs, 34, "ISCSIDSC.dll", "ReportActiveIScsiTargetMappingsW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(BufferSize), address(MappingCount), address(Mappings)).toUInt()

fun ReportActiveIScsiTargetMappingsW(BufferSize: CValuesRef<*>?, MappingCount: CValuesRef<*>?, Mappings: CValuesRef<*>?): UInt = memScoped { ReportActiveIScsiTargetMappingsW(BufferSize?.getPointer(this), MappingCount?.getPointer(this), Mappings?.getPointer(this)) }

fun ReportActiveIScsiTargetMappingsA(BufferSize: CPointer<*>?, MappingCount: CPointer<*>?, Mappings: CPointer<*>?): UInt = proc(procs, 35, "ISCSIDSC.dll", "ReportActiveIScsiTargetMappingsA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(BufferSize), address(MappingCount), address(Mappings)).toUInt()

fun ReportActiveIScsiTargetMappingsA(BufferSize: CValuesRef<*>?, MappingCount: CValuesRef<*>?, Mappings: CValuesRef<*>?): UInt = memScoped { ReportActiveIScsiTargetMappingsA(BufferSize?.getPointer(this), MappingCount?.getPointer(this), Mappings?.getPointer(this)) }

fun SetIScsiTunnelModeOuterAddressW(InitiatorName: CPointer<*>?, InitiatorPortNumber: UInt, DestinationAddress: CPointer<*>?, OuterModeAddress: CPointer<*>?, Persist: UByte): UInt = proc(procs, 36, "ISCSIDSC.dll", "SetIScsiTunnelModeOuterAddressW").toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Int>>()!!(address(InitiatorName), InitiatorPortNumber.toInt(), address(DestinationAddress), address(OuterModeAddress), Persist.toInt()).toUInt()

fun SetIScsiTunnelModeOuterAddressW(InitiatorName: CValuesRef<*>?, InitiatorPortNumber: UInt, DestinationAddress: CValuesRef<*>?, OuterModeAddress: CValuesRef<*>?, Persist: UByte): UInt = memScoped { SetIScsiTunnelModeOuterAddressW(InitiatorName?.getPointer(this), InitiatorPortNumber, DestinationAddress?.getPointer(this), OuterModeAddress?.getPointer(this), Persist) }

fun SetIScsiTunnelModeOuterAddressA(InitiatorName: CPointer<*>?, InitiatorPortNumber: UInt, DestinationAddress: CPointer<*>?, OuterModeAddress: CPointer<*>?, Persist: UByte): UInt = proc(procs, 37, "ISCSIDSC.dll", "SetIScsiTunnelModeOuterAddressA").toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Int>>()!!(address(InitiatorName), InitiatorPortNumber.toInt(), address(DestinationAddress), address(OuterModeAddress), Persist.toInt()).toUInt()

fun SetIScsiTunnelModeOuterAddressA(InitiatorName: CValuesRef<*>?, InitiatorPortNumber: UInt, DestinationAddress: CValuesRef<*>?, OuterModeAddress: CValuesRef<*>?, Persist: UByte): UInt = memScoped { SetIScsiTunnelModeOuterAddressA(InitiatorName?.getPointer(this), InitiatorPortNumber, DestinationAddress?.getPointer(this), OuterModeAddress?.getPointer(this), Persist) }

fun SetIScsiIKEInfoW(InitiatorName: CPointer<*>?, InitiatorPortNumber: UInt, AuthInfo: CPointer<*>?, Persist: UByte): UInt = proc(procs, 38, "ISCSIDSC.dll", "SetIScsiIKEInfoW").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(InitiatorName), InitiatorPortNumber.toInt(), address(AuthInfo), Persist.toInt()).toUInt()

fun SetIScsiIKEInfoW(InitiatorName: CValuesRef<*>?, InitiatorPortNumber: UInt, AuthInfo: CValuesRef<*>?, Persist: UByte): UInt = memScoped { SetIScsiIKEInfoW(InitiatorName?.getPointer(this), InitiatorPortNumber, AuthInfo?.getPointer(this), Persist) }

fun SetIScsiIKEInfoA(InitiatorName: CPointer<*>?, InitiatorPortNumber: UInt, AuthInfo: CPointer<*>?, Persist: UByte): UInt = proc(procs, 39, "ISCSIDSC.dll", "SetIScsiIKEInfoA").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(InitiatorName), InitiatorPortNumber.toInt(), address(AuthInfo), Persist.toInt()).toUInt()

fun SetIScsiIKEInfoA(InitiatorName: CValuesRef<*>?, InitiatorPortNumber: UInt, AuthInfo: CValuesRef<*>?, Persist: UByte): UInt = memScoped { SetIScsiIKEInfoA(InitiatorName?.getPointer(this), InitiatorPortNumber, AuthInfo?.getPointer(this), Persist) }

fun GetIScsiIKEInfoW(InitiatorName: CPointer<*>?, InitiatorPortNumber: UInt, Reserved: CPointer<*>?, AuthInfo: CPointer<*>?): UInt = proc(procs, 40, "ISCSIDSC.dll", "GetIScsiIKEInfoW").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(InitiatorName), InitiatorPortNumber.toInt(), address(Reserved), address(AuthInfo)).toUInt()

fun GetIScsiIKEInfoW(InitiatorName: CValuesRef<*>?, InitiatorPortNumber: UInt, Reserved: CValuesRef<*>?, AuthInfo: CValuesRef<*>?): UInt = memScoped { GetIScsiIKEInfoW(InitiatorName?.getPointer(this), InitiatorPortNumber, Reserved?.getPointer(this), AuthInfo?.getPointer(this)) }

fun GetIScsiIKEInfoA(InitiatorName: CPointer<*>?, InitiatorPortNumber: UInt, Reserved: CPointer<*>?, AuthInfo: CPointer<*>?): UInt = proc(procs, 41, "ISCSIDSC.dll", "GetIScsiIKEInfoA").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(InitiatorName), InitiatorPortNumber.toInt(), address(Reserved), address(AuthInfo)).toUInt()

fun GetIScsiIKEInfoA(InitiatorName: CValuesRef<*>?, InitiatorPortNumber: UInt, Reserved: CValuesRef<*>?, AuthInfo: CValuesRef<*>?): UInt = memScoped { GetIScsiIKEInfoA(InitiatorName?.getPointer(this), InitiatorPortNumber, Reserved?.getPointer(this), AuthInfo?.getPointer(this)) }

fun SetIScsiGroupPresharedKey(KeyLength: UInt, Key: CPointer<*>?, Persist: UByte): UInt = proc(procs, 42, "ISCSIDSC.dll", "SetIScsiGroupPresharedKey").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(KeyLength.toInt(), address(Key), Persist.toInt()).toUInt()

fun SetIScsiGroupPresharedKey(KeyLength: UInt, Key: CValuesRef<*>?, Persist: UByte): UInt = memScoped { SetIScsiGroupPresharedKey(KeyLength, Key?.getPointer(this), Persist) }

fun SetIScsiInitiatorCHAPSharedSecret(SharedSecretLength: UInt, SharedSecret: CPointer<*>?): UInt = proc(procs, 43, "ISCSIDSC.dll", "SetIScsiInitiatorCHAPSharedSecret").toCPointer<CFunction<(Int, Long) -> Int>>()!!(SharedSecretLength.toInt(), address(SharedSecret)).toUInt()

fun SetIScsiInitiatorCHAPSharedSecret(SharedSecretLength: UInt, SharedSecret: CValuesRef<*>?): UInt = memScoped { SetIScsiInitiatorCHAPSharedSecret(SharedSecretLength, SharedSecret?.getPointer(this)) }

fun SetIScsiInitiatorRADIUSSharedSecret(SharedSecretLength: UInt, SharedSecret: CPointer<*>?): UInt = proc(procs, 44, "ISCSIDSC.dll", "SetIScsiInitiatorRADIUSSharedSecret").toCPointer<CFunction<(Int, Long) -> Int>>()!!(SharedSecretLength.toInt(), address(SharedSecret)).toUInt()

fun SetIScsiInitiatorRADIUSSharedSecret(SharedSecretLength: UInt, SharedSecret: CValuesRef<*>?): UInt = memScoped { SetIScsiInitiatorRADIUSSharedSecret(SharedSecretLength, SharedSecret?.getPointer(this)) }

fun SetIScsiInitiatorNodeNameW(InitiatorNodeName: CPointer<*>?): UInt = proc(procs, 45, "ISCSIDSC.dll", "SetIScsiInitiatorNodeNameW").toCPointer<CFunction<(Long) -> Int>>()!!(address(InitiatorNodeName)).toUInt()

fun SetIScsiInitiatorNodeNameW(InitiatorNodeName: CValuesRef<*>?): UInt = memScoped { SetIScsiInitiatorNodeNameW(InitiatorNodeName?.getPointer(this)) }

fun SetIScsiInitiatorNodeNameA(InitiatorNodeName: CPointer<*>?): UInt = proc(procs, 46, "ISCSIDSC.dll", "SetIScsiInitiatorNodeNameA").toCPointer<CFunction<(Long) -> Int>>()!!(address(InitiatorNodeName)).toUInt()

fun SetIScsiInitiatorNodeNameA(InitiatorNodeName: CValuesRef<*>?): UInt = memScoped { SetIScsiInitiatorNodeNameA(InitiatorNodeName?.getPointer(this)) }

fun GetIScsiInitiatorNodeNameW(InitiatorNodeName: CPointer<*>?): UInt = proc(procs, 47, "ISCSIDSC.dll", "GetIScsiInitiatorNodeNameW").toCPointer<CFunction<(Long) -> Int>>()!!(address(InitiatorNodeName)).toUInt()

fun GetIScsiInitiatorNodeNameW(InitiatorNodeName: CValuesRef<*>?): UInt = memScoped { GetIScsiInitiatorNodeNameW(InitiatorNodeName?.getPointer(this)) }

fun GetIScsiInitiatorNodeNameA(InitiatorNodeName: CPointer<*>?): UInt = proc(procs, 48, "ISCSIDSC.dll", "GetIScsiInitiatorNodeNameA").toCPointer<CFunction<(Long) -> Int>>()!!(address(InitiatorNodeName)).toUInt()

fun GetIScsiInitiatorNodeNameA(InitiatorNodeName: CValuesRef<*>?): UInt = memScoped { GetIScsiInitiatorNodeNameA(InitiatorNodeName?.getPointer(this)) }

fun AddISNSServerW(Address: CPointer<*>?): UInt = proc(procs, 49, "ISCSIDSC.dll", "AddISNSServerW").toCPointer<CFunction<(Long) -> Int>>()!!(address(Address)).toUInt()

fun AddISNSServerW(Address: CValuesRef<*>?): UInt = memScoped { AddISNSServerW(Address?.getPointer(this)) }

fun AddISNSServerA(Address: CPointer<*>?): UInt = proc(procs, 50, "ISCSIDSC.dll", "AddISNSServerA").toCPointer<CFunction<(Long) -> Int>>()!!(address(Address)).toUInt()

fun AddISNSServerA(Address: CValuesRef<*>?): UInt = memScoped { AddISNSServerA(Address?.getPointer(this)) }

fun RemoveISNSServerW(Address: CPointer<*>?): UInt = proc(procs, 51, "ISCSIDSC.dll", "RemoveISNSServerW").toCPointer<CFunction<(Long) -> Int>>()!!(address(Address)).toUInt()

fun RemoveISNSServerW(Address: CValuesRef<*>?): UInt = memScoped { RemoveISNSServerW(Address?.getPointer(this)) }

fun RemoveISNSServerA(Address: CPointer<*>?): UInt = proc(procs, 52, "ISCSIDSC.dll", "RemoveISNSServerA").toCPointer<CFunction<(Long) -> Int>>()!!(address(Address)).toUInt()

fun RemoveISNSServerA(Address: CValuesRef<*>?): UInt = memScoped { RemoveISNSServerA(Address?.getPointer(this)) }

fun RefreshISNSServerW(Address: CPointer<*>?): UInt = proc(procs, 53, "ISCSIDSC.dll", "RefreshISNSServerW").toCPointer<CFunction<(Long) -> Int>>()!!(address(Address)).toUInt()

fun RefreshISNSServerW(Address: CValuesRef<*>?): UInt = memScoped { RefreshISNSServerW(Address?.getPointer(this)) }

fun RefreshISNSServerA(Address: CPointer<*>?): UInt = proc(procs, 54, "ISCSIDSC.dll", "RefreshISNSServerA").toCPointer<CFunction<(Long) -> Int>>()!!(address(Address)).toUInt()

fun RefreshISNSServerA(Address: CValuesRef<*>?): UInt = memScoped { RefreshISNSServerA(Address?.getPointer(this)) }

fun ReportISNSServerListW(BufferSizeInChar: CPointer<*>?, Buffer: CPointer<*>?): UInt = proc(procs, 55, "ISCSIDSC.dll", "ReportISNSServerListW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(BufferSizeInChar), address(Buffer)).toUInt()

fun ReportISNSServerListW(BufferSizeInChar: CValuesRef<*>?, Buffer: CValuesRef<*>?): UInt = memScoped { ReportISNSServerListW(BufferSizeInChar?.getPointer(this), Buffer?.getPointer(this)) }

fun ReportISNSServerListA(BufferSizeInChar: CPointer<*>?, Buffer: CPointer<*>?): UInt = proc(procs, 56, "ISCSIDSC.dll", "ReportISNSServerListA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(BufferSizeInChar), address(Buffer)).toUInt()

fun ReportISNSServerListA(BufferSizeInChar: CValuesRef<*>?, Buffer: CValuesRef<*>?): UInt = memScoped { ReportISNSServerListA(BufferSizeInChar?.getPointer(this), Buffer?.getPointer(this)) }

fun GetIScsiSessionListW(BufferSize: CPointer<*>?, SessionCount: CPointer<*>?, SessionInfo: CPointer<*>?): UInt = proc(procs, 57, "ISCSIDSC.dll", "GetIScsiSessionListW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(BufferSize), address(SessionCount), address(SessionInfo)).toUInt()

fun GetIScsiSessionListW(BufferSize: CValuesRef<*>?, SessionCount: CValuesRef<*>?, SessionInfo: CValuesRef<*>?): UInt = memScoped { GetIScsiSessionListW(BufferSize?.getPointer(this), SessionCount?.getPointer(this), SessionInfo?.getPointer(this)) }

fun GetIScsiSessionListA(BufferSize: CPointer<*>?, SessionCount: CPointer<*>?, SessionInfo: CPointer<*>?): UInt = proc(procs, 58, "ISCSIDSC.dll", "GetIScsiSessionListA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(BufferSize), address(SessionCount), address(SessionInfo)).toUInt()

fun GetIScsiSessionListA(BufferSize: CValuesRef<*>?, SessionCount: CValuesRef<*>?, SessionInfo: CValuesRef<*>?): UInt = memScoped { GetIScsiSessionListA(BufferSize?.getPointer(this), SessionCount?.getPointer(this), SessionInfo?.getPointer(this)) }

fun GetIScsiSessionListEx(BufferSize: CPointer<*>?, SessionCountPtr: CPointer<*>?, SessionInfo: CPointer<*>?): UInt = proc(procs, 59, "ISCSIDSC.dll", "GetIScsiSessionListEx").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(BufferSize), address(SessionCountPtr), address(SessionInfo)).toUInt()

fun GetIScsiSessionListEx(BufferSize: CValuesRef<*>?, SessionCountPtr: CValuesRef<*>?, SessionInfo: CValuesRef<*>?): UInt = memScoped { GetIScsiSessionListEx(BufferSize?.getPointer(this), SessionCountPtr?.getPointer(this), SessionInfo?.getPointer(this)) }

fun GetDevicesForIScsiSessionW(UniqueSessionId: CPointer<*>?, DeviceCount: CPointer<*>?, Devices: CPointer<*>?): UInt = proc(procs, 60, "ISCSIDSC.dll", "GetDevicesForIScsiSessionW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(UniqueSessionId), address(DeviceCount), address(Devices)).toUInt()

fun GetDevicesForIScsiSessionW(UniqueSessionId: CValuesRef<*>?, DeviceCount: CValuesRef<*>?, Devices: CValuesRef<*>?): UInt = memScoped { GetDevicesForIScsiSessionW(UniqueSessionId?.getPointer(this), DeviceCount?.getPointer(this), Devices?.getPointer(this)) }

fun GetDevicesForIScsiSessionA(UniqueSessionId: CPointer<*>?, DeviceCount: CPointer<*>?, Devices: CPointer<*>?): UInt = proc(procs, 61, "ISCSIDSC.dll", "GetDevicesForIScsiSessionA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(UniqueSessionId), address(DeviceCount), address(Devices)).toUInt()

fun GetDevicesForIScsiSessionA(UniqueSessionId: CValuesRef<*>?, DeviceCount: CValuesRef<*>?, Devices: CValuesRef<*>?): UInt = memScoped { GetDevicesForIScsiSessionA(UniqueSessionId?.getPointer(this), DeviceCount?.getPointer(this), Devices?.getPointer(this)) }

fun SetupPersistentIScsiVolumes(): UInt = proc(procs, 62, "ISCSIDSC.dll", "SetupPersistentIScsiVolumes").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun SetupPersistentIScsiDevices(): UInt = proc(procs, 63, "ISCSIDSC.dll", "SetupPersistentIScsiDevices").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun AddPersistentIScsiDeviceW(DevicePath: CPointer<*>?): UInt = proc(procs, 64, "ISCSIDSC.dll", "AddPersistentIScsiDeviceW").toCPointer<CFunction<(Long) -> Int>>()!!(address(DevicePath)).toUInt()

fun AddPersistentIScsiDeviceW(DevicePath: CValuesRef<*>?): UInt = memScoped { AddPersistentIScsiDeviceW(DevicePath?.getPointer(this)) }

fun AddPersistentIScsiDeviceA(DevicePath: CPointer<*>?): UInt = proc(procs, 65, "ISCSIDSC.dll", "AddPersistentIScsiDeviceA").toCPointer<CFunction<(Long) -> Int>>()!!(address(DevicePath)).toUInt()

fun AddPersistentIScsiDeviceA(DevicePath: CValuesRef<*>?): UInt = memScoped { AddPersistentIScsiDeviceA(DevicePath?.getPointer(this)) }

fun RemovePersistentIScsiDeviceW(DevicePath: CPointer<*>?): UInt = proc(procs, 66, "ISCSIDSC.dll", "RemovePersistentIScsiDeviceW").toCPointer<CFunction<(Long) -> Int>>()!!(address(DevicePath)).toUInt()

fun RemovePersistentIScsiDeviceW(DevicePath: CValuesRef<*>?): UInt = memScoped { RemovePersistentIScsiDeviceW(DevicePath?.getPointer(this)) }

fun RemovePersistentIScsiDeviceA(DevicePath: CPointer<*>?): UInt = proc(procs, 67, "ISCSIDSC.dll", "RemovePersistentIScsiDeviceA").toCPointer<CFunction<(Long) -> Int>>()!!(address(DevicePath)).toUInt()

fun RemovePersistentIScsiDeviceA(DevicePath: CValuesRef<*>?): UInt = memScoped { RemovePersistentIScsiDeviceA(DevicePath?.getPointer(this)) }

fun ClearPersistentIScsiDevices(): UInt = proc(procs, 68, "ISCSIDSC.dll", "ClearPersistentIScsiDevices").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun ReportPersistentIScsiDevicesW(BufferSizeInChar: CPointer<*>?, Buffer: CPointer<*>?): UInt = proc(procs, 69, "ISCSIDSC.dll", "ReportPersistentIScsiDevicesW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(BufferSizeInChar), address(Buffer)).toUInt()

fun ReportPersistentIScsiDevicesW(BufferSizeInChar: CValuesRef<*>?, Buffer: CValuesRef<*>?): UInt = memScoped { ReportPersistentIScsiDevicesW(BufferSizeInChar?.getPointer(this), Buffer?.getPointer(this)) }

fun ReportPersistentIScsiDevicesA(BufferSizeInChar: CPointer<*>?, Buffer: CPointer<*>?): UInt = proc(procs, 70, "ISCSIDSC.dll", "ReportPersistentIScsiDevicesA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(BufferSizeInChar), address(Buffer)).toUInt()

fun ReportPersistentIScsiDevicesA(BufferSizeInChar: CValuesRef<*>?, Buffer: CValuesRef<*>?): UInt = memScoped { ReportPersistentIScsiDevicesA(BufferSizeInChar?.getPointer(this), Buffer?.getPointer(this)) }

fun ReportIScsiTargetPortalsW(InitiatorName: CPointer<*>?, TargetName: CPointer<*>?, TargetPortalTag: CPointer<*>?, ElementCount: CPointer<*>?, Portals: CPointer<*>?): UInt = proc(procs, 71, "ISCSIDSC.dll", "ReportIScsiTargetPortalsW").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(InitiatorName), address(TargetName), address(TargetPortalTag), address(ElementCount), address(Portals)).toUInt()

fun ReportIScsiTargetPortalsW(InitiatorName: CValuesRef<*>?, TargetName: CValuesRef<*>?, TargetPortalTag: CValuesRef<*>?, ElementCount: CValuesRef<*>?, Portals: CValuesRef<*>?): UInt = memScoped { ReportIScsiTargetPortalsW(InitiatorName?.getPointer(this), TargetName?.getPointer(this), TargetPortalTag?.getPointer(this), ElementCount?.getPointer(this), Portals?.getPointer(this)) }

fun ReportIScsiTargetPortalsA(InitiatorName: CPointer<*>?, TargetName: CPointer<*>?, TargetPortalTag: CPointer<*>?, ElementCount: CPointer<*>?, Portals: CPointer<*>?): UInt = proc(procs, 72, "ISCSIDSC.dll", "ReportIScsiTargetPortalsA").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(InitiatorName), address(TargetName), address(TargetPortalTag), address(ElementCount), address(Portals)).toUInt()

fun ReportIScsiTargetPortalsA(InitiatorName: CValuesRef<*>?, TargetName: CValuesRef<*>?, TargetPortalTag: CValuesRef<*>?, ElementCount: CValuesRef<*>?, Portals: CValuesRef<*>?): UInt = memScoped { ReportIScsiTargetPortalsA(InitiatorName?.getPointer(this), TargetName?.getPointer(this), TargetPortalTag?.getPointer(this), ElementCount?.getPointer(this), Portals?.getPointer(this)) }

fun AddRadiusServerW(Address: CPointer<*>?): UInt = proc(procs, 73, "ISCSIDSC.dll", "AddRadiusServerW").toCPointer<CFunction<(Long) -> Int>>()!!(address(Address)).toUInt()

fun AddRadiusServerW(Address: CValuesRef<*>?): UInt = memScoped { AddRadiusServerW(Address?.getPointer(this)) }

fun AddRadiusServerA(Address: CPointer<*>?): UInt = proc(procs, 74, "ISCSIDSC.dll", "AddRadiusServerA").toCPointer<CFunction<(Long) -> Int>>()!!(address(Address)).toUInt()

fun AddRadiusServerA(Address: CValuesRef<*>?): UInt = memScoped { AddRadiusServerA(Address?.getPointer(this)) }

fun RemoveRadiusServerW(Address: CPointer<*>?): UInt = proc(procs, 75, "ISCSIDSC.dll", "RemoveRadiusServerW").toCPointer<CFunction<(Long) -> Int>>()!!(address(Address)).toUInt()

fun RemoveRadiusServerW(Address: CValuesRef<*>?): UInt = memScoped { RemoveRadiusServerW(Address?.getPointer(this)) }

fun RemoveRadiusServerA(Address: CPointer<*>?): UInt = proc(procs, 76, "ISCSIDSC.dll", "RemoveRadiusServerA").toCPointer<CFunction<(Long) -> Int>>()!!(address(Address)).toUInt()

fun RemoveRadiusServerA(Address: CValuesRef<*>?): UInt = memScoped { RemoveRadiusServerA(Address?.getPointer(this)) }

fun ReportRadiusServerListW(BufferSizeInChar: CPointer<*>?, Buffer: CPointer<*>?): UInt = proc(procs, 77, "ISCSIDSC.dll", "ReportRadiusServerListW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(BufferSizeInChar), address(Buffer)).toUInt()

fun ReportRadiusServerListW(BufferSizeInChar: CValuesRef<*>?, Buffer: CValuesRef<*>?): UInt = memScoped { ReportRadiusServerListW(BufferSizeInChar?.getPointer(this), Buffer?.getPointer(this)) }

fun ReportRadiusServerListA(BufferSizeInChar: CPointer<*>?, Buffer: CPointer<*>?): UInt = proc(procs, 78, "ISCSIDSC.dll", "ReportRadiusServerListA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(BufferSizeInChar), address(Buffer)).toUInt()

fun ReportRadiusServerListA(BufferSizeInChar: CValuesRef<*>?, Buffer: CValuesRef<*>?): UInt = memScoped { ReportRadiusServerListA(BufferSizeInChar?.getPointer(this), Buffer?.getPointer(this)) }

class BOOT_PARTITION_REQUEST_BLOCK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Function: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var DataBufferOffset: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var DataBufferLength: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class DSM_NOTIFICATION_REQUEST_BLOCK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var NotifyFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var DataSetProfile: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val Reserved: CPointer<UIntVar> get() = arrayMemberAt(16L)
    var DataSetRangesCount: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    val DataSetRanges: CPointer<MP_DEVICE_DATA_SET_RANGE> get() = arrayMemberAt(32L)
}

class DUMP_DRIVER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var DumpDriverList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val DriverName: CPointer<UShortVar> get() = arrayMemberAt(8L)
    val BaseName: CPointer<UShortVar> get() = arrayMemberAt(38L)
}

class DUMP_DRIVER_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var DumpDriverList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val DriverName: CPointer<UShortVar> get() = arrayMemberAt(8L)
    val BaseName: CPointer<UShortVar> get() = arrayMemberAt(38L)
    val DriverFullPath: NTSCSI_UNICODE_STRING get() = memberAt(72L)
}

class DUMP_POINTERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var AdapterObject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var MappedRegisterBase: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var DumpData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var CommonBufferVa: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var CommonBufferPa: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var CommonBufferSize: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var AllocateCommonBuffers: UByte
        get() = memberAt<UByteVar>(44L).value
        set(value) {
            memberAt<UByteVar>(44L).value = value
        }
    var UseDiskDump: UByte
        get() = memberAt<UByteVar>(45L).value
        set(value) {
            memberAt<UByteVar>(45L).value = value
        }
    val Spare1: CPointer<UByteVar> get() = arrayMemberAt(46L)
    var DeviceObject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class DUMP_POINTERS_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    val Header: DUMP_POINTERS_VERSION get() = memberAt(0L)
    var DumpData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var CommonBufferVa: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var CommonBufferSize: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var AllocateCommonBuffers: UByte
        get() = memberAt<UByteVar>(28L).value
        set(value) {
            memberAt<UByteVar>(28L).value = value
        }
    var DeviceObject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var DriverList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var dwPortFlags: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var MaxDeviceDumpSectionSize: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var MaxDeviceDumpLevel: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var MaxTransferSize: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var AdapterObject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var MappedRegisterBase: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var DeviceReady: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var DumpDevicePowerOn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var DumpDevicePowerOnContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
}

class DUMP_POINTERS_VERSION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class FIRMWARE_REQUEST_BLOCK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Function: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var DataBufferOffset: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var DataBufferLength: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class HYBRID_DEMOTE_BY_SIZE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var SourcePriority: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var TargetPriority: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
    var Reserved0: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var Reserved1: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var LbaCount: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
}

class HYBRID_DIRTY_THRESHOLDS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var DirtyLowThreshold: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var DirtyHighThreshold: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class HYBRID_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    class _Attributes_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var _bitfield: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    class _Priorities_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(52, 4)

        class _SupportedCommands_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var MaxEvictCommands: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            var MaxLbaRangeCountForEvict: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var MaxLbaRangeCountForChangeLba: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
        }

        var PriorityLevelCount: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        var MaxPriorityBehavior: UByte
            get() = memberAt<UByteVar>(1L).value
            set(value) {
                memberAt<UByteVar>(1L).value = value
            }
        var OptimalWriteGranularity: UByte
            get() = memberAt<UByteVar>(2L).value
            set(value) {
                memberAt<UByteVar>(2L).value = value
            }
        var Reserved: UByte
            get() = memberAt<UByteVar>(3L).value
            set(value) {
                memberAt<UByteVar>(3L).value = value
            }
        var DirtyThresholdLow: UInt
            get() = memberAt<UIntVar>(4L).value
            set(value) {
                memberAt<UIntVar>(4L).value = value
            }
        var DirtyThresholdHigh: UInt
            get() = memberAt<UIntVar>(8L).value
            set(value) {
                memberAt<UIntVar>(8L).value = value
            }
        val SupportedCommands: _SupportedCommands_e__Struct get() = memberAt(12L)
        val Priority: CPointer<NVCACHE_PRIORITY_LEVEL_DESCRIPTOR> get() = arrayMemberAt(28L)
    }

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var HybridSupported: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var Status: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var CacheTypeEffective: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var CacheTypeDefault: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var FractionBase: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var CacheSize: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    val Attributes: _Attributes_e__Struct get() = memberAt(40L)
    val Priorities: _Priorities_e__Struct get() = memberAt(44L)
}

class HYBRID_REQUEST_BLOCK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Function: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var DataBufferOffset: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var DataBufferLength: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class IDE_IO_CONTROL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var HeaderLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Signature: CPointer<UByteVar> get() = arrayMemberAt(4L)
    var Timeout: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ControlCode: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ReturnStatus: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var DataLength: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class IKE_AUTHENTICATION_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(40, 8)

        val PsKey: IKE_AUTHENTICATION_PRESHARED_KEY get() = memberAt(0L)
    }

    var AuthMethod: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

typealias IKE_AUTHENTICATION_METHOD = Int

const val IKE_AUTHENTICATION_PRESHARED_KEY_METHOD: Int = 1

class IKE_AUTHENTICATION_PRESHARED_KEY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var SecurityFlags: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var IdType: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var IdLengthInBytes: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Id: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var KeyLengthInBytes: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var Key: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class IO_SCSI_CAPABILITIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var Length: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var MaximumTransferLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var MaximumPhysicalPages: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var SupportedAsynchronousEvents: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var AlignmentMask: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var TaggedQueuing: UByte
        get() = memberAt<UByteVar>(20L).value
        set(value) {
            memberAt<UByteVar>(20L).value = value
        }
    var AdapterScansDown: UByte
        get() = memberAt<UByteVar>(21L).value
        set(value) {
            memberAt<UByteVar>(21L).value = value
        }
    var AdapterUsesPio: UByte
        get() = memberAt<UByteVar>(22L).value
        set(value) {
            memberAt<UByteVar>(22L).value = value
        }
}

typealias ISCSI_AUTH_TYPES = Int

const val ISCSI_NO_AUTH_TYPE: Int = 0

const val ISCSI_CHAP_AUTH_TYPE: Int = 1

const val ISCSI_MUTUAL_CHAP_AUTH_TYPE: Int = 2

class ISCSI_CONNECTION_INFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val ConnectionId: ISCSI_UNIQUE_SESSION_ID get() = memberAt(0L)
    var InitiatorAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var TargetAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var InitiatorSocket: UShort
        get() = memberAt<UShortVar>(32L).value
        set(value) {
            memberAt<UShortVar>(32L).value = value
        }
    var TargetSocket: UShort
        get() = memberAt<UShortVar>(34L).value
        set(value) {
            memberAt<UShortVar>(34L).value = value
        }
    val CID: CPointer<UByteVar> get() = arrayMemberAt(36L)
}

class ISCSI_CONNECTION_INFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val ConnectionId: ISCSI_UNIQUE_SESSION_ID get() = memberAt(0L)
    var InitiatorAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var TargetAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var InitiatorSocket: UShort
        get() = memberAt<UShortVar>(32L).value
        set(value) {
            memberAt<UShortVar>(32L).value = value
        }
    var TargetSocket: UShort
        get() = memberAt<UShortVar>(34L).value
        set(value) {
            memberAt<UShortVar>(34L).value = value
        }
    val CID: CPointer<UByteVar> get() = arrayMemberAt(36L)
}

class ISCSI_CONNECTION_INFO_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val ConnectionId: ISCSI_UNIQUE_SESSION_ID get() = memberAt(0L)
    var State: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var Protocol: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
    var HeaderDigest: UByte
        get() = memberAt<UByteVar>(18L).value
        set(value) {
            memberAt<UByteVar>(18L).value = value
        }
    var DataDigest: UByte
        get() = memberAt<UByteVar>(19L).value
        set(value) {
            memberAt<UByteVar>(19L).value = value
        }
    var MaxRecvDataSegmentLength: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var AuthType: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var EstimatedThroughput: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var MaxDatagramSize: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

class ISCSI_DEVICE_ON_SESSIONA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1040, 4)

    val InitiatorName: CPointer<ByteVar> get() = arrayMemberAt(0L)
    val TargetName: CPointer<ByteVar> get() = arrayMemberAt(256L)
    val ScsiAddress: SCSI_ADDRESS get() = memberAt(480L)
    val DeviceInterfaceType: GUID get() = memberAt(488L)
    val DeviceInterfaceName: CPointer<ByteVar> get() = arrayMemberAt(504L)
    val LegacyName: CPointer<ByteVar> get() = arrayMemberAt(764L)
    val StorageDeviceNumber: windows.win32.system.ioctl.STORAGE_DEVICE_NUMBER get() = memberAt(1024L)
    var DeviceInstance: UInt
        get() = memberAt<UIntVar>(1036L).value
        set(value) {
            memberAt<UIntVar>(1036L).value = value
        }
}

class ISCSI_DEVICE_ON_SESSIONW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2040, 4)

    val InitiatorName: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val TargetName: CPointer<UShortVar> get() = arrayMemberAt(512L)
    val ScsiAddress: SCSI_ADDRESS get() = memberAt(960L)
    val DeviceInterfaceType: GUID get() = memberAt(968L)
    val DeviceInterfaceName: CPointer<UShortVar> get() = arrayMemberAt(984L)
    val LegacyName: CPointer<UShortVar> get() = arrayMemberAt(1504L)
    val StorageDeviceNumber: windows.win32.system.ioctl.STORAGE_DEVICE_NUMBER get() = memberAt(2024L)
    var DeviceInstance: UInt
        get() = memberAt<UIntVar>(2036L).value
        set(value) {
            memberAt<UIntVar>(2036L).value = value
        }
}

typealias ISCSI_DIGEST_TYPES = Int

const val ISCSI_DIGEST_TYPE_NONE: Int = 0

const val ISCSI_DIGEST_TYPE_CRC32C: Int = 1

class ISCSI_LOGIN_OPTIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var InformationSpecified: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var LoginFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var AuthType: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var HeaderDigest: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var DataDigest: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var MaximumConnections: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var DefaultTime2Wait: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var DefaultTime2Retain: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var UsernameLength: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var PasswordLength: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var Username: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var Password: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class ISCSI_SESSION_INFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    val SessionId: ISCSI_UNIQUE_SESSION_ID get() = memberAt(0L)
    var InitiatorName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var TargetNodeName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var TargetName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    val ISID: CPointer<UByteVar> get() = arrayMemberAt(40L)
    val TSID: CPointer<UByteVar> get() = arrayMemberAt(46L)
    var ConnectionCount: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var Connections: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class ISCSI_SESSION_INFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    val SessionId: ISCSI_UNIQUE_SESSION_ID get() = memberAt(0L)
    var InitiatorName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var TargetNodeName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var TargetName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    val ISID: CPointer<UByteVar> get() = arrayMemberAt(40L)
    val TSID: CPointer<UByteVar> get() = arrayMemberAt(46L)
    var ConnectionCount: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var Connections: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class ISCSI_SESSION_INFO_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val SessionId: ISCSI_UNIQUE_SESSION_ID get() = memberAt(0L)
    var InitialR2t: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var ImmediateData: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
    var Type: UByte
        get() = memberAt<UByteVar>(18L).value
        set(value) {
            memberAt<UByteVar>(18L).value = value
        }
    var DataSequenceInOrder: UByte
        get() = memberAt<UByteVar>(19L).value
        set(value) {
            memberAt<UByteVar>(19L).value = value
        }
    var DataPduInOrder: UByte
        get() = memberAt<UByteVar>(20L).value
        set(value) {
            memberAt<UByteVar>(20L).value = value
        }
    var ErrorRecoveryLevel: UByte
        get() = memberAt<UByteVar>(21L).value
        set(value) {
            memberAt<UByteVar>(21L).value = value
        }
    var MaxOutstandingR2t: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var FirstBurstLength: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var MaxBurstLength: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var MaximumConnections: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var ConnectionCount: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var Connections: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class ISCSI_TARGET_MAPPINGA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(784, 8)

    val InitiatorName: CPointer<ByteVar> get() = arrayMemberAt(0L)
    val TargetName: CPointer<ByteVar> get() = arrayMemberAt(256L)
    val OSDeviceName: CPointer<ByteVar> get() = arrayMemberAt(480L)
    val SessionId: ISCSI_UNIQUE_SESSION_ID get() = memberAt(744L)
    var OSBusNumber: UInt
        get() = memberAt<UIntVar>(760L).value
        set(value) {
            memberAt<UIntVar>(760L).value = value
        }
    var OSTargetNumber: UInt
        get() = memberAt<UIntVar>(764L).value
        set(value) {
            memberAt<UIntVar>(764L).value = value
        }
    var LUNCount: UInt
        get() = memberAt<UIntVar>(768L).value
        set(value) {
            memberAt<UIntVar>(768L).value = value
        }
    var LUNList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(776L).value
        set(value) {
            memberAt<COpaquePointerVar>(776L).value = value
        }
}

class ISCSI_TARGET_MAPPINGW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1520, 8)

    val InitiatorName: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val TargetName: CPointer<UShortVar> get() = arrayMemberAt(512L)
    val OSDeviceName: CPointer<UShortVar> get() = arrayMemberAt(960L)
    val SessionId: ISCSI_UNIQUE_SESSION_ID get() = memberAt(1480L)
    var OSBusNumber: UInt
        get() = memberAt<UIntVar>(1496L).value
        set(value) {
            memberAt<UIntVar>(1496L).value = value
        }
    var OSTargetNumber: UInt
        get() = memberAt<UIntVar>(1500L).value
        set(value) {
            memberAt<UIntVar>(1500L).value = value
        }
    var LUNCount: UInt
        get() = memberAt<UIntVar>(1504L).value
        set(value) {
            memberAt<UIntVar>(1504L).value = value
        }
    var LUNList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(1512L).value
        set(value) {
            memberAt<COpaquePointerVar>(1512L).value = value
        }
}

class ISCSI_TARGET_PORTALA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(514, 2)

    val SymbolicName: CPointer<ByteVar> get() = arrayMemberAt(0L)
    val Address: CPointer<ByteVar> get() = arrayMemberAt(256L)
    var Socket: UShort
        get() = memberAt<UShortVar>(512L).value
        set(value) {
            memberAt<UShortVar>(512L).value = value
        }
}

class ISCSI_TARGET_PORTALW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1026, 2)

    val SymbolicName: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val Address: CPointer<UShortVar> get() = arrayMemberAt(512L)
    var Socket: UShort
        get() = memberAt<UShortVar>(1024L).value
        set(value) {
            memberAt<UShortVar>(1024L).value = value
        }
}

class ISCSI_TARGET_PORTAL_GROUPA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(520, 4)

    var Count: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Portals: CPointer<ISCSI_TARGET_PORTALA> get() = arrayMemberAt(4L)
}

class ISCSI_TARGET_PORTAL_GROUPW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1032, 4)

    var Count: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Portals: CPointer<ISCSI_TARGET_PORTALW> get() = arrayMemberAt(4L)
}

class ISCSI_TARGET_PORTAL_INFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(776, 4)

    val InitiatorName: CPointer<ByteVar> get() = arrayMemberAt(0L)
    var InitiatorPortNumber: UInt
        get() = memberAt<UIntVar>(256L).value
        set(value) {
            memberAt<UIntVar>(256L).value = value
        }
    val SymbolicName: CPointer<ByteVar> get() = arrayMemberAt(260L)
    val Address: CPointer<ByteVar> get() = arrayMemberAt(516L)
    var Socket: UShort
        get() = memberAt<UShortVar>(772L).value
        set(value) {
            memberAt<UShortVar>(772L).value = value
        }
}

class ISCSI_TARGET_PORTAL_INFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1544, 4)

    val InitiatorName: CPointer<UShortVar> get() = arrayMemberAt(0L)
    var InitiatorPortNumber: UInt
        get() = memberAt<UIntVar>(512L).value
        set(value) {
            memberAt<UIntVar>(512L).value = value
        }
    val SymbolicName: CPointer<UShortVar> get() = arrayMemberAt(516L)
    val Address: CPointer<UShortVar> get() = arrayMemberAt(1028L)
    var Socket: UShort
        get() = memberAt<UShortVar>(1540L).value
        set(value) {
            memberAt<UShortVar>(1540L).value = value
        }
}

class ISCSI_TARGET_PORTAL_INFO_EXA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(848, 8)

    val InitiatorName: CPointer<ByteVar> get() = arrayMemberAt(0L)
    var InitiatorPortNumber: UInt
        get() = memberAt<UIntVar>(256L).value
        set(value) {
            memberAt<UIntVar>(256L).value = value
        }
    val SymbolicName: CPointer<ByteVar> get() = arrayMemberAt(260L)
    val Address: CPointer<ByteVar> get() = arrayMemberAt(516L)
    var Socket: UShort
        get() = memberAt<UShortVar>(772L).value
        set(value) {
            memberAt<UShortVar>(772L).value = value
        }
    var SecurityFlags: ULong
        get() = memberAt<ULongVar>(776L).value
        set(value) {
            memberAt<ULongVar>(776L).value = value
        }
    val LoginOptions: ISCSI_LOGIN_OPTIONS get() = memberAt(784L)
}

class ISCSI_TARGET_PORTAL_INFO_EXW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1616, 8)

    val InitiatorName: CPointer<UShortVar> get() = arrayMemberAt(0L)
    var InitiatorPortNumber: UInt
        get() = memberAt<UIntVar>(512L).value
        set(value) {
            memberAt<UIntVar>(512L).value = value
        }
    val SymbolicName: CPointer<UShortVar> get() = arrayMemberAt(516L)
    val Address: CPointer<UShortVar> get() = arrayMemberAt(1028L)
    var Socket: UShort
        get() = memberAt<UShortVar>(1540L).value
        set(value) {
            memberAt<UShortVar>(1540L).value = value
        }
    var SecurityFlags: ULong
        get() = memberAt<ULongVar>(1544L).value
        set(value) {
            memberAt<ULongVar>(1544L).value = value
        }
    val LoginOptions: ISCSI_LOGIN_OPTIONS get() = memberAt(1552L)
}

class ISCSI_UNIQUE_SESSION_ID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var AdapterUnique: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var AdapterSpecific: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class ISCSI_VERSION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var MajorVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var MinorVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var BuildNumber: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MPIO_PASS_THROUGH_PATH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    val PassThrough: SCSI_PASS_THROUGH get() = memberAt(0L)
    var Version: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var Length: UShort
        get() = memberAt<UShortVar>(60L).value
        set(value) {
            memberAt<UShortVar>(60L).value = value
        }
    var Flags: UByte
        get() = memberAt<UByteVar>(62L).value
        set(value) {
            memberAt<UByteVar>(62L).value = value
        }
    var PortNumber: UByte
        get() = memberAt<UByteVar>(63L).value
        set(value) {
            memberAt<UByteVar>(63L).value = value
        }
    var MpioPathId: ULong
        get() = memberAt<ULongVar>(64L).value
        set(value) {
            memberAt<ULongVar>(64L).value = value
        }
}

class MPIO_PASS_THROUGH_PATH32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    val PassThrough: SCSI_PASS_THROUGH32 get() = memberAt(0L)
    var Version: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var Length: UShort
        get() = memberAt<UShortVar>(48L).value
        set(value) {
            memberAt<UShortVar>(48L).value = value
        }
    var Flags: UByte
        get() = memberAt<UByteVar>(50L).value
        set(value) {
            memberAt<UByteVar>(50L).value = value
        }
    var PortNumber: UByte
        get() = memberAt<UByteVar>(51L).value
        set(value) {
            memberAt<UByteVar>(51L).value = value
        }
    var MpioPathId: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
}

class MPIO_PASS_THROUGH_PATH32_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var PassThroughOffset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Length: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var Flags: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    var PortNumber: UByte
        get() = memberAt<UByteVar>(11L).value
        set(value) {
            memberAt<UByteVar>(11L).value = value
        }
    var MpioPathId: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
}

class MPIO_PASS_THROUGH_PATH_DIRECT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    val PassThrough: SCSI_PASS_THROUGH_DIRECT get() = memberAt(0L)
    var Version: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var Length: UShort
        get() = memberAt<UShortVar>(60L).value
        set(value) {
            memberAt<UShortVar>(60L).value = value
        }
    var Flags: UByte
        get() = memberAt<UByteVar>(62L).value
        set(value) {
            memberAt<UByteVar>(62L).value = value
        }
    var PortNumber: UByte
        get() = memberAt<UByteVar>(63L).value
        set(value) {
            memberAt<UByteVar>(63L).value = value
        }
    var MpioPathId: ULong
        get() = memberAt<ULongVar>(64L).value
        set(value) {
            memberAt<ULongVar>(64L).value = value
        }
}

class MPIO_PASS_THROUGH_PATH_DIRECT32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    val PassThrough: SCSI_PASS_THROUGH_DIRECT32 get() = memberAt(0L)
    var Version: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var Length: UShort
        get() = memberAt<UShortVar>(60L).value
        set(value) {
            memberAt<UShortVar>(60L).value = value
        }
    var Flags: UByte
        get() = memberAt<UByteVar>(62L).value
        set(value) {
            memberAt<UByteVar>(62L).value = value
        }
    var PortNumber: UByte
        get() = memberAt<UByteVar>(63L).value
        set(value) {
            memberAt<UByteVar>(63L).value = value
        }
    var MpioPathId: ULong
        get() = memberAt<ULongVar>(64L).value
        set(value) {
            memberAt<ULongVar>(64L).value = value
        }
}

class MPIO_PASS_THROUGH_PATH_DIRECT32_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var PassThroughOffset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Length: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var Flags: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    var PortNumber: UByte
        get() = memberAt<UByteVar>(11L).value
        set(value) {
            memberAt<UByteVar>(11L).value = value
        }
    var MpioPathId: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
}

class MPIO_PASS_THROUGH_PATH_DIRECT_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var PassThroughOffset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Length: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var Flags: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    var PortNumber: UByte
        get() = memberAt<UByteVar>(11L).value
        set(value) {
            memberAt<UByteVar>(11L).value = value
        }
    var MpioPathId: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
}

class MPIO_PASS_THROUGH_PATH_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var PassThroughOffset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Length: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var Flags: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    var PortNumber: UByte
        get() = memberAt<UByteVar>(11L).value
        set(value) {
            memberAt<UByteVar>(11L).value = value
        }
    var MpioPathId: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
}

class MP_DEVICE_DATA_SET_RANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var StartingOffset: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var LengthInBytes: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

typealias MP_STORAGE_DIAGNOSTIC_LEVEL = Int

const val MpStorageDiagnosticLevelDefault: Int = 0

const val MpStorageDiagnosticLevelMax: Int = 1

typealias MP_STORAGE_DIAGNOSTIC_TARGET_TYPE = Int

const val MpStorageDiagnosticTargetTypeUndefined: Int = 0

const val MpStorageDiagnosticTargetTypeMiniport: Int = 2

const val MpStorageDiagnosticTargetTypeHbaFirmware: Int = 3

const val MpStorageDiagnosticTargetTypeMax: Int = 4

class NTSCSI_UNICODE_STRING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Length: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var MaximumLength: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Buffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class NVCACHE_HINT_PAYLOAD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    var Command: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Feature7_0: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Feature15_8: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var Count15_8: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var LBA7_0: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var LBA15_8: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var LBA23_16: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var LBA31_24: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    var LBA39_32: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var LBA47_40: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
    var Auxiliary7_0: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    var Auxiliary23_16: UByte
        get() = memberAt<UByteVar>(11L).value
        set(value) {
            memberAt<UByteVar>(11L).value = value
        }
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(12L)
}

class NVCACHE_PRIORITY_LEVEL_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var PriorityLevel: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val Reserved0: CPointer<UByteVar> get() = arrayMemberAt(1L)
    var ConsumedNVMSizeFraction: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ConsumedMappingResourcesFraction: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ConsumedNVMSizeForDirtyDataFraction: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ConsumedMappingResourcesForDirtyDataFraction: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Reserved1: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class NVCACHE_REQUEST_BLOCK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var NRBSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Function: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var NRBFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var NRBStatus: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Count: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var LBA: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var DataBufSize: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var NVCacheStatus: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var NVCacheSubStatus: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

typealias NVCACHE_STATUS = Int

const val NvCacheStatusUnknown: Int = 0

const val NvCacheStatusDisabling: Int = 1

const val NvCacheStatusDisabled: Int = 2

const val NvCacheStatusEnabled: Int = 3

typealias NVCACHE_TYPE = Int

const val NvCacheTypeUnknown: Int = 0

const val NvCacheTypeNone: Int = 1

const val NvCacheTypeWriteBack: Int = 2

const val NvCacheTypeWriteThrough: Int = 3

class NV_FEATURE_PARAMETER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var NVPowerModeEnabled: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var NVParameterReserv1: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var NVCmdEnabled: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var NVParameterReserv2: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var NVPowerModeVer: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var NVCmdVer: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var NVSize: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var NVReadSpeed: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var NVWrtSpeed: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    var DeviceSpinUpTime: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class NV_SEP_CACHE_PARAMETER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    class _Flags_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        class _CacheFlags_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            var _bitfield: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
        }

        val CacheFlags: _CacheFlags_e__Struct get() = memberAt(0L)
        var CacheFlagsSet: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Flags: _Flags_e__Union get() = memberAt(8L)
    var WriteCacheType: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
    var WriteCacheTypeEffective: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    val ParameterReserve1: CPointer<UByteVar> get() = arrayMemberAt(11L)
}

typealias NV_SEP_WRITE_CACHE_TYPE = Int

const val NVSEPWriteCacheTypeUnknown: Int = 0

const val NVSEPWriteCacheTypeNone: Int = 1

const val NVSEPWriteCacheTypeWriteBack: Int = 2

const val NVSEPWriteCacheTypeWriteThrough: Int = 3

class PERSISTENT_ISCSI_LOGIN_INFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1088, 8)

    val TargetName: CPointer<ByteVar> get() = arrayMemberAt(0L)
    var IsInformationalSession: UByte
        get() = memberAt<UByteVar>(224L).value
        set(value) {
            memberAt<UByteVar>(224L).value = value
        }
    val InitiatorInstance: CPointer<ByteVar> get() = arrayMemberAt(225L)
    var InitiatorPortNumber: UInt
        get() = memberAt<UIntVar>(484L).value
        set(value) {
            memberAt<UIntVar>(484L).value = value
        }
    val TargetPortal: ISCSI_TARGET_PORTALA get() = memberAt(488L)
    var SecurityFlags: ULong
        get() = memberAt<ULongVar>(1008L).value
        set(value) {
            memberAt<ULongVar>(1008L).value = value
        }
    var Mappings: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(1016L).value
        set(value) {
            memberAt<COpaquePointerVar>(1016L).value = value
        }
    val LoginOptions: ISCSI_LOGIN_OPTIONS get() = memberAt(1024L)
}

class PERSISTENT_ISCSI_LOGIN_INFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2080, 8)

    val TargetName: CPointer<UShortVar> get() = arrayMemberAt(0L)
    var IsInformationalSession: UByte
        get() = memberAt<UByteVar>(448L).value
        set(value) {
            memberAt<UByteVar>(448L).value = value
        }
    val InitiatorInstance: CPointer<UShortVar> get() = arrayMemberAt(450L)
    var InitiatorPortNumber: UInt
        get() = memberAt<UIntVar>(964L).value
        set(value) {
            memberAt<UIntVar>(964L).value = value
        }
    val TargetPortal: ISCSI_TARGET_PORTALW get() = memberAt(968L)
    var SecurityFlags: ULong
        get() = memberAt<ULongVar>(2000L).value
        set(value) {
            memberAt<ULongVar>(2000L).value = value
        }
    var Mappings: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(2008L).value
        set(value) {
            memberAt<COpaquePointerVar>(2008L).value = value
        }
    val LoginOptions: ISCSI_LOGIN_OPTIONS get() = memberAt(2016L)
}

class SCSI_ADAPTER_BUS_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var NumberOfBuses: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val BusData: CPointer<SCSI_BUS_DATA> get() = arrayMemberAt(4L)
}

class SCSI_ADDRESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Length: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var PortNumber: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var PathId: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var TargetId: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var Lun: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
}

class SCSI_BUS_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var NumberOfLogicalUnits: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var InitiatorBusId: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var InquiryDataOffset: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class SCSI_INQUIRY_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var PathId: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var TargetId: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Lun: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var DeviceClaimed: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var InquiryDataLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var NextInquiryDataOffset: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val InquiryData: CPointer<UByteVar> get() = arrayMemberAt(12L)
}

class SCSI_LUN_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var OSLUN: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var TargetLUN: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class SCSI_PASS_THROUGH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var Length: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var ScsiStatus: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var PathId: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var TargetId: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var Lun: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var CdbLength: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var SenseInfoLength: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    var DataIn: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var DataTransferLength: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var TimeOutValue: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var DataBufferOffset: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var SenseInfoOffset: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    val Cdb: CPointer<UByteVar> get() = arrayMemberAt(36L)
}

class SCSI_PASS_THROUGH32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 4)

    var Length: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var ScsiStatus: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var PathId: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var TargetId: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var Lun: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var CdbLength: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var SenseInfoLength: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    var DataIn: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var DataTransferLength: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var TimeOutValue: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var DataBufferOffset: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var SenseInfoOffset: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val Cdb: CPointer<UByteVar> get() = arrayMemberAt(28L)
}

class SCSI_PASS_THROUGH32_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(52, 4)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Length: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var CdbLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var StorAddressLength: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ScsiStatus: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var SenseInfoLength: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
    var DataDirection: UByte
        get() = memberAt<UByteVar>(18L).value
        set(value) {
            memberAt<UByteVar>(18L).value = value
        }
    var Reserved: UByte
        get() = memberAt<UByteVar>(19L).value
        set(value) {
            memberAt<UByteVar>(19L).value = value
        }
    var TimeOutValue: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var StorAddressOffset: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var SenseInfoOffset: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var DataOutTransferLength: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var DataInTransferLength: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var DataOutBufferOffset: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var DataInBufferOffset: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    val Cdb: CPointer<UByteVar> get() = arrayMemberAt(48L)
}

class SCSI_PASS_THROUGH_DIRECT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var Length: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var ScsiStatus: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var PathId: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var TargetId: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var Lun: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var CdbLength: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var SenseInfoLength: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    var DataIn: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var DataTransferLength: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var TimeOutValue: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var DataBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var SenseInfoOffset: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    val Cdb: CPointer<UByteVar> get() = arrayMemberAt(36L)
}

class SCSI_PASS_THROUGH_DIRECT32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var Length: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var ScsiStatus: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var PathId: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var TargetId: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var Lun: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var CdbLength: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var SenseInfoLength: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    var DataIn: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var DataTransferLength: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var TimeOutValue: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var DataBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var SenseInfoOffset: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    val Cdb: CPointer<UByteVar> get() = arrayMemberAt(36L)
}

class SCSI_PASS_THROUGH_DIRECT32_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Length: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var CdbLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var StorAddressLength: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ScsiStatus: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var SenseInfoLength: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
    var DataDirection: UByte
        get() = memberAt<UByteVar>(18L).value
        set(value) {
            memberAt<UByteVar>(18L).value = value
        }
    var Reserved: UByte
        get() = memberAt<UByteVar>(19L).value
        set(value) {
            memberAt<UByteVar>(19L).value = value
        }
    var TimeOutValue: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var StorAddressOffset: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var SenseInfoOffset: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var DataOutTransferLength: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var DataInTransferLength: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var DataOutBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var DataInBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    val Cdb: CPointer<UByteVar> get() = arrayMemberAt(56L)
}

class SCSI_PASS_THROUGH_DIRECT_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Length: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var CdbLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var StorAddressLength: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ScsiStatus: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var SenseInfoLength: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
    var DataDirection: UByte
        get() = memberAt<UByteVar>(18L).value
        set(value) {
            memberAt<UByteVar>(18L).value = value
        }
    var Reserved: UByte
        get() = memberAt<UByteVar>(19L).value
        set(value) {
            memberAt<UByteVar>(19L).value = value
        }
    var TimeOutValue: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var StorAddressOffset: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var SenseInfoOffset: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var DataOutTransferLength: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var DataInTransferLength: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var DataOutBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var DataInBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    val Cdb: CPointer<UByteVar> get() = arrayMemberAt(56L)
}

class SCSI_PASS_THROUGH_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Length: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var CdbLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var StorAddressLength: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ScsiStatus: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var SenseInfoLength: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
    var DataDirection: UByte
        get() = memberAt<UByteVar>(18L).value
        set(value) {
            memberAt<UByteVar>(18L).value = value
        }
    var Reserved: UByte
        get() = memberAt<UByteVar>(19L).value
        set(value) {
            memberAt<UByteVar>(19L).value = value
        }
    var TimeOutValue: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var StorAddressOffset: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var SenseInfoOffset: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var DataOutTransferLength: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var DataInTransferLength: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var DataOutBufferOffset: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var DataInBufferOffset: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    val Cdb: CPointer<UByteVar> get() = arrayMemberAt(56L)
}

class SRB_IO_CONTROL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var HeaderLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Signature: CPointer<UByteVar> get() = arrayMemberAt(4L)
    var Timeout: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ControlCode: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ReturnCode: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var Length: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class STORAGE_BOOT_PARTITION_ACTIVATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var BPID: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    val Reserved0: CPointer<UByteVar> get() = arrayMemberAt(9L)
}

class STORAGE_BOOT_PARTITION_DOWNLOAD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var BPID: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var Offset: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var BufferSize: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    val ImageBuffer: CPointer<UByteVar> get() = arrayMemberAt(32L)
}

class STORAGE_BOOT_PARTITION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var BPSZ: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var ImagePayloadAlignment: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ImagePayloadMaxSize: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var SlotCount: UByte
        get() = memberAt<UByteVar>(24L).value
        set(value) {
            memberAt<UByteVar>(24L).value = value
        }
    var ABPID: UByte
        get() = memberAt<UByteVar>(25L).value
        set(value) {
            memberAt<UByteVar>(25L).value = value
        }
}

class STORAGE_DIAGNOSTIC_MP_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 4)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var TargetType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var Level: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    val ProviderId: GUID get() = memberAt(16L)
    var BufferSize: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    val DataBuffer: CPointer<UByteVar> get() = arrayMemberAt(40L)
}

class STORAGE_ENDURANCE_DATA_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 4)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val EnduranceInfo: STORAGE_ENDURANCE_INFO get() = memberAt(8L)
}

class STORAGE_ENDURANCE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

    class _Flags_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var _bitfield: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var ValidFields: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var GroupId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Flags: _Flags_e__Struct get() = memberAt(8L)
    var LifePercentage: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val BytesReadCount: CPointer<UByteVar> get() = arrayMemberAt(16L)
    val ByteWriteCount: CPointer<UByteVar> get() = arrayMemberAt(32L)
}

class STORAGE_FIRMWARE_ACTIVATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var SlotToActivate: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    val Reserved0: CPointer<UByteVar> get() = arrayMemberAt(9L)
}

class STORAGE_FIRMWARE_DOWNLOAD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Offset: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var BufferSize: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    val ImageBuffer: CPointer<UByteVar> get() = arrayMemberAt(24L)
}

class STORAGE_FIRMWARE_DOWNLOAD_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Offset: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var BufferSize: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var Slot: UByte
        get() = memberAt<UByteVar>(24L).value
        set(value) {
            memberAt<UByteVar>(24L).value = value
        }
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(25L)
    var ImageSize: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    val ImageBuffer: CPointer<UByteVar> get() = arrayMemberAt(32L)
}

class STORAGE_FIRMWARE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var UpgradeSupport: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var SlotCount: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
    var ActiveSlot: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    var PendingActivateSlot: UByte
        get() = memberAt<UByteVar>(11L).value
        set(value) {
            memberAt<UByteVar>(11L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val Slot: CPointer<STORAGE_FIRMWARE_SLOT_INFO> get() = arrayMemberAt(16L)
}

class STORAGE_FIRMWARE_INFO_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var UpgradeSupport: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var SlotCount: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
    var ActiveSlot: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    var PendingActivateSlot: UByte
        get() = memberAt<UByteVar>(11L).value
        set(value) {
            memberAt<UByteVar>(11L).value = value
        }
    var FirmwareShared: UByte
        get() = memberAt<UByteVar>(12L).value
        set(value) {
            memberAt<UByteVar>(12L).value = value
        }
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(13L)
    var ImagePayloadAlignment: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ImagePayloadMaxSize: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val Slot: CPointer<STORAGE_FIRMWARE_SLOT_INFO_V2> get() = arrayMemberAt(24L)
}

class STORAGE_FIRMWARE_SLOT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Revision_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        val Info: CPointer<UByteVar> get() = arrayMemberAt(0L)
        var AsUlonglong: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    var SlotNumber: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var ReadOnly: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(2L)
    val Revision: _Revision_e__Union get() = memberAt(8L)
}

class STORAGE_FIRMWARE_SLOT_INFO_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 1)

    var SlotNumber: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var ReadOnly: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(2L)
    val Revision: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

typealias TARGETPROTOCOLTYPE = Int

const val ISCSI_TCP_PROTOCOL_TYPE: Int = 0

typealias TARGET_INFORMATION_CLASS = Int

const val ProtocolType: Int = 0

const val TargetAlias: Int = 1

const val DiscoveryMechanisms: Int = 2

const val PortalGroups: Int = 3

const val PersistentTargetMappings: Int = 4

const val InitiatorName: Int = 5

const val TargetFlags: Int = 6

const val LoginOptions: Int = 7

typealias _ADAPTER_OBJECT = Long

