@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.windowsprogramming

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(229)

class ACTCTX_SECTION_KEYED_DATA_2600(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulDataFormatVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var lpData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ulLength: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var lpSectionGlobalData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ulSectionGlobalDataLength: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var lpSectionBase: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var ulSectionTotalLength: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var hActCtx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var ulAssemblyRosterIndex: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
}

class ACTCTX_SECTION_KEYED_DATA_ASSEMBLY_METADATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var lpInformation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var lpSectionBase: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ulSectionLength: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var lpSectionGlobalDataBase: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ulSectionGlobalDataLength: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class ACTIVATION_CONTEXT_BASIC_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var hActCtx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

const val WLDP_DLL: String = "WLDP.DLL"

const val WLDP_GETLOCKDOWNPOLICY_FN: String = "WldpGetLockdownPolicy"

const val WLDP_ISCLASSINAPPROVEDLIST_FN: String = "WldpIsClassInApprovedList"

const val WLDP_SETDYNAMICCODETRUST_FN: String = "WldpSetDynamicCodeTrust"

const val WLDP_ISDYNAMICCODEPOLICYENABLED_FN: String = "WldpIsDynamicCodePolicyEnabled"

const val WLDP_QUERYDANAMICCODETRUST_FN: String = "WldpQueryDynamicCodeTrust"

const val WLDP_QUERYDYNAMICCODETRUST_FN: String = "WldpQueryDynamicCodeTrust"

const val WLDP_QUERYWINDOWSLOCKDOWNMODE_FN: String = "WldpQueryWindowsLockdownMode"

const val WLDP_SETWINDOWSLOCKDOWNRESTRICTION_FN: String = "WldpSetWindowsLockdownRestriction"

const val WLDP_QUERYDEVICESECURITYINFORMATION_FN: String = "WldpQueryDeviceSecurityInformation"

const val WLDP_QUERYWINDOWSLOCKDOWNRESTRICTION_FN: String = "WldpQueryWindowsLockdownRestriction"

const val WLDP_ISAPPAPPROVEDBYPOLICY_FN: String = "WldpIsAppApprovedByPolicy"

const val WLDP_QUERYPOLICYSETTINGENABLED_FN: String = "WldpQueryPolicySettingEnabled"

const val WLDP_QUERYPOLICYSETTINGENABLED2_FN: String = "WldpQueryPolicySettingEnabled2"

const val WLDP_ISWCOSPRODUCTIONCONFIGURATION_FN: String = "WldpIsWcosProductionConfiguration"

const val WLDP_RESETWCOSPRODUCTIONCONFIGURATION_FN: String = "WldpResetWcosProductionConfiguration"

const val WLDP_ISPRODUCTIONCONFIGURATION_FN: String = "WldpIsProductionConfiguration"

const val WLDP_RESETPRODUCTIONCONFIGURATION_FN: String = "WldpResetProductionConfiguration"

const val WLDP_CANEXECUTEBUFFER_FN: String = "WldpCanExecuteBuffer"

const val WLDP_CANEXECUTEFILE_FN: String = "WldpCanExecuteFile"

const val WLDP_CANEXECUTEFILEFROMDETACHEDSIGNATURE_FN: String = "WldpCanExecuteFileFromDetachedSignature"

const val WLDP_QUERYSECURITYPOLICY_FN: String = "WldpQuerySecurityPolicy"

const val WLDP_LOCKDOWN_UNDEFINED: UInt = 0x0u

const val WLDP_LOCKDOWN_DEFINED_FLAG: UInt = 0x80000000u

const val WLDP_LOCKDOWN_CONFIG_CI_FLAG: UInt = 0x1u

const val WLDP_LOCKDOWN_CONFIG_CI_AUDIT_FLAG: UInt = 0x2u

const val WLDP_LOCKDOWN_UMCIENFORCE_FLAG: UInt = 0x4u

const val WLDP_LOCKDOWN_AUDIT_FLAG: UInt = 0x8u

const val WLDP_LOCKDOWN_EXCLUSION_FLAG: UInt = 0x10u

const val WLDP_LOCKDOWN_OFF: UInt = 0x80000000u

const val WLDP_HOST_INFORMATION_REVISION: UInt = 0x1u

const val WLDP_FLAGS_SKIPSIGNATUREVALIDATION: UInt = 0x100u

const val MAX_TDI_ENTITIES: UInt = 0x1000u

const val INFO_CLASS_GENERIC: UInt = 0x100u

const val INFO_CLASS_PROTOCOL: UInt = 0x200u

const val INFO_CLASS_IMPLEMENTATION: UInt = 0x300u

const val INFO_TYPE_PROVIDER: UInt = 0x100u

const val INFO_TYPE_ADDRESS_OBJECT: UInt = 0x200u

const val INFO_TYPE_CONNECTION: UInt = 0x300u

const val ENTITY_LIST_ID: UInt = 0x0u

const val INVALID_ENTITY_INSTANCE: Int = -1

const val CONTEXT_SIZE: UInt = 0x10u

const val ENTITY_TYPE_ID: UInt = 0x1u

const val CO_TL_NBF: UInt = 0x400u

const val CO_TL_SPX: UInt = 0x402u

const val CO_TL_TCP: UInt = 0x404u

const val CO_TL_SPP: UInt = 0x406u

const val CL_TL_NBF: UInt = 0x401u

const val CL_TL_UDP: UInt = 0x403u

const val ER_ICMP: UInt = 0x380u

const val CL_NL_IPX: UInt = 0x301u

const val CL_NL_IP: UInt = 0x303u

const val AT_ARP: UInt = 0x280u

const val AT_NULL: UInt = 0x282u

const val IF_GENERIC: UInt = 0x200u

const val IF_MIB: UInt = 0x202u

const val IOCTL_TDI_TL_IO_CONTROL_ENDPOINT: UInt = 0x210038u

const val DCI_VERSION: UInt = 0x100u

const val DCICREATEPRIMARYSURFACE: UInt = 0x1u

const val DCICREATEOFFSCREENSURFACE: UInt = 0x2u

const val DCICREATEOVERLAYSURFACE: UInt = 0x3u

const val DCIENUMSURFACE: UInt = 0x4u

const val DCIESCAPE: UInt = 0x5u

const val DCI_OK: UInt = 0x0u

const val DCI_FAIL_GENERIC: Int = -1

const val DCI_FAIL_UNSUPPORTEDVERSION: Int = -2

const val DCI_FAIL_INVALIDSURFACE: Int = -3

const val DCI_FAIL_UNSUPPORTED: Int = -4

const val DCI_ERR_CURRENTLYNOTAVAIL: Int = -5

const val DCI_ERR_INVALIDRECT: Int = -6

const val DCI_ERR_UNSUPPORTEDFORMAT: Int = -7

const val DCI_ERR_UNSUPPORTEDMASK: Int = -8

const val DCI_ERR_TOOBIGHEIGHT: Int = -9

const val DCI_ERR_TOOBIGWIDTH: Int = -10

const val DCI_ERR_TOOBIGSIZE: Int = -11

const val DCI_ERR_OUTOFMEMORY: Int = -12

const val DCI_ERR_INVALIDPOSITION: Int = -13

const val DCI_ERR_INVALIDSTRETCH: Int = -14

const val DCI_ERR_INVALIDCLIPLIST: Int = -15

const val DCI_ERR_SURFACEISOBSCURED: Int = -16

const val DCI_ERR_XALIGN: Int = -17

const val DCI_ERR_YALIGN: Int = -18

const val DCI_ERR_XYALIGN: Int = -19

const val DCI_ERR_WIDTHALIGN: Int = -20

const val DCI_ERR_HEIGHTALIGN: Int = -21

const val DCI_STATUS_POINTERCHANGED: UInt = 0x1u

const val DCI_STATUS_STRIDECHANGED: UInt = 0x2u

const val DCI_STATUS_FORMATCHANGED: UInt = 0x4u

const val DCI_STATUS_SURFACEINFOCHANGED: UInt = 0x8u

const val DCI_STATUS_CHROMAKEYCHANGED: UInt = 0x10u

const val DCI_STATUS_WASSTILLDRAWING: UInt = 0x20u

const val DCI_SURFACE_TYPE: UInt = 0xfu

const val DCI_PRIMARY: UInt = 0x0u

const val DCI_OFFSCREEN: UInt = 0x1u

const val DCI_OVERLAY: UInt = 0x2u

const val DCI_VISIBLE: UInt = 0x10u

const val DCI_CHROMAKEY: UInt = 0x20u

const val DCI_1632_ACCESS: UInt = 0x40u

const val DCI_DWORDSIZE: UInt = 0x80u

const val DCI_DWORDALIGN: UInt = 0x100u

const val DCI_WRITEONLY: UInt = 0x200u

const val DCI_ASYNC: UInt = 0x400u

const val DCI_CAN_STRETCHX: UInt = 0x1000u

const val DCI_CAN_STRETCHY: UInt = 0x2000u

const val DCI_CAN_STRETCHXN: UInt = 0x4000u

const val DCI_CAN_STRETCHYN: UInt = 0x8000u

const val DCI_CANOVERLAY: UInt = 0x10000u

const val FILE_FLAG_OPEN_REQUIRING_OPLOCK: UInt = 0x40000u

const val FILE_FLAG_IGNORE_IMPERSONATED_DEVICEMAP: UInt = 0x20000u

const val FILE_FLAG_DISALLOW_PATH_REDIRECTS: UInt = 0x10000u

const val FAIL_FAST_GENERATE_EXCEPTION_ADDRESS: UInt = 0x1u

const val FAIL_FAST_NO_HARD_ERROR_DLG: UInt = 0x2u

const val SP_SERIALCOMM: UInt = 0x1u

const val PST_UNSPECIFIED: UInt = 0x0u

const val PST_RS232: UInt = 0x1u

const val PST_PARALLELPORT: UInt = 0x2u

const val PST_RS422: UInt = 0x3u

const val PST_RS423: UInt = 0x4u

const val PST_RS449: UInt = 0x5u

const val PST_MODEM: UInt = 0x6u

const val PST_FAX: UInt = 0x21u

const val PST_SCANNER: UInt = 0x22u

const val PST_NETWORK_BRIDGE: UInt = 0x100u

const val PST_LAT: UInt = 0x101u

const val PST_TCPIP_TELNET: UInt = 0x102u

const val PST_X25: UInt = 0x103u

const val PCF_DTRDSR: UInt = 0x1u

const val PCF_RTSCTS: UInt = 0x2u

const val PCF_RLSD: UInt = 0x4u

const val PCF_PARITY_CHECK: UInt = 0x8u

const val PCF_XONXOFF: UInt = 0x10u

const val PCF_SETXCHAR: UInt = 0x20u

const val PCF_TOTALTIMEOUTS: UInt = 0x40u

const val PCF_INTTIMEOUTS: UInt = 0x80u

const val PCF_SPECIALCHARS: UInt = 0x100u

const val PCF_16BITMODE: UInt = 0x200u

const val SP_PARITY: UInt = 0x1u

const val SP_BAUD: UInt = 0x2u

const val SP_DATABITS: UInt = 0x4u

const val SP_STOPBITS: UInt = 0x8u

const val SP_HANDSHAKING: UInt = 0x10u

const val SP_PARITY_CHECK: UInt = 0x20u

const val SP_RLSD: UInt = 0x40u

const val BAUD_075: UInt = 0x1u

const val BAUD_110: UInt = 0x2u

const val BAUD_134_5: UInt = 0x4u

const val BAUD_150: UInt = 0x8u

const val BAUD_300: UInt = 0x10u

const val BAUD_600: UInt = 0x20u

const val BAUD_1200: UInt = 0x40u

const val BAUD_1800: UInt = 0x80u

const val BAUD_2400: UInt = 0x100u

const val BAUD_4800: UInt = 0x200u

const val BAUD_7200: UInt = 0x400u

const val BAUD_9600: UInt = 0x800u

const val BAUD_14400: UInt = 0x1000u

const val BAUD_19200: UInt = 0x2000u

const val BAUD_38400: UInt = 0x4000u

const val BAUD_56K: UInt = 0x8000u

const val BAUD_128K: UInt = 0x10000u

const val BAUD_115200: UInt = 0x20000u

const val BAUD_57600: UInt = 0x40000u

const val BAUD_USER: UInt = 0x10000000u

const val COMMPROP_INITIALIZED: UInt = 0xe73cf52eu

const val DTR_CONTROL_DISABLE: UInt = 0x0u

const val DTR_CONTROL_ENABLE: UInt = 0x1u

const val DTR_CONTROL_HANDSHAKE: UInt = 0x2u

const val RTS_CONTROL_DISABLE: UInt = 0x0u

const val RTS_CONTROL_ENABLE: UInt = 0x1u

const val RTS_CONTROL_HANDSHAKE: UInt = 0x2u

const val RTS_CONTROL_TOGGLE: UInt = 0x3u

const val GMEM_NOCOMPACT: UInt = 0x10u

const val GMEM_NODISCARD: UInt = 0x20u

const val GMEM_MODIFY: UInt = 0x80u

const val GMEM_DISCARDABLE: UInt = 0x100u

const val GMEM_NOT_BANKED: UInt = 0x1000u

const val GMEM_SHARE: UInt = 0x2000u

const val GMEM_DDESHARE: UInt = 0x2000u

const val GMEM_NOTIFY: UInt = 0x4000u

const val GMEM_LOWER: UInt = 0x1000u

const val GMEM_VALID_FLAGS: UInt = 0x7f72u

const val GMEM_INVALID_HANDLE: UInt = 0x8000u

const val GMEM_DISCARDED: UInt = 0x4000u

const val GMEM_LOCKCOUNT: UInt = 0xffu

const val THREAD_PRIORITY_ERROR_RETURN: UInt = 0x7fffffffu

const val DRIVE_UNKNOWN: UInt = 0x0u

const val DRIVE_NO_ROOT_DIR: UInt = 0x1u

const val DRIVE_REMOVABLE: UInt = 0x2u

const val DRIVE_FIXED: UInt = 0x3u

const val DRIVE_REMOTE: UInt = 0x4u

const val DRIVE_CDROM: UInt = 0x5u

const val DRIVE_RAMDISK: UInt = 0x6u

const val IGNORE: UInt = 0x0u

const val CBR_110: UInt = 0x6eu

const val CBR_300: UInt = 0x12cu

const val CBR_600: UInt = 0x258u

const val CBR_1200: UInt = 0x4b0u

const val CBR_2400: UInt = 0x960u

const val CBR_4800: UInt = 0x12c0u

const val CBR_9600: UInt = 0x2580u

const val CBR_14400: UInt = 0x3840u

const val CBR_19200: UInt = 0x4b00u

const val CBR_38400: UInt = 0x9600u

const val CBR_56000: UInt = 0xdac0u

const val CBR_57600: UInt = 0xe100u

const val CBR_115200: UInt = 0x1c200u

const val CBR_128000: UInt = 0x1f400u

const val CBR_256000: UInt = 0x3e800u

const val CE_TXFULL: UInt = 0x100u

const val CE_PTO: UInt = 0x200u

const val CE_IOE: UInt = 0x400u

const val CE_DNS: UInt = 0x800u

const val CE_OOP: UInt = 0x1000u

const val CE_MODE: UInt = 0x8000u

const val IE_BADID: Int = -1

const val IE_OPEN: Int = -2

const val IE_NOPEN: Int = -3

const val IE_MEMORY: Int = -4

const val IE_DEFAULT: Int = -5

const val IE_HARDWARE: Int = -10

const val IE_BYTESIZE: Int = -11

const val IE_BAUDRATE: Int = -12

const val RESETDEV: UInt = 0x7u

const val LPTx: UInt = 0x80u

const val S_QUEUEEMPTY: UInt = 0x0u

const val S_THRESHOLD: UInt = 0x1u

const val S_ALLTHRESHOLD: UInt = 0x2u

const val S_NORMAL: UInt = 0x0u

const val S_LEGATO: UInt = 0x1u

const val S_STACCATO: UInt = 0x2u

const val S_PERIOD512: UInt = 0x0u

const val S_PERIOD1024: UInt = 0x1u

const val S_PERIOD2048: UInt = 0x2u

const val S_PERIODVOICE: UInt = 0x3u

const val S_WHITE512: UInt = 0x4u

const val S_WHITE1024: UInt = 0x5u

const val S_WHITE2048: UInt = 0x6u

const val S_WHITEVOICE: UInt = 0x7u

const val S_SERDVNA: Int = -1

const val S_SEROFM: Int = -2

const val S_SERMACT: Int = -3

const val S_SERQFUL: Int = -4

const val S_SERBDNT: Int = -5

const val S_SERDLN: Int = -6

const val S_SERDCC: Int = -7

const val S_SERDTP: Int = -8

const val S_SERDVL: Int = -9

const val S_SERDMD: Int = -10

const val S_SERDSH: Int = -11

const val S_SERDPT: Int = -12

const val S_SERDFQ: Int = -13

const val S_SERDDR: Int = -14

const val S_SERDSR: Int = -15

const val S_SERDST: Int = -16

const val FS_CASE_IS_PRESERVED: UInt = 0x2u

const val FS_CASE_SENSITIVE: UInt = 0x1u

const val FS_UNICODE_STORED_ON_DISK: UInt = 0x4u

const val FS_PERSISTENT_ACLS: UInt = 0x8u

const val FS_VOL_IS_COMPRESSED: UInt = 0x8000u

const val FS_FILE_COMPRESSION: UInt = 0x10u

const val FS_FILE_ENCRYPTION: UInt = 0x20000u

const val OFS_MAXPATHNAME: UInt = 0x80u

const val MAXINTATOM: UInt = 0xc000u

const val SCS_32BIT_BINARY: UInt = 0x0u

const val SCS_DOS_BINARY: UInt = 0x1u

const val SCS_WOW_BINARY: UInt = 0x2u

const val SCS_PIF_BINARY: UInt = 0x3u

const val SCS_POSIX_BINARY: UInt = 0x4u

const val SCS_OS216_BINARY: UInt = 0x5u

const val SCS_64BIT_BINARY: UInt = 0x6u

const val SCS_THIS_PLATFORM_BINARY: UInt = 0x6u

const val FIBER_FLAG_FLOAT_SWITCH: UInt = 0x1u

const val UMS_VERSION: UInt = 0x100u

const val FILE_SKIP_COMPLETION_PORT_ON_SUCCESS: UInt = 0x1u

const val FILE_SKIP_SET_EVENT_ON_HANDLE: UInt = 0x2u

const val CRITICAL_SECTION_NO_DEBUG_INFO: UInt = 0x1000000u

const val HINSTANCE_ERROR: UInt = 0x20u

const val FORMAT_MESSAGE_MAX_WIDTH_MASK: UInt = 0xffu

const val FILE_ENCRYPTABLE: UInt = 0x0u

const val FILE_IS_ENCRYPTED: UInt = 0x1u

const val FILE_SYSTEM_ATTR: UInt = 0x2u

const val FILE_ROOT_DIR: UInt = 0x3u

const val FILE_SYSTEM_DIR: UInt = 0x4u

const val FILE_UNKNOWN: UInt = 0x5u

const val FILE_SYSTEM_NOT_SUPPORT: UInt = 0x6u

const val FILE_USER_DISALLOWED: UInt = 0x7u

const val FILE_READ_ONLY: UInt = 0x8u

const val FILE_DIR_DISALLOWED: UInt = 0x9u

const val EFS_USE_RECOVERY_KEYS: UInt = 0x1u

const val CREATE_FOR_IMPORT: UInt = 0x1u

const val CREATE_FOR_DIR: UInt = 0x2u

const val OVERWRITE_HIDDEN: UInt = 0x4u

const val EFSRPC_SECURE_ONLY: UInt = 0x8u

const val EFS_DROP_ALTERNATE_STREAMS: UInt = 0x10u

const val BACKUP_INVALID: UInt = 0x0u

const val BACKUP_GHOSTED_FILE_EXTENTS: UInt = 0xbu

const val STREAM_NORMAL_ATTRIBUTE: UInt = 0x0u

const val STREAM_MODIFIED_WHEN_READ: UInt = 0x1u

const val STREAM_CONTAINS_SECURITY: UInt = 0x2u

const val STREAM_CONTAINS_PROPERTIES: UInt = 0x4u

const val STREAM_SPARSE_ATTRIBUTE: UInt = 0x8u

const val STREAM_CONTAINS_GHOSTED_FILE_EXTENTS: UInt = 0x10u

const val STARTF_HOLOGRAPHIC: UInt = 0x40000u

const val SHUTDOWN_NORETRY: UInt = 0x1u

const val PROTECTION_LEVEL_SAME: UInt = 0xffffffffu

const val ATOM_FLAG_GLOBAL: UInt = 0x2u

const val GET_SYSTEM_WOW64_DIRECTORY_NAME_A_A: String = "GetSystemWow64DirectoryA"

const val GET_SYSTEM_WOW64_DIRECTORY_NAME_A_W: String = "GetSystemWow64DirectoryA"

const val GET_SYSTEM_WOW64_DIRECTORY_NAME_A_T: String = "GetSystemWow64DirectoryA"

const val GET_SYSTEM_WOW64_DIRECTORY_NAME_W_A: String = "GetSystemWow64DirectoryW"

const val GET_SYSTEM_WOW64_DIRECTORY_NAME_W_W: String = "GetSystemWow64DirectoryW"

const val GET_SYSTEM_WOW64_DIRECTORY_NAME_W_T: String = "GetSystemWow64DirectoryW"

const val GET_SYSTEM_WOW64_DIRECTORY_NAME_T_A: String = "GetSystemWow64DirectoryW"

const val GET_SYSTEM_WOW64_DIRECTORY_NAME_T_W: String = "GetSystemWow64DirectoryW"

const val GET_SYSTEM_WOW64_DIRECTORY_NAME_T_T: String = "GetSystemWow64DirectoryW"

const val BASE_SEARCH_PATH_ENABLE_SAFE_SEARCHMODE: UInt = 0x1u

const val BASE_SEARCH_PATH_DISABLE_SAFE_SEARCHMODE: UInt = 0x10000u

const val BASE_SEARCH_PATH_PERMANENT: UInt = 0x8000u

const val EVENTLOG_FULL_INFO: UInt = 0x0u

const val OPERATION_API_VERSION: UInt = 0x1u

const val MAX_COMPUTERNAME_LENGTH: UInt = 0xfu

const val LOGON32_PROVIDER_WINNT35: UInt = 0x1u

const val LOGON32_PROVIDER_VIRTUAL: UInt = 0x4u

const val LOGON_ZERO_PASSWORD_BUFFER: UInt = 0x80000000u

const val HW_PROFILE_GUIDLEN: UInt = 0x27u

const val DOCKINFO_UNDOCKED: UInt = 0x1u

const val DOCKINFO_DOCKED: UInt = 0x2u

const val DOCKINFO_USER_SUPPLIED: UInt = 0x4u

const val TC_NORMAL: UInt = 0x0u

const val TC_HARDERR: UInt = 0x1u

const val TC_GP_TRAP: UInt = 0x2u

const val TC_SIGNAL: UInt = 0x3u

const val AC_LINE_OFFLINE: UInt = 0x0u

const val AC_LINE_ONLINE: UInt = 0x1u

const val AC_LINE_BACKUP_POWER: UInt = 0x2u

const val AC_LINE_UNKNOWN: UInt = 0xffu

const val BATTERY_FLAG_HIGH: UInt = 0x1u

const val BATTERY_FLAG_LOW: UInt = 0x2u

const val BATTERY_FLAG_CRITICAL: UInt = 0x4u

const val BATTERY_FLAG_CHARGING: UInt = 0x8u

const val BATTERY_FLAG_NO_BATTERY: UInt = 0x80u

const val BATTERY_FLAG_UNKNOWN: UInt = 0xffu

const val BATTERY_PERCENTAGE_UNKNOWN: UInt = 0xffu

const val SYSTEM_STATUS_FLAG_POWER_SAVING_ON: UInt = 0x1u

const val BATTERY_LIFE_UNKNOWN: UInt = 0xffffffffu

const val ACTCTX_FLAG_PROCESSOR_ARCHITECTURE_VALID: UInt = 0x1u

const val ACTCTX_FLAG_LANGID_VALID: UInt = 0x2u

const val ACTCTX_FLAG_ASSEMBLY_DIRECTORY_VALID: UInt = 0x4u

const val ACTCTX_FLAG_RESOURCE_NAME_VALID: UInt = 0x8u

const val ACTCTX_FLAG_SET_PROCESS_DEFAULT: UInt = 0x10u

const val ACTCTX_FLAG_APPLICATION_NAME_VALID: UInt = 0x20u

const val ACTCTX_FLAG_SOURCE_IS_ASSEMBLYREF: UInt = 0x40u

const val ACTCTX_FLAG_HMODULE_VALID: UInt = 0x80u

const val DEACTIVATE_ACTCTX_FLAG_FORCE_EARLY_DEACTIVATION: UInt = 0x1u

const val FIND_ACTCTX_SECTION_KEY_RETURN_HACTCTX: UInt = 0x1u

const val FIND_ACTCTX_SECTION_KEY_RETURN_FLAGS: UInt = 0x2u

const val FIND_ACTCTX_SECTION_KEY_RETURN_ASSEMBLY_METADATA: UInt = 0x4u

const val ACTIVATION_CONTEXT_BASIC_INFORMATION_DEFINED: UInt = 0x1u

const val QUERY_ACTCTX_FLAG_USE_ACTIVE_ACTCTX: UInt = 0x4u

const val QUERY_ACTCTX_FLAG_ACTCTX_IS_HMODULE: UInt = 0x8u

const val QUERY_ACTCTX_FLAG_ACTCTX_IS_ADDRESS: UInt = 0x10u

const val QUERY_ACTCTX_FLAG_NO_ADDREF: UInt = 0x80000000u

const val RESTART_MAX_CMD_LINE: UInt = 0x400u

const val RECOVERY_DEFAULT_PING_INTERVAL: UInt = 0x1388u

const val FILE_RENAME_FLAG_REPLACE_IF_EXISTS: UInt = 0x1u

const val FILE_RENAME_FLAG_POSIX_SEMANTICS: UInt = 0x2u

const val FILE_RENAME_FLAG_SUPPRESS_PIN_STATE_INHERITANCE: UInt = 0x4u

const val STORAGE_INFO_FLAGS_ALIGNED_DEVICE: UInt = 0x1u

const val STORAGE_INFO_FLAGS_PARTITION_ALIGNED_ON_DEVICE: UInt = 0x2u

const val STORAGE_INFO_OFFSET_UNKNOWN: UInt = 0xffffffffu

const val REMOTE_PROTOCOL_INFO_FLAG_LOOPBACK: UInt = 0x1u

const val REMOTE_PROTOCOL_INFO_FLAG_OFFLINE: UInt = 0x2u

const val REMOTE_PROTOCOL_INFO_FLAG_PERSISTENT_HANDLE: UInt = 0x4u

const val RPI_FLAG_SMB2_SHARECAP_TIMEWARP: UInt = 0x2u

const val RPI_FLAG_SMB2_SHARECAP_DFS: UInt = 0x8u

const val RPI_FLAG_SMB2_SHARECAP_CONTINUOUS_AVAILABILITY: UInt = 0x10u

const val RPI_FLAG_SMB2_SHARECAP_SCALEOUT: UInt = 0x20u

const val RPI_FLAG_SMB2_SHARECAP_CLUSTER: UInt = 0x40u

const val RPI_SMB2_SHAREFLAG_ENCRYPT_DATA: UInt = 0x1u

const val RPI_SMB2_SHAREFLAG_COMPRESS_DATA: UInt = 0x2u

const val RPI_SMB2_FLAG_SERVERCAP_DFS: UInt = 0x1u

const val RPI_SMB2_FLAG_SERVERCAP_LEASING: UInt = 0x2u

const val RPI_SMB2_FLAG_SERVERCAP_LARGEMTU: UInt = 0x4u

const val RPI_SMB2_FLAG_SERVERCAP_MULTICHANNEL: UInt = 0x8u

const val RPI_SMB2_FLAG_SERVERCAP_PERSISTENT_HANDLES: UInt = 0x10u

const val RPI_SMB2_FLAG_SERVERCAP_DIRECTORY_LEASING: UInt = 0x20u

const val MICROSOFT_WINDOWS_WINBASE_H_DEFINE_INTERLOCKED_CPLUSPLUS_OVERLOADS: UInt = 0x0u

const val MICROSOFT_WINBASE_H_DEFINE_INTERLOCKED_CPLUSPLUS_OVERLOADS: UInt = 0x0u

const val CODEINTEGRITY_OPTION_ENABLED: UInt = 0x1u

const val CODEINTEGRITY_OPTION_TESTSIGN: UInt = 0x2u

const val CODEINTEGRITY_OPTION_UMCI_ENABLED: UInt = 0x4u

const val CODEINTEGRITY_OPTION_UMCI_AUDITMODE_ENABLED: UInt = 0x8u

const val CODEINTEGRITY_OPTION_UMCI_EXCLUSIONPATHS_ENABLED: UInt = 0x10u

const val CODEINTEGRITY_OPTION_TEST_BUILD: UInt = 0x20u

const val CODEINTEGRITY_OPTION_PREPRODUCTION_BUILD: UInt = 0x40u

const val CODEINTEGRITY_OPTION_DEBUGMODE_ENABLED: UInt = 0x80u

const val CODEINTEGRITY_OPTION_FLIGHT_BUILD: UInt = 0x100u

const val CODEINTEGRITY_OPTION_FLIGHTING_ENABLED: UInt = 0x200u

const val CODEINTEGRITY_OPTION_HVCI_KMCI_ENABLED: UInt = 0x400u

const val CODEINTEGRITY_OPTION_HVCI_KMCI_AUDITMODE_ENABLED: UInt = 0x800u

const val CODEINTEGRITY_OPTION_HVCI_KMCI_STRICTMODE_ENABLED: UInt = 0x1000u

const val CODEINTEGRITY_OPTION_HVCI_IUM_ENABLED: UInt = 0x2000u

const val FILE_MAXIMUM_DISPOSITION: UInt = 0x5u

const val FILE_OPEN_REMOTE_INSTANCE: UInt = 0x400u

const val FILE_NO_COMPRESSION: UInt = 0x8000u

const val FILE_OPEN_NO_RECALL: UInt = 0x400000u

const val FILE_VALID_OPTION_FLAGS: UInt = 0xffffffu

const val FILE_VALID_PIPE_OPTION_FLAGS: UInt = 0x32u

const val FILE_VALID_MAILSLOT_OPTION_FLAGS: UInt = 0x32u

const val FILE_VALID_SET_FLAGS: UInt = 0x36u

const val FILE_SUPERSEDED: UInt = 0x0u

const val FILE_OPENED: UInt = 0x1u

const val FILE_CREATED: UInt = 0x2u

const val FILE_OVERWRITTEN: UInt = 0x3u

const val FILE_EXISTS: UInt = 0x4u

const val FILE_DOES_NOT_EXIST: UInt = 0x5u

const val WINWATCHNOTIFY_START: UInt = 0x0u

const val WINWATCHNOTIFY_STOP: UInt = 0x1u

const val WINWATCHNOTIFY_DESTROY: UInt = 0x2u

const val WINWATCHNOTIFY_CHANGING: UInt = 0x3u

const val WINWATCHNOTIFY_CHANGED: UInt = 0x4u

const val RSC_FLAG_INF: UInt = 0x1u

const val RSC_FLAG_SKIPDISKSPACECHECK: UInt = 0x2u

const val RSC_FLAG_QUIET: UInt = 0x4u

const val RSC_FLAG_NGCONV: UInt = 0x8u

const val RSC_FLAG_UPDHLPDLLS: UInt = 0x10u

const val RSC_FLAG_DELAYREGISTEROCX: UInt = 0x200u

const val RSC_FLAG_SETUPAPI: UInt = 0x400u

const val ALINF_QUIET: UInt = 0x4u

const val ALINF_NGCONV: UInt = 0x8u

const val ALINF_UPDHLPDLLS: UInt = 0x10u

const val ALINF_BKINSTALL: UInt = 0x20u

const val ALINF_ROLLBACK: UInt = 0x40u

const val ALINF_CHECKBKDATA: UInt = 0x80u

const val ALINF_ROLLBKDOALL: UInt = 0x100u

const val ALINF_DELAYREGISTEROCX: UInt = 0x200u

const val AIF_WARNIFSKIP: UInt = 0x1u

const val AIF_NOSKIP: UInt = 0x2u

const val AIF_NOVERSIONCHECK: UInt = 0x4u

const val AIF_FORCE_FILE_IN_USE: UInt = 0x8u

const val AIF_NOOVERWRITE: UInt = 0x10u

const val AIF_NO_VERSION_DIALOG: UInt = 0x20u

const val AIF_REPLACEONLY: UInt = 0x400u

const val AIF_NOLANGUAGECHECK: UInt = 0x10000000u

const val AIF_QUIET: UInt = 0x20000000u

const val IE4_RESTORE: UInt = 0x1u

const val IE4_BACKNEW: UInt = 0x2u

const val IE4_NODELETENEW: UInt = 0x4u

const val IE4_NOMESSAGES: UInt = 0x8u

const val IE4_NOPROGRESS: UInt = 0x10u

const val IE4_NOENUMKEY: UInt = 0x20u

const val IE4_NO_CRC_MAPPING: UInt = 0x40u

const val IE4_REGSECTION: UInt = 0x80u

const val IE4_FRDOALL: UInt = 0x100u

const val IE4_UPDREFCNT: UInt = 0x200u

const val IE4_USEREFCNT: UInt = 0x400u

const val IE4_EXTRAINCREFCNT: UInt = 0x800u

const val IE4_REMOVREGBKDATA: UInt = 0x1000u

const val ARSR_RESTORE: UInt = 0x1u

const val ARSR_NOMESSAGES: UInt = 0x8u

const val ARSR_REGSECTION: UInt = 0x80u

const val ARSR_REMOVREGBKDATA: UInt = 0x1000u

const val REG_SAVE_LOG_KEY: String = "RegSaveLogFile"

const val REG_RESTORE_LOG_KEY: String = "RegRestoreLogFile"

const val AFSR_RESTORE: UInt = 0x1u

const val AFSR_BACKNEW: UInt = 0x2u

const val AFSR_NODELETENEW: UInt = 0x4u

const val AFSR_NOMESSAGES: UInt = 0x8u

const val AFSR_NOPROGRESS: UInt = 0x10u

const val AFSR_UPDREFCNT: UInt = 0x200u

const val AFSR_USEREFCNT: UInt = 0x400u

const val AFSR_EXTRAINCREFCNT: UInt = 0x800u

const val AADBE_ADD_ENTRY: UInt = 0x1u

const val AADBE_DEL_ENTRY: UInt = 0x2u

const val ADN_DEL_IF_EMPTY: UInt = 0x1u

const val ADN_DONT_DEL_SUBDIRS: UInt = 0x2u

const val ADN_DONT_DEL_DIR: UInt = 0x4u

const val ADN_DEL_UNC_PATHS: UInt = 0x8u

const val LIS_QUIET: UInt = 0x1u

const val LIS_NOGRPCONV: UInt = 0x2u

const val RUNCMDS_QUIET: UInt = 0x1u

const val RUNCMDS_NOWAIT: UInt = 0x2u

const val RUNCMDS_DELAYPOSTCMD: UInt = 0x4u

const val IME_MAXPROCESS: UInt = 0x20u

const val CP_HWND: UInt = 0x0u

const val CP_OPEN: UInt = 0x1u

const val CP_DIRECT: UInt = 0x2u

const val CP_LEVEL: UInt = 0x3u

const val MCW_DEFAULT: UInt = 0x0u

const val MCW_RECT: UInt = 0x1u

const val MCW_WINDOW: UInt = 0x2u

const val MCW_SCREEN: UInt = 0x4u

const val MCW_VERTICAL: UInt = 0x8u

const val MCW_HIDDEN: UInt = 0x10u

const val IME_MODE_ALPHANUMERIC: UInt = 0x1u

const val IME_MODE_SBCSCHAR: UInt = 0x2u

const val IME_MODE_KATAKANA: UInt = 0x2u

const val IME_MODE_HIRAGANA: UInt = 0x4u

const val IME_MODE_HANJACONVERT: UInt = 0x4u

const val IME_MODE_DBCSCHAR: UInt = 0x10u

const val IME_MODE_ROMAN: UInt = 0x20u

const val IME_MODE_NOROMAN: UInt = 0x40u

const val IME_MODE_CODEINPUT: UInt = 0x80u

const val IME_MODE_NOCODEINPUT: UInt = 0x100u

const val IME_GETIMECAPS: UInt = 0x3u

const val IME_SETOPEN: UInt = 0x4u

const val IME_GETOPEN: UInt = 0x5u

const val IME_GETVERSION: UInt = 0x7u

const val IME_SETCONVERSIONWINDOW: UInt = 0x8u

const val IME_MOVEIMEWINDOW: UInt = 0x8u

const val IME_SETCONVERSIONMODE: UInt = 0x10u

const val IME_GETCONVERSIONMODE: UInt = 0x11u

const val IME_SET_MODE: UInt = 0x12u

const val IME_SENDVKEY: UInt = 0x13u

const val IME_ENTERWORDREGISTERMODE: UInt = 0x18u

const val IME_SETCONVERSIONFONTEX: UInt = 0x19u

const val IME_BANJAtoJUNJA: UInt = 0x13u

const val IME_JUNJAtoBANJA: UInt = 0x14u

const val IME_JOHABtoKS: UInt = 0x15u

const val IME_KStoJOHAB: UInt = 0x16u

const val IMEA_INIT: UInt = 0x1u

const val IMEA_NEXT: UInt = 0x2u

const val IMEA_PREV: UInt = 0x3u

const val IME_REQUEST_CONVERT: UInt = 0x1u

const val IME_ENABLE_CONVERT: UInt = 0x2u

const val INTERIM_WINDOW: UInt = 0x0u

const val MODE_WINDOW: UInt = 0x1u

const val HANJA_WINDOW: UInt = 0x2u

const val IME_RS_ERROR: UInt = 0x1u

const val IME_RS_NOIME: UInt = 0x2u

const val IME_RS_TOOLONG: UInt = 0x5u

const val IME_RS_ILLEGAL: UInt = 0x6u

const val IME_RS_NOTFOUND: UInt = 0x7u

const val IME_RS_NOROOM: UInt = 0xau

const val IME_RS_DISKERROR: UInt = 0xeu

const val IME_RS_INVALID: UInt = 0x11u

const val IME_RS_NEST: UInt = 0x12u

const val IME_RS_SYSTEMMODAL: UInt = 0x13u

const val WM_IME_REPORT: UInt = 0x280u

const val IR_STRINGSTART: UInt = 0x100u

const val IR_STRINGEND: UInt = 0x101u

const val IR_OPENCONVERT: UInt = 0x120u

const val IR_CHANGECONVERT: UInt = 0x121u

const val IR_CLOSECONVERT: UInt = 0x122u

const val IR_FULLCONVERT: UInt = 0x123u

const val IR_IMESELECT: UInt = 0x130u

const val IR_STRING: UInt = 0x140u

const val IR_DBCSCHAR: UInt = 0x160u

const val IR_UNDETERMINE: UInt = 0x170u

const val IR_STRINGEX: UInt = 0x180u

const val IR_MODEINFO: UInt = 0x190u

const val WM_WNT_CONVERTREQUESTEX: UInt = 0x109u

const val WM_CONVERTREQUEST: UInt = 0x10au

const val WM_CONVERTRESULT: UInt = 0x10bu

const val WM_INTERIM: UInt = 0x10cu

const val WM_IMEKEYDOWN: UInt = 0x290u

const val WM_IMEKEYUP: UInt = 0x291u

const val DELAYLOAD_GPA_FAILURE: UInt = 0x4u

val CATID_DeleteBrowsingHistory: CValue<GUID> get() = guidOf(0x31caf6e4u, 0xd6aau, 0x4090u, 0xa050a5ac8972e9efuL)

const val DELETE_BROWSING_HISTORY_HISTORY: UInt = 0x1u

const val DELETE_BROWSING_HISTORY_COOKIES: UInt = 0x2u

const val DELETE_BROWSING_HISTORY_TIF: UInt = 0x4u

const val DELETE_BROWSING_HISTORY_FORMDATA: UInt = 0x8u

const val DELETE_BROWSING_HISTORY_PASSWORDS: UInt = 0x10u

const val DELETE_BROWSING_HISTORY_PRESERVEFAVORITES: UInt = 0x20u

const val DELETE_BROWSING_HISTORY_DOWNLOADHISTORY: UInt = 0x40u

val WLDP_HOST_CMD: CValue<GUID> get() = guidOf(0x5baea1d6u, 0x6f1cu, 0x488eu, 0x8490347fa5c5067fuL)

val WLDP_HOST_POWERSHELL: CValue<GUID> get() = guidOf(0x8e9aaa7cu, 0x198bu, 0x4879u, 0xae41a50d47ad6458uL)

val WLDP_HOST_PYTHON: CValue<GUID> get() = guidOf(0xbfd557efu, 0x2448u, 0x42ecu, 0x810b0d9f09352d4auL)

val WLDP_HOST_WINDOWS_SCRIPT_HOST: CValue<GUID> get() = guidOf(0xd30b84c5u, 0x29ceu, 0x4ff3u, 0x86eca30007a82e49uL)

val WLDP_HOST_JAVASCRIPT: CValue<GUID> get() = guidOf(0x5629f0d5u, 0x1ccau, 0x4fedu, 0xa1a336a8c18d74c0uL)

val WLDP_HOST_HTML: CValue<GUID> get() = guidOf(0xb35a71b6u, 0xfe56u, 0x48d6u, 0x95432dff0ecded66uL)

val WLDP_HOST_XML: CValue<GUID> get() = guidOf(0x5594be58u, 0xc6bfu, 0x4295u, 0x82f4d494d20e3a36uL)

val WLDP_HOST_MSI: CValue<GUID> get() = guidOf(0x624eb611u, 0x6e7eu, 0x4eecu, 0x9bfef0ecdbfcf390uL)

val WLDP_HOST_OTHER: CValue<GUID> get() = guidOf(0x626cbec3u, 0xe1fau, 0x4227u, 0x9800ed210274cf7cuL)

val WLDP_HOST_MCPB: CValue<GUID> get() = guidOf(0xdf153c35u, 0x140eu, 0x4444u, 0xab3a83d6b9b7c15fuL)

val WLDP_HOST_MSIX: CValue<GUID> get() = guidOf(0xe96e8143u, 0xaa5au, 0x4377u, 0xbb543b82fc4d90e7uL)

fun uaw_lstrcmpW(String1: CPointer<*>?, String2: CPointer<*>?): Int = proc(procs, 0, "KERNEL32.dll", "uaw_lstrcmpW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(String1), address(String2))

fun uaw_lstrcmpW(String1: CValuesRef<*>?, String2: CValuesRef<*>?): Int = memScoped { uaw_lstrcmpW(String1?.getPointer(this), String2?.getPointer(this)) }

fun uaw_lstrcmpiW(String1: CPointer<*>?, String2: CPointer<*>?): Int = proc(procs, 1, "KERNEL32.dll", "uaw_lstrcmpiW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(String1), address(String2))

fun uaw_lstrcmpiW(String1: CValuesRef<*>?, String2: CValuesRef<*>?): Int = memScoped { uaw_lstrcmpiW(String1?.getPointer(this), String2?.getPointer(this)) }

fun uaw_lstrlenW(String: CPointer<*>?): Int = proc(procs, 2, "KERNEL32.dll", "uaw_lstrlenW").toCPointer<CFunction<(Long) -> Int>>()!!(address(String))

fun uaw_lstrlenW(String: CValuesRef<*>?): Int = memScoped { uaw_lstrlenW(String?.getPointer(this)) }

fun uaw_wcschr(String: CPointer<*>?, Character: UShort): COpaquePointer? = proc(procs, 3, "KERNEL32.dll", "uaw_wcschr").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(String), Character.toInt()).toCPointer<COpaque>()

fun uaw_wcschr(String: CValuesRef<*>?, Character: UShort): COpaquePointer? = memScoped { uaw_wcschr(String?.getPointer(this), Character) }

fun uaw_wcscpy(Destination: CPointer<*>?, Source: CPointer<*>?): COpaquePointer? = proc(procs, 4, "KERNEL32.dll", "uaw_wcscpy").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(Destination), address(Source)).toCPointer<COpaque>()

fun uaw_wcscpy(Destination: CValuesRef<*>?, Source: CValuesRef<*>?): COpaquePointer? = memScoped { uaw_wcscpy(Destination?.getPointer(this), Source?.getPointer(this)) }

fun uaw_wcsicmp(String1: CPointer<*>?, String2: CPointer<*>?): Int = proc(procs, 5, "KERNEL32.dll", "uaw_wcsicmp").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(String1), address(String2))

fun uaw_wcsicmp(String1: CValuesRef<*>?, String2: CValuesRef<*>?): Int = memScoped { uaw_wcsicmp(String1?.getPointer(this), String2?.getPointer(this)) }

fun uaw_wcslen(String: CPointer<*>?): ULong = proc(procs, 6, "KERNEL32.dll", "uaw_wcslen").toCPointer<CFunction<(Long) -> Long>>()!!(address(String)).toULong()

fun uaw_wcslen(String: CValuesRef<*>?): ULong = memScoped { uaw_wcslen(String?.getPointer(this)) }

fun uaw_wcsrchr(String: CPointer<*>?, Character: UShort): COpaquePointer? = proc(procs, 7, "KERNEL32.dll", "uaw_wcsrchr").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(String), Character.toInt()).toCPointer<COpaque>()

fun uaw_wcsrchr(String: CValuesRef<*>?, Character: UShort): COpaquePointer? = memScoped { uaw_wcsrchr(String?.getPointer(this), Character) }

fun RtlGetReturnAddressHijackTarget(): ULong = proc(procs, 8, "ntdll.dll", "RtlGetReturnAddressHijackTarget").toCPointer<CFunction<() -> Long>>()!!().toULong()

fun RtlRaiseCustomSystemEventTrigger(TriggerConfig: CPointer<*>?): UInt = proc(procs, 9, "ntdll.dll", "RtlRaiseCustomSystemEventTrigger").toCPointer<CFunction<(Long) -> Int>>()!!(address(TriggerConfig)).toUInt()

fun RtlRaiseCustomSystemEventTrigger(TriggerConfig: CValuesRef<*>?): UInt = memScoped { RtlRaiseCustomSystemEventTrigger(TriggerConfig?.getPointer(this)) }

fun IsApiSetImplemented(Contract: CPointer<*>?): Int = proc(procs, 10, "api-ms-win-core-apiquery-l2-1-0.dll", "IsApiSetImplemented").toCPointer<CFunction<(Long) -> Int>>()!!(address(Contract))

fun IsApiSetImplemented(Contract: CValuesRef<*>?): Int = memScoped { IsApiSetImplemented(Contract?.getPointer(this)) }

fun GetApiSetModuleBaseName(contractName: CPointer<*>?, bufferLength: UInt, moduleBaseName: CPointer<*>?, actualNameLength: CPointer<*>?): Int = proc(procs, 11, "api-ms-win-core-apiquery-l2-1-1.dll", "GetApiSetModuleBaseName").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(contractName), bufferLength.toInt(), address(moduleBaseName), address(actualNameLength))

fun GetApiSetModuleBaseName(contractName: CValuesRef<*>?, bufferLength: UInt, moduleBaseName: CValuesRef<*>?, actualNameLength: CValuesRef<*>?): Int = memScoped { GetApiSetModuleBaseName(contractName?.getPointer(this), bufferLength, moduleBaseName?.getPointer(this), actualNameLength?.getPointer(this)) }

fun QueryThreadCycleTime(ThreadHandle: CPointer<*>?, CycleTime: CPointer<*>?): Int = proc(procs, 12, "KERNEL32.dll", "QueryThreadCycleTime").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ThreadHandle), address(CycleTime))

fun QueryThreadCycleTime(ThreadHandle: CValuesRef<*>?, CycleTime: CValuesRef<*>?): Int = memScoped { QueryThreadCycleTime(ThreadHandle?.getPointer(this), CycleTime?.getPointer(this)) }

fun QueryProcessCycleTime(ProcessHandle: CPointer<*>?, CycleTime: CPointer<*>?): Int = proc(procs, 13, "KERNEL32.dll", "QueryProcessCycleTime").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ProcessHandle), address(CycleTime))

fun QueryProcessCycleTime(ProcessHandle: CValuesRef<*>?, CycleTime: CValuesRef<*>?): Int = memScoped { QueryProcessCycleTime(ProcessHandle?.getPointer(this), CycleTime?.getPointer(this)) }

fun QueryIdleProcessorCycleTime(BufferLength: CPointer<*>?, ProcessorIdleCycleTime: CPointer<*>?): Int = proc(procs, 14, "KERNEL32.dll", "QueryIdleProcessorCycleTime").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(BufferLength), address(ProcessorIdleCycleTime))

fun QueryIdleProcessorCycleTime(BufferLength: CValuesRef<*>?, ProcessorIdleCycleTime: CValuesRef<*>?): Int = memScoped { QueryIdleProcessorCycleTime(BufferLength?.getPointer(this), ProcessorIdleCycleTime?.getPointer(this)) }

fun QueryIdleProcessorCycleTimeEx(Group: UShort, BufferLength: CPointer<*>?, ProcessorIdleCycleTime: CPointer<*>?): Int = proc(procs, 15, "KERNEL32.dll", "QueryIdleProcessorCycleTimeEx").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(Group.toInt(), address(BufferLength), address(ProcessorIdleCycleTime))

fun QueryIdleProcessorCycleTimeEx(Group: UShort, BufferLength: CValuesRef<*>?, ProcessorIdleCycleTime: CValuesRef<*>?): Int = memScoped { QueryIdleProcessorCycleTimeEx(Group, BufferLength?.getPointer(this), ProcessorIdleCycleTime?.getPointer(this)) }

fun QueryInterruptTimePrecise(lpInterruptTimePrecise: CPointer<*>?): Unit = proc(procs, 16, "api-ms-win-core-realtime-l1-1-1.dll", "QueryInterruptTimePrecise").toCPointer<CFunction<(Long) -> Unit>>()!!(address(lpInterruptTimePrecise))

fun QueryInterruptTimePrecise(lpInterruptTimePrecise: CValuesRef<*>?): Unit = memScoped { QueryInterruptTimePrecise(lpInterruptTimePrecise?.getPointer(this)) }

fun QueryUnbiasedInterruptTimePrecise(lpUnbiasedInterruptTimePrecise: CPointer<*>?): Unit = proc(procs, 17, "api-ms-win-core-realtime-l1-1-1.dll", "QueryUnbiasedInterruptTimePrecise").toCPointer<CFunction<(Long) -> Unit>>()!!(address(lpUnbiasedInterruptTimePrecise))

fun QueryUnbiasedInterruptTimePrecise(lpUnbiasedInterruptTimePrecise: CValuesRef<*>?): Unit = memScoped { QueryUnbiasedInterruptTimePrecise(lpUnbiasedInterruptTimePrecise?.getPointer(this)) }

fun QueryInterruptTime(lpInterruptTime: CPointer<*>?): Unit = proc(procs, 18, "api-ms-win-core-realtime-l1-1-1.dll", "QueryInterruptTime").toCPointer<CFunction<(Long) -> Unit>>()!!(address(lpInterruptTime))

fun QueryInterruptTime(lpInterruptTime: CValuesRef<*>?): Unit = memScoped { QueryInterruptTime(lpInterruptTime?.getPointer(this)) }

fun QueryUnbiasedInterruptTime(UnbiasedTime: CPointer<*>?): Int = proc(procs, 19, "KERNEL32.dll", "QueryUnbiasedInterruptTime").toCPointer<CFunction<(Long) -> Int>>()!!(address(UnbiasedTime))

fun QueryUnbiasedInterruptTime(UnbiasedTime: CValuesRef<*>?): Int = memScoped { QueryUnbiasedInterruptTime(UnbiasedTime?.getPointer(this)) }

fun QueryAuxiliaryCounterFrequency(lpAuxiliaryCounterFrequency: CPointer<*>?): Int = proc(procs, 20, "api-ms-win-core-realtime-l1-1-2.dll", "QueryAuxiliaryCounterFrequency").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpAuxiliaryCounterFrequency))

fun QueryAuxiliaryCounterFrequency(lpAuxiliaryCounterFrequency: CValuesRef<*>?): Int = memScoped { QueryAuxiliaryCounterFrequency(lpAuxiliaryCounterFrequency?.getPointer(this)) }

fun ConvertAuxiliaryCounterToPerformanceCounter(ullAuxiliaryCounterValue: ULong, lpPerformanceCounterValue: CPointer<*>?, lpConversionError: CPointer<*>?): Int = proc(procs, 21, "api-ms-win-core-realtime-l1-1-2.dll", "ConvertAuxiliaryCounterToPerformanceCounter").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(ullAuxiliaryCounterValue.toLong(), address(lpPerformanceCounterValue), address(lpConversionError))

fun ConvertAuxiliaryCounterToPerformanceCounter(ullAuxiliaryCounterValue: ULong, lpPerformanceCounterValue: CValuesRef<*>?, lpConversionError: CValuesRef<*>?): Int = memScoped { ConvertAuxiliaryCounterToPerformanceCounter(ullAuxiliaryCounterValue, lpPerformanceCounterValue?.getPointer(this), lpConversionError?.getPointer(this)) }

fun ConvertPerformanceCounterToAuxiliaryCounter(ullPerformanceCounterValue: ULong, lpAuxiliaryCounterValue: CPointer<*>?, lpConversionError: CPointer<*>?): Int = proc(procs, 22, "api-ms-win-core-realtime-l1-1-2.dll", "ConvertPerformanceCounterToAuxiliaryCounter").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(ullPerformanceCounterValue.toLong(), address(lpAuxiliaryCounterValue), address(lpConversionError))

fun ConvertPerformanceCounterToAuxiliaryCounter(ullPerformanceCounterValue: ULong, lpAuxiliaryCounterValue: CValuesRef<*>?, lpConversionError: CValuesRef<*>?): Int = memScoped { ConvertPerformanceCounterToAuxiliaryCounter(ullPerformanceCounterValue, lpAuxiliaryCounterValue?.getPointer(this), lpConversionError?.getPointer(this)) }

fun GlobalCompact(dwMinFree: UInt): ULong = proc(procs, 23, "KERNEL32.dll", "GlobalCompact").toCPointer<CFunction<(Int) -> Long>>()!!(dwMinFree.toInt()).toULong()

fun GlobalFix(hMem: CPointer<*>?): Unit = proc(procs, 24, "KERNEL32.dll", "GlobalFix").toCPointer<CFunction<(Long) -> Unit>>()!!(address(hMem))

fun GlobalFix(hMem: CValuesRef<*>?): Unit = memScoped { GlobalFix(hMem?.getPointer(this)) }

fun GlobalUnfix(hMem: CPointer<*>?): Unit = proc(procs, 25, "KERNEL32.dll", "GlobalUnfix").toCPointer<CFunction<(Long) -> Unit>>()!!(address(hMem))

fun GlobalUnfix(hMem: CValuesRef<*>?): Unit = memScoped { GlobalUnfix(hMem?.getPointer(this)) }

fun GlobalWire(hMem: CPointer<*>?): COpaquePointer? = proc(procs, 26, "KERNEL32.dll", "GlobalWire").toCPointer<CFunction<(Long) -> Long>>()!!(address(hMem)).toCPointer<COpaque>()

fun GlobalWire(hMem: CValuesRef<*>?): COpaquePointer? = memScoped { GlobalWire(hMem?.getPointer(this)) }

fun GlobalUnWire(hMem: CPointer<*>?): Int = proc(procs, 27, "KERNEL32.dll", "GlobalUnWire").toCPointer<CFunction<(Long) -> Int>>()!!(address(hMem))

fun GlobalUnWire(hMem: CValuesRef<*>?): Int = memScoped { GlobalUnWire(hMem?.getPointer(this)) }

fun LocalShrink(hMem: CPointer<*>?, cbNewSize: UInt): ULong = proc(procs, 28, "KERNEL32.dll", "LocalShrink").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(hMem), cbNewSize.toInt()).toULong()

fun LocalShrink(hMem: CValuesRef<*>?, cbNewSize: UInt): ULong = memScoped { LocalShrink(hMem?.getPointer(this), cbNewSize) }

fun LocalCompact(uMinFree: UInt): ULong = proc(procs, 29, "KERNEL32.dll", "LocalCompact").toCPointer<CFunction<(Int) -> Long>>()!!(uMinFree.toInt()).toULong()

fun SetEnvironmentStringsA(NewEnvironment: CPointer<*>?): Int = proc(procs, 30, "KERNEL32.dll", "SetEnvironmentStringsA").toCPointer<CFunction<(Long) -> Int>>()!!(address(NewEnvironment))

fun SetEnvironmentStringsA(NewEnvironment: CValuesRef<*>?): Int = memScoped { SetEnvironmentStringsA(NewEnvironment?.getPointer(this)) }

fun SetHandleCount(uNumber: UInt): UInt = proc(procs, 31, "KERNEL32.dll", "SetHandleCount").toCPointer<CFunction<(Int) -> Int>>()!!(uNumber.toInt()).toUInt()

fun RequestDeviceWakeup(hDevice: CPointer<*>?): Int = proc(procs, 32, "KERNEL32.dll", "RequestDeviceWakeup").toCPointer<CFunction<(Long) -> Int>>()!!(address(hDevice))

fun RequestDeviceWakeup(hDevice: CValuesRef<*>?): Int = memScoped { RequestDeviceWakeup(hDevice?.getPointer(this)) }

fun CancelDeviceWakeupRequest(hDevice: CPointer<*>?): Int = proc(procs, 33, "KERNEL32.dll", "CancelDeviceWakeupRequest").toCPointer<CFunction<(Long) -> Int>>()!!(address(hDevice))

fun CancelDeviceWakeupRequest(hDevice: CValuesRef<*>?): Int = memScoped { CancelDeviceWakeupRequest(hDevice?.getPointer(this)) }

fun SetMessageWaitingIndicator(hMsgIndicator: CPointer<*>?, ulMsgCount: UInt): Int = proc(procs, 34, "KERNEL32.dll", "SetMessageWaitingIndicator").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hMsgIndicator), ulMsgCount.toInt())

fun SetMessageWaitingIndicator(hMsgIndicator: CValuesRef<*>?, ulMsgCount: UInt): Int = memScoped { SetMessageWaitingIndicator(hMsgIndicator?.getPointer(this), ulMsgCount) }

fun MulDiv(nNumber: Int, nNumerator: Int, nDenominator: Int): Int = proc(procs, 35, "KERNEL32.dll", "MulDiv").toCPointer<CFunction<(Int, Int, Int) -> Int>>()!!(nNumber, nNumerator, nDenominator)

fun GetSystemRegistryQuota(pdwQuotaAllowed: CPointer<*>?, pdwQuotaUsed: CPointer<*>?): Int = proc(procs, 36, "KERNEL32.dll", "GetSystemRegistryQuota").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pdwQuotaAllowed), address(pdwQuotaUsed))

fun GetSystemRegistryQuota(pdwQuotaAllowed: CValuesRef<*>?, pdwQuotaUsed: CValuesRef<*>?): Int = memScoped { GetSystemRegistryQuota(pdwQuotaAllowed?.getPointer(this), pdwQuotaUsed?.getPointer(this)) }

fun FileTimeToDosDateTime(lpFileTime: CPointer<*>?, lpFatDate: CPointer<*>?, lpFatTime: CPointer<*>?): Int = proc(procs, 37, "KERNEL32.dll", "FileTimeToDosDateTime").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpFileTime), address(lpFatDate), address(lpFatTime))

fun FileTimeToDosDateTime(lpFileTime: CValuesRef<*>?, lpFatDate: CValuesRef<*>?, lpFatTime: CValuesRef<*>?): Int = memScoped { FileTimeToDosDateTime(lpFileTime?.getPointer(this), lpFatDate?.getPointer(this), lpFatTime?.getPointer(this)) }

fun DosDateTimeToFileTime(wFatDate: UShort, wFatTime: UShort, lpFileTime: CPointer<*>?): Int = proc(procs, 38, "KERNEL32.dll", "DosDateTimeToFileTime").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(wFatDate.toInt(), wFatTime.toInt(), address(lpFileTime))

fun DosDateTimeToFileTime(wFatDate: UShort, wFatTime: UShort, lpFileTime: CValuesRef<*>?): Int = memScoped { DosDateTimeToFileTime(wFatDate, wFatTime, lpFileTime?.getPointer(this)) }

fun _lopen(lpPathName: CPointer<*>?, iReadWrite: Int): Int = proc(procs, 39, "KERNEL32.dll", "_lopen").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpPathName), iReadWrite)

fun _lopen(lpPathName: CValuesRef<*>?, iReadWrite: Int): Int = memScoped { _lopen(lpPathName?.getPointer(this), iReadWrite) }

fun _lcreat(lpPathName: CPointer<*>?, iAttribute: Int): Int = proc(procs, 40, "KERNEL32.dll", "_lcreat").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpPathName), iAttribute)

fun _lcreat(lpPathName: CValuesRef<*>?, iAttribute: Int): Int = memScoped { _lcreat(lpPathName?.getPointer(this), iAttribute) }

fun _lread(hFile: Int, lpBuffer: CPointer<*>?, uBytes: UInt): UInt = proc(procs, 41, "KERNEL32.dll", "_lread").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(hFile, address(lpBuffer), uBytes.toInt()).toUInt()

fun _lread(hFile: Int, lpBuffer: CValuesRef<*>?, uBytes: UInt): UInt = memScoped { _lread(hFile, lpBuffer?.getPointer(this), uBytes) }

fun _lwrite(hFile: Int, lpBuffer: CPointer<*>?, uBytes: UInt): UInt = proc(procs, 42, "KERNEL32.dll", "_lwrite").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(hFile, address(lpBuffer), uBytes.toInt()).toUInt()

fun _lwrite(hFile: Int, lpBuffer: CValuesRef<*>?, uBytes: UInt): UInt = memScoped { _lwrite(hFile, lpBuffer?.getPointer(this), uBytes) }

fun _hread(hFile: Int, lpBuffer: CPointer<*>?, lBytes: Int): Int = proc(procs, 43, "KERNEL32.dll", "_hread").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(hFile, address(lpBuffer), lBytes)

fun _hread(hFile: Int, lpBuffer: CValuesRef<*>?, lBytes: Int): Int = memScoped { _hread(hFile, lpBuffer?.getPointer(this), lBytes) }

fun _hwrite(hFile: Int, lpBuffer: CPointer<*>?, lBytes: Int): Int = proc(procs, 44, "KERNEL32.dll", "_hwrite").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(hFile, address(lpBuffer), lBytes)

fun _hwrite(hFile: Int, lpBuffer: CValuesRef<*>?, lBytes: Int): Int = memScoped { _hwrite(hFile, lpBuffer?.getPointer(this), lBytes) }

fun _lclose(hFile: Int): Int = proc(procs, 45, "KERNEL32.dll", "_lclose").toCPointer<CFunction<(Int) -> Int>>()!!(hFile)

fun _llseek(hFile: Int, lOffset: Int, iOrigin: Int): Int = proc(procs, 46, "KERNEL32.dll", "_llseek").toCPointer<CFunction<(Int, Int, Int) -> Int>>()!!(hFile, lOffset, iOrigin)

fun OpenMutexA(dwDesiredAccess: UInt, bInheritHandle: Int, lpName: CPointer<*>?): COpaquePointer? = proc(procs, 47, "KERNEL32.dll", "OpenMutexA").toCPointer<CFunction<(Int, Int, Long) -> Long>>()!!(dwDesiredAccess.toInt(), bInheritHandle, address(lpName)).toCPointer<COpaque>()

fun OpenMutexA(dwDesiredAccess: UInt, bInheritHandle: Int, lpName: CValuesRef<*>?): COpaquePointer? = memScoped { OpenMutexA(dwDesiredAccess, bInheritHandle, lpName?.getPointer(this)) }

fun OpenSemaphoreA(dwDesiredAccess: UInt, bInheritHandle: Int, lpName: CPointer<*>?): COpaquePointer? = proc(procs, 48, "KERNEL32.dll", "OpenSemaphoreA").toCPointer<CFunction<(Int, Int, Long) -> Long>>()!!(dwDesiredAccess.toInt(), bInheritHandle, address(lpName)).toCPointer<COpaque>()

fun OpenSemaphoreA(dwDesiredAccess: UInt, bInheritHandle: Int, lpName: CValuesRef<*>?): COpaquePointer? = memScoped { OpenSemaphoreA(dwDesiredAccess, bInheritHandle, lpName?.getPointer(this)) }

fun GetFirmwareEnvironmentVariableA(lpName: CPointer<*>?, lpGuid: CPointer<*>?, pBuffer: CPointer<*>?, nSize: UInt): UInt = proc(procs, 49, "KERNEL32.dll", "GetFirmwareEnvironmentVariableA").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(lpName), address(lpGuid), address(pBuffer), nSize.toInt()).toUInt()

fun GetFirmwareEnvironmentVariableA(lpName: CValuesRef<*>?, lpGuid: CValuesRef<*>?, pBuffer: CValuesRef<*>?, nSize: UInt): UInt = memScoped { GetFirmwareEnvironmentVariableA(lpName?.getPointer(this), lpGuid?.getPointer(this), pBuffer?.getPointer(this), nSize) }

fun GetFirmwareEnvironmentVariableW(lpName: CPointer<*>?, lpGuid: CPointer<*>?, pBuffer: CPointer<*>?, nSize: UInt): UInt = proc(procs, 50, "KERNEL32.dll", "GetFirmwareEnvironmentVariableW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(lpName), address(lpGuid), address(pBuffer), nSize.toInt()).toUInt()

fun GetFirmwareEnvironmentVariableW(lpName: CValuesRef<*>?, lpGuid: CValuesRef<*>?, pBuffer: CValuesRef<*>?, nSize: UInt): UInt = memScoped { GetFirmwareEnvironmentVariableW(lpName?.getPointer(this), lpGuid?.getPointer(this), pBuffer?.getPointer(this), nSize) }

fun GetFirmwareEnvironmentVariableExA(lpName: CPointer<*>?, lpGuid: CPointer<*>?, pBuffer: CPointer<*>?, nSize: UInt, pdwAttribubutes: CPointer<*>?): UInt = proc(procs, 51, "KERNEL32.dll", "GetFirmwareEnvironmentVariableExA").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(lpName), address(lpGuid), address(pBuffer), nSize.toInt(), address(pdwAttribubutes)).toUInt()

fun GetFirmwareEnvironmentVariableExA(lpName: CValuesRef<*>?, lpGuid: CValuesRef<*>?, pBuffer: CValuesRef<*>?, nSize: UInt, pdwAttribubutes: CValuesRef<*>?): UInt = memScoped { GetFirmwareEnvironmentVariableExA(lpName?.getPointer(this), lpGuid?.getPointer(this), pBuffer?.getPointer(this), nSize, pdwAttribubutes?.getPointer(this)) }

fun GetFirmwareEnvironmentVariableExW(lpName: CPointer<*>?, lpGuid: CPointer<*>?, pBuffer: CPointer<*>?, nSize: UInt, pdwAttribubutes: CPointer<*>?): UInt = proc(procs, 52, "KERNEL32.dll", "GetFirmwareEnvironmentVariableExW").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(lpName), address(lpGuid), address(pBuffer), nSize.toInt(), address(pdwAttribubutes)).toUInt()

fun GetFirmwareEnvironmentVariableExW(lpName: CValuesRef<*>?, lpGuid: CValuesRef<*>?, pBuffer: CValuesRef<*>?, nSize: UInt, pdwAttribubutes: CValuesRef<*>?): UInt = memScoped { GetFirmwareEnvironmentVariableExW(lpName?.getPointer(this), lpGuid?.getPointer(this), pBuffer?.getPointer(this), nSize, pdwAttribubutes?.getPointer(this)) }

fun SetFirmwareEnvironmentVariableA(lpName: CPointer<*>?, lpGuid: CPointer<*>?, pValue: CPointer<*>?, nSize: UInt): Int = proc(procs, 53, "KERNEL32.dll", "SetFirmwareEnvironmentVariableA").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(lpName), address(lpGuid), address(pValue), nSize.toInt())

fun SetFirmwareEnvironmentVariableA(lpName: CValuesRef<*>?, lpGuid: CValuesRef<*>?, pValue: CValuesRef<*>?, nSize: UInt): Int = memScoped { SetFirmwareEnvironmentVariableA(lpName?.getPointer(this), lpGuid?.getPointer(this), pValue?.getPointer(this), nSize) }

fun SetFirmwareEnvironmentVariableW(lpName: CPointer<*>?, lpGuid: CPointer<*>?, pValue: CPointer<*>?, nSize: UInt): Int = proc(procs, 54, "KERNEL32.dll", "SetFirmwareEnvironmentVariableW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(lpName), address(lpGuid), address(pValue), nSize.toInt())

fun SetFirmwareEnvironmentVariableW(lpName: CValuesRef<*>?, lpGuid: CValuesRef<*>?, pValue: CValuesRef<*>?, nSize: UInt): Int = memScoped { SetFirmwareEnvironmentVariableW(lpName?.getPointer(this), lpGuid?.getPointer(this), pValue?.getPointer(this), nSize) }

fun SetFirmwareEnvironmentVariableExA(lpName: CPointer<*>?, lpGuid: CPointer<*>?, pValue: CPointer<*>?, nSize: UInt, dwAttributes: UInt): Int = proc(procs, 55, "KERNEL32.dll", "SetFirmwareEnvironmentVariableExA").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(lpName), address(lpGuid), address(pValue), nSize.toInt(), dwAttributes.toInt())

fun SetFirmwareEnvironmentVariableExA(lpName: CValuesRef<*>?, lpGuid: CValuesRef<*>?, pValue: CValuesRef<*>?, nSize: UInt, dwAttributes: UInt): Int = memScoped { SetFirmwareEnvironmentVariableExA(lpName?.getPointer(this), lpGuid?.getPointer(this), pValue?.getPointer(this), nSize, dwAttributes) }

fun SetFirmwareEnvironmentVariableExW(lpName: CPointer<*>?, lpGuid: CPointer<*>?, pValue: CPointer<*>?, nSize: UInt, dwAttributes: UInt): Int = proc(procs, 56, "KERNEL32.dll", "SetFirmwareEnvironmentVariableExW").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(lpName), address(lpGuid), address(pValue), nSize.toInt(), dwAttributes.toInt())

fun SetFirmwareEnvironmentVariableExW(lpName: CValuesRef<*>?, lpGuid: CValuesRef<*>?, pValue: CValuesRef<*>?, nSize: UInt, dwAttributes: UInt): Int = memScoped { SetFirmwareEnvironmentVariableExW(lpName?.getPointer(this), lpGuid?.getPointer(this), pValue?.getPointer(this), nSize, dwAttributes) }

fun IsNativeVhdBoot(NativeVhdBoot: CPointer<*>?): Int = proc(procs, 57, "KERNEL32.dll", "IsNativeVhdBoot").toCPointer<CFunction<(Long) -> Int>>()!!(address(NativeVhdBoot))

fun IsNativeVhdBoot(NativeVhdBoot: CValuesRef<*>?): Int = memScoped { IsNativeVhdBoot(NativeVhdBoot?.getPointer(this)) }

fun GetProfileIntA(lpAppName: CPointer<*>?, lpKeyName: CPointer<*>?, nDefault: Int): UInt = proc(procs, 58, "KERNEL32.dll", "GetProfileIntA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpAppName), address(lpKeyName), nDefault).toUInt()

fun GetProfileIntA(lpAppName: CValuesRef<*>?, lpKeyName: CValuesRef<*>?, nDefault: Int): UInt = memScoped { GetProfileIntA(lpAppName?.getPointer(this), lpKeyName?.getPointer(this), nDefault) }

fun GetProfileIntW(lpAppName: CPointer<*>?, lpKeyName: CPointer<*>?, nDefault: Int): UInt = proc(procs, 59, "KERNEL32.dll", "GetProfileIntW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpAppName), address(lpKeyName), nDefault).toUInt()

fun GetProfileIntW(lpAppName: CValuesRef<*>?, lpKeyName: CValuesRef<*>?, nDefault: Int): UInt = memScoped { GetProfileIntW(lpAppName?.getPointer(this), lpKeyName?.getPointer(this), nDefault) }

fun GetProfileStringA(lpAppName: CPointer<*>?, lpKeyName: CPointer<*>?, lpDefault: CPointer<*>?, lpReturnedString: CPointer<*>?, nSize: UInt): UInt = proc(procs, 60, "KERNEL32.dll", "GetProfileStringA").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(lpAppName), address(lpKeyName), address(lpDefault), address(lpReturnedString), nSize.toInt()).toUInt()

fun GetProfileStringA(lpAppName: CValuesRef<*>?, lpKeyName: CValuesRef<*>?, lpDefault: CValuesRef<*>?, lpReturnedString: CValuesRef<*>?, nSize: UInt): UInt = memScoped { GetProfileStringA(lpAppName?.getPointer(this), lpKeyName?.getPointer(this), lpDefault?.getPointer(this), lpReturnedString?.getPointer(this), nSize) }

fun GetProfileStringW(lpAppName: CPointer<*>?, lpKeyName: CPointer<*>?, lpDefault: CPointer<*>?, lpReturnedString: CPointer<*>?, nSize: UInt): UInt = proc(procs, 61, "KERNEL32.dll", "GetProfileStringW").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(lpAppName), address(lpKeyName), address(lpDefault), address(lpReturnedString), nSize.toInt()).toUInt()

fun GetProfileStringW(lpAppName: CValuesRef<*>?, lpKeyName: CValuesRef<*>?, lpDefault: CValuesRef<*>?, lpReturnedString: CValuesRef<*>?, nSize: UInt): UInt = memScoped { GetProfileStringW(lpAppName?.getPointer(this), lpKeyName?.getPointer(this), lpDefault?.getPointer(this), lpReturnedString?.getPointer(this), nSize) }

fun WriteProfileStringA(lpAppName: CPointer<*>?, lpKeyName: CPointer<*>?, lpString: CPointer<*>?): Int = proc(procs, 62, "KERNEL32.dll", "WriteProfileStringA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpAppName), address(lpKeyName), address(lpString))

fun WriteProfileStringA(lpAppName: CValuesRef<*>?, lpKeyName: CValuesRef<*>?, lpString: CValuesRef<*>?): Int = memScoped { WriteProfileStringA(lpAppName?.getPointer(this), lpKeyName?.getPointer(this), lpString?.getPointer(this)) }

fun WriteProfileStringW(lpAppName: CPointer<*>?, lpKeyName: CPointer<*>?, lpString: CPointer<*>?): Int = proc(procs, 63, "KERNEL32.dll", "WriteProfileStringW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpAppName), address(lpKeyName), address(lpString))

fun WriteProfileStringW(lpAppName: CValuesRef<*>?, lpKeyName: CValuesRef<*>?, lpString: CValuesRef<*>?): Int = memScoped { WriteProfileStringW(lpAppName?.getPointer(this), lpKeyName?.getPointer(this), lpString?.getPointer(this)) }

fun GetProfileSectionA(lpAppName: CPointer<*>?, lpReturnedString: CPointer<*>?, nSize: UInt): UInt = proc(procs, 64, "KERNEL32.dll", "GetProfileSectionA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpAppName), address(lpReturnedString), nSize.toInt()).toUInt()

fun GetProfileSectionA(lpAppName: CValuesRef<*>?, lpReturnedString: CValuesRef<*>?, nSize: UInt): UInt = memScoped { GetProfileSectionA(lpAppName?.getPointer(this), lpReturnedString?.getPointer(this), nSize) }

fun GetProfileSectionW(lpAppName: CPointer<*>?, lpReturnedString: CPointer<*>?, nSize: UInt): UInt = proc(procs, 65, "KERNEL32.dll", "GetProfileSectionW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpAppName), address(lpReturnedString), nSize.toInt()).toUInt()

fun GetProfileSectionW(lpAppName: CValuesRef<*>?, lpReturnedString: CValuesRef<*>?, nSize: UInt): UInt = memScoped { GetProfileSectionW(lpAppName?.getPointer(this), lpReturnedString?.getPointer(this), nSize) }

fun WriteProfileSectionA(lpAppName: CPointer<*>?, lpString: CPointer<*>?): Int = proc(procs, 66, "KERNEL32.dll", "WriteProfileSectionA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpAppName), address(lpString))

fun WriteProfileSectionA(lpAppName: CValuesRef<*>?, lpString: CValuesRef<*>?): Int = memScoped { WriteProfileSectionA(lpAppName?.getPointer(this), lpString?.getPointer(this)) }

fun WriteProfileSectionW(lpAppName: CPointer<*>?, lpString: CPointer<*>?): Int = proc(procs, 67, "KERNEL32.dll", "WriteProfileSectionW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpAppName), address(lpString))

fun WriteProfileSectionW(lpAppName: CValuesRef<*>?, lpString: CValuesRef<*>?): Int = memScoped { WriteProfileSectionW(lpAppName?.getPointer(this), lpString?.getPointer(this)) }

fun GetPrivateProfileIntA(lpAppName: CPointer<*>?, lpKeyName: CPointer<*>?, nDefault: Int, lpFileName: CPointer<*>?): UInt = proc(procs, 68, "KERNEL32.dll", "GetPrivateProfileIntA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(lpAppName), address(lpKeyName), nDefault, address(lpFileName)).toUInt()

fun GetPrivateProfileIntA(lpAppName: CValuesRef<*>?, lpKeyName: CValuesRef<*>?, nDefault: Int, lpFileName: CValuesRef<*>?): UInt = memScoped { GetPrivateProfileIntA(lpAppName?.getPointer(this), lpKeyName?.getPointer(this), nDefault, lpFileName?.getPointer(this)) }

fun GetPrivateProfileIntW(lpAppName: CPointer<*>?, lpKeyName: CPointer<*>?, nDefault: Int, lpFileName: CPointer<*>?): Int = proc(procs, 69, "KERNEL32.dll", "GetPrivateProfileIntW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(lpAppName), address(lpKeyName), nDefault, address(lpFileName))

fun GetPrivateProfileIntW(lpAppName: CValuesRef<*>?, lpKeyName: CValuesRef<*>?, nDefault: Int, lpFileName: CValuesRef<*>?): Int = memScoped { GetPrivateProfileIntW(lpAppName?.getPointer(this), lpKeyName?.getPointer(this), nDefault, lpFileName?.getPointer(this)) }

fun GetPrivateProfileStringA(lpAppName: CPointer<*>?, lpKeyName: CPointer<*>?, lpDefault: CPointer<*>?, lpReturnedString: CPointer<*>?, nSize: UInt, lpFileName: CPointer<*>?): UInt = proc(procs, 70, "KERNEL32.dll", "GetPrivateProfileStringA").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(lpAppName), address(lpKeyName), address(lpDefault), address(lpReturnedString), nSize.toInt(), address(lpFileName)).toUInt()

fun GetPrivateProfileStringA(lpAppName: CValuesRef<*>?, lpKeyName: CValuesRef<*>?, lpDefault: CValuesRef<*>?, lpReturnedString: CValuesRef<*>?, nSize: UInt, lpFileName: CValuesRef<*>?): UInt = memScoped { GetPrivateProfileStringA(lpAppName?.getPointer(this), lpKeyName?.getPointer(this), lpDefault?.getPointer(this), lpReturnedString?.getPointer(this), nSize, lpFileName?.getPointer(this)) }

fun GetPrivateProfileStringW(lpAppName: CPointer<*>?, lpKeyName: CPointer<*>?, lpDefault: CPointer<*>?, lpReturnedString: CPointer<*>?, nSize: UInt, lpFileName: CPointer<*>?): UInt = proc(procs, 71, "KERNEL32.dll", "GetPrivateProfileStringW").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(lpAppName), address(lpKeyName), address(lpDefault), address(lpReturnedString), nSize.toInt(), address(lpFileName)).toUInt()

fun GetPrivateProfileStringW(lpAppName: CValuesRef<*>?, lpKeyName: CValuesRef<*>?, lpDefault: CValuesRef<*>?, lpReturnedString: CValuesRef<*>?, nSize: UInt, lpFileName: CValuesRef<*>?): UInt = memScoped { GetPrivateProfileStringW(lpAppName?.getPointer(this), lpKeyName?.getPointer(this), lpDefault?.getPointer(this), lpReturnedString?.getPointer(this), nSize, lpFileName?.getPointer(this)) }

fun WritePrivateProfileStringA(lpAppName: CPointer<*>?, lpKeyName: CPointer<*>?, lpString: CPointer<*>?, lpFileName: CPointer<*>?): Int = proc(procs, 72, "KERNEL32.dll", "WritePrivateProfileStringA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(lpAppName), address(lpKeyName), address(lpString), address(lpFileName))

fun WritePrivateProfileStringA(lpAppName: CValuesRef<*>?, lpKeyName: CValuesRef<*>?, lpString: CValuesRef<*>?, lpFileName: CValuesRef<*>?): Int = memScoped { WritePrivateProfileStringA(lpAppName?.getPointer(this), lpKeyName?.getPointer(this), lpString?.getPointer(this), lpFileName?.getPointer(this)) }

fun WritePrivateProfileStringW(lpAppName: CPointer<*>?, lpKeyName: CPointer<*>?, lpString: CPointer<*>?, lpFileName: CPointer<*>?): Int = proc(procs, 73, "KERNEL32.dll", "WritePrivateProfileStringW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(lpAppName), address(lpKeyName), address(lpString), address(lpFileName))

fun WritePrivateProfileStringW(lpAppName: CValuesRef<*>?, lpKeyName: CValuesRef<*>?, lpString: CValuesRef<*>?, lpFileName: CValuesRef<*>?): Int = memScoped { WritePrivateProfileStringW(lpAppName?.getPointer(this), lpKeyName?.getPointer(this), lpString?.getPointer(this), lpFileName?.getPointer(this)) }

fun GetPrivateProfileSectionA(lpAppName: CPointer<*>?, lpReturnedString: CPointer<*>?, nSize: UInt, lpFileName: CPointer<*>?): UInt = proc(procs, 74, "KERNEL32.dll", "GetPrivateProfileSectionA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(lpAppName), address(lpReturnedString), nSize.toInt(), address(lpFileName)).toUInt()

fun GetPrivateProfileSectionA(lpAppName: CValuesRef<*>?, lpReturnedString: CValuesRef<*>?, nSize: UInt, lpFileName: CValuesRef<*>?): UInt = memScoped { GetPrivateProfileSectionA(lpAppName?.getPointer(this), lpReturnedString?.getPointer(this), nSize, lpFileName?.getPointer(this)) }

fun GetPrivateProfileSectionW(lpAppName: CPointer<*>?, lpReturnedString: CPointer<*>?, nSize: UInt, lpFileName: CPointer<*>?): UInt = proc(procs, 75, "KERNEL32.dll", "GetPrivateProfileSectionW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(lpAppName), address(lpReturnedString), nSize.toInt(), address(lpFileName)).toUInt()

fun GetPrivateProfileSectionW(lpAppName: CValuesRef<*>?, lpReturnedString: CValuesRef<*>?, nSize: UInt, lpFileName: CValuesRef<*>?): UInt = memScoped { GetPrivateProfileSectionW(lpAppName?.getPointer(this), lpReturnedString?.getPointer(this), nSize, lpFileName?.getPointer(this)) }

fun WritePrivateProfileSectionA(lpAppName: CPointer<*>?, lpString: CPointer<*>?, lpFileName: CPointer<*>?): Int = proc(procs, 76, "KERNEL32.dll", "WritePrivateProfileSectionA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpAppName), address(lpString), address(lpFileName))

fun WritePrivateProfileSectionA(lpAppName: CValuesRef<*>?, lpString: CValuesRef<*>?, lpFileName: CValuesRef<*>?): Int = memScoped { WritePrivateProfileSectionA(lpAppName?.getPointer(this), lpString?.getPointer(this), lpFileName?.getPointer(this)) }

fun WritePrivateProfileSectionW(lpAppName: CPointer<*>?, lpString: CPointer<*>?, lpFileName: CPointer<*>?): Int = proc(procs, 77, "KERNEL32.dll", "WritePrivateProfileSectionW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpAppName), address(lpString), address(lpFileName))

fun WritePrivateProfileSectionW(lpAppName: CValuesRef<*>?, lpString: CValuesRef<*>?, lpFileName: CValuesRef<*>?): Int = memScoped { WritePrivateProfileSectionW(lpAppName?.getPointer(this), lpString?.getPointer(this), lpFileName?.getPointer(this)) }

fun GetPrivateProfileSectionNamesA(lpszReturnBuffer: CPointer<*>?, nSize: UInt, lpFileName: CPointer<*>?): UInt = proc(procs, 78, "KERNEL32.dll", "GetPrivateProfileSectionNamesA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(lpszReturnBuffer), nSize.toInt(), address(lpFileName)).toUInt()

fun GetPrivateProfileSectionNamesA(lpszReturnBuffer: CValuesRef<*>?, nSize: UInt, lpFileName: CValuesRef<*>?): UInt = memScoped { GetPrivateProfileSectionNamesA(lpszReturnBuffer?.getPointer(this), nSize, lpFileName?.getPointer(this)) }

fun GetPrivateProfileSectionNamesW(lpszReturnBuffer: CPointer<*>?, nSize: UInt, lpFileName: CPointer<*>?): UInt = proc(procs, 79, "KERNEL32.dll", "GetPrivateProfileSectionNamesW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(lpszReturnBuffer), nSize.toInt(), address(lpFileName)).toUInt()

fun GetPrivateProfileSectionNamesW(lpszReturnBuffer: CValuesRef<*>?, nSize: UInt, lpFileName: CValuesRef<*>?): UInt = memScoped { GetPrivateProfileSectionNamesW(lpszReturnBuffer?.getPointer(this), nSize, lpFileName?.getPointer(this)) }

fun GetPrivateProfileStructA(lpszSection: CPointer<*>?, lpszKey: CPointer<*>?, lpStruct: CPointer<*>?, uSizeStruct: UInt, szFile: CPointer<*>?): Int = proc(procs, 80, "KERNEL32.dll", "GetPrivateProfileStructA").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(lpszSection), address(lpszKey), address(lpStruct), uSizeStruct.toInt(), address(szFile))

fun GetPrivateProfileStructA(lpszSection: CValuesRef<*>?, lpszKey: CValuesRef<*>?, lpStruct: CValuesRef<*>?, uSizeStruct: UInt, szFile: CValuesRef<*>?): Int = memScoped { GetPrivateProfileStructA(lpszSection?.getPointer(this), lpszKey?.getPointer(this), lpStruct?.getPointer(this), uSizeStruct, szFile?.getPointer(this)) }

fun GetPrivateProfileStructW(lpszSection: CPointer<*>?, lpszKey: CPointer<*>?, lpStruct: CPointer<*>?, uSizeStruct: UInt, szFile: CPointer<*>?): Int = proc(procs, 81, "KERNEL32.dll", "GetPrivateProfileStructW").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(lpszSection), address(lpszKey), address(lpStruct), uSizeStruct.toInt(), address(szFile))

fun GetPrivateProfileStructW(lpszSection: CValuesRef<*>?, lpszKey: CValuesRef<*>?, lpStruct: CValuesRef<*>?, uSizeStruct: UInt, szFile: CValuesRef<*>?): Int = memScoped { GetPrivateProfileStructW(lpszSection?.getPointer(this), lpszKey?.getPointer(this), lpStruct?.getPointer(this), uSizeStruct, szFile?.getPointer(this)) }

fun WritePrivateProfileStructA(lpszSection: CPointer<*>?, lpszKey: CPointer<*>?, lpStruct: CPointer<*>?, uSizeStruct: UInt, szFile: CPointer<*>?): Int = proc(procs, 82, "KERNEL32.dll", "WritePrivateProfileStructA").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(lpszSection), address(lpszKey), address(lpStruct), uSizeStruct.toInt(), address(szFile))

fun WritePrivateProfileStructA(lpszSection: CValuesRef<*>?, lpszKey: CValuesRef<*>?, lpStruct: CValuesRef<*>?, uSizeStruct: UInt, szFile: CValuesRef<*>?): Int = memScoped { WritePrivateProfileStructA(lpszSection?.getPointer(this), lpszKey?.getPointer(this), lpStruct?.getPointer(this), uSizeStruct, szFile?.getPointer(this)) }

fun WritePrivateProfileStructW(lpszSection: CPointer<*>?, lpszKey: CPointer<*>?, lpStruct: CPointer<*>?, uSizeStruct: UInt, szFile: CPointer<*>?): Int = proc(procs, 83, "KERNEL32.dll", "WritePrivateProfileStructW").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(lpszSection), address(lpszKey), address(lpStruct), uSizeStruct.toInt(), address(szFile))

fun WritePrivateProfileStructW(lpszSection: CValuesRef<*>?, lpszKey: CValuesRef<*>?, lpStruct: CValuesRef<*>?, uSizeStruct: UInt, szFile: CValuesRef<*>?): Int = memScoped { WritePrivateProfileStructW(lpszSection?.getPointer(this), lpszKey?.getPointer(this), lpStruct?.getPointer(this), uSizeStruct, szFile?.getPointer(this)) }

fun IsBadHugeReadPtr(lp: CPointer<*>?, ucb: ULong): Int = proc(procs, 84, "KERNEL32.dll", "IsBadHugeReadPtr").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lp), ucb.toLong())

fun IsBadHugeReadPtr(lp: CValuesRef<*>?, ucb: ULong): Int = memScoped { IsBadHugeReadPtr(lp?.getPointer(this), ucb) }

fun IsBadHugeWritePtr(lp: CPointer<*>?, ucb: ULong): Int = proc(procs, 85, "KERNEL32.dll", "IsBadHugeWritePtr").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lp), ucb.toLong())

fun IsBadHugeWritePtr(lp: CValuesRef<*>?, ucb: ULong): Int = memScoped { IsBadHugeWritePtr(lp?.getPointer(this), ucb) }

fun GetComputerNameA(lpBuffer: CPointer<*>?, nSize: CPointer<*>?): Int = proc(procs, 86, "KERNEL32.dll", "GetComputerNameA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpBuffer), address(nSize))

fun GetComputerNameA(lpBuffer: CValuesRef<*>?, nSize: CValuesRef<*>?): Int = memScoped { GetComputerNameA(lpBuffer?.getPointer(this), nSize?.getPointer(this)) }

fun GetComputerNameW(lpBuffer: CPointer<*>?, nSize: CPointer<*>?): Int = proc(procs, 87, "KERNEL32.dll", "GetComputerNameW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpBuffer), address(nSize))

fun GetComputerNameW(lpBuffer: CValuesRef<*>?, nSize: CValuesRef<*>?): Int = memScoped { GetComputerNameW(lpBuffer?.getPointer(this), nSize?.getPointer(this)) }

fun DnsHostnameToComputerNameA(Hostname: CPointer<*>?, ComputerName: CPointer<*>?, nSize: CPointer<*>?): Int = proc(procs, 88, "KERNEL32.dll", "DnsHostnameToComputerNameA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(Hostname), address(ComputerName), address(nSize))

fun DnsHostnameToComputerNameA(Hostname: CValuesRef<*>?, ComputerName: CValuesRef<*>?, nSize: CValuesRef<*>?): Int = memScoped { DnsHostnameToComputerNameA(Hostname?.getPointer(this), ComputerName?.getPointer(this), nSize?.getPointer(this)) }

fun DnsHostnameToComputerNameW(Hostname: CPointer<*>?, ComputerName: CPointer<*>?, nSize: CPointer<*>?): Int = proc(procs, 89, "KERNEL32.dll", "DnsHostnameToComputerNameW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(Hostname), address(ComputerName), address(nSize))

fun DnsHostnameToComputerNameW(Hostname: CValuesRef<*>?, ComputerName: CValuesRef<*>?, nSize: CValuesRef<*>?): Int = memScoped { DnsHostnameToComputerNameW(Hostname?.getPointer(this), ComputerName?.getPointer(this), nSize?.getPointer(this)) }

fun GetUserNameA(lpBuffer: CPointer<*>?, pcbBuffer: CPointer<*>?): Int = proc(procs, 90, "ADVAPI32.dll", "GetUserNameA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpBuffer), address(pcbBuffer))

fun GetUserNameA(lpBuffer: CValuesRef<*>?, pcbBuffer: CValuesRef<*>?): Int = memScoped { GetUserNameA(lpBuffer?.getPointer(this), pcbBuffer?.getPointer(this)) }

fun GetUserNameW(lpBuffer: CPointer<*>?, pcbBuffer: CPointer<*>?): Int = proc(procs, 91, "ADVAPI32.dll", "GetUserNameW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpBuffer), address(pcbBuffer))

fun GetUserNameW(lpBuffer: CValuesRef<*>?, pcbBuffer: CValuesRef<*>?): Int = memScoped { GetUserNameW(lpBuffer?.getPointer(this), pcbBuffer?.getPointer(this)) }

fun IsTokenUntrusted(TokenHandle: CPointer<*>?): Int = proc(procs, 92, "ADVAPI32.dll", "IsTokenUntrusted").toCPointer<CFunction<(Long) -> Int>>()!!(address(TokenHandle))

fun IsTokenUntrusted(TokenHandle: CValuesRef<*>?): Int = memScoped { IsTokenUntrusted(TokenHandle?.getPointer(this)) }

fun GetCurrentHwProfileA(lpHwProfileInfo: CPointer<*>?): Int = proc(procs, 93, "ADVAPI32.dll", "GetCurrentHwProfileA").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpHwProfileInfo))

fun GetCurrentHwProfileA(lpHwProfileInfo: CValuesRef<*>?): Int = memScoped { GetCurrentHwProfileA(lpHwProfileInfo?.getPointer(this)) }

fun GetCurrentHwProfileW(lpHwProfileInfo: CPointer<*>?): Int = proc(procs, 94, "ADVAPI32.dll", "GetCurrentHwProfileW").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpHwProfileInfo))

fun GetCurrentHwProfileW(lpHwProfileInfo: CValuesRef<*>?): Int = memScoped { GetCurrentHwProfileW(lpHwProfileInfo?.getPointer(this)) }

fun ReplacePartitionUnit(TargetPartition: CPointer<*>?, SparePartition: CPointer<*>?, Flags: UInt): Int = proc(procs, 95, "KERNEL32.dll", "ReplacePartitionUnit").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(TargetPartition), address(SparePartition), Flags.toInt())

fun ReplacePartitionUnit(TargetPartition: CValuesRef<*>?, SparePartition: CValuesRef<*>?, Flags: UInt): Int = memScoped { ReplacePartitionUnit(TargetPartition?.getPointer(this), SparePartition?.getPointer(this), Flags) }

fun GetThreadEnabledXStateFeatures(): ULong = proc(procs, 96, "KERNEL32.dll", "GetThreadEnabledXStateFeatures").toCPointer<CFunction<() -> Long>>()!!().toULong()

fun EnableProcessOptionalXStateFeatures(Features: ULong): Int = proc(procs, 97, "KERNEL32.dll", "EnableProcessOptionalXStateFeatures").toCPointer<CFunction<(Long) -> Int>>()!!(Features.toLong())

fun RaiseCustomSystemEventTrigger(CustomSystemEventTriggerConfig: CPointer<*>?): UInt = proc(procs, 98, "api-ms-win-core-backgroundtask-l1-1-0.dll", "RaiseCustomSystemEventTrigger").toCPointer<CFunction<(Long) -> Int>>()!!(address(CustomSystemEventTriggerConfig)).toUInt()

fun RaiseCustomSystemEventTrigger(CustomSystemEventTriggerConfig: CValuesRef<*>?): UInt = memScoped { RaiseCustomSystemEventTrigger(CustomSystemEventTriggerConfig?.getPointer(this)) }

fun RtlIsNameLegalDOS8Dot3(Name: CPointer<*>?, OemName: CPointer<*>?, NameContainsSpaces: CPointer<*>?): UByte = proc(procs, 99, "ntdll.dll", "RtlIsNameLegalDOS8Dot3").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(Name), address(OemName), address(NameContainsSpaces)).toUByte()

fun RtlIsNameLegalDOS8Dot3(Name: CValuesRef<*>?, OemName: CValuesRef<*>?, NameContainsSpaces: CValuesRef<*>?): UByte = memScoped { RtlIsNameLegalDOS8Dot3(Name?.getPointer(this), OemName?.getPointer(this), NameContainsSpaces?.getPointer(this)) }

fun RtlLocalTimeToSystemTime(LocalTime: CPointer<*>?, SystemTime: CPointer<*>?): Int = proc(procs, 100, "ntdll.dll", "RtlLocalTimeToSystemTime").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(LocalTime), address(SystemTime))

fun RtlLocalTimeToSystemTime(LocalTime: CValuesRef<*>?, SystemTime: CValuesRef<*>?): Int = memScoped { RtlLocalTimeToSystemTime(LocalTime?.getPointer(this), SystemTime?.getPointer(this)) }

fun RtlTimeToSecondsSince1970(Time: CPointer<*>?, ElapsedSeconds: CPointer<*>?): UByte = proc(procs, 101, "ntdll.dll", "RtlTimeToSecondsSince1970").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Time), address(ElapsedSeconds)).toUByte()

fun RtlTimeToSecondsSince1970(Time: CValuesRef<*>?, ElapsedSeconds: CValuesRef<*>?): UByte = memScoped { RtlTimeToSecondsSince1970(Time?.getPointer(this), ElapsedSeconds?.getPointer(this)) }

fun RtlFreeAnsiString(AnsiString: CPointer<*>?): Unit = proc(procs, 102, "ntdll.dll", "RtlFreeAnsiString").toCPointer<CFunction<(Long) -> Unit>>()!!(address(AnsiString))

fun RtlFreeAnsiString(AnsiString: CValuesRef<*>?): Unit = memScoped { RtlFreeAnsiString(AnsiString?.getPointer(this)) }

fun RtlFreeUnicodeString(UnicodeString: CPointer<*>?): Unit = proc(procs, 103, "ntdll.dll", "RtlFreeUnicodeString").toCPointer<CFunction<(Long) -> Unit>>()!!(address(UnicodeString))

fun RtlFreeUnicodeString(UnicodeString: CValuesRef<*>?): Unit = memScoped { RtlFreeUnicodeString(UnicodeString?.getPointer(this)) }

fun RtlFreeOemString(OemString: CPointer<*>?): Unit = proc(procs, 104, "ntdll.dll", "RtlFreeOemString").toCPointer<CFunction<(Long) -> Unit>>()!!(address(OemString))

fun RtlFreeOemString(OemString: CValuesRef<*>?): Unit = memScoped { RtlFreeOemString(OemString?.getPointer(this)) }

fun RtlInitString(DestinationString: CPointer<*>?, SourceString: CPointer<*>?): Unit = proc(procs, 105, "ntdll.dll", "RtlInitString").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(DestinationString), address(SourceString))

fun RtlInitString(DestinationString: CValuesRef<*>?, SourceString: CValuesRef<*>?): Unit = memScoped { RtlInitString(DestinationString?.getPointer(this), SourceString?.getPointer(this)) }

fun RtlInitStringEx(DestinationString: CPointer<*>?, SourceString: CPointer<*>?): Int = proc(procs, 106, "ntdll.dll", "RtlInitStringEx").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(DestinationString), address(SourceString))

fun RtlInitStringEx(DestinationString: CValuesRef<*>?, SourceString: CValuesRef<*>?): Int = memScoped { RtlInitStringEx(DestinationString?.getPointer(this), SourceString?.getPointer(this)) }

fun RtlInitAnsiString(DestinationString: CPointer<*>?, SourceString: CPointer<*>?): Unit = proc(procs, 107, "ntdll.dll", "RtlInitAnsiString").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(DestinationString), address(SourceString))

fun RtlInitAnsiString(DestinationString: CValuesRef<*>?, SourceString: CValuesRef<*>?): Unit = memScoped { RtlInitAnsiString(DestinationString?.getPointer(this), SourceString?.getPointer(this)) }

fun RtlInitAnsiStringEx(DestinationString: CPointer<*>?, SourceString: CPointer<*>?): Int = proc(procs, 108, "ntdll.dll", "RtlInitAnsiStringEx").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(DestinationString), address(SourceString))

fun RtlInitAnsiStringEx(DestinationString: CValuesRef<*>?, SourceString: CValuesRef<*>?): Int = memScoped { RtlInitAnsiStringEx(DestinationString?.getPointer(this), SourceString?.getPointer(this)) }

fun RtlInitUnicodeString(DestinationString: CPointer<*>?, SourceString: CPointer<*>?): Unit = proc(procs, 109, "ntdll.dll", "RtlInitUnicodeString").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(DestinationString), address(SourceString))

fun RtlInitUnicodeString(DestinationString: CValuesRef<*>?, SourceString: CValuesRef<*>?): Unit = memScoped { RtlInitUnicodeString(DestinationString?.getPointer(this), SourceString?.getPointer(this)) }

fun RtlAnsiStringToUnicodeString(DestinationString: CPointer<*>?, SourceString: CPointer<*>?, AllocateDestinationString: UByte): Int = proc(procs, 110, "ntdll.dll", "RtlAnsiStringToUnicodeString").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(DestinationString), address(SourceString), AllocateDestinationString.toInt())

fun RtlAnsiStringToUnicodeString(DestinationString: CValuesRef<*>?, SourceString: CValuesRef<*>?, AllocateDestinationString: UByte): Int = memScoped { RtlAnsiStringToUnicodeString(DestinationString?.getPointer(this), SourceString?.getPointer(this), AllocateDestinationString) }

fun RtlUnicodeStringToAnsiString(DestinationString: CPointer<*>?, SourceString: CPointer<*>?, AllocateDestinationString: UByte): Int = proc(procs, 111, "ntdll.dll", "RtlUnicodeStringToAnsiString").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(DestinationString), address(SourceString), AllocateDestinationString.toInt())

fun RtlUnicodeStringToAnsiString(DestinationString: CValuesRef<*>?, SourceString: CValuesRef<*>?, AllocateDestinationString: UByte): Int = memScoped { RtlUnicodeStringToAnsiString(DestinationString?.getPointer(this), SourceString?.getPointer(this), AllocateDestinationString) }

fun RtlUnicodeStringToOemString(DestinationString: CPointer<*>?, SourceString: CPointer<*>?, AllocateDestinationString: UByte): Int = proc(procs, 112, "ntdll.dll", "RtlUnicodeStringToOemString").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(DestinationString), address(SourceString), AllocateDestinationString.toInt())

fun RtlUnicodeStringToOemString(DestinationString: CValuesRef<*>?, SourceString: CValuesRef<*>?, AllocateDestinationString: UByte): Int = memScoped { RtlUnicodeStringToOemString(DestinationString?.getPointer(this), SourceString?.getPointer(this), AllocateDestinationString) }

fun RtlUnicodeToMultiByteSize(BytesInMultiByteString: CPointer<*>?, UnicodeString: CPointer<*>?, BytesInUnicodeString: UInt): Int = proc(procs, 113, "ntdll.dll", "RtlUnicodeToMultiByteSize").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(BytesInMultiByteString), address(UnicodeString), BytesInUnicodeString.toInt())

fun RtlUnicodeToMultiByteSize(BytesInMultiByteString: CValuesRef<*>?, UnicodeString: CValuesRef<*>?, BytesInUnicodeString: UInt): Int = memScoped { RtlUnicodeToMultiByteSize(BytesInMultiByteString?.getPointer(this), UnicodeString?.getPointer(this), BytesInUnicodeString) }

fun RtlCharToInteger(String: CPointer<*>?, Base: UInt, Value: CPointer<*>?): Int = proc(procs, 114, "ntdll.dll", "RtlCharToInteger").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(String), Base.toInt(), address(Value))

fun RtlCharToInteger(String: CValuesRef<*>?, Base: UInt, Value: CValuesRef<*>?): Int = memScoped { RtlCharToInteger(String?.getPointer(this), Base, Value?.getPointer(this)) }

fun RtlUniform(Seed: CPointer<*>?): UInt = proc(procs, 115, "ntdll.dll", "RtlUniform").toCPointer<CFunction<(Long) -> Int>>()!!(address(Seed)).toUInt()

fun RtlUniform(Seed: CValuesRef<*>?): UInt = memScoped { RtlUniform(Seed?.getPointer(this)) }

fun GetFeatureEnabledState(featureId: UInt, changeTime: Int): Int = proc(procs, 116, "api-ms-win-core-featurestaging-l1-1-0.dll", "GetFeatureEnabledState").toCPointer<CFunction<(Int, Int) -> Int>>()!!(featureId.toInt(), changeTime)

fun RecordFeatureUsage(featureId: UInt, kind: UInt, addend: UInt, originName: CPointer<*>?): Unit = proc(procs, 117, "api-ms-win-core-featurestaging-l1-1-0.dll", "RecordFeatureUsage").toCPointer<CFunction<(Int, Int, Int, Long) -> Unit>>()!!(featureId.toInt(), kind.toInt(), addend.toInt(), address(originName))

fun RecordFeatureUsage(featureId: UInt, kind: UInt, addend: UInt, originName: CValuesRef<*>?): Unit = memScoped { RecordFeatureUsage(featureId, kind, addend, originName?.getPointer(this)) }

fun RecordFeatureError(featureId: UInt, error: CPointer<*>?): Unit = proc(procs, 118, "api-ms-win-core-featurestaging-l1-1-0.dll", "RecordFeatureError").toCPointer<CFunction<(Int, Long) -> Unit>>()!!(featureId.toInt(), address(error))

fun RecordFeatureError(featureId: UInt, error: CValuesRef<*>?): Unit = memScoped { RecordFeatureError(featureId, error?.getPointer(this)) }

fun SubscribeFeatureStateChangeNotification(subscription: CPointer<*>?, callback: CPointer<*>?, context: CPointer<*>?): Unit = proc(procs, 119, "api-ms-win-core-featurestaging-l1-1-0.dll", "SubscribeFeatureStateChangeNotification").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(subscription), address(callback), address(context))

fun SubscribeFeatureStateChangeNotification(subscription: CValuesRef<*>?, callback: CValuesRef<*>?, context: CValuesRef<*>?): Unit = memScoped { SubscribeFeatureStateChangeNotification(subscription?.getPointer(this), callback?.getPointer(this), context?.getPointer(this)) }

fun UnsubscribeFeatureStateChangeNotification(subscription: CPointer<*>?): Unit = proc(procs, 120, "api-ms-win-core-featurestaging-l1-1-0.dll", "UnsubscribeFeatureStateChangeNotification").toCPointer<CFunction<(Long) -> Unit>>()!!(address(subscription))

fun UnsubscribeFeatureStateChangeNotification(subscription: CValuesRef<*>?): Unit = memScoped { UnsubscribeFeatureStateChangeNotification(subscription?.getPointer(this)) }

fun GetFeatureVariant(featureId: UInt, changeTime: Int, payloadId: CPointer<*>?, hasNotification: CPointer<*>?): UInt = proc(procs, 121, "api-ms-win-core-featurestaging-l1-1-1.dll", "GetFeatureVariant").toCPointer<CFunction<(Int, Int, Long, Long) -> Int>>()!!(featureId.toInt(), changeTime, address(payloadId), address(hasNotification)).toUInt()

fun GetFeatureVariant(featureId: UInt, changeTime: Int, payloadId: CValuesRef<*>?, hasNotification: CValuesRef<*>?): UInt = memScoped { GetFeatureVariant(featureId, changeTime, payloadId?.getPointer(this), hasNotification?.getPointer(this)) }

fun DCIOpenProvider(): COpaquePointer? = proc(procs, 122, "DCIMAN32.dll", "DCIOpenProvider").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun DCICloseProvider(hdc: CPointer<*>?): Unit = proc(procs, 123, "DCIMAN32.dll", "DCICloseProvider").toCPointer<CFunction<(Long) -> Unit>>()!!(address(hdc))

fun DCICloseProvider(hdc: CValuesRef<*>?): Unit = memScoped { DCICloseProvider(hdc?.getPointer(this)) }

fun DCICreatePrimary(hdc: CPointer<*>?, lplpSurface: CPointer<*>?): Int = proc(procs, 124, "DCIMAN32.dll", "DCICreatePrimary").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hdc), address(lplpSurface))

fun DCICreatePrimary(hdc: CValuesRef<*>?, lplpSurface: CValuesRef<*>?): Int = memScoped { DCICreatePrimary(hdc?.getPointer(this), lplpSurface?.getPointer(this)) }

fun DCICreateOffscreen(hdc: CPointer<*>?, dwCompression: UInt, dwRedMask: UInt, dwGreenMask: UInt, dwBlueMask: UInt, dwWidth: UInt, dwHeight: UInt, dwDCICaps: UInt, dwBitCount: UInt, lplpSurface: CPointer<*>?): Int = proc(procs, 125, "DCIMAN32.dll", "DCICreateOffscreen").toCPointer<CFunction<(Long, Int, Int, Int, Int, Int, Int, Int, Int, Long) -> Int>>()!!(address(hdc), dwCompression.toInt(), dwRedMask.toInt(), dwGreenMask.toInt(), dwBlueMask.toInt(), dwWidth.toInt(), dwHeight.toInt(), dwDCICaps.toInt(), dwBitCount.toInt(), address(lplpSurface))

fun DCICreateOffscreen(hdc: CValuesRef<*>?, dwCompression: UInt, dwRedMask: UInt, dwGreenMask: UInt, dwBlueMask: UInt, dwWidth: UInt, dwHeight: UInt, dwDCICaps: UInt, dwBitCount: UInt, lplpSurface: CValuesRef<*>?): Int = memScoped { DCICreateOffscreen(hdc?.getPointer(this), dwCompression, dwRedMask, dwGreenMask, dwBlueMask, dwWidth, dwHeight, dwDCICaps, dwBitCount, lplpSurface?.getPointer(this)) }

fun DCICreateOverlay(hdc: CPointer<*>?, lpOffscreenSurf: CPointer<*>?, lplpSurface: CPointer<*>?): Int = proc(procs, 126, "DCIMAN32.dll", "DCICreateOverlay").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hdc), address(lpOffscreenSurf), address(lplpSurface))

fun DCICreateOverlay(hdc: CValuesRef<*>?, lpOffscreenSurf: CValuesRef<*>?, lplpSurface: CValuesRef<*>?): Int = memScoped { DCICreateOverlay(hdc?.getPointer(this), lpOffscreenSurf?.getPointer(this), lplpSurface?.getPointer(this)) }

fun DCIEnum(hdc: CPointer<*>?, lprDst: CPointer<*>?, lprSrc: CPointer<*>?, lpFnCallback: CPointer<*>?, lpContext: CPointer<*>?): Int = proc(procs, 127, "DCIMAN32.dll", "DCIEnum").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hdc), address(lprDst), address(lprSrc), address(lpFnCallback), address(lpContext))

fun DCIEnum(hdc: CValuesRef<*>?, lprDst: CValuesRef<*>?, lprSrc: CValuesRef<*>?, lpFnCallback: CValuesRef<*>?, lpContext: CValuesRef<*>?): Int = memScoped { DCIEnum(hdc?.getPointer(this), lprDst?.getPointer(this), lprSrc?.getPointer(this), lpFnCallback?.getPointer(this), lpContext?.getPointer(this)) }

fun DCISetSrcDestClip(pdci: CPointer<*>?, srcrc: CPointer<*>?, destrc: CPointer<*>?, prd: CPointer<*>?): Int = proc(procs, 128, "DCIMAN32.dll", "DCISetSrcDestClip").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pdci), address(srcrc), address(destrc), address(prd))

fun DCISetSrcDestClip(pdci: CValuesRef<*>?, srcrc: CValuesRef<*>?, destrc: CValuesRef<*>?, prd: CValuesRef<*>?): Int = memScoped { DCISetSrcDestClip(pdci?.getPointer(this), srcrc?.getPointer(this), destrc?.getPointer(this), prd?.getPointer(this)) }

fun WinWatchOpen(hwnd: CPointer<*>?): COpaquePointer? = proc(procs, 129, "DCIMAN32.dll", "WinWatchOpen").toCPointer<CFunction<(Long) -> Long>>()!!(address(hwnd)).toCPointer<COpaque>()

fun WinWatchOpen(hwnd: CValuesRef<*>?): COpaquePointer? = memScoped { WinWatchOpen(hwnd?.getPointer(this)) }

fun WinWatchClose(hWW: CPointer<*>?): Unit = proc(procs, 130, "DCIMAN32.dll", "WinWatchClose").toCPointer<CFunction<(Long) -> Unit>>()!!(address(hWW))

fun WinWatchClose(hWW: CValuesRef<*>?): Unit = memScoped { WinWatchClose(hWW?.getPointer(this)) }

fun WinWatchGetClipList(hWW: CPointer<*>?, prc: CPointer<*>?, size: UInt, prd: CPointer<*>?): UInt = proc(procs, 131, "DCIMAN32.dll", "WinWatchGetClipList").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hWW), address(prc), size.toInt(), address(prd)).toUInt()

fun WinWatchGetClipList(hWW: CValuesRef<*>?, prc: CValuesRef<*>?, size: UInt, prd: CValuesRef<*>?): UInt = memScoped { WinWatchGetClipList(hWW?.getPointer(this), prc?.getPointer(this), size, prd?.getPointer(this)) }

fun WinWatchDidStatusChange(hWW: CPointer<*>?): Int = proc(procs, 132, "DCIMAN32.dll", "WinWatchDidStatusChange").toCPointer<CFunction<(Long) -> Int>>()!!(address(hWW))

fun WinWatchDidStatusChange(hWW: CValuesRef<*>?): Int = memScoped { WinWatchDidStatusChange(hWW?.getPointer(this)) }

fun GetWindowRegionData(hwnd: CPointer<*>?, size: UInt, prd: CPointer<*>?): UInt = proc(procs, 133, "DCIMAN32.dll", "GetWindowRegionData").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hwnd), size.toInt(), address(prd)).toUInt()

fun GetWindowRegionData(hwnd: CValuesRef<*>?, size: UInt, prd: CValuesRef<*>?): UInt = memScoped { GetWindowRegionData(hwnd?.getPointer(this), size, prd?.getPointer(this)) }

fun GetDCRegionData(hdc: CPointer<*>?, size: UInt, prd: CPointer<*>?): UInt = proc(procs, 134, "DCIMAN32.dll", "GetDCRegionData").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hdc), size.toInt(), address(prd)).toUInt()

fun GetDCRegionData(hdc: CValuesRef<*>?, size: UInt, prd: CValuesRef<*>?): UInt = memScoped { GetDCRegionData(hdc?.getPointer(this), size, prd?.getPointer(this)) }

fun WinWatchNotify(hWW: CPointer<*>?, NotifyCallback: CPointer<*>?, NotifyParam: Long): Int = proc(procs, 135, "DCIMAN32.dll", "WinWatchNotify").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hWW), address(NotifyCallback), NotifyParam)

fun WinWatchNotify(hWW: CValuesRef<*>?, NotifyCallback: CValuesRef<*>?, NotifyParam: Long): Int = memScoped { WinWatchNotify(hWW?.getPointer(this), NotifyCallback?.getPointer(this), NotifyParam) }

fun DCIEndAccess(pdci: CPointer<*>?): Unit = proc(procs, 136, "DCIMAN32.dll", "DCIEndAccess").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pdci))

fun DCIEndAccess(pdci: CValuesRef<*>?): Unit = memScoped { DCIEndAccess(pdci?.getPointer(this)) }

fun DCIBeginAccess(pdci: CPointer<*>?, x: Int, y: Int, dx: Int, dy: Int): Int = proc(procs, 137, "DCIMAN32.dll", "DCIBeginAccess").toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Int>>()!!(address(pdci), x, y, dx, dy)

fun DCIBeginAccess(pdci: CValuesRef<*>?, x: Int, y: Int, dx: Int, dy: Int): Int = memScoped { DCIBeginAccess(pdci?.getPointer(this), x, y, dx, dy) }

fun DCIDestroy(pdci: CPointer<*>?): Unit = proc(procs, 138, "DCIMAN32.dll", "DCIDestroy").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pdci))

fun DCIDestroy(pdci: CValuesRef<*>?): Unit = memScoped { DCIDestroy(pdci?.getPointer(this)) }

fun DCIDraw(pdci: CPointer<*>?): Int = proc(procs, 139, "DCIMAN32.dll", "DCIDraw").toCPointer<CFunction<(Long) -> Int>>()!!(address(pdci))

fun DCIDraw(pdci: CValuesRef<*>?): Int = memScoped { DCIDraw(pdci?.getPointer(this)) }

fun DCISetClipList(pdci: CPointer<*>?, prd: CPointer<*>?): Int = proc(procs, 140, "DCIMAN32.dll", "DCISetClipList").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pdci), address(prd))

fun DCISetClipList(pdci: CValuesRef<*>?, prd: CValuesRef<*>?): Int = memScoped { DCISetClipList(pdci?.getPointer(this), prd?.getPointer(this)) }

fun DCISetDestination(pdci: CPointer<*>?, dst: CPointer<*>?, src: CPointer<*>?): Int = proc(procs, 141, "DCIMAN32.dll", "DCISetDestination").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pdci), address(dst), address(src))

fun DCISetDestination(pdci: CValuesRef<*>?, dst: CValuesRef<*>?, src: CValuesRef<*>?): Int = memScoped { DCISetDestination(pdci?.getPointer(this), dst?.getPointer(this), src?.getPointer(this)) }

fun GdiEntry13(): UInt = proc(procs, 142, "api-ms-win-dx-d3dkmt-l1-1-0.dll", "GdiEntry13").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun RunSetupCommandA(hWnd: CPointer<*>?, szCmdName: CPointer<*>?, szInfSection: CPointer<*>?, szDir: CPointer<*>?, lpszTitle: CPointer<*>?, phEXE: CPointer<*>?, dwFlags: UInt, pvReserved: CPointer<*>?): Int = proc(procs, 143, "ADVPACK.dll", "RunSetupCommandA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(hWnd), address(szCmdName), address(szInfSection), address(szDir), address(lpszTitle), address(phEXE), dwFlags.toInt(), address(pvReserved))

fun RunSetupCommandA(hWnd: CValuesRef<*>?, szCmdName: CValuesRef<*>?, szInfSection: CValuesRef<*>?, szDir: CValuesRef<*>?, lpszTitle: CValuesRef<*>?, phEXE: CValuesRef<*>?, dwFlags: UInt, pvReserved: CValuesRef<*>?): Int = memScoped { RunSetupCommandA(hWnd?.getPointer(this), szCmdName?.getPointer(this), szInfSection?.getPointer(this), szDir?.getPointer(this), lpszTitle?.getPointer(this), phEXE?.getPointer(this), dwFlags, pvReserved?.getPointer(this)) }

fun RunSetupCommandW(hWnd: CPointer<*>?, szCmdName: CPointer<*>?, szInfSection: CPointer<*>?, szDir: CPointer<*>?, lpszTitle: CPointer<*>?, phEXE: CPointer<*>?, dwFlags: UInt, pvReserved: CPointer<*>?): Int = proc(procs, 144, "ADVPACK.dll", "RunSetupCommandW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(hWnd), address(szCmdName), address(szInfSection), address(szDir), address(lpszTitle), address(phEXE), dwFlags.toInt(), address(pvReserved))

fun RunSetupCommandW(hWnd: CValuesRef<*>?, szCmdName: CValuesRef<*>?, szInfSection: CValuesRef<*>?, szDir: CValuesRef<*>?, lpszTitle: CValuesRef<*>?, phEXE: CValuesRef<*>?, dwFlags: UInt, pvReserved: CValuesRef<*>?): Int = memScoped { RunSetupCommandW(hWnd?.getPointer(this), szCmdName?.getPointer(this), szInfSection?.getPointer(this), szDir?.getPointer(this), lpszTitle?.getPointer(this), phEXE?.getPointer(this), dwFlags, pvReserved?.getPointer(this)) }

fun NeedRebootInit(): UInt = proc(procs, 145, "ADVPACK.dll", "NeedRebootInit").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun NeedReboot(dwRebootCheck: UInt): Int = proc(procs, 146, "ADVPACK.dll", "NeedReboot").toCPointer<CFunction<(Int) -> Int>>()!!(dwRebootCheck.toInt())

fun RebootCheckOnInstallA(hwnd: CPointer<*>?, pszINF: CPointer<*>?, pszSec: CPointer<*>?, dwReserved: UInt): Int = proc(procs, 147, "ADVPACK.dll", "RebootCheckOnInstallA").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hwnd), address(pszINF), address(pszSec), dwReserved.toInt())

fun RebootCheckOnInstallA(hwnd: CValuesRef<*>?, pszINF: CValuesRef<*>?, pszSec: CValuesRef<*>?, dwReserved: UInt): Int = memScoped { RebootCheckOnInstallA(hwnd?.getPointer(this), pszINF?.getPointer(this), pszSec?.getPointer(this), dwReserved) }

fun RebootCheckOnInstallW(hwnd: CPointer<*>?, pszINF: CPointer<*>?, pszSec: CPointer<*>?, dwReserved: UInt): Int = proc(procs, 148, "ADVPACK.dll", "RebootCheckOnInstallW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hwnd), address(pszINF), address(pszSec), dwReserved.toInt())

fun RebootCheckOnInstallW(hwnd: CValuesRef<*>?, pszINF: CValuesRef<*>?, pszSec: CValuesRef<*>?, dwReserved: UInt): Int = memScoped { RebootCheckOnInstallW(hwnd?.getPointer(this), pszINF?.getPointer(this), pszSec?.getPointer(this), dwReserved) }

fun TranslateInfStringA(pszInfFilename: CPointer<*>?, pszInstallSection: CPointer<*>?, pszTranslateSection: CPointer<*>?, pszTranslateKey: CPointer<*>?, pszBuffer: CPointer<*>?, cchBuffer: UInt, pdwRequiredSize: CPointer<*>?, pvReserved: CPointer<*>?): Int = proc(procs, 149, "ADVPACK.dll", "TranslateInfStringA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(pszInfFilename), address(pszInstallSection), address(pszTranslateSection), address(pszTranslateKey), address(pszBuffer), cchBuffer.toInt(), address(pdwRequiredSize), address(pvReserved))

fun TranslateInfStringA(pszInfFilename: CValuesRef<*>?, pszInstallSection: CValuesRef<*>?, pszTranslateSection: CValuesRef<*>?, pszTranslateKey: CValuesRef<*>?, pszBuffer: CValuesRef<*>?, cchBuffer: UInt, pdwRequiredSize: CValuesRef<*>?, pvReserved: CValuesRef<*>?): Int = memScoped { TranslateInfStringA(pszInfFilename?.getPointer(this), pszInstallSection?.getPointer(this), pszTranslateSection?.getPointer(this), pszTranslateKey?.getPointer(this), pszBuffer?.getPointer(this), cchBuffer, pdwRequiredSize?.getPointer(this), pvReserved?.getPointer(this)) }

fun TranslateInfStringW(pszInfFilename: CPointer<*>?, pszInstallSection: CPointer<*>?, pszTranslateSection: CPointer<*>?, pszTranslateKey: CPointer<*>?, pszBuffer: CPointer<*>?, cchBuffer: UInt, pdwRequiredSize: CPointer<*>?, pvReserved: CPointer<*>?): Int = proc(procs, 150, "ADVPACK.dll", "TranslateInfStringW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(pszInfFilename), address(pszInstallSection), address(pszTranslateSection), address(pszTranslateKey), address(pszBuffer), cchBuffer.toInt(), address(pdwRequiredSize), address(pvReserved))

fun TranslateInfStringW(pszInfFilename: CValuesRef<*>?, pszInstallSection: CValuesRef<*>?, pszTranslateSection: CValuesRef<*>?, pszTranslateKey: CValuesRef<*>?, pszBuffer: CValuesRef<*>?, cchBuffer: UInt, pdwRequiredSize: CValuesRef<*>?, pvReserved: CValuesRef<*>?): Int = memScoped { TranslateInfStringW(pszInfFilename?.getPointer(this), pszInstallSection?.getPointer(this), pszTranslateSection?.getPointer(this), pszTranslateKey?.getPointer(this), pszBuffer?.getPointer(this), cchBuffer, pdwRequiredSize?.getPointer(this), pvReserved?.getPointer(this)) }

fun RegInstallA(hmod: CPointer<*>?, pszSection: CPointer<*>?, pstTable: CPointer<*>?): Int = proc(procs, 151, "ADVPACK.dll", "RegInstallA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hmod), address(pszSection), address(pstTable))

fun RegInstallA(hmod: CValuesRef<*>?, pszSection: CValuesRef<*>?, pstTable: CValuesRef<*>?): Int = memScoped { RegInstallA(hmod?.getPointer(this), pszSection?.getPointer(this), pstTable?.getPointer(this)) }

fun RegInstallW(hmod: CPointer<*>?, pszSection: CPointer<*>?, pstTable: CPointer<*>?): Int = proc(procs, 152, "ADVPACK.dll", "RegInstallW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hmod), address(pszSection), address(pstTable))

fun RegInstallW(hmod: CValuesRef<*>?, pszSection: CValuesRef<*>?, pstTable: CValuesRef<*>?): Int = memScoped { RegInstallW(hmod?.getPointer(this), pszSection?.getPointer(this), pstTable?.getPointer(this)) }

fun LaunchINFSectionExW(hwnd: CPointer<*>?, hInstance: CPointer<*>?, pszParms: CPointer<*>?, nShow: Int): Int = proc(procs, 153, "ADVPACK.dll", "LaunchINFSectionExW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hwnd), address(hInstance), address(pszParms), nShow)

fun LaunchINFSectionExW(hwnd: CValuesRef<*>?, hInstance: CValuesRef<*>?, pszParms: CValuesRef<*>?, nShow: Int): Int = memScoped { LaunchINFSectionExW(hwnd?.getPointer(this), hInstance?.getPointer(this), pszParms?.getPointer(this), nShow) }

fun ExecuteCabA(hwnd: CPointer<*>?, pCab: CPointer<*>?, pReserved: CPointer<*>?): Int = proc(procs, 154, "ADVPACK.dll", "ExecuteCabA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hwnd), address(pCab), address(pReserved))

fun ExecuteCabA(hwnd: CValuesRef<*>?, pCab: CValuesRef<*>?, pReserved: CValuesRef<*>?): Int = memScoped { ExecuteCabA(hwnd?.getPointer(this), pCab?.getPointer(this), pReserved?.getPointer(this)) }

fun ExecuteCabW(hwnd: CPointer<*>?, pCab: CPointer<*>?, pReserved: CPointer<*>?): Int = proc(procs, 155, "ADVPACK.dll", "ExecuteCabW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hwnd), address(pCab), address(pReserved))

fun ExecuteCabW(hwnd: CValuesRef<*>?, pCab: CValuesRef<*>?, pReserved: CValuesRef<*>?): Int = memScoped { ExecuteCabW(hwnd?.getPointer(this), pCab?.getPointer(this), pReserved?.getPointer(this)) }

fun AdvInstallFileA(hwnd: CPointer<*>?, lpszSourceDir: CPointer<*>?, lpszSourceFile: CPointer<*>?, lpszDestDir: CPointer<*>?, lpszDestFile: CPointer<*>?, dwFlags: UInt, dwReserved: UInt): Int = proc(procs, 156, "ADVPACK.dll", "AdvInstallFileA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(hwnd), address(lpszSourceDir), address(lpszSourceFile), address(lpszDestDir), address(lpszDestFile), dwFlags.toInt(), dwReserved.toInt())

fun AdvInstallFileA(hwnd: CValuesRef<*>?, lpszSourceDir: CValuesRef<*>?, lpszSourceFile: CValuesRef<*>?, lpszDestDir: CValuesRef<*>?, lpszDestFile: CValuesRef<*>?, dwFlags: UInt, dwReserved: UInt): Int = memScoped { AdvInstallFileA(hwnd?.getPointer(this), lpszSourceDir?.getPointer(this), lpszSourceFile?.getPointer(this), lpszDestDir?.getPointer(this), lpszDestFile?.getPointer(this), dwFlags, dwReserved) }

fun AdvInstallFileW(hwnd: CPointer<*>?, lpszSourceDir: CPointer<*>?, lpszSourceFile: CPointer<*>?, lpszDestDir: CPointer<*>?, lpszDestFile: CPointer<*>?, dwFlags: UInt, dwReserved: UInt): Int = proc(procs, 157, "ADVPACK.dll", "AdvInstallFileW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(hwnd), address(lpszSourceDir), address(lpszSourceFile), address(lpszDestDir), address(lpszDestFile), dwFlags.toInt(), dwReserved.toInt())

fun AdvInstallFileW(hwnd: CValuesRef<*>?, lpszSourceDir: CValuesRef<*>?, lpszSourceFile: CValuesRef<*>?, lpszDestDir: CValuesRef<*>?, lpszDestFile: CValuesRef<*>?, dwFlags: UInt, dwReserved: UInt): Int = memScoped { AdvInstallFileW(hwnd?.getPointer(this), lpszSourceDir?.getPointer(this), lpszSourceFile?.getPointer(this), lpszDestDir?.getPointer(this), lpszDestFile?.getPointer(this), dwFlags, dwReserved) }

fun RegSaveRestoreA(hWnd: CPointer<*>?, pszTitleString: CPointer<*>?, hkBckupKey: CPointer<*>?, pcszRootKey: CPointer<*>?, pcszSubKey: CPointer<*>?, pcszValueName: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 158, "ADVPACK.dll", "RegSaveRestoreA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(hWnd), address(pszTitleString), address(hkBckupKey), address(pcszRootKey), address(pcszSubKey), address(pcszValueName), dwFlags.toInt())

fun RegSaveRestoreA(hWnd: CValuesRef<*>?, pszTitleString: CValuesRef<*>?, hkBckupKey: CValuesRef<*>?, pcszRootKey: CValuesRef<*>?, pcszSubKey: CValuesRef<*>?, pcszValueName: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { RegSaveRestoreA(hWnd?.getPointer(this), pszTitleString?.getPointer(this), hkBckupKey?.getPointer(this), pcszRootKey?.getPointer(this), pcszSubKey?.getPointer(this), pcszValueName?.getPointer(this), dwFlags) }

fun RegSaveRestoreW(hWnd: CPointer<*>?, pszTitleString: CPointer<*>?, hkBckupKey: CPointer<*>?, pcszRootKey: CPointer<*>?, pcszSubKey: CPointer<*>?, pcszValueName: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 159, "ADVPACK.dll", "RegSaveRestoreW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(hWnd), address(pszTitleString), address(hkBckupKey), address(pcszRootKey), address(pcszSubKey), address(pcszValueName), dwFlags.toInt())

fun RegSaveRestoreW(hWnd: CValuesRef<*>?, pszTitleString: CValuesRef<*>?, hkBckupKey: CValuesRef<*>?, pcszRootKey: CValuesRef<*>?, pcszSubKey: CValuesRef<*>?, pcszValueName: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { RegSaveRestoreW(hWnd?.getPointer(this), pszTitleString?.getPointer(this), hkBckupKey?.getPointer(this), pcszRootKey?.getPointer(this), pcszSubKey?.getPointer(this), pcszValueName?.getPointer(this), dwFlags) }

fun RegSaveRestoreOnINFA(hWnd: CPointer<*>?, pszTitle: CPointer<*>?, pszINF: CPointer<*>?, pszSection: CPointer<*>?, hHKLMBackKey: CPointer<*>?, hHKCUBackKey: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 160, "ADVPACK.dll", "RegSaveRestoreOnINFA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(hWnd), address(pszTitle), address(pszINF), address(pszSection), address(hHKLMBackKey), address(hHKCUBackKey), dwFlags.toInt())

fun RegSaveRestoreOnINFA(hWnd: CValuesRef<*>?, pszTitle: CValuesRef<*>?, pszINF: CValuesRef<*>?, pszSection: CValuesRef<*>?, hHKLMBackKey: CValuesRef<*>?, hHKCUBackKey: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { RegSaveRestoreOnINFA(hWnd?.getPointer(this), pszTitle?.getPointer(this), pszINF?.getPointer(this), pszSection?.getPointer(this), hHKLMBackKey?.getPointer(this), hHKCUBackKey?.getPointer(this), dwFlags) }

fun RegSaveRestoreOnINFW(hWnd: CPointer<*>?, pszTitle: CPointer<*>?, pszINF: CPointer<*>?, pszSection: CPointer<*>?, hHKLMBackKey: CPointer<*>?, hHKCUBackKey: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 161, "ADVPACK.dll", "RegSaveRestoreOnINFW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(hWnd), address(pszTitle), address(pszINF), address(pszSection), address(hHKLMBackKey), address(hHKCUBackKey), dwFlags.toInt())

fun RegSaveRestoreOnINFW(hWnd: CValuesRef<*>?, pszTitle: CValuesRef<*>?, pszINF: CValuesRef<*>?, pszSection: CValuesRef<*>?, hHKLMBackKey: CValuesRef<*>?, hHKCUBackKey: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { RegSaveRestoreOnINFW(hWnd?.getPointer(this), pszTitle?.getPointer(this), pszINF?.getPointer(this), pszSection?.getPointer(this), hHKLMBackKey?.getPointer(this), hHKCUBackKey?.getPointer(this), dwFlags) }

fun RegRestoreAllA(hWnd: CPointer<*>?, pszTitleString: CPointer<*>?, hkBckupKey: CPointer<*>?): Int = proc(procs, 162, "ADVPACK.dll", "RegRestoreAllA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hWnd), address(pszTitleString), address(hkBckupKey))

fun RegRestoreAllA(hWnd: CValuesRef<*>?, pszTitleString: CValuesRef<*>?, hkBckupKey: CValuesRef<*>?): Int = memScoped { RegRestoreAllA(hWnd?.getPointer(this), pszTitleString?.getPointer(this), hkBckupKey?.getPointer(this)) }

fun RegRestoreAllW(hWnd: CPointer<*>?, pszTitleString: CPointer<*>?, hkBckupKey: CPointer<*>?): Int = proc(procs, 163, "ADVPACK.dll", "RegRestoreAllW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hWnd), address(pszTitleString), address(hkBckupKey))

fun RegRestoreAllW(hWnd: CValuesRef<*>?, pszTitleString: CValuesRef<*>?, hkBckupKey: CValuesRef<*>?): Int = memScoped { RegRestoreAllW(hWnd?.getPointer(this), pszTitleString?.getPointer(this), hkBckupKey?.getPointer(this)) }

fun FileSaveRestoreW(hDlg: CPointer<*>?, lpFileList: CPointer<*>?, lpDir: CPointer<*>?, lpBaseName: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 164, "ADVPACK.dll", "FileSaveRestoreW").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(hDlg), address(lpFileList), address(lpDir), address(lpBaseName), dwFlags.toInt())

fun FileSaveRestoreW(hDlg: CValuesRef<*>?, lpFileList: CValuesRef<*>?, lpDir: CValuesRef<*>?, lpBaseName: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { FileSaveRestoreW(hDlg?.getPointer(this), lpFileList?.getPointer(this), lpDir?.getPointer(this), lpBaseName?.getPointer(this), dwFlags) }

fun FileSaveRestoreOnINFA(hWnd: CPointer<*>?, pszTitle: CPointer<*>?, pszINF: CPointer<*>?, pszSection: CPointer<*>?, pszBackupDir: CPointer<*>?, pszBaseBackupFile: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 165, "ADVPACK.dll", "FileSaveRestoreOnINFA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(hWnd), address(pszTitle), address(pszINF), address(pszSection), address(pszBackupDir), address(pszBaseBackupFile), dwFlags.toInt())

fun FileSaveRestoreOnINFA(hWnd: CValuesRef<*>?, pszTitle: CValuesRef<*>?, pszINF: CValuesRef<*>?, pszSection: CValuesRef<*>?, pszBackupDir: CValuesRef<*>?, pszBaseBackupFile: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { FileSaveRestoreOnINFA(hWnd?.getPointer(this), pszTitle?.getPointer(this), pszINF?.getPointer(this), pszSection?.getPointer(this), pszBackupDir?.getPointer(this), pszBaseBackupFile?.getPointer(this), dwFlags) }

fun FileSaveRestoreOnINFW(hWnd: CPointer<*>?, pszTitle: CPointer<*>?, pszINF: CPointer<*>?, pszSection: CPointer<*>?, pszBackupDir: CPointer<*>?, pszBaseBackupFile: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 166, "ADVPACK.dll", "FileSaveRestoreOnINFW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(hWnd), address(pszTitle), address(pszINF), address(pszSection), address(pszBackupDir), address(pszBaseBackupFile), dwFlags.toInt())

fun FileSaveRestoreOnINFW(hWnd: CValuesRef<*>?, pszTitle: CValuesRef<*>?, pszINF: CValuesRef<*>?, pszSection: CValuesRef<*>?, pszBackupDir: CValuesRef<*>?, pszBaseBackupFile: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { FileSaveRestoreOnINFW(hWnd?.getPointer(this), pszTitle?.getPointer(this), pszINF?.getPointer(this), pszSection?.getPointer(this), pszBackupDir?.getPointer(this), pszBaseBackupFile?.getPointer(this), dwFlags) }

fun AddDelBackupEntryA(lpcszFileList: CPointer<*>?, lpcszBackupDir: CPointer<*>?, lpcszBaseName: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 167, "ADVPACK.dll", "AddDelBackupEntryA").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(lpcszFileList), address(lpcszBackupDir), address(lpcszBaseName), dwFlags.toInt())

fun AddDelBackupEntryA(lpcszFileList: CValuesRef<*>?, lpcszBackupDir: CValuesRef<*>?, lpcszBaseName: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { AddDelBackupEntryA(lpcszFileList?.getPointer(this), lpcszBackupDir?.getPointer(this), lpcszBaseName?.getPointer(this), dwFlags) }

fun AddDelBackupEntryW(lpcszFileList: CPointer<*>?, lpcszBackupDir: CPointer<*>?, lpcszBaseName: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 168, "ADVPACK.dll", "AddDelBackupEntryW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(lpcszFileList), address(lpcszBackupDir), address(lpcszBaseName), dwFlags.toInt())

fun AddDelBackupEntryW(lpcszFileList: CValuesRef<*>?, lpcszBackupDir: CValuesRef<*>?, lpcszBaseName: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { AddDelBackupEntryW(lpcszFileList?.getPointer(this), lpcszBackupDir?.getPointer(this), lpcszBaseName?.getPointer(this), dwFlags) }

fun FileSaveMarkNotExistA(lpFileList: CPointer<*>?, lpDir: CPointer<*>?, lpBaseName: CPointer<*>?): Int = proc(procs, 169, "ADVPACK.dll", "FileSaveMarkNotExistA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpFileList), address(lpDir), address(lpBaseName))

fun FileSaveMarkNotExistA(lpFileList: CValuesRef<*>?, lpDir: CValuesRef<*>?, lpBaseName: CValuesRef<*>?): Int = memScoped { FileSaveMarkNotExistA(lpFileList?.getPointer(this), lpDir?.getPointer(this), lpBaseName?.getPointer(this)) }

fun FileSaveMarkNotExistW(lpFileList: CPointer<*>?, lpDir: CPointer<*>?, lpBaseName: CPointer<*>?): Int = proc(procs, 170, "ADVPACK.dll", "FileSaveMarkNotExistW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpFileList), address(lpDir), address(lpBaseName))

fun FileSaveMarkNotExistW(lpFileList: CValuesRef<*>?, lpDir: CValuesRef<*>?, lpBaseName: CValuesRef<*>?): Int = memScoped { FileSaveMarkNotExistW(lpFileList?.getPointer(this), lpDir?.getPointer(this), lpBaseName?.getPointer(this)) }

fun GetVersionFromFileA(lpszFilename: CPointer<*>?, pdwMSVer: CPointer<*>?, pdwLSVer: CPointer<*>?, bVersion: Int): Int = proc(procs, 171, "ADVPACK.dll", "GetVersionFromFileA").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(lpszFilename), address(pdwMSVer), address(pdwLSVer), bVersion)

fun GetVersionFromFileA(lpszFilename: CValuesRef<*>?, pdwMSVer: CValuesRef<*>?, pdwLSVer: CValuesRef<*>?, bVersion: Int): Int = memScoped { GetVersionFromFileA(lpszFilename?.getPointer(this), pdwMSVer?.getPointer(this), pdwLSVer?.getPointer(this), bVersion) }

fun GetVersionFromFileW(lpszFilename: CPointer<*>?, pdwMSVer: CPointer<*>?, pdwLSVer: CPointer<*>?, bVersion: Int): Int = proc(procs, 172, "ADVPACK.dll", "GetVersionFromFileW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(lpszFilename), address(pdwMSVer), address(pdwLSVer), bVersion)

fun GetVersionFromFileW(lpszFilename: CValuesRef<*>?, pdwMSVer: CValuesRef<*>?, pdwLSVer: CValuesRef<*>?, bVersion: Int): Int = memScoped { GetVersionFromFileW(lpszFilename?.getPointer(this), pdwMSVer?.getPointer(this), pdwLSVer?.getPointer(this), bVersion) }

fun GetVersionFromFileExA(lpszFilename: CPointer<*>?, pdwMSVer: CPointer<*>?, pdwLSVer: CPointer<*>?, bVersion: Int): Int = proc(procs, 173, "ADVPACK.dll", "GetVersionFromFileExA").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(lpszFilename), address(pdwMSVer), address(pdwLSVer), bVersion)

fun GetVersionFromFileExA(lpszFilename: CValuesRef<*>?, pdwMSVer: CValuesRef<*>?, pdwLSVer: CValuesRef<*>?, bVersion: Int): Int = memScoped { GetVersionFromFileExA(lpszFilename?.getPointer(this), pdwMSVer?.getPointer(this), pdwLSVer?.getPointer(this), bVersion) }

fun GetVersionFromFileExW(lpszFilename: CPointer<*>?, pdwMSVer: CPointer<*>?, pdwLSVer: CPointer<*>?, bVersion: Int): Int = proc(procs, 174, "ADVPACK.dll", "GetVersionFromFileExW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(lpszFilename), address(pdwMSVer), address(pdwLSVer), bVersion)

fun GetVersionFromFileExW(lpszFilename: CValuesRef<*>?, pdwMSVer: CValuesRef<*>?, pdwLSVer: CValuesRef<*>?, bVersion: Int): Int = memScoped { GetVersionFromFileExW(lpszFilename?.getPointer(this), pdwMSVer?.getPointer(this), pdwLSVer?.getPointer(this), bVersion) }

fun IsNTAdmin(dwReserved: UInt, lpdwReserved: CPointer<*>?): Int = proc(procs, 175, "ADVPACK.dll", "IsNTAdmin").toCPointer<CFunction<(Int, Long) -> Int>>()!!(dwReserved.toInt(), address(lpdwReserved))

fun IsNTAdmin(dwReserved: UInt, lpdwReserved: CValuesRef<*>?): Int = memScoped { IsNTAdmin(dwReserved, lpdwReserved?.getPointer(this)) }

fun DelNodeA(pszFileOrDirName: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 176, "ADVPACK.dll", "DelNodeA").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pszFileOrDirName), dwFlags.toInt())

fun DelNodeA(pszFileOrDirName: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { DelNodeA(pszFileOrDirName?.getPointer(this), dwFlags) }

fun DelNodeW(pszFileOrDirName: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 177, "ADVPACK.dll", "DelNodeW").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pszFileOrDirName), dwFlags.toInt())

fun DelNodeW(pszFileOrDirName: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { DelNodeW(pszFileOrDirName?.getPointer(this), dwFlags) }

fun DelNodeRunDLL32W(hwnd: CPointer<*>?, hInstance: CPointer<*>?, pszParms: CPointer<*>?, nShow: Int): Int = proc(procs, 178, "ADVPACK.dll", "DelNodeRunDLL32W").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hwnd), address(hInstance), address(pszParms), nShow)

fun DelNodeRunDLL32W(hwnd: CValuesRef<*>?, hInstance: CValuesRef<*>?, pszParms: CValuesRef<*>?, nShow: Int): Int = memScoped { DelNodeRunDLL32W(hwnd?.getPointer(this), hInstance?.getPointer(this), pszParms?.getPointer(this), nShow) }

fun OpenINFEngineA(pszInfFilename: CPointer<*>?, pszInstallSection: CPointer<*>?, dwFlags: UInt, phInf: CPointer<*>?, pvReserved: CPointer<*>?): Int = proc(procs, 179, "ADVPACK.dll", "OpenINFEngineA").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(pszInfFilename), address(pszInstallSection), dwFlags.toInt(), address(phInf), address(pvReserved))

fun OpenINFEngineA(pszInfFilename: CValuesRef<*>?, pszInstallSection: CValuesRef<*>?, dwFlags: UInt, phInf: CValuesRef<*>?, pvReserved: CValuesRef<*>?): Int = memScoped { OpenINFEngineA(pszInfFilename?.getPointer(this), pszInstallSection?.getPointer(this), dwFlags, phInf?.getPointer(this), pvReserved?.getPointer(this)) }

fun OpenINFEngineW(pszInfFilename: CPointer<*>?, pszInstallSection: CPointer<*>?, dwFlags: UInt, phInf: CPointer<*>?, pvReserved: CPointer<*>?): Int = proc(procs, 180, "ADVPACK.dll", "OpenINFEngineW").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(pszInfFilename), address(pszInstallSection), dwFlags.toInt(), address(phInf), address(pvReserved))

fun OpenINFEngineW(pszInfFilename: CValuesRef<*>?, pszInstallSection: CValuesRef<*>?, dwFlags: UInt, phInf: CValuesRef<*>?, pvReserved: CValuesRef<*>?): Int = memScoped { OpenINFEngineW(pszInfFilename?.getPointer(this), pszInstallSection?.getPointer(this), dwFlags, phInf?.getPointer(this), pvReserved?.getPointer(this)) }

fun TranslateInfStringExA(hInf: CPointer<*>?, pszInfFilename: CPointer<*>?, pszTranslateSection: CPointer<*>?, pszTranslateKey: CPointer<*>?, pszBuffer: CPointer<*>?, dwBufferSize: UInt, pdwRequiredSize: CPointer<*>?, pvReserved: CPointer<*>?): Int = proc(procs, 181, "ADVPACK.dll", "TranslateInfStringExA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(hInf), address(pszInfFilename), address(pszTranslateSection), address(pszTranslateKey), address(pszBuffer), dwBufferSize.toInt(), address(pdwRequiredSize), address(pvReserved))

fun TranslateInfStringExA(hInf: CValuesRef<*>?, pszInfFilename: CValuesRef<*>?, pszTranslateSection: CValuesRef<*>?, pszTranslateKey: CValuesRef<*>?, pszBuffer: CValuesRef<*>?, dwBufferSize: UInt, pdwRequiredSize: CValuesRef<*>?, pvReserved: CValuesRef<*>?): Int = memScoped { TranslateInfStringExA(hInf?.getPointer(this), pszInfFilename?.getPointer(this), pszTranslateSection?.getPointer(this), pszTranslateKey?.getPointer(this), pszBuffer?.getPointer(this), dwBufferSize, pdwRequiredSize?.getPointer(this), pvReserved?.getPointer(this)) }

fun TranslateInfStringExW(hInf: CPointer<*>?, pszInfFilename: CPointer<*>?, pszTranslateSection: CPointer<*>?, pszTranslateKey: CPointer<*>?, pszBuffer: CPointer<*>?, dwBufferSize: UInt, pdwRequiredSize: CPointer<*>?, pvReserved: CPointer<*>?): Int = proc(procs, 182, "ADVPACK.dll", "TranslateInfStringExW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(hInf), address(pszInfFilename), address(pszTranslateSection), address(pszTranslateKey), address(pszBuffer), dwBufferSize.toInt(), address(pdwRequiredSize), address(pvReserved))

fun TranslateInfStringExW(hInf: CValuesRef<*>?, pszInfFilename: CValuesRef<*>?, pszTranslateSection: CValuesRef<*>?, pszTranslateKey: CValuesRef<*>?, pszBuffer: CValuesRef<*>?, dwBufferSize: UInt, pdwRequiredSize: CValuesRef<*>?, pvReserved: CValuesRef<*>?): Int = memScoped { TranslateInfStringExW(hInf?.getPointer(this), pszInfFilename?.getPointer(this), pszTranslateSection?.getPointer(this), pszTranslateKey?.getPointer(this), pszBuffer?.getPointer(this), dwBufferSize, pdwRequiredSize?.getPointer(this), pvReserved?.getPointer(this)) }

fun CloseINFEngine(hInf: CPointer<*>?): Int = proc(procs, 183, "ADVPACK.dll", "CloseINFEngine").toCPointer<CFunction<(Long) -> Int>>()!!(address(hInf))

fun CloseINFEngine(hInf: CValuesRef<*>?): Int = memScoped { CloseINFEngine(hInf?.getPointer(this)) }

fun ExtractFilesA(pszCabName: CPointer<*>?, pszExpandDir: CPointer<*>?, dwFlags: UInt, pszFileList: CPointer<*>?, lpReserved: CPointer<*>?, dwReserved: UInt): Int = proc(procs, 184, "ADVPACK.dll", "ExtractFilesA").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int) -> Int>>()!!(address(pszCabName), address(pszExpandDir), dwFlags.toInt(), address(pszFileList), address(lpReserved), dwReserved.toInt())

fun ExtractFilesA(pszCabName: CValuesRef<*>?, pszExpandDir: CValuesRef<*>?, dwFlags: UInt, pszFileList: CValuesRef<*>?, lpReserved: CValuesRef<*>?, dwReserved: UInt): Int = memScoped { ExtractFilesA(pszCabName?.getPointer(this), pszExpandDir?.getPointer(this), dwFlags, pszFileList?.getPointer(this), lpReserved?.getPointer(this), dwReserved) }

fun ExtractFilesW(pszCabName: CPointer<*>?, pszExpandDir: CPointer<*>?, dwFlags: UInt, pszFileList: CPointer<*>?, lpReserved: CPointer<*>?, dwReserved: UInt): Int = proc(procs, 185, "ADVPACK.dll", "ExtractFilesW").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int) -> Int>>()!!(address(pszCabName), address(pszExpandDir), dwFlags.toInt(), address(pszFileList), address(lpReserved), dwReserved.toInt())

fun ExtractFilesW(pszCabName: CValuesRef<*>?, pszExpandDir: CValuesRef<*>?, dwFlags: UInt, pszFileList: CValuesRef<*>?, lpReserved: CValuesRef<*>?, dwReserved: UInt): Int = memScoped { ExtractFilesW(pszCabName?.getPointer(this), pszExpandDir?.getPointer(this), dwFlags, pszFileList?.getPointer(this), lpReserved?.getPointer(this), dwReserved) }

fun LaunchINFSectionW(hwndOwner: CPointer<*>?, hInstance: CPointer<*>?, pszParams: CPointer<*>?, nShow: Int): Int = proc(procs, 186, "ADVPACK.dll", "LaunchINFSectionW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hwndOwner), address(hInstance), address(pszParams), nShow)

fun LaunchINFSectionW(hwndOwner: CValuesRef<*>?, hInstance: CValuesRef<*>?, pszParams: CValuesRef<*>?, nShow: Int): Int = memScoped { LaunchINFSectionW(hwndOwner?.getPointer(this), hInstance?.getPointer(this), pszParams?.getPointer(this), nShow) }

fun UserInstStubWrapperA(hwnd: CPointer<*>?, hInstance: CPointer<*>?, pszParms: CPointer<*>?, nShow: Int): Int = proc(procs, 187, "ADVPACK.dll", "UserInstStubWrapperA").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hwnd), address(hInstance), address(pszParms), nShow)

fun UserInstStubWrapperA(hwnd: CValuesRef<*>?, hInstance: CValuesRef<*>?, pszParms: CValuesRef<*>?, nShow: Int): Int = memScoped { UserInstStubWrapperA(hwnd?.getPointer(this), hInstance?.getPointer(this), pszParms?.getPointer(this), nShow) }

fun UserInstStubWrapperW(hwnd: CPointer<*>?, hInstance: CPointer<*>?, pszParms: CPointer<*>?, nShow: Int): Int = proc(procs, 188, "ADVPACK.dll", "UserInstStubWrapperW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hwnd), address(hInstance), address(pszParms), nShow)

fun UserInstStubWrapperW(hwnd: CValuesRef<*>?, hInstance: CValuesRef<*>?, pszParms: CValuesRef<*>?, nShow: Int): Int = memScoped { UserInstStubWrapperW(hwnd?.getPointer(this), hInstance?.getPointer(this), pszParms?.getPointer(this), nShow) }

fun UserUnInstStubWrapperA(hwnd: CPointer<*>?, hInstance: CPointer<*>?, pszParms: CPointer<*>?, nShow: Int): Int = proc(procs, 189, "ADVPACK.dll", "UserUnInstStubWrapperA").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hwnd), address(hInstance), address(pszParms), nShow)

fun UserUnInstStubWrapperA(hwnd: CValuesRef<*>?, hInstance: CValuesRef<*>?, pszParms: CValuesRef<*>?, nShow: Int): Int = memScoped { UserUnInstStubWrapperA(hwnd?.getPointer(this), hInstance?.getPointer(this), pszParms?.getPointer(this), nShow) }

fun UserUnInstStubWrapperW(hwnd: CPointer<*>?, hInstance: CPointer<*>?, pszParms: CPointer<*>?, nShow: Int): Int = proc(procs, 190, "ADVPACK.dll", "UserUnInstStubWrapperW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hwnd), address(hInstance), address(pszParms), nShow)

fun UserUnInstStubWrapperW(hwnd: CValuesRef<*>?, hInstance: CValuesRef<*>?, pszParms: CValuesRef<*>?, nShow: Int): Int = memScoped { UserUnInstStubWrapperW(hwnd?.getPointer(this), hInstance?.getPointer(this), pszParms?.getPointer(this), nShow) }

fun SetPerUserSecValuesA(pPerUser: CPointer<*>?): Int = proc(procs, 191, "ADVPACK.dll", "SetPerUserSecValuesA").toCPointer<CFunction<(Long) -> Int>>()!!(address(pPerUser))

fun SetPerUserSecValuesA(pPerUser: CValuesRef<*>?): Int = memScoped { SetPerUserSecValuesA(pPerUser?.getPointer(this)) }

fun SetPerUserSecValuesW(pPerUser: CPointer<*>?): Int = proc(procs, 192, "ADVPACK.dll", "SetPerUserSecValuesW").toCPointer<CFunction<(Long) -> Int>>()!!(address(pPerUser))

fun SetPerUserSecValuesW(pPerUser: CValuesRef<*>?): Int = memScoped { SetPerUserSecValuesW(pPerUser?.getPointer(this)) }

fun SendIMEMessageExA(param0: CPointer<*>?, param1: Long): Long = proc(procs, 193, "USER32.dll", "SendIMEMessageExA").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(param0), param1)

fun SendIMEMessageExA(param0: CValuesRef<*>?, param1: Long): Long = memScoped { SendIMEMessageExA(param0?.getPointer(this), param1) }

fun SendIMEMessageExW(param0: CPointer<*>?, param1: Long): Long = proc(procs, 194, "USER32.dll", "SendIMEMessageExW").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(param0), param1)

fun SendIMEMessageExW(param0: CValuesRef<*>?, param1: Long): Long = memScoped { SendIMEMessageExW(param0?.getPointer(this), param1) }

fun IMPGetIMEA(param0: CPointer<*>?, param1: CPointer<*>?): Int = proc(procs, 195, "USER32.dll", "IMPGetIMEA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(param0), address(param1))

fun IMPGetIMEA(param0: CValuesRef<*>?, param1: CValuesRef<*>?): Int = memScoped { IMPGetIMEA(param0?.getPointer(this), param1?.getPointer(this)) }

fun IMPGetIMEW(param0: CPointer<*>?, param1: CPointer<*>?): Int = proc(procs, 196, "USER32.dll", "IMPGetIMEW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(param0), address(param1))

fun IMPGetIMEW(param0: CValuesRef<*>?, param1: CValuesRef<*>?): Int = memScoped { IMPGetIMEW(param0?.getPointer(this), param1?.getPointer(this)) }

fun IMPQueryIMEA(param0: CPointer<*>?): Int = proc(procs, 197, "USER32.dll", "IMPQueryIMEA").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0))

fun IMPQueryIMEA(param0: CValuesRef<*>?): Int = memScoped { IMPQueryIMEA(param0?.getPointer(this)) }

fun IMPQueryIMEW(param0: CPointer<*>?): Int = proc(procs, 198, "USER32.dll", "IMPQueryIMEW").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0))

fun IMPQueryIMEW(param0: CValuesRef<*>?): Int = memScoped { IMPQueryIMEW(param0?.getPointer(this)) }

fun IMPSetIMEA(param0: CPointer<*>?, param1: CPointer<*>?): Int = proc(procs, 199, "USER32.dll", "IMPSetIMEA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(param0), address(param1))

fun IMPSetIMEA(param0: CValuesRef<*>?, param1: CValuesRef<*>?): Int = memScoped { IMPSetIMEA(param0?.getPointer(this), param1?.getPointer(this)) }

fun IMPSetIMEW(param0: CPointer<*>?, param1: CPointer<*>?): Int = proc(procs, 200, "USER32.dll", "IMPSetIMEW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(param0), address(param1))

fun IMPSetIMEW(param0: CValuesRef<*>?, param1: CValuesRef<*>?): Int = memScoped { IMPSetIMEW(param0?.getPointer(this), param1?.getPointer(this)) }

fun WINNLSGetIMEHotkey(param0: CPointer<*>?): UInt = proc(procs, 201, "USER32.dll", "WINNLSGetIMEHotkey").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0)).toUInt()

fun WINNLSGetIMEHotkey(param0: CValuesRef<*>?): UInt = memScoped { WINNLSGetIMEHotkey(param0?.getPointer(this)) }

fun WINNLSEnableIME(param0: CPointer<*>?, param1: Int): Int = proc(procs, 202, "USER32.dll", "WINNLSEnableIME").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(param0), param1)

fun WINNLSEnableIME(param0: CValuesRef<*>?, param1: Int): Int = memScoped { WINNLSEnableIME(param0?.getPointer(this), param1) }

fun WINNLSGetEnableStatus(param0: CPointer<*>?): Int = proc(procs, 203, "USER32.dll", "WINNLSGetEnableStatus").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0))

fun WINNLSGetEnableStatus(param0: CValuesRef<*>?): Int = memScoped { WINNLSGetEnableStatus(param0?.getPointer(this)) }

fun ApphelpCheckShellObject(ObjectCLSID: CPointer<*>?, bShimIfNecessary: Int, pullFlags: CPointer<*>?): Int = proc(procs, 204, "APPHELP.dll", "ApphelpCheckShellObject").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(ObjectCLSID), bShimIfNecessary, address(pullFlags))

fun ApphelpCheckShellObject(ObjectCLSID: CValuesRef<*>?, bShimIfNecessary: Int, pullFlags: CValuesRef<*>?): Int = memScoped { ApphelpCheckShellObject(ObjectCLSID?.getPointer(this), bShimIfNecessary, pullFlags?.getPointer(this)) }

fun WldpGetLockdownPolicy(hostInformation: CPointer<*>?, lockdownState: CPointer<*>?, lockdownFlags: UInt): Int = proc(procs, 205, "Wldp.dll", "WldpGetLockdownPolicy").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hostInformation), address(lockdownState), lockdownFlags.toInt())

fun WldpGetLockdownPolicy(hostInformation: CValuesRef<*>?, lockdownState: CValuesRef<*>?, lockdownFlags: UInt): Int = memScoped { WldpGetLockdownPolicy(hostInformation?.getPointer(this), lockdownState?.getPointer(this), lockdownFlags) }

fun WldpIsClassInApprovedList(classID: CPointer<*>?, hostInformation: CPointer<*>?, isApproved: CPointer<*>?, optionalFlags: UInt): Int = proc(procs, 206, "Wldp.dll", "WldpIsClassInApprovedList").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(classID), address(hostInformation), address(isApproved), optionalFlags.toInt())

fun WldpIsClassInApprovedList(classID: CValuesRef<*>?, hostInformation: CValuesRef<*>?, isApproved: CValuesRef<*>?, optionalFlags: UInt): Int = memScoped { WldpIsClassInApprovedList(classID?.getPointer(this), hostInformation?.getPointer(this), isApproved?.getPointer(this), optionalFlags) }

fun WldpQuerySecurityPolicy(providerName: CPointer<*>?, keyName: CPointer<*>?, valueName: CPointer<*>?, valueType: CPointer<*>?, valueAddress: CPointer<*>?, valueSize: CPointer<*>?): Int = proc(procs, 207, "Wldp.dll", "WldpQuerySecurityPolicy").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(providerName), address(keyName), address(valueName), address(valueType), address(valueAddress), address(valueSize))

fun WldpQuerySecurityPolicy(providerName: CValuesRef<*>?, keyName: CValuesRef<*>?, valueName: CValuesRef<*>?, valueType: CValuesRef<*>?, valueAddress: CValuesRef<*>?, valueSize: CValuesRef<*>?): Int = memScoped { WldpQuerySecurityPolicy(providerName?.getPointer(this), keyName?.getPointer(this), valueName?.getPointer(this), valueType?.getPointer(this), valueAddress?.getPointer(this), valueSize?.getPointer(this)) }

fun WldpSetDynamicCodeTrust(fileHandle: CPointer<*>?): Int = proc(procs, 208, "Wldp.dll", "WldpSetDynamicCodeTrust").toCPointer<CFunction<(Long) -> Int>>()!!(address(fileHandle))

fun WldpSetDynamicCodeTrust(fileHandle: CValuesRef<*>?): Int = memScoped { WldpSetDynamicCodeTrust(fileHandle?.getPointer(this)) }

fun WldpIsDynamicCodePolicyEnabled(isEnabled: CPointer<*>?): Int = proc(procs, 209, "Wldp.dll", "WldpIsDynamicCodePolicyEnabled").toCPointer<CFunction<(Long) -> Int>>()!!(address(isEnabled))

fun WldpIsDynamicCodePolicyEnabled(isEnabled: CValuesRef<*>?): Int = memScoped { WldpIsDynamicCodePolicyEnabled(isEnabled?.getPointer(this)) }

fun WldpQueryDynamicCodeTrust(fileHandle: CPointer<*>?, baseImage: CPointer<*>?, imageSize: UInt): Int = proc(procs, 210, "Wldp.dll", "WldpQueryDynamicCodeTrust").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(fileHandle), address(baseImage), imageSize.toInt())

fun WldpQueryDynamicCodeTrust(fileHandle: CValuesRef<*>?, baseImage: CValuesRef<*>?, imageSize: UInt): Int = memScoped { WldpQueryDynamicCodeTrust(fileHandle?.getPointer(this), baseImage?.getPointer(this), imageSize) }

fun WldpQueryWindowsLockdownMode(lockdownMode: CPointer<*>?): Int = proc(procs, 211, "Wldp.dll", "WldpQueryWindowsLockdownMode").toCPointer<CFunction<(Long) -> Int>>()!!(address(lockdownMode))

fun WldpQueryWindowsLockdownMode(lockdownMode: CValuesRef<*>?): Int = memScoped { WldpQueryWindowsLockdownMode(lockdownMode?.getPointer(this)) }

fun WldpQueryDeviceSecurityInformation(information: CPointer<*>?, informationLength: UInt, returnLength: CPointer<*>?): Int = proc(procs, 212, "Wldp.dll", "WldpQueryDeviceSecurityInformation").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(information), informationLength.toInt(), address(returnLength))

fun WldpQueryDeviceSecurityInformation(information: CValuesRef<*>?, informationLength: UInt, returnLength: CValuesRef<*>?): Int = memScoped { WldpQueryDeviceSecurityInformation(information?.getPointer(this), informationLength, returnLength?.getPointer(this)) }

fun WldpQueryWindowsLockdownRestriction(LockdownRestriction: CPointer<*>?): Int = proc(procs, 213, "Wldp.dll", "WldpQueryWindowsLockdownRestriction").toCPointer<CFunction<(Long) -> Int>>()!!(address(LockdownRestriction))

fun WldpQueryWindowsLockdownRestriction(LockdownRestriction: CValuesRef<*>?): Int = memScoped { WldpQueryWindowsLockdownRestriction(LockdownRestriction?.getPointer(this)) }

fun WldpSetWindowsLockdownRestriction(LockdownRestriction: Int): Int = proc(procs, 214, "Wldp.dll", "WldpSetWindowsLockdownRestriction").toCPointer<CFunction<(Int) -> Int>>()!!(LockdownRestriction)

fun WldpIsAppApprovedByPolicy(PackageFamilyName: CPointer<*>?, PackageVersion: ULong): Int = proc(procs, 215, "Wldp.dll", "WldpIsAppApprovedByPolicy").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(PackageFamilyName), PackageVersion.toLong())

fun WldpIsAppApprovedByPolicy(PackageFamilyName: CValuesRef<*>?, PackageVersion: ULong): Int = memScoped { WldpIsAppApprovedByPolicy(PackageFamilyName?.getPointer(this), PackageVersion) }

fun WldpQueryPolicySettingEnabled(Setting: Int, Enabled: CPointer<*>?): Int = proc(procs, 216, "Wldp.dll", "WldpQueryPolicySettingEnabled").toCPointer<CFunction<(Int, Long) -> Int>>()!!(Setting, address(Enabled))

fun WldpQueryPolicySettingEnabled(Setting: Int, Enabled: CValuesRef<*>?): Int = memScoped { WldpQueryPolicySettingEnabled(Setting, Enabled?.getPointer(this)) }

fun WldpQueryPolicySettingEnabled2(SettingString: CPointer<*>?, Enabled: CPointer<*>?): Int = proc(procs, 217, "Wldp.dll", "WldpQueryPolicySettingEnabled2").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(SettingString), address(Enabled))

fun WldpQueryPolicySettingEnabled2(SettingString: CValuesRef<*>?, Enabled: CValuesRef<*>?): Int = memScoped { WldpQueryPolicySettingEnabled2(SettingString?.getPointer(this), Enabled?.getPointer(this)) }

fun WldpIsWcosProductionConfiguration(IsProductionConfiguration: CPointer<*>?): Int = proc(procs, 218, "Wldp.dll", "WldpIsWcosProductionConfiguration").toCPointer<CFunction<(Long) -> Int>>()!!(address(IsProductionConfiguration))

fun WldpIsWcosProductionConfiguration(IsProductionConfiguration: CValuesRef<*>?): Int = memScoped { WldpIsWcosProductionConfiguration(IsProductionConfiguration?.getPointer(this)) }

fun WldpResetWcosProductionConfiguration(): Int = proc(procs, 219, "Wldp.dll", "WldpResetWcosProductionConfiguration").toCPointer<CFunction<() -> Int>>()!!()

fun WldpIsProductionConfiguration(IsProductionConfiguration: CPointer<*>?): Int = proc(procs, 220, "Wldp.dll", "WldpIsProductionConfiguration").toCPointer<CFunction<(Long) -> Int>>()!!(address(IsProductionConfiguration))

fun WldpIsProductionConfiguration(IsProductionConfiguration: CValuesRef<*>?): Int = memScoped { WldpIsProductionConfiguration(IsProductionConfiguration?.getPointer(this)) }

fun WldpResetProductionConfiguration(): Int = proc(procs, 221, "Wldp.dll", "WldpResetProductionConfiguration").toCPointer<CFunction<() -> Int>>()!!()

fun WldpCanExecuteFile(host: CPointer<*>?, options: Int, fileHandle: CPointer<*>?, auditInfo: CPointer<*>?, result: CPointer<*>?): Int = proc(procs, 222, "Wldp.dll", "WldpCanExecuteFile").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(host), options, address(fileHandle), address(auditInfo), address(result))

fun WldpCanExecuteFile(host: CValuesRef<*>?, options: Int, fileHandle: CValuesRef<*>?, auditInfo: CValuesRef<*>?, result: CValuesRef<*>?): Int = memScoped { WldpCanExecuteFile(host?.getPointer(this), options, fileHandle?.getPointer(this), auditInfo?.getPointer(this), result?.getPointer(this)) }

fun WldpCanExecuteBuffer(host: CPointer<*>?, options: Int, buffer: CPointer<*>?, bufferSize: UInt, auditInfo: CPointer<*>?, result: CPointer<*>?): Int = proc(procs, 223, "Wldp.dll", "WldpCanExecuteBuffer").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(host), options, address(buffer), bufferSize.toInt(), address(auditInfo), address(result))

fun WldpCanExecuteBuffer(host: CValuesRef<*>?, options: Int, buffer: CValuesRef<*>?, bufferSize: UInt, auditInfo: CValuesRef<*>?, result: CValuesRef<*>?): Int = memScoped { WldpCanExecuteBuffer(host?.getPointer(this), options, buffer?.getPointer(this), bufferSize, auditInfo?.getPointer(this), result?.getPointer(this)) }

fun WldpCanExecuteStream(host: CPointer<*>?, options: Int, stream: CPointer<*>?, auditInfo: CPointer<*>?, result: CPointer<*>?): Int = proc(procs, 224, "Wldp.dll", "WldpCanExecuteStream").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(host), options, address(stream), address(auditInfo), address(result))

fun WldpCanExecuteStream(host: CValuesRef<*>?, options: Int, stream: CValuesRef<*>?, auditInfo: CValuesRef<*>?, result: CValuesRef<*>?): Int = memScoped { WldpCanExecuteStream(host?.getPointer(this), options, stream?.getPointer(this), auditInfo?.getPointer(this), result?.getPointer(this)) }

fun WldpCanExecuteFileFromDetachedSignature(host: CPointer<*>?, options: Int, contentFileHandle: CPointer<*>?, signatureFileHandle: CPointer<*>?, auditInfo: CPointer<*>?, result: CPointer<*>?): Int = proc(procs, 225, "Wldp.dll", "WldpCanExecuteFileFromDetachedSignature").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(host), options, address(contentFileHandle), address(signatureFileHandle), address(auditInfo), address(result))

fun WldpCanExecuteFileFromDetachedSignature(host: CValuesRef<*>?, options: Int, contentFileHandle: CValuesRef<*>?, signatureFileHandle: CValuesRef<*>?, auditInfo: CValuesRef<*>?, result: CValuesRef<*>?): Int = memScoped { WldpCanExecuteFileFromDetachedSignature(host?.getPointer(this), options, contentFileHandle?.getPointer(this), signatureFileHandle?.getPointer(this), auditInfo?.getPointer(this), result?.getPointer(this)) }

fun WldpGetApplicationSettingBoolean(id: CPointer<*>?, setting: CPointer<*>?, result: CPointer<*>?): Int = proc(procs, 226, "Wldp.dll", "WldpGetApplicationSettingBoolean").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(id), address(setting), address(result))

fun WldpGetApplicationSettingBoolean(id: CValuesRef<*>?, setting: CValuesRef<*>?, result: CValuesRef<*>?): Int = memScoped { WldpGetApplicationSettingBoolean(id?.getPointer(this), setting?.getPointer(this), result?.getPointer(this)) }

fun WldpGetApplicationSettingStringList(id: CPointer<*>?, setting: CPointer<*>?, dataCount: ULong, requiredCount: CPointer<*>?, result: CPointer<*>?): Int = proc(procs, 227, "Wldp.dll", "WldpGetApplicationSettingStringList").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(id), address(setting), dataCount.toLong(), address(requiredCount), address(result))

fun WldpGetApplicationSettingStringList(id: CValuesRef<*>?, setting: CValuesRef<*>?, dataCount: ULong, requiredCount: CValuesRef<*>?, result: CValuesRef<*>?): Int = memScoped { WldpGetApplicationSettingStringList(id?.getPointer(this), setting?.getPointer(this), dataCount, requiredCount?.getPointer(this), result?.getPointer(this)) }

fun WldpGetApplicationSettingStringSet(id: CPointer<*>?, setting: CPointer<*>?, dataCount: ULong, requiredCount: CPointer<*>?, result: CPointer<*>?): Int = proc(procs, 228, "Wldp.dll", "WldpGetApplicationSettingStringSet").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(id), address(setting), dataCount.toLong(), address(requiredCount), address(result))

fun WldpGetApplicationSettingStringSet(id: CValuesRef<*>?, setting: CValuesRef<*>?, dataCount: ULong, requiredCount: CValuesRef<*>?, result: CValuesRef<*>?): Int = memScoped { WldpGetApplicationSettingStringSet(id?.getPointer(this), setting?.getPointer(this), dataCount, requiredCount?.getPointer(this), result?.getPointer(this)) }

class CABINFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(288, 8)

    var pszCab: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pszInf: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszSection: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    val szSrcPath: CPointer<ByteVar> get() = arrayMemberAt(24L)
    var dwFlags: UInt
        get() = memberAt<UIntVar>(284L).value
        set(value) {
            memberAt<UIntVar>(284L).value = value
        }
}

class CABINFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(552, 8)

    var pszCab: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pszInf: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszSection: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    val szSrcPath: CPointer<UShortVar> get() = arrayMemberAt(24L)
    var dwFlags: UInt
        get() = memberAt<UIntVar>(544L).value
        set(value) {
            memberAt<UIntVar>(544L).value = value
        }
}

class CLIENT_ID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var UniqueProcess: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var UniqueThread: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CUSTOM_SYSTEM_EVENT_TRIGGER_CONFIG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var TriggerId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

val CameraUIControl: CValue<GUID> get() = guidOf(0x16d5a2beu, 0xb1c5u, 0x47b3u, 0x8eaeccbcf452c7e8uL)

typealias CameraUIControlCaptureMode = Int

const val PhotoOrVideo: Int = 0

const val Photo: Int = 1

const val Video: Int = 2

typealias CameraUIControlLinearSelectionMode = Int

const val Single: Int = 0

const val Multiple: Int = 1

typealias CameraUIControlMode = Int

const val Browse: Int = 0

const val Linear: Int = 1

typealias CameraUIControlPhotoFormat = Int

const val Jpeg: Int = 0

const val Png: Int = 1

const val JpegXR: Int = 2

typealias CameraUIControlVideoFormat = Int

const val Mp4: Int = 0

const val Wmv: Int = 1

typealias CameraUIControlViewType = Int

const val SingleItem: Int = 0

const val ItemList: Int = 1

class DATETIME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 2)

    var year: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var month: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var day: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var hour: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var min: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var sec: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
}

class DCICMD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var dwCommand: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwParam1: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwParam2: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwVersion: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class DCICREATEINPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    val cmd: DCICMD get() = memberAt(0L)
    var dwCompression: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val dwMask: CPointer<UIntVar> get() = arrayMemberAt(24L)
    var dwWidth: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var dwHeight: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwDCICaps: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var dwBitCount: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var lpSurface: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class DCIENUMINPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    val cmd: DCICMD get() = memberAt(0L)
    val rSrc: platform.windows.RECT get() = memberAt(20L)
    val rDst: platform.windows.RECT get() = memberAt(36L)
    var EnumCallback: Long
        get() = memberAt<LongVar>(56L).value
        set(value) {
            memberAt<LongVar>(56L).value = value
        }
    var lpContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class DCIOFFSCREEN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    val dciInfo: DCISURFACEINFO get() = memberAt(0L)
    var Draw: Long
        get() = memberAt<LongVar>(88L).value
        set(value) {
            memberAt<LongVar>(88L).value = value
        }
    var SetClipList: Long
        get() = memberAt<LongVar>(96L).value
        set(value) {
            memberAt<LongVar>(96L).value = value
        }
    var SetDestination: Long
        get() = memberAt<LongVar>(104L).value
        set(value) {
            memberAt<LongVar>(104L).value = value
        }
}

class DCIOVERLAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    val dciInfo: DCISURFACEINFO get() = memberAt(0L)
    var dwChromakeyValue: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var dwChromakeyMask: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
}

class DCISURFACEINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwDCICaps: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwCompression: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val dwMask: CPointer<UIntVar> get() = arrayMemberAt(12L)
    var dwWidth: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwHeight: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var lStride: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var dwBitCount: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var dwOffSurface: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var wSelSurface: UShort
        get() = memberAt<UShortVar>(48L).value
        set(value) {
            memberAt<UShortVar>(48L).value = value
        }
    var wReserved: UShort
        get() = memberAt<UShortVar>(50L).value
        set(value) {
            memberAt<UShortVar>(50L).value = value
        }
    var dwReserved1: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var dwReserved2: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var dwReserved3: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var BeginAccess: Long
        get() = memberAt<LongVar>(64L).value
        set(value) {
            memberAt<LongVar>(64L).value = value
        }
    var EndAccess: Long
        get() = memberAt<LongVar>(72L).value
        set(value) {
            memberAt<LongVar>(72L).value = value
        }
    var DestroySurface: Long
        get() = memberAt<LongVar>(80L).value
        set(value) {
            memberAt<LongVar>(80L).value = value
        }
}

typealias DECISION_LOCATION = Int

const val DECISION_LOCATION_REFRESH_GLOBAL_DATA: Int = 0

const val DECISION_LOCATION_PARAMETER_VALIDATION: Int = 1

const val DECISION_LOCATION_AUDIT: Int = 2

const val DECISION_LOCATION_FAILED_CONVERT_GUID: Int = 3

const val DECISION_LOCATION_ENTERPRISE_DEFINED_CLASS_ID: Int = 4

const val DECISION_LOCATION_GLOBAL_BUILT_IN_LIST: Int = 5

const val DECISION_LOCATION_PROVIDER_BUILT_IN_LIST: Int = 6

const val DECISION_LOCATION_ENFORCE_STATE_LIST: Int = 7

const val DECISION_LOCATION_NOT_FOUND: Int = 8

const val DECISION_LOCATION_UNKNOWN: Int = 9

class DELAYLOAD_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var DelayloadDescriptor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ThunkAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var TargetDllName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val TargetApiDescriptor: DELAYLOAD_PROC_DESCRIPTOR get() = memberAt(32L)
    var TargetModuleBase: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var Unused: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var LastError: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
}

class DELAYLOAD_PROC_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Description_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var Name: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var Ordinal: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var ImportDescribedByName: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Description: _Description_e__Union get() = memberAt(8L)
}

val DefaultBrowserSyncSettings: CValue<GUID> get() = guidOf(0x3ac83423u, 0x3112u, 0x4aa6u, 0x9b5b1feb23d0c5f9uL)

val EditionUpgradeBroker: CValue<GUID> get() = guidOf(0xc4270827u, 0x4f39u, 0x45dfu, 0x928812ff6b85a921uL)

val EditionUpgradeHelper: CValue<GUID> get() = guidOf(0x1776df3u, 0xb9afu, 0x4e50u, 0x9b1c56e93116d704uL)

typealias FEATURE_CHANGE_TIME = Int

const val FEATURE_CHANGE_TIME_READ: Int = 0

const val FEATURE_CHANGE_TIME_MODULE_RELOAD: Int = 1

const val FEATURE_CHANGE_TIME_SESSION: Int = 2

const val FEATURE_CHANGE_TIME_REBOOT: Int = 3

typealias FEATURE_ENABLED_STATE = Int

const val FEATURE_ENABLED_STATE_DEFAULT: Int = 0

const val FEATURE_ENABLED_STATE_DISABLED: Int = 1

const val FEATURE_ENABLED_STATE_ENABLED: Int = 2

class FEATURE_ERROR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    var hr: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var lineNumber: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var file: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var process: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var module: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var callerReturnAddressOffset: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var callerModule: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var message: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var originLineNumber: UShort
        get() = memberAt<UShortVar>(56L).value
        set(value) {
            memberAt<UShortVar>(56L).value = value
        }
    var originFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var originModule: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var originCallerReturnAddressOffset: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var originCallerModule: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var originName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
}

typealias FEATURE_STATE_CHANGE_SUBSCRIPTION = COpaquePointer?

typealias HWINWATCH = COpaquePointer?

class HW_PROFILE_INFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(124, 4)

    var dwDockInfo: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val szHwProfileGuid: CPointer<ByteVar> get() = arrayMemberAt(4L)
    val szHwProfileName: CPointer<ByteVar> get() = arrayMemberAt(43L)
}

class HW_PROFILE_INFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(244, 4)

    var dwDockInfo: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val szHwProfileGuid: CPointer<UShortVar> get() = arrayMemberAt(4L)
    val szHwProfileName: CPointer<UShortVar> get() = arrayMemberAt(82L)
}

private fun abiICameraUIControl_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: Int, a4: Int, a5: Int, a6: Int, a7: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, a3, a4, a5, a6, address(a7))

private fun abiICameraUIControl_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICameraUIControl_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICameraUIControl_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICameraUIControl_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICameraUIControl_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICameraUIControl_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICameraUIControl_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ICameraUIControl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Show(pWindow: CPointer<*>?, mode: Int, selectionMode: Int, captureMode: Int, photoFormat: Int, videoFormat: Int, bHasCloseButton: Int, pEventCallback: CPointer<*>?): Int = checkHresult(abiICameraUIControl_3(ptr, pWindow, mode, selectionMode, captureMode, photoFormat, videoFormat, bHasCloseButton, pEventCallback))
    fun Show(pWindow: CValuesRef<*>?, mode: Int, selectionMode: Int, captureMode: Int, photoFormat: Int, videoFormat: Int, bHasCloseButton: Int, pEventCallback: CValuesRef<*>?): Int = memScoped { Show(pWindow?.getPointer(this), mode, selectionMode, captureMode, photoFormat, videoFormat, bHasCloseButton, pEventCallback?.getPointer(this)) }
    fun Close(): Int = checkHresult(abiICameraUIControl_4(ptr))
    fun Suspend(pbDeferralRequired: CPointer<*>?): Int = checkHresult(abiICameraUIControl_5(ptr, pbDeferralRequired))
    fun Suspend(pbDeferralRequired: CValuesRef<*>?): Int = memScoped { Suspend(pbDeferralRequired?.getPointer(this)) }
    fun Resume(): Int = checkHresult(abiICameraUIControl_6(ptr))
    fun GetCurrentViewType(pViewType: CPointer<*>?): Int = checkHresult(abiICameraUIControl_7(ptr, pViewType))
    fun GetCurrentViewType(pViewType: CValuesRef<*>?): Int = memScoped { GetCurrentViewType(pViewType?.getPointer(this)) }
    fun GetActiveItem(pbstrActiveItemPath: CPointer<*>?): Int = checkHresult(abiICameraUIControl_8(ptr, pbstrActiveItemPath))
    fun GetActiveItem(pbstrActiveItemPath: CValuesRef<*>?): Int = memScoped { GetActiveItem(pbstrActiveItemPath?.getPointer(this)) }
    fun GetSelectedItems(ppSelectedItemPaths: CPointer<*>?): Int = checkHresult(abiICameraUIControl_9(ptr, ppSelectedItemPaths))
    fun GetSelectedItems(ppSelectedItemPaths: CValuesRef<*>?): Int = memScoped { GetSelectedItems(ppSelectedItemPaths?.getPointer(this)) }
    fun RemoveCapturedItem(pszPath: CPointer<*>?): Int = checkHresult(abiICameraUIControl_10(ptr, pszPath))
    fun RemoveCapturedItem(pszPath: CValuesRef<*>?): Int = memScoped { RemoveCapturedItem(pszPath?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb8733adfu, 0x3d68u, 0x4b8fu, 0xbb08e28a0bed0376uL)
    }
}

interface ICameraUIControlImpl {
    fun Show(pWindow: COpaquePointer?, mode: Int, selectionMode: Int, captureMode: Int, photoFormat: Int, videoFormat: Int, bHasCloseButton: Int, pEventCallback: COpaquePointer?): Int
    fun Close(): Int
    fun Suspend(pbDeferralRequired: COpaquePointer?): Int
    fun Resume(): Int
    fun GetCurrentViewType(pViewType: COpaquePointer?): Int
    fun GetActiveItem(pbstrActiveItemPath: COpaquePointer?): Int
    fun GetSelectedItems(ppSelectedItemPaths: COpaquePointer?): Int
    fun RemoveCapturedItem(pszPath: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb8733adfu, 0x3d68u, 0x4b8fu, 0xbb08e28a0bed0376uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb8733adfu, 0x3d68u, 0x4b8fu, 0xbb08e28a0bed0376uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: Int, a4: Int, a5: Int, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as ICameraUIControlImpl).Show(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICameraUIControlImpl).Close() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICameraUIControlImpl).Suspend(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICameraUIControlImpl).Resume() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICameraUIControlImpl).GetCurrentViewType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICameraUIControlImpl).GetActiveItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICameraUIControlImpl).GetSelectedItems(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICameraUIControlImpl).RemoveCapturedItem(a0) } },
            ))
        }
    }
}

private fun abiICameraUIControlEventCallback_3(self: COpaquePointer?): Unit = method(self, 3).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiICameraUIControlEventCallback_4(self: COpaquePointer?): Unit = method(self, 4).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiICameraUIControlEventCallback_5(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 5).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiICameraUIControlEventCallback_6(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 6).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiICameraUIControlEventCallback_7(self: COpaquePointer?): Unit = method(self, 7).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

open class ICameraUIControlEventCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnStartupComplete(): Unit = abiICameraUIControlEventCallback_3(ptr)
    fun OnSuspendComplete(): Unit = abiICameraUIControlEventCallback_4(ptr)
    fun OnItemCaptured(pszPath: CPointer<*>?): Unit = abiICameraUIControlEventCallback_5(ptr, pszPath)
    fun OnItemCaptured(pszPath: CValuesRef<*>?): Unit = memScoped { OnItemCaptured(pszPath?.getPointer(this)) }
    fun OnItemDeleted(pszPath: CPointer<*>?): Unit = abiICameraUIControlEventCallback_6(ptr, pszPath)
    fun OnItemDeleted(pszPath: CValuesRef<*>?): Unit = memScoped { OnItemDeleted(pszPath?.getPointer(this)) }
    fun OnClosed(): Unit = abiICameraUIControlEventCallback_7(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1bfa0c2cu, 0xfbcdu, 0x4776u, 0xbda488bf974e74f4uL)
    }
}

interface ICameraUIControlEventCallbackImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1bfa0c2cu, 0xfbcdu, 0x4776u, 0xbda488bf974e74f4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1bfa0c2cu, 0xfbcdu, 0x4776u, 0xbda488bf974e74f4uL)), listOf(
                null,
                null,
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiIClipServiceNotificationHelper_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IClipServiceNotificationHelper(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ShowToast(): Int = checkHresult(abiIClipServiceNotificationHelper_3(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc39948f0u, 0x6142u, 0x44fdu, 0x98cae1681a8d68b5uL)
    }
}

interface IClipServiceNotificationHelperImpl {
    fun ShowToast(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc39948f0u, 0x6142u, 0x44fdu, 0x98cae1681a8d68b5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc39948f0u, 0x6142u, 0x44fdu, 0x98cae1681a8d68b5uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IClipServiceNotificationHelperImpl).ShowToast() } },
            ))
        }
    }
}

private fun abiIContainerActivationHelper_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IContainerActivationHelper(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CanActivateClientVM(isAllowed: CPointer<*>?): Int = checkHresult(abiIContainerActivationHelper_3(ptr, isAllowed))
    fun CanActivateClientVM(isAllowed: CValuesRef<*>?): Int = memScoped { CanActivateClientVM(isAllowed?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb524f93fu, 0x80d5u, 0x4ec7u, 0xae9ed66e93ade1fauL)
    }
}

interface IContainerActivationHelperImpl {
    fun CanActivateClientVM(isAllowed: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb524f93fu, 0x80d5u, 0x4ec7u, 0xae9ed66e93ade1fauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb524f93fu, 0x80d5u, 0x4ec7u, 0xae9ed66e93ade1fauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContainerActivationHelperImpl).CanActivateClientVM(a0) } },
            ))
        }
    }
}

private fun abiIDefaultBrowserSyncSettings_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDefaultBrowserSyncSettings(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun IsEnabled(): Int = abiIDefaultBrowserSyncSettings_3(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7a27faadu, 0x5ae6u, 0x4255u, 0x9030c530936292e3uL)
    }
}

interface IDefaultBrowserSyncSettingsImpl {
    fun IsEnabled(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7a27faadu, 0x5ae6u, 0x4255u, 0x9030c530936292e3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7a27faadu, 0x5ae6u, 0x4255u, 0x9030c530936292e3uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDefaultBrowserSyncSettingsImpl).IsEnabled() } },
            ))
        }
    }
}

private fun abiIDeleteBrowsingHistory_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IDeleteBrowsingHistory(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun DeleteBrowsingHistory(dwFlags: UInt): Int = checkHresult(abiIDeleteBrowsingHistory_3(ptr, dwFlags))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcf38ed4bu, 0x2be7u, 0x4461u, 0x8b5e9a466dc82ae3uL)
    }
}

interface IDeleteBrowsingHistoryImpl {
    fun DeleteBrowsingHistory(dwFlags: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcf38ed4bu, 0x2be7u, 0x4461u, 0x8b5e9a466dc82ae3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcf38ed4bu, 0x2be7u, 0x4461u, 0x8b5e9a466dc82ae3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDeleteBrowsingHistoryImpl).DeleteBrowsingHistory(a0) } },
            ))
        }
    }
}

private fun abiIEditionUpgradeBroker_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEditionUpgradeBroker_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEditionUpgradeBroker_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEditionUpgradeBroker_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IEditionUpgradeBroker(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun InitializeParentWindow(parentHandle: UInt): Int = checkHresult(abiIEditionUpgradeBroker_3(ptr, parentHandle))
    fun UpdateOperatingSystem(parameter: CPointer<*>?): Int = checkHresult(abiIEditionUpgradeBroker_4(ptr, parameter))
    fun UpdateOperatingSystem(parameter: CValuesRef<*>?): Int = memScoped { UpdateOperatingSystem(parameter?.getPointer(this)) }
    fun ShowProductKeyUI(): Int = checkHresult(abiIEditionUpgradeBroker_5(ptr))
    fun CanUpgrade(): Int = checkHresult(abiIEditionUpgradeBroker_6(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xff19cbcfu, 0x9455u, 0x4937u, 0xb8726b7929a460afuL)
    }
}

interface IEditionUpgradeBrokerImpl {
    fun InitializeParentWindow(parentHandle: UInt): Int
    fun UpdateOperatingSystem(parameter: COpaquePointer?): Int
    fun ShowProductKeyUI(): Int
    fun CanUpgrade(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xff19cbcfu, 0x9455u, 0x4937u, 0xb8726b7929a460afuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xff19cbcfu, 0x9455u, 0x4937u, 0xb8726b7929a460afuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEditionUpgradeBrokerImpl).InitializeParentWindow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEditionUpgradeBrokerImpl).UpdateOperatingSystem(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEditionUpgradeBrokerImpl).ShowProductKeyUI() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEditionUpgradeBrokerImpl).CanUpgrade() } },
            ))
        }
    }
}

private fun abiIEditionUpgradeHelper_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEditionUpgradeHelper_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEditionUpgradeHelper_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEditionUpgradeHelper_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEditionUpgradeHelper_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEditionUpgradeHelper(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CanUpgrade(isAllowed: CPointer<*>?): Int = checkHresult(abiIEditionUpgradeHelper_3(ptr, isAllowed))
    fun CanUpgrade(isAllowed: CValuesRef<*>?): Int = memScoped { CanUpgrade(isAllowed?.getPointer(this)) }
    fun UpdateOperatingSystem(contentId: CPointer<*>?): Int = checkHresult(abiIEditionUpgradeHelper_4(ptr, contentId))
    fun UpdateOperatingSystem(contentId: CValuesRef<*>?): Int = memScoped { UpdateOperatingSystem(contentId?.getPointer(this)) }
    fun ShowProductKeyUI(): Int = checkHresult(abiIEditionUpgradeHelper_5(ptr))
    fun GetOsProductContentId(contentId: CPointer<*>?): Int = checkHresult(abiIEditionUpgradeHelper_6(ptr, contentId))
    fun GetOsProductContentId(contentId: CValuesRef<*>?): Int = memScoped { GetOsProductContentId(contentId?.getPointer(this)) }
    fun GetGenuineLocalStatus(isGenuine: CPointer<*>?): Int = checkHresult(abiIEditionUpgradeHelper_7(ptr, isGenuine))
    fun GetGenuineLocalStatus(isGenuine: CValuesRef<*>?): Int = memScoped { GetGenuineLocalStatus(isGenuine?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd3e9e342u, 0x5debu, 0x43b6u, 0x849e6913b85d503auL)
    }
}

interface IEditionUpgradeHelperImpl {
    fun CanUpgrade(isAllowed: COpaquePointer?): Int
    fun UpdateOperatingSystem(contentId: COpaquePointer?): Int
    fun ShowProductKeyUI(): Int
    fun GetOsProductContentId(contentId: COpaquePointer?): Int
    fun GetGenuineLocalStatus(isGenuine: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd3e9e342u, 0x5debu, 0x43b6u, 0x849e6913b85d503auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd3e9e342u, 0x5debu, 0x43b6u, 0x849e6913b85d503auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEditionUpgradeHelperImpl).CanUpgrade(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEditionUpgradeHelperImpl).UpdateOperatingSystem(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEditionUpgradeHelperImpl).ShowProductKeyUI() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEditionUpgradeHelperImpl).GetOsProductContentId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEditionUpgradeHelperImpl).GetGenuineLocalStatus(a0) } },
            ))
        }
    }
}

private fun abiIFClipNotificationHelper_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IFClipNotificationHelper(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ShowSystemDialog(titleText: CPointer<*>?, bodyText: CPointer<*>?): Int = checkHresult(abiIFClipNotificationHelper_3(ptr, titleText, bodyText))
    fun ShowSystemDialog(titleText: CValuesRef<*>?, bodyText: CValuesRef<*>?): Int = memScoped { ShowSystemDialog(titleText?.getPointer(this), bodyText?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d5e3d21u, 0xbd41u, 0x4c2au, 0xa669b17ce87fb50buL)
    }
}

interface IFClipNotificationHelperImpl {
    fun ShowSystemDialog(titleText: COpaquePointer?, bodyText: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d5e3d21u, 0xbd41u, 0x4c2au, 0xa669b17ce87fb50buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3d5e3d21u, 0xbd41u, 0x4c2au, 0xa669b17ce87fb50buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFClipNotificationHelperImpl).ShowSystemDialog(a0, a1) } },
            ))
        }
    }
}

class IMAGE_DELAYLOAD_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    class _Attributes_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var AllAttributes: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val Attributes: _Attributes_e__Union get() = memberAt(0L)
    var DllNameRVA: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ModuleHandleRVA: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ImportAddressTableRVA: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ImportNameTableRVA: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var BoundImportAddressTableRVA: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var UnloadInformationTableRVA: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var TimeDateStamp: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class IMAGE_THUNK_DATA32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    class _u1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var ForwarderString: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var Function: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var Ordinal: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var AddressOfData: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val u1: _u1_e__Union get() = memberAt(0L)
}

class IMAGE_THUNK_DATA64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    class _u1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var ForwarderString: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var Function: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var Ordinal: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var AddressOfData: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    val u1: _u1_e__Union get() = memberAt(0L)
}

class IMEPROA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(184, 8)

    var hWnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val InstDate: DATETIME get() = memberAt(8L)
    var wVersion: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val szDescription: CPointer<UByteVar> get() = arrayMemberAt(24L)
    val szName: CPointer<UByteVar> get() = arrayMemberAt(74L)
    val szOptions: CPointer<UByteVar> get() = arrayMemberAt(154L)
}

class IMEPROW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(344, 8)

    var hWnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val InstDate: DATETIME get() = memberAt(8L)
    var wVersion: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val szDescription: CPointer<UShortVar> get() = arrayMemberAt(24L)
    val szName: CPointer<UShortVar> get() = arrayMemberAt(124L)
    val szOptions: CPointer<UShortVar> get() = arrayMemberAt(284L)
}

class IMESTRUCT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var fnc: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var wParam: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var wCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dchSource: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dchDest: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var lParam1: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var lParam2: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var lParam3: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
}

private fun abiIWindowsLockModeHelper_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWindowsLockModeHelper(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSMode(isSmode: CPointer<*>?): Int = checkHresult(abiIWindowsLockModeHelper_3(ptr, isSmode))
    fun GetSMode(isSmode: CValuesRef<*>?): Int = memScoped { GetSMode(isSmode?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf342d19eu, 0xcc22u, 0x4648u, 0xbb5d03ccf75b47c5uL)
    }
}

interface IWindowsLockModeHelperImpl {
    fun GetSMode(isSmode: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf342d19eu, 0xcc22u, 0x4648u, 0xbb5d03ccf75b47c5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf342d19eu, 0xcc22u, 0x4648u, 0xbb5d03ccf75b47c5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsLockModeHelperImpl).GetSMode(a0) } },
            ))
        }
    }
}

class JAVA_TRUST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var flag: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var fAllActiveXPermissions: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var fAllPermissions: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var dwEncodingType: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pbJavaPermissions: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cbJavaPermissions: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pbSigner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var cbSigner: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var pwszZone: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    val guidZone: GUID get() = memberAt(64L)
    var hVerify: Int
        get() = memberAt<IntVar>(80L).value
        set(value) {
            memberAt<IntVar>(80L).value = value
        }
}

class JIT_DEBUG_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwProcessorArchitecture: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwThreadID: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwReserved0: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var lpExceptionAddress: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var lpExceptionRecord: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var lpContextRecord: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
}

class LDR_DATA_TABLE_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var CheckSum: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var Reserved6: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    val Reserved1: CPointer<COpaquePointerVar> get() = arrayMemberAt(0L)
    val InMemoryOrderLinks: windows.win32.system.kernel.LIST_ENTRY get() = memberAt(16L)
    val Reserved2: CPointer<COpaquePointerVar> get() = arrayMemberAt(32L)
    var DllBase: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    val Reserved3: CPointer<COpaquePointerVar> get() = arrayMemberAt(56L)
    val FullDllName: windows.win32.foundation.UNICODE_STRING get() = memberAt(72L)
    val Reserved4: CPointer<UByteVar> get() = arrayMemberAt(88L)
    val Reserved5: CPointer<COpaquePointerVar> get() = arrayMemberAt(96L)
    val Anonymous: _Anonymous_e__Union get() = memberAt(120L)
    var TimeDateStamp: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
}

class PERUSERSECTIONA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1408, 4)

    val szGUID: CPointer<ByteVar> get() = arrayMemberAt(0L)
    val szDispName: CPointer<ByteVar> get() = arrayMemberAt(59L)
    val szLocale: CPointer<ByteVar> get() = arrayMemberAt(187L)
    val szStub: CPointer<ByteVar> get() = arrayMemberAt(197L)
    val szVersion: CPointer<ByteVar> get() = arrayMemberAt(1237L)
    val szCompID: CPointer<ByteVar> get() = arrayMemberAt(1269L)
    var dwIsInstalled: UInt
        get() = memberAt<UIntVar>(1400L).value
        set(value) {
            memberAt<UIntVar>(1400L).value = value
        }
    var bRollback: Int
        get() = memberAt<IntVar>(1404L).value
        set(value) {
            memberAt<IntVar>(1404L).value = value
        }
}

class PERUSERSECTIONW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2804, 4)

    val szGUID: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val szDispName: CPointer<UShortVar> get() = arrayMemberAt(118L)
    val szLocale: CPointer<UShortVar> get() = arrayMemberAt(374L)
    val szStub: CPointer<UShortVar> get() = arrayMemberAt(394L)
    val szVersion: CPointer<UShortVar> get() = arrayMemberAt(2474L)
    val szCompID: CPointer<UShortVar> get() = arrayMemberAt(2538L)
    var dwIsInstalled: UInt
        get() = memberAt<UIntVar>(2796L).value
        set(value) {
            memberAt<UIntVar>(2796L).value = value
        }
    var bRollback: Int
        get() = memberAt<IntVar>(2800L).value
        set(value) {
            memberAt<IntVar>(2800L).value = value
        }
}

class PROCESS_CREATION_SME_VECTOR_LENGTH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var Data: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
    var Reserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class PROCESS_CREATION_SVE_VECTOR_LENGTH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var _bitfield: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var Data: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

class PUBLIC_OBJECT_BASIC_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 4)

    var Attributes: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var GrantedAccess: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var HandleCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var PointerCount: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val Reserved: CPointer<UIntVar> get() = arrayMemberAt(16L)
}

class PUBLIC_OBJECT_TYPE_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    val TypeName: windows.win32.foundation.UNICODE_STRING get() = memberAt(0L)
    val Reserved: CPointer<UIntVar> get() = arrayMemberAt(16L)
}

class STRENTRYA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pszValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class STRENTRYW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pszValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class STRINGEXSTRUCT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var uDeterminePos: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uDetermineDelimPos: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var uYomiPos: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var uYomiDelimPos: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class STRTABLEA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pse: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class STRTABLEW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pse: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SYSTEM_BASICPROCESS_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var NextEntryOffset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var UniqueProcessId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var InheritedFromUniqueProcessId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var SequenceNumber: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    val ImageName: windows.win32.foundation.UNICODE_STRING get() = memberAt(32L)
}

class SYSTEM_BASIC_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val Reserved2: CPointer<COpaquePointerVar> get() = arrayMemberAt(24L)
    var NumberOfProcessors: Byte
        get() = memberAt<ByteVar>(56L).value
        set(value) {
            memberAt<ByteVar>(56L).value = value
        }
}

class SYSTEM_CODEINTEGRITY_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Length: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var CodeIntegrityOptions: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class SYSTEM_EXCEPTION_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

class SYSTEM_HANDLECOUNT_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var ProcessCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ThreadCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var HandleCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class SYSTEM_INTERRUPT_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 1)

    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

class SYSTEM_LOOKASIDE_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 1)

    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

class SYSTEM_PERFORMANCE_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(312, 1)

    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

class SYSTEM_POLICY_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val Reserved1: CPointer<COpaquePointerVar> get() = arrayMemberAt(0L)
    val Reserved2: CPointer<UIntVar> get() = arrayMemberAt(16L)
}

class SYSTEM_PROCESSOR_PERFORMANCE_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var IdleTime: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var KernelTime: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var UserTime: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    val Reserved1: CPointer<LongVar> get() = arrayMemberAt(24L)
    var Reserved2: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

class SYSTEM_PROCESS_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(256, 8)

    var NextEntryOffset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var NumberOfThreads: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(8L)
    val ImageName: windows.win32.foundation.UNICODE_STRING get() = memberAt(56L)
    var BasePriority: Int
        get() = memberAt<IntVar>(72L).value
        set(value) {
            memberAt<IntVar>(72L).value = value
        }
    var UniqueProcessId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var InheritedFromUniqueProcessId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var HandleCount: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var SessionId: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    var Reserved3: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var PeakVirtualSize: ULong
        get() = memberAt<ULongVar>(112L).value
        set(value) {
            memberAt<ULongVar>(112L).value = value
        }
    var VirtualSize: ULong
        get() = memberAt<ULongVar>(120L).value
        set(value) {
            memberAt<ULongVar>(120L).value = value
        }
    var Reserved4: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    var PeakWorkingSetSize: ULong
        get() = memberAt<ULongVar>(136L).value
        set(value) {
            memberAt<ULongVar>(136L).value = value
        }
    var WorkingSetSize: ULong
        get() = memberAt<ULongVar>(144L).value
        set(value) {
            memberAt<ULongVar>(144L).value = value
        }
    var Reserved5: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(152L).value
        set(value) {
            memberAt<COpaquePointerVar>(152L).value = value
        }
    var QuotaPagedPoolUsage: ULong
        get() = memberAt<ULongVar>(160L).value
        set(value) {
            memberAt<ULongVar>(160L).value = value
        }
    var Reserved6: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(168L).value
        set(value) {
            memberAt<COpaquePointerVar>(168L).value = value
        }
    var QuotaNonPagedPoolUsage: ULong
        get() = memberAt<ULongVar>(176L).value
        set(value) {
            memberAt<ULongVar>(176L).value = value
        }
    var PagefileUsage: ULong
        get() = memberAt<ULongVar>(184L).value
        set(value) {
            memberAt<ULongVar>(184L).value = value
        }
    var PeakPagefileUsage: ULong
        get() = memberAt<ULongVar>(192L).value
        set(value) {
            memberAt<ULongVar>(192L).value = value
        }
    var PrivatePageCount: ULong
        get() = memberAt<ULongVar>(200L).value
        set(value) {
            memberAt<ULongVar>(200L).value = value
        }
    val Reserved7: CPointer<LongVar> get() = arrayMemberAt(208L)
}

class SYSTEM_REGISTRY_QUOTA_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var RegistryQuotaAllowed: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var RegistryQuotaUsed: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Reserved1: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SYSTEM_THREAD_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    val Reserved1: CPointer<LongVar> get() = arrayMemberAt(0L)
    var Reserved2: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var StartAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    val ClientId: CLIENT_ID get() = memberAt(40L)
    var Priority: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var BasePriority: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
    var Reserved3: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var ThreadState: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var WaitReason: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
}

class SYSTEM_TIMEOFDAY_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 1)

    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

class TCP_REQUEST_QUERY_INFORMATION_EX32_XP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    val ID: TDIObjectID get() = memberAt(0L)
    val Context: CPointer<UIntVar> get() = arrayMemberAt(20L)
}

class TCP_REQUEST_QUERY_INFORMATION_EX_W2K(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    val ID: TDIObjectID get() = memberAt(0L)
    val Context: CPointer<UByteVar> get() = arrayMemberAt(20L)
}

class TCP_REQUEST_QUERY_INFORMATION_EX_XP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val ID: TDIObjectID get() = memberAt(0L)
    val Context: CPointer<ULongVar> get() = arrayMemberAt(24L)
}

class TCP_REQUEST_SET_INFORMATION_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    val ID: TDIObjectID get() = memberAt(0L)
    var BufferSize: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val Buffer: CPointer<UByteVar> get() = arrayMemberAt(24L)
}

typealias TDIENTITY_ENTITY_TYPE = UInt

const val GENERIC_ENTITY: UInt = 0x0u

const val AT_ENTITY: UInt = 0x280u

const val CL_NL_ENTITY: UInt = 0x301u

const val CO_NL_ENTITY: UInt = 0x300u

const val CL_TL_ENTITY: UInt = 0x401u

const val CO_TL_ENTITY: UInt = 0x400u

const val ER_ENTITY: UInt = 0x380u

const val IF_ENTITY: UInt = 0x200u

class TDIEntityID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var tei_entity: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var tei_instance: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class TDIObjectID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val toi_entity: TDIEntityID get() = memberAt(0L)
    var toi_class: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var toi_type: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var toi_id: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class TDI_TL_IO_CONTROL_ENDPOINT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var IoControlCode: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var OptionName: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Level: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
    var InputBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var InputBufferLength: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var OutputBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var OutputBufferLength: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

typealias TDI_TL_IO_CONTROL_TYPE = Int

const val EndpointIoControlType: Int = 0

const val SetSockOptIoControlType: Int = 1

const val GetSockOptIoControlType: Int = 2

const val SocketIoControlType: Int = 3

class THREAD_NAME_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    val ThreadName: windows.win32.foundation.UNICODE_STRING get() = memberAt(0L)
}

class UNDETERMINESTRUCT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var uDefIMESize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uDefIMEPos: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var uUndetTextLen: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var uUndetTextPos: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var uUndetAttrPos: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var uCursorPos: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var uDeltaStart: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var uDetermineTextLen: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var uDetermineTextPos: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var uDetermineDelimPos: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var uYomiTextLen: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var uYomiTextPos: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var uYomiDelimPos: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
}

typealias VALUENAME = Int

const val VALUENAME_UNKNOWN: Int = 0

const val VALUENAME_ENTERPRISE_DEFINED_CLASS_ID: Int = 1

const val VALUENAME_BUILT_IN_LIST: Int = 2

typealias WINSTATIONINFOCLASS = Int

const val WinStationInformation: Int = 8

class WINSTATIONINFORMATIONW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1216, 4)

    val Reserved2: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var LogonId: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    val Reserved3: CPointer<UByteVar> get() = arrayMemberAt(76L)
}

class WLDP_DEVICE_SECURITY_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var UnlockIdSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var UnlockId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ManufacturerIDLength: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ManufacturerID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

typealias WLDP_EXECUTION_EVALUATION_OPTIONS = Int

const val WLDP_EXECUTION_EVALUATION_OPTION_NONE: Int = 0

const val WLDP_EXECUTION_EVALUATION_OPTION_EXECUTE_IN_INTERACTIVE_SESSION: Int = 1

typealias WLDP_EXECUTION_POLICY = Int

const val WLDP_EXECUTION_POLICY_BLOCKED: Int = 0

const val WLDP_EXECUTION_POLICY_ALLOWED: Int = 1

const val WLDP_EXECUTION_POLICY_REQUIRE_SANDBOX: Int = 2

typealias WLDP_HOST = Int

const val WLDP_HOST_RUNDLL32: Int = 0

const val WLDP_HOST_SVCHOST: Int = 1

const val WLDP_HOST_MAX: Int = 2

typealias WLDP_HOST_ID = Int

const val WLDP_HOST_ID_UNKNOWN: Int = 0

const val WLDP_HOST_ID_GLOBAL: Int = 1

const val WLDP_HOST_ID_VBA: Int = 2

const val WLDP_HOST_ID_WSH: Int = 3

const val WLDP_HOST_ID_POWERSHELL: Int = 4

const val WLDP_HOST_ID_IE: Int = 5

const val WLDP_HOST_ID_MSI: Int = 6

const val WLDP_HOST_ID_ALL: Int = 7

const val WLDP_HOST_ID_MAX: Int = 8

class WLDP_HOST_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var dwRevision: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwHostId: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var szSource: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hSource: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias WLDP_KEY = Int

const val KEY_UNKNOWN: Int = 0

const val KEY_OVERRIDE: Int = 1

const val KEY_ALL_KEYS: Int = 2

typealias WLDP_POLICY_SETTING = Int

const val WLDP_POLICY_SETTING_AV_PERF_MODE: Int = 1000

typealias WLDP_SECURE_SETTING_VALUE_TYPE = Int

const val WLDP_SECURE_SETTING_VALUE_TYPE_BOOLEAN: Int = 0

const val WLDP_SECURE_SETTING_VALUE_TYPE_ULONG: Int = 1

const val WLDP_SECURE_SETTING_VALUE_TYPE_BINARY: Int = 2

const val WLDP_SECURE_SETTING_VALUE_TYPE_STRING: Int = 3

typealias WLDP_WINDOWS_LOCKDOWN_MODE = Int

const val WLDP_WINDOWS_LOCKDOWN_MODE_UNLOCKED: Int = 0

const val WLDP_WINDOWS_LOCKDOWN_MODE_TRIAL: Int = 1

const val WLDP_WINDOWS_LOCKDOWN_MODE_LOCKED: Int = 2

const val WLDP_WINDOWS_LOCKDOWN_MODE_MAX: Int = 3

typealias WLDP_WINDOWS_LOCKDOWN_RESTRICTION = Int

const val WLDP_WINDOWS_LOCKDOWN_RESTRICTION_NONE: Int = 0

const val WLDP_WINDOWS_LOCKDOWN_RESTRICTION_NOUNLOCK: Int = 1

const val WLDP_WINDOWS_LOCKDOWN_RESTRICTION_NOUNLOCK_PERMANENT: Int = 2

const val WLDP_WINDOWS_LOCKDOWN_RESTRICTION_MAX: Int = 3

