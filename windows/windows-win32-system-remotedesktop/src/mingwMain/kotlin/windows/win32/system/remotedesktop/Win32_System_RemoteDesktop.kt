@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.remotedesktop

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(72)

class AAAccountingData(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var userName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var clientName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var authType: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var resourceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var portNumber: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var protocolName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var numberOfBytesReceived: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var numberOfBytesTransfered: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
    var reasonForDisconnect: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    val mainSessionId: GUID get() = memberAt(64L)
    var subSessionId: Int
        get() = memberAt<IntVar>(80L).value
        set(value) {
            memberAt<IntVar>(80L).value = value
        }
}

typealias AAAccountingDataType = Int

const val AA_MAIN_SESSION_CREATION: Int = 0

const val AA_SUB_SESSION_CREATION: Int = 1

const val AA_SUB_SESSION_CLOSED: Int = 2

const val AA_MAIN_SESSION_CLOSED: Int = 3

typealias AAAuthSchemes = Int

const val AA_AUTH_MIN: Int = 0

const val AA_AUTH_BASIC: Int = 1

const val AA_AUTH_NTLM: Int = 2

const val AA_AUTH_SC: Int = 3

const val AA_AUTH_LOGGEDONCREDENTIALS: Int = 4

const val AA_AUTH_NEGOTIATE: Int = 5

const val AA_AUTH_ANY: Int = 6

const val AA_AUTH_COOKIE: Int = 7

const val AA_AUTH_DIGEST: Int = 8

const val AA_AUTH_ORGID: Int = 9

const val AA_AUTH_CONID: Int = 10

const val AA_AUTH_SSPI_NTLM: Int = 11

const val AA_AUTH_MAX: Int = 12

typealias AATrustClassID = Int

const val AA_UNTRUSTED: Int = 0

const val AA_TRUSTEDUSER_UNTRUSTEDCLIENT: Int = 1

const val AA_TRUSTEDUSER_TRUSTEDCLIENT: Int = 2

val ADsTSUserEx: CValue<GUID> get() = guidOf(0xe2e9cae6u, 0x1e7bu, 0x4b8eu, 0xbabde9bf6292ac29uL)

class AE_CURRENT_POSITION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var u64DevicePosition: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var u64StreamPosition: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var u64PaddingFrames: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var hnsQPCPosition: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var f32FramesPerSecond: Float
        get() = memberAt<FloatVar>(32L).value
        set(value) {
            memberAt<FloatVar>(32L).value = value
        }
    var Flag: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
}

typealias AE_POSITION_FLAGS = Int

const val POSITION_INVALID: Int = 0

const val POSITION_DISCONTINUOUS: Int = 1

const val POSITION_CONTINUOUS: Int = 2

const val POSITION_QPC_ERROR: Int = 4

val WTS_CURRENT_SERVER: COpaquePointer? get() = (0L).toCPointer()

val WTS_CURRENT_SERVER_HANDLE: COpaquePointer? get() = (0L).toCPointer()

const val WTS_CURRENT_SERVER_NAME: String = ""

const val WTS_DOMAIN_LENGTH: UInt = 0xffu

const val WTS_USERNAME_LENGTH: UInt = 0xffu

const val WTS_PASSWORD_LENGTH: UInt = 0xffu

const val WTS_DIRECTORY_LENGTH: UInt = 0x100u

const val WTS_INITIALPROGRAM_LENGTH: UInt = 0x100u

const val WTS_PROTOCOL_NAME_LENGTH: UInt = 0x8u

const val WTS_DRIVER_NAME_LENGTH: UInt = 0x8u

const val WTS_DEVICE_NAME_LENGTH: UInt = 0x13u

const val WTS_IMEFILENAME_LENGTH: UInt = 0x20u

const val WTS_CLIENTNAME_LENGTH: UInt = 0x14u

const val WTS_CLIENTADDRESS_LENGTH: UInt = 0x1eu

const val WTS_CLIENT_PRODUCT_ID_LENGTH: UInt = 0x20u

const val WTS_MAX_PROTOCOL_CACHE: UInt = 0x4u

const val WTS_MAX_CACHE_RESERVED: UInt = 0x14u

const val WTS_MAX_RESERVED: UInt = 0x64u

const val WTS_MAX_COUNTERS: UInt = 0x64u

const val WTS_MAX_DISPLAY_IOCTL_DATA: UInt = 0x100u

const val WTS_PERF_DISABLE_NOTHING: UInt = 0x0u

const val WTS_PERF_DISABLE_WALLPAPER: UInt = 0x1u

const val WTS_PERF_DISABLE_FULLWINDOWDRAG: UInt = 0x2u

const val WTS_PERF_DISABLE_MENUANIMATIONS: UInt = 0x4u

const val WTS_PERF_DISABLE_THEMING: UInt = 0x8u

const val WTS_PERF_ENABLE_ENHANCED_GRAPHICS: UInt = 0x10u

const val WTS_PERF_DISABLE_CURSOR_SHADOW: UInt = 0x20u

const val WTS_PERF_DISABLE_CURSORSETTINGS: UInt = 0x40u

const val WTS_PERF_ENABLE_FONT_SMOOTHING: UInt = 0x80u

const val WTS_PERF_ENABLE_DESKTOP_COMPOSITION: UInt = 0x100u

const val WTS_VALUE_TYPE_ULONG: UInt = 0x1u

const val WTS_VALUE_TYPE_STRING: UInt = 0x2u

const val WTS_VALUE_TYPE_BINARY: UInt = 0x3u

const val WTS_VALUE_TYPE_GUID: UInt = 0x4u

const val WTS_KEY_EXCHANGE_ALG_RSA: UInt = 0x1u

const val WTS_KEY_EXCHANGE_ALG_DH: UInt = 0x2u

const val WTS_LICENSE_PROTOCOL_VERSION: UInt = 0x10000u

const val WTS_LICENSE_PREAMBLE_VERSION: UInt = 0x3u

const val WRDS_DOMAIN_LENGTH: UInt = 0xffu

const val WRDS_USERNAME_LENGTH: UInt = 0xffu

const val WRDS_PASSWORD_LENGTH: UInt = 0xffu

const val WRDS_DIRECTORY_LENGTH: UInt = 0x100u

const val WRDS_INITIALPROGRAM_LENGTH: UInt = 0x100u

const val WRDS_PROTOCOL_NAME_LENGTH: UInt = 0x8u

const val WRDS_DRIVER_NAME_LENGTH: UInt = 0x8u

const val WRDS_DEVICE_NAME_LENGTH: UInt = 0x13u

const val WRDS_IMEFILENAME_LENGTH: UInt = 0x20u

const val WRDS_CLIENTNAME_LENGTH: UInt = 0x14u

const val WRDS_CLIENTADDRESS_LENGTH: UInt = 0x1eu

const val WRDS_CLIENT_PRODUCT_ID_LENGTH: UInt = 0x20u

const val WRDS_MAX_PROTOCOL_CACHE: UInt = 0x4u

const val WRDS_MAX_CACHE_RESERVED: UInt = 0x14u

const val WRDS_MAX_RESERVED: UInt = 0x64u

const val WRDS_MAX_COUNTERS: UInt = 0x64u

const val WRDS_MAX_DISPLAY_IOCTL_DATA: UInt = 0x100u

const val WRDS_PERF_DISABLE_NOTHING: UInt = 0x0u

const val WRDS_PERF_DISABLE_WALLPAPER: UInt = 0x1u

const val WRDS_PERF_DISABLE_FULLWINDOWDRAG: UInt = 0x2u

const val WRDS_PERF_DISABLE_MENUANIMATIONS: UInt = 0x4u

const val WRDS_PERF_DISABLE_THEMING: UInt = 0x8u

const val WRDS_PERF_ENABLE_ENHANCED_GRAPHICS: UInt = 0x10u

const val WRDS_PERF_DISABLE_CURSOR_SHADOW: UInt = 0x20u

const val WRDS_PERF_DISABLE_CURSORSETTINGS: UInt = 0x40u

const val WRDS_PERF_ENABLE_FONT_SMOOTHING: UInt = 0x80u

const val WRDS_PERF_ENABLE_DESKTOP_COMPOSITION: UInt = 0x100u

const val WRDS_VALUE_TYPE_ULONG: UInt = 0x1u

const val WRDS_VALUE_TYPE_STRING: UInt = 0x2u

const val WRDS_VALUE_TYPE_BINARY: UInt = 0x3u

const val WRDS_VALUE_TYPE_GUID: UInt = 0x4u

const val WRDS_KEY_EXCHANGE_ALG_RSA: UInt = 0x1u

const val WRDS_KEY_EXCHANGE_ALG_DH: UInt = 0x2u

const val WRDS_LICENSE_PROTOCOL_VERSION: UInt = 0x10000u

const val WRDS_LICENSE_PREAMBLE_VERSION: UInt = 0x3u

val WRDS_CREDENTIAL_SCENARIO_INTERACTIVE_UNLOCK: CValue<GUID> get() = guidOf(0xb419e9ceu, 0x25cdu, 0x44bcu, 0x8da56ff75edd1e28uL)

val WRDS_CREDENTIAL_SCENARIO_INTERACTIVE_LOGON: CValue<GUID> get() = guidOf(0x75cc6d06u, 0x3a48u, 0x43a1u, 0xbcd0cb46eb8f9aaeuL)

const val SINGLE_SESSION: UInt = 0x1u

const val FORCE_REJOIN: UInt = 0x2u

const val FORCE_REJOIN_IN_CLUSTERMODE: UInt = 0x3u

const val RESERVED_FOR_LEGACY: UInt = 0x4u

const val KEEP_EXISTING_SESSIONS: UInt = 0x8u

const val CHANNEL_EVENT_INITIALIZED: UInt = 0x0u

const val CHANNEL_EVENT_CONNECTED: UInt = 0x1u

const val CHANNEL_EVENT_V1_CONNECTED: UInt = 0x2u

const val CHANNEL_EVENT_DISCONNECTED: UInt = 0x3u

const val CHANNEL_EVENT_TERMINATED: UInt = 0x4u

const val CHANNEL_EVENT_DATA_RECEIVED: UInt = 0xau

const val CHANNEL_EVENT_WRITE_COMPLETE: UInt = 0xbu

const val CHANNEL_EVENT_WRITE_CANCELLED: UInt = 0xcu

const val CHANNEL_RC_OK: UInt = 0x0u

const val CHANNEL_RC_ALREADY_INITIALIZED: UInt = 0x1u

const val CHANNEL_RC_NOT_INITIALIZED: UInt = 0x2u

const val CHANNEL_RC_ALREADY_CONNECTED: UInt = 0x3u

const val CHANNEL_RC_NOT_CONNECTED: UInt = 0x4u

const val CHANNEL_RC_TOO_MANY_CHANNELS: UInt = 0x5u

const val CHANNEL_RC_BAD_CHANNEL: UInt = 0x6u

const val CHANNEL_RC_BAD_CHANNEL_HANDLE: UInt = 0x7u

const val CHANNEL_RC_NO_BUFFER: UInt = 0x8u

const val CHANNEL_RC_BAD_INIT_HANDLE: UInt = 0x9u

const val CHANNEL_RC_NOT_OPEN: UInt = 0xau

const val CHANNEL_RC_BAD_PROC: UInt = 0xbu

const val CHANNEL_RC_NO_MEMORY: UInt = 0xcu

const val CHANNEL_RC_UNKNOWN_CHANNEL_NAME: UInt = 0xdu

const val CHANNEL_RC_ALREADY_OPEN: UInt = 0xeu

const val CHANNEL_RC_NOT_IN_VIRTUALCHANNELENTRY: UInt = 0xfu

const val CHANNEL_RC_NULL_DATA: UInt = 0x10u

const val CHANNEL_RC_ZERO_LENGTH: UInt = 0x11u

const val CHANNEL_RC_INVALID_INSTANCE: UInt = 0x12u

const val CHANNEL_RC_UNSUPPORTED_VERSION: UInt = 0x13u

const val CHANNEL_RC_INITIALIZATION_ERROR: UInt = 0x14u

const val VIRTUAL_CHANNEL_VERSION_WIN2000: UInt = 0x1u

const val CHANNEL_CHUNK_LENGTH: UInt = 0x640u

const val CHANNEL_BUFFER_SIZE: UInt = 0xffffu

const val CHANNEL_FLAG_FIRST: UInt = 0x1u

const val CHANNEL_FLAG_LAST: UInt = 0x2u

const val CHANNEL_FLAG_MIDDLE: UInt = 0x0u

const val CHANNEL_FLAG_FAIL: UInt = 0x100u

const val CHANNEL_OPTION_INITIALIZED: UInt = 0x80000000u

const val CHANNEL_OPTION_ENCRYPT_RDP: UInt = 0x40000000u

const val CHANNEL_OPTION_ENCRYPT_SC: UInt = 0x20000000u

const val CHANNEL_OPTION_ENCRYPT_CS: UInt = 0x10000000u

const val CHANNEL_OPTION_PRI_HIGH: UInt = 0x8000000u

const val CHANNEL_OPTION_PRI_MED: UInt = 0x4000000u

const val CHANNEL_OPTION_PRI_LOW: UInt = 0x2000000u

const val CHANNEL_OPTION_COMPRESS_RDP: UInt = 0x800000u

const val CHANNEL_OPTION_COMPRESS: UInt = 0x400000u

const val CHANNEL_OPTION_SHOW_PROTOCOL: UInt = 0x200000u

const val CHANNEL_OPTION_REMOTE_CONTROL_PERSISTENT: UInt = 0x100000u

const val CHANNEL_MAX_COUNT: UInt = 0x1eu

const val CHANNEL_NAME_LEN: UInt = 0x7u

const val MAX_POLICY_ATTRIBUTES: UInt = 0x14u

const val WTS_CURRENT_SESSION: UInt = 0xffffffffu

const val USERNAME_LENGTH: UInt = 0x14u

const val CLIENTNAME_LENGTH: UInt = 0x14u

const val CLIENTADDRESS_LENGTH: UInt = 0x1eu

const val WTS_WSD_LOGOFF: UInt = 0x1u

const val WTS_WSD_SHUTDOWN: UInt = 0x2u

const val WTS_WSD_REBOOT: UInt = 0x4u

const val WTS_WSD_POWEROFF: UInt = 0x8u

const val WTS_WSD_FASTREBOOT: UInt = 0x10u

const val MAX_ELAPSED_TIME_LENGTH: UInt = 0xfu

const val MAX_DATE_TIME_LENGTH: UInt = 0x38u

const val WINSTATIONNAME_LENGTH: UInt = 0x20u

const val DOMAIN_LENGTH: UInt = 0x11u

const val WTS_DRIVE_LENGTH: UInt = 0x3u

const val WTS_LISTENER_NAME_LENGTH: UInt = 0x20u

const val WTS_COMMENT_LENGTH: UInt = 0x3cu

const val WTS_LISTENER_CREATE: UInt = 0x1u

const val WTS_LISTENER_UPDATE: UInt = 0x10u

const val WTS_PROTOCOL_TYPE_CONSOLE: UInt = 0x0u

const val WTS_PROTOCOL_TYPE_ICA: UInt = 0x1u

const val WTS_PROTOCOL_TYPE_RDP: UInt = 0x2u

const val WTS_SESSIONSTATE_UNKNOWN: UInt = 0xffffffffu

const val WTS_SESSIONSTATE_LOCK: UInt = 0x0u

const val WTS_SESSIONSTATE_UNLOCK: UInt = 0x1u

const val PRODUCTINFO_COMPANYNAME_LENGTH: UInt = 0x100u

const val PRODUCTINFO_PRODUCTID_LENGTH: UInt = 0x4u

const val VALIDATIONINFORMATION_LICENSE_LENGTH: UInt = 0x4000u

const val VALIDATIONINFORMATION_HARDWAREID_LENGTH: UInt = 0x14u

const val WTS_EVENT_NONE: UInt = 0x0u

const val WTS_EVENT_CREATE: UInt = 0x1u

const val WTS_EVENT_DELETE: UInt = 0x2u

const val WTS_EVENT_RENAME: UInt = 0x4u

const val WTS_EVENT_CONNECT: UInt = 0x8u

const val WTS_EVENT_DISCONNECT: UInt = 0x10u

const val WTS_EVENT_LOGON: UInt = 0x20u

const val WTS_EVENT_LOGOFF: UInt = 0x40u

const val WTS_EVENT_STATECHANGE: UInt = 0x80u

const val WTS_EVENT_LICENSE: UInt = 0x100u

const val WTS_EVENT_ALL: UInt = 0x7fffffffu

const val WTS_EVENT_FLUSH: UInt = 0x80000000u

const val REMOTECONTROL_KBDSHIFT_HOTKEY: UInt = 0x1u

const val REMOTECONTROL_KBDCTRL_HOTKEY: UInt = 0x2u

const val REMOTECONTROL_KBDALT_HOTKEY: UInt = 0x4u

const val WTS_CHANNEL_OPTION_DYNAMIC: UInt = 0x1u

const val WTS_CHANNEL_OPTION_DYNAMIC_PRI_LOW: UInt = 0x0u

const val WTS_CHANNEL_OPTION_DYNAMIC_PRI_MED: UInt = 0x2u

const val WTS_CHANNEL_OPTION_DYNAMIC_PRI_HIGH: UInt = 0x4u

const val WTS_CHANNEL_OPTION_DYNAMIC_PRI_REAL: UInt = 0x6u

const val WTS_CHANNEL_OPTION_DYNAMIC_NO_COMPRESS: UInt = 0x8u

const val NOTIFY_FOR_ALL_SESSIONS: UInt = 0x1u

const val NOTIFY_FOR_THIS_SESSION: UInt = 0x0u

const val WTS_PROCESS_INFO_LEVEL_0: UInt = 0x0u

const val WTS_PROCESS_INFO_LEVEL_1: UInt = 0x1u

const val PLUGIN_CAPABILITY_EXTERNAL_REDIRECTION: UInt = 0x1u

const val MaxFQDN_Len: UInt = 0x100u

const val MaxNetBiosName_Len: UInt = 0x10u

const val MaxNumOfExposed_IPs: UInt = 0xcu

const val MaxUserName_Len: UInt = 0x68u

const val MaxDomainName_Len: UInt = 0x100u

const val MaxFarm_Len: UInt = 0x100u

const val MaxAppName_Len: UInt = 0x100u

const val WKS_FLAG_CLEAR_CREDS_ON_LAST_RESOURCE: UInt = 0x1u

const val WKS_FLAG_PASSWORD_ENCRYPTED: UInt = 0x2u

const val WKS_FLAG_CREDS_AUTHENTICATED: UInt = 0x4u

const val SB_SYNCH_CONFLICT_MAX_WRITE_ATTEMPTS: UInt = 0x64u

const val ACQUIRE_TARGET_LOCK_TIMEOUT: UInt = 0x493e0u

const val RENDER_HINT_CLEAR: UInt = 0x0u

const val RENDER_HINT_VIDEO: UInt = 0x1u

const val RENDER_HINT_MAPPEDWINDOW: UInt = 0x2u

const val WTS_PROPERTY_DEFAULT_CONFIG: String = "DefaultConfig"

const val TS_VC_LISTENER_STATIC_CHANNEL: UInt = 0x1u

const val WRdsGraphicsChannels_LossyChannelMaxMessageSize: UInt = 0x3dcu

const val RFX_RDP_MSG_PREFIX: UInt = 0x0u

const val RFX_GFX_MSG_PREFIX: UInt = 0x30u

const val RFX_GFX_MSG_PREFIX_MASK: UInt = 0x30u

const val RFX_GFX_MAX_SUPPORTED_MONITORS: UInt = 0x10u

const val RFX_CLIENT_ID_LENGTH: UInt = 0x20u

const val DISPID_METHOD_REMOTEDESKTOPCLIENT_CONNECT: UInt = 0x2bdu

const val DISPID_METHOD_REMOTEDESKTOPCLIENT_DISCONNECT: UInt = 0x2beu

const val DISPID_METHOD_REMOTEDESKTOPCLIENT_RECONNECT: UInt = 0x2bfu

const val DISPID_METHOD_REMOTEDESKTOPCLIENT_DELETE_SAVED_CREDENTIALS: UInt = 0x2c0u

const val DISPID_METHOD_REMOTEDESKTOPCLIENT_UPDATE_SESSION_DISPLAYSETTINGS: UInt = 0x2c1u

const val DISPID_METHOD_REMOTEDESKTOPCLIENT_ATTACH_EVENT: UInt = 0x2c2u

const val DISPID_METHOD_REMOTEDESKTOPCLIENT_DETACH_EVENT: UInt = 0x2c3u

const val DISPID_PROP_REMOTEDESKTOPCLIENT_SETTINGS: UInt = 0x2c6u

const val DISPID_PROP_REMOTEDESKTOPCLIENT_ACTIONS: UInt = 0x2c7u

const val DISPID_PROP_REMOTEDESKTOPCLIENT_TOUCH_POINTER: UInt = 0x2c8u

const val DISPID_METHOD_REMOTEDESKTOPCLIENT_SET_RDPPROPERTY: UInt = 0x2d0u

const val DISPID_METHOD_REMOTEDESKTOPCLIENT_GET_RDPPROPERTY: UInt = 0x2d1u

const val DISPID_METHOD_REMOTEDESKTOPCLIENT_APPLY_SETTINGS: UInt = 0x2d2u

const val DISPID_METHOD_REMOTEDESKTOPCLIENT_RETRIEVE_SETTINGS: UInt = 0x2d3u

const val DISPID_METHOD_REMOTEDESKTOPCLIENT_SUSPEND_SCREEN_UPDATES: UInt = 0x2dau

const val DISPID_METHOD_REMOTEDESKTOPCLIENT_RESUME_SCREEN_UPDATES: UInt = 0x2dbu

const val DISPID_METHOD_REMOTEDESKTOPCLIENT_EXECUTE_REMOTE_ACTION: UInt = 0x2dcu

const val DISPID_METHOD_REMOTEDESKTOPCLIENT_GET_SNAPSHOT: UInt = 0x2ddu

const val DISPID_PROP_REMOTEDESKTOPCLIENT_TOUCHPOINTER_ENABLED: UInt = 0x2e4u

const val DISPID_PROP_REMOTEDESKTOPCLIENT_TOUCHPOINTER_EVENTSENABLED: UInt = 0x2e5u

const val DISPID_PROP_REMOTEDESKTOPCLIENT_TOUCHPOINTER_POINTERSPEED: UInt = 0x2e6u

const val DISPID_AX_CONNECTING: UInt = 0x2eeu

const val DISPID_AX_CONNECTED: UInt = 0x2efu

const val DISPID_AX_LOGINCOMPLETED: UInt = 0x2f0u

const val DISPID_AX_DISCONNECTED: UInt = 0x2f1u

const val DISPID_AX_STATUSCHANGED: UInt = 0x2f2u

const val DISPID_AX_AUTORECONNECTING: UInt = 0x2f3u

const val DISPID_AX_AUTORECONNECTED: UInt = 0x2f4u

const val DISPID_AX_DIALOGDISPLAYING: UInt = 0x2f5u

const val DISPID_AX_DIALOGDISMISSED: UInt = 0x2f6u

const val DISPID_AX_NETWORKSTATUSCHANGED: UInt = 0x2f7u

const val DISPID_AX_ADMINMESSAGERECEIVED: UInt = 0x2f8u

const val DISPID_AX_KEYCOMBINATIONPRESSED: UInt = 0x2f9u

const val DISPID_AX_REMOTEDESKTOPSIZECHANGED: UInt = 0x2fau

const val DISPID_AX_TOUCHPOINTERCURSORMOVED: UInt = 0x320u

val RDCLIENT_BITMAP_RENDER_SERVICE: CValue<GUID> get() = guidOf(0xe4cc08cbu, 0x942eu, 0x4b19u, 0x8504bd5a89a747f5uL)

val RDCLIENT_WINDOW_INFO_SERVICE: CValue<GUID> get() = guidOf(0xa9a17a6bu, 0xcdb3u, 0x4e81u, 0xb5c8bd63822a8d6cuL)

val WTS_QUERY_ALLOWED_INITIAL_APP: CValue<GUID> get() = guidOf(0xc77d1b30u, 0x5be1u, 0x4c6bu, 0xa0e1bd6d2e5c9fccuL)

val WTS_QUERY_LOGON_SCREEN_SIZE: CValue<GUID> get() = guidOf(0x8b8e0fe7u, 0x804u, 0x4a0eu, 0xb2798660b1df0049uL)

val WTS_QUERY_AUDIOENUM_DLL: CValue<GUID> get() = guidOf(0x9bf4fa97u, 0xc883u, 0x4c2au, 0x80ab5a39c9af00dbuL)

val WTS_QUERY_MF_FORMAT_SUPPORT: CValue<GUID> get() = guidOf(0x41869ad0u, 0x6332u, 0x4dc8u, 0x95d5db749e2f1d94uL)

val WRDS_SERVICE_ID_GRAPHICS_GUID: CValue<GUID> get() = guidOf(0xd2993f4du, 0x2cfu, 0x4280u, 0x8c481624b44f8706uL)

val PROPERTY_DYNAMIC_TIME_ZONE_INFORMATION: CValue<GUID> get() = guidOf(0xcdfd28eu, 0xd0b9u, 0x4c1fu, 0xa5eb6d1f6c6535b9uL)

val PROPERTY_TYPE_GET_FAST_RECONNECT: CValue<GUID> get() = guidOf(0x6212d757u, 0x43u, 0x4862u, 0x99c39f3059ac2a3buL)

val PROPERTY_TYPE_GET_FAST_RECONNECT_USER_SID: CValue<GUID> get() = guidOf(0x197c427au, 0x135u, 0x4b6du, 0x9c5ee6579a0ab625uL)

val PROPERTY_TYPE_ENABLE_UNIVERSAL_APPS_FOR_CUSTOM_SHELL: CValue<GUID> get() = guidOf(0xed2c3fdau, 0x338du, 0x4d3fu, 0x81a3e767310d908euL)

val CONNECTION_PROPERTY_IDLE_TIME_WARNING: CValue<GUID> get() = guidOf(0x693f7ff5u, 0xc4eu, 0x4d17u, 0xb8e01f70325e5d58uL)

val CONNECTION_PROPERTY_CURSOR_BLINK_DISABLED: CValue<GUID> get() = guidOf(0x4b150580u, 0xfea4u, 0x4d3cu, 0x9de47433a66618f7uL)

fun WTSStopRemoteControlSession(LogonId: UInt): Int = proc(procs, 0, "WTSAPI32.dll", "WTSStopRemoteControlSession").toCPointer<CFunction<(Int) -> Int>>()!!(LogonId.toInt())

fun WTSStartRemoteControlSessionW(pTargetServerName: CPointer<*>?, TargetLogonId: UInt, HotkeyVk: UByte, HotkeyModifiers: UShort): Int = proc(procs, 1, "WTSAPI32.dll", "WTSStartRemoteControlSessionW").toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(pTargetServerName), TargetLogonId.toInt(), HotkeyVk.toInt(), HotkeyModifiers.toInt())

fun WTSStartRemoteControlSessionW(pTargetServerName: CValuesRef<*>?, TargetLogonId: UInt, HotkeyVk: UByte, HotkeyModifiers: UShort): Int = memScoped { WTSStartRemoteControlSessionW(pTargetServerName?.getPointer(this), TargetLogonId, HotkeyVk, HotkeyModifiers) }

fun WTSStartRemoteControlSessionA(pTargetServerName: CPointer<*>?, TargetLogonId: UInt, HotkeyVk: UByte, HotkeyModifiers: UShort): Int = proc(procs, 2, "WTSAPI32.dll", "WTSStartRemoteControlSessionA").toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(pTargetServerName), TargetLogonId.toInt(), HotkeyVk.toInt(), HotkeyModifiers.toInt())

fun WTSStartRemoteControlSessionA(pTargetServerName: CValuesRef<*>?, TargetLogonId: UInt, HotkeyVk: UByte, HotkeyModifiers: UShort): Int = memScoped { WTSStartRemoteControlSessionA(pTargetServerName?.getPointer(this), TargetLogonId, HotkeyVk, HotkeyModifiers) }

fun WTSConnectSessionA(LogonId: UInt, TargetLogonId: UInt, pPassword: CPointer<*>?, bWait: Int): Int = proc(procs, 3, "WTSAPI32.dll", "WTSConnectSessionA").toCPointer<CFunction<(Int, Int, Long, Int) -> Int>>()!!(LogonId.toInt(), TargetLogonId.toInt(), address(pPassword), bWait)

fun WTSConnectSessionA(LogonId: UInt, TargetLogonId: UInt, pPassword: CValuesRef<*>?, bWait: Int): Int = memScoped { WTSConnectSessionA(LogonId, TargetLogonId, pPassword?.getPointer(this), bWait) }

fun WTSConnectSessionW(LogonId: UInt, TargetLogonId: UInt, pPassword: CPointer<*>?, bWait: Int): Int = proc(procs, 4, "WTSAPI32.dll", "WTSConnectSessionW").toCPointer<CFunction<(Int, Int, Long, Int) -> Int>>()!!(LogonId.toInt(), TargetLogonId.toInt(), address(pPassword), bWait)

fun WTSConnectSessionW(LogonId: UInt, TargetLogonId: UInt, pPassword: CValuesRef<*>?, bWait: Int): Int = memScoped { WTSConnectSessionW(LogonId, TargetLogonId, pPassword?.getPointer(this), bWait) }

fun WTSEnumerateServersW(pDomainName: CPointer<*>?, Reserved: UInt, Version: UInt, ppServerInfo: CPointer<*>?, pCount: CPointer<*>?): Int = proc(procs, 5, "WTSAPI32.dll", "WTSEnumerateServersW").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(pDomainName), Reserved.toInt(), Version.toInt(), address(ppServerInfo), address(pCount))

fun WTSEnumerateServersW(pDomainName: CValuesRef<*>?, Reserved: UInt, Version: UInt, ppServerInfo: CValuesRef<*>?, pCount: CValuesRef<*>?): Int = memScoped { WTSEnumerateServersW(pDomainName?.getPointer(this), Reserved, Version, ppServerInfo?.getPointer(this), pCount?.getPointer(this)) }

fun WTSEnumerateServersA(pDomainName: CPointer<*>?, Reserved: UInt, Version: UInt, ppServerInfo: CPointer<*>?, pCount: CPointer<*>?): Int = proc(procs, 6, "WTSAPI32.dll", "WTSEnumerateServersA").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(pDomainName), Reserved.toInt(), Version.toInt(), address(ppServerInfo), address(pCount))

fun WTSEnumerateServersA(pDomainName: CValuesRef<*>?, Reserved: UInt, Version: UInt, ppServerInfo: CValuesRef<*>?, pCount: CValuesRef<*>?): Int = memScoped { WTSEnumerateServersA(pDomainName?.getPointer(this), Reserved, Version, ppServerInfo?.getPointer(this), pCount?.getPointer(this)) }

fun WTSOpenServerW(pServerName: CPointer<*>?): COpaquePointer? = proc(procs, 7, "WTSAPI32.dll", "WTSOpenServerW").toCPointer<CFunction<(Long) -> Long>>()!!(address(pServerName)).toCPointer<COpaque>()

fun WTSOpenServerW(pServerName: CValuesRef<*>?): COpaquePointer? = memScoped { WTSOpenServerW(pServerName?.getPointer(this)) }

fun WTSOpenServerA(pServerName: CPointer<*>?): COpaquePointer? = proc(procs, 8, "WTSAPI32.dll", "WTSOpenServerA").toCPointer<CFunction<(Long) -> Long>>()!!(address(pServerName)).toCPointer<COpaque>()

fun WTSOpenServerA(pServerName: CValuesRef<*>?): COpaquePointer? = memScoped { WTSOpenServerA(pServerName?.getPointer(this)) }

fun WTSOpenServerExW(pServerName: CPointer<*>?): COpaquePointer? = proc(procs, 9, "WTSAPI32.dll", "WTSOpenServerExW").toCPointer<CFunction<(Long) -> Long>>()!!(address(pServerName)).toCPointer<COpaque>()

fun WTSOpenServerExW(pServerName: CValuesRef<*>?): COpaquePointer? = memScoped { WTSOpenServerExW(pServerName?.getPointer(this)) }

fun WTSOpenServerExA(pServerName: CPointer<*>?): COpaquePointer? = proc(procs, 10, "WTSAPI32.dll", "WTSOpenServerExA").toCPointer<CFunction<(Long) -> Long>>()!!(address(pServerName)).toCPointer<COpaque>()

fun WTSOpenServerExA(pServerName: CValuesRef<*>?): COpaquePointer? = memScoped { WTSOpenServerExA(pServerName?.getPointer(this)) }

fun WTSCloseServer(hServer: CPointer<*>?): Unit = proc(procs, 11, "WTSAPI32.dll", "WTSCloseServer").toCPointer<CFunction<(Long) -> Unit>>()!!(address(hServer))

fun WTSCloseServer(hServer: CValuesRef<*>?): Unit = memScoped { WTSCloseServer(hServer?.getPointer(this)) }

fun WTSEnumerateSessionsW(hServer: CPointer<*>?, Reserved: UInt, Version: UInt, ppSessionInfo: CPointer<*>?, pCount: CPointer<*>?): Int = proc(procs, 12, "WTSAPI32.dll", "WTSEnumerateSessionsW").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(hServer), Reserved.toInt(), Version.toInt(), address(ppSessionInfo), address(pCount))

fun WTSEnumerateSessionsW(hServer: CValuesRef<*>?, Reserved: UInt, Version: UInt, ppSessionInfo: CValuesRef<*>?, pCount: CValuesRef<*>?): Int = memScoped { WTSEnumerateSessionsW(hServer?.getPointer(this), Reserved, Version, ppSessionInfo?.getPointer(this), pCount?.getPointer(this)) }

fun WTSEnumerateSessionsA(hServer: CPointer<*>?, Reserved: UInt, Version: UInt, ppSessionInfo: CPointer<*>?, pCount: CPointer<*>?): Int = proc(procs, 13, "WTSAPI32.dll", "WTSEnumerateSessionsA").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(hServer), Reserved.toInt(), Version.toInt(), address(ppSessionInfo), address(pCount))

fun WTSEnumerateSessionsA(hServer: CValuesRef<*>?, Reserved: UInt, Version: UInt, ppSessionInfo: CValuesRef<*>?, pCount: CValuesRef<*>?): Int = memScoped { WTSEnumerateSessionsA(hServer?.getPointer(this), Reserved, Version, ppSessionInfo?.getPointer(this), pCount?.getPointer(this)) }

fun WTSEnumerateSessionsExW(hServer: CPointer<*>?, pLevel: CPointer<*>?, Filter: UInt, ppSessionInfo: CPointer<*>?, pCount: CPointer<*>?): Int = proc(procs, 14, "WTSAPI32.dll", "WTSEnumerateSessionsExW").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(hServer), address(pLevel), Filter.toInt(), address(ppSessionInfo), address(pCount))

fun WTSEnumerateSessionsExW(hServer: CValuesRef<*>?, pLevel: CValuesRef<*>?, Filter: UInt, ppSessionInfo: CValuesRef<*>?, pCount: CValuesRef<*>?): Int = memScoped { WTSEnumerateSessionsExW(hServer?.getPointer(this), pLevel?.getPointer(this), Filter, ppSessionInfo?.getPointer(this), pCount?.getPointer(this)) }

fun WTSEnumerateSessionsExA(hServer: CPointer<*>?, pLevel: CPointer<*>?, Filter: UInt, ppSessionInfo: CPointer<*>?, pCount: CPointer<*>?): Int = proc(procs, 15, "WTSAPI32.dll", "WTSEnumerateSessionsExA").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(hServer), address(pLevel), Filter.toInt(), address(ppSessionInfo), address(pCount))

fun WTSEnumerateSessionsExA(hServer: CValuesRef<*>?, pLevel: CValuesRef<*>?, Filter: UInt, ppSessionInfo: CValuesRef<*>?, pCount: CValuesRef<*>?): Int = memScoped { WTSEnumerateSessionsExA(hServer?.getPointer(this), pLevel?.getPointer(this), Filter, ppSessionInfo?.getPointer(this), pCount?.getPointer(this)) }

fun WTSEnumerateProcessesW(hServer: CPointer<*>?, Reserved: UInt, Version: UInt, ppProcessInfo: CPointer<*>?, pCount: CPointer<*>?): Int = proc(procs, 16, "WTSAPI32.dll", "WTSEnumerateProcessesW").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(hServer), Reserved.toInt(), Version.toInt(), address(ppProcessInfo), address(pCount))

fun WTSEnumerateProcessesW(hServer: CValuesRef<*>?, Reserved: UInt, Version: UInt, ppProcessInfo: CValuesRef<*>?, pCount: CValuesRef<*>?): Int = memScoped { WTSEnumerateProcessesW(hServer?.getPointer(this), Reserved, Version, ppProcessInfo?.getPointer(this), pCount?.getPointer(this)) }

fun WTSEnumerateProcessesA(hServer: CPointer<*>?, Reserved: UInt, Version: UInt, ppProcessInfo: CPointer<*>?, pCount: CPointer<*>?): Int = proc(procs, 17, "WTSAPI32.dll", "WTSEnumerateProcessesA").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(hServer), Reserved.toInt(), Version.toInt(), address(ppProcessInfo), address(pCount))

fun WTSEnumerateProcessesA(hServer: CValuesRef<*>?, Reserved: UInt, Version: UInt, ppProcessInfo: CValuesRef<*>?, pCount: CValuesRef<*>?): Int = memScoped { WTSEnumerateProcessesA(hServer?.getPointer(this), Reserved, Version, ppProcessInfo?.getPointer(this), pCount?.getPointer(this)) }

fun WTSTerminateProcess(hServer: CPointer<*>?, ProcessId: UInt, ExitCode: UInt): Int = proc(procs, 18, "WTSAPI32.dll", "WTSTerminateProcess").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hServer), ProcessId.toInt(), ExitCode.toInt())

fun WTSTerminateProcess(hServer: CValuesRef<*>?, ProcessId: UInt, ExitCode: UInt): Int = memScoped { WTSTerminateProcess(hServer?.getPointer(this), ProcessId, ExitCode) }

fun WTSQuerySessionInformationW(hServer: CPointer<*>?, SessionId: UInt, WTSInfoClass: Int, ppBuffer: CPointer<*>?, pBytesReturned: CPointer<*>?): Int = proc(procs, 19, "WTSAPI32.dll", "WTSQuerySessionInformationW").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(hServer), SessionId.toInt(), WTSInfoClass, address(ppBuffer), address(pBytesReturned))

fun WTSQuerySessionInformationW(hServer: CValuesRef<*>?, SessionId: UInt, WTSInfoClass: Int, ppBuffer: CValuesRef<*>?, pBytesReturned: CValuesRef<*>?): Int = memScoped { WTSQuerySessionInformationW(hServer?.getPointer(this), SessionId, WTSInfoClass, ppBuffer?.getPointer(this), pBytesReturned?.getPointer(this)) }

fun WTSQuerySessionInformationA(hServer: CPointer<*>?, SessionId: UInt, WTSInfoClass: Int, ppBuffer: CPointer<*>?, pBytesReturned: CPointer<*>?): Int = proc(procs, 20, "WTSAPI32.dll", "WTSQuerySessionInformationA").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(hServer), SessionId.toInt(), WTSInfoClass, address(ppBuffer), address(pBytesReturned))

fun WTSQuerySessionInformationA(hServer: CValuesRef<*>?, SessionId: UInt, WTSInfoClass: Int, ppBuffer: CValuesRef<*>?, pBytesReturned: CValuesRef<*>?): Int = memScoped { WTSQuerySessionInformationA(hServer?.getPointer(this), SessionId, WTSInfoClass, ppBuffer?.getPointer(this), pBytesReturned?.getPointer(this)) }

fun WTSQueryUserConfigW(pServerName: CPointer<*>?, pUserName: CPointer<*>?, WTSConfigClass: Int, ppBuffer: CPointer<*>?, pBytesReturned: CPointer<*>?): Int = proc(procs, 21, "WTSAPI32.dll", "WTSQueryUserConfigW").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(pServerName), address(pUserName), WTSConfigClass, address(ppBuffer), address(pBytesReturned))

fun WTSQueryUserConfigW(pServerName: CValuesRef<*>?, pUserName: CValuesRef<*>?, WTSConfigClass: Int, ppBuffer: CValuesRef<*>?, pBytesReturned: CValuesRef<*>?): Int = memScoped { WTSQueryUserConfigW(pServerName?.getPointer(this), pUserName?.getPointer(this), WTSConfigClass, ppBuffer?.getPointer(this), pBytesReturned?.getPointer(this)) }

fun WTSQueryUserConfigA(pServerName: CPointer<*>?, pUserName: CPointer<*>?, WTSConfigClass: Int, ppBuffer: CPointer<*>?, pBytesReturned: CPointer<*>?): Int = proc(procs, 22, "WTSAPI32.dll", "WTSQueryUserConfigA").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(pServerName), address(pUserName), WTSConfigClass, address(ppBuffer), address(pBytesReturned))

fun WTSQueryUserConfigA(pServerName: CValuesRef<*>?, pUserName: CValuesRef<*>?, WTSConfigClass: Int, ppBuffer: CValuesRef<*>?, pBytesReturned: CValuesRef<*>?): Int = memScoped { WTSQueryUserConfigA(pServerName?.getPointer(this), pUserName?.getPointer(this), WTSConfigClass, ppBuffer?.getPointer(this), pBytesReturned?.getPointer(this)) }

fun WTSSetUserConfigW(pServerName: CPointer<*>?, pUserName: CPointer<*>?, WTSConfigClass: Int, pBuffer: CPointer<*>?, DataLength: UInt): Int = proc(procs, 23, "WTSAPI32.dll", "WTSSetUserConfigW").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(pServerName), address(pUserName), WTSConfigClass, address(pBuffer), DataLength.toInt())

fun WTSSetUserConfigW(pServerName: CValuesRef<*>?, pUserName: CValuesRef<*>?, WTSConfigClass: Int, pBuffer: CValuesRef<*>?, DataLength: UInt): Int = memScoped { WTSSetUserConfigW(pServerName?.getPointer(this), pUserName?.getPointer(this), WTSConfigClass, pBuffer?.getPointer(this), DataLength) }

fun WTSSetUserConfigA(pServerName: CPointer<*>?, pUserName: CPointer<*>?, WTSConfigClass: Int, pBuffer: CPointer<*>?, DataLength: UInt): Int = proc(procs, 24, "WTSAPI32.dll", "WTSSetUserConfigA").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(pServerName), address(pUserName), WTSConfigClass, address(pBuffer), DataLength.toInt())

fun WTSSetUserConfigA(pServerName: CValuesRef<*>?, pUserName: CValuesRef<*>?, WTSConfigClass: Int, pBuffer: CValuesRef<*>?, DataLength: UInt): Int = memScoped { WTSSetUserConfigA(pServerName?.getPointer(this), pUserName?.getPointer(this), WTSConfigClass, pBuffer?.getPointer(this), DataLength) }

fun WTSSendMessageW(hServer: CPointer<*>?, SessionId: UInt, pTitle: CPointer<*>?, TitleLength: UInt, pMessage: CPointer<*>?, MessageLength: UInt, Style: UInt, Timeout: UInt, pResponse: CPointer<*>?, bWait: Int): Int = proc(procs, 25, "WTSAPI32.dll", "WTSSendMessageW").toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Int, Int, Long, Int) -> Int>>()!!(address(hServer), SessionId.toInt(), address(pTitle), TitleLength.toInt(), address(pMessage), MessageLength.toInt(), Style.toInt(), Timeout.toInt(), address(pResponse), bWait)

fun WTSSendMessageW(hServer: CValuesRef<*>?, SessionId: UInt, pTitle: CValuesRef<*>?, TitleLength: UInt, pMessage: CValuesRef<*>?, MessageLength: UInt, Style: UInt, Timeout: UInt, pResponse: CValuesRef<*>?, bWait: Int): Int = memScoped { WTSSendMessageW(hServer?.getPointer(this), SessionId, pTitle?.getPointer(this), TitleLength, pMessage?.getPointer(this), MessageLength, Style, Timeout, pResponse?.getPointer(this), bWait) }

fun WTSSendMessageA(hServer: CPointer<*>?, SessionId: UInt, pTitle: CPointer<*>?, TitleLength: UInt, pMessage: CPointer<*>?, MessageLength: UInt, Style: UInt, Timeout: UInt, pResponse: CPointer<*>?, bWait: Int): Int = proc(procs, 26, "WTSAPI32.dll", "WTSSendMessageA").toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Int, Int, Long, Int) -> Int>>()!!(address(hServer), SessionId.toInt(), address(pTitle), TitleLength.toInt(), address(pMessage), MessageLength.toInt(), Style.toInt(), Timeout.toInt(), address(pResponse), bWait)

fun WTSSendMessageA(hServer: CValuesRef<*>?, SessionId: UInt, pTitle: CValuesRef<*>?, TitleLength: UInt, pMessage: CValuesRef<*>?, MessageLength: UInt, Style: UInt, Timeout: UInt, pResponse: CValuesRef<*>?, bWait: Int): Int = memScoped { WTSSendMessageA(hServer?.getPointer(this), SessionId, pTitle?.getPointer(this), TitleLength, pMessage?.getPointer(this), MessageLength, Style, Timeout, pResponse?.getPointer(this), bWait) }

fun WTSDisconnectSession(hServer: CPointer<*>?, SessionId: UInt, bWait: Int): Int = proc(procs, 27, "WTSAPI32.dll", "WTSDisconnectSession").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hServer), SessionId.toInt(), bWait)

fun WTSDisconnectSession(hServer: CValuesRef<*>?, SessionId: UInt, bWait: Int): Int = memScoped { WTSDisconnectSession(hServer?.getPointer(this), SessionId, bWait) }

fun WTSLogoffSession(hServer: CPointer<*>?, SessionId: UInt, bWait: Int): Int = proc(procs, 28, "WTSAPI32.dll", "WTSLogoffSession").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hServer), SessionId.toInt(), bWait)

fun WTSLogoffSession(hServer: CValuesRef<*>?, SessionId: UInt, bWait: Int): Int = memScoped { WTSLogoffSession(hServer?.getPointer(this), SessionId, bWait) }

fun WTSShutdownSystem(hServer: CPointer<*>?, ShutdownFlag: UInt): Int = proc(procs, 29, "WTSAPI32.dll", "WTSShutdownSystem").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hServer), ShutdownFlag.toInt())

fun WTSShutdownSystem(hServer: CValuesRef<*>?, ShutdownFlag: UInt): Int = memScoped { WTSShutdownSystem(hServer?.getPointer(this), ShutdownFlag) }

fun WTSWaitSystemEvent(hServer: CPointer<*>?, EventMask: UInt, pEventFlags: CPointer<*>?): Int = proc(procs, 30, "WTSAPI32.dll", "WTSWaitSystemEvent").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hServer), EventMask.toInt(), address(pEventFlags))

fun WTSWaitSystemEvent(hServer: CValuesRef<*>?, EventMask: UInt, pEventFlags: CValuesRef<*>?): Int = memScoped { WTSWaitSystemEvent(hServer?.getPointer(this), EventMask, pEventFlags?.getPointer(this)) }

fun WTSVirtualChannelOpen(hServer: CPointer<*>?, SessionId: UInt, pVirtualName: CPointer<*>?): COpaquePointer? = proc(procs, 31, "WTSAPI32.dll", "WTSVirtualChannelOpen").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(address(hServer), SessionId.toInt(), address(pVirtualName)).toCPointer<COpaque>()

fun WTSVirtualChannelOpen(hServer: CValuesRef<*>?, SessionId: UInt, pVirtualName: CValuesRef<*>?): COpaquePointer? = memScoped { WTSVirtualChannelOpen(hServer?.getPointer(this), SessionId, pVirtualName?.getPointer(this)) }

fun WTSVirtualChannelOpenEx(SessionId: UInt, pVirtualName: CPointer<*>?, flags: UInt): COpaquePointer? = proc(procs, 32, "WTSAPI32.dll", "WTSVirtualChannelOpenEx").toCPointer<CFunction<(Int, Long, Int) -> Long>>()!!(SessionId.toInt(), address(pVirtualName), flags.toInt()).toCPointer<COpaque>()

fun WTSVirtualChannelOpenEx(SessionId: UInt, pVirtualName: CValuesRef<*>?, flags: UInt): COpaquePointer? = memScoped { WTSVirtualChannelOpenEx(SessionId, pVirtualName?.getPointer(this), flags) }

fun WTSVirtualChannelClose(hChannelHandle: CPointer<*>?): Int = proc(procs, 33, "WTSAPI32.dll", "WTSVirtualChannelClose").toCPointer<CFunction<(Long) -> Int>>()!!(address(hChannelHandle))

fun WTSVirtualChannelClose(hChannelHandle: CValuesRef<*>?): Int = memScoped { WTSVirtualChannelClose(hChannelHandle?.getPointer(this)) }

fun WTSVirtualChannelRead(hChannelHandle: CPointer<*>?, TimeOut: UInt, Buffer: CPointer<*>?, BufferSize: UInt, pBytesRead: CPointer<*>?): Int = proc(procs, 34, "WTSAPI32.dll", "WTSVirtualChannelRead").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(hChannelHandle), TimeOut.toInt(), address(Buffer), BufferSize.toInt(), address(pBytesRead))

fun WTSVirtualChannelRead(hChannelHandle: CValuesRef<*>?, TimeOut: UInt, Buffer: CValuesRef<*>?, BufferSize: UInt, pBytesRead: CValuesRef<*>?): Int = memScoped { WTSVirtualChannelRead(hChannelHandle?.getPointer(this), TimeOut, Buffer?.getPointer(this), BufferSize, pBytesRead?.getPointer(this)) }

fun WTSVirtualChannelWrite(hChannelHandle: CPointer<*>?, Buffer: CPointer<*>?, Length: UInt, pBytesWritten: CPointer<*>?): Int = proc(procs, 35, "WTSAPI32.dll", "WTSVirtualChannelWrite").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hChannelHandle), address(Buffer), Length.toInt(), address(pBytesWritten))

fun WTSVirtualChannelWrite(hChannelHandle: CValuesRef<*>?, Buffer: CValuesRef<*>?, Length: UInt, pBytesWritten: CValuesRef<*>?): Int = memScoped { WTSVirtualChannelWrite(hChannelHandle?.getPointer(this), Buffer?.getPointer(this), Length, pBytesWritten?.getPointer(this)) }

fun WTSVirtualChannelPurgeInput(hChannelHandle: CPointer<*>?): Int = proc(procs, 36, "WTSAPI32.dll", "WTSVirtualChannelPurgeInput").toCPointer<CFunction<(Long) -> Int>>()!!(address(hChannelHandle))

fun WTSVirtualChannelPurgeInput(hChannelHandle: CValuesRef<*>?): Int = memScoped { WTSVirtualChannelPurgeInput(hChannelHandle?.getPointer(this)) }

fun WTSVirtualChannelPurgeOutput(hChannelHandle: CPointer<*>?): Int = proc(procs, 37, "WTSAPI32.dll", "WTSVirtualChannelPurgeOutput").toCPointer<CFunction<(Long) -> Int>>()!!(address(hChannelHandle))

fun WTSVirtualChannelPurgeOutput(hChannelHandle: CValuesRef<*>?): Int = memScoped { WTSVirtualChannelPurgeOutput(hChannelHandle?.getPointer(this)) }

fun WTSVirtualChannelQuery(hChannelHandle: CPointer<*>?, param1: Int, ppBuffer: CPointer<*>?, pBytesReturned: CPointer<*>?): Int = proc(procs, 38, "WTSAPI32.dll", "WTSVirtualChannelQuery").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hChannelHandle), param1, address(ppBuffer), address(pBytesReturned))

fun WTSVirtualChannelQuery(hChannelHandle: CValuesRef<*>?, param1: Int, ppBuffer: CValuesRef<*>?, pBytesReturned: CValuesRef<*>?): Int = memScoped { WTSVirtualChannelQuery(hChannelHandle?.getPointer(this), param1, ppBuffer?.getPointer(this), pBytesReturned?.getPointer(this)) }

fun WTSFreeMemory(pMemory: CPointer<*>?): Unit = proc(procs, 39, "WTSAPI32.dll", "WTSFreeMemory").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pMemory))

fun WTSFreeMemory(pMemory: CValuesRef<*>?): Unit = memScoped { WTSFreeMemory(pMemory?.getPointer(this)) }

fun WTSRegisterSessionNotification(hWnd: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 40, "WTSAPI32.dll", "WTSRegisterSessionNotification").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hWnd), dwFlags.toInt())

fun WTSRegisterSessionNotification(hWnd: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { WTSRegisterSessionNotification(hWnd?.getPointer(this), dwFlags) }

fun WTSUnRegisterSessionNotification(hWnd: CPointer<*>?): Int = proc(procs, 41, "WTSAPI32.dll", "WTSUnRegisterSessionNotification").toCPointer<CFunction<(Long) -> Int>>()!!(address(hWnd))

fun WTSUnRegisterSessionNotification(hWnd: CValuesRef<*>?): Int = memScoped { WTSUnRegisterSessionNotification(hWnd?.getPointer(this)) }

fun WTSRegisterSessionNotificationEx(hServer: CPointer<*>?, hWnd: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 42, "WTSAPI32.dll", "WTSRegisterSessionNotificationEx").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hServer), address(hWnd), dwFlags.toInt())

fun WTSRegisterSessionNotificationEx(hServer: CValuesRef<*>?, hWnd: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { WTSRegisterSessionNotificationEx(hServer?.getPointer(this), hWnd?.getPointer(this), dwFlags) }

fun WTSUnRegisterSessionNotificationEx(hServer: CPointer<*>?, hWnd: CPointer<*>?): Int = proc(procs, 43, "WTSAPI32.dll", "WTSUnRegisterSessionNotificationEx").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hServer), address(hWnd))

fun WTSUnRegisterSessionNotificationEx(hServer: CValuesRef<*>?, hWnd: CValuesRef<*>?): Int = memScoped { WTSUnRegisterSessionNotificationEx(hServer?.getPointer(this), hWnd?.getPointer(this)) }

fun WTSQueryUserToken(SessionId: UInt, phToken: CPointer<*>?): Int = proc(procs, 44, "WTSAPI32.dll", "WTSQueryUserToken").toCPointer<CFunction<(Int, Long) -> Int>>()!!(SessionId.toInt(), address(phToken))

fun WTSQueryUserToken(SessionId: UInt, phToken: CValuesRef<*>?): Int = memScoped { WTSQueryUserToken(SessionId, phToken?.getPointer(this)) }

fun WTSFreeMemoryExW(WTSTypeClass: Int, pMemory: CPointer<*>?, NumberOfEntries: UInt): Int = proc(procs, 45, "WTSAPI32.dll", "WTSFreeMemoryExW").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(WTSTypeClass, address(pMemory), NumberOfEntries.toInt())

fun WTSFreeMemoryExW(WTSTypeClass: Int, pMemory: CValuesRef<*>?, NumberOfEntries: UInt): Int = memScoped { WTSFreeMemoryExW(WTSTypeClass, pMemory?.getPointer(this), NumberOfEntries) }

fun WTSFreeMemoryExA(WTSTypeClass: Int, pMemory: CPointer<*>?, NumberOfEntries: UInt): Int = proc(procs, 46, "WTSAPI32.dll", "WTSFreeMemoryExA").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(WTSTypeClass, address(pMemory), NumberOfEntries.toInt())

fun WTSFreeMemoryExA(WTSTypeClass: Int, pMemory: CValuesRef<*>?, NumberOfEntries: UInt): Int = memScoped { WTSFreeMemoryExA(WTSTypeClass, pMemory?.getPointer(this), NumberOfEntries) }

fun WTSEnumerateProcessesExW(hServer: CPointer<*>?, pLevel: CPointer<*>?, SessionId: UInt, ppProcessInfo: CPointer<*>?, pCount: CPointer<*>?): Int = proc(procs, 47, "WTSAPI32.dll", "WTSEnumerateProcessesExW").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(hServer), address(pLevel), SessionId.toInt(), address(ppProcessInfo), address(pCount))

fun WTSEnumerateProcessesExW(hServer: CValuesRef<*>?, pLevel: CValuesRef<*>?, SessionId: UInt, ppProcessInfo: CValuesRef<*>?, pCount: CValuesRef<*>?): Int = memScoped { WTSEnumerateProcessesExW(hServer?.getPointer(this), pLevel?.getPointer(this), SessionId, ppProcessInfo?.getPointer(this), pCount?.getPointer(this)) }

fun WTSEnumerateProcessesExA(hServer: CPointer<*>?, pLevel: CPointer<*>?, SessionId: UInt, ppProcessInfo: CPointer<*>?, pCount: CPointer<*>?): Int = proc(procs, 48, "WTSAPI32.dll", "WTSEnumerateProcessesExA").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(hServer), address(pLevel), SessionId.toInt(), address(ppProcessInfo), address(pCount))

fun WTSEnumerateProcessesExA(hServer: CValuesRef<*>?, pLevel: CValuesRef<*>?, SessionId: UInt, ppProcessInfo: CValuesRef<*>?, pCount: CValuesRef<*>?): Int = memScoped { WTSEnumerateProcessesExA(hServer?.getPointer(this), pLevel?.getPointer(this), SessionId, ppProcessInfo?.getPointer(this), pCount?.getPointer(this)) }

fun WTSEnumerateListenersW(hServer: CPointer<*>?, pReserved: CPointer<*>?, Reserved: UInt, pListeners: CPointer<*>?, pCount: CPointer<*>?): Int = proc(procs, 49, "WTSAPI32.dll", "WTSEnumerateListenersW").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(hServer), address(pReserved), Reserved.toInt(), address(pListeners), address(pCount))

fun WTSEnumerateListenersW(hServer: CValuesRef<*>?, pReserved: CValuesRef<*>?, Reserved: UInt, pListeners: CValuesRef<*>?, pCount: CValuesRef<*>?): Int = memScoped { WTSEnumerateListenersW(hServer?.getPointer(this), pReserved?.getPointer(this), Reserved, pListeners?.getPointer(this), pCount?.getPointer(this)) }

fun WTSEnumerateListenersA(hServer: CPointer<*>?, pReserved: CPointer<*>?, Reserved: UInt, pListeners: CPointer<*>?, pCount: CPointer<*>?): Int = proc(procs, 50, "WTSAPI32.dll", "WTSEnumerateListenersA").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(hServer), address(pReserved), Reserved.toInt(), address(pListeners), address(pCount))

fun WTSEnumerateListenersA(hServer: CValuesRef<*>?, pReserved: CValuesRef<*>?, Reserved: UInt, pListeners: CValuesRef<*>?, pCount: CValuesRef<*>?): Int = memScoped { WTSEnumerateListenersA(hServer?.getPointer(this), pReserved?.getPointer(this), Reserved, pListeners?.getPointer(this), pCount?.getPointer(this)) }

fun WTSQueryListenerConfigW(hServer: CPointer<*>?, pReserved: CPointer<*>?, Reserved: UInt, pListenerName: CPointer<*>?, pBuffer: CPointer<*>?): Int = proc(procs, 51, "WTSAPI32.dll", "WTSQueryListenerConfigW").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(hServer), address(pReserved), Reserved.toInt(), address(pListenerName), address(pBuffer))

fun WTSQueryListenerConfigW(hServer: CValuesRef<*>?, pReserved: CValuesRef<*>?, Reserved: UInt, pListenerName: CValuesRef<*>?, pBuffer: CValuesRef<*>?): Int = memScoped { WTSQueryListenerConfigW(hServer?.getPointer(this), pReserved?.getPointer(this), Reserved, pListenerName?.getPointer(this), pBuffer?.getPointer(this)) }

fun WTSQueryListenerConfigA(hServer: CPointer<*>?, pReserved: CPointer<*>?, Reserved: UInt, pListenerName: CPointer<*>?, pBuffer: CPointer<*>?): Int = proc(procs, 52, "WTSAPI32.dll", "WTSQueryListenerConfigA").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(hServer), address(pReserved), Reserved.toInt(), address(pListenerName), address(pBuffer))

fun WTSQueryListenerConfigA(hServer: CValuesRef<*>?, pReserved: CValuesRef<*>?, Reserved: UInt, pListenerName: CValuesRef<*>?, pBuffer: CValuesRef<*>?): Int = memScoped { WTSQueryListenerConfigA(hServer?.getPointer(this), pReserved?.getPointer(this), Reserved, pListenerName?.getPointer(this), pBuffer?.getPointer(this)) }

fun WTSCreateListenerW(hServer: CPointer<*>?, pReserved: CPointer<*>?, Reserved: UInt, pListenerName: CPointer<*>?, pBuffer: CPointer<*>?, flag: UInt): Int = proc(procs, 53, "WTSAPI32.dll", "WTSCreateListenerW").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int) -> Int>>()!!(address(hServer), address(pReserved), Reserved.toInt(), address(pListenerName), address(pBuffer), flag.toInt())

fun WTSCreateListenerW(hServer: CValuesRef<*>?, pReserved: CValuesRef<*>?, Reserved: UInt, pListenerName: CValuesRef<*>?, pBuffer: CValuesRef<*>?, flag: UInt): Int = memScoped { WTSCreateListenerW(hServer?.getPointer(this), pReserved?.getPointer(this), Reserved, pListenerName?.getPointer(this), pBuffer?.getPointer(this), flag) }

fun WTSCreateListenerA(hServer: CPointer<*>?, pReserved: CPointer<*>?, Reserved: UInt, pListenerName: CPointer<*>?, pBuffer: CPointer<*>?, flag: UInt): Int = proc(procs, 54, "WTSAPI32.dll", "WTSCreateListenerA").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int) -> Int>>()!!(address(hServer), address(pReserved), Reserved.toInt(), address(pListenerName), address(pBuffer), flag.toInt())

fun WTSCreateListenerA(hServer: CValuesRef<*>?, pReserved: CValuesRef<*>?, Reserved: UInt, pListenerName: CValuesRef<*>?, pBuffer: CValuesRef<*>?, flag: UInt): Int = memScoped { WTSCreateListenerA(hServer?.getPointer(this), pReserved?.getPointer(this), Reserved, pListenerName?.getPointer(this), pBuffer?.getPointer(this), flag) }

fun WTSSetListenerSecurityW(hServer: CPointer<*>?, pReserved: CPointer<*>?, Reserved: UInt, pListenerName: CPointer<*>?, SecurityInformation: UInt, pSecurityDescriptor: CPointer<*>?): Int = proc(procs, 55, "WTSAPI32.dll", "WTSSetListenerSecurityW").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(hServer), address(pReserved), Reserved.toInt(), address(pListenerName), SecurityInformation.toInt(), address(pSecurityDescriptor))

fun WTSSetListenerSecurityW(hServer: CValuesRef<*>?, pReserved: CValuesRef<*>?, Reserved: UInt, pListenerName: CValuesRef<*>?, SecurityInformation: UInt, pSecurityDescriptor: CValuesRef<*>?): Int = memScoped { WTSSetListenerSecurityW(hServer?.getPointer(this), pReserved?.getPointer(this), Reserved, pListenerName?.getPointer(this), SecurityInformation, pSecurityDescriptor?.getPointer(this)) }

fun WTSSetListenerSecurityA(hServer: CPointer<*>?, pReserved: CPointer<*>?, Reserved: UInt, pListenerName: CPointer<*>?, SecurityInformation: UInt, pSecurityDescriptor: CPointer<*>?): Int = proc(procs, 56, "WTSAPI32.dll", "WTSSetListenerSecurityA").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(hServer), address(pReserved), Reserved.toInt(), address(pListenerName), SecurityInformation.toInt(), address(pSecurityDescriptor))

fun WTSSetListenerSecurityA(hServer: CValuesRef<*>?, pReserved: CValuesRef<*>?, Reserved: UInt, pListenerName: CValuesRef<*>?, SecurityInformation: UInt, pSecurityDescriptor: CValuesRef<*>?): Int = memScoped { WTSSetListenerSecurityA(hServer?.getPointer(this), pReserved?.getPointer(this), Reserved, pListenerName?.getPointer(this), SecurityInformation, pSecurityDescriptor?.getPointer(this)) }

fun WTSGetListenerSecurityW(hServer: CPointer<*>?, pReserved: CPointer<*>?, Reserved: UInt, pListenerName: CPointer<*>?, SecurityInformation: UInt, pSecurityDescriptor: CPointer<*>?, nLength: UInt, lpnLengthNeeded: CPointer<*>?): Int = proc(procs, 57, "WTSAPI32.dll", "WTSGetListenerSecurityW").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(address(hServer), address(pReserved), Reserved.toInt(), address(pListenerName), SecurityInformation.toInt(), address(pSecurityDescriptor), nLength.toInt(), address(lpnLengthNeeded))

fun WTSGetListenerSecurityW(hServer: CValuesRef<*>?, pReserved: CValuesRef<*>?, Reserved: UInt, pListenerName: CValuesRef<*>?, SecurityInformation: UInt, pSecurityDescriptor: CValuesRef<*>?, nLength: UInt, lpnLengthNeeded: CValuesRef<*>?): Int = memScoped { WTSGetListenerSecurityW(hServer?.getPointer(this), pReserved?.getPointer(this), Reserved, pListenerName?.getPointer(this), SecurityInformation, pSecurityDescriptor?.getPointer(this), nLength, lpnLengthNeeded?.getPointer(this)) }

fun WTSGetListenerSecurityA(hServer: CPointer<*>?, pReserved: CPointer<*>?, Reserved: UInt, pListenerName: CPointer<*>?, SecurityInformation: UInt, pSecurityDescriptor: CPointer<*>?, nLength: UInt, lpnLengthNeeded: CPointer<*>?): Int = proc(procs, 58, "WTSAPI32.dll", "WTSGetListenerSecurityA").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(address(hServer), address(pReserved), Reserved.toInt(), address(pListenerName), SecurityInformation.toInt(), address(pSecurityDescriptor), nLength.toInt(), address(lpnLengthNeeded))

fun WTSGetListenerSecurityA(hServer: CValuesRef<*>?, pReserved: CValuesRef<*>?, Reserved: UInt, pListenerName: CValuesRef<*>?, SecurityInformation: UInt, pSecurityDescriptor: CValuesRef<*>?, nLength: UInt, lpnLengthNeeded: CValuesRef<*>?): Int = memScoped { WTSGetListenerSecurityA(hServer?.getPointer(this), pReserved?.getPointer(this), Reserved, pListenerName?.getPointer(this), SecurityInformation, pSecurityDescriptor?.getPointer(this), nLength, lpnLengthNeeded?.getPointer(this)) }

fun WTSCloudAuthOpen(activityId: CPointer<*>?): COpaquePointer? = proc(procs, 59, "WTSAPI32.dll", "WTSCloudAuthOpen").toCPointer<CFunction<(Long) -> Long>>()!!(address(activityId)).toCPointer<COpaque>()

fun WTSCloudAuthOpen(activityId: CValuesRef<*>?): COpaquePointer? = memScoped { WTSCloudAuthOpen(activityId?.getPointer(this)) }

fun WTSCloudAuthClose(cloudAuthHandle: CPointer<*>?): Unit = proc(procs, 60, "WTSAPI32.dll", "WTSCloudAuthClose").toCPointer<CFunction<(Long) -> Unit>>()!!(address(cloudAuthHandle))

fun WTSCloudAuthClose(cloudAuthHandle: CValuesRef<*>?): Unit = memScoped { WTSCloudAuthClose(cloudAuthHandle?.getPointer(this)) }

fun WTSCloudAuthGetServerNonce(cloudAuthHandle: CPointer<*>?, serverNonce: CPointer<*>?): Int = proc(procs, 61, "WTSAPI32.dll", "WTSCloudAuthGetServerNonce").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(cloudAuthHandle), address(serverNonce))

fun WTSCloudAuthGetServerNonce(cloudAuthHandle: CValuesRef<*>?, serverNonce: CValuesRef<*>?): Int = memScoped { WTSCloudAuthGetServerNonce(cloudAuthHandle?.getPointer(this), serverNonce?.getPointer(this)) }

fun WTSCloudAuthConvertAssertionToSerializedUserCredential(cloudAuthHandle: CPointer<*>?, assertion: CPointer<*>?, assertionLength: UInt, resourceId: CPointer<*>?, userCredential: CPointer<*>?): Int = proc(procs, 62, "WTSAPI32.dll", "WTSCloudAuthConvertAssertionToSerializedUserCredential").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(cloudAuthHandle), address(assertion), assertionLength.toInt(), address(resourceId), address(userCredential))

fun WTSCloudAuthConvertAssertionToSerializedUserCredential(cloudAuthHandle: CValuesRef<*>?, assertion: CValuesRef<*>?, assertionLength: UInt, resourceId: CValuesRef<*>?, userCredential: CValuesRef<*>?): Int = memScoped { WTSCloudAuthConvertAssertionToSerializedUserCredential(cloudAuthHandle?.getPointer(this), assertion?.getPointer(this), assertionLength, resourceId?.getPointer(this), userCredential?.getPointer(this)) }

fun WTSCloudAuthNetworkLogonWithSerializedCredential(cloudAuthHandle: CPointer<*>?, userCredential: CPointer<*>?, token: CPointer<*>?): Int = proc(procs, 63, "WTSAPI32.dll", "WTSCloudAuthNetworkLogonWithSerializedCredential").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(cloudAuthHandle), address(userCredential), address(token))

fun WTSCloudAuthNetworkLogonWithSerializedCredential(cloudAuthHandle: CValuesRef<*>?, userCredential: CValuesRef<*>?, token: CValuesRef<*>?): Int = memScoped { WTSCloudAuthNetworkLogonWithSerializedCredential(cloudAuthHandle?.getPointer(this), userCredential?.getPointer(this), token?.getPointer(this)) }

fun WTSCloudAuthDuplicateSerializedUserCredential(userCredential: CPointer<*>?, duplicatedUserCredential: CPointer<*>?): Int = proc(procs, 64, "WTSAPI32.dll", "WTSCloudAuthDuplicateSerializedUserCredential").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(userCredential), address(duplicatedUserCredential))

fun WTSCloudAuthDuplicateSerializedUserCredential(userCredential: CValuesRef<*>?, duplicatedUserCredential: CValuesRef<*>?): Int = memScoped { WTSCloudAuthDuplicateSerializedUserCredential(userCredential?.getPointer(this), duplicatedUserCredential?.getPointer(this)) }

fun WTSEnableChildSessions(bEnable: Int): Int = proc(procs, 65, "WTSAPI32.dll", "WTSEnableChildSessions").toCPointer<CFunction<(Int) -> Int>>()!!(bEnable)

fun WTSIsChildSessionsEnabled(pbEnabled: CPointer<*>?): Int = proc(procs, 66, "WTSAPI32.dll", "WTSIsChildSessionsEnabled").toCPointer<CFunction<(Long) -> Int>>()!!(address(pbEnabled))

fun WTSIsChildSessionsEnabled(pbEnabled: CValuesRef<*>?): Int = memScoped { WTSIsChildSessionsEnabled(pbEnabled?.getPointer(this)) }

fun WTSGetChildSessionId(pSessionId: CPointer<*>?): Int = proc(procs, 67, "WTSAPI32.dll", "WTSGetChildSessionId").toCPointer<CFunction<(Long) -> Int>>()!!(address(pSessionId))

fun WTSGetChildSessionId(pSessionId: CValuesRef<*>?): Int = memScoped { WTSGetChildSessionId(pSessionId?.getPointer(this)) }

fun WTSActiveSessionExists(pbActiveSessionExists: CPointer<*>?): Int = proc(procs, 68, "WTSAPI32.dll", "WTSActiveSessionExists").toCPointer<CFunction<(Long) -> Int>>()!!(address(pbActiveSessionExists))

fun WTSActiveSessionExists(pbActiveSessionExists: CValuesRef<*>?): Int = memScoped { WTSActiveSessionExists(pbActiveSessionExists?.getPointer(this)) }

fun WTSSetRenderHint(pRenderHintID: CPointer<*>?, hwndOwner: CPointer<*>?, renderHintType: UInt, cbHintDataLength: UInt, pHintData: CPointer<*>?): Int = proc(procs, 69, "WTSAPI32.dll", "WTSSetRenderHint").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(pRenderHintID), address(hwndOwner), renderHintType.toInt(), cbHintDataLength.toInt(), address(pHintData))

fun WTSSetRenderHint(pRenderHintID: CValuesRef<*>?, hwndOwner: CValuesRef<*>?, renderHintType: UInt, cbHintDataLength: UInt, pHintData: CValuesRef<*>?): Int = memScoped { WTSSetRenderHint(pRenderHintID?.getPointer(this), hwndOwner?.getPointer(this), renderHintType, cbHintDataLength, pHintData?.getPointer(this)) }

fun ProcessIdToSessionId(dwProcessId: UInt, pSessionId: CPointer<*>?): Int = proc(procs, 70, "KERNEL32.dll", "ProcessIdToSessionId").toCPointer<CFunction<(Int, Long) -> Int>>()!!(dwProcessId.toInt(), address(pSessionId))

fun ProcessIdToSessionId(dwProcessId: UInt, pSessionId: CValuesRef<*>?): Int = memScoped { ProcessIdToSessionId(dwProcessId, pSessionId?.getPointer(this)) }

fun WTSGetActiveConsoleSessionId(): UInt = proc(procs, 71, "KERNEL32.dll", "WTSGetActiveConsoleSessionId").toCPointer<CFunction<() -> Int>>()!!().toUInt()

class BITMAP_RENDERER_STATISTICS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwFramesDelivered: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFramesDropped: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class CHANNEL_DEF(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 1)

    val name: CPointer<ByteVar> get() = arrayMemberAt(0L)
    var options: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class CHANNEL_ENTRY_POINTS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var protocolVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pVirtualChannelInit: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pVirtualChannelOpen: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pVirtualChannelClose: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pVirtualChannelWrite: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class CHANNEL_PDU_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var length: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class CLIENT_DISPLAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var HorizontalResolution: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var VerticalResolution: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ColorDepth: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias CLIENT_MESSAGE_TYPE = Int

const val CLIENT_MESSAGE_CONNECTION_INVALID: Int = 0

const val CLIENT_MESSAGE_CONNECTION_STATUS: Int = 1

const val CLIENT_MESSAGE_CONNECTION_ERROR: Int = 2

typealias CONNECTION_CHANGE_NOTIFICATION = Int

const val CONNECTION_REQUEST_INVALID: Int = 0

const val CONNECTION_REQUEST_PENDING: Int = 1

const val CONNECTION_REQUEST_FAILED: Int = 2

const val CONNECTION_REQUEST_TIMEDOUT: Int = 3

const val CONNECTION_REQUEST_SUCCEEDED: Int = 4

const val CONNECTION_REQUEST_CANCELLED: Int = 5

const val CONNECTION_REQUEST_LB_COMPLETED: Int = 6

const val CONNECTION_REQUEST_QUERY_PL_COMPLETED: Int = 7

const val CONNECTION_REQUEST_ORCH_COMPLETED: Int = 8

private fun abiIADsTSUserEx_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsTSUserEx_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsTSUserEx_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsTSUserEx_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsTSUserEx_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsTSUserEx_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsTSUserEx_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsTSUserEx_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsTSUserEx_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsTSUserEx_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsTSUserEx_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsTSUserEx_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsTSUserEx_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsTSUserEx_20(self: COpaquePointer?, a0: Int): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsTSUserEx_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsTSUserEx_22(self: COpaquePointer?, a0: Int): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsTSUserEx_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsTSUserEx_24(self: COpaquePointer?, a0: Int): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsTSUserEx_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsTSUserEx_26(self: COpaquePointer?, a0: Int): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsTSUserEx_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsTSUserEx_28(self: COpaquePointer?, a0: Int): Int = method(self, 28).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsTSUserEx_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsTSUserEx_30(self: COpaquePointer?, a0: Int): Int = method(self, 30).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsTSUserEx_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsTSUserEx_32(self: COpaquePointer?, a0: Int): Int = method(self, 32).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsTSUserEx_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsTSUserEx_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsTSUserEx_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsTSUserEx_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IADsTSUserEx(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_TerminalServicesProfilePath(pVal: CPointer<*>?): Int = checkHresult(abiIADsTSUserEx_7(ptr, pVal))
    fun get_TerminalServicesProfilePath(pVal: CValuesRef<*>?): Int = memScoped { get_TerminalServicesProfilePath(pVal?.getPointer(this)) }
    fun put_TerminalServicesProfilePath(pNewVal: CPointer<*>?): Int = checkHresult(abiIADsTSUserEx_8(ptr, pNewVal))
    fun put_TerminalServicesProfilePath(pNewVal: CValuesRef<*>?): Int = memScoped { put_TerminalServicesProfilePath(pNewVal?.getPointer(this)) }
    fun get_TerminalServicesHomeDirectory(pVal: CPointer<*>?): Int = checkHresult(abiIADsTSUserEx_9(ptr, pVal))
    fun get_TerminalServicesHomeDirectory(pVal: CValuesRef<*>?): Int = memScoped { get_TerminalServicesHomeDirectory(pVal?.getPointer(this)) }
    fun put_TerminalServicesHomeDirectory(pNewVal: CPointer<*>?): Int = checkHresult(abiIADsTSUserEx_10(ptr, pNewVal))
    fun put_TerminalServicesHomeDirectory(pNewVal: CValuesRef<*>?): Int = memScoped { put_TerminalServicesHomeDirectory(pNewVal?.getPointer(this)) }
    fun get_TerminalServicesHomeDrive(pVal: CPointer<*>?): Int = checkHresult(abiIADsTSUserEx_11(ptr, pVal))
    fun get_TerminalServicesHomeDrive(pVal: CValuesRef<*>?): Int = memScoped { get_TerminalServicesHomeDrive(pVal?.getPointer(this)) }
    fun put_TerminalServicesHomeDrive(pNewVal: CPointer<*>?): Int = checkHresult(abiIADsTSUserEx_12(ptr, pNewVal))
    fun put_TerminalServicesHomeDrive(pNewVal: CValuesRef<*>?): Int = memScoped { put_TerminalServicesHomeDrive(pNewVal?.getPointer(this)) }
    fun get_AllowLogon(pVal: CPointer<*>?): Int = checkHresult(abiIADsTSUserEx_13(ptr, pVal))
    fun get_AllowLogon(pVal: CValuesRef<*>?): Int = memScoped { get_AllowLogon(pVal?.getPointer(this)) }
    fun put_AllowLogon(NewVal: Int): Int = checkHresult(abiIADsTSUserEx_14(ptr, NewVal))
    fun get_EnableRemoteControl(pVal: CPointer<*>?): Int = checkHresult(abiIADsTSUserEx_15(ptr, pVal))
    fun get_EnableRemoteControl(pVal: CValuesRef<*>?): Int = memScoped { get_EnableRemoteControl(pVal?.getPointer(this)) }
    fun put_EnableRemoteControl(NewVal: Int): Int = checkHresult(abiIADsTSUserEx_16(ptr, NewVal))
    fun get_MaxDisconnectionTime(pVal: CPointer<*>?): Int = checkHresult(abiIADsTSUserEx_17(ptr, pVal))
    fun get_MaxDisconnectionTime(pVal: CValuesRef<*>?): Int = memScoped { get_MaxDisconnectionTime(pVal?.getPointer(this)) }
    fun put_MaxDisconnectionTime(NewVal: Int): Int = checkHresult(abiIADsTSUserEx_18(ptr, NewVal))
    fun get_MaxConnectionTime(pVal: CPointer<*>?): Int = checkHresult(abiIADsTSUserEx_19(ptr, pVal))
    fun get_MaxConnectionTime(pVal: CValuesRef<*>?): Int = memScoped { get_MaxConnectionTime(pVal?.getPointer(this)) }
    fun put_MaxConnectionTime(NewVal: Int): Int = checkHresult(abiIADsTSUserEx_20(ptr, NewVal))
    fun get_MaxIdleTime(pVal: CPointer<*>?): Int = checkHresult(abiIADsTSUserEx_21(ptr, pVal))
    fun get_MaxIdleTime(pVal: CValuesRef<*>?): Int = memScoped { get_MaxIdleTime(pVal?.getPointer(this)) }
    fun put_MaxIdleTime(NewVal: Int): Int = checkHresult(abiIADsTSUserEx_22(ptr, NewVal))
    fun get_ReconnectionAction(pNewVal: CPointer<*>?): Int = checkHresult(abiIADsTSUserEx_23(ptr, pNewVal))
    fun get_ReconnectionAction(pNewVal: CValuesRef<*>?): Int = memScoped { get_ReconnectionAction(pNewVal?.getPointer(this)) }
    fun put_ReconnectionAction(NewVal: Int): Int = checkHresult(abiIADsTSUserEx_24(ptr, NewVal))
    fun get_BrokenConnectionAction(pNewVal: CPointer<*>?): Int = checkHresult(abiIADsTSUserEx_25(ptr, pNewVal))
    fun get_BrokenConnectionAction(pNewVal: CValuesRef<*>?): Int = memScoped { get_BrokenConnectionAction(pNewVal?.getPointer(this)) }
    fun put_BrokenConnectionAction(NewVal: Int): Int = checkHresult(abiIADsTSUserEx_26(ptr, NewVal))
    fun get_ConnectClientDrivesAtLogon(pNewVal: CPointer<*>?): Int = checkHresult(abiIADsTSUserEx_27(ptr, pNewVal))
    fun get_ConnectClientDrivesAtLogon(pNewVal: CValuesRef<*>?): Int = memScoped { get_ConnectClientDrivesAtLogon(pNewVal?.getPointer(this)) }
    fun put_ConnectClientDrivesAtLogon(NewVal: Int): Int = checkHresult(abiIADsTSUserEx_28(ptr, NewVal))
    fun get_ConnectClientPrintersAtLogon(pVal: CPointer<*>?): Int = checkHresult(abiIADsTSUserEx_29(ptr, pVal))
    fun get_ConnectClientPrintersAtLogon(pVal: CValuesRef<*>?): Int = memScoped { get_ConnectClientPrintersAtLogon(pVal?.getPointer(this)) }
    fun put_ConnectClientPrintersAtLogon(NewVal: Int): Int = checkHresult(abiIADsTSUserEx_30(ptr, NewVal))
    fun get_DefaultToMainPrinter(pVal: CPointer<*>?): Int = checkHresult(abiIADsTSUserEx_31(ptr, pVal))
    fun get_DefaultToMainPrinter(pVal: CValuesRef<*>?): Int = memScoped { get_DefaultToMainPrinter(pVal?.getPointer(this)) }
    fun put_DefaultToMainPrinter(NewVal: Int): Int = checkHresult(abiIADsTSUserEx_32(ptr, NewVal))
    fun get_TerminalServicesWorkDirectory(pVal: CPointer<*>?): Int = checkHresult(abiIADsTSUserEx_33(ptr, pVal))
    fun get_TerminalServicesWorkDirectory(pVal: CValuesRef<*>?): Int = memScoped { get_TerminalServicesWorkDirectory(pVal?.getPointer(this)) }
    fun put_TerminalServicesWorkDirectory(pNewVal: CPointer<*>?): Int = checkHresult(abiIADsTSUserEx_34(ptr, pNewVal))
    fun put_TerminalServicesWorkDirectory(pNewVal: CValuesRef<*>?): Int = memScoped { put_TerminalServicesWorkDirectory(pNewVal?.getPointer(this)) }
    fun get_TerminalServicesInitialProgram(pVal: CPointer<*>?): Int = checkHresult(abiIADsTSUserEx_35(ptr, pVal))
    fun get_TerminalServicesInitialProgram(pVal: CValuesRef<*>?): Int = memScoped { get_TerminalServicesInitialProgram(pVal?.getPointer(this)) }
    fun put_TerminalServicesInitialProgram(pNewVal: CPointer<*>?): Int = checkHresult(abiIADsTSUserEx_36(ptr, pNewVal))
    fun put_TerminalServicesInitialProgram(pNewVal: CValuesRef<*>?): Int = memScoped { put_TerminalServicesInitialProgram(pNewVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc4930e79u, 0x2989u, 0x4462u, 0x8a602fcf2f2955efuL)
    }
}

interface IADsTSUserExImpl : windows.win32.system.com.IDispatchImpl {
    fun get_TerminalServicesProfilePath(pVal: COpaquePointer?): Int
    fun put_TerminalServicesProfilePath(pNewVal: COpaquePointer?): Int
    fun get_TerminalServicesHomeDirectory(pVal: COpaquePointer?): Int
    fun put_TerminalServicesHomeDirectory(pNewVal: COpaquePointer?): Int
    fun get_TerminalServicesHomeDrive(pVal: COpaquePointer?): Int
    fun put_TerminalServicesHomeDrive(pNewVal: COpaquePointer?): Int
    fun get_AllowLogon(pVal: COpaquePointer?): Int
    fun put_AllowLogon(NewVal: Int): Int
    fun get_EnableRemoteControl(pVal: COpaquePointer?): Int
    fun put_EnableRemoteControl(NewVal: Int): Int
    fun get_MaxDisconnectionTime(pVal: COpaquePointer?): Int
    fun put_MaxDisconnectionTime(NewVal: Int): Int
    fun get_MaxConnectionTime(pVal: COpaquePointer?): Int
    fun put_MaxConnectionTime(NewVal: Int): Int
    fun get_MaxIdleTime(pVal: COpaquePointer?): Int
    fun put_MaxIdleTime(NewVal: Int): Int
    fun get_ReconnectionAction(pNewVal: COpaquePointer?): Int
    fun put_ReconnectionAction(NewVal: Int): Int
    fun get_BrokenConnectionAction(pNewVal: COpaquePointer?): Int
    fun put_BrokenConnectionAction(NewVal: Int): Int
    fun get_ConnectClientDrivesAtLogon(pNewVal: COpaquePointer?): Int
    fun put_ConnectClientDrivesAtLogon(NewVal: Int): Int
    fun get_ConnectClientPrintersAtLogon(pVal: COpaquePointer?): Int
    fun put_ConnectClientPrintersAtLogon(NewVal: Int): Int
    fun get_DefaultToMainPrinter(pVal: COpaquePointer?): Int
    fun put_DefaultToMainPrinter(NewVal: Int): Int
    fun get_TerminalServicesWorkDirectory(pVal: COpaquePointer?): Int
    fun put_TerminalServicesWorkDirectory(pNewVal: COpaquePointer?): Int
    fun get_TerminalServicesInitialProgram(pVal: COpaquePointer?): Int
    fun put_TerminalServicesInitialProgram(pNewVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc4930e79u, 0x2989u, 0x4462u, 0x8a602fcf2f2955efuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc4930e79u, 0x2989u, 0x4462u, 0x8a602fcf2f2955efuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsTSUserExImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsTSUserExImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsTSUserExImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsTSUserExImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsTSUserExImpl).get_TerminalServicesProfilePath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsTSUserExImpl).put_TerminalServicesProfilePath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsTSUserExImpl).get_TerminalServicesHomeDirectory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsTSUserExImpl).put_TerminalServicesHomeDirectory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsTSUserExImpl).get_TerminalServicesHomeDrive(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsTSUserExImpl).put_TerminalServicesHomeDrive(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsTSUserExImpl).get_AllowLogon(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsTSUserExImpl).put_AllowLogon(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsTSUserExImpl).get_EnableRemoteControl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsTSUserExImpl).put_EnableRemoteControl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsTSUserExImpl).get_MaxDisconnectionTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsTSUserExImpl).put_MaxDisconnectionTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsTSUserExImpl).get_MaxConnectionTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsTSUserExImpl).put_MaxConnectionTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsTSUserExImpl).get_MaxIdleTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsTSUserExImpl).put_MaxIdleTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsTSUserExImpl).get_ReconnectionAction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsTSUserExImpl).put_ReconnectionAction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsTSUserExImpl).get_BrokenConnectionAction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsTSUserExImpl).put_BrokenConnectionAction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsTSUserExImpl).get_ConnectClientDrivesAtLogon(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsTSUserExImpl).put_ConnectClientDrivesAtLogon(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsTSUserExImpl).get_ConnectClientPrintersAtLogon(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsTSUserExImpl).put_ConnectClientPrintersAtLogon(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsTSUserExImpl).get_DefaultToMainPrinter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsTSUserExImpl).put_DefaultToMainPrinter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsTSUserExImpl).get_TerminalServicesWorkDirectory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsTSUserExImpl).put_TerminalServicesWorkDirectory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsTSUserExImpl).get_TerminalServicesInitialProgram(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsTSUserExImpl).put_TerminalServicesInitialProgram(a0) } },
            ))
        }
    }
}

private fun abiIAudioDeviceEndpoint_3(self: COpaquePointer?, a0: Long, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiIAudioDeviceEndpoint_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioDeviceEndpoint_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioDeviceEndpoint_6(self: COpaquePointer?, a0: ULong, a1: Long, a2: Long, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1, a2, a3.toInt(), address(a4), address(a5))

open class IAudioDeviceEndpoint(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetBuffer(MaxPeriod: Long, u32LatencyCoefficient: UInt): Int = checkHresult(abiIAudioDeviceEndpoint_3(ptr, MaxPeriod, u32LatencyCoefficient))
    fun GetRTCaps(pbIsRTCapable: CPointer<*>?): Int = checkHresult(abiIAudioDeviceEndpoint_4(ptr, pbIsRTCapable))
    fun GetRTCaps(pbIsRTCapable: CValuesRef<*>?): Int = memScoped { GetRTCaps(pbIsRTCapable?.getPointer(this)) }
    fun GetEventDrivenCapable(pbisEventCapable: CPointer<*>?): Int = checkHresult(abiIAudioDeviceEndpoint_5(ptr, pbisEventCapable))
    fun GetEventDrivenCapable(pbisEventCapable: CValuesRef<*>?): Int = memScoped { GetEventDrivenCapable(pbisEventCapable?.getPointer(this)) }
    fun WriteExclusiveModeParametersToSharedMemory(hTargetProcess: ULong, hnsPeriod: Long, hnsBufferDuration: Long, u32LatencyCoefficient: UInt, pu32SharedMemorySize: CPointer<*>?, phSharedMemory: CPointer<*>?): Int = checkHresult(abiIAudioDeviceEndpoint_6(ptr, hTargetProcess, hnsPeriod, hnsBufferDuration, u32LatencyCoefficient, pu32SharedMemorySize, phSharedMemory))
    fun WriteExclusiveModeParametersToSharedMemory(hTargetProcess: ULong, hnsPeriod: Long, hnsBufferDuration: Long, u32LatencyCoefficient: UInt, pu32SharedMemorySize: CValuesRef<*>?, phSharedMemory: CValuesRef<*>?): Int = memScoped { WriteExclusiveModeParametersToSharedMemory(hTargetProcess, hnsPeriod, hnsBufferDuration, u32LatencyCoefficient, pu32SharedMemorySize?.getPointer(this), phSharedMemory?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd4952f5au, 0xa0b2u, 0x4cc4u, 0x8b829358488dd8acuL)
    }
}

interface IAudioDeviceEndpointImpl {
    fun SetBuffer(MaxPeriod: Long, u32LatencyCoefficient: UInt): Int
    fun GetRTCaps(pbIsRTCapable: COpaquePointer?): Int
    fun GetEventDrivenCapable(pbisEventCapable: COpaquePointer?): Int
    fun WriteExclusiveModeParametersToSharedMemory(hTargetProcess: ULong, hnsPeriod: Long, hnsBufferDuration: Long, u32LatencyCoefficient: UInt, pu32SharedMemorySize: COpaquePointer?, phSharedMemory: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd4952f5au, 0xa0b2u, 0x4cc4u, 0x8b829358488dd8acuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd4952f5au, 0xa0b2u, 0x4cc4u, 0x8b829358488dd8acuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Long, a1: UInt -> implemented(self) { (it as IAudioDeviceEndpointImpl).SetBuffer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioDeviceEndpointImpl).GetRTCaps(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioDeviceEndpointImpl).GetEventDrivenCapable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Long, a2: Long, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IAudioDeviceEndpointImpl).WriteExclusiveModeParametersToSharedMemory(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiIAudioEndpoint_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioEndpoint_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioEndpoint_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioEndpoint_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAudioEndpoint_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAudioEndpoint(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetFrameFormat(ppFormat: CPointer<*>?): Int = checkHresult(abiIAudioEndpoint_3(ptr, ppFormat))
    fun GetFrameFormat(ppFormat: CValuesRef<*>?): Int = memScoped { GetFrameFormat(ppFormat?.getPointer(this)) }
    fun GetFramesPerPacket(pFramesPerPacket: CPointer<*>?): Int = checkHresult(abiIAudioEndpoint_4(ptr, pFramesPerPacket))
    fun GetFramesPerPacket(pFramesPerPacket: CValuesRef<*>?): Int = memScoped { GetFramesPerPacket(pFramesPerPacket?.getPointer(this)) }
    fun GetLatency(pLatency: CPointer<*>?): Int = checkHresult(abiIAudioEndpoint_5(ptr, pLatency))
    fun GetLatency(pLatency: CValuesRef<*>?): Int = memScoped { GetLatency(pLatency?.getPointer(this)) }
    fun SetStreamFlags(streamFlags: UInt): Int = checkHresult(abiIAudioEndpoint_6(ptr, streamFlags))
    fun SetEventHandle(eventHandle: CPointer<*>?): Int = checkHresult(abiIAudioEndpoint_7(ptr, eventHandle))
    fun SetEventHandle(eventHandle: CValuesRef<*>?): Int = memScoped { SetEventHandle(eventHandle?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30a99515u, 0x1527u, 0x4451u, 0xaf9f00c5f0234dafuL)
    }
}

interface IAudioEndpointImpl {
    fun GetFrameFormat(ppFormat: COpaquePointer?): Int
    fun GetFramesPerPacket(pFramesPerPacket: COpaquePointer?): Int
    fun GetLatency(pLatency: COpaquePointer?): Int
    fun SetStreamFlags(streamFlags: UInt): Int
    fun SetEventHandle(eventHandle: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30a99515u, 0x1527u, 0x4451u, 0xaf9f00c5f0234dafuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x30a99515u, 0x1527u, 0x4451u, 0xaf9f00c5f0234dafuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioEndpointImpl).GetFrameFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioEndpointImpl).GetFramesPerPacket(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioEndpointImpl).GetLatency(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IAudioEndpointImpl).SetStreamFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioEndpointImpl).SetEventHandle(a0) } },
            ))
        }
    }
}

private fun abiIAudioEndpointControl_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAudioEndpointControl_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAudioEndpointControl_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IAudioEndpointControl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Start(): Int = checkHresult(abiIAudioEndpointControl_3(ptr))
    fun Reset(): Int = checkHresult(abiIAudioEndpointControl_4(ptr))
    fun Stop(): Int = checkHresult(abiIAudioEndpointControl_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc684b72au, 0x6df4u, 0x4774u, 0xbdf976b77509b653uL)
    }
}

interface IAudioEndpointControlImpl {
    fun Start(): Int
    fun Reset(): Int
    fun Stop(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc684b72au, 0x6df4u, 0x4774u, 0xbdf976b77509b653uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc684b72au, 0x6df4u, 0x4774u, 0xbdf976b77509b653uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAudioEndpointControlImpl).Start() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAudioEndpointControlImpl).Reset() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAudioEndpointControlImpl).Stop() } },
            ))
        }
    }
}

private fun abiIAudioEndpointRT_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Unit = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1))

private fun abiIAudioEndpointRT_4(self: COpaquePointer?): Unit = method(self, 4).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiIAudioEndpointRT_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAudioEndpointRT_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IAudioEndpointRT(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCurrentPadding(pPadding: CPointer<*>?, pAeCurrentPosition: CPointer<*>?): Unit = abiIAudioEndpointRT_3(ptr, pPadding, pAeCurrentPosition)
    fun GetCurrentPadding(pPadding: CValuesRef<*>?, pAeCurrentPosition: CValuesRef<*>?): Unit = memScoped { GetCurrentPadding(pPadding?.getPointer(this), pAeCurrentPosition?.getPointer(this)) }
    fun ProcessingComplete(): Unit = abiIAudioEndpointRT_4(ptr)
    fun SetPinInactive(): Int = checkHresult(abiIAudioEndpointRT_5(ptr))
    fun SetPinActive(): Int = checkHresult(abiIAudioEndpointRT_6(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdfd2005fu, 0xa6e5u, 0x4d39u, 0xa265939ada9fbb4duL)
    }
}

interface IAudioEndpointRTImpl {
    fun SetPinInactive(): Int
    fun SetPinActive(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdfd2005fu, 0xa6e5u, 0x4d39u, 0xa265939ada9fbb4duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdfd2005fu, 0xa6e5u, 0x4d39u, 0xa265939ada9fbb4duL)), listOf(
                null,
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAudioEndpointRTImpl).SetPinInactive() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAudioEndpointRTImpl).SetPinActive() } },
            ))
        }
    }
}

private fun abiIAudioInputEndpointRT_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Unit = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1))

private fun abiIAudioInputEndpointRT_4(self: COpaquePointer?, a0: UInt, a1: ULong): Unit = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Unit>>()!!(address(self), a0.toInt(), a1.toLong())

private fun abiIAudioInputEndpointRT_5(self: COpaquePointer?): Unit = method(self, 5).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

open class IAudioInputEndpointRT(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetInputDataPointer(pConnectionProperty: CPointer<*>?, pAeTimeStamp: CPointer<*>?): Unit = abiIAudioInputEndpointRT_3(ptr, pConnectionProperty, pAeTimeStamp)
    fun GetInputDataPointer(pConnectionProperty: CValuesRef<*>?, pAeTimeStamp: CValuesRef<*>?): Unit = memScoped { GetInputDataPointer(pConnectionProperty?.getPointer(this), pAeTimeStamp?.getPointer(this)) }
    fun ReleaseInputDataPointer(u32FrameCount: UInt, pDataPointer: ULong): Unit = abiIAudioInputEndpointRT_4(ptr, u32FrameCount, pDataPointer)
    fun PulseEndpoint(): Unit = abiIAudioInputEndpointRT_5(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8026ab61u, 0x92b2u, 0x43c1u, 0xa1df5c37ebd08d82uL)
    }
}

interface IAudioInputEndpointRTImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8026ab61u, 0x92b2u, 0x43c1u, 0xa1df5c37ebd08d82uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8026ab61u, 0x92b2u, 0x43c1u, 0xa1df5c37ebd08d82uL)), listOf(
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiIAudioOutputEndpointRT_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): ULong = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(address(self), a0.toInt(), address(a1)).toULong()

private fun abiIAudioOutputEndpointRT_4(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 4).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIAudioOutputEndpointRT_5(self: COpaquePointer?): Unit = method(self, 5).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

open class IAudioOutputEndpointRT(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetOutputDataPointer(u32FrameCount: UInt, pAeTimeStamp: CPointer<*>?): ULong = abiIAudioOutputEndpointRT_3(ptr, u32FrameCount, pAeTimeStamp)
    fun GetOutputDataPointer(u32FrameCount: UInt, pAeTimeStamp: CValuesRef<*>?): ULong = memScoped { GetOutputDataPointer(u32FrameCount, pAeTimeStamp?.getPointer(this)) }
    fun ReleaseOutputDataPointer(pConnectionProperty: CPointer<*>?): Unit = abiIAudioOutputEndpointRT_4(ptr, pConnectionProperty)
    fun ReleaseOutputDataPointer(pConnectionProperty: CValuesRef<*>?): Unit = memScoped { ReleaseOutputDataPointer(pConnectionProperty?.getPointer(this)) }
    fun PulseEndpoint(): Unit = abiIAudioOutputEndpointRT_5(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8fa906e4u, 0xc31cu, 0x4e31u, 0x932e19a66385e9aauL)
    }
}

interface IAudioOutputEndpointRTImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8fa906e4u, 0xc31cu, 0x4e31u, 0x932e19a66385e9aauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8fa906e4u, 0xc31cu, 0x4e31u, 0x932e19a66385e9aauL)), listOf(
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiIRemoteDesktopClient_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRemoteDesktopClient_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRemoteDesktopClient_9(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIRemoteDesktopClient_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteDesktopClient_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteDesktopClient_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteDesktopClient_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteDesktopClient_14(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIRemoteDesktopClient_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRemoteDesktopClient_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IRemoteDesktopClient(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Connect(): Int = checkHresult(abiIRemoteDesktopClient_7(ptr))
    fun Disconnect(): Int = checkHresult(abiIRemoteDesktopClient_8(ptr))
    fun Reconnect(width: UInt, height: UInt): Int = checkHresult(abiIRemoteDesktopClient_9(ptr, width, height))
    fun get_Settings(settings: CPointer<*>?): Int = checkHresult(abiIRemoteDesktopClient_10(ptr, settings))
    fun get_Settings(settings: CValuesRef<*>?): Int = memScoped { get_Settings(settings?.getPointer(this)) }
    fun get_Actions(actions: CPointer<*>?): Int = checkHresult(abiIRemoteDesktopClient_11(ptr, actions))
    fun get_Actions(actions: CValuesRef<*>?): Int = memScoped { get_Actions(actions?.getPointer(this)) }
    fun get_TouchPointer(touchPointer: CPointer<*>?): Int = checkHresult(abiIRemoteDesktopClient_12(ptr, touchPointer))
    fun get_TouchPointer(touchPointer: CValuesRef<*>?): Int = memScoped { get_TouchPointer(touchPointer?.getPointer(this)) }
    fun DeleteSavedCredentials(serverName: CPointer<*>?): Int = checkHresult(abiIRemoteDesktopClient_13(ptr, serverName))
    fun DeleteSavedCredentials(serverName: CValuesRef<*>?): Int = memScoped { DeleteSavedCredentials(serverName?.getPointer(this)) }
    fun UpdateSessionDisplaySettings(width: UInt, height: UInt): Int = checkHresult(abiIRemoteDesktopClient_14(ptr, width, height))
    fun attachEvent(eventName: CPointer<*>?, callback: CPointer<*>?): Int = checkHresult(abiIRemoteDesktopClient_15(ptr, eventName, callback))
    fun attachEvent(eventName: CValuesRef<*>?, callback: CValuesRef<*>?): Int = memScoped { attachEvent(eventName?.getPointer(this), callback?.getPointer(this)) }
    fun detachEvent(eventName: CPointer<*>?, callback: CPointer<*>?): Int = checkHresult(abiIRemoteDesktopClient_16(ptr, eventName, callback))
    fun detachEvent(eventName: CValuesRef<*>?, callback: CValuesRef<*>?): Int = memScoped { detachEvent(eventName?.getPointer(this), callback?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x57d25668u, 0x625au, 0x4905u, 0xbe4e304caa13f89cuL)
    }
}

interface IRemoteDesktopClientImpl : windows.win32.system.com.IDispatchImpl {
    fun Connect(): Int
    fun Disconnect(): Int
    fun Reconnect(width: UInt, height: UInt): Int
    fun get_Settings(settings: COpaquePointer?): Int
    fun get_Actions(actions: COpaquePointer?): Int
    fun get_TouchPointer(touchPointer: COpaquePointer?): Int
    fun DeleteSavedCredentials(serverName: COpaquePointer?): Int
    fun UpdateSessionDisplaySettings(width: UInt, height: UInt): Int
    fun attachEvent(eventName: COpaquePointer?, callback: COpaquePointer?): Int
    fun detachEvent(eventName: COpaquePointer?, callback: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x57d25668u, 0x625au, 0x4905u, 0xbe4e304caa13f89cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x57d25668u, 0x625au, 0x4905u, 0xbe4e304caa13f89cuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRemoteDesktopClientImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRemoteDesktopClientImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRemoteDesktopClientImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRemoteDesktopClientImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRemoteDesktopClientImpl).Connect() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRemoteDesktopClientImpl).Disconnect() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IRemoteDesktopClientImpl).Reconnect(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRemoteDesktopClientImpl).get_Settings(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRemoteDesktopClientImpl).get_Actions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRemoteDesktopClientImpl).get_TouchPointer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRemoteDesktopClientImpl).DeleteSavedCredentials(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IRemoteDesktopClientImpl).UpdateSessionDisplaySettings(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRemoteDesktopClientImpl).attachEvent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRemoteDesktopClientImpl).detachEvent(a0, a1) } },
            ))
        }
    }
}

private fun abiIRemoteDesktopClientActions_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRemoteDesktopClientActions_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRemoteDesktopClientActions_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIRemoteDesktopClientActions_10(self: COpaquePointer?, a0: Int, a1: Int, a2: UInt, a3: UInt, a4: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2.toInt(), a3.toInt(), address(a4))

open class IRemoteDesktopClientActions(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun SuspendScreenUpdates(): Int = checkHresult(abiIRemoteDesktopClientActions_7(ptr))
    fun ResumeScreenUpdates(): Int = checkHresult(abiIRemoteDesktopClientActions_8(ptr))
    fun ExecuteRemoteAction(remoteAction: Int): Int = checkHresult(abiIRemoteDesktopClientActions_9(ptr, remoteAction))
    fun GetSnapshot(snapshotEncoding: Int, snapshotFormat: Int, snapshotWidth: UInt, snapshotHeight: UInt, snapshotData: CPointer<*>?): Int = checkHresult(abiIRemoteDesktopClientActions_10(ptr, snapshotEncoding, snapshotFormat, snapshotWidth, snapshotHeight, snapshotData))
    fun GetSnapshot(snapshotEncoding: Int, snapshotFormat: Int, snapshotWidth: UInt, snapshotHeight: UInt, snapshotData: CValuesRef<*>?): Int = memScoped { GetSnapshot(snapshotEncoding, snapshotFormat, snapshotWidth, snapshotHeight, snapshotData?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7d54bc4eu, 0x1028u, 0x45d4u, 0x8b0ab9b6bffba176uL)
    }
}

interface IRemoteDesktopClientActionsImpl : windows.win32.system.com.IDispatchImpl {
    fun SuspendScreenUpdates(): Int
    fun ResumeScreenUpdates(): Int
    fun ExecuteRemoteAction(remoteAction: Int): Int
    fun GetSnapshot(snapshotEncoding: Int, snapshotFormat: Int, snapshotWidth: UInt, snapshotHeight: UInt, snapshotData: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7d54bc4eu, 0x1028u, 0x45d4u, 0x8b0ab9b6bffba176uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7d54bc4eu, 0x1028u, 0x45d4u, 0x8b0ab9b6bffba176uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRemoteDesktopClientActionsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRemoteDesktopClientActionsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRemoteDesktopClientActionsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRemoteDesktopClientActionsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRemoteDesktopClientActionsImpl).SuspendScreenUpdates() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRemoteDesktopClientActionsImpl).ResumeScreenUpdates() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRemoteDesktopClientActionsImpl).ExecuteRemoteAction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRemoteDesktopClientActionsImpl).GetSnapshot(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIRemoteDesktopClientSettings_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteDesktopClientSettings_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteDesktopClientSettings_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRemoteDesktopClientSettings_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class IRemoteDesktopClientSettings(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun ApplySettings(rdpFileContents: CPointer<*>?): Int = checkHresult(abiIRemoteDesktopClientSettings_7(ptr, rdpFileContents))
    fun ApplySettings(rdpFileContents: CValuesRef<*>?): Int = memScoped { ApplySettings(rdpFileContents?.getPointer(this)) }
    fun RetrieveSettings(rdpFileContents: CPointer<*>?): Int = checkHresult(abiIRemoteDesktopClientSettings_8(ptr, rdpFileContents))
    fun RetrieveSettings(rdpFileContents: CValuesRef<*>?): Int = memScoped { RetrieveSettings(rdpFileContents?.getPointer(this)) }
    fun GetRdpProperty(propertyName: CPointer<*>?, value0: CPointer<*>?): Int = checkHresult(abiIRemoteDesktopClientSettings_9(ptr, propertyName, value0))
    fun GetRdpProperty(propertyName: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { GetRdpProperty(propertyName?.getPointer(this), value0?.getPointer(this)) }
    fun SetRdpProperty(propertyName: CPointer<*>?, value0: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIRemoteDesktopClientSettings_10(ptr, propertyName, value0))
    fun SetRdpProperty(propertyName: CValuesRef<*>?, value0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { SetRdpProperty(propertyName?.getPointer(this), value0) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x48a0f2a7u, 0x2713u, 0x431fu, 0xbbac6f4558e7d64duL)
    }
}

interface IRemoteDesktopClientSettingsImpl : windows.win32.system.com.IDispatchImpl {
    fun ApplySettings(rdpFileContents: COpaquePointer?): Int
    fun RetrieveSettings(rdpFileContents: COpaquePointer?): Int
    fun GetRdpProperty(propertyName: COpaquePointer?, value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x48a0f2a7u, 0x2713u, 0x431fu, 0xbbac6f4558e7d64duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x48a0f2a7u, 0x2713u, 0x431fu, 0xbbac6f4558e7d64duL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRemoteDesktopClientSettingsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRemoteDesktopClientSettingsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRemoteDesktopClientSettingsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRemoteDesktopClientSettingsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRemoteDesktopClientSettingsImpl).ApplySettings(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRemoteDesktopClientSettingsImpl).RetrieveSettings(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRemoteDesktopClientSettingsImpl).GetRdpProperty(a0, a1) } },
                null,
            ))
        }
    }
}

private fun abiIRemoteDesktopClientTouchPointer_7(self: COpaquePointer?, a0: Short): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRemoteDesktopClientTouchPointer_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteDesktopClientTouchPointer_9(self: COpaquePointer?, a0: Short): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRemoteDesktopClientTouchPointer_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteDesktopClientTouchPointer_11(self: COpaquePointer?, a0: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRemoteDesktopClientTouchPointer_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRemoteDesktopClientTouchPointer(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun put_Enabled(enabled: Short): Int = checkHresult(abiIRemoteDesktopClientTouchPointer_7(ptr, enabled))
    fun get_Enabled(enabled: CPointer<*>?): Int = checkHresult(abiIRemoteDesktopClientTouchPointer_8(ptr, enabled))
    fun get_Enabled(enabled: CValuesRef<*>?): Int = memScoped { get_Enabled(enabled?.getPointer(this)) }
    fun put_EventsEnabled(eventsEnabled: Short): Int = checkHresult(abiIRemoteDesktopClientTouchPointer_9(ptr, eventsEnabled))
    fun get_EventsEnabled(eventsEnabled: CPointer<*>?): Int = checkHresult(abiIRemoteDesktopClientTouchPointer_10(ptr, eventsEnabled))
    fun get_EventsEnabled(eventsEnabled: CValuesRef<*>?): Int = memScoped { get_EventsEnabled(eventsEnabled?.getPointer(this)) }
    fun put_PointerSpeed(pointerSpeed: UInt): Int = checkHresult(abiIRemoteDesktopClientTouchPointer_11(ptr, pointerSpeed))
    fun get_PointerSpeed(pointerSpeed: CPointer<*>?): Int = checkHresult(abiIRemoteDesktopClientTouchPointer_12(ptr, pointerSpeed))
    fun get_PointerSpeed(pointerSpeed: CValuesRef<*>?): Int = memScoped { get_PointerSpeed(pointerSpeed?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x260ec22du, 0x8cbcu, 0x44b5u, 0x9e882a37f6c93ae9uL)
    }
}

interface IRemoteDesktopClientTouchPointerImpl : windows.win32.system.com.IDispatchImpl {
    fun put_Enabled(enabled: Short): Int
    fun get_Enabled(enabled: COpaquePointer?): Int
    fun put_EventsEnabled(eventsEnabled: Short): Int
    fun get_EventsEnabled(eventsEnabled: COpaquePointer?): Int
    fun put_PointerSpeed(pointerSpeed: UInt): Int
    fun get_PointerSpeed(pointerSpeed: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x260ec22du, 0x8cbcu, 0x44b5u, 0x9e882a37f6c93ae9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x260ec22du, 0x8cbcu, 0x44b5u, 0x9e882a37f6c93ae9uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRemoteDesktopClientTouchPointerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRemoteDesktopClientTouchPointerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRemoteDesktopClientTouchPointerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRemoteDesktopClientTouchPointerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IRemoteDesktopClientTouchPointerImpl).put_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRemoteDesktopClientTouchPointerImpl).get_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IRemoteDesktopClientTouchPointerImpl).put_EventsEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRemoteDesktopClientTouchPointerImpl).get_EventsEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IRemoteDesktopClientTouchPointerImpl).put_PointerSpeed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRemoteDesktopClientTouchPointerImpl).get_PointerSpeed(a0) } },
            ))
        }
    }
}

private fun abiIRemoteSystemAdditionalInfoProvider_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IRemoteSystemAdditionalInfoProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetAdditionalInfo(deduplicationId: CPointer<*>?, riid: CPointer<*>?, mapView: CPointer<*>?): Int = checkHresult(abiIRemoteSystemAdditionalInfoProvider_3(ptr, deduplicationId, riid, mapView))
    fun GetAdditionalInfo(deduplicationId: CValuesRef<*>?, riid: CValuesRef<*>?, mapView: CValuesRef<*>?): Int = memScoped { GetAdditionalInfo(deduplicationId?.getPointer(this), riid?.getPointer(this), mapView?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeeaa3d5fu, 0xec63u, 0x4d27u, 0xaf38e86b1d7292cbuL)
    }
}

interface IRemoteSystemAdditionalInfoProviderImpl {
    fun GetAdditionalInfo(deduplicationId: COpaquePointer?, riid: COpaquePointer?, mapView: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeeaa3d5fu, 0xec63u, 0x4d27u, 0xaf38e86b1d7292cbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeeaa3d5fu, 0xec63u, 0x4d27u, 0xaf38e86b1d7292cbuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IRemoteSystemAdditionalInfoProviderImpl).GetAdditionalInfo(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiITSGAccountingEngine_3(self: COpaquePointer?, a0: Int, a1: CValue<AAAccountingData>): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<AAAccountingData>())) }

open class ITSGAccountingEngine(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun DoAccounting(accountingDataType: Int, accountingData: CValue<AAAccountingData>): Int = checkHresult(abiITSGAccountingEngine_3(ptr, accountingDataType, accountingData))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4ce2a0c9u, 0xe874u, 0x4f1au, 0x86f406bbb9115338uL)
    }
}

interface ITSGAccountingEngineImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4ce2a0c9u, 0xe874u, 0x4f1au, 0x86f406bbb9115338uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4ce2a0c9u, 0xe874u, 0x4f1au, 0x86f406bbb9115338uL)), listOf(
                null,
            ))
        }
    }
}

private fun abiITSGAuthenticateUserSink_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: ULong, a3: ULong): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toLong(), a3.toLong())

private fun abiITSGAuthenticateUserSink_4(self: COpaquePointer?, a0: ULong, a1: Int, a2: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), a0.toLong(), a1, a2)

private fun abiITSGAuthenticateUserSink_5(self: COpaquePointer?, a0: ULong): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiITSGAuthenticateUserSink_6(self: COpaquePointer?, a0: ULong): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

open class ITSGAuthenticateUserSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnUserAuthenticated(userName: CPointer<*>?, userDomain: CPointer<*>?, context: ULong, userToken: ULong): Int = checkHresult(abiITSGAuthenticateUserSink_3(ptr, userName, userDomain, context, userToken))
    fun OnUserAuthenticated(userName: CValuesRef<*>?, userDomain: CValuesRef<*>?, context: ULong, userToken: ULong): Int = memScoped { OnUserAuthenticated(userName?.getPointer(this), userDomain?.getPointer(this), context, userToken) }
    fun OnUserAuthenticationFailed(context: ULong, genericErrorCode: Int, specificErrorCode: Int): Int = checkHresult(abiITSGAuthenticateUserSink_4(ptr, context, genericErrorCode, specificErrorCode))
    fun ReauthenticateUser(context: ULong): Int = checkHresult(abiITSGAuthenticateUserSink_5(ptr, context))
    fun DisconnectUser(context: ULong): Int = checkHresult(abiITSGAuthenticateUserSink_6(ptr, context))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c3e2e73u, 0xa782u, 0x47f9u, 0x8dfb77ee1ed27a03uL)
    }
}

interface ITSGAuthenticateUserSinkImpl {
    fun OnUserAuthenticated(userName: COpaquePointer?, userDomain: COpaquePointer?, context: ULong, userToken: ULong): Int
    fun OnUserAuthenticationFailed(context: ULong, genericErrorCode: Int, specificErrorCode: Int): Int
    fun ReauthenticateUser(context: ULong): Int
    fun DisconnectUser(context: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c3e2e73u, 0xa782u, 0x47f9u, 0x8dfb77ee1ed27a03uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2c3e2e73u, 0xa782u, 0x47f9u, 0x8dfb77ee1ed27a03uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: ULong, a3: ULong -> implemented(self) { (it as ITSGAuthenticateUserSinkImpl).OnUserAuthenticated(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: Int -> implemented(self) { (it as ITSGAuthenticateUserSinkImpl).OnUserAuthenticationFailed(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ITSGAuthenticateUserSinkImpl).ReauthenticateUser(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ITSGAuthenticateUserSinkImpl).DisconnectUser(a0) } },
            ))
        }
    }
}

private fun abiITSGAuthenticationEngine_3(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?, a2: UInt, a3: ULong, a4: CPointer<*>?): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1), a2.toInt(), a3.toLong(), address(a4)) }

private fun abiITSGAuthenticationEngine_4(self: COpaquePointer?, a0: CValue<GUID>, a1: ULong): Int = memScoped { method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1.toLong()) }

open class ITSGAuthenticationEngine(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AuthenticateUser(mainSessionId: CValue<GUID>, cookieData: CPointer<*>?, numCookieBytes: UInt, context: ULong, pSink: CPointer<*>?): Int = checkHresult(abiITSGAuthenticationEngine_3(ptr, mainSessionId, cookieData, numCookieBytes, context, pSink))
    fun AuthenticateUser(mainSessionId: CValue<GUID>, cookieData: CValuesRef<*>?, numCookieBytes: UInt, context: ULong, pSink: CValuesRef<*>?): Int = memScoped { AuthenticateUser(mainSessionId, cookieData?.getPointer(this), numCookieBytes, context, pSink?.getPointer(this)) }
    fun CancelAuthentication(mainSessionId: CValue<GUID>, context: ULong): Int = checkHresult(abiITSGAuthenticationEngine_4(ptr, mainSessionId, context))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9ee3e5bfu, 0x4abu, 0x4691u, 0x998cd7f622321a56uL)
    }
}

interface ITSGAuthenticationEngineImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9ee3e5bfu, 0x4abu, 0x4691u, 0x998cd7f622321a56uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9ee3e5bfu, 0x4abu, 0x4691u, 0x998cd7f622321a56uL)), listOf(
                null,
                null,
            ))
        }
    }
}

private fun abiITSGAuthorizeConnectionSink_3(self: COpaquePointer?, a0: Int, a1: CValue<GUID>, a2: UInt, a3: CPointer<*>?, a4: UInt, a5: UInt, a6: Int, a7: Int, a8: CPointer<*>?): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<GUID>()), a2.toInt(), address(a3), a4.toInt(), a5.toInt(), a6, a7, address(a8)) }

open class ITSGAuthorizeConnectionSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnConnectionAuthorized(hrIn: Int, mainSessionId: CValue<GUID>, cbSoHResponse: UInt, pbSoHResponse: CPointer<*>?, idleTimeout: UInt, sessionTimeout: UInt, sessionTimeoutAction: Int, trustClass: Int, policyAttributes: CPointer<*>?): Int = checkHresult(abiITSGAuthorizeConnectionSink_3(ptr, hrIn, mainSessionId, cbSoHResponse, pbSoHResponse, idleTimeout, sessionTimeout, sessionTimeoutAction, trustClass, policyAttributes))
    fun OnConnectionAuthorized(hrIn: Int, mainSessionId: CValue<GUID>, cbSoHResponse: UInt, pbSoHResponse: CValuesRef<*>?, idleTimeout: UInt, sessionTimeout: UInt, sessionTimeoutAction: Int, trustClass: Int, policyAttributes: CValuesRef<*>?): Int = memScoped { OnConnectionAuthorized(hrIn, mainSessionId, cbSoHResponse, pbSoHResponse?.getPointer(this), idleTimeout, sessionTimeout, sessionTimeoutAction, trustClass, policyAttributes?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc27ece33u, 0x7781u, 0x4318u, 0x98ef1cf2da7b7005uL)
    }
}

interface ITSGAuthorizeConnectionSinkImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc27ece33u, 0x7781u, 0x4318u, 0x98ef1cf2da7b7005uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc27ece33u, 0x7781u, 0x4318u, 0x98ef1cf2da7b7005uL)), listOf(
                null,
            ))
        }
    }
}

private fun abiITSGAuthorizeResourceSink_3(self: COpaquePointer?, a0: Int, a1: CValue<GUID>, a2: Int, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?, a6: UInt): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<GUID>()), a2, address(a3), a4.toInt(), address(a5), a6.toInt()) }

open class ITSGAuthorizeResourceSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnChannelAuthorized(hrIn: Int, mainSessionId: CValue<GUID>, subSessionId: Int, allowedResourceNames: CPointer<*>?, numAllowedResourceNames: UInt, failedResourceNames: CPointer<*>?, numFailedResourceNames: UInt): Int = checkHresult(abiITSGAuthorizeResourceSink_3(ptr, hrIn, mainSessionId, subSessionId, allowedResourceNames, numAllowedResourceNames, failedResourceNames, numFailedResourceNames))
    fun OnChannelAuthorized(hrIn: Int, mainSessionId: CValue<GUID>, subSessionId: Int, allowedResourceNames: CValuesRef<*>?, numAllowedResourceNames: UInt, failedResourceNames: CValuesRef<*>?, numFailedResourceNames: UInt): Int = memScoped { OnChannelAuthorized(hrIn, mainSessionId, subSessionId, allowedResourceNames?.getPointer(this), numAllowedResourceNames, failedResourceNames?.getPointer(this), numFailedResourceNames) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfeddfcd4u, 0xfa12u, 0x4435u, 0xae557ad1a9779af7uL)
    }
}

interface ITSGAuthorizeResourceSinkImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfeddfcd4u, 0xfa12u, 0x4435u, 0xae557ad1a9779af7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfeddfcd4u, 0xfa12u, 0x4435u, 0xae557ad1a9779af7uL)), listOf(
                null,
            ))
        }
    }
}

private fun abiITSGPolicyEngine_3(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: UInt, a7: CPointer<*>?, a8: UInt, a9: ULong, a10: CPointer<*>?): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1), a2, address(a3), address(a4), address(a5), a6.toInt(), address(a7), a8.toInt(), a9.toLong(), address(a10)) }

private fun abiITSGPolicyEngine_4(self: COpaquePointer?, a0: CValue<GUID>, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?, a6: UInt, a7: UInt, a8: CPointer<*>?, a9: CPointer<*>?, a10: UInt, a11: CPointer<*>?): Int = memScoped { method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long, Int, Int, Long, Long, Int, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1, address(a2), address(a3), a4.toInt(), address(a5), a6.toInt(), a7.toInt(), address(a8), address(a9), a10.toInt(), address(a11)) }

private fun abiITSGPolicyEngine_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITSGPolicyEngine_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITSGPolicyEngine(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AuthorizeConnection(mainSessionId: CValue<GUID>, username: CPointer<*>?, authType: Int, clientMachineIP: CPointer<*>?, clientMachineName: CPointer<*>?, sohData: CPointer<*>?, numSOHBytes: UInt, cookieData: CPointer<*>?, numCookieBytes: UInt, userToken: ULong, pSink: CPointer<*>?): Int = checkHresult(abiITSGPolicyEngine_3(ptr, mainSessionId, username, authType, clientMachineIP, clientMachineName, sohData, numSOHBytes, cookieData, numCookieBytes, userToken, pSink))
    fun AuthorizeConnection(mainSessionId: CValue<GUID>, username: CValuesRef<*>?, authType: Int, clientMachineIP: CValuesRef<*>?, clientMachineName: CValuesRef<*>?, sohData: CValuesRef<*>?, numSOHBytes: UInt, cookieData: CValuesRef<*>?, numCookieBytes: UInt, userToken: ULong, pSink: CValuesRef<*>?): Int = memScoped { AuthorizeConnection(mainSessionId, username?.getPointer(this), authType, clientMachineIP?.getPointer(this), clientMachineName?.getPointer(this), sohData?.getPointer(this), numSOHBytes, cookieData?.getPointer(this), numCookieBytes, userToken, pSink?.getPointer(this)) }
    fun AuthorizeResource(mainSessionId: CValue<GUID>, subSessionId: Int, username: CPointer<*>?, resourceNames: CPointer<*>?, numResources: UInt, alternateResourceNames: CPointer<*>?, numAlternateResourceName: UInt, portNumber: UInt, operation0: CPointer<*>?, cookie: CPointer<*>?, numBytesInCookie: UInt, pSink: CPointer<*>?): Int = checkHresult(abiITSGPolicyEngine_4(ptr, mainSessionId, subSessionId, username, resourceNames, numResources, alternateResourceNames, numAlternateResourceName, portNumber, operation0, cookie, numBytesInCookie, pSink))
    fun AuthorizeResource(mainSessionId: CValue<GUID>, subSessionId: Int, username: CValuesRef<*>?, resourceNames: CValuesRef<*>?, numResources: UInt, alternateResourceNames: CValuesRef<*>?, numAlternateResourceName: UInt, portNumber: UInt, operation0: CValuesRef<*>?, cookie: CValuesRef<*>?, numBytesInCookie: UInt, pSink: CValuesRef<*>?): Int = memScoped { AuthorizeResource(mainSessionId, subSessionId, username?.getPointer(this), resourceNames?.getPointer(this), numResources, alternateResourceNames?.getPointer(this), numAlternateResourceName, portNumber, operation0?.getPointer(this), cookie?.getPointer(this), numBytesInCookie, pSink?.getPointer(this)) }
    fun Refresh(): Int = checkHresult(abiITSGPolicyEngine_5(ptr))
    fun IsQuarantineEnabled(quarantineEnabled: CPointer<*>?): Int = checkHresult(abiITSGPolicyEngine_6(ptr, quarantineEnabled))
    fun IsQuarantineEnabled(quarantineEnabled: CValuesRef<*>?): Int = memScoped { IsQuarantineEnabled(quarantineEnabled?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8bc24f08u, 0x6223u, 0x42f4u, 0xa5b48e37cd135bbduL)
    }
}

interface ITSGPolicyEngineImpl {
    fun Refresh(): Int
    fun IsQuarantineEnabled(quarantineEnabled: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8bc24f08u, 0x6223u, 0x42f4u, 0xa5b48e37cd135bbduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8bc24f08u, 0x6223u, 0x42f4u, 0xa5b48e37cd135bbduL)), listOf(
                null,
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITSGPolicyEngineImpl).Refresh() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITSGPolicyEngineImpl).IsQuarantineEnabled(a0) } },
            ))
        }
    }
}

private fun abiITsSbBaseNotifySink_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITsSbBaseNotifySink_4(self: COpaquePointer?, a0: Int, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

open class ITsSbBaseNotifySink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnError(hrError: Int): Int = checkHresult(abiITsSbBaseNotifySink_3(ptr, hrError))
    fun OnReportStatus(messageType: Int, messageID: UInt): Int = checkHresult(abiITsSbBaseNotifySink_4(ptr, messageType, messageID))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x808a6537u, 0x1282u, 0x4989u, 0x9e09f43938b71722uL)
    }
}

interface ITsSbBaseNotifySinkImpl {
    fun OnError(hrError: Int): Int
    fun OnReportStatus(messageType: Int, messageID: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x808a6537u, 0x1282u, 0x4989u, 0x9e09f43938b71722uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x808a6537u, 0x1282u, 0x4989u, 0x9e09f43938b71722uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITsSbBaseNotifySinkImpl).OnError(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt -> implemented(self) { (it as ITsSbBaseNotifySinkImpl).OnReportStatus(a0, a1) } },
            ))
        }
    }
}

private fun abiITsSbClientConnection_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbClientConnection_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbClientConnection_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbClientConnection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbClientConnection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbClientConnection_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

private fun abiITsSbClientConnection_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITsSbClientConnection_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbClientConnection_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITsSbClientConnection_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbClientConnection_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbClientConnection_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbClientConnection_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbClientConnection_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbClientConnection_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITsSbClientConnection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_UserName(pVal: CPointer<*>?): Int = checkHresult(abiITsSbClientConnection_3(ptr, pVal))
    fun get_UserName(pVal: CValuesRef<*>?): Int = memScoped { get_UserName(pVal?.getPointer(this)) }
    fun get_Domain(pVal: CPointer<*>?): Int = checkHresult(abiITsSbClientConnection_4(ptr, pVal))
    fun get_Domain(pVal: CValuesRef<*>?): Int = memScoped { get_Domain(pVal?.getPointer(this)) }
    fun get_InitialProgram(pVal: CPointer<*>?): Int = checkHresult(abiITsSbClientConnection_5(ptr, pVal))
    fun get_InitialProgram(pVal: CValuesRef<*>?): Int = memScoped { get_InitialProgram(pVal?.getPointer(this)) }
    fun get_LoadBalanceResult(ppVal: CPointer<*>?): Int = checkHresult(abiITsSbClientConnection_6(ptr, ppVal))
    fun get_LoadBalanceResult(ppVal: CValuesRef<*>?): Int = memScoped { get_LoadBalanceResult(ppVal?.getPointer(this)) }
    fun get_FarmName(pVal: CPointer<*>?): Int = checkHresult(abiITsSbClientConnection_7(ptr, pVal))
    fun get_FarmName(pVal: CValuesRef<*>?): Int = memScoped { get_FarmName(pVal?.getPointer(this)) }
    fun PutContext(contextId: CPointer<*>?, context: CValue<windows.win32.system.variant.VARIANT>, existingContext: CPointer<*>?): Int = checkHresult(abiITsSbClientConnection_8(ptr, contextId, context, existingContext))
    fun PutContext(contextId: CValuesRef<*>?, context: CValue<windows.win32.system.variant.VARIANT>, existingContext: CValuesRef<*>?): Int = memScoped { PutContext(contextId?.getPointer(this), context, existingContext?.getPointer(this)) }
    fun GetContext(contextId: CPointer<*>?, context: CPointer<*>?): Int = checkHresult(abiITsSbClientConnection_9(ptr, contextId, context))
    fun GetContext(contextId: CValuesRef<*>?, context: CValuesRef<*>?): Int = memScoped { GetContext(contextId?.getPointer(this), context?.getPointer(this)) }
    fun get_Environment(ppEnvironment: CPointer<*>?): Int = checkHresult(abiITsSbClientConnection_10(ptr, ppEnvironment))
    fun get_Environment(ppEnvironment: CValuesRef<*>?): Int = memScoped { get_Environment(ppEnvironment?.getPointer(this)) }
    fun get_ConnectionError(): Int = checkHresult(abiITsSbClientConnection_11(ptr))
    fun get_SamUserAccount(pVal: CPointer<*>?): Int = checkHresult(abiITsSbClientConnection_12(ptr, pVal))
    fun get_SamUserAccount(pVal: CValuesRef<*>?): Int = memScoped { get_SamUserAccount(pVal?.getPointer(this)) }
    fun get_ClientConnectionPropertySet(ppPropertySet: CPointer<*>?): Int = checkHresult(abiITsSbClientConnection_13(ptr, ppPropertySet))
    fun get_ClientConnectionPropertySet(ppPropertySet: CValuesRef<*>?): Int = memScoped { get_ClientConnectionPropertySet(ppPropertySet?.getPointer(this)) }
    fun get_IsFirstAssignment(ppVal: CPointer<*>?): Int = checkHresult(abiITsSbClientConnection_14(ptr, ppVal))
    fun get_IsFirstAssignment(ppVal: CValuesRef<*>?): Int = memScoped { get_IsFirstAssignment(ppVal?.getPointer(this)) }
    fun get_RdFarmType(pRdFarmType: CPointer<*>?): Int = checkHresult(abiITsSbClientConnection_15(ptr, pRdFarmType))
    fun get_RdFarmType(pRdFarmType: CValuesRef<*>?): Int = memScoped { get_RdFarmType(pRdFarmType?.getPointer(this)) }
    fun get_UserSidString(pszUserSidString: CPointer<*>?): Int = checkHresult(abiITsSbClientConnection_16(ptr, pszUserSidString))
    fun get_UserSidString(pszUserSidString: CValuesRef<*>?): Int = memScoped { get_UserSidString(pszUserSidString?.getPointer(this)) }
    fun GetDisconnectedSession(ppSession: CPointer<*>?): Int = checkHresult(abiITsSbClientConnection_17(ptr, ppSession))
    fun GetDisconnectedSession(ppSession: CValuesRef<*>?): Int = memScoped { GetDisconnectedSession(ppSession?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x18857499u, 0xad61u, 0x4b1bu, 0xb7dfcbcd41fb8338uL)
    }
}

interface ITsSbClientConnectionImpl {
    fun get_UserName(pVal: COpaquePointer?): Int
    fun get_Domain(pVal: COpaquePointer?): Int
    fun get_InitialProgram(pVal: COpaquePointer?): Int
    fun get_LoadBalanceResult(ppVal: COpaquePointer?): Int
    fun get_FarmName(pVal: COpaquePointer?): Int
    fun GetContext(contextId: COpaquePointer?, context: COpaquePointer?): Int
    fun get_Environment(ppEnvironment: COpaquePointer?): Int
    fun get_ConnectionError(): Int
    fun get_SamUserAccount(pVal: COpaquePointer?): Int
    fun get_ClientConnectionPropertySet(ppPropertySet: COpaquePointer?): Int
    fun get_IsFirstAssignment(ppVal: COpaquePointer?): Int
    fun get_RdFarmType(pRdFarmType: COpaquePointer?): Int
    fun get_UserSidString(pszUserSidString: COpaquePointer?): Int
    fun GetDisconnectedSession(ppSession: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x18857499u, 0xad61u, 0x4b1bu, 0xb7dfcbcd41fb8338uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x18857499u, 0xad61u, 0x4b1bu, 0xb7dfcbcd41fb8338uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbClientConnectionImpl).get_UserName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbClientConnectionImpl).get_Domain(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbClientConnectionImpl).get_InitialProgram(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbClientConnectionImpl).get_LoadBalanceResult(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbClientConnectionImpl).get_FarmName(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITsSbClientConnectionImpl).GetContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbClientConnectionImpl).get_Environment(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITsSbClientConnectionImpl).get_ConnectionError() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbClientConnectionImpl).get_SamUserAccount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbClientConnectionImpl).get_ClientConnectionPropertySet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbClientConnectionImpl).get_IsFirstAssignment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbClientConnectionImpl).get_RdFarmType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbClientConnectionImpl).get_UserSidString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbClientConnectionImpl).GetDisconnectedSession(a0) } },
            ))
        }
    }
}

open class ITsSbClientConnectionPropertySet(ptr: COpaquePointer) : ITsSbPropertySet(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe51995b0u, 0x46d6u, 0x11ddu, 0xaa21cedc55d89593uL)
    }
}

interface ITsSbClientConnectionPropertySetImpl : ITsSbPropertySetImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe51995b0u, 0x46d6u, 0x11ddu, 0xaa21cedc55d89593uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe51995b0u, 0x46d6u, 0x11ddu, 0xaa21cedc55d89593uL), guidOf(0x5c025171u, 0xbb1eu, 0x4bafu, 0xa2126d5e9774b33buL), guidOf(0x55272a00u, 0x42cbu, 0x11ceu, 0x813500aa004bb851uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITsSbClientConnectionPropertySetImpl).Read(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITsSbClientConnectionPropertySetImpl).Write(a0, a1) } },
            ))
        }
    }
}

private fun abiITsSbEnvironment_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbEnvironment_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbEnvironment_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbEnvironment_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITsSbEnvironment(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_Name(pVal: CPointer<*>?): Int = checkHresult(abiITsSbEnvironment_3(ptr, pVal))
    fun get_Name(pVal: CValuesRef<*>?): Int = memScoped { get_Name(pVal?.getPointer(this)) }
    fun get_ServerWeight(pVal: CPointer<*>?): Int = checkHresult(abiITsSbEnvironment_4(ptr, pVal))
    fun get_ServerWeight(pVal: CValuesRef<*>?): Int = memScoped { get_ServerWeight(pVal?.getPointer(this)) }
    fun get_EnvironmentPropertySet(ppPropertySet: CPointer<*>?): Int = checkHresult(abiITsSbEnvironment_5(ptr, ppPropertySet))
    fun get_EnvironmentPropertySet(ppPropertySet: CValuesRef<*>?): Int = memScoped { get_EnvironmentPropertySet(ppPropertySet?.getPointer(this)) }
    fun put_EnvironmentPropertySet(pVal: CPointer<*>?): Int = checkHresult(abiITsSbEnvironment_6(ptr, pVal))
    fun put_EnvironmentPropertySet(pVal: CValuesRef<*>?): Int = memScoped { put_EnvironmentPropertySet(pVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c87f7f7u, 0xbf51u, 0x4a5cu, 0x87bf8e94fb6e2256uL)
    }
}

interface ITsSbEnvironmentImpl {
    fun get_Name(pVal: COpaquePointer?): Int
    fun get_ServerWeight(pVal: COpaquePointer?): Int
    fun get_EnvironmentPropertySet(ppPropertySet: COpaquePointer?): Int
    fun put_EnvironmentPropertySet(pVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c87f7f7u, 0xbf51u, 0x4a5cu, 0x87bf8e94fb6e2256uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8c87f7f7u, 0xbf51u, 0x4a5cu, 0x87bf8e94fb6e2256uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbEnvironmentImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbEnvironmentImpl).get_ServerWeight(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbEnvironmentImpl).get_EnvironmentPropertySet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbEnvironmentImpl).put_EnvironmentPropertySet(a0) } },
            ))
        }
    }
}

open class ITsSbEnvironmentPropertySet(ptr: COpaquePointer) : ITsSbPropertySet(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd0d1bf7eu, 0x7acfu, 0x11ddu, 0xa243e51156d89593uL)
    }
}

interface ITsSbEnvironmentPropertySetImpl : ITsSbPropertySetImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd0d1bf7eu, 0x7acfu, 0x11ddu, 0xa243e51156d89593uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd0d1bf7eu, 0x7acfu, 0x11ddu, 0xa243e51156d89593uL), guidOf(0x5c025171u, 0xbb1eu, 0x4bafu, 0xa2126d5e9774b33buL), guidOf(0x55272a00u, 0x42cbu, 0x11ceu, 0x813500aa004bb851uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITsSbEnvironmentPropertySetImpl).Read(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITsSbEnvironmentPropertySetImpl).Write(a0, a1) } },
            ))
        }
    }
}

private fun abiITsSbFilterPluginStore_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbFilterPluginStore_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbFilterPluginStore_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITsSbFilterPluginStore(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SaveProperties(pPropertySet: CPointer<*>?): Int = checkHresult(abiITsSbFilterPluginStore_3(ptr, pPropertySet))
    fun SaveProperties(pPropertySet: CValuesRef<*>?): Int = memScoped { SaveProperties(pPropertySet?.getPointer(this)) }
    fun EnumerateProperties(ppPropertySet: CPointer<*>?): Int = checkHresult(abiITsSbFilterPluginStore_4(ptr, ppPropertySet))
    fun EnumerateProperties(ppPropertySet: CValuesRef<*>?): Int = memScoped { EnumerateProperties(ppPropertySet?.getPointer(this)) }
    fun DeleteProperties(propertyName: CPointer<*>?): Int = checkHresult(abiITsSbFilterPluginStore_5(ptr, propertyName))
    fun DeleteProperties(propertyName: CValuesRef<*>?): Int = memScoped { DeleteProperties(propertyName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85b44b0fu, 0xed78u, 0x413fu, 0x9702fa6d3b5ee755uL)
    }
}

interface ITsSbFilterPluginStoreImpl {
    fun SaveProperties(pPropertySet: COpaquePointer?): Int
    fun EnumerateProperties(ppPropertySet: COpaquePointer?): Int
    fun DeleteProperties(propertyName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85b44b0fu, 0xed78u, 0x413fu, 0x9702fa6d3b5ee755uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x85b44b0fu, 0xed78u, 0x413fu, 0x9702fa6d3b5ee755uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbFilterPluginStoreImpl).SaveProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbFilterPluginStoreImpl).EnumerateProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbFilterPluginStoreImpl).DeleteProperties(a0) } },
            ))
        }
    }
}

private fun abiITsSbGenericNotifySink_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITsSbGenericNotifySink_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITsSbGenericNotifySink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnCompleted(Status: Int): Int = checkHresult(abiITsSbGenericNotifySink_3(ptr, Status))
    fun GetWaitTimeout(pftTimeout: CPointer<*>?): Int = checkHresult(abiITsSbGenericNotifySink_4(ptr, pftTimeout))
    fun GetWaitTimeout(pftTimeout: CValuesRef<*>?): Int = memScoped { GetWaitTimeout(pftTimeout?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c4c8c4fu, 0x300bu, 0x46adu, 0x91648468a7e7568cuL)
    }
}

interface ITsSbGenericNotifySinkImpl {
    fun OnCompleted(Status: Int): Int
    fun GetWaitTimeout(pftTimeout: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c4c8c4fu, 0x300bu, 0x46adu, 0x91648468a7e7568cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4c4c8c4fu, 0x300bu, 0x46adu, 0x91648468a7e7568cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITsSbGenericNotifySinkImpl).OnCompleted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbGenericNotifySinkImpl).GetWaitTimeout(a0) } },
            ))
        }
    }
}

private fun abiITsSbGlobalStore_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiITsSbGlobalStore_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiITsSbGlobalStore_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITsSbGlobalStore_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiITsSbGlobalStore_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITsSbGlobalStore_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5), address(a6), address(a7), address(a8))

private fun abiITsSbGlobalStore_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class ITsSbGlobalStore(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun QueryTarget(ProviderName: CPointer<*>?, TargetName: CPointer<*>?, FarmName: CPointer<*>?, ppTarget: CPointer<*>?): Int = checkHresult(abiITsSbGlobalStore_3(ptr, ProviderName, TargetName, FarmName, ppTarget))
    fun QueryTarget(ProviderName: CValuesRef<*>?, TargetName: CValuesRef<*>?, FarmName: CValuesRef<*>?, ppTarget: CValuesRef<*>?): Int = memScoped { QueryTarget(ProviderName?.getPointer(this), TargetName?.getPointer(this), FarmName?.getPointer(this), ppTarget?.getPointer(this)) }
    fun QuerySessionBySessionId(ProviderName: CPointer<*>?, dwSessionId: UInt, TargetName: CPointer<*>?, ppSession: CPointer<*>?): Int = checkHresult(abiITsSbGlobalStore_4(ptr, ProviderName, dwSessionId, TargetName, ppSession))
    fun QuerySessionBySessionId(ProviderName: CValuesRef<*>?, dwSessionId: UInt, TargetName: CValuesRef<*>?, ppSession: CValuesRef<*>?): Int = memScoped { QuerySessionBySessionId(ProviderName?.getPointer(this), dwSessionId, TargetName?.getPointer(this), ppSession?.getPointer(this)) }
    fun EnumerateFarms(ProviderName: CPointer<*>?, pdwCount: CPointer<*>?, pVal: CPointer<*>?): Int = checkHresult(abiITsSbGlobalStore_5(ptr, ProviderName, pdwCount, pVal))
    fun EnumerateFarms(ProviderName: CValuesRef<*>?, pdwCount: CValuesRef<*>?, pVal: CValuesRef<*>?): Int = memScoped { EnumerateFarms(ProviderName?.getPointer(this), pdwCount?.getPointer(this), pVal?.getPointer(this)) }
    fun EnumerateTargets(ProviderName: CPointer<*>?, FarmName: CPointer<*>?, EnvName: CPointer<*>?, pdwCount: CPointer<*>?, pVal: CPointer<*>?): Int = checkHresult(abiITsSbGlobalStore_6(ptr, ProviderName, FarmName, EnvName, pdwCount, pVal))
    fun EnumerateTargets(ProviderName: CValuesRef<*>?, FarmName: CValuesRef<*>?, EnvName: CValuesRef<*>?, pdwCount: CValuesRef<*>?, pVal: CValuesRef<*>?): Int = memScoped { EnumerateTargets(ProviderName?.getPointer(this), FarmName?.getPointer(this), EnvName?.getPointer(this), pdwCount?.getPointer(this), pVal?.getPointer(this)) }
    fun EnumerateEnvironmentsByProvider(ProviderName: CPointer<*>?, pdwCount: CPointer<*>?, ppVal: CPointer<*>?): Int = checkHresult(abiITsSbGlobalStore_7(ptr, ProviderName, pdwCount, ppVal))
    fun EnumerateEnvironmentsByProvider(ProviderName: CValuesRef<*>?, pdwCount: CValuesRef<*>?, ppVal: CValuesRef<*>?): Int = memScoped { EnumerateEnvironmentsByProvider(ProviderName?.getPointer(this), pdwCount?.getPointer(this), ppVal?.getPointer(this)) }
    fun EnumerateSessions(ProviderName: CPointer<*>?, targetName: CPointer<*>?, userName: CPointer<*>?, userDomain: CPointer<*>?, poolName: CPointer<*>?, initialProgram: CPointer<*>?, pSessionState: CPointer<*>?, pdwCount: CPointer<*>?, ppVal: CPointer<*>?): Int = checkHresult(abiITsSbGlobalStore_8(ptr, ProviderName, targetName, userName, userDomain, poolName, initialProgram, pSessionState, pdwCount, ppVal))
    fun EnumerateSessions(ProviderName: CValuesRef<*>?, targetName: CValuesRef<*>?, userName: CValuesRef<*>?, userDomain: CValuesRef<*>?, poolName: CValuesRef<*>?, initialProgram: CValuesRef<*>?, pSessionState: CValuesRef<*>?, pdwCount: CValuesRef<*>?, ppVal: CValuesRef<*>?): Int = memScoped { EnumerateSessions(ProviderName?.getPointer(this), targetName?.getPointer(this), userName?.getPointer(this), userDomain?.getPointer(this), poolName?.getPointer(this), initialProgram?.getPointer(this), pSessionState?.getPointer(this), pdwCount?.getPointer(this), ppVal?.getPointer(this)) }
    fun GetFarmProperty(farmName: CPointer<*>?, propertyName: CPointer<*>?, pVarValue: CPointer<*>?): Int = checkHresult(abiITsSbGlobalStore_9(ptr, farmName, propertyName, pVarValue))
    fun GetFarmProperty(farmName: CValuesRef<*>?, propertyName: CValuesRef<*>?, pVarValue: CValuesRef<*>?): Int = memScoped { GetFarmProperty(farmName?.getPointer(this), propertyName?.getPointer(this), pVarValue?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9ab60f7bu, 0xbd72u, 0x4d9fu, 0x8a3aa0ea5574e635uL)
    }
}

interface ITsSbGlobalStoreImpl {
    fun QueryTarget(ProviderName: COpaquePointer?, TargetName: COpaquePointer?, FarmName: COpaquePointer?, ppTarget: COpaquePointer?): Int
    fun QuerySessionBySessionId(ProviderName: COpaquePointer?, dwSessionId: UInt, TargetName: COpaquePointer?, ppSession: COpaquePointer?): Int
    fun EnumerateFarms(ProviderName: COpaquePointer?, pdwCount: COpaquePointer?, pVal: COpaquePointer?): Int
    fun EnumerateTargets(ProviderName: COpaquePointer?, FarmName: COpaquePointer?, EnvName: COpaquePointer?, pdwCount: COpaquePointer?, pVal: COpaquePointer?): Int
    fun EnumerateEnvironmentsByProvider(ProviderName: COpaquePointer?, pdwCount: COpaquePointer?, ppVal: COpaquePointer?): Int
    fun EnumerateSessions(ProviderName: COpaquePointer?, targetName: COpaquePointer?, userName: COpaquePointer?, userDomain: COpaquePointer?, poolName: COpaquePointer?, initialProgram: COpaquePointer?, pSessionState: COpaquePointer?, pdwCount: COpaquePointer?, ppVal: COpaquePointer?): Int
    fun GetFarmProperty(farmName: COpaquePointer?, propertyName: COpaquePointer?, pVarValue: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9ab60f7bu, 0xbd72u, 0x4d9fu, 0x8a3aa0ea5574e635uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9ab60f7bu, 0xbd72u, 0x4d9fu, 0x8a3aa0ea5574e635uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITsSbGlobalStoreImpl).QueryTarget(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITsSbGlobalStoreImpl).QuerySessionBySessionId(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITsSbGlobalStoreImpl).EnumerateFarms(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ITsSbGlobalStoreImpl).EnumerateTargets(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITsSbGlobalStoreImpl).EnumerateEnvironmentsByProvider(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer? -> implemented(self) { (it as ITsSbGlobalStoreImpl).EnumerateSessions(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITsSbGlobalStoreImpl).GetFarmProperty(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiITsSbLoadBalanceResult_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITsSbLoadBalanceResult(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_TargetName(pVal: CPointer<*>?): Int = checkHresult(abiITsSbLoadBalanceResult_3(ptr, pVal))
    fun get_TargetName(pVal: CValuesRef<*>?): Int = memScoped { get_TargetName(pVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x24fdb7acu, 0xfea6u, 0x11dcu, 0x96729a8956d89593uL)
    }
}

interface ITsSbLoadBalanceResultImpl {
    fun get_TargetName(pVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x24fdb7acu, 0xfea6u, 0x11dcu, 0x96729a8956d89593uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x24fdb7acu, 0xfea6u, 0x11dcu, 0x96729a8956d89593uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbLoadBalanceResultImpl).get_TargetName(a0) } },
            ))
        }
    }
}

private fun abiITsSbLoadBalancing_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ITsSbLoadBalancing(ptr: COpaquePointer) : ITsSbPlugin(ptr) {
    fun GetMostSuitableTarget(pConnection: CPointer<*>?, pLBSink: CPointer<*>?): Int = checkHresult(abiITsSbLoadBalancing_5(ptr, pConnection, pLBSink))
    fun GetMostSuitableTarget(pConnection: CValuesRef<*>?, pLBSink: CValuesRef<*>?): Int = memScoped { GetMostSuitableTarget(pConnection?.getPointer(this), pLBSink?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x24329274u, 0x9eb7u, 0x11dcu, 0xae98f2b456d89593uL)
    }
}

interface ITsSbLoadBalancingImpl : ITsSbPluginImpl {
    fun GetMostSuitableTarget(pConnection: COpaquePointer?, pLBSink: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x24329274u, 0x9eb7u, 0x11dcu, 0xae98f2b456d89593uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x24329274u, 0x9eb7u, 0x11dcu, 0xae98f2b456d89593uL), guidOf(0x48cd7406u, 0xcaabu, 0x465fu, 0xa5d6baa863b9ea4fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITsSbLoadBalancingImpl).Initialize(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITsSbLoadBalancingImpl).Terminate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITsSbLoadBalancingImpl).GetMostSuitableTarget(a0, a1) } },
            ))
        }
    }
}

private fun abiITsSbLoadBalancingNotifySink_5(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class ITsSbLoadBalancingNotifySink(ptr: COpaquePointer) : ITsSbBaseNotifySink(ptr) {
    fun OnGetMostSuitableTarget(pLBResult: CPointer<*>?, fIsNewConnection: Int): Int = checkHresult(abiITsSbLoadBalancingNotifySink_5(ptr, pLBResult, fIsNewConnection))
    fun OnGetMostSuitableTarget(pLBResult: CValuesRef<*>?, fIsNewConnection: Int): Int = memScoped { OnGetMostSuitableTarget(pLBResult?.getPointer(this), fIsNewConnection) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5f8a8297u, 0x3244u, 0x4e6au, 0x958a27c822c1e141uL)
    }
}

interface ITsSbLoadBalancingNotifySinkImpl : ITsSbBaseNotifySinkImpl {
    fun OnGetMostSuitableTarget(pLBResult: COpaquePointer?, fIsNewConnection: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5f8a8297u, 0x3244u, 0x4e6au, 0x958a27c822c1e141uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5f8a8297u, 0x3244u, 0x4e6au, 0x958a27c822c1e141uL), guidOf(0x808a6537u, 0x1282u, 0x4989u, 0x9e09f43938b71722uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITsSbLoadBalancingNotifySinkImpl).OnError(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt -> implemented(self) { (it as ITsSbLoadBalancingNotifySinkImpl).OnReportStatus(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ITsSbLoadBalancingNotifySinkImpl).OnGetMostSuitableTarget(a0, a1) } },
            ))
        }
    }
}

private fun abiITsSbOrchestration_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ITsSbOrchestration(ptr: COpaquePointer) : ITsSbPlugin(ptr) {
    fun PrepareTargetForConnect(pConnection: CPointer<*>?, pOrchestrationNotifySink: CPointer<*>?): Int = checkHresult(abiITsSbOrchestration_5(ptr, pConnection, pOrchestrationNotifySink))
    fun PrepareTargetForConnect(pConnection: CValuesRef<*>?, pOrchestrationNotifySink: CValuesRef<*>?): Int = memScoped { PrepareTargetForConnect(pConnection?.getPointer(this), pOrchestrationNotifySink?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x64fc1172u, 0x9eb7u, 0x11dcu, 0x8b003aba56d89593uL)
    }
}

interface ITsSbOrchestrationImpl : ITsSbPluginImpl {
    fun PrepareTargetForConnect(pConnection: COpaquePointer?, pOrchestrationNotifySink: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x64fc1172u, 0x9eb7u, 0x11dcu, 0x8b003aba56d89593uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x64fc1172u, 0x9eb7u, 0x11dcu, 0x8b003aba56d89593uL), guidOf(0x48cd7406u, 0xcaabu, 0x465fu, 0xa5d6baa863b9ea4fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITsSbOrchestrationImpl).Initialize(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITsSbOrchestrationImpl).Terminate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITsSbOrchestrationImpl).PrepareTargetForConnect(a0, a1) } },
            ))
        }
    }
}

private fun abiITsSbOrchestrationNotifySink_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITsSbOrchestrationNotifySink(ptr: COpaquePointer) : ITsSbBaseNotifySink(ptr) {
    fun OnReadyToConnect(pTarget: CPointer<*>?): Int = checkHresult(abiITsSbOrchestrationNotifySink_5(ptr, pTarget))
    fun OnReadyToConnect(pTarget: CValuesRef<*>?): Int = memScoped { OnReadyToConnect(pTarget?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x36c37d61u, 0x926bu, 0x442fu, 0xbca5118c6d50dcf2uL)
    }
}

interface ITsSbOrchestrationNotifySinkImpl : ITsSbBaseNotifySinkImpl {
    fun OnReadyToConnect(pTarget: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x36c37d61u, 0x926bu, 0x442fu, 0xbca5118c6d50dcf2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x36c37d61u, 0x926bu, 0x442fu, 0xbca5118c6d50dcf2uL), guidOf(0x808a6537u, 0x1282u, 0x4989u, 0x9e09f43938b71722uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITsSbOrchestrationNotifySinkImpl).OnError(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt -> implemented(self) { (it as ITsSbOrchestrationNotifySinkImpl).OnReportStatus(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbOrchestrationNotifySinkImpl).OnReadyToConnect(a0) } },
            ))
        }
    }
}

private fun abiITsSbPlacement_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ITsSbPlacement(ptr: COpaquePointer) : ITsSbPlugin(ptr) {
    fun QueryEnvironmentForTarget(pConnection: CPointer<*>?, pPlacementSink: CPointer<*>?): Int = checkHresult(abiITsSbPlacement_5(ptr, pConnection, pPlacementSink))
    fun QueryEnvironmentForTarget(pConnection: CValuesRef<*>?, pPlacementSink: CValuesRef<*>?): Int = memScoped { QueryEnvironmentForTarget(pConnection?.getPointer(this), pPlacementSink?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdaadee5fu, 0x6d32u, 0x480eu, 0x9e36ddab2329f06duL)
    }
}

interface ITsSbPlacementImpl : ITsSbPluginImpl {
    fun QueryEnvironmentForTarget(pConnection: COpaquePointer?, pPlacementSink: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdaadee5fu, 0x6d32u, 0x480eu, 0x9e36ddab2329f06duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdaadee5fu, 0x6d32u, 0x480eu, 0x9e36ddab2329f06duL), guidOf(0x48cd7406u, 0xcaabu, 0x465fu, 0xa5d6baa863b9ea4fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITsSbPlacementImpl).Initialize(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITsSbPlacementImpl).Terminate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITsSbPlacementImpl).QueryEnvironmentForTarget(a0, a1) } },
            ))
        }
    }
}

private fun abiITsSbPlacementNotifySink_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITsSbPlacementNotifySink(ptr: COpaquePointer) : ITsSbBaseNotifySink(ptr) {
    fun OnQueryEnvironmentCompleted(pEnvironment: CPointer<*>?): Int = checkHresult(abiITsSbPlacementNotifySink_5(ptr, pEnvironment))
    fun OnQueryEnvironmentCompleted(pEnvironment: CValuesRef<*>?): Int = memScoped { OnQueryEnvironmentCompleted(pEnvironment?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x68a0c487u, 0x2b4fu, 0x46c2u, 0x94a16ce685183634uL)
    }
}

interface ITsSbPlacementNotifySinkImpl : ITsSbBaseNotifySinkImpl {
    fun OnQueryEnvironmentCompleted(pEnvironment: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x68a0c487u, 0x2b4fu, 0x46c2u, 0x94a16ce685183634uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x68a0c487u, 0x2b4fu, 0x46c2u, 0x94a16ce685183634uL), guidOf(0x808a6537u, 0x1282u, 0x4989u, 0x9e09f43938b71722uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITsSbPlacementNotifySinkImpl).OnError(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt -> implemented(self) { (it as ITsSbPlacementNotifySinkImpl).OnReportStatus(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbPlacementNotifySinkImpl).OnQueryEnvironmentCompleted(a0) } },
            ))
        }
    }
}

private fun abiITsSbPlugin_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITsSbPlugin_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class ITsSbPlugin(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(pProvider: CPointer<*>?, pNotifySink: CPointer<*>?, pPropertySet: CPointer<*>?): Int = checkHresult(abiITsSbPlugin_3(ptr, pProvider, pNotifySink, pPropertySet))
    fun Initialize(pProvider: CValuesRef<*>?, pNotifySink: CValuesRef<*>?, pPropertySet: CValuesRef<*>?): Int = memScoped { Initialize(pProvider?.getPointer(this), pNotifySink?.getPointer(this), pPropertySet?.getPointer(this)) }
    fun Terminate(hr: Int): Int = checkHresult(abiITsSbPlugin_4(ptr, hr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x48cd7406u, 0xcaabu, 0x465fu, 0xa5d6baa863b9ea4fuL)
    }
}

interface ITsSbPluginImpl {
    fun Initialize(pProvider: COpaquePointer?, pNotifySink: COpaquePointer?, pPropertySet: COpaquePointer?): Int
    fun Terminate(hr: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x48cd7406u, 0xcaabu, 0x465fu, 0xa5d6baa863b9ea4fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x48cd7406u, 0xcaabu, 0x465fu, 0xa5d6baa863b9ea4fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITsSbPluginImpl).Initialize(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITsSbPluginImpl).Terminate(a0) } },
            ))
        }
    }
}

private fun abiITsSbPluginNotifySink_5(self: COpaquePointer?, a0: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITsSbPluginNotifySink_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ITsSbPluginNotifySink(ptr: COpaquePointer) : ITsSbBaseNotifySink(ptr) {
    fun OnInitialized(hr: Int): Int = checkHresult(abiITsSbPluginNotifySink_5(ptr, hr))
    fun OnTerminated(): Int = checkHresult(abiITsSbPluginNotifySink_6(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x44dfe30bu, 0xc3beu, 0x40f5u, 0xbf827a95bb795adfuL)
    }
}

interface ITsSbPluginNotifySinkImpl : ITsSbBaseNotifySinkImpl {
    fun OnInitialized(hr: Int): Int
    fun OnTerminated(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x44dfe30bu, 0xc3beu, 0x40f5u, 0xbf827a95bb795adfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x44dfe30bu, 0xc3beu, 0x40f5u, 0xbf827a95bb795adfuL), guidOf(0x808a6537u, 0x1282u, 0x4989u, 0x9e09f43938b71722uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITsSbPluginNotifySinkImpl).OnError(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt -> implemented(self) { (it as ITsSbPluginNotifySinkImpl).OnReportStatus(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITsSbPluginNotifySinkImpl).OnInitialized(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITsSbPluginNotifySinkImpl).OnTerminated() } },
            ))
        }
    }
}

open class ITsSbPluginPropertySet(ptr: COpaquePointer) : ITsSbPropertySet(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x95006e34u, 0x7effu, 0x4b6cu, 0xbb4049a4fda7cea6uL)
    }
}

interface ITsSbPluginPropertySetImpl : ITsSbPropertySetImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x95006e34u, 0x7effu, 0x4b6cu, 0xbb4049a4fda7cea6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x95006e34u, 0x7effu, 0x4b6cu, 0xbb4049a4fda7cea6uL), guidOf(0x5c025171u, 0xbb1eu, 0x4bafu, 0xa2126d5e9774b33buL), guidOf(0x55272a00u, 0x42cbu, 0x11ceu, 0x813500aa004bb851uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITsSbPluginPropertySetImpl).Read(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITsSbPluginPropertySetImpl).Write(a0, a1) } },
            ))
        }
    }
}

open class ITsSbPropertySet(ptr: COpaquePointer) : windows.win32.system.com.structuredstorage.IPropertyBag(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5c025171u, 0xbb1eu, 0x4bafu, 0xa2126d5e9774b33buL)
    }
}

interface ITsSbPropertySetImpl : windows.win32.system.com.structuredstorage.IPropertyBagImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5c025171u, 0xbb1eu, 0x4bafu, 0xa2126d5e9774b33buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5c025171u, 0xbb1eu, 0x4bafu, 0xa2126d5e9774b33buL), guidOf(0x55272a00u, 0x42cbu, 0x11ceu, 0x813500aa004bb851uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITsSbPropertySetImpl).Read(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITsSbPropertySetImpl).Write(a0, a1) } },
            ))
        }
    }
}

private fun abiITsSbProvider_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITsSbProvider_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITsSbProvider_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), address(a4))

private fun abiITsSbProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbProvider_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbProvider_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiITsSbProvider_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbProvider_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbProvider_11(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiITsSbProvider_12(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITsSbProvider_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbProvider_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITsSbProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateTargetObject(TargetName: CPointer<*>?, EnvironmentName: CPointer<*>?, ppTarget: CPointer<*>?): Int = checkHresult(abiITsSbProvider_3(ptr, TargetName, EnvironmentName, ppTarget))
    fun CreateTargetObject(TargetName: CValuesRef<*>?, EnvironmentName: CValuesRef<*>?, ppTarget: CValuesRef<*>?): Int = memScoped { CreateTargetObject(TargetName?.getPointer(this), EnvironmentName?.getPointer(this), ppTarget?.getPointer(this)) }
    fun CreateLoadBalanceResultObject(TargetName: CPointer<*>?, ppLBResult: CPointer<*>?): Int = checkHresult(abiITsSbProvider_4(ptr, TargetName, ppLBResult))
    fun CreateLoadBalanceResultObject(TargetName: CValuesRef<*>?, ppLBResult: CValuesRef<*>?): Int = memScoped { CreateLoadBalanceResultObject(TargetName?.getPointer(this), ppLBResult?.getPointer(this)) }
    fun CreateSessionObject(TargetName: CPointer<*>?, UserName: CPointer<*>?, Domain: CPointer<*>?, SessionId: UInt, ppSession: CPointer<*>?): Int = checkHresult(abiITsSbProvider_5(ptr, TargetName, UserName, Domain, SessionId, ppSession))
    fun CreateSessionObject(TargetName: CValuesRef<*>?, UserName: CValuesRef<*>?, Domain: CValuesRef<*>?, SessionId: UInt, ppSession: CValuesRef<*>?): Int = memScoped { CreateSessionObject(TargetName?.getPointer(this), UserName?.getPointer(this), Domain?.getPointer(this), SessionId, ppSession?.getPointer(this)) }
    fun CreatePluginPropertySet(ppPropertySet: CPointer<*>?): Int = checkHresult(abiITsSbProvider_6(ptr, ppPropertySet))
    fun CreatePluginPropertySet(ppPropertySet: CValuesRef<*>?): Int = memScoped { CreatePluginPropertySet(ppPropertySet?.getPointer(this)) }
    fun CreateTargetPropertySetObject(ppPropertySet: CPointer<*>?): Int = checkHresult(abiITsSbProvider_7(ptr, ppPropertySet))
    fun CreateTargetPropertySetObject(ppPropertySet: CValuesRef<*>?): Int = memScoped { CreateTargetPropertySetObject(ppPropertySet?.getPointer(this)) }
    fun CreateEnvironmentObject(Name: CPointer<*>?, ServerWeight: UInt, ppEnvironment: CPointer<*>?): Int = checkHresult(abiITsSbProvider_8(ptr, Name, ServerWeight, ppEnvironment))
    fun CreateEnvironmentObject(Name: CValuesRef<*>?, ServerWeight: UInt, ppEnvironment: CValuesRef<*>?): Int = memScoped { CreateEnvironmentObject(Name?.getPointer(this), ServerWeight, ppEnvironment?.getPointer(this)) }
    fun GetResourcePluginStore(ppStore: CPointer<*>?): Int = checkHresult(abiITsSbProvider_9(ptr, ppStore))
    fun GetResourcePluginStore(ppStore: CValuesRef<*>?): Int = memScoped { GetResourcePluginStore(ppStore?.getPointer(this)) }
    fun GetFilterPluginStore(ppStore: CPointer<*>?): Int = checkHresult(abiITsSbProvider_10(ptr, ppStore))
    fun GetFilterPluginStore(ppStore: CValuesRef<*>?): Int = memScoped { GetFilterPluginStore(ppStore?.getPointer(this)) }
    fun RegisterForNotification(notificationType: UInt, ResourceToMonitor: CPointer<*>?, pPluginNotification: CPointer<*>?): Int = checkHresult(abiITsSbProvider_11(ptr, notificationType, ResourceToMonitor, pPluginNotification))
    fun RegisterForNotification(notificationType: UInt, ResourceToMonitor: CValuesRef<*>?, pPluginNotification: CValuesRef<*>?): Int = memScoped { RegisterForNotification(notificationType, ResourceToMonitor?.getPointer(this), pPluginNotification?.getPointer(this)) }
    fun UnRegisterForNotification(notificationType: UInt, ResourceToMonitor: CPointer<*>?): Int = checkHresult(abiITsSbProvider_12(ptr, notificationType, ResourceToMonitor))
    fun UnRegisterForNotification(notificationType: UInt, ResourceToMonitor: CValuesRef<*>?): Int = memScoped { UnRegisterForNotification(notificationType, ResourceToMonitor?.getPointer(this)) }
    fun GetInstanceOfGlobalStore(ppGlobalStore: CPointer<*>?): Int = checkHresult(abiITsSbProvider_13(ptr, ppGlobalStore))
    fun GetInstanceOfGlobalStore(ppGlobalStore: CValuesRef<*>?): Int = memScoped { GetInstanceOfGlobalStore(ppGlobalStore?.getPointer(this)) }
    fun CreateEnvironmentPropertySetObject(ppPropertySet: CPointer<*>?): Int = checkHresult(abiITsSbProvider_14(ptr, ppPropertySet))
    fun CreateEnvironmentPropertySetObject(ppPropertySet: CValuesRef<*>?): Int = memScoped { CreateEnvironmentPropertySetObject(ppPropertySet?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x87a4098fu, 0x6d7bu, 0x44ddu, 0xbc178ce44e370d52uL)
    }
}

interface ITsSbProviderImpl {
    fun CreateTargetObject(TargetName: COpaquePointer?, EnvironmentName: COpaquePointer?, ppTarget: COpaquePointer?): Int
    fun CreateLoadBalanceResultObject(TargetName: COpaquePointer?, ppLBResult: COpaquePointer?): Int
    fun CreateSessionObject(TargetName: COpaquePointer?, UserName: COpaquePointer?, Domain: COpaquePointer?, SessionId: UInt, ppSession: COpaquePointer?): Int
    fun CreatePluginPropertySet(ppPropertySet: COpaquePointer?): Int
    fun CreateTargetPropertySetObject(ppPropertySet: COpaquePointer?): Int
    fun CreateEnvironmentObject(Name: COpaquePointer?, ServerWeight: UInt, ppEnvironment: COpaquePointer?): Int
    fun GetResourcePluginStore(ppStore: COpaquePointer?): Int
    fun GetFilterPluginStore(ppStore: COpaquePointer?): Int
    fun RegisterForNotification(notificationType: UInt, ResourceToMonitor: COpaquePointer?, pPluginNotification: COpaquePointer?): Int
    fun UnRegisterForNotification(notificationType: UInt, ResourceToMonitor: COpaquePointer?): Int
    fun GetInstanceOfGlobalStore(ppGlobalStore: COpaquePointer?): Int
    fun CreateEnvironmentPropertySetObject(ppPropertySet: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x87a4098fu, 0x6d7bu, 0x44ddu, 0xbc178ce44e370d52uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x87a4098fu, 0x6d7bu, 0x44ddu, 0xbc178ce44e370d52uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITsSbProviderImpl).CreateTargetObject(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITsSbProviderImpl).CreateLoadBalanceResultObject(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ITsSbProviderImpl).CreateSessionObject(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbProviderImpl).CreatePluginPropertySet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbProviderImpl).CreateTargetPropertySetObject(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITsSbProviderImpl).CreateEnvironmentObject(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbProviderImpl).GetResourcePluginStore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbProviderImpl).GetFilterPluginStore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITsSbProviderImpl).RegisterForNotification(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITsSbProviderImpl).UnRegisterForNotification(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbProviderImpl).GetInstanceOfGlobalStore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbProviderImpl).CreateEnvironmentPropertySetObject(a0) } },
            ))
        }
    }
}

private fun abiITsSbProvisioning_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITsSbProvisioning_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiITsSbProvisioning_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITsSbProvisioning_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITsSbProvisioning(ptr: COpaquePointer) : ITsSbPlugin(ptr) {
    fun CreateVirtualMachines(JobXmlString: CPointer<*>?, JobGuid: CPointer<*>?, pSink: CPointer<*>?): Int = checkHresult(abiITsSbProvisioning_5(ptr, JobXmlString, JobGuid, pSink))
    fun CreateVirtualMachines(JobXmlString: CValuesRef<*>?, JobGuid: CValuesRef<*>?, pSink: CValuesRef<*>?): Int = memScoped { CreateVirtualMachines(JobXmlString?.getPointer(this), JobGuid?.getPointer(this), pSink?.getPointer(this)) }
    fun PatchVirtualMachines(JobXmlString: CPointer<*>?, JobGuid: CPointer<*>?, pSink: CPointer<*>?, pVMPatchInfo: CPointer<*>?): Int = checkHresult(abiITsSbProvisioning_6(ptr, JobXmlString, JobGuid, pSink, pVMPatchInfo))
    fun PatchVirtualMachines(JobXmlString: CValuesRef<*>?, JobGuid: CValuesRef<*>?, pSink: CValuesRef<*>?, pVMPatchInfo: CValuesRef<*>?): Int = memScoped { PatchVirtualMachines(JobXmlString?.getPointer(this), JobGuid?.getPointer(this), pSink?.getPointer(this), pVMPatchInfo?.getPointer(this)) }
    fun DeleteVirtualMachines(JobXmlString: CPointer<*>?, JobGuid: CPointer<*>?, pSink: CPointer<*>?): Int = checkHresult(abiITsSbProvisioning_7(ptr, JobXmlString, JobGuid, pSink))
    fun DeleteVirtualMachines(JobXmlString: CValuesRef<*>?, JobGuid: CValuesRef<*>?, pSink: CValuesRef<*>?): Int = memScoped { DeleteVirtualMachines(JobXmlString?.getPointer(this), JobGuid?.getPointer(this), pSink?.getPointer(this)) }
    fun CancelJob(JobGuid: CPointer<*>?): Int = checkHresult(abiITsSbProvisioning_8(ptr, JobGuid))
    fun CancelJob(JobGuid: CValuesRef<*>?): Int = memScoped { CancelJob(JobGuid?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f6f0dbbu, 0x9e4fu, 0x462bu, 0x9c3ffccc3dcb6232uL)
    }
}

interface ITsSbProvisioningImpl : ITsSbPluginImpl {
    fun CreateVirtualMachines(JobXmlString: COpaquePointer?, JobGuid: COpaquePointer?, pSink: COpaquePointer?): Int
    fun PatchVirtualMachines(JobXmlString: COpaquePointer?, JobGuid: COpaquePointer?, pSink: COpaquePointer?, pVMPatchInfo: COpaquePointer?): Int
    fun DeleteVirtualMachines(JobXmlString: COpaquePointer?, JobGuid: COpaquePointer?, pSink: COpaquePointer?): Int
    fun CancelJob(JobGuid: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f6f0dbbu, 0x9e4fu, 0x462bu, 0x9c3ffccc3dcb6232uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2f6f0dbbu, 0x9e4fu, 0x462bu, 0x9c3ffccc3dcb6232uL), guidOf(0x48cd7406u, 0xcaabu, 0x465fu, 0xa5d6baa863b9ea4fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITsSbProvisioningImpl).Initialize(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITsSbProvisioningImpl).Terminate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITsSbProvisioningImpl).CreateVirtualMachines(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITsSbProvisioningImpl).PatchVirtualMachines(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITsSbProvisioningImpl).DeleteVirtualMachines(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbProvisioningImpl).CancelJob(a0) } },
            ))
        }
    }
}

private fun abiITsSbProvisioningPluginNotifySink_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbProvisioningPluginNotifySink_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

private fun abiITsSbProvisioningPluginNotifySink_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiITsSbProvisioningPluginNotifySink_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITsSbProvisioningPluginNotifySink_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbProvisioningPluginNotifySink_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

open class ITsSbProvisioningPluginNotifySink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnJobCreated(pVmNotifyInfo: CPointer<*>?): Int = checkHresult(abiITsSbProvisioningPluginNotifySink_3(ptr, pVmNotifyInfo))
    fun OnJobCreated(pVmNotifyInfo: CValuesRef<*>?): Int = memScoped { OnJobCreated(pVmNotifyInfo?.getPointer(this)) }
    fun OnVirtualMachineStatusChanged(pVmNotifyEntry: CPointer<*>?, VmNotifyStatus: Int, ErrorCode: Int, ErrorDescr: CPointer<*>?): Int = checkHresult(abiITsSbProvisioningPluginNotifySink_4(ptr, pVmNotifyEntry, VmNotifyStatus, ErrorCode, ErrorDescr))
    fun OnVirtualMachineStatusChanged(pVmNotifyEntry: CValuesRef<*>?, VmNotifyStatus: Int, ErrorCode: Int, ErrorDescr: CValuesRef<*>?): Int = memScoped { OnVirtualMachineStatusChanged(pVmNotifyEntry?.getPointer(this), VmNotifyStatus, ErrorCode, ErrorDescr?.getPointer(this)) }
    fun OnJobCompleted(ResultCode: Int, ResultDescription: CPointer<*>?): Int = checkHresult(abiITsSbProvisioningPluginNotifySink_5(ptr, ResultCode, ResultDescription))
    fun OnJobCompleted(ResultCode: Int, ResultDescription: CValuesRef<*>?): Int = memScoped { OnJobCompleted(ResultCode, ResultDescription?.getPointer(this)) }
    fun OnJobCancelled(): Int = checkHresult(abiITsSbProvisioningPluginNotifySink_6(ptr))
    fun LockVirtualMachine(pVmNotifyEntry: CPointer<*>?): Int = checkHresult(abiITsSbProvisioningPluginNotifySink_7(ptr, pVmNotifyEntry))
    fun LockVirtualMachine(pVmNotifyEntry: CValuesRef<*>?): Int = memScoped { LockVirtualMachine(pVmNotifyEntry?.getPointer(this)) }
    fun OnVirtualMachineHostStatusChanged(VmHost: CPointer<*>?, VmHostNotifyStatus: Int, ErrorCode: Int, ErrorDescr: CPointer<*>?): Int = checkHresult(abiITsSbProvisioningPluginNotifySink_8(ptr, VmHost, VmHostNotifyStatus, ErrorCode, ErrorDescr))
    fun OnVirtualMachineHostStatusChanged(VmHost: CValuesRef<*>?, VmHostNotifyStatus: Int, ErrorCode: Int, ErrorDescr: CValuesRef<*>?): Int = memScoped { OnVirtualMachineHostStatusChanged(VmHost?.getPointer(this), VmHostNotifyStatus, ErrorCode, ErrorDescr?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaca87a8eu, 0x818bu, 0x4581u, 0xa03249c3dfb9c701uL)
    }
}

interface ITsSbProvisioningPluginNotifySinkImpl {
    fun OnJobCreated(pVmNotifyInfo: COpaquePointer?): Int
    fun OnVirtualMachineStatusChanged(pVmNotifyEntry: COpaquePointer?, VmNotifyStatus: Int, ErrorCode: Int, ErrorDescr: COpaquePointer?): Int
    fun OnJobCompleted(ResultCode: Int, ResultDescription: COpaquePointer?): Int
    fun OnJobCancelled(): Int
    fun LockVirtualMachine(pVmNotifyEntry: COpaquePointer?): Int
    fun OnVirtualMachineHostStatusChanged(VmHost: COpaquePointer?, VmHostNotifyStatus: Int, ErrorCode: Int, ErrorDescr: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaca87a8eu, 0x818bu, 0x4581u, 0xa03249c3dfb9c701uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaca87a8eu, 0x818bu, 0x4581u, 0xa03249c3dfb9c701uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbProvisioningPluginNotifySinkImpl).OnJobCreated(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ITsSbProvisioningPluginNotifySinkImpl).OnVirtualMachineStatusChanged(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITsSbProvisioningPluginNotifySinkImpl).OnJobCompleted(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITsSbProvisioningPluginNotifySinkImpl).OnJobCancelled() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbProvisioningPluginNotifySinkImpl).LockVirtualMachine(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ITsSbProvisioningPluginNotifySinkImpl).OnVirtualMachineHostStatusChanged(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiITsSbResourceNotification_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiITsSbResourceNotification_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITsSbResourceNotification_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class ITsSbResourceNotification(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun NotifySessionChange(changeType: Int, pSession: CPointer<*>?): Int = checkHresult(abiITsSbResourceNotification_3(ptr, changeType, pSession))
    fun NotifySessionChange(changeType: Int, pSession: CValuesRef<*>?): Int = memScoped { NotifySessionChange(changeType, pSession?.getPointer(this)) }
    fun NotifyTargetChange(TargetChangeType: UInt, pTarget: CPointer<*>?): Int = checkHresult(abiITsSbResourceNotification_4(ptr, TargetChangeType, pTarget))
    fun NotifyTargetChange(TargetChangeType: UInt, pTarget: CValuesRef<*>?): Int = memScoped { NotifyTargetChange(TargetChangeType, pTarget?.getPointer(this)) }
    fun NotifyClientConnectionStateChange(ChangeType: Int, pConnection: CPointer<*>?): Int = checkHresult(abiITsSbResourceNotification_5(ptr, ChangeType, pConnection))
    fun NotifyClientConnectionStateChange(ChangeType: Int, pConnection: CValuesRef<*>?): Int = memScoped { NotifyClientConnectionStateChange(ChangeType, pConnection?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x65d3e85au, 0xc39bu, 0x11dcu, 0xb92d3cd255d89593uL)
    }
}

interface ITsSbResourceNotificationImpl {
    fun NotifySessionChange(changeType: Int, pSession: COpaquePointer?): Int
    fun NotifyTargetChange(TargetChangeType: UInt, pTarget: COpaquePointer?): Int
    fun NotifyClientConnectionStateChange(ChangeType: Int, pConnection: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x65d3e85au, 0xc39bu, 0x11dcu, 0xb92d3cd255d89593uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x65d3e85au, 0xc39bu, 0x11dcu, 0xb92d3cd255d89593uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITsSbResourceNotificationImpl).NotifySessionChange(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITsSbResourceNotificationImpl).NotifyTargetChange(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITsSbResourceNotificationImpl).NotifyClientConnectionStateChange(a0, a1) } },
            ))
        }
    }
}

private fun abiITsSbResourceNotificationEx_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), a4)

private fun abiITsSbResourceNotificationEx_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiITsSbResourceNotificationEx_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), a5)

open class ITsSbResourceNotificationEx(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun NotifySessionChangeEx(targetName: CPointer<*>?, userName: CPointer<*>?, domain: CPointer<*>?, sessionId: UInt, sessionState: Int): Int = checkHresult(abiITsSbResourceNotificationEx_3(ptr, targetName, userName, domain, sessionId, sessionState))
    fun NotifySessionChangeEx(targetName: CValuesRef<*>?, userName: CValuesRef<*>?, domain: CValuesRef<*>?, sessionId: UInt, sessionState: Int): Int = memScoped { NotifySessionChangeEx(targetName?.getPointer(this), userName?.getPointer(this), domain?.getPointer(this), sessionId, sessionState) }
    fun NotifyTargetChangeEx(targetName: CPointer<*>?, targetChangeType: UInt): Int = checkHresult(abiITsSbResourceNotificationEx_4(ptr, targetName, targetChangeType))
    fun NotifyTargetChangeEx(targetName: CValuesRef<*>?, targetChangeType: UInt): Int = memScoped { NotifyTargetChangeEx(targetName?.getPointer(this), targetChangeType) }
    fun NotifyClientConnectionStateChangeEx(userName: CPointer<*>?, domain: CPointer<*>?, initialProgram: CPointer<*>?, poolName: CPointer<*>?, targetName: CPointer<*>?, connectionChangeType: Int): Int = checkHresult(abiITsSbResourceNotificationEx_5(ptr, userName, domain, initialProgram, poolName, targetName, connectionChangeType))
    fun NotifyClientConnectionStateChangeEx(userName: CValuesRef<*>?, domain: CValuesRef<*>?, initialProgram: CValuesRef<*>?, poolName: CValuesRef<*>?, targetName: CValuesRef<*>?, connectionChangeType: Int): Int = memScoped { NotifyClientConnectionStateChangeEx(userName?.getPointer(this), domain?.getPointer(this), initialProgram?.getPointer(this), poolName?.getPointer(this), targetName?.getPointer(this), connectionChangeType) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa8a47fdeu, 0xca91u, 0x44d2u, 0xb8973aa28a43b2b7uL)
    }
}

interface ITsSbResourceNotificationExImpl {
    fun NotifySessionChangeEx(targetName: COpaquePointer?, userName: COpaquePointer?, domain: COpaquePointer?, sessionId: UInt, sessionState: Int): Int
    fun NotifyTargetChangeEx(targetName: COpaquePointer?, targetChangeType: UInt): Int
    fun NotifyClientConnectionStateChangeEx(userName: COpaquePointer?, domain: COpaquePointer?, initialProgram: COpaquePointer?, poolName: COpaquePointer?, targetName: COpaquePointer?, connectionChangeType: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa8a47fdeu, 0xca91u, 0x44d2u, 0xb8973aa28a43b2b7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa8a47fdeu, 0xca91u, 0x44d2u, 0xb8973aa28a43b2b7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: Int -> implemented(self) { (it as ITsSbResourceNotificationExImpl).NotifySessionChangeEx(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ITsSbResourceNotificationExImpl).NotifyTargetChangeEx(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: Int -> implemented(self) { (it as ITsSbResourceNotificationExImpl).NotifyClientConnectionStateChangeEx(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

open class ITsSbResourcePlugin(ptr: COpaquePointer) : ITsSbPlugin(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xea8db42cu, 0x98edu, 0x4535u, 0xa88b2a164f35490fuL)
    }
}

interface ITsSbResourcePluginImpl : ITsSbPluginImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xea8db42cu, 0x98edu, 0x4535u, 0xa88b2a164f35490fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xea8db42cu, 0x98edu, 0x4535u, 0xa88b2a164f35490fuL), guidOf(0x48cd7406u, 0xcaabu, 0x465fu, 0xa5d6baa863b9ea4fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITsSbResourcePluginImpl).Initialize(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITsSbResourcePluginImpl).Terminate(a0) } },
            ))
        }
    }
}

private fun abiITsSbResourcePluginStore_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITsSbResourcePluginStore_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiITsSbResourcePluginStore_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbResourcePluginStore_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbResourcePluginStore_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbResourcePluginStore_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiITsSbResourcePluginStore_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITsSbResourcePluginStore_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITsSbResourcePluginStore_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITsSbResourcePluginStore_12(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiITsSbResourcePluginStore_13(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiITsSbResourcePluginStore_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbResourcePluginStore_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITsSbResourcePluginStore_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITsSbResourcePluginStore_17(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiITsSbResourcePluginStore_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbResourcePluginStore_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), address(a4), address(a5))

private fun abiITsSbResourcePluginStore_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5), address(a6), address(a7))

private fun abiITsSbResourcePluginStore_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITsSbResourcePluginStore_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITsSbResourcePluginStore_23(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITsSbResourcePluginStore_24(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITsSbResourcePluginStore_25(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiITsSbResourcePluginStore_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbResourcePluginStore_27(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: Int, a4: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3, address(a4))

private fun abiITsSbResourcePluginStore_28(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITsSbResourcePluginStore_29(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITsSbResourcePluginStore_30(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 30).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class ITsSbResourcePluginStore(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun QueryTarget(TargetName: CPointer<*>?, FarmName: CPointer<*>?, ppTarget: CPointer<*>?): Int = checkHresult(abiITsSbResourcePluginStore_3(ptr, TargetName, FarmName, ppTarget))
    fun QueryTarget(TargetName: CValuesRef<*>?, FarmName: CValuesRef<*>?, ppTarget: CValuesRef<*>?): Int = memScoped { QueryTarget(TargetName?.getPointer(this), FarmName?.getPointer(this), ppTarget?.getPointer(this)) }
    fun QuerySessionBySessionId(dwSessionId: UInt, TargetName: CPointer<*>?, ppSession: CPointer<*>?): Int = checkHresult(abiITsSbResourcePluginStore_4(ptr, dwSessionId, TargetName, ppSession))
    fun QuerySessionBySessionId(dwSessionId: UInt, TargetName: CValuesRef<*>?, ppSession: CValuesRef<*>?): Int = memScoped { QuerySessionBySessionId(dwSessionId, TargetName?.getPointer(this), ppSession?.getPointer(this)) }
    fun AddTargetToStore(pTarget: CPointer<*>?): Int = checkHresult(abiITsSbResourcePluginStore_5(ptr, pTarget))
    fun AddTargetToStore(pTarget: CValuesRef<*>?): Int = memScoped { AddTargetToStore(pTarget?.getPointer(this)) }
    fun AddSessionToStore(pSession: CPointer<*>?): Int = checkHresult(abiITsSbResourcePluginStore_6(ptr, pSession))
    fun AddSessionToStore(pSession: CValuesRef<*>?): Int = memScoped { AddSessionToStore(pSession?.getPointer(this)) }
    fun AddEnvironmentToStore(pEnvironment: CPointer<*>?): Int = checkHresult(abiITsSbResourcePluginStore_7(ptr, pEnvironment))
    fun AddEnvironmentToStore(pEnvironment: CValuesRef<*>?): Int = memScoped { AddEnvironmentToStore(pEnvironment?.getPointer(this)) }
    fun RemoveEnvironmentFromStore(EnvironmentName: CPointer<*>?, bIgnoreOwner: Int): Int = checkHresult(abiITsSbResourcePluginStore_8(ptr, EnvironmentName, bIgnoreOwner))
    fun RemoveEnvironmentFromStore(EnvironmentName: CValuesRef<*>?, bIgnoreOwner: Int): Int = memScoped { RemoveEnvironmentFromStore(EnvironmentName?.getPointer(this), bIgnoreOwner) }
    fun EnumerateFarms(pdwCount: CPointer<*>?, pVal: CPointer<*>?): Int = checkHresult(abiITsSbResourcePluginStore_9(ptr, pdwCount, pVal))
    fun EnumerateFarms(pdwCount: CValuesRef<*>?, pVal: CValuesRef<*>?): Int = memScoped { EnumerateFarms(pdwCount?.getPointer(this), pVal?.getPointer(this)) }
    fun QueryEnvironment(EnvironmentName: CPointer<*>?, ppEnvironment: CPointer<*>?): Int = checkHresult(abiITsSbResourcePluginStore_10(ptr, EnvironmentName, ppEnvironment))
    fun QueryEnvironment(EnvironmentName: CValuesRef<*>?, ppEnvironment: CValuesRef<*>?): Int = memScoped { QueryEnvironment(EnvironmentName?.getPointer(this), ppEnvironment?.getPointer(this)) }
    fun EnumerateEnvironments(pdwCount: CPointer<*>?, pVal: CPointer<*>?): Int = checkHresult(abiITsSbResourcePluginStore_11(ptr, pdwCount, pVal))
    fun EnumerateEnvironments(pdwCount: CValuesRef<*>?, pVal: CValuesRef<*>?): Int = memScoped { EnumerateEnvironments(pdwCount?.getPointer(this), pVal?.getPointer(this)) }
    fun SaveTarget(pTarget: CPointer<*>?, bForceWrite: Int): Int = checkHresult(abiITsSbResourcePluginStore_12(ptr, pTarget, bForceWrite))
    fun SaveTarget(pTarget: CValuesRef<*>?, bForceWrite: Int): Int = memScoped { SaveTarget(pTarget?.getPointer(this), bForceWrite) }
    fun SaveEnvironment(pEnvironment: CPointer<*>?, bForceWrite: Int): Int = checkHresult(abiITsSbResourcePluginStore_13(ptr, pEnvironment, bForceWrite))
    fun SaveEnvironment(pEnvironment: CValuesRef<*>?, bForceWrite: Int): Int = memScoped { SaveEnvironment(pEnvironment?.getPointer(this), bForceWrite) }
    fun SaveSession(pSession: CPointer<*>?): Int = checkHresult(abiITsSbResourcePluginStore_14(ptr, pSession))
    fun SaveSession(pSession: CValuesRef<*>?): Int = memScoped { SaveSession(pSession?.getPointer(this)) }
    fun SetTargetProperty(TargetName: CPointer<*>?, PropertyName: CPointer<*>?, pProperty: CPointer<*>?): Int = checkHresult(abiITsSbResourcePluginStore_15(ptr, TargetName, PropertyName, pProperty))
    fun SetTargetProperty(TargetName: CValuesRef<*>?, PropertyName: CValuesRef<*>?, pProperty: CValuesRef<*>?): Int = memScoped { SetTargetProperty(TargetName?.getPointer(this), PropertyName?.getPointer(this), pProperty?.getPointer(this)) }
    fun SetEnvironmentProperty(EnvironmentName: CPointer<*>?, PropertyName: CPointer<*>?, pProperty: CPointer<*>?): Int = checkHresult(abiITsSbResourcePluginStore_16(ptr, EnvironmentName, PropertyName, pProperty))
    fun SetEnvironmentProperty(EnvironmentName: CValuesRef<*>?, PropertyName: CValuesRef<*>?, pProperty: CValuesRef<*>?): Int = memScoped { SetEnvironmentProperty(EnvironmentName?.getPointer(this), PropertyName?.getPointer(this), pProperty?.getPointer(this)) }
    fun SetTargetState(targetName: CPointer<*>?, newState: Int, pOldState: CPointer<*>?): Int = checkHresult(abiITsSbResourcePluginStore_17(ptr, targetName, newState, pOldState))
    fun SetTargetState(targetName: CValuesRef<*>?, newState: Int, pOldState: CValuesRef<*>?): Int = memScoped { SetTargetState(targetName?.getPointer(this), newState, pOldState?.getPointer(this)) }
    fun SetSessionState(sbSession: CPointer<*>?): Int = checkHresult(abiITsSbResourcePluginStore_18(ptr, sbSession))
    fun SetSessionState(sbSession: CValuesRef<*>?): Int = memScoped { SetSessionState(sbSession?.getPointer(this)) }
    fun EnumerateTargets(FarmName: CPointer<*>?, EnvName: CPointer<*>?, sortByFieldId: Int, sortyByPropName: CPointer<*>?, pdwCount: CPointer<*>?, pVal: CPointer<*>?): Int = checkHresult(abiITsSbResourcePluginStore_19(ptr, FarmName, EnvName, sortByFieldId, sortyByPropName, pdwCount, pVal))
    fun EnumerateTargets(FarmName: CValuesRef<*>?, EnvName: CValuesRef<*>?, sortByFieldId: Int, sortyByPropName: CValuesRef<*>?, pdwCount: CValuesRef<*>?, pVal: CValuesRef<*>?): Int = memScoped { EnumerateTargets(FarmName?.getPointer(this), EnvName?.getPointer(this), sortByFieldId, sortyByPropName?.getPointer(this), pdwCount?.getPointer(this), pVal?.getPointer(this)) }
    fun EnumerateSessions(targetName: CPointer<*>?, userName: CPointer<*>?, userDomain: CPointer<*>?, poolName: CPointer<*>?, initialProgram: CPointer<*>?, pSessionState: CPointer<*>?, pdwCount: CPointer<*>?, ppVal: CPointer<*>?): Int = checkHresult(abiITsSbResourcePluginStore_20(ptr, targetName, userName, userDomain, poolName, initialProgram, pSessionState, pdwCount, ppVal))
    fun EnumerateSessions(targetName: CValuesRef<*>?, userName: CValuesRef<*>?, userDomain: CValuesRef<*>?, poolName: CValuesRef<*>?, initialProgram: CValuesRef<*>?, pSessionState: CValuesRef<*>?, pdwCount: CValuesRef<*>?, ppVal: CValuesRef<*>?): Int = memScoped { EnumerateSessions(targetName?.getPointer(this), userName?.getPointer(this), userDomain?.getPointer(this), poolName?.getPointer(this), initialProgram?.getPointer(this), pSessionState?.getPointer(this), pdwCount?.getPointer(this), ppVal?.getPointer(this)) }
    fun GetFarmProperty(farmName: CPointer<*>?, propertyName: CPointer<*>?, pVarValue: CPointer<*>?): Int = checkHresult(abiITsSbResourcePluginStore_21(ptr, farmName, propertyName, pVarValue))
    fun GetFarmProperty(farmName: CValuesRef<*>?, propertyName: CValuesRef<*>?, pVarValue: CValuesRef<*>?): Int = memScoped { GetFarmProperty(farmName?.getPointer(this), propertyName?.getPointer(this), pVarValue?.getPointer(this)) }
    fun DeleteTarget(targetName: CPointer<*>?, hostName: CPointer<*>?): Int = checkHresult(abiITsSbResourcePluginStore_22(ptr, targetName, hostName))
    fun DeleteTarget(targetName: CValuesRef<*>?, hostName: CValuesRef<*>?): Int = memScoped { DeleteTarget(targetName?.getPointer(this), hostName?.getPointer(this)) }
    fun SetTargetPropertyWithVersionCheck(pTarget: CPointer<*>?, PropertyName: CPointer<*>?, pProperty: CPointer<*>?): Int = checkHresult(abiITsSbResourcePluginStore_23(ptr, pTarget, PropertyName, pProperty))
    fun SetTargetPropertyWithVersionCheck(pTarget: CValuesRef<*>?, PropertyName: CValuesRef<*>?, pProperty: CValuesRef<*>?): Int = memScoped { SetTargetPropertyWithVersionCheck(pTarget?.getPointer(this), PropertyName?.getPointer(this), pProperty?.getPointer(this)) }
    fun SetEnvironmentPropertyWithVersionCheck(pEnvironment: CPointer<*>?, PropertyName: CPointer<*>?, pProperty: CPointer<*>?): Int = checkHresult(abiITsSbResourcePluginStore_24(ptr, pEnvironment, PropertyName, pProperty))
    fun SetEnvironmentPropertyWithVersionCheck(pEnvironment: CValuesRef<*>?, PropertyName: CValuesRef<*>?, pProperty: CValuesRef<*>?): Int = memScoped { SetEnvironmentPropertyWithVersionCheck(pEnvironment?.getPointer(this), PropertyName?.getPointer(this), pProperty?.getPointer(this)) }
    fun AcquireTargetLock(targetName: CPointer<*>?, dwTimeout: UInt, ppContext: CPointer<*>?): Int = checkHresult(abiITsSbResourcePluginStore_25(ptr, targetName, dwTimeout, ppContext))
    fun AcquireTargetLock(targetName: CValuesRef<*>?, dwTimeout: UInt, ppContext: CValuesRef<*>?): Int = memScoped { AcquireTargetLock(targetName?.getPointer(this), dwTimeout, ppContext?.getPointer(this)) }
    fun ReleaseTargetLock(pContext: CPointer<*>?): Int = checkHresult(abiITsSbResourcePluginStore_26(ptr, pContext))
    fun ReleaseTargetLock(pContext: CValuesRef<*>?): Int = memScoped { ReleaseTargetLock(pContext?.getPointer(this)) }
    fun TestAndSetServerState(PoolName: CPointer<*>?, ServerFQDN: CPointer<*>?, NewState: Int, TestState: Int, pInitState: CPointer<*>?): Int = checkHresult(abiITsSbResourcePluginStore_27(ptr, PoolName, ServerFQDN, NewState, TestState, pInitState))
    fun TestAndSetServerState(PoolName: CValuesRef<*>?, ServerFQDN: CValuesRef<*>?, NewState: Int, TestState: Int, pInitState: CValuesRef<*>?): Int = memScoped { TestAndSetServerState(PoolName?.getPointer(this), ServerFQDN?.getPointer(this), NewState, TestState, pInitState?.getPointer(this)) }
    fun SetServerWaitingToStart(PoolName: CPointer<*>?, serverName: CPointer<*>?): Int = checkHresult(abiITsSbResourcePluginStore_28(ptr, PoolName, serverName))
    fun SetServerWaitingToStart(PoolName: CValuesRef<*>?, serverName: CValuesRef<*>?): Int = memScoped { SetServerWaitingToStart(PoolName?.getPointer(this), serverName?.getPointer(this)) }
    fun GetServerState(PoolName: CPointer<*>?, ServerFQDN: CPointer<*>?, pState: CPointer<*>?): Int = checkHresult(abiITsSbResourcePluginStore_29(ptr, PoolName, ServerFQDN, pState))
    fun GetServerState(PoolName: CValuesRef<*>?, ServerFQDN: CValuesRef<*>?, pState: CValuesRef<*>?): Int = memScoped { GetServerState(PoolName?.getPointer(this), ServerFQDN?.getPointer(this), pState?.getPointer(this)) }
    fun SetServerDrainMode(ServerFQDN: CPointer<*>?, DrainMode: UInt): Int = checkHresult(abiITsSbResourcePluginStore_30(ptr, ServerFQDN, DrainMode))
    fun SetServerDrainMode(ServerFQDN: CValuesRef<*>?, DrainMode: UInt): Int = memScoped { SetServerDrainMode(ServerFQDN?.getPointer(this), DrainMode) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5c38f65fu, 0xbcf1u, 0x4036u, 0xa6bf9e3cccae0b63uL)
    }
}

interface ITsSbResourcePluginStoreImpl {
    fun QueryTarget(TargetName: COpaquePointer?, FarmName: COpaquePointer?, ppTarget: COpaquePointer?): Int
    fun QuerySessionBySessionId(dwSessionId: UInt, TargetName: COpaquePointer?, ppSession: COpaquePointer?): Int
    fun AddTargetToStore(pTarget: COpaquePointer?): Int
    fun AddSessionToStore(pSession: COpaquePointer?): Int
    fun AddEnvironmentToStore(pEnvironment: COpaquePointer?): Int
    fun RemoveEnvironmentFromStore(EnvironmentName: COpaquePointer?, bIgnoreOwner: Int): Int
    fun EnumerateFarms(pdwCount: COpaquePointer?, pVal: COpaquePointer?): Int
    fun QueryEnvironment(EnvironmentName: COpaquePointer?, ppEnvironment: COpaquePointer?): Int
    fun EnumerateEnvironments(pdwCount: COpaquePointer?, pVal: COpaquePointer?): Int
    fun SaveTarget(pTarget: COpaquePointer?, bForceWrite: Int): Int
    fun SaveEnvironment(pEnvironment: COpaquePointer?, bForceWrite: Int): Int
    fun SaveSession(pSession: COpaquePointer?): Int
    fun SetTargetProperty(TargetName: COpaquePointer?, PropertyName: COpaquePointer?, pProperty: COpaquePointer?): Int
    fun SetEnvironmentProperty(EnvironmentName: COpaquePointer?, PropertyName: COpaquePointer?, pProperty: COpaquePointer?): Int
    fun SetTargetState(targetName: COpaquePointer?, newState: Int, pOldState: COpaquePointer?): Int
    fun SetSessionState(sbSession: COpaquePointer?): Int
    fun EnumerateTargets(FarmName: COpaquePointer?, EnvName: COpaquePointer?, sortByFieldId: Int, sortyByPropName: COpaquePointer?, pdwCount: COpaquePointer?, pVal: COpaquePointer?): Int
    fun EnumerateSessions(targetName: COpaquePointer?, userName: COpaquePointer?, userDomain: COpaquePointer?, poolName: COpaquePointer?, initialProgram: COpaquePointer?, pSessionState: COpaquePointer?, pdwCount: COpaquePointer?, ppVal: COpaquePointer?): Int
    fun GetFarmProperty(farmName: COpaquePointer?, propertyName: COpaquePointer?, pVarValue: COpaquePointer?): Int
    fun DeleteTarget(targetName: COpaquePointer?, hostName: COpaquePointer?): Int
    fun SetTargetPropertyWithVersionCheck(pTarget: COpaquePointer?, PropertyName: COpaquePointer?, pProperty: COpaquePointer?): Int
    fun SetEnvironmentPropertyWithVersionCheck(pEnvironment: COpaquePointer?, PropertyName: COpaquePointer?, pProperty: COpaquePointer?): Int
    fun AcquireTargetLock(targetName: COpaquePointer?, dwTimeout: UInt, ppContext: COpaquePointer?): Int
    fun ReleaseTargetLock(pContext: COpaquePointer?): Int
    fun TestAndSetServerState(PoolName: COpaquePointer?, ServerFQDN: COpaquePointer?, NewState: Int, TestState: Int, pInitState: COpaquePointer?): Int
    fun SetServerWaitingToStart(PoolName: COpaquePointer?, serverName: COpaquePointer?): Int
    fun GetServerState(PoolName: COpaquePointer?, ServerFQDN: COpaquePointer?, pState: COpaquePointer?): Int
    fun SetServerDrainMode(ServerFQDN: COpaquePointer?, DrainMode: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5c38f65fu, 0xbcf1u, 0x4036u, 0xa6bf9e3cccae0b63uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5c38f65fu, 0xbcf1u, 0x4036u, 0xa6bf9e3cccae0b63uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITsSbResourcePluginStoreImpl).QueryTarget(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITsSbResourcePluginStoreImpl).QuerySessionBySessionId(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbResourcePluginStoreImpl).AddTargetToStore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbResourcePluginStoreImpl).AddSessionToStore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbResourcePluginStoreImpl).AddEnvironmentToStore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ITsSbResourcePluginStoreImpl).RemoveEnvironmentFromStore(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITsSbResourcePluginStoreImpl).EnumerateFarms(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITsSbResourcePluginStoreImpl).QueryEnvironment(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITsSbResourcePluginStoreImpl).EnumerateEnvironments(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ITsSbResourcePluginStoreImpl).SaveTarget(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ITsSbResourcePluginStoreImpl).SaveEnvironment(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbResourcePluginStoreImpl).SaveSession(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITsSbResourcePluginStoreImpl).SetTargetProperty(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITsSbResourcePluginStoreImpl).SetEnvironmentProperty(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITsSbResourcePluginStoreImpl).SetTargetState(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbResourcePluginStoreImpl).SetSessionState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ITsSbResourcePluginStoreImpl).EnumerateTargets(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ITsSbResourcePluginStoreImpl).EnumerateSessions(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITsSbResourcePluginStoreImpl).GetFarmProperty(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITsSbResourcePluginStoreImpl).DeleteTarget(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITsSbResourcePluginStoreImpl).SetTargetPropertyWithVersionCheck(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITsSbResourcePluginStoreImpl).SetEnvironmentPropertyWithVersionCheck(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITsSbResourcePluginStoreImpl).AcquireTargetLock(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbResourcePluginStoreImpl).ReleaseTargetLock(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as ITsSbResourcePluginStoreImpl).TestAndSetServerState(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITsSbResourcePluginStoreImpl).SetServerWaitingToStart(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITsSbResourcePluginStoreImpl).GetServerState(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ITsSbResourcePluginStoreImpl).SetServerDrainMode(a0, a1) } },
            ))
        }
    }
}

private fun abiITsSbServiceNotification_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITsSbServiceNotification_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ITsSbServiceNotification(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun NotifyServiceFailure(): Int = checkHresult(abiITsSbServiceNotification_3(ptr))
    fun NotifyServiceSuccess(): Int = checkHresult(abiITsSbServiceNotification_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x86cb68aeu, 0x86e0u, 0x4f57u, 0x8a64bb7406bc5550uL)
    }
}

interface ITsSbServiceNotificationImpl {
    fun NotifyServiceFailure(): Int
    fun NotifyServiceSuccess(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x86cb68aeu, 0x86e0u, 0x4f57u, 0x8a64bb7406bc5550uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x86cb68aeu, 0x86e0u, 0x4f57u, 0x8a64bb7406bc5550uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITsSbServiceNotificationImpl).NotifyServiceFailure() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITsSbServiceNotificationImpl).NotifyServiceSuccess() } },
            ))
        }
    }
}

private fun abiITsSbSession_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbSession_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbSession_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbSession_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbSession_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbSession_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbSession_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITsSbSession_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbSession_11(self: COpaquePointer?, a0: CValue<platform.windows.FILETIME>): Int = memScoped { method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<platform.windows.FILETIME>())) }

private fun abiITsSbSession_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbSession_13(self: COpaquePointer?, a0: CValue<platform.windows.FILETIME>): Int = memScoped { method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<platform.windows.FILETIME>())) }

private fun abiITsSbSession_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbSession_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbSession_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbSession_17(self: COpaquePointer?, a0: CValue<CLIENT_DISPLAY>): Int = memScoped { method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<CLIENT_DISPLAY>())) }

private fun abiITsSbSession_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbSession_19(self: COpaquePointer?, a0: UInt): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class ITsSbSession(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_SessionId(pVal: CPointer<*>?): Int = checkHresult(abiITsSbSession_3(ptr, pVal))
    fun get_SessionId(pVal: CValuesRef<*>?): Int = memScoped { get_SessionId(pVal?.getPointer(this)) }
    fun get_TargetName(targetName: CPointer<*>?): Int = checkHresult(abiITsSbSession_4(ptr, targetName))
    fun get_TargetName(targetName: CValuesRef<*>?): Int = memScoped { get_TargetName(targetName?.getPointer(this)) }
    fun put_TargetName(targetName: CPointer<*>?): Int = checkHresult(abiITsSbSession_5(ptr, targetName))
    fun put_TargetName(targetName: CValuesRef<*>?): Int = memScoped { put_TargetName(targetName?.getPointer(this)) }
    fun get_Username(userName: CPointer<*>?): Int = checkHresult(abiITsSbSession_6(ptr, userName))
    fun get_Username(userName: CValuesRef<*>?): Int = memScoped { get_Username(userName?.getPointer(this)) }
    fun get_Domain(domain: CPointer<*>?): Int = checkHresult(abiITsSbSession_7(ptr, domain))
    fun get_Domain(domain: CValuesRef<*>?): Int = memScoped { get_Domain(domain?.getPointer(this)) }
    fun get_State(pState: CPointer<*>?): Int = checkHresult(abiITsSbSession_8(ptr, pState))
    fun get_State(pState: CValuesRef<*>?): Int = memScoped { get_State(pState?.getPointer(this)) }
    fun put_State(State: Int): Int = checkHresult(abiITsSbSession_9(ptr, State))
    fun get_CreateTime(pTime: CPointer<*>?): Int = checkHresult(abiITsSbSession_10(ptr, pTime))
    fun get_CreateTime(pTime: CValuesRef<*>?): Int = memScoped { get_CreateTime(pTime?.getPointer(this)) }
    fun put_CreateTime(Time: CValue<platform.windows.FILETIME>): Int = checkHresult(abiITsSbSession_11(ptr, Time))
    fun get_DisconnectTime(pTime: CPointer<*>?): Int = checkHresult(abiITsSbSession_12(ptr, pTime))
    fun get_DisconnectTime(pTime: CValuesRef<*>?): Int = memScoped { get_DisconnectTime(pTime?.getPointer(this)) }
    fun put_DisconnectTime(Time: CValue<platform.windows.FILETIME>): Int = checkHresult(abiITsSbSession_13(ptr, Time))
    fun get_InitialProgram(app: CPointer<*>?): Int = checkHresult(abiITsSbSession_14(ptr, app))
    fun get_InitialProgram(app: CValuesRef<*>?): Int = memScoped { get_InitialProgram(app?.getPointer(this)) }
    fun put_InitialProgram(Application: CPointer<*>?): Int = checkHresult(abiITsSbSession_15(ptr, Application))
    fun put_InitialProgram(Application: CValuesRef<*>?): Int = memScoped { put_InitialProgram(Application?.getPointer(this)) }
    fun get_ClientDisplay(pClientDisplay: CPointer<*>?): Int = checkHresult(abiITsSbSession_16(ptr, pClientDisplay))
    fun get_ClientDisplay(pClientDisplay: CValuesRef<*>?): Int = memScoped { get_ClientDisplay(pClientDisplay?.getPointer(this)) }
    fun put_ClientDisplay(pClientDisplay: CValue<CLIENT_DISPLAY>): Int = checkHresult(abiITsSbSession_17(ptr, pClientDisplay))
    fun get_ProtocolType(pVal: CPointer<*>?): Int = checkHresult(abiITsSbSession_18(ptr, pVal))
    fun get_ProtocolType(pVal: CValuesRef<*>?): Int = memScoped { get_ProtocolType(pVal?.getPointer(this)) }
    fun put_ProtocolType(Val: UInt): Int = checkHresult(abiITsSbSession_19(ptr, Val))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd453aac7u, 0xb1d8u, 0x4c5eu, 0xba349afb4c8c5510uL)
    }
}

interface ITsSbSessionImpl {
    fun get_SessionId(pVal: COpaquePointer?): Int
    fun get_TargetName(targetName: COpaquePointer?): Int
    fun put_TargetName(targetName: COpaquePointer?): Int
    fun get_Username(userName: COpaquePointer?): Int
    fun get_Domain(domain: COpaquePointer?): Int
    fun get_State(pState: COpaquePointer?): Int
    fun put_State(State: Int): Int
    fun get_CreateTime(pTime: COpaquePointer?): Int
    fun get_DisconnectTime(pTime: COpaquePointer?): Int
    fun get_InitialProgram(app: COpaquePointer?): Int
    fun put_InitialProgram(Application: COpaquePointer?): Int
    fun get_ClientDisplay(pClientDisplay: COpaquePointer?): Int
    fun get_ProtocolType(pVal: COpaquePointer?): Int
    fun put_ProtocolType(Val: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd453aac7u, 0xb1d8u, 0x4c5eu, 0xba349afb4c8c5510uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd453aac7u, 0xb1d8u, 0x4c5eu, 0xba349afb4c8c5510uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbSessionImpl).get_SessionId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbSessionImpl).get_TargetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbSessionImpl).put_TargetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbSessionImpl).get_Username(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbSessionImpl).get_Domain(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbSessionImpl).get_State(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITsSbSessionImpl).put_State(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbSessionImpl).get_CreateTime(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbSessionImpl).get_DisconnectTime(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbSessionImpl).get_InitialProgram(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbSessionImpl).put_InitialProgram(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbSessionImpl).get_ClientDisplay(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbSessionImpl).get_ProtocolType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITsSbSessionImpl).put_ProtocolType(a0) } },
            ))
        }
    }
}

private fun abiITsSbTarget_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbTarget_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbTarget_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbTarget_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbTarget_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbTarget_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbTarget_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbTarget_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbTarget_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITsSbTarget_12(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiITsSbTarget_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbTarget_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITsSbTarget_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbTarget_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbTarget_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbTarget_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbTarget_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbTarget_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbTarget_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITsSbTarget(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_TargetName(pVal: CPointer<*>?): Int = checkHresult(abiITsSbTarget_3(ptr, pVal))
    fun get_TargetName(pVal: CValuesRef<*>?): Int = memScoped { get_TargetName(pVal?.getPointer(this)) }
    fun put_TargetName(Val: CPointer<*>?): Int = checkHresult(abiITsSbTarget_4(ptr, Val))
    fun put_TargetName(Val: CValuesRef<*>?): Int = memScoped { put_TargetName(Val?.getPointer(this)) }
    fun get_FarmName(pVal: CPointer<*>?): Int = checkHresult(abiITsSbTarget_5(ptr, pVal))
    fun get_FarmName(pVal: CValuesRef<*>?): Int = memScoped { get_FarmName(pVal?.getPointer(this)) }
    fun put_FarmName(Val: CPointer<*>?): Int = checkHresult(abiITsSbTarget_6(ptr, Val))
    fun put_FarmName(Val: CValuesRef<*>?): Int = memScoped { put_FarmName(Val?.getPointer(this)) }
    fun get_TargetFQDN(TargetFqdnName: CPointer<*>?): Int = checkHresult(abiITsSbTarget_7(ptr, TargetFqdnName))
    fun get_TargetFQDN(TargetFqdnName: CValuesRef<*>?): Int = memScoped { get_TargetFQDN(TargetFqdnName?.getPointer(this)) }
    fun put_TargetFQDN(Val: CPointer<*>?): Int = checkHresult(abiITsSbTarget_8(ptr, Val))
    fun put_TargetFQDN(Val: CValuesRef<*>?): Int = memScoped { put_TargetFQDN(Val?.getPointer(this)) }
    fun get_TargetNetbios(TargetNetbiosName: CPointer<*>?): Int = checkHresult(abiITsSbTarget_9(ptr, TargetNetbiosName))
    fun get_TargetNetbios(TargetNetbiosName: CValuesRef<*>?): Int = memScoped { get_TargetNetbios(TargetNetbiosName?.getPointer(this)) }
    fun put_TargetNetbios(Val: CPointer<*>?): Int = checkHresult(abiITsSbTarget_10(ptr, Val))
    fun put_TargetNetbios(Val: CValuesRef<*>?): Int = memScoped { put_TargetNetbios(Val?.getPointer(this)) }
    fun get_IpAddresses(SOCKADDR: CPointer<*>?, numAddresses: CPointer<*>?): Int = checkHresult(abiITsSbTarget_11(ptr, SOCKADDR, numAddresses))
    fun get_IpAddresses(SOCKADDR: CValuesRef<*>?, numAddresses: CValuesRef<*>?): Int = memScoped { get_IpAddresses(SOCKADDR?.getPointer(this), numAddresses?.getPointer(this)) }
    fun put_IpAddresses(SOCKADDR: CPointer<*>?, numAddresses: UInt): Int = checkHresult(abiITsSbTarget_12(ptr, SOCKADDR, numAddresses))
    fun put_IpAddresses(SOCKADDR: CValuesRef<*>?, numAddresses: UInt): Int = memScoped { put_IpAddresses(SOCKADDR?.getPointer(this), numAddresses) }
    fun get_TargetState(pState: CPointer<*>?): Int = checkHresult(abiITsSbTarget_13(ptr, pState))
    fun get_TargetState(pState: CValuesRef<*>?): Int = memScoped { get_TargetState(pState?.getPointer(this)) }
    fun put_TargetState(State: Int): Int = checkHresult(abiITsSbTarget_14(ptr, State))
    fun get_TargetPropertySet(ppPropertySet: CPointer<*>?): Int = checkHresult(abiITsSbTarget_15(ptr, ppPropertySet))
    fun get_TargetPropertySet(ppPropertySet: CValuesRef<*>?): Int = memScoped { get_TargetPropertySet(ppPropertySet?.getPointer(this)) }
    fun put_TargetPropertySet(pVal: CPointer<*>?): Int = checkHresult(abiITsSbTarget_16(ptr, pVal))
    fun put_TargetPropertySet(pVal: CValuesRef<*>?): Int = memScoped { put_TargetPropertySet(pVal?.getPointer(this)) }
    fun get_EnvironmentName(pVal: CPointer<*>?): Int = checkHresult(abiITsSbTarget_17(ptr, pVal))
    fun get_EnvironmentName(pVal: CValuesRef<*>?): Int = memScoped { get_EnvironmentName(pVal?.getPointer(this)) }
    fun put_EnvironmentName(Val: CPointer<*>?): Int = checkHresult(abiITsSbTarget_18(ptr, Val))
    fun put_EnvironmentName(Val: CValuesRef<*>?): Int = memScoped { put_EnvironmentName(Val?.getPointer(this)) }
    fun get_NumSessions(pNumSessions: CPointer<*>?): Int = checkHresult(abiITsSbTarget_19(ptr, pNumSessions))
    fun get_NumSessions(pNumSessions: CValuesRef<*>?): Int = memScoped { get_NumSessions(pNumSessions?.getPointer(this)) }
    fun get_NumPendingConnections(pNumPendingConnections: CPointer<*>?): Int = checkHresult(abiITsSbTarget_20(ptr, pNumPendingConnections))
    fun get_NumPendingConnections(pNumPendingConnections: CValuesRef<*>?): Int = memScoped { get_NumPendingConnections(pNumPendingConnections?.getPointer(this)) }
    fun get_TargetLoad(pTargetLoad: CPointer<*>?): Int = checkHresult(abiITsSbTarget_21(ptr, pTargetLoad))
    fun get_TargetLoad(pTargetLoad: CValuesRef<*>?): Int = memScoped { get_TargetLoad(pTargetLoad?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x16616eccu, 0x272du, 0x411du, 0xb324126893033856uL)
    }
}

interface ITsSbTargetImpl {
    fun get_TargetName(pVal: COpaquePointer?): Int
    fun put_TargetName(Val: COpaquePointer?): Int
    fun get_FarmName(pVal: COpaquePointer?): Int
    fun put_FarmName(Val: COpaquePointer?): Int
    fun get_TargetFQDN(TargetFqdnName: COpaquePointer?): Int
    fun put_TargetFQDN(Val: COpaquePointer?): Int
    fun get_TargetNetbios(TargetNetbiosName: COpaquePointer?): Int
    fun put_TargetNetbios(Val: COpaquePointer?): Int
    fun get_IpAddresses(SOCKADDR: COpaquePointer?, numAddresses: COpaquePointer?): Int
    fun put_IpAddresses(SOCKADDR: COpaquePointer?, numAddresses: UInt): Int
    fun get_TargetState(pState: COpaquePointer?): Int
    fun put_TargetState(State: Int): Int
    fun get_TargetPropertySet(ppPropertySet: COpaquePointer?): Int
    fun put_TargetPropertySet(pVal: COpaquePointer?): Int
    fun get_EnvironmentName(pVal: COpaquePointer?): Int
    fun put_EnvironmentName(Val: COpaquePointer?): Int
    fun get_NumSessions(pNumSessions: COpaquePointer?): Int
    fun get_NumPendingConnections(pNumPendingConnections: COpaquePointer?): Int
    fun get_TargetLoad(pTargetLoad: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x16616eccu, 0x272du, 0x411du, 0xb324126893033856uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x16616eccu, 0x272du, 0x411du, 0xb324126893033856uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbTargetImpl).get_TargetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbTargetImpl).put_TargetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbTargetImpl).get_FarmName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbTargetImpl).put_FarmName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbTargetImpl).get_TargetFQDN(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbTargetImpl).put_TargetFQDN(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbTargetImpl).get_TargetNetbios(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbTargetImpl).put_TargetNetbios(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITsSbTargetImpl).get_IpAddresses(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ITsSbTargetImpl).put_IpAddresses(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbTargetImpl).get_TargetState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITsSbTargetImpl).put_TargetState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbTargetImpl).get_TargetPropertySet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbTargetImpl).put_TargetPropertySet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbTargetImpl).get_EnvironmentName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbTargetImpl).put_EnvironmentName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbTargetImpl).get_NumSessions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbTargetImpl).get_NumPendingConnections(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbTargetImpl).get_TargetLoad(a0) } },
            ))
        }
    }
}

open class ITsSbTargetPropertySet(ptr: COpaquePointer) : ITsSbPropertySet(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf7bda5d6u, 0x994cu, 0x4e11u, 0xa0792763b61830acuL)
    }
}

interface ITsSbTargetPropertySetImpl : ITsSbPropertySetImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf7bda5d6u, 0x994cu, 0x4e11u, 0xa0792763b61830acuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf7bda5d6u, 0x994cu, 0x4e11u, 0xa0792763b61830acuL), guidOf(0x5c025171u, 0xbb1eu, 0x4bafu, 0xa2126d5e9774b33buL), guidOf(0x55272a00u, 0x42cbu, 0x11ceu, 0x813500aa004bb851uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITsSbTargetPropertySetImpl).Read(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITsSbTargetPropertySetImpl).Write(a0, a1) } },
            ))
        }
    }
}

private fun abiITsSbTaskInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbTaskInfo_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbTaskInfo_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbTaskInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbTaskInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbTaskInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbTaskInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbTaskInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbTaskInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITsSbTaskInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_TargetId(pName: CPointer<*>?): Int = checkHresult(abiITsSbTaskInfo_3(ptr, pName))
    fun get_TargetId(pName: CValuesRef<*>?): Int = memScoped { get_TargetId(pName?.getPointer(this)) }
    fun get_StartTime(pStartTime: CPointer<*>?): Int = checkHresult(abiITsSbTaskInfo_4(ptr, pStartTime))
    fun get_StartTime(pStartTime: CValuesRef<*>?): Int = memScoped { get_StartTime(pStartTime?.getPointer(this)) }
    fun get_EndTime(pEndTime: CPointer<*>?): Int = checkHresult(abiITsSbTaskInfo_5(ptr, pEndTime))
    fun get_EndTime(pEndTime: CValuesRef<*>?): Int = memScoped { get_EndTime(pEndTime?.getPointer(this)) }
    fun get_Deadline(pDeadline: CPointer<*>?): Int = checkHresult(abiITsSbTaskInfo_6(ptr, pDeadline))
    fun get_Deadline(pDeadline: CValuesRef<*>?): Int = memScoped { get_Deadline(pDeadline?.getPointer(this)) }
    fun get_Identifier(pIdentifier: CPointer<*>?): Int = checkHresult(abiITsSbTaskInfo_7(ptr, pIdentifier))
    fun get_Identifier(pIdentifier: CValuesRef<*>?): Int = memScoped { get_Identifier(pIdentifier?.getPointer(this)) }
    fun get_Label(pLabel: CPointer<*>?): Int = checkHresult(abiITsSbTaskInfo_8(ptr, pLabel))
    fun get_Label(pLabel: CValuesRef<*>?): Int = memScoped { get_Label(pLabel?.getPointer(this)) }
    fun get_Context(pContext: CPointer<*>?): Int = checkHresult(abiITsSbTaskInfo_9(ptr, pContext))
    fun get_Context(pContext: CValuesRef<*>?): Int = memScoped { get_Context(pContext?.getPointer(this)) }
    fun get_Plugin(pPlugin: CPointer<*>?): Int = checkHresult(abiITsSbTaskInfo_10(ptr, pPlugin))
    fun get_Plugin(pPlugin: CValuesRef<*>?): Int = memScoped { get_Plugin(pPlugin?.getPointer(this)) }
    fun get_Status(pStatus: CPointer<*>?): Int = checkHresult(abiITsSbTaskInfo_11(ptr, pStatus))
    fun get_Status(pStatus: CValuesRef<*>?): Int = memScoped { get_Status(pStatus?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x523d1083u, 0x89beu, 0x48ddu, 0x99ea04e82ffa7265uL)
    }
}

interface ITsSbTaskInfoImpl {
    fun get_TargetId(pName: COpaquePointer?): Int
    fun get_StartTime(pStartTime: COpaquePointer?): Int
    fun get_EndTime(pEndTime: COpaquePointer?): Int
    fun get_Deadline(pDeadline: COpaquePointer?): Int
    fun get_Identifier(pIdentifier: COpaquePointer?): Int
    fun get_Label(pLabel: COpaquePointer?): Int
    fun get_Context(pContext: COpaquePointer?): Int
    fun get_Plugin(pPlugin: COpaquePointer?): Int
    fun get_Status(pStatus: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x523d1083u, 0x89beu, 0x48ddu, 0x99ea04e82ffa7265uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x523d1083u, 0x89beu, 0x48ddu, 0x99ea04e82ffa7265uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbTaskInfoImpl).get_TargetId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbTaskInfoImpl).get_StartTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbTaskInfoImpl).get_EndTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbTaskInfoImpl).get_Deadline(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbTaskInfoImpl).get_Identifier(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbTaskInfoImpl).get_Label(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbTaskInfoImpl).get_Context(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbTaskInfoImpl).get_Plugin(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbTaskInfoImpl).get_Status(a0) } },
            ))
        }
    }
}

private fun abiITsSbTaskPlugin_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITsSbTaskPlugin_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

open class ITsSbTaskPlugin(ptr: COpaquePointer) : ITsSbPlugin(ptr) {
    fun InitializeTaskPlugin(pITsSbTaskPluginNotifySink: CPointer<*>?): Int = checkHresult(abiITsSbTaskPlugin_5(ptr, pITsSbTaskPluginNotifySink))
    fun InitializeTaskPlugin(pITsSbTaskPluginNotifySink: CValuesRef<*>?): Int = memScoped { InitializeTaskPlugin(pITsSbTaskPluginNotifySink?.getPointer(this)) }
    fun SetTaskQueue(pszHostName: CPointer<*>?, SbTaskInfoSize: UInt, pITsSbTaskInfo: CPointer<*>?): Int = checkHresult(abiITsSbTaskPlugin_6(ptr, pszHostName, SbTaskInfoSize, pITsSbTaskInfo))
    fun SetTaskQueue(pszHostName: CValuesRef<*>?, SbTaskInfoSize: UInt, pITsSbTaskInfo: CValuesRef<*>?): Int = memScoped { SetTaskQueue(pszHostName?.getPointer(this), SbTaskInfoSize, pITsSbTaskInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfa22ef0fu, 0x8705u, 0x41beu, 0x93bc44bdbcf1c9c4uL)
    }
}

interface ITsSbTaskPluginImpl : ITsSbPluginImpl {
    fun InitializeTaskPlugin(pITsSbTaskPluginNotifySink: COpaquePointer?): Int
    fun SetTaskQueue(pszHostName: COpaquePointer?, SbTaskInfoSize: UInt, pITsSbTaskInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfa22ef0fu, 0x8705u, 0x41beu, 0x93bc44bdbcf1c9c4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfa22ef0fu, 0x8705u, 0x41beu, 0x93bc44bdbcf1c9c4uL), guidOf(0x48cd7406u, 0xcaabu, 0x465fu, 0xa5d6baa863b9ea4fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITsSbTaskPluginImpl).Initialize(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITsSbTaskPluginImpl).Terminate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbTaskPluginImpl).InitializeTaskPlugin(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITsSbTaskPluginImpl).SetTaskQueue(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiITsSbTaskPluginNotifySink_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<platform.windows.FILETIME>, a2: CValue<platform.windows.FILETIME>, a3: CValue<platform.windows.FILETIME>, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: UInt, a8: CPointer<*>?): Int = memScoped { method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<platform.windows.FILETIME>()), byValue(a2.getPointer(this), sizeOf<platform.windows.FILETIME>()), byValue(a3.getPointer(this), sizeOf<platform.windows.FILETIME>()), address(a4), address(a5), address(a6), a7.toInt(), address(a8)) }

private fun abiITsSbTaskPluginNotifySink_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITsSbTaskPluginNotifySink_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiITsSbTaskPluginNotifySink_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITsSbTaskPluginNotifySink(ptr: COpaquePointer) : ITsSbBaseNotifySink(ptr) {
    fun OnSetTaskTime(szTargetName: CPointer<*>?, TaskStartTime: CValue<platform.windows.FILETIME>, TaskEndTime: CValue<platform.windows.FILETIME>, TaskDeadline: CValue<platform.windows.FILETIME>, szTaskLabel: CPointer<*>?, szTaskIdentifier: CPointer<*>?, szTaskPlugin: CPointer<*>?, dwTaskStatus: UInt, saContext: CPointer<*>?): Int = checkHresult(abiITsSbTaskPluginNotifySink_5(ptr, szTargetName, TaskStartTime, TaskEndTime, TaskDeadline, szTaskLabel, szTaskIdentifier, szTaskPlugin, dwTaskStatus, saContext))
    fun OnSetTaskTime(szTargetName: CValuesRef<*>?, TaskStartTime: CValue<platform.windows.FILETIME>, TaskEndTime: CValue<platform.windows.FILETIME>, TaskDeadline: CValue<platform.windows.FILETIME>, szTaskLabel: CValuesRef<*>?, szTaskIdentifier: CValuesRef<*>?, szTaskPlugin: CValuesRef<*>?, dwTaskStatus: UInt, saContext: CValuesRef<*>?): Int = memScoped { OnSetTaskTime(szTargetName?.getPointer(this), TaskStartTime, TaskEndTime, TaskDeadline, szTaskLabel?.getPointer(this), szTaskIdentifier?.getPointer(this), szTaskPlugin?.getPointer(this), dwTaskStatus, saContext?.getPointer(this)) }
    fun OnDeleteTaskTime(szTargetName: CPointer<*>?, szTaskIdentifier: CPointer<*>?): Int = checkHresult(abiITsSbTaskPluginNotifySink_6(ptr, szTargetName, szTaskIdentifier))
    fun OnDeleteTaskTime(szTargetName: CValuesRef<*>?, szTaskIdentifier: CValuesRef<*>?): Int = memScoped { OnDeleteTaskTime(szTargetName?.getPointer(this), szTaskIdentifier?.getPointer(this)) }
    fun OnUpdateTaskStatus(szTargetName: CPointer<*>?, TaskIdentifier: CPointer<*>?, TaskStatus: Int): Int = checkHresult(abiITsSbTaskPluginNotifySink_7(ptr, szTargetName, TaskIdentifier, TaskStatus))
    fun OnUpdateTaskStatus(szTargetName: CValuesRef<*>?, TaskIdentifier: CValuesRef<*>?, TaskStatus: Int): Int = memScoped { OnUpdateTaskStatus(szTargetName?.getPointer(this), TaskIdentifier?.getPointer(this), TaskStatus) }
    fun OnReportTasks(szHostName: CPointer<*>?): Int = checkHresult(abiITsSbTaskPluginNotifySink_8(ptr, szHostName))
    fun OnReportTasks(szHostName: CValuesRef<*>?): Int = memScoped { OnReportTasks(szHostName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6aaf899eu, 0xc2ecu, 0x45eeu, 0xaa3745e60895261auL)
    }
}

interface ITsSbTaskPluginNotifySinkImpl : ITsSbBaseNotifySinkImpl {
    fun OnDeleteTaskTime(szTargetName: COpaquePointer?, szTaskIdentifier: COpaquePointer?): Int
    fun OnUpdateTaskStatus(szTargetName: COpaquePointer?, TaskIdentifier: COpaquePointer?, TaskStatus: Int): Int
    fun OnReportTasks(szHostName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6aaf899eu, 0xc2ecu, 0x45eeu, 0xaa3745e60895261auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6aaf899eu, 0xc2ecu, 0x45eeu, 0xaa3745e60895261auL), guidOf(0x808a6537u, 0x1282u, 0x4989u, 0x9e09f43938b71722uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITsSbTaskPluginNotifySinkImpl).OnError(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt -> implemented(self) { (it as ITsSbTaskPluginNotifySinkImpl).OnReportStatus(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITsSbTaskPluginNotifySinkImpl).OnDeleteTaskTime(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as ITsSbTaskPluginNotifySinkImpl).OnUpdateTaskStatus(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITsSbTaskPluginNotifySinkImpl).OnReportTasks(a0) } },
            ))
        }
    }
}

private fun abiIWRdsEnhancedFastReconnectArbitrator_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

open class IWRdsEnhancedFastReconnectArbitrator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSessionForEnhancedFastReconnect(pSessionIdArray: CPointer<*>?, dwSessionCount: UInt, pResultSessionId: CPointer<*>?): Int = checkHresult(abiIWRdsEnhancedFastReconnectArbitrator_3(ptr, pSessionIdArray, dwSessionCount, pResultSessionId))
    fun GetSessionForEnhancedFastReconnect(pSessionIdArray: CValuesRef<*>?, dwSessionCount: UInt, pResultSessionId: CValuesRef<*>?): Int = memScoped { GetSessionForEnhancedFastReconnect(pSessionIdArray?.getPointer(this), dwSessionCount, pResultSessionId?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5718ae9bu, 0x47f2u, 0x499fu, 0xb634d8175bd51131uL)
    }
}

interface IWRdsEnhancedFastReconnectArbitratorImpl {
    fun GetSessionForEnhancedFastReconnect(pSessionIdArray: COpaquePointer?, dwSessionCount: UInt, pResultSessionId: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5718ae9bu, 0x47f2u, 0x499fu, 0xb634d8175bd51131uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5718ae9bu, 0x47f2u, 0x499fu, 0xb634d8175bd51131uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWRdsEnhancedFastReconnectArbitratorImpl).GetSessionForEnhancedFastReconnect(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWRdsGraphicsChannel_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWRdsGraphicsChannel_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWRdsGraphicsChannel_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWRdsGraphicsChannel(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Write(cbSize: UInt, pBuffer: CPointer<*>?, pContext: CPointer<*>?): Int = checkHresult(abiIWRdsGraphicsChannel_3(ptr, cbSize, pBuffer, pContext))
    fun Write(cbSize: UInt, pBuffer: CValuesRef<*>?, pContext: CValuesRef<*>?): Int = memScoped { Write(cbSize, pBuffer?.getPointer(this), pContext?.getPointer(this)) }
    fun Close(): Int = checkHresult(abiIWRdsGraphicsChannel_4(ptr))
    fun Open(pChannelEvents: CPointer<*>?, pOpenContext: CPointer<*>?): Int = checkHresult(abiIWRdsGraphicsChannel_5(ptr, pChannelEvents, pOpenContext))
    fun Open(pChannelEvents: CValuesRef<*>?, pOpenContext: CValuesRef<*>?): Int = memScoped { Open(pChannelEvents?.getPointer(this), pOpenContext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x684b7a0bu, 0xedffu, 0x43adu, 0xd5a24a8d5388f401uL)
    }
}

interface IWRdsGraphicsChannelImpl {
    fun Write(cbSize: UInt, pBuffer: COpaquePointer?, pContext: COpaquePointer?): Int
    fun Close(): Int
    fun Open(pChannelEvents: COpaquePointer?, pOpenContext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x684b7a0bu, 0xedffu, 0x43adu, 0xd5a24a8d5388f401uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x684b7a0bu, 0xedffu, 0x43adu, 0xd5a24a8d5388f401uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWRdsGraphicsChannelImpl).Write(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWRdsGraphicsChannelImpl).Close() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWRdsGraphicsChannelImpl).Open(a0, a1) } },
            ))
        }
    }
}

private fun abiIWRdsGraphicsChannelEvents_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWRdsGraphicsChannelEvents_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWRdsGraphicsChannelEvents_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWRdsGraphicsChannelEvents_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3.toInt())

private fun abiIWRdsGraphicsChannelEvents_7(self: COpaquePointer?, a0: UInt, a1: UInt, a2: ULong): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toLong())

open class IWRdsGraphicsChannelEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnDataReceived(cbSize: UInt, pBuffer: CPointer<*>?): Int = checkHresult(abiIWRdsGraphicsChannelEvents_3(ptr, cbSize, pBuffer))
    fun OnDataReceived(cbSize: UInt, pBuffer: CValuesRef<*>?): Int = memScoped { OnDataReceived(cbSize, pBuffer?.getPointer(this)) }
    fun OnClose(): Int = checkHresult(abiIWRdsGraphicsChannelEvents_4(ptr))
    fun OnChannelOpened(OpenResult: Int, pOpenContext: CPointer<*>?): Int = checkHresult(abiIWRdsGraphicsChannelEvents_5(ptr, OpenResult, pOpenContext))
    fun OnChannelOpened(OpenResult: Int, pOpenContext: CValuesRef<*>?): Int = memScoped { OnChannelOpened(OpenResult, pOpenContext?.getPointer(this)) }
    fun OnDataSent(pWriteContext: CPointer<*>?, bCancelled: Int, pBuffer: CPointer<*>?, cbBuffer: UInt): Int = checkHresult(abiIWRdsGraphicsChannelEvents_6(ptr, pWriteContext, bCancelled, pBuffer, cbBuffer))
    fun OnDataSent(pWriteContext: CValuesRef<*>?, bCancelled: Int, pBuffer: CValuesRef<*>?, cbBuffer: UInt): Int = memScoped { OnDataSent(pWriteContext?.getPointer(this), bCancelled, pBuffer?.getPointer(this), cbBuffer) }
    fun OnMetricsUpdate(bandwidth: UInt, RTT: UInt, lastSentByteIndex: ULong): Int = checkHresult(abiIWRdsGraphicsChannelEvents_7(ptr, bandwidth, RTT, lastSentByteIndex))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x67f2368cu, 0xd674u, 0x4faeu, 0x66a5d20628a640d2uL)
    }
}

interface IWRdsGraphicsChannelEventsImpl {
    fun OnDataReceived(cbSize: UInt, pBuffer: COpaquePointer?): Int
    fun OnClose(): Int
    fun OnChannelOpened(OpenResult: Int, pOpenContext: COpaquePointer?): Int
    fun OnDataSent(pWriteContext: COpaquePointer?, bCancelled: Int, pBuffer: COpaquePointer?, cbBuffer: UInt): Int
    fun OnMetricsUpdate(bandwidth: UInt, RTT: UInt, lastSentByteIndex: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x67f2368cu, 0xd674u, 0x4faeu, 0x66a5d20628a640d2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x67f2368cu, 0xd674u, 0x4faeu, 0x66a5d20628a640d2uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWRdsGraphicsChannelEventsImpl).OnDataReceived(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWRdsGraphicsChannelEventsImpl).OnClose() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWRdsGraphicsChannelEventsImpl).OnChannelOpened(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IWRdsGraphicsChannelEventsImpl).OnDataSent(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: ULong -> implemented(self) { (it as IWRdsGraphicsChannelEventsImpl).OnMetricsUpdate(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWRdsGraphicsChannelManager_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

open class IWRdsGraphicsChannelManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateChannel(pszChannelName: CPointer<*>?, channelType: Int, ppVirtualChannel: CPointer<*>?): Int = checkHresult(abiIWRdsGraphicsChannelManager_3(ptr, pszChannelName, channelType, ppVirtualChannel))
    fun CreateChannel(pszChannelName: CValuesRef<*>?, channelType: Int, ppVirtualChannel: CValuesRef<*>?): Int = memScoped { CreateChannel(pszChannelName?.getPointer(this), channelType, ppVirtualChannel?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd57159u, 0xe83eu, 0x476au, 0xa8b94a7976e71e18uL)
    }
}

interface IWRdsGraphicsChannelManagerImpl {
    fun CreateChannel(pszChannelName: COpaquePointer?, channelType: Int, ppVirtualChannel: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd57159u, 0xe83eu, 0x476au, 0xa8b94a7976e71e18uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfd57159u, 0xe83eu, 0x476au, 0xa8b94a7976e71e18uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IWRdsGraphicsChannelManagerImpl).CreateChannel(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWRdsProtocolConnection_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWRdsProtocolConnection_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWRdsProtocolConnection_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWRdsProtocolConnection_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWRdsProtocolConnection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWRdsProtocolConnection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWRdsProtocolConnection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWRdsProtocolConnection_10(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong())

private fun abiIWRdsProtocolConnection_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWRdsProtocolConnection_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWRdsProtocolConnection_13(self: COpaquePointer?, a0: UInt): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWRdsProtocolConnection_14(self: COpaquePointer?, a0: UInt, a1: ULong, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toLong(), address(a2), address(a3))

private fun abiIWRdsProtocolConnection_15(self: COpaquePointer?, a0: ULong, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1, address(a2), address(a3))

private fun abiIWRdsProtocolConnection_16(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1), address(a2), address(a3), address(a4))

private fun abiIWRdsProtocolConnection_17(self: COpaquePointer?, a0: UInt): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWRdsProtocolConnection_18(self: COpaquePointer?): Int = method(self, 18).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWRdsProtocolConnection_19(self: COpaquePointer?): Int = method(self, 19).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWRdsProtocolConnection_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWRdsProtocolConnection_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWRdsProtocolConnection_22(self: COpaquePointer?, a0: UInt): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWRdsProtocolConnection_23(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: UInt, a3: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2.toInt(), address(a3))

private fun abiIWRdsProtocolConnection_24(self: COpaquePointer?, a0: CValue<GUID>, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = memScoped { method(self, 24).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1.toInt(), a2.toInt(), address(a3), address(a4)) }

private fun abiIWRdsProtocolConnection_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWRdsProtocolConnection_26(self: COpaquePointer?, a0: UInt): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IWRdsProtocolConnection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetLogonErrorRedirector(ppLogonErrorRedir: CPointer<*>?): Int = checkHresult(abiIWRdsProtocolConnection_3(ptr, ppLogonErrorRedir))
    fun GetLogonErrorRedirector(ppLogonErrorRedir: CValuesRef<*>?): Int = memScoped { GetLogonErrorRedirector(ppLogonErrorRedir?.getPointer(this)) }
    fun AcceptConnection(): Int = checkHresult(abiIWRdsProtocolConnection_4(ptr))
    fun GetClientData(pClientData: CPointer<*>?): Int = checkHresult(abiIWRdsProtocolConnection_5(ptr, pClientData))
    fun GetClientData(pClientData: CValuesRef<*>?): Int = memScoped { GetClientData(pClientData?.getPointer(this)) }
    fun GetClientMonitorData(pNumMonitors: CPointer<*>?, pPrimaryMonitor: CPointer<*>?): Int = checkHresult(abiIWRdsProtocolConnection_6(ptr, pNumMonitors, pPrimaryMonitor))
    fun GetClientMonitorData(pNumMonitors: CValuesRef<*>?, pPrimaryMonitor: CValuesRef<*>?): Int = memScoped { GetClientMonitorData(pNumMonitors?.getPointer(this), pPrimaryMonitor?.getPointer(this)) }
    fun GetUserCredentials(pUserCreds: CPointer<*>?): Int = checkHresult(abiIWRdsProtocolConnection_7(ptr, pUserCreds))
    fun GetUserCredentials(pUserCreds: CValuesRef<*>?): Int = memScoped { GetUserCredentials(pUserCreds?.getPointer(this)) }
    fun GetLicenseConnection(ppLicenseConnection: CPointer<*>?): Int = checkHresult(abiIWRdsProtocolConnection_8(ptr, ppLicenseConnection))
    fun GetLicenseConnection(ppLicenseConnection: CValuesRef<*>?): Int = memScoped { GetLicenseConnection(ppLicenseConnection?.getPointer(this)) }
    fun AuthenticateClientToSession(SessionId: CPointer<*>?): Int = checkHresult(abiIWRdsProtocolConnection_9(ptr, SessionId))
    fun AuthenticateClientToSession(SessionId: CValuesRef<*>?): Int = memScoped { AuthenticateClientToSession(SessionId?.getPointer(this)) }
    fun NotifySessionId(SessionId: CPointer<*>?, SessionHandle: ULong): Int = checkHresult(abiIWRdsProtocolConnection_10(ptr, SessionId, SessionHandle))
    fun NotifySessionId(SessionId: CValuesRef<*>?, SessionHandle: ULong): Int = memScoped { NotifySessionId(SessionId?.getPointer(this), SessionHandle) }
    fun GetInputHandles(pKeyboardHandle: CPointer<*>?, pMouseHandle: CPointer<*>?, pBeepHandle: CPointer<*>?): Int = checkHresult(abiIWRdsProtocolConnection_11(ptr, pKeyboardHandle, pMouseHandle, pBeepHandle))
    fun GetInputHandles(pKeyboardHandle: CValuesRef<*>?, pMouseHandle: CValuesRef<*>?, pBeepHandle: CValuesRef<*>?): Int = memScoped { GetInputHandles(pKeyboardHandle?.getPointer(this), pMouseHandle?.getPointer(this), pBeepHandle?.getPointer(this)) }
    fun GetVideoHandle(pVideoHandle: CPointer<*>?): Int = checkHresult(abiIWRdsProtocolConnection_12(ptr, pVideoHandle))
    fun GetVideoHandle(pVideoHandle: CValuesRef<*>?): Int = memScoped { GetVideoHandle(pVideoHandle?.getPointer(this)) }
    fun ConnectNotify(SessionId: UInt): Int = checkHresult(abiIWRdsProtocolConnection_13(ptr, SessionId))
    fun IsUserAllowedToLogon(SessionId: UInt, UserToken: ULong, pDomainName: CPointer<*>?, pUserName: CPointer<*>?): Int = checkHresult(abiIWRdsProtocolConnection_14(ptr, SessionId, UserToken, pDomainName, pUserName))
    fun IsUserAllowedToLogon(SessionId: UInt, UserToken: ULong, pDomainName: CValuesRef<*>?, pUserName: CValuesRef<*>?): Int = memScoped { IsUserAllowedToLogon(SessionId, UserToken, pDomainName?.getPointer(this), pUserName?.getPointer(this)) }
    fun SessionArbitrationEnumeration(hUserToken: ULong, bSingleSessionPerUserEnabled: Int, pSessionIdArray: CPointer<*>?, pdwSessionIdentifierCount: CPointer<*>?): Int = checkHresult(abiIWRdsProtocolConnection_15(ptr, hUserToken, bSingleSessionPerUserEnabled, pSessionIdArray, pdwSessionIdentifierCount))
    fun SessionArbitrationEnumeration(hUserToken: ULong, bSingleSessionPerUserEnabled: Int, pSessionIdArray: CValuesRef<*>?, pdwSessionIdentifierCount: CValuesRef<*>?): Int = memScoped { SessionArbitrationEnumeration(hUserToken, bSingleSessionPerUserEnabled, pSessionIdArray?.getPointer(this), pdwSessionIdentifierCount?.getPointer(this)) }
    fun LogonNotify(hClientToken: ULong, wszUserName: CPointer<*>?, wszDomainName: CPointer<*>?, SessionId: CPointer<*>?, pWRdsConnectionSettings: CPointer<*>?): Int = checkHresult(abiIWRdsProtocolConnection_16(ptr, hClientToken, wszUserName, wszDomainName, SessionId, pWRdsConnectionSettings))
    fun LogonNotify(hClientToken: ULong, wszUserName: CValuesRef<*>?, wszDomainName: CValuesRef<*>?, SessionId: CValuesRef<*>?, pWRdsConnectionSettings: CValuesRef<*>?): Int = memScoped { LogonNotify(hClientToken, wszUserName?.getPointer(this), wszDomainName?.getPointer(this), SessionId?.getPointer(this), pWRdsConnectionSettings?.getPointer(this)) }
    fun PreDisconnect(DisconnectReason: UInt): Int = checkHresult(abiIWRdsProtocolConnection_17(ptr, DisconnectReason))
    fun DisconnectNotify(): Int = checkHresult(abiIWRdsProtocolConnection_18(ptr))
    fun Close(): Int = checkHresult(abiIWRdsProtocolConnection_19(ptr))
    fun GetProtocolStatus(pProtocolStatus: CPointer<*>?): Int = checkHresult(abiIWRdsProtocolConnection_20(ptr, pProtocolStatus))
    fun GetProtocolStatus(pProtocolStatus: CValuesRef<*>?): Int = memScoped { GetProtocolStatus(pProtocolStatus?.getPointer(this)) }
    fun GetLastInputTime(pLastInputTime: CPointer<*>?): Int = checkHresult(abiIWRdsProtocolConnection_21(ptr, pLastInputTime))
    fun GetLastInputTime(pLastInputTime: CValuesRef<*>?): Int = memScoped { GetLastInputTime(pLastInputTime?.getPointer(this)) }
    fun SetErrorInfo(ulError: UInt): Int = checkHresult(abiIWRdsProtocolConnection_22(ptr, ulError))
    fun CreateVirtualChannel(szEndpointName: CPointer<*>?, bStatic: Int, RequestedPriority: UInt, phChannel: CPointer<*>?): Int = checkHresult(abiIWRdsProtocolConnection_23(ptr, szEndpointName, bStatic, RequestedPriority, phChannel))
    fun CreateVirtualChannel(szEndpointName: CValuesRef<*>?, bStatic: Int, RequestedPriority: UInt, phChannel: CValuesRef<*>?): Int = memScoped { CreateVirtualChannel(szEndpointName?.getPointer(this), bStatic, RequestedPriority, phChannel?.getPointer(this)) }
    fun QueryProperty(QueryType: CValue<GUID>, ulNumEntriesIn: UInt, ulNumEntriesOut: UInt, pPropertyEntriesIn: CPointer<*>?, pPropertyEntriesOut: CPointer<*>?): Int = checkHresult(abiIWRdsProtocolConnection_24(ptr, QueryType, ulNumEntriesIn, ulNumEntriesOut, pPropertyEntriesIn, pPropertyEntriesOut))
    fun QueryProperty(QueryType: CValue<GUID>, ulNumEntriesIn: UInt, ulNumEntriesOut: UInt, pPropertyEntriesIn: CValuesRef<*>?, pPropertyEntriesOut: CValuesRef<*>?): Int = memScoped { QueryProperty(QueryType, ulNumEntriesIn, ulNumEntriesOut, pPropertyEntriesIn?.getPointer(this), pPropertyEntriesOut?.getPointer(this)) }
    fun GetShadowConnection(ppShadowConnection: CPointer<*>?): Int = checkHresult(abiIWRdsProtocolConnection_25(ptr, ppShadowConnection))
    fun GetShadowConnection(ppShadowConnection: CValuesRef<*>?): Int = memScoped { GetShadowConnection(ppShadowConnection?.getPointer(this)) }
    fun NotifyCommandProcessCreated(SessionId: UInt): Int = checkHresult(abiIWRdsProtocolConnection_26(ptr, SessionId))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x324ed94fu, 0xfdafu, 0x4ff6u, 0x81a842abe755830buL)
    }
}

interface IWRdsProtocolConnectionImpl {
    fun GetLogonErrorRedirector(ppLogonErrorRedir: COpaquePointer?): Int
    fun AcceptConnection(): Int
    fun GetClientData(pClientData: COpaquePointer?): Int
    fun GetClientMonitorData(pNumMonitors: COpaquePointer?, pPrimaryMonitor: COpaquePointer?): Int
    fun GetUserCredentials(pUserCreds: COpaquePointer?): Int
    fun GetLicenseConnection(ppLicenseConnection: COpaquePointer?): Int
    fun AuthenticateClientToSession(SessionId: COpaquePointer?): Int
    fun NotifySessionId(SessionId: COpaquePointer?, SessionHandle: ULong): Int
    fun GetInputHandles(pKeyboardHandle: COpaquePointer?, pMouseHandle: COpaquePointer?, pBeepHandle: COpaquePointer?): Int
    fun GetVideoHandle(pVideoHandle: COpaquePointer?): Int
    fun ConnectNotify(SessionId: UInt): Int
    fun IsUserAllowedToLogon(SessionId: UInt, UserToken: ULong, pDomainName: COpaquePointer?, pUserName: COpaquePointer?): Int
    fun SessionArbitrationEnumeration(hUserToken: ULong, bSingleSessionPerUserEnabled: Int, pSessionIdArray: COpaquePointer?, pdwSessionIdentifierCount: COpaquePointer?): Int
    fun LogonNotify(hClientToken: ULong, wszUserName: COpaquePointer?, wszDomainName: COpaquePointer?, SessionId: COpaquePointer?, pWRdsConnectionSettings: COpaquePointer?): Int
    fun PreDisconnect(DisconnectReason: UInt): Int
    fun DisconnectNotify(): Int
    fun Close(): Int
    fun GetProtocolStatus(pProtocolStatus: COpaquePointer?): Int
    fun GetLastInputTime(pLastInputTime: COpaquePointer?): Int
    fun SetErrorInfo(ulError: UInt): Int
    fun CreateVirtualChannel(szEndpointName: COpaquePointer?, bStatic: Int, RequestedPriority: UInt, phChannel: COpaquePointer?): Int
    fun GetShadowConnection(ppShadowConnection: COpaquePointer?): Int
    fun NotifyCommandProcessCreated(SessionId: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x324ed94fu, 0xfdafu, 0x4ff6u, 0x81a842abe755830buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x324ed94fu, 0xfdafu, 0x4ff6u, 0x81a842abe755830buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnectionImpl).GetLogonErrorRedirector(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnectionImpl).AcceptConnection() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnectionImpl).GetClientData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnectionImpl).GetClientMonitorData(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnectionImpl).GetUserCredentials(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnectionImpl).GetLicenseConnection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnectionImpl).AuthenticateClientToSession(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong -> implemented(self) { (it as IWRdsProtocolConnectionImpl).NotifySessionId(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnectionImpl).GetInputHandles(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnectionImpl).GetVideoHandle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWRdsProtocolConnectionImpl).ConnectNotify(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnectionImpl).IsUserAllowedToLogon(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnectionImpl).SessionArbitrationEnumeration(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnectionImpl).LogonNotify(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWRdsProtocolConnectionImpl).PreDisconnect(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnectionImpl).DisconnectNotify() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnectionImpl).Close() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnectionImpl).GetProtocolStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnectionImpl).GetLastInputTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWRdsProtocolConnectionImpl).SetErrorInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnectionImpl).CreateVirtualChannel(a0, a1, a2, a3) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnectionImpl).GetShadowConnection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWRdsProtocolConnectionImpl).NotifyCommandProcessCreated(a0) } },
            ))
        }
    }
}

private fun abiIWRdsProtocolConnection2_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWRdsProtocolConnection2(ptr: COpaquePointer) : IWRdsProtocolConnection(ptr) {
    fun GetSerializedUserCredential(userCredential: CPointer<*>?): Int = checkHresult(abiIWRdsProtocolConnection2_27(ptr, userCredential))
    fun GetSerializedUserCredential(userCredential: CValuesRef<*>?): Int = memScoped { GetSerializedUserCredential(userCredential?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc2bd9b66u, 0x4a76u, 0x4701u, 0xb6a3bfafc1482169uL)
    }
}

interface IWRdsProtocolConnection2Impl : IWRdsProtocolConnectionImpl {
    fun GetSerializedUserCredential(userCredential: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc2bd9b66u, 0x4a76u, 0x4701u, 0xb6a3bfafc1482169uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc2bd9b66u, 0x4a76u, 0x4701u, 0xb6a3bfafc1482169uL), guidOf(0x324ed94fu, 0xfdafu, 0x4ff6u, 0x81a842abe755830buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnection2Impl).GetLogonErrorRedirector(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnection2Impl).AcceptConnection() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnection2Impl).GetClientData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnection2Impl).GetClientMonitorData(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnection2Impl).GetUserCredentials(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnection2Impl).GetLicenseConnection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnection2Impl).AuthenticateClientToSession(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong -> implemented(self) { (it as IWRdsProtocolConnection2Impl).NotifySessionId(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnection2Impl).GetInputHandles(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnection2Impl).GetVideoHandle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWRdsProtocolConnection2Impl).ConnectNotify(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnection2Impl).IsUserAllowedToLogon(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnection2Impl).SessionArbitrationEnumeration(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnection2Impl).LogonNotify(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWRdsProtocolConnection2Impl).PreDisconnect(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnection2Impl).DisconnectNotify() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnection2Impl).Close() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnection2Impl).GetProtocolStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnection2Impl).GetLastInputTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWRdsProtocolConnection2Impl).SetErrorInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnection2Impl).CreateVirtualChannel(a0, a1, a2, a3) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnection2Impl).GetShadowConnection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWRdsProtocolConnection2Impl).NotifyCommandProcessCreated(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnection2Impl).GetSerializedUserCredential(a0) } },
            ))
        }
    }
}

private fun abiIWRdsProtocolConnection3_Experimental_28(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IWRdsProtocolConnection3_Experimental(ptr: COpaquePointer) : IWRdsProtocolConnection2(ptr) {
    fun GetSerializedUserCredentialInteractively(scenarioId: CPointer<*>?, usernameHint: CPointer<*>?, userCredential: CPointer<*>?): Int = checkHresult(abiIWRdsProtocolConnection3_Experimental_28(ptr, scenarioId, usernameHint, userCredential))
    fun GetSerializedUserCredentialInteractively(scenarioId: CValuesRef<*>?, usernameHint: CValuesRef<*>?, userCredential: CValuesRef<*>?): Int = memScoped { GetSerializedUserCredentialInteractively(scenarioId?.getPointer(this), usernameHint?.getPointer(this), userCredential?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3aa87da3u, 0xf60bu, 0x4280u, 0xb385f1cc22ad5d9fuL)
    }
}

interface IWRdsProtocolConnection3_ExperimentalImpl : IWRdsProtocolConnection2Impl {
    fun GetSerializedUserCredentialInteractively(scenarioId: COpaquePointer?, usernameHint: COpaquePointer?, userCredential: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3aa87da3u, 0xf60bu, 0x4280u, 0xb385f1cc22ad5d9fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3aa87da3u, 0xf60bu, 0x4280u, 0xb385f1cc22ad5d9fuL), guidOf(0xc2bd9b66u, 0x4a76u, 0x4701u, 0xb6a3bfafc1482169uL), guidOf(0x324ed94fu, 0xfdafu, 0x4ff6u, 0x81a842abe755830buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnection3_ExperimentalImpl).GetLogonErrorRedirector(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnection3_ExperimentalImpl).AcceptConnection() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnection3_ExperimentalImpl).GetClientData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnection3_ExperimentalImpl).GetClientMonitorData(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnection3_ExperimentalImpl).GetUserCredentials(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnection3_ExperimentalImpl).GetLicenseConnection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnection3_ExperimentalImpl).AuthenticateClientToSession(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong -> implemented(self) { (it as IWRdsProtocolConnection3_ExperimentalImpl).NotifySessionId(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnection3_ExperimentalImpl).GetInputHandles(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnection3_ExperimentalImpl).GetVideoHandle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWRdsProtocolConnection3_ExperimentalImpl).ConnectNotify(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnection3_ExperimentalImpl).IsUserAllowedToLogon(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnection3_ExperimentalImpl).SessionArbitrationEnumeration(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnection3_ExperimentalImpl).LogonNotify(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWRdsProtocolConnection3_ExperimentalImpl).PreDisconnect(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnection3_ExperimentalImpl).DisconnectNotify() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnection3_ExperimentalImpl).Close() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnection3_ExperimentalImpl).GetProtocolStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnection3_ExperimentalImpl).GetLastInputTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWRdsProtocolConnection3_ExperimentalImpl).SetErrorInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnection3_ExperimentalImpl).CreateVirtualChannel(a0, a1, a2, a3) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnection3_ExperimentalImpl).GetShadowConnection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWRdsProtocolConnection3_ExperimentalImpl).NotifyCommandProcessCreated(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnection3_ExperimentalImpl).GetSerializedUserCredential(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnection3_ExperimentalImpl).GetSerializedUserCredentialInteractively(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWRdsProtocolConnectionCallback_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWRdsProtocolConnectionCallback_4(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIWRdsProtocolConnectionCallback_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWRdsProtocolConnectionCallback_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWRdsProtocolConnectionCallback_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWRdsProtocolConnectionCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnReady(): Int = checkHresult(abiIWRdsProtocolConnectionCallback_3(ptr))
    fun BrokenConnection(Reason: UInt, Source: UInt): Int = checkHresult(abiIWRdsProtocolConnectionCallback_4(ptr, Reason, Source))
    fun StopScreenUpdates(): Int = checkHresult(abiIWRdsProtocolConnectionCallback_5(ptr))
    fun RedrawWindow(rect: CPointer<*>?): Int = checkHresult(abiIWRdsProtocolConnectionCallback_6(ptr, rect))
    fun RedrawWindow(rect: CValuesRef<*>?): Int = memScoped { RedrawWindow(rect?.getPointer(this)) }
    fun GetConnectionId(pConnectionId: CPointer<*>?): Int = checkHresult(abiIWRdsProtocolConnectionCallback_7(ptr, pConnectionId))
    fun GetConnectionId(pConnectionId: CValuesRef<*>?): Int = memScoped { GetConnectionId(pConnectionId?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf1d70332u, 0xd070u, 0x4ef1u, 0xa08878313536c2d6uL)
    }
}

interface IWRdsProtocolConnectionCallbackImpl {
    fun OnReady(): Int
    fun BrokenConnection(Reason: UInt, Source: UInt): Int
    fun StopScreenUpdates(): Int
    fun RedrawWindow(rect: COpaquePointer?): Int
    fun GetConnectionId(pConnectionId: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf1d70332u, 0xd070u, 0x4ef1u, 0xa08878313536c2d6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf1d70332u, 0xd070u, 0x4ef1u, 0xa08878313536c2d6uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnectionCallbackImpl).OnReady() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IWRdsProtocolConnectionCallbackImpl).BrokenConnection(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnectionCallbackImpl).StopScreenUpdates() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnectionCallbackImpl).RedrawWindow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolConnectionCallbackImpl).GetConnectionId(a0) } },
            ))
        }
    }
}

private fun abiIWRdsProtocolConnectionSettings_3(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1)) }

private fun abiIWRdsProtocolConnectionSettings_4(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?): Int = memScoped { method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1)) }

open class IWRdsProtocolConnectionSettings(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetConnectionSetting(PropertyID: CValue<GUID>, pPropertyEntriesIn: CPointer<*>?): Int = checkHresult(abiIWRdsProtocolConnectionSettings_3(ptr, PropertyID, pPropertyEntriesIn))
    fun SetConnectionSetting(PropertyID: CValue<GUID>, pPropertyEntriesIn: CValuesRef<*>?): Int = memScoped { SetConnectionSetting(PropertyID, pPropertyEntriesIn?.getPointer(this)) }
    fun GetConnectionSetting(PropertyID: CValue<GUID>, pPropertyEntriesOut: CPointer<*>?): Int = checkHresult(abiIWRdsProtocolConnectionSettings_4(ptr, PropertyID, pPropertyEntriesOut))
    fun GetConnectionSetting(PropertyID: CValue<GUID>, pPropertyEntriesOut: CValuesRef<*>?): Int = memScoped { GetConnectionSetting(PropertyID, pPropertyEntriesOut?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x83fcf5d3u, 0xf6f4u, 0xea94u, 0x9cd232f280e1e510uL)
    }
}

interface IWRdsProtocolConnectionSettingsImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x83fcf5d3u, 0xf6f4u, 0xea94u, 0x9cd232f280e1e510uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x83fcf5d3u, 0xf6f4u, 0xea94u, 0x9cd232f280e1e510uL)), listOf(
                null,
                null,
            ))
        }
    }
}

private fun abiIWRdsProtocolLicenseConnection_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWRdsProtocolLicenseConnection_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIWRdsProtocolLicenseConnection_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIWRdsProtocolLicenseConnection_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IWRdsProtocolLicenseConnection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun RequestLicensingCapabilities(ppLicenseCapabilities: CPointer<*>?, pcbLicenseCapabilities: CPointer<*>?): Int = checkHresult(abiIWRdsProtocolLicenseConnection_3(ptr, ppLicenseCapabilities, pcbLicenseCapabilities))
    fun RequestLicensingCapabilities(ppLicenseCapabilities: CValuesRef<*>?, pcbLicenseCapabilities: CValuesRef<*>?): Int = memScoped { RequestLicensingCapabilities(ppLicenseCapabilities?.getPointer(this), pcbLicenseCapabilities?.getPointer(this)) }
    fun SendClientLicense(pClientLicense: CPointer<*>?, cbClientLicense: UInt): Int = checkHresult(abiIWRdsProtocolLicenseConnection_4(ptr, pClientLicense, cbClientLicense))
    fun SendClientLicense(pClientLicense: CValuesRef<*>?, cbClientLicense: UInt): Int = memScoped { SendClientLicense(pClientLicense?.getPointer(this), cbClientLicense) }
    fun RequestClientLicense(Reserve1: CPointer<*>?, Reserve2: UInt, ppClientLicense: CPointer<*>?, pcbClientLicense: CPointer<*>?): Int = checkHresult(abiIWRdsProtocolLicenseConnection_5(ptr, Reserve1, Reserve2, ppClientLicense, pcbClientLicense))
    fun RequestClientLicense(Reserve1: CValuesRef<*>?, Reserve2: UInt, ppClientLicense: CValuesRef<*>?, pcbClientLicense: CValuesRef<*>?): Int = memScoped { RequestClientLicense(Reserve1?.getPointer(this), Reserve2, ppClientLicense?.getPointer(this), pcbClientLicense?.getPointer(this)) }
    fun ProtocolComplete(ulComplete: UInt): Int = checkHresult(abiIWRdsProtocolLicenseConnection_6(ptr, ulComplete))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1d6a145fu, 0xd095u, 0x4424u, 0x957a407fae822d84uL)
    }
}

interface IWRdsProtocolLicenseConnectionImpl {
    fun RequestLicensingCapabilities(ppLicenseCapabilities: COpaquePointer?, pcbLicenseCapabilities: COpaquePointer?): Int
    fun SendClientLicense(pClientLicense: COpaquePointer?, cbClientLicense: UInt): Int
    fun RequestClientLicense(Reserve1: COpaquePointer?, Reserve2: UInt, ppClientLicense: COpaquePointer?, pcbClientLicense: COpaquePointer?): Int
    fun ProtocolComplete(ulComplete: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1d6a145fu, 0xd095u, 0x4424u, 0x957a407fae822d84uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1d6a145fu, 0xd095u, 0x4424u, 0x957a407fae822d84uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolLicenseConnectionImpl).RequestLicensingCapabilities(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IWRdsProtocolLicenseConnectionImpl).SendClientLicense(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolLicenseConnectionImpl).RequestClientLicense(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWRdsProtocolLicenseConnectionImpl).ProtocolComplete(a0) } },
            ))
        }
    }
}

private fun abiIWRdsProtocolListener_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWRdsProtocolListener_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWRdsProtocolListener_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWRdsProtocolListener(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSettings(WRdsListenerSettingLevel: Int, pWRdsListenerSettings: CPointer<*>?): Int = checkHresult(abiIWRdsProtocolListener_3(ptr, WRdsListenerSettingLevel, pWRdsListenerSettings))
    fun GetSettings(WRdsListenerSettingLevel: Int, pWRdsListenerSettings: CValuesRef<*>?): Int = memScoped { GetSettings(WRdsListenerSettingLevel, pWRdsListenerSettings?.getPointer(this)) }
    fun StartListen(pCallback: CPointer<*>?): Int = checkHresult(abiIWRdsProtocolListener_4(ptr, pCallback))
    fun StartListen(pCallback: CValuesRef<*>?): Int = memScoped { StartListen(pCallback?.getPointer(this)) }
    fun StopListen(): Int = checkHresult(abiIWRdsProtocolListener_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfcbc131bu, 0xc686u, 0x451du, 0xa773e279e230f540uL)
    }
}

interface IWRdsProtocolListenerImpl {
    fun GetSettings(WRdsListenerSettingLevel: Int, pWRdsListenerSettings: COpaquePointer?): Int
    fun StartListen(pCallback: COpaquePointer?): Int
    fun StopListen(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfcbc131bu, 0xc686u, 0x451du, 0xa773e279e230f540uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfcbc131bu, 0xc686u, 0x451du, 0xa773e279e230f540uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolListenerImpl).GetSettings(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolListenerImpl).StartListen(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolListenerImpl).StopListen() } },
            ))
        }
    }
}

private fun abiIWRdsProtocolListenerCallback_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IWRdsProtocolListenerCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnConnected(pConnection: CPointer<*>?, pWRdsConnectionSettings: CPointer<*>?, pCallback: CPointer<*>?): Int = checkHresult(abiIWRdsProtocolListenerCallback_3(ptr, pConnection, pWRdsConnectionSettings, pCallback))
    fun OnConnected(pConnection: CValuesRef<*>?, pWRdsConnectionSettings: CValuesRef<*>?, pCallback: CValuesRef<*>?): Int = memScoped { OnConnected(pConnection?.getPointer(this), pWRdsConnectionSettings?.getPointer(this), pCallback?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3ab27e5bu, 0x4449u, 0x4dc1u, 0xb74a91621d4fe984uL)
    }
}

interface IWRdsProtocolListenerCallbackImpl {
    fun OnConnected(pConnection: COpaquePointer?, pWRdsConnectionSettings: COpaquePointer?, pCallback: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3ab27e5bu, 0x4449u, 0x4dc1u, 0xb74a91621d4fe984uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3ab27e5bu, 0x4449u, 0x4dc1u, 0xb74a91621d4fe984uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolListenerCallbackImpl).OnConnected(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWRdsProtocolLogonErrorRedirector_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWRdsProtocolLogonErrorRedirector_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWRdsProtocolLogonErrorRedirector_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIWRdsProtocolLogonErrorRedirector_6(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long, Long, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3), a4.toInt(), address(a5))

open class IWRdsProtocolLogonErrorRedirector(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnBeginPainting(): Int = checkHresult(abiIWRdsProtocolLogonErrorRedirector_3(ptr))
    fun RedirectStatus(pszMessage: CPointer<*>?, pResponse: CPointer<*>?): Int = checkHresult(abiIWRdsProtocolLogonErrorRedirector_4(ptr, pszMessage, pResponse))
    fun RedirectStatus(pszMessage: CValuesRef<*>?, pResponse: CValuesRef<*>?): Int = memScoped { RedirectStatus(pszMessage?.getPointer(this), pResponse?.getPointer(this)) }
    fun RedirectMessage(pszCaption: CPointer<*>?, pszMessage: CPointer<*>?, uType: UInt, pResponse: CPointer<*>?): Int = checkHresult(abiIWRdsProtocolLogonErrorRedirector_5(ptr, pszCaption, pszMessage, uType, pResponse))
    fun RedirectMessage(pszCaption: CValuesRef<*>?, pszMessage: CValuesRef<*>?, uType: UInt, pResponse: CValuesRef<*>?): Int = memScoped { RedirectMessage(pszCaption?.getPointer(this), pszMessage?.getPointer(this), uType, pResponse?.getPointer(this)) }
    fun RedirectLogonError(ntsStatus: Int, ntsSubstatus: Int, pszCaption: CPointer<*>?, pszMessage: CPointer<*>?, uType: UInt, pResponse: CPointer<*>?): Int = checkHresult(abiIWRdsProtocolLogonErrorRedirector_6(ptr, ntsStatus, ntsSubstatus, pszCaption, pszMessage, uType, pResponse))
    fun RedirectLogonError(ntsStatus: Int, ntsSubstatus: Int, pszCaption: CValuesRef<*>?, pszMessage: CValuesRef<*>?, uType: UInt, pResponse: CValuesRef<*>?): Int = memScoped { RedirectLogonError(ntsStatus, ntsSubstatus, pszCaption?.getPointer(this), pszMessage?.getPointer(this), uType, pResponse?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x519fe83bu, 0x142au, 0x4120u, 0xa3d5a405d315281auL)
    }
}

interface IWRdsProtocolLogonErrorRedirectorImpl {
    fun OnBeginPainting(): Int
    fun RedirectStatus(pszMessage: COpaquePointer?, pResponse: COpaquePointer?): Int
    fun RedirectMessage(pszCaption: COpaquePointer?, pszMessage: COpaquePointer?, uType: UInt, pResponse: COpaquePointer?): Int
    fun RedirectLogonError(ntsStatus: Int, ntsSubstatus: Int, pszCaption: COpaquePointer?, pszMessage: COpaquePointer?, uType: UInt, pResponse: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x519fe83bu, 0x142au, 0x4120u, 0xa3d5a405d315281auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x519fe83bu, 0x142au, 0x4120u, 0xa3d5a405d315281auL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolLogonErrorRedirectorImpl).OnBeginPainting() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolLogonErrorRedirectorImpl).RedirectStatus(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolLogonErrorRedirectorImpl).RedirectMessage(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolLogonErrorRedirectorImpl).RedirectLogonError(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiIWRdsProtocolManager_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWRdsProtocolManager_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWRdsProtocolManager_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWRdsProtocolManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWRdsProtocolManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWRdsProtocolManager_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIWRdsProtocolManager_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWRdsProtocolManager_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWRdsProtocolManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(pIWRdsSettings: CPointer<*>?, pWRdsSettings: CPointer<*>?): Int = checkHresult(abiIWRdsProtocolManager_3(ptr, pIWRdsSettings, pWRdsSettings))
    fun Initialize(pIWRdsSettings: CValuesRef<*>?, pWRdsSettings: CValuesRef<*>?): Int = memScoped { Initialize(pIWRdsSettings?.getPointer(this), pWRdsSettings?.getPointer(this)) }
    fun CreateListener(wszListenerName: CPointer<*>?, pProtocolListener: CPointer<*>?): Int = checkHresult(abiIWRdsProtocolManager_4(ptr, wszListenerName, pProtocolListener))
    fun CreateListener(wszListenerName: CValuesRef<*>?, pProtocolListener: CValuesRef<*>?): Int = memScoped { CreateListener(wszListenerName?.getPointer(this), pProtocolListener?.getPointer(this)) }
    fun NotifyServiceStateChange(pTSServiceStateChange: CPointer<*>?): Int = checkHresult(abiIWRdsProtocolManager_5(ptr, pTSServiceStateChange))
    fun NotifyServiceStateChange(pTSServiceStateChange: CValuesRef<*>?): Int = memScoped { NotifyServiceStateChange(pTSServiceStateChange?.getPointer(this)) }
    fun NotifySessionOfServiceStart(SessionId: CPointer<*>?): Int = checkHresult(abiIWRdsProtocolManager_6(ptr, SessionId))
    fun NotifySessionOfServiceStart(SessionId: CValuesRef<*>?): Int = memScoped { NotifySessionOfServiceStart(SessionId?.getPointer(this)) }
    fun NotifySessionOfServiceStop(SessionId: CPointer<*>?): Int = checkHresult(abiIWRdsProtocolManager_7(ptr, SessionId))
    fun NotifySessionOfServiceStop(SessionId: CValuesRef<*>?): Int = memScoped { NotifySessionOfServiceStop(SessionId?.getPointer(this)) }
    fun NotifySessionStateChange(SessionId: CPointer<*>?, EventId: UInt): Int = checkHresult(abiIWRdsProtocolManager_8(ptr, SessionId, EventId))
    fun NotifySessionStateChange(SessionId: CValuesRef<*>?, EventId: UInt): Int = memScoped { NotifySessionStateChange(SessionId?.getPointer(this), EventId) }
    fun NotifySettingsChange(pWRdsSettings: CPointer<*>?): Int = checkHresult(abiIWRdsProtocolManager_9(ptr, pWRdsSettings))
    fun NotifySettingsChange(pWRdsSettings: CValuesRef<*>?): Int = memScoped { NotifySettingsChange(pWRdsSettings?.getPointer(this)) }
    fun Uninitialize(): Int = checkHresult(abiIWRdsProtocolManager_10(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdc796967u, 0x3abbu, 0x40cdu, 0xa446105276b58950uL)
    }
}

interface IWRdsProtocolManagerImpl {
    fun Initialize(pIWRdsSettings: COpaquePointer?, pWRdsSettings: COpaquePointer?): Int
    fun CreateListener(wszListenerName: COpaquePointer?, pProtocolListener: COpaquePointer?): Int
    fun NotifyServiceStateChange(pTSServiceStateChange: COpaquePointer?): Int
    fun NotifySessionOfServiceStart(SessionId: COpaquePointer?): Int
    fun NotifySessionOfServiceStop(SessionId: COpaquePointer?): Int
    fun NotifySessionStateChange(SessionId: COpaquePointer?, EventId: UInt): Int
    fun NotifySettingsChange(pWRdsSettings: COpaquePointer?): Int
    fun Uninitialize(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdc796967u, 0x3abbu, 0x40cdu, 0xa446105276b58950uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdc796967u, 0x3abbu, 0x40cdu, 0xa446105276b58950uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolManagerImpl).Initialize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolManagerImpl).CreateListener(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolManagerImpl).NotifyServiceStateChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolManagerImpl).NotifySessionOfServiceStart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolManagerImpl).NotifySessionOfServiceStop(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IWRdsProtocolManagerImpl).NotifySessionStateChange(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolManagerImpl).NotifySettingsChange(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolManagerImpl).Uninitialize() } },
            ))
        }
    }
}

private fun abiIWRdsProtocolSettings_3(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIWRdsProtocolSettings_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

open class IWRdsProtocolSettings(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSettings(WRdsSettingType: Int, WRdsSettingLevel: Int, pWRdsSettings: CPointer<*>?): Int = checkHresult(abiIWRdsProtocolSettings_3(ptr, WRdsSettingType, WRdsSettingLevel, pWRdsSettings))
    fun GetSettings(WRdsSettingType: Int, WRdsSettingLevel: Int, pWRdsSettings: CValuesRef<*>?): Int = memScoped { GetSettings(WRdsSettingType, WRdsSettingLevel, pWRdsSettings?.getPointer(this)) }
    fun MergeSettings(pWRdsSettings: CPointer<*>?, WRdsConnectionSettingLevel: Int, pWRdsConnectionSettings: CPointer<*>?): Int = checkHresult(abiIWRdsProtocolSettings_4(ptr, pWRdsSettings, WRdsConnectionSettingLevel, pWRdsConnectionSettings))
    fun MergeSettings(pWRdsSettings: CValuesRef<*>?, WRdsConnectionSettingLevel: Int, pWRdsConnectionSettings: CValuesRef<*>?): Int = memScoped { MergeSettings(pWRdsSettings?.getPointer(this), WRdsConnectionSettingLevel, pWRdsConnectionSettings?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x654a5a6au, 0x2550u, 0x47ebu, 0xb6f7ebd637475265uL)
    }
}

interface IWRdsProtocolSettingsImpl {
    fun GetSettings(WRdsSettingType: Int, WRdsSettingLevel: Int, pWRdsSettings: COpaquePointer?): Int
    fun MergeSettings(pWRdsSettings: COpaquePointer?, WRdsConnectionSettingLevel: Int, pWRdsConnectionSettings: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x654a5a6au, 0x2550u, 0x47ebu, 0xb6f7ebd637475265uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x654a5a6au, 0x2550u, 0x47ebu, 0xb6f7ebd637475265uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolSettingsImpl).GetSettings(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolSettingsImpl).MergeSettings(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWRdsProtocolShadowCallback_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWRdsProtocolShadowCallback_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?, a7: UInt, a8: CPointer<*>?, a9: UInt, a10: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4), a5.toInt(), address(a6), a7.toInt(), address(a8), a9.toInt(), address(a10))

open class IWRdsProtocolShadowCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun StopShadow(): Int = checkHresult(abiIWRdsProtocolShadowCallback_3(ptr))
    fun InvokeTargetShadow(pTargetServerName: CPointer<*>?, TargetSessionId: UInt, pParam1: CPointer<*>?, Param1Size: UInt, pParam2: CPointer<*>?, Param2Size: UInt, pParam3: CPointer<*>?, Param3Size: UInt, pParam4: CPointer<*>?, Param4Size: UInt, pClientName: CPointer<*>?): Int = checkHresult(abiIWRdsProtocolShadowCallback_4(ptr, pTargetServerName, TargetSessionId, pParam1, Param1Size, pParam2, Param2Size, pParam3, Param3Size, pParam4, Param4Size, pClientName))
    fun InvokeTargetShadow(pTargetServerName: CValuesRef<*>?, TargetSessionId: UInt, pParam1: CValuesRef<*>?, Param1Size: UInt, pParam2: CValuesRef<*>?, Param2Size: UInt, pParam3: CValuesRef<*>?, Param3Size: UInt, pParam4: CValuesRef<*>?, Param4Size: UInt, pClientName: CValuesRef<*>?): Int = memScoped { InvokeTargetShadow(pTargetServerName?.getPointer(this), TargetSessionId, pParam1?.getPointer(this), Param1Size, pParam2?.getPointer(this), Param2Size, pParam3?.getPointer(this), Param3Size, pParam4?.getPointer(this), Param4Size, pClientName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe0667ce0u, 0x372u, 0x40d6u, 0xadb2a0f3322674d6uL)
    }
}

interface IWRdsProtocolShadowCallbackImpl {
    fun StopShadow(): Int
    fun InvokeTargetShadow(pTargetServerName: COpaquePointer?, TargetSessionId: UInt, pParam1: COpaquePointer?, Param1Size: UInt, pParam2: COpaquePointer?, Param2Size: UInt, pParam3: COpaquePointer?, Param3Size: UInt, pParam4: COpaquePointer?, Param4Size: UInt, pClientName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe0667ce0u, 0x372u, 0x40d6u, 0xadb2a0f3322674d6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe0667ce0u, 0x372u, 0x40d6u, 0xadb2a0f3322674d6uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolShadowCallbackImpl).StopShadow() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: UInt, a8: COpaquePointer?, a9: UInt, a10: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolShadowCallbackImpl).InvokeTargetShadow(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10) } },
            ))
        }
    }
}

private fun abiIWRdsProtocolShadowConnection_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UByte, a3: UShort, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), a3.toInt(), address(a4))

private fun abiIWRdsProtocolShadowConnection_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWRdsProtocolShadowConnection_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?, a7: UInt, a8: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4), a5.toInt(), address(a6), a7.toInt(), address(a8))

open class IWRdsProtocolShadowConnection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Start(pTargetServerName: CPointer<*>?, TargetSessionId: UInt, HotKeyVk: UByte, HotkeyModifiers: UShort, pShadowCallback: CPointer<*>?): Int = checkHresult(abiIWRdsProtocolShadowConnection_3(ptr, pTargetServerName, TargetSessionId, HotKeyVk, HotkeyModifiers, pShadowCallback))
    fun Start(pTargetServerName: CValuesRef<*>?, TargetSessionId: UInt, HotKeyVk: UByte, HotkeyModifiers: UShort, pShadowCallback: CValuesRef<*>?): Int = memScoped { Start(pTargetServerName?.getPointer(this), TargetSessionId, HotKeyVk, HotkeyModifiers, pShadowCallback?.getPointer(this)) }
    fun Stop(): Int = checkHresult(abiIWRdsProtocolShadowConnection_4(ptr))
    fun DoTarget(pParam1: CPointer<*>?, Param1Size: UInt, pParam2: CPointer<*>?, Param2Size: UInt, pParam3: CPointer<*>?, Param3Size: UInt, pParam4: CPointer<*>?, Param4Size: UInt, pClientName: CPointer<*>?): Int = checkHresult(abiIWRdsProtocolShadowConnection_5(ptr, pParam1, Param1Size, pParam2, Param2Size, pParam3, Param3Size, pParam4, Param4Size, pClientName))
    fun DoTarget(pParam1: CValuesRef<*>?, Param1Size: UInt, pParam2: CValuesRef<*>?, Param2Size: UInt, pParam3: CValuesRef<*>?, Param3Size: UInt, pParam4: CValuesRef<*>?, Param4Size: UInt, pClientName: CValuesRef<*>?): Int = memScoped { DoTarget(pParam1?.getPointer(this), Param1Size, pParam2?.getPointer(this), Param2Size, pParam3?.getPointer(this), Param3Size, pParam4?.getPointer(this), Param4Size, pClientName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9ae85ce6u, 0xcadeu, 0x4548u, 0x8feb99016597f60auL)
    }
}

interface IWRdsProtocolShadowConnectionImpl {
    fun Start(pTargetServerName: COpaquePointer?, TargetSessionId: UInt, HotKeyVk: UByte, HotkeyModifiers: UShort, pShadowCallback: COpaquePointer?): Int
    fun Stop(): Int
    fun DoTarget(pParam1: COpaquePointer?, Param1Size: UInt, pParam2: COpaquePointer?, Param2Size: UInt, pParam3: COpaquePointer?, Param3Size: UInt, pParam4: COpaquePointer?, Param4Size: UInt, pClientName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9ae85ce6u, 0xcadeu, 0x4548u, 0x8feb99016597f60auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9ae85ce6u, 0xcadeu, 0x4548u, 0x8feb99016597f60auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UByte, a3: UShort, a4: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolShadowConnectionImpl).Start(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolShadowConnectionImpl).Stop() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: UInt, a8: COpaquePointer? -> implemented(self) { (it as IWRdsProtocolShadowConnectionImpl).DoTarget(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
            ))
        }
    }
}

private fun abiIWRdsWddmIddProps_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIWRdsWddmIddProps_4(self: COpaquePointer?, a0: UInt, a1: ULong): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toLong())

private fun abiIWRdsWddmIddProps_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWRdsWddmIddProps_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IWRdsWddmIddProps(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetHardwareId(pDisplayDriverHardwareId: CPointer<*>?, Count: UInt): Int = checkHresult(abiIWRdsWddmIddProps_3(ptr, pDisplayDriverHardwareId, Count))
    fun GetHardwareId(pDisplayDriverHardwareId: CValuesRef<*>?, Count: UInt): Int = memScoped { GetHardwareId(pDisplayDriverHardwareId?.getPointer(this), Count) }
    fun OnDriverLoad(SessionId: UInt, DriverHandle: ULong): Int = checkHresult(abiIWRdsWddmIddProps_4(ptr, SessionId, DriverHandle))
    fun OnDriverUnload(SessionId: UInt): Int = checkHresult(abiIWRdsWddmIddProps_5(ptr, SessionId))
    fun EnableWddmIdd(Enabled: Int): Int = checkHresult(abiIWRdsWddmIddProps_6(ptr, Enabled))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1382df4du, 0xa289u, 0x43d1u, 0xa184144726f9af90uL)
    }
}

interface IWRdsWddmIddPropsImpl {
    fun GetHardwareId(pDisplayDriverHardwareId: COpaquePointer?, Count: UInt): Int
    fun OnDriverLoad(SessionId: UInt, DriverHandle: ULong): Int
    fun OnDriverUnload(SessionId: UInt): Int
    fun EnableWddmIdd(Enabled: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1382df4du, 0xa289u, 0x43d1u, 0xa184144726f9af90uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1382df4du, 0xa289u, 0x43d1u, 0xa184144726f9af90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IWRdsWddmIddPropsImpl).GetHardwareId(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong -> implemented(self) { (it as IWRdsWddmIddPropsImpl).OnDriverLoad(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWRdsWddmIddPropsImpl).OnDriverUnload(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWRdsWddmIddPropsImpl).EnableWddmIdd(a0) } },
            ))
        }
    }
}

private fun abiIWRdsWddmIddProps1_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIWRdsWddmIddProps1_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWRdsWddmIddProps1_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IWRdsWddmIddProps1(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetHardwareId(pDisplayDriverHardwareId: CPointer<*>?, Count: UInt): Int = checkHresult(abiIWRdsWddmIddProps1_3(ptr, pDisplayDriverHardwareId, Count))
    fun GetHardwareId(pDisplayDriverHardwareId: CValuesRef<*>?, Count: UInt): Int = memScoped { GetHardwareId(pDisplayDriverHardwareId?.getPointer(this), Count) }
    fun OnDriverLoad(SessionId: UInt, DeviceInstance: CPointer<*>?): Int = checkHresult(abiIWRdsWddmIddProps1_4(ptr, SessionId, DeviceInstance))
    fun OnDriverLoad(SessionId: UInt, DeviceInstance: CValuesRef<*>?): Int = memScoped { OnDriverLoad(SessionId, DeviceInstance?.getPointer(this)) }
    fun OnDriverUnload(SessionId: UInt): Int = checkHresult(abiIWRdsWddmIddProps1_5(ptr, SessionId))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x60f71b1au, 0x3682u, 0x4bc7u, 0x997e4e4f02a08148uL)
    }
}

interface IWRdsWddmIddProps1Impl {
    fun GetHardwareId(pDisplayDriverHardwareId: COpaquePointer?, Count: UInt): Int
    fun OnDriverLoad(SessionId: UInt, DeviceInstance: COpaquePointer?): Int
    fun OnDriverUnload(SessionId: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x60f71b1au, 0x3682u, 0x4bc7u, 0x997e4e4f02a08148uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x60f71b1au, 0x3682u, 0x4bc7u, 0x997e4e4f02a08148uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IWRdsWddmIddProps1Impl).GetHardwareId(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWRdsWddmIddProps1Impl).OnDriverLoad(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWRdsWddmIddProps1Impl).OnDriverUnload(a0) } },
            ))
        }
    }
}

private fun abiIWTSBitmapRenderService_3(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1), address(a2))

open class IWTSBitmapRenderService(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetMappedRenderer(mappingId: ULong, pMappedRendererCallback: CPointer<*>?, ppMappedRenderer: CPointer<*>?): Int = checkHresult(abiIWTSBitmapRenderService_3(ptr, mappingId, pMappedRendererCallback, ppMappedRenderer))
    fun GetMappedRenderer(mappingId: ULong, pMappedRendererCallback: CValuesRef<*>?, ppMappedRenderer: CValuesRef<*>?): Int = memScoped { GetMappedRenderer(mappingId, pMappedRendererCallback?.getPointer(this), ppMappedRenderer?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xea326091u, 0x5feu, 0x40c1u, 0xb49c3d2ef4626a0euL)
    }
}

interface IWTSBitmapRenderServiceImpl {
    fun GetMappedRenderer(mappingId: ULong, pMappedRendererCallback: COpaquePointer?, ppMappedRenderer: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xea326091u, 0x5feu, 0x40c1u, 0xb49c3d2ef4626a0euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xea326091u, 0x5feu, 0x40c1u, 0xb49c3d2ef4626a0euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWTSBitmapRenderServiceImpl).GetMappedRenderer(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWTSBitmapRenderer_3(self: COpaquePointer?, a0: CValue<GUID>, a1: UInt, a2: UInt, a3: Int, a4: UInt, a5: CPointer<*>?): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1.toInt(), a2.toInt(), a3, a4.toInt(), address(a5)) }

private fun abiIWTSBitmapRenderer_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWTSBitmapRenderer_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWTSBitmapRenderer(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Render(imageFormat: CValue<GUID>, dwWidth: UInt, dwHeight: UInt, cbStride: Int, cbImageBuffer: UInt, pImageBuffer: CPointer<*>?): Int = checkHresult(abiIWTSBitmapRenderer_3(ptr, imageFormat, dwWidth, dwHeight, cbStride, cbImageBuffer, pImageBuffer))
    fun Render(imageFormat: CValue<GUID>, dwWidth: UInt, dwHeight: UInt, cbStride: Int, cbImageBuffer: UInt, pImageBuffer: CValuesRef<*>?): Int = memScoped { Render(imageFormat, dwWidth, dwHeight, cbStride, cbImageBuffer, pImageBuffer?.getPointer(this)) }
    fun GetRendererStatistics(pStatistics: CPointer<*>?): Int = checkHresult(abiIWTSBitmapRenderer_4(ptr, pStatistics))
    fun GetRendererStatistics(pStatistics: CValuesRef<*>?): Int = memScoped { GetRendererStatistics(pStatistics?.getPointer(this)) }
    fun RemoveMapping(): Int = checkHresult(abiIWTSBitmapRenderer_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5b7acc97u, 0xf3c9u, 0x46f7u, 0x8c5bfa685d3441b1uL)
    }
}

interface IWTSBitmapRendererImpl {
    fun GetRendererStatistics(pStatistics: COpaquePointer?): Int
    fun RemoveMapping(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5b7acc97u, 0xf3c9u, 0x46f7u, 0x8c5bfa685d3441b1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5b7acc97u, 0xf3c9u, 0x46f7u, 0x8c5bfa685d3441b1uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWTSBitmapRendererImpl).GetRendererStatistics(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWTSBitmapRendererImpl).RemoveMapping() } },
            ))
        }
    }
}

private fun abiIWTSBitmapRendererCallback_3(self: COpaquePointer?, a0: CValue<platform.windows.RECT>): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<platform.windows.RECT>())) }

open class IWTSBitmapRendererCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnTargetSizeChanged(rcNewSize: CValue<platform.windows.RECT>): Int = checkHresult(abiIWTSBitmapRendererCallback_3(ptr, rcNewSize))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd782928eu, 0xfe4eu, 0x4e77u, 0xae909cd0b3e3b353uL)
    }
}

interface IWTSBitmapRendererCallbackImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd782928eu, 0xfe4eu, 0x4e77u, 0xae909cd0b3e3b353uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd782928eu, 0xfe4eu, 0x4e77u, 0xae909cd0b3e3b353uL)), listOf(
                null,
            ))
        }
    }
}

private fun abiIWTSListener_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWTSListener(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetConfiguration(ppPropertyBag: CPointer<*>?): Int = checkHresult(abiIWTSListener_3(ptr, ppPropertyBag))
    fun GetConfiguration(ppPropertyBag: CValuesRef<*>?): Int = memScoped { GetConfiguration(ppPropertyBag?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1230206u, 0x9a39u, 0x4d58u, 0x8674cdb4dff4e73buL)
    }
}

interface IWTSListenerImpl {
    fun GetConfiguration(ppPropertyBag: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1230206u, 0x9a39u, 0x4d58u, 0x8674cdb4dff4e73buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa1230206u, 0x9a39u, 0x4d58u, 0x8674cdb4dff4e73buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWTSListenerImpl).GetConfiguration(a0) } },
            ))
        }
    }
}

private fun abiIWTSListenerCallback_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IWTSListenerCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnNewChannelConnection(pChannel: CPointer<*>?, data: CPointer<*>?, pbAccept: CPointer<*>?, ppCallback: CPointer<*>?): Int = checkHresult(abiIWTSListenerCallback_3(ptr, pChannel, data, pbAccept, ppCallback))
    fun OnNewChannelConnection(pChannel: CValuesRef<*>?, data: CValuesRef<*>?, pbAccept: CValuesRef<*>?, ppCallback: CValuesRef<*>?): Int = memScoped { OnNewChannelConnection(pChannel?.getPointer(this), data?.getPointer(this), pbAccept?.getPointer(this), ppCallback?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1230203u, 0xd6a7u, 0x11d8u, 0xb9fd000bdbd1f198uL)
    }
}

interface IWTSListenerCallbackImpl {
    fun OnNewChannelConnection(pChannel: COpaquePointer?, data: COpaquePointer?, pbAccept: COpaquePointer?, ppCallback: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1230203u, 0xd6a7u, 0x11d8u, 0xb9fd000bdbd1f198uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa1230203u, 0xd6a7u, 0x11d8u, 0xb9fd000bdbd1f198uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWTSListenerCallbackImpl).OnNewChannelConnection(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIWTSPlugin_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWTSPlugin_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWTSPlugin_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWTSPlugin_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWTSPlugin(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(pChannelMgr: CPointer<*>?): Int = checkHresult(abiIWTSPlugin_3(ptr, pChannelMgr))
    fun Initialize(pChannelMgr: CValuesRef<*>?): Int = memScoped { Initialize(pChannelMgr?.getPointer(this)) }
    fun Connected(): Int = checkHresult(abiIWTSPlugin_4(ptr))
    fun Disconnected(dwDisconnectCode: UInt): Int = checkHresult(abiIWTSPlugin_5(ptr, dwDisconnectCode))
    fun Terminated(): Int = checkHresult(abiIWTSPlugin_6(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1230201u, 0x1439u, 0x4e62u, 0xa414190d0ac3d40euL)
    }
}

interface IWTSPluginImpl {
    fun Initialize(pChannelMgr: COpaquePointer?): Int
    fun Connected(): Int
    fun Disconnected(dwDisconnectCode: UInt): Int
    fun Terminated(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1230201u, 0x1439u, 0x4e62u, 0xa414190d0ac3d40euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa1230201u, 0x1439u, 0x4e62u, 0xa414190d0ac3d40euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWTSPluginImpl).Initialize(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWTSPluginImpl).Connected() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWTSPluginImpl).Disconnected(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWTSPluginImpl).Terminated() } },
            ))
        }
    }
}

private fun abiIWTSPluginServiceProvider_3(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1)) }

open class IWTSPluginServiceProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetService(ServiceId: CValue<GUID>, ppunkObject: CPointer<*>?): Int = checkHresult(abiIWTSPluginServiceProvider_3(ptr, ServiceId, ppunkObject))
    fun GetService(ServiceId: CValue<GUID>, ppunkObject: CValuesRef<*>?): Int = memScoped { GetService(ServiceId, ppunkObject?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd3e07363u, 0x87cu, 0x476cu, 0x86a7dbb15f46ddb4uL)
    }
}

interface IWTSPluginServiceProviderImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd3e07363u, 0x87cu, 0x476cu, 0x86a7dbb15f46ddb4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd3e07363u, 0x87cu, 0x476cu, 0x86a7dbb15f46ddb4uL)), listOf(
                null,
            ))
        }
    }
}

private fun abiIWTSProtocolConnection_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWTSProtocolConnection_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWTSProtocolConnection_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWTSProtocolConnection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWTSProtocolConnection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWTSProtocolConnection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWTSProtocolConnection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWTSProtocolConnection_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWTSProtocolConnection_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIWTSProtocolConnection_12(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWTSProtocolConnection_13(self: COpaquePointer?, a0: UInt, a1: ULong, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toLong(), address(a2), address(a3))

private fun abiIWTSProtocolConnection_14(self: COpaquePointer?, a0: ULong, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1, address(a2), address(a3))

private fun abiIWTSProtocolConnection_15(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1), address(a2), address(a3))

private fun abiIWTSProtocolConnection_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWTSProtocolConnection_17(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWTSProtocolConnection_18(self: COpaquePointer?): Int = method(self, 18).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWTSProtocolConnection_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWTSProtocolConnection_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWTSProtocolConnection_21(self: COpaquePointer?, a0: UInt): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWTSProtocolConnection_22(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIWTSProtocolConnection_23(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: UInt, a3: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2.toInt(), address(a3))

private fun abiIWTSProtocolConnection_24(self: COpaquePointer?, a0: CValue<GUID>, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = memScoped { method(self, 24).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1.toInt(), a2.toInt(), address(a3), address(a4)) }

private fun abiIWTSProtocolConnection_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWTSProtocolConnection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetLogonErrorRedirector(ppLogonErrorRedir: CPointer<*>?): Int = checkHresult(abiIWTSProtocolConnection_3(ptr, ppLogonErrorRedir))
    fun GetLogonErrorRedirector(ppLogonErrorRedir: CValuesRef<*>?): Int = memScoped { GetLogonErrorRedirector(ppLogonErrorRedir?.getPointer(this)) }
    fun SendPolicyData(pPolicyData: CPointer<*>?): Int = checkHresult(abiIWTSProtocolConnection_4(ptr, pPolicyData))
    fun SendPolicyData(pPolicyData: CValuesRef<*>?): Int = memScoped { SendPolicyData(pPolicyData?.getPointer(this)) }
    fun AcceptConnection(): Int = checkHresult(abiIWTSProtocolConnection_5(ptr))
    fun GetClientData(pClientData: CPointer<*>?): Int = checkHresult(abiIWTSProtocolConnection_6(ptr, pClientData))
    fun GetClientData(pClientData: CValuesRef<*>?): Int = memScoped { GetClientData(pClientData?.getPointer(this)) }
    fun GetUserCredentials(pUserCreds: CPointer<*>?): Int = checkHresult(abiIWTSProtocolConnection_7(ptr, pUserCreds))
    fun GetUserCredentials(pUserCreds: CValuesRef<*>?): Int = memScoped { GetUserCredentials(pUserCreds?.getPointer(this)) }
    fun GetLicenseConnection(ppLicenseConnection: CPointer<*>?): Int = checkHresult(abiIWTSProtocolConnection_8(ptr, ppLicenseConnection))
    fun GetLicenseConnection(ppLicenseConnection: CValuesRef<*>?): Int = memScoped { GetLicenseConnection(ppLicenseConnection?.getPointer(this)) }
    fun AuthenticateClientToSession(SessionId: CPointer<*>?): Int = checkHresult(abiIWTSProtocolConnection_9(ptr, SessionId))
    fun AuthenticateClientToSession(SessionId: CValuesRef<*>?): Int = memScoped { AuthenticateClientToSession(SessionId?.getPointer(this)) }
    fun NotifySessionId(SessionId: CPointer<*>?): Int = checkHresult(abiIWTSProtocolConnection_10(ptr, SessionId))
    fun NotifySessionId(SessionId: CValuesRef<*>?): Int = memScoped { NotifySessionId(SessionId?.getPointer(this)) }
    fun GetProtocolHandles(pKeyboardHandle: CPointer<*>?, pMouseHandle: CPointer<*>?, pBeepHandle: CPointer<*>?, pVideoHandle: CPointer<*>?): Int = checkHresult(abiIWTSProtocolConnection_11(ptr, pKeyboardHandle, pMouseHandle, pBeepHandle, pVideoHandle))
    fun GetProtocolHandles(pKeyboardHandle: CValuesRef<*>?, pMouseHandle: CValuesRef<*>?, pBeepHandle: CValuesRef<*>?, pVideoHandle: CValuesRef<*>?): Int = memScoped { GetProtocolHandles(pKeyboardHandle?.getPointer(this), pMouseHandle?.getPointer(this), pBeepHandle?.getPointer(this), pVideoHandle?.getPointer(this)) }
    fun ConnectNotify(SessionId: UInt): Int = checkHresult(abiIWTSProtocolConnection_12(ptr, SessionId))
    fun IsUserAllowedToLogon(SessionId: UInt, UserToken: ULong, pDomainName: CPointer<*>?, pUserName: CPointer<*>?): Int = checkHresult(abiIWTSProtocolConnection_13(ptr, SessionId, UserToken, pDomainName, pUserName))
    fun IsUserAllowedToLogon(SessionId: UInt, UserToken: ULong, pDomainName: CValuesRef<*>?, pUserName: CValuesRef<*>?): Int = memScoped { IsUserAllowedToLogon(SessionId, UserToken, pDomainName?.getPointer(this), pUserName?.getPointer(this)) }
    fun SessionArbitrationEnumeration(hUserToken: ULong, bSingleSessionPerUserEnabled: Int, pSessionIdArray: CPointer<*>?, pdwSessionIdentifierCount: CPointer<*>?): Int = checkHresult(abiIWTSProtocolConnection_14(ptr, hUserToken, bSingleSessionPerUserEnabled, pSessionIdArray, pdwSessionIdentifierCount))
    fun SessionArbitrationEnumeration(hUserToken: ULong, bSingleSessionPerUserEnabled: Int, pSessionIdArray: CValuesRef<*>?, pdwSessionIdentifierCount: CValuesRef<*>?): Int = memScoped { SessionArbitrationEnumeration(hUserToken, bSingleSessionPerUserEnabled, pSessionIdArray?.getPointer(this), pdwSessionIdentifierCount?.getPointer(this)) }
    fun LogonNotify(hClientToken: ULong, wszUserName: CPointer<*>?, wszDomainName: CPointer<*>?, SessionId: CPointer<*>?): Int = checkHresult(abiIWTSProtocolConnection_15(ptr, hClientToken, wszUserName, wszDomainName, SessionId))
    fun LogonNotify(hClientToken: ULong, wszUserName: CValuesRef<*>?, wszDomainName: CValuesRef<*>?, SessionId: CValuesRef<*>?): Int = memScoped { LogonNotify(hClientToken, wszUserName?.getPointer(this), wszDomainName?.getPointer(this), SessionId?.getPointer(this)) }
    fun GetUserData(pPolicyData: CPointer<*>?, pClientData: CPointer<*>?): Int = checkHresult(abiIWTSProtocolConnection_16(ptr, pPolicyData, pClientData))
    fun GetUserData(pPolicyData: CValuesRef<*>?, pClientData: CValuesRef<*>?): Int = memScoped { GetUserData(pPolicyData?.getPointer(this), pClientData?.getPointer(this)) }
    fun DisconnectNotify(): Int = checkHresult(abiIWTSProtocolConnection_17(ptr))
    fun Close(): Int = checkHresult(abiIWTSProtocolConnection_18(ptr))
    fun GetProtocolStatus(pProtocolStatus: CPointer<*>?): Int = checkHresult(abiIWTSProtocolConnection_19(ptr, pProtocolStatus))
    fun GetProtocolStatus(pProtocolStatus: CValuesRef<*>?): Int = memScoped { GetProtocolStatus(pProtocolStatus?.getPointer(this)) }
    fun GetLastInputTime(pLastInputTime: CPointer<*>?): Int = checkHresult(abiIWTSProtocolConnection_20(ptr, pLastInputTime))
    fun GetLastInputTime(pLastInputTime: CValuesRef<*>?): Int = memScoped { GetLastInputTime(pLastInputTime?.getPointer(this)) }
    fun SetErrorInfo(ulError: UInt): Int = checkHresult(abiIWTSProtocolConnection_21(ptr, ulError))
    fun SendBeep(Frequency: UInt, Duration: UInt): Int = checkHresult(abiIWTSProtocolConnection_22(ptr, Frequency, Duration))
    fun CreateVirtualChannel(szEndpointName: CPointer<*>?, bStatic: Int, RequestedPriority: UInt, phChannel: CPointer<*>?): Int = checkHresult(abiIWTSProtocolConnection_23(ptr, szEndpointName, bStatic, RequestedPriority, phChannel))
    fun CreateVirtualChannel(szEndpointName: CValuesRef<*>?, bStatic: Int, RequestedPriority: UInt, phChannel: CValuesRef<*>?): Int = memScoped { CreateVirtualChannel(szEndpointName?.getPointer(this), bStatic, RequestedPriority, phChannel?.getPointer(this)) }
    fun QueryProperty(QueryType: CValue<GUID>, ulNumEntriesIn: UInt, ulNumEntriesOut: UInt, pPropertyEntriesIn: CPointer<*>?, pPropertyEntriesOut: CPointer<*>?): Int = checkHresult(abiIWTSProtocolConnection_24(ptr, QueryType, ulNumEntriesIn, ulNumEntriesOut, pPropertyEntriesIn, pPropertyEntriesOut))
    fun QueryProperty(QueryType: CValue<GUID>, ulNumEntriesIn: UInt, ulNumEntriesOut: UInt, pPropertyEntriesIn: CValuesRef<*>?, pPropertyEntriesOut: CValuesRef<*>?): Int = memScoped { QueryProperty(QueryType, ulNumEntriesIn, ulNumEntriesOut, pPropertyEntriesIn?.getPointer(this), pPropertyEntriesOut?.getPointer(this)) }
    fun GetShadowConnection(ppShadowConnection: CPointer<*>?): Int = checkHresult(abiIWTSProtocolConnection_25(ptr, ppShadowConnection))
    fun GetShadowConnection(ppShadowConnection: CValuesRef<*>?): Int = memScoped { GetShadowConnection(ppShadowConnection?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x23083765u, 0x9095u, 0x4648u, 0x98bfef81c914032duL)
    }
}

interface IWTSProtocolConnectionImpl {
    fun GetLogonErrorRedirector(ppLogonErrorRedir: COpaquePointer?): Int
    fun SendPolicyData(pPolicyData: COpaquePointer?): Int
    fun AcceptConnection(): Int
    fun GetClientData(pClientData: COpaquePointer?): Int
    fun GetUserCredentials(pUserCreds: COpaquePointer?): Int
    fun GetLicenseConnection(ppLicenseConnection: COpaquePointer?): Int
    fun AuthenticateClientToSession(SessionId: COpaquePointer?): Int
    fun NotifySessionId(SessionId: COpaquePointer?): Int
    fun GetProtocolHandles(pKeyboardHandle: COpaquePointer?, pMouseHandle: COpaquePointer?, pBeepHandle: COpaquePointer?, pVideoHandle: COpaquePointer?): Int
    fun ConnectNotify(SessionId: UInt): Int
    fun IsUserAllowedToLogon(SessionId: UInt, UserToken: ULong, pDomainName: COpaquePointer?, pUserName: COpaquePointer?): Int
    fun SessionArbitrationEnumeration(hUserToken: ULong, bSingleSessionPerUserEnabled: Int, pSessionIdArray: COpaquePointer?, pdwSessionIdentifierCount: COpaquePointer?): Int
    fun LogonNotify(hClientToken: ULong, wszUserName: COpaquePointer?, wszDomainName: COpaquePointer?, SessionId: COpaquePointer?): Int
    fun GetUserData(pPolicyData: COpaquePointer?, pClientData: COpaquePointer?): Int
    fun DisconnectNotify(): Int
    fun Close(): Int
    fun GetProtocolStatus(pProtocolStatus: COpaquePointer?): Int
    fun GetLastInputTime(pLastInputTime: COpaquePointer?): Int
    fun SetErrorInfo(ulError: UInt): Int
    fun SendBeep(Frequency: UInt, Duration: UInt): Int
    fun CreateVirtualChannel(szEndpointName: COpaquePointer?, bStatic: Int, RequestedPriority: UInt, phChannel: COpaquePointer?): Int
    fun GetShadowConnection(ppShadowConnection: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x23083765u, 0x9095u, 0x4648u, 0x98bfef81c914032duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x23083765u, 0x9095u, 0x4648u, 0x98bfef81c914032duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWTSProtocolConnectionImpl).GetLogonErrorRedirector(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWTSProtocolConnectionImpl).SendPolicyData(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWTSProtocolConnectionImpl).AcceptConnection() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWTSProtocolConnectionImpl).GetClientData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWTSProtocolConnectionImpl).GetUserCredentials(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWTSProtocolConnectionImpl).GetLicenseConnection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWTSProtocolConnectionImpl).AuthenticateClientToSession(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWTSProtocolConnectionImpl).NotifySessionId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWTSProtocolConnectionImpl).GetProtocolHandles(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWTSProtocolConnectionImpl).ConnectNotify(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWTSProtocolConnectionImpl).IsUserAllowedToLogon(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWTSProtocolConnectionImpl).SessionArbitrationEnumeration(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWTSProtocolConnectionImpl).LogonNotify(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWTSProtocolConnectionImpl).GetUserData(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWTSProtocolConnectionImpl).DisconnectNotify() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWTSProtocolConnectionImpl).Close() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWTSProtocolConnectionImpl).GetProtocolStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWTSProtocolConnectionImpl).GetLastInputTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWTSProtocolConnectionImpl).SetErrorInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IWTSProtocolConnectionImpl).SendBeep(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IWTSProtocolConnectionImpl).CreateVirtualChannel(a0, a1, a2, a3) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWTSProtocolConnectionImpl).GetShadowConnection(a0) } },
            ))
        }
    }
}

private fun abiIWTSProtocolConnectionCallback_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWTSProtocolConnectionCallback_4(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIWTSProtocolConnectionCallback_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWTSProtocolConnectionCallback_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWTSProtocolConnectionCallback_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWTSProtocolConnectionCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnReady(): Int = checkHresult(abiIWTSProtocolConnectionCallback_3(ptr))
    fun BrokenConnection(Reason: UInt, Source: UInt): Int = checkHresult(abiIWTSProtocolConnectionCallback_4(ptr, Reason, Source))
    fun StopScreenUpdates(): Int = checkHresult(abiIWTSProtocolConnectionCallback_5(ptr))
    fun RedrawWindow(rect: CPointer<*>?): Int = checkHresult(abiIWTSProtocolConnectionCallback_6(ptr, rect))
    fun RedrawWindow(rect: CValuesRef<*>?): Int = memScoped { RedrawWindow(rect?.getPointer(this)) }
    fun DisplayIOCtl(DisplayIOCtl: CPointer<*>?): Int = checkHresult(abiIWTSProtocolConnectionCallback_7(ptr, DisplayIOCtl))
    fun DisplayIOCtl(DisplayIOCtl: CValuesRef<*>?): Int = memScoped { DisplayIOCtl(DisplayIOCtl?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x23083765u, 0x75ebu, 0x41feu, 0xb4fbe086242afa0fuL)
    }
}

interface IWTSProtocolConnectionCallbackImpl {
    fun OnReady(): Int
    fun BrokenConnection(Reason: UInt, Source: UInt): Int
    fun StopScreenUpdates(): Int
    fun RedrawWindow(rect: COpaquePointer?): Int
    fun DisplayIOCtl(DisplayIOCtl: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x23083765u, 0x75ebu, 0x41feu, 0xb4fbe086242afa0fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x23083765u, 0x75ebu, 0x41feu, 0xb4fbe086242afa0fuL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWTSProtocolConnectionCallbackImpl).OnReady() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IWTSProtocolConnectionCallbackImpl).BrokenConnection(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWTSProtocolConnectionCallbackImpl).StopScreenUpdates() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWTSProtocolConnectionCallbackImpl).RedrawWindow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWTSProtocolConnectionCallbackImpl).DisplayIOCtl(a0) } },
            ))
        }
    }
}

private fun abiIWTSProtocolLicenseConnection_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWTSProtocolLicenseConnection_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIWTSProtocolLicenseConnection_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIWTSProtocolLicenseConnection_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IWTSProtocolLicenseConnection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun RequestLicensingCapabilities(ppLicenseCapabilities: CPointer<*>?, pcbLicenseCapabilities: CPointer<*>?): Int = checkHresult(abiIWTSProtocolLicenseConnection_3(ptr, ppLicenseCapabilities, pcbLicenseCapabilities))
    fun RequestLicensingCapabilities(ppLicenseCapabilities: CValuesRef<*>?, pcbLicenseCapabilities: CValuesRef<*>?): Int = memScoped { RequestLicensingCapabilities(ppLicenseCapabilities?.getPointer(this), pcbLicenseCapabilities?.getPointer(this)) }
    fun SendClientLicense(pClientLicense: CPointer<*>?, cbClientLicense: UInt): Int = checkHresult(abiIWTSProtocolLicenseConnection_4(ptr, pClientLicense, cbClientLicense))
    fun SendClientLicense(pClientLicense: CValuesRef<*>?, cbClientLicense: UInt): Int = memScoped { SendClientLicense(pClientLicense?.getPointer(this), cbClientLicense) }
    fun RequestClientLicense(Reserve1: CPointer<*>?, Reserve2: UInt, ppClientLicense: CPointer<*>?, pcbClientLicense: CPointer<*>?): Int = checkHresult(abiIWTSProtocolLicenseConnection_5(ptr, Reserve1, Reserve2, ppClientLicense, pcbClientLicense))
    fun RequestClientLicense(Reserve1: CValuesRef<*>?, Reserve2: UInt, ppClientLicense: CValuesRef<*>?, pcbClientLicense: CValuesRef<*>?): Int = memScoped { RequestClientLicense(Reserve1?.getPointer(this), Reserve2, ppClientLicense?.getPointer(this), pcbClientLicense?.getPointer(this)) }
    fun ProtocolComplete(ulComplete: UInt): Int = checkHresult(abiIWTSProtocolLicenseConnection_6(ptr, ulComplete))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x23083765u, 0x178cu, 0x4079u, 0x8e4afea6496a4d70uL)
    }
}

interface IWTSProtocolLicenseConnectionImpl {
    fun RequestLicensingCapabilities(ppLicenseCapabilities: COpaquePointer?, pcbLicenseCapabilities: COpaquePointer?): Int
    fun SendClientLicense(pClientLicense: COpaquePointer?, cbClientLicense: UInt): Int
    fun RequestClientLicense(Reserve1: COpaquePointer?, Reserve2: UInt, ppClientLicense: COpaquePointer?, pcbClientLicense: COpaquePointer?): Int
    fun ProtocolComplete(ulComplete: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x23083765u, 0x178cu, 0x4079u, 0x8e4afea6496a4d70uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x23083765u, 0x178cu, 0x4079u, 0x8e4afea6496a4d70uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWTSProtocolLicenseConnectionImpl).RequestLicensingCapabilities(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IWTSProtocolLicenseConnectionImpl).SendClientLicense(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWTSProtocolLicenseConnectionImpl).RequestClientLicense(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWTSProtocolLicenseConnectionImpl).ProtocolComplete(a0) } },
            ))
        }
    }
}

private fun abiIWTSProtocolListener_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWTSProtocolListener_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWTSProtocolListener(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun StartListen(pCallback: CPointer<*>?): Int = checkHresult(abiIWTSProtocolListener_3(ptr, pCallback))
    fun StartListen(pCallback: CValuesRef<*>?): Int = memScoped { StartListen(pCallback?.getPointer(this)) }
    fun StopListen(): Int = checkHresult(abiIWTSProtocolListener_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x23083765u, 0x45f0u, 0x4394u, 0x8f6932b2bc0ef4cauL)
    }
}

interface IWTSProtocolListenerImpl {
    fun StartListen(pCallback: COpaquePointer?): Int
    fun StopListen(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x23083765u, 0x45f0u, 0x4394u, 0x8f6932b2bc0ef4cauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x23083765u, 0x45f0u, 0x4394u, 0x8f6932b2bc0ef4cauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWTSProtocolListenerImpl).StartListen(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWTSProtocolListenerImpl).StopListen() } },
            ))
        }
    }
}

private fun abiIWTSProtocolListenerCallback_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWTSProtocolListenerCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnConnected(pConnection: CPointer<*>?, pCallback: CPointer<*>?): Int = checkHresult(abiIWTSProtocolListenerCallback_3(ptr, pConnection, pCallback))
    fun OnConnected(pConnection: CValuesRef<*>?, pCallback: CValuesRef<*>?): Int = memScoped { OnConnected(pConnection?.getPointer(this), pCallback?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x23083765u, 0x1a2du, 0x4de2u, 0x97de4a35f260f0b3uL)
    }
}

interface IWTSProtocolListenerCallbackImpl {
    fun OnConnected(pConnection: COpaquePointer?, pCallback: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x23083765u, 0x1a2du, 0x4de2u, 0x97de4a35f260f0b3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x23083765u, 0x1a2du, 0x4de2u, 0x97de4a35f260f0b3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWTSProtocolListenerCallbackImpl).OnConnected(a0, a1) } },
            ))
        }
    }
}

private fun abiIWTSProtocolLogonErrorRedirector_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWTSProtocolLogonErrorRedirector_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWTSProtocolLogonErrorRedirector_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIWTSProtocolLogonErrorRedirector_6(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long, Long, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3), a4.toInt(), address(a5))

open class IWTSProtocolLogonErrorRedirector(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnBeginPainting(): Int = checkHresult(abiIWTSProtocolLogonErrorRedirector_3(ptr))
    fun RedirectStatus(pszMessage: CPointer<*>?, pResponse: CPointer<*>?): Int = checkHresult(abiIWTSProtocolLogonErrorRedirector_4(ptr, pszMessage, pResponse))
    fun RedirectStatus(pszMessage: CValuesRef<*>?, pResponse: CValuesRef<*>?): Int = memScoped { RedirectStatus(pszMessage?.getPointer(this), pResponse?.getPointer(this)) }
    fun RedirectMessage(pszCaption: CPointer<*>?, pszMessage: CPointer<*>?, uType: UInt, pResponse: CPointer<*>?): Int = checkHresult(abiIWTSProtocolLogonErrorRedirector_5(ptr, pszCaption, pszMessage, uType, pResponse))
    fun RedirectMessage(pszCaption: CValuesRef<*>?, pszMessage: CValuesRef<*>?, uType: UInt, pResponse: CValuesRef<*>?): Int = memScoped { RedirectMessage(pszCaption?.getPointer(this), pszMessage?.getPointer(this), uType, pResponse?.getPointer(this)) }
    fun RedirectLogonError(ntsStatus: Int, ntsSubstatus: Int, pszCaption: CPointer<*>?, pszMessage: CPointer<*>?, uType: UInt, pResponse: CPointer<*>?): Int = checkHresult(abiIWTSProtocolLogonErrorRedirector_6(ptr, ntsStatus, ntsSubstatus, pszCaption, pszMessage, uType, pResponse))
    fun RedirectLogonError(ntsStatus: Int, ntsSubstatus: Int, pszCaption: CValuesRef<*>?, pszMessage: CValuesRef<*>?, uType: UInt, pResponse: CValuesRef<*>?): Int = memScoped { RedirectLogonError(ntsStatus, ntsSubstatus, pszCaption?.getPointer(this), pszMessage?.getPointer(this), uType, pResponse?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd9b61a7u, 0x2916u, 0x4627u, 0x8dee4328711ad6cbuL)
    }
}

interface IWTSProtocolLogonErrorRedirectorImpl {
    fun OnBeginPainting(): Int
    fun RedirectStatus(pszMessage: COpaquePointer?, pResponse: COpaquePointer?): Int
    fun RedirectMessage(pszCaption: COpaquePointer?, pszMessage: COpaquePointer?, uType: UInt, pResponse: COpaquePointer?): Int
    fun RedirectLogonError(ntsStatus: Int, ntsSubstatus: Int, pszCaption: COpaquePointer?, pszMessage: COpaquePointer?, uType: UInt, pResponse: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd9b61a7u, 0x2916u, 0x4627u, 0x8dee4328711ad6cbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfd9b61a7u, 0x2916u, 0x4627u, 0x8dee4328711ad6cbuL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWTSProtocolLogonErrorRedirectorImpl).OnBeginPainting() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWTSProtocolLogonErrorRedirectorImpl).RedirectStatus(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IWTSProtocolLogonErrorRedirectorImpl).RedirectMessage(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IWTSProtocolLogonErrorRedirectorImpl).RedirectLogonError(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiIWTSProtocolManager_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWTSProtocolManager_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWTSProtocolManager_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWTSProtocolManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWTSProtocolManager_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class IWTSProtocolManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateListener(wszListenerName: CPointer<*>?, pProtocolListener: CPointer<*>?): Int = checkHresult(abiIWTSProtocolManager_3(ptr, wszListenerName, pProtocolListener))
    fun CreateListener(wszListenerName: CValuesRef<*>?, pProtocolListener: CValuesRef<*>?): Int = memScoped { CreateListener(wszListenerName?.getPointer(this), pProtocolListener?.getPointer(this)) }
    fun NotifyServiceStateChange(pTSServiceStateChange: CPointer<*>?): Int = checkHresult(abiIWTSProtocolManager_4(ptr, pTSServiceStateChange))
    fun NotifyServiceStateChange(pTSServiceStateChange: CValuesRef<*>?): Int = memScoped { NotifyServiceStateChange(pTSServiceStateChange?.getPointer(this)) }
    fun NotifySessionOfServiceStart(SessionId: CPointer<*>?): Int = checkHresult(abiIWTSProtocolManager_5(ptr, SessionId))
    fun NotifySessionOfServiceStart(SessionId: CValuesRef<*>?): Int = memScoped { NotifySessionOfServiceStart(SessionId?.getPointer(this)) }
    fun NotifySessionOfServiceStop(SessionId: CPointer<*>?): Int = checkHresult(abiIWTSProtocolManager_6(ptr, SessionId))
    fun NotifySessionOfServiceStop(SessionId: CValuesRef<*>?): Int = memScoped { NotifySessionOfServiceStop(SessionId?.getPointer(this)) }
    fun NotifySessionStateChange(SessionId: CPointer<*>?, EventId: UInt): Int = checkHresult(abiIWTSProtocolManager_7(ptr, SessionId, EventId))
    fun NotifySessionStateChange(SessionId: CValuesRef<*>?, EventId: UInt): Int = memScoped { NotifySessionStateChange(SessionId?.getPointer(this), EventId) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf9eaf6ccu, 0xed79u, 0x4f01u, 0x821d1f881b9f66ccuL)
    }
}

interface IWTSProtocolManagerImpl {
    fun CreateListener(wszListenerName: COpaquePointer?, pProtocolListener: COpaquePointer?): Int
    fun NotifyServiceStateChange(pTSServiceStateChange: COpaquePointer?): Int
    fun NotifySessionOfServiceStart(SessionId: COpaquePointer?): Int
    fun NotifySessionOfServiceStop(SessionId: COpaquePointer?): Int
    fun NotifySessionStateChange(SessionId: COpaquePointer?, EventId: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf9eaf6ccu, 0xed79u, 0x4f01u, 0x821d1f881b9f66ccuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf9eaf6ccu, 0xed79u, 0x4f01u, 0x821d1f881b9f66ccuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWTSProtocolManagerImpl).CreateListener(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWTSProtocolManagerImpl).NotifyServiceStateChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWTSProtocolManagerImpl).NotifySessionOfServiceStart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWTSProtocolManagerImpl).NotifySessionOfServiceStop(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IWTSProtocolManagerImpl).NotifySessionStateChange(a0, a1) } },
            ))
        }
    }
}

private fun abiIWTSProtocolShadowCallback_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWTSProtocolShadowCallback_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?, a7: UInt, a8: CPointer<*>?, a9: UInt, a10: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4), a5.toInt(), address(a6), a7.toInt(), address(a8), a9.toInt(), address(a10))

open class IWTSProtocolShadowCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun StopShadow(): Int = checkHresult(abiIWTSProtocolShadowCallback_3(ptr))
    fun InvokeTargetShadow(pTargetServerName: CPointer<*>?, TargetSessionId: UInt, pParam1: CPointer<*>?, Param1Size: UInt, pParam2: CPointer<*>?, Param2Size: UInt, pParam3: CPointer<*>?, Param3Size: UInt, pParam4: CPointer<*>?, Param4Size: UInt, pClientName: CPointer<*>?): Int = checkHresult(abiIWTSProtocolShadowCallback_4(ptr, pTargetServerName, TargetSessionId, pParam1, Param1Size, pParam2, Param2Size, pParam3, Param3Size, pParam4, Param4Size, pClientName))
    fun InvokeTargetShadow(pTargetServerName: CValuesRef<*>?, TargetSessionId: UInt, pParam1: CValuesRef<*>?, Param1Size: UInt, pParam2: CValuesRef<*>?, Param2Size: UInt, pParam3: CValuesRef<*>?, Param3Size: UInt, pParam4: CValuesRef<*>?, Param4Size: UInt, pClientName: CValuesRef<*>?): Int = memScoped { InvokeTargetShadow(pTargetServerName?.getPointer(this), TargetSessionId, pParam1?.getPointer(this), Param1Size, pParam2?.getPointer(this), Param2Size, pParam3?.getPointer(this), Param3Size, pParam4?.getPointer(this), Param4Size, pClientName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x503a2504u, 0xaae5u, 0x4ab1u, 0x93e06d1c4bc6f71auL)
    }
}

interface IWTSProtocolShadowCallbackImpl {
    fun StopShadow(): Int
    fun InvokeTargetShadow(pTargetServerName: COpaquePointer?, TargetSessionId: UInt, pParam1: COpaquePointer?, Param1Size: UInt, pParam2: COpaquePointer?, Param2Size: UInt, pParam3: COpaquePointer?, Param3Size: UInt, pParam4: COpaquePointer?, Param4Size: UInt, pClientName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x503a2504u, 0xaae5u, 0x4ab1u, 0x93e06d1c4bc6f71auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x503a2504u, 0xaae5u, 0x4ab1u, 0x93e06d1c4bc6f71auL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWTSProtocolShadowCallbackImpl).StopShadow() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: UInt, a8: COpaquePointer?, a9: UInt, a10: COpaquePointer? -> implemented(self) { (it as IWTSProtocolShadowCallbackImpl).InvokeTargetShadow(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10) } },
            ))
        }
    }
}

private fun abiIWTSProtocolShadowConnection_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UByte, a3: UShort, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), a3.toInt(), address(a4))

private fun abiIWTSProtocolShadowConnection_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWTSProtocolShadowConnection_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?, a7: UInt, a8: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4), a5.toInt(), address(a6), a7.toInt(), address(a8))

open class IWTSProtocolShadowConnection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Start(pTargetServerName: CPointer<*>?, TargetSessionId: UInt, HotKeyVk: UByte, HotkeyModifiers: UShort, pShadowCallback: CPointer<*>?): Int = checkHresult(abiIWTSProtocolShadowConnection_3(ptr, pTargetServerName, TargetSessionId, HotKeyVk, HotkeyModifiers, pShadowCallback))
    fun Start(pTargetServerName: CValuesRef<*>?, TargetSessionId: UInt, HotKeyVk: UByte, HotkeyModifiers: UShort, pShadowCallback: CValuesRef<*>?): Int = memScoped { Start(pTargetServerName?.getPointer(this), TargetSessionId, HotKeyVk, HotkeyModifiers, pShadowCallback?.getPointer(this)) }
    fun Stop(): Int = checkHresult(abiIWTSProtocolShadowConnection_4(ptr))
    fun DoTarget(pParam1: CPointer<*>?, Param1Size: UInt, pParam2: CPointer<*>?, Param2Size: UInt, pParam3: CPointer<*>?, Param3Size: UInt, pParam4: CPointer<*>?, Param4Size: UInt, pClientName: CPointer<*>?): Int = checkHresult(abiIWTSProtocolShadowConnection_5(ptr, pParam1, Param1Size, pParam2, Param2Size, pParam3, Param3Size, pParam4, Param4Size, pClientName))
    fun DoTarget(pParam1: CValuesRef<*>?, Param1Size: UInt, pParam2: CValuesRef<*>?, Param2Size: UInt, pParam3: CValuesRef<*>?, Param3Size: UInt, pParam4: CValuesRef<*>?, Param4Size: UInt, pClientName: CValuesRef<*>?): Int = memScoped { DoTarget(pParam1?.getPointer(this), Param1Size, pParam2?.getPointer(this), Param2Size, pParam3?.getPointer(this), Param3Size, pParam4?.getPointer(this), Param4Size, pClientName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xee3b0c14u, 0x37fbu, 0x456bu, 0xbab36d6cd51e13bfuL)
    }
}

interface IWTSProtocolShadowConnectionImpl {
    fun Start(pTargetServerName: COpaquePointer?, TargetSessionId: UInt, HotKeyVk: UByte, HotkeyModifiers: UShort, pShadowCallback: COpaquePointer?): Int
    fun Stop(): Int
    fun DoTarget(pParam1: COpaquePointer?, Param1Size: UInt, pParam2: COpaquePointer?, Param2Size: UInt, pParam3: COpaquePointer?, Param3Size: UInt, pParam4: COpaquePointer?, Param4Size: UInt, pClientName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xee3b0c14u, 0x37fbu, 0x456bu, 0xbab36d6cd51e13bfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xee3b0c14u, 0x37fbu, 0x456bu, 0xbab36d6cd51e13bfuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UByte, a3: UShort, a4: COpaquePointer? -> implemented(self) { (it as IWTSProtocolShadowConnectionImpl).Start(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWTSProtocolShadowConnectionImpl).Stop() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: UInt, a8: COpaquePointer? -> implemented(self) { (it as IWTSProtocolShadowConnectionImpl).DoTarget(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
            ))
        }
    }
}

private fun abiIWTSSBPlugin_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWTSSBPlugin_4(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIWTSSBPlugin_5(self: COpaquePointer?, a0: Int, a1: Int, a2: UInt, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2.toInt(), address(a3))

private fun abiIWTSSBPlugin_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIWTSSBPlugin_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWTSSBPlugin_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5))

open class IWTSSBPlugin(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(PluginCapabilities: CPointer<*>?): Int = checkHresult(abiIWTSSBPlugin_3(ptr, PluginCapabilities))
    fun Initialize(PluginCapabilities: CValuesRef<*>?): Int = memScoped { Initialize(PluginCapabilities?.getPointer(this)) }
    fun WTSSBX_MachineChangeNotification(NotificationType: Int, MachineId: Int, pMachineInfo: CPointer<*>?): Int = checkHresult(abiIWTSSBPlugin_4(ptr, NotificationType, MachineId, pMachineInfo))
    fun WTSSBX_MachineChangeNotification(NotificationType: Int, MachineId: Int, pMachineInfo: CValuesRef<*>?): Int = memScoped { WTSSBX_MachineChangeNotification(NotificationType, MachineId, pMachineInfo?.getPointer(this)) }
    fun WTSSBX_SessionChangeNotification(NotificationType: Int, MachineId: Int, NumOfSessions: UInt, SessionInfo: CPointer<*>?): Int = checkHresult(abiIWTSSBPlugin_5(ptr, NotificationType, MachineId, NumOfSessions, SessionInfo))
    fun WTSSBX_SessionChangeNotification(NotificationType: Int, MachineId: Int, NumOfSessions: UInt, SessionInfo: CValuesRef<*>?): Int = memScoped { WTSSBX_SessionChangeNotification(NotificationType, MachineId, NumOfSessions, SessionInfo?.getPointer(this)) }
    fun WTSSBX_GetMostSuitableServer(UserName: CPointer<*>?, DomainName: CPointer<*>?, ApplicationType: CPointer<*>?, FarmName: CPointer<*>?, pMachineId: CPointer<*>?): Int = checkHresult(abiIWTSSBPlugin_6(ptr, UserName, DomainName, ApplicationType, FarmName, pMachineId))
    fun WTSSBX_GetMostSuitableServer(UserName: CValuesRef<*>?, DomainName: CValuesRef<*>?, ApplicationType: CValuesRef<*>?, FarmName: CValuesRef<*>?, pMachineId: CValuesRef<*>?): Int = memScoped { WTSSBX_GetMostSuitableServer(UserName?.getPointer(this), DomainName?.getPointer(this), ApplicationType?.getPointer(this), FarmName?.getPointer(this), pMachineId?.getPointer(this)) }
    fun Terminated(): Int = checkHresult(abiIWTSSBPlugin_7(ptr))
    fun WTSSBX_GetUserExternalSession(UserName: CPointer<*>?, DomainName: CPointer<*>?, ApplicationType: CPointer<*>?, RedirectorInternalIP: CPointer<*>?, pSessionId: CPointer<*>?, pMachineConnectInfo: CPointer<*>?): Int = checkHresult(abiIWTSSBPlugin_8(ptr, UserName, DomainName, ApplicationType, RedirectorInternalIP, pSessionId, pMachineConnectInfo))
    fun WTSSBX_GetUserExternalSession(UserName: CValuesRef<*>?, DomainName: CValuesRef<*>?, ApplicationType: CValuesRef<*>?, RedirectorInternalIP: CValuesRef<*>?, pSessionId: CValuesRef<*>?, pMachineConnectInfo: CValuesRef<*>?): Int = memScoped { WTSSBX_GetUserExternalSession(UserName?.getPointer(this), DomainName?.getPointer(this), ApplicationType?.getPointer(this), RedirectorInternalIP?.getPointer(this), pSessionId?.getPointer(this), pMachineConnectInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdc44be78u, 0xb18du, 0x4399u, 0xb210641bf67a002cuL)
    }
}

interface IWTSSBPluginImpl {
    fun Initialize(PluginCapabilities: COpaquePointer?): Int
    fun WTSSBX_MachineChangeNotification(NotificationType: Int, MachineId: Int, pMachineInfo: COpaquePointer?): Int
    fun WTSSBX_SessionChangeNotification(NotificationType: Int, MachineId: Int, NumOfSessions: UInt, SessionInfo: COpaquePointer?): Int
    fun WTSSBX_GetMostSuitableServer(UserName: COpaquePointer?, DomainName: COpaquePointer?, ApplicationType: COpaquePointer?, FarmName: COpaquePointer?, pMachineId: COpaquePointer?): Int
    fun Terminated(): Int
    fun WTSSBX_GetUserExternalSession(UserName: COpaquePointer?, DomainName: COpaquePointer?, ApplicationType: COpaquePointer?, RedirectorInternalIP: COpaquePointer?, pSessionId: COpaquePointer?, pMachineConnectInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdc44be78u, 0xb18du, 0x4399u, 0xb210641bf67a002cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdc44be78u, 0xb18du, 0x4399u, 0xb210641bf67a002cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWTSSBPluginImpl).Initialize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IWTSSBPluginImpl).WTSSBX_MachineChangeNotification(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IWTSSBPluginImpl).WTSSBX_SessionChangeNotification(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWTSSBPluginImpl).WTSSBX_GetMostSuitableServer(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWTSSBPluginImpl).Terminated() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IWTSSBPluginImpl).WTSSBX_GetUserExternalSession(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiIWTSVirtualChannel_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWTSVirtualChannel_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWTSVirtualChannel(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Write(cbSize: UInt, pBuffer: CPointer<*>?, pReserved: CPointer<*>?): Int = checkHresult(abiIWTSVirtualChannel_3(ptr, cbSize, pBuffer, pReserved))
    fun Write(cbSize: UInt, pBuffer: CValuesRef<*>?, pReserved: CValuesRef<*>?): Int = memScoped { Write(cbSize, pBuffer?.getPointer(this), pReserved?.getPointer(this)) }
    fun Close(): Int = checkHresult(abiIWTSVirtualChannel_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1230207u, 0xd6a7u, 0x11d8u, 0xb9fd000bdbd1f198uL)
    }
}

interface IWTSVirtualChannelImpl {
    fun Write(cbSize: UInt, pBuffer: COpaquePointer?, pReserved: COpaquePointer?): Int
    fun Close(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1230207u, 0xd6a7u, 0x11d8u, 0xb9fd000bdbd1f198uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa1230207u, 0xd6a7u, 0x11d8u, 0xb9fd000bdbd1f198uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWTSVirtualChannelImpl).Write(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWTSVirtualChannelImpl).Close() } },
            ))
        }
    }
}

private fun abiIWTSVirtualChannelCallback_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWTSVirtualChannelCallback_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWTSVirtualChannelCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnDataReceived(cbSize: UInt, pBuffer: CPointer<*>?): Int = checkHresult(abiIWTSVirtualChannelCallback_3(ptr, cbSize, pBuffer))
    fun OnDataReceived(cbSize: UInt, pBuffer: CValuesRef<*>?): Int = memScoped { OnDataReceived(cbSize, pBuffer?.getPointer(this)) }
    fun OnClose(): Int = checkHresult(abiIWTSVirtualChannelCallback_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1230204u, 0xd6a7u, 0x11d8u, 0xb9fd000bdbd1f198uL)
    }
}

interface IWTSVirtualChannelCallbackImpl {
    fun OnDataReceived(cbSize: UInt, pBuffer: COpaquePointer?): Int
    fun OnClose(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1230204u, 0xd6a7u, 0x11d8u, 0xb9fd000bdbd1f198uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa1230204u, 0xd6a7u, 0x11d8u, 0xb9fd000bdbd1f198uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWTSVirtualChannelCallbackImpl).OnDataReceived(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWTSVirtualChannelCallbackImpl).OnClose() } },
            ))
        }
    }
}

private fun abiIWTSVirtualChannelManager_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

open class IWTSVirtualChannelManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateListener(pszChannelName: CPointer<*>?, uFlags: UInt, pListenerCallback: CPointer<*>?, ppListener: CPointer<*>?): Int = checkHresult(abiIWTSVirtualChannelManager_3(ptr, pszChannelName, uFlags, pListenerCallback, ppListener))
    fun CreateListener(pszChannelName: CValuesRef<*>?, uFlags: UInt, pListenerCallback: CValuesRef<*>?, ppListener: CValuesRef<*>?): Int = memScoped { CreateListener(pszChannelName?.getPointer(this), uFlags, pListenerCallback?.getPointer(this), ppListener?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1230205u, 0xd6a7u, 0x11d8u, 0xb9fd000bdbd1f198uL)
    }
}

interface IWTSVirtualChannelManagerImpl {
    fun CreateListener(pszChannelName: COpaquePointer?, uFlags: UInt, pListenerCallback: COpaquePointer?, ppListener: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1230205u, 0xd6a7u, 0x11d8u, 0xb9fd000bdbd1f198uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa1230205u, 0xd6a7u, 0x11d8u, 0xb9fd000bdbd1f198uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWTSVirtualChannelManagerImpl).CreateListener(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIWTSWindowChangedCallback_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWTSWindowChangedCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun WindowChanged(windowInfo: CPointer<*>?): Int = checkHresult(abiIWTSWindowChangedCallback_3(ptr, windowInfo))
    fun WindowChanged(windowInfo: CValuesRef<*>?): Int = memScoped { WindowChanged(windowInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe8a47fd3u, 0x1af6u, 0x4d7fu, 0x8e15515ccae1c00cuL)
    }
}

interface IWTSWindowChangedCallbackImpl {
    fun WindowChanged(windowInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe8a47fd3u, 0x1af6u, 0x4d7fu, 0x8e15515ccae1c00cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe8a47fd3u, 0x1af6u, 0x4d7fu, 0x8e15515ccae1c00cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWTSWindowChangedCallbackImpl).WindowChanged(a0) } },
            ))
        }
    }
}

private fun abiIWTSWindowInfoService_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWTSWindowInfoService_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWTSWindowInfoService_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWTSWindowInfoService_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWTSWindowInfoService_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWTSWindowInfoService(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetWindowInfo(remoteHwnd: CPointer<*>?, windowInfo: CPointer<*>?): Int = checkHresult(abiIWTSWindowInfoService_3(ptr, remoteHwnd, windowInfo))
    fun GetWindowInfo(remoteHwnd: CValuesRef<*>?, windowInfo: CValuesRef<*>?): Int = memScoped { GetWindowInfo(remoteHwnd?.getPointer(this), windowInfo?.getPointer(this)) }
    fun GetRdpClientProcessId(processId: CPointer<*>?): Int = checkHresult(abiIWTSWindowInfoService_4(ptr, processId))
    fun GetRdpClientProcessId(processId: CValuesRef<*>?): Int = memScoped { GetRdpClientProcessId(processId?.getPointer(this)) }
    fun GetRdpSessionType(sessionType: CPointer<*>?): Int = checkHresult(abiIWTSWindowInfoService_5(ptr, sessionType))
    fun GetRdpSessionType(sessionType: CValuesRef<*>?): Int = memScoped { GetRdpSessionType(sessionType?.getPointer(this)) }
    fun SubscribeWindowChanged(remoteHwnd: CPointer<*>?, windowChanged: CPointer<*>?): Int = checkHresult(abiIWTSWindowInfoService_6(ptr, remoteHwnd, windowChanged))
    fun SubscribeWindowChanged(remoteHwnd: CValuesRef<*>?, windowChanged: CValuesRef<*>?): Int = memScoped { SubscribeWindowChanged(remoteHwnd?.getPointer(this), windowChanged?.getPointer(this)) }
    fun UnsubscribeWindowChanged(remoteHwnd: CPointer<*>?, windowChanged: CPointer<*>?): Int = checkHresult(abiIWTSWindowInfoService_7(ptr, remoteHwnd, windowChanged))
    fun UnsubscribeWindowChanged(remoteHwnd: CValuesRef<*>?, windowChanged: CValuesRef<*>?): Int = memScoped { UnsubscribeWindowChanged(remoteHwnd?.getPointer(this), windowChanged?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2a002c7bu, 0x120u, 0x4d04u, 0xbfb13c73110c8581uL)
    }
}

interface IWTSWindowInfoServiceImpl {
    fun GetWindowInfo(remoteHwnd: COpaquePointer?, windowInfo: COpaquePointer?): Int
    fun GetRdpClientProcessId(processId: COpaquePointer?): Int
    fun GetRdpSessionType(sessionType: COpaquePointer?): Int
    fun SubscribeWindowChanged(remoteHwnd: COpaquePointer?, windowChanged: COpaquePointer?): Int
    fun UnsubscribeWindowChanged(remoteHwnd: COpaquePointer?, windowChanged: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2a002c7bu, 0x120u, 0x4d04u, 0xbfb13c73110c8581uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2a002c7bu, 0x120u, 0x4d04u, 0xbfb13c73110c8581uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWTSWindowInfoServiceImpl).GetWindowInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWTSWindowInfoServiceImpl).GetRdpClientProcessId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWTSWindowInfoServiceImpl).GetRdpSessionType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWTSWindowInfoServiceImpl).SubscribeWindowChanged(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWTSWindowInfoServiceImpl).UnsubscribeWindowChanged(a0, a1) } },
            ))
        }
    }
}

private fun abiIWorkspace_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWorkspace_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWorkspace_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWorkspace(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetWorkspaceNames(psaWkspNames: CPointer<*>?): Int = checkHresult(abiIWorkspace_3(ptr, psaWkspNames))
    fun GetWorkspaceNames(psaWkspNames: CValuesRef<*>?): Int = memScoped { GetWorkspaceNames(psaWkspNames?.getPointer(this)) }
    fun StartRemoteApplication(bstrWorkspaceId: CPointer<*>?, psaParams: CPointer<*>?): Int = checkHresult(abiIWorkspace_4(ptr, bstrWorkspaceId, psaParams))
    fun StartRemoteApplication(bstrWorkspaceId: CValuesRef<*>?, psaParams: CValuesRef<*>?): Int = memScoped { StartRemoteApplication(bstrWorkspaceId?.getPointer(this), psaParams?.getPointer(this)) }
    fun GetProcessId(pulProcessId: CPointer<*>?): Int = checkHresult(abiIWorkspace_5(ptr, pulProcessId))
    fun GetProcessId(pulProcessId: CValuesRef<*>?): Int = memScoped { GetProcessId(pulProcessId?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb922bbb8u, 0x4c55u, 0x4feau, 0x8496beb0b44285e5uL)
    }
}

interface IWorkspaceImpl {
    fun GetWorkspaceNames(psaWkspNames: COpaquePointer?): Int
    fun StartRemoteApplication(bstrWorkspaceId: COpaquePointer?, psaParams: COpaquePointer?): Int
    fun GetProcessId(pulProcessId: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb922bbb8u, 0x4c55u, 0x4feau, 0x8496beb0b44285e5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb922bbb8u, 0x4c55u, 0x4feau, 0x8496beb0b44285e5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWorkspaceImpl).GetWorkspaceNames(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWorkspaceImpl).StartRemoteApplication(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWorkspaceImpl).GetProcessId(a0) } },
            ))
        }
    }
}

private fun abiIWorkspace2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Short, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), address(a4), address(a5))

open class IWorkspace2(ptr: COpaquePointer) : IWorkspace(ptr) {
    fun StartRemoteApplicationEx(bstrWorkspaceId: CPointer<*>?, bstrRequestingAppId: CPointer<*>?, bstrRequestingAppFamilyName: CPointer<*>?, bLaunchIntoImmersiveClient: Short, bstrImmersiveClientActivationContext: CPointer<*>?, psaParams: CPointer<*>?): Int = checkHresult(abiIWorkspace2_6(ptr, bstrWorkspaceId, bstrRequestingAppId, bstrRequestingAppFamilyName, bLaunchIntoImmersiveClient, bstrImmersiveClientActivationContext, psaParams))
    fun StartRemoteApplicationEx(bstrWorkspaceId: CValuesRef<*>?, bstrRequestingAppId: CValuesRef<*>?, bstrRequestingAppFamilyName: CValuesRef<*>?, bLaunchIntoImmersiveClient: Short, bstrImmersiveClientActivationContext: CValuesRef<*>?, psaParams: CValuesRef<*>?): Int = memScoped { StartRemoteApplicationEx(bstrWorkspaceId?.getPointer(this), bstrRequestingAppId?.getPointer(this), bstrRequestingAppFamilyName?.getPointer(this), bLaunchIntoImmersiveClient, bstrImmersiveClientActivationContext?.getPointer(this), psaParams?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96d8d7cfu, 0x783eu, 0x4286u, 0x834cebc0e95f783cuL)
    }
}

interface IWorkspace2Impl : IWorkspaceImpl {
    fun StartRemoteApplicationEx(bstrWorkspaceId: COpaquePointer?, bstrRequestingAppId: COpaquePointer?, bstrRequestingAppFamilyName: COpaquePointer?, bLaunchIntoImmersiveClient: Short, bstrImmersiveClientActivationContext: COpaquePointer?, psaParams: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96d8d7cfu, 0x783eu, 0x4286u, 0x834cebc0e95f783cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x96d8d7cfu, 0x783eu, 0x4286u, 0x834cebc0e95f783cuL), guidOf(0xb922bbb8u, 0x4c55u, 0x4feau, 0x8496beb0b44285e5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWorkspace2Impl).GetWorkspaceNames(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWorkspace2Impl).StartRemoteApplication(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWorkspace2Impl).GetProcessId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Short, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IWorkspace2Impl).StartRemoteApplicationEx(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiIWorkspace3_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: UInt, a4: CValue<platform.windows.RECT>, a5: CPointer<*>?): Int = memScoped { method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3.toInt(), byValue(a4.getPointer(this), sizeOf<platform.windows.RECT>()), address(a5)) }

private fun abiIWorkspace3_8(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong(), address(a2))

open class IWorkspace3(ptr: COpaquePointer) : IWorkspace2(ptr) {
    fun GetClaimsToken2(bstrClaimsHint: CPointer<*>?, bstrUserHint: CPointer<*>?, claimCookie: UInt, hwndCredUiParent: UInt, rectCredUiParent: CValue<platform.windows.RECT>, pbstrAccessToken: CPointer<*>?): Int = checkHresult(abiIWorkspace3_7(ptr, bstrClaimsHint, bstrUserHint, claimCookie, hwndCredUiParent, rectCredUiParent, pbstrAccessToken))
    fun GetClaimsToken2(bstrClaimsHint: CValuesRef<*>?, bstrUserHint: CValuesRef<*>?, claimCookie: UInt, hwndCredUiParent: UInt, rectCredUiParent: CValue<platform.windows.RECT>, pbstrAccessToken: CValuesRef<*>?): Int = memScoped { GetClaimsToken2(bstrClaimsHint?.getPointer(this), bstrUserHint?.getPointer(this), claimCookie, hwndCredUiParent, rectCredUiParent, pbstrAccessToken?.getPointer(this)) }
    fun SetClaimsToken(bstrAccessToken: CPointer<*>?, ullAccessTokenExpiration: ULong, bstrRefreshToken: CPointer<*>?): Int = checkHresult(abiIWorkspace3_8(ptr, bstrAccessToken, ullAccessTokenExpiration, bstrRefreshToken))
    fun SetClaimsToken(bstrAccessToken: CValuesRef<*>?, ullAccessTokenExpiration: ULong, bstrRefreshToken: CValuesRef<*>?): Int = memScoped { SetClaimsToken(bstrAccessToken?.getPointer(this), ullAccessTokenExpiration, bstrRefreshToken?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1becbe4au, 0xd654u, 0x423bu, 0xafebbe8d532c13c6uL)
    }
}

interface IWorkspace3Impl : IWorkspace2Impl {
    fun SetClaimsToken(bstrAccessToken: COpaquePointer?, ullAccessTokenExpiration: ULong, bstrRefreshToken: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1becbe4au, 0xd654u, 0x423bu, 0xafebbe8d532c13c6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1becbe4au, 0xd654u, 0x423bu, 0xafebbe8d532c13c6uL), guidOf(0x96d8d7cfu, 0x783eu, 0x4286u, 0x834cebc0e95f783cuL), guidOf(0xb922bbb8u, 0x4c55u, 0x4feau, 0x8496beb0b44285e5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWorkspace3Impl).GetWorkspaceNames(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWorkspace3Impl).StartRemoteApplication(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWorkspace3Impl).GetProcessId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Short, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IWorkspace3Impl).StartRemoteApplicationEx(a0, a1, a2, a3, a4, a5) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: COpaquePointer? -> implemented(self) { (it as IWorkspace3Impl).SetClaimsToken(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWorkspaceClientExt_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWorkspaceClientExt_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWorkspaceClientExt_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWorkspaceClientExt(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetResourceId(bstrWorkspaceId: CPointer<*>?): Int = checkHresult(abiIWorkspaceClientExt_3(ptr, bstrWorkspaceId))
    fun GetResourceId(bstrWorkspaceId: CValuesRef<*>?): Int = memScoped { GetResourceId(bstrWorkspaceId?.getPointer(this)) }
    fun GetResourceDisplayName(bstrWorkspaceDisplayName: CPointer<*>?): Int = checkHresult(abiIWorkspaceClientExt_4(ptr, bstrWorkspaceDisplayName))
    fun GetResourceDisplayName(bstrWorkspaceDisplayName: CValuesRef<*>?): Int = memScoped { GetResourceDisplayName(bstrWorkspaceDisplayName?.getPointer(this)) }
    fun IssueDisconnect(): Int = checkHresult(abiIWorkspaceClientExt_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x12b952f4u, 0x41cau, 0x4f21u, 0xa829a6d07d9a16e5uL)
    }
}

interface IWorkspaceClientExtImpl {
    fun GetResourceId(bstrWorkspaceId: COpaquePointer?): Int
    fun GetResourceDisplayName(bstrWorkspaceDisplayName: COpaquePointer?): Int
    fun IssueDisconnect(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x12b952f4u, 0x41cau, 0x4f21u, 0xa829a6d07d9a16e5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x12b952f4u, 0x41cau, 0x4f21u, 0xa829a6d07d9a16e5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWorkspaceClientExtImpl).GetResourceId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWorkspaceClientExtImpl).GetResourceDisplayName(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWorkspaceClientExtImpl).IssueDisconnect() } },
            ))
        }
    }
}

private fun abiIWorkspaceRegistration_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWorkspaceRegistration_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IWorkspaceRegistration(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddResource(pUnk: CPointer<*>?, pdwCookie: CPointer<*>?): Int = checkHresult(abiIWorkspaceRegistration_3(ptr, pUnk, pdwCookie))
    fun AddResource(pUnk: CValuesRef<*>?, pdwCookie: CValuesRef<*>?): Int = memScoped { AddResource(pUnk?.getPointer(this), pdwCookie?.getPointer(this)) }
    fun RemoveResource(dwCookieConnection: UInt): Int = checkHresult(abiIWorkspaceRegistration_4(ptr, dwCookieConnection))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb922bbb8u, 0x4c55u, 0x4feau, 0x8496beb0b44285e6uL)
    }
}

interface IWorkspaceRegistrationImpl {
    fun AddResource(pUnk: COpaquePointer?, pdwCookie: COpaquePointer?): Int
    fun RemoveResource(dwCookieConnection: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb922bbb8u, 0x4c55u, 0x4feau, 0x8496beb0b44285e6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb922bbb8u, 0x4c55u, 0x4feau, 0x8496beb0b44285e6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWorkspaceRegistrationImpl).AddResource(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWorkspaceRegistrationImpl).RemoveResource(a0) } },
            ))
        }
    }
}

private fun abiIWorkspaceRegistration2_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CValue<GUID>): Int = memScoped { method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), byValue(a3.getPointer(this), sizeOf<GUID>())) }

private fun abiIWorkspaceRegistration2_6(self: COpaquePointer?, a0: UInt, a1: CValue<GUID>): Int = memScoped { method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), byValue(a1.getPointer(this), sizeOf<GUID>())) }

open class IWorkspaceRegistration2(ptr: COpaquePointer) : IWorkspaceRegistration(ptr) {
    fun AddResourceEx(pUnk: CPointer<*>?, bstrEventLogUploadAddress: CPointer<*>?, pdwCookie: CPointer<*>?, correlationId: CValue<GUID>): Int = checkHresult(abiIWorkspaceRegistration2_5(ptr, pUnk, bstrEventLogUploadAddress, pdwCookie, correlationId))
    fun AddResourceEx(pUnk: CValuesRef<*>?, bstrEventLogUploadAddress: CValuesRef<*>?, pdwCookie: CValuesRef<*>?, correlationId: CValue<GUID>): Int = memScoped { AddResourceEx(pUnk?.getPointer(this), bstrEventLogUploadAddress?.getPointer(this), pdwCookie?.getPointer(this), correlationId) }
    fun RemoveResourceEx(dwCookieConnection: UInt, correlationId: CValue<GUID>): Int = checkHresult(abiIWorkspaceRegistration2_6(ptr, dwCookieConnection, correlationId))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcf59f654u, 0x39bbu, 0x44d8u, 0x94d04635728957e9uL)
    }
}

interface IWorkspaceRegistration2Impl : IWorkspaceRegistrationImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcf59f654u, 0x39bbu, 0x44d8u, 0x94d04635728957e9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcf59f654u, 0x39bbu, 0x44d8u, 0x94d04635728957e9uL), guidOf(0xb922bbb8u, 0x4c55u, 0x4feau, 0x8496beb0b44285e6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWorkspaceRegistration2Impl).AddResource(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWorkspaceRegistration2Impl).RemoveResource(a0) } },
                null,
                null,
            ))
        }
    }
}

private fun abiIWorkspaceReportMessage_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWorkspaceReportMessage_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4))

private fun abiIWorkspaceReportMessage_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt())

open class IWorkspaceReportMessage(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun RegisterErrorLogMessage(bstrMessage: CPointer<*>?): Int = checkHresult(abiIWorkspaceReportMessage_3(ptr, bstrMessage))
    fun RegisterErrorLogMessage(bstrMessage: CValuesRef<*>?): Int = memScoped { RegisterErrorLogMessage(bstrMessage?.getPointer(this)) }
    fun IsErrorMessageRegistered(bstrWkspId: CPointer<*>?, dwErrorType: UInt, bstrErrorMessageType: CPointer<*>?, dwErrorCode: UInt, pfErrorExist: CPointer<*>?): Int = checkHresult(abiIWorkspaceReportMessage_4(ptr, bstrWkspId, dwErrorType, bstrErrorMessageType, dwErrorCode, pfErrorExist))
    fun IsErrorMessageRegistered(bstrWkspId: CValuesRef<*>?, dwErrorType: UInt, bstrErrorMessageType: CValuesRef<*>?, dwErrorCode: UInt, pfErrorExist: CValuesRef<*>?): Int = memScoped { IsErrorMessageRegistered(bstrWkspId?.getPointer(this), dwErrorType, bstrErrorMessageType?.getPointer(this), dwErrorCode, pfErrorExist?.getPointer(this)) }
    fun RegisterErrorEvent(bstrWkspId: CPointer<*>?, dwErrorType: UInt, bstrErrorMessageType: CPointer<*>?, dwErrorCode: UInt): Int = checkHresult(abiIWorkspaceReportMessage_5(ptr, bstrWkspId, dwErrorType, bstrErrorMessageType, dwErrorCode))
    fun RegisterErrorEvent(bstrWkspId: CValuesRef<*>?, dwErrorType: UInt, bstrErrorMessageType: CValuesRef<*>?, dwErrorCode: UInt): Int = memScoped { RegisterErrorEvent(bstrWkspId?.getPointer(this), dwErrorType, bstrErrorMessageType?.getPointer(this), dwErrorCode) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa7c06739u, 0x500fu, 0x4e8cu, 0x99a82bd6955899ebuL)
    }
}

interface IWorkspaceReportMessageImpl {
    fun RegisterErrorLogMessage(bstrMessage: COpaquePointer?): Int
    fun IsErrorMessageRegistered(bstrWkspId: COpaquePointer?, dwErrorType: UInt, bstrErrorMessageType: COpaquePointer?, dwErrorCode: UInt, pfErrorExist: COpaquePointer?): Int
    fun RegisterErrorEvent(bstrWkspId: COpaquePointer?, dwErrorType: UInt, bstrErrorMessageType: COpaquePointer?, dwErrorCode: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa7c06739u, 0x500fu, 0x4e8cu, 0x99a82bd6955899ebuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa7c06739u, 0x500fu, 0x4e8cu, 0x99a82bd6955899ebuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWorkspaceReportMessageImpl).RegisterErrorLogMessage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWorkspaceReportMessageImpl).IsErrorMessageRegistered(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IWorkspaceReportMessageImpl).RegisterErrorEvent(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIWorkspaceResTypeRegistry_7(self: COpaquePointer?, a0: Short, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWorkspaceResTypeRegistry_8(self: COpaquePointer?, a0: Short, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWorkspaceResTypeRegistry_9(self: COpaquePointer?, a0: Short, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWorkspaceResTypeRegistry_10(self: COpaquePointer?, a0: Short, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWorkspaceResTypeRegistry_11(self: COpaquePointer?, a0: Short, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class IWorkspaceResTypeRegistry(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun AddResourceType(fMachineWide: Short, bstrFileExtension: CPointer<*>?, bstrLauncher: CPointer<*>?): Int = checkHresult(abiIWorkspaceResTypeRegistry_7(ptr, fMachineWide, bstrFileExtension, bstrLauncher))
    fun AddResourceType(fMachineWide: Short, bstrFileExtension: CValuesRef<*>?, bstrLauncher: CValuesRef<*>?): Int = memScoped { AddResourceType(fMachineWide, bstrFileExtension?.getPointer(this), bstrLauncher?.getPointer(this)) }
    fun DeleteResourceType(fMachineWide: Short, bstrFileExtension: CPointer<*>?): Int = checkHresult(abiIWorkspaceResTypeRegistry_8(ptr, fMachineWide, bstrFileExtension))
    fun DeleteResourceType(fMachineWide: Short, bstrFileExtension: CValuesRef<*>?): Int = memScoped { DeleteResourceType(fMachineWide, bstrFileExtension?.getPointer(this)) }
    fun GetRegisteredFileExtensions(fMachineWide: Short, psaFileExtensions: CPointer<*>?): Int = checkHresult(abiIWorkspaceResTypeRegistry_9(ptr, fMachineWide, psaFileExtensions))
    fun GetRegisteredFileExtensions(fMachineWide: Short, psaFileExtensions: CValuesRef<*>?): Int = memScoped { GetRegisteredFileExtensions(fMachineWide, psaFileExtensions?.getPointer(this)) }
    fun GetResourceTypeInfo(fMachineWide: Short, bstrFileExtension: CPointer<*>?, pbstrLauncher: CPointer<*>?): Int = checkHresult(abiIWorkspaceResTypeRegistry_10(ptr, fMachineWide, bstrFileExtension, pbstrLauncher))
    fun GetResourceTypeInfo(fMachineWide: Short, bstrFileExtension: CValuesRef<*>?, pbstrLauncher: CValuesRef<*>?): Int = memScoped { GetResourceTypeInfo(fMachineWide, bstrFileExtension?.getPointer(this), pbstrLauncher?.getPointer(this)) }
    fun ModifyResourceType(fMachineWide: Short, bstrFileExtension: CPointer<*>?, bstrLauncher: CPointer<*>?): Int = checkHresult(abiIWorkspaceResTypeRegistry_11(ptr, fMachineWide, bstrFileExtension, bstrLauncher))
    fun ModifyResourceType(fMachineWide: Short, bstrFileExtension: CValuesRef<*>?, bstrLauncher: CValuesRef<*>?): Int = memScoped { ModifyResourceType(fMachineWide, bstrFileExtension?.getPointer(this), bstrLauncher?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1d428c79u, 0x6e2eu, 0x4351u, 0xa361c0401a03a0bauL)
    }
}

interface IWorkspaceResTypeRegistryImpl : windows.win32.system.com.IDispatchImpl {
    fun AddResourceType(fMachineWide: Short, bstrFileExtension: COpaquePointer?, bstrLauncher: COpaquePointer?): Int
    fun DeleteResourceType(fMachineWide: Short, bstrFileExtension: COpaquePointer?): Int
    fun GetRegisteredFileExtensions(fMachineWide: Short, psaFileExtensions: COpaquePointer?): Int
    fun GetResourceTypeInfo(fMachineWide: Short, bstrFileExtension: COpaquePointer?, pbstrLauncher: COpaquePointer?): Int
    fun ModifyResourceType(fMachineWide: Short, bstrFileExtension: COpaquePointer?, bstrLauncher: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1d428c79u, 0x6e2eu, 0x4351u, 0xa361c0401a03a0bauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1d428c79u, 0x6e2eu, 0x4351u, 0xa361c0401a03a0bauL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWorkspaceResTypeRegistryImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWorkspaceResTypeRegistryImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWorkspaceResTypeRegistryImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWorkspaceResTypeRegistryImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWorkspaceResTypeRegistryImpl).AddResourceType(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: COpaquePointer? -> implemented(self) { (it as IWorkspaceResTypeRegistryImpl).DeleteResourceType(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: COpaquePointer? -> implemented(self) { (it as IWorkspaceResTypeRegistryImpl).GetRegisteredFileExtensions(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWorkspaceResTypeRegistryImpl).GetResourceTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWorkspaceResTypeRegistryImpl).ModifyResourceType(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWorkspaceScriptable_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWorkspaceScriptable_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: Int, a5: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4, a5)

private fun abiIWorkspaceScriptable_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Short, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIWorkspaceScriptable_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWorkspaceScriptable_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWorkspaceScriptable_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWorkspaceScriptable_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWorkspaceScriptable(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun DisconnectWorkspace(bstrWorkspaceId: CPointer<*>?): Int = checkHresult(abiIWorkspaceScriptable_7(ptr, bstrWorkspaceId))
    fun DisconnectWorkspace(bstrWorkspaceId: CValuesRef<*>?): Int = memScoped { DisconnectWorkspace(bstrWorkspaceId?.getPointer(this)) }
    fun StartWorkspace(bstrWorkspaceId: CPointer<*>?, bstrUserName: CPointer<*>?, bstrPassword: CPointer<*>?, bstrWorkspaceParams: CPointer<*>?, lTimeout: Int, lFlags: Int): Int = checkHresult(abiIWorkspaceScriptable_8(ptr, bstrWorkspaceId, bstrUserName, bstrPassword, bstrWorkspaceParams, lTimeout, lFlags))
    fun StartWorkspace(bstrWorkspaceId: CValuesRef<*>?, bstrUserName: CValuesRef<*>?, bstrPassword: CValuesRef<*>?, bstrWorkspaceParams: CValuesRef<*>?, lTimeout: Int, lFlags: Int): Int = memScoped { StartWorkspace(bstrWorkspaceId?.getPointer(this), bstrUserName?.getPointer(this), bstrPassword?.getPointer(this), bstrWorkspaceParams?.getPointer(this), lTimeout, lFlags) }
    fun IsWorkspaceCredentialSpecified(bstrWorkspaceId: CPointer<*>?, bCountUnauthenticatedCredentials: Short, pbCredExist: CPointer<*>?): Int = checkHresult(abiIWorkspaceScriptable_9(ptr, bstrWorkspaceId, bCountUnauthenticatedCredentials, pbCredExist))
    fun IsWorkspaceCredentialSpecified(bstrWorkspaceId: CValuesRef<*>?, bCountUnauthenticatedCredentials: Short, pbCredExist: CValuesRef<*>?): Int = memScoped { IsWorkspaceCredentialSpecified(bstrWorkspaceId?.getPointer(this), bCountUnauthenticatedCredentials, pbCredExist?.getPointer(this)) }
    fun IsWorkspaceSSOEnabled(pbSSOEnabled: CPointer<*>?): Int = checkHresult(abiIWorkspaceScriptable_10(ptr, pbSSOEnabled))
    fun IsWorkspaceSSOEnabled(pbSSOEnabled: CValuesRef<*>?): Int = memScoped { IsWorkspaceSSOEnabled(pbSSOEnabled?.getPointer(this)) }
    fun ClearWorkspaceCredential(bstrWorkspaceId: CPointer<*>?): Int = checkHresult(abiIWorkspaceScriptable_11(ptr, bstrWorkspaceId))
    fun ClearWorkspaceCredential(bstrWorkspaceId: CValuesRef<*>?): Int = memScoped { ClearWorkspaceCredential(bstrWorkspaceId?.getPointer(this)) }
    fun OnAuthenticated(bstrWorkspaceId: CPointer<*>?, bstrUserName: CPointer<*>?): Int = checkHresult(abiIWorkspaceScriptable_12(ptr, bstrWorkspaceId, bstrUserName))
    fun OnAuthenticated(bstrWorkspaceId: CValuesRef<*>?, bstrUserName: CValuesRef<*>?): Int = memScoped { OnAuthenticated(bstrWorkspaceId?.getPointer(this), bstrUserName?.getPointer(this)) }
    fun DisconnectWorkspaceByFriendlyName(bstrWorkspaceFriendlyName: CPointer<*>?): Int = checkHresult(abiIWorkspaceScriptable_13(ptr, bstrWorkspaceFriendlyName))
    fun DisconnectWorkspaceByFriendlyName(bstrWorkspaceFriendlyName: CValuesRef<*>?): Int = memScoped { DisconnectWorkspaceByFriendlyName(bstrWorkspaceFriendlyName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xefea49a2u, 0xdda5u, 0x429du, 0x8f42b23b92c4c347uL)
    }
}

interface IWorkspaceScriptableImpl : windows.win32.system.com.IDispatchImpl {
    fun DisconnectWorkspace(bstrWorkspaceId: COpaquePointer?): Int
    fun StartWorkspace(bstrWorkspaceId: COpaquePointer?, bstrUserName: COpaquePointer?, bstrPassword: COpaquePointer?, bstrWorkspaceParams: COpaquePointer?, lTimeout: Int, lFlags: Int): Int
    fun IsWorkspaceCredentialSpecified(bstrWorkspaceId: COpaquePointer?, bCountUnauthenticatedCredentials: Short, pbCredExist: COpaquePointer?): Int
    fun IsWorkspaceSSOEnabled(pbSSOEnabled: COpaquePointer?): Int
    fun ClearWorkspaceCredential(bstrWorkspaceId: COpaquePointer?): Int
    fun OnAuthenticated(bstrWorkspaceId: COpaquePointer?, bstrUserName: COpaquePointer?): Int
    fun DisconnectWorkspaceByFriendlyName(bstrWorkspaceFriendlyName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xefea49a2u, 0xdda5u, 0x429du, 0x8f42b23b92c4c347uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xefea49a2u, 0xdda5u, 0x429du, 0x8f42b23b92c4c347uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWorkspaceScriptableImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWorkspaceScriptableImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWorkspaceScriptableImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWorkspaceScriptableImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWorkspaceScriptableImpl).DisconnectWorkspace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: Int, a5: Int -> implemented(self) { (it as IWorkspaceScriptableImpl).StartWorkspace(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short, a2: COpaquePointer? -> implemented(self) { (it as IWorkspaceScriptableImpl).IsWorkspaceCredentialSpecified(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWorkspaceScriptableImpl).IsWorkspaceSSOEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWorkspaceScriptableImpl).ClearWorkspaceCredential(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWorkspaceScriptableImpl).OnAuthenticated(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWorkspaceScriptableImpl).DisconnectWorkspaceByFriendlyName(a0) } },
            ))
        }
    }
}

private fun abiIWorkspaceScriptable2_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: Int, a8: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5), address(a6), a7, a8)

private fun abiIWorkspaceScriptable2_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWorkspaceScriptable2(ptr: COpaquePointer) : IWorkspaceScriptable(ptr) {
    fun StartWorkspaceEx(bstrWorkspaceId: CPointer<*>?, bstrWorkspaceFriendlyName: CPointer<*>?, bstrRedirectorName: CPointer<*>?, bstrUserName: CPointer<*>?, bstrPassword: CPointer<*>?, bstrAppContainer: CPointer<*>?, bstrWorkspaceParams: CPointer<*>?, lTimeout: Int, lFlags: Int): Int = checkHresult(abiIWorkspaceScriptable2_14(ptr, bstrWorkspaceId, bstrWorkspaceFriendlyName, bstrRedirectorName, bstrUserName, bstrPassword, bstrAppContainer, bstrWorkspaceParams, lTimeout, lFlags))
    fun StartWorkspaceEx(bstrWorkspaceId: CValuesRef<*>?, bstrWorkspaceFriendlyName: CValuesRef<*>?, bstrRedirectorName: CValuesRef<*>?, bstrUserName: CValuesRef<*>?, bstrPassword: CValuesRef<*>?, bstrAppContainer: CValuesRef<*>?, bstrWorkspaceParams: CValuesRef<*>?, lTimeout: Int, lFlags: Int): Int = memScoped { StartWorkspaceEx(bstrWorkspaceId?.getPointer(this), bstrWorkspaceFriendlyName?.getPointer(this), bstrRedirectorName?.getPointer(this), bstrUserName?.getPointer(this), bstrPassword?.getPointer(this), bstrAppContainer?.getPointer(this), bstrWorkspaceParams?.getPointer(this), lTimeout, lFlags) }
    fun ResourceDismissed(bstrWorkspaceId: CPointer<*>?, bstrWorkspaceFriendlyName: CPointer<*>?): Int = checkHresult(abiIWorkspaceScriptable2_15(ptr, bstrWorkspaceId, bstrWorkspaceFriendlyName))
    fun ResourceDismissed(bstrWorkspaceId: CValuesRef<*>?, bstrWorkspaceFriendlyName: CValuesRef<*>?): Int = memScoped { ResourceDismissed(bstrWorkspaceId?.getPointer(this), bstrWorkspaceFriendlyName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xefea49a2u, 0xdda5u, 0x429du, 0x8f42b33ba2c4c348uL)
    }
}

interface IWorkspaceScriptable2Impl : IWorkspaceScriptableImpl {
    fun StartWorkspaceEx(bstrWorkspaceId: COpaquePointer?, bstrWorkspaceFriendlyName: COpaquePointer?, bstrRedirectorName: COpaquePointer?, bstrUserName: COpaquePointer?, bstrPassword: COpaquePointer?, bstrAppContainer: COpaquePointer?, bstrWorkspaceParams: COpaquePointer?, lTimeout: Int, lFlags: Int): Int
    fun ResourceDismissed(bstrWorkspaceId: COpaquePointer?, bstrWorkspaceFriendlyName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xefea49a2u, 0xdda5u, 0x429du, 0x8f42b33ba2c4c348uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xefea49a2u, 0xdda5u, 0x429du, 0x8f42b33ba2c4c348uL), guidOf(0xefea49a2u, 0xdda5u, 0x429du, 0x8f42b23b92c4c347uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWorkspaceScriptable2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWorkspaceScriptable2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWorkspaceScriptable2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWorkspaceScriptable2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWorkspaceScriptable2Impl).DisconnectWorkspace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: Int, a5: Int -> implemented(self) { (it as IWorkspaceScriptable2Impl).StartWorkspace(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short, a2: COpaquePointer? -> implemented(self) { (it as IWorkspaceScriptable2Impl).IsWorkspaceCredentialSpecified(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWorkspaceScriptable2Impl).IsWorkspaceSSOEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWorkspaceScriptable2Impl).ClearWorkspaceCredential(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWorkspaceScriptable2Impl).OnAuthenticated(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWorkspaceScriptable2Impl).DisconnectWorkspaceByFriendlyName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: Int, a8: Int -> implemented(self) { (it as IWorkspaceScriptable2Impl).StartWorkspaceEx(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWorkspaceScriptable2Impl).ResourceDismissed(a0, a1) } },
            ))
        }
    }
}

private fun abiIWorkspaceScriptable3_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: Int, a8: Int, a9: CPointer<*>?, a10: CValue<GUID>): Int = memScoped { method(self, 16).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5), address(a6), a7, a8, address(a9), byValue(a10.getPointer(this), sizeOf<GUID>())) }

open class IWorkspaceScriptable3(ptr: COpaquePointer) : IWorkspaceScriptable2(ptr) {
    fun StartWorkspaceEx2(bstrWorkspaceId: CPointer<*>?, bstrWorkspaceFriendlyName: CPointer<*>?, bstrRedirectorName: CPointer<*>?, bstrUserName: CPointer<*>?, bstrPassword: CPointer<*>?, bstrAppContainer: CPointer<*>?, bstrWorkspaceParams: CPointer<*>?, lTimeout: Int, lFlags: Int, bstrEventLogUploadAddress: CPointer<*>?, correlationId: CValue<GUID>): Int = checkHresult(abiIWorkspaceScriptable3_16(ptr, bstrWorkspaceId, bstrWorkspaceFriendlyName, bstrRedirectorName, bstrUserName, bstrPassword, bstrAppContainer, bstrWorkspaceParams, lTimeout, lFlags, bstrEventLogUploadAddress, correlationId))
    fun StartWorkspaceEx2(bstrWorkspaceId: CValuesRef<*>?, bstrWorkspaceFriendlyName: CValuesRef<*>?, bstrRedirectorName: CValuesRef<*>?, bstrUserName: CValuesRef<*>?, bstrPassword: CValuesRef<*>?, bstrAppContainer: CValuesRef<*>?, bstrWorkspaceParams: CValuesRef<*>?, lTimeout: Int, lFlags: Int, bstrEventLogUploadAddress: CValuesRef<*>?, correlationId: CValue<GUID>): Int = memScoped { StartWorkspaceEx2(bstrWorkspaceId?.getPointer(this), bstrWorkspaceFriendlyName?.getPointer(this), bstrRedirectorName?.getPointer(this), bstrUserName?.getPointer(this), bstrPassword?.getPointer(this), bstrAppContainer?.getPointer(this), bstrWorkspaceParams?.getPointer(this), lTimeout, lFlags, bstrEventLogUploadAddress?.getPointer(this), correlationId) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x531e6512u, 0x2cbfu, 0x4bd2u, 0x80a5d90a71636a9auL)
    }
}

interface IWorkspaceScriptable3Impl : IWorkspaceScriptable2Impl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x531e6512u, 0x2cbfu, 0x4bd2u, 0x80a5d90a71636a9auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x531e6512u, 0x2cbfu, 0x4bd2u, 0x80a5d90a71636a9auL), guidOf(0xefea49a2u, 0xdda5u, 0x429du, 0x8f42b33ba2c4c348uL), guidOf(0xefea49a2u, 0xdda5u, 0x429du, 0x8f42b23b92c4c347uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWorkspaceScriptable3Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWorkspaceScriptable3Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWorkspaceScriptable3Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWorkspaceScriptable3Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWorkspaceScriptable3Impl).DisconnectWorkspace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: Int, a5: Int -> implemented(self) { (it as IWorkspaceScriptable3Impl).StartWorkspace(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short, a2: COpaquePointer? -> implemented(self) { (it as IWorkspaceScriptable3Impl).IsWorkspaceCredentialSpecified(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWorkspaceScriptable3Impl).IsWorkspaceSSOEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWorkspaceScriptable3Impl).ClearWorkspaceCredential(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWorkspaceScriptable3Impl).OnAuthenticated(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWorkspaceScriptable3Impl).DisconnectWorkspaceByFriendlyName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: Int, a8: Int -> implemented(self) { (it as IWorkspaceScriptable3Impl).StartWorkspaceEx(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWorkspaceScriptable3Impl).ResourceDismissed(a0, a1) } },
                null,
            ))
        }
    }
}

private fun abiItsPubPlugin_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiItsPubPlugin_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiItsPubPlugin_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiItsPubPlugin_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiItsPubPlugin_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiItsPubPlugin_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

open class ItsPubPlugin(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetResourceList(userID: CPointer<*>?, pceAppListSize: CPointer<*>?, resourceList: CPointer<*>?): Int = checkHresult(abiItsPubPlugin_3(ptr, userID, pceAppListSize, resourceList))
    fun GetResourceList(userID: CValuesRef<*>?, pceAppListSize: CValuesRef<*>?, resourceList: CValuesRef<*>?): Int = memScoped { GetResourceList(userID?.getPointer(this), pceAppListSize?.getPointer(this), resourceList?.getPointer(this)) }
    fun GetResource(alias: CPointer<*>?, flags: Int, resource: CPointer<*>?): Int = checkHresult(abiItsPubPlugin_4(ptr, alias, flags, resource))
    fun GetResource(alias: CValuesRef<*>?, flags: Int, resource: CValuesRef<*>?): Int = memScoped { GetResource(alias?.getPointer(this), flags, resource?.getPointer(this)) }
    fun GetCacheLastUpdateTime(lastUpdateTime: CPointer<*>?): Int = checkHresult(abiItsPubPlugin_5(ptr, lastUpdateTime))
    fun GetCacheLastUpdateTime(lastUpdateTime: CValuesRef<*>?): Int = memScoped { GetCacheLastUpdateTime(lastUpdateTime?.getPointer(this)) }
    fun get_pluginName(pVal: CPointer<*>?): Int = checkHresult(abiItsPubPlugin_6(ptr, pVal))
    fun get_pluginName(pVal: CValuesRef<*>?): Int = memScoped { get_pluginName(pVal?.getPointer(this)) }
    fun get_pluginVersion(pVal: CPointer<*>?): Int = checkHresult(abiItsPubPlugin_7(ptr, pVal))
    fun get_pluginVersion(pVal: CValuesRef<*>?): Int = memScoped { get_pluginVersion(pVal?.getPointer(this)) }
    fun ResolveResource(resourceType: CPointer<*>?, resourceLocation: CPointer<*>?, endPointName: CPointer<*>?, userID: CPointer<*>?, alias: CPointer<*>?): Int = checkHresult(abiItsPubPlugin_8(ptr, resourceType, resourceLocation, endPointName, userID, alias))
    fun ResolveResource(resourceType: CValuesRef<*>?, resourceLocation: CValuesRef<*>?, endPointName: CValuesRef<*>?, userID: CValuesRef<*>?, alias: CValuesRef<*>?): Int = memScoped { ResolveResource(resourceType?.getPointer(this), resourceLocation?.getPointer(this), endPointName?.getPointer(this), userID?.getPointer(this), alias?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x70c04b05u, 0xf347u, 0x412bu, 0x822f36c99c54ca45uL)
    }
}

interface ItsPubPluginImpl {
    fun GetResourceList(userID: COpaquePointer?, pceAppListSize: COpaquePointer?, resourceList: COpaquePointer?): Int
    fun GetResource(alias: COpaquePointer?, flags: Int, resource: COpaquePointer?): Int
    fun GetCacheLastUpdateTime(lastUpdateTime: COpaquePointer?): Int
    fun get_pluginName(pVal: COpaquePointer?): Int
    fun get_pluginVersion(pVal: COpaquePointer?): Int
    fun ResolveResource(resourceType: COpaquePointer?, resourceLocation: COpaquePointer?, endPointName: COpaquePointer?, userID: COpaquePointer?, alias: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x70c04b05u, 0xf347u, 0x412bu, 0x822f36c99c54ca45uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x70c04b05u, 0xf347u, 0x412bu, 0x822f36c99c54ca45uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ItsPubPluginImpl).GetResourceList(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ItsPubPluginImpl).GetResource(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ItsPubPluginImpl).GetCacheLastUpdateTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ItsPubPluginImpl).get_pluginName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ItsPubPluginImpl).get_pluginVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ItsPubPluginImpl).ResolveResource(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiItsPubPlugin2_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiItsPubPlugin2_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiItsPubPlugin2_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), address(a4))

private fun abiItsPubPlugin2_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class ItsPubPlugin2(ptr: COpaquePointer) : ItsPubPlugin(ptr) {
    fun GetResource2List(userID: CPointer<*>?, pceAppListSize: CPointer<*>?, resourceList: CPointer<*>?): Int = checkHresult(abiItsPubPlugin2_9(ptr, userID, pceAppListSize, resourceList))
    fun GetResource2List(userID: CValuesRef<*>?, pceAppListSize: CValuesRef<*>?, resourceList: CValuesRef<*>?): Int = memScoped { GetResource2List(userID?.getPointer(this), pceAppListSize?.getPointer(this), resourceList?.getPointer(this)) }
    fun GetResource2(alias: CPointer<*>?, flags: Int, resource: CPointer<*>?): Int = checkHresult(abiItsPubPlugin2_10(ptr, alias, flags, resource))
    fun GetResource2(alias: CValuesRef<*>?, flags: Int, resource: CValuesRef<*>?): Int = memScoped { GetResource2(alias?.getPointer(this), flags, resource?.getPointer(this)) }
    fun ResolvePersonalDesktop(userId: CPointer<*>?, poolId: CPointer<*>?, ePdResolutionType: Int, pPdAssignmentType: CPointer<*>?, endPointName: CPointer<*>?): Int = checkHresult(abiItsPubPlugin2_11(ptr, userId, poolId, ePdResolutionType, pPdAssignmentType, endPointName))
    fun ResolvePersonalDesktop(userId: CValuesRef<*>?, poolId: CValuesRef<*>?, ePdResolutionType: Int, pPdAssignmentType: CValuesRef<*>?, endPointName: CValuesRef<*>?): Int = memScoped { ResolvePersonalDesktop(userId?.getPointer(this), poolId?.getPointer(this), ePdResolutionType, pPdAssignmentType?.getPointer(this), endPointName?.getPointer(this)) }
    fun DeletePersonalDesktopAssignment(userId: CPointer<*>?, poolId: CPointer<*>?, endpointName: CPointer<*>?): Int = checkHresult(abiItsPubPlugin2_12(ptr, userId, poolId, endpointName))
    fun DeletePersonalDesktopAssignment(userId: CValuesRef<*>?, poolId: CValuesRef<*>?, endpointName: CValuesRef<*>?): Int = memScoped { DeletePersonalDesktopAssignment(userId?.getPointer(this), poolId?.getPointer(this), endpointName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfa4ce418u, 0xaad7u, 0x4ec6u, 0xbad10a321ba465d5uL)
    }
}

interface ItsPubPlugin2Impl : ItsPubPluginImpl {
    fun GetResource2List(userID: COpaquePointer?, pceAppListSize: COpaquePointer?, resourceList: COpaquePointer?): Int
    fun GetResource2(alias: COpaquePointer?, flags: Int, resource: COpaquePointer?): Int
    fun ResolvePersonalDesktop(userId: COpaquePointer?, poolId: COpaquePointer?, ePdResolutionType: Int, pPdAssignmentType: COpaquePointer?, endPointName: COpaquePointer?): Int
    fun DeletePersonalDesktopAssignment(userId: COpaquePointer?, poolId: COpaquePointer?, endpointName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfa4ce418u, 0xaad7u, 0x4ec6u, 0xbad10a321ba465d5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfa4ce418u, 0xaad7u, 0x4ec6u, 0xbad10a321ba465d5uL), guidOf(0x70c04b05u, 0xf347u, 0x412bu, 0x822f36c99c54ca45uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ItsPubPlugin2Impl).GetResourceList(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ItsPubPlugin2Impl).GetResource(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ItsPubPlugin2Impl).GetCacheLastUpdateTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ItsPubPlugin2Impl).get_pluginName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ItsPubPlugin2Impl).get_pluginVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ItsPubPlugin2Impl).ResolveResource(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ItsPubPlugin2Impl).GetResource2List(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ItsPubPlugin2Impl).GetResource2(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ItsPubPlugin2Impl).ResolvePersonalDesktop(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ItsPubPlugin2Impl).DeletePersonalDesktopAssignment(a0, a1, a2) } },
            ))
        }
    }
}

typealias KeyCombinationType = Int

const val KeyCombinationHome: Int = 0

const val KeyCombinationLeft: Int = 1

const val KeyCombinationUp: Int = 2

const val KeyCombinationRight: Int = 3

const val KeyCombinationDown: Int = 4

const val KeyCombinationScroll: Int = 5

typealias PLUGIN_TYPE = Int

const val UNKNOWN_PLUGIN: Int = 0

const val POLICY_PLUGIN: Int = 1

const val RESOURCE_PLUGIN: Int = 2

const val LOAD_BALANCING_PLUGIN: Int = 4

const val PLACEMENT_PLUGIN: Int = 8

const val ORCHESTRATION_PLUGIN: Int = 16

const val PROVISIONING_PLUGIN: Int = 32

const val TASK_PLUGIN: Int = 64

class PRODUCT_INFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(260, 1)

    val CompanyName: CPointer<ByteVar> get() = arrayMemberAt(0L)
    val ProductID: CPointer<ByteVar> get() = arrayMemberAt(256L)
}

class PRODUCT_INFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(520, 2)

    val CompanyName: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val ProductID: CPointer<UShortVar> get() = arrayMemberAt(512L)
}

typealias PasswordEncodingType = Int

const val PasswordEncodingUTF8: Int = 0

const val PasswordEncodingUTF16LE: Int = 1

const val PasswordEncodingUTF16BE: Int = 2

typealias PolicyAttributeType = Int

const val EnableAllRedirections: Int = 0

const val DisableAllRedirections: Int = 1

const val DriveRedirectionDisabled: Int = 2

const val PrinterRedirectionDisabled: Int = 3

const val PortRedirectionDisabled: Int = 4

const val ClipboardRedirectionDisabled: Int = 5

const val PnpRedirectionDisabled: Int = 6

const val AllowOnlySDRServers: Int = 7

typealias RDV_TASK_STATUS = Int

const val RDV_TASK_STATUS_UNKNOWN: Int = 0

const val RDV_TASK_STATUS_SEARCHING: Int = 1

const val RDV_TASK_STATUS_DOWNLOADING: Int = 2

const val RDV_TASK_STATUS_APPLYING: Int = 3

const val RDV_TASK_STATUS_REBOOTING: Int = 4

const val RDV_TASK_STATUS_REBOOTED: Int = 5

const val RDV_TASK_STATUS_SUCCESS: Int = 6

const val RDV_TASK_STATUS_FAILED: Int = 7

const val RDV_TASK_STATUS_TIMEOUT: Int = 8

typealias RD_FARM_TYPE = Int

const val RD_FARM_RDSH: Int = 0

const val RD_FARM_TEMP_VM: Int = 1

const val RD_FARM_MANUAL_PERSONAL_VM: Int = 2

const val RD_FARM_AUTO_PERSONAL_VM: Int = 3

const val RD_FARM_MANUAL_PERSONAL_RDSH: Int = 4

const val RD_FARM_AUTO_PERSONAL_RDSH: Int = 5

const val RD_FARM_TYPE_UNKNOWN: Int = -1

class RFX_GFX_MONITOR_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 1)

    var left: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var top: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var right: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var bottom: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var physicalWidth: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var physicalHeight: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var orientation: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var primary: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
}

class RFX_GFX_MSG_CLIENT_DESKTOP_INFO_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    val channelHdr: RFX_GFX_MSG_HEADER get() = memberAt(0L)
}

class RFX_GFX_MSG_CLIENT_DESKTOP_INFO_RESPONSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(588, 1)

    val channelHdr: RFX_GFX_MSG_HEADER get() = memberAt(0L)
    var reserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var monitorCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val MonitorData: CPointer<RFX_GFX_MONITOR_INFO> get() = arrayMemberAt(12L)
    val clientUniqueId: CPointer<UShortVar> get() = arrayMemberAt(524L)
}

class RFX_GFX_MSG_DESKTOP_CONFIG_CHANGE_CONFIRM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    val channelHdr: RFX_GFX_MSG_HEADER get() = memberAt(0L)
}

class RFX_GFX_MSG_DESKTOP_CONFIG_CHANGE_NOTIFY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    val channelHdr: RFX_GFX_MSG_HEADER get() = memberAt(0L)
    var ulWidth: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ulHeight: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ulBpp: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class RFX_GFX_MSG_DESKTOP_INPUT_RESET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 1)

    val channelHdr: RFX_GFX_MSG_HEADER get() = memberAt(0L)
    var ulWidth: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ulHeight: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class RFX_GFX_MSG_DESKTOP_RESEND_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    val channelHdr: RFX_GFX_MSG_HEADER get() = memberAt(0L)
    val RedrawRect: RFX_GFX_RECT get() = memberAt(4L)
}

class RFX_GFX_MSG_DISCONNECT_NOTIFY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 1)

    val channelHdr: RFX_GFX_MSG_HEADER get() = memberAt(0L)
    var DisconnectReason: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class RFX_GFX_MSG_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var uMSGType: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var cbSize: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

class RFX_GFX_MSG_RDP_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(5, 1)

    val channelHdr: RFX_GFX_MSG_HEADER get() = memberAt(0L)
    val rdpData: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class RFX_GFX_RECT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    var left: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var top: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var right: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var bottom: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
}

typealias RdpSessionType = Int

const val Desktop: Int = 0

const val RemoteApp: Int = 1

typealias RemoteActionType = Int

const val RemoteActionCharms: Int = 0

const val RemoteActionAppbar: Int = 1

const val RemoteActionSnap: Int = 2

const val RemoteActionStartScreen: Int = 3

const val RemoteActionAppSwitch: Int = 4

typealias SESSION_TIMEOUT_ACTION_TYPE = Int

const val SESSION_TIMEOUT_ACTION_DISCONNECT: Int = 0

const val SESSION_TIMEOUT_ACTION_SILENT_REAUTH: Int = 1

typealias SnapshotEncodingType = Int

const val SnapshotEncodingDataUri: Int = 0

typealias SnapshotFormatType = Int

const val SnapshotFormatPng: Int = 0

const val SnapshotFormatJpeg: Int = 1

const val SnapshotFormatBmp: Int = 2

typealias TARGET_CHANGE_TYPE = Int

const val TARGET_CHANGE_UNSPEC: Int = 1

const val TARGET_EXTERNALIP_CHANGED: Int = 2

const val TARGET_INTERNALIP_CHANGED: Int = 4

const val TARGET_JOINED: Int = 8

const val TARGET_REMOVED: Int = 16

const val TARGET_STATE_CHANGED: Int = 32

const val TARGET_IDLE: Int = 64

const val TARGET_PENDING: Int = 128

const val TARGET_INUSE: Int = 256

const val TARGET_PATCH_STATE_CHANGED: Int = 512

const val TARGET_FARM_MEMBERSHIP_CHANGED: Int = 1024

typealias TARGET_OWNER = Int

const val OWNER_UNKNOWN: Int = 0

const val OWNER_MS_TS_PLUGIN: Int = 1

const val OWNER_MS_VM_PLUGIN: Int = 2

typealias TARGET_PATCH_STATE = Int

const val TARGET_PATCH_UNKNOWN: Int = 0

const val TARGET_PATCH_NOT_STARTED: Int = 1

const val TARGET_PATCH_IN_PROGRESS: Int = 2

const val TARGET_PATCH_COMPLETED: Int = 3

const val TARGET_PATCH_FAILED: Int = 4

typealias TARGET_STATE = Int

const val TARGET_UNKNOWN: Int = 1

const val TARGET_INITIALIZING: Int = 2

const val TARGET_RUNNING: Int = 3

const val TARGET_DOWN: Int = 4

const val TARGET_HIBERNATED: Int = 5

const val TARGET_CHECKED_OUT: Int = 6

const val TARGET_STOPPED: Int = 7

const val TARGET_INVALID: Int = 8

const val TARGET_STARTING: Int = 9

const val TARGET_STOPPING: Int = 10

const val TARGET_MAXSTATE: Int = 11

typealias TARGET_TYPE = Int

const val UNKNOWN: Int = 0

const val FARM: Int = 1

const val NONFARM: Int = 2

typealias TSPUB_PLUGIN_PD_ASSIGNMENT_TYPE = Int

const val TSPUB_PLUGIN_PD_ASSIGNMENT_NEW: Int = 0

const val TSPUB_PLUGIN_PD_ASSIGNMENT_EXISTING: Int = 1

typealias TSPUB_PLUGIN_PD_RESOLUTION_TYPE = Int

const val TSPUB_PLUGIN_PD_QUERY_OR_CREATE: Int = 0

const val TSPUB_PLUGIN_PD_QUERY_EXISTING: Int = 1

typealias TSSB_NOTIFICATION_TYPE = Int

const val TSSB_NOTIFY_INVALID: Int = 0

const val TSSB_NOTIFY_TARGET_CHANGE: Int = 1

const val TSSB_NOTIFY_SESSION_CHANGE: Int = 2

const val TSSB_NOTIFY_CONNECTION_REQUEST_CHANGE: Int = 4

typealias TSSD_AddrV46Type = Int

const val TSSD_ADDR_UNDEFINED: Int = 0

const val TSSD_ADDR_IPv4: Int = 4

const val TSSD_ADDR_IPv6: Int = 6

class TSSD_ConnectionPoint(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    val ServerAddressB: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var AddressType: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var PortNumber: UShort
        get() = memberAt<UShortVar>(20L).value
        set(value) {
            memberAt<UShortVar>(20L).value = value
        }
    var AddressScope: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

typealias TSSESSION_STATE = Int

const val STATE_INVALID: Int = -1

const val STATE_ACTIVE: Int = 0

const val STATE_CONNECTED: Int = 1

const val STATE_CONNECTQUERY: Int = 2

const val STATE_SHADOW: Int = 3

const val STATE_DISCONNECTED: Int = 4

const val STATE_IDLE: Int = 5

const val STATE_LISTEN: Int = 6

const val STATE_RESET: Int = 7

const val STATE_DOWN: Int = 8

const val STATE_INIT: Int = 9

const val STATE_MAX: Int = 10

val TSUserExInterfaces: CValue<GUID> get() = guidOf(0x910dd01u, 0xdf8cu, 0x11d1u, 0xae2700c04fa35813uL)

typealias TS_SB_SORT_BY = Int

const val TS_SB_SORT_BY_NONE: Int = 0

const val TS_SB_SORT_BY_NAME: Int = 1

const val TS_SB_SORT_BY_PROP: Int = 2

typealias VM_HOST_NOTIFY_STATUS = Int

const val VM_HOST_STATUS_INIT_PENDING: Int = 0

const val VM_HOST_STATUS_INIT_IN_PROGRESS: Int = 1

const val VM_HOST_STATUS_INIT_COMPLETE: Int = 2

const val VM_HOST_STATUS_INIT_FAILED: Int = 3

class VM_NOTIFY_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(512, 2)

    val VmName: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val VmHost: CPointer<UShortVar> get() = arrayMemberAt(256L)
}

class VM_NOTIFY_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwNumEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ppVmEntries: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias VM_NOTIFY_STATUS = Int

const val VM_NOTIFY_STATUS_PENDING: Int = 0

const val VM_NOTIFY_STATUS_IN_PROGRESS: Int = 1

const val VM_NOTIFY_STATUS_COMPLETE: Int = 2

const val VM_NOTIFY_STATUS_FAILED: Int = 3

const val VM_NOTIFY_STATUS_CANCELED: Int = 4

class VM_PATCH_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwNumEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pVmNames: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WRDS_CONNECTION_SETTING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(3760, 8)

    val WRdsConnectionSettings1: WRDS_CONNECTION_SETTINGS_1 get() = memberAt(0L)
}

class WRDS_CONNECTION_SETTINGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(3768, 8)

    var WRdsConnectionSettingLevel: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val WRdsConnectionSetting: WRDS_CONNECTION_SETTING get() = memberAt(8L)
}

class WRDS_CONNECTION_SETTINGS_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(3760, 8)

    var fInheritInitialProgram: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var fInheritColorDepth: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var fHideTitleBar: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var fInheritAutoLogon: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var fMaximizeShell: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var fDisablePNP: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var fPasswordIsScPin: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var fPromptForPassword: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    var fDisableCpm: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var fDisableCdm: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
    var fDisableCcm: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    var fDisableLPT: UByte
        get() = memberAt<UByteVar>(11L).value
        set(value) {
            memberAt<UByteVar>(11L).value = value
        }
    var fDisableClip: UByte
        get() = memberAt<UByteVar>(12L).value
        set(value) {
            memberAt<UByteVar>(12L).value = value
        }
    var fResetBroken: UByte
        get() = memberAt<UByteVar>(13L).value
        set(value) {
            memberAt<UByteVar>(13L).value = value
        }
    var fDisableEncryption: UByte
        get() = memberAt<UByteVar>(14L).value
        set(value) {
            memberAt<UByteVar>(14L).value = value
        }
    var fDisableAutoReconnect: UByte
        get() = memberAt<UByteVar>(15L).value
        set(value) {
            memberAt<UByteVar>(15L).value = value
        }
    var fDisableCtrlAltDel: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var fDoubleClickDetect: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
    var fEnableWindowsKey: UByte
        get() = memberAt<UByteVar>(18L).value
        set(value) {
            memberAt<UByteVar>(18L).value = value
        }
    var fUsingSavedCreds: UByte
        get() = memberAt<UByteVar>(19L).value
        set(value) {
            memberAt<UByteVar>(19L).value = value
        }
    var fMouse: UByte
        get() = memberAt<UByteVar>(20L).value
        set(value) {
            memberAt<UByteVar>(20L).value = value
        }
    var fNoAudioPlayback: UByte
        get() = memberAt<UByteVar>(21L).value
        set(value) {
            memberAt<UByteVar>(21L).value = value
        }
    var fRemoteConsoleAudio: UByte
        get() = memberAt<UByteVar>(22L).value
        set(value) {
            memberAt<UByteVar>(22L).value = value
        }
    var EncryptionLevel: UByte
        get() = memberAt<UByteVar>(23L).value
        set(value) {
            memberAt<UByteVar>(23L).value = value
        }
    var ColorDepth: UShort
        get() = memberAt<UShortVar>(24L).value
        set(value) {
            memberAt<UShortVar>(24L).value = value
        }
    var ProtocolType: UShort
        get() = memberAt<UShortVar>(26L).value
        set(value) {
            memberAt<UShortVar>(26L).value = value
        }
    var HRes: UShort
        get() = memberAt<UShortVar>(28L).value
        set(value) {
            memberAt<UShortVar>(28L).value = value
        }
    var VRes: UShort
        get() = memberAt<UShortVar>(30L).value
        set(value) {
            memberAt<UShortVar>(30L).value = value
        }
    var ClientProductId: UShort
        get() = memberAt<UShortVar>(32L).value
        set(value) {
            memberAt<UShortVar>(32L).value = value
        }
    var OutBufCountHost: UShort
        get() = memberAt<UShortVar>(34L).value
        set(value) {
            memberAt<UShortVar>(34L).value = value
        }
    var OutBufCountClient: UShort
        get() = memberAt<UShortVar>(36L).value
        set(value) {
            memberAt<UShortVar>(36L).value = value
        }
    var OutBufLength: UShort
        get() = memberAt<UShortVar>(38L).value
        set(value) {
            memberAt<UShortVar>(38L).value = value
        }
    var KeyboardLayout: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var MaxConnectionTime: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var MaxDisconnectionTime: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var MaxIdleTime: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var PerformanceFlags: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var KeyboardType: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var KeyboardSubType: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var KeyboardFunctionKey: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var ActiveInputLocale: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var SerialNumber: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var ClientAddressFamily: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var ClientBuildNumber: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var ClientSessionId: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    val WorkDirectory: CPointer<UShortVar> get() = arrayMemberAt(92L)
    val InitialProgram: CPointer<UShortVar> get() = arrayMemberAt(606L)
    val UserName: CPointer<UShortVar> get() = arrayMemberAt(1120L)
    val Domain: CPointer<UShortVar> get() = arrayMemberAt(1632L)
    val Password: CPointer<UShortVar> get() = arrayMemberAt(2144L)
    val ProtocolName: CPointer<UShortVar> get() = arrayMemberAt(2656L)
    val DisplayDriverName: CPointer<UShortVar> get() = arrayMemberAt(2674L)
    val DisplayDeviceName: CPointer<UShortVar> get() = arrayMemberAt(2692L)
    val imeFileName: CPointer<UShortVar> get() = arrayMemberAt(2732L)
    val AudioDriverName: CPointer<UShortVar> get() = arrayMemberAt(2798L)
    val ClientName: CPointer<UShortVar> get() = arrayMemberAt(2816L)
    val ClientAddress: CPointer<UShortVar> get() = arrayMemberAt(2858L)
    val ClientDirectory: CPointer<UShortVar> get() = arrayMemberAt(2920L)
    val ClientDigProductId: CPointer<UShortVar> get() = arrayMemberAt(3434L)
    val ClientSockAddress: WTS_SOCKADDR get() = memberAt(3500L)
    val ClientTimeZone: WTS_TIME_ZONE_INFORMATION get() = memberAt(3532L)
    val WRdsListenerSettings: WRDS_LISTENER_SETTINGS get() = memberAt(3704L)
    val EventLogActivityId: GUID get() = memberAt(3728L)
    var ContextSize: UInt
        get() = memberAt<UIntVar>(3744L).value
        set(value) {
            memberAt<UIntVar>(3744L).value = value
        }
    var ContextData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(3752L).value
        set(value) {
            memberAt<COpaquePointerVar>(3752L).value = value
        }
}

typealias WRDS_CONNECTION_SETTING_LEVEL = Int

const val WRDS_CONNECTION_SETTING_LEVEL_INVALID: Int = 0

const val WRDS_CONNECTION_SETTING_LEVEL_1: Int = 1

class WRDS_DYNAMIC_TIME_ZONE_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(432, 4)

    var Bias: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val StandardName: CPointer<UShortVar> get() = arrayMemberAt(4L)
    val StandardDate: WTS_SYSTEMTIME get() = memberAt(68L)
    var StandardBias: Int
        get() = memberAt<IntVar>(84L).value
        set(value) {
            memberAt<IntVar>(84L).value = value
        }
    val DaylightName: CPointer<UShortVar> get() = arrayMemberAt(88L)
    val DaylightDate: WTS_SYSTEMTIME get() = memberAt(152L)
    var DaylightBias: Int
        get() = memberAt<IntVar>(168L).value
        set(value) {
            memberAt<IntVar>(168L).value = value
        }
    val TimeZoneKeyName: CPointer<UShortVar> get() = arrayMemberAt(172L)
    var DynamicDaylightTimeDisabled: UShort
        get() = memberAt<UShortVar>(428L).value
        set(value) {
            memberAt<UShortVar>(428L).value = value
        }
}

class WRDS_LISTENER_SETTING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    val WRdsListenerSettings1: WRDS_LISTENER_SETTINGS_1 get() = memberAt(0L)
}

class WRDS_LISTENER_SETTINGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var WRdsListenerSettingLevel: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val WRdsListenerSetting: WRDS_LISTENER_SETTING get() = memberAt(8L)
}

class WRDS_LISTENER_SETTINGS_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var MaxProtocolListenerConnectionCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SecurityDescriptorSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pSecurityDescriptor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias WRDS_LISTENER_SETTING_LEVEL = Int

const val WRDS_LISTENER_SETTING_LEVEL_INVALID: Int = 0

const val WRDS_LISTENER_SETTING_LEVEL_1: Int = 1

class WRDS_SETTING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(124, 4)

    val WRdsSettings1: WRDS_SETTINGS_1 get() = memberAt(0L)
}

class WRDS_SETTINGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(132, 4)

    var WRdsSettingType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var WRdsSettingLevel: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val WRdsSetting: WRDS_SETTING get() = memberAt(8L)
}

class WRDS_SETTINGS_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(124, 4)

    var WRdsDisableClipStatus: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var WRdsDisableClipValue: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var WRdsDisableLPTStatus: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var WRdsDisableLPTValue: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var WRdsDisableCcmStatus: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var WRdsDisableCcmValue: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var WRdsDisableCdmStatus: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var WRdsDisableCdmValue: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var WRdsDisableCpmStatus: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var WRdsDisableCpmValue: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var WRdsDisablePnpStatus: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var WRdsDisablePnpValue: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var WRdsEncryptionLevelStatus: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var WRdsEncryptionValue: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var WRdsColorDepthStatus: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var WRdsColorDepthValue: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var WRdsDisableAutoReconnecetStatus: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
    var WRdsDisableAutoReconnecetValue: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var WRdsDisableEncryptionStatus: Int
        get() = memberAt<IntVar>(72L).value
        set(value) {
            memberAt<IntVar>(72L).value = value
        }
    var WRdsDisableEncryptionValue: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var WRdsResetBrokenStatus: Int
        get() = memberAt<IntVar>(80L).value
        set(value) {
            memberAt<IntVar>(80L).value = value
        }
    var WRdsResetBrokenValue: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var WRdsMaxIdleTimeStatus: Int
        get() = memberAt<IntVar>(88L).value
        set(value) {
            memberAt<IntVar>(88L).value = value
        }
    var WRdsMaxIdleTimeValue: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var WRdsMaxDisconnectTimeStatus: Int
        get() = memberAt<IntVar>(96L).value
        set(value) {
            memberAt<IntVar>(96L).value = value
        }
    var WRdsMaxDisconnectTimeValue: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    var WRdsMaxConnectTimeStatus: Int
        get() = memberAt<IntVar>(104L).value
        set(value) {
            memberAt<IntVar>(104L).value = value
        }
    var WRdsMaxConnectTimeValue: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var WRdsKeepAliveStatus: Int
        get() = memberAt<IntVar>(112L).value
        set(value) {
            memberAt<IntVar>(112L).value = value
        }
    var WRdsKeepAliveStartValue: UByte
        get() = memberAt<UByteVar>(116L).value
        set(value) {
            memberAt<UByteVar>(116L).value = value
        }
    var WRdsKeepAliveIntervalValue: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
}

typealias WRDS_SETTING_LEVEL = Int

const val WRDS_SETTING_LEVEL_INVALID: Int = 0

const val WRDS_SETTING_LEVEL_1: Int = 1

typealias WRDS_SETTING_STATUS = Int

const val WRDS_SETTING_STATUS_NOTAPPLICABLE: Int = -1

const val WRDS_SETTING_STATUS_DISABLED: Int = 0

const val WRDS_SETTING_STATUS_ENABLED: Int = 1

const val WRDS_SETTING_STATUS_NOTCONFIGURED: Int = 2

typealias WRDS_SETTING_TYPE = Int

const val WRDS_SETTING_TYPE_INVALID: Int = 0

const val WRDS_SETTING_TYPE_MACHINE: Int = 1

const val WRDS_SETTING_TYPE_USER: Int = 2

const val WRDS_SETTING_TYPE_SAM: Int = 3

typealias WRdsGraphicsChannelType = Int

const val WRdsGraphicsChannelType_GuaranteedDelivery: Int = 0

const val WRdsGraphicsChannelType_BestEffortDelivery: Int = 1

class WTSCLIENTA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1200, 4)

    val ClientName: CPointer<ByteVar> get() = arrayMemberAt(0L)
    val Domain: CPointer<ByteVar> get() = arrayMemberAt(21L)
    val UserName: CPointer<ByteVar> get() = arrayMemberAt(39L)
    val WorkDirectory: CPointer<ByteVar> get() = arrayMemberAt(60L)
    val InitialProgram: CPointer<ByteVar> get() = arrayMemberAt(321L)
    var EncryptionLevel: UByte
        get() = memberAt<UByteVar>(582L).value
        set(value) {
            memberAt<UByteVar>(582L).value = value
        }
    var ClientAddressFamily: UInt
        get() = memberAt<UIntVar>(584L).value
        set(value) {
            memberAt<UIntVar>(584L).value = value
        }
    val ClientAddress: CPointer<UShortVar> get() = arrayMemberAt(588L)
    var HRes: UShort
        get() = memberAt<UShortVar>(650L).value
        set(value) {
            memberAt<UShortVar>(650L).value = value
        }
    var VRes: UShort
        get() = memberAt<UShortVar>(652L).value
        set(value) {
            memberAt<UShortVar>(652L).value = value
        }
    var ColorDepth: UShort
        get() = memberAt<UShortVar>(654L).value
        set(value) {
            memberAt<UShortVar>(654L).value = value
        }
    val ClientDirectory: CPointer<ByteVar> get() = arrayMemberAt(656L)
    var ClientBuildNumber: UInt
        get() = memberAt<UIntVar>(920L).value
        set(value) {
            memberAt<UIntVar>(920L).value = value
        }
    var ClientHardwareId: UInt
        get() = memberAt<UIntVar>(924L).value
        set(value) {
            memberAt<UIntVar>(924L).value = value
        }
    var ClientProductId: UShort
        get() = memberAt<UShortVar>(928L).value
        set(value) {
            memberAt<UShortVar>(928L).value = value
        }
    var OutBufCountHost: UShort
        get() = memberAt<UShortVar>(930L).value
        set(value) {
            memberAt<UShortVar>(930L).value = value
        }
    var OutBufCountClient: UShort
        get() = memberAt<UShortVar>(932L).value
        set(value) {
            memberAt<UShortVar>(932L).value = value
        }
    var OutBufLength: UShort
        get() = memberAt<UShortVar>(934L).value
        set(value) {
            memberAt<UShortVar>(934L).value = value
        }
    val DeviceId: CPointer<ByteVar> get() = arrayMemberAt(936L)
}

class WTSCLIENTW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2304, 4)

    val ClientName: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val Domain: CPointer<UShortVar> get() = arrayMemberAt(42L)
    val UserName: CPointer<UShortVar> get() = arrayMemberAt(78L)
    val WorkDirectory: CPointer<UShortVar> get() = arrayMemberAt(120L)
    val InitialProgram: CPointer<UShortVar> get() = arrayMemberAt(642L)
    var EncryptionLevel: UByte
        get() = memberAt<UByteVar>(1164L).value
        set(value) {
            memberAt<UByteVar>(1164L).value = value
        }
    var ClientAddressFamily: UInt
        get() = memberAt<UIntVar>(1168L).value
        set(value) {
            memberAt<UIntVar>(1168L).value = value
        }
    val ClientAddress: CPointer<UShortVar> get() = arrayMemberAt(1172L)
    var HRes: UShort
        get() = memberAt<UShortVar>(1234L).value
        set(value) {
            memberAt<UShortVar>(1234L).value = value
        }
    var VRes: UShort
        get() = memberAt<UShortVar>(1236L).value
        set(value) {
            memberAt<UShortVar>(1236L).value = value
        }
    var ColorDepth: UShort
        get() = memberAt<UShortVar>(1238L).value
        set(value) {
            memberAt<UShortVar>(1238L).value = value
        }
    val ClientDirectory: CPointer<UShortVar> get() = arrayMemberAt(1240L)
    var ClientBuildNumber: UInt
        get() = memberAt<UIntVar>(1764L).value
        set(value) {
            memberAt<UIntVar>(1764L).value = value
        }
    var ClientHardwareId: UInt
        get() = memberAt<UIntVar>(1768L).value
        set(value) {
            memberAt<UIntVar>(1768L).value = value
        }
    var ClientProductId: UShort
        get() = memberAt<UShortVar>(1772L).value
        set(value) {
            memberAt<UShortVar>(1772L).value = value
        }
    var OutBufCountHost: UShort
        get() = memberAt<UShortVar>(1774L).value
        set(value) {
            memberAt<UShortVar>(1774L).value = value
        }
    var OutBufCountClient: UShort
        get() = memberAt<UShortVar>(1776L).value
        set(value) {
            memberAt<UShortVar>(1776L).value = value
        }
    var OutBufLength: UShort
        get() = memberAt<UShortVar>(1778L).value
        set(value) {
            memberAt<UShortVar>(1778L).value = value
        }
    val DeviceId: CPointer<UShortVar> get() = arrayMemberAt(1780L)
}

class WTSCONFIGINFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(848, 4)

    var version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fConnectClientDrivesAtLogon: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var fConnectPrinterAtLogon: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var fDisablePrinterRedirection: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var fDisableDefaultMainClientPrinter: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ShadowSettings: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val LogonUserName: CPointer<ByteVar> get() = arrayMemberAt(24L)
    val LogonDomain: CPointer<ByteVar> get() = arrayMemberAt(45L)
    val WorkDirectory: CPointer<ByteVar> get() = arrayMemberAt(63L)
    val InitialProgram: CPointer<ByteVar> get() = arrayMemberAt(324L)
    val ApplicationName: CPointer<ByteVar> get() = arrayMemberAt(585L)
}

class WTSCONFIGINFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1668, 4)

    var version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fConnectClientDrivesAtLogon: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var fConnectPrinterAtLogon: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var fDisablePrinterRedirection: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var fDisableDefaultMainClientPrinter: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ShadowSettings: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val LogonUserName: CPointer<UShortVar> get() = arrayMemberAt(24L)
    val LogonDomain: CPointer<UShortVar> get() = arrayMemberAt(66L)
    val WorkDirectory: CPointer<UShortVar> get() = arrayMemberAt(102L)
    val InitialProgram: CPointer<UShortVar> get() = arrayMemberAt(624L)
    val ApplicationName: CPointer<UShortVar> get() = arrayMemberAt(1146L)
}

class WTSINFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(144, 8)

    var State: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var SessionId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var IncomingBytes: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var OutgoingBytes: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var IncomingFrames: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var OutgoingFrames: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var IncomingCompressedBytes: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var OutgoingCompressedBy: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    val WinStationName: CPointer<ByteVar> get() = arrayMemberAt(32L)
    val Domain: CPointer<ByteVar> get() = arrayMemberAt(64L)
    val UserName: CPointer<ByteVar> get() = arrayMemberAt(81L)
    var ConnectTime: Long
        get() = memberAt<LongVar>(104L).value
        set(value) {
            memberAt<LongVar>(104L).value = value
        }
    var DisconnectTime: Long
        get() = memberAt<LongVar>(112L).value
        set(value) {
            memberAt<LongVar>(112L).value = value
        }
    var LastInputTime: Long
        get() = memberAt<LongVar>(120L).value
        set(value) {
            memberAt<LongVar>(120L).value = value
        }
    var LogonTime: Long
        get() = memberAt<LongVar>(128L).value
        set(value) {
            memberAt<LongVar>(128L).value = value
        }
    var CurrentTime: Long
        get() = memberAt<LongVar>(136L).value
        set(value) {
            memberAt<LongVar>(136L).value = value
        }
}

class WTSINFOEXA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(160, 8)

    var Level: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Data: WTSINFOEX_LEVEL_A get() = memberAt(8L)
}

class WTSINFOEXW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(232, 8)

    var Level: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Data: WTSINFOEX_LEVEL_W get() = memberAt(8L)
}

class WTSINFOEX_LEVEL1_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(152, 8)

    var SessionId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SessionState: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var SessionFlags: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    val WinStationName: CPointer<ByteVar> get() = arrayMemberAt(12L)
    val UserName: CPointer<ByteVar> get() = arrayMemberAt(45L)
    val DomainName: CPointer<ByteVar> get() = arrayMemberAt(66L)
    var LogonTime: Long
        get() = memberAt<LongVar>(88L).value
        set(value) {
            memberAt<LongVar>(88L).value = value
        }
    var ConnectTime: Long
        get() = memberAt<LongVar>(96L).value
        set(value) {
            memberAt<LongVar>(96L).value = value
        }
    var DisconnectTime: Long
        get() = memberAt<LongVar>(104L).value
        set(value) {
            memberAt<LongVar>(104L).value = value
        }
    var LastInputTime: Long
        get() = memberAt<LongVar>(112L).value
        set(value) {
            memberAt<LongVar>(112L).value = value
        }
    var CurrentTime: Long
        get() = memberAt<LongVar>(120L).value
        set(value) {
            memberAt<LongVar>(120L).value = value
        }
    var IncomingBytes: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    var OutgoingBytes: UInt
        get() = memberAt<UIntVar>(132L).value
        set(value) {
            memberAt<UIntVar>(132L).value = value
        }
    var IncomingFrames: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    var OutgoingFrames: UInt
        get() = memberAt<UIntVar>(140L).value
        set(value) {
            memberAt<UIntVar>(140L).value = value
        }
    var IncomingCompressedBytes: UInt
        get() = memberAt<UIntVar>(144L).value
        set(value) {
            memberAt<UIntVar>(144L).value = value
        }
    var OutgoingCompressedBytes: UInt
        get() = memberAt<UIntVar>(148L).value
        set(value) {
            memberAt<UIntVar>(148L).value = value
        }
}

class WTSINFOEX_LEVEL1_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(224, 8)

    var SessionId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SessionState: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var SessionFlags: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    val WinStationName: CPointer<UShortVar> get() = arrayMemberAt(12L)
    val UserName: CPointer<UShortVar> get() = arrayMemberAt(78L)
    val DomainName: CPointer<UShortVar> get() = arrayMemberAt(120L)
    var LogonTime: Long
        get() = memberAt<LongVar>(160L).value
        set(value) {
            memberAt<LongVar>(160L).value = value
        }
    var ConnectTime: Long
        get() = memberAt<LongVar>(168L).value
        set(value) {
            memberAt<LongVar>(168L).value = value
        }
    var DisconnectTime: Long
        get() = memberAt<LongVar>(176L).value
        set(value) {
            memberAt<LongVar>(176L).value = value
        }
    var LastInputTime: Long
        get() = memberAt<LongVar>(184L).value
        set(value) {
            memberAt<LongVar>(184L).value = value
        }
    var CurrentTime: Long
        get() = memberAt<LongVar>(192L).value
        set(value) {
            memberAt<LongVar>(192L).value = value
        }
    var IncomingBytes: UInt
        get() = memberAt<UIntVar>(200L).value
        set(value) {
            memberAt<UIntVar>(200L).value = value
        }
    var OutgoingBytes: UInt
        get() = memberAt<UIntVar>(204L).value
        set(value) {
            memberAt<UIntVar>(204L).value = value
        }
    var IncomingFrames: UInt
        get() = memberAt<UIntVar>(208L).value
        set(value) {
            memberAt<UIntVar>(208L).value = value
        }
    var OutgoingFrames: UInt
        get() = memberAt<UIntVar>(212L).value
        set(value) {
            memberAt<UIntVar>(212L).value = value
        }
    var IncomingCompressedBytes: UInt
        get() = memberAt<UIntVar>(216L).value
        set(value) {
            memberAt<UIntVar>(216L).value = value
        }
    var OutgoingCompressedBytes: UInt
        get() = memberAt<UIntVar>(220L).value
        set(value) {
            memberAt<UIntVar>(220L).value = value
        }
}

class WTSINFOEX_LEVEL_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(152, 8)

    val WTSInfoExLevel1: WTSINFOEX_LEVEL1_A get() = memberAt(0L)
}

class WTSINFOEX_LEVEL_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(224, 8)

    val WTSInfoExLevel1: WTSINFOEX_LEVEL1_W get() = memberAt(0L)
}

class WTSINFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(216, 8)

    var State: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var SessionId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var IncomingBytes: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var OutgoingBytes: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var IncomingFrames: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var OutgoingFrames: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var IncomingCompressedBytes: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var OutgoingCompressedBytes: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    val WinStationName: CPointer<UShortVar> get() = arrayMemberAt(32L)
    val Domain: CPointer<UShortVar> get() = arrayMemberAt(96L)
    val UserName: CPointer<UShortVar> get() = arrayMemberAt(130L)
    var ConnectTime: Long
        get() = memberAt<LongVar>(176L).value
        set(value) {
            memberAt<LongVar>(176L).value = value
        }
    var DisconnectTime: Long
        get() = memberAt<LongVar>(184L).value
        set(value) {
            memberAt<LongVar>(184L).value = value
        }
    var LastInputTime: Long
        get() = memberAt<LongVar>(192L).value
        set(value) {
            memberAt<LongVar>(192L).value = value
        }
    var LogonTime: Long
        get() = memberAt<LongVar>(200L).value
        set(value) {
            memberAt<LongVar>(200L).value = value
        }
    var CurrentTime: Long
        get() = memberAt<LongVar>(208L).value
        set(value) {
            memberAt<LongVar>(208L).value = value
        }
}

class WTSLISTENERCONFIGA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(728, 4)

    var version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fEnableListener: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var MaxConnectionCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var fPromptForPassword: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var fInheritColorDepth: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ColorDepth: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var fInheritBrokenTimeoutSettings: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var BrokenTimeoutSettings: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var fDisablePrinterRedirection: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var fDisableDriveRedirection: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var fDisableComPortRedirection: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var fDisableLPTPortRedirection: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var fDisableClipboardRedirection: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var fDisableAudioRedirection: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var fDisablePNPRedirection: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var fDisableDefaultMainClientPrinter: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var LanAdapter: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var PortNumber: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var fInheritShadowSettings: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var ShadowSettings: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var TimeoutSettingsConnection: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var TimeoutSettingsDisconnection: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var TimeoutSettingsIdle: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var SecurityLayer: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var MinEncryptionLevel: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var UserAuthentication: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    val Comment: CPointer<ByteVar> get() = arrayMemberAt(104L)
    val LogonUserName: CPointer<ByteVar> get() = arrayMemberAt(165L)
    val LogonDomain: CPointer<ByteVar> get() = arrayMemberAt(186L)
    val WorkDirectory: CPointer<ByteVar> get() = arrayMemberAt(204L)
    val InitialProgram: CPointer<ByteVar> get() = arrayMemberAt(465L)
}

class WTSLISTENERCONFIGW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1348, 4)

    var version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fEnableListener: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var MaxConnectionCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var fPromptForPassword: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var fInheritColorDepth: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ColorDepth: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var fInheritBrokenTimeoutSettings: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var BrokenTimeoutSettings: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var fDisablePrinterRedirection: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var fDisableDriveRedirection: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var fDisableComPortRedirection: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var fDisableLPTPortRedirection: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var fDisableClipboardRedirection: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var fDisableAudioRedirection: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var fDisablePNPRedirection: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var fDisableDefaultMainClientPrinter: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var LanAdapter: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var PortNumber: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var fInheritShadowSettings: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var ShadowSettings: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var TimeoutSettingsConnection: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var TimeoutSettingsDisconnection: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var TimeoutSettingsIdle: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var SecurityLayer: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var MinEncryptionLevel: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var UserAuthentication: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    val Comment: CPointer<UShortVar> get() = arrayMemberAt(104L)
    val LogonUserName: CPointer<UShortVar> get() = arrayMemberAt(226L)
    val LogonDomain: CPointer<UShortVar> get() = arrayMemberAt(268L)
    val WorkDirectory: CPointer<UShortVar> get() = arrayMemberAt(304L)
    val InitialProgram: CPointer<UShortVar> get() = arrayMemberAt(826L)
}

typealias WTSSBX_ADDRESS_FAMILY = Int

const val WTSSBX_ADDRESS_FAMILY_AF_UNSPEC: Int = 0

const val WTSSBX_ADDRESS_FAMILY_AF_INET: Int = 1

const val WTSSBX_ADDRESS_FAMILY_AF_INET6: Int = 2

const val WTSSBX_ADDRESS_FAMILY_AF_IPX: Int = 3

const val WTSSBX_ADDRESS_FAMILY_AF_NETBIOS: Int = 4

class WTSSBX_IP_ADDRESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var AddressFamily: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Address: CPointer<UByteVar> get() = arrayMemberAt(4L)
    var PortNumber: UShort
        get() = memberAt<UShortVar>(20L).value
        set(value) {
            memberAt<UShortVar>(20L).value = value
        }
    var dwScope: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class WTSSBX_MACHINE_CONNECT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(888, 4)

    val wczMachineFQDN: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val wczMachineNetBiosName: CPointer<UShortVar> get() = arrayMemberAt(514L)
    var dwNumOfIPAddr: UInt
        get() = memberAt<UIntVar>(548L).value
        set(value) {
            memberAt<UIntVar>(548L).value = value
        }
    val IPaddr: CPointer<WTSSBX_IP_ADDRESS> get() = arrayMemberAt(552L)
}

typealias WTSSBX_MACHINE_DRAIN = Int

const val WTSSBX_MACHINE_DRAIN_UNSPEC: Int = 0

const val WTSSBX_MACHINE_DRAIN_OFF: Int = 1

const val WTSSBX_MACHINE_DRAIN_ON: Int = 2

class WTSSBX_MACHINE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1452, 4)

    val ClientConnectInfo: WTSSBX_MACHINE_CONNECT_INFO get() = memberAt(0L)
    val wczFarmName: CPointer<UShortVar> get() = arrayMemberAt(888L)
    val InternalIPAddress: WTSSBX_IP_ADDRESS get() = memberAt(1404L)
    var dwMaxSessionsLimit: UInt
        get() = memberAt<UIntVar>(1432L).value
        set(value) {
            memberAt<UIntVar>(1432L).value = value
        }
    var ServerWeight: UInt
        get() = memberAt<UIntVar>(1436L).value
        set(value) {
            memberAt<UIntVar>(1436L).value = value
        }
    var SingleSessionMode: Int
        get() = memberAt<IntVar>(1440L).value
        set(value) {
            memberAt<IntVar>(1440L).value = value
        }
    var InDrain: Int
        get() = memberAt<IntVar>(1444L).value
        set(value) {
            memberAt<IntVar>(1444L).value = value
        }
    var MachineState: Int
        get() = memberAt<IntVar>(1448L).value
        set(value) {
            memberAt<IntVar>(1448L).value = value
        }
}

typealias WTSSBX_MACHINE_SESSION_MODE = Int

const val WTSSBX_MACHINE_SESSION_MODE_UNSPEC: Int = 0

const val WTSSBX_MACHINE_SESSION_MODE_SINGLE: Int = 1

const val WTSSBX_MACHINE_SESSION_MODE_MULTIPLE: Int = 2

typealias WTSSBX_MACHINE_STATE = Int

const val WTSSBX_MACHINE_STATE_UNSPEC: Int = 0

const val WTSSBX_MACHINE_STATE_READY: Int = 1

const val WTSSBX_MACHINE_STATE_SYNCHRONIZING: Int = 2

typealias WTSSBX_NOTIFICATION_TYPE = Int

const val WTSSBX_NOTIFICATION_REMOVED: Int = 1

const val WTSSBX_NOTIFICATION_CHANGED: Int = 2

const val WTSSBX_NOTIFICATION_ADDED: Int = 4

const val WTSSBX_NOTIFICATION_RESYNC: Int = 8

class WTSSBX_SESSION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1264, 4)

    val wszUserName: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val wszDomainName: CPointer<UShortVar> get() = arrayMemberAt(210L)
    val ApplicationType: CPointer<UShortVar> get() = arrayMemberAt(724L)
    var dwSessionId: UInt
        get() = memberAt<UIntVar>(1240L).value
        set(value) {
            memberAt<UIntVar>(1240L).value = value
        }
    val CreateTime: platform.windows.FILETIME get() = memberAt(1244L)
    val DisconnectTime: platform.windows.FILETIME get() = memberAt(1252L)
    var SessionState: Int
        get() = memberAt<IntVar>(1260L).value
        set(value) {
            memberAt<IntVar>(1260L).value = value
        }
}

typealias WTSSBX_SESSION_STATE = Int

const val WTSSBX_SESSION_STATE_UNSPEC: Int = 0

const val WTSSBX_SESSION_STATE_ACTIVE: Int = 1

const val WTSSBX_SESSION_STATE_DISCONNECTED: Int = 2

class WTSSESSION_NOTIFICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwSessionId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class WTSUSERCONFIGA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1100, 4)

    var Source: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var InheritInitialProgram: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var AllowLogonTerminalServer: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var TimeoutSettingsConnections: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var TimeoutSettingsDisconnections: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var TimeoutSettingsIdle: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var DeviceClientDrives: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var DeviceClientPrinters: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var ClientDefaultPrinter: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var BrokenTimeoutSettings: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var ReconnectSettings: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var ShadowingSettings: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var TerminalServerRemoteHomeDir: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    val InitialProgram: CPointer<ByteVar> get() = arrayMemberAt(52L)
    val WorkDirectory: CPointer<ByteVar> get() = arrayMemberAt(313L)
    val TerminalServerProfilePath: CPointer<ByteVar> get() = arrayMemberAt(574L)
    val TerminalServerHomeDir: CPointer<ByteVar> get() = arrayMemberAt(835L)
    val TerminalServerHomeDirDrive: CPointer<ByteVar> get() = arrayMemberAt(1096L)
}

class WTSUSERCONFIGW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2148, 4)

    var Source: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var InheritInitialProgram: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var AllowLogonTerminalServer: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var TimeoutSettingsConnections: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var TimeoutSettingsDisconnections: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var TimeoutSettingsIdle: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var DeviceClientDrives: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var DeviceClientPrinters: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var ClientDefaultPrinter: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var BrokenTimeoutSettings: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var ReconnectSettings: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var ShadowingSettings: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var TerminalServerRemoteHomeDir: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    val InitialProgram: CPointer<UShortVar> get() = arrayMemberAt(52L)
    val WorkDirectory: CPointer<UShortVar> get() = arrayMemberAt(574L)
    val TerminalServerProfilePath: CPointer<UShortVar> get() = arrayMemberAt(1096L)
    val TerminalServerHomeDir: CPointer<UShortVar> get() = arrayMemberAt(1618L)
    val TerminalServerHomeDirDrive: CPointer<UShortVar> get() = arrayMemberAt(2140L)
}

class WTSWindowInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var Hwnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Height: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var Width: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var ViewWidth: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var ViewHeight: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var ViewOffsetX: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var ViewOffsetY: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var Scale: Float
        get() = memberAt<FloatVar>(32L).value
        set(value) {
            memberAt<FloatVar>(32L).value = value
        }
}

class WTS_CACHE_STATS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 4)

    var Specific: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Data: WTS_CACHE_STATS_UN get() = memberAt(4L)
    var ProtocolType: UShort
        get() = memberAt<UShortVar>(84L).value
        set(value) {
            memberAt<UShortVar>(84L).value = value
        }
    var Length: UShort
        get() = memberAt<UShortVar>(86L).value
        set(value) {
            memberAt<UShortVar>(86L).value = value
        }
}

class WTS_CACHE_STATS_UN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 4)

    val ProtocolCache: CPointer<WTS_PROTOCOL_CACHE> get() = arrayMemberAt(0L)
    var TShareCacheStats: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Reserved: CPointer<UIntVar> get() = arrayMemberAt(0L)
}

typealias WTS_CERT_TYPE = Int

const val WTS_CERT_TYPE_INVALID: Int = 0

const val WTS_CERT_TYPE_PROPRIETORY: Int = 1

const val WTS_CERT_TYPE_X509: Int = 2

class WTS_CLIENT_ADDRESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var AddressFamily: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Address: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class WTS_CLIENT_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(3712, 4)

    var fDisableCtrlAltDel: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var fDoubleClickDetect: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var fEnableWindowsKey: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var fHideTitleBar: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var fInheritAutoLogon: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var fPromptForPassword: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var fUsingSavedCreds: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
    val Domain: CPointer<UShortVar> get() = arrayMemberAt(10L)
    val UserName: CPointer<UShortVar> get() = arrayMemberAt(522L)
    val Password: CPointer<UShortVar> get() = arrayMemberAt(1034L)
    var fPasswordIsScPin: UByte
        get() = memberAt<UByteVar>(1546L).value
        set(value) {
            memberAt<UByteVar>(1546L).value = value
        }
    var fInheritInitialProgram: Int
        get() = memberAt<IntVar>(1548L).value
        set(value) {
            memberAt<IntVar>(1548L).value = value
        }
    val WorkDirectory: CPointer<UShortVar> get() = arrayMemberAt(1552L)
    val InitialProgram: CPointer<UShortVar> get() = arrayMemberAt(2066L)
    var fMaximizeShell: UByte
        get() = memberAt<UByteVar>(2580L).value
        set(value) {
            memberAt<UByteVar>(2580L).value = value
        }
    var EncryptionLevel: UByte
        get() = memberAt<UByteVar>(2581L).value
        set(value) {
            memberAt<UByteVar>(2581L).value = value
        }
    var PerformanceFlags: UInt
        get() = memberAt<UIntVar>(2584L).value
        set(value) {
            memberAt<UIntVar>(2584L).value = value
        }
    val ProtocolName: CPointer<UShortVar> get() = arrayMemberAt(2588L)
    var ProtocolType: UShort
        get() = memberAt<UShortVar>(2606L).value
        set(value) {
            memberAt<UShortVar>(2606L).value = value
        }
    var fInheritColorDepth: Int
        get() = memberAt<IntVar>(2608L).value
        set(value) {
            memberAt<IntVar>(2608L).value = value
        }
    var HRes: UShort
        get() = memberAt<UShortVar>(2612L).value
        set(value) {
            memberAt<UShortVar>(2612L).value = value
        }
    var VRes: UShort
        get() = memberAt<UShortVar>(2614L).value
        set(value) {
            memberAt<UShortVar>(2614L).value = value
        }
    var ColorDepth: UShort
        get() = memberAt<UShortVar>(2616L).value
        set(value) {
            memberAt<UShortVar>(2616L).value = value
        }
    val DisplayDriverName: CPointer<UShortVar> get() = arrayMemberAt(2618L)
    val DisplayDeviceName: CPointer<UShortVar> get() = arrayMemberAt(2636L)
    var fMouse: UByte
        get() = memberAt<UByteVar>(2676L).value
        set(value) {
            memberAt<UByteVar>(2676L).value = value
        }
    var KeyboardLayout: UInt
        get() = memberAt<UIntVar>(2680L).value
        set(value) {
            memberAt<UIntVar>(2680L).value = value
        }
    var KeyboardType: UInt
        get() = memberAt<UIntVar>(2684L).value
        set(value) {
            memberAt<UIntVar>(2684L).value = value
        }
    var KeyboardSubType: UInt
        get() = memberAt<UIntVar>(2688L).value
        set(value) {
            memberAt<UIntVar>(2688L).value = value
        }
    var KeyboardFunctionKey: UInt
        get() = memberAt<UIntVar>(2692L).value
        set(value) {
            memberAt<UIntVar>(2692L).value = value
        }
    val imeFileName: CPointer<UShortVar> get() = arrayMemberAt(2696L)
    var ActiveInputLocale: UInt
        get() = memberAt<UIntVar>(2764L).value
        set(value) {
            memberAt<UIntVar>(2764L).value = value
        }
    var fNoAudioPlayback: UByte
        get() = memberAt<UByteVar>(2768L).value
        set(value) {
            memberAt<UByteVar>(2768L).value = value
        }
    var fRemoteConsoleAudio: UByte
        get() = memberAt<UByteVar>(2769L).value
        set(value) {
            memberAt<UByteVar>(2769L).value = value
        }
    val AudioDriverName: CPointer<UShortVar> get() = arrayMemberAt(2770L)
    val ClientTimeZone: WTS_TIME_ZONE_INFORMATION get() = memberAt(2788L)
    val ClientName: CPointer<UShortVar> get() = arrayMemberAt(2960L)
    var SerialNumber: UInt
        get() = memberAt<UIntVar>(3004L).value
        set(value) {
            memberAt<UIntVar>(3004L).value = value
        }
    var ClientAddressFamily: UInt
        get() = memberAt<UIntVar>(3008L).value
        set(value) {
            memberAt<UIntVar>(3008L).value = value
        }
    val ClientAddress: CPointer<UShortVar> get() = arrayMemberAt(3012L)
    val ClientSockAddress: WTS_SOCKADDR get() = memberAt(3076L)
    val ClientDirectory: CPointer<UShortVar> get() = arrayMemberAt(3108L)
    var ClientBuildNumber: UInt
        get() = memberAt<UIntVar>(3624L).value
        set(value) {
            memberAt<UIntVar>(3624L).value = value
        }
    var ClientProductId: UShort
        get() = memberAt<UShortVar>(3628L).value
        set(value) {
            memberAt<UShortVar>(3628L).value = value
        }
    var OutBufCountHost: UShort
        get() = memberAt<UShortVar>(3630L).value
        set(value) {
            memberAt<UShortVar>(3630L).value = value
        }
    var OutBufCountClient: UShort
        get() = memberAt<UShortVar>(3632L).value
        set(value) {
            memberAt<UShortVar>(3632L).value = value
        }
    var OutBufLength: UShort
        get() = memberAt<UShortVar>(3634L).value
        set(value) {
            memberAt<UShortVar>(3634L).value = value
        }
    var ClientSessionId: UInt
        get() = memberAt<UIntVar>(3636L).value
        set(value) {
            memberAt<UIntVar>(3636L).value = value
        }
    val ClientDigProductId: CPointer<UShortVar> get() = arrayMemberAt(3640L)
    var fDisableCpm: UByte
        get() = memberAt<UByteVar>(3706L).value
        set(value) {
            memberAt<UByteVar>(3706L).value = value
        }
    var fDisableCdm: UByte
        get() = memberAt<UByteVar>(3707L).value
        set(value) {
            memberAt<UByteVar>(3707L).value = value
        }
    var fDisableCcm: UByte
        get() = memberAt<UByteVar>(3708L).value
        set(value) {
            memberAt<UByteVar>(3708L).value = value
        }
    var fDisableLPT: UByte
        get() = memberAt<UByteVar>(3709L).value
        set(value) {
            memberAt<UByteVar>(3709L).value = value
        }
    var fDisableClip: UByte
        get() = memberAt<UByteVar>(3710L).value
        set(value) {
            memberAt<UByteVar>(3710L).value = value
        }
    var fDisablePNP: UByte
        get() = memberAt<UByteVar>(3711L).value
        set(value) {
            memberAt<UByteVar>(3711L).value = value
        }
}

class WTS_CLIENT_DISPLAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var HorizontalResolution: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var VerticalResolution: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ColorDepth: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias WTS_CLOUD_AUTH_HANDLE = COpaquePointer?

typealias WTS_CONFIG_CLASS = Int

const val WTSUserConfigInitialProgram: Int = 0

const val WTSUserConfigWorkingDirectory: Int = 1

const val WTSUserConfigfInheritInitialProgram: Int = 2

const val WTSUserConfigfAllowLogonTerminalServer: Int = 3

const val WTSUserConfigTimeoutSettingsConnections: Int = 4

const val WTSUserConfigTimeoutSettingsDisconnections: Int = 5

const val WTSUserConfigTimeoutSettingsIdle: Int = 6

const val WTSUserConfigfDeviceClientDrives: Int = 7

const val WTSUserConfigfDeviceClientPrinters: Int = 8

const val WTSUserConfigfDeviceClientDefaultPrinter: Int = 9

const val WTSUserConfigBrokenTimeoutSettings: Int = 10

const val WTSUserConfigReconnectSettings: Int = 11

const val WTSUserConfigModemCallbackSettings: Int = 12

const val WTSUserConfigModemCallbackPhoneNumber: Int = 13

const val WTSUserConfigShadowingSettings: Int = 14

const val WTSUserConfigTerminalServerProfilePath: Int = 15

const val WTSUserConfigTerminalServerHomeDir: Int = 16

const val WTSUserConfigTerminalServerHomeDirDrive: Int = 17

const val WTSUserConfigfTerminalServerRemoteHomeDir: Int = 18

const val WTSUserConfigUser: Int = 19

typealias WTS_CONFIG_SOURCE = Int

const val WTSUserConfigSourceSAM: Int = 0

typealias WTS_CONNECTSTATE_CLASS = Int

const val WTSActive: Int = 0

const val WTSConnected: Int = 1

const val WTSConnectQuery: Int = 2

const val WTSShadow: Int = 3

const val WTSDisconnected: Int = 4

const val WTSIdle: Int = 5

const val WTSListen: Int = 6

const val WTSReset: Int = 7

const val WTSDown: Int = 8

const val WTSInit: Int = 9

class WTS_DISPLAY_IOCTL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(260, 4)

    val pDisplayIOCtlData: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var cbDisplayIOCtlData: UInt
        get() = memberAt<UIntVar>(256L).value
        set(value) {
            memberAt<UIntVar>(256L).value = value
        }
}

typealias WTS_INFO_CLASS = Int

const val WTSInitialProgram: Int = 0

const val WTSApplicationName: Int = 1

const val WTSWorkingDirectory: Int = 2

const val WTSOEMId: Int = 3

const val WTSSessionId: Int = 4

const val WTSUserName: Int = 5

const val WTSWinStationName: Int = 6

const val WTSDomainName: Int = 7

const val WTSConnectState: Int = 8

const val WTSClientBuildNumber: Int = 9

const val WTSClientName: Int = 10

const val WTSClientDirectory: Int = 11

const val WTSClientProductId: Int = 12

const val WTSClientHardwareId: Int = 13

const val WTSClientAddress: Int = 14

const val WTSClientDisplay: Int = 15

const val WTSClientProtocolType: Int = 16

const val WTSIdleTime: Int = 17

const val WTSLogonTime: Int = 18

const val WTSIncomingBytes: Int = 19

const val WTSOutgoingBytes: Int = 20

const val WTSIncomingFrames: Int = 21

const val WTSOutgoingFrames: Int = 22

const val WTSClientInfo: Int = 23

const val WTSSessionInfo: Int = 24

const val WTSSessionInfoEx: Int = 25

const val WTSConfigInfo: Int = 26

const val WTSValidationInfo: Int = 27

const val WTSSessionAddressV4: Int = 28

const val WTSIsRemoteSession: Int = 29

const val WTSSessionActivityId: Int = 30

const val WTSCapabilityCheck: Int = 31

class WTS_LICENSE_CAPABILITIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 4)

    var KeyExchangeAlg: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ProtocolVer: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var fAuthenticateServer: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var CertType: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var cbClientName: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val rgbClientName: CPointer<UByteVar> get() = arrayMemberAt(20L)
}

typealias WTS_LOGON_ERROR_REDIRECTOR_RESPONSE = Int

const val WTS_LOGON_ERR_INVALID: Int = 0

const val WTS_LOGON_ERR_NOT_HANDLED: Int = 1

const val WTS_LOGON_ERR_HANDLED_SHOW: Int = 2

const val WTS_LOGON_ERR_HANDLED_DONT_SHOW: Int = 3

const val WTS_LOGON_ERR_HANDLED_DONT_SHOW_START_OVER: Int = 4

class WTS_POLICY_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var fDisableEncryption: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var fDisableAutoReconnect: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var ColorDepth: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var MinEncryptionLevel: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var fDisableCpm: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
    var fDisableCdm: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    var fDisableCcm: UByte
        get() = memberAt<UByteVar>(11L).value
        set(value) {
            memberAt<UByteVar>(11L).value = value
        }
    var fDisableLPT: UByte
        get() = memberAt<UByteVar>(12L).value
        set(value) {
            memberAt<UByteVar>(12L).value = value
        }
    var fDisableClip: UByte
        get() = memberAt<UByteVar>(13L).value
        set(value) {
            memberAt<UByteVar>(13L).value = value
        }
    var fDisablePNPRedir: UByte
        get() = memberAt<UByteVar>(14L).value
        set(value) {
            memberAt<UByteVar>(14L).value = value
        }
}

class WTS_PROCESS_INFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var SessionId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ProcessId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pProcessName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pUserSid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class WTS_PROCESS_INFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var SessionId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ProcessId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pProcessName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pUserSid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class WTS_PROCESS_INFO_EXA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var SessionId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ProcessId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pProcessName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pUserSid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var NumberOfThreads: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var HandleCount: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var PagefileUsage: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var PeakPagefileUsage: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var WorkingSetSize: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var PeakWorkingSetSize: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var UserTime: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var KernelTime: Long
        get() = memberAt<LongVar>(56L).value
        set(value) {
            memberAt<LongVar>(56L).value = value
        }
}

class WTS_PROCESS_INFO_EXW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var SessionId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ProcessId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pProcessName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pUserSid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var NumberOfThreads: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var HandleCount: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var PagefileUsage: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var PeakPagefileUsage: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var WorkingSetSize: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var PeakWorkingSetSize: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var UserTime: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var KernelTime: Long
        get() = memberAt<LongVar>(56L).value
        set(value) {
            memberAt<LongVar>(56L).value = value
        }
}

class WTS_PROPERTY_VALUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    class _u_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        class _strVal_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 8)

            var size: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var pstrVal: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(8L).value
                set(value) {
                    memberAt<COpaquePointerVar>(8L).value = value
                }
        }

        class _bVal_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 8)

            var size: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var pbVal: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(8L).value
                set(value) {
                    memberAt<COpaquePointerVar>(8L).value = value
                }
        }

        var ulVal: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val strVal: _strVal_e__Struct get() = memberAt(0L)
        val bVal: _bVal_e__Struct get() = memberAt(0L)
        val guidVal: GUID get() = memberAt(0L)
    }

    var Type: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val u: _u_e__Union get() = memberAt(8L)
}

class WTS_PROTOCOL_CACHE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var CacheReads: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var CacheHits: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class WTS_PROTOCOL_COUNTERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(464, 4)

    var WdBytes: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var WdFrames: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var WaitForOutBuf: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Frames: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Bytes: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var CompressedBytes: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var CompressFlushes: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var Errors: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var Timeouts: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var AsyncFramingError: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var AsyncOverrunError: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var AsyncOverflowError: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var AsyncParityError: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var TdErrors: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var ProtocolType: UShort
        get() = memberAt<UShortVar>(56L).value
        set(value) {
            memberAt<UShortVar>(56L).value = value
        }
    var Length: UShort
        get() = memberAt<UShortVar>(58L).value
        set(value) {
            memberAt<UShortVar>(58L).value = value
        }
    var Specific: UShort
        get() = memberAt<UShortVar>(60L).value
        set(value) {
            memberAt<UShortVar>(60L).value = value
        }
    val Reserved: CPointer<UIntVar> get() = arrayMemberAt(64L)
}

class WTS_PROTOCOL_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1824, 8)

    val Output: WTS_PROTOCOL_COUNTERS get() = memberAt(0L)
    val Input: WTS_PROTOCOL_COUNTERS get() = memberAt(464L)
    val Cache: WTS_CACHE_STATS get() = memberAt(928L)
    var AsyncSignal: UInt
        get() = memberAt<UIntVar>(1016L).value
        set(value) {
            memberAt<UIntVar>(1016L).value = value
        }
    var AsyncSignalMask: UInt
        get() = memberAt<UIntVar>(1020L).value
        set(value) {
            memberAt<UIntVar>(1020L).value = value
        }
    val Counters: CPointer<LongVar> get() = arrayMemberAt(1024L)
}

typealias WTS_RCM_DRAIN_STATE = Int

const val WTS_DRAIN_STATE_NONE: Int = 0

const val WTS_DRAIN_IN_DRAIN: Int = 1

const val WTS_DRAIN_NOT_IN_DRAIN: Int = 2

typealias WTS_RCM_SERVICE_STATE = Int

const val WTS_SERVICE_NONE: Int = 0

const val WTS_SERVICE_START: Int = 1

const val WTS_SERVICE_STOP: Int = 2

typealias WTS_SECURITY_FLAGS = UInt

const val WTS_SECURITY_CURRENT_GUEST_ACCESS: UInt = 0x48u

const val WTS_SECURITY_USER_ACCESS: UInt = 0x149u

const val WTS_SECURITY_CURRENT_USER_ACCESS: UInt = 0x24eu

const val WTS_SECURITY_ALL_ACCESS: UInt = 0xf03bfu

const val WTS_SECURITY_QUERY_INFORMATION: UInt = 0x1u

const val WTS_SECURITY_SET_INFORMATION: UInt = 0x2u

const val WTS_SECURITY_RESET: UInt = 0x4u

const val WTS_SECURITY_VIRTUAL_CHANNELS: UInt = 0x8u

const val WTS_SECURITY_REMOTE_CONTROL: UInt = 0x10u

const val WTS_SECURITY_LOGON: UInt = 0x20u

const val WTS_SECURITY_LOGOFF: UInt = 0x40u

const val WTS_SECURITY_MESSAGE: UInt = 0x80u

const val WTS_SECURITY_CONNECT: UInt = 0x100u

const val WTS_SECURITY_DISCONNECT: UInt = 0x200u

const val WTS_SECURITY_GUEST_ACCESS: UInt = 0x20u

class WTS_SERIALIZED_USER_CREDENTIAL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var SerializationLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Serialization: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WTS_SERVER_INFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var pServerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class WTS_SERVER_INFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var pServerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class WTS_SERVICE_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var RcmServiceState: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var RcmDrainState: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class WTS_SESSION_ADDRESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var AddressFamily: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Address: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class WTS_SESSION_ID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val SessionUniqueGuid: GUID get() = memberAt(0L)
    var SessionId: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class WTS_SESSION_INFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var SessionId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pWinStationName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var State: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

class WTS_SESSION_INFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var SessionId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pWinStationName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var State: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

class WTS_SESSION_INFO_1A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var ExecEnvId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var State: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var SessionId: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pSessionName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pHostName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pUserName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pDomainName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pFarmName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class WTS_SESSION_INFO_1W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var ExecEnvId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var State: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var SessionId: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pSessionName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pHostName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pUserName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pDomainName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pFarmName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class WTS_SMALL_RECT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 2)

    var Left: Short
        get() = memberAt<ShortVar>(0L).value
        set(value) {
            memberAt<ShortVar>(0L).value = value
        }
    var Top: Short
        get() = memberAt<ShortVar>(2L).value
        set(value) {
            memberAt<ShortVar>(2L).value = value
        }
    var Right: Short
        get() = memberAt<ShortVar>(4L).value
        set(value) {
            memberAt<ShortVar>(4L).value = value
        }
    var Bottom: Short
        get() = memberAt<ShortVar>(6L).value
        set(value) {
            memberAt<ShortVar>(6L).value = value
        }
}

class WTS_SOCKADDR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    class _u_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(28, 4)

        class _ipv4_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 4)

            var sin_port: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
            var IN_ADDR: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            val sin_zero: CPointer<UByteVar> get() = arrayMemberAt(8L)
        }

        class _ipv6_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(28, 4)

            var sin6_port: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
            var sin6_flowinfo: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            val sin6_addr: CPointer<UShortVar> get() = arrayMemberAt(8L)
            var sin6_scope_id: UInt
                get() = memberAt<UIntVar>(24L).value
                set(value) {
                    memberAt<UIntVar>(24L).value = value
                }
        }

        val ipv4: _ipv4_e__Struct get() = memberAt(0L)
        val ipv6: _ipv6_e__Struct get() = memberAt(0L)
    }

    var sin_family: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val u: _u_e__Union get() = memberAt(4L)
}

class WTS_SYSTEMTIME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 2)

    var wYear: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wMonth: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var wDayOfWeek: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var wDay: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var wHour: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var wMinute: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var wSecond: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var wMilliseconds: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
}

class WTS_TIME_ZONE_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(172, 4)

    var Bias: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val StandardName: CPointer<UShortVar> get() = arrayMemberAt(4L)
    val StandardDate: WTS_SYSTEMTIME get() = memberAt(68L)
    var StandardBias: Int
        get() = memberAt<IntVar>(84L).value
        set(value) {
            memberAt<IntVar>(84L).value = value
        }
    val DaylightName: CPointer<UShortVar> get() = arrayMemberAt(88L)
    val DaylightDate: WTS_SYSTEMTIME get() = memberAt(152L)
    var DaylightBias: Int
        get() = memberAt<IntVar>(168L).value
        set(value) {
            memberAt<IntVar>(168L).value = value
        }
}

typealias WTS_TYPE_CLASS = Int

const val WTSTypeProcessInfoLevel0: Int = 0

const val WTSTypeProcessInfoLevel1: Int = 1

const val WTSTypeSessionInfoLevel1: Int = 2

const val WTSTypeCloudAuthServerNonce: Int = 3

const val WTSTypeSerializedUserCredential: Int = 4

class WTS_USER_CREDENTIAL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1536, 2)

    val UserName: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val Password: CPointer<UShortVar> get() = arrayMemberAt(512L)
    val Domain: CPointer<UShortVar> get() = arrayMemberAt(1024L)
}

class WTS_USER_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1200, 4)

    val WorkDirectory: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val InitialProgram: CPointer<UShortVar> get() = arrayMemberAt(514L)
    val UserTimeZone: WTS_TIME_ZONE_INFORMATION get() = memberAt(1028L)
}

class WTS_VALIDATION_INFORMATIONA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16672, 4)

    val ProductInfo: PRODUCT_INFOA get() = memberAt(0L)
    val License: CPointer<UByteVar> get() = arrayMemberAt(260L)
    var LicenseLength: UInt
        get() = memberAt<UIntVar>(16644L).value
        set(value) {
            memberAt<UIntVar>(16644L).value = value
        }
    val HardwareID: CPointer<UByteVar> get() = arrayMemberAt(16648L)
    var HardwareIDLength: UInt
        get() = memberAt<UIntVar>(16668L).value
        set(value) {
            memberAt<UIntVar>(16668L).value = value
        }
}

class WTS_VALIDATION_INFORMATIONW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16932, 4)

    val ProductInfo: PRODUCT_INFOW get() = memberAt(0L)
    val License: CPointer<UByteVar> get() = arrayMemberAt(520L)
    var LicenseLength: UInt
        get() = memberAt<UIntVar>(16904L).value
        set(value) {
            memberAt<UIntVar>(16904L).value = value
        }
    val HardwareID: CPointer<UByteVar> get() = arrayMemberAt(16908L)
    var HardwareIDLength: UInt
        get() = memberAt<UIntVar>(16928L).value
        set(value) {
            memberAt<UIntVar>(16928L).value = value
        }
}

typealias WTS_VIRTUAL_CLASS = Int

const val WTSVirtualClientData: Int = 0

const val WTSVirtualFileHandle: Int = 1

val Workspace: CValue<GUID> get() = guidOf(0x4f1dfca6u, 0x3aadu, 0x48e1u, 0x84064bc21a501d7cuL)

open class _ITSWkspEvents(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb922bbb8u, 0x4c55u, 0x4feau, 0x8496beb0b44285e9uL)
    }
}

interface _ITSWkspEventsImpl : windows.win32.system.com.IDispatchImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb922bbb8u, 0x4c55u, 0x4feau, 0x8496beb0b44285e9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb922bbb8u, 0x4c55u, 0x4feau, 0x8496beb0b44285e9uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ITSWkspEventsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as _ITSWkspEventsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as _ITSWkspEventsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as _ITSWkspEventsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

class pluginResource(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2096, 8)

    val alias: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val name: CPointer<UShortVar> get() = arrayMemberAt(512L)
    var resourceFileContents: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(1024L).value
        set(value) {
            memberAt<COpaquePointerVar>(1024L).value = value
        }
    val fileExtension: CPointer<UShortVar> get() = arrayMemberAt(1032L)
    val resourcePluginType: CPointer<UShortVar> get() = arrayMemberAt(1544L)
    var isDiscoverable: UByte
        get() = memberAt<UByteVar>(2056L).value
        set(value) {
            memberAt<UByteVar>(2056L).value = value
        }
    var resourceType: Int
        get() = memberAt<IntVar>(2060L).value
        set(value) {
            memberAt<IntVar>(2060L).value = value
        }
    var pceIconSize: UInt
        get() = memberAt<UIntVar>(2064L).value
        set(value) {
            memberAt<UIntVar>(2064L).value = value
        }
    var iconContents: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(2072L).value
        set(value) {
            memberAt<COpaquePointerVar>(2072L).value = value
        }
    var pcePluginBlobSize: UInt
        get() = memberAt<UIntVar>(2080L).value
        set(value) {
            memberAt<UIntVar>(2080L).value = value
        }
    var blobContents: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(2088L).value
        set(value) {
            memberAt<COpaquePointerVar>(2088L).value = value
        }
}

class pluginResource2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2136, 8)

    val resourceV1: pluginResource get() = memberAt(0L)
    var pceFileAssocListSize: UInt
        get() = memberAt<UIntVar>(2096L).value
        set(value) {
            memberAt<UIntVar>(2096L).value = value
        }
    var fileAssocList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(2104L).value
        set(value) {
            memberAt<COpaquePointerVar>(2104L).value = value
        }
    var securityDescriptor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(2112L).value
        set(value) {
            memberAt<COpaquePointerVar>(2112L).value = value
        }
    var pceFolderListSize: UInt
        get() = memberAt<UIntVar>(2120L).value
        set(value) {
            memberAt<UIntVar>(2120L).value = value
        }
    var folderList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(2128L).value
        set(value) {
            memberAt<COpaquePointerVar>(2128L).value = value
        }
}

class pluginResource2FileAssociation(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(528, 8)

    val extName: CPointer<UShortVar> get() = arrayMemberAt(0L)
    var primaryHandler: UByte
        get() = memberAt<UByteVar>(512L).value
        set(value) {
            memberAt<UByteVar>(512L).value = value
        }
    var pceIconSize: UInt
        get() = memberAt<UIntVar>(516L).value
        set(value) {
            memberAt<UIntVar>(516L).value = value
        }
    var iconContents: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(520L).value
        set(value) {
            memberAt<COpaquePointerVar>(520L).value = value
        }
}

